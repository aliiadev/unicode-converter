@echo off
cd /d %~dp0
call javac TextToUnicode.java UnicodeToText.java
echo Build done.
pause
