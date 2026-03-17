/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBTO*/
/* Modifications: ENH1146 */
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOBTODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  CONTRACT_TYPE,  EFFECTIVE_DATE,  COMP_ARRANGEMNT   FROM ";

	public void initialize() {
		setRowClass(TOBTORow.class);
		setTableName("TOBTO");
		setTableId("OBT");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getContractType","setContractType","CONTRACT_TYPE,1,2,6,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompArrangemnt","setCompArrangemnt","COMP_ARRANGEMNT,1,4,2,0,false|,0,CHAR,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBTO WHERE ( COMPANY_CODE = :company_code ) AND  ( (CONTRACT_TYPE > :contract_type) OR  (CONTRACT_TYPE = :contract_type AND EFFECTIVE_DATE > :effective_date) OR (CONTRACT_TYPE = :contract_type AND EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".TOBTO WHERE ( COMPANY_CODE = :company_code ) AND  ( (CONTRACT_TYPE > :contract_type) OR  (CONTRACT_TYPE = :contract_type AND EFFECTIVE_DATE > :effective_date)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBTO WHERE ( COMPANY_CODE = :company_code ) AND  ( (CONTRACT_TYPE > :contract_type) OR  (CONTRACT_TYPE = :contract_type AND EFFECTIVE_DATE > :effective_date) OR (CONTRACT_TYPE = :contract_type AND EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".TOBTO WHERE ( COMPANY_CODE = :company_code ) AND  ( (CONTRACT_TYPE > :contract_type) OR  (CONTRACT_TYPE = :contract_type AND EFFECTIVE_DATE > :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE , CONTRACT_TYPE , EFFECTIVE_DATE DESC"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBTO WHERE ( COMPANY_CODE = :company_code ) AND  ( (CONTRACT_TYPE < :contract_type) OR  (CONTRACT_TYPE = :contract_type AND EFFECTIVE_DATE < :effective_date)) ";
				else 
					pagingWhere = ".TOBTO WHERE ( COMPANY_CODE = :company_code ) AND  ( (CONTRACT_TYPE < :contract_type) OR  (CONTRACT_TYPE = :contract_type AND EFFECTIVE_DATE < :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , CONTRACT_TYPE DESC  , EFFECTIVE_DATE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBTO ( ");
		sb.append("COMPANY_CODE, CONTRACT_TYPE, EFFECTIVE_DATE, COMP_ARRANGEMNT )");
		sb.append(" VALUES (?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBTO ");
		sb.append(" SET COMPANY_CODE = ?, CONTRACT_TYPE = ?, EFFECTIVE_DATE = ?, COMP_ARRANGEMNT = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND CONTRACT_TYPE = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBTO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND CONTRACT_TYPE = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

}
/*------------End  TOBTOTableDescp.java-----------*/
