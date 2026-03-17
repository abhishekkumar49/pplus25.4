/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBMO*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

/* Modifications : ENH1152 */

public class TOBMODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  USER_ID,  TRANSACTION_CODE,  EFFECTIVE_DATE,  USER_AREA,  LIMIT_AMOUNT   FROM ";

	public void initialize() {
		setRowClass(TOBMORow.class);
		setTableName("TOBMO");
		setTableId("OBM");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserId","setUserId","USER_ID,1,2,8,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTransactionCode","setTransactionCode","TRANSACTION_CODE,1,3,4,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserArea","setUserArea","USER_AREA,1,5,8,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLimitAmount","setLimitAmount","LIMIT_AMOUNT,3,6,11,2,false|,0,DOUBLE,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBMO WHERE ( COMPANY_CODE = :company_code ) AND  ( (USER_ID > :user_id) OR  (USER_ID = :user_id AND TRANSACTION_CODE > :transaction_code) OR  (USER_ID = :user_id AND TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE > :effective_date) OR  (USER_ID = :user_id AND TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area) OR (USER_ID = :user_id AND TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBMO WHERE ( COMPANY_CODE = :company_code ) AND  ( (USER_ID > :user_id) OR  (USER_ID = :user_id AND TRANSACTION_CODE > :transaction_code) OR  (USER_ID = :user_id AND TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE > :effective_date) OR  (USER_ID = :user_id AND TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBMO WHERE ( COMPANY_CODE = :company_code ) AND  ( (USER_ID > :user_id) OR  (USER_ID = :user_id AND TRANSACTION_CODE > :transaction_code) OR  (USER_ID = :user_id AND TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE > :effective_date) OR  (USER_ID = :user_id AND TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area) OR (USER_ID = :user_id AND TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBMO WHERE ( COMPANY_CODE = :company_code ) AND  ( (USER_ID > :user_id) OR  (USER_ID = :user_id AND TRANSACTION_CODE > :transaction_code) OR  (USER_ID = :user_id AND TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE > :effective_date) OR  (USER_ID = :user_id AND TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area)) ";
		 order = " ORDER BY COMPANY_CODE , USER_ID , TRANSACTION_CODE , EFFECTIVE_DATE DESC , USER_AREA"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBMO WHERE ( COMPANY_CODE = :company_code ) AND  ( (USER_ID < :user_id) OR  (USER_ID = :user_id AND TRANSACTION_CODE < :transaction_code) OR  (USER_ID = :user_id AND TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE < :effective_date) OR  (USER_ID = :user_id AND TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA < :user_area)) ";
				else 
					pagingWhere = ".TOBMO WHERE ( COMPANY_CODE = :company_code ) AND  ( (USER_ID < :user_id) OR  (USER_ID = :user_id AND TRANSACTION_CODE < :transaction_code) OR  (USER_ID = :user_id AND TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE < :effective_date) OR  (USER_ID = :user_id AND TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA < :user_area)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , USER_ID DESC  , TRANSACTION_CODE DESC  , EFFECTIVE_DATE DESC  , USER_AREA DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBMO ( ");
		sb.append("COMPANY_CODE, USER_ID, TRANSACTION_CODE, EFFECTIVE_DATE, USER_AREA, LIMIT_AMOUNT )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBMO ");
		sb.append(" SET COMPANY_CODE = ?, USER_ID = ?, TRANSACTION_CODE = ?, EFFECTIVE_DATE = ?, USER_AREA = ?, LIMIT_AMOUNT = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND USER_ID = ?  AND TRANSACTION_CODE = ?  AND EFFECTIVE_DATE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBMO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND USER_ID = ?  AND TRANSACTION_CODE = ?  AND EFFECTIVE_DATE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

}
/*------------End  TOBMOTableDescp.java-----------*/
