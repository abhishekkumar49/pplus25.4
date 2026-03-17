000100*& DOS 01
000200*01  AGTEARN-INQ-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH1331  2664  2021  DTCC PAYMENT AT AGREEMENT LEVEL           *
000900*=================================================================
001000     03  NUMBER-OF-OCCURRENCES         PIC 999.
001100     03  EARNS OCCURS  4000 TIMES.
001200         05 COMPANY-CODE               PIC X(3).
001300         05 AGENT-ID                   PIC X(10).
001400         05 AGENT-PROFILE              PIC X(3).
001500         05 SEGMENT-ID                 PIC XX.
001600         05 PERIOD-END-DATE            PIC 9(8).
001700         05 BUSINESS-CODE              PIC 99.
001800         05 LEVEL-1-FIRST-YEAR
001900                                       PIC S9(9)V99 COMP-3.
002000         05 OVERWRITE-FIRST-YEAR
002100                                       PIC S9(9)V99 COMP-3.
002200         05 LEVEL-1-RENEWALS
002300                                       PIC S9(9)V99 COMP-3.
002400         05 OVERWRITE-RENEWALS
002500                                       PIC S9(9)V99 COMP-3.
