000100*& DOS 01
000200*01  VENDOR-EXTRACT-SEGMENT.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS
000500*================================================================*
000600*  ENH #   NAME  YEAR           ENHANCEMENT DESCRIPTION
000700*ENH1247 Z002135 2015           PRODUCER ONBOARDING -              ENH1247
000800*                                BACKGROUND CHECKS.                ENH1247
000900*================================================================*
001000     05  VENEXT-SEGMENT-DATA.
001100         10  VENDOR-ID               PIC X(02).
001200             88 BUSINESS-INFO-GROUP  VALUE '01'.
001300             88 LIMRA                VALUE '02'.
001400             88 REG-ED               VALUE '03'.
001500         10  EXTRACT-TYPE            PIC X(02).
001600             88 CONTINUING-ED-EXTRACT VALUE '01'.
001700             88 APPOINTMENT-EXTRACT   VALUE '02'.
001800             88 BACKGROUND-EXTRACT    VALUE '03'.
001900         10  COURSE-ID               PIC X(06).
002000         10  VENDOR-COURSE-ID        PIC X(50).
002100         10  EXTRACT-FREQUENCY-CODE  PIC X(02).
002200             88  STANDARD-FREQUENCY-VALUES
002300               VALUE 'W ' 'B ' 'S ' 'M ' 'Q ' 'D '.
002400             88  DAILY-FREQUENCY           VALUE 'D '.
002500             88  WEEKLY-FREQUENCY          VALUE 'W '.
002600             88  BIWEEKLY-FREQUENCY        VALUE 'B '.
002700             88  SEMI-MONTHLY-FREQUENCY    VALUE 'S '.
002800             88  MONTHLY-FREQUENCY         VALUE 'M '.
002900             88  QUARTERLY-FREQUENCY       VALUE 'Q '.
003000         10  NEXT-EXTRACT-DATE.
003100             15  NEXT-EXTRACT-YYYY         PIC 9(04).
003200             15  NEXT-EXTRACT-MM           PIC 9(02).
003300             15  NEXT-EXTRACT-DD           PIC 9(02).
003400         10  LAST-EXTRACT-DATE.
003500             15  LAST-EXTRACT-YYYY         PIC 9(04).
003600             15  LAST-EXTRACT-MM           PIC 9(02).
003700             15  LAST-EXTRACT-DD           PIC 9(02).
003800         10  LAST-CHG-OPERATOR       PIC X(08).
003900         10  LAST-CHG-DATE.
004000             15 LAST-CHG-YYYY              PIC 9(04).
004100             15 LAST-CHG-MM                PIC 9(02).
004200             15 LAST-CHG-DD                PIC 9(02).
004300         10  TIME-STAMP              PIC X(26).
