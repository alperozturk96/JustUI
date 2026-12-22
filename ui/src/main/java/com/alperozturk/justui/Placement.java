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

    static int pixels(Context context, int dp) {
        return Math.round(context.getResources().getDisplayMetrics().density * dp);
    }

    private int px(int dp) {
        return pixels(view.getContext(), dp);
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

    void width(int dp) {
        size(px(dp), null);
    }

    void height(int dp) {
        size(null, px(dp));
    }

    void frame(int width, int height) {
        size(px(width), px(height));
    }

    void minHeight(int dp) {
        if (view instanceof TextView text) text.setMinHeight(px(dp));
        else view.setMinimumHeight(px(dp));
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

    void padding(int start, int top, int end, int bottom) {
        view.setPaddingRelative(px(start), px(top), px(end), px(bottom));
    }

    void margin(int all) {
        margin(all, all);
    }

    void margin(int horizontal, int vertical) {
        margin(horizontal, vertical, horizontal, vertical);
    }

    void margin(int start, int top, int end, int bottom) {
        final var params = params();
        params.setMarginStart(px(start));
        params.topMargin = px(top);
        params.setMarginEnd(px(end));
        params.bottomMargin = px(bottom);

        view.setLayoutParams(params);
    }

    void marginStart(int start) {
        params().setMarginStart(px(start));

        view.setLayoutParams(params());
    }

    void marginTop(int top) {
        params().topMargin = px(top);

        view.setLayoutParams(params());
    }

    void marginEnd(int end) {
        params().setMarginEnd(px(end));

        view.setLayoutParams(params());
    }

    void marginBottom(int bottom) {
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

    void cornerRadius(int dp) {
        int radius = px(dp);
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

    static void spacing(LinearLayout layout, int dp) {
        int gap = pixels(layout.getContext(), dp);
        final var divider = new GradientDrawable();
        divider.setColor(Color.TRANSPARENT);
        divider.setSize(gap, gap);
        layout.setDividerDrawable(divider);

        layout.setShowDividers(LinearLayout.SHOW_DIVIDER_MIDDLE);
    }

    static void spacer(LinearLayout layout, Dp size) {
        final var context = layout.getContext();
        boolean horizontal = layout.getOrientation() == LinearLayout.HORIZONTAL;
        int length = size == null ? 0 : pixels(context, size.value());

        layout.addView(new Space(context), new LinearLayout.LayoutParams(
                horizontal ? length : 0, horizontal ? 0 : length, size == null ? 1 : 0));
    }
}
