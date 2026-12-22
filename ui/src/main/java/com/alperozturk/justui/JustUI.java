/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

import com.alperozturk.justui.Units.Dp;
import com.alperozturk.justui.Units.Sp;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntConsumer;

public final class JustUI implements Presentations {
    private final Context context;
    private final FrameLayout root;
    private boolean installed;

    public JustUI(Context context) {
        this.context = Objects.requireNonNull(context);
        root = new FrameLayout(context);

        root.setFitsSystemWindows(true);
    }

    public JustUI add(Element<?, ?> element) {
        element.claim(null);
        element.mount(context, root);
        if (!installed && root.getParent() == null && context instanceof Activity activity) {
            installed = true;
            activity.setContentView(root);
        }

        return this;
    }

    public FrameLayout root() {
        return root;
    }

    @Override
    public Context context() {
        return context;
    }

    @Override
    public FrameLayout build(Element<?, ?> element) {
        final var host = new FrameLayout(context);
        element.claim(null);
        element.mount(context, host);

        return host;
    }

    public static final class verticalLayout extends Stack<verticalLayout> {
        public verticalLayout() {
            super(LinearLayout.VERTICAL);
        }

        public verticalLayout(Element<?, ?>... children) {
            this();

            addAll(children);
        }

        public verticalLayout(Dp gap, Element<?, ?>... children) {
            this();
            spacing(gap);

            addAll(children);
        }

        @Override
        protected verticalLayout self() {
            return this;
        }
    }

    public static final class horizontalLayout extends Stack<horizontalLayout> {
        public horizontalLayout() {
            super(LinearLayout.HORIZONTAL);
        }

        public horizontalLayout(Element<?, ?>... children) {
            this();

            addAll(children);
        }

        public horizontalLayout(Dp gap, Element<?, ?>... children) {
            this();
            spacing(gap);

            addAll(children);
        }

        @Override
        protected horizontalLayout self() {
            return this;
        }
    }

    public static final class overlayLayout extends Group<FrameLayout, overlayLayout> {
        public overlayLayout(Element<?, ?>... children) {
            super(FrameLayout::new);

            addAll(children);
        }

        @Override
        protected overlayLayout self() {
            return this;
        }
    }

    public static final class text extends TextElement<TextView, text> {
        public text() {
            super(TextView::new);
        }

        public text(CharSequence label) {
            this();

            text(label);
        }

        public text(int resource) {
            this();

            text(resource);
        }

        public text(CharSequence label, Sp size) {
            this(label);

            textSize(size);
        }

        @Override
        protected text self() {
            return this;
        }
    }

    public static final class expressiveButton extends TextElement<Button, expressiveButton> {
        public expressiveButton() {
            this("");
        }

        public expressiveButton(CharSequence label) {
            this(label, ButtonStyle.FILLED);
        }

        public expressiveButton(int labelResource) {
            this();

            text(labelResource);
        }

        public expressiveButton(CharSequence label, Runnable action) {
            this(label);

            onClick(action);
        }

        public expressiveButton(CharSequence label, ButtonStyle style) {
            super(context -> Theme.button(context, label, style));
        }

        public expressiveButton(CharSequence label, ButtonStyle style, Runnable action) {
            this(label, style);

            onClick(action);
        }

        public expressiveButton(int labelResource, ButtonStyle style, Runnable action) {
            this("", style, action);

            text(labelResource);
        }

        public expressiveButton style(ButtonStyle style) {
            return configure(button -> Theme.style(button, style));
        }

        @Override
        protected expressiveButton self() {
            return this;
        }
    }

    public static final class expressiveIconButton extends Element<ImageButton, expressiveIconButton> {
        public expressiveIconButton(int image, CharSequence label) {
            this(image, label, ButtonStyle.TEXT);
        }

        public expressiveIconButton(int image, CharSequence label, ButtonStyle style) {
            super(context -> Theme.iconButton(context, image, label, style));
        }

        public expressiveIconButton(int image, CharSequence label, ButtonStyle style, Runnable action) {
            this(image, label, style);

            onClick(action);
        }

        public expressiveIconButton icon(int drawable) {
            return configure(button -> button.setImageResource(drawable));
        }

        @Override
        protected expressiveIconButton self() {
            return this;
        }
    }

    public static final class expressiveTextField extends TextElement<EditText, expressiveTextField> {
        public expressiveTextField() {
            this("");
        }

        public expressiveTextField(CharSequence hint) {
            this(hint, 0, false);
        }

        public expressiveTextField(CharSequence hint, int limit) {
            this(hint, limit, false);
        }

        public expressiveTextField(CharSequence hint, int limit, boolean multiline) {
            super(context -> Theme.field(new EditText(context)));
            if (limit < 0) throw new IllegalArgumentException("Expected a nonnegative text limit");

            configure(field -> {
                field.setHint(hint);
                field.setSingleLine(!multiline);

                if (limit > 0) field.setFilters(new InputFilter[]{new InputFilter.LengthFilter(limit)});
            });
        }

        public expressiveTextField hint(CharSequence hint) {
            return configure(field -> field.setHint(hint));
        }

        public expressiveTextField inputType(int type) {
            return configure(field -> field.setInputType(type));
        }

        public expressiveTextField keyboardAction(int action) {
            return configure(field -> field.setImeOptions(action));
        }

        public expressiveTextField onChange(Consumer<String> change) {
            return configure(field -> field.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence value, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence value, int start, int before, int count) {}

                @Override
                public void afterTextChanged(Editable value) {
                    change.accept(value.toString());
                }
            }));
        }

        public expressiveTextField value(State<String> state) {
            bind(state, (field, value) -> {
                if (!Objects.equals(field.view().getText().toString(), value)) field.text(value);
            });

            return onChange(state::set);
        }

        @Override
        protected expressiveTextField self() {
            return this;
        }
    }

    public static final class pickerField extends TextElement<Button, pickerField> {
        public pickerField(CharSequence value) {
            this(value, 0);
        }

        public pickerField(CharSequence value, int icon) {
            super(context -> Theme.field(new Button(context, null, 0, 0)));
            configure(field -> field.setAllCaps(false));
            text(value);

            icons(0, icon);
        }

        public pickerField(CharSequence value, int icon, Runnable action) {
            this(value, icon);

            onClick(action);
        }

        @Override
        protected pickerField self() {
            return this;
        }
    }

    public static final class expressiveSwitch extends TextElement<Switch, expressiveSwitch> {
        private final List<Consumer<Boolean>> changes = new ArrayList<>();

        public expressiveSwitch() {
            super(Switch::new);

            configure(toggle -> toggle.setOnCheckedChangeListener((_, checked) -> {
                for (final var change : changes) change.accept(checked);
            }));
        }

        public expressiveSwitch(CharSequence title) {
            this();

            text(title);
        }

        public expressiveSwitch(CharSequence title, boolean initial) {
            this(title);

            checked(initial);
        }

        public expressiveSwitch(CharSequence title, State<Boolean> state) {
            this(title);
            bind(state, expressiveSwitch::checked);

            onChange(state::set);
        }

        public expressiveSwitch checked(boolean checked) {
            return configure(toggle -> toggle.setChecked(checked));
        }

        public expressiveSwitch onChange(Consumer<Boolean> action) {
            return configure(_ -> changes.add(action));
        }

        @Override
        protected expressiveSwitch self() {
            return this;
        }
    }

    public static final class image extends Element<ImageView, image> {
        public image(int drawable) {
            super(ImageView::new);

            source(drawable);
        }

        public image(int drawable, CharSequence description) {
            this(drawable);

            accessibilityLabel(description);
        }

        public image source(int drawable) {
            return configure(image -> image.setImageResource(drawable));
        }

        public image tint(int colorResource) {
            return configure(image -> image.setImageTintList(image.getContext().getColorStateList(colorResource)));
        }

        public image scaleType(ImageView.ScaleType scaleType) {
            return configure(image -> image.setScaleType(scaleType));
        }

        @Override
        protected image self() {
            return this;
        }
    }

    public static final class expressiveSlider extends Element<SeekBar, expressiveSlider> {
        public expressiveSlider() {
            super(SeekBar::new);
        }

        public expressiveSlider(int minimum, int maximum, int value) {
            this();
            range(minimum, maximum);

            value(value);
        }

        public expressiveSlider range(int min, int max) {
            if (max < min) throw new IllegalArgumentException("Invalid range");

            return configure(slider -> {
                if (min > slider.getMax()) slider.setMax(max);
                slider.setMin(min);

                slider.setMax(max);
            });
        }

        public expressiveSlider value(int value) {
            return configure(slider -> slider.setProgress(value));
        }

        public expressiveSlider onChange(IntConsumer action) {
            return configure(slider -> slider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onProgressChanged(SeekBar bar, int value, boolean fromUser) {
                    if (fromUser) action.accept(value);
                }

                @Override
                public void onStartTrackingTouch(SeekBar bar) {}

                @Override
                public void onStopTrackingTouch(SeekBar bar) {}
            }));
        }

        @Override
        protected expressiveSlider self() {
            return this;
        }
    }

    public static final class expressiveSuggestions extends TextElement<AutoCompleteTextView, expressiveSuggestions> {
        public expressiveSuggestions() {
            super(context -> Theme.field(new AutoCompleteTextView(context)));
        }

        public expressiveSuggestions(List<String> items) {
            this();

            suggestions(items);
        }

        public expressiveSuggestions suggestions(List<String> items) {
            final var data = new ArrayList<>(items);

            return configure(field -> field.setAdapter(new ArrayAdapter<>(field.getContext(),
                    android.R.layout.simple_dropdown_item_1line, data)));
        }

        public expressiveSuggestions threshold(int count) {
            return configure(field -> field.setThreshold(count));
        }

        public expressiveSuggestions onSelect(Consumer<String> selection) {
            return configure(field -> field.setOnItemClickListener((parent, _, index, _) ->
                    selection.accept((String) parent.getItemAtPosition(index))));
        }

        @Override
        protected expressiveSuggestions self() {
            return this;
        }
    }

    public static final class expressiveProgress extends Element<ProgressBar, expressiveProgress> {
        private static final int STEPS = 1000;

        public expressiveProgress() {
            super(context -> new ProgressBar(context, null, android.R.attr.progressBarStyleHorizontal));

            configure(bar -> bar.setMax(STEPS));
        }

        public expressiveProgress(float progress) {
            this();

            value(progress);
        }

        public expressiveProgress value(float fraction) {
            if (!(fraction >= 0 && fraction <= 1)) throw new IllegalArgumentException("Expected progress in [0, 1]");

            return configure(bar -> {
                bar.setIndeterminate(false);

                bar.setProgress(Math.round(fraction * STEPS));
            });
        }

        public expressiveProgress indeterminate(boolean indeterminate) {
            return configure(bar -> bar.setIndeterminate(indeterminate));
        }

        @Override
        protected expressiveProgress self() {
            return this;
        }
    }

    public static final class expressiveNavigation extends Stack<expressiveNavigation> {
        private final List<expressiveButton> items = new ArrayList<>();
        private IntConsumer listener;
        private int selected;

        public expressiveNavigation(CharSequence... labels) {
            super(LinearLayout.HORIZONTAL);

            for (final var label : labels) item(label);
        }

        public expressiveNavigation item(CharSequence label) {
            return item(0, label);
        }

        public expressiveNavigation item(int icon, CharSequence label) {
            int index = items.size();
            final var item = new expressiveButton(label, ButtonStyle.TEXT, () -> select(index));
            if (icon != 0) item.icons(icon, 0);
            item.fillWidth().selected(index == selected);
            items.add(item);

            return add(item);
        }

        public expressiveNavigation select(int index) {
            if (index < 0 || index >= items.size()) throw new IndexOutOfBoundsException(Integer.toString(index));
            if (index == selected) return this;
            items.get(selected).selected(false);
            selected = index;
            items.get(index).selected(true);
            if (listener != null) listener.accept(index);

            return this;
        }

        public expressiveNavigation onSelect(IntConsumer action) {
            listener = action;

            return this;
        }

        @Override
        protected expressiveNavigation self() {
            return this;
        }
    }

    public static final class custom<V extends View> extends Element<V, custom<V>> {
        public custom(Function<Context, V> factory) {
            super(factory);
        }

        public custom(V view) {
            super(_ -> view);
        }

        @Override
        protected custom<V> self() {
            return this;
        }
    }
}
