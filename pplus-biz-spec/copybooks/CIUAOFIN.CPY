000100*& DOS 01
000200*01  FINRA-LICENSE-SEGMENT.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS
000500*================================================================*
000600*  ENH #   NAME  YEAR            ENHANCEMENT DESCRIPTION         *
000700*  ENH905  2135   2008           LICENSING AND APPOINTMENTS      *
000800*================================================================*
000900     05  FINRA-SEGMENT-KEY.
001000         10  MSTR-COMPANY-CODE     PIC X(3).
001100         10  MSTR-AGENT-ID         PIC X(10).
001200         10  STATE-CODE            PIC X(3).
001300         10  FINRA-SERIES-CODE     PIC 9(2).
001400         10  FINRA-TERM-DATE.
001500             15  FINRA-TERM-YYYY   PIC 9(4).
001600             15  FINRA-TERM-MM     PIC 9(2).
001700             15  FINRA-TERM-DD     PIC 9(2).
001800         10  FINRA-TERM-DATE-R REDEFINES
001900                 FINRA-TERM-DATE   PIC 9(8).
002000     05  FINRA-SEGMENT-DATA.
002100         10  LICENSE-NUMBER        PIC X(20).
002200         10  FINRA-EFF-DATE.
002300             15  FINRA-EFF-YYYY    PIC 9(4).
002400             15  FINRA-EFF-MM      PIC 9(2).
002500             15  FINRA-EFF-DD      PIC 9(2).
002600         10  FINRA-EFF-DATE-R      REDEFINES
002700                 FINRA-EFF-DATE    PIC  9(8).
002800         10  FINRA-TERM-REASON-CODE
002900                                   PIC X(2).
003000         10  LAST-CHANGE-OPERATOR  PIC X(8).
003100         10  LAST-CHANGE-DATE.
003200             15  LAST-CHANGE-YYYY  PIC 9(4).
003300             15  LAST-CHANGE-MM    PIC 9(2).
003400             15  LAST-CHANGE-DD    PIC 9(2).
003500         10  LAST-CHANGE-DATE-R REDEFINES
003600             LAST-CHANGE-DATE  PIC 9(8).
003700         10  USER-AREA             PIC X(60).
003800         10  TIME-STAMP            PIC X(26).
