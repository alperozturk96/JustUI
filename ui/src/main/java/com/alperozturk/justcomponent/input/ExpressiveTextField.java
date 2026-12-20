/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.input;

import android.content.Context;
import android.text.InputFilter;
import android.widget.EditText;

public final class ExpressiveTextField extends EditText {
    public ExpressiveTextField(Context context) {
        super(context);
        setSingleLine();

        Fields.style(this, false, false);
    }

    public ExpressiveTextField(Context context, CharSequence hint, int limit, boolean multiline) {
        this(context);
        setHint(hint);
        setSingleLine(!multiline);

        if (limit > 0) {
            setFilters(new InputFilter[]{new InputFilter.LengthFilter(limit)});
        }
    }

    @Override
    public void setError(CharSequence error) {
        super.setError(error);

        Fields.style(this, false, error != null);
    }
}
