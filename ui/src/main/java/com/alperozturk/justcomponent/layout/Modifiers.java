/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.layout;

import android.graphics.Outline;
import android.view.Gravity;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.TextView;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.alperozturk.justcomponent.layout.Placement.dimension;

interface Modifiers<S> {
    View view();

    S self();

    default S padding(int all) {
        return padding(all, all);
    }

    default S padding(int horizontal, int vertical) {
        return padding(horizontal, vertical, horizontal, vertical);
    }

    default S padding(int start, int top, int end, int bottom) {
        view().setPaddingRelative(px(start), px(top), px(end), px(bottom));

        return self();
    }

    default S margin(int all) {
        return margin(all, all);
    }

    default S margin(int horizontal, int vertical) {
        return margin(horizontal, vertical, horizontal, vertical);
    }

    default S margin(int start, int top, int end, int bottom) {
        final var params = Placement.margins(view());
        params.setMarginStart(px(start));
        params.topMargin = px(top);
        params.setMarginEnd(px(end));
        params.bottomMargin = px(bottom);
        view().setLayoutParams(params);

        return self();
    }

    default S marginTop(int top) {
        final var params = Placement.margins(view());
        params.topMargin = px(top);
        view().setLayoutParams(params);

        return self();
    }

    default S marginBottom(int bottom) {
        final var params = Placement.margins(view());
        params.bottomMargin = px(bottom);
        view().setLayoutParams(params);

        return self();
    }

    default S marginStart(int start) {
        final var params = Placement.margins(view());
        params.setMarginStart(px(start));
        view().setLayoutParams(params);

        return self();
    }

    default S marginEnd(int end) {
        final var params = Placement.margins(view());
        params.setMarginEnd(px(end));
        view().setLayoutParams(params);

        return self();
    }

    default S frame(int width, int height) {
        return size(dimension(view(), width), dimension(view(), height));
    }

    default S width(int width) {
        return size(dimension(view(), width), null);
    }

    default S height(int height) {
        return size(null, dimension(view(), height));
    }

    default S minHeight(int height) {
        int pixels = dimension(view(), height);
        if (view() instanceof TextView text) text.setMinHeight(pixels);
        else view().setMinimumHeight(pixels);

        return self();
    }

    default S fillWidth() {
        return size(MATCH_PARENT, null);
    }

    default S fillHeight() {
        return size(null, MATCH_PARENT);
    }

    default S fillSize() {
        return size(MATCH_PARENT, MATCH_PARENT);
    }

    default S wrapContent() {
        return size(WRAP_CONTENT, WRAP_CONTENT);
    }

    default S center() {
        return align(Gravity.CENTER);
    }

    default S centerVertically() {
        return align(Gravity.CENTER_VERTICAL);
    }

    default S centerHorizontally() {
        return align(Gravity.CENTER_HORIZONTAL);
    }

    default S alignStart() {
        return align(Gravity.START);
    }

    default S alignEnd() {
        return align(Gravity.END);
    }

    default S align(int gravity) {
        Placement.align(view(), gravity);

        return self();
    }

    default S background(int colorRes) {
        final var view = view();
        if (view.getBackground() == null) {
            view.setBackgroundColor(view.getContext().getColor(colorRes));
        } else {
            view.setBackgroundTintList(view.getContext().getColorStateList(colorRes));
        }

        return self();
    }

    default S cornerRadius(int radius) {
        int pixels = dimension(view(), radius);
        view().setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), pixels);
            }
        });
        view().setClipToOutline(true);

        return self();
    }

    default S opacity(float opacity) {
        if (!(opacity >= 0f && opacity <= 1f)) throw new IllegalArgumentException("Opacity must be between 0 and 1");
        view().setAlpha(opacity);

        return self();
    }

    default S visible(boolean visible) {
        view().setVisibility(visible ? View.VISIBLE : View.GONE);

        return self();
    }

    default S enabled(boolean enabled) {
        view().setEnabled(enabled);

        return self();
    }

    default S onClick(Runnable action) {
        return onClick(_ -> action.run());
    }

    default S onClick(View.OnClickListener action) {
        view().setOnClickListener(action);

        return self();
    }

    private int px(int value) {
        return Views.dp(view().getContext(), value);
    }

    private S size(Integer width, Integer height) {
        Placement.size(view(), width, height);

        return self();
    }
}
