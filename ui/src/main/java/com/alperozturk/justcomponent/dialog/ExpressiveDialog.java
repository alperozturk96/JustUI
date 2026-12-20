/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.ScrollView;

import com.alperozturk.justcomponent.R;
import com.alperozturk.justcomponent.button.ButtonStyle;
import com.alperozturk.justcomponent.button.ExpressiveButton;
import com.alperozturk.justcomponent.button.ExpressiveIconButton;
import com.alperozturk.justcomponent.layout.Views;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.alperozturk.justcomponent.layout.Views.dp;

public class ExpressiveDialog extends Dialog implements View.OnAttachStateChangeListener {
    private static final int MAX_WIDTH = 560;
    private static final int DIALOG_MARGIN = 24;
    private final LinearLayout body;
    private final View host;

    public ExpressiveDialog(Activity activity, CharSequence title) {
        this(activity, title, false);
    }

    ExpressiveDialog(Activity activity, CharSequence title, boolean sheet) {
        super(activity);
        setOwnerActivity(activity);
        host = activity.getWindow().getDecorView();
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setCanceledOnTouchOutside(true);
        body = Views.column(activity);
        Views.pad(body, Views.LARGE, sheet ? 12 : Views.LARGE);
        ScrollView scroll = new ScrollView(activity);
        scroll.addView(body, MATCH_PARENT, WRAP_CONTENT);
        scroll.setVerticalScrollBarEnabled(false);
        GradientDrawable surface = Views.shape(activity, R.color.jc_surface, 28);
        if (sheet) {
            float radius = dp(activity, 32);
            surface.setCornerRadii(new float[]{radius, radius, radius, radius, 0, 0, 0, 0});
        }
        scroll.setBackground(surface);
        scroll.setClipToOutline(true);
        setContentView(scroll);
        addHeader(activity, title, sheet);

        configureWindow(activity, sheet);
    }

    private void configureWindow(Context context, boolean sheet) {
        Window window = getWindow();
        if (window == null) return;
        window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        window.setGravity(sheet ? Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL : Gravity.CENTER);
        int width = context.getResources().getConfiguration().screenWidthDp;
        int available = sheet ? width : width - 2 * DIALOG_MARGIN;

        window.setLayout(dp(context, Math.min(available, MAX_WIDTH)), WRAP_CONTENT);
    }

    private void addHeader(Context context, CharSequence title, boolean sheet) {
        LinearLayout row = Views.row(context);
        Views.weighted(row, Views.heading(context, title, 24), 0);
        if (sheet) {
            ExpressiveIconButton close = new ExpressiveIconButton(context, R.drawable.jc_close,
                    context.getText(android.R.string.cancel), ButtonStyle.TEXT);
            close.setOnClickListener(view -> cancel());
            row.addView(close);
        }

        Views.add(body, row, 0);
    }

    final void addGrip(View grip) {
        body.addView(grip, 0, new LinearLayout.LayoutParams(MATCH_PARENT, dp(grip.getContext(), 24)));
    }

    public void addContent(View content) {
        Views.add(body, content, Views.MEDIUM);
    }

    public void addActions(CharSequence negative, CharSequence positive, Runnable accept) {
        Context context = body.getContext();
        LinearLayout row = Views.row(context);
        row.setGravity(Gravity.END | Gravity.CENTER_VERTICAL);
        if (negative != null) {
            ExpressiveButton cancel = new ExpressiveButton(context, negative, ButtonStyle.TEXT);
            cancel.setOnClickListener(view -> cancel());
            Views.weighted(row, cancel, 0);
        }
        ExpressiveButton confirm = new ExpressiveButton(context, positive, ButtonStyle.FILLED);
        confirm.setOnClickListener(view -> {
            dismiss();
            if (accept != null) accept.run();
        });
        Views.weighted(row, confirm, negative == null ? 0 : 8);

        addContent(row);
    }

    public static ExpressiveDialog confirm(Activity activity, CharSequence title, CharSequence message,
                                           CharSequence action, Runnable accept) {
        ExpressiveDialog dialog = new ExpressiveDialog(activity, title);
        dialog.addContent(Views.text(activity, message, 16, R.color.jc_muted, false));
        dialog.addActions(activity.getText(android.R.string.cancel), action, accept);
        dialog.show();

        return dialog;
    }

    public static ExpressiveDialog error(Activity activity, CharSequence title, CharSequence message) {
        ExpressiveDialog dialog = new ExpressiveDialog(activity, title);
        dialog.addContent(Views.text(activity, message, 16, R.color.jc_error, false));
        dialog.addActions(null, activity.getText(android.R.string.ok), null);
        dialog.show();

        return dialog;
    }

    @Override
    protected void onStart() {
        super.onStart();

        host.addOnAttachStateChangeListener(this);
    }

    @Override
    protected void onStop() {
        host.removeOnAttachStateChangeListener(this);

        super.onStop();
    }

    @Override
    public void onViewAttachedToWindow(View view) {}

    @Override
    public void onViewDetachedFromWindow(View view) {
        dismiss();
    }
}
