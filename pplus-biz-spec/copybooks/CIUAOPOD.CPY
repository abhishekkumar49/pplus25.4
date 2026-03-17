000100*& DOS 01
000200*01  PAY-ON-DEMAND-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME    YEAR          ENHANCEMENT DESCRIPTION         *
000700* -------- -----   ----  ----------------------------------------*
000800* ENH1243  Z002135 2016  PAY ON DEMAND                           *
000810* ENH1275  Z002595 2017 ENABLE MULTIPLE EFT ALLOCATION FOR       * ENH1275
000820*                      PRODUCER                                  * ENH1275
000830* ENH1148  Z002262 2018  DEBT MANAGEMENT                         * ENH1148
000840* PPLUS-72  Z2614  2022  END OF LINE CHARACTER ADJUST            *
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
001900     05  ADVANCE-INTEREST-CHARGES       PIC S9(9)V99 COMP-3.
002000     05  SECONDARY-INTEREST-CHARGES     PIC S9(9)V99 COMP-3.
002100     05  DEFERRED-INTEREST-CHARGES      PIC S9(9)V99 COMP-3.
002200     05  ASSIGNMENTS-AMT                PIC S9(9)V99 COMP-3.
002300     05  POD-PCT-ALLOWED                PIC S9(9)V99 COMP-3.
002400     05  MINIMUM-POD-AMT                PIC S9(9)V99 COMP-3.
002500     05  MAXIMUM-POD-AMT                PIC S9(9)V99 COMP-3.
002600     05  NET-POD-AVAIL                  PIC S9(9)V99 COMP-3.
002700     05  NUM-REQUEST-ALLOWED            PIC S9(2)    COMP-3.
002800     05  TIME-STAMP                     PIC X(26).
002900     05  PEND-GROSS-COMP                PIC S9(9)V99 COMP-3.
003000     05  NEXT-PAY-DATE.
003100         10  NEXT-PAY-DATE-YYYY         PIC 9(04).
003200         10  NEXT-PAY-DATE-MM           PIC 9(02).
003300         10  NEXT-PAY-DATE-DD           PIC 9(02).
003400     05  EARNINGS-ACCUMULATORS.
003500         10  FIRST-YEAR-COMMISSIONS-X.
003600             15 FIRST-YEAR-COMMISSIONS  PIC S9(9)V99 COMP-3.
003700         10  RENEWAL-COMMISSIONS-X.
003800             15 RENEWAL-COMMISSIONS     PIC S9(9)V99 COMP-3.
003900         10  MISC-COMPENSATION-X.
004000             15 MISC-COMPENSATION       PIC S9(9)V99 COMP-3.
004100         10  SECONDARY-ACCT-ONE-X.
004200             15  SECONDARY-ACCT-ONE     PIC S9(9)V99 COMP-3.
004300         10  SECONDARY-ACCT-TWO-X.
004400             15  SECONDARY-ACCT-TWO     PIC S9(9)V99 COMP-3.
004500         10  NON-COMMISSION-AMT-X.
004600             15  NON-COMM-AMT           PIC S9(9)V99 COMP-3.
004700     05  POD-OCCURRENCES                PIC S9(2)V   COMP-3.
004800     05  PAYMENT-METHOD                 PIC X(1).
004900     05  MPR-POD-ELIGIBILITY            PIC X(1).
005000     05  POD-EXCLUSION                  PIC X(1).
005100     05  EFT-STATUS                     PIC X(01).                 ENH1275
005200     05  DEBT-ADJ-AMT                   PIC S9(9)V99 COMP-3.       ENH1148
