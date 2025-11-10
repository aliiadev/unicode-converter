#!/bin/bash
cd "$(dirname "$0")"
javac TextToUnicode.java UnicodeToText.java
echo "Build done."
