@echo off

@ECHO *************************************************************************
REM  Make sure JAVA is installed on the system on which this client is executing.
@ECHO *************************************************************************
REM SET JA_HM=%JAVA_HOME%
REM sET PATH=%JA_HM%\bin


set HOST=http://cscehpplnor001:9087/xgws/services/

set USER=ranandji
set PWD=ranandji

echo Input Dir: %INPUT_DIR%

echo EXTRACT_WS: %EXTRACT_WS%

echo UPDATE_WS: %UPDATE_WS%

if not exist %OUTPUT_DIR% mkdir %OUTPUT_DIR%

set ARGS=
set ARGS=%ARGS% -host %HOST%
set ARGS=%ARGS% -inputdir %INPUT_DIR%
set ARGS=%ARGS% -outputdir %OUTPUT_DIR%
set ARGS=%ARGS% -user %USER%
set ARGS=%ARGS% -pwd %PWD%

if "%EXTRACT_WS%" == "" goto noextract
	set ARGS=%ARGS% -extractws %EXTRACT_WS%
:noextract
if "%UPDATE_WS%" == "" goto noUpdatews
	set ARGS=%ARGS% -updatews %UPDATE_WS%
:noUpdatews


echo Arguments: %ARGS%

SET CLASSPATH=%~dp0jars\REGEDWebServiceTester.jar;%~dp0jars\libs\*;

java -Xms128m -Xmx256m  -Dorg.apache.cxf.stax.maxElementDepth="200" com.csc.fsg.life.webservices.client.REGEDWSClient %ARGS%

echo Send file to Mainframe through FTP

cd %~dp0FTP

call FTP_TO_MF.BAT