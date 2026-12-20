/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.layout;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.alperozturk.justcomponent.R;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;

public final class Views {
    public static final int TOUCH = 48;
    public static final int FIELD = 56;
    public static final int MEDIUM = 16;
    public static final int LARGE = 24;
    public static final int PILL = 100;
    public static final long MOTION_MS = 200;
    public static final float DISABLED_ALPHA = 0.38f;

    private Views() {}

    public static int dp(Context context, float value) {
        return Math.round(context.getResources().getDisplayMetrics().density * value);
    }

    public static void pad(View view, int horizontal, int vertical) {
        int x = dp(view.getContext(), horizontal);
        int y = dp(view.getContext(), vertical);

        view.setPadding(x, y, x, y);
    }

    public static LinearLayout column(Context context) {
        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);

        return layout;
    }

    public static LinearLayout row(Context context) {
        LinearLayout layout = new LinearLayout(context);
        layout.setGravity(Gravity.CENTER_VERTICAL);

        return layout;
    }

    public static void add(LinearLayout column, View child, int gap) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(MATCH_PARENT, WRAP_CONTENT);
        params.topMargin = dp(column.getContext(), gap);

        column.addView(child, params);
    }

    public static void weighted(LinearLayout row, View child, int gap) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, WRAP_CONTENT, 1);
        params.setMarginStart(dp(row.getContext(), gap));

        row.addView(child, params);
    }

    public static GradientDrawable shape(Context context, int colorRes, int radius) {
        GradientDrawable background = new GradientDrawable();
        background.setColor(context.getColor(colorRes));
        background.setCornerRadius(dp(context, radius));

        return background;
    }

    public static RippleDrawable ripple(Context context, Drawable background) {
        return new RippleDrawable(context.getColorStateList(R.color.jc_ripple), background,
                shape(context, android.R.color.white, MEDIUM));
    }

    public static TextView text(Context context, CharSequence label, int sp, int colorRes, boolean medium) {
        TextView text = new TextView(context);
        text.setText(label);
        text.setTextSize(sp);
        text.setTextColor(context.getColor(colorRes));
        if (medium) {
            text.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        }

        return text;
    }

    public static TextView heading(Context context, CharSequence label, int sp) {
        TextView text = text(context, label, sp, R.color.jc_ink, true);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            text.setAccessibilityHeading(true);
        }

        return text;
    }

    public static void icons(TextView view, int start, int end) {
        view.setCompoundDrawablesRelativeWithIntrinsicBounds(start, 0, end, 0);
        view.setCompoundDrawablePadding(dp(view.getContext(), 10));

        view.setCompoundDrawableTintList(ColorStateList.valueOf(view.getCurrentTextColor()));
    }
}
