package com.csc.fsg.life.webapp.pplus.organization;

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
import com.csc.fsg.life.pplus.producer.bo.MassPolicyProducerOfficeChange;
import com.csc.fsg.life.pplus.arch.bo.PcrPcrs3PolhierModel;




import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the MassPolicyProducerOfficeChange event.
 */
@SuppressWarnings("unused")
public class MassPolicyProducerOfficeChangeBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "MassPolicyProducerOfficeChange";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** MassPolicyProducerOfficeChange Business Object. */
	protected MassPolicyProducerOfficeChange massPolicyProducerOfficeChange;
	
	/** List supporting table for object PcrPcrs3PolhierModel. */
	protected List pcrPcrs3PolhierModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property searchClicked. */
	protected String searchClicked;

	
	/** Presentation only field for property selectAllClicked. */
	protected String selectAllClicked;

	
	/** Presentation only field for property replaceAllClicked. */
	protected String replaceAllClicked;

	
	/** Presentation only field for property totalRecordCount. */
	protected Long totalRecordCount;

	
	/** Presentation only field for property selectedRecordCount. */
	protected Long selectedRecordCount;

	
	/** Presentation only field for property selectedReplaceHierarchyCount. */
	protected Long selectedReplaceHierarchyCount;

	
	/** Presentation only field for property currentProducerHierLevel. */
	protected Long currentProducerHierLevel;

	
	/** Presentation only field for property policySelected. */
	protected String policySelected;

	
	/** Presentation only field for property oldServicingAgentExist. */
	protected String oldServicingAgentExist;

	
	/** Presentation only field for property newServicingAgentExist. */
	protected String newServicingAgentExist;

	
	/** Presentation only field for property servicingAgentExist. */
	protected String servicingAgentExist;

	
	/** Presentation only field for property oldServicingAgencyExist. */
	protected String oldServicingAgencyExist;

	
	/** Presentation only field for property newServicingAgencyExist. */
	protected String newServicingAgencyExist;

	
	/** Presentation only field for property servicingAgencyExist. */
	protected String servicingAgencyExist;

	
	/** Presentation only field for property submitOperation. */
	protected String submitOperation;

	
	/** Presentation only field for property oldAgentName. */
	protected String oldAgentName;

	
	/** Presentation only field for property massChangeAction. */
	protected String massChangeAction;

	
	/** Presentation only field for property newAgentName. */
	protected String newAgentName;

	
	/** Presentation only field for property oldServicingAgencyName. */
	protected String oldServicingAgencyName;

	
	/** Presentation only field for property newServicingAgencyName. */
	protected String newServicingAgencyName;

	
	/** Presentation only field for property currentTeamID. */
	protected String currentTeamID;

	
	/** Presentation only field for property currentTeamName. */
	protected String currentTeamName;

	
	/** Presentation only field for property newTeamID. */
	protected String newTeamID;

	
	/** Presentation only field for property newTeamName. */
	protected String newTeamName;

	
	/** Presentation only field for property reverse. */
	protected boolean reverse;

	
	/** Presentation only field for property agentName. */
	protected String agentName;

	
	/** Presentation only field for property servicingAgentName. */
	protected String servicingAgentName;

	
	/** Presentation only field for property servicingAgencyName. */
	protected String servicingAgencyName;

	
	/** Presentation only field for property selectAll. */
	protected boolean selectAll;

	
	/** Presentation only field for property replaceAll. */
	protected boolean replaceAll;

	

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
		
		massPolicyProducerOfficeChange = (MassPolicyProducerOfficeChange)initObject(massPolicyProducerOfficeChange, MassPolicyProducerOfficeChange.class);

		
		// Presentation only default values
		massChangeAction = SelectHelper.getDefaultValue(getUserContext(), "Flex_Mass_Change_Action");
		setInitialized(true);	
	}

	/**
	 * This method is used to indicate that this page supports 
	 * direct return navigation to the Pending Events page.
	 * 
	 * @return A flag indicating that this page supports 
	 *         direct return navigation to the Pending Events page. 
	 */
	@Override
	protected boolean isNavigationToPendingEventsSupported()
	{
		return true;
	}
	
	/**
	 * This method is used to indicate that this page supports 
	 * direct return navigation to the Error Events page.
	 * 
	 * @return A flag indicating that this page supports 
	 *         direct return navigation to the Error Events page. 
	 */
	@Override
	protected boolean isNavigationToErrorEventsSupported()
	{
		return true;
	}
	

	/**
	 * Returns the MassPolicyProducerOfficeChange business object.
	 * @return the MassPolicyProducerOfficeChange business object.
	 * @see #setMassPolicyProducerOfficeChange
	 */
	public MassPolicyProducerOfficeChange getMassPolicyProducerOfficeChange() {
		return massPolicyProducerOfficeChange;
	}
	
	/**
	 * Sets the MassPolicyProducerOfficeChange business object.
	 * @param massPolicyProducerOfficeChange the new value for the MassPolicyProducerOfficeChange business object.
	 * @see #getMassPolicyProducerOfficeChange
	 */
	public void setMassPolicyProducerOfficeChange(MassPolicyProducerOfficeChange massPolicyProducerOfficeChange) {
		this.massPolicyProducerOfficeChange = massPolicyProducerOfficeChange;
	}

	/**
	 * Returns the list of PcrPcrs3PolhierModel objects. 
	 * @return the list of PcrPcrs3PolhierModel objects. 
	 */
	public List getPcrPcrs3PolhierModel() {
		return pcrPcrs3PolhierModel;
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
	 * Returns the SearchClicked presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchClicked presentation only field.
	 * @see #setSearchClicked
	 */
	public String getSearchClicked()
	{
		return searchClicked;
	}
		
	/**
	 * Sets the SearchClicked presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchClicked presentation only field.
	 * @see #getSearchClicked
	 */
	public void setSearchClicked(String value) {
		searchClicked = value;
	}

	/**
	 * Returns the SelectAllClicked presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectAllClicked presentation only field.
	 * @see #setSelectAllClicked
	 */
	public String getSelectAllClicked()
	{
		return selectAllClicked;
	}
		
	/**
	 * Sets the SelectAllClicked presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectAllClicked presentation only field.
	 * @see #getSelectAllClicked
	 */
	public void setSelectAllClicked(String value) {
		selectAllClicked = value;
	}

	/**
	 * Returns the ReplaceAllClicked presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceAllClicked presentation only field.
	 * @see #setReplaceAllClicked
	 */
	public String getReplaceAllClicked()
	{
		return replaceAllClicked;
	}
		
	/**
	 * Sets the ReplaceAllClicked presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceAllClicked presentation only field.
	 * @see #getReplaceAllClicked
	 */
	public void setReplaceAllClicked(String value) {
		replaceAllClicked = value;
	}

	/**
	 * Returns the TotalRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotalRecordCount presentation only field.
	 * @see #setTotalRecordCount
	 */
	public Long getTotalRecordCount()
	{
		return totalRecordCount;
	}
		
	/**
	 * Sets the TotalRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotalRecordCount presentation only field.
	 * @see #getTotalRecordCount
	 */
	public void setTotalRecordCount(Long value) {
		totalRecordCount = value;
	}

	/**
	 * Returns the SelectedRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectedRecordCount presentation only field.
	 * @see #setSelectedRecordCount
	 */
	public Long getSelectedRecordCount()
	{
		return selectedRecordCount;
	}
		
	/**
	 * Sets the SelectedRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectedRecordCount presentation only field.
	 * @see #getSelectedRecordCount
	 */
	public void setSelectedRecordCount(Long value) {
		selectedRecordCount = value;
	}

	/**
	 * Returns the SelectedReplaceHierarchyCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectedReplaceHierarchyCount presentation only field.
	 * @see #setSelectedReplaceHierarchyCount
	 */
	public Long getSelectedReplaceHierarchyCount()
	{
		return selectedReplaceHierarchyCount;
	}
		
	/**
	 * Sets the SelectedReplaceHierarchyCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectedReplaceHierarchyCount presentation only field.
	 * @see #getSelectedReplaceHierarchyCount
	 */
	public void setSelectedReplaceHierarchyCount(Long value) {
		selectedReplaceHierarchyCount = value;
	}

	/**
	 * Returns the CurrentProducerHierLevel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CurrentProducerHierLevel presentation only field.
	 * @see #setCurrentProducerHierLevel
	 */
	public Long getCurrentProducerHierLevel()
	{
		return currentProducerHierLevel;
	}
		
	/**
	 * Sets the CurrentProducerHierLevel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CurrentProducerHierLevel presentation only field.
	 * @see #getCurrentProducerHierLevel
	 */
	public void setCurrentProducerHierLevel(Long value) {
		currentProducerHierLevel = value;
	}

	/**
	 * Returns the PolicySelected presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicySelected presentation only field.
	 * @see #setPolicySelected
	 */
	public String getPolicySelected()
	{
		return policySelected;
	}
		
	/**
	 * Sets the PolicySelected presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicySelected presentation only field.
	 * @see #getPolicySelected
	 */
	public void setPolicySelected(String value) {
		policySelected = value;
	}

	/**
	 * Returns the OldServicingAgentExist presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OldServicingAgentExist presentation only field.
	 * @see #setOldServicingAgentExist
	 */
	public String getOldServicingAgentExist()
	{
		return oldServicingAgentExist;
	}
		
	/**
	 * Sets the OldServicingAgentExist presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OldServicingAgentExist presentation only field.
	 * @see #getOldServicingAgentExist
	 */
	public void setOldServicingAgentExist(String value) {
		oldServicingAgentExist = value;
	}

	/**
	 * Returns the NewServicingAgentExist presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewServicingAgentExist presentation only field.
	 * @see #setNewServicingAgentExist
	 */
	public String getNewServicingAgentExist()
	{
		return newServicingAgentExist;
	}
		
	/**
	 * Sets the NewServicingAgentExist presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewServicingAgentExist presentation only field.
	 * @see #getNewServicingAgentExist
	 */
	public void setNewServicingAgentExist(String value) {
		newServicingAgentExist = value;
	}

	/**
	 * Returns the ServicingAgentExist presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServicingAgentExist presentation only field.
	 * @see #setServicingAgentExist
	 */
	public String getServicingAgentExist()
	{
		return servicingAgentExist;
	}
		
	/**
	 * Sets the ServicingAgentExist presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServicingAgentExist presentation only field.
	 * @see #getServicingAgentExist
	 */
	public void setServicingAgentExist(String value) {
		servicingAgentExist = value;
	}

	/**
	 * Returns the OldServicingAgencyExist presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OldServicingAgencyExist presentation only field.
	 * @see #setOldServicingAgencyExist
	 */
	public String getOldServicingAgencyExist()
	{
		return oldServicingAgencyExist;
	}
		
	/**
	 * Sets the OldServicingAgencyExist presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OldServicingAgencyExist presentation only field.
	 * @see #getOldServicingAgencyExist
	 */
	public void setOldServicingAgencyExist(String value) {
		oldServicingAgencyExist = value;
	}

	/**
	 * Returns the NewServicingAgencyExist presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewServicingAgencyExist presentation only field.
	 * @see #setNewServicingAgencyExist
	 */
	public String getNewServicingAgencyExist()
	{
		return newServicingAgencyExist;
	}
		
	/**
	 * Sets the NewServicingAgencyExist presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewServicingAgencyExist presentation only field.
	 * @see #getNewServicingAgencyExist
	 */
	public void setNewServicingAgencyExist(String value) {
		newServicingAgencyExist = value;
	}

	/**
	 * Returns the ServicingAgencyExist presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServicingAgencyExist presentation only field.
	 * @see #setServicingAgencyExist
	 */
	public String getServicingAgencyExist()
	{
		return servicingAgencyExist;
	}
		
	/**
	 * Sets the ServicingAgencyExist presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServicingAgencyExist presentation only field.
	 * @see #getServicingAgencyExist
	 */
	public void setServicingAgencyExist(String value) {
		servicingAgencyExist = value;
	}

	/**
	 * Returns the SubmitOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SubmitOperation presentation only field.
	 * @see #setSubmitOperation
	 */
	public String getSubmitOperation()
	{
		return submitOperation;
	}
		
	/**
	 * Sets the SubmitOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SubmitOperation presentation only field.
	 * @see #getSubmitOperation
	 */
	public void setSubmitOperation(String value) {
		submitOperation = value;
	}

	/**
	 * Returns the OldAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OldAgentName presentation only field.
	 * @see #setOldAgentName
	 */
	public String getOldAgentName()
	{
		return oldAgentName;
	}
		
	/**
	 * Sets the OldAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OldAgentName presentation only field.
	 * @see #getOldAgentName
	 */
	public void setOldAgentName(String value) {
		oldAgentName = value;
	}

	/**
	 * Returns the MassChangeAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MassChangeAction presentation only field.
	 * @see #setMassChangeAction
	 */
	public String getMassChangeAction()
	{
		return massChangeAction;
	}
		
	/**
	 * Sets the MassChangeAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MassChangeAction presentation only field.
	 * @see #getMassChangeAction
	 */
	public void setMassChangeAction(String value) {
		massChangeAction = value;
	}

	/**
	 * Returns the NewAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewAgentName presentation only field.
	 * @see #setNewAgentName
	 */
	public String getNewAgentName()
	{
		return newAgentName;
	}
		
	/**
	 * Sets the NewAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewAgentName presentation only field.
	 * @see #getNewAgentName
	 */
	public void setNewAgentName(String value) {
		newAgentName = value;
	}

	/**
	 * Returns the OldServicingAgencyName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OldServicingAgencyName presentation only field.
	 * @see #setOldServicingAgencyName
	 */
	public String getOldServicingAgencyName()
	{
		return oldServicingAgencyName;
	}
		
	/**
	 * Sets the OldServicingAgencyName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OldServicingAgencyName presentation only field.
	 * @see #getOldServicingAgencyName
	 */
	public void setOldServicingAgencyName(String value) {
		oldServicingAgencyName = value;
	}

	/**
	 * Returns the NewServicingAgencyName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewServicingAgencyName presentation only field.
	 * @see #setNewServicingAgencyName
	 */
	public String getNewServicingAgencyName()
	{
		return newServicingAgencyName;
	}
		
	/**
	 * Sets the NewServicingAgencyName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewServicingAgencyName presentation only field.
	 * @see #getNewServicingAgencyName
	 */
	public void setNewServicingAgencyName(String value) {
		newServicingAgencyName = value;
	}

	/**
	 * Returns the CurrentTeamID presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CurrentTeamID presentation only field.
	 * @see #setCurrentTeamID
	 */
	public String getCurrentTeamID()
	{
		return currentTeamID;
	}
		
	/**
	 * Sets the CurrentTeamID presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CurrentTeamID presentation only field.
	 * @see #getCurrentTeamID
	 */
	public void setCurrentTeamID(String value) {
		currentTeamID = value;
	}

	/**
	 * Returns the CurrentTeamName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CurrentTeamName presentation only field.
	 * @see #setCurrentTeamName
	 */
	public String getCurrentTeamName()
	{
		return currentTeamName;
	}
		
	/**
	 * Sets the CurrentTeamName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CurrentTeamName presentation only field.
	 * @see #getCurrentTeamName
	 */
	public void setCurrentTeamName(String value) {
		currentTeamName = value;
	}

	/**
	 * Returns the NewTeamID presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewTeamID presentation only field.
	 * @see #setNewTeamID
	 */
	public String getNewTeamID()
	{
		return newTeamID;
	}
		
	/**
	 * Sets the NewTeamID presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewTeamID presentation only field.
	 * @see #getNewTeamID
	 */
	public void setNewTeamID(String value) {
		newTeamID = value;
	}

	/**
	 * Returns the NewTeamName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewTeamName presentation only field.
	 * @see #setNewTeamName
	 */
	public String getNewTeamName()
	{
		return newTeamName;
	}
		
	/**
	 * Sets the NewTeamName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewTeamName presentation only field.
	 * @see #getNewTeamName
	 */
	public void setNewTeamName(String value) {
		newTeamName = value;
	}

	/**
	 * Returns the Reverse presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Reverse presentation only field.
	 * @see #setReverse
	 */
	public boolean getReverse()
	{
		return reverse;
	}
		
	/**
	 * Sets the Reverse presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Reverse presentation only field.
	 * @see #getReverse
	 */
	public void setReverse(boolean value) {
		reverse = value;
	}

	/**
	 * Returns the AgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentName presentation only field.
	 * @see #setAgentName
	 */
	public String getAgentName()
	{
		return agentName;
	}
		
	/**
	 * Sets the AgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentName presentation only field.
	 * @see #getAgentName
	 */
	public void setAgentName(String value) {
		agentName = value;
	}

	/**
	 * Returns the ServicingAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServicingAgentName presentation only field.
	 * @see #setServicingAgentName
	 */
	public String getServicingAgentName()
	{
		return servicingAgentName;
	}
		
	/**
	 * Sets the ServicingAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServicingAgentName presentation only field.
	 * @see #getServicingAgentName
	 */
	public void setServicingAgentName(String value) {
		servicingAgentName = value;
	}

	/**
	 * Returns the ServicingAgencyName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServicingAgencyName presentation only field.
	 * @see #setServicingAgencyName
	 */
	public String getServicingAgencyName()
	{
		return servicingAgencyName;
	}
		
	/**
	 * Sets the ServicingAgencyName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServicingAgencyName presentation only field.
	 * @see #getServicingAgencyName
	 */
	public void setServicingAgencyName(String value) {
		servicingAgencyName = value;
	}

	/**
	 * Returns the SelectAll presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectAll presentation only field.
	 * @see #setSelectAll
	 */
	public boolean getSelectAll()
	{
		return selectAll;
	}
		
	/**
	 * Sets the SelectAll presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectAll presentation only field.
	 * @see #getSelectAll
	 */
	public void setSelectAll(boolean value) {
		selectAll = value;
	}

	/**
	 * Returns the ReplaceAll presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceAll presentation only field.
	 * @see #setReplaceAll
	 */
	public boolean getReplaceAll()
	{
		return replaceAll;
	}
		
	/**
	 * Sets the ReplaceAll presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceAll presentation only field.
	 * @see #getReplaceAll
	 */
	public void setReplaceAll(boolean value) {
		replaceAll = value;
	}



    /**
	 * Returns the JSF UI component for the PcrPcrs3PolhierModel table.
	 * @return the JSF UI component for the PcrPcrs3PolhierModel table.
	 */
	public CustomHtmlDataTable getPcrPcrs3PolhierModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PcrPcrs3PolhierModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPcrPcrs3PolhierModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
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

	private int pcrPcrs3PolhierModelDataScrollerPage = 1;
    
    public int getPcrPcrs3PolhierModelDataScrollerPage() {
    	return pcrPcrs3PolhierModelDataScrollerPage;
    }
    
    public void setPcrPcrs3PolhierModelDataScrollerPage(int page) {
    	this.pcrPcrs3PolhierModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void pcrPcrs3PolhierModelDataClearSelectedPage() {
    	pcrPcrs3PolhierModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the PcrPcrs3PolhierModelDataScroller to the last page.
     */
    public void setPcrPcrs3PolhierModelDataScrollerToLastPage()
    {
    	getPcrPcrs3PolhierModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportPcrPcrs3PolhierModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for pcrPcrs3PolhierModel table.
	 */
	protected SortHelper pcrPcrs3PolhierModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PcrPcrs3PolhierModel table.
	 * @return the SortHelper object for the PcrPcrs3PolhierModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPcrPcrs3PolhierModelSorter() {
		return pcrPcrs3PolhierModelSorter;
	}
	
    /**
	 * Data model for pcrPcrs3PolhierModel table.
	 */
	protected List pcrPcrs3PolhierModelTableModel = null;

    /**
	 * Returns the data model for the pcrPcrs3PolhierModel table.
	 * @return the data model for the pcrPcrs3PolhierModel table.
	 */
	public List getPcrPcrs3PolhierModelTableModel()
	{	
		List valuesBO = getPcrPcrs3PolhierModel();

		// Build a new list so sorting doesn't affect business object.
		pcrPcrs3PolhierModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			pcrPcrs3PolhierModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		pcrPcrs3PolhierModelSorter.sort(pcrPcrs3PolhierModelTableModel);

		return pcrPcrs3PolhierModelTableModel;
	}
	

	/**
	 * Build list of choices for massChangeAction.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMassChangeActionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Flex_Mass_Change_Action");
	}
	/**
	 * Build list of choices for massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationPolicyStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMassPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationPolicyStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMassPolicyProducerOfficeChange().getMassPolicyProducerOfficeChangeTransactionInformation(), "policyStatus", getMassPolicyProducerOfficeChange().getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyStatus());
	}
	/**
	 * Build list of choices for massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationProductCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMassPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationProductCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMassPolicyProducerOfficeChange().getMassPolicyProducerOfficeChangeTransactionInformation(), "productCode", getMassPolicyProducerOfficeChange().getMassPolicyProducerOfficeChangeTransactionInformation().getProductCode());
	}
	/**
	 * Build list of choices for massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationResidentState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMassPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationResidentStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMassPolicyProducerOfficeChange().getMassPolicyProducerOfficeChangeTransactionInformation(), "residentState", getMassPolicyProducerOfficeChange().getMassPolicyProducerOfficeChangeTransactionInformation().getResidentState());
	}
	/**
	 * Build list of choices for massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationIssueState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMassPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationIssueStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMassPolicyProducerOfficeChange().getMassPolicyProducerOfficeChangeTransactionInformation(), "issueState", getMassPolicyProducerOfficeChange().getMassPolicyProducerOfficeChangeTransactionInformation().getIssueState());
	}
	/**
	 * Build list of choices for massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationCommissionOptionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMassPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationCommissionOptionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMassPolicyProducerOfficeChange().getMassPolicyProducerOfficeChangeTransactionInformation(), "commissionOptionCode", getMassPolicyProducerOfficeChange().getMassPolicyProducerOfficeChangeTransactionInformation().getCommissionOptionCode());
	}
	/**
	 * Build list of choices for massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationAgentRoleCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMassPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationAgentRoleCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMassPolicyProducerOfficeChange().getMassPolicyProducerOfficeChangeTransactionInformation(), "agentRoleCode", getMassPolicyProducerOfficeChange().getMassPolicyProducerOfficeChangeTransactionInformation().getAgentRoleCode());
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
     * Callback that can be overridden to perform special
     * processing after a successful event.
     *
     * @exception BusinessException Thrown if a failure occurs 
     *            during processing. 
     */
    @Override
    protected void onSuccessfulEvent() 
        throws BusinessException
    {
        super.onSuccessfulEvent();

        PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
        PPlusNavigationHistory navigationHistory = sessionData.getNavigationHistory();

        if (navigationHistory.isReturnToPendingEventsApplicable())
		{
			PendingEventsCustomBackingBean pendingEventsBean = (PendingEventsCustomBackingBean) FacesUtils.getManagedBean("PendingEventsBackingBean");
			if (pendingEventsBean != null)
				pendingEventsBean.scheduleEventListRefresh();
		}

        if (navigationHistory.isReturnToErrorEventsApplicable())
		{
			ErrorEventsCustomBackingBean errorEventsBean = (ErrorEventsCustomBackingBean) FacesUtils.getManagedBean("ErrorEventsBackingBean");
			if (errorEventsBean != null)
				errorEventsBean.scheduleEventListRefresh();
		}
    }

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