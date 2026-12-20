/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.layout;

import android.content.Context;
import android.widget.FrameLayout;

import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;

public class OverlayStack extends FrameLayout implements Container<OverlayStack> {
    public OverlayStack(Context context) {
        super(context);
    }

    @Override
    public OverlayStack view() {
        return this;
    }

    @Override
    protected LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(WRAP_CONTENT, WRAP_CONTENT);
    }
}
