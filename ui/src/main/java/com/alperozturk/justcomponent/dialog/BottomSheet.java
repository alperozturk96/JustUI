/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.dialog;

import android.app.Activity;
import android.content.Context;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;

import com.alperozturk.justcomponent.R;
import com.alperozturk.justcomponent.layout.Views;

import static com.alperozturk.justcomponent.layout.Views.dp;

import java.util.Objects;

public final class BottomSheet extends ExpressiveDialog {
    private boolean cancelable = true;

    public BottomSheet(Activity activity, CharSequence title) {
        super(activity, title, true);

        addGrip(new Grip(activity));
    }

    @Override
    public void setCancelable(boolean flag) {
        cancelable = flag;

        super.setCancelable(flag);
    }

    @Override
    public void cancel() {
        if (cancelable) super.cancel();
    }

    private final class Grip extends FrameLayout {
        private final int slop;
        private float startY;

        Grip(Context context) {
            super(context);
            slop = ViewConfiguration.get(context).getScaledTouchSlop();
            setContentDescription(context.getText(android.R.string.cancel));
            setClickable(true);
            View handle = new View(context);
            handle.setBackground(Views.shape(context, R.color.jc_outline, Views.PILL));

            addView(handle, new LayoutParams(dp(context, 36), dp(context, 4), Gravity.CENTER));
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            if (!cancelable) return false;
            View panel = Objects.requireNonNull(getWindow()).getDecorView();
            switch (event.getActionMasked()) {
                case MotionEvent.ACTION_DOWN -> {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    panel.animate().cancel();
                    startY = event.getRawY() - panel.getTranslationY();
                }
                case MotionEvent.ACTION_MOVE -> panel.setTranslationY(Math.max(0, event.getRawY() - startY));
                case MotionEvent.ACTION_CANCEL, MotionEvent.ACTION_UP -> {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    float distance = event.getRawY() - startY;
                    if (event.getActionMasked() == MotionEvent.ACTION_UP
                            && (Math.abs(distance) < slop || distance >= dp(getContext(), Views.TOUCH))) {
                        panel.setTranslationY(0);
                        return performClick();
                    }
                    panel.animate().translationY(0).setDuration(Views.MOTION_MS).start();
                }
                default -> { }
            }

            return true;
        }

        @Override
        public boolean performClick() {
            super.performClick();
            cancel();

            return true;
        }
    }
}
