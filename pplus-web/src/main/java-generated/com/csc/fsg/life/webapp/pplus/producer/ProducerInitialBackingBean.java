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
import com.csc.fsg.life.pplus.producer.bo.AgentTemplates;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplatesAgtList;
import com.csc.fsg.life.pplus.arch.bo.Producer;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerInitialService;

/**
 * Basic backing bean for the ProducerInitial event.
 */
@SuppressWarnings("unused")
public class ProducerInitialBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerInitial";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** Producer Business Object. */
	protected Producer producer;
	
	/** AgentTemplates Business Object. */
	protected AgentTemplates agentTemplates;
	
	/** Presentation only field for property autoProducerId. */
	protected String autoProducerId;

	
	/** Presentation only field for property templateId. */
	protected String templateId;

	
	/** Presentation only field for property templateName. */
	protected String templateName;

	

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
		
		producer = (Producer)initObject(producer, Producer.class);
		agentTemplates = (AgentTemplates)initObject(agentTemplates, AgentTemplates.class);

		
		// Presentation only default values
		autoProducerId = SelectHelper.getDefaultValue(getUserContext(), "autoProducerID");
		setInitialized(true);	
	}

	/**
	 * Gets the ProducerInitialService business service.
	 * @return The service.
	 */
	public ProducerInitialService getProducerInitialService() {
		return (ProducerInitialService)getService("producerInitialService");
	}

	/**
	 * Returns the Producer business object.
	 * @return the Producer business object.
	 * @see #setProducer
	 */
	public Producer getProducer() {
		return producer;
	}
	
	/**
	 * Sets the Producer business object.
	 * @param producer the new value for the Producer business object.
	 * @see #getProducer
	 */
	public void setProducer(Producer producer) {
		this.producer = producer;
	}

	/**
	 * Returns the AgentTemplates business object.
	 * @return the AgentTemplates business object.
	 * @see #setAgentTemplates
	 */
	public AgentTemplates getAgentTemplates() {
		return agentTemplates;
	}
	
	/**
	 * Sets the AgentTemplates business object.
	 * @param agentTemplates the new value for the AgentTemplates business object.
	 * @see #getAgentTemplates
	 */
	public void setAgentTemplates(AgentTemplates agentTemplates) {
		this.agentTemplates = agentTemplates;
	}

	/**
	 * Returns the AutoProducerId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AutoProducerId presentation only field.
	 * @see #setAutoProducerId
	 */
	public String getAutoProducerId()
	{
		return autoProducerId;
	}
		
	/**
	 * Sets the AutoProducerId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AutoProducerId presentation only field.
	 * @see #getAutoProducerId
	 */
	public void setAutoProducerId(String value) {
		autoProducerId = value;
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
	 * Returns the TemplateName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TemplateName presentation only field.
	 * @see #setTemplateName
	 */
	public String getTemplateName()
	{
		return templateName;
	}
		
	/**
	 * Sets the TemplateName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TemplateName presentation only field.
	 * @see #getTemplateName
	 */
	public void setTemplateName(String value) {
		templateName = value;
	}



    /**
	 * Returns the JSF UI component for the AgentTemplatesAgtList table.
	 * @return the JSF UI component for the AgentTemplatesAgtList table.
	 */
	public CustomHtmlDataTable getAgentTemplatesAgtListTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AgentTemplatesAgtList"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAgentTemplatesAgtListColumnClasses()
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
	 * Selected rows for agentTemplatesAgtList table.
	 */
	private String agentTemplatesAgtListSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentTemplatesAgtList table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentTemplatesAgtListSelectedRows
	 */
		public String getAgentTemplatesAgtListSelectedRows() {
		return agentTemplatesAgtListSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentTemplatesAgtListClearSelectedRows(ActionEvent e) {
		//agentTemplatesAgtListSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentTemplatesAgtList table. 
	 * @param value the new selected rows.
	 * @see #getAgentTemplatesAgtListSelectedRows
	 */
	public void setAgentTemplatesAgtListSelectedRows(String value) {
		agentTemplatesAgtListSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentTemplatesAgtList.
	 * @return the selected object from table agentTemplatesAgtList.
	 */
	protected AgentTemplatesAgtList getAgentTemplatesAgtListSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentTemplatesAgtListSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentTemplatesAgtList) agentTemplatesAgtListTableModel.get(Integer.parseInt(rowIndex));
	}

	private int agentTemplatesAgtListDataScrollerPage = 1;
    
    public int getAgentTemplatesAgtListDataScrollerPage() {
    	return agentTemplatesAgtListDataScrollerPage;
    }
    
    public void setAgentTemplatesAgtListDataScrollerPage(int page) {
    	this.agentTemplatesAgtListDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agentTemplatesAgtListDataClearSelectedPage() {
    	agentTemplatesAgtListDataScrollerPage = 1;
    }
    
    /**
     *	Set the AgentTemplatesAgtListDataScroller to the last page.
     */
    public void setAgentTemplatesAgtListDataScrollerToLastPage()
    {
    	getAgentTemplatesAgtListTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAgentTemplatesAgtListData()
	{
		return "";
	}



	
	/**
	 * Sorter for agentTemplatesAgtList table.
	 */
	protected SortHelper agentTemplatesAgtListSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentTemplatesAgtList table.
	 * @return the SortHelper object for the AgentTemplatesAgtList table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentTemplatesAgtListSorter() {
		return agentTemplatesAgtListSorter;
	}
	
    /**
	 * Data model for agentTemplatesAgtList table.
	 */
	protected List agentTemplatesAgtListTableModel = null;

    /**
	 * Returns the data model for the agentTemplatesAgtList table.
	 * @return the data model for the agentTemplatesAgtList table.
	 */
	public List getAgentTemplatesAgtListTableModel()
	{	
		List valuesBO = getAgentTemplates().getAgentTemplatesAgtList();

		// Build a new list so sorting doesn't affect business object.
		agentTemplatesAgtListTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentTemplatesAgtListTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentTemplatesAgtListSorter.sort(agentTemplatesAgtListTableModel);

		return agentTemplatesAgtListTableModel;
	}
	

	/**
	 * Build list of choices for producerCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducer(), "companyCode", getProducer().getCompanyCode());
	}
	/**
	 * Build list of choices for autoProducerId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAutoProducerIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "autoProducerID");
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