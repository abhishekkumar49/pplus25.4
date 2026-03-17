000100*& DOS 01
000200*01  DEBT-MANAGE-GRP-AGENT-DATA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS
000500*================================================================*
000600*  ENH #     ID     YEAR            ENHANCEMENT DESCRIPTION      *
000700*  ENH1148 Z002621  2018            DEBT MANAGEMENT              *
000800*================================================================*
001200     05  DEBT-MGMT-GROUP.         COPY CIUAODGR.
001210     05  DEBT-MANAGE-GRP-AGENTS-TABLE.
001220       07  DEBT-MANAGE-GRP-AGENTS OCCURS 100 TIMES.
001300           10  AGENT-ID                      PIC X(10).
001400           10  OLD-DEBT-MGMT-GROUP-NUM       PIC S9(9) COMP.
