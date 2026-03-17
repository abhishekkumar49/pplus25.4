000100*& DOS 01
000200*01  DISTRIBUTOR-PROD-LINE-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH1143  7962  2013  PRODUCT TRAINING VALIDATION               *
000900*================================================================*
001000     05  DISTRIBUTOR-PROD-LINE-KEY.
001100         10  MSTR-COMPANY-CODE             PIC X(03).
001200         10  MSTR-AGENT-ID                 PIC X(10).
001300         10  PRODUCT-LINE                  PIC X(02).
001400     05  LAST-CHANGE-OPERATOR              PIC X(08).
001500     05  LAST-CHANGE-DATE.
001600         10  LAST-CHANGE-YYYY              PIC 9(04).
001700         10  LAST-CHANGE-MM                PIC 9(02).
001800         10  LAST-CHANGE-DD                PIC 9(02).
001900     05  LAST-CHANGE-DATE-R                REDEFINES
002000         LAST-CHANGE-DATE                  PIC 9(08).
002100     05  TIME-STAMP                        PIC X(26).            
