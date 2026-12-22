/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.text.format.DateFormat;
import android.view.Gravity;
import android.view.ViewGroup;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

import static com.alperozturk.justui.Units.dp;
import static com.alperozturk.justui.Units.sp;

public abstract class Presentations extends Components {
    public enum TimeFormat { SYSTEM, HOUR_12, HOUR_24 }

    public abstract Context context();

    public Dialog bottomSheet(CharSequence title, Element<?, ?> content) {
        final var dialog = new Dialog(context());
        dialog.requestWindowFeature(android.view.Window.FEATURE_NO_TITLE);
        final var body = vertical(dp(16), text(title, sp(22)).bold(), content).padding(dp(24));
        dialog.setContentView(build(scroll(body)));
        dialog.setCanceledOnTouchOutside(true);
        final var window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL);
        int width = Math.min(context().getResources().getDisplayMetrics().widthPixels, Placement.pixels(context(), 560));
        window.setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.show();

        return dialog;
    }

    public Dialog dialog(CharSequence title, Element<?, ?> body) {
        return new AlertDialog.Builder(context()).setTitle(title).setView(build(body)).show();
    }

    public Dialog confirm(CharSequence title, CharSequence message, Runnable accept) {
        return confirm(title, message, context().getText(android.R.string.ok), accept);
    }

    public Dialog confirm(CharSequence title, CharSequence message, CharSequence action, Runnable accept) {
        return new AlertDialog.Builder(context()).setTitle(title).setMessage(message)
                .setNegativeButton(android.R.string.cancel, null)
                .setPositiveButton(action, (_, _) -> accept.run()).show();
    }

    public Dialog choiceSheet(CharSequence title, List<? extends CharSequence> options, int selected, IntConsumer pick) {
        final var dialog = new AlertDialog.Builder(context()).setTitle(title)
                .setSingleChoiceItems(options.toArray(new CharSequence[0]), selected, (sheet, index) -> {
                    sheet.dismiss();

                    pick.accept(index);
                }).create();
        dialog.getWindow().setGravity(Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL);
        dialog.show();

        return dialog;
    }

    public Dialog datePicker(LocalDate initial, Consumer<LocalDate> pick) {
        final var dialog = new DatePickerDialog(context(), (_, year, month, day) ->
                pick.accept(LocalDate.of(year, month + 1, day)),
                initial.getYear(), initial.getMonthValue() - 1, initial.getDayOfMonth());
        dialog.show();

        return dialog;
    }

    public Dialog dateWheels(CharSequence title, LocalDate initial, Consumer<LocalDate> pick) {
        return Wheels.date(this, title, initial, pick);
    }

    public Dialog timeWheels(CharSequence title, LocalTime initial, TimeFormat format, Consumer<LocalTime> pick) {
        return Wheels.time(this, title, initial, fullDay(format), pick);
    }

    private boolean fullDay(TimeFormat format) {
        return switch (format) {
            case SYSTEM -> DateFormat.is24HourFormat(context());
            case HOUR_12 -> false;
            case HOUR_24 -> true;
        };
    }

    public Dialog timePicker(LocalTime initial, Consumer<LocalTime> pick) {
        return timePicker(initial, TimeFormat.SYSTEM, pick);
    }

    public Dialog timePicker(LocalTime initial, TimeFormat format, Consumer<LocalTime> pick) {
        final var dialog = new TimePickerDialog(context(), (_, hour, minute) ->
                pick.accept(initial.withHour(hour).withMinute(minute)),
                initial.getHour(), initial.getMinute(), fullDay(format));
        dialog.show();

        return dialog;
    }
}
