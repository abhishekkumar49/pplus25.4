000100*& DOS 01
000200*01  VSAM-DATA-AREA.
000300*01  VSAM-RECORD-AREA.
000400******************************************************************
000500*                     M O D IF I C A T I O N S
000600*
000700*     *   MOD#      DATE     PGMR           DESCRIPTION
000800*     *  ------   --------   ----   ------------------------------
000810*       ENH780    02/18/2010 2135   INCREASE HIERARCHY LEVELS      ENH780
000820*       PPLUS-91  01/04/2011 7962   INCREASE DUE TO NEW SIZE OF    P91
000830*                                   NOTEPAD VIEW                   P91
000900******************************************************************
001000*    10  EXPANDED-VSAM-RECORD-AREA         PIC X(6003)             ENH780
001010*    10  EXPANDED-VSAM-RECORD-AREA         PIC X(8600)             ENH780
001020     10  EXPANDED-VSAM-RECORD-AREA         PIC X(19500)            P91
001100                                           VALUE SPACES.
