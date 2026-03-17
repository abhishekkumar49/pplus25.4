000100*& DOS 01
000200*01  AGENT-INDEX-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTXOLST                           * PP0810
001100* ENH964  Z002135 05/09 AGENT PORTAL                             * ENH964
001110* ENH1350 Z002135 26/04                                          * ENH1350 
001120* ENH1362 Z002664 05/23  SEARCH BY ALTERNATE IDS                 * ENH1362
001200*=================================================================
001300     03  NUMBER-OF-OCCURRENCES         PIC 999.
001400     03  AGT-LIST OCCURS 99 TIMES.
001500         10 COMPANY-CODE               PIC X(03).
001600         10 AGENCY-NUMBER              PIC X(06).
001700         10 AGENT-ID                   PIC X(10).
001800*        10 NAME                       PIC X(80).                  ENH964
001810         10 NAME                       PIC X(105).                 ENH964
001900         10 AGENT-STATUS               PIC X(01).
002000         10 AGENCY-NAME                PIC X(80).                  ENH964
002100         10 AGENT-USER-AREA-1          PIC X(60).                  ENH964
002200         10 AGENT-NPN                  PIC X(10).                  ENH964
002300         10 EFFECTIVE-DATE.                                        ENH1350
002400            15  EFFECTIVE-YYYY            PIC 9(04).               ENH1350 
002500            15  EFFECTIVE-MM              PIC 9(02).               ENH1350 
002600            15  EFFECTIVE-DD              PIC 9(02).               ENH1350 
002700         10 TERMINATION-DATE.                                      ENH1350 
002800            15  TERMINATION-YYYY          PIC 9(04).               ENH1350 
002900            15  TERMINATION-MM            PIC 9(02).               ENH1350 
003000            15  TERMINATION-DD            PIC 9(02).               ENH1350 
003100         10 TERMINATION-REASON-CODE       PIC X(02).               ENH1350
003200         10 AGENT-CRD                  PIC X(09).                  ENH1362
