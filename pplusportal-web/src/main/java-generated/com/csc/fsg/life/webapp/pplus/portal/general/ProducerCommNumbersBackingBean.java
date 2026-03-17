package com.csc.fsg.life.webapp.pplus.portal.general;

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
import com.csc.fsg.life.webapp.pplus.portal.common.*;

// business objects
import com.csc.fsg.life.pplus.portal.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.portal.producer.bo.AgentPersonalClientCentricData;




/**
 * Basic backing bean for the ProducerCommNumbers event.
 */
@SuppressWarnings("unused")
public class ProducerCommNumbersBackingBean 
    extends PPlusPortalBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerCommNumbers";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** AgentPersonal Business Object. */
	protected AgentPersonal agentPersonal;
	
	/** AgentPersonalClientCentricData Business Object. */
	protected AgentPersonalClientCentricData agentPersonalClientCentricData;
	
	/** Presentation only field for property operationCommNum. */
	protected String operationCommNum;

	
	/** Presentation only field for property confirm. */
	protected String confirm;

	
	/** Presentation only field for property communicationAction. */
	protected String communicationAction;

	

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
		agentPersonalClientCentricData = (AgentPersonalClientCentricData)initObject(agentPersonalClientCentricData, AgentPersonalClientCentricData.class);

		
		// Presentation only default values
		communicationAction = SelectHelper.getDefaultValue(getUserContext(), "ActionRule");
		setInitialized(true);	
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
	 * Returns the AgentPersonalClientCentricData business object.
	 * @return the AgentPersonalClientCentricData business object.
	 * @see #setAgentPersonalClientCentricData
	 */
	public AgentPersonalClientCentricData getAgentPersonalClientCentricData() {
		return agentPersonalClientCentricData;
	}
	
	/**
	 * Sets the AgentPersonalClientCentricData business object.
	 * @param agentPersonalClientCentricData the new value for the AgentPersonalClientCentricData business object.
	 * @see #getAgentPersonalClientCentricData
	 */
	public void setAgentPersonalClientCentricData(AgentPersonalClientCentricData agentPersonalClientCentricData) {
		this.agentPersonalClientCentricData = agentPersonalClientCentricData;
	}

	/**
	 * Returns the OperationCommNum presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OperationCommNum presentation only field.
	 * @see #setOperationCommNum
	 */
	public String getOperationCommNum()
	{
		return operationCommNum;
	}
		
	/**
	 * Sets the OperationCommNum presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OperationCommNum presentation only field.
	 * @see #getOperationCommNum
	 */
	public void setOperationCommNum(String value) {
		operationCommNum = value;
	}

	/**
	 * Returns the Confirm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Confirm presentation only field.
	 * @see #setConfirm
	 */
	public String getConfirm()
	{
		return confirm;
	}
		
	/**
	 * Sets the Confirm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Confirm presentation only field.
	 * @see #getConfirm
	 */
	public void setConfirm(String value) {
		confirm = value;
	}

	/**
	 * Returns the CommunicationAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommunicationAction presentation only field.
	 * @see #setCommunicationAction
	 */
	public String getCommunicationAction()
	{
		return communicationAction;
	}
		
	/**
	 * Sets the CommunicationAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommunicationAction presentation only field.
	 * @see #getCommunicationAction
	 */
	public void setCommunicationAction(String value) {
		communicationAction = value;
	}



    /**
	 * Returns the JSF UI component for the AgentPersonalClientCentricData table.
	 * @return the JSF UI component for the AgentPersonalClientCentricData table.
	 */
	public CustomHtmlDataTable getAgentPersonalClientCentricDataTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AgentPersonalClientCentricData"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAgentPersonalClientCentricDataColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for agentPersonalClientCentricData table.
	 */
	private String agentPersonalClientCentricDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentPersonalClientCentricData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentPersonalClientCentricDataSelectedRows
	 */
		public String getAgentPersonalClientCentricDataSelectedRows() {
		return agentPersonalClientCentricDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentPersonalClientCentricDataClearSelectedRows(ActionEvent e) {
		//agentPersonalClientCentricDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentPersonalClientCentricData table. 
	 * @param value the new selected rows.
	 * @see #getAgentPersonalClientCentricDataSelectedRows
	 */
	public void setAgentPersonalClientCentricDataSelectedRows(String value) {
		agentPersonalClientCentricDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentPersonalClientCentricData.
	 * @return the selected object from table agentPersonalClientCentricData.
	 */
	protected AgentPersonalClientCentricData getAgentPersonalClientCentricDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentPersonalClientCentricDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentPersonalClientCentricData) agentPersonalClientCentricDataTableModel.get(Integer.parseInt(rowIndex));
	}

	private int agentPersonalClientCentricDataDataScrollerPage = 1;
    
    public int getAgentPersonalClientCentricDataDataScrollerPage() {
    	return agentPersonalClientCentricDataDataScrollerPage;
    }
    
    public void setAgentPersonalClientCentricDataDataScrollerPage(int page) {
    	this.agentPersonalClientCentricDataDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agentPersonalClientCentricDataDataClearSelectedPage() {
    	agentPersonalClientCentricDataDataScrollerPage = 1;
    }
    
    /**
     *	Set the AgentPersonalClientCentricDataDataScroller to the last page.
     */
    public void setAgentPersonalClientCentricDataDataScrollerToLastPage()
    {
    	getAgentPersonalClientCentricDataTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAgentPersonalClientCentricDataData()
	{
		return "";
	}



	
	/**
	 * Sorter for agentPersonalClientCentricData table.
	 */
	protected SortHelper agentPersonalClientCentricDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentPersonalClientCentricData table.
	 * @return the SortHelper object for the AgentPersonalClientCentricData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentPersonalClientCentricDataSorter() {
		return agentPersonalClientCentricDataSorter;
	}
	
    /**
	 * Data model for agentPersonalClientCentricData table.
	 */
	protected List agentPersonalClientCentricDataTableModel = null;

    /**
	 * Returns the data model for the agentPersonalClientCentricData table.
	 * @return the data model for the agentPersonalClientCentricData table.
	 */
	public List getAgentPersonalClientCentricDataTableModel()
	{	
		List valuesBO = getAgentPersonal().getAgentPersonalClientCentricData();

		// Build a new list so sorting doesn't affect business object.
		agentPersonalClientCentricDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentPersonalClientCentricDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentPersonalClientCentricDataSorter.sort(agentPersonalClientCentricDataTableModel);

		return agentPersonalClientCentricDataTableModel;
	}
	

	/**
	 * Build list of choices for communicationAction.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCommunicationActionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ActionRule");
	}
	/**
	 * Build list of choices for agentPersonalClientCentricDataCommunicationType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalClientCentricDataCommunicationTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonalClientCentricData(), "communicationType", getAgentPersonalClientCentricData().getCommunicationType());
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