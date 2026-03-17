000100*& DOS 01
000200*01  DTCC-TRANSACTION-REQUESTS.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH1143  7962  2013  PRODUCT TRAINING VALIDAITON               *
001200*=================================================================
001201     02  ERROR-COMPANY-CODE              PIC X(3).
001210     02  DTCC-TRANSACTION-RECORDS OCCURS 99 TIMES.
001900         03  DTCC-TRANSACTION-DATA.
002000             05  MASTER-COMPANY-CODE     PIC X(3).
002100             05  MASTER-AGENT-ID         PIC X(10).
002200             05  STATE-CODE              PIC X(3).
002300             05  PRODUCT-TRAINING        PIC X(6).
002400             05  COURSE-HOURS            PIC 9(3).
003100             05  CEU-EFFECTIVE-DATE.
003200                 10  CEU-EFFECTIVE-YYYY  PIC 9(4).
003300                 10  CEU-EFFECTIVE-MM    PIC 9(2).
003400                 10  CEU-EFFECTIVE-DD    PIC 9(2).
003500             05  CEU-EFFECTIVE-DATE-R REDEFINES
003600                 CEU-EFFECTIVE-DATE      PIC 9(8).
003700             05  CEU-EXPIRATION-DATE.
003800                 10  CEU-EXPIRATION-YYYY PIC 9(4).
003900                 10  CEU-EXPIRATION-MM   PIC 9(2).
004000                 10  CEU-EXPIRATION-DD   PIC 9(2).
004100             05  CEU-EXPIRATION-DATE-R REDEFINES
004200                 CEU-EXPIRATION-DATE     PIC 9(8).
004300             05  LAST-CHANGE-OPERATOR    PIC X(8).
004400             05  LAST-CHANGE-DATE.
004500                 15  LAST-CHANGE-YYYY    PIC 9(4).
004600                 15  LAST-CHANGE-MM      PIC 9(2).
004700                 15  LAST-CHANGE-DD      PIC 9(2).
004800             05  LAST-CHANGE-DATE-R REDEFINES
004900                 LAST-CHANGE-DATE        PIC 9(8).
005000             05  TIME-STAMP              PIC X(26).
005010         03  ERROR-IND                   PIC X(1) VALUE SPACES.
005011             88  ERROR-OCCURRED          VALUE 'Y'.
005100         
