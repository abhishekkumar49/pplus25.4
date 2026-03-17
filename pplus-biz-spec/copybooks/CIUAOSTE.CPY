000100*& DOS 01
000200*01  AGT-STATE-EARNINGS.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*================================================================*
000900     05  AGT-STATE-EARNS-KEY.
001000         10  COMPANY-CODE                 PIC X(3).
001100         10  AGENT-ID                     PIC X(10).
001200         10  STATE-CODE                   PIC X(3).
001300         10  SEGMENT-ID                   PIC X(2).
001400             88  CURRENT-PERIOD             VALUE 'CP'.
001500             88  CURRENT-YTD                VALUE 'CY'.
001600             88  PRIOR-PAY-PERIOD           VALUE 'PP'.
001700             88  PREVIOUS-YTD               VALUE 'PY'.
001800         10  PERIOD-END-DATE              PIC 9(08).
001900         10  PERIOD-END-DATE-R REDEFINES PERIOD-END-DATE.
002000             15  PERIOD-END-YYYY            PIC 9(4).
002100             15  PERIOD-END-MM              PIC 9(2).
002200             15  PERIOD-END-DD              PIC 9(2).
002300     05  AGT-STATE-EARNS-DATA.
002400         10  ST-EARNINGS-AMOUNT           PIC S9(9)V99 COMP-3.
002500         10  BASIS-AMOUNT                 PIC S9(9)V99 COMP-3.
002600         10  WITHHOLDING-AMOUNT           PIC S9(9)V99 COMP-3.
