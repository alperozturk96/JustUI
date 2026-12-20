/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.layout;

import android.content.Context;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

public final class TopAppBar extends LinearLayout {
    public TopAppBar(Context context) {
        super(context);
        setGravity(Gravity.CENTER_VERTICAL);
        setMinimumHeight(Views.dp(context, 64));

        Views.pad(this, 12, 4);
    }

    public TopAppBar(Context context, View leading, CharSequence title) {
        this(context);
        if (leading != null) {
            addView(leading, new LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT));
        }
        TextView heading = Views.heading(context, title, 21);

        Views.weighted(this, heading, 8);
    }
}
