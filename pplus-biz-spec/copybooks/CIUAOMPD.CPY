000100*& DOS 01
000200*01  AGENT-MASS-BAL-ADJ-TRANS.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH829 CT07962 04/10 MASS TERMINATION                          *
000810*ENH1033 CT07962 04/10 UNIQUE TRANSACTION IDENTIFIER             * ENH1033
000820*P2447   Z002595 02/17 APPROVAL AND ORIGINATOR CODE FOR TRX      * P2447
000830*                      WHICH NOT PART OF ENH1152                 * P2447
000840*ENH1282 Z02266  05/18 DTRX/RTRX NOLMALIZATION                   * ENH1282
      *ENH1524 Z002139 07/25 ADD ORIG-PROCESS-DT                       * ENH1524
001000*================================================================*
001200     05  COMMON-DATA-AREA.
001300         10  RDW-LENGTH                        PIC S9(04) COMP.
001400         10  FILLER                            PIC  X(02).
001500         10  TRX-COMMON-AREA-KEY.
001600             15  COMPANY-CODE                  PIC  X(03).
001700             15  POLICY-NUMBER                 PIC  X(15).
001800             15  AGENT-ID                      PIC  X(10).
001900             15  AGENT-PROFILE                 PIC  X(03).
002000             15  TRX-CODE                      PIC  X(04).
002100                 88  MASS-POLICY-ADJUSTMENT          VALUE 'MCPD'.
002200             15  EFFECTIVE-DATE.
002300                 20  EFFECTIVE-YYYY            PIC  9(04).
002400                 20  EFFECTIVE-MM              PIC  9(02).
002500                 20  EFFECTIVE-DD              PIC  9(02).
002510             15  EFFECTIVE-DATE-R REDEFINES                        ENH1282
002520                 EFFECTIVE-DATE            PIC  9(08).             ENH1282
002600             15  ONLINE-DATE-TIME-STAMP.
002700                 20  DATE-PROCESSED            PIC  9(07) COMP-3.
002800                 20  TIME-PROCESSED            PIC  9(07) COMP-3.
002900             15  GROUP-PROCESS-INDICATOR       PIC  X(01).
002910                 88  CLIENT-LEVEL              VALUE 'C' 'G'.
002911                 88  GROUP-PLAN-LEVEL          VALUE 'G'.
002920                 88  POLICY-LEVEL              VALUE 'P'.
002930             15  FILLER                        PIC  X(10).
003000         10  HEADER-INFO.
003100             15  ORIGINATOR-INFO.
003200                 20  OPER-ID                   PIC  X(04).
003300                 20  TERM-ID                   PIC  X(04).
003400                 20  ORIGINATOR-CODE           PIC  X(08).
003500             15  ONLINE-DELETED-REVISED-IND    PIC  X(01).
003600                 88  DELETED-TRANSACTION  VALUE 'D'.
003700                 88  REVISED-TRANSACTION  VALUE 'R'.
003800             15  SORT-CLASS-CODE               PIC  9(01).
003900             15  SORT-SEQUENCE                 PIC  9(03).
004000             15  SORT-DATE.
004100                 20  SORT-YYYY                 PIC  9(04).
004200                 20  SORT-MM                   PIC  9(02).
004300                 20  SORT-DD                   PIC  9(02).
004400             15  FILE-CODE-X.
004410                 20  FILE-CODE                 PIC S9(5) COMP-3.
004500             15  PROCESS-DATE.
004600                 20  PROCESS-YYYY              PIC  9(04).
004700                 20  PROCESS-MM                PIC  9(02).
004800                 20  PROCESS-DD                PIC  9(02).
004900             15  SYSTEM-SOURCE-CODE            PIC  X(02).
005000                 88  ONLINE-TRX           VALUE 'OL'.
005100             15  REVERSAL-CODE                 PIC X(01).
005200                 88  REVERSAL-TRX         VALUE 'R'.
005300             15  REVERSAL-DATE.
005400                 20  REVERSAL-YYYY             PIC  9(04).
005500                 20  REVERSAL-MM               PIC  9(02).
005600                 20  REVERSAL-DD               PIC  9(02).
005700             15  REVERSAL-FILE-CODE-X.
005710                 20  REVERSAL-FILE-CODE        PIC S9(5) COMP-3.
005800             15  SOURCE-OF-TRX-CODE            PIC  X.
005900                 88  INTERNAL-REVERSAL    VALUE '1'.
006000                 88  EXTERNAL-TRX         VALUE '2'.
006100                 88  INTERNAL-TRX         VALUE '3'.
006200                 88  REAPPLY-TRX          VALUE '4'.
006300             15  TRX-AMOUNT-X.
006310                 20  TRX-AMOUNT               PIC S9(9)V99 COMP-3.
006400             15  ADMIN-SEQUENCE-NO-X.
006410                 20  ADMIN-SEQUENCE-NO         PIC S9(11) COMP-3.
006500             15  COVERAGE-SEQUENCE-NO          PIC XX.
006600             15  EXPLODE-INDICATOR             PIC X.
006700             15  PRODUCT-CODE                  PIC XX.
006701                 88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3'
006702                                                  'A4'.
006703                 88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
006704                 88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
006705                 88  UL-PRODUCT             VALUE 'U1' 'U2'.
006706                 88  COMMISSION-PRODUCT     VALUE 'C1'.
006707             15  FILLER                        PIC X(5).
006710             15  CLIENT-CONTROL-NUMBER.
006720                 20 SYSTEM-DATE.
006730                    25  SYSTEM-YEAR            PIC 9(2).
006740                    25  SYSTEM-MONTH           PIC 9(2).
006750                    25  SYSTEM-DAY             PIC 9(2).
006760                 20 HOUR-AND-MINUTE            PIC 9(4).
006770                 20 INTERN-EXTERN-IND          PIC X.
006780                    88  EXTERNAL-EXPL-TRX      VALUE 'E'.
006790                    88  INTERNAL-EXPL-TRX      VALUE 'I'.
006791                 20 BATCH-CODE                 PIC XX.
006792                    88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
006793                 20  SEQUENCE-NO                PIC 9(5).
006794             15  CLIENT-ID-NUMBER               PIC X(15).
006795             15  ADMN-POST-NUMBER              PIC X(12).
006796*            15  FILLER                        PIC X(55).          PP0810
006797             15  PPLUS-TRX-COMMON-FETCH-DATA.                      PP0810
006798                 20 ORIG-EFFECTIVE-DATE        PIC 9(08).          PP0810
006799                 20 RECORD-TYPE                PIC X(01).          PP0810
006800                 20 ACTION-IND                 PIC X(01).          PP0810
006801                 20 HISTORY-PROCESS-DATE       PIC 9(08).          PP0810
006802*                20 PPLUS-FUTURE-USE           PIC X(37).          PP0810
006803                 20 CONFIRMATION-ID-IND        PIC X(01).          ENH1033
006804                    88  USE-CONFIRMATION-ID    VALUE 'Y'.          ENH1033
006805                 20 CONFIRMATION-ID            PIC X(11).          ENH1033
006806*                20 PPLUS-FUTURE-USE           PIC X(25).          P2447
006807                 20 ORIGINAL-USER-ID           PIC X(08).          P2447
006808                 20 APPROVAL-IND               PIC X(01).          P2447
006809                   88  APPROVED-TRX            VALUE 'A'.          P2447
006810                   88  PENDING-TRX             VALUE 'P'.          P2447
006811                 20 NUMBER-APPROVERS-NEEDED    PIC X(02).          P2447
                       20 PROCESS-IND                PIC X(01).          ENH1524
                          88 PROCESS-PEND-EVENT      VALUE 'Y'.          ENH1524
                          88 NO-PROCESS              VALUE 'N'.          ENH1524
                       20 ORIG-PROCESS-DATE          PIC 9(08).          ENH1524
                       20 ORIG-PROCESS-DATE-X        REDEFINES           ENH1524
                          ORIG-PROCESS-DATE          PIC X(08).          ENH1524
                       20 PPLUS-FUTURE-USE           PIC X(05).          ENH1524
006812*                20 PPLUS-FUTURE-USE           PIC X(14).          ENH1524
006813             15  ERROR-AREA.
006900                 20  ERROR-CODE                PIC  X(04)
007000                                               OCCURS 10 TIMES.
007010
007011
007012         10  FUND-NUMBER                       PIC X(03).
007013         10  FILLER                            PIC X(38).
007014
007015
007020     05  BROKER-DEALER-INFO.
007030         10  TRADE-PARTNER-ID-NUM              PIC X(20).
007040         10  CLEARINGHOUSE-NAME                PIC X(30).
007050         10  TRADE-PARTNER-CTL-NUM             PIC X(30).
007060         10  CLEARINGHOUSE-CTL-NUM             PIC X(30).
007070         10  DISTRIB-CUST-ACCT-NUM             PIC X(30).
007080         10  DISTRIB-TRX-ID-NUM                PIC X(30).
007090         10  APPLICATION-CTL-NUM               PIC X(20).
007091         10  FILLER-FUTURE-USE                 PIC X(68).
007100     05  TRANSACTION-INFORMATION.
009040         10  PROCESS-DATE.
009050             15  PROCESS-YYYY                  PIC 9(04).
009060             15  PROCESS-MM                    PIC 9(02).
009070             15  PROCESS-DD                    PIC 9(02).
009080         10  MCPD-COUNTER                      PIC 9(04).
009200         10  FILLER                            PIC X(100).
