000100*& DOS 01
000200*01  SCHEDULED-RECOUP-TRX.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* SPR667 CT07962 6/04  PUT COMP-3 FIELDS UNDER GROUP ITEMS FOR   * REL2.4
000900*                      MID-TIER FUNCTIONALITY                    * REL2.4
000910* PP0810 Z001923 02/08 MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
000920*                      USED AT THE FRONT END                     * PP0810
000930*ENH1033 CT07962 04/10 UNIQUE TRANSACTION IDENTIFIER             * ENH1033
      *ENH1524 Z002139 07/25 ADD ORIG-PROCESS-DT                       * ENH1524
001000*================================================================*
001700     05  COMMON-DATA-AREA.
001800         10  RDW-LENGTH                        PIC S9(04) COMP.
001900         10  FILLER                            PIC  X(02).
002000         10  TRX-COMMON-AREA-KEY.
002100             15  COMPANY-CODE                  PIC  X(03).
002200             15  POLICY-NUMBER                 PIC  X(15).
002600             15  AGENT-ID                      PIC  X(10).
002700             15  AGENT-PROFILE                 PIC  X(03).
002800             15  TRX-CODE                      PIC  X(04).
003200                 88  SCHEDULED-RECOUPMENT            VALUE 'UA  '.
007400             15  EFFECTIVE-DATE.
007500                 20  EFFECTIVE-YYYY            PIC  9(04).
007600                 20  EFFECTIVE-MM              PIC  9(02).
007700                 20  EFFECTIVE-DD              PIC  9(02).
007800             15  EFFECTIVE-DATE-R REDEFINES
007900                 EFFECTIVE-DATE                PIC 9(08).
008000             15  ONLINE-DATE-TIME-STAMP.
008100                 20  DATE-PROCESSED            PIC  9(07) COMP-3.
008200                 20  TIME-PROCESSED            PIC  9(07) COMP-3.
008300             15  GROUP-PROCESS-INDICATOR       PIC  X(01).
008310                 88  CLIENT-LEVEL              VALUE 'C' 'G'.
008311                 88  GROUP-PLAN-LEVEL          VALUE 'G'.
008320                 88  POLICY-LEVEL              VALUE 'P'.
008330             15  FILLER                        PIC  X(10).
008400         10  HEADER-INFO.
008500             15  ORIGINATOR-INFO.
008600                 20  OPER-ID                   PIC  X(04).
008700                 20  TERM-ID                   PIC  X(04).
008800                 20  ORIGINATOR-CODE           PIC  X(08).
008900             15  ONLINE-DELETED-REVISED-IND    PIC  X(01).
009000                 88  DELETED-TRANSACTION       VALUE 'D'.
009100                 88  REVISED-TRANSACTION       VALUE 'R'.
009200             15  SORT-CLASS-CODE               PIC  9(01).
009300             15  SORT-SEQUENCE                 PIC  9(03).
009400             15  SORT-DATE.
009500                 20  SORT-YYYY                 PIC  9(04).
009600                 20  SORT-MM                   PIC  9(02).
009700                 20  SORT-DD                   PIC  9(02).
009800             15  FILE-CODE-X.
009810                 20  FILE-CODE                 PIC S9(5) COMP-3.
009900             15  PROCESS-DATE.
010000                 20  PROCESS-YYYY              PIC  9(04).
010100                 20  PROCESS-MM                PIC  9(02).
010200                 20  PROCESS-DD                PIC  9(02).
010300             15  SYSTEM-SOURCE-CODE            PIC  X(02).
010400                 88  ONLINE-TRX                VALUE 'OL'.
010500                 88  VANTAGE-ONE               VALUE 'V1'.
010600                 88  UNIVERSAL-LIFE            VALUE 'UL'.
010700             15  REVERSAL-CODE                 PIC X(01).
010800                 88  REVERSAL-TRX              VALUE 'R'.
010810                 88  REVERSED-TRX              VALUE 'S'.
010820             15  REVERSAL-DATE.
010830                 20  REVERSAL-YYYY             PIC  9(04).
010840                 20  REVERSAL-MM               PIC  9(02).
010850                 20  REVERSAL-DD               PIC  9(02).
010860             15  REVERSAL-FILE-CODE-X.
010870                 20  REVERSAL-FILE-CODE        PIC S9(5) COMP-3.
010900             15  SOURCE-OF-TRX-CODE            PIC  X.
011000                 88  INTERNAL-REVERSAL         VALUE '1'.
011100                 88  EXTERNAL-TRX              VALUE '2'.
011200                 88  INTERNAL-TRX              VALUE '3'.
011300                 88  REAPPLY-TRX               VALUE '4'.
011310             15  TRX-AMOUNT-X.
011311                 20  TRX-AMOUNT               PIC S9(9)V99 COMP-3.
011320             15  ADMIN-SEQUENCE-NO-X.
011321                 20  ADMIN-SEQUENCE-NO        PIC S9(11) COMP-3.
011330             15  COVERAGE-SEQUENCE-NO         PIC XX.
011340             15  EXPLODE-INDICATOR            PIC X.
011350             15  PRODUCT-CODE                 PIC XX.
011360                 88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3'
011370                                                  'A4'.
011380                 88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
011390                 88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
011400                 88  UL-PRODUCT             VALUE 'U1' 'U2'.
011410                 88  COMMISSION-PRODUCT     VALUE 'C1'.
011420             15  FILLER                       PIC X(5).
011430             15  CLIENT-CONTROL-NUMBER.
011440                 20 SYSTEM-DATE.
011450                    25  SYSTEM-YEAR           PIC 9(2).
011460                    25  SYSTEM-MONTH          PIC 9(2).
011470                    25  SYSTEM-DAY            PIC 9(2).
011480                 20 HOUR-AND-MINUTE           PIC 9(4).
011490                 20 INTERN-EXTERN-IND         PIC X.
011491                    88  EXTERNAL-EXPL-TRX     VALUE 'E'.
011492                    88  INTERNAL-EXPL-TRX     VALUE 'I'.
011493                 20 BATCH-CODE                PIC XX.
011494                    88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
011495                 20  SEQUENCE-NO              PIC 9(5).
011496             15  CLIENT-ID-NUMBER             PIC X(15).
011497             15  ADMN-POST-NUMBER             PIC X(12).
011498*            15  FILLER                       PIC X(55).           PP0810
011499             15  PPLUS-TRX-COMMON-FETCH-DATA.                      PP0810
011500                 20 ORIG-EFFECTIVE-DATE        PIC 9(08).          PP0810
011501                 20 RECORD-TYPE                PIC X(01).          PP0810
011502                 20 ACTION-IND                 PIC X(01).          PP0810
011503                 20 HISTORY-PROCESS-DATE       PIC 9(08).          PP0810
011504*                20 PPLUS-FUTURE-USE           PIC X(37).          PP0810
011505                 20 CONFIRMATION-ID-IND        PIC X(01).          ENH1033
011506                    88  USE-CONFIRMATION-ID    VALUE 'Y'.          ENH1033
011507                 20 CONFIRMATION-ID            PIC X(11).          ENH1033
                       20 ORIGINAL-USER-ID           PIC X(08).          ENH1524
                       20 APPROVAL-IND               PIC X(01).          ENH1524
                          88  APPROVED-TRX           VALUE 'A'.          ENH1524
                          88  PENDING-TRX            VALUE 'P'.          ENH1524
                       20 NUMBER-APPROVERS-NEEDED    PIC X(02).          ENH1524
                       20 PROCESS-IND                PIC X(01).          ENH1524
                          88 PROCESS-PEND-EVENT      VALUE 'Y'.          ENH1524
                          88 NO-PROCESS              VALUE 'N'.          ENH1524
                       20 ORIG-PROCESS-DATE          PIC 9(08).          ENH1524
                       20 ORIG-PROCESS-DATE-X        REDEFINES           ENH1524
                          ORIG-PROCESS-DATE          PIC X(08).          ENH1524
                       20 PPLUS-FUTURE-USE           PIC X(05).          ENH1524
011508*                20 PPLUS-FUTURE-USE           PIC X(25).          ENH1524
011510             15  ERROR-AREA.
011600                 20  ERROR-CODE               PIC  X(04)
011700                                               OCCURS 10 TIMES.
011710
011711
011712         10  FUND-NUMBER                      PIC X(03).
011713         10  FILLER                           PIC X(38).
011714
011715
011720     05  BROKER-DEALER-INFO.
011730         10  TRADE-PARTNER-ID-NUM             PIC X(20).
011740         10  CLEARINGHOUSE-NAME               PIC X(30).
011750         10  TRADE-PARTNER-CTL-NUM            PIC X(30).
011760         10  CLEARINGHOUSE-CTL-NUM            PIC X(30).
011770         10  DISTRIB-CUST-ACCT-NUM            PIC X(30).
011780         10  DISTRIB-TRX-ID-NUM               PIC X(30).
011790         10  APPLICATION-CTL-NUM              PIC X(20).
011791         10  FILLER-FUTURE-USE                PIC X(68).
011800     05  TRANSACTION-INFORMATION.
011810         10  PRODUCER-GROUP-CODE               PIC X(02).
011820         10  LEVEL1-AGENT-ROLE-CODE            PIC X(02).
011821         10  LEVEL1-AGENT-NUMBER.
011822             15  LEVEL1-AGENT-ID               PIC X(10).
011823             15  LEVEL1-AGENT-PROFILE          PIC X(03).
011830         10  TERMINATION-DATE.
011840             15 TERMINATION-YYYY               PIC 9(04).
011850             15 TERMINATION-MM                 PIC 99.
011860             15 TERMINATION-DD                 PIC 99.
011870         10  HIERARCHY-LEVEL                   PIC 99.
011900         10  ADVANCE-TO-DATE.
012000             15  ADVANCE-TO-YYYY               PIC 9(04).
012100             15  ADVANCE-TO-MM                 PIC 9(02).
012200             15  ADVANCE-TO-DD                 PIC 9(02).
012300         10  ADVANCE-EFFECTIVE-DATE.
012400             15  ADVANCE-EFFECTIVE-YYYY        PIC 9(04).
012500             15  ADVANCE-EFFECTIVE-MM          PIC 9(02).
012600             15  ADVANCE-EFFECTIVE-DD          PIC 9(02).
012700         10  LAST-FIN-ACTIVITY-DATE            PIC X(08).
012800     05  FILLER                                PIC X(66).
