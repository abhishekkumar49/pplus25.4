package com.csc.fsg.life.webapp.export;

import com.csc.fsg.life.webapp.util.StringUtility;

/* Modification: ENH0789, ENH1524 */

public class CommonData {

	private String companyCode;
	private String policyNumber;
	private String agentId;
	private String agentProfile;
	private String trxCode;
	private String effectiveDate;
	private String onlineDateTimeStamp;
	private String groupProcessesInd;
	private String operId;
	private String termId;
	private String originatorCode;
	private String onlineDeletedRevisedInd;
	private String sortClassCode;
	private String sortSequence;
	private String sortDate;
	private String fileCode;
	private String processDate;
	private String systemSourceCode;
	private String reversalCode;
	private String reversalDate;
	private String reversalFileCode;
	private String sourceOfTrxCode;
	private String trxAmt;
	private String adminSeqNo;
	private String coverageSeqNo;
	private String explodeIndicator;
	private String productCode;
	private String systemDate;
	private String hourAndMinute;
	private String interExternInd;
	private String batchCode;
	private String seqNo;
	private String clientIdNo;
	private String adminPostNo;
	private String origEffectiveDate;
	private String recordType;
	private String actionInd;
	private String historyProcessDate;
	private String confirmationIdInd;
	private String confirmationId;
	private String originalUserId;
	private String approvalInd;
	private String numberApproversNeeded;
	private String processInd;
	private String errorArea;
	private String fundNumber;
	private String tradePartnerIdNum;
	private String clearinghouseName;
	private String tradePartnerCntlNum;
	private String clearinghouseCntlNum;
	private String distribCustAcctNum;
	private String distribTrxIdNum;
	private String applicationCntlNum;
	private String teamId;
	private String origProcessDate;

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getPolicyNumber() {
		return StringUtility.getRightJustifiedString(policyNumber, 15);
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public String getAgentId() {
		return StringUtility.getRightJustifiedString(agentId, 10);
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getAgentProfile() {
		return StringUtility.getRightJustifiedString(agentProfile, 3);
	}

	public void setAgentProfile(String agentProfile) {
		this.agentProfile = agentProfile;
	}

	public String getTrxCode() {
		return StringUtility.getLeftJustifiedString(trxCode, 4);
	}

	public void setTrxCode(String trxCode) {
		this.trxCode = trxCode;
	}

	public String getEffectiveDate() {
		return StringUtility.getLeftJustifiedString(effectiveDate, 8, "0");
	}

	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public String getOnlineDateTimeStamp() {
		return StringUtility.getLeftJustifiedString(onlineDateTimeStamp, 14, "0");
	}

	public void setOnlineDateTimeStamp(String onlineDateTimeStamp) {
		this.onlineDateTimeStamp = onlineDateTimeStamp;
	}

	public String getGroupProcessesInd() {
		return StringUtility.getLeftJustifiedString(groupProcessesInd, 1);
	}

	public void setGroupProcessesInd(String groupProcessesInd) {
		this.groupProcessesInd = groupProcessesInd;
	}

	public String getOperId() {
		return StringUtility.getLeftJustifiedString(operId, 4);
	}

	public void setOperId(String operId) {
		this.operId = operId;
	}

	public String getTermId() {
		return  StringUtility.getLeftJustifiedString(termId, 4);
	}

	public void setTermId(String termId) {
		this.termId = termId;
	}

	public String getOriginatorCode() {
		return StringUtility.getLeftJustifiedString(originatorCode, 8);
	}

	public void setOriginatorCode(String originatorCode) {
		this.originatorCode = originatorCode;
	}

	public String getOnlineDeletedRevisedInd() {
		return StringUtility.getLeftJustifiedString(onlineDeletedRevisedInd, 1);
	}

	public void setOnlineDeletedRevisedInd(String onlineDeletedRevisedInd) {
		this.onlineDeletedRevisedInd = onlineDeletedRevisedInd;
	}

	public String getSortClassCode() {
		return StringUtility.getLeftJustifiedString(sortClassCode, 1, "0");
	}

	public void setSortClassCode(String sortClassCode) {
		this.sortClassCode = sortClassCode;
	}

	public String getSortSequence() {
		return StringUtility.getLeftJustifiedString(sortSequence, 3, "0");
	}

	public void setSortSequence(String sortSequence) {
		this.sortSequence = sortSequence;
	}

	public String getSortDate() {
		return StringUtility.getLeftJustifiedString(sortDate, 8, "0");
	}

	public void setSortDate(String sortDate) {
		this.sortDate = sortDate;
	}
	
	public String getFileCode() {
		return StringUtility.getLeftJustifiedString(fileCode, 5, "0");
	}

	public void setFileCode(String fileCode) {
		this.fileCode = fileCode;
	}

	public String getProcessDate() {
		return StringUtility.getLeftJustifiedString(processDate, 8, "0");
	}

	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	public String getSystemSourceCode() {
		return StringUtility.getLeftJustifiedString(systemSourceCode, 2);
	}

	public void setSystemSourceCode(String systemSourceCode) {
		this.systemSourceCode = systemSourceCode;
	}

	public String getReversalCode() {
		return StringUtility.getLeftJustifiedString(reversalCode, 1);
	}

	public void setReversalCode(String reversalCode) {
		this.reversalCode = reversalCode;
	}

	public String getReversalDate() {
		return StringUtility.getLeftJustifiedString(reversalDate, 8, "0");
	}

	public void setReversalDate(String reversalDate) {
		this.reversalDate = reversalDate;
	}

	public String getReversalFileCode() {
		return StringUtility.getLeftJustifiedString(reversalFileCode, 5, "0");
	}

	public void setReversalFileCode(String reversalFileCode) {
		this.reversalFileCode = reversalFileCode;
	}

	public String getSourceOfTrxCode() {
		return StringUtility.getLeftJustifiedString(sourceOfTrxCode, 1);
	}

	public void setSourceOfTrxCode(String sourceOfTrxCode) {
		this.sourceOfTrxCode = sourceOfTrxCode;
	}

	public String getTrxAmt(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(trxAmt, 9, 2, "0", formatForCSV);
	}

	public void setTrxAmt(String trxAmt) {
		this.trxAmt = trxAmt;
	}

	public String getAdminSeqNo() {
		return StringUtility.getDecimalAsJustifiedString(adminSeqNo, 11, 0, "0", false);
	}

	public void setAdminSeqNo(String adminSeqNo) {
		this.adminSeqNo = adminSeqNo;
	}

	public String getCoverageSeqNo() {
		return StringUtility.getLeftJustifiedString(coverageSeqNo, 2);
	}

	public void setCoverageSeqNo(String coverageSeqNo) {
		this.coverageSeqNo = coverageSeqNo;
	}

	public String getExplodeIndicator() {
		return StringUtility.getLeftJustifiedString(explodeIndicator, 1);
	}

	public void setExplodeIndicator(String explodeIndicator) {
		this.explodeIndicator = explodeIndicator;
	}

	public String getProductCode() {
		return StringUtility.getLeftJustifiedString(productCode, 2);
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getSystemDate() {
		return StringUtility.getLeftJustifiedString(systemDate, 6, "0");
	}

	public void setSystemDate(String systemDate) {
		this.systemDate = systemDate;
	}

	public String getHourAndMinute() {
		return StringUtility.getLeftJustifiedString(hourAndMinute, 4, "0");
	}

	public void setHourAndMinute(String hourAndMinute) {
		this.hourAndMinute = hourAndMinute;
	}

	public String getInterExternInd() {
		return StringUtility.getLeftJustifiedString(interExternInd, 1);
	}

	public void setInterExternInd(String interExternInd) {
		this.interExternInd = interExternInd;
	}

	public String getBatchCode() {
		return StringUtility.getLeftJustifiedString(batchCode, 2);
	}

	public void setBatchCode(String batchCode) {
		this.batchCode = batchCode;
	}

	public String getSeqNo() {
		return StringUtility.getLeftJustifiedString(seqNo, 5, "0");
	}

	public void setSeqNo(String seqNo) {
		this.seqNo = seqNo;
	}

	public String getClientIdNo() {
		return StringUtility.getLeftJustifiedString(clientIdNo, 15);
	}

	public void setClientIdNo(String clientIdNo) {
		this.clientIdNo = clientIdNo;
	}

	public String getAdminPostNo() {
		return StringUtility.getLeftJustifiedString(adminPostNo, 12);
	}

	public void setAdminPostNo(String adminPostNo) {
		this.adminPostNo = adminPostNo;
	}

	public String getOrigEffectiveDate() {
		return StringUtility.getLeftJustifiedString(origEffectiveDate, 8);
	}

	public void setOrigEffectiveDate(String origEffectiveDate) {
		this.origEffectiveDate = origEffectiveDate;
	}

	public String getRecordType() {
		return StringUtility.getLeftJustifiedString(recordType, 1);
	}

	public void setRecordType(String recordType) {
		this.recordType = recordType;
	}

	public String getActionInd() {
		return StringUtility.getLeftJustifiedString(actionInd, 1);
	}

	public void setActionInd(String actionInd) {
		this.actionInd = actionInd;
	}

	public String getHistoryProcessDate() {
		return StringUtility.getLeftJustifiedString(historyProcessDate, 8);
	}

	public void setHistoryProcessDate(String historyProcessDate) {
		this.historyProcessDate = historyProcessDate;
	}

	public String getConfirmationIdInd() {
		return StringUtility.getLeftJustifiedString(confirmationIdInd, 1);
	}

	public void setConfirmationIdInd(String confirmationIdInd) {
		this.confirmationIdInd = confirmationIdInd;
	}

	public String getConfirmationId() {
		return StringUtility.getLeftJustifiedString(confirmationId, 11);
	}

	public void setConfirmationId(String confirmationId) {
		this.confirmationId = confirmationId;
	}

	public String getOriginalUserId() {
		return StringUtility.getLeftJustifiedString(originalUserId, 8);
	}

	public void setOriginalUserId(String originalUserId) {
		this.originalUserId = originalUserId;
	}

	public String getApprovalInd() {
		return StringUtility.getLeftJustifiedString(approvalInd, 1);
	}

	public void setApprovalInd(String approvalInd) {
		this.approvalInd = approvalInd;
	}

	public String getNumberApproversNeeded() {
		return StringUtility.getLeftJustifiedString(numberApproversNeeded, 2);
	}

	public void setNumberApproversNeeded(String numberApproversNeeded) {
		this.numberApproversNeeded = numberApproversNeeded;
	}

	public String getProcessInd() {
		return StringUtility.getLeftJustifiedString(processInd, 1);
	}

	public void setProcessInd(String processInd) {
		this.processInd = processInd;
	}

	public String getErrorArea(int size) {
		return StringUtility.getLeftJustifiedString(errorArea, size);
	}

	public void setErrorArea(String errorArea) {
		this.errorArea = errorArea;
	}

	public String getFundNumber() {
		return StringUtility.getLeftJustifiedString(fundNumber, 3);
	}

	public void setFundNumber(String fundNumber) {
		this.fundNumber = fundNumber;
	}

	public String getTradePartnerIdNum() {
		return StringUtility.getLeftJustifiedString(tradePartnerIdNum, 20);
	}

	public void setTradePartnerIdNum(String tradePartnerIdNum) {
		this.tradePartnerIdNum = tradePartnerIdNum;
	}

	public String getClearinghouseName() {
		return StringUtility.getLeftJustifiedString(clearinghouseName, 30);
	}

	public void setClearinghouseName(String clearinghouseName) {
		this.clearinghouseName = clearinghouseName;
	}

	public String getTradePartnerCntlNum() {
		return StringUtility.getLeftJustifiedString(tradePartnerCntlNum, 30);
	}

	public void setTradePartnerCntlNum(String tradePartnerCntlNum) {
		this.tradePartnerCntlNum = tradePartnerCntlNum;
	}

	public String getClearinghouseCntlNum() {
		return StringUtility.getLeftJustifiedString(clearinghouseCntlNum, 30);
	}

	public void setClearinghouseCntlNum(String clearinghouseCntlNum) {
		this.clearinghouseCntlNum = clearinghouseCntlNum;
	}

	public String getDistribCustAcctNum() {
		return StringUtility.getLeftJustifiedString(distribCustAcctNum, 30);
	}

	public void setDistribCustAcctNum(String distribCustAcctNum) {
		this.distribCustAcctNum = distribCustAcctNum;
	}

	public String getDistribTrxIdNum() {
		return StringUtility.getLeftJustifiedString(distribTrxIdNum, 30);
	}

	public void setDistribTrxIdNum(String distribTrxIdNum) {
		this.distribTrxIdNum = distribTrxIdNum;
	}

	public String getApplicationCntlNum() {
		return StringUtility.getLeftJustifiedString(applicationCntlNum, 20);
	}

	public void setApplicationCntlNum(String applicationCntlNum) {
		this.applicationCntlNum = applicationCntlNum;
	}
	
	public String getPplusFutureUse(int size) {
		return StringUtility.getLeftJustifiedString("", size);
	}
	
	public String getFiller(int size) {
		return StringUtility.getLeftJustifiedString("", size);
	}

	public String getTeamId() {
		return StringUtility.getRightJustifiedString(teamId, 10);
	}

	public void setTeamId(String teamId) {
		this.teamId = teamId;
	}

	public String getOrigProcessDate() {
		return StringUtility.getLeftJustifiedString(origProcessDate, 8, "0");
	}

	public void setOrigProcessDate(String origProcessDate) {
		this.origProcessDate = origProcessDate;
	}
	
	
}