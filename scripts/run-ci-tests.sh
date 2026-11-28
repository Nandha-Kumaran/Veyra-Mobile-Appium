#!/usr/bin/env bash
# Runs inside the booted emulator step on GitHub Actions:
# starts Appium, waits for it, then runs the chosen TestNG suite.
set -uo pipefail

SUITE="${SUITE:-regression}"
mkdir -p target

adb devices
adb shell settings put global window_animation_scale 0
adb shell settings put global transition_animation_scale 0
adb shell settings put global animator_duration_scale 0

appium --address 127.0.0.1 --port 4723 --log target/appium.log --log-level info &
APPIUM_PID=$!

for i in $(seq 1 30); do
  if curl -fs http://127.0.0.1:4723/status >/dev/null; then
    echo "Appium is up"
    break
  fi
  sleep 2
done

mvn -B -ntp test -Denv=ci -Dsuite="$SUITE"
STATUS=$?

kill "$APPIUM_PID" 2>/dev/null || true
exit $STATUS
