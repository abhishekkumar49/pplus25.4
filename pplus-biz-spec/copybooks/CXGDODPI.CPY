000100*& DOS 01
000200*01  DPL-INDEX-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH1143  7962  2013  PRODUCT TRAINING VALIDATION               *
000900*=================================================================
000910   03  MESSAGE-INDICATORS.
000920       05  NO-DISTRIBUTORS-IND        PIC X(1).
000930           88  NO-DISTRIBUTORS-FOUND  VALUE 'Y'.
000940       05  NO-PRODUCT-LINES-IND       PIC X(1).
000950           88  NO-PRODUCT-LINES-FOUND VALUE 'Y'.
000960       05  HIERARCHY-ISSUES-IND       PIC X(1).
000961           88  HIERARCHIES-HAVE-ISSUES    
000962                                      VALUE 'Y'.
001000   03  NUMBER-OF-OCCURRENCES          PIC 9999.
001100   03  DISTRIBUTOR-PRODUCT-LINE-INDEX OCCURS 5000 TIMES.
001200       05  DISTRIBUTOR-TAX-ID         PIC X(10).
001300       05  DISTRIBUTOR-NAME           PIC X(105).
001400       05  DISTRIBUTOR-PRODUCT-LINE   PIC X(02).
