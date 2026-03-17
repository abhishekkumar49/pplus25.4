000100*& DOS 01
000200*01  CONTINUING-EDUCATION-SEGMENT.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS
000500*================================================================*
000600*  ENH #   NAME  YEAR            ENHANCEMENT DESCRIPTION         *
000700*  ENH905  XXXX   2008           LICENSING AND APPOINTMENTS      *
000800*  ENH1248 2135   2015           PRODUCER ONBAORDING - CONTINUING* ENH1248
000900*                                EDUCATION INTERFACES            * ENH1248
001000*================================================================*
001100     05  CEU-SEGMENT-KEY.
001200         10  MSTR-COMPANY-CODE    PIC X(3).
001300         10  MSTR-AGENT-ID        PIC X(10).
001400         10  STATE-CODE           PIC X(3).
001500         10  PRODUCT-TRAINING     PIC X(6).
001600         10  CEU-EFFECTIVE-DATE.
001700             15  CEU-EFF-YYYY     PIC 9(4).
001800             15  CEU-EFF-MM       PIC 9(2).
001900             15  CEU-EFF-DD       PIC 9(2).
002000         10  CEU-EFFECTIVE-DATE-R REDEFINES
002100               CEU-EFFECTIVE-DATE PIC 9(8).
002200     05  CEU-SEGMENT-DATA.
002300         10  CEU-EXPIRATION-DATE.
002400             15  CEU-EXPY-YYYY    PIC 9(4).
002500             15  CEU-EXPY-MM      PIC 9(2).
002600             15  CEU-EXPY-DD      PIC 9(2).
002700         10  CEU-EXPIRATION-DATE-R  REDEFINES
002800               CEU-EXPIRATION-DATE  PIC 9(8).
002900         10  COURSE-HOURS           PIC 9(3).
003000         10  LAST-CHANGE-OPERATOR   PIC X(8).
003100         10  LAST-CHANGE-DATE.
003200             15  LAST-CHANGE-YYYY   PIC 9(4).
003300             15  LAST-CHANGE-MM     PIC 9(2).
003400             15  LAST-CHANGE-DD     PIC 9(2).
003500         10  LAST-CHANGE-DATE-R REDEFINES
003600             LAST-CHANGE-DATE       PIC 9(8).
003700         10  USER-AREA              PIC X(60).
003800         10  TIME-STAMP             PIC X(26).
003900         10  REGISTRATION-SUBMIT-DATE.                             ENH1248
004000             15  REGISTRATION-SUBMIT-YYYY  PIC 9(4).               ENH1248
004100             15  REGISTRATION-SUBMIT-MM    PIC 9(2).               ENH1248
004200             15  REGISTRATION-SUBMIT-DD    PIC 9(2).               ENH1248
004300         10  REGISTRATION-SUBMIT-DATE-R  REDEFINES                 ENH1248
004400               REGISTRATION-SUBMIT-DATE    PIC 9(8).               ENH1248
004500         10  REGISTRATION-STATUS    PIC X(1).                      ENH1248
004600             88 PENDING           VALUE 'P'.                       ENH1248
004700             88 REJECTED          VALUE 'R'.                       ENH1248
004800             88 ACCEPTED          VALUE 'A'.                       ENH1248
004900             88 COMPLETED         VALUE 'C'.                       ENH1248
005000         10  COURSE-COMPLETION-DATE.                               ENH1248
005100             15  COURSE-COMPLETION-YYYY   PIC 9(4).                ENH1248
005200             15  COURSE-COMPLETION-MM     PIC 9(2).                ENH1248
005300             15  COURSE-COMPLETION-DD     PIC 9(2).                ENH1248
005400         10  COURSE-COMPLETION-DATE-R   REDEFINES                  ENH1248
005500               COURSE-COMPLETION-DATE   PIC 9(8).                  ENH1248
005600         10  USER-ID              PIC X(10).                       ENH1248
