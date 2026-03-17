/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBPO*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOBPODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  STATE_CODE,  VARIATION_CODE_1,  VARIATION_CODE_2,  PLAN_CODE,  PRODUCT_LINE,  TRAINING_TYPE,  EFFECTIVE_DATE,  USER_AREA,  COURSE_POINTER_1,  COURSE_POINTER_2,  COURSE_POINTER_3,  COURSE_POINTER_4,  COURSE_POINTER_5   FROM ";

	public void initialize() {
		setRowClass(TOBPORow.class);
		setTableName("TOBPO");
		setTableId("OBP");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateCode","setStateCode","STATE_CODE,1,2,3,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode1","setVariationCode1","VARIATION_CODE_1,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode2","setVariationCode2","VARIATION_CODE_2,1,4,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPlanCode","setPlanCode","PLAN_CODE,1,5,6,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductLine","setProductLine","PRODUCT_LINE,1,6,2,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTrainingType","setTrainingType","TRAINING_TYPE,1,7,2,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,8,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserArea","setUserArea","USER_AREA,1,9,8,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCoursePointer1","setCoursePointer1","COURSE_POINTER_1,1,10,3,0,false|,0,CHAR,4,OBG,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCoursePointer2","setCoursePointer2","COURSE_POINTER_2,1,11,3,0,false|,0,CHAR,4,OBG,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCoursePointer3","setCoursePointer3","COURSE_POINTER_3,1,12,3,0,false|,0,CHAR,4,OBG,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCoursePointer4","setCoursePointer4","COURSE_POINTER_4,1,13,3,0,false|,0,CHAR,4,OBG,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCoursePointer5","setCoursePointer5","COURSE_POINTER_5,1,14,3,0,false|,0,CHAR,4,OBG,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBPO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE > :product_line) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE = :product_line AND TRAINING_TYPE > :training_type) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE = :product_line AND TRAINING_TYPE = :training_type AND EFFECTIVE_DATE > :effective_date) OR (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE = :product_line AND TRAINING_TYPE = :training_type AND EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".TOBPO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE > :product_line) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE = :product_line AND TRAINING_TYPE > :training_type) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE = :product_line AND TRAINING_TYPE = :training_type AND EFFECTIVE_DATE > :effective_date)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBPO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE > :product_line) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE = :product_line AND TRAINING_TYPE > :training_type) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE = :product_line AND TRAINING_TYPE = :training_type AND EFFECTIVE_DATE > :effective_date) OR (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE = :product_line AND TRAINING_TYPE = :training_type AND EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".TOBPO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE > :product_line) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE = :product_line AND TRAINING_TYPE > :training_type) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE = :product_line AND TRAINING_TYPE = :training_type AND EFFECTIVE_DATE > :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE , STATE_CODE , VARIATION_CODE_1 , VARIATION_CODE_2 , PLAN_CODE , PRODUCT_LINE , TRAINING_TYPE , EFFECTIVE_DATE DESC"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBPO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE < :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 < :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE < :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE < :product_line) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE = :product_line AND TRAINING_TYPE < :training_type) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE = :product_line AND TRAINING_TYPE = :training_type AND EFFECTIVE_DATE < :effective_date)) ";
				else 
					pagingWhere = ".TOBPO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE < :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 < :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE < :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE < :product_line) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE = :product_line AND TRAINING_TYPE < :training_type) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND PRODUCT_LINE = :product_line AND TRAINING_TYPE = :training_type AND EFFECTIVE_DATE < :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , STATE_CODE DESC  , VARIATION_CODE_1 DESC  , VARIATION_CODE_2 DESC  , PLAN_CODE DESC  , PRODUCT_LINE DESC  , TRAINING_TYPE DESC  , EFFECTIVE_DATE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBPO ( ");
		sb.append("COMPANY_CODE, STATE_CODE, VARIATION_CODE_1, VARIATION_CODE_2, PLAN_CODE, PRODUCT_LINE, TRAINING_TYPE, EFFECTIVE_DATE, USER_AREA, COURSE_POINTER_1, COURSE_POINTER_2, COURSE_POINTER_3, COURSE_POINTER_4, COURSE_POINTER_5 )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBPO ");
		sb.append(" SET COMPANY_CODE = ?, STATE_CODE = ?, VARIATION_CODE_1 = ?, VARIATION_CODE_2 = ?, PLAN_CODE = ?, PRODUCT_LINE = ?, TRAINING_TYPE = ?, EFFECTIVE_DATE = ?, USER_AREA = ?, COURSE_POINTER_1 = ?, COURSE_POINTER_2 = ?, COURSE_POINTER_3 = ?, COURSE_POINTER_4 = ?, COURSE_POINTER_5 = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATE_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND PLAN_CODE = ?  AND PRODUCT_LINE = ?  AND TRAINING_TYPE = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBPO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATE_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND PLAN_CODE = ?  AND PRODUCT_LINE = ?  AND TRAINING_TYPE = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

}
/*------------End  TOBPOTableDescp.java-----------*/
