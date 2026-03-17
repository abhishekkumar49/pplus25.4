package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199, PPLUS-2504 */

/**
   Data transfer class that represents data in the TOBHO table.
**/
@Alias("TOBHO")
public class TobhoModelImpl 
	extends BusinessRuleModelImpl
	implements TobhoModel
{

	private String companyCode;
	private String statCompanyCode;
	private String issueState;
	private String variationCode1;
	private String variationCode2;
	private String planCode;
	private String businessEvent;
	private String initialPaidInd;
	private String hierLevel;
	private String roleCode;
	private String payNameType;
	private Date effectiveDate;
	private String issueStateVr;
	private String residentStateVr;
	private String appSignStateVr;
	private String polDelStateVr;
	private String rsdntCountyVr;
	private String nonRsdntCtyVr;
	private String trainingVr;
	private String finraVr;
	private String amlVr;
	private String genProdTrngVr;
	private String nationalRegLic;
	private String nationalRegGpt;

	/**
	   Creates a new TobhoModelImpl object.
	**/
	public TobhoModelImpl()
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
	   Creates a new TobhoModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public TobhoModelImpl(TobhoModel model)
	{
		companyCode = model.getCompanyCode();
		statCompanyCode = model.getStatCompanyCode();
		issueState = model.getIssueState();
		variationCode1 = model.getVariationCode1();
		variationCode2 = model.getVariationCode2();
		planCode = model.getPlanCode();
		businessEvent = model.getBusinessEvent();
		initialPaidInd = model.getInitialPaidInd();
		hierLevel = model.getHierLevel();
		roleCode = model.getRoleCode();
		payNameType = model.getPayNameType();
		effectiveDate = model.getEffectiveDate();
		issueStateVr = model.getIssueStateVr();
		residentStateVr = model.getResidentStateVr();
		appSignStateVr = model.getAppSignStateVr();
		polDelStateVr = model.getPolDelStateVr();
		rsdntCountyVr = model.getRsdntCountyVr();
		nonRsdntCtyVr = model.getNonRsdntCtyVr();
		trainingVr = model.getTrainingVr();
		finraVr = model.getFinraVr();
		amlVr = model.getAmlVr();
		genProdTrngVr = model.getGenProdTrngVr();
		nationalRegLic = model.getNationalRegLic();
		nationalRegGpt = model.getNationalRegGpt();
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
	 *  Sets a new value to the statCompanyCode property.
	 *	@param value New value for statCompanyCode property.
	 *  @see #getStatCompanyCode
	 */
	public void setStatCompanyCode(String value)
	{
		this.statCompanyCode = value;
	}

	/**
	 *  Returns the current value of the statCompanyCode property.
#renderdoc($columnData)
	 *	@return The value of the statCompanyCode property.
	 *  @see #setStatCompanyCode
	 */
	public String getStatCompanyCode()
	{
		return this.statCompanyCode;
	}	
	
	/**
	 *  Sets a new value to the issueState property.
	 *	@param value New value for issueState property.
	 *  @see #getIssueState
	 */
	public void setIssueState(String value)
	{
		this.issueState = value;
	}

	/**
	 *  Returns the current value of the issueState property.
#renderdoc($columnData)
	 *	@return The value of the issueState property.
	 *  @see #setIssueState
	 */
	public String getIssueState()
	{
		return this.issueState;
	}	
	
	/**
	 *  Sets a new value to the variationCode1 property.
	 *	@param value New value for variationCode1 property.
	 *  @see #getVariationCode1
	 */
	public void setVariationCode1(String value)
	{
		this.variationCode1 = value;
	}

	/**
	 *  Returns the current value of the variationCode1 property.
#renderdoc($columnData)
	 *	@return The value of the variationCode1 property.
	 *  @see #setVariationCode1
	 */
	public String getVariationCode1()
	{
		return this.variationCode1;
	}	
	
	/**
	 *  Sets a new value to the variationCode2 property.
	 *	@param value New value for variationCode2 property.
	 *  @see #getVariationCode2
	 */
	public void setVariationCode2(String value)
	{
		this.variationCode2 = value;
	}

	/**
	 *  Returns the current value of the variationCode2 property.
#renderdoc($columnData)
	 *	@return The value of the variationCode2 property.
	 *  @see #setVariationCode2
	 */
	public String getVariationCode2()
	{
		return this.variationCode2;
	}	
	
	/**
	 *  Sets a new value to the planCode property.
	 *	@param value New value for planCode property.
	 *  @see #getPlanCode
	 */
	public void setPlanCode(String value)
	{
		this.planCode = value;
	}

	/**
	 *  Returns the current value of the planCode property.
#renderdoc($columnData)
	 *	@return The value of the planCode property.
	 *  @see #setPlanCode
	 */
	public String getPlanCode()
	{
		return this.planCode;
	}	
	
	/**
	 *  Sets a new value to the businessEvent property.
	 *	@param value New value for businessEvent property.
	 *  @see #getBusinessEvent
	 */
	public void setBusinessEvent(String value)
	{
		this.businessEvent = value;
	}

	/**
	 *  Returns the current value of the businessEvent property.
#renderdoc($columnData)
	 *	@return The value of the businessEvent property.
	 *  @see #setBusinessEvent
	 */
	public String getBusinessEvent()
	{
		return this.businessEvent;
	}	
	
	/**
	 *  Sets a new value to the initialPaidInd property.
	 *	@param value New value for initialPaidInd property.
	 *  @see #getInitialPaidInd
	 */
	public void setInitialPaidInd(String value)
	{
		this.initialPaidInd = value;
	}

	/**
	 *  Returns the current value of the initialPaidInd property.
#renderdoc($columnData)
	 *	@return The value of the initialPaidInd property.
	 *  @see #setInitialPaidInd
	 */
	public String getInitialPaidInd()
	{
		return this.initialPaidInd;
	}	
	
	/**
	 *  Sets a new value to the hierLevel property.
	 *	@param value New value for hierLevel property.
	 *  @see #getHierLevel
	 */
	public void setHierLevel(String value)
	{
		this.hierLevel = value;
	}

	/**
	 *  Returns the current value of the hierLevel property.
#renderdoc($columnData)
	 *	@return The value of the hierLevel property.
	 *  @see #setHierLevel
	 */
	public String getHierLevel()
	{
		return this.hierLevel;
	}	
	
	/**
	 *  Sets a new value to the roleCode property.
	 *	@param value New value for roleCode property.
	 *  @see #getRoleCode
	 */
	public void setRoleCode(String value)
	{
		this.roleCode = value;
	}

	/**
	 *  Returns the current value of the roleCode property.
#renderdoc($columnData)
	 *	@return The value of the roleCode property.
	 *  @see #setRoleCode
	 */
	public String getRoleCode()
	{
		return this.roleCode;
	}	
	
	/**
	 *  Sets a new value to the payNameType property.
	 *	@param value New value for payNameType property.
	 *  @see #getPayNameType
	 */
	public void setPayNameType(String value)
	{
		this.payNameType = value;
	}

	/**
	 *  Returns the current value of the payNameType property.
#renderdoc($columnData)
	 *	@return The value of the payNameType property.
	 *  @see #setPayNameType
	 */
	public String getPayNameType()
	{
		return this.payNameType;
	}	
	
	/**
	 *  Sets a new value to the effectiveDate property.
	 *	@param value New value for effectiveDate property.
	 *  @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value)
	{
		this.effectiveDate = value;
	}

	/**
	 *  Returns the current value of the effectiveDate property.
#renderdoc($columnData)
	 *	@return The value of the effectiveDate property.
	 *  @see #setEffectiveDate
	 */
	public Date getEffectiveDate()
	{
		return this.effectiveDate;
	}	
	
	/**
	 *  Sets a new value to the issueStateVr property.
	 *	@param value New value for issueStateVr property.
	 *  @see #getIssueStateVr
	 */
	public void setIssueStateVr(String value)
	{
		this.issueStateVr = value;
	}

	/**
	 *  Returns the current value of the issueStateVr property.
#renderdoc($columnData)
	 *	@return The value of the issueStateVr property.
	 *  @see #setIssueStateVr
	 */
	public String getIssueStateVr()
	{
		return this.issueStateVr;
	}	
	
	/**
	 *  Sets a new value to the residentStateVr property.
	 *	@param value New value for residentStateVr property.
	 *  @see #getResidentStateVr
	 */
	public void setResidentStateVr(String value)
	{
		this.residentStateVr = value;
	}

	/**
	 *  Returns the current value of the residentStateVr property.
#renderdoc($columnData)
	 *	@return The value of the residentStateVr property.
	 *  @see #setResidentStateVr
	 */
	public String getResidentStateVr()
	{
		return this.residentStateVr;
	}	
	
	/**
	 *  Sets a new value to the appSignStateVr property.
	 *	@param value New value for appSignStateVr property.
	 *  @see #getAppSignStateVr
	 */
	public void setAppSignStateVr(String value)
	{
		this.appSignStateVr = value;
	}

	/**
	 *  Returns the current value of the appSignStateVr property.
#renderdoc($columnData)
	 *	@return The value of the appSignStateVr property.
	 *  @see #setAppSignStateVr
	 */
	public String getAppSignStateVr()
	{
		return this.appSignStateVr;
	}	
	
	/**
	 *  Sets a new value to the polDelStateVr property.
	 *	@param value New value for polDelStateVr property.
	 *  @see #getPolDelStateVr
	 */
	public void setPolDelStateVr(String value)
	{
		this.polDelStateVr = value;
	}

	/**
	 *  Returns the current value of the polDelStateVr property.
#renderdoc($columnData)
	 *	@return The value of the polDelStateVr property.
	 *  @see #setPolDelStateVr
	 */
	public String getPolDelStateVr()
	{
		return this.polDelStateVr;
	}	
	
	/**
	 *  Sets a new value to the rsdntCountyVr property.
	 *	@param value New value for rsdntCountyVr property.
	 *  @see #getRsdntCountyVr
	 */
	public void setRsdntCountyVr(String value)
	{
		this.rsdntCountyVr = value;
	}

	/**
	 *  Returns the current value of the rsdntCountyVr property.
#renderdoc($columnData)
	 *	@return The value of the rsdntCountyVr property.
	 *  @see #setRsdntCountyVr
	 */
	public String getRsdntCountyVr()
	{
		return this.rsdntCountyVr;
	}	
	
	/**
	 *  Sets a new value to the nonRsdntCtyVr property.
	 *	@param value New value for nonRsdntCtyVr property.
	 *  @see #getNonRsdntCtyVr
	 */
	public void setNonRsdntCtyVr(String value)
	{
		this.nonRsdntCtyVr = value;
	}

	/**
	 *  Returns the current value of the nonRsdntCtyVr property.
#renderdoc($columnData)
	 *	@return The value of the nonRsdntCtyVr property.
	 *  @see #setNonRsdntCtyVr
	 */
	public String getNonRsdntCtyVr()
	{
		return this.nonRsdntCtyVr;
	}	
	
	/**
	 *  Sets a new value to the trainingVr property.
	 *	@param value New value for trainingVr property.
	 *  @see #getTrainingVr
	 */
	public void setTrainingVr(String value)
	{
		this.trainingVr = value;
	}

	/**
	 *  Returns the current value of the trainingVr property.
#renderdoc($columnData)
	 *	@return The value of the trainingVr property.
	 *  @see #setTrainingVr
	 */
	public String getTrainingVr()
	{
		return this.trainingVr;
	}	
	
	/**
	 *  Sets a new value to the finraVr property.
	 *	@param value New value for finraVr property.
	 *  @see #getFinraVr
	 */
	public void setFinraVr(String value)
	{
		this.finraVr = value;
	}

	/**
	 *  Returns the current value of the finraVr property.
#renderdoc($columnData)
	 *	@return The value of the finraVr property.
	 *  @see #setFinraVr
	 */
	public String getFinraVr()
	{
		return this.finraVr;
	}	
	
	/**
	 *  Sets a new value to the amlVr property.  
	 *  @param value New value for amlVr property.
	 *  @see #getAmlVr
	 */
	public void setAmlVr(String value)
	{
		this.amlVr = value;
	}
	
	/**
	 *  Returns the current value of the amlVr property.
	 *  @return The value of the amlVr property.
	 *  @see #setAmlVr
	 */
	@MetaData (size=1)	
	public String getAmlVr()
	{
		return this.amlVr;
	}
	
	/**
	 *  Sets a new value to the genProdTrngVr property.  
	 *  @param value New value for genProdTrngVr property.
	 *  @see #getGenProdTrngVr
	 */
	public void setGenProdTrngVr(String value)
	{
		this.genProdTrngVr = value;
	}
	
	/**
	 *  Returns the current value of the genProdTrngVr property.
	 *  @return The value of the genProdTrngVr property.
	 *  @see #setGenProdTrngVr
	 */
	@MetaData (size=1)	
	public String getGenProdTrngVr()
	{
		return this.genProdTrngVr;
	}
	
	/**
	 *  Sets a new value to the nationalRegLic property.  
	 *  @param value New value for nationalRegLic property.
	 *  @see #getNationalRegLic
	 */
	public void setNationalRegLic(String value)
	{
		this.nationalRegLic = value;
	}
	
	/**
	 *  Returns the current value of the nationalRegLic property.
	 *  @return The value of the nationalRegLic property.
	 *  @see #setNationalRegLic
	 */
	@MetaData (size=6)	
	public String getNationalRegLic()
	{
		return this.nationalRegLic;
	}
	
	/**
	 *  Sets a new value to the nationalRegGpt property.  
	 *  @param value New value for nationalRegGpt property.
	 *  @see #getNationalRegGpt
	 */
	public void setNationalRegGpt(String value)
	{
		this.nationalRegGpt = value;
	}
	
	/**
	 *  Returns the current value of the nationalRegGpt property.
	 *  @return The value of the nationalRegGpt property.
	 *  @see #setNationalRegGpt
	 */
	@MetaData (size=6)	
	public String getNationalRegGpt()
	{
		return this.nationalRegGpt;
	}
	
	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nstatCompanyCode: ");
        buf.append(statCompanyCode);
		buf.append("\nissueState: ");
        buf.append(issueState);
		buf.append("\nvariationCode1: ");
        buf.append(variationCode1);
		buf.append("\nvariationCode2: ");
        buf.append(variationCode2);
		buf.append("\nplanCode: ");
        buf.append(planCode);
		buf.append("\nbusinessEvent: ");
        buf.append(businessEvent);
		buf.append("\ninitialPaidInd: ");
        buf.append(initialPaidInd);
		buf.append("\nhierLevel: ");
        buf.append(hierLevel);
		buf.append("\nroleCode: ");
        buf.append(roleCode);
		buf.append("\npayNameType: ");
        buf.append(payNameType);
		buf.append("\neffectiveDate: ");
        buf.append(effectiveDate);
		buf.append("\nissueStateVr: ");
        buf.append(issueStateVr);
		buf.append("\nresidentStateVr: ");
        buf.append(residentStateVr);
		buf.append("\nappSignStateVr: ");
        buf.append(appSignStateVr);
		buf.append("\npolDelStateVr: ");
        buf.append(polDelStateVr);
		buf.append("\nrsdntCountyVr: ");
        buf.append(rsdntCountyVr);
		buf.append("\nnonRsdntCtyVr: ");
        buf.append(nonRsdntCtyVr);
		buf.append("\ntrainingVr: ");
        buf.append(trainingVr);
		buf.append("\nfinraVr: ");
        buf.append(finraVr);
        buf.append("\namlVr: ");
        buf.append(amlVr);
        buf.append("\ngenProdTrngVr: ");
        buf.append(genProdTrngVr);
        buf.append("\nnationalRegLic: ");
        buf.append(nationalRegLic);
        buf.append("\nnationalRegGpt: ");
        buf.append(nationalRegGpt);
        return buf.toString();
    }

}
