000100*& DOS 01
000200*01  PAYEE-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*  ENH1.5  KLP   10/02 DATA INTEGRITY                            *
000900*  ENH688  KJS   02/05 ASSIGNEE PROCESS                          *
000910* ENH1102   2135 10/11 EXPANSION OF ACCOUNT NUMBER FIELD         *ENH1102
000920*PPLUS-203 2135  10/13 INCREASE THE LENGTH OF ASSIGNMENT         * P203
000930*                      PAY FREQUENCY FROM 1 TO 2 BYTES           * P203
000940*PPLUS-53  2135  08/14 CHANGING ROUTING NUMBER FROM DECIMAL TO   * P53
000950*                      CHARCTER VARIABLE                         * P53
000960*PPLUS-77  7962  08/14 ADD EFT INDICATOR TO DISTINGUISH CHECKING * P77
000970*                      AND SAVINGS ACCOUNTS                      * P77
000980* ENH1328  2622  04/21 AUTOMATED BALANCE PROCESSING              * ENH1328
001000*================================================================*
001300     05  PAYEE-KEY.
001400         10 COMPANY-CODE              PIC X(3).
001500         10 AGENT-ID                  PIC X(10).
001600         10 SEGMENT-ID                PIC XX.
001700             88 PAYEE-SEGMENT-ID      VALUE 'PA'.
001800         10 PAYEE-TAX-ID.
001900             15 TAX-NUMBER            PIC X(15).
002000             15 TAX-SUFFIX            PIC X.
002100         15 FILLER                    PIC X(14).
002200     05  EFFECTIVE-DATE.
002300         10  EFFECTIVE-YYYY               PIC 9(4).
002400         10  EFFECTIVE-MM                 PIC 99.
002500         10  EFFECTIVE-DD                 PIC 99.
002510     05  EFFECTIVE-DATE-R                 REDEFINES
002520         EFFECTIVE-DATE                   PIC 9(8).
002600     05  LAST-CHANGE-OPERATOR             PIC X(08).
002700     05  LAST-CHANGE-DATE.
002800         10  LAST-CHANGE-YYYY             PIC 9(4).
002900         10  LAST-CHANGE-MM               PIC 99.
003000         10  LAST-CHANGE-DD               PIC 99.
003010     05  LAST-CHANGE-DATE-R               REDEFINES
003020         LAST-CHANGE-DATE                 PIC 9(8).
003100     05  LAST-STATUS-CHANGE-DATE.
003200         10  LAST-STATUS-CHANGE-YYYY      PIC 9(4).
003300         10  LAST-STATUS-CHANGE-MM        PIC 99.
003400         10  LAST-STATUS-CHANGE-DD        PIC 99.
003410     05  LAST-STATUS-CHANGE-DATE-R        REDEFINES
003420         LAST-STATUS-CHANGE-DATE          PIC 9(8).
003500     05  PAYEE-STATUS                     PIC X.
003600         88  ACTIVE-STATUS                VALUE 'A'.
003700         88  INACTIVE-STATUS              VALUE 'I'.
003800         88  TERMINATED-STATUS            VALUE 'T'.
003900     05  PAYEE-PAYMENT-METHOD             PIC X.
004000         88  CASH-PAYMENT                 VALUE 'C'.
004100         88  ELECTRONIC-FUNDS-PAYMENT     VALUE 'E'.
004200*    05  PAYEE-TRANSIT-ROUTING            PIC 9(9).                P53
004210     05  PAYEE-TRANSIT-ROUTING            PIC X(9).                P53
004300*    05  PAYEE-ACCOUNT-NUMBER             PIC X(16).              ENH1102
004310     05  PAYEE-ACCOUNT-NUMBER             PIC X(68).              ENH1102
004400     05  PAYEE-NAME.
004500         10  LAST-NAME                    PIC X(35).
004600         10  FIRST-NAME                   PIC X(25).
004700         10  NAME-PREFIX                  PIC X(10).
004800         10  NAME-SUFFIX                  PIC X(10).
004900     05  PAYEE-ADDRESS.
005000         10  ADDRESS-LINE-1               PIC X(35).
005100         10  ADDRESS-LINE-2               PIC X(35).
005200         10  ADDRESS-LINE-3               PIC X(35).
005300         10  ADDRESS-LINE-4               PIC X(35).
005400         10  ADDRESS-LINE-5               PIC X(35).
005401         10  CITY-STATE  REDEFINES ADDRESS-LINE-5.
005402             15  CITY-CODE                PIC X(30).
005500             15  STATE-CODE               PIC X(3).
005501             15  FILLER                   PIC X(2).
005600         10  ZIP-POSTAL-CODE.
005700             15  ZIP-PREFIX               PIC X(5).
005800             15  ZIP-SUFFIX               PIC X(4).
005801             15  FILLER                   PIC X(6).
005900         10  COUNTRY-CODE                 PIC XX.
006000     05  PAYEE-DEFINITION-CODE            PIC X.
006100         88  DOLLAR-BASIS                 VALUE 'A'.
006200         88  PERCENT-BASIS                VALUE 'P'.
006300     05  FIRST-YR-RENEW-CODE              PIC X.
006400         88  FIRST-YEAR-ONLY              VALUE 'F'.
006500         88  RENEWAL-ONLY                 VALUE 'R'.
006600         88  ALL-COMMISSIONS              VALUE 'A'.
006700     05  PAYEE-AMOUNT                     PIC S9(9)V99 COMP-3.
006800     05  PAYEE-PERCENT   REDEFINES   PAYEE-AMOUNT
006900                                          PIC S9(9)V99 COMP-3.
007000     05  EARNINGS-AREA OCCURS 7 TIMES.
007100         10  TAXABLE-EARNINGS             PIC S9(9)V99 COMP-3.
007200         10  NONTAXABLE-EARNINGS          PIC S9(9)V99 COMP-3.
007300     05  TAXABLE-IND                      PIC X.
007400         88  EARNINGS-ARE-TAXABLE         VALUE 'Y'.
007500         88  EARNINGS-NOT-TAXABLE         VALUE 'N'.
007600     05  CORP-NAME                        PIC X(80).
007700     05  PAY-CODE                         PIC X.
007800         88  PAY-INDIVIDUAL               VALUE 'I'.
007900         88  PAY-CORPORATION              VALUE 'C'.
008000     05  USER-AREA-1                      PIC X(60).
008100     05  USER-AREA-2                      PIC X(60).
008200     05  SSN-VERIFY-IND                   PIC X(01).
008210         88  SSN-VERIFY-YES               VALUE 'Y'.
008220         88  SSN-VERIFY-NO                VALUE 'N'.
008230     05  TIME-STAMP                       PIC X(26).              ENH1.5
008240     05  ASSG-PRIORITY-NUMBER             PIC 99.                 ENH688
008250         88 VALID-ASSG-PRIORITY           VALUES 01 THRU 99.      ENH688
008260     05  ASSG-HOLD-INDICATOR              PIC X.                  ENH688
008270         88 VALID-ASSG-HOLD-INDICATOR     VALUES  ' ' 'Y'.        ENH688
008280         88 ASSG-HOLD-INDICATOR-YES       VALUE 'Y'.              ENH688
008290*    05  ASSG-PAYMENT-FREQUENCY           PIC X.                  ENH688
008300     05  ASSG-PAYMENT-FREQUENCY           PIC X(2).                P203
008400     05  ASSG-BALANCE                     PIC S9(9)V99 COMP-3.    ENH688
008500     05  ASSG-MIN-AMOUNT-OVERRIDE         PIC S9(9)V99 COMP-3.    ENH688
008600     05  ASSG-NEXT-PAYMENT-DATE.                                  ENH688
008700         10  ASSG-NEXT-PAYMENT-YYYY       PIC 9(4).               ENH688
008800         10  ASSG-NEXT-PAYMENT-MM         PIC 99.                 ENH688
008900         10  ASSG-NEXT-PAYMENT-DD         PIC 99.                 ENH688
009000     05  ASSG-NEXT-PAYMENT-DATE-R    REDEFINES                    ENH688
009100         ASSG-NEXT-PAYMENT-DATE           PIC 9(8).               ENH688
009200     05  EFT-IND                          PIC X.                   P77
009300         88  CHECKING-ACCOUNT             VALUE 'C'.               P77
009400         88  SAVINGS-ACCOUNT              VALUE 'S'.               P77
009500     05 REVOCABLE-ASSIGN-IND              PIC X(01).              ENH1328
009600     05 ASSIGNMENT-LIMIT                  PIC S9(9)V99 COMP-3.    ENH1328
009700     05 REMAINING-AMT                     PIC S9(9)V99 COMP-3.    ENH1328
009800*    05  FILLER                           PIC X(2).               ENH688
009900*    05  FILLER                           PIC X(28).              ENH1.5
