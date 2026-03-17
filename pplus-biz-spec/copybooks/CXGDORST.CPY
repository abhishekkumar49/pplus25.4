000100*& DOS 01
000200*01  TRX-HIST-RESTORE-RQST-RESP.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000000* ENH1003  7962  2011  ARCHIVING                                 *
001200*=================================================================
002000     05  COMPANY-CODE                    PIC X(3).
002100     05  POLICY-NUMBER                   PIC X(15).
002200     05  RESTORED-POLICY-HISTORY-CNT     PIC S9(11) COMP-3.
002300     05  RESTORED-AGENT-HISTORY-CNT      PIC S9(11) COMP-3.
