/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.input;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.Gravity;
import android.widget.TextView;

import com.alperozturk.justcomponent.R;
import com.alperozturk.justcomponent.layout.Views;

final class Fields {
    private Fields() {}

    static void style(TextView field, boolean clickable, boolean error) {
        Context context = field.getContext();
        field.setTextSize(16);
        field.setMinHeight(Views.dp(context, Views.FIELD));
        field.setGravity(Gravity.CENTER_VERTICAL | Gravity.START);
        field.setTextColor(context.getColor(R.color.jc_ink));
        field.setHintTextColor(context.getColor(R.color.jc_muted));
        field.setBackgroundTintList(null);
        StateListDrawable outline = new StateListDrawable();
        outline.addState(new int[]{android.R.attr.state_focused}, border(context, true, error));
        outline.addState(new int[]{}, border(context, false, error));
        field.setBackground(clickable ? Views.ripple(context, outline) : outline);

        Views.pad(field, Views.MEDIUM, 12);
    }

    private static GradientDrawable border(Context context, boolean focused, boolean error) {
        GradientDrawable surface = Views.shape(context, R.color.jc_surface, Views.MEDIUM);
        int color = error ? R.color.jc_error : focused ? R.color.jc_primary : R.color.jc_outline;
        surface.setStroke(Views.dp(context, focused ? 2 : 1), context.getColor(color));

        return surface;
    }
}
