000100*& DOS 01
000200*01  AGREEMENT-FLEX-COMP-DATA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*ENH1146 CT07962 1/14  FLEXIBLE COMPENSATION (AMI PROCESSING)    *
000900*ENH1146B  Z2135 7/14  FLEXCOMP AMI FIX TO ENSURE THAT WHOLE     *ENH1146B
001000*                      PRODUCT GROUPING RECORD IS PASSED AT ONE  *ENH1146B
001100*                      INSTANCE                                  *ENH1146B
001220*================================================================*
001400     02  AGENT-COMMISSION-KEY.
001500         03  COMPANY-CODE                  PIC X(03).
001600         03  COMMISSION-AGENT-NUMBER.
001700             04  AGENT-ID                  PIC X(10).
001800             04  AGENT-PROFILE             PIC X(03).
001900         03  TERMINATION-DATE.
002000             04  TERMINATION-YYYY          PIC 9(04).
002100             04  TERMINATION-MM            PIC 9(02).
002200             04  TERMINATION-DD            PIC 9(02).
002210         03  TERMINATION-DATE-R            REDEFINES
002220             TERMINATION-DATE              PIC 9(08).
005327*    02  FLEX-COMP-DATA.                                          ENH1146B
005330     02  FLEX-COMP-DATA             OCCURS  99 TIMES.             ENH1146B
005400         03  PRODUCT-GROUPING              PIC X(02).
005500         03  FLEX-COMP-SCHEMA-TYPE         PIC X(02).
005600         03  FLEX-COMP-SCHEMA-ID           PIC 9(09).
005700         03  FLEX-COMP-SCHEMA-ID-ALFA REDEFINES                   ENH1146B
005800             FLEX-COMP-SCHEMA-ID           PIC X(9).              ENH1146B
