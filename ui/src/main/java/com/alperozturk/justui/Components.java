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

public interface Components {
    FrameLayout build(Element<?, ?> element);

    default JustUI.verticalLayout verticalLayout() {
        return new JustUI.verticalLayout();
    }

    default JustUI.verticalLayout verticalLayout(Element<?, ?>... children) {
        return new JustUI.verticalLayout(children);
    }

    default JustUI.verticalLayout verticalLayout(Dp gap, Element<?, ?>... children) {
        return new JustUI.verticalLayout(gap, children);
    }

    default JustUI.horizontalLayout horizontalLayout() {
        return new JustUI.horizontalLayout();
    }

    default JustUI.horizontalLayout horizontalLayout(Element<?, ?>... children) {
        return new JustUI.horizontalLayout(children);
    }

    default JustUI.horizontalLayout horizontalLayout(Dp gap, Element<?, ?>... children) {
        return new JustUI.horizontalLayout(gap, children);
    }

    default JustUI.overlayLayout overlayLayout(Element<?, ?>... children) {
        return new JustUI.overlayLayout(children);
    }

    default JustUI.text text() {
        return new JustUI.text();
    }

    default JustUI.text text(CharSequence label) {
        return new JustUI.text(label);
    }

    default JustUI.text text(int resource) {
        return new JustUI.text(resource);
    }

    default JustUI.text text(CharSequence label, Sp size) {
        return new JustUI.text(label, size);
    }

    default JustUI.expressiveButton expressiveButton() {
        return new JustUI.expressiveButton();
    }

    default JustUI.expressiveButton expressiveButton(CharSequence label) {
        return new JustUI.expressiveButton(label);
    }

    default JustUI.expressiveButton expressiveButton(int labelResource) {
        return new JustUI.expressiveButton(labelResource);
    }

    default JustUI.expressiveButton expressiveButton(CharSequence label, Runnable action) {
        return new JustUI.expressiveButton(label, action);
    }

    default JustUI.expressiveButton expressiveButton(CharSequence label, ButtonStyle style) {
        return new JustUI.expressiveButton(label, style);
    }

    default JustUI.expressiveButton expressiveButton(CharSequence label, ButtonStyle style, Runnable action) {
        return new JustUI.expressiveButton(label, style, action);
    }

    default JustUI.expressiveButton expressiveButton(int labelResource, ButtonStyle style, Runnable action) {
        return new JustUI.expressiveButton(labelResource, style, action);
    }

    default JustUI.expressiveIconButton expressiveIconButton(int image, CharSequence label) {
        return new JustUI.expressiveIconButton(image, label);
    }

    default JustUI.expressiveIconButton expressiveIconButton(int image, CharSequence label, ButtonStyle style) {
        return new JustUI.expressiveIconButton(image, label, style);
    }

    default JustUI.expressiveIconButton expressiveIconButton(int image, CharSequence label, ButtonStyle style, Runnable action) {
        return new JustUI.expressiveIconButton(image, label, style, action);
    }

    default JustUI.expressiveTextField expressiveTextField() {
        return new JustUI.expressiveTextField();
    }

    default JustUI.expressiveTextField expressiveTextField(CharSequence hint) {
        return new JustUI.expressiveTextField(hint);
    }

    default JustUI.expressiveTextField expressiveTextField(CharSequence hint, int limit) {
        return new JustUI.expressiveTextField(hint, limit);
    }

    default JustUI.expressiveTextField expressiveTextField(CharSequence hint, int limit, boolean multiline) {
        return new JustUI.expressiveTextField(hint, limit, multiline);
    }

    default JustUI.pickerField pickerField(CharSequence value) {
        return new JustUI.pickerField(value);
    }

    default JustUI.pickerField pickerField(CharSequence value, int icon) {
        return new JustUI.pickerField(value, icon);
    }

    default JustUI.pickerField pickerField(CharSequence value, int icon, Runnable action) {
        return new JustUI.pickerField(value, icon, action);
    }

    default JustUI.expressiveSwitch expressiveSwitch() {
        return new JustUI.expressiveSwitch();
    }

    default JustUI.expressiveSwitch expressiveSwitch(CharSequence title) {
        return new JustUI.expressiveSwitch(title);
    }

    default JustUI.expressiveSwitch expressiveSwitch(CharSequence title, boolean initial) {
        return new JustUI.expressiveSwitch(title, initial);
    }

    default JustUI.expressiveSwitch expressiveSwitch(CharSequence title, State<Boolean> state) {
        return new JustUI.expressiveSwitch(title, state);
    }

    default JustUI.image image(int drawable) {
        return new JustUI.image(drawable);
    }

    default JustUI.image image(int drawable, CharSequence description) {
        return new JustUI.image(drawable, description);
    }

    default JustUI.expressiveSlider expressiveSlider() {
        return new JustUI.expressiveSlider();
    }

    default JustUI.expressiveSlider expressiveSlider(int minimum, int maximum, int value) {
        return new JustUI.expressiveSlider(minimum, maximum, value);
    }

    default JustUI.expressiveSuggestions expressiveSuggestions() {
        return new JustUI.expressiveSuggestions();
    }

    default JustUI.expressiveSuggestions expressiveSuggestions(List<String> items) {
        return new JustUI.expressiveSuggestions(items);
    }

    default JustUI.expressiveProgress expressiveProgress() {
        return new JustUI.expressiveProgress();
    }

    default JustUI.expressiveProgress expressiveProgress(float progress) {
        return new JustUI.expressiveProgress(progress);
    }

    default JustUI.expressiveNavigation expressiveNavigation(CharSequence... labels) {
        return new JustUI.expressiveNavigation(labels);
    }

    default <V extends View> JustUI.custom<V> wrap(V view) {
        return new JustUI.custom<>(view);
    }

    default <V extends View> JustUI.custom<V> custom(Function<Context, V> factory) {
        return new JustUI.custom<>(factory);
    }

    default JustUI.custom<ProgressBar> expressiveLoadingIndicator() {
        return new JustUI.custom<ProgressBar>(ProgressBar::new).wrapContent();
    }

    default JustUI.custom<RefreshLayout> refreshLayout(Element<?, ?> content, Runnable refresh) {
        return new JustUI.custom<RefreshLayout>(context -> new RefreshLayout(context, build(content), refresh));
    }

    default JustUI.custom<ScrollView> scrollView(Element<?, ?> content) {
        return new JustUI.custom<ScrollView>(context -> {
            final var scroll = new ScrollView(context);
            scroll.setFillViewport(true);
            scroll.setVerticalScrollBarEnabled(false);
            scroll.addView(build(content));

            return scroll;
        });
    }

    default JustUI.image fixedSizeImage(int drawable, Dp width, Dp height) {
        return image(drawable).frame(width, height);
    }

    default JustUI.horizontalLayout topAppBar(CharSequence title) {
        return topAppBar(null, title);
    }

    default JustUI.horizontalLayout topAppBar(Element<?, ?> leading, CharSequence title) {
        final var bar = horizontalLayout().spacing(dp(8)).minHeight(dp(64)).padding(dp(12), dp(4));
        if (leading != null) bar.add(leading);

        return bar.add(text(title, sp(22)).fillWidth().lineLimit(1));
    }

    default JustUI.verticalLayout emptyState(int icon, CharSequence title, CharSequence message) {
        return verticalLayout(dp(12),
                image(icon).frame(dp(72), dp(72)).accessibilityHidden(true),
                text(title, sp(22)).bold().centerText(),
                text(message, sp(14)).centerText()).alignment(Gravity.CENTER).padding(dp(24));
    }
}
