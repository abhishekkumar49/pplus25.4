000100*& DOS 01
000200*01  MAINTENANCE-RECORD-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
002200* PPLUS-6  7962  09/13 CREATE ONLINE MAINTENANCE HISTORY FOR     *
002300*                      OVERLOOKED MAINTENANCE EVTS (DISTRIBUTION *
002400*                      AND PRDOUCER FINANCIAL ACCT RECORDS) THAT *
002401*                      ARE SUPPORTED THROUGH JDBC                *
002402*                                                                *
002403*=================================================================
002600   02  RECORD-IND                          PIC X(1).
002700       88  DIST-MAIN-RECORD                VALUE 'A'.
002800       88  DIST-LINE-RECORD                VALUE 'B'.
002900       88  PROD-FINANCIAL-RECORD           VALUE 'C'.
003000   02  MAINTENANCE-RECORDS.
003100       03  BASIC-RECORD-BEFORE.            COPY CIOMODA1 SUPPRESS.
011601       03  BASIC-RECORD-AFTER.             COPY CIOMODA1 SUPPRESS.
