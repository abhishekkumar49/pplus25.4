package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1243, T0199, ENH1267, PPLUS2181, ENH1275,ENH1280, ENH1285, PPLUSDEV-7339, ENH1319, ENH0789, ENH1331 */

/**
   Data transfer class that represents data in the AGTHIST table.
**/
@Alias("AGTHIST")
public class AgthistModelImpl 
	extends BaseBusinessObject
	implements AgthistModel
{

	private String companyCode;
	private String policyNumber;
	private Integer policyFileCode;
	private String agentId;
	private Integer agentFileCode;
	private String transId;
	private String reversalCode;
	private Date reversalDte;
	private Date effectiveDte;
	private Date processDte;
	private Integer paidAgentLevel;
	private String coverageSeqNo;
	private String producerGrpCode;
	private String payIndicator;
	private String undoRedoInd;
	private String writingAgentId;
	private String writingAgentPro;
	private String agentNumEarned;
	private String payDescriptCode;
	private String advancePlanCode;
	private String coveragePlanCode;
	private Double basisAmount;
	private String originalTrxCode;
	private Integer policyDuration;
	private Double retainAmtOffset;
	private String commCalcRule;
	private Double commPctSplit;
	private String commissionSource;
	private String commissionMethod;
	private Double pctPdNumMonPd;
	private String pctMonUseCode;
	private Double premiumAmount;
	private String paymentSource;
	private Double commissionRate;
	private String entryDefCode;
	private Double amountPaid;
	private Double realAmountPaid;
	private Double otherRealAmount;
	private String revertCode;
	private String paymentAccount;
	private String paidAgtRoleCd;
	private String paidAgentProfile;
	private String paySubordAgent;
	private Integer paySubordLevel;
	private String referralFeeInd;
	private String holdCode;
	private Date recoupmentDte;
	private Double surrenderedComm;
	private String acctgGenerInd;
	private Integer deductionOccur;
	private String miscDescription;
	private String accountNumber;
	private Date checkDate;
	private Integer checkNumber;
	private String debitCreditCode;
	private Double initialAdvAmt;
	private Double offsetRecoupTot;
	private Date schedRecoupDate;
	private Date advanceToDate;
	private String userArea1;
	private Date advEffectDate;
	private String expAllCalcRule;
	private String fundNumber;
	private String prodPctSplit;
	private String abcValuationMthd;
	private Integer paymentFileCode;
	private Date paymentEffecDate;
	private String tradePtnrIdNum;
	private String clrngHouseName;
	private String tradePtnrCtlNum;
	private String clrngHousCtlNum;
	private String distrCustActNum;
	private String distrTrxIdNum;
	private String applCtlNum;
	private Date planEffDate;
	private Date undrAcceptDate;
	private String planName;
	private String planStateCode;
	private String commOptionCode;
	private Double bandedTotPrem;
	private String admnClassCode;
	private String admnPostNumber;
	private String regionNumber;
	private String waccIndicator;
	private String contractType;
	private String billingIndicator;
	private String billingClientNum;
	private String ficaInd;
	private String translNumber;
	private String planId;
	private Date planFirstPremDt;
	private String ten35Ind;
	private String productType;
	private String positionTypeInd;
	private String detCompElement;
	private String detCompEleDesc;
	private Double vestingPercent;
	private String receiverId;
	private String assigneeTaxId;
	private String decreaseTaxInc;
	private String contraPremiumInd;
	private String commRteVarCdeA;
	private String commRteVarCdeB;
	private String commRteVarCdeC;
	private Timestamp insertTimestamp;
	private String bonusPlanId;
	private String cajxBundleId;
	private String skipCalcInd;
	private Double flexCompPctSplit;
	private String reasonCode;
	private String accountType;
	private String routingNumber;
	private String accountNum;
	private String withHoldingState1;
	private String withHoldingState2;
	private String withHoldingState3;
	private String withHoldingState4;
	private String withHoldingState5;
	private String advanceBasis;
	private String debitCreditAgentId;
	private String cbrcCode;
	private String teamID;
	private String payMethod;
	/**
	   Creates a new AgthistModelImpl object.
	**/
	public AgthistModelImpl()
	{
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
	   Creates a new AgthistModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AgthistModelImpl(AgthistModel model)
	{
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		policyFileCode = model.getPolicyFileCode();
		agentId = model.getAgentId();
		agentFileCode = model.getAgentFileCode();
		transId = model.getTransId();
		reversalCode = model.getReversalCode();
		reversalDte = model.getReversalDte();
		effectiveDte = model.getEffectiveDte();
		processDte = model.getProcessDte();
		paidAgentLevel = model.getPaidAgentLevel();
		coverageSeqNo = model.getCoverageSeqNo();
		producerGrpCode = model.getProducerGrpCode();
		payIndicator = model.getPayIndicator();
		undoRedoInd = model.getUndoRedoInd();
		writingAgentId = model.getWritingAgentId();
		writingAgentPro = model.getWritingAgentPro();
		agentNumEarned = model.getAgentNumEarned();
		payDescriptCode = model.getPayDescriptCode();
		advancePlanCode = model.getAdvancePlanCode();
		coveragePlanCode = model.getCoveragePlanCode();
		basisAmount = model.getBasisAmount();
		originalTrxCode = model.getOriginalTrxCode();
		policyDuration = model.getPolicyDuration();
		retainAmtOffset = model.getRetainAmtOffset();
		commCalcRule = model.getCommCalcRule();
		commPctSplit = model.getCommPctSplit();
		commissionSource = model.getCommissionSource();
		commissionMethod = model.getCommissionMethod();
		pctPdNumMonPd = model.getPctPdNumMonPd();
		pctMonUseCode = model.getPctMonUseCode();
		premiumAmount = model.getPremiumAmount();
		paymentSource = model.getPaymentSource();
		commissionRate = model.getCommissionRate();
		entryDefCode = model.getEntryDefCode();
		amountPaid = model.getAmountPaid();
		realAmountPaid = model.getRealAmountPaid();
		otherRealAmount = model.getOtherRealAmount();
		revertCode = model.getRevertCode();
		paymentAccount = model.getPaymentAccount();
		paidAgtRoleCd = model.getPaidAgtRoleCd();
		paidAgentProfile = model.getPaidAgentProfile();
		paySubordAgent = model.getPaySubordAgent();
		paySubordLevel = model.getPaySubordLevel();
		referralFeeInd = model.getReferralFeeInd();
		holdCode = model.getHoldCode();
		recoupmentDte = model.getRecoupmentDte();
		surrenderedComm = model.getSurrenderedComm();
		acctgGenerInd = model.getAcctgGenerInd();
		deductionOccur = model.getDeductionOccur();
		miscDescription = model.getMiscDescription();
		accountNumber = model.getAccountNumber();
		checkDate = model.getCheckDate();
		checkNumber = model.getCheckNumber();
		debitCreditCode = model.getDebitCreditCode();
		initialAdvAmt = model.getInitialAdvAmt();
		offsetRecoupTot = model.getOffsetRecoupTot();
		schedRecoupDate = model.getSchedRecoupDate();
		advanceToDate = model.getAdvanceToDate();
		userArea1 = model.getUserArea1();
		advEffectDate = model.getAdvEffectDate();
		expAllCalcRule = model.getExpAllCalcRule();
		fundNumber = model.getFundNumber();
		prodPctSplit = model.getProdPctSplit();
		abcValuationMthd = model.getAbcValuationMthd();
		paymentFileCode = model.getPaymentFileCode();
		paymentEffecDate = model.getPaymentEffecDate();
		tradePtnrIdNum = model.getTradePtnrIdNum();
		clrngHouseName = model.getClrngHouseName();
		tradePtnrCtlNum = model.getTradePtnrCtlNum();
		clrngHousCtlNum = model.getClrngHousCtlNum();
		distrCustActNum = model.getDistrCustActNum();
		distrTrxIdNum = model.getDistrTrxIdNum();
		applCtlNum = model.getApplCtlNum();
		planEffDate = model.getPlanEffDate();
		undrAcceptDate = model.getUndrAcceptDate();
		planName = model.getPlanName();
		planStateCode = model.getPlanStateCode();
		commOptionCode = model.getCommOptionCode();
		bandedTotPrem = model.getBandedTotPrem();
		admnClassCode = model.getAdmnClassCode();
		admnPostNumber = model.getAdmnPostNumber();
		regionNumber = model.getRegionNumber();
		waccIndicator = model.getWaccIndicator();
		contractType = model.getContractType();
		billingIndicator = model.getBillingIndicator();
		billingClientNum = model.getBillingClientNum();
		ficaInd = model.getFicaInd();
		translNumber = model.getTranslNumber();
		planId = model.getPlanId();
		planFirstPremDt = model.getPlanFirstPremDt();
		ten35Ind = model.getTen35Ind();
		productType = model.getProductType();
		positionTypeInd = model.getPositionTypeInd();
		detCompElement = model.getDetCompElement();
		detCompEleDesc = model.getDetCompEleDesc();
		vestingPercent = model.getVestingPercent();
		receiverId = model.getReceiverId();
		assigneeTaxId = model.getAssigneeTaxId();
		decreaseTaxInc = model.getDecreaseTaxInc();
		contraPremiumInd = model.getContraPremiumInd();
		commRteVarCdeA = model.getCommRteVarCdeA();
		commRteVarCdeB = model.getCommRteVarCdeB();
		commRteVarCdeC = model.getCommRteVarCdeC();
		insertTimestamp = model.getInsertTimestamp();
		bonusPlanId = model.getBonusPlanId();
		cajxBundleId = model.getCajxBundleId();
		skipCalcInd=model.getSkipCalcInd();
		reasonCode = model.getReasonCode();
		accountType=model.getAccountType();
		routingNumber= model.getRoutingNumber();
		accountNum=model.getAccountNum();
		withHoldingState1= model.getWithHoldingState1();
		withHoldingState2= model.getWithHoldingState1();
		withHoldingState3= model.getWithHoldingState1();
		withHoldingState4= model.getWithHoldingState1();
		withHoldingState5= model.getWithHoldingState1();
		advanceBasis=model.getAdvanceBasis();
		cbrcCode=model.getCbrcCode();
		teamID = model.getTeamID();
		payMethod = model.getPayMethod();
	}

	/**
	 *  Sets a new value to the withHoldingState1 property.
	 *	@param value New value for withHoldingState1 property.
	 *  @see #getWithHoldingState1
	 */
	public String getWithHoldingState1() {
		return withHoldingState1;
	}

	/**
	 *  Returns the current value of the withHoldingState1 property.
        #renderdoc($columnData)
	 *	@return The value of the withHoldingState1 property.
	 *  @see #setWithHoldingState1
	 */
	public void setWithHoldingState1(String withHoldingState1) {
		this.withHoldingState1 = withHoldingState1;
	}

	/**
	 *  Sets a new value to the withHoldingState2 property.
	 *	@param value New value for withHoldingState2 property.
	 *  @see #getWithHoldingState2
	 */
	public String getWithHoldingState2() {
		return withHoldingState2;
	}

	/**
	 *  Returns the current value of the withHoldingState2 property.
        #renderdoc($columnData)
	 *	@return The value of the withHoldingState2 property.
	 *  @see #setWithHoldingState2
	 */
	public void setWithHoldingState2(String withHoldingState2) {
		this.withHoldingState2 = withHoldingState2;
	}

	/**
	 *  Sets a new value to the withHoldingState3 property.
	 *	@param value New value for withHoldingState3 property.
	 *  @see #getWithHoldingState3
	 */
	public String getWithHoldingState3() {
		return withHoldingState3;
	}

	/**
	 *  Returns the current value of the withHoldingState3 property.
        #renderdoc($columnData)
	 *	@return The value of the withHoldingState3 property.
	 *  @see #setWithHoldingState3
	 */
	public void setWithHoldingState3(String withHoldingState3) {
		this.withHoldingState3 = withHoldingState3;
	}

	/**
	 *  Sets a new value to the withHoldingState4 property.
	 *	@param value New value for withHoldingState4 property.
	 *  @see #getWithHoldingState4
	 */
	public String getWithHoldingState4() {
		return withHoldingState4;
	}

	/**
	 *  Returns the current value of the withHoldingState4 property.
        #renderdoc($columnData)
	 *	@return The value of the withHoldingState4 property.
	 *  @see #setWithHoldingState4
	 */
	public void setWithHoldingState4(String withHoldingState4) {
		this.withHoldingState4 = withHoldingState4;
	}

	/**
	 *  Sets a new value to the withHoldingState5 property.
	 *	@param value New value for withHoldingState5 property.
	 *  @see #getWithHoldingState5
	 */
	public String getWithHoldingState5() {
		return withHoldingState5;
	}

	/**
	 *  Returns the current value of the withHoldingState5 property.
        #renderdoc($columnData)
	 *	@return The value of the withHoldingState5 property.
	 *  @see #setWithHoldingState5
	 */
	public void setWithHoldingState5(String withHoldingState5) {
		this.withHoldingState5 = withHoldingState5;
	}

	/**
	 *  Sets a new value to the companyCode property.
	 *	@param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		this.companyCode = value;
	}

	/**
	 *  Returns the current value of the companyCode property.
#renderdoc($columnData)
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
	}	
	
	/**
	 *  Sets a new value to the policyNumber property.
	 *	@param value New value for policyNumber property.
	 *  @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value)
	{
		this.policyNumber = value;
	}

	/**
	 *  Returns the current value of the policyNumber property.
#renderdoc($columnData)
	 *	@return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
	public String getPolicyNumber()
	{
		return this.policyNumber;
	}	
	
	/**
	 *  Sets a new value to the policyFileCode property.
	 *	@param value New value for policyFileCode property.
	 *  @see #getPolicyFileCode
	 */
	public void setPolicyFileCode(Integer value)
	{
		this.policyFileCode = value;
	}

	/**
	 *  Returns the current value of the policyFileCode property.
#renderdoc($columnData)
	 *	@return The value of the policyFileCode property.
	 *  @see #setPolicyFileCode
	 */
	public Integer getPolicyFileCode()
	{
		return this.policyFileCode;
	}	
	
	/**
	 *  Sets a new value to the agentId property.
	 *	@param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value)
	{
		this.agentId = value;
	}

	/**
	 *  Returns the current value of the agentId property.
#renderdoc($columnData)
	 *	@return The value of the agentId property.
	 *  @see #setAgentId
	 */
	public String getAgentId()
	{
		return this.agentId;
	}	
	
	/**
	 *  Sets a new value to the agentFileCode property.
	 *	@param value New value for agentFileCode property.
	 *  @see #getAgentFileCode
	 */
	public void setAgentFileCode(Integer value)
	{
		this.agentFileCode = value;
	}

	/**
	 *  Returns the current value of the agentFileCode property.
#renderdoc($columnData)
	 *	@return The value of the agentFileCode property.
	 *  @see #setAgentFileCode
	 */
	public Integer getAgentFileCode()
	{
		return this.agentFileCode;
	}	
	
	/**
	 *  Sets a new value to the transId property.
	 *	@param value New value for transId property.
	 *  @see #getTransId
	 */
	public void setTransId(String value)
	{
		this.transId = value;
	}

	/**
	 *  Returns the current value of the transId property.
#renderdoc($columnData)
	 *	@return The value of the transId property.
	 *  @see #setTransId
	 */
	public String getTransId()
	{
		return this.transId;
	}	
	
	/**
	 *  Sets a new value to the reversalCode property.
	 *	@param value New value for reversalCode property.
	 *  @see #getReversalCode
	 */
	public void setReversalCode(String value)
	{
		this.reversalCode = value;
	}

	/**
	 *  Returns the current value of the reversalCode property.
#renderdoc($columnData)
	 *	@return The value of the reversalCode property.
	 *  @see #setReversalCode
	 */
	public String getReversalCode()
	{
		return this.reversalCode;
	}	
	
	/**
	 *  Sets a new value to the reversalDte property.
	 *	@param value New value for reversalDte property.
	 *  @see #getReversalDte
	 */
	public void setReversalDte(Date value)
	{
		this.reversalDte = value;
	}

	/**
	 *  Returns the current value of the reversalDte property.
#renderdoc($columnData)
	 *	@return The value of the reversalDte property.
	 *  @see #setReversalDte
	 */
	public Date getReversalDte()
	{
		return this.reversalDte;
	}	
	
	/**
	 *  Sets a new value to the effectiveDte property.
	 *	@param value New value for effectiveDte property.
	 *  @see #getEffectiveDte
	 */
	public void setEffectiveDte(Date value)
	{
		this.effectiveDte = value;
	}

	/**
	 *  Returns the current value of the effectiveDte property.
#renderdoc($columnData)
	 *	@return The value of the effectiveDte property.
	 *  @see #setEffectiveDte
	 */
	public Date getEffectiveDte()
	{
		return this.effectiveDte;
	}	
	
	/**
	 *  Sets a new value to the processDte property.
	 *	@param value New value for processDte property.
	 *  @see #getProcessDte
	 */
	public void setProcessDte(Date value)
	{
		this.processDte = value;
	}

	/**
	 *  Returns the current value of the processDte property.
#renderdoc($columnData)
	 *	@return The value of the processDte property.
	 *  @see #setProcessDte
	 */
	public Date getProcessDte()
	{
		return this.processDte;
	}	
	
	/**
	 *  Sets a new value to the paidAgentLevel property.
	 *	@param value New value for paidAgentLevel property.
	 *  @see #getPaidAgentLevel
	 */
	public void setPaidAgentLevel(Integer value)
	{
		this.paidAgentLevel = value;
	}

	/**
	 *  Returns the current value of the paidAgentLevel property.
#renderdoc($columnData)
	 *	@return The value of the paidAgentLevel property.
	 *  @see #setPaidAgentLevel
	 */
	public Integer getPaidAgentLevel()
	{
		return this.paidAgentLevel;
	}	
	
	/**
	 *  Sets a new value to the coverageSeqNo property.
	 *	@param value New value for coverageSeqNo property.
	 *  @see #getCoverageSeqNo
	 */
	public void setCoverageSeqNo(String value)
	{
		this.coverageSeqNo = value;
	}

	/**
	 *  Returns the current value of the coverageSeqNo property.
#renderdoc($columnData)
	 *	@return The value of the coverageSeqNo property.
	 *  @see #setCoverageSeqNo
	 */
	public String getCoverageSeqNo()
	{
		return this.coverageSeqNo;
	}	
	
	/**
	 *  Sets a new value to the producerGrpCode property.
	 *	@param value New value for producerGrpCode property.
	 *  @see #getProducerGrpCode
	 */
	public void setProducerGrpCode(String value)
	{
		this.producerGrpCode = value;
	}

	/**
	 *  Returns the current value of the producerGrpCode property.
#renderdoc($columnData)
	 *	@return The value of the producerGrpCode property.
	 *  @see #setProducerGrpCode
	 */
	public String getProducerGrpCode()
	{
		return this.producerGrpCode;
	}	
	
	/**
	 *  Sets a new value to the payIndicator property.
	 *	@param value New value for payIndicator property.
	 *  @see #getPayIndicator
	 */
	public void setPayIndicator(String value)
	{
		this.payIndicator = value;
	}

	/**
	 *  Returns the current value of the payIndicator property.
#renderdoc($columnData)
	 *	@return The value of the payIndicator property.
	 *  @see #setPayIndicator
	 */
	public String getPayIndicator()
	{
		return this.payIndicator;
	}	
	
	/**
	 *  Sets a new value to the undoRedoInd property.
	 *	@param value New value for undoRedoInd property.
	 *  @see #getUndoRedoInd
	 */
	public void setUndoRedoInd(String value)
	{
		this.undoRedoInd = value;
	}

	/**
	 *  Returns the current value of the undoRedoInd property.
#renderdoc($columnData)
	 *	@return The value of the undoRedoInd property.
	 *  @see #setUndoRedoInd
	 */
	public String getUndoRedoInd()
	{
		return this.undoRedoInd;
	}	
	
	/**
	 *  Sets a new value to the writingAgentId property.
	 *	@param value New value for writingAgentId property.
	 *  @see #getWritingAgentId
	 */
	public void setWritingAgentId(String value)
	{
		this.writingAgentId = value;
	}

	/**
	 *  Returns the current value of the writingAgentId property.
#renderdoc($columnData)
	 *	@return The value of the writingAgentId property.
	 *  @see #setWritingAgentId
	 */
	public String getWritingAgentId()
	{
		return this.writingAgentId;
	}	
	
	/**
	 *  Sets a new value to the writingAgentPro property.
	 *	@param value New value for writingAgentPro property.
	 *  @see #getWritingAgentPro
	 */
	public void setWritingAgentPro(String value)
	{
		this.writingAgentPro = value;
	}

	/**
	 *  Returns the current value of the writingAgentPro property.
#renderdoc($columnData)
	 *	@return The value of the writingAgentPro property.
	 *  @see #setWritingAgentPro
	 */
	public String getWritingAgentPro()
	{
		return this.writingAgentPro;
	}	
	
	/**
	 *  Sets a new value to the agentNumEarned property.
	 *	@param value New value for agentNumEarned property.
	 *  @see #getAgentNumEarned
	 */
	public void setAgentNumEarned(String value)
	{
		this.agentNumEarned = value;
	}

	/**
	 *  Returns the current value of the agentNumEarned property.
#renderdoc($columnData)
	 *	@return The value of the agentNumEarned property.
	 *  @see #setAgentNumEarned
	 */
	public String getAgentNumEarned()
	{
		return this.agentNumEarned;
	}	
	
	/**
	 *  Sets a new value to the payDescriptCode property.
	 *	@param value New value for payDescriptCode property.
	 *  @see #getPayDescriptCode
	 */
	public void setPayDescriptCode(String value)
	{
		this.payDescriptCode = value;
	}

	/**
	 *  Returns the current value of the payDescriptCode property.
#renderdoc($columnData)
	 *	@return The value of the payDescriptCode property.
	 *  @see #setPayDescriptCode
	 */
	public String getPayDescriptCode()
	{
		return this.payDescriptCode;
	}	
	
	/**
	 *  Sets a new value to the advancePlanCode property.
	 *	@param value New value for advancePlanCode property.
	 *  @see #getAdvancePlanCode
	 */
	public void setAdvancePlanCode(String value)
	{
		this.advancePlanCode = value;
	}

	/**
	 *  Returns the current value of the advancePlanCode property.
#renderdoc($columnData)
	 *	@return The value of the advancePlanCode property.
	 *  @see #setAdvancePlanCode
	 */
	public String getAdvancePlanCode()
	{
		return this.advancePlanCode;
	}	
	
	/**
	 *  Sets a new value to the coveragePlanCode property.
	 *	@param value New value for coveragePlanCode property.
	 *  @see #getCoveragePlanCode
	 */
	public void setCoveragePlanCode(String value)
	{
		this.coveragePlanCode = value;
	}

	/**
	 *  Returns the current value of the coveragePlanCode property.
#renderdoc($columnData)
	 *	@return The value of the coveragePlanCode property.
	 *  @see #setCoveragePlanCode
	 */
	public String getCoveragePlanCode()
	{
		return this.coveragePlanCode;
	}	
	
	/**
	 *  Sets a new value to the basisAmount property.
	 *	@param value New value for basisAmount property.
	 *  @see #getBasisAmount
	 */
	public void setBasisAmount(Double value)
	{
		this.basisAmount = value;
	}

	/**
	 *  Returns the current value of the basisAmount property.
#renderdoc($columnData)
	 *	@return The value of the basisAmount property.
	 *  @see #setBasisAmount
	 */
	public Double getBasisAmount()
	{
		return this.basisAmount;
	}	
	
	/**
	 *  Sets a new value to the originalTrxCode property.
	 *	@param value New value for originalTrxCode property.
	 *  @see #getOriginalTrxCode
	 */
	public void setOriginalTrxCode(String value)
	{
		this.originalTrxCode = value;
	}

	/**
	 *  Returns the current value of the originalTrxCode property.
#renderdoc($columnData)
	 *	@return The value of the originalTrxCode property.
	 *  @see #setOriginalTrxCode
	 */
	public String getOriginalTrxCode()
	{
		return this.originalTrxCode;
	}	
	
	/**
	 *  Sets a new value to the policyDuration property.
	 *	@param value New value for policyDuration property.
	 *  @see #getPolicyDuration
	 */
	public void setPolicyDuration(Integer value)
	{
		this.policyDuration = value;
	}

	/**
	 *  Returns the current value of the policyDuration property.
#renderdoc($columnData)
	 *	@return The value of the policyDuration property.
	 *  @see #setPolicyDuration
	 */
	public Integer getPolicyDuration()
	{
		return this.policyDuration;
	}	
	
	/**
	 *  Sets a new value to the retainAmtOffset property.
	 *	@param value New value for retainAmtOffset property.
	 *  @see #getRetainAmtOffset
	 */
	public void setRetainAmtOffset(Double value)
	{
		this.retainAmtOffset = value;
	}

	/**
	 *  Returns the current value of the retainAmtOffset property.
#renderdoc($columnData)
	 *	@return The value of the retainAmtOffset property.
	 *  @see #setRetainAmtOffset
	 */
	public Double getRetainAmtOffset()
	{
		return this.retainAmtOffset;
	}	
	
	/**
	 *  Sets a new value to the commCalcRule property.
	 *	@param value New value for commCalcRule property.
	 *  @see #getCommCalcRule
	 */
	public void setCommCalcRule(String value)
	{
		this.commCalcRule = value;
	}

	/**
	 *  Returns the current value of the commCalcRule property.
#renderdoc($columnData)
	 *	@return The value of the commCalcRule property.
	 *  @see #setCommCalcRule
	 */
	public String getCommCalcRule()
	{
		return this.commCalcRule;
	}	
	
	/**
	 *  Sets a new value to the commPctSplit property.
	 *	@param value New value for commPctSplit property.
	 *  @see #getCommPctSplit
	 */
	public void setCommPctSplit(Double value)
	{
		this.commPctSplit = value;
	}

	/**
	 *  Returns the current value of the commPctSplit property.
#renderdoc($columnData)
	 *	@return The value of the commPctSplit property.
	 *  @see #setCommPctSplit
	 */
	public Double getCommPctSplit()
	{
		return this.commPctSplit;
	}	
	
	/**
	 *  Sets a new value to the commissionSource property.
	 *	@param value New value for commissionSource property.
	 *  @see #getCommissionSource
	 */
	public void setCommissionSource(String value)
	{
		this.commissionSource = value;
	}

	/**
	 *  Returns the current value of the commissionSource property.
#renderdoc($columnData)
	 *	@return The value of the commissionSource property.
	 *  @see #setCommissionSource
	 */
	public String getCommissionSource()
	{
		return this.commissionSource;
	}	
	
	/**
	 *  Sets a new value to the commissionMethod property.
	 *	@param value New value for commissionMethod property.
	 *  @see #getCommissionMethod
	 */
	public void setCommissionMethod(String value)
	{
		this.commissionMethod = value;
	}

	/**
	 *  Returns the current value of the commissionMethod property.
#renderdoc($columnData)
	 *	@return The value of the commissionMethod property.
	 *  @see #setCommissionMethod
	 */
	public String getCommissionMethod()
	{
		return this.commissionMethod;
	}	
	
	/**
	 *  Sets a new value to the pctPdNumMonPd property.
	 *	@param value New value for pctPdNumMonPd property.
	 *  @see #getPctPdNumMonPd
	 */
	public void setPctPdNumMonPd(Double value)
	{
		this.pctPdNumMonPd = value;
	}

	/**
	 *  Returns the current value of the pctPdNumMonPd property.
#renderdoc($columnData)
	 *	@return The value of the pctPdNumMonPd property.
	 *  @see #setPctPdNumMonPd
	 */
	public Double getPctPdNumMonPd()
	{
		return this.pctPdNumMonPd;
	}	
	
	/**
	 *  Sets a new value to the pctMonUseCode property.
	 *	@param value New value for pctMonUseCode property.
	 *  @see #getPctMonUseCode
	 */
	public void setPctMonUseCode(String value)
	{
		this.pctMonUseCode = value;
	}

	/**
	 *  Returns the current value of the pctMonUseCode property.
#renderdoc($columnData)
	 *	@return The value of the pctMonUseCode property.
	 *  @see #setPctMonUseCode
	 */
	public String getPctMonUseCode()
	{
		return this.pctMonUseCode;
	}	
	
	/**
	 *  Sets a new value to the premiumAmount property.
	 *	@param value New value for premiumAmount property.
	 *  @see #getPremiumAmount
	 */
	public void setPremiumAmount(Double value)
	{
		this.premiumAmount = value;
	}

	/**
	 *  Returns the current value of the premiumAmount property.
#renderdoc($columnData)
	 *	@return The value of the premiumAmount property.
	 *  @see #setPremiumAmount
	 */
	public Double getPremiumAmount()
	{
		return this.premiumAmount;
	}	
	
	/**
	 *  Sets a new value to the paymentSource property.
	 *	@param value New value for paymentSource property.
	 *  @see #getPaymentSource
	 */
	public void setPaymentSource(String value)
	{
		this.paymentSource = value;
	}

	/**
	 *  Returns the current value of the paymentSource property.
#renderdoc($columnData)
	 *	@return The value of the paymentSource property.
	 *  @see #setPaymentSource
	 */
	public String getPaymentSource()
	{
		return this.paymentSource;
	}	
	
	/**
	 *  Sets a new value to the commissionRate property.
	 *	@param value New value for commissionRate property.
	 *  @see #getCommissionRate
	 */
	public void setCommissionRate(Double value)
	{
		this.commissionRate = value;
	}

	/**
	 *  Returns the current value of the commissionRate property.
#renderdoc($columnData)
	 *	@return The value of the commissionRate property.
	 *  @see #setCommissionRate
	 */
	public Double getCommissionRate()
	{
		return this.commissionRate;
	}	
	
	/**
	 *  Sets a new value to the entryDefCode property.
	 *	@param value New value for entryDefCode property.
	 *  @see #getEntryDefCode
	 */
	public void setEntryDefCode(String value)
	{
		this.entryDefCode = value;
	}

	/**
	 *  Returns the current value of the entryDefCode property.
#renderdoc($columnData)
	 *	@return The value of the entryDefCode property.
	 *  @see #setEntryDefCode
	 */
	public String getEntryDefCode()
	{
		return this.entryDefCode;
	}	
	
	/**
	 *  Sets a new value to the amountPaid property.
	 *	@param value New value for amountPaid property.
	 *  @see #getAmountPaid
	 */
	public void setAmountPaid(Double value)
	{
		this.amountPaid = value;
	}

	/**
	 *  Returns the current value of the amountPaid property.
		#renderdoc($columnData)
	 *	@return The value of the amountPaid property.
	 *  @see #setAmountPaid
	 */
	public Double getAmountPaid()
	{
		return this.amountPaid;
	}	
	/**
	 *  Sets a new value to the realAmountPaid property.
	 *	@param value New value for realAmountPaid property.
	 *  @see #getAmountPaid
	 */
	public void setRealAmountPaid(Double value)
	{
		this.realAmountPaid = value;
	}

	/**
	 *  Returns the current value of the realAmountPaid property.
		#renderdoc($columnData)
	 *	@return The value of the realAmountPaid property.
	 *  @see #setAmountPaid
	 */
	public Double getRealAmountPaid()
	{
		return this.realAmountPaid;
	}	
	
	/**
	 *  Sets a new value to the otherRealAmount property.
	 *	@param value New value for otherRealAmount property.
	 *  @see #otherRealAmount
	 */
	public void setOtherRealAmount(Double value)
	{
		this.otherRealAmount = value;
	}

	/**
	 *  Returns the current value of the otherRealAmount property.
#renderdoc($columnData)
	 *	@return The value of the otherRealAmount property.
	 *  @see #otherRealAmount
	 */
	public Double getOtherRealAmount()
	{
		return this.otherRealAmount;
	}	
	
	/**
	 *  Sets a new value to the revertCode property.
	 *	@param value New value for revertCode property.
	 *  @see #getRevertCode
	 */
	public void setRevertCode(String value)
	{
		this.revertCode = value;
	}

	/**
	 *  Returns the current value of the revertCode property.
#renderdoc($columnData)
	 *	@return The value of the revertCode property.
	 *  @see #setRevertCode
	 */
	public String getRevertCode()
	{
		return this.revertCode;
	}	
	
	/**
	 *  Sets a new value to the paymentAccount property.
	 *	@param value New value for paymentAccount property.
	 *  @see #getPaymentAccount
	 */
	public void setPaymentAccount(String value)
	{
		this.paymentAccount = value;
	}

	/**
	 *  Returns the current value of the paymentAccount property.
#renderdoc($columnData)
	 *	@return The value of the paymentAccount property.
	 *  @see #setPaymentAccount
	 */
	public String getPaymentAccount()
	{
		return this.paymentAccount;
	}	
	
	/**
	 *  Sets a new value to the paidAgtRoleCd property.
	 *	@param value New value for paidAgtRoleCd property.
	 *  @see #getPaidAgtRoleCd
	 */
	public void setPaidAgtRoleCd(String value)
	{
		this.paidAgtRoleCd = value;
	}

	/**
	 *  Returns the current value of the paidAgtRoleCd property.
#renderdoc($columnData)
	 *	@return The value of the paidAgtRoleCd property.
	 *  @see #setPaidAgtRoleCd
	 */
	public String getPaidAgtRoleCd()
	{
		return this.paidAgtRoleCd;
	}	
	
	/**
	 *  Sets a new value to the paidAgentProfile property.
	 *	@param value New value for paidAgentProfile property.
	 *  @see #getPaidAgentProfile
	 */
	public void setPaidAgentProfile(String value)
	{
		this.paidAgentProfile = value;
	}

	/**
	 *  Returns the current value of the paidAgentProfile property.
#renderdoc($columnData)
	 *	@return The value of the paidAgentProfile property.
	 *  @see #setPaidAgentProfile
	 */
	public String getPaidAgentProfile()
	{
		return this.paidAgentProfile;
	}	
	
	/**
	 *  Sets a new value to the paySubordAgent property.
	 *	@param value New value for paySubordAgent property.
	 *  @see #getPaySubordAgent
	 */
	public void setPaySubordAgent(String value)
	{
		this.paySubordAgent = value;
	}

	/**
	 *  Returns the current value of the paySubordAgent property.
#renderdoc($columnData)
	 *	@return The value of the paySubordAgent property.
	 *  @see #setPaySubordAgent
	 */
	public String getPaySubordAgent()
	{
		return this.paySubordAgent;
	}	
	
	/**
	 *  Sets a new value to the paySubordLevel property.
	 *	@param value New value for paySubordLevel property.
	 *  @see #getPaySubordLevel
	 */
	public void setPaySubordLevel(Integer value)
	{
		this.paySubordLevel = value;
	}

	/**
	 *  Returns the current value of the paySubordLevel property.
#renderdoc($columnData)
	 *	@return The value of the paySubordLevel property.
	 *  @see #setPaySubordLevel
	 */
	public Integer getPaySubordLevel()
	{
		return this.paySubordLevel;
	}	
	
	/**
	 *  Sets a new value to the referralFeeInd property.
	 *	@param value New value for referralFeeInd property.
	 *  @see #getReferralFeeInd
	 */
	public void setReferralFeeInd(String value)
	{
		this.referralFeeInd = value;
	}

	/**
	 *  Returns the current value of the referralFeeInd property.
#renderdoc($columnData)
	 *	@return The value of the referralFeeInd property.
	 *  @see #setReferralFeeInd
	 */
	public String getReferralFeeInd()
	{
		return this.referralFeeInd;
	}	
	
	/**
	 *  Sets a new value to the holdCode property.
	 *	@param value New value for holdCode property.
	 *  @see #getHoldCode
	 */
	public void setHoldCode(String value)
	{
		this.holdCode = value;
	}

	/**
	 *  Returns the current value of the holdCode property.
#renderdoc($columnData)
	 *	@return The value of the holdCode property.
	 *  @see #setHoldCode
	 */
	public String getHoldCode()
	{
		return this.holdCode;
	}	
	
	/**
	 *  Sets a new value to the recoupmentDte property.
	 *	@param value New value for recoupmentDte property.
	 *  @see #getRecoupmentDte
	 */
	public void setRecoupmentDte(Date value)
	{
		this.recoupmentDte = value;
	}

	/**
	 *  Returns the current value of the recoupmentDte property.
#renderdoc($columnData)
	 *	@return The value of the recoupmentDte property.
	 *  @see #setRecoupmentDte
	 */
	public Date getRecoupmentDte()
	{
		return this.recoupmentDte;
	}	
	
	/**
	 *  Sets a new value to the surrenderedComm property.
	 *	@param value New value for surrenderedComm property.
	 *  @see #getSurrenderedComm
	 */
	public void setSurrenderedComm(Double value)
	{
		this.surrenderedComm = value;
	}

	/**
	 *  Returns the current value of the surrenderedComm property.
#renderdoc($columnData)
	 *	@return The value of the surrenderedComm property.
	 *  @see #setSurrenderedComm
	 */
	public Double getSurrenderedComm()
	{
		return this.surrenderedComm;
	}	
	
	/**
	 *  Sets a new value to the acctgGenerInd property.
	 *	@param value New value for acctgGenerInd property.
	 *  @see #getAcctgGenerInd
	 */
	public void setAcctgGenerInd(String value)
	{
		this.acctgGenerInd = value;
	}

	/**
	 *  Returns the current value of the acctgGenerInd property.
#renderdoc($columnData)
	 *	@return The value of the acctgGenerInd property.
	 *  @see #setAcctgGenerInd
	 */
	public String getAcctgGenerInd()
	{
		return this.acctgGenerInd;
	}	
	
	/**
	 *  Sets a new value to the deductionOccur property.
	 *	@param value New value for deductionOccur property.
	 *  @see #getDeductionOccur
	 */
	public void setDeductionOccur(Integer value)
	{
		this.deductionOccur = value;
	}

	/**
	 *  Returns the current value of the deductionOccur property.
#renderdoc($columnData)
	 *	@return The value of the deductionOccur property.
	 *  @see #setDeductionOccur
	 */
	public Integer getDeductionOccur()
	{
		return this.deductionOccur;
	}	
	
	/**
	 *  Sets a new value to the miscDescription property.
	 *	@param value New value for miscDescription property.
	 *  @see #getMiscDescription
	 */
	public void setMiscDescription(String value)
	{
		this.miscDescription = value;
	}

	/**
	 *  Returns the current value of the miscDescription property.
#renderdoc($columnData)
	 *	@return The value of the miscDescription property.
	 *  @see #setMiscDescription
	 */
	public String getMiscDescription()
	{
		return this.miscDescription;
	}	
	
	/**
	 *  Sets a new value to the accountNumber property.
	 *	@param value New value for accountNumber property.
	 *  @see #getAccountNumber
	 */
	public void setAccountNumber(String value)
	{
		this.accountNumber = value;
	}

	/**
	 *  Returns the current value of the accountNumber property.
#renderdoc($columnData)
	 *	@return The value of the accountNumber property.
	 *  @see #setAccountNumber
	 */
	public String getAccountNumber()
	{
		return this.accountNumber;
	}	
	
	/**
	 *  Sets a new value to the checkDate property.
	 *	@param value New value for checkDate property.
	 *  @see #getCheckDate
	 */
	public void setCheckDate(Date value)
	{
		this.checkDate = value;
	}

	/**
	 *  Returns the current value of the checkDate property.
#renderdoc($columnData)
	 *	@return The value of the checkDate property.
	 *  @see #setCheckDate
	 */
	public Date getCheckDate()
	{
		return this.checkDate;
	}	
	
	/**
	 *  Sets a new value to the checkNumber property.
	 *	@param value New value for checkNumber property.
	 *  @see #getCheckNumber
	 */
	public void setCheckNumber(Integer value)
	{
		this.checkNumber = value;
	}

	/**
	 *  Returns the current value of the checkNumber property.
#renderdoc($columnData)
	 *	@return The value of the checkNumber property.
	 *  @see #setCheckNumber
	 */
	public Integer getCheckNumber()
	{
		return this.checkNumber;
	}	
	
	/**
	 *  Sets a new value to the debitCreditCode property.
	 *	@param value New value for debitCreditCode property.
	 *  @see #getDebitCreditCode
	 */
	public void setDebitCreditCode(String value)
	{
		this.debitCreditCode = value;
	}

	/**
	 *  Returns the current value of the debitCreditCode property.
#renderdoc($columnData)
	 *	@return The value of the debitCreditCode property.
	 *  @see #setDebitCreditCode
	 */
	public String getDebitCreditCode()
	{
		return this.debitCreditCode;
	}	
	
	/**
	 *  Sets a new value to the initialAdvAmt property.
	 *	@param value New value for initialAdvAmt property.
	 *  @see #getInitialAdvAmt
	 */
	public void setInitialAdvAmt(Double value)
	{
		this.initialAdvAmt = value;
	}

	/**
	 *  Returns the current value of the initialAdvAmt property.
#renderdoc($columnData)
	 *	@return The value of the initialAdvAmt property.
	 *  @see #setInitialAdvAmt
	 */
	public Double getInitialAdvAmt()
	{
		return this.initialAdvAmt;
	}	
	
	/**
	 *  Sets a new value to the offsetRecoupTot property.
	 *	@param value New value for offsetRecoupTot property.
	 *  @see #getOffsetRecoupTot
	 */
	public void setOffsetRecoupTot(Double value)
	{
		this.offsetRecoupTot = value;
	}

	/**
	 *  Returns the current value of the offsetRecoupTot property.
#renderdoc($columnData)
	 *	@return The value of the offsetRecoupTot property.
	 *  @see #setOffsetRecoupTot
	 */
	public Double getOffsetRecoupTot()
	{
		return this.offsetRecoupTot;
	}	
	
	/**
	 *  Sets a new value to the schedRecoupDate property.
	 *	@param value New value for schedRecoupDate property.
	 *  @see #getSchedRecoupDate
	 */
	public void setSchedRecoupDate(Date value)
	{
		this.schedRecoupDate = value;
	}

	/**
	 *  Returns the current value of the schedRecoupDate property.
#renderdoc($columnData)
	 *	@return The value of the schedRecoupDate property.
	 *  @see #setSchedRecoupDate
	 */
	public Date getSchedRecoupDate()
	{
		return this.schedRecoupDate;
	}	
	
	/**
	 *  Sets a new value to the advanceToDate property.
	 *	@param value New value for advanceToDate property.
	 *  @see #getAdvanceToDate
	 */
	public void setAdvanceToDate(Date value)
	{
		this.advanceToDate = value;
	}

	/**
	 *  Returns the current value of the advanceToDate property.
#renderdoc($columnData)
	 *	@return The value of the advanceToDate property.
	 *  @see #setAdvanceToDate
	 */
	public Date getAdvanceToDate()
	{
		return this.advanceToDate;
	}	
	
	/**
	 *  Sets a new value to the userArea1 property.
	 *	@param value New value for userArea1 property.
	 *  @see #getUserArea1
	 */
	public void setUserArea1(String value)
	{
		this.userArea1 = value;
	}

	/**
	 *  Returns the current value of the userArea1 property.
#renderdoc($columnData)
	 *	@return The value of the userArea1 property.
	 *  @see #setUserArea1
	 */
	public String getUserArea1()
	{
		return this.userArea1;
	}	
	
	/**
	 *  Sets a new value to the advEffectDate property.
	 *	@param value New value for advEffectDate property.
	 *  @see #getAdvEffectDate
	 */
	public void setAdvEffectDate(Date value)
	{
		this.advEffectDate = value;
	}

	/**
	 *  Returns the current value of the advEffectDate property.
#renderdoc($columnData)
	 *	@return The value of the advEffectDate property.
	 *  @see #setAdvEffectDate
	 */
	public Date getAdvEffectDate()
	{
		return this.advEffectDate;
	}	
	
	/**
	 *  Sets a new value to the expAllCalcRule property.
	 *	@param value New value for expAllCalcRule property.
	 *  @see #getExpAllCalcRule
	 */
	public void setExpAllCalcRule(String value)
	{
		this.expAllCalcRule = value;
	}

	/**
	 *  Returns the current value of the expAllCalcRule property.
#renderdoc($columnData)
	 *	@return The value of the expAllCalcRule property.
	 *  @see #setExpAllCalcRule
	 */
	public String getExpAllCalcRule()
	{
		return this.expAllCalcRule;
	}	
	
	/**
	 *  Sets a new value to the fundNumber property.
	 *	@param value New value for fundNumber property.
	 *  @see #getFundNumber
	 */
	public void setFundNumber(String value)
	{
		this.fundNumber = value;
	}

	/**
	 *  Returns the current value of the fundNumber property.
#renderdoc($columnData)
	 *	@return The value of the fundNumber property.
	 *  @see #setFundNumber
	 */
	public String getFundNumber()
	{
		return this.fundNumber;
	}	
	
	/**
	 *  Sets a new value to the prodPctSplit property.
	 *	@param value New value for prodPctSplit property.
	 *  @see #getProdPctSplit
	 */
	public void setProdPctSplit(String value)
	{
		this.prodPctSplit = value;
	}

	/**
	 *  Returns the current value of the prodPctSplit property.
#renderdoc($columnData)
	 *	@return The value of the prodPctSplit property.
	 *  @see #setProdPctSplit
	 */
	public String getProdPctSplit()
	{
		return this.prodPctSplit;
	}	
	
	/**
	 *  Sets a new value to the abcValuationMthd property.
	 *	@param value New value for abcValuationMthd property.
	 *  @see #getAbcValuationMthd
	 */
	public void setAbcValuationMthd(String value)
	{
		this.abcValuationMthd = value;
	}

	/**
	 *  Returns the current value of the abcValuationMthd property.
#renderdoc($columnData)
	 *	@return The value of the abcValuationMthd property.
	 *  @see #setAbcValuationMthd
	 */
	public String getAbcValuationMthd()
	{
		return this.abcValuationMthd;
	}	
	
	/**
	 *  Sets a new value to the paymentFileCode property.
	 *	@param value New value for paymentFileCode property.
	 *  @see #getPaymentFileCode
	 */
	public void setPaymentFileCode(Integer value)
	{
		this.paymentFileCode = value;
	}

	/**
	 *  Returns the current value of the paymentFileCode property.
#renderdoc($columnData)
	 *	@return The value of the paymentFileCode property.
	 *  @see #setPaymentFileCode
	 */
	public Integer getPaymentFileCode()
	{
		return this.paymentFileCode;
	}	
	
	/**
	 *  Sets a new value to the paymentEffecDate property.
	 *	@param value New value for paymentEffecDate property.
	 *  @see #getPaymentEffecDate
	 */
	public void setPaymentEffecDate(Date value)
	{
		this.paymentEffecDate = value;
	}

	/**
	 *  Returns the current value of the paymentEffecDate property.
#renderdoc($columnData)
	 *	@return The value of the paymentEffecDate property.
	 *  @see #setPaymentEffecDate
	 */
	public Date getPaymentEffecDate()
	{
		return this.paymentEffecDate;
	}	
	
	/**
	 *  Sets a new value to the tradePtnrIdNum property.
	 *	@param value New value for tradePtnrIdNum property.
	 *  @see #getTradePtnrIdNum
	 */
	public void setTradePtnrIdNum(String value)
	{
		this.tradePtnrIdNum = value;
	}

	/**
	 *  Returns the current value of the tradePtnrIdNum property.
#renderdoc($columnData)
	 *	@return The value of the tradePtnrIdNum property.
	 *  @see #setTradePtnrIdNum
	 */
	public String getTradePtnrIdNum()
	{
		return this.tradePtnrIdNum;
	}	
	
	/**
	 *  Sets a new value to the clrngHouseName property.
	 *	@param value New value for clrngHouseName property.
	 *  @see #getClrngHouseName
	 */
	public void setClrngHouseName(String value)
	{
		this.clrngHouseName = value;
	}

	/**
	 *  Returns the current value of the clrngHouseName property.
#renderdoc($columnData)
	 *	@return The value of the clrngHouseName property.
	 *  @see #setClrngHouseName
	 */
	public String getClrngHouseName()
	{
		return this.clrngHouseName;
	}	
	
	/**
	 *  Sets a new value to the tradePtnrCtlNum property.
	 *	@param value New value for tradePtnrCtlNum property.
	 *  @see #getTradePtnrCtlNum
	 */
	public void setTradePtnrCtlNum(String value)
	{
		this.tradePtnrCtlNum = value;
	}

	/**
	 *  Returns the current value of the tradePtnrCtlNum property.
#renderdoc($columnData)
	 *	@return The value of the tradePtnrCtlNum property.
	 *  @see #setTradePtnrCtlNum
	 */
	public String getTradePtnrCtlNum()
	{
		return this.tradePtnrCtlNum;
	}	
	
	/**
	 *  Sets a new value to the clrngHousCtlNum property.
	 *	@param value New value for clrngHousCtlNum property.
	 *  @see #getClrngHousCtlNum
	 */
	public void setClrngHousCtlNum(String value)
	{
		this.clrngHousCtlNum = value;
	}

	/**
	 *  Returns the current value of the clrngHousCtlNum property.
#renderdoc($columnData)
	 *	@return The value of the clrngHousCtlNum property.
	 *  @see #setClrngHousCtlNum
	 */
	public String getClrngHousCtlNum()
	{
		return this.clrngHousCtlNum;
	}	
	
	/**
	 *  Sets a new value to the distrCustActNum property.
	 *	@param value New value for distrCustActNum property.
	 *  @see #getDistrCustActNum
	 */
	public void setDistrCustActNum(String value)
	{
		this.distrCustActNum = value;
	}

	/**
	 *  Returns the current value of the distrCustActNum property.
#renderdoc($columnData)
	 *	@return The value of the distrCustActNum property.
	 *  @see #setDistrCustActNum
	 */
	public String getDistrCustActNum()
	{
		return this.distrCustActNum;
	}	
	
	/**
	 *  Sets a new value to the distrTrxIdNum property.
	 *	@param value New value for distrTrxIdNum property.
	 *  @see #getDistrTrxIdNum
	 */
	public void setDistrTrxIdNum(String value)
	{
		this.distrTrxIdNum = value;
	}

	/**
	 *  Returns the current value of the distrTrxIdNum property.
#renderdoc($columnData)
	 *	@return The value of the distrTrxIdNum property.
	 *  @see #setDistrTrxIdNum
	 */
	public String getDistrTrxIdNum()
	{
		return this.distrTrxIdNum;
	}	
	
	/**
	 *  Sets a new value to the applCtlNum property.
	 *	@param value New value for applCtlNum property.
	 *  @see #getApplCtlNum
	 */
	public void setApplCtlNum(String value)
	{
		this.applCtlNum = value;
	}

	/**
	 *  Returns the current value of the applCtlNum property.
#renderdoc($columnData)
	 *	@return The value of the applCtlNum property.
	 *  @see #setApplCtlNum
	 */
	public String getApplCtlNum()
	{
		return this.applCtlNum;
	}	
	
	/**
	 *  Sets a new value to the planEffDate property.
	 *	@param value New value for planEffDate property.
	 *  @see #getPlanEffDate
	 */
	public void setPlanEffDate(Date value)
	{
		this.planEffDate = value;
	}

	/**
	 *  Returns the current value of the planEffDate property.
#renderdoc($columnData)
	 *	@return The value of the planEffDate property.
	 *  @see #setPlanEffDate
	 */
	public Date getPlanEffDate()
	{
		return this.planEffDate;
	}	
	
	/**
	 *  Sets a new value to the undrAcceptDate property.
	 *	@param value New value for undrAcceptDate property.
	 *  @see #getUndrAcceptDate
	 */
	public void setUndrAcceptDate(Date value)
	{
		this.undrAcceptDate = value;
	}

	/**
	 *  Returns the current value of the undrAcceptDate property.
#renderdoc($columnData)
	 *	@return The value of the undrAcceptDate property.
	 *  @see #setUndrAcceptDate
	 */
	public Date getUndrAcceptDate()
	{
		return this.undrAcceptDate;
	}	
	
	/**
	 *  Sets a new value to the planName property.
	 *	@param value New value for planName property.
	 *  @see #getPlanName
	 */
	public void setPlanName(String value)
	{
		this.planName = value;
	}

	/**
	 *  Returns the current value of the planName property.
#renderdoc($columnData)
	 *	@return The value of the planName property.
	 *  @see #setPlanName
	 */
	public String getPlanName()
	{
		return this.planName;
	}	
	
	/**
	 *  Sets a new value to the planStateCode property.
	 *	@param value New value for planStateCode property.
	 *  @see #getPlanStateCode
	 */
	public void setPlanStateCode(String value)
	{
		this.planStateCode = value;
	}

	/**
	 *  Returns the current value of the planStateCode property.
#renderdoc($columnData)
	 *	@return The value of the planStateCode property.
	 *  @see #setPlanStateCode
	 */
	public String getPlanStateCode()
	{
		return this.planStateCode;
	}	
	
	/**
	 *  Sets a new value to the commOptionCode property.
	 *	@param value New value for commOptionCode property.
	 *  @see #getCommOptionCode
	 */
	public void setCommOptionCode(String value)
	{
		this.commOptionCode = value;
	}

	/**
	 *  Returns the current value of the commOptionCode property.
#renderdoc($columnData)
	 *	@return The value of the commOptionCode property.
	 *  @see #setCommOptionCode
	 */
	public String getCommOptionCode()
	{
		return this.commOptionCode;
	}	
	
	/**
	 *  Sets a new value to the bandedTotPrem property.
	 *	@param value New value for bandedTotPrem property.
	 *  @see #getBandedTotPrem
	 */
	public void setBandedTotPrem(Double value)
	{
		this.bandedTotPrem = value;
	}

	/**
	 *  Returns the current value of the bandedTotPrem property.
#renderdoc($columnData)
	 *	@return The value of the bandedTotPrem property.
	 *  @see #setBandedTotPrem
	 */
	public Double getBandedTotPrem()
	{
		return this.bandedTotPrem;
	}	
	
	/**
	 *  Sets a new value to the admnClassCode property.
	 *	@param value New value for admnClassCode property.
	 *  @see #getAdmnClassCode
	 */
	public void setAdmnClassCode(String value)
	{
		this.admnClassCode = value;
	}

	/**
	 *  Returns the current value of the admnClassCode property.
#renderdoc($columnData)
	 *	@return The value of the admnClassCode property.
	 *  @see #setAdmnClassCode
	 */
	public String getAdmnClassCode()
	{
		return this.admnClassCode;
	}	
	
	/**
	 *  Sets a new value to the admnPostNumber property.
	 *	@param value New value for admnPostNumber property.
	 *  @see #getAdmnPostNumber
	 */
	public void setAdmnPostNumber(String value)
	{
		this.admnPostNumber = value;
	}

	/**
	 *  Returns the current value of the admnPostNumber property.
#renderdoc($columnData)
	 *	@return The value of the admnPostNumber property.
	 *  @see #setAdmnPostNumber
	 */
	public String getAdmnPostNumber()
	{
		return this.admnPostNumber;
	}	
	
	/**
	 *  Sets a new value to the regionNumber property.
	 *	@param value New value for regionNumber property.
	 *  @see #getRegionNumber
	 */
	public void setRegionNumber(String value)
	{
		this.regionNumber = value;
	}

	/**
	 *  Returns the current value of the regionNumber property.
#renderdoc($columnData)
	 *	@return The value of the regionNumber property.
	 *  @see #setRegionNumber
	 */
	public String getRegionNumber()
	{
		return this.regionNumber;
	}	
	
	/**
	 *  Sets a new value to the waccIndicator property.
	 *	@param value New value for waccIndicator property.
	 *  @see #getWaccIndicator
	 */
	public void setWaccIndicator(String value)
	{
		this.waccIndicator = value;
	}

	/**
	 *  Returns the current value of the waccIndicator property.
#renderdoc($columnData)
	 *	@return The value of the waccIndicator property.
	 *  @see #setWaccIndicator
	 */
	public String getWaccIndicator()
	{
		return this.waccIndicator;
	}	
	
	/**
	 *  Sets a new value to the contractType property.
	 *	@param value New value for contractType property.
	 *  @see #getContractType
	 */
	public void setContractType(String value)
	{
		this.contractType = value;
	}

	/**
	 *  Returns the current value of the contractType property.
#renderdoc($columnData)
	 *	@return The value of the contractType property.
	 *  @see #setContractType
	 */
	public String getContractType()
	{
		return this.contractType;
	}	
	
	/**
	 *  Sets a new value to the billingIndicator property.
	 *	@param value New value for billingIndicator property.
	 *  @see #getBillingIndicator
	 */
	public void setBillingIndicator(String value)
	{
		this.billingIndicator = value;
	}

	/**
	 *  Returns the current value of the billingIndicator property.
#renderdoc($columnData)
	 *	@return The value of the billingIndicator property.
	 *  @see #setBillingIndicator
	 */
	public String getBillingIndicator()
	{
		return this.billingIndicator;
	}	
	
	/**
	 *  Sets a new value to the billingClientNum property.
	 *	@param value New value for billingClientNum property.
	 *  @see #getBillingClientNum
	 */
	public void setBillingClientNum(String value)
	{
		this.billingClientNum = value;
	}

	/**
	 *  Returns the current value of the billingClientNum property.
#renderdoc($columnData)
	 *	@return The value of the billingClientNum property.
	 *  @see #setBillingClientNum
	 */
	public String getBillingClientNum()
	{
		return this.billingClientNum;
	}	
	
	/**
	 *  Sets a new value to the ficaInd property.
	 *	@param value New value for ficaInd property.
	 *  @see #getFicaInd
	 */
	public void setFicaInd(String value)
	{
		this.ficaInd = value;
	}

	/**
	 *  Returns the current value of the ficaInd property.
#renderdoc($columnData)
	 *	@return The value of the ficaInd property.
	 *  @see #setFicaInd
	 */
	public String getFicaInd()
	{
		return this.ficaInd;
	}	
	
	/**
	 *  Sets a new value to the translNumber property.
	 *	@param value New value for translNumber property.
	 *  @see #getTranslNumber
	 */
	public void setTranslNumber(String value)
	{
		this.translNumber = value;
	}

	/**
	 *  Returns the current value of the translNumber property.
#renderdoc($columnData)
	 *	@return The value of the translNumber property.
	 *  @see #setTranslNumber
	 */
	public String getTranslNumber()
	{
		return this.translNumber;
	}	
	
	/**
	 *  Sets a new value to the planId property.
	 *	@param value New value for planId property.
	 *  @see #getPlanId
	 */
	public void setPlanId(String value)
	{
		this.planId = value;
	}

	/**
	 *  Returns the current value of the planId property.
#renderdoc($columnData)
	 *	@return The value of the planId property.
	 *  @see #setPlanId
	 */
	public String getPlanId()
	{
		return this.planId;
	}	
	
	/**
	 *  Sets a new value to the planFirstPremDt property.
	 *	@param value New value for planFirstPremDt property.
	 *  @see #getPlanFirstPremDt
	 */
	public void setPlanFirstPremDt(Date value)
	{
		this.planFirstPremDt = value;
	}

	/**
	 *  Returns the current value of the planFirstPremDt property.
#renderdoc($columnData)
	 *	@return The value of the planFirstPremDt property.
	 *  @see #setPlanFirstPremDt
	 */
	public Date getPlanFirstPremDt()
	{
		return this.planFirstPremDt;
	}	
	
	/**
	 *  Sets a new value to the ten35Ind property.
	 *	@param value New value for ten35Ind property.
	 *  @see #getTen35Ind
	 */
	public void setTen35Ind(String value)
	{
		this.ten35Ind = value;
	}

	/**
	 *  Returns the current value of the ten35Ind property.
#renderdoc($columnData)
	 *	@return The value of the ten35Ind property.
	 *  @see #setTen35Ind
	 */
	public String getTen35Ind()
	{
		return this.ten35Ind;
	}	
	
	/**
	 *  Sets a new value to the productType property.
	 *	@param value New value for productType property.
	 *  @see #getProductType
	 */
	public void setProductType(String value)
	{
		this.productType = value;
	}

	/**
	 *  Returns the current value of the productType property.
#renderdoc($columnData)
	 *	@return The value of the productType property.
	 *  @see #setProductType
	 */
	public String getProductType()
	{
		return this.productType;
	}	
	
	/**
	 *  Sets a new value to the positionTypeInd property.
	 *	@param value New value for positionTypeInd property.
	 *  @see #getPositionTypeInd
	 */
	public void setPositionTypeInd(String value)
	{
		this.positionTypeInd = value;
	}

	/**
	 *  Returns the current value of the positionTypeInd property.
#renderdoc($columnData)
	 *	@return The value of the positionTypeInd property.
	 *  @see #setPositionTypeInd
	 */
	public String getPositionTypeInd()
	{
		return this.positionTypeInd;
	}	
	
	/**
	 *  Sets a new value to the detCompElement property.
	 *	@param value New value for detCompElement property.
	 *  @see #getDetCompElement
	 */
	public void setDetCompElement(String value)
	{
		this.detCompElement = value;
	}

	/**
	 *  Returns the current value of the detCompElement property.
#renderdoc($columnData)
	 *	@return The value of the detCompElement property.
	 *  @see #setDetCompElement
	 */
	public String getDetCompElement()
	{
		return this.detCompElement;
	}	
	
	/**
	 *  Sets a new value to the detCompEleDesc property.
	 *	@param value New value for detCompEleDesc property.
	 *  @see #getDetCompEleDesc
	 */
	public void setDetCompEleDesc(String value)
	{
		this.detCompEleDesc = value;
	}

	/**
	 *  Returns the current value of the detCompEleDesc property.
#renderdoc($columnData)
	 *	@return The value of the detCompEleDesc property.
	 *  @see #setDetCompEleDesc
	 */
	public String getDetCompEleDesc()
	{
		return this.detCompEleDesc;
	}	
	
	/**
	 *  Sets a new value to the vestingPercent property.
	 *	@param value New value for vestingPercent property.
	 *  @see #getVestingPercent
	 */
	public void setVestingPercent(Double value)
	{
		this.vestingPercent = value;
	}

	/**
	 *  Returns the current value of the vestingPercent property.
#renderdoc($columnData)
	 *	@return The value of the vestingPercent property.
	 *  @see #setVestingPercent
	 */
	public Double getVestingPercent()
	{
		return this.vestingPercent;
	}	
	
	/**
	 *  Sets a new value to the receiverId property.
	 *	@param value New value for receiverId property.
	 *  @see #getReceiverId
	 */
	public void setReceiverId(String value)
	{
		this.receiverId = value;
	}

	/**
	 *  Returns the current value of the receiverId property.
#renderdoc($columnData)
	 *	@return The value of the receiverId property.
	 *  @see #setReceiverId
	 */
	public String getReceiverId()
	{
		return this.receiverId;
	}	
	
	/**
	 *  Sets a new value to the assigneeTaxId property.
	 *	@param value New value for assigneeTaxId property.
	 *  @see #getAssigneeTaxId
	 */
	public void setAssigneeTaxId(String value)
	{
		this.assigneeTaxId = value;
	}

	/**
	 *  Returns the current value of the assigneeTaxId property.
#renderdoc($columnData)
	 *	@return The value of the assigneeTaxId property.
	 *  @see #setAssigneeTaxId
	 */
	public String getAssigneeTaxId()
	{
		return this.assigneeTaxId;
	}	
	
	/**
	 *  Sets a new value to the decreaseTaxInc property.
	 *	@param value New value for decreaseTaxInc property.
	 *  @see #getDecreaseTaxInc
	 */
	public void setDecreaseTaxInc(String value)
	{
		this.decreaseTaxInc = value;
	}

	/**
	 *  Returns the current value of the decreaseTaxInc property.
#renderdoc($columnData)
	 *	@return The value of the decreaseTaxInc property.
	 *  @see #setDecreaseTaxInc
	 */
	public String getDecreaseTaxInc()
	{
		return this.decreaseTaxInc;
	}	
	
	/**
	 *  Sets a new value to the contraPremiumInd property.
	 *	@param value New value for contraPremiumInd property.
	 *  @see #getContraPremiumInd
	 */
	public void setContraPremiumInd(String value)
	{
		this.contraPremiumInd = value;
	}

	/**
	 *  Returns the current value of the contraPremiumInd property.
#renderdoc($columnData)
	 *	@return The value of the contraPremiumInd property.
	 *  @see #setContraPremiumInd
	 */
	public String getContraPremiumInd()
	{
		return this.contraPremiumInd;
	}	
	
	/**
	 *  Sets a new value to the commRteVarCdeA property.
	 *	@param value New value for commRteVarCdeA property.
	 *  @see #getCommRteVarCdeA
	 */
	public void setCommRteVarCdeA(String value)
	{
		this.commRteVarCdeA = value;
	}

	/**
	 *  Returns the current value of the commRteVarCdeA property.
#renderdoc($columnData)
	 *	@return The value of the commRteVarCdeA property.
	 *  @see #setCommRteVarCdeA
	 */
	public String getCommRteVarCdeA()
	{
		return this.commRteVarCdeA;
	}	
	
	/**
	 *  Sets a new value to the commRteVarCdeB property.
	 *	@param value New value for commRteVarCdeB property.
	 *  @see #getCommRteVarCdeB
	 */
	public void setCommRteVarCdeB(String value)
	{
		this.commRteVarCdeB = value;
	}

	/**
	 *  Returns the current value of the commRteVarCdeB property.
#renderdoc($columnData)
	 *	@return The value of the commRteVarCdeB property.
	 *  @see #setCommRteVarCdeB
	 */
	public String getCommRteVarCdeB()
	{
		return this.commRteVarCdeB;
	}	
	
	/**
	 *  Sets a new value to the commRteVarCdeC property.
	 *	@param value New value for commRteVarCdeC property.
	 *  @see #getCommRteVarCdeC
	 */
	public void setCommRteVarCdeC(String value)
	{
		this.commRteVarCdeC = value;
	}

	/**
	 *  Returns the current value of the commRteVarCdeC property.
#renderdoc($columnData)
	 *	@return The value of the commRteVarCdeC property.
	 *  @see #setCommRteVarCdeC
	 */
	public String getCommRteVarCdeC()
	{
		return this.commRteVarCdeC;
	}	
	
	/**
	 *  Sets a new value to the insertTimestamp property.
	 *	@param value New value for insertTimestamp property.
	 *  @see #getInsertTimestamp
	 */
	public void setInsertTimestamp(Timestamp value)
	{
		this.insertTimestamp = value;
	}

	/**
	 *  Returns the current value of the insertTimestamp property.
#renderdoc($columnData)
	 *	@return The value of the insertTimestamp property.
	 *  @see #setInsertTimestamp
	 */
	public Timestamp getInsertTimestamp()
	{
		return this.insertTimestamp;
	}	
	
	/**
	 *  Sets a new value to the bonusPlanId property.
	 *	@param value New value for bonusPlanId property.
	 *  @see #getBonusPlanId
	 */
	public void setBonusPlanId(String value)
	{
		this.bonusPlanId = value;
	}

	/**
	 *  Returns the current value of the bonusPlanId property.
#renderdoc($columnData)
	 *	@return The value of the bonusPlanId property.
	 *  @see #setBonusPlanId
	 */
	public String getBonusPlanId()
	{
		return this.bonusPlanId;
	}	
	
	/**
	 *  Sets a new value to the cajxBundleId property.
	 *	@param value New value for cajxBundleId property.
	 *  @see #getCajxBundleId
	 */
	public void setCajxBundleId(String value)
	{
		this.cajxBundleId = value;
	}

	/**
	 *  Returns the current value of the cajxBundleId property.
#renderdoc($columnData)
	 *	@return The value of the cajxBundleId property.
	 *  @see #setCajxBundleId
	 */
	public String getCajxBundleId()
	{
		return this.cajxBundleId;
	}	
	
	
	public String getSkipCalcInd() {
		// TODO Auto-generated method stub
		return this.skipCalcInd;
	}

	
	public void setSkipCalcInd(String value) {
		this.skipCalcInd=value;
		
	}
	

	/**
	 * @return the flexCompPctSplit
	 */
	public Double getFlexCompPctSplit() {
		return flexCompPctSplit;
	}

	/**
	 * @param flexCompPctSplit the flexCompPctSplit to set
	 */
	public void setFlexCompPctSplit(Double flexCompPctSplit) {
		this.flexCompPctSplit = flexCompPctSplit;
	}

	/**
	 * @return the reasonCode
	 */
	public String getReasonCode() {
		return reasonCode;
	}

	/**
	 * @param reasonCode the reasonCode to set
	 */
	public void setReasonCode(String reasonCode) {
		this.reasonCode = reasonCode;
		
	}
	
	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\npolicyNumber: ");
        buf.append(policyNumber);
		buf.append("\npolicyFileCode: ");
        buf.append(policyFileCode);
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\nagentFileCode: ");
        buf.append(agentFileCode);
		buf.append("\ntransId: ");
        buf.append(transId);
		buf.append("\nreversalCode: ");
        buf.append(reversalCode);
		buf.append("\nreversalDte: ");
        buf.append(reversalDte);
		buf.append("\neffectiveDte: ");
        buf.append(effectiveDte);
		buf.append("\nprocessDte: ");
        buf.append(processDte);
		buf.append("\npaidAgentLevel: ");
        buf.append(paidAgentLevel);
		buf.append("\ncoverageSeqNo: ");
        buf.append(coverageSeqNo);
		buf.append("\nproducerGrpCode: ");
        buf.append(producerGrpCode);
		buf.append("\npayIndicator: ");
        buf.append(payIndicator);
		buf.append("\nundoRedoInd: ");
        buf.append(undoRedoInd);
		buf.append("\nwritingAgentId: ");
        buf.append(writingAgentId);
		buf.append("\nwritingAgentPro: ");
        buf.append(writingAgentPro);
		buf.append("\nagentNumEarned: ");
        buf.append(agentNumEarned);
		buf.append("\npayDescriptCode: ");
        buf.append(payDescriptCode);
		buf.append("\nadvancePlanCode: ");
        buf.append(advancePlanCode);
		buf.append("\ncoveragePlanCode: ");
        buf.append(coveragePlanCode);
		buf.append("\nbasisAmount: ");
        buf.append(basisAmount);
		buf.append("\noriginalTrxCode: ");
        buf.append(originalTrxCode);
		buf.append("\npolicyDuration: ");
        buf.append(policyDuration);
		buf.append("\nretainAmtOffset: ");
        buf.append(retainAmtOffset);
		buf.append("\ncommCalcRule: ");
        buf.append(commCalcRule);
		buf.append("\ncommPctSplit: ");
        buf.append(commPctSplit);
		buf.append("\ncommissionSource: ");
        buf.append(commissionSource);
		buf.append("\ncommissionMethod: ");
        buf.append(commissionMethod);
		buf.append("\npctPdNumMonPd: ");
        buf.append(pctPdNumMonPd);
		buf.append("\npctMonUseCode: ");
        buf.append(pctMonUseCode);
		buf.append("\npremiumAmount: ");
        buf.append(premiumAmount);
		buf.append("\npaymentSource: ");
        buf.append(paymentSource);
		buf.append("\ncommissionRate: ");
        buf.append(commissionRate);
		buf.append("\nentryDefCode: ");
        buf.append(entryDefCode);
        buf.append("\namountPaid: ");
        buf.append(amountPaid);
		buf.append("\nrealAmountPaid: ");
        buf.append(realAmountPaid);
        buf.append("\notherRealAmount: ");
        buf.append(otherRealAmount);
		buf.append("\nrevertCode: ");
        buf.append(revertCode);
		buf.append("\npaymentAccount: ");
        buf.append(paymentAccount);
		buf.append("\npaidAgtRoleCd: ");
        buf.append(paidAgtRoleCd);
		buf.append("\npaidAgentProfile: ");
        buf.append(paidAgentProfile);
		buf.append("\npaySubordAgent: ");
        buf.append(paySubordAgent);
		buf.append("\npaySubordLevel: ");
        buf.append(paySubordLevel);
		buf.append("\nreferralFeeInd: ");
        buf.append(referralFeeInd);
		buf.append("\nholdCode: ");
        buf.append(holdCode);
		buf.append("\nrecoupmentDte: ");
        buf.append(recoupmentDte);
		buf.append("\nsurrenderedComm: ");
        buf.append(surrenderedComm);
		buf.append("\nacctgGenerInd: ");
        buf.append(acctgGenerInd);
		buf.append("\ndeductionOccur: ");
        buf.append(deductionOccur);
		buf.append("\nmiscDescription: ");
        buf.append(miscDescription);
		buf.append("\naccountNumber: ");
        buf.append(accountNumber);
		buf.append("\ncheckDate: ");
        buf.append(checkDate);
		buf.append("\ncheckNumber: ");
        buf.append(checkNumber);
		buf.append("\ndebitCreditCode: ");
        buf.append(debitCreditCode);
		buf.append("\ninitialAdvAmt: ");
        buf.append(initialAdvAmt);
		buf.append("\noffsetRecoupTot: ");
        buf.append(offsetRecoupTot);
		buf.append("\nschedRecoupDate: ");
        buf.append(schedRecoupDate);
		buf.append("\nadvanceToDate: ");
        buf.append(advanceToDate);
		buf.append("\nuserArea1: ");
        buf.append(userArea1);
		buf.append("\nadvEffectDate: ");
        buf.append(advEffectDate);
		buf.append("\nexpAllCalcRule: ");
        buf.append(expAllCalcRule);
		buf.append("\nfundNumber: ");
        buf.append(fundNumber);
		buf.append("\nprodPctSplit: ");
        buf.append(prodPctSplit);
		buf.append("\nabcValuationMthd: ");
        buf.append(abcValuationMthd);
		buf.append("\npaymentFileCode: ");
        buf.append(paymentFileCode);
		buf.append("\npaymentEffecDate: ");
        buf.append(paymentEffecDate);
		buf.append("\ntradePtnrIdNum: ");
        buf.append(tradePtnrIdNum);
		buf.append("\nclrngHouseName: ");
        buf.append(clrngHouseName);
		buf.append("\ntradePtnrCtlNum: ");
        buf.append(tradePtnrCtlNum);
		buf.append("\nclrngHousCtlNum: ");
        buf.append(clrngHousCtlNum);
		buf.append("\ndistrCustActNum: ");
        buf.append(distrCustActNum);
		buf.append("\ndistrTrxIdNum: ");
        buf.append(distrTrxIdNum);
		buf.append("\napplCtlNum: ");
        buf.append(applCtlNum);
		buf.append("\nplanEffDate: ");
        buf.append(planEffDate);
		buf.append("\nundrAcceptDate: ");
        buf.append(undrAcceptDate);
		buf.append("\nplanName: ");
        buf.append(planName);
		buf.append("\nplanStateCode: ");
        buf.append(planStateCode);
		buf.append("\ncommOptionCode: ");
        buf.append(commOptionCode);
		buf.append("\nbandedTotPrem: ");
        buf.append(bandedTotPrem);
		buf.append("\nadmnClassCode: ");
        buf.append(admnClassCode);
		buf.append("\nadmnPostNumber: ");
        buf.append(admnPostNumber);
		buf.append("\nregionNumber: ");
        buf.append(regionNumber);
		buf.append("\nwaccIndicator: ");
        buf.append(waccIndicator);
		buf.append("\ncontractType: ");
        buf.append(contractType);
		buf.append("\nbillingIndicator: ");
        buf.append(billingIndicator);
		buf.append("\nbillingClientNum: ");
        buf.append(billingClientNum);
		buf.append("\nficaInd: ");
        buf.append(ficaInd);
		buf.append("\ntranslNumber: ");
        buf.append(translNumber);
		buf.append("\nplanId: ");
        buf.append(planId);
		buf.append("\nplanFirstPremDt: ");
        buf.append(planFirstPremDt);
		buf.append("\nten35Ind: ");
        buf.append(ten35Ind);
		buf.append("\nproductType: ");
        buf.append(productType);
		buf.append("\npositionTypeInd: ");
        buf.append(positionTypeInd);
		buf.append("\ndetCompElement: ");
        buf.append(detCompElement);
		buf.append("\ndetCompEleDesc: ");
        buf.append(detCompEleDesc);
		buf.append("\nvestingPercent: ");
        buf.append(vestingPercent);
		buf.append("\nreceiverId: ");
        buf.append(receiverId);
		buf.append("\nassigneeTaxId: ");
        buf.append(assigneeTaxId);
		buf.append("\ndecreaseTaxInc: ");
        buf.append(decreaseTaxInc);
		buf.append("\ncontraPremiumInd: ");
        buf.append(contraPremiumInd);
		buf.append("\ncommRteVarCdeA: ");
        buf.append(commRteVarCdeA);
		buf.append("\ncommRteVarCdeB: ");
        buf.append(commRteVarCdeB);
		buf.append("\ncommRteVarCdeC: ");
        buf.append(commRteVarCdeC);
		buf.append("\ninsertTimestamp: ");
        buf.append(insertTimestamp);
		buf.append("\nbonusPlanId: ");
        buf.append(bonusPlanId);
		buf.append("\ncajxBundleId: ");
        buf.append(cajxBundleId);
        buf.append("\nskipCalcInd: ");
        buf.append(skipCalcInd);
        buf.append("\flexCompPctSplit: ");
        buf.append(flexCompPctSplit);
        buf.append("\reasonCode: ");
        buf.append(reasonCode);
        buf.append("\naccountType: ");
        buf.append(accountType);
        buf.append("\routingNumber: ");
        buf.append(routingNumber);
        buf.append("\naccountNum: ");
        buf.append(accountNum);
        buf.append("\nadvanceBasis: ");
        buf.append(advanceBasis);
        buf.append("\ndebitCreditAgentId: ");
        buf.append(debitCreditAgentId);
        return buf.toString();
    }

	@Override
	public void setRoutingNumber(String value) {
		this.routingNumber=value;
	}

	@Override
	public String getRoutingNumber() {
		return routingNumber;
	}

	@Override
	public void setAccountType(String value) {
		this.accountType=value;
	}

	@Override
	public String getAccountType() {
		return accountType;
	}

	@Override
	public void setAccountNum(String value) {
		this.accountNum=value;
	}

	@Override
	public String getAccountNum() {
		return accountNum;
	}

	public void setAdvanceBasis(String value)
	{
		this.advanceBasis = value;
	}

	public String getAdvanceBasis()
	{
		return this.advanceBasis;
	}

	public String getDebitCreditAgentId() {
		return debitCreditAgentId;
	}

	public void setDebitCreditAgentId(String debitCreditAgentId) {
		this.debitCreditAgentId = debitCreditAgentId;
	}

	public String getCbrcCode() {
		return cbrcCode;
	}

	public void setCbrcCode(String cbrcCode) {
		this.cbrcCode = cbrcCode;
	}
	
	public String getTeamID() {
		return teamID;
	}

	public void setTeamID(String teamID) {
		this.teamID = teamID;
	}
	
	public String getPayMethod() {
		return payMethod;
	}

	public void setPayMethod(String payMethod) {
		this.payMethod = payMethod;
	}
	
}
