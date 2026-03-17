000100*& DOS 01
000200*01  MCR-INQ-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH1391   Z002138   11/2024   MASS CREDENTIALS THROUGH AMI     *
000900*=================================================================
001000     05  TAX-NUMBER            PIC X(15).
001100     05  OLD-COMPANY-CODE      PIC X(3).
001200     05  OLD-AGENT-ID          PIC X(10).
001300     05  NEW-COMPANY-CODE      PIC X(3).
001400     05  NEW-AGENT-ID          PIC X(10).
001500     05  EFF-DATE              PIC 9(8).
001600     05  AGENCY-NUM            PIC X(6).
001700     05  REGION-CODE           PIC X(2).
001800     05  AGENT-ADDRESS.              
001900         10  ADDRESS-LINE-1               PIC X(35).
002000         10  ADDRESS-LINE-2               PIC X(35).
002100         10  ADDRESS-LINE-3               PIC X(35).
002200         10  ADDRESS-LINE-4               PIC X(35).
002300         10  ADDRESS-LINE-5               PIC X(35).
002400         10  CITY-STATE REDEFINES ADDRESS-LINE-5.
002500             15  CITY-CODE                PIC X(30).
002600             15  STATE-CODE               PIC X(3).
002700             15  FILLER                   PIC X(2).
002800         10  ZIP-POSTAL-CODE              PIC X(15).
002900         10  ZIP-PREFIX-SUFFIX            REDEFINES
003000                           ZIP-POSTAL-CODE.
003100             15  ZIP-PREFIX               PIC X(5).
003200             15  ZIP-SUFFIX               PIC X(4).
003300             15  FILLER                   PIC X(6).
003400         10  COUNTRY-CODE                 PIC X(2).
003500             88 US-COUNTRY                VALUE 'US'. 
003600     05  TERMINATE-OLD-AG                 PIC X(1).
003700         88 TERMINATE-OLD                 VALUE 'Y'.
003800         88 DO-NOT-TERMINATE              VALUE 'N'.
003900     05  REVERT-TO                        PIC X(2).
004000         88 REV-ANOTHER-PRD               VALUE 'O '.
004100         88 REV-HOME-OFFICE               VALUE 'H '.
004200         88 REV-SELF                      VALUE 'S '.
004300         88 REV-NA                        VALUE 'NA'.
004400     05 REV-AGENT-ID                     PIC X(10).
004500     05 REV-AGENT-PROF                   PIC X(3).
