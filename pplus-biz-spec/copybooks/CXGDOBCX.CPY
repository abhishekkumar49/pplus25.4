000100*& DOS 01
000200*01  BGCHEKS-XML-EXTRACT-REC.
000201*================================================================*
000202*                  COPYBOOK MODIFICATIONS                        *
000203*================================================================*
000204*  ENH #   YEAR   PGRMR  ENHANCEMENT DESCRIPTION                 *
000210* -------- ---- -------- ----------------------------------------*
PPR2&3* PPR2&3   2014 VAIBHAV  BACKGROUND CHECKS                       *  
      *================================================================*
        02  BGCHEKS-XML-EXTRACT-HEADER.
          03  NUMBER-OF-OCCURRENCES       PIC 999.
          03  MORE-OCCURS-INDICATOR       PIC X.
              88  MORE-OCCURRENCES-EXIST  VALUE 'Y'.
              88  NO-MORE-OCCURRENCES-EXIST VALUE 'N'.
          03  PREV-OCCURS-INDICATOR       PIC X.
              88  PREV-OCCURRENCES-EXIST  VALUE 'Y'.
              88  NO-PREV-OCCURRENCES-EXIST VALUE 'N'.
          03  NEXT-KEY                    PIC X(100).
          03  PREV-KEY                    PIC X(100).
        02  BGCHEKS-XML-EXTRACT-INDEX OCCURS 300 TIMES.      
          03 BI-REQUEST-NODE.
021400      05 FORMAT-VERSION            PIC X(30). 
            05 REQUEST-INFO.
              10 USER-NAME                PIC X(30). 
              10 USER-PWD                 PIC X(30). 
              10 REQUEST-ID               PIC X(100).
              10 REQUESTER                PIC X(100).
              10 CLIENT-NUM               PIC X(7).
              10 CLIENT-PACKAGE           PIC X(100). 
              10 DUP-OVERRIDE-CD          PIC X(1). 
              10 CLIENT-BILLING-CD        PIC X(1).
              10 SUBJECT-WANTS-COPY-IND   PIC X(1).
              10 REQ-COMMENTS             PIC X(1).
            05 SUBJECT-INFO.  
              10 SUBJECT-NAME.
                15 SUB-FIRST-NAME         PIC X(35).
                15 SUB-MIDDLE-NAME        PIC X(35).
                15 SUB-LAST-NAME          PIC X(100).
              10 SUBJECT-ADDRESS.
                15 SUB-ADDRESS-1          PIC X(100).
                15 SUB-ADDRESS-2          PIC X(100).
                15 SUB-CITY-NAME          PIC X(35).
                15 SUB-STATE-CODE         PIC X(4). 
                15 SUB-ZIP-CODE           PIC X(10). 
                15 SUB-COUNTRY-CODE       PIC X(200).
              10 SUBJECT-PHONE.
                15 SUB-PHONE-NUM          PIC X(20).
              10 SSN-TAX-ID-NUM           PIC X(11).
              10 BIRTH-DT                 PIC X(10).
              10 EMAIL-ADDRESS            PIC X(100).
            05 SERVICES.
              10 EDUCATION.
                15 EDU-SCHOOL-NAME        PIC X(1).
                15 EDU-SCHOOL-CITY-NM     PIC X(1).
                15 EDU-SCHOOL-STATE-CD    PIC X(1).
                15 EDU-SCHOOL-COUNTRY-CD  PIC X(1). 
                15 EDU-SCHOOL-PHONE-NUM   PIC X(1). 
                15 EDU-DEGREE-NM          PIC X(1).
                15 EDU-MAJOR-NM           PIC X(1).
                15 EDU-ATTENDED-FROM-DT   PIC X(1).
                15 EDU-ATTENDED-TO-DT     PIC X(1).
                15 EDU-TO-PRESENT-IND     PIC X(1). 
                15 EDU-GRADUATED-IND      PIC X(1).
                15 EDU-COMMENTS           PIC X(1).
              10 EMPLOYMENT.
                15 EMP-EMPLOYER-NM        PIC X(1).
                15 EMP-JOB-TITLE          PIC X(1).
                15 EMP-FROM-EMPLOYED-DT   PIC X(1).
                15 EMP-TO-EMPLOYED-DT     PIC X(1). 
                15 EMP-CURRENT-EMP-IND    PIC X(1). 
                15 EMP-RSON-FOR-LEAVING   PIC X(1).
                15 EMP-SALARY-LEVEL       PIC X(1).
                15 EMP-CONTACT-FIRST-NM   PIC X(1).
                15 EMP-CONTACT-LAST-NM    PIC X(1).
                15 EMP-CONTACT-JOB-TITLE  PIC X(1). 
                15 EMP-CONTACT-PHONE-NUM  PIC X(1).
                15 EMP-CONTACT-EMP-IND    PIC X(1).
                15 EMP-COMMENTS           PIC X(1).
                15 EMP-ADDRESS.
                  20 EMP-ADDRESS-1        PIC X(1).
                  20 EMP-ADDRESS-2        PIC X(1).
                  20 EMP-CITY-NAME        PIC X(1).
                  20 EMP-STATE-CODE       PIC X(1). 
                  20 EMP-ZIP-CODE         PIC X(1). 
                  20 EMP-COUNTRY-CODE     PIC X(1).
              10 MVR.    
                15 MVR-STATE-CD           PIC X(1). 
                15 MVR-LICENSE-NUM        PIC X(1). 
                15 MVR-COMMENTS           PIC X(1).
              10 DESIGNATION. 
                15 DES-DESIGNATION-NM     PIC X(1).
                15 DES-ISSUING-ORG        PIC X(1).
                15 DES-LICENSE-ID         PIC X(1). 
                15 DES-YEARS-ASSOCIATED   PIC X(1). 
                15 DES-COMMENTS           PIC X(1).
              10 PROF-LICENSE.  
                15 LIC-LICENSE-NAME       PIC X(1).
                15 LIC-ISSUING-ORG        PIC X(1).
                15 LIC-LICENSE-ID         PIC X(1).
                15 LIC-EFFECTIVE-DATE     PIC X(1). 
                15 LIC-EXPIRATION-DATE    PIC X(1).
                15 LIC-COMMENTS           PIC X(1).
              10 REFERENCE-INFO.
                15 REFERENCE-NAME.
                  20 REF-FIRST-NAME       PIC X(1).
                  20 REF-MIDDLE-NAME      PIC X(1).
                  20 REF-LAST-NAME        PIC X(1).
                15 REFERENCE-ADDRESS.
                  20 REF-ADDRESS-1        PIC X(1).
                  20 REF-ADDRESS-2        PIC X(1).
                  20 REF-CITY-NAME        PIC X(1).
                  20 REF-STATE-CODE       PIC X(1). 
                  20 REF-ZIP-CODE         PIC X(1). 
                  20 REF-COUNTRY-CODE     PIC X(1).
                15 REFERENCE-PHONE.
                  20 REF-PHONE-NUM        PIC X(1).
                15 REF-EMAIL-ADDRESS      PIC X(1). 
                15 REF-COMPANY            PIC X(1). 
                15 REF-COMMENTS           PIC X(1).
            05 CUSTOM.
              10 TYPE-NAME.
                15 CUSTOM-VALUES          PIC X(1).
                15 CUSTOM-COMMENTS        PIC X(1).
