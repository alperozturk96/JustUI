/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.sample;

import android.app.Activity;

import com.alperozturk.justcomponent.button.ButtonStyle;
import com.alperozturk.justcomponent.button.ExpressiveButton;
import com.alperozturk.justcomponent.button.ExpressiveIconButton;
import com.alperozturk.justcomponent.input.ExpressiveSwitch;
import com.alperozturk.justcomponent.layout.LinearStack;
import com.alperozturk.justcomponent.layout.Views;

final class ControlsPage extends GalleryPage {
    private static final int TICK_INTERVALS = 10;
    private static final int BUTTON_GAP = 10;

    ControlsPage(Activity activity) {
        super(activity);
    }

    @Override
    void populate() {
        buttons();
        icons();

        selection();
    }

    private void buttons() {
        final var card = section(R.string.buttons).spacing(BUTTON_GAP);
        final var filled = button(R.string.filled, ButtonStyle.FILLED);
        Views.icons(filled, R.drawable.ic_check, 0);
        final var primary = card.horizontal().spacing(BUTTON_GAP).equalWidths();
        primary.add(filled);
        primary.add(button(R.string.tonal, ButtonStyle.TONAL));

        final var secondary = card.horizontal().spacing(BUTTON_GAP).equalWidths();
        secondary.add(button(R.string.outlined, ButtonStyle.OUTLINED));
        secondary.add(button(R.string.text, ButtonStyle.TEXT));

        final var states = card.horizontal().spacing(BUTTON_GAP).equalWidths();
        states.add(button(R.string.elevated, ButtonStyle.ELEVATED));

        states.add(button(R.string.disabled, ButtonStyle.TONAL)).enabled(false);
    }

    private ExpressiveButton button(int label, ButtonStyle style) {
        final var button = new ExpressiveButton(activity, activity.getText(label), style);
        button.setOnClickListener(_ -> toast(activity.getString(R.string.pressed, button.getText())));

        return button;
    }

    private void icons() {
        final var row = section(R.string.icons).horizontal().equalWidths();
        icon(row, R.drawable.ic_heart, R.string.favorite, ButtonStyle.TONAL, true);
        icon(row, R.drawable.ic_bookmark, R.string.save, ButtonStyle.OUTLINED, true);
        icon(row, R.drawable.ic_search, R.string.search, ButtonStyle.TEXT, false);

        icon(row, R.drawable.ic_add, R.string.add, ButtonStyle.FLOATING, false);
    }

    private void icon(LinearStack row, int image, int description, ButtonStyle style, boolean toggle) {
        final var button = new ExpressiveIconButton(activity, image, activity.getText(description), style);

        row.stack().add(button).center().onClick(view -> {
            if (toggle) view.setSelected(!view.isSelected());
            else toast(activity.getString(R.string.pressed, view.getContentDescription()));
        });
    }

    private void selection() {
        final var card = section(R.string.selection);
        final var enabled = new ExpressiveSwitch(activity);
        enabled.setText(R.string.ticks);
        enabled.setChecked(true);
        card.add(enabled).marginBottom(12);

        final var slider = slider(card, R.string.intensity, null);
        slider.setIntervals(TICK_INTERVALS);

        enabled.setOnCheckedChangeListener((_, checked) -> slider.setIntervals(checked ? TICK_INTERVALS : 0));
    }
}
