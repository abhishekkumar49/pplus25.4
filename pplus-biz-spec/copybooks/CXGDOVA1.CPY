      *& DOS 01
000100*01  DIST-TBL-VAL-COMM-AREA.
000200*================================================================*
000300*               E + S   M O D I F I C A T I O N S                *
000400*=================================================================
000500*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000600* -------- ----- ----  -------------------------------------------
000700*                                                                *
000800*=================================================================
000900* SPR #  DATE       ID    RLSE  DESCRIPTION                      *
001000* ------ -------- ------  ----  ---------------------------------*
001100*                                                                *
001200*ENH0784 01/30/2020 Z002664    VALIDATE DISTRIBUTION RECORD      *
001300*                              USING AUTHORIZE BUTTON            *
001400*================================================================*
032100     02  INPUT-COMPANY-CODE               PIC X(3).
032200     02  INPUT-AGENT-ID                   PIC X(10).
032300     02  INPUT-TABLE-ID                   PIC X(3).
032400     02  INPUT-TERMINATION-DATE           PIC X(10).
032500     02  RETURN-VALIDATION-STATUS-IND     PIC X.
032600         88  VALIDATION-SUCCESSFUL        VALUE 'Y'.
032700         88  VALIDATION-UNSUCESSFUL       VALUE 'N'.
032800         88  ERROR-HAS-OCCURRED           VALUE 'N'.
032900     02  RETURN-AUTH-REQUIRED-IND         PIC X.
033000         88  AUTHORIZATION-REQUIRED       VALUE 'Y'.
033100         88  AUTHORIZATION-NOT-REQUIRED   VALUE 'N'.
033200     02  RETURN-ERROR-AREA.
033300*        05  RETURN-ERROR-AREA-LEN        PIC S9(4) COMP.          ENH0784
033400*        05  RETURN-ERROR-AREA-TEXT       PIC X(632).              ENH0784
033401         05  RETURN-ERROR-ENTRIES   OCCURS 200 TIMES.              ENH0784
033402             10  ERR-CODE-LITERAL       PIC X(4).                  ENH0784
033403             10  ERR-DASH-LITERAL-1     PIC X.                     ENH0784
033404             10  ERR-SPACE-1            PIC X.                     ENH0784
033405             10  ERR-MESSAGE            PIC X(33).                 ENH0784
033406             10  ERR-DASH-LITERAL-2     PIC X.                     ENH0784
033407             10  ERR-SPACE-2            PIC X.                     ENH0784
033408             10  ERR-COMP-ELE-GRP       PIC X(6).                  ENH0784
033409             10  ERR-DASH-LITERAL-3     PIC X.                     ENH0784
033410             10  ERR-SPACE-3            PIC X.                     ENH0784
033411             10  ERR-PROD-OR-GRP        PIC X(8).                  ENH0784
033412             10  ERR-DASH-LITERAL-4     PIC X.                     ENH0784
033413             10  ERR-SPACE-4            PIC X.                     ENH0784
033414             10  ERR-BEGIN-DATE         PIC X(10).                 ENH0784
033415             10  ERR-DASH-LITERAL-5     PIC X.                     ENH0784
033416             10  ERR-SPACE-5            PIC X.                     ENH0784
033417             10  ERR-LINE-NUMBER        PIC X(8).                  ENH0784
033500         SKIP1
