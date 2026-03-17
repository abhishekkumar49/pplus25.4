@echo off

@ECHO Started FTP process ***************************************************************

echo %FTP_FILE%

ftp -v -i -s:%FTP_FILE% | mtee /D /T FTPLOG.LOG

@ECHO Completed FTP Process **********************************************************