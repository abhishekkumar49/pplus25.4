      *& DOS 01
000200*01  POLICY-PRODUCER-RECORD.
      *================================================================*
      *                  COPYBOOK MODIFICATIONS                        *
      *================================================================*
      *  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
      * -------- ----- ----  ------------------------------------------*
      * ENH1146  7962  2014  FLEXIBLE COMPENSATION                     * ENH1146
      *================================================================*
001300     05  ALTERNATE-PPR-KEY.
001400         10  COMPANY-CODE                 PIC X(03).
               10  LEVEL1-AGENT-ROLE-CODE       PIC X(02).
001500         10  LEVEL1-AGENT-NUMBER.
001600             15  LEVEL1-AGENT-ID          PIC X(10).
001700             15  LEVEL1-AGENT-PROFILE     PIC X(03).
001800         10  TERMINATION-DATE.
001900             15  TERMINATION-YYYY         PIC 9(04).
002000             15  TERMINATION-MM           PIC 9(02).
002100             15  TERMINATION-DD           PIC 9(02).
002110         10  TERMINATION-DATE-R           REDEFINES
002120             TERMINATION-DATE             PIC 9(08).
002200         10  POLICY-NUMBER                PIC X(15).
002300         10  PRODUCER-GROUP-CODE          PIC X(02).
002500     05  PPR-KEY.
002800         10  COMPANY-CODE                 PIC X(03).
002900         10  POLICY-NUMBER                PIC X(15).
003000         10  PRODUCER-GROUP-CODE          PIC X(02).
003200         10  TERMINATION-DATE.
003300             15  TERMINATION-YYYY         PIC 9(04).
003400             15  TERMINATION-MM           PIC 9(02).
003500             15  TERMINATION-DD           PIC 9(02).
003510         10  TERMINATION-DATE-R           REDEFINES
003520             TERMINATION-DATE             PIC 9(08).
               10  LEVEL1-AGENT-ROLE-CODE       PIC X(02).
               10  LEVEL1-AGENT-NUMBER.
                   15  LEVEL1-AGENT-ID          PIC X(10).
                   15  LEVEL1-AGENT-PROFILE     PIC X(03).
003700     05  LAST-CHANGE-OPERATOR             PIC X(08).
003800     05  LAST-CHANGE-DATE.
003900         10  LAST-CHANGE-YYYY             PIC 9(04).
004000         10  LAST-CHANGE-MM               PIC 9(02).
004100         10  LAST-CHANGE-DD               PIC 9(02).
004110     05  LAST-CHANGE-DATE-R               REDEFINES
004120         LAST-CHANGE-DATE                 PIC 9(08).
004200     05  EFFECTIVE-DATE.
004300         10  EFFECTIVE-YYYY               PIC 9(04).
004400         10  EFFECTIVE-MM                 PIC 9(02).
004500         10  EFFECTIVE-DD                 PIC 9(02).
004510     05  EFFECTIVE-DATE-R                 REDEFINES
004520         EFFECTIVE-DATE                   PIC 9(08).
004530     05  COMMISSION-PERCENT-SPLIT-1ST     PIC S9(03)V9(02) COMP-3.
004540     05  COMMISSION-PCT-SPLIT-1ST       REDEFINES
004550         COMMISSION-PERCENT-SPLIT-1ST     PIC S9(01)V9(04) COMP-3.
004560     05  COMMISSION-PCT-SPLIT-1ST-R     REDEFINES
004570         COMMISSION-PERCENT-SPLIT-1ST     PIC S9(05)       COMP-3.
004580     05  COMMISSION-PERCENT-SPLIT-RNL     PIC S9(03)V9(02) COMP-3.
004590     05  COMMISSION-PCT-SPLIT-RNL       REDEFINES
004600         COMMISSION-PERCENT-SPLIT-RNL     PIC S9(01)V9(04) COMP-3.
004700     05  COMMISSION-PCT-SPLIT-RNL-R     REDEFINES
004800         COMMISSION-PERCENT-SPLIT-RNL     PIC S9(05)       COMP-3.
004900     05  PRODUCTION-PERCENT-SPLIT-1ST     PIC S9(03)V9(02) COMP-3.
005000     05  PRODUCTION-PCT-SPLIT-1ST       REDEFINES
005100         PRODUCTION-PERCENT-SPLIT-1ST     PIC S9(01)V9(04) COMP-3.
005110     05  PRODUCTION-PCT-SPLIT-1ST-R     REDEFINES
005120         PRODUCTION-PERCENT-SPLIT-1ST     PIC S9(05)       COMP-3.
005130     05  PRODUCTION-PERCENT-SPLIT-RNL     PIC S9(03)V9(02) COMP-3.
005140     05  PRODUCTION-PCT-SPLIT-RNL       REDEFINES
005150         PRODUCTION-PERCENT-SPLIT-RNL     PIC S9(01)V9(04) COMP-3.
005160     05  PRODUCTION-PCT-SPLIT-RNL-R     REDEFINES
005170         PRODUCTION-PERCENT-SPLIT-RNL     PIC S9(05)       COMP-3.
005200     05  HIERARCHY-OVERRIDE-INDICATOR     PIC X(01).
005300         88  HIERARCHY-OVERRIDEN          VALUE 'Y'.
           05  REGION-NUMBER                    PIC X(05).
      *    05  FILLER                           PIC X(29).               ENH1146
           05  FLEX-COMP-DATA                   OCCURS  99 TIMES.        ENH1146
               10  FLEX-COMP-SCHEMA-TYPE        PIC X(02).               ENH1146
               10  FLEX-COMP-SCHEMA-ID          PIC 9(09).               ENH1146
