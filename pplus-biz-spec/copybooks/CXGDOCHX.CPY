000100*& DOS 01
000200*01  CHX-INDEX-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTXOCHX                           * PP0810
001100* ENH780  Z002135 02/10 INCREASE HIERARCHY LEVELS                * ENH780
001110* ENH1322 Z002617 12/21 DEVELOP RIA COMPENSATION PROCESS         * ENH1322
001120* PPLUS-72 Z2614  10/22 END OF LINE CHARACTER ADJUST             *
001200*=================================================================
001300   03  NUMBER-OF-OCCURRENCES         PIC 999.
001400*  03 COMM-HIER-INDEX OCCURS 20 TIMES.                             ENH780
001410   03 COMM-HIER-INDEX OCCURS 98 TIMES.                             ENH780
001500     05 COMPANY-CODE                   PIC X(03).
001600     05 AGENT-ID                       PIC X(10).
001700     05 AGENT-PROFILE                  PIC X(03).
001800     05 EFFECTIVE-DATE                 PIC 9(08).
001900     05 HIERARCHY-DATE                 PIC 9(08).
002000     05 HIERARCHY-LEVEL                PIC 9(02).
002100     05 CONTRACT-TYPE-CODE             PIC X(06).
002200     05 PRODUCER-NAME                  PIC X(80).
002300     05 TERMINATION-DATE               PIC 9(08).
002400     05 SUPERIOR-AGENT-NUMBER.                                     ENH1322
002500        10 SUPERIOR-AGENT-ID           PIC X(10).                  ENH1322
002600        10 SUPERIOR-AGENT-PROFILE      PIC X(03).                  ENH1322
002700     05 BILLING-PERMISSION             PIC X(01).                  ENH1322
