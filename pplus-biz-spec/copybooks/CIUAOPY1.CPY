000100*& DOS 01
000200*01  AGENT-PAYMENT-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH669 CT04962 02/03 INHERITANCE/DEFAULTING OF                 *
000900*                      DISTRIBUTOR ATTRIBUTES                    *
001000* ENH737 CT07962 07/04 DISTRIBUTION TABLES ADDITIONAL ACCOUNTS   *000100*& DOS 01
000200*01  AGENT-PAYMENT-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH669 CT04962 02/03 INHERITANCE/DEFAULTING OF                 *
000900*                      DISTRIBUTOR ATTRIBUTES                    *
001000* ENH737 CT07962 07/04 DISTRIBUTION TABLES ADDITIONAL ACCOUNTS   *
001100*                      AND POST ACCOUNTS                         *
001200* ESM061 Z000955 11/04 VESTING AND REVERSION OPTIONS AND         *
001300*                      RULES ENHANCEMENT.                        *
001400* ESM062 Z000955 11/04 COMMISSION VARIABLES ENHANCEMENT          *
001500* ESM064  Z001575 01/05 COMMISSION EXTRACT                       *
001600* ENH688 KSRINIV 02/05 ASSIGNEE PROCESSING                       *
001610* ESM069 Z001726 11/05 PREMIUM REFUND                            * ESM069
001620* ESM070 Z001726 11/05 COVERAGES VERSUS PHASES                   * ESM070
001630*SPR1184 CT07962 01/11 FIX SO PRODUCT CODE OF BUSINESS IS USED TO* SPR1184
001640*                      POPULATE ACCOUNTING EXTRACT DURING PAY    * SPR1184
001650*                      PROCESSING - AS OPPOSED TO ALWAYS FILLING * SPR1184
001660*                      C1.                                       * SPR1184
001670* ESM086 Z002047 7/07  CAJX CAPABILITIES ENHANCEMENT TO UPDATE   * ESM086
001680*                      CHECK AMOUNT AND STATEMENT EXTRACT        * ESM086
      * ENH905   2135  2008  ENHANCED LICENSE AND APPOINTMENT          * ENH905
      * ENH1035  2135  2010  HANDLING NEW ACCOUNTS TO ENHANCE          * ENH1035
      *                      DISTRIBUTION PROCESSING                   * ENH1035
      * ENH1032  7962  2010  LINK TO BONUS CALCS DETAIL                * ENH1032
      * ENH780   7962  2010  INCREASE HIERARCHY LEVELS                 * ENH780
      *PPLUS-1203                                                      * P1203
      *          7962  2012  USE LAST PART OF PAY DESCRIPTION TO       * P1203
      *                      INDICATE IF PAY RECORD WAS GENERATED      * P1203
      * ENH1146  7962  2014  FLEXIBLE COMPENSATION                     * ENH1146
      * ENH1243  2135 04/04  PAY ON DEMAND                             * ENH1243
      * ENH1267  2595 2016   USABILLTY ENHANCEMENT USER                * ENH1267
      * ENH1148  2595 2018   DEBT MANAGEMENT                           * ENH1148
      * ENH1280  2621 2018   STATE TAX WITHHOLDING                     * ENH1280
      * PP8245   2622 2020   POD APPLY ADDED                           * PP8245
      * ENH1523  XXXX 07/25   EXPAND ACCOUNT NUMBER TO 20 BYTES        * ENH1523
001700*================================================================*
001800     05  PAY-RECORD-KEY.
001900         10  COMPANY-CODE                 PIC X(3).
002000         10  PAID-AGENT-ID                PIC X(10).
002100         10  PROCESS-DATE.
002200             15  PROCESS-YYYY             PIC 9(4).
002300             15  PROCESS-MM               PIC 99.
002400             15  PROCESS-DD               PIC 99.
002500         10  PROCESS-DATE-R               REDEFINES
002600             PROCESS-DATE                 PIC 9(8).
002700         10  EFFECTIVE-DATE.
002800             15  EFFECTIVE-YYYY           PIC 9(4).
002900             15  EFFECTIVE-MM             PIC 99.
003000             15  EFFECTIVE-DD             PIC 99.
003100         10  EFFECTIVE-DATE-R             REDEFINES
003200             EFFECTIVE-DATE               PIC 9(8).
003300         10  POLICY-NUMBER                PIC X(15).
003400         10  COVERAGE-SEQUENCE-NO         PIC XX.
003500         10  PAID-AGENT-LEVEL             PIC 99.
003600             88  WRITING-AGENT            VALUE 01.
003700         10  TRANS-ID                     PIC X(4).
003800             88  ASSET-BASED-COMMISSION       VALUE 'AB'.
003900             88  AS-EARNED-COMMISSION         VALUE 'AE' 'DU'.
004000             88  AGENT-ACCOUNT-ADJUSTMENT     VALUE 'AJ'.
004100             88  ADVANCE-OFFSET               VALUE 'AO'.
004200             88  ADVANCE-RECOUPMENT           VALUE 'AR'.
004300             88  AGENT-ACCOUNT-TRANSFER       VALUE 'AT'.
004400             88  AGENT-ACCOUNT-TRX            VALUE 'AT' 'AJ'.
004500             88  AGENT-PRECALC-TRAIL          VALUE 'AU'.
004600             88  AGENT-PRECALC-REG            VALUE 'AX'.
004700             88  COST-OF-INSURANCE            VALUE 'CI'.
004800             88  ACCELERATED-DEATH-TRX        VALUE 'DA'.
004900             88  DEATH-CLAIM-CHARGEBACK       VALUE 'DE'.
005000             88  DUMP-IN-PAYMENT              VALUE 'DU'.
005100             88  EXPENSE-ALLOWANCE            VALUE 'EX'.
005200             88  FIRST-PREMIUM-ADVANCE        VALUE 'FA'.
005300             88  FACE-CHANGE-ADJUSTMENT       VALUE 'FC'.
005400             88  ISSUE-ADVANCE                VALUE 'IA'.
005500             88  LAPSE-CHARGEBACK             VALUE 'LP'.
005600             88  ONLINE-ADVANCE               VALUE 'OA'.
005700             88  ONLINE-RECOUPMENT            VALUE 'OR'.
005800             88  DEDUCTION-RECORD             VALUE 'PD'.
005900             88  DEFERRAL-RECORD              VALUE 'PE'.
006000             88  ADVANCE-INTEREST-RECORD      VALUE 'PI'.
006100             88  SEC-ACCOUNT-INTEREST-RECORD  VALUE 'PJ'.
006200             88  DEF-ACCOUNT-INTEREST-RECORD  VALUE 'PK'.
006300             88  PAYOFF-RECORD                VALUE 'PP'.
006400             88  SALARY-RECORD                VALUE 'PS'.
006500             88  RETAINED-COMMISSION          VALUE 'RC'.
006600             88  RETAINED-COMMISSION-OFFSET   VALUE 'RO'.
006700             88  SUBMIT-ADVANCE               VALUE 'SA'.
006800             88  SERVICE-FEE                  VALUE 'SF'.
006900             88  SURRENDER-CHARGEBACK         VALUE 'SV'.
007000             88  AGENT-CHECK-RECORD           VALUE '98' '99'.
007100             88  REDUCE-PRIMARY-ACCOUNT       VALUES
007200                 'AR' 'PD' 'PE' 'PP' 'PI' 'PJ' 'RO'.
007300             88  CHARGEBACK-TYPE-RECORD       VALUES
007400                 'DE' 'LP' 'SV' 'DA'.
007500             88  ADVANCE-ACTIVITY             VALUES
007600                 'IA' 'SA' 'AR' 'AO' 'OA' 'OR' 'FA'.
007700             88  RETAINED-COMMISSION-TYPE-TRX VALUES
007800                 'RC' 'RO'.
007900             88  PAY-ASSIGNEE-ACCT            VALUE 'PA'.         ENH688
                   88  DEBIT-MANAGEMENT             VALUE 'PZ'.         ENH1148
                   88  STATE-TAX-DEDUCTION          VALUE 'PX'.         ENH1280
008000         10  DISTRIBUTION-AGENT-ID        PIC X(10).              ENH737
008100         10  DISTRIBUTION-ACCOUNT-ID      PIC X(6).               ENH737
008200         10  DATE-PROCESSED               PIC S9(7) COMP-3.
008300         10  TIME-PROCESSED               PIC S9(7) COMP-3.
008400         10  FILLER                       PIC X(8).
008500     05  PAY-INFO.
008600         10  WRITING-AGENT-ROLE-CODE      PIC X(02).
008700         10  WRITING-AGENT-NUMBER.
008800             15  WRITING-AGENT-ID         PIC X(10).
008900             15  WRITING-AGENT-PROFILE    PIC X(03).
009000         10  AGENT-NUMBER-EARNED          PIC X(13).
009100*        10  PAY-DESCRIPTION              PIC X(100).              P1203
               10  PAY-DESCRIPTION.                                      P1203
                   15  FILLER                   PIC X(99).               P1203
                   15  ENVIRONMENT-IND          PIC X.                   P1203
                       88  REALTIME-GENERATED   VALUE 'R'.               P1203
009200         10  ORIGINAL-TRX-CODE            PIC X(4).
009300             88  DUMP-IN-PAYMENT-TRX      VALUE 'MA' 'ME'.
009400         10  ORIGINATOR-CODE              PIC X(8).
009500         10  ISSUE-DATE.
009600             15  ISSUE-YY                 PIC 9(4).
009700             15  ISSUE-MM                 PIC 99.
009800             15  ISSUE-DD                 PIC 99.
009900         10  ISSUE-DATE-R                 REDEFINES
010000             ISSUE-DATE                   PIC 9(8).
010100         10  STATUTORY-COMPANY-CODE       PIC X(3).
010200         10  DISTRIBUTOR-NUMBER           PIC X(6).
010300         10  AGENCY-NUMBER                PIC X(6).
010400         10  ADVANCE-PLAN-CODE            PIC X(6).
010500         10  RETAINED-AMOUNT-OFFSET       PIC S9(9)V99 COMP-3.
010600         10  COMMISSION-CALC-RULE         PIC X.
010700         10  FILE-CODE                    PIC S9(5) COMP-3.
010800         10  REVERSAL-CODE                PIC X.
010900             88  REVERSAL-RECORD          VALUE 'R'.
011000         10  AGENT-FILE-CODE              PIC S9(9) COMP-3.
011100         10  PRODUCER-GROUP-CODE          PIC XX.
011200         10  COMMISSION-PERCENT-SPLIT     PIC S9(3)V99 COMP-3.
011300         10  COMMISSION-PERCENT-SPLIT-ALFA REDEFINES
011400             COMMISSION-PERCENT-SPLIT     PIC X(3).
011500         10  FUND-NUMBER                  PIC X(03).
011600         10  PRODUCTION-PERCENT-SPLIT     PIC S9(3)V99 COMP-3.
011700         10  PRODUCTION-PERCENT-SPLIT-ALFA REDEFINES
011800             PRODUCTION-PERCENT-SPLIT     PIC X(3).
011900         10  FILLER                       PIC X(12).
012000         10  MISC-RPT-DATA1               PIC X(10).
012100         10  MISC-RPT-DATA2               PIC X(10).
012200         10  COVERAGE-PLAN-CODE           PIC X(6).
012300         10  A-PLAN-CODE                  REDEFINES
012400             COVERAGE-PLAN-CODE.
012500             15  A-PRODUCT-CODE           PIC X(02).
012600             15  A-SERIES-CODE            PIC X(02).
012700             15  A-CLASS-CODE             PIC X(02).
012800         10  POLICY-EFFECTIVE-DATE.
012900             15  POLICY-EFFECTIVE-YYYY    PIC 9(4).
013000             15  POLICY-EFFECTIVE-MM      PIC 99.
013100             15  POLICY-EFFECTIVE-DD      PIC 99.
013200         10  POLICY-EFFECTIVE-DATE-R      REDEFINES
013300             POLICY-EFFECTIVE-DATE        PIC 9(8).
013400         10  PREMIUM-DUE-DATE.
013500             15  PREMIUM-DUE-YY           PIC 9(4).
013600             15  PREMIUM-DUE-MM           PIC 99.
013700             15  PREMIUM-DUE-DD           PIC 99.
013800         10  PREMIUM-DUE-DATE-R           REDEFINES
013900             PREMIUM-DUE-DATE             PIC 9(8).
014000         10  PCT-PAID                     PIC S9(3)V99 COMP-3.
014100         10  NUM-MONTHS-PAID REDEFINES PCT-PAID
014200                                          PIC 999.
014300         10  PP-NMP-A REDEFINES PCT-PAID  PIC X(03).
014400         10  PCT-MON-USE-CODE             PIC X.
014500         10  PREMIUM-AMOUNT               PIC S9(9)V99 COMP-3.
014600         10  BASIS-AMOUNT                 PIC S9(9)V99 COMP-3.
014700         10  FILLER                       PIC X(6).
014800         10  PAYMENT-SOURCE               PIC XX.
014900             88  NON-COMMISSION-EARNINGS      VALUE '01'.
015000             88  SALARY-EARNINGS              VALUE '02'.
015100             88  EXPENSE-REIMBURSEMENTS       VALUE '03'.
015200             88  ADVANCE-INTEREST-CHARGES     VALUE '05'.
015300             88  SECONDARY-1-INTEREST-CHARGES VALUE '06'.
015400             88  SECONDARY-2-INTEREST-CHARGES VALUE '07'.
015500             88  UNRECOGNIZED-INTEREST        VALUE '08'.
015600             88  MISC-NON-TAXABLE-EARNINGS    VALUE '09'.
015700             88  TOTAL-MISC-DEDUCTIONS        VALUE '10'.
015800             88  LEVEL-1-FIRST-YEAR           VALUE '11'.
015900             88  OVERWRITE-FIRST-YEAR         VALUE '12'.
016000             88  LEVEL-1-RENEWALS             VALUE '13'.
016100             88  OVERWRITE-RENEWALS           VALUE '14'.
016200             88  LEVEL-1-ASSET-BASED          VALUE '15'.
016300             88  OVERWRITE-ASSET-BASED        VALUE '16'.
016400             88  LEVEL-1-COST-OF-INSURANCE    VALUE '17'.
016500             88  OVERWRITE-COST-OF-INSURANCE  VALUE '18'.
016600             88  LEVEL-1-SERVICE-FEE          VALUE '19'.
016700             88  OVERWRITE-SERVICE-FEE        VALUE '20'.
016800             88  LEVEL-1-EXPENSE-ALLOWANCE    VALUE '21'.
016900             88  OVERWRITE-EXPENSE-ALLOWANCE  VALUE '22'.
017000             88  BUSINESS-LEVEL-SOURCE VALUES '11' THRU '22'.
017100             88  CSC-RESERVED-VALUES   VALUES '23' THRU '44'.
017200         10  BUSINESS-CODE                PIC X(02).
017300         10  COMMISSION-RATE              PIC S9(6)V9(5) COMP-3.
017400         10  COMMISSION-RATE-100 REDEFINES
017500             COMMISSION-RATE              PIC S9(8)V9(3) COMP-3.
017600         10  COMMISSION-AMT REDEFINES
017700             COMMISSION-RATE              PIC S9(9)V99   COMP-3.
017800         10  COMMISSION-RATE-ALFA REDEFINES
017900             COMMISSION-RATE              PIC X(6).
018000         10  MEMO-CODE                    PIC X(2).
018100         10  SOURCE-CODE                  PIC X(2).
018200         10  REPORT-TO-STATEMENT-IND      PIC X(1).
018300             88  VALID-REPORT-TO-STATEMENT-IND VALUE 'Y'
018400                                                     'N'.
018500             88  REPORT-TO-STATEMENT           VALUE 'Y'.
018600             88  BYPASS-REPORT-TO-STATEMENT    VALUE 'N'.
018700         10  ADJ-EARNINGS-IND             PIC X(1).
018800             88  VALID-ADJ-EARNINGS-IND  VALUE 'Y'
018900                                               'N'.
019000             88  ADJ-EARNINGS            VALUE 'Y'.
019100             88  BYPASS-ADJ-EARNINGS     VALUE 'N'.
019200         10  ENTRY-DEF-CODE               PIC X(1).
019300             88  PERCENTAGE-BASIS        VALUE 'P'.
019400             88  AMOUNT-PER-BASIS        VALUE 'A'.
019500             88  PAY-FLAT-AMOUNT         VALUE 'F'.
019600             88  ABC-BASIS-POINTS        VALUE 'B'.
019700         10  AMOUNT-PAID                  PIC S9(9)V99 COMP-3.
019800         10  ADVANCE-BASIS                PIC X(1).
019900             88  AAP-BASIS               VALUE 'A'.
020000             88  TARGET-BASIS            VALUE 'T'.
020100             88  MIN-PREM-BASIS          VALUE 'M'.
020200         10  PAYMENT-FILE-CODE            PIC S9(5)    COMP-3.
020300         10  PAYMENT-EFFECTIVE-DATE       PIC X(8).
020400         10  REVERT-CODE                  PIC X.
020500         10  PAYMENT-ACCOUNT              PIC XX.
020600*            88  PRIMARY-ACCOUNT          VALUE 'PR'.
020700             88  PRIMARY-ACCOUNT          VALUE 'PR' 'DP'.        ENH737
020800             88  SECONDARY-1-ACCOUNT      VALUE 'S1'.
020900             88  SECONDARY-2-ACCOUNT      VALUE 'S2'.
021000             88  DEFERRED-ACCOUNT         VALUE 'DE'.
021100             88  ADVANCE-ACCOUNT          VALUE 'AD'.
021200             88  RETAINED-ACCOUNT         VALUE 'RE'.
021300             88  ASSIGNEE-ACCOUNT         VALUE 'AS'.             ENH688
021400             88  DIST-PRIMARY-ACCOUNT     VALUE 'DP'.             ENH737
021500             88  DIST-DEBT-ACCOUNT        VALUE 'DB'.             ENH737
021600             88  DIST-DEFERRED-ACCOUNT    VALUE 'DD'.             ENH737
021700             88  DIST-NON-CASH-ACCOUNT    VALUE 'DN'.             ENH737
021800         10  DURATION                     PIC 99.
021900             88  FIRST-DURATION           VALUE 01.
022000         10  INSURED-LAST-NAME            PIC X(35).
022100         10  PAYMENT-MODE                 PIC XX.
022200*        10  ACCOUNT-NUMBER               PIC X(11).              ENH1523
               10  ACCOUNT-NUMBER               PIC X(20).              ENH1523
022300         10  ISSUE-STATE                  PIC XXX.
022400         10  PAID-AGENT-NUMBER            PIC X(13).
022500         10  PAY-SUBORDINATE-AGENT        PIC X(13).
022600         10  PAY-SUBORDINATE-LEVEL        PIC 99.
022700         10  DEDUCTION-OCCURRENCE         PIC 99.
022800         10  PAYOFF-OCCURRENCE REDEFINES DEDUCTION-OCCURRENCE
022900                                          PIC 99.
023000         10  BILLING-CLIENT-NUMBER        PIC X(15).
023100         10  REFERRAL-FEE-IND             PIC X(01).
023200             88  REFERRAL-FEE               VALUE 'Y'.
023300         10  EXPENSE-ALLOWANCE-CALC-RULE  PIC X.
023400             88  COMMISSION-BASIS           VALUE 'C'.
023500             88  ERA-NOT-APPLICABLE         VALUE 'N'.
023600             88  PREMIUM-BASIS              VALUE 'P'.
023700             88  ERA-APPLICABLE             VALUE 'C' 'P'.
023800         10  FILLER                       PIC X(8).
023900         10  PREMIUM-CATEGORY             PIC X.
024000         10  CHECK-DATE                   PIC 9(8).
024100         10  CHECK-NUMBER                 PIC 9(6).
024200         10  DEBIT-CREDIT-CODE            PIC X.
024300             88  DEBIT-ACCOUNT            VALUE 'D'.
024400             88  CREDIT-ACCOUNT           VALUE 'C'.
024500         10  ACCTG-GENERATION-IND         PIC X.
024600             88  NON-JOURNALIZED-ENTRY      VALUE 'Y' ' '.
024700             88  JOURNALIZED-ENTRY          VALUE 'N'.
024800         10  LINE-OF-BUSINESS-CODE        PIC X(03).
024900         10  HOLD-CODE                    PIC X(1).
025000             88  AGENT-NOT-HELD             VALUE ' ' 'N'.
025100             88  MEMO-ENTRIES-ONLY          VALUE '2'.
025200         10  COMMISSION-METHOD            PIC X.
025300         10  MARKET-GROUP-CODE            PIC X(5).
025400         10  AGENT-PAY-REC-CONTROLS-IND   PIC X.
025500             88  CPK-IS-ORIG-TRX            VALUE 'C'.
025600     05  BROKER-DEALER-INFO.
025700         10  TRADE-PARTNER-ID-NUM         PIC X(20).
025800         10  CLEARINGHOUSE-NAME           PIC X(30).
025900         10  TRADE-PARTNER-CTL-NUM        PIC X(30).
026000         10  CLEARINGHOUSE-CTL-NUM        PIC X(30).
026100         10  DISTRIB-CUST-ACCT-NUM        PIC X(30).
026200         10  DISTRIB-TRX-ID-NUM           PIC X(30).
026300         10  APPLICATION-CTL-NUM          PIC X(20).
026400         10  FILLER-FUTURE-USE            PIC X(68).
026500         10  FILLER                       PIC X(4).
026600     05  ADDITIIONAL-INFO.
026700         10  PLAN-EFFECTIVE-DATE.
026800             15  PLAN-EFFECTIVE-CCYY      PIC X(04).
026900             15  PLAN-EFFECTIVE-MM        PIC X(02).
027000             15  PLAN-EFFECTIVE-DD        PIC X(02).
027100         10  PLAN-EFFECTIVE-DATE-R REDEFINES
027200             PLAN-EFFECTIVE-DATE          PIC 9(08).
027300         10  UNDERWRITING-ACCEPT-DATE.
027400             15  UNDR-ACCEPT-CCYY         PIC X(04).
027500             15  UNDR-ACCEPT-MM           PIC X(02).
027600             15  UNDR-ACCEPT-DD           PIC X(02).
027700         10  UNDERWRITING-ACCEPT-DATE-R REDEFINES
027800             UNDERWRITING-ACCEPT-DATE     PIC 9(08).
027900         10  PLAN-NAME                    PIC X(80).
028000         10  PLAN-STATE-CODE              PIC X(03).
028100         10  COMM-OPTION-CODE             PIC X(04).
028200         10  BANDED-TOTAL-PREMIUM         PIC S9(9)V99 COMP-3.
028300         10  ADMN-CLASS-CODE              PIC X(02).
028400         10  ADMN-POST-NUMBER             PIC X(12).
028500         10  REGION-NUMBER                PIC X(05).
028600         10  WACC-INDICATOR               PIC X(01).
028700         10  CONTRACT-TYPE                PIC X(06).
028800         10  BILLING-INDICATOR            PIC X(1).
028900             88  BILLED                   VALUE 'Y'.
029000             88  NOT-BILLED               VALUE 'N'.
029100         10  FICA-IND                     PIC X.
029200             88  VALID-FICA-IND           VALUE 'N' 'Y'.
029300         10  TRANSL-NUMBER                PIC X(10).
029400         10  PLAN-ID                      PIC X(15).
029500         10  PLAN-FIRST-PREM-DT.
029600             15  PLAN-FIRST-PREM-YYYY     PIC X(04).
029700             15  PLAN-FIRST-PREM-MM       PIC X(02).
029800             15  PLAN-FIRST-PREM-DD       PIC X(02).
029900         10  PLAN-FIRST-PREM-DT-R    REDEFINES
030000             PLAN-FIRST-PREM-DT           PIC 9(08).
030100         10  TEN35-IND                    PIC X.
030200         10  PRODUCT-TYPE                 PIC X(10).              ENH669
030300         10  POSITION-TYPE-IND            PIC X(02).              ENH669
030400             88  COURTESY-CALC-ONLY      VALUE '01'.              ENH669
030500         10  POSITION-TYPE-IND-NUM REDEFINES                      ENH669
030600             POSITION-TYPE-IND            PIC 9(02).              ENH669
030700     05  DISTRIBUTION-HISTORY-PAY-DATA.                           ENH737
030800         10  POSTING-DATE                 PIC X(08).              ENH737
030900         10  DISTRIBUTION-AMOUNT          PIC S9(09)V99 COMP-3.   ENH737
031000         10  TOTAL-POSTING-AMOUNT         PIC S9(09)V99 COMP-3.   ENH737
031100         10  POSTING-AMOUNT-SIGN          PIC X(01).              ENH737
031200             88  NEGATIVE-POSTING         VALUE '-'.              ENH737
031300             88  POSITIVE-POSTING         VALUE '+'.              ENH737
031400             88  VALID-POSTING            VALUE '-' '+'.          ENH737
031500         10  DISTRIBUTION-SPLIT           PIC 9(3).               ENH737
031600         10  DISTRIBUTION-ROUNDED-IND     PIC X.                  ENH737
031700         10  DIST-TABLE-ID                PIC X(03).              ENH737
031800         10  DEBIT-CREDIT-IND             PIC X(01).              ENH737
031900             88  DEBIT-POSTING            VALUE 'D'.              ENH737
032000             88  CREDIT-POSTING           VALUE 'C'.              ENH737
032100         10  DIST-MEMO-CODE               PIC X(2).               ENH737
032200             88  STATEMENT-REDO-ADJUSTMENT                        ENH737
032300                                          VALUE 'SR'.             ENH737
032400             88  END-OF-YEAR-ADJUSTMENT   VALUE 'EY'.             ENH737
032500             88  NORMAL-ADJUSTMENT        VALUE 'AA'.             ENH737
032600         10  SOURCE-SYSTEM-CODE           PIC X(2).               ENH737
032700             88  PPLUS-CALCS              VALUE 'PC'.             ENH737
032800             88  PPLUS-ACCT-ADJUSTMENT    VALUE 'PA'.             ENH737
032900             88  EXTERNAL-PAY-PROCESS     VALUE 'XP'.             ENH737
033000         10  DISTRIBUTION-ACCESS-DATE     PIC X(8).               ENH737
033100         10  COMP-ELEMENT-OR-GROUP        PIC X(6).               ENH737
033200         10  PRODUCT-OR-GROUP             PIC X(8).               ENH737
033300         10  POSTING-CONTROL-NUMBER       PIC 9(6).               ENH737
033400         10  DETAIL-COMPENSATION-ELEMENT  PIC X(06).              ENH737
033500         10  NON-DISTRIBUTION-ACCOUNT-ID  PIC X(06).              ENH737
033600     05  DISTRIBUTION-CONTROL-DATA.                               ENH737
033700         10  PAY-PROCESS-IND              PIC X(01).              ENH737
033800             88  PAY-CAN-BE-PROCESSED     VALUE 'Y'.              ENH737
033900             88  PAY-CAN-BE-PARTIALLY-PROCESSED                   ENH737
034000                                          VALUE 'P'.              ENH737
034100             88  PAY-IS-TO-BE-HELD        VALUE 'H'.              ENH737
034200         10  PRIMARY-ACCOUNT-IND          PIC X(01).              ENH737
034300             88  COUNT-TOWARDS-BASIS      VALUE 'B'.              ENH737
034500     05  ADDITIONAL-INFO-TWO.                                     ESM061
034600         10  VESTING-PERCENT              PIC S9(08)V9(03) COMP-3.ESM061
034700         10  NUMBER-OF-LIVES              PIC S9(7) COMP-3.       ESM062
034800         10  RECEIVER-ID                  PIC X(10).              ESM064
034900     05  DISTRIBUTION-CONTROL-DATA-TWO.                           ENH737
035000         10  STATEMENT-AGENT              PIC X(10).              ENH737
035100         10  PAY-RECORD-TYPE              PIC X(01).              ENH737
035200             88  SECONDARY-PAY-RECORD     VALUE 'Y'.              ENH737
035300     05  ASSIGNEE-TAX-ID.                                         ENH688
035400         10  ASSIGNEE-TAX-NUMBER          PIC X(15).              ENH688
035500         10  ASSIGNEE-SUFFIX              PIC X.                  ENH688
035600     05  DECREASE-TAX-INC                 PIC X.                  ENH688
035700         88  DECR-TAXABLE-INCOME-YES      VALUE 'Y'.              ENH688
035800         88  DECR-TAXABLE-INCOME-NO       VALUE 'N'.              ENH688
035900         88  DECR-TAXABLE-INCOME-NA       VALUE SPACE.            ENH688
036000     05  EARNINGS-DIRECTION-IND           PIC X.                  ENH737
036100         88  EARNINGS-TO-DISTRIB-AGENT    VALUE 'D'.              ENH737
036200         88  EARNINGS-TO-PAID-AGENT       VALUE 'P'.              ENH737
               88  NO-EARNINGS-IMPACT           VALUE 'N'.               ENH1035
036300     05  CONTRA-PREMIUM-IND               PIC X(01).              ESM069
036400         88  CONTRA-PREMIUM               VALUE 'Y'.              ESM069
036500     05  COMM-RTE-VAR-CDE-A               PIC X(02).              ESM070
036600     05  COMM-RTE-VAR-CDE-B               PIC X(02).              ESM070
036700     05  COMM-RTE-VAR-CDE-C               PIC X(02).              ESM070
036800     05  PRODUCT-CODE                     PIC X(02).              SPR1184
036900     05  UPDATE-CHECK-AMT-IND             PIC X.                   ESM086
037000         88 VALID-UPDATE-CHECK-AMT-IND    VALUE 'N' 'Y'.           ESM086
037010                                                                   ESM086
037100         88 UPDATE-CHECK-AMT              VALUE 'Y'.               ESM086
037200         88 BYPASS-UPDATE-CHECK-AMT       VALUE 'N'.               ESM086
           05  HELD-INDICATOR                    PIC X.                  ENH905
               88  LAP-PAYEVT-VAL-FAILURE       VALUE 'H'.               ENH905
           05  ALTERNATIVE-DISTRIB-IND          PIC X.                   ENH1035
               88  ALTERNATIVE-DISTRIB-APPLIES  VALUE 'Y'.               ENH1035
           05  ACCOUNT-TYPE-CODE                PIC X.                   ENH1035
               88  PAYMENT-CLEARING             VALUE 'P'.               ENH1035
               88  ACCUMULATION                 VALUE 'A'.               ENH1035
               88  DEBT-LOAD                    VALUE 'D'.               ENH1035
               88  NON-CASH                     VALUE 'N'.               ENH1035
           05  DISTRIB-DEBIT-CREDIT-IND         PIC X.                   ENH1035
               88  DEBIT-VALUE                  VALUE 'D'.               ENH1035
               88  CREDIT-VALUE                 VALUE 'C'.               ENH1035
           05  BONUS-PLAN-ID                    PIC X(08).               ENH1032
           05  CAJX-BUNDLE-TIME-STAMP           PIC X(17).               ENH1032
           05  ORIG-AGENT-FILE-CODE             PIC S9(9) COMP-3.        ENH1032
           05  ORIG-DISTRIB-FILE-CODE           PIC S9(5) COMP-3.        ENH1032
           05  DISTRIB-FILE-CODE                PIC S9(5) COMP-3.        ENH1032
           05  SKIP-CALCULATIONS-IND            PIC X(01).               ENH780
               88  CALCULATIONS-SKIPPED-THIS-LVL                         ENH780
                                                VALUE 'Y'.               ENH780
           05  FLEX-COMP-PCT-SPLIT              PIC S9(3)V9(4) COMP-3.   ENH1146
           05  FLEX-COMP-PCT-SPLIT-ALFA REDEFINES                        ENH1146
               FLEX-COMP-PCT-SPLIT              PIC X(4).                ENH1146
           05  REASON-CODE                      PIC X(02).               ENH1243
               88  PAY-ON-DEMAND                VALUES '01'.             ENH1243
               88  PRODUCER-REQUEST             VALUES '02'.             ENH1243
               88  BPS-REQUEST                  VALUES '03'.             ENH1243
           05  REAL-AMOUNT-PAID                 PIC S9(9)V99 COMP-3.     ENH1267
           05  OTHER-REAL-AMOUNT                PIC S9(9)V99 COMP-3.     ENH1267
           05  DEBIT-CREDIT-AGENT-ID            PIC X(10).               ENH1148
           05  WITHHOLDING-STATE-1              PIC X(03).               ENH1280
           05  WITHHOLDING-STATE-2              PIC X(03).               ENH1280
           05  WITHHOLDING-STATE-3              PIC X(03).               ENH1280
           05  WITHHOLDING-STATE-4              PIC X(03).               ENH1280
           05  WITHHOLDING-STATE-5              PIC X(03).               ENH1280
           05  POD-APPLY                        PIC X(1).                PP8245

001100*                      AND POST ACCOUNTS                         *
001200* ESM061 Z000955 11/04 VESTING AND REVERSION OPTIONS AND         *
001300*                      RULES ENHANCEMENT.                        *
001400* ESM062 Z000955 11/04 COMMISSION VARIABLES ENHANCEMENT          *
001500* ESM064  Z001575 01/05 COMMISSION EXTRACT                       *
001600* ENH688 KSRINIV 02/05 ASSIGNEE PROCESSING                       *
001610* ESM069 Z001726 11/05 PREMIUM REFUND                            * ESM069
001620* ESM070 Z001726 11/05 COVERAGES VERSUS PHASES                   * ESM070
001630*SPR1184 CT07962 01/11 FIX SO PRODUCT CODE OF BUSINESS IS USED TO* SPR1184
001640*                      POPULATE ACCOUNTING EXTRACT DURING PAY    * SPR1184
001650*                      PROCESSING - AS OPPOSED TO ALWAYS FILLING * SPR1184
001660*                      C1.                                       * SPR1184
001670* ESM086 Z002047 7/07  CAJX CAPABILITIES ENHANCEMENT TO UPDATE   * ESM086
001680*                      CHECK AMOUNT AND STATEMENT EXTRACT        * ESM086
      * ENH905   2135  2008  ENHANCED LICENSE AND APPOINTMENT          * ENH905
      * ENH1035  2135  2010  HANDLING NEW ACCOUNTS TO ENHANCE          * ENH1035
      *                      DISTRIBUTION PROCESSING                   * ENH1035
      * ENH1032  7962  2010  LINK TO BONUS CALCS DETAIL                * ENH1032
      * ENH780   7962  2010  INCREASE HIERARCHY LEVELS                 * ENH780
      *PPLUS-1203                                                      * P1203
      *          7962  2012  USE LAST PART OF PAY DESCRIPTION TO       * P1203
      *                      INDICATE IF PAY RECORD WAS GENERATED      * P1203
      * ENH1146  7962  2014  FLEXIBLE COMPENSATION                     * ENH1146
      *ENH1243   2135 04/04 PAY ON DEMAND                              * ENH1243
      *ENH1267   2595 2016  USABILLTY ENHANCEMENT USER                 * ENH1267
      * ENH1148  2595 2018  DEBT MANAGEMENT                            * ENH1148
      * ENH1280  2621 2018  STATE TAX WITHHOLDING                      * ENH1280
001700*================================================================*
001800     05  PAY-RECORD-KEY.
001900         10  COMPANY-CODE                 PIC X(3).
002000         10  PAID-AGENT-ID                PIC X(10).
002100         10  PROCESS-DATE.
002200             15  PROCESS-YYYY             PIC 9(4).
002300             15  PROCESS-MM               PIC 99.
002400             15  PROCESS-DD               PIC 99.
002500         10  PROCESS-DATE-R               REDEFINES
002600             PROCESS-DATE                 PIC 9(8).
002700         10  EFFECTIVE-DATE.
002800             15  EFFECTIVE-YYYY           PIC 9(4).
002900             15  EFFECTIVE-MM             PIC 99.
003000             15  EFFECTIVE-DD             PIC 99.
003100         10  EFFECTIVE-DATE-R             REDEFINES
003200             EFFECTIVE-DATE               PIC 9(8).
003300         10  POLICY-NUMBER                PIC X(15).
003400         10  COVERAGE-SEQUENCE-NO         PIC XX.
003500         10  PAID-AGENT-LEVEL             PIC 99.
003600             88  WRITING-AGENT            VALUE 01.
003700         10  TRANS-ID                     PIC X(4).
003800             88  ASSET-BASED-COMMISSION       VALUE 'AB'.
003900             88  AS-EARNED-COMMISSION         VALUE 'AE' 'DU'.
004000             88  AGENT-ACCOUNT-ADJUSTMENT     VALUE 'AJ'.
004100             88  ADVANCE-OFFSET               VALUE 'AO'.
004200             88  ADVANCE-RECOUPMENT           VALUE 'AR'.
004300             88  AGENT-ACCOUNT-TRANSFER       VALUE 'AT'.
004400             88  AGENT-ACCOUNT-TRX            VALUE 'AT' 'AJ'.
004500             88  AGENT-PRECALC-TRAIL          VALUE 'AU'.
004600             88  AGENT-PRECALC-REG            VALUE 'AX'.
004700             88  COST-OF-INSURANCE            VALUE 'CI'.
004800             88  ACCELERATED-DEATH-TRX        VALUE 'DA'.
004900             88  DEATH-CLAIM-CHARGEBACK       VALUE 'DE'.
005000             88  DUMP-IN-PAYMENT              VALUE 'DU'.
005100             88  EXPENSE-ALLOWANCE            VALUE 'EX'.
005200             88  FIRST-PREMIUM-ADVANCE        VALUE 'FA'.
005300             88  FACE-CHANGE-ADJUSTMENT       VALUE 'FC'.
005400             88  ISSUE-ADVANCE                VALUE 'IA'.
005500             88  LAPSE-CHARGEBACK             VALUE 'LP'.
005600             88  ONLINE-ADVANCE               VALUE 'OA'.
005700             88  ONLINE-RECOUPMENT            VALUE 'OR'.
005800             88  DEDUCTION-RECORD             VALUE 'PD'.
005900             88  DEFERRAL-RECORD              VALUE 'PE'.
006000             88  ADVANCE-INTEREST-RECORD      VALUE 'PI'.
006100             88  SEC-ACCOUNT-INTEREST-RECORD  VALUE 'PJ'.
006200             88  DEF-ACCOUNT-INTEREST-RECORD  VALUE 'PK'.
006300             88  PAYOFF-RECORD                VALUE 'PP'.
006400             88  SALARY-RECORD                VALUE 'PS'.
006500             88  RETAINED-COMMISSION          VALUE 'RC'.
006600             88  RETAINED-COMMISSION-OFFSET   VALUE 'RO'.
006700             88  SUBMIT-ADVANCE               VALUE 'SA'.
006800             88  SERVICE-FEE                  VALUE 'SF'.
006900             88  SURRENDER-CHARGEBACK         VALUE 'SV'.
007000             88  AGENT-CHECK-RECORD           VALUE '98' '99'.
007100             88  REDUCE-PRIMARY-ACCOUNT       VALUES
007200                 'AR' 'PD' 'PE' 'PP' 'PI' 'PJ' 'RO'.
007300             88  CHARGEBACK-TYPE-RECORD       VALUES
007400                 'DE' 'LP' 'SV' 'DA'.
007500             88  ADVANCE-ACTIVITY             VALUES
007600                 'IA' 'SA' 'AR' 'AO' 'OA' 'OR' 'FA'.
007700             88  RETAINED-COMMISSION-TYPE-TRX VALUES
007800                 'RC' 'RO'.
007900             88  PAY-ASSIGNEE-ACCT            VALUE 'PA'.         ENH688
                   88  DEBIT-MANAGEMENT             VALUE 'PZ'.         ENH1148
008000         10  DISTRIBUTION-AGENT-ID        PIC X(10).              ENH737
008100         10  DISTRIBUTION-ACCOUNT-ID      PIC X(6).               ENH737
008200         10  DATE-PROCESSED               PIC S9(7) COMP-3.
008300         10  TIME-PROCESSED               PIC S9(7) COMP-3.
008400         10  FILLER                       PIC X(8).
008500     05  PAY-INFO.
008600         10  WRITING-AGENT-ROLE-CODE      PIC X(02).
008700         10  WRITING-AGENT-NUMBER.
008800             15  WRITING-AGENT-ID         PIC X(10).
008900             15  WRITING-AGENT-PROFILE    PIC X(03).
009000         10  AGENT-NUMBER-EARNED          PIC X(13).
009100*        10  PAY-DESCRIPTION              PIC X(100).              P1203
               10  PAY-DESCRIPTION.                                      P1203
                   15  FILLER                   PIC X(99).               P1203
                   15  ENVIRONMENT-IND          PIC X.                   P1203
                       88  REALTIME-GENERATED   VALUE 'R'.               P1203
009200         10  ORIGINAL-TRX-CODE            PIC X(4).
009300             88  DUMP-IN-PAYMENT-TRX      VALUE 'MA' 'ME'.
009400         10  ORIGINATOR-CODE              PIC X(8).
009500         10  ISSUE-DATE.
009600             15  ISSUE-YY                 PIC 9(4).
009700             15  ISSUE-MM                 PIC 99.
009800             15  ISSUE-DD                 PIC 99.
009900         10  ISSUE-DATE-R                 REDEFINES
010000             ISSUE-DATE                   PIC 9(8).
010100         10  STATUTORY-COMPANY-CODE       PIC X(3).
010200         10  DISTRIBUTOR-NUMBER           PIC X(6).
010300         10  AGENCY-NUMBER                PIC X(6).
010400         10  ADVANCE-PLAN-CODE            PIC X(6).
010500         10  RETAINED-AMOUNT-OFFSET       PIC S9(9)V99 COMP-3.
010600         10  COMMISSION-CALC-RULE         PIC X.
010700         10  FILE-CODE                    PIC S9(5) COMP-3.
010800         10  REVERSAL-CODE                PIC X.
010900             88  REVERSAL-RECORD          VALUE 'R'.
011000         10  AGENT-FILE-CODE              PIC S9(9) COMP-3.
011100         10  PRODUCER-GROUP-CODE          PIC XX.
011200         10  COMMISSION-PERCENT-SPLIT     PIC S9(3)V99 COMP-3.
011300         10  COMMISSION-PERCENT-SPLIT-ALFA REDEFINES
011400             COMMISSION-PERCENT-SPLIT     PIC X(3).
011500         10  FUND-NUMBER                  PIC X(03).
011600         10  PRODUCTION-PERCENT-SPLIT     PIC S9(3)V99 COMP-3.
011700         10  PRODUCTION-PERCENT-SPLIT-ALFA REDEFINES
011800             PRODUCTION-PERCENT-SPLIT     PIC X(3).
011900         10  FILLER                       PIC X(12).
012000         10  MISC-RPT-DATA1               PIC X(10).
012100         10  MISC-RPT-DATA2               PIC X(10).
012200         10  COVERAGE-PLAN-CODE           PIC X(6).
012300         10  A-PLAN-CODE                  REDEFINES
012400             COVERAGE-PLAN-CODE.
012500             15  A-PRODUCT-CODE           PIC X(02).
012600             15  A-SERIES-CODE            PIC X(02).
012700             15  A-CLASS-CODE             PIC X(02).
012800         10  POLICY-EFFECTIVE-DATE.
012900             15  POLICY-EFFECTIVE-YYYY    PIC 9(4).
013000             15  POLICY-EFFECTIVE-MM      PIC 99.
013100             15  POLICY-EFFECTIVE-DD      PIC 99.
013200         10  POLICY-EFFECTIVE-DATE-R      REDEFINES
013300             POLICY-EFFECTIVE-DATE        PIC 9(8).
013400         10  PREMIUM-DUE-DATE.
013500             15  PREMIUM-DUE-YY           PIC 9(4).
013600             15  PREMIUM-DUE-MM           PIC 99.
013700             15  PREMIUM-DUE-DD           PIC 99.
013800         10  PREMIUM-DUE-DATE-R           REDEFINES
013900             PREMIUM-DUE-DATE             PIC 9(8).
014000         10  PCT-PAID                     PIC S9(3)V99 COMP-3.
014100         10  NUM-MONTHS-PAID REDEFINES PCT-PAID
014200                                          PIC 999.
014300         10  PP-NMP-A REDEFINES PCT-PAID  PIC X(03).
014400         10  PCT-MON-USE-CODE             PIC X.
014500         10  PREMIUM-AMOUNT               PIC S9(9)V99 COMP-3.
014600         10  BASIS-AMOUNT                 PIC S9(9)V99 COMP-3.
014700         10  FILLER                       PIC X(6).
014800         10  PAYMENT-SOURCE               PIC XX.
014900             88  NON-COMMISSION-EARNINGS      VALUE '01'.
015000             88  SALARY-EARNINGS              VALUE '02'.
015100             88  EXPENSE-REIMBURSEMENTS       VALUE '03'.
015200             88  ADVANCE-INTEREST-CHARGES     VALUE '05'.
015300             88  SECONDARY-1-INTEREST-CHARGES VALUE '06'.
015400             88  SECONDARY-2-INTEREST-CHARGES VALUE '07'.
015500             88  UNRECOGNIZED-INTEREST        VALUE '08'.
015600             88  MISC-NON-TAXABLE-EARNINGS    VALUE '09'.
015700             88  TOTAL-MISC-DEDUCTIONS        VALUE '10'.
015800             88  LEVEL-1-FIRST-YEAR           VALUE '11'.
015900             88  OVERWRITE-FIRST-YEAR         VALUE '12'.
016000             88  LEVEL-1-RENEWALS             VALUE '13'.
016100             88  OVERWRITE-RENEWALS           VALUE '14'.
016200             88  LEVEL-1-ASSET-BASED          VALUE '15'.
016300             88  OVERWRITE-ASSET-BASED        VALUE '16'.
016400             88  LEVEL-1-COST-OF-INSURANCE    VALUE '17'.
016500             88  OVERWRITE-COST-OF-INSURANCE  VALUE '18'.
016600             88  LEVEL-1-SERVICE-FEE          VALUE '19'.
016700             88  OVERWRITE-SERVICE-FEE        VALUE '20'.
016800             88  LEVEL-1-EXPENSE-ALLOWANCE    VALUE '21'.
016900             88  OVERWRITE-EXPENSE-ALLOWANCE  VALUE '22'.
017000             88  BUSINESS-LEVEL-SOURCE VALUES '11' THRU '22'.
017100             88  CSC-RESERVED-VALUES   VALUES '23' THRU '44'.
017200         10  BUSINESS-CODE                PIC X(02).
017300         10  COMMISSION-RATE              PIC S9(6)V9(5) COMP-3.
017400         10  COMMISSION-RATE-100 REDEFINES
017500             COMMISSION-RATE              PIC S9(8)V9(3) COMP-3.
017600         10  COMMISSION-AMT REDEFINES
017700             COMMISSION-RATE              PIC S9(9)V99   COMP-3.
017800         10  COMMISSION-RATE-ALFA REDEFINES
017900             COMMISSION-RATE              PIC X(6).
018000         10  MEMO-CODE                    PIC X(2).
018100         10  SOURCE-CODE                  PIC X(2).
018200         10  REPORT-TO-STATEMENT-IND      PIC X(1).
018300             88  VALID-REPORT-TO-STATEMENT-IND VALUE 'Y'
018400                                                     'N'.
018500             88  REPORT-TO-STATEMENT           VALUE 'Y'.
018600             88  BYPASS-REPORT-TO-STATEMENT    VALUE 'N'.
018700         10  ADJ-EARNINGS-IND             PIC X(1).
018800             88  VALID-ADJ-EARNINGS-IND  VALUE 'Y'
018900                                               'N'.
019000             88  ADJ-EARNINGS            VALUE 'Y'.
019100             88  BYPASS-ADJ-EARNINGS     VALUE 'N'.
019200         10  ENTRY-DEF-CODE               PIC X(1).
019300             88  PERCENTAGE-BASIS        VALUE 'P'.
019400             88  AMOUNT-PER-BASIS        VALUE 'A'.
019500             88  PAY-FLAT-AMOUNT         VALUE 'F'.
019600             88  ABC-BASIS-POINTS        VALUE 'B'.
019700         10  AMOUNT-PAID                  PIC S9(9)V99 COMP-3.
019800         10  ADVANCE-BASIS                PIC X(1).
019900             88  AAP-BASIS               VALUE 'A'.
020000             88  TARGET-BASIS            VALUE 'T'.
020100             88  MIN-PREM-BASIS          VALUE 'M'.
020200         10  PAYMENT-FILE-CODE            PIC S9(5)    COMP-3.
020300         10  PAYMENT-EFFECTIVE-DATE       PIC X(8).
020400         10  REVERT-CODE                  PIC X.
020500         10  PAYMENT-ACCOUNT              PIC XX.
020600*            88  PRIMARY-ACCOUNT          VALUE 'PR'.
020700             88  PRIMARY-ACCOUNT          VALUE 'PR' 'DP'.        ENH737
020800             88  SECONDARY-1-ACCOUNT      VALUE 'S1'.
020900             88  SECONDARY-2-ACCOUNT      VALUE 'S2'.
021000             88  DEFERRED-ACCOUNT         VALUE 'DE'.
021100             88  ADVANCE-ACCOUNT          VALUE 'AD'.
021200             88  RETAINED-ACCOUNT         VALUE 'RE'.
021300             88  ASSIGNEE-ACCOUNT         VALUE 'AS'.             ENH688
021400             88  DIST-PRIMARY-ACCOUNT     VALUE 'DP'.             ENH737
021500             88  DIST-DEBT-ACCOUNT        VALUE 'DB'.             ENH737
021600             88  DIST-DEFERRED-ACCOUNT    VALUE 'DD'.             ENH737
021700             88  DIST-NON-CASH-ACCOUNT    VALUE 'DN'.             ENH737
021800         10  DURATION                     PIC 99.
021900             88  FIRST-DURATION           VALUE 01.
022000         10  INSURED-LAST-NAME            PIC X(35).
022100         10  PAYMENT-MODE                 PIC XX.
022200         10  ACCOUNT-NUMBER               PIC X(11).
022300         10  ISSUE-STATE                  PIC XXX.
022400         10  PAID-AGENT-NUMBER            PIC X(13).
022500         10  PAY-SUBORDINATE-AGENT        PIC X(13).
022600         10  PAY-SUBORDINATE-LEVEL        PIC 99.
022700         10  DEDUCTION-OCCURRENCE         PIC 99.
022800         10  PAYOFF-OCCURRENCE REDEFINES DEDUCTION-OCCURRENCE
022900                                          PIC 99.
023000         10  BILLING-CLIENT-NUMBER        PIC X(15).
023100         10  REFERRAL-FEE-IND             PIC X(01).
023200             88  REFERRAL-FEE               VALUE 'Y'.
023300         10  EXPENSE-ALLOWANCE-CALC-RULE  PIC X.
023400             88  COMMISSION-BASIS           VALUE 'C'.
023500             88  ERA-NOT-APPLICABLE         VALUE 'N'.
023600             88  PREMIUM-BASIS              VALUE 'P'.
023700             88  ERA-APPLICABLE             VALUE 'C' 'P'.
023800         10  FILLER                       PIC X(8).
023900         10  PREMIUM-CATEGORY             PIC X.
024000         10  CHECK-DATE                   PIC 9(8).
024100         10  CHECK-NUMBER                 PIC 9(6).
024200         10  DEBIT-CREDIT-CODE            PIC X.
024300             88  DEBIT-ACCOUNT            VALUE 'D'.
024400             88  CREDIT-ACCOUNT           VALUE 'C'.
024500         10  ACCTG-GENERATION-IND         PIC X.
024600             88  NON-JOURNALIZED-ENTRY      VALUE 'Y' ' '.
024700             88  JOURNALIZED-ENTRY          VALUE 'N'.
024800         10  LINE-OF-BUSINESS-CODE        PIC X(03).
024900         10  HOLD-CODE                    PIC X(1).
025000             88  AGENT-NOT-HELD             VALUE ' ' 'N'.
025100             88  MEMO-ENTRIES-ONLY          VALUE '2'.
025200         10  COMMISSION-METHOD            PIC X.
025300         10  MARKET-GROUP-CODE            PIC X(5).
025400         10  AGENT-PAY-REC-CONTROLS-IND   PIC X.
025500             88  CPK-IS-ORIG-TRX            VALUE 'C'.
025600     05  BROKER-DEALER-INFO.
025700         10  TRADE-PARTNER-ID-NUM         PIC X(20).
025800         10  CLEARINGHOUSE-NAME           PIC X(30).
025900         10  TRADE-PARTNER-CTL-NUM        PIC X(30).
026000         10  CLEARINGHOUSE-CTL-NUM        PIC X(30).
026100         10  DISTRIB-CUST-ACCT-NUM        PIC X(30).
026200         10  DISTRIB-TRX-ID-NUM           PIC X(30).
026300         10  APPLICATION-CTL-NUM          PIC X(20).
026400         10  FILLER-FUTURE-USE            PIC X(68).
026500         10  FILLER                       PIC X(4).
026600     05  ADDITIIONAL-INFO.
026700         10  PLAN-EFFECTIVE-DATE.
026800             15  PLAN-EFFECTIVE-CCYY      PIC X(04).
026900             15  PLAN-EFFECTIVE-MM        PIC X(02).
027000             15  PLAN-EFFECTIVE-DD        PIC X(02).
027100         10  PLAN-EFFECTIVE-DATE-R REDEFINES
027200             PLAN-EFFECTIVE-DATE          PIC 9(08).
027300         10  UNDERWRITING-ACCEPT-DATE.
027400             15  UNDR-ACCEPT-CCYY         PIC X(04).
027500             15  UNDR-ACCEPT-MM           PIC X(02).
027600             15  UNDR-ACCEPT-DD           PIC X(02).
027700         10  UNDERWRITING-ACCEPT-DATE-R REDEFINES
027800             UNDERWRITING-ACCEPT-DATE     PIC 9(08).
027900         10  PLAN-NAME                    PIC X(80).
028000         10  PLAN-STATE-CODE              PIC X(03).
028100         10  COMM-OPTION-CODE             PIC X(04).
028200         10  BANDED-TOTAL-PREMIUM         PIC S9(9)V99 COMP-3.
028300         10  ADMN-CLASS-CODE              PIC X(02).
028400         10  ADMN-POST-NUMBER             PIC X(12).
028500         10  REGION-NUMBER                PIC X(05).
028600         10  WACC-INDICATOR               PIC X(01).
028700         10  CONTRACT-TYPE                PIC X(06).
028800         10  BILLING-INDICATOR            PIC X(1).
028900             88  BILLED                   VALUE 'Y'.
029000             88  NOT-BILLED               VALUE 'N'.
029100         10  FICA-IND                     PIC X.
029200             88  VALID-FICA-IND           VALUE 'N' 'Y'.
029300         10  TRANSL-NUMBER                PIC X(10).
029400         10  PLAN-ID                      PIC X(15).
029500         10  PLAN-FIRST-PREM-DT.
029600             15  PLAN-FIRST-PREM-YYYY     PIC X(04).
029700             15  PLAN-FIRST-PREM-MM       PIC X(02).
029800             15  PLAN-FIRST-PREM-DD       PIC X(02).
029900         10  PLAN-FIRST-PREM-DT-R    REDEFINES
030000             PLAN-FIRST-PREM-DT           PIC 9(08).
030100         10  TEN35-IND                    PIC X.
030200         10  PRODUCT-TYPE                 PIC X(10).              ENH669
030300         10  POSITION-TYPE-IND            PIC X(02).              ENH669
030400             88  COURTESY-CALC-ONLY      VALUE '01'.              ENH669
030500         10  POSITION-TYPE-IND-NUM REDEFINES                      ENH669
030600             POSITION-TYPE-IND            PIC 9(02).              ENH669
030700     05  DISTRIBUTION-HISTORY-PAY-DATA.                           ENH737
030800         10  POSTING-DATE                 PIC X(08).              ENH737
030900         10  DISTRIBUTION-AMOUNT          PIC S9(09)V99 COMP-3.   ENH737
031000         10  TOTAL-POSTING-AMOUNT         PIC S9(09)V99 COMP-3.   ENH737
031100         10  POSTING-AMOUNT-SIGN          PIC X(01).              ENH737
031200             88  NEGATIVE-POSTING         VALUE '-'.              ENH737
031300             88  POSITIVE-POSTING         VALUE '+'.              ENH737
031400             88  VALID-POSTING            VALUE '-' '+'.          ENH737
031500         10  DISTRIBUTION-SPLIT           PIC 9(3).               ENH737
031600         10  DISTRIBUTION-ROUNDED-IND     PIC X.                  ENH737
031700         10  DIST-TABLE-ID                PIC X(03).              ENH737
031800         10  DEBIT-CREDIT-IND             PIC X(01).              ENH737
031900             88  DEBIT-POSTING            VALUE 'D'.              ENH737
032000             88  CREDIT-POSTING           VALUE 'C'.              ENH737
032100         10  DIST-MEMO-CODE               PIC X(2).               ENH737
032200             88  STATEMENT-REDO-ADJUSTMENT                        ENH737
032300                                          VALUE 'SR'.             ENH737
032400             88  END-OF-YEAR-ADJUSTMENT   VALUE 'EY'.             ENH737
032500             88  NORMAL-ADJUSTMENT        VALUE 'AA'.             ENH737
032600         10  SOURCE-SYSTEM-CODE           PIC X(2).               ENH737
032700             88  PPLUS-CALCS              VALUE 'PC'.             ENH737
032800             88  PPLUS-ACCT-ADJUSTMENT    VALUE 'PA'.             ENH737
032900             88  EXTERNAL-PAY-PROCESS     VALUE 'XP'.             ENH737
033000         10  DISTRIBUTION-ACCESS-DATE     PIC X(8).               ENH737
033100         10  COMP-ELEMENT-OR-GROUP        PIC X(6).               ENH737
033200         10  PRODUCT-OR-GROUP             PIC X(8).               ENH737
033300         10  POSTING-CONTROL-NUMBER       PIC 9(6).               ENH737
033400         10  DETAIL-COMPENSATION-ELEMENT  PIC X(06).              ENH737
033500         10  NON-DISTRIBUTION-ACCOUNT-ID  PIC X(06).              ENH737
033600     05  DISTRIBUTION-CONTROL-DATA.                               ENH737
033700         10  PAY-PROCESS-IND              PIC X(01).              ENH737
033800             88  PAY-CAN-BE-PROCESSED     VALUE 'Y'.              ENH737
033900             88  PAY-CAN-BE-PARTIALLY-PROCESSED                   ENH737
034000                                          VALUE 'P'.              ENH737
034100             88  PAY-IS-TO-BE-HELD        VALUE 'H'.              ENH737
034200         10  PRIMARY-ACCOUNT-IND          PIC X(01).              ENH737
034300             88  COUNT-TOWARDS-BASIS      VALUE 'B'.              ENH737
034500     05  ADDITIONAL-INFO-TWO.                                     ESM061
034600         10  VESTING-PERCENT              PIC S9(08)V9(03) COMP-3.ESM061
034700         10  NUMBER-OF-LIVES              PIC S9(7) COMP-3.       ESM062
034800         10  RECEIVER-ID                  PIC X(10).              ESM064
034900     05  DISTRIBUTION-CONTROL-DATA-TWO.                           ENH737
035000         10  STATEMENT-AGENT              PIC X(10).              ENH737
035100         10  PAY-RECORD-TYPE              PIC X(01).              ENH737
035200             88  SECONDARY-PAY-RECORD     VALUE 'Y'.              ENH737
035300     05  ASSIGNEE-TAX-ID.                                         ENH688
035400         10  ASSIGNEE-TAX-NUMBER          PIC X(15).              ENH688
035500         10  ASSIGNEE-SUFFIX              PIC X.                  ENH688
035600     05  DECREASE-TAX-INC                 PIC X.                  ENH688
035700         88  DECR-TAXABLE-INCOME-YES      VALUE 'Y'.              ENH688
035800         88  DECR-TAXABLE-INCOME-NO       VALUE 'N'.              ENH688
035900         88  DECR-TAXABLE-INCOME-NA       VALUE SPACE.            ENH688
036000     05  EARNINGS-DIRECTION-IND           PIC X.                  ENH737
036100         88  EARNINGS-TO-DISTRIB-AGENT    VALUE 'D'.              ENH737
036200         88  EARNINGS-TO-PAID-AGENT       VALUE 'P'.              ENH737
               88  NO-EARNINGS-IMPACT           VALUE 'N'.               ENH1035
036300     05  CONTRA-PREMIUM-IND               PIC X(01).              ESM069
036400         88  CONTRA-PREMIUM               VALUE 'Y'.              ESM069
036500     05  COMM-RTE-VAR-CDE-A               PIC X(02).              ESM070
036600     05  COMM-RTE-VAR-CDE-B               PIC X(02).              ESM070
036700     05  COMM-RTE-VAR-CDE-C               PIC X(02).              ESM070
036800     05  PRODUCT-CODE                     PIC X(02).              SPR1184
036900     05  UPDATE-CHECK-AMT-IND             PIC X.                   ESM086
037000         88 VALID-UPDATE-CHECK-AMT-IND    VALUE 'N' 'Y'.           ESM086
037010                                                                   ESM086
037100         88 UPDATE-CHECK-AMT              VALUE 'Y'.               ESM086
037200         88 BYPASS-UPDATE-CHECK-AMT       VALUE 'N'.               ESM086
           05  HELD-INDICATOR                    PIC X.                  ENH905
               88  LAP-PAYEVT-VAL-FAILURE       VALUE 'H'.               ENH905
           05  ALTERNATIVE-DISTRIB-IND          PIC X.                   ENH1035
               88  ALTERNATIVE-DISTRIB-APPLIES  VALUE 'Y'.               ENH1035
           05  ACCOUNT-TYPE-CODE                PIC X.                   ENH1035
               88  PAYMENT-CLEARING             VALUE 'P'.               ENH1035
               88  ACCUMULATION                 VALUE 'A'.               ENH1035
               88  DEBT-LOAD                    VALUE 'D'.               ENH1035
               88  NON-CASH                     VALUE 'N'.               ENH1035
           05  DISTRIB-DEBIT-CREDIT-IND         PIC X.                   ENH1035
               88  DEBIT-VALUE                  VALUE 'D'.               ENH1035
               88  CREDIT-VALUE                 VALUE 'C'.               ENH1035
           05  BONUS-PLAN-ID                    PIC X(08).               ENH1032
           05  CAJX-BUNDLE-TIME-STAMP           PIC X(17).               ENH1032
           05  ORIG-AGENT-FILE-CODE             PIC S9(9) COMP-3.        ENH1032
           05  ORIG-DISTRIB-FILE-CODE           PIC S9(5) COMP-3.        ENH1032
           05  DISTRIB-FILE-CODE                PIC S9(5) COMP-3.        ENH1032
           05  SKIP-CALCULATIONS-IND            PIC X(01).               ENH780
               88  CALCULATIONS-SKIPPED-THIS-LVL                         ENH780
                                                VALUE 'Y'.               ENH780
           05  FLEX-COMP-PCT-SPLIT              PIC S9(3)V9(4) COMP-3.   ENH1146
           05  FLEX-COMP-PCT-SPLIT-ALFA REDEFINES                        ENH1146
               FLEX-COMP-PCT-SPLIT              PIC X(4).                ENH1146
           05  REASON-CODE                      PIC X(02).               ENH1243
               88  PAY-ON-DEMAND                VALUES '01'.             ENH1243
               88  PRODUCER-REQUEST             VALUES '02'.             ENH1243
               88  BPS-REQUEST                  VALUES '03'.             ENH1243
           05  REAL-AMOUNT-PAID                 PIC S9(9)V99 COMP-3.     ENH1267
           05  OTHER-REAL-AMOUNT                PIC S9(9)V99 COMP-3.     ENH1267
           05  DEBIT-CREDIT-AGENT-ID            PIC X(10).               ENH1148
           05  WITHHOLDING-STATE-1              PIC X(03).               ENH1280
           05  WITHHOLDING-STATE-2              PIC X(03).               ENH1280
           05  WITHHOLDING-STATE-3              PIC X(03).               ENH1280
           05  WITHHOLDING-STATE-4              PIC X(03).               ENH1280
           05  WITHHOLDING-STATE-5              PIC X(03).               ENH1280
