/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.layout;

import android.content.Context;
import android.widget.LinearLayout;

public final class UI {
    private final Context context;

    public UI(Context context) {
        this.context = context;
    }

    public LinearStack vertical() {
        return new LinearStack(context, LinearLayout.VERTICAL);
    }

    public LinearStack horizontal() {
        return new LinearStack(context, LinearLayout.HORIZONTAL);
    }

    public OverlayStack stack() {
        return new OverlayStack(context);
    }
}
