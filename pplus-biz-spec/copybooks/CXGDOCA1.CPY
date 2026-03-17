000100*& DOS 01
000200*01  ACR-ADD-RECORD-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTXOCA1                           * PP0810
      * ENH1004 CT07962 10/11 REPLACE COMPLEMENT DATE WITH EFFECTIVE   * ENH1004
      *                       DATE                                     * ENH1004
      * ENH1290 Z002622 10/19 TEMPLATE CASCADING                       * ENH1290
      * ENH1312 Z002622 01/21 IMPROVE AMI PROCESSING                   * ENH1312
      * ENH1331         07/21 DTCC PAYMENT AT AGREEMENT LEVEL	   	   * ENH1331
001100* ENH1322 Z002695 10/21 DEVELOP RIA COMPENSATION PROCESS         * ENH1322
      * PP13253 Z002695 01/22 IMPROVE ACRCHG AMI WITH * ON NON KEY     * PP13253
001200*=================================================================
001300   02  COMMISSION-HIER-INDEX.
001400     05  COMMISSION-HIER-DATA.
001500         10  COMPANY-CODE                       PIC X(03).
001600         10  AGENT-NUMBER.
001700             15  AGENT-ID                       PIC X(10).
001800             15  AGENT-PROFILE                  PIC X(03).
001900*        10  COMP-EFF-DATE                      PIC 9(08).         ENH1004
               10  HINDEX-EFFECTIVE-DATE.                                ENH1004
                   15  HINDEX-EFFECTIVE-YYYY          PIC 9(04).         ENH1004
                   15  HINDEX-EFFECTIVE-MM            PIC 9(02).         ENH1004
                   15  HINDEX-EFFECTIVE-DD            PIC 9(02).         ENH1004
002000         10  PRIMARY-DATA.
002100             15  SUPERIOR-AGENT-NUMBER.
002200                 20  SUPERIOR-AGENT-ID          PIC X(10).
002300                 20  SUPERIOR-AGENT-PROFILE     PIC X(03).
002400         10  LAST-CHANGE-OPERATOR               PIC X(08).
002500         10  LAST-CHANGE-DATE                   PIC 9(08).
002600   02  REPLACE-IND                              PIC X(01).
002700   02  AGENT-COMMISSION.
002800                                 COPY CIUAOAC1  SUPPRESS.
002900*  02  ACR-TIME-STAMP-X REDEFINES AGENT-COMMISSION.                ENH669
003000*      05  FILLER                               PIC X(234).        ENH669
003100*      05  TIME-STAMP-26                        PIC X(26).         ENH669
003200*      05  TIME-STAMP-SUFFIX                    PIC X(01).         ENH669
003300*      05  FILLER                               PIC X(339).        ENH669
003400   02  NEW-TERMINATION-DATE.
003500       10  NEW-TERM-YYYY                        PIC 9(04).
003600       10  NEW-TERM-MM                          PIC 9(02).
003700       10  NEW-TERM-DD                          PIC 9(02).
         02 CASCADING-IND                             PIC X(1).          ENH1290
         02 ADVISOR-BILLING-SWITCH                     PIC X(1).         ENH1322
            88 ADVISOR-BILLING-YES                     VALUE 'Y'.        ENH1322
            88 ADVISOR-BILLING-NO                      VALUE 'N'.        ENH1322
         02 ADV-UPDATE-BILLING-DATA.                                     ENH1322
            05 ADV-UPD-BILLING-COUNT                      PIC 9(03).     ENH1322
            05 ADV-UPD-BILLING-DATA OCCURS 200 TIMES                     ENH1322
                                INDEXED BY CXGDOCA1-IX-1.                ENH1322
               10 ADV-UPDATE-BILLING                      PIC X(01).     ENH1322
                  88 ADV-UPDATE-BILLING-YES               VALUE 'Y'.     ENH1322
                  88 ADV-UPDATE-BILLING-NO                VALUE 'N'.     ENH1322
               10 ADV-HIER-LEVEL                          PIC 9(02).     ENH1322
               10 ADV-AGENT-ID                            PIC X(10).     ENH1322
               10 ADV-AGENT-PROFILE                       PIC X(03).     ENH1322
               10 ADV-SUPERIOR-AGENT-ID                   PIC X(10).     ENH1322
               10 ADV-SUPERIOR-AGENT-PROFILE          PIC X(03).         ENH1322
               10 ADV-EFFECTIVE-DTE.                                     ENH1322
                  15 ADV-EFF-YYYY                     PIC 9(04).         ENH1322
                  15 ADV-EFF-MM                       PIC 9(02).         ENH1322
                  15 ADV-EFFE-DD                      PIC 9(02).         ENH1322
         02 AMI-PROCESSING-IND.                                          ENH1312
             10 EFFECTIVE-DTE-IND                     PIC X(01).         ENH1312
                88 EFFECTIVE-DTE-CHANGED              VALUE 'Y'.         ENH1312
             10 HIERARCHY-LEVEL-IND                   PIC X(01).         ENH1312
                88 HIERARCHY-LEVEL-CHANGED            VALUE 'Y'.         ENH1312
             10 AMI-CONTRACT-TYPE-CODE-IND            PIC X(01).         ENH1312
                88 CONTRACT-TYPE-CODE-CHANGED         VALUE 'Y'.         ENH1312
             10 AMI-ADVANCE-PLAN-CODE-IND             PIC X(01).         ENH1312
                88 ADVANCE-PLAN-CODE-CHANGED          VALUE 'Y'.         ENH1312
             10 DIST-TABLE-IND                        PIC X(01).         ENH1312
                88 DIST-TABLE-CHANGED                 VALUE 'Y'.         ENH1312
             10 SUP-AGENT-ID-IND                      PIC X(01).         ENH1312
                88 SUP-AGENT-ID-CHANGED               VALUE 'Y'.         ENH1312
             10 SUP-AGENT-PRO-IND                     PIC X(01).         ENH1312
                88 SUP-AGENT-PRO-CHANGED              VALUE 'Y'.         ENH1312
             10 AMI-REFERRAL-FEE-IND                  PIC X(01).         ENH1312
                88 AMI-REFERRAL-FEE-CHANGED           VALUE 'Y'.         ENH1312
             10 AMI-EXPENSE-ALLOW-IND                 PIC X(01).         ENH1312
                88 EXPENSE-ALLOW-IND-CHANGED          VALUE 'Y'.         ENH1312
             10 AMI-SERVICE-FEE-IND                   PIC X(01).         ENH1312
                88 SERVICE-FEE-IND-CHANGED            VALUE 'Y'.         ENH1312
             10 AMI-NET-COMMISSION-IND                PIC X(01).         ENH1312
                88 NET-COMMISSION-IND-CHANGED         VALUE 'Y'.         ENH1312
             10 NET-COMM-ELIG-DTE-IND                 PIC X(01).         ENH1312
                88 NET-COMM-ELIG-DTE-CHANGED          VALUE 'Y'.         ENH1312
             10 LEG-CODE-ID-IND                       PIC X(01).         ENH1312
                88 LEG-CODE-ID-CHANGED                VALUE 'Y'.         ENH1312 
             10 REGION-NUMBER-IND                     PIC X(01).         ENH1312
                88 REGION-NUMBER-CHANGED              VALUE 'Y'.         ENH1312
             10 GEN-DOWN-EXTRACT-IND                  PIC X(01).         ENH1312
                88 GEN-DOWN-EXTRACT-CHANGED           VALUE 'Y'.         ENH1312
             10 SERV-DATE-IND                         PIC X(01).         ENH1312
                88 SERV-DATE-CHANGED                  VALUE 'Y'.         ENH1312
             10 ACCESS-EFF-DATE-IND                   PIC X(01).         ENH1312
                88 ACCESS-EFF-DATE-CHANGED            VALUE 'Y'.         ENH1312
             10 ACCESS-END-DATE-IND                   PIC X(01).         ENH1312
                88 ACCESS-END-DATE-CHANGED            VALUE 'Y'.         ENH1312
             10 USER-AREA-1-IND                       PIC X(01).         ENH1312
                88 USER-AREA-1-CHANGED                VALUE 'Y'.         ENH1312
             10 USER-AREA-2-IND                       PIC X(01).         ENH1312
                88 USER-AREA-2-CHANGED                VALUE 'Y'.         ENH1312
             10 HOUSE-ACCT-IND                        PIC X(01).         ENH1312
                88 HOUSE-ACCT-CHANGED                 VALUE 'Y'.         ENH1312
             10 AMI-FICA-IND                          PIC X(01).         ENH1312
                88 FICA-IND-CHANGED                   VALUE 'Y'.         ENH1312
             10 AMI-POSITION-TYPE-IND                 PIC X(01).         ENH1312
                88 POSITION-TYPE-CHANGED              VALUE 'Y'.         ENH1312
             10 BROKER-DEALER-NUM-IND                 PIC X(01).         ENH1312
                88 BROKER-DEALER-NUM-CHANGED          VALUE 'Y'.         ENH1312
             10 BD-BRANCH-NUM-IND                     PIC X(01).         ENH1312
                88 BD-BRANCH-NUM-CHANGED              VALUE 'Y'.         ENH1312
             10 OTHER-BD-CODE-IND                     PIC X(01).         ENH1312
                88 OTHER-BD-CODE-CHANGED              VALUE 'Y'.         ENH1312 
             10 AMI-OSJ-IND                           PIC X(01).         ENH1312
                88 OSJ-IND-CHANGED                    VALUE 'Y'.         ENH1312
             10 AMI-SKIP-CALC-IND                     PIC X(01).         ENH1312
                88 SKIP-CALC-IND-CHANGED              VALUE 'Y'.         ENH1312
             10 AMI-REPLACE-IND                       PIC X(01).         ENH1312
                88 REPLACE-IND-CHANGED                VALUE 'Y'.         ENH1312
             10 TERM-DATE-IND                         PIC X(01).         ENH1312
                88 TERM-DATE-CHANGED                  VALUE 'Y'.         ENH1312
             10 TERM-REASON-IND                       PIC X(01).         ENH1312
                88 TERM-REASON-CHANGED                VALUE 'Y'.         ENH1312
             10 AGENT-TERM-STATUS-IND                 PIC X(01).         ENH1312
                88 AGENT-TERM-STATUS-CHANGED          VALUE 'Y'.         ENH1312
             10 NEW-TERM-DATE-IND                     PIC X(01).         ENH1312
                88 NEW-TERM-DATE-CHANGED              VALUE 'Y'.         ENH1312
             10 REVERSION-TO-IND                      PIC X(01).         ENH1312
                88 REVERSION-TO-CHANGED               VALUE 'Y'.         ENH1312
             10 REVERT-LEVEL-IND                      PIC X(01).         ENH1312
                88 REVERT-LEVEL-CHANGED               VALUE 'Y'.         ENH1312
             10 REVERT-AGT-ID-IND                     PIC X(01).         ENH1312
                88 REVERT-AGT-ID-CHANGED              VALUE 'Y'.         ENH1312
             10 REVERT-AGT-PROFILE-IND                PIC X(01).         ENH1312
                88 REVERT-AGT-PROFILE-CHANGED         VALUE 'Y'.         ENH1312
             10 PAY-AT-ACR-LEVEL-IND                  PIC X(01).         ENH1331
                88 PAY-AT-ACR-LEVEL-CHANGED           VALUE 'Y'.         ENH1331
             10 PAYMENT-METHOD-IND                    PIC X(01).         ENH1331
                88 PAYMENT-METHOD-CHANGED             VALUE 'Y'.         ENH1331
      *      10 AMI-RIA-IND                           PIC X(01).         ENH1322
      *         88 AMI-RIA-IND-CHANGED                VALUE 'Y'.         ENH1322
             10 AMI-PAY-AT-ACR-LEVEL-IND              PIC X(01).         PP13253
                88 AMI-PAY-AT-ACR-LEVEL-CHANGED       VALUE 'Y'.         PP13253
             10 AMI-PAYMENT-METHOD-IND                PIC X(01).         PP13253
                88 AMI-PAYMENT-METHOD-CHANGED         VALUE 'Y'.         PP13253                                                            
           02  AMI-REFER-PROCESSING-IND.                                 ENH1312
               10 CHD-REFER-COMP-CODE-IND             PIC X(01).         ENH1312
                  88 CHD-REFER-COMP-CODE-CHG          VALUE 'Y'.         ENH1312
               10 CHD-REFER-ADDRESS-ID-IND            PIC X(01).         ENH1312
                  88 CHD-REFER-ADDRESS_ID-CHG         VALUE 'Y'.         ENH1312
               10 CHD-REFER-RECORD-TYPE-IND           PIC X(01).         ENH1312
                  88 CHD-REFER-RECORD-TYPE-CHG        VALUE 'Y'.         ENH1312
               10 CHD-REFER-ADDRESS-TYPE-IND          PIC X(01).         ENH1312
                  88 CHD-REFER-ADDRESS-TYPE-CHG       VALUE 'Y'.         ENH1312
           02  AMI-OVERRIDE-PROCESSING-IND.                              ENH1312
               10 CHD-COMM-RATE-OVERRIDE-IND          PIC X(01).         ENH1312
                  88 CHD-COMM-RATE-OVERRIDE-CHANGED   VALUE 'Y'.         ENH1312
               10 CHD-TBL-ENTRY-OVERRIDE-IND          PIC X(01).         ENH1312
                  88 CHD-TBL-ENTRY-OVERRIDE-CHANGED   VALUE 'Y'.         ENH1312
               10 CHD-AMI-OVERRIDE-IND                PIC X(01).         ENH1312
                  88 CHD-OVERRIDE-CHANGED             VALUE 'Y'.         ENH1312
                                        