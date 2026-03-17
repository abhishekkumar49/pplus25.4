package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

@Alias("POLHIST_ADVANCE")
public class Polhist_AdvanceModelImpl extends BaseBusinessObject implements Polhist_AdvanceModel {

	private String companyCode;
	private String policyNumber;
	private Integer fileCode;
	private String  generatingTrxCode;
	private String billOptionCode;
	private Double premiumBasicsForAdvance;
	private Double totalPolicyAdvance;
	private Double totalPolicyRecoupments;
	private String coverageQualifier;
	private Double targetBasicForAdvance;
	private Double mipBasicsForAdvance;
	private Double advanceBasics;
	private String cvgType;
	private Date cvgEffDte;
	private Date cvgAppSignDate;
	private String cvgPlanCode;
	private String cvgPiece;
	private Date lastFinActivityDate;
	private Date processDate;
	
	public Polhist_AdvanceModelImpl(){
		
	}
	/**
	   Creates this object and initializes all fields
	   and sub-objects with default values.   In addition, initializes 
	   the user context.
	   @param userContext the user context.
	   @throws BusinessObjectException If there is an initialization problem.
	**/
	 public void init(UserContext userContext) 
	     throws BusinessObjectException
	 {
	     if (isInitialized())
	     	return;
	     	
	     setUserContext(userContext);
	
			// Initialize all fields to their default values from AVM.
		}
	 /**
	   Creates a new Polhist_AdvanceModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	 public Polhist_AdvanceModelImpl(Polhist_AdvanceModelImpl model){
		 
		 companyCode=model.getCompanyCode();
		 policyNumber=model.getPolicyNumber();
		 fileCode=model.getFileCode();
		 generatingTrxCode=model.getGeneratingTrxCode();
		 billOptionCode=model.getBillOptionCode();
		 premiumBasicsForAdvance=model.getPremiumBasicsForAdvance();
		 totalPolicyAdvance=model.getTotalPolicyAdvance();
		 totalPolicyRecoupments=model.getTotalPolicyRecoupments();
		 coverageQualifier=model.getCoverageQualifier();
		 targetBasicForAdvance=model.getTargetBasicForAdvance();
		 mipBasicsForAdvance=model.getMipBasicsForAdvance();
		 advanceBasics=model.getAdvanceBasics();
		 cvgType=model.getCvgType();
		 cvgEffDte=model.getCvgEffDte();
		 cvgAppSignDate=model.getCvgAppSignDate();
		 cvgPlanCode=model.getCvgPlanCode();
		 cvgPiece=model.getCvgPiece();
		 lastFinActivityDate=model.getLastFinActivityDate();
		 processDate=model.getProcessDate();
		 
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
	
	public String getGeneratingTrxCode() {
		return generatingTrxCode;
	}
	public void setGeneratingTrxCode(String generatingTrxCode) {
		this.generatingTrxCode = generatingTrxCode;
	}
	public String getBillOptionCode() {
		return billOptionCode;
	}
	public void setBillOptionCode(String billOptionCode) {
		this.billOptionCode = billOptionCode;
	}
	public Double getPremiumBasicsForAdvance() {
		return premiumBasicsForAdvance;
	}
	public void setPremiumBasicsForAdvance(Double premiumBasicsForAdvance) {
		this.premiumBasicsForAdvance = premiumBasicsForAdvance;
	}
	
	public Integer getFileCode() {
		return fileCode;
	}
	public void setFileCode(Integer fileCode) {
		this.fileCode = fileCode;
	}
	public Double getTotalPolicyAdvance() {
		return totalPolicyAdvance;
	}
	public void setTotalPolicyAdvance(Double totalPolicyAdvance) {
		this.totalPolicyAdvance = totalPolicyAdvance;
	}
	public Double getTotalPolicyRecoupments() {
		return totalPolicyRecoupments;
	}
	public void setTotalPolicyRecoupments(Double totalPolicyRecoupments) {
		this.totalPolicyRecoupments = totalPolicyRecoupments;
	}
	public String getCoverageQualifier() {
		return coverageQualifier;
	}
	public void setCoverageQualifier(String coverageQualifier) {
		this.coverageQualifier = coverageQualifier;
	}
	public Double getTargetBasicForAdvance() {
		return targetBasicForAdvance;
	}
	public void setTargetBasicForAdvance(Double targetBasicForAdvance) {
		this.targetBasicForAdvance = targetBasicForAdvance;
	}
	public Double getMipBasicsForAdvance() {
		return mipBasicsForAdvance;
	}
	public void setMipBasicsForAdvance(Double mipBasicsForAdvance) {
		this.mipBasicsForAdvance = mipBasicsForAdvance;
	}
	public Double getAdvanceBasics() {
		return advanceBasics;
	}
	public void setAdvanceBasics(Double advanceBasics) {
		this.advanceBasics = advanceBasics;
	}
	
	public String getCvgType() {
		return cvgType;
	}
	public void setCvgType(String cvgType) {
		this.cvgType = cvgType;
	}
	public Date getCvgEffDte() {
		return cvgEffDte;
	}
	public void setCvgEffDte(Date cvgEffDte) {
		this.cvgEffDte = cvgEffDte;
	}
	public Date getCvgAppSignDate() {
		return cvgAppSignDate;
	}
	public void setCvgAppSignDate(Date cvgAppSignDate) {
		this.cvgAppSignDate = cvgAppSignDate;
	}
	public String getCvgPlanCode() {
		return cvgPlanCode;
	}
	public void setCvgPlanCode(String cvgPlanCode) {
		this.cvgPlanCode = cvgPlanCode;
	}
	public String getCvgPiece() {
		return cvgPiece;
	}
	public void setCvgPiece(String cvgPiece) {
		this.cvgPiece = cvgPiece;
	}
	public Date getLastFinActivityDate() {
		return lastFinActivityDate;
	}
	public void setLastFinActivityDate(Date lastFinActivityDate) {
		this.lastFinActivityDate = lastFinActivityDate;
	}
	public Date getProcessDate() {
		return processDate;
	}
	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}
	
	/**
	   Dumps model class to a string.
	 **/
	public String toString(){
		StringBuffer buf = new StringBuffer();
			buf.append("\ncompanyCode: ");
			buf.append(companyCode);
			buf.append("\npolicyNumber: ");
		 	buf.append(policyNumber);
		 	buf.append("\nfileCode: ");
			buf.append(fileCode);
			buf.append("\ngeneratingTrxCode: ");
			buf.append(generatingTrxCode);
			buf.append("\nbillOptionCode: ");
			buf.append(billOptionCode);
			buf.append("\npremiumBasicsForAdvance: ");
			buf.append(premiumBasicsForAdvance);
			buf.append("\ntotalPolicyAdvance: ");
			buf.append(totalPolicyAdvance);
			buf.append("\ntotalPolicyRecoupments: ");
			buf.append(totalPolicyRecoupments);
			buf.append("\ncoverageQualifier: ");
			buf.append(coverageQualifier);
			buf.append("\ntargetBasicForAdvance: ");
			buf.append(targetBasicForAdvance);
			buf.append("\nmipBasicsForAdvance: ");
			buf.append(mipBasicsForAdvance);
			buf.append("\nadvanceBasics: ");
			buf.append(advanceBasics);
			buf.append("\ncvgType: ");
			buf.append(cvgType);
			buf.append("\ncvgEffDte: ");
			buf.append(cvgEffDte);
			buf.append("\ncvgAppSignDate: ");
			buf.append(cvgAppSignDate);
			buf.append("\ncvgPlanCode: ");
			buf.append(cvgPlanCode);
			buf.append("\ncvgPiece: ");
			buf.append(cvgPiece);
			buf.append("\nlastFinActivityDate: ");
			buf.append(lastFinActivityDate);
			buf.append("\nprocessDate: ");
			buf.append(processDate);
		
			return buf.toString();
		
	}
	
}
