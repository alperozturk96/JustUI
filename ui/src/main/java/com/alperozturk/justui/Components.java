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

import static com.alperozturk.justui.Units.dp;
import static com.alperozturk.justui.Units.sp;

public abstract class Components {
    public abstract FrameLayout build(Element<?, ?> element);

    public static JustUI.vertical vertical() {
        return new JustUI.vertical();
    }

    public static JustUI.vertical vertical(Element<?, ?>... children) {
        return new JustUI.vertical(children);
    }

    public static JustUI.vertical vertical(Dp gap, Element<?, ?>... children) {
        return new JustUI.vertical(gap, children);
    }

    public static JustUI.horizontal horizontal() {
        return new JustUI.horizontal();
    }

    public static JustUI.horizontal horizontal(Element<?, ?>... children) {
        return new JustUI.horizontal(children);
    }

    public static JustUI.horizontal horizontal(Dp gap, Element<?, ?>... children) {
        return new JustUI.horizontal(gap, children);
    }

    public static JustUI.overlay overlay(Element<?, ?>... children) {
        return new JustUI.overlay(children);
    }

    public static JustUI.text text() {
        return new JustUI.text();
    }

    public static JustUI.text text(CharSequence label) {
        return new JustUI.text(label);
    }

    public static JustUI.text text(int resource) {
        return new JustUI.text(resource);
    }

    public static JustUI.text text(CharSequence label, Sp size) {
        return new JustUI.text(label, size);
    }

    public static JustUI.button button() {
        return new JustUI.button();
    }

    public static JustUI.button button(CharSequence label) {
        return new JustUI.button(label);
    }

    public static JustUI.button button(int labelResource) {
        return new JustUI.button(labelResource);
    }

    public static JustUI.button button(CharSequence label, Runnable action) {
        return new JustUI.button(label, action);
    }

    public static JustUI.button button(CharSequence label, ButtonStyle style) {
        return new JustUI.button(label, style);
    }

    public static JustUI.button button(CharSequence label, ButtonStyle style, Runnable action) {
        return new JustUI.button(label, style, action);
    }

    public static JustUI.button button(int labelResource, ButtonStyle style, Runnable action) {
        return new JustUI.button(labelResource, style, action);
    }

    public static JustUI.iconButton iconButton(int image, CharSequence label) {
        return new JustUI.iconButton(image, label);
    }

    public static JustUI.iconButton iconButton(int image, CharSequence label, ButtonStyle style) {
        return new JustUI.iconButton(image, label, style);
    }

    public static JustUI.iconButton iconButton(int image, CharSequence label, ButtonStyle style, Runnable action) {
        return new JustUI.iconButton(image, label, style, action);
    }

    public static JustUI.textField textField() {
        return new JustUI.textField();
    }

    public static JustUI.textField textField(CharSequence hint) {
        return new JustUI.textField(hint);
    }

    public static JustUI.textField textField(CharSequence hint, int limit) {
        return new JustUI.textField(hint, limit);
    }

    public static JustUI.textField textField(CharSequence hint, int limit, boolean multiline) {
        return new JustUI.textField(hint, limit, multiline);
    }

    public static JustUI.pickerField pickerField(CharSequence value) {
        return new JustUI.pickerField(value);
    }

    public static JustUI.pickerField pickerField(CharSequence value, int icon) {
        return new JustUI.pickerField(value, icon);
    }

    public static JustUI.pickerField pickerField(CharSequence value, int icon, Runnable action) {
        return new JustUI.pickerField(value, icon, action);
    }

    public static JustUI.toggle toggle() {
        return new JustUI.toggle();
    }

    public static JustUI.toggle toggle(CharSequence title) {
        return new JustUI.toggle(title);
    }

    public static JustUI.toggle toggle(CharSequence title, boolean initial) {
        return new JustUI.toggle(title, initial);
    }

    public static JustUI.toggle toggle(CharSequence title, State<Boolean> state) {
        return new JustUI.toggle(title, state);
    }

    public static JustUI.image image(int drawable) {
        return new JustUI.image(drawable);
    }

    public static JustUI.image image(int drawable, CharSequence description) {
        return new JustUI.image(drawable, description);
    }

    public static JustUI.slider slider() {
        return new JustUI.slider();
    }

    public static JustUI.slider slider(int minimum, int maximum, int value) {
        return new JustUI.slider(minimum, maximum, value);
    }

    public static JustUI.suggestions suggestions() {
        return new JustUI.suggestions();
    }

    public static JustUI.suggestions suggestions(List<String> items) {
        return new JustUI.suggestions(items);
    }

    public static JustUI.progress progress() {
        return new JustUI.progress();
    }

    public static JustUI.progress progress(float progress) {
        return new JustUI.progress(progress);
    }

    public static JustUI.tabs tabs(CharSequence... labels) {
        return new JustUI.tabs(labels);
    }

    public static <V extends View> JustUI.custom<V> wrap(V view) {
        return new JustUI.custom<>(view);
    }

    public static <V extends View> JustUI.custom<V> custom(Function<Context, V> factory) {
        return new JustUI.custom<>(factory);
    }

    public static JustUI.custom<ProgressBar> loading() {
        return new JustUI.custom<ProgressBar>(ProgressBar::new).wrapContent();
    }

    public static JustUI.custom<RefreshLayout> refresh(Element<?, ?> content, Runnable refresh) {
        return new JustUI.custom<RefreshLayout>(context -> new RefreshLayout(context, JustUI.build(context, content), refresh));
    }

    public static JustUI.custom<ScrollView> scroll(Element<?, ?> content) {
        return new JustUI.custom<ScrollView>(context -> {
            final var scroll = new ScrollView(context);
            scroll.setFillViewport(true);
            scroll.setVerticalScrollBarEnabled(false);
            scroll.addView(JustUI.build(context, content));

            return scroll;
        });
    }

    public static JustUI.image image(int drawable, Dp width, Dp height) {
        return image(drawable).frame(width, height);
    }

    public static JustUI.horizontal appBar(CharSequence title) {
        return appBar(null, title);
    }

    public static JustUI.horizontal appBar(Element<?, ?> leading, CharSequence title) {
        final var bar = horizontal().spacing(dp(8)).minHeight(dp(64)).padding(dp(12), dp(4));
        if (leading != null) bar.add(leading);

        return bar.add(text(title, sp(22)).fillWidth().lineLimit(1));
    }

    public static JustUI.vertical emptyState(int icon, CharSequence title, CharSequence message) {
        return vertical(dp(12),
                image(icon).frame(dp(72), dp(72)).accessibilityHidden(true),
                text(title, sp(22)).bold().centerText(),
                text(message, sp(14)).centerText()).alignment(Gravity.CENTER).padding(dp(24));
    }
}
