000100*& DOS 01
000200*01 COUNTY-APPOINTMENT-SEGMENT-UPDATE-AREA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH905   7962  2009  LICENSES AND APPOINTMENTS                 *
000900* ENH1312  2664  2021  IMPROVE AMI PROCESSING                    *
001000* PPLUS-72 Z2614 2022  END OF LINE CHARACTER ADJUST              *
001100*================================================================*
001110   03  OLD-COUNTY-APPT-SEGMENT-KEY.
001120       05  OLD-MSTR-COMPANY-CODE    PIC X(3).
001130       05  OLD-MSTR-AGENT-ID        PIC X(10).
001200       05  OLD-STATE-CODE           PIC X(3).
001210       05  OLD-STATUTORY-COMPANY-CODE
001220                                    PIC X(3).
001300       05  OLD-APPOINTMENT-TYPE     PIC X.
001400           88  OLD-FIRM-APPT        VALUE 'F'.
001500           88  OLD-SUBSIDIARY-APPT  VALUE 'S'.
001600           88  OLD-INDIVIDUAL-APPT  VALUE 'I'.
001700           88  OLD-INDIVIDUAL-BROKER-APPT
001800                                    VALUE 'B' .
001900           88  OLD-CORPORATE-BROKER-APPT
002000                                    VALUE 'C'.
002100           88  OLD-INDIVIDUAL-GA-APPT    
002110                                    VALUE 'G'.
002200           88  OLD-CORPORATE-GA-APPT     
002210                                    VALUE 'H'.
002220       05  OLD-COUNTY-CODE          PIC X(6).
002300       05  OLD-COUNTY-TERM-DATE.
002400           10  OLD-COUNTY-TERM-YYYY PIC 9(4).
002500           10  OLD-COUNTY-TERM-MM   PIC 9(2).
002600           10  OLD-COUNTY-TERM-DD   PIC 9(2).
002700       05  OLD-COUNTY-TERM-DATE-R REDEFINES
002800           OLD-COUNTY-TERM-DATE     PIC 9(8).
002900   03  APPTCTY-RECORD.          COPY CIUAOCA1.                      
003000   03  AMI-PROCESSING-IND.                                         ENH1312
003100           10 AMI-COUNTY-STATUS-IND             PIC X(01).         ENH1312
003200               88 COUNTY-STATUS-CHANGED         VALUE 'Y'.         ENH1312
003300           10  AMI-USER-AREA-IND                PIC X(01).         ENH1312
003400               88 USER-AREA-CHANGED             VALUE 'Y'.         ENH1312
003500           10  AMI-COUNTY-TERM-DATE-IND         PIC X(01).         ENH1312
003600               88 COUNTY-TERM-DATE-CHANGED      VALUE 'Y'.         ENH1312
003700           10  AMI-COUNTY-TERM-REASON-IND       PIC X(01).         ENH1312
003800               88 COUNTY-TERM-REASON-CHANGED    VALUE 'Y'.         ENH1312
