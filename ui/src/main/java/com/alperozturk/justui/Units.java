/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui;

import android.content.Context;
import android.util.TypedValue;
import android.widget.TextView;

final class Units {
    private Units() {}

    record Dp(int value) {
        Dp {
            if (value < 0) throw new IllegalArgumentException("Expected a nonnegative dp value");
        }

        int pixels(Context context) {
            return pixels(context, value);
        }

        static int pixels(Context context, int distance) {
            return Math.round(context.getResources().getDisplayMetrics().density * distance);
        }
    }

    record Sp(int value) {
        Sp {
            if (value <= 0) throw new IllegalArgumentException("Expected a positive sp value");
        }

        void applyTo(TextView view) {
            view.setTextSize(TypedValue.COMPLEX_UNIT_SP, value);
        }
    }
}
