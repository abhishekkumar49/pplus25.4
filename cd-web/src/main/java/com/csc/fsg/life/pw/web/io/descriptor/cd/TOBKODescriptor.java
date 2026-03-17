package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

/* Modifications : ENH1243 */

public class TOBKODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  OFFICE_TYPE,  PRODUCER_TYPE,  EFFECTIVE_DATE,  USER_AREA,  PERCENT_ALLOWED,  MINIMUM_PAYMENT,  MAXIMUM_PAYMENT,  NUMBER_OF_ALLOWED_REQ   FROM ";

	public void initialize() {
		setRowClass(TOBKORow.class);
		setTableName("TOBKO");
		setTableId("OBK");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfficeType","setOfficeType","OFFICE_TYPE,1,2,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProducerType","setProducerType","PRODUCER_TYPE,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserArea","setUserArea","USER_AREA,1,5,8,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPercentAllowed","setPercentAllowed","PERCENT_ALLOWED,3,6,7,4,false|,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumPayment","setMinimumPayment","MINIMUM_PAYMENT,3,7,11,2,false|,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaximumPayment","setMaximumPayment","MAXIMUM_PAYMENT,3,8,11,2,false|,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getNumberOfAllowedReq","setNumberOfAllowedReq","NUMBER_OF_ALLOWED_REQ,3,9,2,0,false|,0,INTEGER,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBKO WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  OFFICE_TYPE CONCAT  PRODUCER_TYPE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  USER_AREA >= ?  ) ";
					else 
						pagingWhere = ".TOBKO WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  OFFICE_TYPE CONCAT  PRODUCER_TYPE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  USER_AREA > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBKO WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  OFFICE_TYPE CONCAT  PRODUCER_TYPE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  USER_AREA >= ?  ) ";
					else 
						pagingWhere = ".TOBKO WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  OFFICE_TYPE CONCAT  PRODUCER_TYPE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  USER_AREA > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , OFFICE_TYPE , PRODUCER_TYPE , EFFECTIVE_DATE , USER_AREA"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBKO WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  OFFICE_TYPE CONCAT  PRODUCER_TYPE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  USER_AREA < ?  ) ";
				else 
					pagingWhere = ".TOBKO WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  OFFICE_TYPE CONCAT  PRODUCER_TYPE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  USER_AREA < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , OFFICE_TYPE DESC  , PRODUCER_TYPE DESC  , EFFECTIVE_DATE DESC  , USER_AREA DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBKO ( ");
		sb.append("COMPANY_CODE, OFFICE_TYPE, PRODUCER_TYPE, EFFECTIVE_DATE, USER_AREA, PERCENT_ALLOWED, MINIMUM_PAYMENT, MAXIMUM_PAYMENT, NUMBER_OF_ALLOWED_REQ )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBKO ");
		sb.append(" SET COMPANY_CODE = ?, OFFICE_TYPE = ?, PRODUCER_TYPE = ?, EFFECTIVE_DATE = ?, USER_AREA = ?, PERCENT_ALLOWED = ?, MINIMUM_PAYMENT = ?, MAXIMUM_PAYMENT = ?, NUMBER_OF_ALLOWED_REQ = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND OFFICE_TYPE = ?  AND PRODUCER_TYPE = ?  AND EFFECTIVE_DATE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBKO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND OFFICE_TYPE = ?  AND PRODUCER_TYPE = ?  AND EFFECTIVE_DATE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

}
