000100*& DOS 01
000200*01  ADDRESS-TEMPL-ADD-RECORD-AREA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS
000500*================================================================*
000600*  ENH #     ID     YEAR            ENHANCEMENT DESCRIPTION      *
000610*  ENH1290  Z002620 2019            TEMPLATE CASCADING
000620*  ENH1416  Z002138 2024            COMPANY NAME ADDRESS LINE    *
000621*  ENH1447  Z002138 2025            ADD DO-NOT-MAIL FLAG         * ENH1447
000700*================================================================*
000800    02 ADDRESS-RECORD-AREA.                COPY CIUAOADR.
000900    02 CASCADE-IND                         PIC X(01).
001000       88  DO-NOT-CASECADE                 VALUE 'D'.
001100       88  CASCADE-ALL                     VALUE 'A'.
001200       88  CASCADE-SELECTED                VALUE 'S'.
001300    02 CHANGE-RECORD-INFO.
001310       10  COMP-NAME-IND                   PIC X(01) VALUE 'N'.    ENH1416
001320           88 COMP-NAME-CHG                VALUE 'Y'.              ENH1416
001400       10  ADDRESS-LINE-1-IND              PIC X(01) VALUE 'N'.
001500           88 ADDRESS-LINE-1-CHG           VALUE 'Y'.
001600       10  ADDRESS-LINE-2-IND              PIC X(01) VALUE 'N'.
001700           88 ADDRESS-LINE-2-CHG           VALUE 'Y'.
001800       10  ADDRESS-LINE-3-IND              PIC X(01) VALUE 'N'.
001900           88 ADDRESS-LINE-3-CHG           VALUE 'Y'.
002000       10  ADDRESS-LINE-4-IND              PIC X(01) VALUE 'N'.
002100           88 ADDRESS-LINE-4-CHG           VALUE 'Y'.
002200       10  ZIP-POSTAL-CODE-IND             PIC X(01) VALUE 'N'.
002300           88 ZIP-POSTAL-CODE-CHG          VALUE 'Y'.
002400       10  CITY-CODE-IND                   PIC X(01) VALUE 'N'.
002500           88 CITY-CODE-IND-CHG            VALUE 'Y'.
002600       10  STATE-CODE-IND                  PIC X(01) VALUE 'N'.
002700           88 STATE-CODE-IND-CHG           VALUE 'Y'.
             10  DO-NOT-MAIL-IND                 PIC X(01) VALUE 'N'.    ENH1447
                 88 DO-NOT-MAIL-IND-CHG          VALUE 'Y'.              ENH1447
002800    02 SELECTED-AGENTS-INFO.
002900       05 AGENT-DATA        OCCURS 1000 TIMES.
003000           10 SELC-AGENT-ID      PIC X(10).
