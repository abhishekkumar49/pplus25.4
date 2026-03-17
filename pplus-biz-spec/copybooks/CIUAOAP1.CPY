000100*& DOS 01
000200*01  AGENT-PERSONAL-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* BASE   Z000807 3/02  REMOVE ALTERNATE ADDRESS                  *
000900* ENH1.5   8422 12/02  DATA INTEGRITY                            *
001000* ENH669 CT04962 02/03 INHERITANCE/DEFAULTING OF                 *
001100*                      DISTRIBUTOR ATTRIBUTES                    *
001200* ENH737 CT07962 06/04 DISTRIBUTION TABLES, ADDITIONAL ACCOUNTS  *
001210*                      AND ACCOUNT POSTING PROCESS.              *
001211* ESM061 Z000955 11/04 VESTING AND REVERSION OPTIONS AND RULES   *
001212*                      ENHANCEMENT.                              *
001213* ESM063  Z001586 12/04 ERRORS AND OMISSIONS COVERAGE            *
001214* ENH847 Z001923 07/07 ADDITIONS OF NATIONAL PRODUCER NUMBER     * ENH847
001215*                      FIELD                                     * ENH847
001216* PP0810 Z001923 04/08 PERFORMANCE PLUS RELEASE 08.1.0           * PP0810
001217*                      INCLUDED NEW 88 CONDITION UNDER AGENT     * PP0810
001218*                      STATUS FOR NEW PRODUCER ADD PROCESS       * PP0810
001219* ENH905 Z002135 02/09 LICENSING AND APPOINTMENTS                * ENH905
001220* ENH1102   2135 10/11 EXPANSION OF ACCOUNT NUMBER FIELD         * ENH1102
001221* PPLUS-53  2135 08/14 CHANGING ROUTING NUMBER FROM DECIMAL TO   * P53
001222*                      CHARCTER VARIABLE                         * P53
001223* PPLUS-77  7962 08/14 ADD EFT INDICATOR TO DISTINGUISH CHECKING * P77
001224*                      AND SAVINGS ACCOUNTS                      * P77
001225* ENH1259   2135 03/16 ADD NICK NAME AND SPOUSE NAME FIELD       * ENH1259
001226* ENH1243   2135 04/16 PAY ON DEMAND.                            * ENH1243
001227* ENH1275   2595 07/17 ENABLE MULTIPLE EFT ALLOCATION FOR        * ENH1275
001228*                      PRODUCER.                                   ENH1275
001229* ENH1148 Z002620 7/18 NEW FIELD FOR PRODUCER DEBT MANAGEMENT.   * ENH1148
001230* ENH1319 Z002664 08/20  DTCC COMMISSION FEED                    *
001231* ENH1331    07/2021 Z002695 DTCC PAYMENT FOR AGREEMENT LEVEL    * ENH1331
001232* ENH1361 Z002617 10/19 DEDUCTION PROCESSING BY PERCENTAGE       * ENH1361
001233* PPLUS-72    10/2022   Z2614 END OF LINE CHARACTER ADJUST       *
001240*ENH1372 Z002139  6/8   INTERNATIONAL ADDRESS SUPPORT:           * ENH1372
001250*                      ADDED 88 LEVEL UNDER COUNTRY-CODE         * ENH1372
001260*ENH1293  Z002138  2023      PROVIDE PRODUCER EXTRACT TO         *
001270*                             EXTERNAL SYSTEM                    *
001271*ENH1413  Z002138  2024      NEW SEX/GENDER CODE OF N/A          *
001272*ENH1414  Z002139  2024      LANGUAGE PREFERENCE                 *
001273*ENH1416  Z002138  2024      COMPANY NAME ADDRESS LINE           *
      *ENH1454  Z002139  2025      MINIMUM-EFT-AMOUNT,MIN-EFT-AMT      *
      *ENH1447  Z002139  2025      ADD DO NOT MAIL FLAG                *
      *ENH1462  Z002139  2025  ADD AGENT IDENTIFY NUMBER AND ENTITY ID *
      *ENH1446  Z002138  2025  ADD MAX POLICY ADVANCE AMOUNT           *
      *ENH1539  Z002139  2025  ADD SALESFORCE ID TO APR                *
      *ENH1445  Z002139  2025 ADD STATEMENT INDICATOR TO APR           *
      *ENH1537  Z002138  2025  ADD ORIGINAL COMPANY CODE               *
001280*================================================================*
001300     05  MASTER-AGENT-KEY.
001400         10  MASTER-AGENT-ID                  PIC X(10).
001500         10  MASTER-COMPANY-CODE              PIC X(3).
001600         10  PERSONAL-COMPANY-CODE            PIC X(3).
001601         10  PERSONAL-AGENT-ID                PIC X(10).
001602     05  AGENT-KEY.
001603         10  COMPANY-CODE                 PIC X(3).
001604         10  AGENT-ID                     PIC X(10).
001610     05  APR-TEMPLATE-INFORMATION.                                ENH669
001620         10  TEMPLATE-ID                  PIC X(10).              ENH669
001630     05  EFFECTIVE-DATE.
001700         10  EFFECTIVE-YYYY               PIC 9(4).
001800         10  EFFECTIVE-MM                 PIC 99.
001900         10  EFFECTIVE-DD                 PIC 99.
001910     05  EFFECTIVE-DATE-R                 REDEFINES
001920         EFFECTIVE-DATE                   PIC 9(8).
002000     05  TERMINATION-DATE.
002100         10  TERMINATION-YYYY             PIC 9(4).
002200         10  TERMINATION-MM               PIC 99.
002300         10  TERMINATION-DD               PIC 99.
002310     05  TERMINATION-DATE-R               REDEFINES
002320         TERMINATION-DATE                 PIC 9(8).
002400     05  LAST-CHANGE-OPERATOR             PIC X(8).
002500     05  LAST-CHANGE-DATE.
002600         10  LAST-CHANGE-YYYY             PIC 9(4).
002700         10  LAST-CHANGE-MM               PIC 99.
002800         10  LAST-CHANGE-DD               PIC 99.
002810     05  LAST-CHANGE-DATE-R               REDEFINES
002820         LAST-CHANGE-DATE                 PIC 9(8).
002900     05  LAST-STATUS-CHANGE-DATE.
003000         10  LAST-STATUS-CHANGE-YYYY      PIC 9(4).
003100         10  LAST-STATUS-CHANGE-MM        PIC 99.
003200         10  LAST-STATUS-CHANGE-DD        PIC 99.
003210     05  LAST-STATUS-CHANGE-DATE-R        REDEFINES
003220         LAST-STATUS-CHANGE-DATE          PIC 9(8).
003300     05  INACTIVE-BEGIN-DATE.
003400         10  INACTIVE-BEGIN-YYYY          PIC 9(4).
003500         10  INACTIVE-BEGIN-MM            PIC 99.
003600         10  INACTIVE-BEGIN-DD            PIC 99.
003610     05  INACTIVE-BEGIN-DATE-R            REDEFINES
003620         INACTIVE-BEGIN-DATE              PIC 9(8).
003700     05  INACTIVE-END-DATE.
003800         10  INACTIVE-END-YYYY            PIC 9(4).
003900         10  INACTIVE-END-MM              PIC 99.
004000         10  INACTIVE-END-DD              PIC 99.
004010     05  INACTIVE-END-DATE-R              REDEFINES
004020         INACTIVE-END-DATE                PIC 9(8).
004100     05  AGENT-STATUS                     PIC X.
004200         88  ACTIVE-STATUS                VALUE 'A'.
004300         88  INACTIVE-STATUS              VALUE 'I'.
004400         88  TERMINATED-STATUS            VALUE 'T'.
004410         88  VESTED-STATUS                VALUE 'V'.              ESM061
004420         88  PENDING-STATUS               VALUE 'P'.               PP0810
004500     05  TAX-ID.
004600         10  TAX-NUMBER                   PIC X(15).
004700         10  TAX-SUFFIX                   PIC X.
004800     05  PAYEE-IND                        PIC X.
004900         88  PAY-THE-PAYEE                VALUE 'Y'.
005000     05  INACTIVE-REASON-CODE             PIC X(2).
005100     05  TERMINATION-REASON-CODE          PIC X(2).
005110         88  SYSTEM-TERMINATED            VALUES 'ST' 'M1' 'M2'.
005200     05  HOLD-CODE                        PIC X.
005300         88  AGENT-NOT-HELD               VALUES ' ' 'N'.
005400         88  MEMO-ENTRIES-ONLY            VALUE '2'.
005500     05  HOLD-EFFECTIVE-DATE.
005600         10  HOLD-EFFECTIVE-YYYY          PIC 9(4).
005700         10  HOLD-EFFECTIVE-MM            PIC 99.
005800         10  HOLD-EFFECTIVE-DD            PIC 99.
005810     05  HOLD-EFFECTIVE-DATE-R            REDEFINES
005820         HOLD-EFFECTIVE-DATE              PIC 9(8).
005900     05  AGENT-NAME.
006000         10  LAST-NAME                    PIC X(35).
006100         10  FIRST-NAME                   PIC X(25).
006200         10  NAME-PREFIX                  PIC X(10).
006300         10  NAME-SUFFIX                  PIC X(10).
006310     05  MIDDLE-NAME                      PIC X(25).              ENH669
006400     05  AGENT-ADDRESS.
006410         10  COMP-NAME                    PIC X(35).               ENH1416
006500         10  ADDRESS-LINE-1               PIC X(35).
006600         10  ADDRESS-LINE-2               PIC X(35).
006700         10  ADDRESS-LINE-3               PIC X(35).
006800         10  ADDRESS-LINE-4               PIC X(35).
006900         10  ADDRESS-LINE-5               PIC X(35).
006901         10  CITY-STATE REDEFINES ADDRESS-LINE-5.
006902             15  CITY-CODE                PIC X(30).
007000             15  STATE-CODE               PIC X(3).
007001             15  FILLER                   PIC X(2).
007100         10  ZIP-POSTAL-CODE              PIC X(15).
007200         10  ZIP-PREFIX-SUFFIX            REDEFINES
007300                           ZIP-POSTAL-CODE.
007400             15  ZIP-PREFIX               PIC X(5).
007500             15  ZIP-SUFFIX               PIC X(4).
007501             15  FILLER                   PIC X(6).
007600         10  COUNTRY-CODE                 PIC X(2).
007700             88 US-COUNTRY                VALUE 'US'.              ENH1372
009000     05  SEX-CODE                         PIC X.
009100         88  MALE                         VALUE 'M'.
009200         88  FEMALE                       VALUE 'F'.
009300         88  ENTITY                       VALUE 'E'.
009310         88  NOT-AVAILABLE                VALUE 'N'.               ENH1413
009400     05  BIRTH-DATE.
009500         10  BIRTH-YYYY                   PIC 9(4).
009600         10  BIRTH-MM                     PIC 99.
009700         10  BIRTH-DD                     PIC 99.
009710     05  BIRTH-DATE-R                     REDEFINES
009720         BIRTH-DATE                       PIC 9(8).
009800*    05  FILLER                           PIC X(30).               ENH905
009900     05  MPR-PAY-NAME-CODE                PIC X.                   ENH905
010000         88  MPR-PAY-INDIVIDUAL-NAME      VALUE 'I'.               ENH905
010100         88  MPR-PAY-CORPORATE-NAME       VALUE 'C'.               ENH905
010200         88  MPR-PAY-NON-INCORP-ENTITY-NAME                        ENH905
010300                                          VALUE 'N'.               ENH905
010400     05  FILLER                           PIC X(29).               ENH905
011000     05  CORPORATE-NAME                   PIC X(80).
011100     05  EMPLOYEE-IND                     PIC X.
011200         88  AGENT-IS-AN-EMPLOYEE         VALUE 'Y'.
011300         88  AGENT-IS-NOT-AN-EMPLOYEE     VALUE 'N'.
011400     05  AGENCY-NUMBER                    PIC X(6).
011500*    05  PRIMARY-ACCOUNT-BALANCE          PIC S9(9)V99 COMP-3.    ENH669
011520     05  PRIM-DEBIT-BAL-EFFECT-DATE.
011530         10  PRIM-DEBIT-BAL-EFFECT-YYYY   PIC 9(4).
011540         10  PRIM-DEBIT-BAL-EFFECT-MM     PIC 99.
011550         10  PRIM-DEBIT-BAL-EFFECT-DD     PIC 99.
011551     05  PRIM-DEBIT-BAL-EFFECT-DATE-R     REDEFINES
011552         PRIM-DEBIT-BAL-EFFECT-DATE       PIC 9(8).
011600     05  ADVANCE-COMMISSIONS-AREA.
011700         10  ADVANCE-BALANCE              PIC S9(9)V99 COMP-3.
011800         10  ADVANCE-INTEREST-RATE-CODE   PIC XX.
011900             88  NO-INTEREST-ON-ADVANCES  VALUE SPACES.
012000         10  ADVANCE-INTEREST-CALC-DATE.
012100             15  ADVANCE-INTEREST-CALC-YYYY   PIC 9999.
012200             15  ADVANCE-INTEREST-CALC-MM     PIC 99.
012300             15  ADVANCE-INTEREST-CALC-DD     PIC 99.
012310         10  ADVANCE-INTEREST-CALC-DATE-R     REDEFINES
012320             ADVANCE-INTEREST-CALC-DATE       PIC 9(8).
012400         10  PENDING-ADVANCE-BALANCE      PIC S9(9)V99 COMP-3.
012500         10  PENDING-ADVANCE-CREDITS      PIC S9(9)V99 COMP-3.
012600         10  MAXIMUM-ADVANCE-BALANCE      PIC S9(9)V99 COMP-3.
012700     05  PROTECTED-COMMISSION-LIMIT       PIC S9(9)V99 COMP-3.
012800     05  SECONDARY-ACCOUNT-AREA OCCURS 2 TIMES.
012900         10  ACCOUNT-BALANCE              PIC S9(9)V99 COMP-3.
012920         10  SEC-DEBIT-BAL-EFFECT-DATE.
012930             15  SEC-DEBIT-BAL-EFFECT-YYYY  PIC 9(4).
012940             15  SEC-DEBIT-BAL-EFFECT-MM    PIC 99.
012950             15  SEC-DEBIT-BAL-EFFECT-DD    PIC 99.
012951*        10  SEC-DEBIT-BAL-EFFECT-DATE-R    REDEFINES
012952*            SEC-DEBIT-BAL-EFFECT-DATE      PIC 9(8).
013000         10  PAYOFF-TYPE                  PIC X.
013100             88  USE-ALL-COMMISSIONS      VALUE 'A'.
013200             88  USE-FIRST-YR-COMMISSIONS VALUE 'B'.
013300             88  USE-RENEWAL-COMMISSIONS  VALUE 'C'.
013400             88  USE-PRIMARY-ACCOUNT      VALUE 'D'.
013500         10  PAYOFF-RULE                  PIC X.
013600             88  PAYOFF-RULE-1            VALUE '1'.
013700             88  PAYOFF-RULE-2            VALUE '2'.
013800             88  PAYOFF-RULE-3            VALUE '3'.
013900         10  PAYOFF-DEFINITION            PIC X.
014000             88  PERCENT-PAYOFF           VALUE 'P'.
014100             88  AMOUNT-PAYOFF            VALUE 'A'.
014200         10  PAYOFF-AMT-PCT               PIC S9(5)V99 COMP-3.
014300         10  FREQUENCY-CODE               PIC X(2).
014400             88  NO-PAYOFF-APPLIES        VALUE SPACES.
014500         10  NEXT-PAYOFF-DATE.
014600             15  NEXT-PAYOFF-YYYY         PIC 9(4).
014700             15  NEXT-PAYOFF-MM           PIC 99.
014800             15  NEXT-PAYOFF-DD           PIC 99.
014810*        10  NEXT-PAYOFF-DATE-R           REDEFINES
014820*            NEXT-PAYOFF-DATE             PIC 9(8).
014900         10  LAST-INTEREST-CALC-DATE.
015000             15  LAST-INTEREST-CALC-YYYY  PIC 9(4).
015100             15  LAST-INTEREST-CALC-MM    PIC 9(2).
015200             15  LAST-INTEREST-CALC-DD    PIC 9(2).
015210*        10  LAST-INTEREST-CALC-DATE-R    REDEFINES
015220*            LAST-INTEREST-CALC-DATE      PIC 9(8).
015300         10  INTEREST-RATE-CODE           PIC X(2).
015400             88  NO-INTEREST-ON-SECONDARY VALUE SPACES.
015500     05  DEFERRED-COMMISSION-AREA.
015600         10  ACCOUNT-BALANCE              PIC S9(9)V99 COMP-3.
015700         10  DEFERRAL-TYPE                PIC X.
015800             88  USE-ALL-COMMISSIONS      VALUE 'A'.
015900             88  USE-FIRST-YR-COMMISSIONS VALUE 'B'.
016000             88  USE-RENEWAL-COMMISSIONS  VALUE 'C'.
016100             88  USE-PRIMARY-ACCOUNT      VALUE 'D'.
016200         10  DEFERRAL-DEFINITION          PIC X.
016300             88  PERCENT-DEFERRAL         VALUE 'P'.
016400             88  AMOUNT-DEFERRAL          VALUE 'A'.
016500         10  DEFERRAL-AMT-PCT             PIC S9(5)V99 COMP-3.
016600         10  FREQUENCY-CODE               PIC X(2).
016700             88  NO-DEFERRAL-APPLIES      VALUE SPACES.
016800         10  LAST-INTEREST-CALC-DATE.
016900             15  LAST-INTEREST-CALC-YYYY  PIC 9(4).
017000             15  LAST-INTEREST-CALC-MM    PIC 9(2).
017100             15  LAST-INTEREST-CALC-DD    PIC 9(2).
017110         10  LAST-INTEREST-CALC-DATE-R    REDEFINES
017120             LAST-INTEREST-CALC-DATE      PIC 9(8).
017200         10  INTEREST-RATE-CODE           PIC X(2).
017300             88  NO-INTEREST-ON-DEFERRALS VALUE SPACES.
017400         10  NEXT-DEFERRAL-DATE.
017500             15  NEXT-DEFERRAL-YYYY       PIC 9(4).
017600             15  NEXT-DEFERRAL-MM         PIC 99.
017700             15  NEXT-DEFERRAL-DD         PIC 99.
017710         10  NEXT-DEFERRAL-DATE-R         REDEFINES
017720             NEXT-DEFERRAL-DATE           PIC 9(8).
017800     05  SALARY-ALLOWANCE-AREA.
017900         10  ADMINISTRATION-CODE          PIC X(2).
018000             88  SUPPLEMENT-TO-COMMISSION VALUE '01'.
018100             88  MINIMUM-GUARENTEE-AMT    VALUE '02'.
018200         10  FREQUENCY-CODE               PIC X(2).
018300             88  NO-SALARY-APPLIES        VALUE SPACES.
018400         10  BEGIN-DATE.
018500             15  BEGIN-YYYY               PIC 9(4).
018600             15  BEGIN-MM                 PIC 9(2).
018700             15  BEGIN-DD                 PIC 9(2).
018710         10  BEGIN-DATE-R                 REDEFINES
018720             BEGIN-DATE                   PIC 9(8).
018800         10  END-DATE.
018900             15  END-YYYY                 PIC 9(4).
019000             15  END-MM                   PIC 9(2).
019100             15  END-DD                   PIC 9(2).
019110         10  END-DATE-R                   REDEFINES
019120             END-DATE                     PIC 9(8).
019200         10  SALARY-ALLOWANCE-AMOUNT      PIC S9(9)V99 COMP-3.
019300         10  NEXT-SALARY-DATE.
019400             15  NEXT-SALARY-YYYY         PIC 9(4).
019500             15  NEXT-SALARY-MM           PIC 99.
019600             15  NEXT-SALARY-DD           PIC 99.
019610         10  NEXT-SALARY-DATE-R           REDEFINES
019620             NEXT-SALARY-DATE             PIC 9(8).
019700     05  MISCELLANEOUS-DEDUCTIONS OCCURS 10 TIMES.
019800         10  DEDUCTION-TYPE               PIC X(2).
019900         10  DEDUCTION-DESCRIPTION        PIC X(20).
020000         10  FREQUENCY-CODE               PIC X(2).
020100             88  NO-DEDUCTION-APPLIES     VALUE SPACES.
020110         10  DEDUCTION-METHOD             PIC X.                  ENH1361
020120             88  DOLLAR-BASIS                 VALUE 'A'.          ENH1361
020130             88  PERCENT-BASIS                VALUE 'P'.          ENH1361
020200         10  DEDUCTION-AMOUNT             PIC S9(9)V99 COMP-3.
020210         10  DEDUCTION-PERCENTAGE REDEFINES                       ENH1361
020220             DEDUCTION-AMOUNT             PIC S9(9)V99 COMP-3.    ENH1361
020300         10  BEGIN-DEDUCTION-DATE.
020400             15  BEGIN-DEDUCTION-YYYY     PIC 9(4).
020500             15  BEGIN-DEDUCTION-MM       PIC 99.
020600             15  BEGIN-DEDUCTION-DD       PIC 99.
020610         10  BEGIN-DEDUCTION-DATE-R       REDEFINES
020620             BEGIN-DEDUCTION-DATE         PIC 9(8).
020700         10  END-DEDUCTION-DATE.
020800             15  END-DEDUCTION-YYYY       PIC 9(4).
020900             15  END-DEDUCTION-MM         PIC 99.
021000             15  END-DEDUCTION-DD         PIC 99.
021010         10  END-DEDUCTION-DATE-R         REDEFINES
021020             END-DEDUCTION-DATE           PIC 9(8).
021100         10  NEXT-DEDUCTION-DATE.
021200             15  NEXT-DEDUCTION-YYYY      PIC 9(4).
021300             15  NEXT-DEDUCTION-MM        PIC 99.
021400             15  NEXT-DEDUCTION-DD        PIC 99.
021410         10  NEXT-DEDUCTION-DATE-R        REDEFINES
021420             NEXT-DEDUCTION-DATE          PIC 9(8).
021500     05  LAST-ACTIVITY-DATE.
021600         10  LAST-ACTIVITY-YYYY           PIC 9(4).
021700         10  LAST-ACTIVITY-MM             PIC 99.
021800         10  LAST-ACTIVITY-DD             PIC 99.
021810     05  LAST-ACTIVITY-DATE-R             REDEFINES
021820         LAST-ACTIVITY-DATE               PIC 9(8).
021900*    05  LAST-PAYMENT-DATE.                                       ENH669
022000*        10  LAST-PAYMENT-YYYY            PIC 9(4).               ENH669
022100*        10  LAST-PAYMENT-MM              PIC 99.                 ENH669
022200*        10  LAST-PAYMENT-DD              PIC 99.                 ENH669
022210*    05  LAST-PAYMENT-DATE-R              REDEFINES               ENH669
022220*        LAST-PAYMENT-DATE                PIC 9(8).               ENH669
022300*    05  PAY-INFORMATION.                                         ENH669
022310     05  PAY-INFORMATION OCCURS 5 TIMES.                          ENH669
022400         10  FREQUENCY-CODE               PIC X(2).
022500         10  NEXT-PAY-DATE.
022600             15  NEXT-PAY-YYYY            PIC 9(4).
022700             15  NEXT-PAY-MM              PIC 99.
022800             15  NEXT-PAY-DD              PIC 99.
022810         10  NEXT-PAY-DATE-R              REDEFINES
022820             NEXT-PAY-DATE                PIC 9(8).
022900*        10  PAY-NAME-CODE                PIC X.                  ENH669
023000*            88  PAY-INDIVIDUAL-NAME      VALUE 'I'.              ENH669
023100*            88  PAY-CORPORATE-NAME       VALUE 'C'.              ENH669
023200*        10  PAY-ADDR-CODE                PIC X.                  ENH669
023300*            88  PRIMARY-AGENT-ADDR       VALUE '1'.              ENH669
023400*            88  ALTERNATE-AGENT-ADDR     VALUE '2'.              ENH669
023500*            88  PRIMARY-AGENCY-ADDR      VALUE '3'.              ENH669
023600*            88  ALTERNATE-AGENCY-ADDR    VALUE '4'.              ENH669
023700         10  PAYMENT-METHOD               PIC X.
023800             88  CASH-PAYMENT             VALUE 'C'.
023900             88  ELECTRONIC-FUNDS-PAYMENT VALUE 'E'.
023910             88  NSCC-PAYMENT             VALUE 'N'.              ENH669
023911             88  DTCC-PAYMENT             VALUE 'D'.              ENH1319
023920         10  PRODUCT-TYPE                 PIC X(10).              ENH669
023930         10  STATEMENT-METHOD             PIC X.                  ENH669
023940             88  PAPER-STATEMENT          VALUE 'P'.              ENH669
023950             88  ELECTRONIC-STATEMENT     VALUE 'E'.              ENH669
023960             88  NSCC-STATEMENT           VALUE 'N'.              ENH669
023970         10  LAST-PAYMENT-DATE.                                   ENH669
023980             15  LAST-PAYMENT-YYYY            PIC 9(4).           ENH669
023990             15  LAST-PAYMENT-MM              PIC 99.             ENH669
023991             15  LAST-PAYMENT-DD              PIC 99.             ENH669
023992         10  LAST-PAYMENT-DATE-R              REDEFINES           ENH669
023993             LAST-PAYMENT-DATE                PIC 9(8).           ENH669
023994         10  PRIMARY-ACCOUNT-BALANCE     PIC S9(9)V99 COMP-3.     ENH669
023995         10  DTCC-ACCOUNT-BALANCE PIC S9(9)V9(2) USAGE COMP-3.    ENH1331
024000*        10  TRANSIT-ROUTING-NUMBER       PIC 9(9).               ENH669
024100*        10  ACCOUNT-NUMBER               PIC X(16).              ENH669
024110*    05  TRANSIT-ROUTING-NUMBER               PIC 9(9).           ENH669
024111     05  TRANSIT-ROUTING-NUMBER               PIC X(9).            P53
024120*    05  ACCOUNT-NUMBER                       PIC X(16).          ENH669
024121     05  ACCOUNT-NUMBER                       PIC X(68).          ENH1102
024130     05  PAY-NAME-CODE                PIC X.                      ENH669
024140         88  PAY-INDIVIDUAL-NAME      VALUE 'I'.                  ENH669
024150         88  PAY-CORPORATE-NAME       VALUE 'C'.                  ENH669
024151         88  PAY-NON-INCORPORATED-ENTITY  VALUE 'N'.              ENH1293
024160     05  PAY-ADDR-CODE                PIC X.                      ENH669
024170         88  PRIMARY-AGENT-ADDR       VALUE '1'.                  ENH669
024180         88  ALTERNATE-AGENT-ADDR     VALUE '2'.                  ENH669
024190         88  PRIMARY-AGENCY-ADDR      VALUE '3'.                  ENH669
024191         88  ALTERNATE-AGENCY-ADDR    VALUE '4'.                  ENH669
024200     05  ACHIEVEMENT-AREA OCCURS 15 TIMES.
024300         10  ACHIEVEMENT-CODE             PIC XX.
024400         10  ACHIEVEMENT-YEARS            PIC 99.
024500         10  ACHIEVEMENT-DATE.
024600             15  ACHIEVEMENT-YYYY         PIC 9(4).
024700             15  ACHIEVEMENT-MM           PIC 99.
024710         10  ACHIEVEMENT-DATE-R           REDEFINES
024720             ACHIEVEMENT-DATE             PIC 9(6).
024730         10  ACHIEVEMENT-DATE-RF          REDEFINES
024740             ACHIEVEMENT-DATE.
024750             15  ACHIEVEMENT-YYYY-R       PIC X(4).
024760             15  ACHIEVEMENT-MM-R         PIC X(2).
024800     05  USER-AREA-1                      PIC X(60).
024900     05  USER-AREA-2                      PIC X(60).
025000     05  CORP-TAX-ID.
025100         10  CORP-TAX-NUMBER              PIC X(15).
025200         10  CORP-TAX-SUFFIX              PIC X.
025300     05  PEND-PRIM-ACCT-ADJUSTMENTS       PIC S9(9)V99 COMP-3.
025400     05  NET-COMMISSION-IND               PIC X.
025500         88  ELIGIBLE-TO-RETAIN           VALUE 'Y'.
025600     05  NET-COMM-ELIGIBILITY-DATE.
025700         10  NET-COMM-ELIG-YYYY           PIC 9(04).
025800         10  NET-COMM-ELIG-MM             PIC 9(02).
025900         10  NET-COMM-ELIG-DD             PIC 9(02).
025910     05  NET-COMM-ELIGIBILITY-DATE-R      REDEFINES
025920         NET-COMM-ELIGIBILITY-DATE        PIC 9(08).
026000     05  RETAINED-COMM-BALANCE            PIC S9(9)V99 COMP-3.
027700     05  MIN-CHECK-OVERRIDE               PIC S9(9)V99 COMP-3.
027800     05  MIN-CHECK-OVERRIDE-IND           PIC X.
028000     05  NEXT-FILE-CODE                   PIC S9(9) COMP-3.
028010     05  REGION-CODE                      PIC XX.
028020     05  SSN-VERIFY-IND                   PIC X(01).
028021         88  SSN-VERIFY-YES               VALUE 'Y'.
028022         88  SSN-VERIFY-NO                VALUE 'N'.
028023     05  TERM-ALERT                       PIC X.
028025     05  AGENT-APR-COUNT                  PIC S9(5) COMP-3.
028026     05  MASTER-E-COMMERCE-DATA.
028027         10  AGENT-TYPE                   PIC X.
028028            88 ALL-AGENTS            VALUE '0'.                   ENH1293
028029            88 DTCC-PROCESSING       VALUE '2'.                   ENH1293
028030            88 MANAGER               VALUE 'A'.                   ENH1293
028031            88 BROKERAGE             VALUE 'B'.                   ENH1293
028032            88 CORE                  VALUE 'C'.                   ENH1293
028033            88 DEVELOPMENT           VALUE 'D'.                   ENH1293
028034            88 REGD-INVT-ADVISER     VALUE 'G'.                   ENH1293
028035            88 INVT-ADVISER-REPT     VALUE '1'.                   ENH1293
028036            88 LIFE-SPECIALIST       VALUE 'L'.                   ENH1293
028037            88 ASSISTANT-MANAGER     VALUE 'M'.                   ENH1293
028038            88 NON-COMP-AGENT        VALUE 'N'.                   ENH1293
028039            88 DIRECTOR-OF-AGENCIES  VALUE 'O'.                   ENH1293
028040            88 ESTATE-PLANNER        VALUE 'P'.                   ENH1293
028041            88 CROP-SPECIALIST       VALUE 'R'.                   ENH1293
028042            88 ASSOCIATE-MANAGER     VALUE 'S'.                   ENH1293
028043            88 TELEMARKETING         VALUE 'T'.                   ENH1293
028044            88 AGENCY-VICE-PRESIDENT VALUE 'V'.                   ENH1293
028045            88 CAREER-AGENT          VALUE 'X'.                   ENH1293
028046            88 PPLUS-MANAGER         VALUE 'Z'.                   ENH1293
028047         10  OVER-CTR-NUMBER              PIC X(10).
028048     05  AGENT-E-COMMERCE-DATA.
028049         10  BROKER-DEALER-DATA OCCURS 10 TIMES.
028050             15 CLEARINGHOUSE-NAME        PIC X(30).
028051             15 TRADE-PARTNER-ID-NUM      PIC X(20).
028052             15 START-DATE.
028053                20 START-YYYY             PIC 9(4).
028054                20 START-MM               PIC 99.
028055                20 START-DD               PIC 99.
028056             15 START-DATE-9 REDEFINES
028057                START-DATE                PIC 9(8).
028058             15 E-END-DATE.
028059                20 E-END-YYYY             PIC 9(4).
028060                20 E-END-MM               PIC 99.
028061                20 E-END-DD               PIC 99.
028062             15 END-DATE-9 REDEFINES
028063                E-END-DATE                PIC 9(8).
028064         10  CLIENT-CENTRIC-DATA OCCURS 50 TIMES.
028065             15 COMMUNICATION-TYPE        PIC XX.
028066                88 INT-TELE-ACCESS-CODE     VALUE 'AA'.           ENH1293
028067                88 ASSOCIATE-DELEGATE       VALUE 'AD'.           ENH1293
028068                88 ANSWERING-SERVICE        VALUE 'AS'.           ENH1293
028069                88 BTX-NUMBER               VALUE 'BT'.           ENH1293
028070                88 CELL-PHONE               VALUE 'CP'.           ENH1293
028071                88 DEFENCE-DATA-NETWORK     VALUE 'DN'.           ENH1293
028072                88 E-MAIL                   VALUE 'EM'.           ENH1293
028073                88 TELEPHONE-EXTENSION      VALUE 'EX'.           ENH1293
028074                88 FEDERAL-COMM-SYSTEM      VALUE 'FT'.           ENH1293
028075                88 FAX-USER-IDENTIFIER      VALUE 'FU'.           ENH1293
028076                88 HOME-PHONE               VALUE 'HP'.           ENH1293
028077                88 INT-TELEPHONE            VALUE 'IT'.           ENH1293
028078                88 MAIN-DELEGATE            VALUE 'MD'.           ENH1293
028079                88 APPOINTMENT-PHONE        VALUE 'PA'.           ENH1293
028080                88 PERSONAL-CELL            VALUE 'PC'.           ENH1293
028081                88 PERSONAL-PHONE           VALUE 'PP'.           ENH1293
028082                88 WORK-PHONE-NUMBER        VALUE 'WP'.           ENH1293
028083             15 COMMUNICATION-NUM         PIC X(50).
028400     05  PREF-PROD-EFF-DATE.
028500         10  PREF-PROD-EFF-YYYY           PIC 9(4).
028600         10  PREF-PROD-EFF-MM             PIC 99.
028700         10  PREF-PROD-EFF-DD             PIC 99.
028800     05  PREF-PROD-EFF-DATE-9 REDEFINES
028900                 PREF-PROD-EFF-DATE       PIC 9(8).
029000     05 PREF-PROD-IND                     PIC X.
029100*    05  FILLER                           PIC X(106).             ENH1.5
029200     05  TIME-STAMP                       PIC X(26).              ENH1.5
029300     05  CRD-NUMBER                       PIC X(9).               ENH669
029400     05  NASD-LAST-VER-DATE.                                      ENH669
029500         10  NASD-LAST-VER-YYYY           PIC 9(4).               ENH669
029600         10  NASD-LAST-VER-MM             PIC 99.                 ENH669
029700         10  NASD-LAST-VER-DD             PIC 99.                 ENH669
029800     05  NASD-LAST-VER-DATE-R             REDEFINES               ENH669
029900         NASD-LAST-VER-DATE               PIC 9(8).               ENH669
030000     05  FIELD-LOCATION                   PIC X(5).               ENH669
030100     05  TEMPLATE-IND                     PIC X.                  ENH669
030200         88  TEMPLATE                     VALUE 'Y'.              ENH669
030300*    05  FILLER                           PIC X(80).              ENH669
           05  MAX-POL-ADV-AMT                  PIC S9(9)V9(2) COMP-3.  ENH1446
030400     05  DISTRIBUTION-TBL-TERM-IND        PIC X(01).              ENH737
030500         88  RESET-DIST-TBLS-TO-AUTH      VALUE 'Y'.              ENH737
030600     05  SERVICE-DATE.                                            ESM061
030700         10  SERVICE-DATE-YYYY            PIC 9(04).              ESM061
030800         10  SERVICE-DATE-MM              PIC 9(02).              ESM061
030900         10  SERVICE-DATE-DD              PIC 9(02).              ESM061
031000     05  SERVICE-DATE-R                   REDEFINES               ESM061
031100         SERVICE-DATE                     PIC 9(08).              ESM061
031200     05  EO-POLICY-NUMBER                 PIC X(15).              ESM063
031300     05  EO-EFFECTIVE-DATE.                                       ESM063
031400         10  EO-EFFECTIVE-DATE-YYYY       PIC 9(04).              ESM063
031500         10  EO-EFFECTIVE-DATE-MM         PIC 9(02).              ESM063
031600         10  EO-EFFECTIVE-DATE-DD         PIC 9(02).              ESM063
031700     05  EO-EFFECTIVE-DATE-R              REDEFINES               ESM063
031800         EO-EFFECTIVE-DATE                PIC 9(08).              ESM063
031900     05  EO-END-DATE.                                             ESM063
032000         10  EO-END-DATE-YYYY             PIC 9(04).              ESM063
032100         10  EO-END-DATE-MM               PIC 9(02).              ESM063
032200         10  EO-END-DATE-DD               PIC 9(02).              ESM063
032300     05  EO-END-DATE-R                    REDEFINES               ESM063
032400         EO-END-DATE                      PIC 9(08).              ESM063
032500     05  NATIONAL-PROD-NO                 PIC X(10).               ENH847
032600     05  EFT-IND                          PIC X(1).                P77
032700         88  CHECKING-ACCOUNT             VALUE 'C'.               P77
032800         88  SAVINGS-ACCOUNT              VALUE 'S'.               P77
032900         88  EFT-IND-NA                   VALUE SPACE.             P77
033000     05  MPR-NICK-NAME                    PIC X(30).               ENH1259
033100     05  MPR-SPOUSE-NAME                  PIC X(30).               ENH1259
033200     05  MPR-POD-ELIGIBILITY              PIC X(1).                ENH1243
033300     05  POD-EXCLUSION                    PIC X(1).                ENH1243
033400     05  PRIOR-POD-AMOUNT                 PIC S9(9)V9(2) COMP-3.   ENH1243
033500     05  POD-OCCURRENCES                  PIC S9(2)V     COMP-3.   ENH1243
033600     05  EFT-PRENOTE-REQ-DATA.                                     ENH1275
033700         10  ALLOCATION-AREA OCCURS 10 TIMES.                      ENH1275
033800             15 EFT-PRIORITY-NUMBER       PIC 9(02).               ENH1275
033900             15 ALLOCATION-TYPE           PIC X(01).               ENH1275
034000             15 ALLOCATION-AMOUNT         PIC S9(9)V9(2) COMP-3.   ENH1275
034100             15 EFT-ACCOUNT-TYPE          PIC X(01).               ENH1275
034200             15 TRANS-ROUTE-NUM           PIC X(09).               ENH1275
034300             15 ACCOUNT-NUM               PIC X(68).               ENH1275
034400             15 EFT-STATUS                PIC X(01).               ENH1275
034500     05  DEBT-MGMT-GROUP-NUM              PIC S9(9).               ENH1148
034600     05  DEBT-MGMT-GROUP-IND              PIC X(1).                ENH1148
034700        88 EXCLUDE-DEBT-MGMT              VALUE 'Y'.               ENH1148
034800        88 NOT-EXCLUDE-DEBT-MGMT          VALUE 'N'.               ENH1148
034900     05  LANG-PREF                        PIC X(1).                ENH1414
           05  MIN-EFT-OVERRIDE                 PIC S9(9)V99 COMP-3.     ENH1454
           05  MIN-EFT-OVERRIDE-IND             PIC X.                   ENH1454
           05  DO-NOT-MAIL                      PIC X.                   ENH1447
           05  AGENT-IDENTIFY-NUM               PIC X(15).               ENH1462
           05  ENTITY-ID                        PIC X(15).               ENH1462
           05  SALES-FORCE-ID                   PIC X(18).               ENH1539
           05  STATEMENT-IND                    PIC X.                   ENH1445
               88  STATEMENT-IND-AUTOMATIC      VALUE 'A'.               ENH1445
               88  STATEMENT-IND-MANUAL         VALUE 'M'.               ENH1445
               88  STATEMENT-IND-SUPPRESSED     VALUE 'S'.               ENH1445
               88  DO-NOT-PRODUCE-STATEMENT     VALUES 'M' 'S'.          ENH1445
           05  ORIGINAL-COMP-CODE               PIC X(3).                ENH1537