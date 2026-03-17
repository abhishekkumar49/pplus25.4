000100*& DOS 01
000200*01  AGENT-HISTORY-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH669 CT04962 2/07  ADD TEMPLATE FUNCTIONALITY; PAY FREQUENCY *
000900* ENH737 CT07962 6/04  DISTRIBUTION TABLES, ADDITIONAL ACCOUNTS  *
001000*                      AND ACCOUNT POSTING PROCESS.              *
001100* ESM061 Z000955 11/04 VESTING AND REVERSION OPTIONS AND RULES   *
001200*                      ENHANCEMENT.                              *
001300* ESM064  Z001575 01/05 COMMISSION EXTRACT                       *
001400* ENH688 KSRINIV 02/05 ASSIGNEE PROCESSING                       *
001410* ESM069 Z001726 11/05   PREMIUM REFUND                          * ESM069
001420* ESM070 Z001726 11/05   COVERAGES VERSUS PHASES                 * ESM070
      * ENH905   2135  2008  ENHANCED LICENSE AND APPOINTMENT          * ENH905
      * ENH1032  7962  2010  LINK TO BONUS CALCS DETAIL                * ENH1032
      * ENH780 CT07962 2010  INCREASE HIERARCHY LEVELS                 * ENH780
      *ENH1146 CT07962 2014  FLEXIBLE COMPENSATION                     * ENH1146
      *ENH1259 Z002135 2016  ADD ORIGINATOR CODE TO AGENT HISTORY      * ENH1259
      *ENH1243 Z002135 2016  PAY ON DEMAND                             * ENH1243
      *ENH1267 Z002595 2016  USABILLTY ENHANCEMENT USER                * ENH1267
      *ENH1152 Z002595 2016  APPROVAL ON USER ENTERED ADJUSTMENT       * ENH1152
      *ENH1275 Z002595 2017  MULTIPLE EFT BANK ACCOUNT                 * ENH1275
      *ENH1148 Z002595 2018  DEBT MANAGEMENT                           * ENH1148
      *ENH1280 Z002621 2018  STATE TAX WITHHOLDING                     * ENH1280
      *ENH1294 Z002622 2019  RELEASE DATE ADDED                        * ENH1294
      *ENH1285 Z002622 2019  ADVANCE BASIS ADDED                       * ENH1285
      *PP8245  Z002622 2020  POD APPLY ADDED                           * PP8245
      *ENH1523  XXXX   07/25 EXPAND ACCOUNT NUMBER TO 20 BYTES         * ENH1523
001500*================================================================*
001600     05  AGENT-HISTORY-KEY.
001700         10  COMPANY-CODE                 PIC X(3).
001800         10  POLICY-NUMBER                PIC X(15).
001900         10  POLICY-FILE-CODE             PIC S9(5) COMP-3.
002000         10  AGENT-ID                     PIC X(10).
002100         10  AGENT-FILE-CODE              PIC S9(9) COMP-3.
002200     05  AGENT-HISTORY-DATA.
002300         10  TRANS-ID                     PIC X(4).
002400             88  ASSET-BASED-COMMISSION       VALUE 'AB'.
002500             88  AS-EARNED-COMMISSION         VALUE 'AE' 'DU'.
002600             88  AGENT-ACCOUNT-ADJUSTMENT     VALUE 'AJ'.
002700             88  ADVANCE-OFFSET               VALUE 'AO'.
002800             88  ADVANCE-RECOUPMENT           VALUE 'AR'.
002900             88  AGENT-ACCOUNT-TRANSFER       VALUE 'AT'.
003000             88  AGENT-ACCOUNT-TRX            VALUE 'AT' 'AJ'.
003100             88  PRODUCER-PRECALC             VALUE 'AU' 'AX'.
003200             88  TAX-KEYCHANGE-TRX            VALUE 'CKCD'.
003300             88  MASS-AGENT-CHGS              VALUE 'CSA '
003400                                                    'CSM '.
003500             88  MASS-AGENT-CHG               VALUE 'CSA '.
003600             88  MASS-SUP-CHG                 VALUE 'CSM '.
003700             88  CHARGEBACK-TRX-TYPE          VALUE 'DE'
003800                                                    'DA'
003900                                                    'LP'
004000                                                    'SV'.
004100             88  COST-OF-INSURANCE            VALUE 'CI'.
004200             88  FULL-ACCELERATION            VALUE 'DA'.
004300             88  DEATH-CLAIM-CHARGEBACK       VALUE 'DE'.
004400             88  DUMP-IN-PAYMENT              VALUE 'DU'.
004500             88  EXPENSE-ALLOWANCE            VALUE 'EX'.
004600             88  INITIAL-PREMIUM-ADVANCE      VALUE 'FA'.
004700             88  FACE-CHANGE-ADJUSTMENT       VALUE 'FC'.
004800             88  ISSUE-ADVANCE                VALUE 'IA'.
004900             88  LAPSE-CHARGEBACK             VALUE 'LP'.
005000             88  ONLINE-ADVANCE               VALUE 'OA'.
005100             88  ONLINE-RECOUPMENT            VALUE 'OR'.
005200             88  DEDUCTION-RECORD             VALUE 'PD'.
005300             88  DEFERRAL-RECORD              VALUE 'PE'.
005400             88  ADVANCE-INTEREST-RECORD      VALUE 'PI'.
005500             88  SEC-ACCOUNT-INTEREST-RECORD  VALUE 'PJ'.
005600             88  DEF-ACCOUNT-INTEREST-RECORD  VALUE 'PK'.
005700             88  PAYOFF-RECORD                VALUE 'PP'.
005800             88  SALARY-RECORD                VALUE 'PS'.
005900             88  RETAINED-COMMISSION          VALUE 'RC'.
006000             88  RETAINED-COMMISSION-OFFSET   VALUE 'RO'.
006100             88  SUBMIT-ADVANCE               VALUE 'SA'.
006200             88  SERVICE-FEE                  VALUE 'SF'.
006300             88  SURRENDER-CHARGEBACK         VALUE 'SV'.
006400*            88  AGENT-CHECK-RECORD           VALUE '99'.         ENH737
006410             88  AGENT-CHECK-RECORD           VALUES '98' '99'.   ENH737
006500             88  REDUCE-PRIMARY-ACCOUNT       VALUES
006600                 'AR' 'PD' 'PE' 'PP' 'PI' 'PJ' 'RO'.
006700             88  CHARGEBACK-TYPE-RECORD       VALUES
006800                 'DE' 'LP' 'SV' 'DA'.
006900             88  ADVANCE-ACTIVITY             VALUES
007000                 'IA' 'SA' 'FA' 'AR' 'AO' 'OA' 'OR'.
007100             88  RETAINED-COMMISSION-TYPE-TRX VALUES
007200                 'RC' 'RO'.
007300             88  CHARGEBACKABLE-TYPE-TRX VALUES
007400                 'AE' 'AO' 'DU' 'EX' 'SF'.
007500             88  PAY-ASSIGNEE-ACCT            VALUE 'PA'.         ENH688
                   88  DEBIT-ADJUSTMENT             VALUE 'PZ'.          ENH1148
                   88  AGENT-WITHHOLDING            VALUE 'PX'.          ENH1280
007600         10  REVERSAL-CODE                PIC X.
007700             88  REVERSAL-TRX             VALUE 'R'.
007800             88  REVERSED-TRX             VALUE 'S'.
007900         10  REVERSAL-DATE.
008000             15  REVERSAL-YYYY            PIC 9(4).
008100             15  REVERSAL-MM              PIC 99.
008200             15  REVERSAL-DD              PIC 99.
008300         10  REVERSAL-DATE-R              REDEFINES
008400             REVERSAL-DATE                PIC 9(8).
008500         10  EFFECTIVE-DATE.
008600             15  EFFECTIVE-YYYY           PIC 9(4).
008700             15  EFFECTIVE-MM             PIC 99.
008800             15  EFFECTIVE-DD             PIC 99.
008900         10  EFFECTIVE-DATE-R             REDEFINES
009000             EFFECTIVE-DATE               PIC 9(8).
009100         10  PROCESS-DATE.
009200             15  PROCESS-YYYY             PIC 9(4).
009300             15  PROCESS-MM               PIC 99.
009400             15  PROCESS-DD               PIC 99.
009500         10  PROCESS-DATE-R               REDEFINES
009600             PROCESS-DATE                 PIC 9(8).
009700         10  PAID-AGENT-LEVEL             PIC 99.
009800             88  WRITING-AGENT            VALUE 01.
009900             88  HOME-OFFICE-LEVEL        VALUE 20.
010000         10  COVERAGE-SEQUENCE-NO         PIC XX.
010100         10  PRODUCER-GROUP-CODE          PIC XX.
010200         10  PAY-INDICATOR                PIC X.
010300             88  RECORD-PAID              VALUE 'Y'.
                   88  LAP-PAYEVT-VAL-FAILURE   VALUE 'H'.               ENH905
                   88  PAY-PURGED-FOR-THIS-HISTORY    VALUE 'X'.         ENH905
010400         10  UNDO-REDO-INDICATOR          PIC X.
010500             88  UNDO-REDO-TRX            VALUE 'Y'.
010600         10  WRITING-AGENT-NUMBER.
010700             15  WRITING-AGENT-ID         PIC X(10).
010800             15  WRITING-AGENT-PROFILE    PIC X(03).
010900         10  AGENT-NUMBER-EARNED          PIC X(13).
011000         10  PAY-DESCRIPTION-CODE         PIC XX.
011100         10  ADVANCE-PLAN-CODE            PIC X(6).
011200         10  COVERAGE-PLAN-CODE           PIC X(6).
011300         10  A-PLAN-CODE                  REDEFINES
011400             COVERAGE-PLAN-CODE.
011500             15  A-PRODUCT-CODE           PIC X(02).
011600             15  A-SERIES-CODE            PIC X(02).
011700             15  A-CLASS-CODE             PIC X(02).
011800         10  BASIS-AMOUNT                 PIC S9(9)V99 COMP-3.
011900         10  ORIGINAL-TRX-CODE            PIC X(4).
012000         10  DURATION                     PIC 99.
012100             88  FIRST-YEAR               VALUE 01.
012200             88  RENEWAL-YEAR             VALUE 02 THRU 99.
012300         10  RETAINED-AMOUNT-OFFSET       PIC S9(9)V99 COMP-3.
012400         10  COMMISSION-CALC-RULE         PIC X.
012500         10  COMMISSION-PERCENT-SPLIT PIC S9(3)V99 COMP-3.
012600         10  COMMISSION-PERCENT-SPLIT-ALFA REDEFINES
012700             COMMISSION-PERCENT-SPLIT     PIC X(3).
012800         10  COMMISSION-SOURCE            PIC X.
012900         10  COMMISSION-METHOD            PIC X.
013000         10  PCT-PAID                     PIC S9(3)V99 COMP-3.
013100         10  PCT-PAID-10     REDEFINES PCT-PAID
013200                                          PIC S9(2)V9(3) COMP-3.
013300         10  NUM-MONTHS-PAID REDEFINES PCT-PAID
013400                                          PIC 999.
013500         10  PCT-MON-USE-CODE             PIC X.
013600         10  PREMIUM-AMOUNT               PIC S9(9)V99 COMP-3.
013700         10  PAYMENT-SOURCE               PIC XX.
013800             88  NON-COMMISSION-EARNINGS      VALUE '01'.
013900             88  SALARY-EARNINGS              VALUE '02'.
014000             88  EXPENSE-REIMBURSEMENTS       VALUE '03'.
014100             88  ADVANCE-INTEREST-CHARGES     VALUE '05'.
014200             88  SECONDARY-1-INTEREST-CHARGES VALUE '06'.
014300             88  SECONDARY-2-INTEREST-CHARGES VALUE '07'.
014400             88  UNRECOGNIZED-INTEREST        VALUE '08'.
014500             88  MISC-NON-TAXABLE-EARNINGS    VALUE '09'.
014600             88  TOTAL-MISC-DEDUCTIONS        VALUE '10'.
014700             88  LEVEL-1-FIRST-YEAR           VALUE '11'.
014800             88  OVERWRITE-FIRST-YEAR         VALUE '12'.
014900             88  LEVEL-1-RENEWALS             VALUE '13'.
015000             88  OVERWRITE-RENEWALS           VALUE '14'.
015100             88  LEVEL-1-ASSET-BASED          VALUE '15'.
015200             88  OVERWRITE-ASSET-BASED        VALUE '16'.
015300             88  LEVEL-1-COST-OF-INSURANCE    VALUE '17'.
015400             88  OVERWRITE-COST-OF-INSURANCE  VALUE '18'.
015500             88  LEVEL-1-SERVICE-FEE          VALUE '19'.
015600             88  OVERWRITE-SERVICE-FEE        VALUE '20'.
015700             88  LEVEL-1-EXPENSE-ALLOWANCE    VALUE '21'.
015800             88  OVERWRITE-EXPENSE-ALLOWANCE  VALUE '22'.
015900             88  BUSINESS-LEVEL-SOURCE VALUES '11' THRU '22'.
016000         10  COMMISSION-RATE              PIC S9(6)V9(5) COMP-3.
016100         10  COMMISSION-RATE-X100 REDEFINES
016200             COMMISSION-RATE              PIC S9(8)V9(3) COMP-3.
016300         10  COMMISSION-RATE-ALFA REDEFINES
016400             COMMISSION-RATE              PIC X(6).
016500         10  ENTRY-DEF-CODE               PIC X.
016600             88  PERCENTAGE-BASIS        VALUE 'P'.
016700             88  AMOUNT-PER-BASIS        VALUE 'A'.
016800             88  PAY-FLAT-AMOUNT         VALUE 'F'.
016900             88  ABC-BASIS-POINTS        VALUE 'B'.
017000         10  AMOUNT-PAID                  PIC S9(9)V99 COMP-3.
017100         10  REVERT-CODE                  PIC X.
017200         10  PAYMENT-ACCOUNT              PIC XX.
017300             88  PRIMARY-ACCOUNT          VALUE 'PR'.
017400             88  SECONDARY-1-ACCOUNT      VALUE 'S1'.
017500             88  SECONDARY-2-ACCOUNT      VALUE 'S2'.
017600             88  DEFERRED-ACCOUNT         VALUE 'DE'.
017700             88  ADVANCE-ACCOUNT          VALUE 'AD'.
017800             88  RETAINED-ACCOUNT         VALUE 'RE'.
017900             88  ASSIGNEE-ACCOUNT         VALUE 'AS'.             ENH688
018000         10  PAID-AGENT-ROLE-CODE         PIC X(2).
018100         10  NEW-AGENT-ROLE-CODE REDEFINES
018200             PAID-AGENT-ROLE-CODE         PIC X(2).
018300         10  PAID-AGENT-PROFILE           PIC X(3).
018400         10  NEW-AGENT-PROFILE  REDEFINES
018500             PAID-AGENT-PROFILE           PIC X(3).
018600         10  PAY-SUBORDINATE-AGENT        PIC X(13).
018700         10  OLD-KEYCHANGE-INFO  REDEFINES
018800             PAY-SUBORDINATE-AGENT.
018900             15  OLD-AGENT-ID             PIC X(10).
019000             15  OLD-AGENT-PROFILE        PIC X(03).
019100         10  PAY-SUBORDINATE-LEVEL        PIC 99.
019200         10  REFERRAL-FEE-IND             PIC X(1).
019300             88  REFERRAL-FEE               VALUE 'Y'.
019400         10  HOLD-CODE                    PIC X(1).
019500             88  MEMO-ENTRIES-ONLY          VALUE '2'.
019600         10  RECOUPMENT-DATE.
019700             15  RECOUPMENT-DATE-YYYY     PIC X(04).
019800             15  RECOUPMENT-DATE-MM       PIC X(02).
019900             15  RECOUPMENT-DATE-DD       PIC X(02).
020000         10  RECOUPMENT-DATE-R            REDEFINES
020100             RECOUPMENT-DATE              PIC X(08).
020200         10  SURRENDERED-COMMISSIONS      PIC S9(9)V99 COMP-3.
020300         10  ACCTG-GENERATION-IND         PIC X.
020400             88  NON-JOURNALIZED-ENTRY    VALUE 'Y' ' '.
020500             88  JOURNALIZED-ENTRY        VALUE 'N'.
020600         10  MISCELLANEOUS-INFO.
020700             15  DEDUCTION-OCCURRENCE      PIC 99.
020800             15  PAYOFF-OCCURRENCE REDEFINES DEDUCTION-OCCURRENCE
020900                                           PIC 99.
021000             15  MISCELLANEOUS-DESCRIPTION PIC X(40).
021100*            15  ACCOUNT-NUMBER            PIC X(11).             ENH1523
                   15  ACCOUNT-NUMBER            PIC X(20).             ENH1523                                                                
021200             15  CHECK-DATE                PIC 9(8).
021300             15  CHECK-NUMBER              PIC 9(6).
021400             15  DEBIT-CREDIT-CODE         PIC X.
021500                 88  DEBIT-ACCOUNT         VALUE 'D'.
021600                 88  CREDIT-ACCOUNT        VALUE 'C'.
021700         10  ADVANCE-INFO.
021800             15  INITIAL-ADVANCE-AMOUNT    PIC S9(9)V99 COMP-3.
021900             15  OFFSET-RECOUP-TOTAL       PIC S9(9)V99 COMP-3.
022000             15  SCHEDULED-RECOUPMENT-DATE PIC X(8).
022100             15  ADVANCE-TO-DATE           PIC X(8).
022200             15  USER-AREA-1               PIC X(60).
022300             15  FILLER                    PIC X(75).
022400             15  ADVANCE-EFFECTIVE-DATE    PIC X(8).
022500         10  EXPENSE-ALLOWANCE-CALC-RULE   PIC X.
022600             88  COMMISSION-BASIS          VALUE 'C'.
022700             88  ERA-NOT-APPLICABLE        VALUE 'N'.
022800             88  PREMIUM-BASIS             VALUE 'P'.
022900             88  ERA-APPLICABLE            VALUE 'C' 'P'.
023000         10  FUND-NUMBER                   PIC X(03).
023100         10  PRODUCTION-PERCENT-SPLIT      PIC S9(3)V99 COMP-3.
023200         10  PRODUCTION-PERCENT-SPLIT-ALFA REDEFINES
023300             PRODUCTION-PERCENT-SPLIT      PIC X(3).
023400         10  FILLER                        PIC X(45).
023500         10  ABC-VALUATION-METHOD          PIC X.
023600         10  PAYMENT-FILE-CODE             PIC S9(5)    COMP-3.
023700         10  PAYMENT-EFFECTIVE-DATE        PIC X(8).
023800     05  BROKER-DEALER-INFO.
023900         10  TRADE-PARTNER-ID-NUM          PIC X(20).
024000         10  CLEARINGHOUSE-NAME            PIC X(30).
024100         10  TRADE-PARTNER-CTL-NUM         PIC X(30).
024200         10  CLEARINGHOUSE-CTL-NUM         PIC X(30).
024300         10  DISTRIB-CUST-ACCT-NUM         PIC X(30).
024400         10  DISTRIB-TRX-ID-NUM            PIC X(30).
024500         10  APPLICATION-CTL-NUM           PIC X(20).
024600         10  FILLER-FUTURE-USE             PIC X(68).
024700         10  FILLER                       PIC X(4).
024800     05  ADDITIONAL-INFO.
024900         10  PLAN-EFFECTIVE-DATE.
025000             15  PLAN-EFFECTIVE-YYYY      PIC X(04).
025100             15  PLAN-EFFECTIVE-MM        PIC X(02).
025200             15  PLAN-EFFECTIVE-DD        PIC X(02).
025300         10  PLAN-EFFECTIVE-DATE-R REDEFINES
025400             PLAN-EFFECTIVE-DATE          PIC 9(08).
025500         10  UNDERWRITING-ACCEPT-DATE.
025600             15  UNDERWRITING-ACCEPT-YYYY PIC X(04).
025700             15  UNDERWRITING-ACCEPT-MM   PIC X(02).
025800             15  UNDERWRITING-ACCEPT-DD   PIC X(02).
025900         10  UNDERWRITING-ACCEPT-DATE-R REDEFINES
026000             UNDERWRITING-ACCEPT-DATE     PIC 9(08).
026100         10  PLAN-NAME                    PIC X(80).
026200         10  PLAN-STATE-CODE              PIC X(03).
026300         10  COMM-OPTION-CODE             PIC X(04).
026400         10  BANDED-TOT-PREM              PIC S9(9)V99 COMP-3.
026500         10  ADMN-CLASS-CODE              PIC X(02).
026600         10  ADMN-POST-NUMBER             PIC X(12).
026700         10  REGION-NUMBER                PIC X(05).
026800         10  WACC-INDICATOR               PIC X(01).
026900         10  CONTRACT-TYPE                PIC X(06).
027000         10  BILLING-INDICATOR            PIC X(1).
027100             88  BILLED                   VALUE 'Y'.
027200             88  NOT-BILLED               VALUE 'N'.
027300         10  BILLING-CLIENT-NUM           PIC X(15).
027400         10  FICA-IND                     PIC X.
027500             88  VALID-FICA-IND           VALUE 'N' 'Y'.
027600         10  TRANSL-NUMBER                PIC X(10).
027700         10  PLAN-ID                      PIC X(15).
027800         10  PLAN-FIRST-PREM-DT.
027900             15  PLAN-FIRST-PREM-YYYY     PIC X(04).
028000             15  PLAN-FIRST-PREM-MM       PIC X(02).
028100             15  PLAN-FIRST-PREM-DD       PIC X(02).
028200         10  PLAN-FIRST-PREM-DT-R     REDEFINES
028300             PLAN-FIRST-PREM-DT           PIC 9(08).
028400         10  TEN35-IND                    PIC X.
028500         10  PRODUCT-TYPE                 PIC X(10).              ENH669
028600         10  POSITION-TYPE-IND            PIC X(02).              ENH669
028700             88  COURTESY-CALC-ONLY      VALUE '01'.              ENH669
028800         10  POSITION-TYPE-IND-NUM REDEFINES                      ENH669
028900             POSITION-TYPE-IND            PIC 9(02).              ENH669
029000         10  DETAIL-COMPENSATION-ELEMENT  PIC X(06).              ENH737
029100         10  DETAIL-COMP-ELEMENT-SHRT-DESC                        ENH737
029200                                          PIC X(06).              ENH737
029300         10  VESTING-PERCENT              PIC S9(08)V9(03) COMP-3.ESM061
029400         10  RECEIVER-ID                  PIC X(10).              ESM064
029500         10  ASSIGNEE-TAX-ID.                                     ENH688
029600             15  ASSIGNEE-TAX-NUMBER      PIC X(15).              ENH688
029700             15  ASSIGNEE-SUFFIX          PIC X.                  ENH688
029800         10  DECREASE-TAX-INC             PIC X.                  ENH688
029900             88 DECR-TAXABLE-INCOME-YES   VALUE 'Y'.              ENH688
030000             88 DECR-TAXABLE-INCOME-NO    VALUE 'N'.              ENH688
030100             88 DECR-TAXABLE-INCOME-NA    VALUE SPACE.            ENH688
030200         10  CONTRA-PREMIUM-IND           PIC X(01).               ESM069
030300             88 CONTRA-PREMIUM            VALUE 'Y'.               ESM069
030400         10  COMM-RTE-VAR-CDE-A           PIC X(02).               ESM070
030500         10  COMM-RTE-VAR-CDE-B           PIC X(02).               ESM070
030600         10  COMM-RTE-VAR-CDE-C           PIC X(02).               ESM070
               10  BONUS-PLAN-ID                PIC X(08).               ENH1032
               10  CAJX-BUNDLE-TIME-STAMP       PIC X(17).               ENH1032
               10  SKIP-CALCULATIONS-IND        PIC X(01).               ENH780
                   88  CALCULATIONS-SKIPPED-THIS-LVL                     ENH780
                                                VALUE 'Y'.               ENH780
               10  FLEX-COMP-PCT-SPLIT          PIC S9(3)V9(4) COMP-3.   ENH1146
               10  FLEX-COMP-PCT-SPLIT-ALFA REDEFINES                    ENH1146
                   FLEX-COMP-PCT-SPLIT          PIC X(4).                ENH1146
               10  ORIGINATOR-CODE              PIC X(8).                ENH1259
               10  REASON-CODE                  PIC X(02).               ENH1243
                   88 PAY-ON-DEMAND             VALUE '01'.              ENH1243
                   88 PRODUCER-REQUEST          VALUE '02'.              ENH1243
                   88 BPS-REQUEST               VALUE '03'.              ENH1243
               10  ADJ-EARNINGS-IND             PIC X(1).                ENH1267
                   88  VALID-ADJ-EARNINGS-IND   VALUE 'Y'                ENH1267
                                                      'N'.               ENH1267
                   88  ADJ-EARNINGS             VALUE 'Y'.               ENH1267
                   88  BYPASS-ADJ-EARNINGS      VALUE 'N'.               ENH1267
               10  BUSINESS-CODE                PIC X(02).               ENH1267
               10  INSURED-LAST-NAME            PIC X(35).               ENH1267
               10  ISSUE-STATE                  PIC XXX.                 ENH1267
               10  LINE-OF-BUSINESS-CODE        PIC X(03).               ENH1267
               10  MARKET-GROUP-CODE            PIC X(5).                ENH1267
               10  MEMO-CODE                    PIC X(2).                ENH1267
               10  POLICY-EFFECTIVE-DATE.                                ENH1267
                   15  POLICY-EFFECTIVE-YYYY    PIC 9(4).                ENH1267
                   15  POLICY-EFFECTIVE-MM      PIC 99.                  ENH1267
                   15  POLICY-EFFECTIVE-DD      PIC 99.                  ENH1267
               10  POLICY-EFFECTIVE-DATE-R      REDEFINES                ENH1267
                   POLICY-EFFECTIVE-DATE        PIC 9(8).                ENH1267
               10  PREMIUM-CATEGORY             PIC X.                   ENH1267
               10  PRODUCT-CODE                 PIC X(02).               ENH1267
               10  SOURCE-CODE                  PIC X(2).                ENH1267
               10  SOURCE-SYSTEM-CODE           PIC X(2).                ENH1267
                   88  PPLUS-CALCS              VALUE 'PC'.              ENH1267
                   88  PPLUS-ACCT-ADJUSTMENT    VALUE 'PA'.              ENH1267
                   88  EXTERNAL-PAY-PROCESS     VALUE 'XP'.              ENH1267
               10  STATUTORY-COMPANY-CODE       PIC X(3).                ENH1267
               10  UPDATE-CHECK-AMT-IND         PIC X.                   ENH1267
                   88 VALID-UPDATE-CHECK-AMT-IND    VALUE 'N' 'Y'.       ENH1267
                   88 UPDATE-CHECK-AMT              VALUE 'Y'.           ENH1267
                   88 BYPASS-UPDATE-CHECK-AMT       VALUE 'N'.           ENH1267
               10  REAL-AMOUNT-PAID             PIC S9(9)V99 COMP-3.     ENH1267
               10  OTHER-REAL-AMOUNT            PIC S9(9)V99 COMP-3.     ENH1267
               10  REPORT-TO-STMNT              PIC X(1).                P2236
               10  ORIGINAL-USER-ID             PIC X(08).               ENH1152
               10  APPROVER-AREA   OCCURS  10 TIMES.                     ENH1152
                   15 APPROVER-USER-ID          PIC X(8).                ENH1152
                   15 APPROVAL-DATE             PIC X(8).                ENH1152
               10  EFT-ACCOUNT-TYPE             PIC X(1).                ENH1275
               10  TRANS-ROUTE-NUM              PIC X(9).                ENH1275
               10  ACCOUNT-NUM                  PIC X(68).               ENH1275
               10  DEBIT-CREDIT-AGENT-ID        PIC X(10).               ENH1148
               10  WITHHOLDING-STATE-1          PIC X(03).               ENH1280
               10  WITHHOLDING-STATE-2          PIC X(03).               ENH1280
               10  WITHHOLDING-STATE-3          PIC X(03).               ENH1280
               10  WITHHOLDING-STATE-4          PIC X(03).               ENH1280
               10  WITHHOLDING-STATE-5          PIC X(03).               ENH1280
               10  DISTRIBUTION-IND             PIC X(01).               ENH1294
               10  RELEASE-DATE.                                         ENH1294
                   15  RELEASE-YYYY             PIC 9(4).                ENH1294
                   15  RELEASE-MM               PIC 99.                  ENH1294
                   15  RELEASE-DD               PIC 99.                  ENH1294
               10  RELEASE-DATE-R               REDEFINES                ENH1294
                   RELEASE-DATE                 PIC 9(8).                ENH1294
               10  ADVANCE-BASIS                PIC X(1).                ENH1285
               10  POD-APPLY                    PIC X(1).                PP8245
