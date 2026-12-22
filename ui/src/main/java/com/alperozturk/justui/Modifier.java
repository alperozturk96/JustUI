/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui;

import java.util.Objects;

@FunctionalInterface
public interface Modifier<T extends Element<?, ?>> {
    void apply(T target);

    default Modifier<T> then(Modifier<? super T> next) {
        Objects.requireNonNull(next);

        return target -> {
            apply(target);

            next.apply(target);
        };
    }
}
