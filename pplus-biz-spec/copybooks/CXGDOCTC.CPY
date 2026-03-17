000100*& DOS 01
000200*01  CONTRACT-TEMPL-ADD-RECORD-AREA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS
000500*================================================================*
000600*  ENH #     ID     YEAR            ENHANCEMENT DESCRIPTION      *
000600*  ENH1290  Z002620 2019            TEMPLATE CASCADING
000700*================================================================*
000800    02 CONTRACT-TEMPL-RECORD-AREA.         COPY CIUAOCO1.
000900     05 CASCADE-IND                        PIC X(01).
001000       88  DO-NOT-CASCADE                  VALUE 'D'.
001100       88  CASCADE-ALL                     VALUE 'A'.
001200       88  CASCADE-SELECTED                VALUE 'S'.
001300     05 CHANGE-RECORD-INFO.
001400       10  VESTING-RULE-IND                PIC X(01) VALUE 'N'.
001500           88 VESTING-RULE-IND-CHG         VALUE 'Y'.
001600       10  COMM-VEST-CODE-IND              PIC X(01) VALUE 'N'.
001700           88 COMM-VEST-CODE-IND-CHG       VALUE 'Y'.
001800       10  COMM-VEST-DUR-IND               PIC X(01) VALUE 'N'.
001900           88 COMM-VEST-DUR-IND-CHG        VALUE 'Y'.
002000       10  SERV-FEE-VEST-CD-IND            PIC X(01) VALUE 'N'.
002100           88 SERV-FEE-VEST-CD-IND-CHG     VALUE 'Y'.
002200       10  SERV-FEE-VEST-DUR-IND           PIC X(01) VALUE 'N'.
002300           88 SERV-FEE-VEST-DUR-IND-CHG    VALUE 'Y'.
002400       10  EXP-ALLOW-VEST-CDE-IND          PIC X(01) VALUE 'N'.
002500           88 EXP-ALLOW-VEST-CDE-IND-CHG   VALUE 'Y'.
002600       10  EXP-ALLOW-VEST-DUR-IND          PIC X(01) VALUE 'N'.
002700           88 EXP-ALLOW-VEST-DUR-IND-CHG   VALUE 'Y'.
002800       10  ABC-VEST-CODE-IND               PIC X(01) VALUE 'N'.
002900           88 ABC-VEST-CODE-IND-CHG        VALUE 'Y'.
003000       10  ABC-VEST-DUR-IND                PIC X(01) VALUE 'N'.
003100           88 ABC-VEST-DUR-IND-CHG         VALUE 'Y'.
003200       10  ABC-QUALIFIER-IND               PIC X(01) VALUE 'N'.
003300           88 ABC-QUALIFIER-IND-CHG        VALUE 'Y'.
003400       10  ABC-FACTOR-IND                  PIC X(01) VALUE 'N'.
003500           88 ABC-FACTOR-IND-CHG           VALUE 'Y'.
003600     02 SELECTED-AGENTS-INFO.
003700       05 AGENT-DATA        OCCURS 1000 TIMES.
003800           10 SELC-AGENT-ID      PIC X(10).
