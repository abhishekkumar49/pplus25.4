000100*& DOS 01
000200*01  AGNT-MASS-CHNG-POL-REQUEST.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME     DATE             ENHANCEMENT DESCRIPTION     *
000700* -------- -----    ----         --------------------------------*
000800* ENH1271 Z002595   01/16/2018   FLEXIBLE MASS POLICY/PRODUCER   *
000900*                                CHANGE                          *
001000*================================================================*
001100     03  AGENT-MASS-CHANGE-TRANS.              COPY CIUAOCM1.
001200     03  AGENT-POLICY-INFO.
001300        05  AGENT-MASS-CHG-POLICY-DATA OCCURS 5000 TIMES.
001400          10 CPM-POLICY-NUM              PIC X(15).
001500          10 PRODUCER-GRP-CODE           PIC X(2).
001600          10 LVL1-AGENT-ROLE-CD          PIC X(2).
001700          10 LEVEL1-AGENT-ID             PIC X(10).
001800          10 LEVEL1-AGENT-PRO            PIC X(3).
001900          10 TERMINATION-DTE             PIC 9(08).
002000          10 HIERARCHY-LEVEL             PIC X(2).
002100          10 AGENT-ID                    PIC X(10).
002200          10 AGENT-PROFILE               PIC X(3).
002300          10 REP-HIER-IND                PIC X(01).
002400              88 REPLACE-HIERARCHY       VALUE 'Y'.
