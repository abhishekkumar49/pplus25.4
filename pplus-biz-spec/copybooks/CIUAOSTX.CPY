000100*& DOS 01
000200*01  AGT-STATE-TAX-EXEMPT.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH1280  2695  2018  AGENT WITHHOLDING TAX
000810* P5332    2622  2019  ADJ OVERRIDE-PERCENT SIZE
000820* ENH1312  2664  2021  IMPROVE AMI PROCESSING                    *
000900*================================================================*
001000     05  AGT-STATE-TAX-EXEMPT-KEY.
001100         10  COMPANY-CODE                 PIC X(3).
001200         10  AGENT-ID                     PIC X(10).
001300         10  STATE-CODE                   PIC X(3).
001400     05  AGT-STATE-TAX-EXEMPT-DATA.
001500         10 STATE-EXEMPT-INDICATOR        PIC X(1).
001600            88 STATE-TAX-EXEMPT           VALUES 'Y'.
001700            88 STATE-TAX-NOT-EXEMPT       VALUES 'N'.
001800*         10 OVERRIDE-PERCENT              PIC S9(3)V99 COMP-3.
001810         10 OVERRIDE-PERCENT       PIC S9(3)V9(4) USAGE COMP-3.    P5332
001900         10 EXEMPTION-TERM-DATE           PIC 9(08).
002000     05 AMI-PROCESSING-IND.                                        ENH1312
002100         10 AMI-STATE-EXEMPT-IND            PIC X(01).             ENH1312
002200            88 STATE-EXEMPT-CHANGED         VALUE 'Y'.             ENH1312
002300         10 AMI-OVERRIDE-PERCENT-IND        PIC X(01).             ENH1312
002400            88 OVERRIDE-PERCENT-CHANGED     VALUE 'Y'.             ENH1312
002500         10 AMI-EXEMPTION-TERM-DATE-IND     PIC X(01).             ENH1312
002600            88 EXEMPTION-TERM-DATE-CHANGED  VALUE 'Y'.             ENH1312
