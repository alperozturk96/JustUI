/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.widget.ImageButton;

import com.alperozturk.justcomponent.layout.Views;

public final class ExpressiveIconButton extends ImageButton {
    private final ButtonStyle.Surface surface;

    public ExpressiveIconButton(Context context) {
        this(context, 0, null, ButtonStyle.TEXT);
    }

    public ExpressiveIconButton(Context context, int icon, CharSequence description, ButtonStyle style) {
        super(context, null, 0, 0);
        surface = new ButtonStyle.Surface(this, style);
        setImageResource(icon);
        setContentDescription(description);
        setTooltipText(description);
        setScaleType(ScaleType.CENTER_INSIDE);
        Views.pad(this, 12, 12);

        drawableStateChanged();
    }

    @Override
    protected void drawableStateChanged() {
        super.drawableStateChanged();

        if (surface != null) {
            setImageTintList(ColorStateList.valueOf(surface.update()));
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        surface.cancel();

        super.onDetachedFromWindow();
    }
}
