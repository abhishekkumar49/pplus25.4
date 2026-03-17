/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOB4O*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

/* Modifications : ENH1261 */

public class TOB4ODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  VARIATION_CODE_1,  VARIATION_CODE_2,  ADV_PLAN_CODE,  EFFECTIVE_DATE,  COV_PLAN_CODE,  PRODUCER_TYPE,  TRX_TYPE,  DURATION,  LEVEL_CODE,  AGENT_ROLE_CODE,  USER_AREA,  ADVANCE_BASIS,  BILL_OPT_CD_1,  BILL_OPT_CD_2,  BILL_OPT_CD_3,  BILL_OPT_CD_4,  BILL_OPT_CD_5,  BILL_OPT_CD_6,  PCT_MON_USE_CODE,  ADVANCE_PCT,  ADVANCE_MON,  INTERIM_REC_DAYS,  ULTIMATE_REC_DAYS,  AS_EARNED_IND   FROM ";

	public void initialize() {
		setRowClass(TOB4ORow.class);
		setTableName("TOB4O");
		setTableId("OB4");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode1","setVariationCode1","VARIATION_CODE_1,1,2,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode2","setVariationCode2","VARIATION_CODE_2,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdvPlanCode","setAdvPlanCode","ADV_PLAN_CODE,1,4,6,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,5,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCovPlanCode","setCovPlanCode","COV_PLAN_CODE,1,6,6,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProducerType","setProducerType","PRODUCER_TYPE,1,7,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTrxType","setTrxType","TRX_TYPE,1,8,4,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDuration","setDuration","DURATION,3,9,2,0,true|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLevelCode","setLevelCode","LEVEL_CODE,3,10,2,0,true|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAgentRoleCode","setAgentRoleCode","AGENT_ROLE_CODE,1,11,2,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserArea","setUserArea","USER_AREA,1,12,8,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdvanceBasis","setAdvanceBasis","ADVANCE_BASIS,1,13,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBillOptCd1","setBillOptCd1","BILL_OPT_CD_1,1,14,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBillOptCd2","setBillOptCd2","BILL_OPT_CD_2,1,15,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBillOptCd3","setBillOptCd3","BILL_OPT_CD_3,1,16,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBillOptCd4","setBillOptCd4","BILL_OPT_CD_4,1,17,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBillOptCd5","setBillOptCd5","BILL_OPT_CD_5,1,18,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBillOptCd6","setBillOptCd6","BILL_OPT_CD_6,1,19,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPctMonUseCode","setPctMonUseCode","PCT_MON_USE_CODE,1,20,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdvancePct","setAdvancePct","ADVANCE_PCT,3,21,5,2,false|,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdvanceMon","setAdvanceMon","ADVANCE_MON,3,22,2,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getInterimRecDays","setInterimRecDays","INTERIM_REC_DAYS,3,23,3,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUltimateRecDays","setUltimateRecDays","ULTIMATE_REC_DAYS,3,24,3,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAsEarnedInd","setAsEarnedInd","AS_EARNED_IND,1,25,2,0,false|,0,CHAR,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOB4O WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  VARIATION_CODE_1 CONCAT  VARIATION_CODE_2 CONCAT  ADV_PLAN_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  COV_PLAN_CODE CONCAT  TRX_TYPE CONCAT  CHAR(DURATION)  CONCAT  CHAR(LEVEL_CODE)  CONCAT  AGENT_ROLE_CODE CONCAT  USER_AREA >= ?  ) ";
					else 
						pagingWhere = ".TOB4O WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  VARIATION_CODE_1 CONCAT  VARIATION_CODE_2 CONCAT  ADV_PLAN_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  COV_PLAN_CODE CONCAT  TRX_TYPE CONCAT  CHAR(DURATION)  CONCAT  CHAR(LEVEL_CODE)  CONCAT  AGENT_ROLE_CODE CONCAT  USER_AREA > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TOB4O WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  VARIATION_CODE_1 CONCAT  VARIATION_CODE_2 CONCAT  ADV_PLAN_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  COV_PLAN_CODE CONCAT  TRX_TYPE CONCAT  CHAR(DURATION)  CONCAT  CHAR(LEVEL_CODE)  CONCAT  AGENT_ROLE_CODE CONCAT  USER_AREA >= ?  ) ";
					else 
						pagingWhere = ".TOB4O WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  VARIATION_CODE_1 CONCAT  VARIATION_CODE_2 CONCAT  ADV_PLAN_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  COV_PLAN_CODE CONCAT  TRX_TYPE CONCAT  CHAR(DURATION)  CONCAT  CHAR(LEVEL_CODE)  CONCAT  AGENT_ROLE_CODE CONCAT  USER_AREA > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , VARIATION_CODE_1 , VARIATION_CODE_2 , ADV_PLAN_CODE , EFFECTIVE_DATE , COV_PLAN_CODE , TRX_TYPE , DURATION , LEVEL_CODE , AGENT_ROLE_CODE , USER_AREA"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOB4O WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  VARIATION_CODE_1 CONCAT  VARIATION_CODE_2 CONCAT  ADV_PLAN_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  COV_PLAN_CODE CONCAT  TRX_TYPE CONCAT  CHAR(DURATION)  CONCAT  CHAR(LEVEL_CODE)  CONCAT  AGENT_ROLE_CODE CONCAT  USER_AREA < ?  ) ";
				else 
					pagingWhere = ".TOB4O WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  VARIATION_CODE_1 CONCAT  VARIATION_CODE_2 CONCAT  ADV_PLAN_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  COV_PLAN_CODE CONCAT  TRX_TYPE CONCAT  CHAR(DURATION)  CONCAT  CHAR(LEVEL_CODE)  CONCAT  AGENT_ROLE_CODE CONCAT  USER_AREA < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , VARIATION_CODE_1 DESC  , VARIATION_CODE_2 DESC  , ADV_PLAN_CODE DESC  , EFFECTIVE_DATE DESC  , COV_PLAN_CODE DESC  , TRX_TYPE DESC  , DURATION DESC  , LEVEL_CODE DESC  , AGENT_ROLE_CODE DESC  , USER_AREA DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOB4O ( ");
		sb.append("COMPANY_CODE, VARIATION_CODE_1, VARIATION_CODE_2, ADV_PLAN_CODE, EFFECTIVE_DATE, COV_PLAN_CODE, PRODUCER_TYPE, TRX_TYPE, DURATION, LEVEL_CODE, AGENT_ROLE_CODE, USER_AREA, ADVANCE_BASIS, BILL_OPT_CD_1, BILL_OPT_CD_2, BILL_OPT_CD_3, BILL_OPT_CD_4, BILL_OPT_CD_5, BILL_OPT_CD_6, PCT_MON_USE_CODE, ADVANCE_PCT, ADVANCE_MON, INTERIM_REC_DAYS, ULTIMATE_REC_DAYS, AS_EARNED_IND )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOB4O ");
		sb.append(" SET COMPANY_CODE = ?, VARIATION_CODE_1 = ?, VARIATION_CODE_2 = ?, ADV_PLAN_CODE = ?, EFFECTIVE_DATE = ?, COV_PLAN_CODE = ?, PRODUCER_TYPE = ?, TRX_TYPE = ?, DURATION = ?, LEVEL_CODE = ?, AGENT_ROLE_CODE = ?, USER_AREA = ?, ADVANCE_BASIS = ?, BILL_OPT_CD_1 = ?, BILL_OPT_CD_2 = ?, BILL_OPT_CD_3 = ?, BILL_OPT_CD_4 = ?, BILL_OPT_CD_5 = ?, BILL_OPT_CD_6 = ?, PCT_MON_USE_CODE = ?, ADVANCE_PCT = ?, ADVANCE_MON = ?, INTERIM_REC_DAYS = ?, ULTIMATE_REC_DAYS = ?, AS_EARNED_IND = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND ADV_PLAN_CODE = ?  AND EFFECTIVE_DATE = ?  AND COV_PLAN_CODE = ?  AND PRODUCER_TYPE = ? AND TRX_TYPE = ?  AND DURATION = ?  AND LEVEL_CODE = ?  AND AGENT_ROLE_CODE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOB4O ");
		sb.append(" WHERE COMPANY_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND ADV_PLAN_CODE = ?  AND EFFECTIVE_DATE = ?  AND COV_PLAN_CODE = ?  AND PRODUCER_TYPE = ? AND TRX_TYPE = ?  AND DURATION = ?  AND LEVEL_CODE = ?  AND AGENT_ROLE_CODE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

}
/*------------End  TOB4OTableDescp.java-----------*/
