/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.progress;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ProgressBar;

import com.alperozturk.justcomponent.R;

abstract class AnimatedIndicator extends View {
    final Path path = new Path();
    final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    final int primary;
    private final ValueAnimator animator = ValueAnimator.ofFloat(0, 1);
    private boolean visible;
    float phase;

    AnimatedIndicator(Context context, long duration) {
        super(context);
        primary = context.getColor(R.color.jc_primary);
        animator.setDuration(duration);
        animator.setRepeatCount(ValueAnimator.INFINITE);
        animator.setInterpolator(new LinearInterpolator());

        animator.addUpdateListener(value -> {
            phase = (float) value.getAnimatedValue();
            invalidate();
        });
    }

    boolean moving() {
        return true;
    }

    @Override
    protected void onMeasure(int widthSpec, int heightSpec) {
        setMeasuredDimension(resolveSize(getSuggestedMinimumWidth(), widthSpec),
                resolveSize(getSuggestedMinimumHeight(), heightSpec));
    }

    final void syncMotion() {
        if (!visible || !moving() || !ValueAnimator.areAnimatorsEnabled()) {
            animator.cancel();
        } else if (!animator.isStarted()) {
            animator.start();
        }

        invalidate();
    }

    @Override
    public void onVisibilityAggregated(boolean isVisible) {
        super.onVisibilityAggregated(isVisible);
        visible = isVisible;

        syncMotion();
    }

    @Override
    protected void onDetachedFromWindow() {
        visible = false;
        animator.cancel();

        super.onDetachedFromWindow();
    }

    @Override
    public CharSequence getAccessibilityClassName() {
        return ProgressBar.class.getName();
    }
}
