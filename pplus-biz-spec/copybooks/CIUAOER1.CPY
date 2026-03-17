000100*& DOS 01
000200*01  TEMPLATE-ERROR-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH1290  2621  2019  TEMPLATE CASCADE                          * ENH1290
000900*================================================================*
001000 03 HOLD-ERROR-AREA.                                               ENH1290
001100     05 ERROR-SEVERTY-TYPE      PIC X(1).                          ENH1290
001200       88 CRITICAL-ERR          VALUE 'S'.                         ENH1290
001300       88 APPLICATION-ERR       VALUE 'C'.                         ENH1290
001400     05 TOTAL-COUNT             PIC 9(4).                          ENH1290
001500     05 TOTAL-ERR-COUNT         PIC 9(4).                          ENH1290
001600 03  ERROR-DATA-AREA OCCURS 500 TIMES.                             ENH1290
001700     05 COMPANY-CODE            PIC X(03).                         ENH1290
001800     05 AGENT-ID                PIC X(10).                         ENH1290
001900     05 CONTRACT-TYPE           PIC X(6).                          ENH1290
002000     05 AGENT-PROF              PIC X(3).                          ENH1290
002100     05 ERROR-CODE              PIC X(4).                          ENH1290
002200     05 ERROR-DESCRIPTION       PIC X(32).                         ENH1290
