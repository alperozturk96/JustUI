/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.sample;

import android.app.Activity;
import android.view.View;

import com.alperozturk.justcomponent.button.ButtonStyle;
import com.alperozturk.justcomponent.button.ExpressiveButton;
import com.alperozturk.justcomponent.layout.EmptyState;
import com.alperozturk.justcomponent.layout.Views;
import com.alperozturk.justcomponent.progress.ExpressiveLoadingIndicator;
import com.alperozturk.justcomponent.progress.ExpressiveProgress;
import com.alperozturk.justcomponent.refresh.ExpressiveRefreshLayout;

final class FeedbackPage extends GalleryPage {
    private static final long REFRESH_MS = 1400;
    private ExpressiveRefreshLayout refresh;

    FeedbackPage(Activity activity) {
        super(activity);
    }

    @Override
    void populate() {
        final var loading = section(R.string.loading).spacing(16);
        final var row = loading.horizontal().spacing(20);
        final var spinner = new ExpressiveLoadingIndicator(activity);
        spinner.setContentDescription(activity.getText(R.string.loading));
        row.add(spinner).frame(Views.TOUCH, Views.TOUCH);
        row.add(new ExpressiveProgress(activity)).fillWidth();

        final var reload = new ExpressiveButton(activity, activity.getText(R.string.refresh), ButtonStyle.TONAL);
        Views.icons(reload, R.drawable.ic_refresh, 0);
        loading.add(reload).onClick(() -> refresh.performClick());

        final var progress = section(R.string.progress);
        final var wave = new ExpressiveProgress(activity);
        progress.add(wave).marginBottom(12);
        slider(progress, R.string.progress, fraction -> wave.setProgress((float) fraction));

        final var empty = new EmptyState(activity, R.drawable.ic_bookmark, activity.getText(R.string.empty_title),
                activity.getText(R.string.empty_message));

        section(R.string.empty).add(empty);
    }

    @Override
    View wrap(View scroll) {
        refresh = new ExpressiveRefreshLayout(activity, scroll, () ->
                scroll.postDelayed(() -> {
                    refresh.setRefreshing(false);
                    if (scroll.isShown()) toast(activity.getText(R.string.refreshed));
                }, REFRESH_MS));

        return refresh;
    }
}
