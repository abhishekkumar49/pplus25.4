@echo off
rem Modifications: ENH1220
set MAVEN_OPTS=-Xmx1024m 
call mvn -U -Dexport-output-location=c:\usi\export
pause
