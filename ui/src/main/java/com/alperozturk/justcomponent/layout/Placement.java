/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.layout;

import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.alperozturk.justcomponent.layout.Views.dp;

final class Placement {
    private Placement() {}

    static int dimension(View view, int size) {
        if (size < 0) throw new IllegalArgumentException("Size must be nonnegative");

        return dp(view.getContext(), size);
    }

    private static ViewGroup.LayoutParams params(View view) {
        final var current = view.getLayoutParams();

        return current != null ? current : new LinearLayout.LayoutParams(MATCH_PARENT, WRAP_CONTENT);
    }

    static MarginLayoutParams margins(View view) {
        if (params(view) instanceof MarginLayoutParams margins) return margins;

        throw new IllegalStateException("Parent does not support margins");
    }

    static void size(View view, Integer width, Integer height) {
        final var params = params(view);
        if (width != null) params.width = width;
        if (height != null) params.height = height;
        if (params instanceof LinearLayout.LayoutParams linear && view.getParent() instanceof LinearLayout parent) {
            int axis = parent.getOrientation();
            Integer main = axis == LinearLayout.HORIZONTAL ? width : height;
            if (main != null) distribute(linear, axis, main);
        }

        view.setLayoutParams(params);
    }

    static void distribute(LinearLayout.LayoutParams params, int axis, int size) {
        params.weight = size == MATCH_PARENT ? 1 : 0;
        if (size != MATCH_PARENT) return;

        if (axis == LinearLayout.HORIZONTAL) params.width = 0;
        else params.height = 0;
    }

    static void align(View view, int gravity) {
        final var params = params(view);
        if (params instanceof LinearLayout.LayoutParams linear) {
            linear.gravity = merge(linear.gravity, gravity);
        } else if (params instanceof FrameLayout.LayoutParams frame) {
            frame.gravity = merge(frame.gravity, gravity);
        } else {
            throw new IllegalStateException("Alignment requires a LinearLayout or FrameLayout");
        }

        view.setLayoutParams(params);
    }

    private static int merge(int current, int gravity) {
        int result = current < 0 ? Gravity.NO_GRAVITY : current;
        if ((gravity & Gravity.HORIZONTAL_GRAVITY_MASK) != 0) result &= ~Gravity.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        if ((gravity & Gravity.VERTICAL_GRAVITY_MASK) != 0) result &= ~Gravity.VERTICAL_GRAVITY_MASK;

        return result | gravity;
    }
}
