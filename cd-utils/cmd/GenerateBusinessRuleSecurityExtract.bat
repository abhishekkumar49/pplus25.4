@echo off
rem Modifications: ENH1220P
call mvn -f ..\pom.xml -P business-rules-security-extract -U -Dexport-output-location=c:\usi\export
pause
