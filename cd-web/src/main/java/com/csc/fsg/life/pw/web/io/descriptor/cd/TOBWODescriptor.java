/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBWO*/
/* Modifications: ENH1146 */
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOBWODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_GROUPING,  SCHEMA_GROUP,  OCCUR_NUMBER,  EFFECTIVE_DATE,  FLEX_COMP_SCHEMA_TYPE   FROM ";

	public void initialize() {
		setRowClass(TOBWORow.class);
		setTableName("TOBWO");
		setTableId("OBW");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductGrouping","setProductGrouping","PRODUCT_GROUPING,1,2,2,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSchemaGroup","setSchemaGroup","SCHEMA_GROUP,3,3,2,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOccurNumber","setOccurNumber","OCCUR_NUMBER,3,4,2,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,5,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFlexCompSchemaType","setFlexCompSchemaType","FLEX_COMP_SCHEMA_TYPE,1,6,2,0,false|,0,CHAR,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBWO WHERE ( COMPANY_CODE = :company_code ) AND  ( (PRODUCT_GROUPING > :product_grouping) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP > :schema_group) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP = :schema_group AND OCCUR_NUMBER > :occur_number) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP = :schema_group AND OCCUR_NUMBER = :occur_number AND EFFECTIVE_DATE > :effective_date) OR (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP = :schema_group AND OCCUR_NUMBER = :occur_number AND EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".TOBWO WHERE ( COMPANY_CODE = :company_code ) AND  ( (PRODUCT_GROUPING > :product_grouping) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP > :schema_group) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP = :schema_group AND OCCUR_NUMBER > :occur_number) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP = :schema_group AND OCCUR_NUMBER = :occur_number AND EFFECTIVE_DATE > :effective_date)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBWO WHERE ( COMPANY_CODE = :company_code ) AND  ( (PRODUCT_GROUPING > :product_grouping) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP > :schema_group) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP = :schema_group AND OCCUR_NUMBER > :occur_number) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP = :schema_group AND OCCUR_NUMBER = :occur_number AND EFFECTIVE_DATE > :effective_date) OR (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP = :schema_group AND OCCUR_NUMBER = :occur_number AND EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".TOBWO WHERE ( COMPANY_CODE = :company_code ) AND  ( (PRODUCT_GROUPING > :product_grouping) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP > :schema_group) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP = :schema_group AND OCCUR_NUMBER > :occur_number) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP = :schema_group AND OCCUR_NUMBER = :occur_number AND EFFECTIVE_DATE > :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_GROUPING , SCHEMA_GROUP , OCCUR_NUMBER , EFFECTIVE_DATE DESC"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBWO WHERE ( COMPANY_CODE = :company_code ) AND  ( (PRODUCT_GROUPING < :product_grouping) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP < :schema_group) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP = :schema_group AND OCCUR_NUMBER < :occur_number) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP = :schema_group AND OCCUR_NUMBER = :occur_number AND EFFECTIVE_DATE < :effective_date)) ";
				else 
					pagingWhere = ".TOBWO WHERE ( COMPANY_CODE = :company_code ) AND  ( (PRODUCT_GROUPING < :product_grouping) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP < :schema_group) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP = :schema_group AND OCCUR_NUMBER < :occur_number) OR  (PRODUCT_GROUPING = :product_grouping AND SCHEMA_GROUP = :schema_group AND OCCUR_NUMBER = :occur_number AND EFFECTIVE_DATE < :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_GROUPING DESC  , SCHEMA_GROUP DESC  , OCCUR_NUMBER DESC  , EFFECTIVE_DATE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBWO ( ");
		sb.append("COMPANY_CODE, PRODUCT_GROUPING, SCHEMA_GROUP, OCCUR_NUMBER, EFFECTIVE_DATE, FLEX_COMP_SCHEMA_TYPE )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBWO ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_GROUPING = ?, SCHEMA_GROUP = ?, OCCUR_NUMBER = ?, EFFECTIVE_DATE = ?, FLEX_COMP_SCHEMA_TYPE = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_GROUPING = ?  AND SCHEMA_GROUP = ?  AND OCCUR_NUMBER = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBWO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_GROUPING = ?  AND SCHEMA_GROUP = ?  AND OCCUR_NUMBER = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

}
/*------------End  TOBWOTableDescp.java-----------*/
