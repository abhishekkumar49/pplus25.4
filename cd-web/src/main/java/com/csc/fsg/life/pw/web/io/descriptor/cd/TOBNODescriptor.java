/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBNO*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOBNODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  STATE_CODE,  PAY_NAME_CODE,  EFFECTIVE_DATE,  REGULATION,  USER_AREA,  PARTICIPATION,  PARTICIPATION_EFF_DTE,  WINDOWS_DAYS,  STATE_RECIPROCITY_1,  STATE_RECIPROCITY_2,  STATE_RECIPROCITY_3,  STATE_RECIPROCITY_4,  STATE_RECIPROCITY_5,  STATE_RECIPROCITY_6,  STATE_RECIPROCITY_7,  STATE_RECIPROCITY_8,  STATE_RECIPROCITY_9,  STATE_RECIPROCITY_10,  STATE_RECIPROCITY_11,  STATE_RECIPROCITY_12,  STATE_RECIPROCITY_13,  STATE_RECIPROCITY_14,  STATE_RECIPROCITY_15,  STATE_RECIPROCITY_16,  STATE_RECIPROCITY_17,  STATE_RECIPROCITY_18,  STATE_RECIPROCITY_19,  STATE_RECIPROCITY_20,  STATE_RECIPROCITY_21,  STATE_RECIPROCITY_22,  STATE_RECIPROCITY_23,  STATE_RECIPROCITY_24,  STATE_RECIPROCITY_25,  STATE_RECIPROCITY_26,  STATE_RECIPROCITY_27,  STATE_RECIPROCITY_28,  STATE_RECIPROCITY_29,  STATE_RECIPROCITY_30,  STATE_RECIPROCITY_31,  STATE_RECIPROCITY_32,  STATE_RECIPROCITY_33,  STATE_RECIPROCITY_34,  STATE_RECIPROCITY_35,  STATE_RECIPROCITY_36,  STATE_RECIPROCITY_37,  STATE_RECIPROCITY_38,  STATE_RECIPROCITY_39,  STATE_RECIPROCITY_40,  STATE_RECIPROCITY_41,  STATE_RECIPROCITY_42,  STATE_RECIPROCITY_43,  STATE_RECIPROCITY_44,  STATE_RECIPROCITY_45,  STATE_RECIPROCITY_46,  STATE_RECIPROCITY_47,  STATE_RECIPROCITY_48,  STATE_RECIPROCITY_49,  STATE_RECIPROCITY_50,  STATE_RECIPROCITY_51,  STATE_RECIPROCITY_52,  STATE_RECIPROCITY_53,  STATE_RECIPROCITY_54,  STATE_RECIPROCITY_55,  STATE_RECIPROCITY_56,  STATE_RECIPROCITY_57,  STATE_RECIPROCITY_58,  STATE_RECIPROCITY_59,  STATE_RECIPROCITY_60   FROM ";

	public void initialize() {
		setRowClass(TOBNORow.class);
		setTableName("TOBNO");
		setTableId("OBN");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateCode","setStateCode","STATE_CODE,1,2,3,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPayNameCode","setPayNameCode","PAY_NAME_CODE,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRegulation","setRegulation","REGULATION,1,5,6,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserArea","setUserArea","USER_AREA,1,6,8,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getParticipation","setParticipation","PARTICIPATION,1,7,1,0,false|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getParticipationEffDte","setParticipationEffDte","PARTICIPATION_EFF_DTE,91,8,10,0,false|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getWindowsDays","setWindowsDays","WINDOWS_DAYS,3,9,3,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity1","setStateReciprocity1","STATE_RECIPROCITY_1,1,10,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity2","setStateReciprocity2","STATE_RECIPROCITY_2,1,11,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity3","setStateReciprocity3","STATE_RECIPROCITY_3,1,12,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity4","setStateReciprocity4","STATE_RECIPROCITY_4,1,13,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity5","setStateReciprocity5","STATE_RECIPROCITY_5,1,14,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity6","setStateReciprocity6","STATE_RECIPROCITY_6,1,15,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity7","setStateReciprocity7","STATE_RECIPROCITY_7,1,16,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity8","setStateReciprocity8","STATE_RECIPROCITY_8,1,17,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity9","setStateReciprocity9","STATE_RECIPROCITY_9,1,18,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity10","setStateReciprocity10","STATE_RECIPROCITY_10,1,19,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity11","setStateReciprocity11","STATE_RECIPROCITY_11,1,20,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity12","setStateReciprocity12","STATE_RECIPROCITY_12,1,21,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity13","setStateReciprocity13","STATE_RECIPROCITY_13,1,22,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity14","setStateReciprocity14","STATE_RECIPROCITY_14,1,23,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity15","setStateReciprocity15","STATE_RECIPROCITY_15,1,24,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity16","setStateReciprocity16","STATE_RECIPROCITY_16,1,25,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity17","setStateReciprocity17","STATE_RECIPROCITY_17,1,26,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity18","setStateReciprocity18","STATE_RECIPROCITY_18,1,27,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity19","setStateReciprocity19","STATE_RECIPROCITY_19,1,28,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity20","setStateReciprocity20","STATE_RECIPROCITY_20,1,29,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity21","setStateReciprocity21","STATE_RECIPROCITY_21,1,30,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity22","setStateReciprocity22","STATE_RECIPROCITY_22,1,31,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity23","setStateReciprocity23","STATE_RECIPROCITY_23,1,32,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity24","setStateReciprocity24","STATE_RECIPROCITY_24,1,33,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity25","setStateReciprocity25","STATE_RECIPROCITY_25,1,34,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity26","setStateReciprocity26","STATE_RECIPROCITY_26,1,35,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity27","setStateReciprocity27","STATE_RECIPROCITY_27,1,36,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity28","setStateReciprocity28","STATE_RECIPROCITY_28,1,37,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity29","setStateReciprocity29","STATE_RECIPROCITY_29,1,38,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity30","setStateReciprocity30","STATE_RECIPROCITY_30,1,39,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity31","setStateReciprocity31","STATE_RECIPROCITY_31,1,40,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity32","setStateReciprocity32","STATE_RECIPROCITY_32,1,41,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity33","setStateReciprocity33","STATE_RECIPROCITY_33,1,42,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity34","setStateReciprocity34","STATE_RECIPROCITY_34,1,43,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity35","setStateReciprocity35","STATE_RECIPROCITY_35,1,44,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity36","setStateReciprocity36","STATE_RECIPROCITY_36,1,45,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity37","setStateReciprocity37","STATE_RECIPROCITY_37,1,46,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity38","setStateReciprocity38","STATE_RECIPROCITY_38,1,47,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity39","setStateReciprocity39","STATE_RECIPROCITY_39,1,48,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity40","setStateReciprocity40","STATE_RECIPROCITY_40,1,49,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity41","setStateReciprocity41","STATE_RECIPROCITY_41,1,50,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity42","setStateReciprocity42","STATE_RECIPROCITY_42,1,51,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity43","setStateReciprocity43","STATE_RECIPROCITY_43,1,52,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity44","setStateReciprocity44","STATE_RECIPROCITY_44,1,53,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity45","setStateReciprocity45","STATE_RECIPROCITY_45,1,54,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity46","setStateReciprocity46","STATE_RECIPROCITY_46,1,55,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity47","setStateReciprocity47","STATE_RECIPROCITY_47,1,56,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity48","setStateReciprocity48","STATE_RECIPROCITY_48,1,57,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity49","setStateReciprocity49","STATE_RECIPROCITY_49,1,58,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity50","setStateReciprocity50","STATE_RECIPROCITY_50,1,59,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity51","setStateReciprocity51","STATE_RECIPROCITY_51,1,60,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity52","setStateReciprocity52","STATE_RECIPROCITY_52,1,61,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity53","setStateReciprocity53","STATE_RECIPROCITY_53,1,62,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity54","setStateReciprocity54","STATE_RECIPROCITY_54,1,63,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity55","setStateReciprocity55","STATE_RECIPROCITY_55,1,64,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity56","setStateReciprocity56","STATE_RECIPROCITY_56,1,65,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity57","setStateReciprocity57","STATE_RECIPROCITY_57,1,66,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity58","setStateReciprocity58","STATE_RECIPROCITY_58,1,67,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity59","setStateReciprocity59","STATE_RECIPROCITY_59,1,68,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateReciprocity60","setStateReciprocity60","STATE_RECIPROCITY_60,1,69,4,0,false|,0,CHAR,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBNO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE > :pay_name_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE > :effective_date) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE = :effective_date AND REGULATION > :regulation) OR (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE = :effective_date AND REGULATION = :regulation ) ) ";
					else 
						pagingWhere = ".TOBNO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE > :pay_name_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE > :effective_date) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE = :effective_date AND REGULATION > :regulation)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBNO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE > :pay_name_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE > :effective_date) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE = :effective_date AND REGULATION > :regulation) OR (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE = :effective_date AND REGULATION = :regulation ) ) ";
					else 
						pagingWhere = ".TOBNO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE > :pay_name_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE > :effective_date) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE = :effective_date AND REGULATION > :regulation)) ";
		 order = " ORDER BY COMPANY_CODE , STATE_CODE , PAY_NAME_CODE , EFFECTIVE_DATE DESC , REGULATION"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBNO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE < :state_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE < :pay_name_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE < :effective_date) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE = :effective_date AND REGULATION < :regulation)) ";
				else 
					pagingWhere = ".TOBNO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE < :state_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE < :pay_name_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE < :effective_date) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE = :effective_date AND REGULATION < :regulation)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , STATE_CODE DESC  , PAY_NAME_CODE DESC  , EFFECTIVE_DATE DESC  , REGULATION DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBNO ( ");
		sb.append("COMPANY_CODE, STATE_CODE, PAY_NAME_CODE, EFFECTIVE_DATE, REGULATION, USER_AREA, PARTICIPATION, PARTICIPATION_EFF_DTE, WINDOWS_DAYS, STATE_RECIPROCITY_1, STATE_RECIPROCITY_2, STATE_RECIPROCITY_3, STATE_RECIPROCITY_4, STATE_RECIPROCITY_5, STATE_RECIPROCITY_6, STATE_RECIPROCITY_7, STATE_RECIPROCITY_8, STATE_RECIPROCITY_9, STATE_RECIPROCITY_10, STATE_RECIPROCITY_11, STATE_RECIPROCITY_12, STATE_RECIPROCITY_13, STATE_RECIPROCITY_14, STATE_RECIPROCITY_15, STATE_RECIPROCITY_16, STATE_RECIPROCITY_17, STATE_RECIPROCITY_18, STATE_RECIPROCITY_19, STATE_RECIPROCITY_20, STATE_RECIPROCITY_21, STATE_RECIPROCITY_22, STATE_RECIPROCITY_23, STATE_RECIPROCITY_24, STATE_RECIPROCITY_25, STATE_RECIPROCITY_26, STATE_RECIPROCITY_27, STATE_RECIPROCITY_28, STATE_RECIPROCITY_29, STATE_RECIPROCITY_30, STATE_RECIPROCITY_31, STATE_RECIPROCITY_32, STATE_RECIPROCITY_33, STATE_RECIPROCITY_34, STATE_RECIPROCITY_35, STATE_RECIPROCITY_36, STATE_RECIPROCITY_37, STATE_RECIPROCITY_38, STATE_RECIPROCITY_39, STATE_RECIPROCITY_40, STATE_RECIPROCITY_41, STATE_RECIPROCITY_42, STATE_RECIPROCITY_43, STATE_RECIPROCITY_44, STATE_RECIPROCITY_45, STATE_RECIPROCITY_46, STATE_RECIPROCITY_47, STATE_RECIPROCITY_48, STATE_RECIPROCITY_49, STATE_RECIPROCITY_50, STATE_RECIPROCITY_51, STATE_RECIPROCITY_52, STATE_RECIPROCITY_53, STATE_RECIPROCITY_54, STATE_RECIPROCITY_55, STATE_RECIPROCITY_56, STATE_RECIPROCITY_57, STATE_RECIPROCITY_58, STATE_RECIPROCITY_59, STATE_RECIPROCITY_60 )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBNO ");
		sb.append(" SET COMPANY_CODE = ?, STATE_CODE = ?, PAY_NAME_CODE = ?, EFFECTIVE_DATE = ?, REGULATION = ?, USER_AREA = ?, PARTICIPATION = ?, PARTICIPATION_EFF_DTE = ?, WINDOWS_DAYS = ?, STATE_RECIPROCITY_1 = ?, STATE_RECIPROCITY_2 = ?, STATE_RECIPROCITY_3 = ?, STATE_RECIPROCITY_4 = ?, STATE_RECIPROCITY_5 = ?, STATE_RECIPROCITY_6 = ?, STATE_RECIPROCITY_7 = ?, STATE_RECIPROCITY_8 = ?, STATE_RECIPROCITY_9 = ?, STATE_RECIPROCITY_10 = ?, STATE_RECIPROCITY_11 = ?, STATE_RECIPROCITY_12 = ?, STATE_RECIPROCITY_13 = ?, STATE_RECIPROCITY_14 = ?, STATE_RECIPROCITY_15 = ?, STATE_RECIPROCITY_16 = ?, STATE_RECIPROCITY_17 = ?, STATE_RECIPROCITY_18 = ?, STATE_RECIPROCITY_19 = ?, STATE_RECIPROCITY_20 = ?, STATE_RECIPROCITY_21 = ?, STATE_RECIPROCITY_22 = ?, STATE_RECIPROCITY_23 = ?, STATE_RECIPROCITY_24 = ?, STATE_RECIPROCITY_25 = ?, STATE_RECIPROCITY_26 = ?, STATE_RECIPROCITY_27 = ?, STATE_RECIPROCITY_28 = ?, STATE_RECIPROCITY_29 = ?, STATE_RECIPROCITY_30 = ?, STATE_RECIPROCITY_31 = ?, STATE_RECIPROCITY_32 = ?, STATE_RECIPROCITY_33 = ?, STATE_RECIPROCITY_34 = ?, STATE_RECIPROCITY_35 = ?, STATE_RECIPROCITY_36 = ?, STATE_RECIPROCITY_37 = ?, STATE_RECIPROCITY_38 = ?, STATE_RECIPROCITY_39 = ?, STATE_RECIPROCITY_40 = ?, STATE_RECIPROCITY_41 = ?, STATE_RECIPROCITY_42 = ?, STATE_RECIPROCITY_43 = ?, STATE_RECIPROCITY_44 = ?, STATE_RECIPROCITY_45 = ?, STATE_RECIPROCITY_46 = ?, STATE_RECIPROCITY_47 = ?, STATE_RECIPROCITY_48 = ?, STATE_RECIPROCITY_49 = ?, STATE_RECIPROCITY_50 = ?, STATE_RECIPROCITY_51 = ?, STATE_RECIPROCITY_52 = ?, STATE_RECIPROCITY_53 = ?, STATE_RECIPROCITY_54 = ?, STATE_RECIPROCITY_55 = ?, STATE_RECIPROCITY_56 = ?, STATE_RECIPROCITY_57 = ?, STATE_RECIPROCITY_58 = ?, STATE_RECIPROCITY_59 = ?, STATE_RECIPROCITY_60 = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATE_CODE = ?  AND PAY_NAME_CODE = ?  AND EFFECTIVE_DATE = ?  AND REGULATION = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBNO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATE_CODE = ?  AND PAY_NAME_CODE = ?  AND EFFECTIVE_DATE = ?  AND REGULATION = ? ");
		return sb.toString();
	}

}
/*------------End  TOBNOTableDescp.java-----------*/
