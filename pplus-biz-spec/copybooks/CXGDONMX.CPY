000100*& DOS 01
000200*01  NAME-INQ-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH1260  7962  2016  EXPANDED NAME FUNCTIONALITY               *
000900*                                                                *
001000*=================================================================
001100     03  NUMBER-OF-OCCURRENCES   PIC 999.
001200     03  NAME-RECORDS            OCCURS 200 TIMES.
001300         04  NAME-RECORD.        COPY CIUAONM1 SUPPRESS.
