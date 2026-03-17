@echo off

set INPUT_DIR=%~dp0Input\REGED_EXTRACT\Appt_Extract.xml
set OUTPUT_DIR=%~dp0output\REGED_EXTRACT
set EXTRACT_WS=AppointmentExtract

set FTP_FILE=FTP_PP60RGEX.FTP

call REGED.bat
rem call test.bat

