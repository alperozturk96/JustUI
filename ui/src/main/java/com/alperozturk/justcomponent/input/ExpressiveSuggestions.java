/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.input;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;

import com.alperozturk.justcomponent.R;
import com.alperozturk.justcomponent.layout.Views;

import java.util.ArrayList;
import java.util.List;

public final class ExpressiveSuggestions extends AutoCompleteTextView {
    public ExpressiveSuggestions(Context context) {
        super(context);
        setSingleLine();
        setThreshold(1);
        Fields.style(this, false, false);

        setDropDownBackgroundDrawable(Views.shape(context, R.color.jc_container, Views.MEDIUM));
    }

    public void setSuggestions(List<String> labels) {
        setAdapter(new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, new ArrayList<>(labels)) {
            @Override
            public View getView(int position, View recycled, ViewGroup parent) {
                TextView text = (TextView) super.getView(position, recycled, parent);
                text.setTextColor(getContext().getColor(R.color.jc_ink));
                text.setMinHeight(Views.dp(getContext(), Views.TOUCH));

                return text;
            }
        });
    }
}
