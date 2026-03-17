@echo off
rem Modifications: ENH1220
set MAVEN_OPTS=-Xmx1024m 
pushd ..
call mvn -U -P gen-copybook-field-extract -Dexport-output-location=c:\usi\export
popd
pause
