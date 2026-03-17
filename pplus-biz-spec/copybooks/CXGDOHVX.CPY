000100*& DOS 01
000200*01  ONLINE-COMP-HIER-VALIDATION-REQUEST.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*  ENH #   NAME  YEAR            ENHANCEMENT DESCRIPTION         *
000900*  ENH905  2135   2008            LICENSING AND APPOINTMENTS     *
001000*================================================================*
001100     10  CH-COMP-CODE               PIC X(03).
001200     10  CH-AGENT-ID                PIC X(10).
001300     10  CH-ERROR-IND               PIC X(01).
001400     10  CH-INPUT-AREA.
001500         15  CH-INP-PROFILE         PIC X(03).
001600         15  CH-INP-EFFECTIVE-DATE  PIC 9(08).
001700     10  CH-ERROR-MSG-AREA OCCURS 50 TIMES.
001800         15  CH-ERROR-MSG-TXT       PIC X(75).
