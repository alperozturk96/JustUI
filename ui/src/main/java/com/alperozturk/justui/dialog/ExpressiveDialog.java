/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustUI-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justui.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.Window;

import com.alperozturk.justui.R;
import com.alperozturk.justui.button.ButtonStyle;
import com.alperozturk.justui.button.ExpressiveButton;
import com.alperozturk.justui.button.ExpressiveIconButton;
import com.alperozturk.justui.layout.LinearStack;
import com.alperozturk.justui.layout.UI;
import com.alperozturk.justui.layout.Views;

import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.alperozturk.justui.layout.Views.dp;

public class ExpressiveDialog extends Dialog implements View.OnAttachStateChangeListener {
    private static final int MAX_WIDTH = 560;
    private static final int DIALOG_MARGIN = 24;
    private final LinearStack body;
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
        body = new UI(activity).vertical().padding(Views.LARGE, sheet ? 12 : Views.LARGE);
        final var scroll = body.scrollable();
        GradientDrawable surface = Views.shape(activity, R.color.justui_surface, 28);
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
        final var row = body.horizontal();
        row.add(Views.heading(context, title, 24)).fillWidth();
        if (!sheet) return;
        final var close = new ExpressiveIconButton(context, R.drawable.justui_close,
                context.getText(android.R.string.cancel), ButtonStyle.TEXT);

        row.add(close).onClick(this::cancel);
    }

    final void addGrip(View grip) {
        body.prepend(grip).height(24);
    }

    public void addContent(View content) {
        body.add(content).fillWidth().marginTop(Views.MEDIUM);
    }

    public void addActions(CharSequence negative, CharSequence positive, Runnable accept) {
        Context context = body.getContext();
        final var row = body.horizontal().marginTop(Views.MEDIUM).spacing(8).equalWidths();
        if (negative != null) {
            final var cancel = new ExpressiveButton(context, negative, ButtonStyle.TEXT);
            row.add(cancel).onClick(this::cancel);
        }
        final var confirm = new ExpressiveButton(context, positive, ButtonStyle.FILLED);

        row.add(confirm).onClick(() -> {
            dismiss();
            if (accept != null) accept.run();
        });
    }

    public static ExpressiveDialog confirm(Activity activity, CharSequence title, CharSequence message,
                                           CharSequence action, Runnable accept) {
        ExpressiveDialog dialog = new ExpressiveDialog(activity, title);
        dialog.addContent(Views.text(activity, message, 16, R.color.justui_muted, false));
        dialog.addActions(activity.getText(android.R.string.cancel), action, accept);
        dialog.show();

        return dialog;
    }

    public static ExpressiveDialog error(Activity activity, CharSequence title, CharSequence message) {
        ExpressiveDialog dialog = new ExpressiveDialog(activity, title);
        dialog.addContent(Views.text(activity, message, 16, R.color.justui_error, false));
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
