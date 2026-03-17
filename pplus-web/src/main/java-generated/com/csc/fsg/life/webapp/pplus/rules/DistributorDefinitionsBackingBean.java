package com.csc.fsg.life.webapp.pplus.rules;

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
import com.csc.fsg.life.pplus.arch.bo.Distributor_definitionModel;




/**
 * Basic backing bean for the DistributorDefinitions event.
 */
@SuppressWarnings("unused")
public class DistributorDefinitionsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "DistributorDefinitions";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object Distributor_definitionModel. */
	protected List distributor_definitionModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property producerType. */
	protected String producerType;

	
	/** Presentation only field for property hierarchyLevel. */
	protected Long hierarchyLevel;

	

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
		

		
		// Presentation only default values
		producerType = SelectHelper.getDefaultValue(getUserContext(), "AgentType");
		setInitialized(true);	
	}


	/**
	 * Returns the list of Distributor_definitionModel objects. 
	 * @return the list of Distributor_definitionModel objects. 
	 */
	public List getDistributor_definitionModel() {
		return distributor_definitionModel;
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
	 * Returns the ProducerType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerType presentation only field.
	 * @see #setProducerType
	 */
	public String getProducerType()
	{
		return producerType;
	}
		
	/**
	 * Sets the ProducerType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerType presentation only field.
	 * @see #getProducerType
	 */
	public void setProducerType(String value) {
		producerType = value;
	}

	/**
	 * Returns the HierarchyLevel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HierarchyLevel presentation only field.
	 * @see #setHierarchyLevel
	 */
	public Long getHierarchyLevel()
	{
		return hierarchyLevel;
	}
		
	/**
	 * Sets the HierarchyLevel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HierarchyLevel presentation only field.
	 * @see #getHierarchyLevel
	 */
	public void setHierarchyLevel(Long value) {
		hierarchyLevel = value;
	}



    /**
	 * Returns the JSF UI component for the Distributor_definitionModel table.
	 * @return the JSF UI component for the Distributor_definitionModel table.
	 */
	public CustomHtmlDataTable getDistributor_definitionModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:Distributor_definitionModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getDistributor_definitionModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for distributor_definitionModel table.
	 */
	private String distributor_definitionModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the Distributor_definitionModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setDistributor_definitionModelSelectedRows
	 */
		public String getDistributor_definitionModelSelectedRows() {
		return distributor_definitionModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void distributor_definitionModelClearSelectedRows(ActionEvent e) {
		//distributor_definitionModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the Distributor_definitionModel table. 
	 * @param value the new selected rows.
	 * @see #getDistributor_definitionModelSelectedRows
	 */
	public void setDistributor_definitionModelSelectedRows(String value) {
		distributor_definitionModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table distributor_definitionModel.
	 * @return the selected object from table distributor_definitionModel.
	 */
	protected Distributor_definitionModel getDistributor_definitionModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getDistributor_definitionModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (Distributor_definitionModel) distributor_definitionModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int distributor_definitionModelDataScrollerPage = 1;
    
    public int getDistributor_definitionModelDataScrollerPage() {
    	return distributor_definitionModelDataScrollerPage;
    }
    
    public void setDistributor_definitionModelDataScrollerPage(int page) {
    	this.distributor_definitionModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void distributor_definitionModelDataClearSelectedPage() {
    	distributor_definitionModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the Distributor_definitionModelDataScroller to the last page.
     */
    public void setDistributor_definitionModelDataScrollerToLastPage()
    {
    	getDistributor_definitionModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for distributor_definitionModel table.
	 */
	protected SortHelper distributor_definitionModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Distributor_definitionModel table.
	 * @return the SortHelper object for the Distributor_definitionModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getDistributor_definitionModelSorter() {
		return distributor_definitionModelSorter;
	}
	
    /**
	 * Data model for distributor_definitionModel table.
	 */
	protected List distributor_definitionModelTableModel = null;

    /**
	 * Returns the data model for the distributor_definitionModel table.
	 * @return the data model for the distributor_definitionModel table.
	 */
	public List getDistributor_definitionModelTableModel()
	{	
		List valuesBO = getDistributor_definitionModel();

		// Build a new list so sorting doesn't affect business object.
		distributor_definitionModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			distributor_definitionModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		distributor_definitionModelSorter.sort(distributor_definitionModelTableModel);

		return distributor_definitionModelTableModel;
	}
	

	/**
	 * Build list of choices for producerType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AgentType");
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