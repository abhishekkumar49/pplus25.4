000100*& DOS 01
000200*01  AGENT-BROKER-DEALER-DATA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*ENH1031 CT07962 5/10  ALTERNATE METHOD PROCESSING               *
000900*ENH1312 Z002664 2/21  IMPROVE AMI PROCESSING                    *
001220*================================================================*
001602     05  AGENT-KEY.
001603         10  COMPANY-CODE                 PIC X(3).
001604         10  AGENT-ID                     PIC X(10).
028030     05  BROKER-DEALER-DATA.
028031         10 CLEARINGHOUSE-NAME            PIC X(30).
028032         10 TRADE-PARTNER-ID-NUM          PIC X(20).
028033         10 START-DATE.
028034            15 START-YYYY                 PIC 9(4).
028035            15 START-MM                   PIC 99.
028036            15 START-DD                   PIC 99.
028037         10 START-DATE-9 REDEFINES
028038            START-DATE                    PIC 9(8).
028039         10 E-END-DATE.
028040            15 E-END-YYYY                 PIC 9(4).
028041            15 E-END-MM                   PIC 99.
028042            15 E-END-DD                   PIC 99.
028043         10 END-DATE-9 REDEFINES
028044            E-END-DATE                    PIC 9(8).
028045     05  TIME-STAMP                       PIC X(26).
028100     05  AMI-PROCESSING-IND.
028200         10 AMI-TRADING-PTNR-ID-IND            PIC X(01).
028300            88 TRADING-PNTR-ID-CHANGED         VALUE 'Y'.
028400         10 AMI-TRADING-PTNR-START-IND         PIC X(01).
028500            88 TRADING-PTNR-START-CHANGED      VALUE 'Y'.
028600         10 AMI-END-DATE-IND                   PIC X(01).
028700            88 END-DATE-CHANGED                VALUE 'Y'.
