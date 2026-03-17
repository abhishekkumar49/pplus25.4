000100*& DOS 01
000200*01  APRTEMPL-ADD-RECORD-AREA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS
000500*================================================================*
000600*  ENH #     ID     YEAR            ENHANCEMENT DESCRIPTION      *
000700*  ENH1290  Z002595 2019     TEMPLATE CASCADING
      *  PP21160  Z002139 2025     CASCADING ISSUE FOR MIN-EFT         *
      *  ENH1446  Z002138 2025     ADD MAX POLICY ADVANCE AMOUNT       *
      *  ENH1445  Z002138 2025     ADD STATEMENT INDICATOR TO APR      *
      *  ENH1537  Z002138 2025     ADD ORIGINAL COMPANY CODE           * 	  
000800*================================================================*
000900    02 APRTEMPL-RECORD-AREA.     COPY CIUAOAP1.
001000    02 CASCADE-IND                        PIC X(01).
001100       88  DO-NOT-CASECADE                 VALUE 'D'.
001200       88  CASCADE-ALL                     VALUE 'A'.
001300       88  CASCADE-SELECTED                VALUE 'S'.
001400    02 CHANGE-RECORD-INFO.
001500       10  AGENT-TYPE-IND                  PIC X(01) VALUE 'N'.
001600           88 AGENT-TYPE-CHG               VALUE 'Y'.
001700       10  AGENCY-NUMBER-IND               PIC X(01) VALUE 'N'.
001800           88 AGENCY-NUMBER-CHG            VALUE 'Y'.
001900       10  REGION-CODE-IND                 PIC X(01) VALUE 'N'.
002000           88 REGION-CODE-CHG              VALUE 'Y'.
002100       10  MAXIMUM-ADVANCE-BALANCE-IND     PIC X(01) VALUE 'N'.
002200           88 MAXIMUM-ADVANCE-BALANCE-CHG  VALUE 'Y'.
002300       10  ADVANCE-INTEREST-RATE-CODE-IND  PIC X(01) VALUE 'N'.
002400           88 ADVANCE-INTEREST-RATE-CODE-CHG VALUE 'Y'.
002500       10  NET-COMMI-IND                   PIC X(01) VALUE 'N'.
002600           88 NET-COMMI-IND-CHG            VALUE 'Y'.
002700       10  NET-COMM-ELIGIDATE-IND          PIC X(01) VALUE 'N'.
002800           88 NET-COMM-ELIGIDATE-IND-CHG   VALUE 'Y'.
002900       10  PROT-COMM-LIMIT-IND             PIC X(01) VALUE 'N'.
003000           88 PROT-COMM-LIMIT-IND-CHG      VALUE 'Y'.
003100       10  MIN-CHECK-OVER-IND              PIC X(01) VALUE 'N'.
003200           88 MIN-CHECK-OVERRIDE-CHG       VALUE 'Y'.
003300       10  MIN-CHECK-OVERR-IND             PIC X(01) VALUE 'N'.
003400           88 MIN-CHECK-OVERRIDE-IND-CHG   VALUE 'Y'.
             10  MIN-EFT-OVER-IND                PIC X(01) VALUE 'N'.    PP21160
                 88 MIN-EFT-OVERRIDE-CHG         VALUE 'Y'.              PP21160
             10  MIN-EFT-OVERR-IND               PIC X(01) VALUE 'N'.    PP21160
                 88 MIN-EFT-OVERRIDE-IND-CHG     VALUE 'Y'.              PP21160
003500       10  HOLD-COD-IND                    PIC X(01) VALUE 'N'.
003600           88 HOLD-CODE-CHG                VALUE 'Y'.
003700       10  EMPLOYE-IND                     PIC X(01) VALUE 'N'.
003800           88 EMPLOYE-IND-CHG              VALUE 'Y'.
003900       10  USER-AREA-2-IND                 PIC X(01) VALUE 'N'.
004000           88 USER-AREA-2-CHG              VALUE 'Y'.
             10  ORIGINAL-COMP-CODE-IND          PIC X(01) VALUE 'N'.    ENH1537
                 88 ORIGINAL-COMP-CODE-CHG       VALUE 'Y'.              ENH1537
             10  MAX-POL-ADV-AMT-IND             PIC X(01) VALUE 'N'.    ENH1446
                 88 MAX-POL-ADV-AMT-CHG          VALUE 'Y'.              ENH1446
004100       10  FREQUENCY-CODE-IND              PIC X(01) VALUE 'N'.
004200           88 FREQUENCY-CODE-CHG           VALUE 'Y'.
004300       10  PAYMENT-METHOD-IND              PIC X(01) VALUE 'N'.
004400           88 PAYMENT-METHOD-CHG           VALUE 'Y'.
004500       10  STATEMENT-METHOD-IND            PIC X(01) VALUE 'N'.
004600           88 STATEMENT-METHOD-CHG         VALUE 'Y'.
             10  STATEMNT-IND                    PIC X(01) VALUE 'N'.    ENH1445
004600           88 STATEMNT-IND-CHG             VALUE 'Y'.              ENH1445
004700    02 SELECTED-AGENTS-INFO.
004800      05 AGENT-DATA        OCCURS 1000 TIMES.
004900       10 SELC-AGENT-ID      PIC X(10).
