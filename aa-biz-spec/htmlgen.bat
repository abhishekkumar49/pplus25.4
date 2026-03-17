@echo off
::
:: XML-Spy hook to HTML Generation
:: Config Spy's XSL setup to point to this file: htmlgen.bat %1 %2 %3 <servername> <debug>
:: 
call mvn -U -P htmlgen -Darg1=%1 -Darg2=%2 -Darg3=%3 -Darg4=%4 -Darg5=%5