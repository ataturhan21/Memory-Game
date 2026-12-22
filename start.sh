#!/usr/bin/env bash
# 1-command start: compiles the game and opens its window.
#   ./start.sh           play the game (needs a display)
#   ./start.sh --check   play 2 whole games without a display and check the result
# Needs a JDK, version 17 or later.
set -euo pipefail
cd "$(dirname "$0")"
bin="${JAVA_HOME:+$JAVA_HOME/bin/}"
"${bin}javac" -version >/dev/null 2>&1 || { echo "Install a JDK first: https://adoptium.net/temurin/releases/?version=17" >&2; exit 1; }
"${bin}javac" -d out ./*.java tests/*.java
if [ "${1:-}" = --check ]; then
  "${bin}java" -Djava.awt.headless=true -cp out GameActionsTest
  exec "${bin}java" -Djava.awt.headless=true -cp out FullGameTest
fi
exec "${bin}java" -Dsun.java2d.xrender=false -cp out Main
