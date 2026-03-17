@echo off
rem Modifications: ENH1220P
set MAVEN_OPTS=-Xmx1024m
pushd ..
call mvn -U -P gen-page-field-button-extract -Dexport-output-location=c:\usi\export
popd
pause
