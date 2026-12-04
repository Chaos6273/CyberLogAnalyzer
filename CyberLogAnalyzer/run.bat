@echo off
setlocal
if not exist out mkdir out
for /r src\main\java %%f in (*.java) do call set SOURCES=%%SOURCES%% "%%f"
javac --release 17 -encoding UTF-8 -d out %SOURCES%
if errorlevel 1 exit /b 1
java -cp out kz.cyberlog.ui.Main
