/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.dialog;

import android.app.Activity;
import android.widget.LinearLayout;

import com.alperozturk.justcomponent.button.ButtonStyle;
import com.alperozturk.justcomponent.button.ExpressiveButton;
import com.alperozturk.justcomponent.layout.Views;

import java.util.List;
import java.util.function.IntConsumer;

public final class ChoiceSheet {
    private ChoiceSheet() {}

    public static BottomSheet show(Activity activity, CharSequence title, List<? extends CharSequence> labels,
                                   int selected, IntConsumer choose) {
        BottomSheet sheet = new BottomSheet(activity, title);
        LinearLayout options = Views.column(activity);
        for (int i = 0; i < labels.size(); i++) {
            int index = i;
            ExpressiveButton row = new ExpressiveButton(activity, labels.get(i), ButtonStyle.ROW);
            row.setSelected(i == selected);
            row.setOnClickListener(_ -> {
                sheet.dismiss();
                choose.accept(index);
            });
            Views.add(options, row, i == 0 ? 0 : 6);
        }
        sheet.addContent(options);
        sheet.show();

        return sheet;
    }
}
