# JustUI

JustUI by Alper Öztürk is a pure Java library for building native Android screens with Material 3 and Material 3 Expressive styling. It has no third-party runtime dependencies.

Pass the activity once. Type `ui.` to discover components, then use the methods on each element to adjust its size, appearance, and behavior.

```java
final var ui = new JustUI(this);

ui.add(
    ui.vertical(
        ui.text("Welcome").textSize(24).bold(),
        ui.button("OK", this::finish)
    ).spacing(12).padding(16)
);
```

## Setup

The examples use the **instance API** in the [`ui` module](ui/). The JitPack release `0.1` predates this API. Use the local module while developing or pin a published revision that includes these changes.

Build with JDK 26 and Android SDK 37. The minimum Android version is 8.0 (API 26).

For an app in the same Gradle project, add the module dependency to the app’s `build.gradle`.

```groovy
dependencies {
    implementation project(':ui')
}
```

For a separate project, add JitPack to the repositories in `settings.gradle`.

```groovy
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven {
            url = uri('https://jitpack.io')
            content { includeModule('com.github.alperozturk96', 'JustUI') }
        }
    }
}
```

In the app’s `build.gradle`, replace `<revision>` with a tag or commit that contains the instance API.

```groovy
dependencies {
    implementation 'com.github.alperozturk96:JustUI:<revision>'
}
```

## Build a screen

Create elements one at a time when you need to keep a reference. This activity uses a toggle to enable and disable the button.

```java
import android.app.Activity;
import android.os.Bundle;

import com.alperozturk.justui.JustUI;
import com.alperozturk.justui.State;

public final class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        final var ui = new JustUI(this);
        final var enabled = new State<>(true);
        final var layout = ui.vertical();
        layout.padding(16);
        layout.spacing(12);

        final var button = ui.button("OK");
        button.width(100);
        button.height(50);
        button.textSize(16);
        button.onClick(this::finish);
        button.bind(enabled, (item, value) -> item.enabled(value));

        layout.add(ui.toggle("Enable OK", enabled));
        layout.add(button);

        ui.add(layout);
    }
}
```

Pass plain integers for all sizes. JustUI treats layout dimensions, spacing, padding, margins, and corner radii as dp. Text sizes use sp and follow the device’s font settings.

Update `State` on the main thread. A bound view receives the current value when attached and stops observing when detached.

## Layouts and modifiers

| Method | Behavior |
| --- | --- |
| `ui.vertical(...)` | Places children from top to bottom |
| `ui.horizontal(...)` | Places children side by side |
| `ui.overlay(...)` | Draws later children over earlier ones |
| `ui.scroll(content)` | Makes content scroll vertically |
| `.spacing(gap)` | Sets the space between items in a vertical or horizontal layout |
| `.padding(inset)` | Sets padding on the current view |
| `.addPadding(inset)` | Wraps the element in another padded layer |
| `.frame(width, height)` | Sets both dimensions |
| `.fillWidth()` | Fills available width or shares remaining space in a horizontal layout |

To reuse sizing across buttons, import `com.alperozturk.justui.Modifier` and `com.alperozturk.justui.Element`. The two buttons below share the available width.

```java
final Modifier<Element<?, ?>> action = item -> item.fillWidth().minHeight(48);

final var actions = ui.horizontal(
    ui.button("Reset", () -> enabled.set(false)).modifier(action),
    ui.button("Enable", () -> enabled.set(true)).modifier(action)
).spacing(8);

layout.add(actions);
```

## Time pickers

Use `ui.timePicker()` for the system picker or `ui.timeWheels()` for a wheel sheet. Both support `TimeFormat.SYSTEM`, `TimeFormat.HOUR_12`, and `TimeFormat.HOUR_24`.

Import `java.time.LocalTime` and `com.alperozturk.justui.Presentations.TimeFormat` for this example.

```java
final var time = ui.pickerField("Choose a time");
time.onClick(() -> ui.timeWheels("Time", LocalTime.now(), TimeFormat.HOUR_24,
        selected -> time.text(selected.withSecond(0).withNano(0).toString())));

layout.add(time);
```

## Use existing Android views

- Call `ui.add(layout)` to install the root in an activity.
- Call `ui.build(layout)` to get a `FrameLayout` for an existing view hierarchy.
- Use `ui.wrap(view)` to apply modifiers to an unattached Android view.
- Use `.configure(...)` to configure the native control before or after creation. Call `.view()` only after the element has been built.

Create a new element for each position in a layout. Reuse a modifier when several elements need the same styling.

See [ModifierActivity.java](sample/src/main/java/com/alperozturk/justui/sample/ModifierActivity.java) for a complete example with a slider, editable button label, counter, and 24-hour time picker.
