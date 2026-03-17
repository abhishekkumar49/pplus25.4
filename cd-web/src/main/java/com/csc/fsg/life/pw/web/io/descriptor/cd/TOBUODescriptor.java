/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBUO*/
/* Modifications: ENH1146 */
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOBUODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  VARIATION_CODE_1,  VARIATION_CODE_2,  DURATION,  TRX_CODE,  PREMIUM_CATEGORY,  OCCUR_NUMBER,  EFFECTIVE_DATE,  FLEX_COMP_SCHEMA_TYPE   FROM ";

	public void initialize() {
		setRowClass(TOBUORow.class);
		setTableName("TOBUO");
		setTableId("OBU");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode1","setVariationCode1","VARIATION_CODE_1,1,2,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode2","setVariationCode2","VARIATION_CODE_2,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDuration","setDuration","DURATION,3,4,2,0,true|,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTrxCode","setTrxCode","TRX_CODE,1,5,4,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPremiumCategory","setPremiumCategory","PREMIUM_CATEGORY,1,6,1,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOccurNumber","setOccurNumber","OCCUR_NUMBER,3,7,2,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,8,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFlexCompSchemaType","setFlexCompSchemaType","FLEX_COMP_SCHEMA_TYPE,1,9,2,0,false|,0,CHAR,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBUO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION > :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE > :trx_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY > :premium_category) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY = :premium_category AND OCCUR_NUMBER > :occur_number) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY = :premium_category AND OCCUR_NUMBER = :occur_number AND EFFECTIVE_DATE > :effective_date) OR (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY = :premium_category AND OCCUR_NUMBER = :occur_number AND EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".TOBUO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION > :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE > :trx_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY > :premium_category) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY = :premium_category AND OCCUR_NUMBER > :occur_number) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY = :premium_category AND OCCUR_NUMBER = :occur_number AND EFFECTIVE_DATE > :effective_date)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBUO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION > :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE > :trx_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY > :premium_category) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY = :premium_category AND OCCUR_NUMBER > :occur_number) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY = :premium_category AND OCCUR_NUMBER = :occur_number AND EFFECTIVE_DATE > :effective_date) OR (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY = :premium_category AND OCCUR_NUMBER = :occur_number AND EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".TOBUO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION > :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE > :trx_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY > :premium_category) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY = :premium_category AND OCCUR_NUMBER > :occur_number) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY = :premium_category AND OCCUR_NUMBER = :occur_number AND EFFECTIVE_DATE > :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE , VARIATION_CODE_1 , VARIATION_CODE_2 , DURATION , TRX_CODE , PREMIUM_CATEGORY , OCCUR_NUMBER , EFFECTIVE_DATE DESC"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBUO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 < :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION < :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE < :trx_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY < :premium_category) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY = :premium_category AND OCCUR_NUMBER < :occur_number) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY = :premium_category AND OCCUR_NUMBER = :occur_number AND EFFECTIVE_DATE < :effective_date)) ";
				else 
					pagingWhere = ".TOBUO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 < :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION < :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE < :trx_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY < :premium_category) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY = :premium_category AND OCCUR_NUMBER < :occur_number) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND DURATION = :duration AND TRX_CODE = :trx_code AND PREMIUM_CATEGORY = :premium_category AND OCCUR_NUMBER = :occur_number AND EFFECTIVE_DATE < :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , VARIATION_CODE_1 DESC  , VARIATION_CODE_2 DESC  , DURATION DESC  , TRX_CODE DESC  , PREMIUM_CATEGORY DESC  , OCCUR_NUMBER DESC  , EFFECTIVE_DATE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBUO ( ");
		sb.append("COMPANY_CODE, VARIATION_CODE_1, VARIATION_CODE_2, DURATION, TRX_CODE, PREMIUM_CATEGORY, OCCUR_NUMBER, EFFECTIVE_DATE, FLEX_COMP_SCHEMA_TYPE )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBUO ");
		sb.append(" SET COMPANY_CODE = ?, VARIATION_CODE_1 = ?, VARIATION_CODE_2 = ?, DURATION = ?, TRX_CODE = ?, PREMIUM_CATEGORY = ?, OCCUR_NUMBER = ?, EFFECTIVE_DATE = ?, FLEX_COMP_SCHEMA_TYPE = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND DURATION = ?  AND TRX_CODE = ?  AND PREMIUM_CATEGORY = ?  AND OCCUR_NUMBER = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBUO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND DURATION = ?  AND TRX_CODE = ?  AND PREMIUM_CATEGORY = ?  AND OCCUR_NUMBER = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

}
/*------------End  TOBUOTableDescp.java-----------*/
