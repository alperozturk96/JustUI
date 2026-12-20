/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.input;

import android.content.Context;
import android.widget.Button;

import com.alperozturk.justcomponent.layout.Views;

public final class PickerField extends Button {
    public PickerField(Context context) {
        super(context, null, 0, 0);
        setAllCaps(false);
        setFocusable(true);

        Fields.style(this, true, false);
    }

    public PickerField(Context context, CharSequence value, int icon) {
        this(context);
        setText(value);

        Views.icons(this, 0, icon);
    }
}
