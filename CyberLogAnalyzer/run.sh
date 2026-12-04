#!/usr/bin/env bash
set -e
mkdir -p out
find src/main/java -name '*.java' -print0 | xargs -0 javac --release 17 -encoding UTF-8 -d out
java -cp out kz.cyberlog.ui.Main
