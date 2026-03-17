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
import com.csc.fsg.life.pplus.arch.bo.PrcgxPrhiModel;



// business services
import com.csc.fsg.life.pplus.arch.service.ProductGroupIndexService;

/**
 * Basic backing bean for the ProductGroupIndex event.
 */
@SuppressWarnings("unused")
public class ProductGroupIndexBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProductGroupIndex";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object PrcgxPrhiModel. */
	protected List prcgxPrhiModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property productOrGroup. */
	protected String productOrGroup;

	
	/** Presentation only field for property compElemntOrGrp. */
	protected org.primefaces.model.DualListModel compElemntOrGrpDualList;

	
	/** Presentation only field for property lastChangeOperator. */
	protected String lastChangeOperator;

	
	/** Presentation only field for property lastChangeDate. */
	protected String lastChangeDate;

	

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
		

		setInitialized(true);	
	}

	/**
	 * Gets the ProductGroupIndexService business service.
	 * @return The service.
	 */
	public ProductGroupIndexService getProductGroupIndexService() {
		return (ProductGroupIndexService)getService("productGroupIndexService");
	}

	/**
	 * Returns the list of PrcgxPrhiModel objects. 
	 * @return the list of PrcgxPrhiModel objects. 
	 */
	public List getPrcgxPrhiModel() {
		return prcgxPrhiModel;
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
	 * Returns the ProductOrGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProductOrGroup presentation only field.
	 * @see #setProductOrGroup
	 */
	public String getProductOrGroup()
	{
		return productOrGroup;
	}
		
	/**
	 * Sets the ProductOrGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProductOrGroup presentation only field.
	 * @see #getProductOrGroup
	 */
	public void setProductOrGroup(String value) {
		productOrGroup = value;
	}

	
	public org.primefaces.model.DualListModel getCompElemntOrGrpDualList()
	{
		return compElemntOrGrpDualList;
	}
	
	public void setCompElemntOrGrpDualList(org.primefaces.model.DualListModel value) {

		compElemntOrGrpDualList = value;
	}

	/**
	 * Returns the LastChangeOperator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChangeOperator presentation only field.
	 * @see #setLastChangeOperator
	 */
	public String getLastChangeOperator()
	{
		return lastChangeOperator;
	}
		
	/**
	 * Sets the LastChangeOperator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChangeOperator presentation only field.
	 * @see #getLastChangeOperator
	 */
	public void setLastChangeOperator(String value) {
		lastChangeOperator = value;
	}

	/**
	 * Returns the LastChangeDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChangeDate presentation only field.
	 * @see #setLastChangeDate
	 */
	public String getLastChangeDate()
	{
		return lastChangeDate;
	}
		
	/**
	 * Sets the LastChangeDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChangeDate presentation only field.
	 * @see #getLastChangeDate
	 */
	public void setLastChangeDate(String value) {
		lastChangeDate = value;
	}



    /**
	 * Returns the JSF UI component for the PrcgxPrhiModel table.
	 * @return the JSF UI component for the PrcgxPrhiModel table.
	 */
	public CustomHtmlDataTable getPrcgxPrhiModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PrcgxPrhiModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPrcgxPrhiModelColumnClasses()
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
	 * Selected rows for prcgxPrhiModel table.
	 */
	private String prcgxPrhiModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PrcgxPrhiModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPrcgxPrhiModelSelectedRows
	 */
		public String getPrcgxPrhiModelSelectedRows() {
		return prcgxPrhiModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void prcgxPrhiModelClearSelectedRows(ActionEvent e) {
		//prcgxPrhiModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PrcgxPrhiModel table. 
	 * @param value the new selected rows.
	 * @see #getPrcgxPrhiModelSelectedRows
	 */
	public void setPrcgxPrhiModelSelectedRows(String value) {
		prcgxPrhiModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table prcgxPrhiModel.
	 * @return the selected object from table prcgxPrhiModel.
	 */
	protected PrcgxPrhiModel getPrcgxPrhiModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPrcgxPrhiModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PrcgxPrhiModel) prcgxPrhiModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int prcgxPrhiModelDataScrollerPage = 1;
    
    public int getPrcgxPrhiModelDataScrollerPage() {
    	return prcgxPrhiModelDataScrollerPage;
    }
    
    public void setPrcgxPrhiModelDataScrollerPage(int page) {
    	this.prcgxPrhiModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void prcgxPrhiModelDataClearSelectedPage() {
    	prcgxPrhiModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the PrcgxPrhiModelDataScroller to the last page.
     */
    public void setPrcgxPrhiModelDataScrollerToLastPage()
    {
    	getPrcgxPrhiModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportPrcgxPrhiModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for prcgxPrhiModel table.
	 */
	protected SortHelper prcgxPrhiModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PrcgxPrhiModel table.
	 * @return the SortHelper object for the PrcgxPrhiModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPrcgxPrhiModelSorter() {
		return prcgxPrhiModelSorter;
	}
	
    /**
	 * Data model for prcgxPrhiModel table.
	 */
	protected List prcgxPrhiModelTableModel = null;

    /**
	 * Returns the data model for the prcgxPrhiModel table.
	 * @return the data model for the prcgxPrhiModel table.
	 */
	public List getPrcgxPrhiModelTableModel()
	{	
		List valuesBO = getPrcgxPrhiModel();

		// Build a new list so sorting doesn't affect business object.
		prcgxPrhiModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			prcgxPrhiModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		prcgxPrhiModelSorter.sort(prcgxPrhiModelTableModel);

		return prcgxPrhiModelTableModel;
	}
	

	/**
	 * Build list of choices for productOrGroup.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductOrGroupOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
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