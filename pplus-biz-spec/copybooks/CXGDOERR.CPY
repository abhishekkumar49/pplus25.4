000100*& DOS 01
000200*01  VALIDATION-WARNING-ERROR-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*ENH1273 Z002135 08/17 PRODUCER VALIDATION                       * ENH1273
000900*================================================================*
001000    03  ERROR-WARNING-PROCESS-IND PIC X(01) VALUE SPACES.
001100        88 ERR-CODE            VALUE 'E'.
001200        88 WARN-CODE           VALUE 'W'.
001300    03  NUMBER-OF-OCCURRENCES     PIC 999.
001400    03  ERROR-DATA-AREA OCCURS 999 TIMES.
001500        05  COMPANY-CODE          PIC X(03).
001600        05  POLICY-NUMBER         PIC X(15).
001700        05  PRODUCER-GROUP        PIC X(02).
001800        05  LEVEL1-AGENT-ROLE-CD  PIC X(02).
001900        05  LEVEL1-AGENT-ID       PIC X(10).
002000        05  LEVEL1-AGENT-PROFILE  PIC X(03).
002100        05  AGENT-ID              PIC X(10).
002200        05  AGENT-PROFILE         PIC X(03).
002300        05  HIERARCHY-LEVEL       PIC 9(02).
002400        05  STATE-CODE            PIC X(03).
002500        05  VALIDATION-DATE       PIC X(08).
002600        05  LICENSE-LOA           PIC X(03).
002700        05  APPT-LOA              PIC X(03).
002800        05  COUNTY-CODE           PIC X(06).
002900        05  FINRA-SERIES-CODE     PIC X(02).
003000        05  PRODUCT-TRAINING      PIC X(06).
003100        05  ERROR-CODE            PIC X(04).
003200        05  ERROR-DESCRIPTION     PIC X(32).
