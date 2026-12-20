/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.alperozturk.justcomponent.R;
import com.alperozturk.justcomponent.layout.Views;

import java.util.function.IntConsumer;

import static com.alperozturk.justcomponent.layout.Views.dp;

public final class ExpressiveNavigation extends LinearLayout {
    public enum Style { BAR, TABS }

    private final Style style;
    private int selected = -1;
    private IntConsumer listener;

    public ExpressiveNavigation(Context context) {
        this(context, Style.BAR);
    }

    public ExpressiveNavigation(Context context, Style style) {
        super(context);
        this.style = style;
        boolean tabs = style == Style.TABS;
        setGravity(Gravity.CENTER_VERTICAL);
        setBackground(Views.shape(context, R.color.jc_container, tabs ? Views.PILL : 0));

        Views.pad(this, tabs ? 4 : 8, 4);
    }

    public void addItem(int icon, CharSequence label) {
        Item item = new Item(getContext(), icon, label);
        int index = getChildCount();
        item.setOnClickListener(_ -> select(index));
        Views.weighted(this, item, 0);

        if (selected == -1) {
            selected = index;
            item.setSelected(true);
        }
    }

    public void setOnItemSelectedListener(IntConsumer listener) {
        this.listener = listener;
    }

    public int getSelectedIndex() {
        return selected;
    }

    public void select(int index) {
        if (index < 0 || index >= getChildCount()) throw new IndexOutOfBoundsException(Integer.toString(index));
        if (index == selected) return;
        getChildAt(selected).setSelected(false);
        selected = index;
        getChildAt(index).setSelected(true);

        if (listener != null) listener.accept(index);
    }

    private final class Item extends LinearLayout {
        private final View indicator;
        private final ImageView icon;
        private final TextView label;

        Item(Context context, int image, CharSequence title) {
            super(context);
            setOrientation(VERTICAL);
            setGravity(Gravity.CENTER);
            setFocusable(true);
            setContentDescription(title);
            setMinimumHeight(dp(context, Views.TOUCH));
            boolean bar = style == Style.BAR;
            label = Views.text(context, title, bar ? 12 : 14, R.color.jc_muted, true);
            label.setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);
            label.setGravity(Gravity.CENTER);
            icon = new ImageView(context);
            if (bar) {
                Views.pad(this, 0, 6);
                icon.setImageResource(image);
                Views.pad(icon, 0, 4);
                addView(icon, dp(context, 64), dp(context, 32));
                Views.add(this, label, 4);
                indicator = icon;
            } else {
                Views.pad(label, 6, 8);
                label.setMinHeight(dp(context, 40));
                Views.add(this, label, 0);
                indicator = label;
            }
            setForeground(Views.ripple(context, null));

            setSelected(false);
        }

        @Override
        public void setSelected(boolean selected) {
            super.setSelected(selected);
            if (indicator == null) return;
            Context context = getContext();
            boolean bar = style == Style.BAR;
            int fill = bar ? R.color.jc_tonal : R.color.jc_primary;
            int ink = bar ? R.color.jc_on_tonal : R.color.jc_on_primary;
            indicator.setBackground(selected ? Views.shape(context, fill, Views.PILL) : null);
            icon.setImageTintList(ColorStateList.valueOf(context.getColor(selected ? ink : R.color.jc_muted)));

            label.setTextColor(context.getColor(selected ? bar ? R.color.jc_ink : ink : R.color.jc_muted));
        }

        @Override
        public boolean onKeyDown(int keyCode, KeyEvent event) {
            if (keyCode != KeyEvent.KEYCODE_DPAD_LEFT && keyCode != KeyEvent.KEYCODE_DPAD_RIGHT) {
                return super.onKeyDown(keyCode, event);
            }
            int direction = keyCode == KeyEvent.KEYCODE_DPAD_LEFT ? -1 : 1;
            int next = ExpressiveNavigation.this.indexOfChild(this)
                    + (getLayoutDirection() == LAYOUT_DIRECTION_RTL ? -direction : direction);
            View item = ExpressiveNavigation.this.getChildAt(next);
            if (item == null) return false;
            select(next);
            item.requestFocus();

            return true;
        }

        @Override
        public CharSequence getAccessibilityClassName() {
            return "android.app.ActionBar$Tab";
        }
    }
}
