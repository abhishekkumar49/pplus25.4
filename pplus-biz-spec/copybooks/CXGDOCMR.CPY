000100*& DOS 01
000200*01  AGREEMENT-REFERENTIAL-ADDRESS-DATA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*ENH1134 CT07962 8/12  ENHANCED REFERENTIAL ADDRESS (THIS        *
000810*                      COPYBOOK IS USED TO SUPPORT ALTERNATE     *
000820*                      METHOD OF INPUT PROCESSING)               *
000900* ENH1312 Z002622 01/21 IMPROVE AMI PROCESSING                   * ENH1312
001000* PPLUS-72 Z2614  10/22 END OF LINE CHARACTER ADJUST             *
001220*================================================================*
001400     05  AGENT-COMMISSION-KEY.
001500         10  COMPANY-CODE                     PIC X(03).
001600         10  COMMISSION-AGENT-NUMBER.
001700             15  AGENT-ID                     PIC X(10).
001800             15  AGENT-PROFILE                PIC X(03).
001900         10  TERMINATION-DATE.
002000             15  TERMINATION-YYYY             PIC 9(04).
002100             15  TERMINATION-MM               PIC 9(02).
002200             15  TERMINATION-DD               PIC 9(02).
002210         10  TERMINATION-DATE-R               REDEFINES
002220             TERMINATION-DATE                 PIC 9(08).
002230     05  REFERENTIAL-ADDRESS-DATA.
002240         10  ADDRESS-TYPE                     PIC 9(2).            
002250         10  ADDRESS-TYPE-ALFA REDEFINES ADDRESS-TYPE              
002260                                              PIC X(02).           
002270         10  REFER-COMP-CODE                  PIC X(03).           
002280         10  REFER-ADDRESS-ID                 PIC X(10).           
002290         10  REFER-AGENCY REDEFINES REFER-ADDRESS-ID.              
002300             15  REF-ADDR-SPACE               PIC X(4).            
002310             15  REF-ADDR-AGENCY              PIC X(6).            
002320         10  REFER-RECORD-TYPE                PIC 9(2).            
002330             88  VALID-REF-RECORD-TYPE        VALUE 1,2.           
002340             88  PRODUCER-REC                 VALUE 1.             
002350             88  OFFICE-REC                   VALUE 2.             
002360         10  REFER-ADDRESS-TYPE               PIC 9(2).   
002400     05 AMI-PROCESSING-IND.                                        ENH1312
002500         10 AMI-REFER-COMP-CODE-IND       PIC X(01).               ENH1312
002600            88 AMI-REFER-COMP-CODE-CHG    VALUE 'Y'.               ENH1312
002700         10 AMI-REFER-ADDRESS-ID-IND      PIC X(01).               ENH1312
002800            88 AMI-REFER-ADDRESS_ID-CHG   VALUE 'Y'.               ENH1312
002900         10 AMI-REFER-RECORD-TYPE-IND     PIC X(01).               ENH1312
003000            88 AMI-REFER-RECORD-TYPE-CHG  VALUE 'Y'.               ENH1312
003100         10 AMI-REFER-ADDRESS-TYPE-IND    PIC X(01).               ENH1312
003200            88 AMI-REFER-ADDRESS-TYPE-CHG VALUE 'Y'.               ENH1312
