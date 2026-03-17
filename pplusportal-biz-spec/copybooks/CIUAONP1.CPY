      *& DOS 01
000200*01  NOTEPAD-RECORD.
      *================================================================*
      *                  COPYBOOK MODIFICATIONS                        *
      *================================================================*
      *  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
      * -------- ----- ----  ------------------------------------------*
      * ENH1.5   KLP  10/02  DATA INTEGRITY                            *
      * ENH773   2135 02/10  ENHANCEMENT TO ADD NOTES ON ACCOUNT LEVEL *
      * ENH835   7962 11/10  ENHANCEMENT TO ADD NOTES ON DISTRIBUTION  * ENH835
      *                      TABLE LEVEL                               * ENH835
      * ENH1312  Z002664 01/21 IMPROVE AMI PROCESSING
      *================================================================*

001300     05  NOTEPAD-KEY.
001400         10  COMPANY-CODE                        PIC X(03).
               10  POLICY-NUMBER                       PIC X(15).        ENH773
001500         10  AGENCY-NUMBER                       PIC X(06).
001600         10  AGENT-ID                            PIC X(10).
               10  DIST-TABLE-ID                       PIC X(03).        ENH835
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
           05  BEGIN-DATE.                                               ENH773
               10  BEGIN-YYYY                          PIC 9(04).        ENH773
               10  BEGIN-MM                            PIC 9(02).        ENH773
               10  BEGIN-DD                            PIC 9(02).        ENH773
           05  BEGIN-DATE-R                                              ENH773
               REDEFINES BEGIN-DATE                    PIC 9(08).        ENH773
           05  END-DATE.                                                 ENH773
               10  END-YYYY                            PIC 9(04).        ENH773
               10  END-MM                              PIC 9(02).        ENH773
               10  END-DD                              PIC 9(02).        ENH773
           05  END-DATE-R                                                ENH773
               REDEFINES END-DATE                      PIC 9(08).        ENH773
           05  NOTE-ORIGINATION                        PIC X.            ENH773
               88  PRODUCER-PORTAL                     VALUE 'P'.        ENH773
               88  PRIMARY-GUI                         VALUE 'W'.        ENH773
               88  ALTERNATE-METHOD-OF-INPUT           VALUE 'I'.        ENH773
           05  NOTE-RESOLUTION                         PIC X(50).        ENH773
           05  NOTE-SEVERITY                           PIC X.            ENH773
               88  GENERAL-SEVERITY                    VALUE '1'.        ENH773
               88  MODERATE-SEVERITY                   VALUE '2'.        ENH773
               88  CRITICAL-SEVERITY                   VALUE '3'.        ENH773
003500*    05  NOTEPAD-LAST-PAGE                       PIC 9(02).        ENH773
003300*    05  NOTEPAD-DATA OCCURS 20 TIMES.                             ENH773
001800*        10  PAGE-NUMBER                         PIC 9(02).        ENH773
003000*        10  TEXT-AREA                           PIC X(950).       ENH773
           05  NOTEPAD-DATA.                                             ENH773
               10  TEXT-AREA                           PIC X(19000).     ENH773
           05  TIME-STAMP                              PIC X(26).       ENH1.5
003600*    05  FILLER                                  PIC X(43).       ENH1.5
           05  FILLER                                  PIC X(17).       ENH1.5
           05 AMI-PROCESSING-IND.                                        ENH1312 
               10  AMI-BEGIN-DATE-IND                  PIC X(01).        ENH1312
                   88 BEGIN-DATE-CHANGED               VALUE 'Y'.        ENH1312
               10  AMI-END-DATE-IND                    PIC X(01).        ENH1312
                   88 END-DATE-CHANGED                 VALUE 'Y'.        ENH1312
               10  AMI-NOTE-SEVERITY-IND               PIC X(01).        ENH1312
                   88  NOTE-SEVERITY-CHANGED           VALUE 'Y'.        ENH1312 
               10  AMI-NOTEPAD-DATA-IND                PIC X(01).        ENH1312 
                   88 NOTEPAD-DATA-CHANGED             VALUE 'Y'.        ENH1312
                                                                        
