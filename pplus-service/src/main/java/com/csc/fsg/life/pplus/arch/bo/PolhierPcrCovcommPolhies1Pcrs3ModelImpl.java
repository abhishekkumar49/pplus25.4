package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1267 */

@Alias("POLHIER_PCR_COVCOMM_POLHIES1_PCRS3")
public class PolhierPcrCovcommPolhies1Pcrs3ModelImpl 
	extends BaseBusinessObject
	implements PolhierPcrCovcommPolhies1Pcrs3Model
{

	private String companyCode;
	private String policyNumber;
	private String producerGrpCode;
	private String lvl1AgentRoleCd;
	private String level1AgentId;
	private String level1AgentPro;
	private Date terminationDte;
	private String hierarchyLevel;
	private String agentId;
	private String agentProfile;
	private Date policyEffectDte;
	private String contractTypeCode;
	private String commRate;
	private String tblEntryOride;
	private String skipCalcInd;
	private String planCode;
	private String policyStatus;
	private String issueState;
	private String residentState;
	private String defaultServicingAgentId;
	private String defaultServicingAgent;
	private String productGrouping;
	private String productLine;
	private String validationInd;
	private String producerType;

	/**
	 * Creates a new PolhierPcrCovcommPolhies1Pcrs3ModelImpl object.
	 **/
	public PolhierPcrCovcommPolhies1Pcrs3ModelImpl() {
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
	   Creates a new PolhierModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public PolhierPcrCovcommPolhies1Pcrs3ModelImpl(PolhierPcrCovcommPolhies1Pcrs3Model model)
	{
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		producerGrpCode = model.getProducerGrpCode();
		lvl1AgentRoleCd = model.getLvl1AgentRoleCd();
		level1AgentId = model.getLevel1AgentId();
		level1AgentPro = model.getLevel1AgentPro();
		terminationDte = model.getTerminationDte();
		hierarchyLevel = model.getHierarchyLevel();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		policyEffectDte = model.getPolicyEffectDte();
		contractTypeCode = model.getContractTypeCode();
		commRate = model.getCommRate();
		tblEntryOride = model.getTblEntryOride();
		skipCalcInd = model.getSkipCalcInd();
		planCode = model.getPlanCode();
		policyStatus = model.getPolicyStatus();
		issueState = model.getIssueState();
		residentState = model.getResidentState();
		defaultServicingAgent = model.getDefaultServicingAgent();
		defaultServicingAgentId = model.getDefaultServicingAgentId();
		productGrouping = model.getProductGrouping();
		productLine = model.getProductLine();
		validationInd = model.getValidationInd();
		producerType = model.getProducerType();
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
	 *	@return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
	public String getPolicyNumber()
	{
		return this.policyNumber;
	}	
	
	/**
	 *  Sets a new value to the producerGrpCode property.  
	 *  @param value New value for producerGrpCode property.
	 *  @see #getProducerGrpCode
	 */
	public void setProducerGrpCode(String value)
	{
		this.producerGrpCode = value;
	}
	
	/**
	 *  Returns the current value of the producerGrpCode property.
	 *  @return The value of the producerGrpCode property.
	 *  @see #setProducerGrpCode
	 */
	public String getProducerGrpCode()
	{
		return this.producerGrpCode;
	}
	
	/**
	 *  Sets a new value to the lvl1AgentRoleCd property.
	 *	@param value New value for lvl1AgentRoleCd property.
	 *  @see #getLvl1AgentRoleCd
	 */
	public void setLvl1AgentRoleCd(String value)
	{
		this.lvl1AgentRoleCd = value;
	}

	/**
	 *  Returns the current value of the lvl1AgentRoleCd property.
	 *	@return The value of the lvl1AgentRoleCd property.
	 *  @see #setLvl1AgentRoleCd
	 */
	public String getLvl1AgentRoleCd()
	{
		return this.lvl1AgentRoleCd;
	}	
	
	/**
	 *  Sets a new value to the level1AgentId property.
	 *	@param value New value for level1AgentId property.
	 *  @see #getLevel1AgentId
	 */
	public void setLevel1AgentId(String value)
	{
		this.level1AgentId = value;
	}

	/**
	 *  Returns the current value of the level1AgentId property.
	 *	@return The value of the level1AgentId property.
	 *  @see #setLevel1AgentId
	 */
	public String getLevel1AgentId()
	{
		return this.level1AgentId;
	}	
	
	/**
	 *  Sets a new value to the level1AgentPro property.
	 *	@param value New value for level1AgentPro property.
	 *  @see #getLevel1AgentPro
	 */
	public void setLevel1AgentPro(String value)
	{
		this.level1AgentPro = value;
	}

	/**
	 *  Returns the current value of the level1AgentPro property.
	 *	@return The value of the level1AgentPro property.
	 *  @see #setLevel1AgentPro
	 */
	public String getLevel1AgentPro()
	{
		return this.level1AgentPro;
	}	
	
	/**
	 *  Sets a new value to the terminationDte property.
	 *	@param value New value for terminationDte property.
	 *  @see #getTerminationDte
	 */
	public void setTerminationDte(Date value)
	{
		this.terminationDte = value;
	}

	/**
	 *  Returns the current value of the terminationDte property.
	 *	@return The value of the terminationDte property.
	 *  @see #setTerminationDte
	 */
	public Date getTerminationDte()
	{
		return this.terminationDte;
	}	
	
	/**
	 *  Sets a new value to the hierarchyLevel property.
	 *	@param value New value for hierarchyLevel property.
	 *  @see #getHierarchyLevel
	 */
	public void setHierarchyLevel(String value)
	{
		this.hierarchyLevel = value;
	}

	/**
	 *  Returns the current value of the hierarchyLevel property.
	 *	@return The value of the hierarchyLevel property.
	 *  @see #setHierarchyLevel
	 */
	public String getHierarchyLevel()
	{
		return this.hierarchyLevel;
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
	 *  Sets a new value to the policyEffectDte property.
	 *	@param value New value for policyEffectDte property.
	 *  @see #getPolicyEffectDte
	 */
	public void setPolicyEffectDte(Date value)
	{
		this.policyEffectDte = value;
	}

	/**
	 *  Returns the current value of the policyEffectDte property.
	 *	@return The value of the policyEffectDte property.
	 *  @see #setPolicyEffectDte
	 */
	public Date getPolicyEffectDte()
	{
		return this.policyEffectDte;
	}	
	
	/**
	 *  Sets a new value to the contractTypeCode property.
	 *	@param value New value for contractTypeCode property.
	 *  @see #getContractTypeCode
	 */
	public void setContractTypeCode(String value)
	{
		this.contractTypeCode = value;
	}

	/**
	 *  Returns the current value of the contractTypeCode property.
	 *	@return The value of the contractTypeCode property.
	 *  @see #setContractTypeCode
	 */
	public String getContractTypeCode()
	{
		return this.contractTypeCode;
	}	
	
	/**
	 *  Sets a new value to the commRate property.
	 *	@param value New value for commRate property.
	 *  @see #getCommRate
	 */
	public void setCommRate(String value)
	{
		this.commRate = value;
	}

	/**
	 *  Returns the current value of the commRate property.
	 *	@return The value of the commRate property.
	 *  @see #setCommRate
	 */
	public String getCommRate()
	{
		return this.commRate;
	}	
	
	/**
	 *  Sets a new value to the tblEntryOride property.
	 *	@param value New value for tblEntryOride property.
	 *  @see #getTblEntryOride
	 */
	public void setTblEntryOride(String value)
	{
		this.tblEntryOride = value;
	}

	/**
	 *  Returns the current value of the tblEntryOride property.
	 *	@return The value of the tblEntryOride property.
	 *  @see #setTblEntryOride
	 */
	public String getTblEntryOride()
	{
		return this.tblEntryOride;
	}	
	
	
	/**
	 *  Sets a new value to the skipCalcInd property.
	 *	@param value New value for skipCalcInd property.
	 *  @see #getSkipCalcInd
	 */
	public void setSkipCalcInd(String value)
	{
		this.skipCalcInd = value;
	}

	/**
	 *  Returns the current value of the skipCalcInd property.
	 *	@return The value of the skipCalcInd property.
	 *  @see #setSkipCalcInd
	 */
	public String getSkipCalcInd()
	{
		return this.skipCalcInd;
	}	
	
	/**
	 *  Sets a new value to the planCode property.  
	 *  @param value New value for planCode property.
	 *  @see #getPlanCode
	 */
	public void setPlanCode(String value)
	{
		this.planCode = value;
	}
	
	/**
	 *  Returns the current value of the planCode property.
	 *  @return The value of the planCode property.
	 *  @see #setPlanCode
	 */
	public String getPlanCode()
	{
		return this.planCode;
	}
	
	/**
	 *  Sets a new value to the policyStatus property.  
	 *  @param value New value for policyStatus property.
	 *  @see #getPolicyStatus
	 */
	public void setPolicyStatus(String value)
	{
		this.policyStatus = value;
	}
	
	/**
	 *  Returns the current value of the policyStatus property.
	 *  @return The value of the policyStatus property.
	 *  @see #setPolicyStatus
	 */
	public String getPolicyStatus()
	{
		return this.policyStatus;
	}
	
	/**
	 *  Sets a new value to the issueState property.  
	 *  @param value New value for issueState property.
	 *  @see #getIssueState
	 */
	public void setIssueState(String value)
	{
		this.issueState = value;
	}
	
	/**
	 *  Returns the current value of the issueState property.
	 *  @return The value of the issueState property.
	 *  @see #setIssueState
	 */
	public String getIssueState()
	{
		return this.issueState;
	}
	
	/**
	 *  Sets a new value to the residentState property.  
	 *  @param value New value for residentState property.
	 *  @see #getResidentState
	 */
	public void setResidentState(String value)
	{
		this.residentState = value;
	}
	
	/**
	 *  Returns the current value of the residentState property.
	 *  @return The value of the residentState property.
	 *  @see #setResidentState
	 */
	public String getResidentState()
	{
		return this.residentState;
	}
	
	/**
	 *  Sets a new value to the defaultServicingAgentId property.  
	 *  @param value New value for defaultServicingAgentId property.
	 *  @see #getDefaultServicingAgent
	 */
	public void setDefaultServicingAgentId(String value)
	{
		this.defaultServicingAgentId = value;
	}
	
	/**
	 *  Returns the current value of the defaultServicingAgentId property.
	 *  @return The value of the defaultServicingAgentId property.
	 *  @see #setDefaultServicingAgent
	 */
	public String getDefaultServicingAgentId()
	{
		return this.defaultServicingAgentId;
	}
	
	/**
	 *  Sets a new value to the defaultServicingAgent property.  
	 *  @param value New value for defaultServicingAgent property.
	 *  @see #getDefaultServicingAgent
	 */
	public void setDefaultServicingAgent(String value)
	{
		this.defaultServicingAgent = value;
	}
	
	/**
	 *  Returns the current value of the defaultServicingAgent property.
	 *  @return The value of the defaultServicingAgent property.
	 *  @see #setDefaultServicingAgent
	 */
	public String getDefaultServicingAgent()
	{
		return this.defaultServicingAgent;
	}
	
	
	/**
	 *  Sets a new value to the productGrouping property.  
	 *  @param value New value for productGrouping property.
	 *  @see #getProductGrouping
	 */
	public void setProductGrouping(String value)
	{
		this.productGrouping = value;
	}
	
	/**
	 *  Returns the current value of the productGrouping property.
	 *  @return The value of the productGrouping property.
	 *  @see #setProductGrouping
	 */
	public String getProductGrouping()
	{
		return this.productGrouping;
	}
	
	/**
	 *  Sets a new value to the productLine property.  
	 *  @param value New value for productLine property.
	 *  @see #getProductLine
	 */
	public void setProductLine(String value)
	{
		this.productLine = value;
	}
	
	/**
	 *  Returns the current value of the productLine property.
	 *  @return The value of the productLine property.
	 *  @see #setProductLine
	 */
	public String getProductLine()
	{
		return this.productLine;
	}
	
	/**
	 *  Sets a new value to the validationInd property.
	 *	@param value New value for validationInd property.
	 *  @see #getValidationInd
	 */
	public void setValidationInd(String value)
	{
		this.validationInd = value;
	}

	/**
	 *  Returns the current value of the validationInd property.
	 *	@return The value of the validationInd property.
	 *  @see #setValidationInd
	 */
	public String getValidationInd()
	{
		return this.validationInd;
	}	
	
	/**
	 *  Sets a new value to the producerType property.  
	 *  @param value New value for producerType property.
	 *  @see #getProducerType
	 */
	public void setProducerType(String value)
	{
		this.producerType = value;
	}
	
	/**
	 *  Returns the current value of the producerType property.
	 *  @return The value of the producerType property.
	 *  @see #setProducerType
	 */
	public String getProducerType()
	{
		return this.producerType;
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
        buf.append("\nproducerGrpCode: ");
        buf.append(producerGrpCode);
		buf.append("\nlvl1AgentRoleCd: ");
        buf.append(lvl1AgentRoleCd);
		buf.append("\nlevel1AgentId: ");
        buf.append(level1AgentId);
		buf.append("\nlevel1AgentPro: ");
        buf.append(level1AgentPro);
		buf.append("\nterminationDte: ");
        buf.append(terminationDte);
		buf.append("\nhierarchyLevel: ");
        buf.append(hierarchyLevel);
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\nagentProfile: ");
        buf.append(agentProfile);
		buf.append("\npolicyEffectDte: ");
        buf.append(policyEffectDte);
		buf.append("\ncontractTypeCode: ");
        buf.append(contractTypeCode);
		buf.append("\ncommRate: ");
        buf.append(commRate);
		buf.append("\ntblEntryOride: ");
        buf.append(tblEntryOride);
		buf.append("\nskipCalcInd: ");
        buf.append(skipCalcInd);
        buf.append("\nplanCode: ");
        buf.append(planCode);
        buf.append("\npolicyStatus: ");
        buf.append(policyStatus);
        buf.append("\nissueState: ");
        buf.append(issueState);
        buf.append("\nresidentState: ");
        buf.append(residentState);
        buf.append("\ndefaultServicingAgentId: ");
        buf.append(defaultServicingAgentId);
        buf.append("\ndefaultServicingAgent: ");
        buf.append(defaultServicingAgent);
        buf.append("\nproductGrouping: ");
        buf.append(productGrouping);
        buf.append("\nproductLine: ");
        buf.append(productLine);
        buf.append("\nvalidationInd: ");
        buf.append(validationInd);
        buf.append("\nproducerType: ");
        buf.append(producerType);
        return buf.toString();
    }
}
