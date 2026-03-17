@echo off

@ECHO *************************************************************************
REM  Make sure JAVA is installed on the system on which this client is executing.
@ECHO *************************************************************************
REM SET JA_HM=%JAVA_HOME%
REM SET PATH=%JA_HM%\bin

set HOST=http://cscehpplnor001:9087/xgws/services/

rem HOST=http://20.19.230.190:8080/xgws/services/

set INPUT_DIR=%~dp0Input\BIG\AgentBgcheckExtractReq.xml
set OUTPUT_DIR=%~dp0Output\BIG

set USER=ranandji
set PWD=ranandji

set EXTRACT_WS=AgentBGCheckExtract
set UPDATE_WS=AgentBGCheckUpdate
set ACK_UPDATE_WS=AgentBGCheckAckUpdate

set CLIENT_EP=
set CLIENT_USER=
set CLIENT_PWD=

set FTP_FILE=FTP_PP60BIGE.FTP

echo input dir in wsxg1 :%INPUT_DIR%
if not exist %OUTPUT_DIR% mkdir %OUTPUT_DIR%

set ARGS=
set ARGS=%ARGS% -host %HOST%
set ARGS=%ARGS% -inputdir %INPUT_DIR%
set ARGS=%ARGS% -outputdir %OUTPUT_DIR%
set ARGS=%ARGS% -user %USER%
set ARGS=%ARGS% -pwd %PWD%
set ARGS=%ARGS% -extractws %EXTRACT_WS%
set ARGS=%ARGS% -ackupdatews %ACK_UPDATE_WS%
set ARGS=%ARGS% -clientep %CLIENT_EP%
set ARGS=%ARGS% -clientuser %CLIENT_USER%
set ARGS=%ARGS% -clientpwd %CLIENT_PWD%

echo Arguements: %ARGS%


SET CLASSPATH=%~dp0jars\BIGWebServiceTester.jar;%~dp0jars\libs\*;

java -Xms128m -Xmx256m  -Dorg.apache.cxf.stax.maxElementDepth="200" com.csc.fsg.life.webservices.client.BIGWSClient %ARGS%

echo Send file to Mainframe through FTP

cd %~dp0FTP

call FTP_TO_MF.BAT