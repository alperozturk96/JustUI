/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.sample;

import android.app.Activity;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import com.alperozturk.justcomponent.input.ExpressiveSlider;
import com.alperozturk.justcomponent.layout.Views;

import java.text.NumberFormat;
import java.util.function.DoubleConsumer;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.alperozturk.justcomponent.R.color;
import static com.alperozturk.justcomponent.layout.Views.dp;

abstract class GalleryPage {
    private static final int START_PERCENT = 60;
    final Activity activity;
    private final LinearLayout content;

    GalleryPage(Activity activity) {
        this.activity = activity;
        content = Views.column(activity);

        Views.pad(content, 16, 12);
    }

    final View build(int title) {
        content.addView(banner(title));
        populate();
        content.setPaddingRelative(content.getPaddingStart(), content.getPaddingTop(), content.getPaddingEnd(),
                dp(activity, 28));

        return content;
    }

    abstract void populate();

    View wrap(ScrollView scroll) {
        return scroll;
    }

    private View banner(int title) {
        FrameLayout banner = new FrameLayout(activity);
        banner.setBackground(Views.shape(activity, color.jc_tonal, 28));
        banner.setClipToOutline(true);
        ImageView art = new ImageView(activity);
        art.setImageResource(R.drawable.banner_art);
        art.setScaleType(ImageView.ScaleType.FIT_END);
        banner.addView(art, new FrameLayout.LayoutParams(dp(activity, 134), dp(activity, 108),
                Gravity.END | Gravity.BOTTOM));
        LinearLayout labels = Views.column(activity);
        labels.setPaddingRelative(dp(activity, 20), dp(activity, 20), dp(activity, 120), dp(activity, 20));
        labels.addView(Views.text(activity, activity.getText(R.string.material), 13, color.jc_on_tonal, true));
        Views.add(labels, Views.heading(activity, activity.getText(title), 32), 4);
        banner.addView(labels, new FrameLayout.LayoutParams(MATCH_PARENT, WRAP_CONTENT, Gravity.CENTER_VERTICAL));

        return banner;
    }

    final LinearLayout section(int title) {
        TextView heading = Views.heading(activity, activity.getText(title), 18);
        Views.pad(heading, 6, 0);
        Views.add(content, heading, 22);
        LinearLayout card = Views.column(activity);
        card.setBackground(Views.shape(activity, color.jc_surface, Views.LARGE));
        Views.pad(card, 16, 16);
        Views.add(content, card, 10);

        return card;
    }

    final ExpressiveSlider slider(LinearLayout card, int title, DoubleConsumer change) {
        LinearLayout row = Views.row(activity);
        Views.weighted(row, Views.text(activity, activity.getText(title), 16, color.jc_ink, false), 0);
        TextView value = Views.text(activity, "", 14, color.jc_primary, true);
        row.addView(value);
        Views.add(card, row, card.getChildCount() == 0 ? 0 : 12);
        ExpressiveSlider slider = new ExpressiveSlider(activity);
        slider.setContentDescription(activity.getText(title));
        NumberFormat percent = NumberFormat.getPercentInstance();
        slider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar bar, int progress, boolean fromUser) {
                double fraction = (double) progress / bar.getMax();
                value.setText(percent.format(fraction));

                if (change != null) change.accept(fraction);
            }

            @Override
            public void onStartTrackingTouch(SeekBar bar) {}

            @Override
            public void onStopTrackingTouch(SeekBar bar) {}
        });
        slider.setProgress(START_PERCENT);
        Views.add(card, slider, 4);

        return slider;
    }

    final void toast(CharSequence message) {
        Toast.makeText(activity, message, Toast.LENGTH_SHORT).show();
    }
}
