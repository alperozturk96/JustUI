/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui;

public final class Units {
    private Units() {}

    public record Dp(int value) {
        public Dp {
            if (value < 0) throw new IllegalArgumentException("Expected a nonnegative dp value");
        }
    }

    public record Sp(float value) {
        public Sp {
            if (!Float.isFinite(value) || value <= 0) throw new IllegalArgumentException("Expected a positive sp value");
        }
    }

    public static Dp dp(int value) {
        return new Dp(value);
    }

    public static Sp sp(float value) {
        return new Sp(value);
    }
}
