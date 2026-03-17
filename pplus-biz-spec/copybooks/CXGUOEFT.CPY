000100*& DOS 01
000200*01  AGENT-EFT-ALLOCATION-DATA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*ENH1275   2595  10/17  EFT ALLOCATION AMI PROCESSING            *
000900*================================================================*
001000     05  AGENT-KEY.
001100         10  COMPANY-CODE                 PIC X(3).
001200         10  AGENT-ID                     PIC X(10).
001300     05  ALLOCATION-AREA.
001400         10 EFT-PRIORITY-NUMBER           PIC 9(02).
001500         10 ALLOCATION-TYPE               PIC X(01).
001600         10 ALLOCATION-AMOUNT             PIC S9(9)V9(2) COMP-3.
001700         10 EFT-ACCOUNT-TYPE              PIC X(01).
001800         10 TRANS-ROUTE-NUM               PIC X(09).
001900         10 ACCOUNT-NUM                   PIC X(68).
002000         10 EFT-STATUS                    PIC X(01).
002100     05  TIME-STAMP                       PIC X(26).
 		   05  AMI-PROCESSING-IND.                                       ENH1312
               10  AMI-ALLOCATION-TYPE-IND      PIC X(01).               ENH1312
                   88 ALLOCATION-TYPE-CHANGED   VALUE 'Y'.               ENH1312
               10  AMI-ALLOCATION-AMOUNT-IND    PIC X(01).               ENH1312
                   88 ALLOCATION-AMOUNT-CHANGED VALUE 'Y'.               ENH1312
               10  AMI-EFT-ACCOUNT-TYPE-IND     PIC X(01).               ENH1312
                   88 EFT-ACCOUNT-TYPE-CHANGED  VALUE 'Y'.               ENH1312
               10  AMI-TRANS-ROUTE-NUM-IND      PIC X(01).               ENH1312
                   88 TRANS-ROUTE-NUM-CHANGED   VALUE 'Y'.               ENH1312
               10  AMI-ACCOUNT-NUMBER-IND       PIC X(01).               ENH1312
                   88 ACCOUNT-NUMBER-CHANGED    VALUE 'Y'.               ENH1312
               10  AMI-EFT-STATUS-IND           PIC X(01).               ENH1312
                   88 EFT-STATUS-CHANGED        VALUE 'Y'.               ENH1312