package com.csc.fsg.life.aa.arch.bo;

/*Modifications: ENH1524*/

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.ibatis.type.Alias;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

@Component("natrxModel")
@Scope("prototype")
@Alias("NATRX")
public class NatrxModelImpl extends BaseBusinessObject implements NatrxModel{

	private Long seqNum;
	private String cyclNo;
	private  String companyCode;
	private String policyNumber;
	private String trxCode;
	private Date effectiveDate;
	private String groupProcessInd;
	private String originatorCode;
	private String onlineDelRevInd;
	private Date processDate;
	private Date origProcessDate;
	private String systemSorceCode;
	private String reversalCode;
	private String reversalDate;
	private Double trxAmount;
	private Long adminSequenceNo;
	private String coverageSeqNo;
	private String productCode;
	private String fundNumber;
	private String insuredLastName;
	private String policyStatus;
	private String coverageQualifier;
	private String premiumCategory;
	private String commissionInd;
	private Long multiplePaymtInd;
	private String ten35Indicator;
	private String initialPayInd;
	private Double percentOverride;
	private Long durationOver;
	private Long durationAdj;
	private Long surrenderedAmt;
	private Long surrdByFileCD;
	private String userArea1;
	private String userArea2;
	private String trxDescription;
	private String percentOverInd;
	private String specialClassCode;
	private String premiumClassCode;
	private String sequenceCapInd;
	private String plan1stDepDate;
	private Long premRateFactor;
	private String contraPremiumInd;
	private String commRteVarCodeA;
	private String commRteVarCodeB;
	private String commRteVarCodeC;
	private String specClassComCd;
	private String specClassComInd;
	private Long specClassPrem;
	private String ratFactCommCode;
	private String ratFactCommInd;
	private Long ratFactPremium;
	private Double basisAmount;
	private Date priorPaidtoDate;
	private Date paidtoDate;
	private String confirmationIdInd;
	private String confirmationId;
	private String nonStandardInd;
	private String retAgentID;
	private String retAgentPro;
	private String searchInd;
	private List<NatrxModel> natrxList = new ArrayList<NatrxModel>();
	
	public NatrxModelImpl(){
		
	}
	
	public NatrxModelImpl(NatrxModel natrxModel) {
		seqNum = natrxModel.getSeqNum();
		cyclNo = natrxModel.getCyclNo();
		companyCode = natrxModel.getCompanyCode();
		policyNumber = natrxModel.getPolicyNumber();
		trxCode = natrxModel.getTrxCode();
		effectiveDate = natrxModel.getEffectiveDate();
		groupProcessInd = natrxModel.getGroupProcessInd();
		originatorCode =natrxModel.getOriginatorCode();
		onlineDelRevInd=natrxModel.getOnlineDelRevInd();
		processDate = natrxModel.getProcessDate();
		systemSorceCode = natrxModel.getSystemSorceCode();
		reversalCode=natrxModel.getReversalCode();
		reversalDate = natrxModel.getReversalDate();
		trxAmount = natrxModel.getTrxAmount();
		adminSequenceNo = natrxModel.getAdminSequenceNo();
		coverageSeqNo = natrxModel.getCoverageSeqNo();
		productCode = natrxModel.getProductCode();
		fundNumber = natrxModel.getFundNumber();
		insuredLastName = natrxModel.getInsuredLastName();
		policyStatus = natrxModel.getPolicyStatus();
		coverageQualifier = natrxModel.getCoverageQualifier();
		premiumCategory =natrxModel.getPremiumCategory();
		commissionInd = natrxModel.getCommissionInd();
		multiplePaymtInd = natrxModel.getMultiplePaymtInd();
		ten35Indicator = natrxModel.getTen35Indicator();
		initialPayInd = natrxModel.getInitialPayInd();
		percentOverride = natrxModel.getPercentOverride();
		durationOver = natrxModel.getDurationOver();
		durationAdj = natrxModel.getDurationAdj();
		surrenderedAmt = natrxModel.getSurrenderedAmt();
		surrdByFileCD = natrxModel.getSurrdByFileCD();
		userArea1 = natrxModel.getUserArea1();
		userArea2 = natrxModel.getUserArea2();
		trxDescription = natrxModel.getTrxDescription();
		percentOverInd = natrxModel.getPercentOverInd();
		specialClassCode = natrxModel.getSpecialClassCode();
		premiumClassCode = natrxModel.getPremiumClassCode();
		sequenceCapInd = natrxModel.getSequenceCapInd();
		plan1stDepDate = natrxModel.getPlan1stDepDate();
		premRateFactor = natrxModel.getPremRateFactor();
		contraPremiumInd = natrxModel.getContraPremiumInd();
		commRteVarCodeA = natrxModel.getCommRteVarCodeA();
		commRteVarCodeB = natrxModel.getCommRteVarCodeB();
		commRteVarCodeC = natrxModel.getCommRteVarCodeC();
		specClassComCd = natrxModel.getSpecClassComCd();
		specClassComInd = natrxModel.getSpecClassComInd();
		specClassPrem = natrxModel.getSpecClassPrem();
		ratFactCommCode = natrxModel.getRatFactCommCode();
		ratFactCommInd = natrxModel.getRatFactCommInd();
		ratFactPremium = natrxModel.getRatFactPremium();
		basisAmount = natrxModel.getBasisAmount();
		priorPaidtoDate = natrxModel.getPriorPaidtoDate();
		paidtoDate = natrxModel.getPaidtoDate();
		confirmationIdInd = natrxModel.getConfirmationIdInd();
		confirmationId = natrxModel.getConfirmationId();
		nonStandardInd = natrxModel.getNonStandardInd();
		retAgentID= natrxModel.getRetAgentID();
		retAgentPro=natrxModel.getRetAgentPro();
		searchInd=natrxModel.getSearchInd();
		natrxList = natrxModel.getNatrxList();
		origProcessDate = natrxModel.getOrigProcessDate();
	}

	public Long getSeqNum() {
		return seqNum;
	}

	public void setSeqNum(Long seqNum) {
		this.seqNum = seqNum;
	}

	public String getCyclNo() {
		return cyclNo;
	}

	public void setCyclNo(String cyclNo) {
		this.cyclNo = cyclNo;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public String getTrxCode() {
		return trxCode;
	}

	public void setTrxCode(String trxCode) {
		this.trxCode = trxCode;
	}

	public Date getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public String getGroupProcessInd() {
		return groupProcessInd;
	}

	public void setGroupProcessInd(String groupProcessInd) {
		this.groupProcessInd = groupProcessInd;
	}

	public String getOriginatorCode() {
		return originatorCode;
	}

	public void setOriginatorCode(String originatorCode) {
		this.originatorCode = originatorCode;
	}

	public String getOnlineDelRevInd() {
		return onlineDelRevInd;
	}

	public void setOnlineDelRevInd(String onlineDelRevInd) {
		this.onlineDelRevInd = onlineDelRevInd;
	}

	public Date getProcessDate() {
		return processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public String getSystemSorceCode() {
		return systemSorceCode;
	}

	public void setSystemSorceCode(String systemSorceCode) {
		this.systemSorceCode = systemSorceCode;
	}

	public String getReversalCode() {
		return reversalCode;
	}

	public void setReversalCode(String reversalCode) {
		this.reversalCode = reversalCode;
	}

	public String getReversalDate() {
		return reversalDate;
	}

	public void setReversalDate(String reversalDate) {
		this.reversalDate = reversalDate;
	}

	public Double getTrxAmount() {
		return trxAmount;
	}

	public void setTrxAmount(Double trxAmount) {
		this.trxAmount = trxAmount;
	}

	public Long getAdminSequenceNo() {
		return adminSequenceNo;
	}

	public void setAdminSequenceNo(Long adminSequenceNo) {
		this.adminSequenceNo = adminSequenceNo;
	}

	public String getCoverageSeqNo() {
		return coverageSeqNo;
	}

	public void setCoverageSeqNo(String coverageSeqNo) {
		this.coverageSeqNo = coverageSeqNo;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getFundNumber() {
		return fundNumber;
	}

	public void setFundNumber(String fundNumber) {
		this.fundNumber = fundNumber;
	}

	public String getInsuredLastName() {
		return insuredLastName;
	}

	public void setInsuredLastName(String insuredLastName) {
		this.insuredLastName = insuredLastName;
	}

	public String getPolicyStatus() {
		return policyStatus;
	}

	public void setPolicyStatus(String policyStatus) {
		this.policyStatus = policyStatus;
	}

	public String getCoverageQualifier() {
		return coverageQualifier;
	}

	public void setCoverageQualifier(String coverageQualifier) {
		this.coverageQualifier = coverageQualifier;
	}

	public String getPremiumCategory() {
		return premiumCategory;
	}

	public void setPremiumCategory(String premiumCategory) {
		this.premiumCategory = premiumCategory;
	}

	public String getCommissionInd() {
		return commissionInd;
	}

	public void setCommissionInd(String commissionInd) {
		this.commissionInd = commissionInd;
	}

	public Long getMultiplePaymtInd() {
		return multiplePaymtInd;
	}

	public void setMultiplePaymtInd(Long multiplePaymtInd) {
		this.multiplePaymtInd = multiplePaymtInd;
	}

	public String getTen35Indicator() {
		return ten35Indicator;
	}

	public void setTen35Indicator(String ten35Indicator) {
		this.ten35Indicator = ten35Indicator;
	}

	public String getInitialPayInd() {
		return initialPayInd;
	}

	public void setInitialPayInd(String initialPayInd) {
		this.initialPayInd = initialPayInd;
	}

	public Double getPercentOverride() {
		return percentOverride;
	}

	public void setPercentOverride(Double percentOverride) {
		this.percentOverride = percentOverride;
	}

	public Long getDurationOver() {
		return durationOver;
	}

	public void setDurationOver(Long durationOver) {
		this.durationOver = durationOver;
	}

	public Long getDurationAdj() {
		return durationAdj;
	}

	public void setDurationAdj(Long durationAdj) {
		this.durationAdj = durationAdj;
	}

	public Long getSurrenderedAmt() {
		return surrenderedAmt;
	}

	public void setSurrenderedAmt(Long surrenderedAmt) {
		this.surrenderedAmt = surrenderedAmt;
	}

	public Long getSurrdByFileCD() {
		return surrdByFileCD;
	}

	public void setSurrdByFileCD(Long surrdByFileCD) {
		this.surrdByFileCD = surrdByFileCD;
	}

	public String getUserArea1() {
		return userArea1;
	}

	public void setUserArea1(String userArea1) {
		this.userArea1 = userArea1;
	}

	public String getUserArea2() {
		return userArea2;
	}

	public void setUserArea2(String userArea2) {
		this.userArea2 = userArea2;
	}

	public String getTrxDescription() {
		return trxDescription;
	}

	public void setTrxDescription(String trxDescription) {
		this.trxDescription = trxDescription;
	}

	public String getPercentOverInd() {
		return percentOverInd;
	}

	public void setPercentOverInd(String percentOverInd) {
		this.percentOverInd = percentOverInd;
	}

	public String getSpecialClassCode() {
		return specialClassCode;
	}

	public void setSpecialClassCode(String specialClassCode) {
		this.specialClassCode = specialClassCode;
	}

	public String getPremiumClassCode() {
		return premiumClassCode;
	}

	public void setPremiumClassCode(String premiumClassCode) {
		this.premiumClassCode = premiumClassCode;
	}

	public String getSequenceCapInd() {
		return sequenceCapInd;
	}

	public void setSequenceCapInd(String sequenceCapInd) {
		this.sequenceCapInd = sequenceCapInd;
	}

	public String getPlan1stDepDate() {
		return plan1stDepDate;
	}

	public void setPlan1stDepDate(String plan1stDepDate) {
		this.plan1stDepDate = plan1stDepDate;
	}

	public Long getPremRateFactor() {
		return premRateFactor;
	}

	public void setPremRateFactor(Long premRateFactor) {
		this.premRateFactor = premRateFactor;
	}

	public String getContraPremiumInd() {
		return contraPremiumInd;
	}

	public void setContraPremiumInd(String contraPremiumInd) {
		this.contraPremiumInd = contraPremiumInd;
	}

	public String getCommRteVarCodeA() {
		return commRteVarCodeA;
	}

	public void setCommRteVarCodeA(String commRteVarCodeA) {
		this.commRteVarCodeA = commRteVarCodeA;
	}

	public String getCommRteVarCodeB() {
		return commRteVarCodeB;
	}

	public void setCommRteVarCodeB(String commRteVarCodeB) {
		this.commRteVarCodeB = commRteVarCodeB;
	}

	public String getCommRteVarCodeC() {
		return commRteVarCodeC;
	}

	public void setCommRteVarCodeC(String commRteVarCodeC) {
		this.commRteVarCodeC = commRteVarCodeC;
	}

	public String getSpecClassComCd() {
		return specClassComCd;
	}

	public void setSpecClassComCd(String specClassComCd) {
		this.specClassComCd = specClassComCd;
	}

	public String getSpecClassComInd() {
		return specClassComInd;
	}

	public void setSpecClassComInd(String specClassComInd) {
		this.specClassComInd = specClassComInd;
	}

	public Long getSpecClassPrem() {
		return specClassPrem;
	}

	public void setSpecClassPrem(Long specClassPrem) {
		this.specClassPrem = specClassPrem;
	}

	public String getRatFactCommCode() {
		return ratFactCommCode;
	}

	public void setRatFactCommCode(String ratFactCommCode) {
		this.ratFactCommCode = ratFactCommCode;
	}

	public String getRatFactCommInd() {
		return ratFactCommInd;
	}

	public void setRatFactCommInd(String ratFactCommInd) {
		this.ratFactCommInd = ratFactCommInd;
	}

	public Long getRatFactPremium() {
		return ratFactPremium;
	}

	public void setRatFactPremium(Long ratFactPremium) {
		this.ratFactPremium = ratFactPremium;
	}

	public Double getBasisAmount() {
		return basisAmount;
	}

	public void setBasisAmount(Double basisAmount) {
		this.basisAmount = basisAmount;
	}

	public Date getPriorPaidtoDate() {
		return priorPaidtoDate;
	}

	public void setPriorPaidtoDate(Date priorPaidtoDate) {
		this.priorPaidtoDate = priorPaidtoDate;
	}

	public Date getPaidtoDate() {
		return paidtoDate;
	}

	public void setPaidtoDate(Date paidtoDate) {
		this.paidtoDate = paidtoDate;
	}

	public String getConfirmationIdInd() {
		return confirmationIdInd;
	}

	public void setConfirmationIdInd(String confirmationIdInd) {
		this.confirmationIdInd = confirmationIdInd;
	}

	public String getConfirmationId() {
		return confirmationId;
	}

	public void setConfirmationId(String confirmationId) {
		this.confirmationId = confirmationId;
	}

	public String getNonStandardInd() {
		return nonStandardInd;
	}

	public void setNonStandardInd(String nonStandardInd) {
		this.nonStandardInd = nonStandardInd;
	}
	
	public String getRetAgentID() {
		return retAgentID;
	}

	public void setRetAgentID(String retAgentID) {
		this.retAgentID = retAgentID;
	}

	public String getRetAgentPro() {
		return retAgentPro;
	}

	public void setRetAgentPro(String retAgentPro) {
		this.retAgentPro = retAgentPro;
	}
	
	public String getSearchInd() {
		return searchInd;
	}

	public void setSearchInd(String searchInd) {
		this.searchInd = searchInd;
	}
	
	public List<NatrxModel> getNatrxList() {
		return natrxList;
	}

	public void setNatrxList(List<NatrxModel> natrxList) {
		this.natrxList = natrxList;
	}
	
	public Date getOrigProcessDate() {
		return origProcessDate;
	}

	public void setOrigProcessDate(Date origProcessDate) {
		this.origProcessDate = origProcessDate;
	}
	
	// toString

		public String toString() {
			StringBuffer buf = new StringBuffer();

			buf.append("\nseqNum: ");
			buf.append(seqNum);
			buf.append("\ncyclNo: ");
			buf.append(cyclNo);
			buf.append("\ncompanyCode: ");
			buf.append(companyCode);
			buf.append("\npolicyNumber: ");
			buf.append(policyNumber);
			buf.append("\ntrxCode: ");
			buf.append(trxCode);
			buf.append("\neffectiveDate: ");
			buf.append(effectiveDate);
			buf.append("\ngroupProcessesInd: ");
			buf.append(groupProcessInd);
			buf.append("\noriginatorCode: ");
			buf.append(originatorCode);
			buf.append("\nprocessDate: ");
			buf.append(processDate);
			buf.append("\nsystemSourceCode: ");
			buf.append(systemSorceCode);
			buf.append("\nreversalCode: ");
			buf.append(reversalCode);
			buf.append("\ntrxAmt: ");
			buf.append(trxAmount);
			buf.append("\nadminSeqNo: ");
			buf.append(adminSequenceNo);
			buf.append("\ncoverageSeqNo: ");
			buf.append(coverageSeqNo);
			buf.append("\nproductCode1: ");
			buf.append(productCode);
			buf.append("\nfundNo: ");
			buf.append(fundNumber);
			buf.append("\ninsuredLastName: ");
			buf.append(insuredLastName);
			buf.append("\nten35Ind: ");
			buf.append(ten35Indicator);
			buf.append("\ninitialPayInd: ");
			buf.append(initialPayInd);
			buf.append("\npercentOverride: ");
			buf.append(percentOverride);
			buf.append("\npolicyStatus: ");
			buf.append(policyStatus);
			buf.append("\nuserArea1: ");
			buf.append(userArea1);
			buf.append("\nuserArea2: ");
			buf.append(userArea2);
			buf.append("\ndurationOver: ");
			buf.append(durationOver);
			buf.append("\ndurationAdj: ");
			buf.append(durationAdj);
			buf.append("\nsurrenderedAmt: ");
			buf.append(surrenderedAmt);
			buf.append("\npremiumClassCode: ");
			buf.append(premiumClassCode);
			buf.append("\nspecialClassCode: ");
			buf.append(specialClassCode);
			buf.append("\ncoverageQualifier: ");
			buf.append(coverageQualifier);
			buf.append("\nnonStdInd: ");
			buf.append(nonStandardInd);
			buf.append("nmultiplePaymtInd: ");
			buf.append(multiplePaymtInd);
			buf.append("\nsurrdbyFileCd: ");
			buf.append(surrdByFileCD);
			buf.append("\ntrxDescription: ");
			buf.append(trxDescription);
			buf.append("\nseqcapInd: ");
			buf.append(sequenceCapInd);
			buf.append("\nplan1stDepDate: ");
			buf.append(plan1stDepDate);
			buf.append("\ncontraPremiumInd: ");
			buf.append(contraPremiumInd);
			buf.append("\nspecClassComCd: ");
			buf.append(specClassComCd);
			buf.append("\nspecClassPrem: ");
			buf.append(specClassPrem);
			buf.append("\nspecClassComInd: ");
			buf.append(specClassComInd);
			buf.append("\ncommRteVarCodeA: ");
			buf.append(commRteVarCodeA);
			buf.append("\ncommRteVarCodeB: ");
			buf.append(commRteVarCodeB);
			buf.append("\ncommRteVarCodeC: ");
			buf.append(commRteVarCodeC);
			buf.append("\nconfirmationIdind: ");
			buf.append(confirmationIdInd);
			buf.append("\nconfirmationIdName: ");
			buf.append(confirmationId);
			buf.append("\npriorPaidtoDate: ");
			buf.append(priorPaidtoDate);
			buf.append("\npaidtoDate: ");
			buf.append(paidtoDate);
			buf.append("\nbasisAmt: ");
			buf.append(basisAmount);
			buf.append("\nratFactPrem: ");
			buf.append(ratFactPremium);
			buf.append("\nratFactCommInd: ");
			buf.append(ratFactCommInd);
			buf.append("\nspecClassComInd: ");
			buf.append(specClassComInd);
			buf.append("\nretAgentId: ");
			buf.append(retAgentID);
			buf.append("\nretAgentPro: ");
			buf.append(retAgentPro);
			buf.append("\norigProcessDate: ");
			buf.append(origProcessDate);
			return buf.toString();
		}
		
}	