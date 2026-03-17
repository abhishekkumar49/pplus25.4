000100*& DOS 01
000200*01  BGCHECKS-INQ-RETURN-AREA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS
000500*================================================================*
000600*  ENH #   NAME  YEAR            ENHANCEMENT DESCRIPTION
000700*  ENH1247 7962  2015   PRODUCER ONBOARDING - BACKGROUND CHECKS
000800*================================================================*
000900     05  BGC-SEGMENT-KEY.
001000         10  MSTR-COMPANY-CODE    PIC X(3).
001100         10  MSTR-AGENT-ID        PIC X(10).
001200         10  COMPANY-CODE         PIC X(3).
001300         10  AGENT-ID             PIC X(10).
001400         10  REQUEST-TYPE         PIC X(1).
001500     05  BGC-SEGMENT-DATA.
001600         10  REQUEST-STATUS       PIC X(1).
001700         10  RESULTS              PIC X(1).
001800         10  SUBMIT-DATE.
001900             15  SUBMIT-DATE-YYYY    PIC 9(4).
002000             15  SUBMIT-DATE-MM      PIC 9(2).
002100             15  SUBMIT-DATE-DD       PIC 9(2).
002200         10  SUBMIT-DATE-R REDEFINES
002300             SUBMIT-DATE  PIC 9(8).
002400         10  COMPLETION-DATE.
002500             15  COMPLETION-DATE-YYYY    PIC 9(4).
002600             15  COMPLETION-DATE-MM      PIC 9(2).
002700             15  COMPLETION-DATE-DD           PIC 9(2).
002800         10  COMPLETION-DATE-R REDEFINES
002900             COMPLETION-DATE  PIC 9(8).
003000         10  VENDOR               PIC X(1).
003100         10  TIME-STAMP           PIC X(26).
003200         10  LAST-CHG-OPERATOR    PIC X(8).
003300         10  LAST-CHG-DATE.
003400                             15  LST-CHG-YYYY     PIC 9(4).
003500             15  LST-CHG-MM       PIC 9(2).
003600             15  LST-CHG-DD           PIC 9(2).
003700         10  TEMPLATE-IND         PIC X(01).
003800         10  TEMPLATE-ID          PIC X(10).
