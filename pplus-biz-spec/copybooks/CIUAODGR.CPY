000100*& DOS 01
000200*01  DEBT-MGMT-GROUP.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS
000500*================================================================*
000600*  ENH #    NAME   YEAR            ENHANCEMENT DESCRIPTION
000700*  ENH1148 Z00622  2018   DEBT MANAGEMENT PROCESSING GROUP DEFINE
000800*================================================================*
000900     10  DEBT-MGMT-GROUP-KEY.
001000         15  COMPANY-CODE            PIC X(3).
001100         15  DEBT-MGMT-GROUP-NUM     PIC S9(9) COMP.
001300     10  DEBT-MGMT-GROUP-NAME    PIC X(105).
001500     10  BALANCE-AMOUNT          PIC S9(9)V99 COMP-3.
001600     10  PAY-CTR                 PIC S9(9) COMP-3.
001700     10  COMPLETION-IND          PIC X.
001800           88  YES-COMPLETED       VALUE 'Y'.
002000     10  TIME-STAMP              PIC X(26).
002100
