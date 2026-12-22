/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import com.alperozturk.justui.Units.Sp;

import static com.alperozturk.justui.Placement.pixels;

final class Theme {
    private static final int TOUCH = 48;
    private static final int FIELD = 56;
    private static final int CORNER = 16;
    private static final int INSET = 12;
    private static final int[][] STATES = {
            {-android.R.attr.state_enabled}, {android.R.attr.state_selected}, {}
    };

    private record Palette(int primary, int onPrimary, int tonal, int onTonal,
                           int surface, int onSurface, int outline, int ripple) {}

    private static final Palette LIGHT = new Palette(0xff6750a4, Color.WHITE, 0xffe8def8, 0xff1d192b,
            0xfff3edf7, 0xff1d1b20, 0xff79747e, 0x336750a4);
    private static final Palette DARK = new Palette(0xffd0bcff, 0xff381e72, 0xff4a4458, 0xffe8def8,
            0xff211f26, 0xffe6e0e9, 0xff938f99, 0x33d0bcff);

    private Theme() {}

    private static Palette colors(Context context) {
        int mode = context.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;

        return mode == Configuration.UI_MODE_NIGHT_YES ? DARK : LIGHT;
    }

    private static ColorStateList states(int normal, int selected) {
        int disabled = Color.argb(Math.round(Color.alpha(normal) * 0.38f),
                Color.red(normal), Color.green(normal), Color.blue(normal));

        return new ColorStateList(STATES, new int[]{disabled, selected, normal});
    }

    static Button button(Context context, CharSequence label, ButtonStyle style) {
        final var view = new Button(context, null, 0, 0);
        view.setText(label);
        view.setAllCaps(false);
        view.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        new Sp(style == ButtonStyle.ROW ? 16 : 14).applyTo(view);
        style(view, style);
        int horizontal = pixels(context, 18);
        int vertical = pixels(context, 10);
        view.setPadding(horizontal, vertical, horizontal, vertical);

        return view;
    }

    static void style(Button view, ButtonStyle style) {
        view.setGravity(style == ButtonStyle.ROW ? Gravity.START | Gravity.CENTER_VERTICAL : Gravity.CENTER);
        view.setTextColor(surface(view, style));

        view.setCompoundDrawableTintList(view.getTextColors());
    }

    static ImageButton iconButton(Context context, int image, CharSequence label, ButtonStyle style) {
        final var view = new ImageButton(context, null, 0, 0);
        view.setImageResource(image);
        view.setContentDescription(label);
        view.setTooltipText(label);
        view.setImageTintList(surface(view, style));
        int inset = pixels(context, INSET);
        view.setPadding(inset, inset, inset, inset);

        return view;
    }

    private static ColorStateList surface(View view, ButtonStyle style) {
        final var context = view.getContext();
        final var palette = colors(context);
        int size = style == ButtonStyle.FLOATING || style == ButtonStyle.ROW ? FIELD : TOUCH;
        int fill = switch (style) {
            case FILLED, FLOATING -> palette.primary;
            case TONAL -> palette.tonal;
            case ROW, ELEVATED -> palette.surface;
            case OUTLINED, TEXT -> Color.TRANSPARENT;
        };
        int ink = switch (style) {
            case FILLED, FLOATING -> palette.onPrimary;
            case TONAL -> palette.onTonal;
            case ROW -> palette.onSurface;
            default -> palette.primary;
        };
        int radius = style == ButtonStyle.FLOATING ? CORNER : size / 2;
        final var background = new StateListDrawable();
        int stroke = style == ButtonStyle.OUTLINED ? palette.outline : Color.TRANSPARENT;
        background.addState(new int[]{android.R.attr.state_pressed},
                shape(context, states(fill, palette.primary), INSET, stroke));
        background.addState(new int[]{}, shape(context, states(fill, palette.primary), radius, stroke));
        view.setBackground(new RippleDrawable(ColorStateList.valueOf(palette.ripple), background, null));
        view.setMinimumHeight(pixels(context, size));
        view.setMinimumWidth(pixels(context, size));
        view.setFocusable(true);
        view.setClickable(true);
        view.setElevation(pixels(context, style == ButtonStyle.FLOATING ? 6 : style == ButtonStyle.ELEVATED ? 2 : 0));

        return states(ink, palette.onPrimary);
    }

    private static GradientDrawable shape(Context context, ColorStateList fill, int radius, int stroke) {
        final var shape = new GradientDrawable();
        shape.setColor(fill);
        shape.setCornerRadius(pixels(context, radius));
        if (stroke != Color.TRANSPARENT) shape.setStroke(pixels(context, 1), stroke);

        return shape;
    }

    static <T extends TextView> T field(T view) {
        final var context = view.getContext();
        final var palette = colors(context);
        final var background = new StateListDrawable();
        final var fill = ColorStateList.valueOf(Color.TRANSPARENT);
        background.addState(new int[]{android.R.attr.state_focused}, shape(context, fill, CORNER, palette.primary));
        background.addState(new int[]{}, shape(context, fill, CORNER, palette.outline));
        view.setBackgroundTintList(null);
        view.setBackground(background);
        view.setTextColor(palette.onSurface);
        view.setHintTextColor(palette.outline);
        new Sp(16).applyTo(view);
        view.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
        view.setMinHeight(pixels(context, FIELD));
        int horizontal = pixels(context, CORNER);
        int vertical = pixels(context, INSET);
        view.setPadding(horizontal, vertical, horizontal, vertical);

        return view;
    }

    static void icons(TextView view, int start, int end) {
        view.setCompoundDrawablesRelativeWithIntrinsicBounds(start, 0, end, 0);
        view.setCompoundDrawablePadding(pixels(view.getContext(), 10));

        view.setCompoundDrawableTintList(view.getTextColors());
    }
}
