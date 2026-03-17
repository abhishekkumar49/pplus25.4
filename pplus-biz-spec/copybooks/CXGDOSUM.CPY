000100*& DOS 01
000200*01  AGENT-SUMMARY-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH964   7962  2009  AGENT PORTAL                              *
000900* ENH1331  2664  2021  DTCC PAYMENT AT AGREEMENT LEVEL           *
001200*=================================================================
001900     03  AGENT-SUMMARY-DATA.
002000         05  COMPANY-CODE                PIC X(3).
002100         05  AGENT-ID                    PIC X(10).
002200*        05  FINANCIAL-AMOUNTS           OCCURS 9 TIMES.
002300         05  FINANCIAL-AMOUNTS           OCCURS 10 TIMES.         ENH1331
002400             10  FINANCIAL-AMOUNT-TYPE   PIC X(10).
002500                 88  YTD-EARNINGS        VALUE '1000500019'.
002600                 88  PRIOR-YEAR-EARNINGS VALUE '1000500020'.
002700                 88  PRIMARY-ACCOUNT-BALANCE
002800                                         VALUE '1000500021'.
002900                 88  PENDING-ADJUSTMENTS VALUE '1000500022'.
003000                 88  PENDING-PAY-BALANCE VALUE '1000500023'.
003100                 88  DEFERRED-ACCOUNT-BALANCE
003200                                         VALUE '1000500024'.
003300                 88  OUTSTANDING-ADVANCE-BALANCE
003400                                         VALUE '1000500025'.
003500                 88  DEFICIT-ACCOUNT-1-BALANCE
003600                                         VALUE '1000500026'.
003700                 88  DEFICIT-ACCOUNT-2-BALANCE
003800                                         VALUE '1000500027'.
003900                 88  DTCC-ACCOUNT-BALANCE                         ENH1331
004000                                         VALUE '1000500028'.      ENH1331
004100             10  FINANCIAL-AMOUNT        PIC S9(13)V99 COMP-3.
004200         05  DEBIT-BALANCE-EFF-DATE.
004300             10  DEBIT-BALANCE-EFF-YYYY  PIC 9(4).
004400             10  DEBIT-BALANCE-EFF-MM    PIC 9(2).
004500             10  DEBIT-BALANCE-EFF-DD    PIC 9(2).
