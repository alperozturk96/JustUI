/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.sample;

import android.app.Activity;
import android.text.format.DateFormat;

import com.alperozturk.justcomponent.dialog.PickerSheet;
import com.alperozturk.justcomponent.dialog.PickerSheet.Style;
import com.alperozturk.justcomponent.dialog.PickerSheet.TimeFormat;
import com.alperozturk.justcomponent.input.ExpressiveSuggestions;
import com.alperozturk.justcomponent.input.ExpressiveTextField;
import com.alperozturk.justcomponent.input.PickerField;
import com.alperozturk.justcomponent.layout.LinearStack;
import com.alperozturk.justcomponent.layout.Views;
import com.alperozturk.justcomponent.navigation.ExpressiveNavigation;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.List;
import java.util.function.Consumer;

final class FieldsPage extends GalleryPage {
    private static final int NOTE_LIMIT = 240;
    private Style pickerStyle = Style.STANDARD;
    private LocalDate date = LocalDate.now();
    private LocalTime time = LocalTime.now();

    FieldsPage(Activity activity) {
        super(activity);
    }

    @Override
    void populate() {
        final var input = section(R.string.input).spacing(14);
        final var tabs = tabs(input, R.string.single, R.string.multi);
        final var note = new ExpressiveTextField(activity, activity.getText(R.string.hint), NOTE_LIMIT, false);
        final var field = input.add(note);
        tabs.setOnItemSelectedListener(index -> {
            note.setSingleLine(index == 0);
            field.minHeight(index == 0 ? Views.FIELD : Views.FIELD * 2);
        });

        final var search = new ExpressiveSuggestions(activity);
        search.setHint(R.string.search_hint);
        search.setSuggestions(List.of(activity.getString(R.string.buttons), activity.getString(R.string.icons),
                activity.getString(R.string.pickers), activity.getString(R.string.dialogs),
                activity.getString(R.string.progress), activity.getString(R.string.sheets)));
        Views.icons(search, R.drawable.ic_search, 0);
        section(R.string.search).add(search).onClick(search::showDropDown);

        pickers();
    }

    private ExpressiveNavigation tabs(LinearStack card, int first, int second) {
        final var tabs = new ExpressiveNavigation(activity, ExpressiveNavigation.Style.TABS);
        tabs.addItem(0, activity.getText(first));
        tabs.addItem(0, activity.getText(second));
        card.add(tabs);

        return tabs;
    }

    private void pickers() {
        final var card = section(R.string.pickers).spacing(12);
        final var style = tabs(card, R.string.standard_picker, R.string.wheel_picker);
        style.setOnItemSelectedListener(index -> pickerStyle = index == 0 ? Style.STANDARD : Style.WHEELS);
        final var day = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM);
        final var dayField = new PickerField(activity, day.format(date), R.drawable.ic_calendar);
        card.add(dayField).onClick(() -> PickerSheet.date(activity, date, pickerStyle, selected -> {
            date = selected;
            dayField.setText(day.format(date));
        }));

        timeFields(card);
    }

    private void timeFields(LinearStack card) {
        final var locale = activity.getResources().getConfiguration().getLocales().get(0);
        final var clock12 = DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(locale, "hm"), locale);
        final var clock24 = DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(locale, "Hm"), locale);
        final var field12 = new PickerField(activity, "", R.drawable.ic_clock);
        final var field24 = new PickerField(activity, "", R.drawable.ic_clock);
        final Consumer<LocalTime> update = selected -> {
            time = selected;
            field12.setText(activity.getString(R.string.time_12, clock12.format(time)));
            field24.setText(activity.getString(R.string.time_24, clock24.format(time)));
        };
        update.accept(time);
        card.add(field12).onClick(() -> PickerSheet.time(activity, time, pickerStyle, TimeFormat.HOUR_12, update));

        card.add(field24).onClick(() -> PickerSheet.time(activity, time, pickerStyle, TimeFormat.HOUR_24, update));
    }
}
