000100*& DOS 01
000200*01  MASS-TERMINATION-REQUEST.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH829 CT07962 02/10 MASS TERMINATION FUNCTIONALITY            * ENH829
000810*ENH1154 Z002135 06/16 APPOINTMENT AT OPERATING COMPANY LEVEL    * ENH1154
000820*ENH1406 Z002138 2024  MASS AGENT TERMINATION THROUGH AMI        *
000900*================================================================*
001000     05  MASS-TERMINATION-REQUEST.
001100         10  COMPANY-CODE                      PIC X(03).          
001200         10  MASTER-AGENT-ID                   PIC X(10).
001300*        10  AGENT-ID-LIST.                                        ENH1154
001400*            15  AGENT-ID                      PIC X(10)           ENH1154
001500*                                              OCCURS 50 TIMES.    ENH1154
001510         10  AGENT-ID-LIST  OCCURS 50 TIMES.                       ENH1154
001520             15  COMPANY-CD                    PIC X(03).          ENH1154
001530             15  AGENT-ID                      PIC X(10).          ENH1154
001540
001600         10  TERMINATION-ACTION                PIC X(01).
001700             88  TERM-ALL-APPTS                VALUE '1'.
001800             88  TERM-ALL-RECORDS-EXCEPT-APR   VALUE '2'.          ENH1406
001900             88  TERM-ALL-AUTHORIZATIONS       VALUE '3'.
002000             88  TERM-ALL-AGREEMENTS           VALUE '4'.
002100             88  TERM-AGENT-ONLY               VALUE '5'.
002200             88  TERM-ALL-AGENT-RECORDS        VALUE '6'.
002300             88  TERM-ALL-RECORDS              VALUE '7'.
002310             88  VALID-TERMINATION-ACTION      VALUES '1' '2' '3'  ENH1406
002320                                               '4' '5' '6' '7'.
002400         10  TERMINATION-DATE.
002500             15  TERMINATION-YYYY              PIC 9(04).
002600             15  TERMINATION-MM                PIC 9(02).
002700             15  TERMINATION-DD                PIC 9(02).
002800         10  TERMINATION-REASON                PIC X(02).
002900         10  TERMINATE-DOWNLINE-SW             PIC X(01).
003000             88  TERMINATE-DOWNLINES           VALUE 'Y'.
003100             88  DONT-PROCESS-DOWNLINES        VALUES 'N' ' '.
003200             88  VALID-TERM-DOWNLINE           VALUES 'Y' 'N' ' '.
003300         10  RECOUP-SW                         PIC X(01).
003400             88  RECOUP-ADVANCES               VALUE 'Y'.
003500             88  LEAVE-ADVANCES                VALUES 'N' ' '.
003600             88  VALID-RECOUP                  VALUES 'Y' 'N' ' '.
003700         10  REVERT-TO-IND                     PIC X(01).
003800             88  REVERT-TO-HOME-OFFICE         VALUE 'H'.
003900             88  REVERT-TO-OTHER-AGENT         VALUE 'O'.
004000             88  REVERT-TO-SELF                VALUE 'S'.
004100             88  VALID-REVERT-TO               VALUES 'H' 'O' 'S'
004110                                               ' '.
004200         10  REVERT-TO-AGENT-ID                PIC X(10).
004300         10  REVERT-TO-AGENT-PROFILE           PIC X(03).
004400         10  REVERSION-OVERRIDE-SW             PIC X(01).
004500             88  OVERRIDE-REVERSION-RULES      VALUE 'Y'.
004600             88  USE-CURRENT-REVERSION-RULES   VALUES 'N' ' '.
004700             88  VALID-REVERT-OVRD             VALUES 'Y' 'N' ' '.
004800         10  MASS-TERM-IND                     PIC X(01).          ENH1154
004900             88 TERMINATE-MASTER-APPT-DATA     VALUE 'Y'.          ENH1154
005000             88 BYPASS-MASTER-APPT-DATA        VALUE 'N' SPACES.   ENH1154
