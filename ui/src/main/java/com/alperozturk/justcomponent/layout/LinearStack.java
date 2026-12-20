/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.layout;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.alperozturk.justcomponent.layout.Views.dp;

public class LinearStack extends LinearLayout implements Container<LinearStack> {
    private boolean equalSizes;

    public LinearStack(Context context) {
        this(context, VERTICAL);
    }

    public LinearStack(Context context, int orientation) {
        super(context);
        setOrientation(orientation);

        if (orientation == HORIZONTAL) {
            setGravity(Gravity.CENTER_VERTICAL);
            setBaselineAligned(false);
        }
    }

    @Override
    public LinearStack view() {
        return this;
    }

    public LinearStack spacing(int gap) {
        if (gap < 0) throw new IllegalArgumentException("Spacing must be nonnegative");
        int size = dp(getContext(), gap);
        final var divider = new GradientDrawable();
        divider.setColor(Color.TRANSPARENT);
        divider.setSize(size, size);
        setDividerDrawable(gap == 0 ? null : divider);
        setShowDividers(gap == 0 ? SHOW_DIVIDER_NONE : SHOW_DIVIDER_MIDDLE);

        return this;
    }

    public LinearStack equalWidths() {
        if (getOrientation() != HORIZONTAL) throw new IllegalStateException("Equal widths require a horizontal layout");

        return distribute();
    }

    public LinearStack equalHeights() {
        if (getOrientation() != VERTICAL) throw new IllegalStateException("Equal heights require a vertical layout");

        return distribute();
    }

    private LinearStack distribute() {
        equalSizes = true;
        setMeasureWithLargestChildEnabled(true);
        for (int i = 0; i < getChildCount(); i++) {
            shareSpace(getChildAt(i));
        }
        requestLayout();

        return this;
    }

    @Override
    public void onViewAdded(View child) {
        super.onViewAdded(child);

        if (equalSizes) shareSpace(child);
    }

    private void shareSpace(View child) {
        if (child instanceof Space) return;

        Placement.distribute((LayoutParams) child.getLayoutParams(), getOrientation(), MATCH_PARENT);
    }

    public LinearStack spacer() {
        addView(new Space(getContext()), new LayoutParams(0, 0, 1));

        return this;
    }

    public LinearStack spacer(int size) {
        if (size < 0) throw new IllegalArgumentException("Spacer size must be nonnegative");
        int pixels = dp(getContext(), size);
        boolean horizontal = getOrientation() == HORIZONTAL;
        addView(new Space(getContext()), horizontal ? pixels : 0, horizontal ? 0 : pixels);

        return this;
    }

    @Override
    public LinearStack center() {
        setGravity(Gravity.CENTER);

        return this;
    }

    @Override
    public LinearStack centerVertically() {
        setVerticalGravity(Gravity.CENTER_VERTICAL);

        return this;
    }

    @Override
    public LinearStack centerHorizontally() {
        setHorizontalGravity(Gravity.CENTER_HORIZONTAL);

        return this;
    }

    public FrameLayout scrollable() {
        boolean vertical = getOrientation() == VERTICAL;
        FrameLayout scroll = vertical ? new ScrollView(getContext()) : new HorizontalScrollView(getContext());
        scroll.setVerticalScrollBarEnabled(false);
        scroll.setHorizontalScrollBarEnabled(false);
        final var params = getLayoutParams();
        if (getParent() instanceof ViewGroup parent) {
            int index = parent.indexOfChild(this);
            parent.removeViewAt(index);
            parent.addView(scroll, index, params);
        } else if (params != null) {
            scroll.setLayoutParams(params);
        }
        scroll.addView(this, vertical ? MATCH_PARENT : WRAP_CONTENT, vertical ? WRAP_CONTENT : MATCH_PARENT);

        return scroll;
    }
}
