#!/bin/sh
exec java --enable-native-access=ALL-UNNAMED -classpath "$(dirname "$0")/gradle/wrapper/gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain "$@"
