000100*& DOS 01
000200*01 APR-INQ-RETURN-AREA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH669  CT04962  02/03  INHERITANCE/DEFAULTING OF              * ENH669
000900*                       DISTRIBUTOR ATTRIBUTES                   * ENH669
001000* SPR801    06/23/2005 Z000955 INCREASED LENGHT OF PAY-INFO-CTR  * SPR801
      * ENH1290  Z002595 2019     TEMPLATE CASCADING                   *
      * ENH1312  Z002664 2021     IMPROVE AMI PROCESSING               *
001100*================================================================*
001200   03 AGENT-PERSONAL-RECORD.   COPY CIUAOAP1.                      ENH669
001300   03 AGENT-PLANS.                                                 ENH669
001400     05 AGENT-PLAN OCCURS 100 TIMES.                               ENH669
001500        10 PLAN-CODE               PIC X(6).                       ENH669
001600        10 LAST-CHANGE-OPERATOR    PIC X(8).                       ENH669
001700        10 LAST-CHANGE-DATE        PIC 9(8).                       ENH669
001800        10 COMMISSION-OPTIONS.                                     ENH669
001900           15  COMMISSION-OPT-IND1 PIC X.                          ENH669
002000           15  COMMISSION-OPT-IND2 PIC X.                          ENH669
002100           15  COMMISSION-OPT-IND3 PIC X.                          ENH669
002200           15  COMMISSION-OPT-IND4 PIC X.                          ENH669
002300           15  COMMISSION-OPT-IND5 PIC X.                          ENH669
002400           15  COMMISSION-OPT-IND6 PIC X.                          ENH669
002500   03 CTR-IND-INFO.                                                ENH669
002600     05 TRX-PENDING-IND            PIC X(1).
002700     05 DEDUCTION-CTR              PIC S9(2).
002800     05 ACHIEVEMENT-CTR            PIC S9(2).
002900     05 SEC-ACCT-CTR               PIC S9(2).
003000     05 CLT-CENT-CTR               PIC S9(2).
003100     05 ECOMMERCE-CTR              PIC S9(2).
003200*    05 PAY-INFO-CTR               PIC S9(2).                      SPR801
003300     05 PAY-INFO-CTR               PIC S9(3).                      SPR801
003400     05 AGENT-PLAN-REC-CTR         PIC 9(02).                      ENH669
         03 CASCADING-IND                PIC X(1).                       ENH1290
         03 AMI-PROCESS-IND.                                             ENH1312
           10 ACHIEVE-CODE-IND          PIC X(01).                       ENH1312
              88 ACHIEVE-CODE-CHANGED   VALUE 'Y'.                       ENH1312
           10 ACHIEVE-DATE-IND          PIC X(01).                       ENH1312
              88 ACHIEVE-DATE-CHANGED   VALUE 'Y'.                       ENH1312
           10 ACHIEVE-YEARS-IND         PIC X(01).                       ENH1312
              88 ACHIEVE-YEARS-CHANGED  VALUE 'Y'.                       ENH1312
         03 APR-AMI-PROCESS-IND.                                         ENH1312
           10 AGENT-STATUS-IND                    PIC X(01).             ENH1312
              88 AGENT-STATUS-CHANGED             VALUE 'Y'.             ENH1312
           10 TAX-NUMBER-IND                      PIC X(01).             ENH1312
              88 TAX-NUMBER-CHANGED               VALUE 'Y'.             ENH1312
           10 TAX-SUFFIX-IND                      PIC X(01).             ENH1312
              88 TAX-SUFFIX-CHANGED               VALUE 'Y'.             ENH1312
           10 EFFECTIVE-DATE-IND                  PIC X(01).             ENH1312
              88 EFFECTIVE-DATE-CHANGED           VALUE 'Y'.             ENH1312
           10 GENDER-CODE-IND                     PIC X(01).             ENH1312
              88 GENDER-CODE-CHANGED              VALUE 'Y'.             ENH1312
           10 PAY-NAME-CODE-IND                   PIC X(01).             ENH1312
              88 PAY-NAME-CODE-CHANGED            VALUE 'Y'.             ENH1312
           10 PRODUCER-TYPE-IND                   PIC X(01).             ENH1312
              88 PRODUCER-TYPE-CHANGED            VALUE 'Y'.             ENH1312
           10 NPN-NUMBER-IND                      PIC X(01).             ENH1312
              88 NPN-NUMBER-CHANGED               VALUE 'Y'.             ENH1312
           10 BRK-DEALER-ID-IND                   PIC X(01).             ENH1312
              88 BRK-DEALER-ID-CHANGED            VALUE 'Y'.             ENH1312
           10 CRD-NUM-IND                         PIC X(01).             ENH1312
              88 CRD-NUM-CHANGED                  VALUE 'Y'.             ENH1312
           10 NAME-PREFIX-IND                     PIC X(01).             ENH1312
              88 NAME-PREFIX-CHANGED              VALUE 'Y'.             ENH1312
           10 FIRST-NAME-IND                      PIC X(01).             ENH1312
              88 FIRST-NAME-CHANGED               VALUE 'Y'.             ENH1312
           10 MIDDLE-NAME-IND                     PIC X(01).             ENH1312
              88 MIDDLE-NAME-CHANGED              VALUE 'Y'.             ENH1312
           10 LAST-NAME-IND                       PIC X(01).             ENH1312
              88 LAST-NAME-CHANGED                VALUE 'Y'.             ENH1312
           10 NAME-SUFFIX-IND                     PIC X(01).             ENH1312
              88 NAME-SUFFIX-CHANGED              VALUE 'Y'.             ENH1312
           10 CORP-NAME-IND                       PIC X(01).             ENH1312
              88 CORP-NAME-CHANGED                VALUE 'Y'.             ENH1312
           10 AGENCY-NUMBER-IND                   PIC X(01).             ENH1312
              88 AGENCY-NUMBER-CHANGED            VALUE 'Y'.             ENH1312
           10 REGION-CODE-IND                     PIC X(01).             ENH1312
              88 REGION-CODE-CHANGED              VALUE 'Y'.             ENH1312
           10 BIRTH-DATE-IND                      PIC X(01).             ENH1312
              88 BIRTH-DATE-CHANGED               VALUE 'Y'.             ENH1312
           10 ADDRESS-LINE-1-IND                  PIC X(01).             ENH1312
              88 ADDRESS-LINE-1-CHANGED           VALUE 'Y'.             ENH1312
           10 ADDRESS-LINE-2-IND                  PIC X(01).             ENH1312
              88 ADDRESS-LINE-2-CHANGED           VALUE 'Y'.             ENH1312
           10 ADDRESS-LINE-3-IND                  PIC X(01).             ENH1312
              88 ADDRESS-LINE-3-CHANGED           VALUE 'Y'.             ENH1312
           10 ADDRESS-LINE-4-IND                  PIC X(01).             ENH1312
              88 ADDRESS-LINE-4-CHANGED           VALUE 'Y'.             ENH1312
           10 CITY-CODE-IND                       PIC X(01).             ENH1312
              88 CITY-CODE-CHANGED                VALUE 'Y'.             ENH1312
           10 STATE-CODE-IND                      PIC X(01).             ENH1312
              88 STATE-CODE-CHANGED               VALUE 'Y'.             ENH1312
           10 ZIP-PREFIX-IND                      PIC X(01).             ENH1312
              88 ZIP-PREFIX-CHANGED               VALUE 'Y'.             ENH1312
           10 ZIP-SUFFIX-IND                      PIC X(01).             ENH1312
              88 ZIP-SUFFIX-CHANGED               VALUE 'Y'.             ENH1312
           10 COUNTRY-CODE-IND                    PIC X(01).             ENH1312
              88 COUNTRY-CODE-CHANGED             VALUE 'Y'.             ENH1312
           10 FREQUENCY-CODE-IND                  PIC X(01).             ENH1312
              88 FREQUENCY-CODE-CHANGED           VALUE 'Y'.             ENH1312
           10 PAYMENT-METHOD-IND                  PIC X(01).             ENH1312
              88 PAYMENT-METHOD-CHANGED           VALUE 'Y'.             ENH1312
           10 STATEMENT-METHOD-IND                PIC X(01).             ENH1312
              88 STATEMENT-METHOD-CHANGED         VALUE 'Y'.             ENH1312
           10 TRANS-ROUTE-NUM-IND                 PIC X(01).             ENH1312
              88 TRANS-ROUTE-NUM-CHANGED          VALUE 'Y'.             ENH1312
           10 ACCOUNT-NUM-IND                     PIC X(01).             ENH1312
              88 ACCOUNT-NUM-CHANGED              VALUE 'Y'.             ENH1312
           10 MAX-ADV-BAL-IND                     PIC X(01).             ENH1312
              88 MAX-ADV-BAL-CHANGED              VALUE 'Y'.             ENH1312
           10 ADV-INT-RATE-IND                    PIC X(01).             ENH1312
              88 ADV-INT-RATE-CHANGED             VALUE 'Y'.             ENH1312
           10 NET-COMM-IND-IND                    PIC X(01).             ENH1312
              88 NET-COMM-IND-CHANGED             VALUE 'Y'.             ENH1312
           10 NET-COMM-ELIG-DATE-IND              PIC X(01).             ENH1312
              88 NET-COMM-ELIG-DATE-CHANGED       VALUE 'Y'.             ENH1312
           10 PROT-COMM-LIMIT-IND                 PIC X(01).             ENH1312
              88 PROT-COMM-LIMIT-CHANGED          VALUE 'Y'.             ENH1312
           10 MIN-CHECK-OR-IND                    PIC X(01).             ENH1312
              88 MIN-CHECK-OR-CHANGED             VALUE 'Y'.             ENH1312
           10 HOLD-CODE-IND                       PIC X(01).             ENH1312
              88 HOLD-CODE-CHANGED                VALUE 'Y'.             ENH1312
           10 EMPLOYEE-IND-IND                    PIC X(01).             ENH1312
              88 EMPLOYEE-IND-CHANGED             VALUE 'Y'.             ENH1312
           10 E-O-POLICY-IND                      PIC X(01).             ENH1312
              88 E-O-POLICY-CHANGED               VALUE 'Y'.             ENH1312
           10 E-O-START-DATE-IND                  PIC X(01).             ENH1312
              88 E-O-START-DATE-CHANGED           VALUE 'Y'.             ENH1312
           10 E-O-STOP-DATE-IND                   PIC X(01).             ENH1312
              88 E-O-STOP-DATE-CHANGED            VALUE 'Y'.             ENH1312
           10 USER-AREA-1-IND                     PIC X(01).             ENH1312
              88 USER-AREA-1-CHANGED              VALUE 'Y'.             ENH1312
           10 USER-AREA-2-IND                     PIC X(01).             ENH1312
              88 USER-AREA-2-CHANGED              VALUE 'Y'.             ENH1312
           10 INACTIVE-BEGIN-DATE-IND             PIC X(01).             ENH1312
              88 INACTIVE-BEGIN-DATE-CHANGED      VALUE 'Y'.             ENH1312
           10 INACTIVE-END-DATE-IND               PIC X(01).             ENH1312
              88 INACTIVE-END-DATE-CHANGED        VALUE 'Y'.             ENH1312
           10 INACTIVE-REASON-CODE-IND            PIC X(01).             ENH1312
              88 INACTIVE-REASON-CODE-CHANGED     VALUE 'Y'.             ENH1312
           10 TERM-DATE-IND                       PIC X(01).             ENH1312
              88 TERM-DATE-CHANGED                VALUE 'Y'.             ENH1312
           10 TERM-REASON-CODE-IND                PIC X(01).             ENH1312
              88 TERM-REASON-CODE-CHANGED         VALUE 'Y'.             ENH1312
           10 PAY-ACCOUNT-IND                     PIC X(01).             ENH1312
              88 PAY-ACCOUNT-CHANGED              VALUE 'Y'.             ENH1312
           10 NICK-NAME-IND                       PIC X(01).             ENH1312
              88 NICK-NAME-CHANGED                VALUE 'Y'.             ENH1312
           10 SPOUSE-NAME-IND                     PIC X(01).             ENH1312
              88 SPOUSE-NAME-CHANGED              VALUE 'Y'.             ENH1312
           10 POD-ELIGIBILITY-IND                 PIC X(01).             ENH1312
              88 POD-ELIGIBILITY-CHANGED          VALUE 'Y'.             ENH1312
           10 POD-EXCLUSION-IND                   PIC X(01).             ENH1312
              88 POD-EXCLUSION-CHANGED            VALUE 'Y'.             ENH1312
           10 EFT-STATUS-IND                      PIC X(01).             ENH1312
              88 EFT-STATUS-CHANGED               VALUE 'Y'.             ENH1312
           10 DEBT-MGMT-GROUP-NUM-IND             PIC X(01).             ENH1312
              88 DEBT-MGMT-GROUP-NUM-CHANGED      VALUE 'Y'.             ENH1312
           10 EXCLUDE-FROM-DEBT-MGMT-IND          PIC X(01).             ENH1312
              88 EXCLUDE-FROM-DEBT-MGMT-CHANGED   VALUE 'Y'.             ENH1312
