/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.sample;

import android.app.Activity;
import android.text.format.DateFormat;
import android.widget.LinearLayout;

import com.alperozturk.justcomponent.dialog.PickerSheet;
import com.alperozturk.justcomponent.dialog.PickerSheet.Style;
import com.alperozturk.justcomponent.dialog.PickerSheet.TimeFormat;
import com.alperozturk.justcomponent.input.ExpressiveSuggestions;
import com.alperozturk.justcomponent.input.ExpressiveTextField;
import com.alperozturk.justcomponent.input.PickerField;
import com.alperozturk.justcomponent.layout.Views;
import com.alperozturk.justcomponent.navigation.ExpressiveNavigation;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.List;
import java.util.Locale;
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
        LinearLayout input = section(R.string.input);
        ExpressiveNavigation tabs = tabs(input, R.string.single, R.string.multi);
        ExpressiveTextField note = new ExpressiveTextField(activity, activity.getText(R.string.hint), NOTE_LIMIT, false);
        tabs.setOnItemSelectedListener(index -> {
            note.setSingleLine(index == 0);
            note.setMinHeight(Views.dp(activity, index == 0 ? Views.FIELD : Views.FIELD * 2));
        });
        Views.add(input, note, 14);
        ExpressiveSuggestions search = new ExpressiveSuggestions(activity);
        search.setHint(R.string.search_hint);
        search.setSuggestions(List.of(activity.getString(R.string.buttons), activity.getString(R.string.icons),
                activity.getString(R.string.pickers), activity.getString(R.string.dialogs),
                activity.getString(R.string.progress), activity.getString(R.string.sheets)));
        Views.icons(search, R.drawable.ic_search, 0);
        search.setOnClickListener(_ -> search.showDropDown());
        Views.add(section(R.string.search), search, 0);

        pickers();
    }

    private ExpressiveNavigation tabs(LinearLayout card, int first, int second) {
        ExpressiveNavigation tabs = new ExpressiveNavigation(activity, ExpressiveNavigation.Style.TABS);
        tabs.addItem(0, activity.getText(first));
        tabs.addItem(0, activity.getText(second));
        Views.add(card, tabs, 0);

        return tabs;
    }

    private void pickers() {
        LinearLayout card = section(R.string.pickers);
        ExpressiveNavigation style = tabs(card, R.string.standard_picker, R.string.wheel_picker);
        style.setOnItemSelectedListener(index -> pickerStyle = index == 0 ? Style.STANDARD : Style.WHEELS);
        DateTimeFormatter day = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM);
        PickerField dayField = new PickerField(activity, day.format(date), R.drawable.ic_calendar);
        dayField.setOnClickListener(_ -> PickerSheet.date(activity, date, pickerStyle, selected -> {
            date = selected;
            dayField.setText(day.format(date));
        }));
        Views.add(card, dayField, 12);

        timeFields(card);
    }

    private void timeFields(LinearLayout card) {
        Locale locale = activity.getResources().getConfiguration().getLocales().get(0);
        DateTimeFormatter clock12 = DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(locale, "hm"), locale);
        DateTimeFormatter clock24 = DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(locale, "Hm"), locale);
        PickerField field12 = new PickerField(activity, "", R.drawable.ic_clock);
        PickerField field24 = new PickerField(activity, "", R.drawable.ic_clock);
        Consumer<LocalTime> update = selected -> {
            time = selected;
            field12.setText(activity.getString(R.string.time_12, clock12.format(time)));
            field24.setText(activity.getString(R.string.time_24, clock24.format(time)));
        };
        update.accept(time);
        field12.setOnClickListener(_ -> PickerSheet.time(activity, time, pickerStyle, TimeFormat.HOUR_12, update));
        field24.setOnClickListener(_ -> PickerSheet.time(activity, time, pickerStyle, TimeFormat.HOUR_24, update));
        Views.add(card, field12, 12);

        Views.add(card, field24, 12);
    }
}
