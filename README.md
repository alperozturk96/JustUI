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


```groovy
dependencies {
    implementation project(':ui')
}
```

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

```groovy
dependencies {
    implementation 'com.github.alperozturk96:JustUI:<revision>'
}
```

## Build a screen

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
See [ModifierActivity.java](sample/src/main/java/com/alperozturk/justui/sample/ModifierActivity.java) for a complete example with a slider, editable button label, counter, and 24-hour time picker.
