/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.progress;

import android.content.Context;
import android.graphics.Canvas;

import com.alperozturk.justcomponent.layout.Views;

public final class ExpressiveLoadingIndicator extends AnimatedIndicator {
    private static final long CYCLE_MS = 3200;
    private static final int SAMPLES = 120;
    private static final double TURN = 2 * Math.PI;

    public ExpressiveLoadingIndicator(Context context) {
        super(context, CYCLE_MS);
        paint.setColor(primary);
        setMinimumWidth(Views.dp(context, Views.TOUCH));

        setMinimumHeight(Views.dp(context, Views.TOUCH));
    }

    @Override
    protected void onDraw(Canvas canvas) {
        int width = getWidth() - getPaddingLeft() - getPaddingRight();
        int height = getHeight() - getPaddingTop() - getPaddingBottom();
        float radius = Math.min(width, height) / 2f;
        int saved = canvas.save();
        canvas.translate(getPaddingLeft() + width / 2f, getPaddingTop() + height / 2f);
        canvas.rotate(360 * phase);
        double blend = (1 - Math.cos(TURN * phase)) / 2;
        path.rewind();
        for (int i = 0; i < SAMPLES; i++) {
            double angle = TURN * i / SAMPLES;
            double petals = (1 - blend) * Math.cos(5 * angle) + blend * Math.cos(8 * angle);
            double distance = radius * (0.84 + 0.13 * petals);
            float x = (float) (distance * Math.cos(angle));
            float y = (float) (distance * Math.sin(angle));
            if (i == 0) path.moveTo(x, y);
            else path.lineTo(x, y);
        }
        path.close();
        canvas.drawPath(path, paint);

        canvas.restoreToCount(saved);
    }
}
