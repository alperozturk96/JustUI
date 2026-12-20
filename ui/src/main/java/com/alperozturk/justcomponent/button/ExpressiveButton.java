/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.Layout;
import android.view.Gravity;
import android.widget.Button;

import com.alperozturk.justcomponent.layout.Views;

public final class ExpressiveButton extends Button {
    private final ButtonStyle.Surface surface;
    private int balancedPadding;

    public ExpressiveButton(Context context) {
        this(context, "", ButtonStyle.FILLED);
    }

    public ExpressiveButton(Context context, CharSequence label, ButtonStyle style) {
        super(context, null, 0, 0);
        surface = new ButtonStyle.Surface(this, style);
        setText(label);
        setAllCaps(false);
        setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        setTextSize(style == ButtonStyle.ROW ? 16 : 14);
        setGravity(style == ButtonStyle.ROW ? Gravity.START | Gravity.CENTER_VERTICAL : Gravity.CENTER);
        if (style == ButtonStyle.ROW) {
            setMinHeight(Views.dp(context, Views.FIELD));
        }
        Views.pad(this, 18, 10);

        drawableStateChanged();
    }

    @Override
    protected void onMeasure(int widthSpec, int heightSpec) {
        int left = super.getCompoundPaddingLeft();
        int right = super.getCompoundPaddingRight();
        balancedPadding = 0;
        if (left != right && (getGravity() & Gravity.HORIZONTAL_GRAVITY_MASK) == Gravity.CENTER_HORIZONTAL) {
            int inset = Math.max(left, right);
            float required = 2 * inset + Layout.getDesiredWidth(getText(), getPaint());
            if (MeasureSpec.getMode(widthSpec) == MeasureSpec.UNSPECIFIED || required <= MeasureSpec.getSize(widthSpec)) {
                balancedPadding = inset;
            }
        }

        super.onMeasure(widthSpec, heightSpec);
    }

    @Override
    public int getCompoundPaddingLeft() {
        return Math.max(balancedPadding, super.getCompoundPaddingLeft());
    }

    @Override
    public int getCompoundPaddingRight() {
        return Math.max(balancedPadding, super.getCompoundPaddingRight());
    }

    @Override
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        if (surface == null) return;
        int ink = surface.update();
        setTextColor(ink);

        setCompoundDrawableTintList(ColorStateList.valueOf(ink));
    }

    @Override
    protected void onDetachedFromWindow() {
        surface.cancel();

        super.onDetachedFromWindow();
    }
}
