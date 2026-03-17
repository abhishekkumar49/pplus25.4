000100*& DOS 01
000200*01  AGTEARN-INQ-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTIOAE1                           * PP0810
001100*                                                                *
001200*=================================================================
001300     03  NUMBER-OF-OCCURRENCES         PIC 999.
001400     03  EARNS OCCURS  4000 TIMES.
001500         05 COMPANY-CODE               PIC X(3).
001600         05 AGENT-ID                   PIC X(10).
001700         05 SEGMENT-ID                 PIC XX.
001800         05 PERIOD-END-DATE            PIC 9(8).	     	  
001900         05 BUSINESS-CODE     		 PIC 99.
		   	   05 BUSINESS-CODE-ALFA  
		   	    REDEFINES BUSINESS-CODE      PIC X(2).
002000         05 LEVEL-1-FIRST-YEAR
002100                                       PIC S9(9)V99 COMP-3.
002200         05 OVERWRITE-FIRST-YEAR
002300                                       PIC S9(9)V99 COMP-3.
002400         05 LEVEL-1-RENEWALS
002500                                       PIC S9(9)V99 COMP-3.
002600         05 OVERWRITE-RENEWALS
002700                                       PIC S9(9)V99 COMP-3.
