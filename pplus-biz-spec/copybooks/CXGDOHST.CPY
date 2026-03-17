000100*& DOS 01
000200*01  ONLINE-HISTORY-MAINT-AREA.
000300******************************************************************
000400*         MODIFICATIONS - LINCOLN-PPLUS UPGRADE                  *
000500******************************************************************
000600*  ENH #   YEAR      NAME       ENHANCEMENT DESCRIPTION          *
000700* -------- --------- ------- ------------------------------------*
000701* ENH1143  2013      CT07962 PRODUCT TRAINING VALIDATION         * ENH1143
000702*PPLUS-2391 2013     Z002135 INCREASE RETURNED ROWS TO 200       * P2391
000703* PPLUS-6  2013      CT07962 CREATE ONLINE MAINTENANCE HISTORY   * P6
000704*                            FOR OVERLOOKED MAINTENANCE EVENTS   * P6
000705*                            (DISTRIBUTION AND PRDOUCER FINANCIAL* P6
000706*                            ACCT RECORDS) THAT ARE SUPPORTED    * P6
000707*                            THROUGH JDBC                        * P6
000708* ENH1146  2014      CT07962 FLEXIBLE COMPENSATION               * ENH1146
000709*PPLUS-431 11/25/2015 2135   ADDED THE KEY CHANGE VALUE          * P431
000710*                            FOR ONBORADING BACKGROUND           * P431
000711*                            CHECK PROCESS                       * P431
000712* ENH1260  2016      Z007962 EXPANDED NAME FUNCTIONALITY         * ENH1260
000713* ENH1267  2016      Z002135 USABILITY ENHANCEMENT - POLICY      * ENH1267
000714*                            NON-FINANCIAL ENHACEMENT            * ENH1267
000715* ENH1275  2017      Z002595 ENABLE MULTIPLE EFT ALLOCATION      * ENH1275
000716*                            FOR PRODUCER                        * ENH1275
000720* ENH1351  2023      Z002138 OFFICE LEVEL NON FINANCIAL HISTORY  *
000730*                            DISPLAY                             *
000800******************************************************************
000900     05 NUMBER-OF-OCCURRENCES            PIC 999.
001000*    05 ONL-MAINT-HIST-OCCURS-DATA OCCURS 30 TIMES.                P2391
001010     05 ONL-MAINT-HIST-OCCURS-DATA OCCURS 200 TIMES.               P2391
001100        10 KEY-INFORMATION.
001200           15  COMPANY-CODE              PIC X(3).
001210           15  POLICY-NUMBER             PIC X(15).                ENH1267
001300           15  AGENT-ID                  PIC X(10).
001400           15  AGENCY-NUMBER             PIC X(6).                 ENH1351
001500           15  HIST-REC-TYPE             PIC X(5).
001600           15  PROCESSED-DTE             PIC 9(8).
001700           15  FIELD-LABEL               PIC X(5).
001800           15  ORIGINATOR-CODE           PIC X(8).
001900        10 VARIABLE-KEY-INFORMATION.
002000           15  STAT-COMPANY-CODE         PIC X(3).
002100           15  AGENT-PROFILE             PIC X(3).
002200           15  HIERARCHY-LEVEL           PIC 9(2).
002300           15  START-DTE                 PIC 9(8).
002400           15  END-DTE                   PIC 9(8).
002500           15  PROCESSED-TIME            PIC 9(8).
002600           15  EFFECTIVE-DTE             PIC 9(8).
002700           15  NOTE-TYPE                 PIC X(4).
002800           15  CONTRACT-TYPE-CODE        PIC X(6).
002900           15  PAYEE-NAME                PIC X(80).
003000           15  COMMUNICATION-TYPE        PIC X(2).
003100           15  CLEARINGHOUSE-NAME        PIC X(30).
003200           15  ACHIEVEMENT-CODE          PIC X(2).
003210           15  SECONDARY-ACCOUNT-NUMBER  PIC 9(2).
003300           15  ADDRESS-TYPE              PIC 9(2).
003310           15  NAME-TYPE                 PIC 9(2).                 ENH1260
003400           15  DEDUCTION-TYPE            PIC X(2).
003500           15  STATE-CODE                PIC X(3).
003600           15  LICENSE-TYPE              PIC X.
003700           15  LLOA-CODE                 PIC X(3).
003800           15  APPOINTMENT-TYPE          PIC X.
003900           15  ALOA-CODE                 PIC X(3).
004000           15  COUNTY-CODE               PIC X(6).
004100           15  PRODUCT-TRAINING          PIC X(6).
004110           15  PRODUCT-LINE              PIC X(2).                 ENH1143
004200           15  FINRA-SERIES-CODE         PIC 9(2).
004300           15  GOAL-TYPE                 PIC X(10).
004400           15  GOAL-LEVEL                PIC X(2).
004500           15  COVERAGE-PLAN-CODE        PIC X(6).
004510           15  EFT-PRIORITY-NUMBER       PIC 9(2).                 ENH1275
004520           15  PRODUCT-GROUPING          PIC X(2).                 ENH1146
004530           15  DISTRIBUTION-TBL-ID       PIC X(3).                 P6
004540           15  AGENT-ACCOUNT-ID          PIC X(6).                 P6
004550           15  REQUEST-TYPE              PIC X.                    P431
004560           15  PRODUCER-GRP-CODE         PIC X(2).                 ENH1267
004570           15  LVL1-AGENT-ROLE-CD        PIC X(2).                 ENH1267
004580           15  LVL1-AGENT-ID             PIC X(10).                ENH1267
004590           15  LVL1-AGENT-PRO            PIC X(3).                 ENH1267
004600           15  MORE-INDICATOR            PIC X.
004700        10 HIST-DATA.
004800           15  OLD-DATA                  PIC X(950).
004900           15  NEW-DATA                  PIC X(950).
005000        10 TIME-STAMP                    PIC X(26).
