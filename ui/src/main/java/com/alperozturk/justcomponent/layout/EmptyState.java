/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.layout;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.alperozturk.justcomponent.R;
import com.alperozturk.justcomponent.image.FixedSizeImageView;

public final class EmptyState extends LinearLayout {
    public EmptyState(Context context) {
        super(context);
        setOrientation(VERTICAL);
        setGravity(Gravity.CENTER_HORIZONTAL);

        Views.pad(this, Views.MEDIUM, Views.LARGE);
    }

    public EmptyState(Context context, int icon, CharSequence title, CharSequence message) {
        this(context);
        FixedSizeImageView image = new FixedSizeImageView(context, 72, 72);
        image.setImageResource(icon);
        image.setImageTintList(ColorStateList.valueOf(context.getColor(R.color.jc_on_tonal)));
        image.setBackground(Views.shape(context, R.color.jc_tonal, Views.LARGE));
        Views.pad(image, 18, 18);
        addView(image, new LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT));
        TextView heading = Views.heading(context, title, 22);
        heading.setGravity(Gravity.CENTER);
        Views.add(this, heading, 16);
        TextView detail = Views.text(context, message, 14, R.color.jc_muted, false);
        detail.setGravity(Gravity.CENTER);

        Views.add(this, detail, 6);
    }
}
