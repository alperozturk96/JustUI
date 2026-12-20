/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.sample;

import android.app.Activity;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Toast;

import com.alperozturk.justcomponent.input.ExpressiveSlider;
import com.alperozturk.justcomponent.layout.LinearStack;
import com.alperozturk.justcomponent.layout.UI;
import com.alperozturk.justcomponent.layout.Views;

import java.text.NumberFormat;
import java.util.function.DoubleConsumer;

import static com.alperozturk.justcomponent.R.color;

abstract class GalleryPage {
    private static final int START_PERCENT = 60;
    final Activity activity;
    private final LinearStack content;

    GalleryPage(Activity activity) {
        this.activity = activity;

        content = new UI(activity).vertical().padding(16, 12, 16, 28);
    }

    final View build(int title) {
        banner(title);
        populate();

        return wrap(content.scrollable());
    }

    abstract void populate();

    View wrap(View scroll) {
        return scroll;
    }

    private void banner(int title) {
        final var banner = content.stack()
                .background(color.jc_tonal)
                .cornerRadius(28);

        final var art = new ImageView(activity);
        art.setImageResource(R.drawable.banner_art);
        art.setScaleType(ImageView.ScaleType.FIT_END);
        banner.add(art)
                .frame(134, 108)
                .align(Gravity.END | Gravity.BOTTOM);

        final var labels = banner.vertical()
                .fillWidth()
                .align(Gravity.CENTER_VERTICAL)
                .padding(20, 20, 120, 20)
                .spacing(4);
        labels.add(Views.text(activity, activity.getText(R.string.material), 13, color.jc_on_tonal, true));

        labels.add(Views.heading(activity, activity.getText(title), 32));
    }

    final LinearStack section(int title) {
        content.add(Views.heading(activity, activity.getText(title), 18))
                .padding(6, 0)
                .marginTop(22);

        return content.vertical()
                .marginTop(10)
                .background(color.jc_surface)
                .cornerRadius(Views.LARGE)
                .padding(16);
    }

    final ExpressiveSlider slider(LinearStack card, int title, DoubleConsumer change) {
        final var row = card.horizontal();
        final var value = Views.text(activity, "", 14, color.jc_primary, true);
        row.add(Views.text(activity, activity.getText(title), 16, color.jc_ink, false));
        row.spacer();
        row.add(value);

        final var slider = new ExpressiveSlider(activity);
        slider.setContentDescription(activity.getText(title));
        final var percent = NumberFormat.getPercentInstance();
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
        card.add(slider).marginTop(4);

        return slider;
    }

    final void toast(CharSequence message) {
        Toast.makeText(activity, message, Toast.LENGTH_SHORT).show();
    }
}
