000100*& DOS 01
000200*01  COUNTY-APPOINTMENT-SEGMENT.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS
000500*================================================================*
000600*  ENH #   NAME  YEAR            ENHANCEMENT DESCRIPTION
000700*  ENH905  2135   2008            LICENSING AND APPOINTMENTS
000800*================================================================*
000900     05  COUNTY-APPT-SEGMENT-KEY.
001000         10  MSTR-COMPANY-CODE      PIC X(3).
001100         10  MSTR-AGENT-ID          PIC X(10).
001200         10  STATE-CODE             PIC X(3).
001300         10  STATUTORY-COMPANY-CODE PIC X(3).
001400         10  APPOINTMENT-TYPE        PIC X.
001500             88  FIRM-APPT                 VALUE 'F'.
001600             88  SUBSIDIARY-APPT           VALUE 'S'.
001700             88  INDIVIDUAL-APPT           VALUE 'I'.
001800             88  INDIVIDUAL-BROKER-APPT
001900                                           VALUE 'B' .
002000             88  CORPORATE-BROKER-APPT
002100                                           VALUE 'C'.
002200             88  INDIVDIUAL-GA-APPT        VALUE 'G'.
002300             88  CORPORATE-GA-APPT         VALUE 'H'.
002400         10  COUNTY-CODE                   PIC X(6).
002500         10  COUNTY-TERM-DATE.
002600             15  COUNTY-TERM-YYYY          PIC 9(4).
002700             15  COUNTY-TERM-MM            PIC 9(2).
002800             15  COUNTY-TERM-DD            PIC 9(2).
002900         10  COUNTY-TERM-DATE-R REDEFINES
003000                COUNTY-TERM-DATE           PIC 9(8).
003100     05  COUNTY-APPT-DATA.
003200         10  COUNTY-STATUS                 PIC X.
003300             88  VALID-COUNTY-STATUS       VALUE 'P' 'A' 'T'.
003400             88  PENDING-STATUS            VALUE 'P'.
003500             88  ACTIVE-STATUS             VALUE 'A'.
003600             88  TERMINATED-STATUS         VALUE 'T'.
003700         10  COUNTY-EFF-DATE.
003800             15  COUNTY-EFF-YYYY           PIC 9(4).
003900             15  COUNTY-EFF-MM             PIC 9(2).
004000             15  COUNTY-EFF-DD             PIC 9(2).
004100         10  COUNTY-EFF-DATE-R          REDEFINES
004200               COUNTY-EFF-DATE             PIC 9(8).
004300         10  COUNTY-TERM-REASON-CODE       PIC X(2).
004400         10  LAST-CHANGE-OPERATOR          PIC X(8).
004500         10  LAST-CHANGE-DATE.
004600             15  LAST-CHANGE-YYYY          PIC 9(4).
004700             15  LAST-CHANGE-MM            PIC 9(2).
004800             15  LAST-CHANGE-DD            PIC 9(2).
004900         10  LAST-CHANGE-DATE-R REDEFINES
005000                 LAST-CHANGE-DATE          PIC 9(8).
005100         10  USER-AREA                     PIC X(60).
005200         10  TIME-STAMP                    PIC X(26).
