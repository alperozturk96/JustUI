/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.layout;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

interface Container<T extends ViewGroup> extends Modifiers<T> {
    @Override
    T view();

    @Override
    default T self() {
        return view();
    }

    default <V extends View> ViewModifier<V> add(V child) {
        view().addView(child);

        return new ViewModifier<>(child);
    }

    default <V extends View> ViewModifier<V> prepend(V child) {
        view().addView(child, 0);

        return new ViewModifier<>(child);
    }

    default LinearStack vertical() {
        return attach(new LinearStack(view().getContext(), LinearLayout.VERTICAL));
    }

    default LinearStack horizontal() {
        return attach(new LinearStack(view().getContext(), LinearLayout.HORIZONTAL));
    }

    default OverlayStack stack() {
        return attach(new OverlayStack(view().getContext()));
    }

    private <V extends View> V attach(V child) {
        view().addView(child);

        return child;
    }
}
