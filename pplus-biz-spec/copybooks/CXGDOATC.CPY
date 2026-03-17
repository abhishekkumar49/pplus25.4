000100*& DOS 01
000200*01  ATCC-TRANSACTION-REQUESTS.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*  ENH1249 2135  2015      APPOINTMENT INTERFACE PROCESSING      *
000900*=================================================================
001000     02 ERROR-COMPANY-CODE           PIC X(3).
001100     02 ACCEPT-REJECT-ORDERINFO.
001200       03 ORDERINFO.
001300         05 ACCOUNT-ID               PIC 9(11).
001400         05 USER-ID                  PIC X(12).
001500         05 NUMBER-OF-RECORDS        PIC 9(5).
001600     02 PASS-FAIL-TRANS-IMP-ST.
001700       03 ACCOUNT                    PIC X(50).
001800       03 RUN-DATE                   PIC X(50).
001900     02 PASS-FAIL-SUMMARY.
002000       03 SUMMARY-TAG.
002100         05 BATCH-NUMBER             PIC 9(6).
002200         05 NUMBER-OF-ORDERS         PIC 9(5).
002300         05 COMPLETE                 PIC 9(5).
002400         05 INCOMPLETE               PIC 9(5).
002500         05 REJECTED                 PIC 9(5).
002600     02 ATCC-TRANSACTION-RECORDS OCCURS 67 TIMES.
002700       03 ATCC-TRANSACTION-DATA.
002800         05 ACCEPT-REJECT.
002900           10 ORDER-NODE.
003000             15 ORDER-DETAILS.
003100               20 CLIENT-ORDER-NUM   PIC X(25).
003200               20 ORDER-NUMBER       PIC X(11).
003300               20 ORDER-SEQUENCE     PIC X(15).
003400               20 ORDER-STATUS       PIC X(60).
003500               20 MODIFIED-DATE      PIC X(22).
003600               20 COMMENT            PIC X(4000).
003700           10 ITEM-DETAILS.
003800             15 ITEM.
003900               20 ITEM-NUMBER        PIC 9(15).
004000               20 TAX-ID             PIC X(11).
004100               20 SERVICE-INFO       PIC X(60).
004200               20 FTYPE              PIC X(1).
004300               20 JURIS              PIC X(2).
004400               20 JURIS-DESC         PIC X(40).
004500               20 SPONSORING-COMPANY PIC X(50).
004600               20 STATUS-INFO        PIC X(60).
004700               20 STATUS-C           PIC X(2).
004800               20 MODIFIED-DT        PIC X(22).
004900               20 ITEM-COMMENT       PIC X(2000).
005000           10 LOAS.
005100             15 LOA.
005200               20 DESCRIPTION        PIC X(200).
005300               20 NIPR-CODE          PIC 9(5).
005400               20 EFFECTIVE-DATE     PIC X(10).
005500               20 REASON             PIC X(4000).
005600               20 TARGET             PIC X(100).
005700               20 ADDED-DATE         PIC X(30).
005800         05 PASS-FAIL.
005900           10 ORDERS-TAG.
006000             15 CLIENT-ORDER-NUMBER  PIC 9(11).
006100             15 REGED-ORDER-NUMBER   PIC 9(11).
006200             15 PRODUCER             PIC X(100).
006300             15 FILING               PIC X(15).
006400             15 STATUS-DESCRIPTION   PIC X(500).
006500             15 STATUS-CODE          PIC 9(4).
006600             15 ERROR-STATUS-DESC    PIC X(500).
006700         05 TIME-STAMP               PIC X(26).
006800       03 ERROR-IND                  PIC X(1) VALUE SPACES.
006900             88 ERROR-OCCURRED          VALUE 'Y'.
007000
