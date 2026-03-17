package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1271 */

@Alias("PCR_PCRS3_POLHIER")
public class PcrPcrs3PolhierModelImpl extends BaseBusinessObject implements PcrPcrs3PolhierModel {

	private String companyCode;
	private String policyNumber;
	private String policyNumberFrom;
	private String policyNumberTo;
	private String policyStatus;
	private Date policyEffectDte;
	private Date policyFromDate;
	private Date policyThruDate;
	private String producerGrpCode;
	private String lvl1AgentRoleCd;
	private String level1AgentId;
	private String level1AgentPro;
	private String agentId;
	private String agentProfile;
	private String currentAgentId;
	private String currentAgentProfile;
	private String currentLevel1AgentId;
	private String currentLevel1AgentProfile;
	private String productCode;
	private String planCode;
	private String issueState;
	private String residentState;
	private String commOptionCode;
	private String outstandingAdvanceBalance;
	private String servicingOffice;
	private String servicingProducerId;
	private String servicingProducerProfile;
	private String hierarchyLevel;
	private String contractTypeCode;
	private Date terminationDte;
	private boolean policySelected ;
	private boolean replaceHierarchy;
	private List<String> policyStatusList;
	private List<String> policyList;

	/**
	 * Creates a new PcrPcrs3PolhierModelImpl object.
	 **/
	public PcrPcrs3PolhierModelImpl() {
	}

	/**
	 * Creates this object and initializes all fields and sub-objects with
	 * default values. In addition, initializes the user context.
	 * 
	 * @param userContext
	 *            the user context.
	 * @throws BusinessObjectException
	 *             If there is an initialization problem.
	 **/
	public void init(UserContext userContext) throws BusinessObjectException {
		if (isInitialized())
			return;

		setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	/**
	 * Creates a new PcrPcrs3PolhierModelImpl object as a clone of the specified model.
	 * @param model
	 *            the model object to copy.
	 **/
	public PcrPcrs3PolhierModelImpl(PcrPcrs3PolhierModel model) {
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		policyNumberFrom = model.getPolicyNumberFrom();
		policyNumberTo = model.getPolicyNumberTo();
		policyStatus = model.getPolicyStatus();
		policyEffectDte = model.getPolicyEffectDte();
		policyFromDate = model.getPolicyFromDate();
		policyThruDate = model.getPolicyThruDate();
		producerGrpCode = model.getProducerGrpCode();
		lvl1AgentRoleCd = model.getLvl1AgentRoleCd();
		level1AgentId = model.getLevel1AgentId();
		level1AgentPro = model.getLevel1AgentPro();
		productCode = model.getProductCode();
		planCode = model.getPlanCode();
		issueState = model.getIssueState();
		residentState = model.getResidentState();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		currentAgentId = model.getCurrentAgentId();
		currentAgentProfile = model.getCurrentAgentProfile();
		currentLevel1AgentId = model.getCurrentLevel1AgentId();
		currentLevel1AgentProfile = model.getCurrentLevel1AgentProfile();
		commOptionCode = model.getCommOptionCode();
		outstandingAdvanceBalance = model.getOutstandingAdvanceBalance();
		servicingOffice = model.getServicingOffice();
		servicingProducerId = model.getServicingProducerId();
		servicingProducerProfile = model.getServicingProducerProfile();
		hierarchyLevel = model.getHierarchyLevel();
		contractTypeCode = model.getContractTypeCode();
		terminationDte = model.getTerminationDte();
		policySelected = model.getPolicySelected();
		replaceHierarchy = model.getReplaceHierarchy();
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
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
	}

	/**
	 * Sets a new value to the policyNumber property.
	 * @param value
	 *            New value for policyNumber property.
	 * @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value) {
		this.policyNumber = value;
	}

	/**
	 * Returns the current value of the policyNumber property.
	 * @return The value of the policyNumber property.
	 * @see #setPolicyNumber
	 */
	public String getPolicyNumber() {
		return this.policyNumber;
	}
	
	/**
	 * Sets a new value to the policyNumberFrom property.
	 * @param value
	 *            New value for policyNumberFrom property.
	 * @see #getPolicyNumberFrom
	 */
	public void setPolicyNumberFrom(String value) {
		this.policyNumberFrom = value;
	}

	/**
	 * Returns the current value of the policyNumberFrom property.
	 * @return The value of the policyNumberFrom property.
	 * @see #setPolicyNumberFrom
	 */
	public String getPolicyNumberFrom() {
		return this.policyNumberFrom;
	}
	
	/**
	 * Sets a new value to the policyNumberTo property.
	 * @param value
	 *            New value for policyNumberTo property.
	 * @see #getPolicyNumberTo
	 */
	public void setPolicyNumberTo(String value) {
		this.policyNumberTo = value;
	}

	/**
	 * Returns the current value of the policyNumberTo property.
	 * @return The value of the policyNumberTo property.
	 * @see #setPolicyNumberTo
	 */
	public String getPolicyNumberTo() {
		return this.policyNumberTo;
	}

	/**
	 * Sets a new value to the policyStatus property.
	 * @param value
	 *            New value for policyStatus property.
	 * @see #getPolicyStatus
	 */
	public void setPolicyStatus(String value) {
		this.policyStatus = value;
	}

	/**
	 * Returns the current value of the policyStatus property.
	 * @return The value of the policyStatus property.
	 * @see #setPolicyStatus
	 */
	public String getPolicyStatus() {
		return this.policyStatus;
	}

	/**
	 * Sets a new value to the producerGrpCode property.
	 * 
	 * @param value
	 *            New value for producerGrpCode property.
	 * @see #getProducerGrpCode
	 */
	public void setProducerGrpCode(String value) {
		this.producerGrpCode = value;
	}

	/**
	 * Returns the current value of the producerGrpCode property.
	 * @return The value of the producerGrpCode property.
	 * @see #setProducerGrpCode
	 */
	public String getProducerGrpCode() {
		return this.producerGrpCode;
	}

	/**
	 * Sets a new value to the lvl1AgentRoleCd property.
	 * @param value
	 *            New value for lvl1AgentRoleCd property.
	 * @see #getLvl1AgentRoleCd
	 */
	public void setLvl1AgentRoleCd(String value) {
		this.lvl1AgentRoleCd = value;
	}

	/**
	 * Returns the current value of the lvl1AgentRoleCd property.
	 * @return The value of the lvl1AgentRoleCd property.
	 * @see #setLvl1AgentRoleCd
	 */
	public String getLvl1AgentRoleCd() {
		return this.lvl1AgentRoleCd;
	}

	/**
	 * Sets a new value to the level1AgentId property.
	 * @param value New value for level1AgentId property.
	 * @see #getLevel1AgentId
	 */
	public void setLevel1AgentId(String value) {
		this.level1AgentId = value;
	}

	/**
	 * Returns the current value of the level1AgentId property.
	 * @return The value of the level1AgentId property.
	 * @see #setLevel1AgentId
	 */
	public String getLevel1AgentId() {
		return this.level1AgentId;
	}

	/**
	 * Sets a new value to the level1AgentPro property.
	 * @param value New value for level1AgentPro property.
	 * @see #getLevel1AgentPro
	 */
	public void setLevel1AgentPro(String value) {
		this.level1AgentPro = value;
	}

	/**
	 * Returns the current value of the level1AgentPro property.
	 * @return The value of the level1AgentPro property.
	 * @see #setLevel1AgentPro
	 */
	public String getLevel1AgentPro() {
		return this.level1AgentPro;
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
	 *	@return The value of the agentId property.
	 *  @see #setAgentId
	 */
	public String getAgentId()
	{
		return this.agentId;
	}	

	/**
	 *  Sets a new value to the agentProfile property.
	 *	@param value New value for agentProfile property.
	 *  @see #getAgentProfile
	 */
	public void setAgentProfile(String value)
	{
		this.agentProfile = value;
	}

	/**
	 *  Returns the current value of the agentProfile property.
	 *	@return The value of the agentProfile property.
	 *  @see #setAgentProfile
	 */
	public String getAgentProfile()
	{
		return this.agentProfile;
	}	
	
	/**
	 * @return the currentAgentId
	 */
	public String getCurrentAgentId() {
		return currentAgentId;
	}

	/**
	 * @param currentAgentId the currentAgentId to set
	 */
	public void setCurrentAgentId(String currentAgentId) {
		this.currentAgentId = currentAgentId;
	}

	/**
	 * @return the currentAgentProfile
	 */
	public String getCurrentAgentProfile() {
		return currentAgentProfile;
	}

	/**
	 * @param currentAgentProfile the currentAgentProfile to set
	 */
	public void setCurrentAgentProfile(String currentAgentProfile) {
		this.currentAgentProfile = currentAgentProfile;
	}

	/**
	 * @return the currentLevel1AgentId
	 */
	public String getCurrentLevel1AgentId() {
		return currentLevel1AgentId;
	}

	/**
	 * @param currentLevel1AgentId the currentLevel1AgentId to set
	 */
	public void setCurrentLevel1AgentId(String currentLevel1AgentId) {
		this.currentLevel1AgentId = currentLevel1AgentId;
	}

	/**
	 * @return the currentLevel1AgentProfile
	 */
	public String getCurrentLevel1AgentProfile() {
		return currentLevel1AgentProfile;
	}

	/**
	 * @param currentLevel1AgentProfile the currentLevel1AgentProfile to set
	 */
	public void setCurrentLevel1AgentProfile(String currentLevel1AgentProfile) {
		this.currentLevel1AgentProfile = currentLevel1AgentProfile;
	}

	/**
	 * Sets a new value to the hierarchyLevel property.
	 * @param value New value for hierarchyLevel property.
	 * @see #getHierarchyLevel
	 */
	public void setHierarchyLevel(String value) {
		this.hierarchyLevel = value;
	}

	/**
	 * Returns the current value of the hierarchyLevel property.
	 * @return The value of the hierarchyLevel property.
	 * @see #setHierarchyLevel
	 */
	public String getHierarchyLevel() {
		return this.hierarchyLevel;
	}

	/**
	 * Sets a new value to the policyEffectDte property.
	 * @param value New value for policyEffectDte property.
	 * @see #getPolicyEffectDte
	 */
	public void setPolicyEffectDte(Date value) {
		this.policyEffectDte = value;
	}

	/**
	 * Returns the current value of the policyEffectDte property.
	 * @return The value of the policyEffectDte property.
	 * @see #setPolicyEffectDte
	 */
	public Date getPolicyEffectDte() {
		return this.policyEffectDte;
	}
	
	/**
	 * Sets a new value to the policyFromDate property.
	 * @param value New value for policyFromDate property.
	 * @see #getPolicyFromDate
	 */
	public void setPolicyFromDate(Date value) {
		this.policyFromDate = value;
	}

	/**
	 * Returns the current value of the policyFromDate property.
	 * @return The value of the policyFromDate property.
	 * @see #setPolicyFromDate
	 */
	public Date getPolicyFromDate() {
		return this.policyFromDate;
	}
	
	/**
	 * Sets a new value to the policyThruDate property.
	 * @param value New value for policyThruDate property.
	 * @see #getPolicyFromDate
	 */
	public void setPolicyThruDate(Date value) {
		this.policyThruDate = value;
	}

	/**
	 * Returns the current value of the policyThruDate property.
	 * @return The value of the policyThruDate property.
	 * @see #setPolicyFromDate
	 */
	public Date getPolicyThruDate() {
		return this.policyThruDate;
	}
	
	/**
	 *  Sets a new value to the terminationDte property.
	 *	@param value New value for terminationDte property.
	 *  @see #getTerminationDte
	 */
	public void setTerminationDte(Date value) {
		this.terminationDte = value;
	}

	/**
	 *  Returns the current value of the terminationDte property.
	 *	@return The value of the terminationDte property.
	 *  @see #setTerminationDte
	 */
	public Date getTerminationDte() {
		return this.terminationDte;
	}

	/**
	 * Sets a new value to the contractTypeCode property.
	 * @param value New value for contractTypeCode property.
	 * @see #getContractTypeCode
	 */
	public void setContractTypeCode(String value) {
		this.contractTypeCode = value;
	}

	/**
	 * Returns the current value of the contractTypeCode property.
	 * @return The value of the contractTypeCode property.
	 * @see #setContractTypeCode
	 */
	public String getContractTypeCode() {
		return this.contractTypeCode;
	}

	/**
	 * Sets a new value to the commOptionCode property.
	 * @param value New value for commOptionCode property.
	 * @see #getcommOptionCode
	 */
	public void setCommOptionCode(String value) {
		this.commOptionCode = value;
	}

	/**
	 * Returns the current value of the commRate property.
	 * @return The value of the commRate property.
	 * @see #setCommRate
	 */
	public String getCommOptionCode() {
		return this.commOptionCode;
	}

	/**
	 * Sets a new value to the planCode property.
	 * @param value New value for planCode property.
	 * @see #getPlanCode
	 */
	public void setPlanCode(String value) {
		this.planCode = value;
	}

	/**
	 * Returns the current value of the planCode property.
	 * @return The value of the planCode property.
	 * @see #setPlanCode
	 */
	public String getPlanCode() {
		return this.planCode;
	}

	/**
	 * Sets a new value to the issueState property.
	 * @param value New value for issueState property.
	 * @see #getIssueState
	 */
	public void setIssueState(String value) {
		this.issueState = value;
	}

	/**
	 * Returns the current value of the issueState property.
	 * @return The value of the issueState property.
	 * @see #setIssueState
	 */
	public String getIssueState() {
		return this.issueState;
	}

	/**
	 * Sets a new value to the residentState property.
	 * @param value New value for residentState property.
	 * @see #getResidentState
	 */
	public void setResidentState(String value) {
		this.residentState = value;
	}

	/**
	 * Returns the current value of the residentState property.
	 * @return The value of the residentState property.
	 * @see #setResidentState
	 */
	public String getResidentState() {
		return this.residentState;
	}

	/**
	 * Sets a new value to the productCode property.
	 * @param value
	 *            New value for productCode property.
	 * @see #getProductCode
	 */
	public void setProductCode(String value) {
		this.productCode = value;
	}

	/**
	 * Returns the current value of the productCode property.
	 * @return The value of the productCode property.
	 * @see #setProductCode
	 */
	public String getProductCode() {
		return this.productCode;
	}

	/**
	 * Sets a new value to the OutstandingAdvanceBalance property.
	 * @param value
	 *            New value for OutstandingAdvanceBalance property.
	 * @see #getOutstandingAdvanceBalance
	 */
	public void setOutstandingAdvanceBalance(String value) {
		this.outstandingAdvanceBalance = value;
	}

	/**
	 * Returns the current value of the OutstandingAdvanceBalance property.
	 * @return The value of the OutstandingAdvanceBalance property.
	 * @see #setOutstandingAdvanceBalance
	 */
	public String getOutstandingAdvanceBalance() {
		return this.outstandingAdvanceBalance;
	}

	/**
	 * Sets a new value to the ServicingOffice property.
	 * @param value
	 *            New value for ServicingOffice property.
	 * @see #getServicingOffice
	 */
	public void setServicingOffice(String value) {
		this.servicingOffice = value;

	}

	/**
	 * Returns the current value of the ServicingOffice property.
	 * @return The value of the ServicingOffice property.
	 * @see #setServicingOffice
	 */
	public String getServicingOffice() {
		return this.servicingOffice;
	}

	/**
	 * Sets a new value to the ServicingProducerId property.
	 * @param value
	 *            New value for ServicingProducerId property.
	 * @see #getServicingProducerId
	 */
	public void setServicingProducerId(String value) {
		this.servicingProducerId = value;

	}

	/**
	 * Returns the current value of the ServicingProducerId property.
	 * @return The value of the ServicingProducerId property.
	 * @see #setServicingProducerId
	 */
	public String getServicingProducerId() {
		return this.servicingProducerId;
	}

	/**
	 * Sets a new value to the ServicingProducerProfile property.
	 * @param value
	 *            New value for ServicingProducerProfile property.
	 * @see #getServicingProducerProfile
	 */
	public void setServicingProducerProfile(String value) {
		this.servicingProducerProfile = value;
	}

	/**
	 * Returns the current value of the ServicingProducerProfile property.
	 * @return The value of the ServicingProducerProfile property.
	 * @see #setServicingProducerProfile
	 */
	public String getServicingProducerProfile() {
		return this.servicingProducerProfile;
	}
	
	/**
	 * Sets a new value to the policySelected property.
	 * @param value
	 *            New value for policySelected property.
	 * @see #getPolicySelected
	 */
	public void setPolicySelected(boolean value) {
		this.policySelected = value;
	}

	/**
	 * Returns the current value of the policySelected property.
	 * @return The value of the policySelected property.
	 * @see #setPolicySelected
	 */
	public boolean getPolicySelected() {
		return this.policySelected;
	}
	
	/**
	 * Sets a new value to the replaceHierarchy property.
	 * @param value
	 *            New value for replaceHierarchy property.
	 * @see #getReplaceHierarchy
	 */
	public void setReplaceHierarchy(boolean value) {
		this.replaceHierarchy = value;
	}

	/**
	 * Returns the current value of the replaceHierarchy property.
	 * @return The value of the replaceHierarchy property.
	 * @see #setReplaceHierarchy
	 */
	public boolean getReplaceHierarchy() {
		return this.replaceHierarchy;
	}
	
	/**
	 * @return the policyStatusList
	 */
	public List<String> getPolicyStatusList() {
		return policyStatusList;
	}

	/**
	 * @param policyStatusList the policyStatusList to set
	 */
	public void setPolicyStatusList(List<String> policyStatusList) {
		this.policyStatusList = policyStatusList;
	}
	
	/**
	 * @return the policyList
	 */
	public List<String> getPolicyList() {
		return policyList;
	}

	/**
	 * @param policyList the policyList to set
	 */
	public void setPolicyList(List<String> policyList) {
		this.policyList = policyList;
	}

	/**
	 * Dumps model class to a string.
	 **/
	public String toString() {
		StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
		buf.append(companyCode);
		buf.append("\npolicyNumber: ");
		buf.append(policyNumber);
		buf.append("\npolicyStatus: ");
		buf.append(policyStatus);
		buf.append("\npolicyEffectDte: ");
		buf.append(policyEffectDte);
		buf.append("\nproducerGrpCode: ");
		buf.append(producerGrpCode);
		buf.append("\nlvl1AgentRoleCd: ");
		buf.append(lvl1AgentRoleCd);
		buf.append("\nlevel1AgentId: ");
		buf.append(level1AgentId);
		buf.append("\nlevel1AgentPro: ");
		buf.append(level1AgentPro);
		buf.append("\nagentId: ");
		buf.append(agentId);
		buf.append("\nagentProfile: ");
		buf.append(agentProfile);
		buf.append("\nproductCode: ");
		buf.append(productCode);
		buf.append("\nplanCode: ");
		buf.append(planCode);
		buf.append("\nissueState: ");
		buf.append(issueState);
		buf.append("\nresidentState: ");
		buf.append(residentState);
		buf.append("\ncommOptionCode : ");
		buf.append(commOptionCode );
		buf.append("\noutstandingAdvanceBalance: ");
		buf.append(outstandingAdvanceBalance);
		buf.append("\nservicingOffice: ");
		buf.append(servicingOffice);
		buf.append("\nservicingProducerId: ");
		buf.append(servicingProducerId);
		buf.append("\nservicingProducerProfile: ");
		buf.append(servicingOffice);
		buf.append("\nservicingOffice: ");
		buf.append(servicingProducerProfile);
		buf.append("\nhierarchyLevel: ");
		buf.append(hierarchyLevel);
		buf.append("\ncontractTypeCode: ");
		buf.append(contractTypeCode);

		return buf.toString();
	}

}
