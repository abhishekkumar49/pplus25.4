000100*& DOS 01
000200*01  APPOINTMENT-LOA-SEGMENT.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS
000500*================================================================*
000600*  ENH #   NAME  YEAR            ENHANCEMENT DESCRIPTION         *
000700*  ENH905  2135   2008            LICENSING AND APPOINTMENTS     *
000800*  ENH1249 2135   2015            APPOINMENT INTERFACE           * ENH1249
000900*                                 PROCESSING                     * ENH1249
001000*================================================================*
001100     05  APPT-ALOA-KEY.
001200         10  MSTR-COMPANY-CODE       PIC X(3).
001300         10  MSTR-AGENT-ID           PIC X(10).
001400         10  STATE-CODE              PIC X(3).
001500         10  STATUTORY-COMPANY-CODE  PIC X(3).
001600         10  APPOINTMENT-TYPE        PIC X.
001700             88  FIRM-APPT           VALUE 'F'.
001800             88  SUBSIDIARY-APPT     VALUE 'S'.
001900             88  INDIVIDUAL-APPT     VALUE 'I'.
002000             88  INDIVIDUAL-BROKER-APPT
002100                                     VALUE 'B'.
002200             88  CORPORATE-BROKER-APPT
002300                                     VALUE 'C'.
002400             88  INDIVDIUAL-GA-APPT  VALUE 'G'.
002500             88  CORPORATE-GA-APPT   VALUE 'H'.
002600         10  ALOA-CODE               PIC X(3).
002700         10  ALOA-TERMINATION-DATE.
002800             15      ALOA-TERM-YYYY          PIC 9(4).
002900             15      ALOA-TERM-MM            PIC 9(2).
003000             15      ALOA-TERM-DD            PIC 9(2).
003100         10  ALOA-TERMINATION-DATE-R REDEFINES
003200                   ALOA-TERMINATION-DATE       PIC 9(8).
003300     05  APPT-ALOA-DATA.
003400         10  ALOA-EFFECTIVE-DATE.
003500             15  ALOA-EFF-YYYY               PIC 9(4).
003600             15  ALOA-EFF-MM                 PIC 9(2).
003700             15  ALOA-EFF-DD                 PIC 9(2).
003800         10  ALOA-EFFECTIVE-DATE-R          REDEFINES
003900                   ALOA-EFFECTIVE-DATE       PIC 9(8).
004000         10  ALOA-APPT-STATUS                PIC X.
004100             88  PENDING-STATUS              VALUE 'P'.
004200             88  ACTIVE-STATUS               VALUE 'A'.
004300             88  TERMINATED-STATUS           VALUE 'T'.
004400         10  ALOA-TERMINATION-REASON         PIC X(2).
004500         10  LAST-CHANGE-OPERATOR            PIC X(8).
004600         10  LAST-CHANGE-DATE.
004700             15  LAST-CHANGE-YYYY            PIC 9(4).
004800             15  LAST-CHANGE-MM              PIC 9(2).
004900             15  LAST-CHANGE-DD              PIC 9(2).
005000         10  LAST-CHANGE-DATE-R REDEFINES
005100                 LAST-CHANGE-DATE            PIC 9(8).
005200         10  USER-AREA                       PIC X(60).
005300         10  TIME-STAMP                      PIC X(26).
005400         10  APPT-SUBMIT-DATE.                                     ENH1249
005500             15 APPT-SUBMIT-YYYY             PIC 9(4).             ENH1249
005600             15 APPT-SUBMIT-MM               PIC 9(2).             ENH1249
005700             15 APPT-SUBMIT-DD               PIC 9(2).             ENH1249
005800         10  APPT-SUBMIT-DATE-R REDEFINES                          ENH1249
005900             APPT-SUBMIT-DATE                PIC 9(8).             ENH1249
006000         10  APPT-COMP-DATE.                                       ENH1249
006100             15 APPT-COMP-YYYY               PIC 9(4).             ENH1249
006200             15 APPT-COMP-MM                 PIC 9(2).             ENH1249
006300             15 APPT-COMP-DD                 PIC 9(2).             ENH1249
006400         10  APPT-COMP-DATE-R REDEFINES                            ENH1249
006500             APPT-COMP-DATE                  PIC 9(8).             ENH1249
006600         10  APPT-REQUEST-STATUS             PIC X.                ENH1249
006700             88 PENDING-STATUS               VALUE 'P'.            ENH1249
006800             88 REJECTED-STATUS              VALUE 'R'.            ENH1249
006900             88 CANCELLED-STATUS             VALUE 'C'.            ENH1249
007000             88 COMPLETED-STATUS             VALUE 'D'.            ENH1249
007100             88 FAILED-STATUS                VALUE 'F'.            ENH1249
007200             88 IN-PROCESS-STATUS            VALUE 'I'.            ENH1249
007300             88 ACCEPTED-STATUS              VALUE 'A'.            ENH1249
007400             88 SUBMITTED-STATUS             VALUE 'S'.            ENH1249
007500         
