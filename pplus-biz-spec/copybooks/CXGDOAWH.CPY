000100*& DOS 01
000200*01  AGT-STATE-TAX-INDEX.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*================================================================*
000900     05  STATE-TAX-EXEMPT-KEY.
001000         10  COMPANY-CODE                 PIC X(3).
001100         10  AGENT-ID                     PIC X(10).
001200         10  STATE-CODE                    PIC X(4).
001300         10  STATE-EXEMPT-INDICATOR        PIC X(1).
001400         10  OVERRIDE-PERCENT              PIC S9(3)V99 COMP-3.
001500         10  EXEMPTION-TERMINATION         PIC 9(08).
