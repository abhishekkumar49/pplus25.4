000100*& DOS 01
000200*01  MPR-INQ-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTIOAPM                           * PP0810
001010* SPR7444 Z001923 09/07 COMPANY CODE IS TO BE PASSED FROM FE FOR * SPR7444
001020*                       MPR UPDATE PROCESS                       * SPR7444
001030* ENH905  Z001923 04/09 PAY NAME CODE MOVED AT MPR LEVEL         * ENH905
001040* ENH1259 Z002135 02/16 ADDITIONAL DATA ELEMENTS                 * ENH1259
001050*PPLUS879 Z002135 03/16 SEX CODE MOVED AT MPR LEVEL              * P879
001060* ENH1243 Z002135 04/16 PAY ON DEMAND                            * ENH1243
001070* ENH1312 Z002662 02/21 IMPROVE AMI PROCESSING                   * ENH1312
001100* ENH1413 Z002138 2024  NEW SEX/GENDER CODE OF N/A               *
      * ENH1462 Z003129 2025  ADD AGENT IDENTIFY NUMBER AND ENTITY ID  *
001200*=================================================================
001300     05 MASTER-AGENT-ID       PIC X(10).
001400     05 MASTER-COMPANY-CODE   PIC X(3).
001500     05 TAX-NUMBER            PIC X(15).
001600     05 TAX-SUFFIX            PIC X.
001700     05 AGENT-NAME.
001800         10 LAST-NAME         PIC X(35).
001900         10 FIRST-NAME        PIC X(25).
002000         10 NAME-PREFIX       PIC X(10).
002100         10 NAME-SUFFIX       PIC X(10).
002200     05 MIDDLE-NAME           PIC X(25).
002300     05 SEX-CODE              PIC X.
002310         88  MALE                        VALUE 'M'.                P879
002320         88  FEMALE                      VALUE 'F'.                P879
002330         88  ENTITY                      VALUE 'E'.                P879
002340         88  NOT-AVAILABLE               VALUE 'N'.                ENH1413
002400     05 BIRTH-DATE            PIC 9(8).
002500     05 CORPORATE-NAME        PIC X(80).
002600     05 USER-AREA-1           PIC X(60).
002700     05 CORP-TAX-ID.
002800         10 CORPTAXNUM        PIC X(15).
002900         10 CORP-TAX-SUF      PIC X.
003000     05 TERM-ALERT            PIC X.
003100     05 AGENT-APR-COUNT       PIC 99.
003200     05 LAST-CHG-OPERATOR     PIC X(8).
003300     05 LAST-CHANGE-DATE      PIC 9(8).
003400     05 OVER-CTR-NUMBER       PIC X(10).
003500     05 TIME-STAMP            PIC X(26).
           05 NATIONAL-PROD-NO      PIC X(10).                           ENH1462
003700     05 COMPANY-CODE          PIC X(3).                            SPR7444
003800     05 PAY-NAME-CODE         PIC X(1).                            ENH905
003900        88  MPR-PAY-INDIVIDUAL-NAME      VALUE 'I'.                ENH905
004000        88  MPR-PAY-CORPORATE-NAME       VALUE 'C'.                ENH905
004100        88  MPR-PAY-NON-INCORP-ENTITY-NAME                         ENH905
004200                                         VALUE 'N'.                ENH905
004300     05 NICK-NAME             PIC X(30).                           ENH1259
004400     05 SPOUSE-NAME           PIC X(30).                           ENH1259
004500     05 MPR-POD-ELIGIBILITY   PIC X(1).                            ENH1243
004600     05 AMI-PROCESSING-IND.                                        ENH1312
004700         10 GENDER-CODE-IND               PIC X(01).               ENH1312
004800            88 GENDER-CODE-CHANGED        VALUE 'Y'.               ENH1312
004900         10 PAY-NAME-CODE-IND             PIC X(01).               ENH1312
005000            88 PAY-NAME-CODE-CHANGED      VALUE 'Y'.               ENH1312
005100         10 NPN-NUMBER-IND                PIC X(01).               ENH1312
005200            88 NPN-NUMBER-CHANGED         VALUE 'Y'.               ENH1312
005300         10 BRK-DEALER-ID-IND             PIC X(01).               ENH1312
005400            88 BRK-DEALER-ID-CHANGED      VALUE 'Y'.               ENH1312
005500         10 NAME-PREFIX-IND               PIC X(01).               ENH1312
005600            88 NAME-PREFIX-CHANGED        VALUE 'Y'.               ENH1312
005700         10 FIRST-NAME-IND                PIC X(01).               ENH1312
005800            88 FIRST-NAME-CHANGED         VALUE 'Y'.               ENH1312
005900         10 MIDDLE-NAME-IND               PIC X(01).               ENH1312
006000            88 MIDDLE-NAME-CHANGED        VALUE 'Y'.               ENH1312
006100         10 LAST-NAME-IND                 PIC X(01).               ENH1312
006200            88 LAST-NAME-CHANGED          VALUE 'Y'.               ENH1312
006300         10 NAME-SUFFIX-IND               PIC X(01).               ENH1312
006400            88 NAME-SUFFIX-CHANGED        VALUE 'Y'.               ENH1312
006500         10 CORP-NAME-IND                 PIC X(01).               ENH1312
006600            88 CORP-NAME-CHANGED          VALUE 'Y'.               ENH1312
006700         10 BIRTH-DATE-IND                PIC X(01).               ENH1312
006800            88 BIRTH-DATE-CHANGED         VALUE 'Y'.               ENH1312
006900         10 NICK-NAME-IND                 PIC X(01).               ENH1312
007000            88 NICK-NAME-CHANGED          VALUE 'Y'.               ENH1312
007100         10 SPOUSE-NAME-IND               PIC X(01).               ENH1312
007200            88 SPOUSE-NAME-CHANGED        VALUE 'Y'.               ENH1312
007300         10 USER-AREA-1-IND               PIC X(01).               ENH1312
007400            88 USER-AREA-1-CHANGED        VALUE 'Y'.               ENH1312
007500         10 POD-ELIGIBILITY-IND           PIC X(01).               ENH1312
007600            88 POD-ELIGIBILITY-CHANGED    VALUE 'Y'.               ENH1312
           05  AGENT-IDENTIFY-NUM               PIC X(15).               ENH1462                   
           05  ENTITY-ID                        PIC X(15).               ENH1462
