000100*& DOS 01
000200*01  AGREEMENT-COMM-OVERRIDE-DATA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*ENH1031 CT07962 5/10  ALTERNATE METHOD PROCESSING               *
000900*PPLUS-52                                                        * P52
001000*        CT07962 9/14  UPDATE COMMISSION RATE OVERRIDE TO CARRY  * P52
001100*                      PRECISION TO THREE DECIMAL PLACES         * P52
001200*ENH1312 Z002662 02/21 IMPROVE AMI PROCESSING                    * ENH1312
001220*================================================================*
001400     05  AGENT-COMMISSION-KEY.
001500         10  COMPANY-CODE                     PIC X(03).
001600         10  COMMISSION-AGENT-NUMBER.
001700             15  AGENT-ID                     PIC X(10).
001800             15  AGENT-PROFILE                PIC X(03).
001900         10  TERMINATION-DATE.
002000             15  TERMINATION-YYYY             PIC 9(04).
002100             15  TERMINATION-MM               PIC 9(02).
002200             15  TERMINATION-DD               PIC 9(02).
002210         10  TERMINATION-DATE-R               REDEFINES
002220             TERMINATION-DATE                 PIC 9(08).
005327     05  PLAN-TABLE-OVERRIDE-DATA.
005400         10  COVERAGE-PLAN-CODE               PIC X(06).
005500         10  PRODUCT-CODE                     PIC X(02).
005600*        10  COMMISSION-RATE-OVERRIDE         PIC S9(3)V99 COMP-3. P52
005610         10  COMMISSION-RATE-OVERRIDE         PIC S9(3)V999        P52
005620                                                           COMP-3. P52
005700         10  TABLE-ENTRY-OVERRIDE             PIC X(3).
005800         10  OVERRIDE-INDICATOR               PIC X.
005900             88  NO-OVERRIDE                  VALUE ' '.
006000             88  RATE-OVERRIDE                VALUE 'R'.
006100             88  TABLE-ENTRY-OVERRIDDEN       VALUE 'T'.
006200     05 AMI-PROCESSING-IND.                                        ENH1312
006300         10 COMM-RATE-OVERRIDE-IND            PIC X(01).           ENH1312
006400            88 COMM-RATE-OVERRIDE-CHANGED     VALUE 'Y'.           ENH1312
006500         10 TBL-ENTRY-OVERRIDE-IND            PIC X(01).           ENH1312
006600            88 TBL-ENTRY-OVERRIDE-CHANGED     VALUE 'Y'.           ENH1312
006700         10 AMI-OVERRIDE-IND                  PIC X(01).           ENH1312
006800            88 OVERRIDE-CHANGED               VALUE 'Y'.           ENH1312
