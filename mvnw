#!/usr/bin/env sh
set -e

BASE_DIR="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"
PROPS_FILE="$BASE_DIR/.mvn/wrapper/maven-wrapper.properties"

if [ ! -f "$PROPS_FILE" ]; then
  echo "Error: Could not find $PROPS_FILE" >&2
  exit 1
fi

DIST_URL="$(awk -F= '/^distributionUrl=/{print substr($0, index($0, "=")+1)}' "$PROPS_FILE" | tr -d '\r')"
if [ -z "$DIST_URL" ]; then
  echo "Error: distributionUrl not found in $PROPS_FILE" >&2
  exit 1
fi

ZIP_NAME="$(basename "$DIST_URL")"
DIST_NAME="${ZIP_NAME%-bin.zip}"
WRAPPER_DIR="$HOME/.m2/wrapper/dists/$DIST_NAME"
MAVEN_HOME="$WRAPPER_DIR/$DIST_NAME"
ZIP_PATH="$WRAPPER_DIR/$ZIP_NAME"

if [ ! -x "$MAVEN_HOME/bin/mvn" ]; then
  mkdir -p "$WRAPPER_DIR"
  if [ ! -f "$ZIP_PATH" ]; then
    echo "Downloading Maven distribution from $DIST_URL"
    if command -v curl >/dev/null 2>&1; then
      curl -fsSL "$DIST_URL" -o "$ZIP_PATH"
    else
      wget -qO "$ZIP_PATH" "$DIST_URL"
    fi
  fi
  if [ ! -d "$MAVEN_HOME" ]; then
    unzip -q "$ZIP_PATH" -d "$WRAPPER_DIR"
  fi
  chmod +x "$MAVEN_HOME/bin/mvn"
fi

exec "$MAVEN_HOME/bin/mvn" "$@"