@echo off

set INPUT_DIR=%~dp0Input\REGED_PASS_FAIL\Appt_Update_Fail.xml
set OUTPUT_DIR=%~dp0Output\REGED_PASS_FAIL
set UPDATE_WS=AppointmentPassFailUpdate

set FTP_FILE=FTP_PP60RGPF.FTP

call REGED.bat

