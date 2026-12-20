#!/bin/sh
# Copyright © 2026 Alper Öztürk.
# SPDX-License-Identifier: LicenseRef-JustComponent-1.0
# See LICENSE for details.

exec java --enable-native-access=ALL-UNNAMED -classpath "$(dirname "$0")/gradle/wrapper/gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain "$@"
