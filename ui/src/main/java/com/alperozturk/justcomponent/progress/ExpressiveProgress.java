/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.progress;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeInfo.RangeInfo;
import android.os.Build;

import com.alperozturk.justcomponent.R;

import static com.alperozturk.justcomponent.layout.Views.dp;

public final class ExpressiveProgress extends AnimatedIndicator {
    private static final long CYCLE_MS = 1500;
    private final float wavelength;
    private final float amplitude;
    private final float inset;
    private final int track;
    private boolean indeterminate = true;
    private float fraction;

    public ExpressiveProgress(Context context) {
        super(context, CYCLE_MS);
        track = context.getColor(R.color.jc_high);
        amplitude = dp(context, 3);
        wavelength = dp(context, 28);
        inset = dp(context, 2);
        paint.setStrokeWidth(2 * inset);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        setMinimumWidth(dp(context, 96));

        setMinimumHeight(dp(context, 24));
    }

    public void setProgress(float fraction) {
        if (!Float.isFinite(fraction)) throw new IllegalArgumentException("Invalid progress");
        this.fraction = Math.clamp(fraction, 0, 1);

        setIndeterminate(false);
    }

    public void setIndeterminate(boolean indeterminate) {
        this.indeterminate = indeterminate;

        syncMotion();
    }

    @Override
    boolean moving() {
        return indeterminate;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        int saved = canvas.save();
        float length = getWidth() - 2 * inset;
        canvas.translate(inset, getHeight() / 2f);
        if (getLayoutDirection() == LAYOUT_DIRECTION_RTL) {
            canvas.scale(-1, 1, length / 2, 0);
        }
        float start = indeterminate ? (float) (length * 0.32 * (1 - Math.cos(2 * Math.PI * phase))) : 0;
        float end = indeterminate ? start + length * 0.36f : length * fraction;
        paint.setColor(track);
        if (start > 4 * inset) canvas.drawLine(0, 0, start - 4 * inset, 0, paint);
        if (end < length - 4 * inset) canvas.drawLine(end + 4 * inset, 0, length, 0, paint);
        if (end > start) wave(canvas, start, end);

        canvas.restoreToCount(saved);
    }

    private void wave(Canvas canvas, float start, float end) {
        paint.setColor(primary);
        path.rewind();
        float step = wavelength / 20;
        for (float x = start; x < end + step; x += step) {
            float point = Math.min(x, end);
            float y = amplitude * (float) Math.sin(2 * Math.PI * (point / wavelength - phase));
            if (x == start) path.moveTo(point, y);
            else path.lineTo(point, y);
        }

        canvas.drawPath(path, paint);
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
        if (indeterminate) return;
        int type = RangeInfo.RANGE_TYPE_PERCENT;

        info.setRangeInfo(Build.VERSION.SDK_INT >= Build.VERSION_CODES.R
                ? new RangeInfo(type, 0, 1, fraction)
                : RangeInfo.obtain(type, 0, 1, fraction));
    }
}
