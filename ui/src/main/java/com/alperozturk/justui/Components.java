/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui;

import android.content.Context;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;

import com.alperozturk.justui.Units.Dp;
import com.alperozturk.justui.Units.Sp;

import java.util.List;
import java.util.function.Function;

public abstract class Components {
    public abstract FrameLayout build(Element<?, ?> element);

    public Dp dp(int value) {
        return Units.dp(value);
    }

    public Sp sp(float value) {
        return Units.sp(value);
    }

    public JustUI.vertical vertical() {
        return new JustUI.vertical();
    }

    public JustUI.vertical vertical(Element<?, ?>... children) {
        return new JustUI.vertical(children);
    }

    public JustUI.vertical vertical(Dp gap, Element<?, ?>... children) {
        return new JustUI.vertical(gap, children);
    }

    public JustUI.horizontal horizontal() {
        return new JustUI.horizontal();
    }

    public JustUI.horizontal horizontal(Element<?, ?>... children) {
        return new JustUI.horizontal(children);
    }

    public JustUI.horizontal horizontal(Dp gap, Element<?, ?>... children) {
        return new JustUI.horizontal(gap, children);
    }

    public JustUI.overlay overlay(Element<?, ?>... children) {
        return new JustUI.overlay(children);
    }

    public JustUI.text text() {
        return new JustUI.text();
    }

    public JustUI.text text(CharSequence label) {
        return new JustUI.text(label);
    }

    public JustUI.text text(int resource) {
        return new JustUI.text(resource);
    }

    public JustUI.text text(CharSequence label, Sp size) {
        return new JustUI.text(label, size);
    }

    public JustUI.button button() {
        return new JustUI.button();
    }

    public JustUI.button button(CharSequence label) {
        return new JustUI.button(label);
    }

    public JustUI.button button(int labelResource) {
        return new JustUI.button(labelResource);
    }

    public JustUI.button button(CharSequence label, Runnable action) {
        return new JustUI.button(label, action);
    }

    public JustUI.button button(CharSequence label, ButtonStyle style) {
        return new JustUI.button(label, style);
    }

    public JustUI.button button(CharSequence label, ButtonStyle style, Runnable action) {
        return new JustUI.button(label, style, action);
    }

    public JustUI.button button(int labelResource, ButtonStyle style, Runnable action) {
        return new JustUI.button(labelResource, style, action);
    }

    public JustUI.iconButton iconButton(int image, CharSequence label) {
        return new JustUI.iconButton(image, label);
    }

    public JustUI.iconButton iconButton(int image, CharSequence label, ButtonStyle style) {
        return new JustUI.iconButton(image, label, style);
    }

    public JustUI.iconButton iconButton(int image, CharSequence label, ButtonStyle style, Runnable action) {
        return new JustUI.iconButton(image, label, style, action);
    }

    public JustUI.textField textField() {
        return new JustUI.textField();
    }

    public JustUI.textField textField(CharSequence hint) {
        return new JustUI.textField(hint);
    }

    public JustUI.textField textField(CharSequence hint, int limit) {
        return new JustUI.textField(hint, limit);
    }

    public JustUI.textField textField(CharSequence hint, int limit, boolean multiline) {
        return new JustUI.textField(hint, limit, multiline);
    }

    public JustUI.pickerField pickerField(CharSequence value) {
        return new JustUI.pickerField(value);
    }

    public JustUI.pickerField pickerField(CharSequence value, int icon) {
        return new JustUI.pickerField(value, icon);
    }

    public JustUI.pickerField pickerField(CharSequence value, int icon, Runnable action) {
        return new JustUI.pickerField(value, icon, action);
    }

    public JustUI.toggle toggle() {
        return new JustUI.toggle();
    }

    public JustUI.toggle toggle(CharSequence title) {
        return new JustUI.toggle(title);
    }

    public JustUI.toggle toggle(CharSequence title, boolean initial) {
        return new JustUI.toggle(title, initial);
    }

    public JustUI.toggle toggle(CharSequence title, State<Boolean> state) {
        return new JustUI.toggle(title, state);
    }

    public JustUI.image image(int drawable) {
        return new JustUI.image(drawable);
    }

    public JustUI.image image(int drawable, CharSequence description) {
        return new JustUI.image(drawable, description);
    }

    public JustUI.slider slider() {
        return new JustUI.slider();
    }

    public JustUI.slider slider(int minimum, int maximum, int value) {
        return new JustUI.slider(minimum, maximum, value);
    }

    public JustUI.suggestions suggestions() {
        return new JustUI.suggestions();
    }

    public JustUI.suggestions suggestions(List<String> items) {
        return new JustUI.suggestions(items);
    }

    public JustUI.progress progress() {
        return new JustUI.progress();
    }

    public JustUI.progress progress(float progress) {
        return new JustUI.progress(progress);
    }

    public JustUI.tabs tabs(CharSequence... labels) {
        return new JustUI.tabs(labels);
    }

    public <V extends View> JustUI.custom<V> wrap(V view) {
        return new JustUI.custom<>(view);
    }

    public <V extends View> JustUI.custom<V> custom(Function<Context, V> factory) {
        return new JustUI.custom<>(factory);
    }

    public JustUI.custom<ProgressBar> loading() {
        return new JustUI.custom<ProgressBar>(ProgressBar::new).wrapContent();
    }

    public JustUI.custom<RefreshLayout> refresh(Element<?, ?> content, Runnable refresh) {
        return new JustUI.custom<RefreshLayout>(context -> new RefreshLayout(context, JustUI.build(context, content), refresh));
    }

    public JustUI.custom<ScrollView> scroll(Element<?, ?> content) {
        return new JustUI.custom<ScrollView>(context -> {
            final var scroll = new ScrollView(context);
            scroll.setFillViewport(true);
            scroll.setVerticalScrollBarEnabled(false);
            scroll.addView(JustUI.build(context, content));

            return scroll;
        });
    }

    public JustUI.image image(int drawable, Dp width, Dp height) {
        return image(drawable).frame(width, height);
    }

    public JustUI.horizontal appBar(CharSequence title) {
        return appBar(null, title);
    }

    public JustUI.horizontal appBar(Element<?, ?> leading, CharSequence title) {
        final var bar = horizontal().spacing(dp(8)).minHeight(dp(64)).padding(dp(12), dp(4));
        if (leading != null) bar.add(leading);

        return bar.add(text(title, sp(22)).fillWidth().lineLimit(1));
    }

    public JustUI.vertical emptyState(int icon, CharSequence title, CharSequence message) {
        return vertical(dp(12),
                image(icon).frame(dp(72), dp(72)).accessibilityHidden(true),
                text(title, sp(22)).bold().centerText(),
                text(message, sp(14)).centerText()).alignment(Gravity.CENTER).padding(dp(24));
    }
}
