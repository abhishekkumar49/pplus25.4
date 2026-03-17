000100*& DOS 01
000200*01  AGENT-ACHIEVEMENT-DATA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*ENH1031 CT07962 5/10  ALTERNATE METHOD PROCESSING               *
000900* ENH1312 Z002664 01/21 IMPROVE AMI PROCESSING                   * 
001220*================================================================*
001602     05  AGENT-KEY.
001603         10  COMPANY-CODE                 PIC X(3).
001604         10  AGENT-ID                     PIC X(10).
024200     05  ACHIEVEMENT-AREA.
024300         10  ACHIEVEMENT-CODE             PIC XX.
024400         10  ACHIEVEMENT-YEARS            PIC 99.
024500         10  ACHIEVEMENT-DATE.
024600             15  ACHIEVEMENT-YYYY         PIC 9(4).
024700             15  ACHIEVEMENT-MM           PIC 99.
024710         10  ACHIEVEMENT-DATE-R           REDEFINES
024720             ACHIEVEMENT-DATE             PIC 9(6).
024721         10  ACHIEVEMENT-DATE-RF          REDEFINES
024722             ACHIEVEMENT-DATE.
024730             15  ACHIEVEMENT-YYYY-R       PIC X(4).
024740             15  ACHIEVEMENT-MM-R         PIC X(2).
024750     05  TIME-STAMP                       PIC X(26).
024800     05 AMI-PROCESSING-IND.                                        ENH1312
024900         10 ACHIEVEMENT-CODE-IND          PIC X(01).               ENH1312
025000            88 ACHIEVEMENT-CODE-CHANGED   VALUE 'Y'.               ENH1312
025100         10 ACHIEVEMENT-DATE-IND          PIC X(01).               ENH1312
025200            88 ACHIEVEMENT-DATE-CHANGED   VALUE 'Y'.               ENH1312
025300         10 ACHIEVEMENT-YEARS-IND         PIC X(01).               ENH1312
025400            88 ACHIEVEMENT-YEARS-CHANGED  VALUE 'Y'.               ENH1312
