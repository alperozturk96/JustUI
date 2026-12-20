/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui.dialog;

import android.app.Activity;

import com.alperozturk.justui.button.ButtonStyle;
import com.alperozturk.justui.button.ExpressiveButton;
import com.alperozturk.justui.layout.UI;

import java.util.List;
import java.util.function.IntConsumer;

public final class ChoiceSheet {
    private ChoiceSheet() {}

    public static BottomSheet show(Activity activity, CharSequence title, List<? extends CharSequence> labels,
                                   int selected, IntConsumer choose) {
        BottomSheet sheet = new BottomSheet(activity, title);
        final var options = new UI(activity).vertical().spacing(6);
        for (int i = 0; i < labels.size(); i++) {
            int index = i;
            ExpressiveButton row = new ExpressiveButton(activity, labels.get(i), ButtonStyle.ROW);
            row.setSelected(i == selected);
            options.add(row).onClick(() -> {
                sheet.dismiss();
                choose.accept(index);
            });
        }
        sheet.addContent(options);
        sheet.show();

        return sheet;
    }
}
