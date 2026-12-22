/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.widget.TextView;

import com.alperozturk.justui.Units.Sp;

import java.util.function.Function;

public abstract class TextElement<V extends TextView, S extends TextElement<V, S>> extends Element<V, S> {
    private boolean customSize;
    private boolean customColor;

    protected TextElement(Function<Context, V> factory) {
        super(factory);
    }

    public final S text(CharSequence text) {
        return configure(view -> view.setText(text));
    }

    public final S text(int resource) {
        return configure(view -> view.setText(resource));
    }

    public final S textSize(Sp size) {
        customSize = true;

        return configure(view -> view.setTextSize(TypedValue.COMPLEX_UNIT_SP, size.value()));
    }

    public final S textColor(int colorResource) {
        customColor = true;

        return configure(view -> view.setTextColor(view.getContext().getColor(colorResource)));
    }

    @Override
    void inheritSize(Sp size) {
        if (!customSize) configure(view -> view.setTextSize(TypedValue.COMPLEX_UNIT_SP, size.value()));
    }

    @Override
    void inheritColor(int color) {
        if (!customColor) configure(view -> view.setTextColor(view.getContext().getColor(color)));
    }

    public final S font(Typeface typeface) {
        return configure(view -> view.setTypeface(typeface));
    }

    public final S bold() {
        return configure(view -> view.setTypeface(view.getTypeface(), view.getTypeface() == null
                ? Typeface.BOLD : view.getTypeface().getStyle() | Typeface.BOLD));
    }

    public final S italic() {
        return configure(view -> view.setTypeface(view.getTypeface(), view.getTypeface() == null
                ? Typeface.ITALIC : view.getTypeface().getStyle() | Typeface.ITALIC));
    }

    public final S textAlignment(int gravity) {
        return configure(view -> view.setGravity(gravity));
    }

    public final S centerText() {
        return textAlignment(Gravity.CENTER);
    }

    public final S lineLimit(int lines) {
        if (lines < 1) throw new IllegalArgumentException("Expected a positive line limit");

        return configure(view -> {
            view.setMaxLines(lines);

            view.setEllipsize(TextUtils.TruncateAt.END);
        });
    }

    public final S letterSpacing(float em) {
        return configure(view -> view.setLetterSpacing(em));
    }

    public final S lineSpacing(float multiplier) {
        return configure(view -> view.setLineSpacing(0, multiplier));
    }

    public final S underline() {
        return configure(view -> view.setPaintFlags(view.getPaintFlags() | android.graphics.Paint.UNDERLINE_TEXT_FLAG));
    }

    public final S strikethrough() {
        return configure(view -> view.setPaintFlags(view.getPaintFlags() | android.graphics.Paint.STRIKE_THRU_TEXT_FLAG));
    }

    public final S icons(int start, int end) {
        return configure(view -> Theme.icons(view, start, end));
    }
}
