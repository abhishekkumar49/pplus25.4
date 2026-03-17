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
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalBrokerDealerData;




/**
 * Basic backing bean for the ProducerMaintenanceTradingPartner event.
 */
@SuppressWarnings("unused")
public class ProducerMaintenanceTradingPartnerBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerMaintenanceTradingPartner";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** AgentPersonal Business Object. */
	protected AgentPersonal agentPersonal;
	
	/** AgentPersonalBrokerDealerData Business Object. */
	protected AgentPersonalBrokerDealerData agentPersonalBrokerDealerData;
	
	/** Presentation only field for property operation. */
	protected String operation;

	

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
		agentPersonalBrokerDealerData = (AgentPersonalBrokerDealerData)initObject(agentPersonalBrokerDealerData, AgentPersonalBrokerDealerData.class);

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
	 * Returns the AgentPersonalBrokerDealerData business object.
	 * @return the AgentPersonalBrokerDealerData business object.
	 * @see #setAgentPersonalBrokerDealerData
	 */
	public AgentPersonalBrokerDealerData getAgentPersonalBrokerDealerData() {
		return agentPersonalBrokerDealerData;
	}
	
	/**
	 * Sets the AgentPersonalBrokerDealerData business object.
	 * @param agentPersonalBrokerDealerData the new value for the AgentPersonalBrokerDealerData business object.
	 * @see #getAgentPersonalBrokerDealerData
	 */
	public void setAgentPersonalBrokerDealerData(AgentPersonalBrokerDealerData agentPersonalBrokerDealerData) {
		this.agentPersonalBrokerDealerData = agentPersonalBrokerDealerData;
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
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAgentPersonalBrokerDealerDataColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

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
	 * Selected rows for agentPersonalBrokerDealerData table.
	 */
	private String agentPersonalBrokerDealerDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentPersonalBrokerDealerData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentPersonalBrokerDealerDataSelectedRows
	 */
		public String getAgentPersonalBrokerDealerDataSelectedRows() {
		return agentPersonalBrokerDealerDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentPersonalBrokerDealerDataClearSelectedRows(ActionEvent e) {
		//agentPersonalBrokerDealerDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentPersonalBrokerDealerData table. 
	 * @param value the new selected rows.
	 * @see #getAgentPersonalBrokerDealerDataSelectedRows
	 */
	public void setAgentPersonalBrokerDealerDataSelectedRows(String value) {
		agentPersonalBrokerDealerDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentPersonalBrokerDealerData.
	 * @return the selected object from table agentPersonalBrokerDealerData.
	 */
	protected AgentPersonalBrokerDealerData getAgentPersonalBrokerDealerDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentPersonalBrokerDealerDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentPersonalBrokerDealerData) agentPersonalBrokerDealerDataTableModel.get(Integer.parseInt(rowIndex));
	}


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAgentPersonalBrokerDealerDataData()
	{
		return "";
	}



	
	/**
	 * Sorter for agentPersonalBrokerDealerData table.
	 */
	protected SortHelper agentPersonalBrokerDealerDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentPersonalBrokerDealerData table.
	 * @return the SortHelper object for the AgentPersonalBrokerDealerData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentPersonalBrokerDealerDataSorter() {
		return agentPersonalBrokerDealerDataSorter;
	}
	
    /**
	 * Data model for agentPersonalBrokerDealerData table.
	 */
	protected List agentPersonalBrokerDealerDataTableModel = null;

    /**
	 * Returns the data model for the agentPersonalBrokerDealerData table.
	 * @return the data model for the agentPersonalBrokerDealerData table.
	 */
	public List getAgentPersonalBrokerDealerDataTableModel()
	{	
		List valuesBO = getAgentPersonal().getAgentPersonalBrokerDealerData();

		// Build a new list so sorting doesn't affect business object.
		agentPersonalBrokerDealerDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentPersonalBrokerDealerDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentPersonalBrokerDealerDataSorter.sort(agentPersonalBrokerDealerDataTableModel);

		return agentPersonalBrokerDealerDataTableModel;
	}
	

	/**
	 * Build list of choices for agentPersonalBrokerDealerDataClearinghouseName.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalBrokerDealerDataClearinghouseNameOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonalBrokerDealerData(), "clearinghouseName", getAgentPersonalBrokerDealerData().getClearinghouseName());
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