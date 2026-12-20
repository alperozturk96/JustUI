/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.sample;

import android.app.Activity;
import android.view.Gravity;
import android.widget.LinearLayout;

import com.alperozturk.justcomponent.button.ButtonStyle;
import com.alperozturk.justcomponent.button.ExpressiveButton;
import com.alperozturk.justcomponent.button.ExpressiveIconButton;
import com.alperozturk.justcomponent.input.ExpressiveSwitch;
import com.alperozturk.justcomponent.layout.Views;

import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;

final class ControlsPage extends GalleryPage {
    private static final int TICK_INTERVALS = 10;

    ControlsPage(Activity activity) {
        super(activity);
    }

    @Override
    void populate() {
        LinearLayout buttons = section(R.string.buttons);
        ExpressiveButton filled = button(R.string.filled, ButtonStyle.FILLED);
        Views.icons(filled, R.drawable.ic_check, 0);
        pair(buttons, filled, button(R.string.tonal, ButtonStyle.TONAL));
        pair(buttons, button(R.string.outlined, ButtonStyle.OUTLINED), button(R.string.text, ButtonStyle.TEXT));
        ExpressiveButton disabled = button(R.string.disabled, ButtonStyle.TONAL);
        disabled.setEnabled(false);
        pair(buttons, button(R.string.elevated, ButtonStyle.ELEVATED), disabled);

        LinearLayout icons = section(R.string.icons);
        icons.setOrientation(LinearLayout.HORIZONTAL);
        icons.setGravity(Gravity.CENTER_VERTICAL);
        icon(icons, R.drawable.ic_heart, R.string.favorite, ButtonStyle.TONAL, true);
        icon(icons, R.drawable.ic_bookmark, R.string.save, ButtonStyle.OUTLINED, true);
        icon(icons, R.drawable.ic_search, R.string.search, ButtonStyle.TEXT, false);
        icon(icons, R.drawable.ic_add, R.string.add, ButtonStyle.FLOATING, false);

        LinearLayout selection = section(R.string.selection);
        ExpressiveSwitch enabled = new ExpressiveSwitch(activity);
        enabled.setText(R.string.ticks);
        enabled.setChecked(true);
        Views.add(selection, enabled, 0);

        var slider = slider(selection, R.string.intensity, null);
        slider.setIntervals(TICK_INTERVALS);

        enabled.setOnCheckedChangeListener((_, checked) -> slider.setIntervals(checked ? TICK_INTERVALS : 0));
    }

    private ExpressiveButton button(int label, ButtonStyle style) {
        ExpressiveButton button = new ExpressiveButton(activity, activity.getText(label), style);
        button.setOnClickListener(_ -> toast(activity.getString(R.string.pressed, button.getText())));

        return button;
    }

    private void pair(LinearLayout card, ExpressiveButton first, ExpressiveButton second) {
        LinearLayout row = Views.row(activity);
        Views.weighted(row, first, 0);
        Views.weighted(row, second, 10);

        Views.add(card, row, card.getChildCount() == 0 ? 0 : 10);
    }

    private void icon(LinearLayout row, int image, int description, ButtonStyle style, boolean toggle) {
        ExpressiveIconButton button = new ExpressiveIconButton(activity, image, activity.getText(description), style);
        button.setOnClickListener(view -> {
            if (toggle) view.setSelected(!view.isSelected());
            else toast(activity.getString(R.string.pressed, view.getContentDescription()));
        });
        LinearLayout cell = Views.row(activity);
        cell.setGravity(Gravity.CENTER);
        cell.addView(button, new LinearLayout.LayoutParams(WRAP_CONTENT, WRAP_CONTENT));

        Views.weighted(row, cell, 0);
    }
}
