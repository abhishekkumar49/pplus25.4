package com.csc.fsg.life.webapp.pplus.producer;

import java.util.*;
import java.text.DecimalFormat;
import jakarta.faces.component.*;
import jakarta.faces.component.html.*;
import jakarta.faces.event.*;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.model.*;

// logging
import org.apache.commons.logging.Log; 
import org.apache.commons.logging.LogFactory;

// security
import com.csc.fsg.life.security.authorization.permissions.*;
import com.csc.fsg.life.security.authorization.resourceidentity.*;
import com.csc.fsg.life.webapp.security.authorization.AuthorizationLevel;

// utilities
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.csc.fsg.life.webapp.util.SortHelper;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.webapp.pplus.common.*;

// business objects
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAgentPlan;
import com.csc.fsg.life.pplus.arch.bo.IdChange;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerInqChgDelService;

/**
 * Basic backing bean for the ProducerInqChgDel event.
 */
@SuppressWarnings("unused")
public class ProducerInqChgDelBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerInqChgDel";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** AgentPersonal Business Object. */
	protected AgentPersonal agentPersonal;
	
	/** IdChange Business Object. */
	protected IdChange idChange;
	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property statusMessage. */
	protected String statusMessage;

	
	/** Presentation only field for property isReadOnly. */
	protected String isReadOnly;

	
	/** Presentation only field for property payInfoFlag. */
	protected String payInfoFlag;

	
	/** Presentation only field for property idChangeDisplay. */
	protected boolean idChangeDisplay;

	
	/** Presentation only field for property changeType. */
	protected String changeType;

	
	/** Presentation only field for property taxIdAgentId. */
	protected String taxIdAgentId;

	
	/** Presentation only field for property commOptionsDisplayMode. */
	protected String commOptionsDisplayMode;

	
	/** Presentation only field for property planCode. */
	protected String planCode;

	
	/** Presentation only field for property commissionOptInd1. */
	protected boolean commissionOptInd1;

	
	/** Presentation only field for property commissionOptInd2. */
	protected boolean commissionOptInd2;

	
	/** Presentation only field for property commissionOptInd3. */
	protected boolean commissionOptInd3;

	
	/** Presentation only field for property commissionOptInd4. */
	protected boolean commissionOptInd4;

	
	/** Presentation only field for property commissionOptInd5. */
	protected boolean commissionOptInd5;

	
	/** Presentation only field for property commissionOptInd6. */
	protected boolean commissionOptInd6;

	
	/** Presentation only field for property ssnVerifyInd. */
	protected boolean ssnVerifyInd;

	
	/** Presentation only field for property nationalProdNo. */
	protected String nationalProdNo;

	
	/** Presentation only field for property agentIdentifyNum. */
	protected String agentIdentifyNum;

	
	/** Presentation only field for property entityId. */
	protected String entityId;

	
	/** Presentation only field for property sexCode. */
	protected String sexCode;

	
	/** Presentation only field for property salesForceId. */
	protected String salesForceId;

	
	/** Presentation only field for property templateId. */
	protected String templateId;

	
	/** Presentation only field for property mprPodEligibility. */
	protected boolean mprPodEligibility;

	
	/** Presentation only field for property podExclusion. */
	protected boolean podExclusion;

	
	/** Presentation only field for property netCommissionInd. */
	protected boolean netCommissionInd;

	
	/** Presentation only field for property employeeInd. */
	protected boolean employeeInd;

	
	/** Presentation only field for property payeeInd. */
	protected String payeeInd;

	

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();
		submitAuthority = checkAuthority();
		
		agentPersonal = (AgentPersonal)initObject(agentPersonal, AgentPersonal.class);
		idChange = (IdChange)initObject(idChange, IdChange.class);

		
		// Presentation only default values
		planCode = SelectHelper.getDefaultValue(getUserContext(), "PlanCode");
		sexCode = SelectHelper.getDefaultValue(getUserContext(), "SexCode");
		setInitialized(true);	
	}

	/**
	 * Gets the ProducerInqChgDelService business service.
	 * @return The service.
	 */
	public ProducerInqChgDelService getProducerInqChgDelService() {
		return (ProducerInqChgDelService)getService("producerInqChgDelService");
	}

	/**
	 * Returns the AgentPersonal business object.
	 * @return the AgentPersonal business object.
	 * @see #setAgentPersonal
	 */
	public AgentPersonal getAgentPersonal() {
		return agentPersonal;
	}
	
	/**
	 * Sets the AgentPersonal business object.
	 * @param agentPersonal the new value for the AgentPersonal business object.
	 * @see #getAgentPersonal
	 */
	public void setAgentPersonal(AgentPersonal agentPersonal) {
		this.agentPersonal = agentPersonal;
	}

	/**
	 * Returns the IdChange business object.
	 * @return the IdChange business object.
	 * @see #setIdChange
	 */
	public IdChange getIdChange() {
		return idChange;
	}
	
	/**
	 * Sets the IdChange business object.
	 * @param idChange the new value for the IdChange business object.
	 * @see #getIdChange
	 */
	public void setIdChange(IdChange idChange) {
		this.idChange = idChange;
	}

	/**
	 * Returns the Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Operation presentation only field.
	 * @see #setOperation
	 */
	public String getOperation()
	{
		return operation;
	}
		
	/**
	 * Sets the Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Operation presentation only field.
	 * @see #getOperation
	 */
	public void setOperation(String value) {
		operation = value;
	}

	/**
	 * Returns the StatusMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatusMessage presentation only field.
	 * @see #setStatusMessage
	 */
	public String getStatusMessage()
	{
		return statusMessage;
	}
		
	/**
	 * Sets the StatusMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatusMessage presentation only field.
	 * @see #getStatusMessage
	 */
	public void setStatusMessage(String value) {
		statusMessage = value;
	}

	/**
	 * Returns the IsReadOnly presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsReadOnly presentation only field.
	 * @see #setIsReadOnly
	 */
	public String getIsReadOnly()
	{
		return isReadOnly;
	}
		
	/**
	 * Sets the IsReadOnly presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsReadOnly presentation only field.
	 * @see #getIsReadOnly
	 */
	public void setIsReadOnly(String value) {
		isReadOnly = value;
	}

	/**
	 * Returns the PayInfoFlag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PayInfoFlag presentation only field.
	 * @see #setPayInfoFlag
	 */
	public String getPayInfoFlag()
	{
		return payInfoFlag;
	}
		
	/**
	 * Sets the PayInfoFlag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PayInfoFlag presentation only field.
	 * @see #getPayInfoFlag
	 */
	public void setPayInfoFlag(String value) {
		payInfoFlag = value;
	}

	/**
	 * Returns the IdChangeDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IdChangeDisplay presentation only field.
	 * @see #setIdChangeDisplay
	 */
	public boolean getIdChangeDisplay()
	{
		return idChangeDisplay;
	}
		
	/**
	 * Sets the IdChangeDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IdChangeDisplay presentation only field.
	 * @see #getIdChangeDisplay
	 */
	public void setIdChangeDisplay(boolean value) {
		idChangeDisplay = value;
	}

	/**
	 * Returns the ChangeType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ChangeType presentation only field.
	 * @see #setChangeType
	 */
	public String getChangeType()
	{
		return changeType;
	}
		
	/**
	 * Sets the ChangeType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ChangeType presentation only field.
	 * @see #getChangeType
	 */
	public void setChangeType(String value) {
		changeType = value;
	}

	/**
	 * Returns the TaxIdAgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TaxIdAgentId presentation only field.
	 * @see #setTaxIdAgentId
	 */
	public String getTaxIdAgentId()
	{
		return taxIdAgentId;
	}
		
	/**
	 * Sets the TaxIdAgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TaxIdAgentId presentation only field.
	 * @see #getTaxIdAgentId
	 */
	public void setTaxIdAgentId(String value) {
		taxIdAgentId = value;
	}

	/**
	 * Returns the CommOptionsDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommOptionsDisplayMode presentation only field.
	 * @see #setCommOptionsDisplayMode
	 */
	public String getCommOptionsDisplayMode()
	{
		return commOptionsDisplayMode;
	}
		
	/**
	 * Sets the CommOptionsDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommOptionsDisplayMode presentation only field.
	 * @see #getCommOptionsDisplayMode
	 */
	public void setCommOptionsDisplayMode(String value) {
		commOptionsDisplayMode = value;
	}

	/**
	 * Returns the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanCode presentation only field.
	 * @see #setPlanCode
	 */
	public String getPlanCode()
	{
		return planCode;
	}
		
	/**
	 * Sets the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanCode presentation only field.
	 * @see #getPlanCode
	 */
	public void setPlanCode(String value) {
		planCode = value;
	}

	/**
	 * Returns the CommissionOptInd1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd1 presentation only field.
	 * @see #setCommissionOptInd1
	 */
	public boolean getCommissionOptInd1()
	{
		return commissionOptInd1;
	}
		
	/**
	 * Sets the CommissionOptInd1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd1 presentation only field.
	 * @see #getCommissionOptInd1
	 */
	public void setCommissionOptInd1(boolean value) {
		commissionOptInd1 = value;
	}

	/**
	 * Returns the CommissionOptInd2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd2 presentation only field.
	 * @see #setCommissionOptInd2
	 */
	public boolean getCommissionOptInd2()
	{
		return commissionOptInd2;
	}
		
	/**
	 * Sets the CommissionOptInd2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd2 presentation only field.
	 * @see #getCommissionOptInd2
	 */
	public void setCommissionOptInd2(boolean value) {
		commissionOptInd2 = value;
	}

	/**
	 * Returns the CommissionOptInd3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd3 presentation only field.
	 * @see #setCommissionOptInd3
	 */
	public boolean getCommissionOptInd3()
	{
		return commissionOptInd3;
	}
		
	/**
	 * Sets the CommissionOptInd3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd3 presentation only field.
	 * @see #getCommissionOptInd3
	 */
	public void setCommissionOptInd3(boolean value) {
		commissionOptInd3 = value;
	}

	/**
	 * Returns the CommissionOptInd4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd4 presentation only field.
	 * @see #setCommissionOptInd4
	 */
	public boolean getCommissionOptInd4()
	{
		return commissionOptInd4;
	}
		
	/**
	 * Sets the CommissionOptInd4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd4 presentation only field.
	 * @see #getCommissionOptInd4
	 */
	public void setCommissionOptInd4(boolean value) {
		commissionOptInd4 = value;
	}

	/**
	 * Returns the CommissionOptInd5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd5 presentation only field.
	 * @see #setCommissionOptInd5
	 */
	public boolean getCommissionOptInd5()
	{
		return commissionOptInd5;
	}
		
	/**
	 * Sets the CommissionOptInd5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd5 presentation only field.
	 * @see #getCommissionOptInd5
	 */
	public void setCommissionOptInd5(boolean value) {
		commissionOptInd5 = value;
	}

	/**
	 * Returns the CommissionOptInd6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd6 presentation only field.
	 * @see #setCommissionOptInd6
	 */
	public boolean getCommissionOptInd6()
	{
		return commissionOptInd6;
	}
		
	/**
	 * Sets the CommissionOptInd6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd6 presentation only field.
	 * @see #getCommissionOptInd6
	 */
	public void setCommissionOptInd6(boolean value) {
		commissionOptInd6 = value;
	}

	/**
	 * Returns the SsnVerifyInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SsnVerifyInd presentation only field.
	 * @see #setSsnVerifyInd
	 */
	public boolean getSsnVerifyInd()
	{
		return ssnVerifyInd;
	}
		
	/**
	 * Sets the SsnVerifyInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SsnVerifyInd presentation only field.
	 * @see #getSsnVerifyInd
	 */
	public void setSsnVerifyInd(boolean value) {
		ssnVerifyInd = value;
	}

	/**
	 * Returns the NationalProdNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NationalProdNo presentation only field.
	 * @see #setNationalProdNo
	 */
	public String getNationalProdNo()
	{
		return nationalProdNo;
	}
		
	/**
	 * Sets the NationalProdNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NationalProdNo presentation only field.
	 * @see #getNationalProdNo
	 */
	public void setNationalProdNo(String value) {
		nationalProdNo = value;
	}

	/**
	 * Returns the AgentIdentifyNum presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentIdentifyNum presentation only field.
	 * @see #setAgentIdentifyNum
	 */
	public String getAgentIdentifyNum()
	{
		return agentIdentifyNum;
	}
		
	/**
	 * Sets the AgentIdentifyNum presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentIdentifyNum presentation only field.
	 * @see #getAgentIdentifyNum
	 */
	public void setAgentIdentifyNum(String value) {
		agentIdentifyNum = value;
	}

	/**
	 * Returns the EntityId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EntityId presentation only field.
	 * @see #setEntityId
	 */
	public String getEntityId()
	{
		return entityId;
	}
		
	/**
	 * Sets the EntityId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EntityId presentation only field.
	 * @see #getEntityId
	 */
	public void setEntityId(String value) {
		entityId = value;
	}

	/**
	 * Returns the SexCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SexCode presentation only field.
	 * @see #setSexCode
	 */
	public String getSexCode()
	{
		return sexCode;
	}
		
	/**
	 * Sets the SexCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SexCode presentation only field.
	 * @see #getSexCode
	 */
	public void setSexCode(String value) {
		sexCode = value;
	}

	/**
	 * Returns the SalesForceId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SalesForceId presentation only field.
	 * @see #setSalesForceId
	 */
	public String getSalesForceId()
	{
		return salesForceId;
	}
		
	/**
	 * Sets the SalesForceId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SalesForceId presentation only field.
	 * @see #getSalesForceId
	 */
	public void setSalesForceId(String value) {
		salesForceId = value;
	}

	/**
	 * Returns the TemplateId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TemplateId presentation only field.
	 * @see #setTemplateId
	 */
	public String getTemplateId()
	{
		return templateId;
	}
		
	/**
	 * Sets the TemplateId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TemplateId presentation only field.
	 * @see #getTemplateId
	 */
	public void setTemplateId(String value) {
		templateId = value;
	}

	/**
	 * Returns the MprPodEligibility presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MprPodEligibility presentation only field.
	 * @see #setMprPodEligibility
	 */
	public boolean getMprPodEligibility()
	{
		return mprPodEligibility;
	}
		
	/**
	 * Sets the MprPodEligibility presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MprPodEligibility presentation only field.
	 * @see #getMprPodEligibility
	 */
	public void setMprPodEligibility(boolean value) {
		mprPodEligibility = value;
	}

	/**
	 * Returns the PodExclusion presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PodExclusion presentation only field.
	 * @see #setPodExclusion
	 */
	public boolean getPodExclusion()
	{
		return podExclusion;
	}
		
	/**
	 * Sets the PodExclusion presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PodExclusion presentation only field.
	 * @see #getPodExclusion
	 */
	public void setPodExclusion(boolean value) {
		podExclusion = value;
	}

	/**
	 * Returns the NetCommissionInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NetCommissionInd presentation only field.
	 * @see #setNetCommissionInd
	 */
	public boolean getNetCommissionInd()
	{
		return netCommissionInd;
	}
		
	/**
	 * Sets the NetCommissionInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NetCommissionInd presentation only field.
	 * @see #getNetCommissionInd
	 */
	public void setNetCommissionInd(boolean value) {
		netCommissionInd = value;
	}

	/**
	 * Returns the EmployeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EmployeeInd presentation only field.
	 * @see #setEmployeeInd
	 */
	public boolean getEmployeeInd()
	{
		return employeeInd;
	}
		
	/**
	 * Sets the EmployeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EmployeeInd presentation only field.
	 * @see #getEmployeeInd
	 */
	public void setEmployeeInd(boolean value) {
		employeeInd = value;
	}

	/**
	 * Returns the PayeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PayeeInd presentation only field.
	 * @see #setPayeeInd
	 */
	public String getPayeeInd()
	{
		return payeeInd;
	}
		
	/**
	 * Sets the PayeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PayeeInd presentation only field.
	 * @see #getPayeeInd
	 */
	public void setPayeeInd(String value) {
		payeeInd = value;
	}



    /**
	 * Returns the JSF UI component for the AgentPersonalAgentPlan table.
	 * @return the JSF UI component for the AgentPersonalAgentPlan table.
	 */
	public CustomHtmlDataTable getAgentPersonalAgentPlanTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AgentPersonalAgentPlan"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAgentPersonalAgentPlanColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for agentPersonalAgentPlan table.
	 */
	private String agentPersonalAgentPlanSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentPersonalAgentPlan table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentPersonalAgentPlanSelectedRows
	 */
		public String getAgentPersonalAgentPlanSelectedRows() {
		return agentPersonalAgentPlanSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentPersonalAgentPlanClearSelectedRows(ActionEvent e) {
		//agentPersonalAgentPlanSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentPersonalAgentPlan table. 
	 * @param value the new selected rows.
	 * @see #getAgentPersonalAgentPlanSelectedRows
	 */
	public void setAgentPersonalAgentPlanSelectedRows(String value) {
		agentPersonalAgentPlanSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentPersonalAgentPlan.
	 * @return the selected object from table agentPersonalAgentPlan.
	 */
	protected AgentPersonalAgentPlan getAgentPersonalAgentPlanSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentPersonalAgentPlanSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentPersonalAgentPlan) agentPersonalAgentPlanTableModel.get(Integer.parseInt(rowIndex));
	}

	private int agentPersonalAgentPlanDataScrollerPage = 1;
    
    public int getAgentPersonalAgentPlanDataScrollerPage() {
    	return agentPersonalAgentPlanDataScrollerPage;
    }
    
    public void setAgentPersonalAgentPlanDataScrollerPage(int page) {
    	this.agentPersonalAgentPlanDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agentPersonalAgentPlanDataClearSelectedPage() {
    	agentPersonalAgentPlanDataScrollerPage = 1;
    }
    
    /**
     *	Set the AgentPersonalAgentPlanDataScroller to the last page.
     */
    public void setAgentPersonalAgentPlanDataScrollerToLastPage()
    {
    	getAgentPersonalAgentPlanTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for agentPersonalAgentPlan table.
	 */
	protected SortHelper agentPersonalAgentPlanSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentPersonalAgentPlan table.
	 * @return the SortHelper object for the AgentPersonalAgentPlan table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentPersonalAgentPlanSorter() {
		return agentPersonalAgentPlanSorter;
	}
	
    /**
	 * Data model for agentPersonalAgentPlan table.
	 */
	protected List agentPersonalAgentPlanTableModel = null;

    /**
	 * Returns the data model for the agentPersonalAgentPlan table.
	 * @return the data model for the agentPersonalAgentPlan table.
	 */
	public List getAgentPersonalAgentPlanTableModel()
	{	
		List valuesBO = getAgentPersonal().getAgentPersonalAgentPlan();

		// Build a new list so sorting doesn't affect business object.
		agentPersonalAgentPlanTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentPersonalAgentPlanTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentPersonalAgentPlanSorter.sort(agentPersonalAgentPlanTableModel);

		return agentPersonalAgentPlanTableModel;
	}
	

	/**
	 * Build list of choices for taxIdAgentId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTaxIdAgentIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd1.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd1Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd1");
	}
	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd2.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd2Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd2");
	}
	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd3.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd3Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd3");
	}
	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd4.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd4Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd4");
	}
	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd5.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd5Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd5");
	}
	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd6.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd6Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd6");
	}
	/**
	 * Build list of choices for planCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PlanCode");
	}
	/**
	 * Build list of choices for agentPersonalAgentStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "agentStatus", getAgentPersonal().getAgentStatus());
	}
	/**
	 * Build list of choices for agentPersonalLangPref.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalLangPrefOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "langPref", getAgentPersonal().getLangPref());
	}
	/**
	 * Build list of choices for sexCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSexCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "SexCode");
	}
	/**
	 * Build list of choices for agentPersonalRegionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalRegionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "regionCode", getAgentPersonal().getRegionCode());
	}
	/**
	 * Build list of choices for agentPersonalAgentType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "agentType", getAgentPersonal().getAgentType());
	}
	/**
	 * Build list of choices for agentPersonalInactiveReasonCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalInactiveReasonCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "inactiveReasonCode", getAgentPersonal().getInactiveReasonCode());
	}
	/**
	 * Build list of choices for agentPersonalTerminationReasonCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalTerminationReasonCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "terminationReasonCode", getAgentPersonal().getTerminationReasonCode());
	}
	/**
	 * Build list of choices for agentPersonalAdvanceInterestRateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAdvanceInterestRateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "advanceInterestRateCode", getAgentPersonal().getAdvanceInterestRateCode());
	}
	/**
	 * Build list of choices for agentPersonalHoldCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalHoldCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "holdCode", getAgentPersonal().getHoldCode());
	}
	/**
	 * Build list of choices for agentPersonalStatementInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalStatementIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "statementInd", getAgentPersonal().getStatementInd());
	}
	/**
	 * Build list of choices for agentPersonalOriginalCompCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalOriginalCompCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "originalCompCode", getAgentPersonal().getOriginalCompCode());
	}
	protected String componentsToRerender;
	
	/**
	 * @return Comma-delimited list of components to be rerendered on submitting
	 *         the modal dialog.
	 */
	public String getComponentsToRerender() {	
		if(componentsToRerender == null || componentsToRerender.trim().equals(""))
			return ":mainform";
		return componentsToRerender;
	}
	
	/**
	 * Set the Comma-delimited list of components to be rerendered on submitting
	 * the modal dialog.
	 */
	public void setComponentsToRerender(String value) {
		componentsToRerender = value;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the submit button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isSubmitRendered() {	return !isSuccessful(); }

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the delete button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isDeleteRendered() {	return !isSuccessful(); }
	
    

    /**
	 * Returns Use Case ID used for security for this use case.
	 * @return Use Case ID used for security for this use case.
	 */
	@Override
	public String getUseCaseId() {
		return USE_CASE_ID;
	}

    /**
	 * Returns the business event type for this event.
	 * @return the business event type for this event.
	 */
	@Override
	public String getBusinessEventType() {
		return BUSINESS_EVENT_TYPE;
	}
	
}