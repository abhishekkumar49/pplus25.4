000100*& DOS 01
000200*01  ADDRESS-INQ-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTIOADM                           * PP0810
      *ENH1134  Z002135 10/12 ENHANCED REFERENTIAL ADDRESS             * ENH1134
      *                       FUNCTIONALITY                            * ENH1134
001100*ENH1259  Z002135 02/16 ADD NEW FIELD FOR ADDRESS RECORDS        * ENH1259                                                                *
      * ENH*      2138 2024  COMPANY NAME ADDRESS LINE                 *
      * ENH1447   2134 2025  ADD DO NOT MAIL FLAG
001200*=================================================================
001300     03  NUMBER-OF-OCCURRENCES       PIC 999.
001400*    03  AGENT-ADDRESS OCCURS 100 TIMES.                           ENH1134
           03  AGENT-ADDRESS OCCURS 999 TIMES.                           ENH1134
001500         05 COMPANY-CODE      PIC X(3).
001600         05 ADDRESS-ID        PIC X(10).
               05 AGENT-PROFILE     PIC X(03).                           ENH1134
001700         05 RECORD-TYPE       PIC 9(2).
001800         05 ADDRESS-TYPE      PIC 9(2).
001900         05 PHYSICAL-REF-IND  PIC X.
               05 COMP-NAME         PIC X(35).                           ENH*
002000         05 ADDRESS-LINE-1    PIC X(35).
002100         05 ADDRESS-LINE-2    PIC X(35).
002200         05 ADDRESS-LINE-3    PIC X(35).
002300         05 ADDRESS-LINE-4    PIC X(35).
002400         05 CITY-CODE         PIC X(30).
002500         05 STATE-CODE        PIC X(3).
002600         05 FILLER            PIC X(2).
002700         05 ZIP-POSTAL-CODE.
002800            10 ZIP-PREFIX     PIC X(5).
002900            10 ZIP-SUFFIX     PIC X(4).
003000         05 FILLER            PIC X(6).
003100         05 COUNTRY-CODE      PIC X(2).
               05  DO-NOT-MAIL      PIC X.                               ENH1447
003200         05 EFFECTIVE-DATE    PIC 9(8).
003300         05 LAST-CHG-OPERATOR PIC X(8).
003400         05 LAST-CHANGE-DATE  PIC 9(8).
003500         05 REFER-ADDRESS-ID  PIC X(10).
003600         05 REFER-RECORD-TYPE PIC 9(2).
               05 REFER-ADDRESS-TYPE PIC 9(2).                           ENH1134
			   05 REFER-ADDRESS-TYPE-R REDEFINES REFER-ADDRESS-TYPE 
               						PIC X(02).
003700         05 TIME-STAMP        PIC X(26).                           ENH1.5
			   05 ADDRESS-TYPE-R REDEFINES ADDRESS-TYPE 
			   						PIC X(02).
               05 REFER-RECORD-TYPE-R REDEFINES REFER-RECORD-TYPE 
               						PIC X(02).
              05 INVALID-ADD-IND   PIC X(1).                            ENH1259
              