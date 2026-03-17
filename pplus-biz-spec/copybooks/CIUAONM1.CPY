000100*01  NAMES-RECORD.
000200******************************************************************
000300*                                                                *
000400*                    M O D I F I C A T I O N S                   *
000500*                   ___________________________                  *
000600*                                                                *
000700*    ID        DATE     PGRM              DESCRIPTION            *
000800* XXXXXX    XXXXXXXXXX  XXXX   XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX   *
000900* ENH1260   02/02/2016  2135   EXPANDED NAMES FUNCTIONALITY      *
	  * ENH1312  02/21        2662   IMPROVE AMI PROCESSING 
001000******************************************************************
001100     05  NAMES-REC-KEY.
001200         10  COMPANY-CODE                PIC X(3).
001300         10  RECORD-ID                   PIC X(10).
001400         10  AGENCY-NUM REDEFINES RECORD-ID.
001500             15  NAME-SPACE              PIC X(4).
001600             15  TEST-NAME-AGENCY        PIC X(6).
001700         10  RECORD-TYPE                 PIC 9(2).
001800             88  VALID-REC-TYPE          VALUE 1,2.
001900             88  PRODUCER-REC            VALUE 1.
002000             88  OFFICE-REC              VALUE 2.
002100         10  APR-NAME-TYPE-R             PIC X(2).
               10  APR-NAME-TYPE REDEFINES
                   APR-NAME-TYPE-R             PIC 9(2).
002200             88  VALID-NAME-TYPE         VALUE 01 THRU 03.
002300             88  DOING-BUSINESS-AS       VALUE 1.
002400             88  LICENSED-ENTITY         VALUE 2.
002500             88  NON-INCORPORATED-ENTITY VALUE 3.
002600     05  NAMES-AREA.
002700         10  INDV-CORP-AGCY-IND          PIC X(1).
002800             88  VALID-INDV-CORP-IND     VALUE 'I','C'.
002900             88  INDIVIDUAL              VALUE 'I'.
003000             88  CORPORATE               VALUE 'C'.
003100         10  PREFIX                      PIC X(10).
003200         10  FIRST-NAME                  PIC X(25).
003300         10  MIDDLE-NAME                 PIC X(25).
003400         10  LAST-NAME                   PIC X(35).
003500         10  SUFFIX                      PIC X(10).
003600         10  CORPORATE-NAME              PIC X(80).
003700         10  AGENCY-NAME                 PIC X(80).
003800         10  FORMATTED-PRODUCER-NAME     PIC X(109).
003900         10  LAST-CHG-OPERATOR           PIC X(8).
004000         10  LAST-CHG-DATE               PIC X(8).
004100         10  TIME-STAMP                  PIC X(26).
		  05 AMI-PROCESSING-IND.                                         ENH1312
               10 AMI-INDV-CORP-IND             PIC X(01).               ENH1312
                  88 INDV-CORP-CHANGED          VALUE 'Y'.               ENH1312
               10 PREFIX-IND                    PIC X(01).               ENH1312
                  88 PREFIX-CHANGED             VALUE 'Y'.               ENH1312
               10 FIRST-NAME-IND                PIC X(01).               ENH1312
                  88 FIRST-NAME-CHANGED         VALUE 'Y'.               ENH1312
               10 MIDDLE-NAME-IND               PIC X(01).               ENH1312
                  88 MIDDLE-NAME-CHANGED        VALUE 'Y'.               ENH1312
               10 LAST-NAME-IND                 PIC X(01).               ENH1312
                  88 LAST-NAME-CHANGED          VALUE 'Y'.               ENH1312
               10 SUFFIX-IND                    PIC X(01).               ENH1312
                  88 SUFFIX-CHANGED             VALUE 'Y'.               ENH1312
               10 CORPORATE-NAME-IND            PIC X(01).               ENH1312
                  88 CORPORATE-NAME-CHANGED     VALUE 'Y'.               ENH1312
