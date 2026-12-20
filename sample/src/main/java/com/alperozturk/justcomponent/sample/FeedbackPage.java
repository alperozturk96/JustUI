/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.sample;

import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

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
        LinearLayout loading = section(R.string.loading);
        LinearLayout row = Views.row(activity);
        ExpressiveLoadingIndicator spinner = new ExpressiveLoadingIndicator(activity);
        spinner.setContentDescription(activity.getText(R.string.loading));
        row.addView(spinner, Views.dp(activity, Views.TOUCH), Views.dp(activity, Views.TOUCH));
        Views.weighted(row, new ExpressiveProgress(activity), 20);
        Views.add(loading, row, 0);
        ExpressiveButton reload = new ExpressiveButton(activity, activity.getText(R.string.refresh), ButtonStyle.TONAL);
        Views.icons(reload, R.drawable.ic_refresh, 0);
        reload.setOnClickListener(_ -> refresh.performClick());
        Views.add(loading, reload, 16);
        LinearLayout progress = section(R.string.progress);
        ExpressiveProgress wave = new ExpressiveProgress(activity);
        Views.add(progress, wave, 0);
        slider(progress, R.string.progress, fraction -> wave.setProgress((float) fraction));
        EmptyState empty = new EmptyState(activity, R.drawable.ic_bookmark, activity.getText(R.string.empty_title),
                activity.getText(R.string.empty_message));

        Views.add(section(R.string.empty), empty, 0);
    }

    @Override
    View wrap(ScrollView scroll) {
        refresh = new ExpressiveRefreshLayout(activity, scroll, () ->
                scroll.postDelayed(() -> {
                    refresh.setRefreshing(false);
                    if (scroll.isShown()) toast(activity.getText(R.string.refreshed));
                }, REFRESH_MS));

        return refresh;
    }
}
