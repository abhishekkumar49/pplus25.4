@echo off
rem ==============================================================
rem === Modifications: T0269, 18696                                   ===
rem ==============================================================

if "%~1" == "" goto explain

rem ==============================================================
rem === Run tests and capture outcome; create Unit Test report ===
rem ==============================================================
call mvn -f "%~dp0..\pom.xml" site:site -P unit-test -DskipTests=false -Dworkspace.dir=%~1

rem ==============================================================
rem === Create Code Coverage report                            ===
rem ==============================================================
call mvn -f "%~dp0..\pom.xml" verify -P report

if "%NO_PAUSE%"=="" pause
exit /b 0

:explain
echo Please provide an argument with location of the folder containing the required input data.
exit /b 1
