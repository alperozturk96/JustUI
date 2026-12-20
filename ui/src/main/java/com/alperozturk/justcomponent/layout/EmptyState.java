/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.layout;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.Gravity;

import com.alperozturk.justcomponent.R;
import com.alperozturk.justcomponent.image.FixedSizeImageView;

public final class EmptyState extends LinearStack {
    public EmptyState(Context context) {
        super(context);

        centerHorizontally().padding(Views.MEDIUM, Views.LARGE);
    }

    public EmptyState(Context context, int icon, CharSequence title, CharSequence message) {
        this(context);
        final var image = new FixedSizeImageView(context);
        image.setImageResource(icon);
        image.setImageTintList(ColorStateList.valueOf(context.getColor(R.color.jc_on_tonal)));
        add(image).frame(72, 72)
                .background(R.color.jc_tonal)
                .cornerRadius(Views.LARGE)
                .padding(18);
        final var heading = Views.heading(context, title, 22);
        heading.setGravity(Gravity.CENTER);
        add(heading).marginTop(16);
        final var detail = Views.text(context, message, 14, R.color.jc_muted, false);
        detail.setGravity(Gravity.CENTER);

        add(detail).marginTop(6);
    }
}
