/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.sample;

import android.app.Activity;

import com.alperozturk.justcomponent.button.ButtonStyle;
import com.alperozturk.justcomponent.button.ExpressiveButton;
import com.alperozturk.justcomponent.dialog.BottomSheet;
import com.alperozturk.justcomponent.dialog.ChoiceSheet;
import com.alperozturk.justcomponent.dialog.ExpressiveDialog;
import com.alperozturk.justcomponent.layout.LinearStack;
import com.alperozturk.justcomponent.layout.Views;
import com.alperozturk.justcomponent.progress.ExpressiveProgress;

import java.util.Arrays;

import static com.alperozturk.justcomponent.R.color;

final class DialogsPage extends GalleryPage {
    private static final int ACTION_GAP = 10;
    private int selected;

    DialogsPage(Activity activity) {
        super(activity);
    }

    @Override
    void populate() {
        final var alerts = section(R.string.dialog_group).spacing(ACTION_GAP);
        action(alerts, R.string.confirm, R.drawable.ic_dialogs, () ->
                ExpressiveDialog.confirm(activity, activity.getText(R.string.confirm_title),
                        activity.getText(R.string.confirm_body), activity.getText(R.string.save_action),
                        () -> toast(activity.getText(R.string.saved))));
        action(alerts, R.string.error, R.drawable.ic_error, () ->
                ExpressiveDialog.error(activity, activity.getText(R.string.error_title),
                        activity.getText(R.string.error_body)));
        final var sheets = section(R.string.sheets).spacing(ACTION_GAP);
        action(sheets, R.string.sheet, R.drawable.ic_sheet, this::sheet);

        action(sheets, R.string.choice, R.drawable.ic_controls, this::choose);
    }

    private void action(LinearStack group, int label, int icon, Runnable action) {
        final var button = new ExpressiveButton(activity, activity.getText(label), ButtonStyle.ROW);
        Views.icons(button, icon, R.drawable.ic_arrow);

        group.add(button).onClick(action);
    }

    private void sheet() {
        BottomSheet sheet = new BottomSheet(activity, activity.getText(R.string.sheet));
        sheet.addContent(Views.text(activity, activity.getText(R.string.sheet_body), 16, color.jc_muted, false));
        sheet.addContent(new ExpressiveProgress(activity));

        sheet.show();
    }

    private void choose() {
        var colors = Arrays.asList(activity.getResources().getStringArray(R.array.colors));

        ChoiceSheet.show(activity, activity.getText(R.string.choice), colors, selected, index -> {
            selected = index;
            toast(colors.get(index));
        });
    }
}
