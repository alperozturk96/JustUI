/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui.input;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.widget.Switch;

import com.alperozturk.justui.R;
import com.alperozturk.justui.layout.Views;

import static com.alperozturk.justui.layout.Views.dp;

public final class ExpressiveSwitch extends Switch {
    private static final int TRACK_WIDTH = 52;
    private static final int TRACK_HEIGHT = 32;

    public ExpressiveSwitch(Context context) {
        super(context);
        setShowText(false);
        setSplitTrack(false);
        setSwitchMinWidth(dp(context, TRACK_WIDTH));
        setSwitchPadding(dp(context, Views.MEDIUM));
        setMinHeight(dp(context, Views.TOUCH));
        setTextColor(context.getColor(R.color.justui_ink));
        setTextSize(16);
        setThumbTintList(null);
        setTrackTintList(null);
        setTrackDrawable(states(R.color.justui_primary, R.color.justui_high, false));

        setThumbDrawable(new InsetDrawable(states(R.color.justui_on_primary, R.color.justui_outline, true), dp(context, 4)));
    }

    private StateListDrawable states(int checked, int unchecked, boolean thumb) {
        StateListDrawable states = new StateListDrawable();
        states.addState(new int[]{android.R.attr.state_checked}, part(checked, thumb, true));
        states.addState(new int[]{}, part(unchecked, thumb, false));

        return states;
    }

    private GradientDrawable part(int color, boolean thumb, boolean checked) {
        Context context = getContext();
        GradientDrawable shape = Views.shape(context, color, Views.PILL);
        int size = dp(context, thumb ? 24 : TRACK_HEIGHT);
        shape.setSize(thumb ? size : dp(context, TRACK_WIDTH), size);
        if (!thumb && !checked) {
            shape.setStroke(dp(context, 2), context.getColor(R.color.justui_outline));
        }

        return shape;
    }
}
