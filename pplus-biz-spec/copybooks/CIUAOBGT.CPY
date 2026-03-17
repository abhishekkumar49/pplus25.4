000100*& DOS 01
000200*01  BACKGROUND-CHECKS-SEGMENT.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS
000500*================================================================*
000600*  ENH #   NAME  YEAR            ENHANCEMENT DESCRIPTION
000700*  ENH1247 7962  2015   PRODUCER ONBOARDING - BACKGROUND CHECKS
000800*                        TEMPLATE
000900*================================================================*
001000     05  BGC-SEGMENT-KEY.
001100         10  MSTR-COMPANY-CODE    PIC X(3).
001200         10  MSTR-AGENT-ID        PIC X(10).
001300         10  COMPANY-CODE         PIC X(3).
001400         10  AGENT-ID             PIC X(10).
001500         10  REQUEST-TYPE         PIC X(1).
001600             88 VALID-REQ-TYPE    VALUE 'B' 'C'
001700                                        'I' 'O'.
001800             88 BACKGROUND-CHECK  VALUE 'B'.
001900             88 CREDIT            VALUE 'C'.
002000             88 INDUSTRY-DEBT     VALUE 'I'.
002100             88 OFAC              VALUE 'O'.
002200     05  BGC-SEGMENT-DATA.
002300         10  REQUEST-STATUS       PIC X(1).
002400             88 VALID-REQ-STATUS  VALUE 'P' 'I'
002500                                        'R' 'C'
002600                                        'D'.
002700             88 PENDING           VALUE 'P'.
002800             88 IN-PROCESS        VALUE 'I'.
002900             88 REJECTED          VALUE 'R'.
003000             88 CANCELLED         VALUE 'C'.
003100             88 DONE              VALUE 'D'.
003200         10  RESULTS              PIC X(1).
003300             88 VALID-RESULTS     VALUE 'P' 'F'
003400                                        'R'.
003500             88 PASS              VALUE 'P'.
003600             88 FAIL              VALUE 'F'.
003700             88 REVIEW            VALUE 'R'.
003800         10  BGC-SUBMIT-DATE.
003900             15  BGC-SUB-YYYY     PIC 9(4).
004000             15  BGC-SUB-MM       PIC 9(2).
004100             15  BGC-SUB-DD       PIC 9(2).
004200         10  BGC-SUBMIT-DATE-R    REDEFINES
004300             BGC-SUBMIT-DATE      PIC 9(8).
004400         10  BGC-COMPLETION-DATE.
004500             15  BGC-COMP-YYYY    PIC 9(4).
004600             15  BGC-COMP-MM      PIC 9(2).
004700             15  BGC-COMP-DD      PIC 9(2).
004800         10  BGC-COMPLETION-DATE-R REDEFINES
004900             BGC-COMPLETION-DATE  PIC 9(8).
005000         10  VENDOR               PIC X(1).
005100             88 VALID-VENDOR      VALUE 'B' 'V'.
005200             88 BIG               VALUE 'B'.
005300             88 VECTOR-ONE        VALUE 'V'.
005400         10  TIME-STAMP           PIC X(26).
005500         10  LAST-CHG-OPERATOR    PIC X(8).
005600         10  LAST-CHG-DATE.
005700             15  LST-CHG-YYYY     PIC 9(4).
005800             15  LST-CHG-MM       PIC 9(2).
005900             15  LST-CHG-DD       PIC 9(2).
006000         10  LAST-CHG-DATE-R      REDEFINES
006100             LAST-CHG-DATE        PIC 9(8).
006200         10  TEMPLATE-IND         PIC X(1).
006300         10  TEMPLATE             PIC X(10).
006400
