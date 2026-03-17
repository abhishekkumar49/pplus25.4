000100*& DOS 01
000200*01  AGENT-COMMUNICATION-NUMBERS.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*ENH1032 CT07962 5/10  ALTERNATE METHOD PROCESSING               *
001220*================================================================*
001602     05  AGENT-KEY.
001603         10  COMPANY-CODE                 PIC X(3).
001604         10  AGENT-ID                     PIC X(10).
028045     05  CLIENT-CENTRIC-DATA.
028050         10 COMMUNICATION-TYPE            PIC XX.
028060         10 COMMUNICATION-NUM             PIC X(50).
028070     05  TIME-STAMP                       PIC X(26).
