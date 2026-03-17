-- Local Application Table Import Script
--
-- NOTE: Before running, be sure you perform the following:
--   1. Ensure that the local database has been created using the AADeliver.SPU script
--   2. Change D:\Temp to your installation directory

IMPORT FROM D:\AA\AATRX.IXF  OF IXF MODIFIED BY indexschema=AA  COMMITCOUNT 1000 Messages D:\AA\AA_DB_Install_Log.txt INSERT INTO AA.AATRX
