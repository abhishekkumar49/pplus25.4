/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBLO*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

/* Modifications : ENH1152 */

public class TOBLODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TRANSACTION_CODE,  EFFECTIVE_DATE,  TRANSACTION_AMOUNT,  USER_AREA,  NUMBER_OF_APPROVERS   FROM ";

	public void initialize() {
		setRowClass(TOBLORow.class);
		setTableName("TOBLO");
		setTableId("OBL");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTransactionCode","setTransactionCode","TRANSACTION_CODE,1,2,4,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTransactionAmount","setTransactionAmount","TRANSACTION_AMOUNT,3,4,11,2,true|,0,DOUBLE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserArea","setUserArea","USER_AREA,1,5,8,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getNumberOfApprovers","setNumberOfApprovers","NUMBER_OF_APPROVERS,3,6,2,0,false|,0,INTEGER,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBLO WHERE ( COMPANY_CODE = :company_code ) AND  ( (TRANSACTION_CODE > :transaction_code) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE > :effective_date) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND TRANSACTION_AMOUNT > :transaction_amount) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND TRANSACTION_AMOUNT = :transaction_amount AND USER_AREA > :user_area) OR (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND TRANSACTION_AMOUNT = :transaction_amount AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBLO WHERE ( COMPANY_CODE = :company_code ) AND  ( (TRANSACTION_CODE > :transaction_code) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE > :effective_date) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND TRANSACTION_AMOUNT > :transaction_amount) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND TRANSACTION_AMOUNT = :transaction_amount AND USER_AREA > :user_area)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBLO WHERE ( COMPANY_CODE = :company_code ) AND  ( (TRANSACTION_CODE > :transaction_code) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE > :effective_date) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND TRANSACTION_AMOUNT > :transaction_amount) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND TRANSACTION_AMOUNT = :transaction_amount AND USER_AREA > :user_area) OR (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND TRANSACTION_AMOUNT = :transaction_amount AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBLO WHERE ( COMPANY_CODE = :company_code ) AND  ( (TRANSACTION_CODE > :transaction_code) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE > :effective_date) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND TRANSACTION_AMOUNT > :transaction_amount) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND TRANSACTION_AMOUNT = :transaction_amount AND USER_AREA > :user_area)) ";
		 order = " ORDER BY COMPANY_CODE , TRANSACTION_CODE , EFFECTIVE_DATE DESC , TRANSACTION_AMOUNT , USER_AREA"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBLO WHERE ( COMPANY_CODE = :company_code ) AND  ( (TRANSACTION_CODE < :transaction_code) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE < :effective_date) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND TRANSACTION_AMOUNT < :transaction_amount) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND TRANSACTION_AMOUNT = :transaction_amount AND USER_AREA < :user_area)) ";
				else 
					pagingWhere = ".TOBLO WHERE ( COMPANY_CODE = :company_code ) AND  ( (TRANSACTION_CODE < :transaction_code) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE < :effective_date) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND TRANSACTION_AMOUNT < :transaction_amount) OR  (TRANSACTION_CODE = :transaction_code AND EFFECTIVE_DATE = :effective_date AND TRANSACTION_AMOUNT = :transaction_amount AND USER_AREA < :user_area)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TRANSACTION_CODE DESC  , EFFECTIVE_DATE DESC  , TRANSACTION_AMOUNT DESC  , USER_AREA DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBLO ( ");
		sb.append("COMPANY_CODE, TRANSACTION_CODE, EFFECTIVE_DATE, TRANSACTION_AMOUNT, USER_AREA, NUMBER_OF_APPROVERS )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBLO ");
		sb.append(" SET COMPANY_CODE = ?, TRANSACTION_CODE = ?, EFFECTIVE_DATE = ?, TRANSACTION_AMOUNT = ?, USER_AREA = ?, NUMBER_OF_APPROVERS = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TRANSACTION_CODE = ?  AND EFFECTIVE_DATE = ?  AND TRANSACTION_AMOUNT = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBLO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TRANSACTION_CODE = ?  AND EFFECTIVE_DATE = ?  AND TRANSACTION_AMOUNT = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

}
/*------------End  TOBLOTableDescp.java-----------*/
