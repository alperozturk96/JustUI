/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.image;

import android.content.Context;
import android.widget.ImageView;

import static com.alperozturk.justcomponent.layout.Views.dp;

public final class FixedSizeImageView extends ImageView {
    private final int width;
    private final int height;

    public FixedSizeImageView(Context context) {
        this(context, 48, 48);
    }

    public FixedSizeImageView(Context context, int widthDp, int heightDp) {
        super(context);
        width = dp(context, widthDp);
        height = dp(context, heightDp);

        setScaleType(ScaleType.CENTER_CROP);
    }

    @Override
    protected void onMeasure(int widthSpec, int heightSpec) {
        setMeasuredDimension(resolveSize(width, widthSpec), resolveSize(height, heightSpec));
    }
}
