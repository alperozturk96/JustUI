/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

import com.alperozturk.justui.Units.Sp;

import java.util.ArrayList;
import java.util.function.Function;

public abstract class Group<V extends ViewGroup, S extends Group<V, S>> extends Element<V, S> {
    private final ArrayList<Element<?, ?>> children = new ArrayList<>();
    private boolean customSize;
    private boolean customColor;
    private Sp fontSize;
    private Integer foreground;

    protected Group(Function<Context, V> factory) {
        super(factory);
    }

    public final S add(Element<?, ?> child) {
        child.claim(this);
        children.add(child);
        if (fontSize != null) child.inheritSize(fontSize);
        if (foreground != null) child.inheritColor(foreground);

        return configure(parent -> child.mount(parent.getContext(), parent));
    }

    public final S add(View view) {
        return add(new JustUI.custom<>(view));
    }

    public final S addAll(Element<?, ?>... elements) {
        for (final var child : elements) add(child);

        return self();
    }

    public final S textSize(int size) {
        final var textSize = new Sp(size);
        customSize = true;
        applySize(textSize);

        return self();
    }

    public final S textColor(int colorResource) {
        customColor = true;
        applyColor(colorResource);

        return self();
    }

    @Override
    void inheritSize(Sp size) {
        if (!customSize) applySize(size);
    }

    @Override
    void inheritColor(int color) {
        if (!customColor) applyColor(color);
    }

    private void applySize(Sp size) {
        fontSize = size;

        for (final var child : children) child.inheritSize(size);
    }

    private void applyColor(int color) {
        foreground = color;

        for (final var child : children) child.inheritColor(color);
    }
}
