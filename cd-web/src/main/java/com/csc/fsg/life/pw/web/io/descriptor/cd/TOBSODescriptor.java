/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBSO*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOBSODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  STAT_COMPANY_CODE,  VARIATION_CODE_1,  VARIATION_CODE_2,  PLAN_CODE,  TRX_CODE,  DURATION,  EFFECTIVE_DATE,  USER_AREA,  ENTRY_DEF,  FREQUENCY,  COMM_RATE_AMOUNT   FROM ";

	public void initialize() {
		setRowClass(TOBSORow.class);
		setTableName("TOBSO");
		setTableId("OBS");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStatCompanyCode","setStatCompanyCode","STAT_COMPANY_CODE,1,2,3,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode1","setVariationCode1","VARIATION_CODE_1,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode2","setVariationCode2","VARIATION_CODE_2,1,4,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPlanCode","setPlanCode","PLAN_CODE,1,5,6,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTrxCode","setTrxCode","TRX_CODE,1,6,4,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDuration","setDuration","DURATION,3,7,2,0,true|,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,8,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserArea","setUserArea","USER_AREA,1,9,8,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEntryDef","setEntryDef","ENTRY_DEF,1,10,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFrequency","setFrequency","FREQUENCY,3,11,2,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCommRateAmount","setCommRateAmount","COMM_RATE_AMOUNT,3,12,11,0,false|,0,INTEGER,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBSO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STAT_COMPANY_CODE > :stat_company_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE > :trx_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION > :duration) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION = :duration AND EFFECTIVE_DATE > :effective_date) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION = :duration AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area) OR (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION = :duration AND EFFECTIVE_DATE = :effective_date AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBSO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STAT_COMPANY_CODE > :stat_company_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE > :trx_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION > :duration) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION = :duration AND EFFECTIVE_DATE > :effective_date) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION = :duration AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBSO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STAT_COMPANY_CODE > :stat_company_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE > :trx_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION > :duration) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION = :duration AND EFFECTIVE_DATE > :effective_date) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION = :duration AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area) OR (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION = :duration AND EFFECTIVE_DATE = :effective_date AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBSO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STAT_COMPANY_CODE > :stat_company_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE > :trx_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION > :duration) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION = :duration AND EFFECTIVE_DATE > :effective_date) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION = :duration AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area)) ";
		 order = " ORDER BY COMPANY_CODE , STAT_COMPANY_CODE , VARIATION_CODE_1 , VARIATION_CODE_2 , PLAN_CODE , TRX_CODE , DURATION , EFFECTIVE_DATE DESC , USER_AREA"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBSO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STAT_COMPANY_CODE < :stat_company_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 < :variation_code_1) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE < :plan_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE < :trx_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION < :duration) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION = :duration AND EFFECTIVE_DATE < :effective_date) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION = :duration AND EFFECTIVE_DATE = :effective_date AND USER_AREA < :user_area)) ";
				else 
					pagingWhere = ".TOBSO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STAT_COMPANY_CODE < :stat_company_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 < :variation_code_1) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE < :plan_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE < :trx_code) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION < :duration) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION = :duration AND EFFECTIVE_DATE < :effective_date) OR  (STAT_COMPANY_CODE = :stat_company_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND TRX_CODE = :trx_code AND DURATION = :duration AND EFFECTIVE_DATE = :effective_date AND USER_AREA < :user_area)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , STAT_COMPANY_CODE DESC  , VARIATION_CODE_1 DESC  , VARIATION_CODE_2 DESC  , PLAN_CODE DESC  , TRX_CODE DESC  , DURATION DESC  , EFFECTIVE_DATE DESC  , USER_AREA DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBSO ( ");
		sb.append("COMPANY_CODE, STAT_COMPANY_CODE, VARIATION_CODE_1, VARIATION_CODE_2, PLAN_CODE, TRX_CODE, DURATION, EFFECTIVE_DATE, USER_AREA, ENTRY_DEF, FREQUENCY, COMM_RATE_AMOUNT )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBSO ");
		sb.append(" SET COMPANY_CODE = ?, STAT_COMPANY_CODE = ?, VARIATION_CODE_1 = ?, VARIATION_CODE_2 = ?, PLAN_CODE = ?, TRX_CODE = ?, DURATION = ?, EFFECTIVE_DATE = ?, USER_AREA = ?, ENTRY_DEF = ?, FREQUENCY = ?, COMM_RATE_AMOUNT = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STAT_COMPANY_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND PLAN_CODE = ?  AND TRX_CODE = ?  AND DURATION = ?  AND EFFECTIVE_DATE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBSO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STAT_COMPANY_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND PLAN_CODE = ?  AND TRX_CODE = ?  AND DURATION = ?  AND EFFECTIVE_DATE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

}
/*------------End  TOBSOTableDescp.java-----------*/
