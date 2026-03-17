000100*& DOS 01
000200*01  HIER-COMM-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  -------------------------------------------
000800* V-D225  1726 2006  FIXED LENGTH OF RETURN STATUS FIELD.        * V-D225
000900*=================================================================
001000   02  ACTION-CODE        PIC X(1).
001100   02  TASK-KEY-IN        PIC S9(11) COMP-3.
001200   02  DEBUG-IND          PIC X(1).
001300       88  DEBUG-ON       VALUE 'Y'.
001400   02  ERROR-COUNT        PIC S9(9) COMP.
001500   02  SUCCESS-COUNT      PIC S9(9) COMP.
001600*  02  RETURN-STATUS      PIC X(08).                               V-D225
001700*      88  SUCCESSFUL     VALUE '        '.                        V-D225
001800*      88  OPEN-FAILURE   VALUE 'OPENFAIL'.                        V-D225
001900*      88  SELECT-FAILURE VALUE 'SELFAIL'.                         V-D225
002000*      88  UPDATE-FAILURE VALUE 'UPDTFAIL'.                        V-D225
002100*      88  PROCESS-FAILURE                                         V-D225
002200*                         VALUE 'FAILURE '.                        V-D225
002300*      88  HIERARCHY-FAILURE                                       V-D225
002400*                         VALUE 'HIERFAIL'.                        V-D225
002500   02  RETURN-STATUS      PIC X(04).                               V-D225
002600       88  SUCCESSFUL     VALUE '    '.                            V-D225
002700       88  OPEN-FAILURE   VALUE 'OFAI'.                            V-D225
002800       88  SELECT-FAILURE VALUE 'SFAI'.                            V-D225
002900       88  UPDATE-FAILURE VALUE 'UFAI'.                            V-D225
003000       88  PROCESS-FAILURE                                         V-D225
003100                          VALUE 'PFAI'.                            V-D225
003200       88  HIERARCHY-FAILURE                                       V-D225
003300                          VALUE 'HFAI'.                            V-D225
003400   02  RETURN-SQLCODE     PIC S9(9) COMP.
003500   02  RETURN-ERROR-CODE  PIC X(4).
