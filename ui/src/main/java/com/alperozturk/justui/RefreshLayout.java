/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui;

import android.content.Context;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;

public final class RefreshLayout extends FrameLayout {
    private static final int PULL_DISTANCE = 72;
    private final ScrollView scroll;
    private final ProgressBar indicator;
    private final int slop;
    private final int threshold;
    private final Runnable refresh;
    private float startX;
    private float startY;
    private boolean tracking;
    private boolean refreshing;

    RefreshLayout(Context context, View content, Runnable refresh) {
        super(context);
        this.refresh = refresh;
        threshold = Placement.pixels(context, PULL_DISTANCE);
        slop = ViewConfiguration.get(context).getScaledTouchSlop();
        scroll = new ScrollView(context);
        scroll.setFillViewport(true);
        scroll.addView(content);
        addView(scroll, LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT);
        indicator = new ProgressBar(context);
        indicator.setVisibility(GONE);
        addView(indicator, new LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT,
                Gravity.TOP | Gravity.CENTER_HORIZONTAL));

        setClickable(true);
    }

    public void refreshing(boolean active) {
        refreshing = active;
        indicator.setAlpha(1);

        indicator.setVisibility(active ? VISIBLE : GONE);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent event) {
        if (refreshing || !isEnabled()) return false;
        switch (event.getActionMasked()) {
            case MotionEvent.ACTION_DOWN -> {
                tracking = !scroll.canScrollVertically(-1);
                startX = event.getX();
                startY = event.getY();
            }
            case MotionEvent.ACTION_MOVE -> {
                float dy = event.getY() - startY;
                float dx = Math.abs(event.getX() - startX);
                if (dy < -slop || dx > slop && dx > dy || scroll.canScrollVertically(-1)) tracking = false;
                return tracking && dy > slop;
            }
            case MotionEvent.ACTION_POINTER_DOWN, MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> tracking = false;
            default -> {}
        }

        return false;
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (!tracking || refreshing || !isEnabled()) return false;
        float progress = Math.max(0, Math.min(1, (event.getY() - startY) / threshold));
        switch (event.getActionMasked()) {
            case MotionEvent.ACTION_MOVE -> {
                indicator.setAlpha(progress);
                indicator.setVisibility(VISIBLE);
            }
            case MotionEvent.ACTION_UP -> {
                tracking = false;
                if (progress >= 1) return performClick();
                refreshing(false);
            }
            case MotionEvent.ACTION_CANCEL, MotionEvent.ACTION_POINTER_DOWN -> {
                tracking = false;
                refreshing(false);
            }
            default -> {}
        }

        return true;
    }

    @Override
    public boolean performClick() {
        if (refreshing || !isEnabled()) return false;
        super.performClick();
        refreshing(true);
        refresh.run();

        return true;
    }
}
