000100*& DOS 01
000200*01  BGCHECKS-INQ-RETURN-AREA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS
000500*================================================================*
000600*  ENH #   NAME  YEAR            ENHANCEMENT DESCRIPTION
000700*  ENH1247 7962  2015   PRODUCER ONBOARDING - BACKGROUND CHECKS
000800*================================================================*
000900     02  AGENT-BCGCHCK-HEADER.
001000         03  NUMBER-OF-OCCURRENCES       PIC 999.
001100         03  MORE-OCCURS-INDICATOR       PIC X.
001200             88  MORE-OCCURRENCES-EXIST  VALUE 'Y'.
001300             88  NO-MORE-OCCURRENCES-EXIST 
001310                                         VALUE 'N'.
001400         03  PREV-OCCURS-INDICATOR       PIC X.
001500             88  PREV-OCCURRENCES-EXIST  VALUE 'Y'.
001600             88  NO-PREV-OCCURRENCES-EXIST 
001610                                         VALUE 'N'.
001700         03  NEXT-KEY                    PIC X(100).
001800         03  PREV-KEY                    PIC X(100).
001900     02  AGENT-BGCHECKS OCCURS 200 TIMES.
002000         05  MSTR-COMPANY-CODE           PIC X(03).
002100         05  MSTR-AGENT-ID               PIC X(10).
002200         05  COMPANY-CODE                PIC X(03).
002300         05  AGENT-ID                    PIC X(10).
002400         05  REQUEST-TYPE                PIC X(1).
002500         05  REQUEST-STATUS              PIC X(1).
002600         05  REQUEST-DATE                PIC 9(08).
002700         05  REQUEST-COMPLTN-DATE        PIC 9(08).
002800         05  RESULTS                     PIC X(1).
002900         05  VENDOR                      PIC X(1).
003000         05  TIME-STAMP                  PIC X(26).       
003100         05  LAST-CHG-OPERATOR           PIC X(8).
003200         05  LAST-CHG-DTE                PIC 9(08).
