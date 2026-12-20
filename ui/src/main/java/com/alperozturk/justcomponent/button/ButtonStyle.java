/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.button;

import android.R.color;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

import com.alperozturk.justcomponent.R;
import com.alperozturk.justcomponent.layout.Views;

import static com.alperozturk.justcomponent.layout.Views.dp;

public enum ButtonStyle {
    FILLED(R.color.jc_primary, R.color.jc_on_primary),
    TONAL(R.color.jc_tonal, R.color.jc_on_tonal),
    OUTLINED(color.transparent, R.color.jc_primary),
    TEXT(color.transparent, R.color.jc_primary),
    ELEVATED(R.color.jc_surface, R.color.jc_primary),
    ROW(R.color.jc_container, R.color.jc_ink),
    FLOATING(R.color.jc_primary, R.color.jc_on_primary);

    private final int fill;
    private final int ink;

    ButtonStyle(int fill, int ink) {
        this.fill = fill;

        this.ink = ink;
    }

    static final class Surface {
        private static final int OPAQUE = 255;
        private final View view;
        private final ButtonStyle style;
        private final GradientDrawable background;
        private final GradientDrawable mask;
        private final int radius;
        private ValueAnimator motion;

        Surface(View view, ButtonStyle style) {
            this.view = view;
            this.style = style;
            Context context = view.getContext();
            int size = style == FLOATING ? Views.FIELD : Views.TOUCH;
            radius = dp(context, style == FLOATING ? Views.MEDIUM : (float) size / 2);
            background = new GradientDrawable();
            mask = Views.shape(context, color.white, 0);
            round(radius);
            view.setStateListAnimator(null);
            view.setMinimumHeight(dp(context, size));
            view.setMinimumWidth(dp(context, size));
            view.setElevation(dp(context, style == FLOATING ? 6 : style == ELEVATED ? 2 : 0));
            view.setFocusable(true);
            view.setClickable(true);

            view.setBackground(new RippleDrawable(context.getColorStateList(R.color.jc_ripple), background, mask));
        }

        int update() {
            Context context = view.getContext();
            ButtonStyle active = view.isSelected() ? FILLED : style;
            background.setColor(context.getColor(active.fill));
            background.setStroke(active == OUTLINED ? dp(context, 1) : 0, context.getColor(R.color.jc_outline));
            float opacity = view.isEnabled() ? 1f : Views.DISABLED_ALPHA;
            background.setAlpha(Math.round(OPAQUE * opacity));
            animate(view.isPressed() ? dp(context, 10) : radius);
            int ink = context.getColor(active.ink);

            return Color.argb(Math.round(Color.alpha(ink) * opacity), Color.red(ink), Color.green(ink), Color.blue(ink));
        }

        private void animate(int target) {
            cancel();
            float start = background.getCornerRadius();
            if (start == target || !view.isShown() || !ValueAnimator.areAnimatorsEnabled()) {
                round(target);
                return;
            }
            motion = ValueAnimator.ofFloat(start, target);
            motion.setInterpolator(new DecelerateInterpolator());
            motion.setDuration(Views.MOTION_MS);
            motion.addUpdateListener(value -> round((float) value.getAnimatedValue()));

            motion.start();
        }

        private void round(float radius) {
            background.setCornerRadius(radius);

            mask.setCornerRadius(radius);
        }

        void cancel() {
            if (motion != null) {
                motion.cancel();
                motion = null;
            }
        }
    }
}
