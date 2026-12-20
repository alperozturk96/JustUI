/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.layout;

import android.content.Context;
import android.view.View;

public final class TopAppBar extends LinearStack {
    public TopAppBar(Context context) {
        super(context, HORIZONTAL);

        minHeight(64).padding(12, 4);
    }

    public TopAppBar(Context context, View leading, CharSequence title) {
        this(context);
        if (leading != null) add(leading);

        add(Views.heading(context, title, 21)).fillWidth().marginStart(8);
    }
}
