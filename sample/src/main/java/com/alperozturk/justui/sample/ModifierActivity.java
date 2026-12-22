/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui.sample;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;

import com.alperozturk.justui.ButtonStyle;
import com.alperozturk.justui.Element;
import com.alperozturk.justui.JustUI;
import com.alperozturk.justui.Modifier;
import com.alperozturk.justui.Presentations.TimeFormat;
import com.alperozturk.justui.State;

import java.time.LocalTime;

public final class ModifierActivity extends Activity {
    private static final String COUNT = "count";
    private static final int MIN_WIDTH = 100;
    private static final int MAX_WIDTH = 260;
    private final State<Boolean> enabled = new State<>(true);
    private final State<Integer> width = new State<>(MIN_WIDTH);
    private final State<Integer> count = new State<>(0);

    @Override
    protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        if (saved != null) count.set(saved.getInt(COUNT));

        final var ui = new JustUI(this);
        final var layout = ui.vertical();
        layout.addPadding(ui.dp(16));
        layout.fillWidth();
        layout.spacing(ui.dp(12));
        layout.alignment(Gravity.CENTER_HORIZONTAL);
        layout.textSize(ui.sp(16));

        layout.add(ui.text("JustUI", ui.sp(28)).bold().centerText());
        layout.add(ui.text("Button modifiers").centerText());

        final var button = ui.button("OK");
        button.width(ui.dp(100));
        button.height(ui.dp(50));
        button.textSize(ui.sp(16));
        button.onClick(this::increment);
        button.bind(enabled, (item, value) -> item.enabled(value));
        button.bind(width, (item, value) -> item.width(ui.dp(value)));
        layout.add(button);

        final Modifier<Element<?, ?>> action = item -> item.fillWidth().minHeight(ui.dp(48));
        final var counter = ui.text("").bold().textSize(ui.sp(22)).centerText()
                .bind(count, (text, value) -> text.text("Count  " + value));
        layout.add(counter);
        layout.add(ui.horizontal(
                ui.button("Reset", ButtonStyle.TONAL, () -> count.set(0)).modifier(action),
                ui.button("Add", this::increment).modifier(action)
        ).spacing(ui.dp(8)));

        final var controls = ui.vertical(ui.dp(8)).addPadding(ui.dp(16))
                .backgroundColor(0xfff3edf7).cornerRadius(ui.dp(20)).marginTop(ui.dp(12));
        controls.add(ui.toggle("Enable OK", enabled));
        controls.add(ui.text().bind(width, (label, value) -> label.text("Width  " + value + " dp")));
        controls.add(ui.slider(MIN_WIDTH, MAX_WIDTH, width.get())
                .accessibilityLabel("Button width").onChange(width::set));
        controls.add(ui.textField("Change the button label", 16)
                .onChange(value -> button.text(value.isEmpty() ? "OK" : value)));
        final var time = ui.pickerField("Choose a time", android.R.drawable.ic_menu_recent_history);
        time.onClick(() -> ui.timeWheels("Time", LocalTime.now(), TimeFormat.HOUR_24,
                selected -> time.text(selected.withSecond(0).withNano(0).toString())));
        controls.add(time);
        layout.add(controls);

        ui.add(ui.scroll(layout).fillSize());
    }

    private void increment() {
        count.set(count.get() + 1);
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        state.putInt(COUNT, count.get());

        super.onSaveInstanceState(state);
    }
}
