000100*01  AGENT-PLAN-RECORD.
000200******************************************************************
000300*                                                                *
000400*                    M O D I F I C A T I O N S                   *
000500*                   ___________________________                  *
000600*                                                                *
000700*    ID        DATE     PGRM              DESCRIPTION            *
000800* XXXXXX    XXXXXXXXXX  XXXX  XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX   *
000900*                                                                *
001000*                                                                *
001010* ENH1312  Z002664 01/21 IMPROVE AMI PROCESSING                  *    
001020* PPLUS-72 Z002614 10/22 END OF LINE CHARACTER ADJUST            *
001100******************************************************************
001200     05 AGENT-PLAN-KEY.
001300        10  COMPANY-CODE                   PIC X(3).
001400        10  AGENT-ID                       PIC X(10).
001500        10  PLAN-CODE                      PIC X(6).
001600     05 LAST-CHANGE-OPERATOR               PIC X(8).
001700     05 LAST-CHANGE-DATE.
001800        10  LAST-CHANGE-YYYY               PIC 9(4).
001900        10  LAST-CHANGE-MM                 PIC 99.
002000        10  LAST-CHANGE-DD                 PIC 99.
002100     05 LAST-CHANGE-DATE-R        REDEFINES
002200        LAST-CHANGE-DATE                   PIC 9(8).
002300     05 COMMISSION-OPTIONS.
002400        10  COMM-OPTION-IND-1              PIC X.
002500        10  COMM-OPTION-IND-2              PIC X.
002600        10  COMM-OPTION-IND-3              PIC X.
002700        10  COMM-OPTION-IND-4              PIC X.
002800        10  COMM-OPTION-IND-5              PIC X.
002900        10  COMM-OPTION-IND-6              PIC X.
003000*    05  COMMISSION-OPTION-IND REDEFINES                           ENH1312
003100*        COMMISSION-OPTIONS  PIC X OCCURS 6.                       ENH1312
003200     05 AMI-PROCESSING-IND.                                        ENH1312
003300         10  AMI-COMM-OPTION-IND-1              PIC X(01).         ENH1312
003400             88 COMM-OPTION-IND-1-CHANGED       VALUE 'Y'.         ENH1312
003500         10  AMI-COMM-OPTION-IND-2              PIC X(01).         ENH1312
003600             88 COMM-OPTION-IND-2-CHANGED       VALUE 'Y'.         ENH1312
003700         10  AMI-COMM-OPTION-IND-3              PIC X(01).         ENH1312
003800             88 COMM-OPTION-IND-3-CHANGED      VALUE 'Y'.          ENH1312
003900         10  AMI-COMM-OPTION-IND-4              PIC X(01).         ENH1312
004000             88 COMM-OPTION-IND-4-CHANGED       VALUE 'Y'.         ENH1312
004100         10  AMI-COMM-OPTION-IND-5              PIC X(01).         ENH1312
004200             88 COMM-OPTION-IND-5-CHANGED       VALUE 'Y'.         ENH1312
004300         10  AMI-COMM-OPTION-IND-6              PIC X(01).         ENH1312
004400             88 COMM-OPTION-IND-6-CHANGED       VALUE 'Y'.         ENH1312
