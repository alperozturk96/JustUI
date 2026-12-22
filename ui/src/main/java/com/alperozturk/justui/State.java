/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui;

import android.os.Looper;
import android.view.View;

import java.util.ArrayList;
import java.util.Objects;
import java.util.function.Consumer;

public final class State<T> {
    private final ArrayList<Consumer<T>> observers = new ArrayList<>();
    private T value;
    private long revision;

    public State(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }

    public void set(T next) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("Update UI state on the main thread");
        }
        if (Objects.equals(value, next)) return;
        value = next;
        long current = ++revision;

        for (final var observer : new ArrayList<>(observers)) {
            if (current != revision) return;
            if (observers.contains(observer)) observer.accept(next);
        }
    }

    void observe(View view, Consumer<T> update) {
        final var listener = new View.OnAttachStateChangeListener() {
            @Override
            public void onViewAttachedToWindow(View attached) {
                observers.add(update);

                update.accept(value);
            }

            @Override
            public void onViewDetachedFromWindow(View detached) {
                observers.remove(update);
            }
        };
        view.addOnAttachStateChangeListener(listener);

        if (view.isAttachedToWindow()) listener.onViewAttachedToWindow(view);
    }
}
