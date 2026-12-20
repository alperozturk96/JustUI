/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.sample;

import android.app.Activity;
import android.widget.Toast;

import com.alperozturk.justcomponent.dialog.BottomSheet;
import com.alperozturk.justcomponent.layout.Views;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

import static com.alperozturk.justcomponent.R.color;

final class CreditsSheet {
    private static final String NOTICE = "justcomponent/NOTICE";
    private static final String LICENSE = "justcomponent/LICENSE";

    private CreditsSheet() {}

    static void show(Activity activity) {
        BottomSheet sheet = new BottomSheet(activity, activity.getText(R.string.credits));
        try {
            sheet.addContent(Views.text(activity, read(activity, NOTICE), 16, color.jc_primary, true));
            sheet.addContent(Views.text(activity, read(activity, LICENSE), 15, color.jc_ink, false));
        } catch (IOException exception) {
            Toast.makeText(activity, R.string.license_unavailable, Toast.LENGTH_SHORT).show();
            return;
        }

        sheet.show();
    }

    private static String read(Activity activity, String path) throws IOException {
        try (var stream = activity.getAssets().open(path);
             var reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            return reader.lines().collect(Collectors.joining("\n"));
        }
    }
}
