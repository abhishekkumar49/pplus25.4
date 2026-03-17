000100*& DOS 01
000200*01  PAY-ON-DEMAND-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME    YEAR          ENHANCEMENT DESCRIPTION         *
000700* -------- -----   ----  ----------------------------------------*
000800* ENH1243  Z002135 2016  PAY ON DEMAND                           *
000900*================================================================*
001000     05  POD-KEY.
001100         10  COMPANY-CODE               PIC X(03).
001200         10  AGENT-ID                   PIC X(10).
001300         10  MSTR-AGENT-ID              PIC X(10).
001400     05  CURRENT-GROSS-COMP             PIC S9(9)V99 COMP-3.
001500     05  OUTSTANDING-POD-AMT            PIC S9(9)V99 COMP-3.
001600     05  MISC-DEDUCTION-AMT             PIC S9(9)V99 COMP-3.
001700     05  DEFERRED-COMP                  PIC S9(9)V99 COMP-3.
001800     05  DEFICIT-ACCT-PAYOFF            PIC S9(9)V99 COMP-3.
001900     05  ASSIGNMENTS-AMT                PIC S9(9)V99 COMP-3.
002000     05  POD-PCT-ALLOWED                PIC S9(9)V99 COMP-3.
002100     05  MINIMUM-POD-AMT                PIC S9(9)V99 COMP-3.
002200     05  MAXIMUM-POD-AMT                PIC S9(9)V99 COMP-3.
002300     05  NET-POD-AVAIL                  PIC S9(9)V99 COMP-3.
002400     05  NUM-REQUEST-ALLOWED            PIC S9(2)    COMP-3.
002500     05  TIME-STAMP                     PIC X(26).
002600     05  PEND-GROSS-COMP                PIC S9(9)V99 COMP-3.
002700     05  NEXT-PAY-DATE.
002800         10  NEXT-PAY-DATE-YYYY         PIC 9(04).
002900         10  NEXT-PAY-DATE-MM           PIC 9(02).
003000         10  NEXT-PAY-DATE-DD           PIC 9(02).
003100     05  EARNINGS-ACCUMULATORS.
003200         10  FIRST-YEAR-COMMISSIONS-X.
003300             15 FIRST-YEAR-COMMISSIONS  PIC S9(9)V99 COMP-3.
003400         10  RENEWAL-COMMISSIONS-X.
003500             15 RENEWAL-COMMISSIONS     PIC S9(9)V99 COMP-3.
003600         10  MISC-COMPENSATION-X.
003700             15 MISC-COMPENSATION       PIC S9(9)V99 COMP-3.
003800         10  SECONDARY-ACCT-ONE-X.
003900             15  SECONDARY-ACCT-ONE     PIC S9(9)V99 COMP-3.
004000         10  SECONDARY-ACCT-TWO-X.
004100             15  SECONDARY-ACCT-TWO     PIC S9(9)V99 COMP-3.
004200         10  NON-COMMISSION-AMT-X.
004300             15  NON-COMM-AMT           PIC S9(9)V99 COMP-3.
004400     05  POD-OCCURRENCES                PIC S9(2)V   COMP-3.
004500     05  PAYMENT-METHOD                 PIC X(1).
