/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.input;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.SeekBar;

import com.alperozturk.justcomponent.R;
import com.alperozturk.justcomponent.layout.Views;

import static com.alperozturk.justcomponent.layout.Views.dp;

public final class ExpressiveSlider extends SeekBar {
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final float trackRadius;
    private final float handleRadius;
    private final float gap;
    private final float stopRadius;
    private int intervals;
    private int active;
    private int inactive;

    public ExpressiveSlider(Context context) {
        super(context);
        trackRadius = dp(context, 7);
        handleRadius = dp(context, 2);
        gap = dp(context, 6);
        stopRadius = dp(context, 2);
        setThumb(null);
        setProgressDrawable(null);
        setMinimumHeight(dp(context, Views.TOUCH));
        Views.pad(this, 10, 0);

        setColors(context.getColor(R.color.jc_primary), context.getColor(R.color.jc_tonal));
    }

    public void setColors(int active, int inactive) {
        this.active = active;
        this.inactive = inactive;

        invalidate();
    }

    public void setIntervals(int intervals) {
        if (intervals < 0) throw new IllegalArgumentException("Negative interval count");
        this.intervals = intervals;

        invalidate();
    }

    @Override
    protected synchronized void onMeasure(int widthSpec, int heightSpec) {
        int width = dp(getContext(), 160) + getPaddingLeft() + getPaddingRight();

        setMeasuredDimension(resolveSize(width, widthSpec), resolveSize(getSuggestedMinimumHeight(), heightSpec));
    }

    @Override
    protected synchronized void onDraw(Canvas canvas) {
        float width = getWidth() - getPaddingLeft() - getPaddingRight();
        if (width <= 0) return;
        float range = (float) getMax() - getMin();
        float handle = range == 0 ? 0 : width * (getProgress() - getMin()) / range;
        int saved = canvas.save();
        canvas.translate(getPaddingLeft(), getHeight() / 2f);
        if (getLayoutDirection() == LAYOUT_DIRECTION_RTL) {
            canvas.scale(-1, 1, width / 2, 0);
        }
        track(canvas, 0, handle - gap, active);
        track(canvas, handle + gap, width, inactive);
        if (intervals > 0) {
            drawStops(canvas, width, handle);
        }
        paint.setColor(active);
        float height = dp(getContext(), isPressed() ? 16 : 20);
        canvas.drawRoundRect(handle - handleRadius, -height, handle + handleRadius, height,
                handleRadius, handleRadius, paint);

        canvas.restoreToCount(saved);
    }

    private void track(Canvas canvas, float left, float right, int color) {
        if (right <= left) return;
        paint.setColor(color);

        canvas.drawRoundRect(left, -trackRadius, right, trackRadius, trackRadius, trackRadius, paint);
    }

    private void drawStops(Canvas canvas, float width, float handle) {
        int count = Math.min(intervals, (int) (width / gap));
        if (count < 1) return;

        for (int i = 0; i <= count; i++) {
            float x = trackRadius + (width - 2 * trackRadius) * i / count;
            if (Math.abs(x - handle) < gap + stopRadius) continue;
            paint.setColor(x < handle ? inactive : active);
            canvas.drawCircle(x, 0, stopRadius, paint);
        }
    }
}
