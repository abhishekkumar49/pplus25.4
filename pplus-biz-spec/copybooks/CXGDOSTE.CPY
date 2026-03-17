000100*& DOS 01
000200*01  AGT-STATE-EARN-INQ-RET-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME      YEAR          ENHANCEMENT DESCRIPTION      *
000700* -------- -----    ----  ---------------------------------------*
000800* ENH1148  2695     2018        STATE TAX WITHHOLDING            * ENH1280
000900*================================================================*
001300   02  NUMBER-OF-OCCURRENCES         PIC 999.
001400   02  AGENT-STATE-EARN-INDEX-AREA OCCURS 50 TIMES.
001500       03  AGENT-STATE-EARN-RECORD.     COPY CIUAOSTE SUPPRESS.
