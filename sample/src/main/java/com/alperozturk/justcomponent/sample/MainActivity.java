/*
 * Copyright © 2026 Alper Öztürk.
 * SPDX-License-Identifier: LicenseRef-JustComponent-1.0
 * See LICENSE for details.
 */

package com.alperozturk.justcomponent.sample;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;

import com.alperozturk.justcomponent.button.ButtonStyle;
import com.alperozturk.justcomponent.button.ExpressiveIconButton;
import com.alperozturk.justcomponent.image.FixedSizeImageView;
import com.alperozturk.justcomponent.layout.TopAppBar;
import com.alperozturk.justcomponent.layout.Views;
import com.alperozturk.justcomponent.navigation.ExpressiveNavigation;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.alperozturk.justcomponent.R.color;
import static com.alperozturk.justcomponent.layout.Views.dp;

import java.util.Objects;

public final class MainActivity extends Activity {
    private static final String THEME = "theme";
    private static final String DARK = "dark";
    private static final String PAGE = "page";
    private static final int MAX_WIDTH = 680;
    private static final int[] TITLES = {R.string.controls, R.string.fields, R.string.feedback, R.string.dialogs};
    private static final int[] ICONS = {R.drawable.ic_controls, R.drawable.ic_fields,
            R.drawable.ic_feedback, R.drawable.ic_dialogs};
    private final FrameLayout[] pages = new FrameLayout[TITLES.length];
    private ExpressiveNavigation navigation;

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        var preferences = base.getSharedPreferences(THEME, MODE_PRIVATE);
        if (!preferences.contains(DARK)) return;
        Configuration override = new Configuration();
        override.uiMode = preferences.getBoolean(DARK, false)
                ? Configuration.UI_MODE_NIGHT_YES : Configuration.UI_MODE_NIGHT_NO;

        applyOverrideConfiguration(override);
    }

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        boolean dark = getResources().getConfiguration().isNightModeActive();
        LinearLayout root = Views.column(this);
        root.setBackgroundColor(getColor(color.jc_background));
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        int width = Math.min(dp(this, MAX_WIDTH), getResources().getDisplayMetrics().widthPixels);
        root.addView(toolbar(dark), width, WRAP_CONTENT);
        FrameLayout content = new FrameLayout(this);
        root.addView(content, new LinearLayout.LayoutParams(width, 0, 1));
        navigation = new ExpressiveNavigation(this);
        for (int i = 0; i < TITLES.length; i++) {
            navigation.addItem(ICONS[i], getText(TITLES[i]));
            pages[i] = new FrameLayout(this);
            content.addView(pages[i]);
        }
        root.addView(navigation, width, WRAP_CONTENT);
        setContentView(root);
        navigation.select(state == null ? 0 : state.getInt(PAGE));
        show(navigation.getSelectedIndex());
        navigation.setOnItemSelectedListener(this::show);

        applyInsets(root, dark);
    }

    private TopAppBar toolbar(boolean dark) {
        FixedSizeImageView brand = new FixedSizeImageView(this, 36, 36);
        brand.setImageResource(R.drawable.ic_brand);
        TopAppBar toolbar = new TopAppBar(this, brand, getText(R.string.app_name));
        ExpressiveIconButton credits = new ExpressiveIconButton(this, R.drawable.ic_info,
                getText(R.string.credits), ButtonStyle.TEXT);
        credits.setOnClickListener(_ -> CreditsSheet.show(this));
        toolbar.addView(credits);
        ExpressiveIconButton theme = new ExpressiveIconButton(this, dark ? R.drawable.ic_sun : R.drawable.ic_moon,
                getText(dark ? R.string.light : R.string.dark), ButtonStyle.ROW);
        theme.setOnClickListener(_ -> {
            getSharedPreferences(THEME, MODE_PRIVATE).edit().putBoolean(DARK, !dark).apply();
            recreate();
        });
        toolbar.addView(theme);

        return toolbar;
    }

    private void show(int index) {
        View focus = getCurrentFocus();
        if (focus != null) {
            Objects.requireNonNull(getWindow().getInsetsController()).hide(WindowInsets.Type.ime());
            focus.clearFocus();
        }
        for (int i = 0; i < pages.length; i++) {
            pages[i].setVisibility(i == index ? View.VISIBLE : View.GONE);
        }
        if (pages[index].getChildCount() != 0) return;
        GalleryPage page = switch (index) {
            case 0 -> new ControlsPage(this);
            case 1 -> new FieldsPage(this);
            case 2 -> new FeedbackPage(this);
            case 3 -> new DialogsPage(this);
            default -> throw new IllegalArgumentException();
        };
        ScrollView scroll = new ScrollView(this);
        scroll.setVerticalScrollBarEnabled(false);
        scroll.addView(page.build(TITLES[index]), MATCH_PARENT, WRAP_CONTENT);

        pages[index].addView(page.wrap(scroll));
    }

    private void applyInsets(View root, boolean dark) {
        int lightBars = WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                | WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS;
        Objects.requireNonNull(getWindow().getInsetsController()).setSystemBarsAppearance(dark ? 0 : lightBars, lightBars);

        root.setOnApplyWindowInsetsListener((view, insets) -> {
            Insets safe = insets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout()
                    | WindowInsets.Type.ime());
            view.setPadding(safe.left, safe.top, safe.right, safe.bottom);
            return WindowInsets.CONSUMED;
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        state.putInt(PAGE, navigation.getSelectedIndex());

        super.onSaveInstanceState(state);
    }
}
