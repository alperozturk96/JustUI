# JustUI

**JustUI by Alper Öztürk** is a pure Java library for building native Android screens with Material 3 and Material 3 Expressive styling. Create layouts in Java. The library has no third-party runtime dependencies.

## Example

This activity displays one time and lets the user edit it with either a clock or scrolling wheels. Both pickers open at the current selection. Confirming a change updates the same heading.

```java
package com.example.justuidemo;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

import com.alperozturk.justui.button.ButtonStyle;
import com.alperozturk.justui.button.ExpressiveButton;
import com.alperozturk.justui.dialog.PickerSheet;
import com.alperozturk.justui.layout.UI;
import com.alperozturk.justui.layout.Views;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import static com.alperozturk.justui.R.color;

public final class TimeActivity extends Activity {
    private static final DateTimeFormatter CLOCK = DateTimeFormatter.ofPattern("HH:mm");
    private LocalTime time = LocalTime.now();
    private TextView heading;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        final var ui = new UI(this);
        final var screen = ui.vertical()
                .background(color.justui_background)
                .centerVertically()
                .padding(24);

        final var card = screen.vertical()
                .background(color.justui_surface)
                .cornerRadius(24)
                .padding(20)
                .spacing(16);

        heading = Views.heading(this, CLOCK.format(time), 32);
        card.add(heading).wrapContent().centerHorizontally();

        final var actions = card.horizontal().spacing(8).equalWidths();
        actions.add(new ExpressiveButton(this, "Clock", ButtonStyle.FILLED))
                .onClick(() -> pick(PickerSheet.Style.STANDARD));
        actions.add(new ExpressiveButton(this, "Wheels", ButtonStyle.TONAL))
                .onClick(() -> pick(PickerSheet.Style.WHEELS));

        setContentView(screen);
    }

    private void pick(PickerSheet.Style style) {
        PickerSheet.time(this, time, style, PickerSheet.TimeFormat.HOUR_24, selected -> {
            time = selected;
            heading.setText(CLOCK.format(time));
        });
    }
}
```
## Layout basics

Calling `ui.vertical()` creates a root layout. Calling `screen.vertical()`, `screen.horizontal()` or `screen.stack()` creates a child and attaches it immediately. Call `add(view)` for a View you created separately. It returns a modifier for that same View.

| Goal | Java |
| --- | --- |
| Set the gap between children | `card.spacing(12)` |
| Add inner padding and an outer margin | `card.add(title).padding(12, 8).marginBottom(4)` |
| Size and center an icon | `card.add(icon).frame(48, 48).center()` |
| Divide a row equally | `card.horizontal().spacing(8).equalWidths()` |
| Push later items to the end of a row | `row.spacer()` |
| Give a View the remaining row width | `row.add(progress).fillWidth()` |
| Make a vertical screen scroll | `setContentView(screen.scrollable())` |

Layout dimensions use **dp**. Text sizes in `Views.heading` and `Views.text` use **sp**. The two-argument `padding` and `margin` methods take horizontal and vertical values. The four-argument forms take start, top, end and bottom.
