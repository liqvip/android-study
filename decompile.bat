@echo off
setlocal

rem ==== adjust here if paths change ====
set "AS_DIR=D:\Android Studio"
set "PROJ=%~dp0"

rem Usage:
rem   decompile.bat                - decompiles the "kotlin" module (default)
rem   decompile.bat app            - one module
rem   decompile.bat app helper jni - several modules at once
rem Output goes to <module>\build\decompiled-java

set "MODULES=%*"
if "%MODULES%"=="" (
  set "MODULES=kotlin"
  echo [i] No module given, defaulting to "kotlin". Tip: decompile.bat app helper jni
)

for %%M in (%MODULES%) do call :decompile %%M
exit /b 0

:decompile
set "M=%~1"
set "OUT=%PROJ%%M%\build\decompiled-java"
set "SRC="

rem Kotlin via AGP built-in compiler (AGP 9)
if exist "%PROJ%%M%\build\intermediates\built_in_kotlinc\debug\compileDebugKotlin\classes" set "SRC=%PROJ%%M%\build\intermediates\built_in_kotlinc\debug\compileDebugKotlin\classes"
rem Kotlin via standalone Kotlin Gradle plugin
if not defined SRC if exist "%PROJ%%M%\build\tmp\kotlin-classes\debug" set "SRC=%PROJ%%M%\build\tmp\kotlin-classes\debug"
rem Java-only modules
if not defined SRC if exist "%PROJ%%M%\build\intermediates\javac\debug\compileDebugJavaWithJavac\classes" set "SRC=%PROJ%%M%\build\intermediates\javac\debug\compileDebugJavaWithJavac\classes"

if not defined SRC (
  echo [!] %M%: no compiled classes found. Build the module first ^(Build - Make Module^), then re-run.
  goto :eof
)

echo [*] %M%: decompiling %SRC%
rd /s /q "%OUT%" 2>nul
mkdir "%OUT%"

"%AS_DIR%\jbr\bin\java.exe" -cp "%AS_DIR%\plugins\java-decompiler\lib\java-decompiler.jar" org.jetbrains.java.decompiler.main.decompiler.ConsoleDecompiler -dgs=1 "%SRC%" "%OUT%"

if errorlevel 1 (
  echo [!] %M%: decompile failed.
  goto :eof
)

echo [*] %M%: done, opening %OUT%
start "" "%OUT%"
goto :eof
