/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.dialog;

import android.app.Activity;
import android.content.Context;
import android.text.format.DateFormat;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.View;
import android.widget.DatePicker;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.TimePicker;

import com.alperozturk.justcomponent.R;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.Consumer;

import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;

public final class PickerSheet {
    public enum Style { STANDARD, WHEELS }

    public enum TimeFormat { SYSTEM, HOUR_12, HOUR_24 }

    private PickerSheet() {}

    public static BottomSheet date(Activity activity, LocalDate value, Consumer<LocalDate> choose) {
        return date(activity, value, Style.STANDARD, choose);
    }

    public static BottomSheet date(Activity activity, LocalDate value, Style style, Consumer<LocalDate> choose) {
        DatePicker picker = new DatePicker(pickerContext(activity, style));
        picker.init(value.getYear(), value.getMonthValue() - 1, value.getDayOfMonth(), null);

        return show(activity, R.string.jc_date, picker, style, () ->
                choose.accept(LocalDate.of(picker.getYear(), picker.getMonth() + 1, picker.getDayOfMonth())));
    }

    public static BottomSheet time(Activity activity, LocalTime value, Consumer<LocalTime> choose) {
        return time(activity, value, Style.STANDARD, TimeFormat.SYSTEM, choose);
    }

    public static BottomSheet time(Activity activity, LocalTime value, Style style, TimeFormat format,
                                   Consumer<LocalTime> choose) {
        TimePicker picker = new TimePicker(pickerContext(activity, style));
        picker.setIs24HourView(switch (format) {
            case SYSTEM -> DateFormat.is24HourFormat(activity);
            case HOUR_12 -> false;
            case HOUR_24 -> true;
        });
        picker.setHour(value.getHour());
        picker.setMinute(value.getMinute());

        return show(activity, R.string.jc_time, picker, style, () ->
                choose.accept(value.withHour(picker.getHour()).withMinute(picker.getMinute())));
    }

    private static Context pickerContext(Activity activity, Style style) {
        return style == Style.WHEELS ? new ContextThemeWrapper(activity, R.style.jc_wheel_pickers) : activity;
    }

    private static BottomSheet show(Activity activity, int title, View picker, Style style, Runnable choose) {
        BottomSheet sheet = new BottomSheet(activity, activity.getText(title));
        HorizontalScrollView viewport = new HorizontalScrollView(activity);
        viewport.setFillViewport(true);
        viewport.setHorizontalScrollBarEnabled(false);
        FrameLayout center = new FrameLayout(activity);
        center.addView(picker, new FrameLayout.LayoutParams(WRAP_CONTENT, WRAP_CONTENT, Gravity.CENTER));
        viewport.addView(center);
        sheet.addContent(viewport);
        boolean wheels = style == Style.WHEELS;
        CharSequence cancel = wheels ? null : activity.getText(android.R.string.cancel);
        CharSequence confirm = activity.getText(wheels ? R.string.jc_done : android.R.string.ok);
        sheet.addActions(cancel, confirm, () -> {
            picker.clearFocus();
            choose.run();
        });
        sheet.show();

        return sheet;
    }
}
