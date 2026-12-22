/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import com.alperozturk.justui.Placement.Insets;
import com.alperozturk.justui.Units.Dp;
import com.alperozturk.justui.Units.Sp;

import java.util.ArrayList;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

public abstract class Element<V extends View, S extends Element<V, S>> {
    private final Function<Context, V> factory;
    private final ArrayList<Consumer<V>> setup = new ArrayList<>();
    private final ArrayList<Layer> layers = new ArrayList<>();
    private Layer outer = new Layer();
    private V nativeView;
    private Element<?, ?> owner;
    private boolean claimed;

    protected Element(Function<Context, V> factory) {
        this.factory = Objects.requireNonNull(factory);
    }

    protected abstract S self();

    void inheritSize(Sp size) {}

    void inheritColor(int color) {}

    final void claim(Element<?, ?> parent) {
        if (claimed) throw new IllegalStateException("Create a new element for each position");
        for (var node = parent; node != null; node = node.owner) {
            if (node == this) throw new IllegalArgumentException("A layout cannot contain itself");
        }
        owner = parent;

        claimed = true;
    }

    final void mount(Context context, ViewGroup parent) {
        if (nativeView != null) throw new IllegalStateException("Already mounted");
        nativeView = Objects.requireNonNull(factory.apply(context));
        if (nativeView.getParent() != null) throw new IllegalStateException("View already has a parent");
        for (final var action : setup) action.accept(nativeView);
        setup.clear();
        View current = nativeView;
        for (final var layer : layers) {
            final var wrapper = new FrameLayout(context);
            layer.attach(wrapper, current);
            current = wrapper;
        }
        layers.clear();

        outer.attach(parent, current);
    }

    public final V view() {
        if (nativeView == null) throw new IllegalStateException("Add the root to JustUI before calling view()");

        return nativeView;
    }

    public final S configure(Consumer<? super V> action) {
        Objects.requireNonNull(action);
        if (nativeView == null) setup.add(action::accept);
        else action.accept(nativeView);

        return self();
    }

    public final S modifier(Modifier<? super S> modifier) {
        modifier.apply(self());

        return self();
    }

    public final S when(boolean condition, Modifier<? super S> modifier) {
        if (condition) modifier.apply(self());

        return self();
    }

    public final <T> S bind(State<T> state, BiConsumer<S, T> update) {
        return configure(view -> state.observe(view, value -> update.accept(self(), value)));
    }

    private S layout(Consumer<Placement> change) {
        outer.apply(change);

        return self();
    }

    private S dimension(int value, BiConsumer<Placement, Dp> apply) {
        final var size = new Dp(value);

        return layout(item -> apply.accept(item, size));
    }

    public final S width(int width) {
        return dimension(width, Placement::width);
    }

    public final S height(int height) {
        return dimension(height, Placement::height);
    }

    public final S frame(int width, int height) {
        final var frameWidth = new Dp(width);
        final var frameHeight = new Dp(height);

        return layout(item -> item.frame(frameWidth, frameHeight));
    }

    public final S minHeight(int size) {
        return dimension(size, Placement::minHeight);
    }

    public final S minWidth(int size) {
        return dimension(size, Placement::minWidth);
    }

    public final S fillWidth() {
        return layout(item -> item.fillWidth());
    }

    public final S fillHeight() {
        return layout(item -> item.fillHeight());
    }

    public final S fillSize() {
        return layout(item -> item.fillSize());
    }

    public final S wrapContent() {
        return layout(item -> item.wrapContent());
    }

    public final S padding(int all) {
        return padding(all, all);
    }

    public final S padding(int horizontal, int vertical) {
        return padding(horizontal, vertical, horizontal, vertical);
    }

    public final S padding(int start, int top, int end, int bottom) {
        final var insets = new Insets(start, top, end, bottom);

        return layout(item -> item.padding(insets));
    }

    public final S addPadding(int all) {
        return addPadding(all, all);
    }

    public final S addPadding(int horizontal, int vertical) {
        return addPadding(horizontal, vertical, horizontal, vertical);
    }

    public final S addPadding(int start, int top, int end, int bottom) {
        final var insets = new Insets(start, top, end, bottom);
        if (outer.attached == null) {
            layers.add(outer);
            outer = new Layer();
        } else {
            final var current = outer.attached.view();
            if (!(current.getParent() instanceof ViewGroup parent)) {
                throw new IllegalStateException("Element is detached");
            }
            int index = parent.indexOfChild(current);
            final var wrapper = new FrameLayout(current.getContext());
            final var params = new FrameLayout.LayoutParams((ViewGroup.MarginLayoutParams) current.getLayoutParams());
            if (current.getLayoutParams() instanceof LinearLayout.LayoutParams linear) {
                params.gravity = linear.gravity;
                if (linear.weight > 0) {
                    if (((LinearLayout) parent).getOrientation() == LinearLayout.VERTICAL) {
                        params.height = ViewGroup.LayoutParams.MATCH_PARENT;
                    } else {
                        params.width = ViewGroup.LayoutParams.MATCH_PARENT;
                    }
                }
            }
            parent.removeViewAt(index);
            wrapper.addView(current, params);
            outer = new Layer();
            outer.attach(parent, wrapper, index);
        }

        return layout(item -> item.padding(insets));
    }

    public final S margin(int all) {
        return margin(all, all);
    }

    public final S margin(int horizontal, int vertical) {
        return margin(horizontal, vertical, horizontal, vertical);
    }

    public final S margin(int start, int top, int end, int bottom) {
        final var insets = new Insets(start, top, end, bottom);

        return layout(item -> item.margin(insets));
    }

    public final S marginTop(int value) {
        return dimension(value, Placement::marginTop);
    }

    public final S marginBottom(int value) {
        return dimension(value, Placement::marginBottom);
    }

    public final S marginStart(int value) {
        return dimension(value, Placement::marginStart);
    }

    public final S marginEnd(int value) {
        return dimension(value, Placement::marginEnd);
    }

    public final S align(int gravity) {
        return layout(item -> item.align(gravity));
    }

    public final S center() {
        return align(Gravity.CENTER);
    }

    public final S alignStart() {
        return align(Gravity.START);
    }

    public final S alignEnd() {
        return align(Gravity.END);
    }

    public final S background(int colorResource) {
        return layout(item -> item.background(colorResource));
    }

    public final S backgroundColor(int argb) {
        return layout(item -> item.tint(argb));
    }

    public final S cornerRadius(int radius) {
        return dimension(radius, Placement::cornerRadius);
    }

    public final S border(int colorResource, int width, int radius) {
        final var stroke = new Dp(width);
        final var corner = new Dp(radius);

        return layout(item -> {
            final var view = item.view();
            final var context = view.getContext();
            final var border = new GradientDrawable();
            border.setColor(Color.TRANSPARENT);
            border.setCornerRadius(corner.pixels(context));
            border.setStroke(stroke.pixels(context), context.getColor(colorResource));

            view.setForeground(border);
        });
    }

    public final S elevation(int elevation) {
        return dimension(elevation, Placement::elevation);
    }

    public final S opacity(float opacity) {
        return layout(item -> item.opacity(opacity));
    }

    public final S animate(long milliseconds, Consumer<ViewPropertyAnimator> properties) {
        if (milliseconds < 0) throw new IllegalArgumentException("Expected a nonnegative duration");

        return layout(item -> {
            final var animator = item.view().animate().setDuration(milliseconds);
            properties.accept(animator);

            animator.start();
        });
    }

    public final S offset(int xDp, int yDp) {
        return layout(item -> {
            final var view = item.view();
            view.setTranslationX(Placement.pixels(view.getContext(), xDp));

            view.setTranslationY(Placement.pixels(view.getContext(), yDp));
        });
    }

    public final S rotation(float degrees) {
        return layout(item -> item.view().setRotation(degrees));
    }

    public final S scale(float factor) {
        return layout(item -> {
            item.view().setScaleX(factor);

            item.view().setScaleY(factor);
        });
    }

    public final S visible(boolean visible) {
        return layout(item -> item.visible(visible));
    }

    public final S hidden(boolean hidden) {
        return layout(item -> item.view().setVisibility(hidden ? View.INVISIBLE : View.VISIBLE));
    }

    public final S enabled(boolean enabled) {
        return configure(view -> view.setEnabled(enabled));
    }

    public final S selected(boolean selected) {
        return configure(view -> view.setSelected(selected));
    }

    public final S focusable(boolean focusable) {
        return configure(view -> view.setFocusable(focusable));
    }

    public final S onFocusChange(Consumer<Boolean> action) {
        return configure(view -> view.setOnFocusChangeListener((_, focused) -> action.accept(focused)));
    }

    public final S id(int id) {
        return configure(view -> view.setId(id));
    }

    public final S accessibilityLabel(CharSequence label) {
        return configure(view -> view.setContentDescription(label));
    }

    public final S accessibilityHidden(boolean hidden) {
        return configure(view -> view.setImportantForAccessibility(hidden
                ? View.IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS : View.IMPORTANT_FOR_ACCESSIBILITY_AUTO));
    }

    public final S help(CharSequence text) {
        return configure(view -> view.setTooltipText(text));
    }

    public final S onClick(Runnable action) {
        return configure(view -> view.setOnClickListener(_ -> action.run()));
    }

    public final S onLongPress(Runnable action) {
        return configure(view -> view.setOnLongClickListener(_ -> {
            action.run();

            return true;
        }));
    }

    public final S onAppear(Runnable action) {
        return lifecycle(action, null);
    }

    public final S onDisappear(Runnable action) {
        return lifecycle(null, action);
    }

    private S lifecycle(Runnable appear, Runnable disappear) {
        return configure(view -> view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() {
            @Override
            public void onViewAttachedToWindow(View attached) {
                if (appear != null) appear.run();
            }

            @Override
            public void onViewDetachedFromWindow(View detached) {
                if (disappear != null) disappear.run();
            }
        }));
    }

    private static final class Layer {
        private final ArrayList<Consumer<Placement>> changes = new ArrayList<>();
        private Placement attached;

        void apply(Consumer<Placement> change) {
            if (attached == null) changes.add(change);
            else change.accept(attached);
        }

        void attach(ViewGroup parent, View view) {
            attach(parent, view, parent.getChildCount());
        }

        void attach(ViewGroup parent, View view, int index) {
            attached = new Placement(parent, view);
            for (final var change : changes) change.accept(attached);
            changes.clear();

            parent.addView(view, index);
        }
    }
}
