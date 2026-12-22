/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui;

import android.app.Dialog;
import android.content.Context;
import android.text.format.DateFormat;
import android.view.Gravity;
import android.widget.HorizontalScrollView;
import android.widget.NumberPicker;

import java.text.DateFormatSymbols;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.YearMonth;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Supplier;

final class Wheels {
    private static final int HALF_DAY = 12;
    private static final int YEAR_RANGE = 100;

    private Wheels() {}

    static Dialog date(Presentations ui, CharSequence title, LocalDate initial, Consumer<LocalDate> pick) {
        final var context = ui.context();
        final var year = wheel(context, Math.max(1, initial.getYear() - YEAR_RANGE),
                initial.getYear() + YEAR_RANGE, initial.getYear());
        final var month = wheel(context, 1, 12, initial.getMonthValue());
        final var day = wheel(context, 1, initial.lengthOfMonth(), initial.getDayOfMonth());
        NumberPicker.OnValueChangeListener updateDays = (_, _, _) ->
                day.setMaxValue(YearMonth.of(year.getValue(), month.getValue()).lengthOfMonth());
        year.setOnValueChangedListener(updateDays);
        month.setOnValueChangedListener(updateDays);
        final var row = ui.horizontalLayout().centerContent();
        for (char part : DateFormat.getDateFormatOrder(context)) {
            row.add(switch (part) {
                case 'y' -> year;
                case 'M' -> month;
                default -> day;
            });
        }

        return show(ui, title, row, () -> LocalDate.of(year.getValue(), month.getValue(), day.getValue()), pick);
    }

    static Dialog time(Presentations ui, CharSequence title, LocalTime initial, boolean fullDay,
                       Consumer<LocalTime> pick) {
        final var context = ui.context();
        int hour = initial.getHour();
        final var hours = fullDay ? wheel(context, 0, 23, hour)
                : wheel(context, 1, HALF_DAY, (hour + HALF_DAY - 1) % HALF_DAY + 1);
        final var minutes = wheel(context, 0, 59, initial.getMinute());
        final var row = ui.horizontalLayout().centerContent().add(hours).add(minutes);
        final var period = wheel(context, 0, 1, hour / HALF_DAY);
        if (!fullDay) {
            period.setDisplayedValues(DateFormatSymbols.getInstance(locale(context)).getAmPmStrings());
            row.add(period);
        }

        return show(ui, title, row, () -> {
            int selected = fullDay ? hours.getValue() : hours.getValue() % HALF_DAY + period.getValue() * HALF_DAY;

            return initial.withHour(selected).withMinute(minutes.getValue());
        }, pick);
    }

    private static Locale locale(Context context) {
        return context.getResources().getConfiguration().getLocales().get(0);
    }

    private static NumberPicker wheel(Context context, int min, int max, int selected) {
        final var wheel = new NumberPicker(context);
        wheel.setMinValue(min);
        wheel.setMaxValue(max);
        wheel.setValue(selected);
        wheel.setFormatter(value -> String.format(locale(context), "%02d", value));

        return wheel;
    }

    private static <T> Dialog show(Presentations ui, CharSequence title, JustUI.horizontalLayout row,
                                   Supplier<T> selection, Consumer<T> pick) {
        final var scroll = new HorizontalScrollView(ui.context());
        scroll.setFillViewport(true);
        scroll.addView(ui.build(row));
        final var confirm = ui.expressiveButton(android.R.string.ok);
        final var sheet = ui.bottomSheet(title, ui.verticalLayout().add(scroll).add(confirm));
        confirm.onClick(() -> {
            scroll.clearFocus();
            final var value = selection.get();
            sheet.dismiss();

            pick.accept(value);
        });

        return sheet;
    }
}
