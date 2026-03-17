000100*& DOS 01
000200*01  NAMES-INDEX-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  -------------------------------------------
000800* ENH1260  2135  2016  EXPANDED NAMES FUNCTIONALITY              * ENH1260
000900*=================================================================
001000   02  NAMES-HEADER.
001100       05  NUMBER-OF-OCCURRENCES         PIC 999.
001200       05  MORE-OCCURS-INDICATOR         PIC X.
001300           88  MORE-OCCURRENCES-EXIST    VALUE 'Y'.
001400           88  NO-MORE-OCCURRENCES-EXIST VALUE 'N'.
001500   02  SEARCH-RETURN OCCURS 200 TIMES.
001600       05 CORPORATE-NAME             PIC X(80).
001700       05 AGENCY-NAME                PIC X(80).
001800       05 LAST-NAME                  PIC X(35).
001900       05 MIDDLE-NAME                PIC X(25).
002000       05 FIRST-NAME                 PIC X(25).
002100       05 NAME-PREFIX                PIC X(10).
002200       05 NAME-SUFFIX                PIC X(10).
002300       05 AGENT-ID                   PIC X(10).
002400       05 OFFICE-ID                  PIC X(06).
002500       05 RECORD-TYPE                PIC 9(02).
002600       05 APR-NAME-TYPE              PIC X(02).
002700       05 INDV-CORP-AGCY-IND         PIC X(1).
002800       05 COMPANY-CODE               PIC X(03).
002900       05 TAX-NUMBER                 PIC X(15).
003000       05 TAX-SUFFIX                 PIC X(1).
003100       05 CORP-TAX-NUMBER            PIC X(15).
003200       05 CORP-TAX-SUFFIX            PIC X(1).
003300       05 CITY                       PIC X(40).
