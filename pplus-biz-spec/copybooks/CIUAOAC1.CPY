000100*& DOS 01
000200*01  AGENT-COMMISSION-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*                                                                *
000900* ENH1.5   KLP  10/30/2002  DATA INTEGRITY                       *
001000* ENH737   PAT  06/15/2004  DISTRIBUTION TABLES, ADDITIONAL      *
001100*                           ACCOUNTS AND ACCOUNT POSTING PROCESS.*
001110* ESM061   0955 11/03/2004  VESTING AND REVERSION OPTIONS AND    *
001120*                           RULES ENHANCEMENT.                   *
001130* ENH953        2009        REPORTS & DASHBOARD                  *
001131* ENH780   7962 06/07/2010  INCREASE HIERARCHY LEVELS            * ENH780
001132* ENH1134  7962 08/27/2012  ENHANCED REFERENTIAL ADDRESS         * ENH1134
001133*PPLUS-334 7962 10/22/2012  REDEFINE CERTAIN NUMERIC FIELDS TO   * P334
001134*                           HAVE ALPHANUMERIC FORMATS TO SUPPORT * P334
001135*                           PROPER REPORTING OF "BLANK" VALUES   * P334
001136*                           FOR THOSE FIELDS AS NECESSARY ON THE * P334
001137*                           O03 REPORT                           * P334
001138* ENH1146  7962 01/10/2014  FLEXIBLE COMPENSATION                * ENH1146
001139*PPLUS-52  7962 09/08/2014  UPDATE COMMISSION RATE OVERRIDE TO   * P52
001140*                           CARRY PRECISION TO THREE DECIMAL     * P52
001141*                           PLACES                               * P52
001142*ENH1259   2135 02/12/2016  ADD NEW FIELD ROLE TYPE              * ENH1259
001143*ENH1331   2664 07/26/2021  DTCC PAYMENT AT AGREEMENT LEVEL      *
001144*ENH1322   2664 10/15/2021  DEVELOP RIA COMPENSATION PROCESSES   * ENH1322
001145*PPLUS-72  Z2614   10/2022  END OF LINE CHARACTER ADJUST         *
001200*================================================================*
001300     05  AGENT-COMMISSION-DATA.
001400         10  AGENT-COMMISSION-KEY.
001500             15  COMPANY-CODE                 PIC X(03).
001600             15  COMMISSION-AGENT-NUMBER.
001700                 20  AGENT-ID                 PIC X(10).
001800                 20  AGENT-PROFILE            PIC X(03).
001900             15  TERMINATION-DATE.
002000                 20  TERMINATION-YYYY         PIC 9(04).
002100                 20  TERMINATION-MM           PIC 9(02).
002200                 20  TERMINATION-DD           PIC 9(02).
002210             15  TERMINATION-DATE-R           REDEFINES
002220                 TERMINATION-DATE             PIC 9(08).
002230         10  ACR-TEMPLATE-INFORMATION.                            ENH669
002240             15  TEMPLATE-ID                  PIC X(10).          ENH669
002300         10  LAST-CHANGE-OPERATOR             PIC X(08).
002400         10  LAST-CHANGE-DATE.
002500             15  LAST-CHANGE-YYYY             PIC 9(04).
002600             15  LAST-CHANGE-MM               PIC 9(02).
002700             15  LAST-CHANGE-DD               PIC 9(02).
002710         10  LAST-CHANGE-DATE-R               REDEFINES
002720             LAST-CHANGE-DATE                 PIC 9(08).
002800         10  EFFECTIVE-DATE.
002900             15  EFFECTIVE-YYYY               PIC 9(04).
003000             15  EFFECTIVE-MM                 PIC 9(02).
003100             15  EFFECTIVE-DD                 PIC 9(02).
003110         10  EFFECTIVE-DATE-R                 REDEFINES
003120             EFFECTIVE-DATE                   PIC 9(08).
003200         10  HIERARCHY-LEVEL                  PIC 9(02).
003300*        10  FILLER-1                         PIC X(01).           ENH780
003310         10  SKIP-CALCULATIONS-IND            PIC X(01).           ENH780
003320             88  SKIP-CALCULATIONS-THIS-LEVEL VALUE 'Y'.           ENH780
003400         10  CONTRACT-TYPE-CODE               PIC X(06).
003500         10  ADVANCE-PLAN-CODE                PIC X(06).
003600         10  REVERT-LEVEL                     PIC 9(02).
003700         10  REVERSION-CODE                   PIC X(01).
003800             88  REVERSION-NOT-INDICATED      VALUE ' '.
003900             88  USE-VALUE-IN-REVERT-LEVEL    VALUE 'L'.
004000             88  PAY-NEXT-LEVEL-IN-HIERARCHY  VALUE 'N'.
004100             88  PAY-THE-HOME-OFFICE          VALUE 'H'.
004110             88  REVERT-TO-SELF               VALUE 'S'.
004120             88  REVERT-OTHER                 VALUE 'O'.          ESM061
004200         10  USER-AREA-1                      PIC X(60).
004300         10  USER-AREA-2                      PIC X(60).
004400         10  REFERRAL-FEE-IND                 PIC X(01).
004500             88  REFERRAL-FEE                 VALUE 'Y'.
004600         10  NET-COMMISSION-IND               PIC X.
004700             88  ELIGIBLE-TO-RETAIN           VALUE 'Y'.
004800         10  NET-COMM-ELIGIBILITY-DATE.
004900             15  NET-COMM-ELIG-YYYY           PIC 9(04).
005000             15  NET-COMM-ELIG-MM             PIC 9(02).
005100             15  NET-COMM-ELIG-DD             PIC 9(02).
005101         10  NET-COMM-ELIGIBILITY-DATE-R      REDEFINES
005102             NET-COMM-ELIGIBILITY-DATE        PIC 9(08).
005110         10  TERMINATION-REASON               PIC X(02).
005120             88  SYSTEM-TERMINATED  VALUES 'M1' 'M2' 'ST'.
005130         10  SERVICE-FEE-IND                  PIC X.
005140             88  ELIGIBLE-FOR-SERVICE-FEES    VALUE 'Y'.
005150         10  EXPENSE-ALLOWANCE-IND            PIC X.
005160             88  ELIGIBLE-FOR-EXP-ALLOWANCES  VALUE 'Y'.
005200         10  REGION-NUMBER                    PIC X(05).
005210         10  WACC-INDICATOR                   PIC X(01).
005220         10  DART-EFFECTIVE-DATE.
005230             15  DART-EFF-YYYY                PIC 9(04).
005240             15  DART-EFF-MM                  PIC 9(02).
005250             15  DART-EFF-DD                  PIC 9(02).
005260         10  DART-EFFECTIVE-DATE-R            REDEFINES
005270             DART-EFFECTIVE-DATE              PIC 9(8).
005280         10  DART-TERMIN-DATE.
005290             15  DART-TERM-YYYY               PIC 9(04).
005291             15  DART-TERM-MM                 PIC 9(02).
005292             15  DART-TERM-DD                 PIC 9(02).
005293         10  DART-TERMIN-DATE-R               REDEFINES
005294             DART-TERMIN-DATE                 PIC 9(8).
005295         10  AGENT-TERM-STATUS                PIC X.
005296             88  VALID-AGENT-TERM-STATUS      VALUE 'N' 'S'.
005297         10  FICA-IND                         PIC X.
005298             88  VALID-FICA-IND               VALUE 'N' 'Y'.
005299         10  TRANSL-NUMBER                    PIC X(10).
005300         10  TIME-STAMP                       PIC X(26).          ENH1.5
005301         10  BROKER-DEALER-NUM                PIC X(5).           ENH669
005302         10  BD-BRANCH-NUM                    PIC X(9).           ENH669
005303         10  OSJ-IND                          PIC X(6).           ENH669
005304         10  OTHER-BD-CODE                    PIC X(9).           ENH669
005305         10  HOUSE-ACCOUNT                    PIC X.              ENH669
005306         10  TEMPLATE-IND                     PIC X.              ENH669
005307             88  TEMPLATE                     VALUE 'Y'.          ENH669
005308         10  TEMPLATE-SUP-ID                  PIC X(10).          ENH669
005309         10  TEMPLATE-SUP-PRO                 PIC X(3).           ENH669
005310         10  POSITION-TYPE-IND                PIC X(02).          ENH669
005311             88  COURTESY-CALC-ONLY          VALUE '01'.          ENH669
005312             88  BROKER-DEALER               VALUE '04'.          ENH669
005313         10  POSITION-TYPE-IND-NUM REDEFINES                      ENH669
005314             POSITION-TYPE-IND                PIC 9(02).          ENH669
005315         10  DIST-TABLE-ID                    PIC X(03).          ENH737
005316*        10  FILLER                           PIC X(66).          ENH1.5
005317*        10  FILLER                           PIC X(40).          ENH669
005318         10  REVERT-AGENT-ID                  PIC X(10).          ESM061
005319         10  REVERT-AGENT-PRO                 PIC X(03).          ESM061
005320         10  SERVICE-DATE.                                        ESM061
005321             15  SERVICE-DATE-YYYY            PIC 9(04).          ESM061
005322             15  SERVICE-DATE-MM              PIC 9(02).          ESM061
005323             15  SERVICE-DATE-DD              PIC 9(02).          ESM061
005324         10  SERVICE-DATE-R                   REDEFINES           ESM061
005325             SERVICE-DATE                     PIC 9(08).          ESM061
005326         10  INITIAL-CREATE-TIMESTAMP         PIC X(26).          ENH953
005330         10  ADDRESS-POINTER-IND              PIC X(1).            ENH1134
005340             88 ADDRESS-POINTER-PRESENT       VALUE 'Y'.           ENH1134
005350         10  ROLE-TYPE                        PIC X(03).           ENH1259
005360         10 BILLING-PERMISSION                PIC X(01).          ENH1322
005370     05  PLAN-TABLE-OVERRIDE-DATA   OCCURS  20 TIMES.
005400         10  COVERAGE-PLAN-CODE               PIC X(06).
005500         10  PRODUCT-CODE                     PIC X(02).
005600*        10  COMMISSION-RATE-OVERRIDE         PIC S9(3)V99 COMP-3. P52
005610         10  COMMISSION-RATE-OVERRIDE         PIC S9(3)V999        P52
005620                                                           COMP-3. P52
005630         10  COMMISSION-RATE-OVERRIDE-ALFA REDEFINES               P334
005640             COMMISSION-RATE-OVERRIDE         PIC X(03).           P334
005700         10  TABLE-ENTRY-OVERRIDE             PIC X(3).
005800         10  OVERRIDE-INDICATOR               PIC X.
005900             88  NO-OVERRIDE                  VALUE ' '.
006000             88  RATE-OVERRIDE                VALUE 'R'.
006100             88  TABLE-ENTRY-OVERRIDDEN       VALUE 'T'.
006200     05  REFERENTIAL-ADDRESS-DATA   OCCURS  99 TIMES.
006300         10  ADDRESS-TYPE                     PIC 9(2).            ENH1134
006400             88  VALID-ADDRESS-TYPE           VALUE 01 THRU 99.    ENH1134
006500             88  PRIMARY-ADDR                 VALUE 1.             ENH1134
006600             88  ALTERNATE-ADDR               VALUE 2.             ENH1134
006700             88  BUSINESS-ADDR                VALUE 3.             ENH1134
006800             88  CHECK-ADDR                   VALUE 4.             ENH1134
006900             88  AGENCY-ADDR                  VALUE 5.             ENH1134
007000             88  DELIVERY-ADDR                VALUE 6.             ENH1134
007100             88  EXPRESS-ADDR                 VALUE 7.             ENH1134
007200             88  MAILING-ADDR                 VALUE 8.             ENH1134
007300             88  OFFICE-ADDR                  VALUE 9.             ENH1134
007400             88  PARCEL-OVRNIT-ADDR           VALUE 10.            ENH1134
007500             88  RESIDENCE-ADDR               VALUE 11.            ENH1134
007600             88  SATELLITE-ADDR               VALUE 12.            ENH1134
007700             88  SHIPPING-ADDR                VALUE 13.            ENH1134
007800             88  STATEMENT-ADDR               VALUE 14.            ENH1134
007900             88  STREET-ADDR                  VALUE 15.            ENH1134
008000             88  PAYYE-ADDR                   VALUE 16.            ENH1134
008100             88  FUTURE-ADDR                  VALUE 17.            ENH1134
008200             88  FUTURE-ADDR                  VALUE 18.            ENH1134
008300             88  FUTURE-ADDR                  VALUE 19.            ENH1134
008400             88  FUTURE-ADDR                  VALUE 20.            ENH1134
008500         10  ADDRESS-TYPE-ALFA REDEFINES ADDRESS-TYPE              ENH1134
008600                                              PIC X(02).           ENH1134
008700         10  REFER-COMP-CODE                  PIC X(03).           ENH1134
008800         10  REFER-ADDRESS-ID                 PIC X(10).           ENH1134
008900         10  REFER-AGENCY REDEFINES REFER-ADDRESS-ID.              ENH1134
009000             15  REF-ADDR-SPACE               PIC X(4).            ENH1134
009100             15  REF-ADDR-AGENCY              PIC X(6).            ENH1134
009200         10  REFER-RECORD-TYPE                PIC 9(2).            ENH1134
009300             88  VALID-REF-RECORD-TYPE        VALUE 1,2.           ENH1134
009400             88  PRODUCER-REC                 VALUE 1.             ENH1134
009500             88  OFFICE-REC                   VALUE 2.             ENH1134
009600         10  REFER-RECORD-TYPE-ALFA REDEFINES REFER-RECORD-TYPE    ENH1134
009700                                              PIC X(02).           ENH1134
009800         10  REFER-ADDRESS-TYPE               PIC 9(2).            ENH1134
009900             88  VALID-REF-ADD-TYPE           VALUE 01 THRU 99.    ENH1134
010000         10  REFER-ADDRESS-TYPE-ALFA REDEFINES REFER-ADDRESS-TYPE  ENH1134
010100                                              PIC X(02).           ENH1134
010200     05  FLEX-COMP-DATA             OCCURS  99 TIMES.              ENH1146
010300         10  PRODUCT-GROUPING                 PIC X(2).            ENH1146
010400         10  FLEX-COMP-SCHEMA-TYPE            PIC X(2).            ENH1146
010500         10  FLEX-COMP-SCHEMA-ID              PIC 9(9).            ENH1146
010600         10  FLEX-COMP-SCHEMA-ID-ALFA REDEFINES                    ENH1146
010700             FLEX-COMP-SCHEMA-ID              PIC X(9).            ENH1146
010800     05  ACR-PAYMENT-DATA.                                         ENH1331
010900         10  PAY-AT-ACR-LEVEL                 PIC X(1).            ENH1331
011000             88 PAY-AT-ACR-YES                VALUE 'Y'.           ENH1331
011100             88 PAY-AT-ACR-NO                 VALUES ' ', 'N'.     ENH1331
011200         10  PAYMENT-METHOD                   PIC X(1).            ENH1331
011300             88 DTCC-PAYMENT                  VALUE 'D'.           ENH1331
