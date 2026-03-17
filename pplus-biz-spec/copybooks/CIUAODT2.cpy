000100*& DOS 01
000200*01  AGNT-MASS-POL-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME     DATE             ENHANCEMENT DESCRIPTION     *
000700* -------- -----    ----         --------------------------------*
000800* ENH1271 Z002621   01/16/2018   FLEXIABLE MASS POLICY/PRODUCER  *
000900*                                CHANGE                          *
001000*================================================================*
001100     05  AGENT-MASS-CHG-POL-KEY.
001200          10  COMPANY-CODE                PIC  X(03).
001300          10  POLICY-NUMBER               PIC  X(15).
001400          10  AGENT-ID                    PIC  X(10).
001500          10  AGENT-PROFILE               PIC  X(03).
001600          10  TRX-CODE                    PIC  X(04).
001700              88  MASS-AGENT-CHANGE-TRX     VALUE 'CPM '.
001800          10  EFFECTIVE-DATE.
001900              15  EFFECTIVE-YYYY          PIC  9(04).
002000              15  EFFECTIVE-MM            PIC  9(02).
002100              15  EFFECTIVE-DD            PIC  9(02).
002200          10  EFFECTIVE-DATE-R REDEFINES
002300              EFFECTIVE-DATE              PIC 9(08).
002400          10 SEQUENCE-ID                  PIC S9(4)V USAGE COMP-3.
002500          10 SEQUENCE-NUMBER              PIC S9(4)V USAGE COMP-3.
002600      05  AGENT-MASS-CHG-POL-DATA.
002700          10 CPM-POLICY-NUM               PIC  X(15).
002800          10 REP-HIER-IND                 PIC  X(01).
002900              88 REPLACE-HIERARCHY          VALUE 'Y'.
