/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.refresh;

import android.content.Context;
import android.os.Bundle;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;

import com.alperozturk.justcomponent.R;
import com.alperozturk.justcomponent.layout.Views;
import com.alperozturk.justcomponent.progress.ExpressiveLoadingIndicator;

import static com.alperozturk.justcomponent.layout.Views.dp;

public final class ExpressiveRefreshLayout extends FrameLayout {
    private final ExpressiveLoadingIndicator spinner;
    private final int slop;
    private final int threshold;
    private View target;
    private Runnable refresh;
    private float startX;
    private float startY;
    private boolean tracking;
    private boolean refreshing;

    public ExpressiveRefreshLayout(Context context) {
        super(context);
        slop = ViewConfiguration.get(context).getScaledTouchSlop();
        threshold = dp(context, 88);
        setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_YES);
        spinner = new ExpressiveLoadingIndicator(context);
        spinner.setBackground(Views.shape(context, R.color.jc_surface, Views.PILL));
        spinner.setElevation(dp(context, 4));
        spinner.setContentDescription(context.getText(R.string.jc_refreshing));
        spinner.setVisibility(GONE);
        Views.pad(spinner, 8, 8);
        int size = dp(context, Views.TOUCH);

        addView(spinner, new LayoutParams(size, size, Gravity.TOP | Gravity.CENTER_HORIZONTAL));
    }

    public ExpressiveRefreshLayout(Context context, View content, Runnable refresh) {
        this(context);

        setContent(content, refresh);
    }

    public void setContent(View content, Runnable refresh) {
        if (target != null) removeView(target);
        target = content;
        this.refresh = refresh;

        addView(content, 0, new LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT));
    }

    public boolean isRefreshing() {
        return refreshing;
    }

    public void setRefreshing(boolean value) {
        refreshing = value;
        tracking = false;
        spinner.animate().cancel();
        if (value) {
            spinner.setVisibility(VISIBLE);
            spinner.animate().translationY(dp(getContext(), 12)).setDuration(Views.MOTION_MS).start();
            return;
        }

        spinner.animate().translationY(-spinner.getHeight()).setDuration(Views.MOTION_MS)
                .withEndAction(() -> spinner.setVisibility(GONE)).start();
    }

    private boolean available() {
        return isEnabled() && !refreshing && target != null && refresh != null;
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent event) {
        if (!available()) return false;
        switch (event.getActionMasked()) {
            case MotionEvent.ACTION_DOWN -> {
                tracking = !target.canScrollVertically(-1);
                startX = event.getX();
                startY = event.getY();
            }
            case MotionEvent.ACTION_MOVE -> {
                float dy = event.getY() - startY;
                if (Math.abs(event.getX() - startX) > slop || dy < -slop || target.canScrollVertically(-1)) {
                    tracking = false;
                }
                return tracking && dy > slop;
            }
            default -> tracking = false;
        }

        return false;
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (!tracking || !available()) return false;
        float distance = event.getY() - startY;
        switch (event.getActionMasked()) {
            case MotionEvent.ACTION_MOVE -> {
                spinner.animate().cancel();
                spinner.setVisibility(VISIBLE);
                float pull = Math.clamp(distance / threshold, 0, 1.25f);
                spinner.setTranslationY(dp(getContext(), 60) * pull - dp(getContext(), Views.TOUCH));
            }
            case MotionEvent.ACTION_UP -> {
                if (distance >= threshold) performClick();
                else setRefreshing(false);
            }
            case MotionEvent.ACTION_POINTER_DOWN, MotionEvent.ACTION_CANCEL -> setRefreshing(false);
        }

        return true;
    }

    @Override
    public boolean performClick() {
        if (!available()) return false;
        super.performClick();
        setRefreshing(true);
        refresh.run();

        return true;
    }

    @Override
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);

        if (available()) {
            info.addAction(new AccessibilityNodeInfo.AccessibilityAction(
                    AccessibilityNodeInfo.ACTION_CLICK, getContext().getText(R.string.jc_refresh)));
        }
    }

    @Override
    public boolean performAccessibilityAction(int action, Bundle arguments) {
        if (action == AccessibilityNodeInfo.ACTION_CLICK) return performClick();

        return super.performAccessibilityAction(action, arguments);
    }
}
