      *& DOS 01
000200*01  NOTEPAD-RECORD.
000210*================================================================*
000220*                  COPYBOOK MODIFICATIONS                        *
000230*================================================================*
000240*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000250* -------- ----- ----  ------------------------------------------*
000260* ENH1.5   KLP  10/02  DATA INTEGRITY                            *
000270* ENH773   2135 02/10  ENHANCEMENT TO ADD NOTES ON ACCOUNT LEVEL *
000280* ENH835   7962 11/10  ENHANCEMENT TO ADD NOTES ON DISTRIBUTION  * ENH835
000290*                      TABLE LEVEL                               * ENH835
000300* ENH1312  Z002664 01/21 IMPROVE AMI PROCESSING
000310* PPLUS-72 Z2614   10/22 END OF LINE CHARACTER ADJUST            *
000320*================================================================*
000330
001300     05  NOTEPAD-KEY.
001400         10  COMPANY-CODE                        PIC X(03).
001410         10  POLICY-NUMBER                       PIC X(15).        ENH773
001500         10  AGENCY-NUMBER                       PIC X(06).
001600         10  AGENT-ID                            PIC X(10).
001610         10  DIST-TABLE-ID                       PIC X(03).        ENH835
001700         10  NOTE-TYPE                           PIC X(04).
001900     05  ORIGINAL-OPERID                         PIC X(08).
002000     05  ORIGINAL-DATE.
002100         10  ORIGINAL-YYYY                       PIC 9(04).
002200         10  ORIGINAL-MM                         PIC 9(02).
002300         10  ORIGINAL-DD                         PIC 9(02).
002400     05  ORIGINAL-DATE-R
002500         REDEFINES ORIGINAL-DATE                 PIC 9(08).
002600     05  CHANGED-OPERID                          PIC X(08).
002700     05  CHANGED-DATE.
002800         10  CHANGED-YYYY                        PIC 9(04).
002900         10  CHANGED-MM                          PIC 9(02).
003000         10  CHANGED-DD                          PIC 9(02).
003100     05  CHANGED-DATE-R
003200         REDEFINES CHANGED-DATE                  PIC 9(08).
003210     05  BEGIN-DATE.                                               ENH773
003220         10  BEGIN-YYYY                          PIC 9(04).        ENH773
003230         10  BEGIN-MM                            PIC 9(02).        ENH773
003240         10  BEGIN-DD                            PIC 9(02).        ENH773
003250     05  BEGIN-DATE-R                                              ENH773
003260         REDEFINES BEGIN-DATE                    PIC 9(08).        ENH773
003270     05  END-DATE.                                                 ENH773
003280         10  END-YYYY                            PIC 9(04).        ENH773
003290         10  END-MM                              PIC 9(02).        ENH773
003300         10  END-DD                              PIC 9(02).        ENH773
003310     05  END-DATE-R                                                ENH773
003320         REDEFINES END-DATE                      PIC 9(08).        ENH773
003330     05  NOTE-ORIGINATION                        PIC X.            ENH773
003340         88  PRODUCER-PORTAL                     VALUE 'P'.        ENH773
003350         88  PRIMARY-GUI                         VALUE 'W'.        ENH773
003360         88  ALTERNATE-METHOD-OF-INPUT           VALUE 'I'.        ENH773
003370     05  NOTE-RESOLUTION                         PIC X(50).        ENH773
003380     05  NOTE-SEVERITY                           PIC X.            ENH773
003390         88  GENERAL-SEVERITY                    VALUE '1'.        ENH773
003400         88  MODERATE-SEVERITY                   VALUE '2'.        ENH773
003410         88  CRITICAL-SEVERITY                   VALUE '3'.        ENH773
003500*    05  NOTEPAD-LAST-PAGE                       PIC 9(02).        ENH773
003510*    05  NOTEPAD-DATA OCCURS 20 TIMES.                             ENH773
003520*        10  PAGE-NUMBER                         PIC 9(02).        ENH773
003530*        10  TEXT-AREA                           PIC X(950).       ENH773
003540     05  NOTEPAD-DATA.                                             ENH773
003550         10  TEXT-AREA                           PIC X(19000).     ENH773
003560     05  TIME-STAMP                              PIC X(26).       ENH1.5
003600*    05  FILLER                                  PIC X(43).       ENH1.5
003700     05  FILLER                                  PIC X(17).       ENH1.5
003800     05 AMI-PROCESSING-IND.                                        ENH1312
003900         10  AMI-BEGIN-DATE-IND                  PIC X(01).        ENH1312
004000             88 BEGIN-DATE-CHANGED               VALUE 'Y'.        ENH1312
004100         10  AMI-END-DATE-IND                    PIC X(01).        ENH1312
004200             88 END-DATE-CHANGED                 VALUE 'Y'.        ENH1312
004300         10  AMI-NOTE-SEVERITY-IND               PIC X(01).        ENH1312
004400             88  NOTE-SEVERITY-CHANGED           VALUE 'Y'.        ENH1312
004500         10  AMI-NOTEPAD-DATA-IND                PIC X(01).        ENH1312
004600             88 NOTEPAD-DATA-CHANGED             VALUE 'Y'.        ENH1312
