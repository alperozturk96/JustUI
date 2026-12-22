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
import com.alperozturk.justui.State;

import java.time.LocalTime;

import static com.alperozturk.justui.Units.dp;
import static com.alperozturk.justui.Units.sp;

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
        final var verticalLayout = ui.verticalLayout();
        verticalLayout.addPadding(dp(16));
        verticalLayout.fillWidth();
        verticalLayout.spacing(dp(12));
        verticalLayout.alignment(Gravity.CENTER_HORIZONTAL);
        verticalLayout.textSize(sp(16));

        verticalLayout.add(ui.text("JustUI", sp(28)).bold().centerText());
        verticalLayout.add(ui.text("Button modifiers").centerText());

        final var button = ui.expressiveButton("OK");
        button.width(dp(100));
        button.height(dp(50));
        button.textSize(sp(16));
        button.onClick(this::increment);
        button.bind(enabled, (item, value) -> item.enabled(value));
        button.bind(width, (item, value) -> item.width(dp(value)));
        verticalLayout.add(button);

        final Modifier<Element<?, ?>> action = item -> item.fillWidth().minHeight(dp(48));
        final var counter = ui.text("").bold().textSize(sp(22)).centerText()
                .bind(count, (text, value) -> text.text("Count  " + value));
        verticalLayout.add(counter);
        verticalLayout.add(ui.horizontalLayout(
                ui.expressiveButton("Reset", ButtonStyle.TONAL, () -> count.set(0)).modifier(action),
                ui.expressiveButton("Add", this::increment).modifier(action)
        ).spacing(dp(8)));

        final var controls = ui.verticalLayout(dp(8)).addPadding(dp(16))
                .backgroundColor(0xfff3edf7).cornerRadius(dp(20)).marginTop(dp(12));
        controls.add(ui.expressiveSwitch("Enable OK", enabled));
        controls.add(ui.text().bind(width, (label, value) -> label.text("Width  " + value + " dp")));
        controls.add(ui.expressiveSlider(MIN_WIDTH, MAX_WIDTH, width.get())
                .accessibilityLabel("Button width").onChange(width::set));
        controls.add(ui.expressiveTextField("Change the button label", 16)
                .onChange(value -> button.text(value.isEmpty() ? "OK" : value)));
        final var time = ui.pickerField("Choose a time", android.R.drawable.ic_menu_recent_history);
        time.onClick(() -> ui.timeWheels("Time", LocalTime.now(), JustUI.TimeFormat.HOUR_24,
                selected -> time.text(selected.withSecond(0).withNano(0).toString())));
        controls.add(time);
        verticalLayout.add(controls);

        ui.add(ui.scrollView(verticalLayout).fillSize());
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
