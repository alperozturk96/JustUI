/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.layout;

import android.view.View;

public final class ViewModifier<T extends View> implements Modifiers<ViewModifier<T>> {
    private final T view;

    public ViewModifier(T view) {
        this.view = view;
    }

    @Override
    public T view() {
        return view;
    }

    @Override
    public ViewModifier<T> self() {
        return this;
    }
}
