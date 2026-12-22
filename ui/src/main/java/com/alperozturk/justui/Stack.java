/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui;

import android.view.Gravity;
import android.widget.LinearLayout;

import com.alperozturk.justui.Units.Dp;

public abstract class Stack<S extends Stack<S>> extends Group<LinearLayout, S> {
    protected Stack(int orientation) {
        super(context -> {
            final var layout = new LinearLayout(context);
            layout.setOrientation(orientation);
            if (orientation == LinearLayout.HORIZONTAL) {
                layout.setBaselineAligned(false);
                layout.setGravity(Gravity.CENTER_VERTICAL);
            }

            return layout;
        });
    }

    public final S spacing(int gap) {
        final var distance = new Dp(gap);

        return configure(stack -> Placement.spacing(stack, distance));
    }

    public final S alignment(int gravity) {
        return configure(stack -> stack.setGravity(gravity));
    }

    public final S centerContent() {
        return alignment(Gravity.CENTER);
    }

    public final S spacer() {
        return configure(stack -> Placement.spacer(stack, null));
    }

    public final S spacer(int size) {
        final var length = new Dp(size);

        return configure(stack -> Placement.spacer(stack, length));
    }
}
