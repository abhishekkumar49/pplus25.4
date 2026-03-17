000100*& DOS 01
000200*01  BTCC-TRANSACTION-REQUESTS.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH1247  7962  2015  PRODUCER ONBOARDING - BACKGROUND CHECKS   *
000900*=================================================================
001000     02  ERROR-COMPANY-CODE              PIC X(3).
001100     02  BTCC-TRANSACTION-RECORDS OCCURS 300 TIMES.
001200         03  BTCC-TRANSACTION-DATA.
001300             05 BI-RESPONSE.
001400                10 USER-NAME             PIC X(30). 
001500                10 USER-PWD              PIC X(30). 
001600                10 REQUEST-ID            PIC X(100).
001700                10 CLIENT-CASE-ID        PIC X(10).
001800                10 STATUS-CD             PIC X(30).
001900                10 PASS-REVIEW-ST-CD     PIC X(15).
002000                10 REDIRECT-LINK         PIC X(50).
002100                10 REQUEST-RECEIVED-DT   PIC X(50).
002200                10 DESCRIPTION           PIC X(50).
002300                10 URILINK               PIC X(50).
002400             05 TIME-STAMP               PIC X(26).
002500         03  ERROR-IND                   PIC X(1) VALUE SPACES.
002600             88  ERROR-OCCURRED          VALUE 'Y'.
