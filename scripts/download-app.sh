#!/usr/bin/env bash
# Downloads the latest Android build of Sauce Labs' open-source My Demo App
# (https://github.com/saucelabs/my-demo-app-android, MIT licence) to apps/my-demo-app.apk.
set -euo pipefail

REPO="saucelabs/my-demo-app-android"
DEST="${1:-apps/my-demo-app.apk}"
mkdir -p "$(dirname "$DEST")"

if [[ -f "$DEST" ]]; then
  echo "App already present at $DEST"
  exit 0
fi

AUTH=()
if [[ -n "${GH_TOKEN:-${GITHUB_TOKEN:-}}" ]]; then
  AUTH=(-H "Authorization: Bearer ${GH_TOKEN:-${GITHUB_TOKEN}}")
fi

URL=$(curl -fsSL "${AUTH[@]}" "https://api.github.com/repos/${REPO}/releases/latest" \
  | grep -oE '"browser_download_url": *"[^"]+\.apk"' \
  | grep -viE 'androidTest|test-' \
  | head -n1 \
  | sed -E 's/.*"(https[^"]+)"/\1/')

if [[ -z "$URL" ]]; then
  echo "Could not find an APK in the latest ${REPO} release" >&2
  exit 1
fi

echo "Downloading $URL"
curl -fsSL -o "$DEST" "$URL"
echo "Saved to $DEST"
