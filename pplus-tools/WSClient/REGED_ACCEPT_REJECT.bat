@echo off

set INPUT_DIR=%~dp0Input\REGED_ACCEPT_REJECT\Appt_Update_Accepted.xml
set OUTPUT_DIR=%~dp0Output\REGED_ACCEPT_REJECT
set UPDATE_WS=AppointmentUpdate

set FTP_FILE=FTP_PP60RGAR.FTP

call REGED.bat

