/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;

import com.alperozturk.justui.Units.Dp;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;

final class Placement {
    record Insets(Dp start, Dp top, Dp end, Dp bottom) {
        Insets(int start, int top, int end, int bottom) {
            this(new Dp(start), new Dp(top), new Dp(end), new Dp(bottom));
        }
    }

    private final View view;
    private final boolean horizontal;
    private final boolean vertical;

    Placement(ViewGroup parent, View view) {
        this.view = view;
        horizontal = parent instanceof LinearLayout line && line.getOrientation() == LinearLayout.HORIZONTAL;
        vertical = parent instanceof LinearLayout && !horizontal;
        int width = vertical || view instanceof LinearLayout && !horizontal ? MATCH_PARENT : WRAP_CONTENT;

        view.setLayoutParams(parent instanceof LinearLayout
                ? new LinearLayout.LayoutParams(width, WRAP_CONTENT)
                : new FrameLayout.LayoutParams(width, WRAP_CONTENT));
    }

    View view() {
        return view;
    }

    static int pixels(Context context, int distance) {
        return Dp.pixels(context, distance);
    }

    private int px(Dp size) {
        return size.pixels(view.getContext());
    }

    private MarginLayoutParams params() {
        return (MarginLayoutParams) view.getLayoutParams();
    }

    private void size(Integer width, Integer height) {
        final var params = params();
        if (width != null) params.width = width;
        if (height != null) params.height = height;
        if (params instanceof LinearLayout.LayoutParams linear) {
            Integer main = horizontal ? width : height;
            if (main != null) {
                linear.weight = main == MATCH_PARENT ? 1 : 0;
                if (linear.weight > 0) {
                    if (horizontal) linear.width = 0;
                    else linear.height = 0;
                }
            }
        }

        view.setLayoutParams(params);
    }

    void width(Dp size) {
        size(px(size), null);
    }

    void height(Dp size) {
        size(null, px(size));
    }

    void frame(Dp width, Dp height) {
        size(px(width), px(height));
    }

    void minHeight(Dp size) {
        if (view instanceof TextView text) text.setMinHeight(px(size));
        else view.setMinimumHeight(px(size));
    }

    void minWidth(Dp width) {
        if (view instanceof TextView text) text.setMinWidth(px(width));
        else view.setMinimumWidth(px(width));
    }

    void elevation(Dp elevation) {
        view.setElevation(px(elevation));
    }

    void fillWidth() {
        size(MATCH_PARENT, null);
    }

    void fillHeight() {
        size(null, MATCH_PARENT);
    }

    void fillSize() {
        size(MATCH_PARENT, MATCH_PARENT);
    }

    void wrapContent() {
        size(WRAP_CONTENT, WRAP_CONTENT);
    }

    void padding(Insets insets) {
        view.setPaddingRelative(px(insets.start()), px(insets.top()), px(insets.end()), px(insets.bottom()));
    }

    void margin(Insets insets) {
        final var params = params();
        params.setMarginStart(px(insets.start()));
        params.topMargin = px(insets.top());
        params.setMarginEnd(px(insets.end()));
        params.bottomMargin = px(insets.bottom());

        view.setLayoutParams(params);
    }

    void marginStart(Dp start) {
        params().setMarginStart(px(start));

        view.setLayoutParams(params());
    }

    void marginTop(Dp top) {
        params().topMargin = px(top);

        view.setLayoutParams(params());
    }

    void marginEnd(Dp end) {
        params().setMarginEnd(px(end));

        view.setLayoutParams(params());
    }

    void marginBottom(Dp bottom) {
        params().bottomMargin = px(bottom);

        view.setLayoutParams(params());
    }

    void align(int gravity) {
        final var params = params();
        if (params instanceof LinearLayout.LayoutParams linear) linear.gravity = gravity;
        else if (params instanceof FrameLayout.LayoutParams frame) frame.gravity = gravity;

        view.setLayoutParams(params);
    }

    void background(int resource) {
        tint(view.getContext().getColor(resource));
    }

    void tint(int argb) {
        if (view.getBackground() == null) view.setBackgroundColor(argb);
        else view.setBackgroundTintList(ColorStateList.valueOf(argb));
    }

    void cornerRadius(Dp size) {
        int radius = px(size);
        view.setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), radius);
            }
        });

        view.setClipToOutline(true);
    }

    void opacity(float value) {
        if (!(value >= 0 && value <= 1)) throw new IllegalArgumentException("Expected opacity in [0, 1]");

        view.setAlpha(value);
    }

    void visible(boolean visible) {
        view.setVisibility(visible ? View.VISIBLE : View.GONE);
    }

    static void spacing(LinearLayout layout, Dp distance) {
        int gap = distance.pixels(layout.getContext());
        final var divider = new GradientDrawable();
        divider.setColor(Color.TRANSPARENT);
        divider.setSize(gap, gap);
        layout.setDividerDrawable(divider);

        layout.setShowDividers(LinearLayout.SHOW_DIVIDER_MIDDLE);
    }

    static void spacer(LinearLayout layout, Dp size) {
        final var context = layout.getContext();
        boolean horizontal = layout.getOrientation() == LinearLayout.HORIZONTAL;
        int length = size == null ? 0 : size.pixels(context);

        layout.addView(new Space(context), new LinearLayout.LayoutParams(
                horizontal ? length : 0, horizontal ? 0 : length, size == null ? 1 : 0));
    }
}
