/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBXO*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

/* Modifications : ENH1261, PPLUS-2241 */

public class TOBXODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  VARIATION_CODE_1,  VARIATION_CODE_2,  ADVANCE_PLAN_CODE,  EFFECTIVE_DATE,  COV_PLAN_CODE,  TRX_TYPE,  TERM_DURATION,  PAID_TO_DURATION,  USER_AREA,  TERM_RECOUP_RULE,  RECOUP_PCT   FROM ";

	public void initialize() {
		setRowClass(TOBXORow.class);
		setTableName("TOBXO");
		setTableId("OBX");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode1","setVariationCode1","VARIATION_CODE_1,1,2,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode2","setVariationCode2","VARIATION_CODE_2,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdvancePlanCode","setAdvancePlanCode","ADVANCE_PLAN_CODE,1,4,6,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,5,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCovPlanCode","setCovPlanCode","COV_PLAN_CODE,1,6,6,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTrxType","setTrxType","TRX_TYPE,1,7,4,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTermDuration","setTermDuration","TERM_DURATION,3,8,3,0,true|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPaidToDuration","setPaidToDuration","PAID_TO_DURATION,3,9,3,0,true|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserArea","setUserArea","USER_AREA,1,10,8,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTermRecoupRule","setTermRecoupRule","TERM_RECOUP_RULE,1,11,2,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRecoupPct","setRecoupPct","RECOUP_PCT,3,12,7,4,false|,0,DOUBLE,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBXO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE > :advance_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE > :cov_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE > :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION > :term_duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION = :term_duration AND PAID_TO_DURATION > :paid_to_duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION = :term_duration AND PAID_TO_DURATION = :paid_to_duration AND USER_AREA > :user_area) OR (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION = :term_duration AND PAID_TO_DURATION = :paid_to_duration AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBXO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE > :advance_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE > :cov_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE > :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION > :term_duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION = :term_duration AND PAID_TO_DURATION > :paid_to_duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION = :term_duration AND PAID_TO_DURATION = :paid_to_duration AND USER_AREA > :user_area)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBXO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE > :advance_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE > :cov_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE > :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION > :term_duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION = :term_duration AND PAID_TO_DURATION > :paid_to_duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION = :term_duration AND PAID_TO_DURATION = :paid_to_duration AND USER_AREA > :user_area) OR (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION = :term_duration AND PAID_TO_DURATION = :paid_to_duration AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBXO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE > :advance_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE > :cov_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE > :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION > :term_duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION = :term_duration AND PAID_TO_DURATION > :paid_to_duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION = :term_duration AND PAID_TO_DURATION = :paid_to_duration AND USER_AREA > :user_area)) ";
		 order = " ORDER BY COMPANY_CODE , VARIATION_CODE_1 , VARIATION_CODE_2 , ADVANCE_PLAN_CODE , EFFECTIVE_DATE DESC , COV_PLAN_CODE , TRX_TYPE , TERM_DURATION , PAID_TO_DURATION , USER_AREA"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBXO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 < :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE < :advance_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE < :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE < :cov_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE < :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION < :term_duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION = :term_duration AND PAID_TO_DURATION < :paid_to_duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION = :term_duration AND PAID_TO_DURATION = :paid_to_duration AND USER_AREA < :user_area)) ";
				else 
					pagingWhere = ".TOBXO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 < :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE < :advance_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE < :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE < :cov_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE < :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION < :term_duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION = :term_duration AND PAID_TO_DURATION < :paid_to_duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADVANCE_PLAN_CODE = :advance_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND TERM_DURATION = :term_duration AND PAID_TO_DURATION = :paid_to_duration AND USER_AREA < :user_area)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , VARIATION_CODE_1 DESC  , VARIATION_CODE_2 DESC  , ADVANCE_PLAN_CODE DESC  , EFFECTIVE_DATE DESC  , COV_PLAN_CODE DESC  , TRX_TYPE DESC  , TERM_DURATION DESC  , PAID_TO_DURATION DESC  , USER_AREA DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBXO ( ");
		sb.append("COMPANY_CODE, VARIATION_CODE_1, VARIATION_CODE_2, ADVANCE_PLAN_CODE, EFFECTIVE_DATE, COV_PLAN_CODE, TRX_TYPE, TERM_DURATION, PAID_TO_DURATION, USER_AREA, TERM_RECOUP_RULE, RECOUP_PCT )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBXO ");
		sb.append(" SET COMPANY_CODE = ?, VARIATION_CODE_1 = ?, VARIATION_CODE_2 = ?, ADVANCE_PLAN_CODE = ?, EFFECTIVE_DATE = ?, COV_PLAN_CODE = ?, TRX_TYPE = ?, TERM_DURATION = ?, PAID_TO_DURATION = ?, USER_AREA = ?, TERM_RECOUP_RULE = ?, RECOUP_PCT = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND ADVANCE_PLAN_CODE = ?  AND EFFECTIVE_DATE = ?  AND COV_PLAN_CODE = ?  AND TRX_TYPE = ?  AND TERM_DURATION = ?  AND PAID_TO_DURATION = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBXO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND ADVANCE_PLAN_CODE = ?  AND EFFECTIVE_DATE = ?  AND COV_PLAN_CODE = ?  AND TRX_TYPE = ?  AND TERM_DURATION = ?  AND PAID_TO_DURATION = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

}
/*------------End  TOBXOTableDescp.java-----------*/
