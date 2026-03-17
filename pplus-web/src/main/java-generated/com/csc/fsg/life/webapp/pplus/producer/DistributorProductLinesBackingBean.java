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
import com.csc.fsg.life.pplus.arch.bo.Distributor_product_lineModel;
import com.csc.fsg.life.pplus.producer.bo.DistributorProdLineRecord;



// business services
import com.csc.fsg.life.pplus.arch.service.DistributorProductLinesService;

/**
 * Basic backing bean for the DistributorProductLines event.
 */
@SuppressWarnings("unused")
public class DistributorProductLinesBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "DistributorProductLines";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object Distributor_product_lineModel. */
	protected List distributor_product_lineModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property productLine. */
	protected String productLine;

	
	/** Presentation only field for property lastChangeOperator. */
	protected String lastChangeOperator;

	
	/** Presentation only field for property lastChangeDate. */
	protected Date lastChangeDate;

	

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
		productLine = SelectHelper.getDefaultValue(getUserContext(), "PRODUCT_LINE");
		setInitialized(true);	
	}

	/**
	 * Gets the DistributorProductLinesService business service.
	 * @return The service.
	 */
	public DistributorProductLinesService getDistributorProductLinesService() {
		return (DistributorProductLinesService)getService("distributorProductLinesService");
	}

	/**
	 * Returns the list of Distributor_product_lineModel objects. 
	 * @return the list of Distributor_product_lineModel objects. 
	 */
	public List getDistributor_product_lineModel() {
		return distributor_product_lineModel;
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
	 * Returns the ProductLine presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProductLine presentation only field.
	 * @see #setProductLine
	 */
	public String getProductLine()
	{
		return productLine;
	}
		
	/**
	 * Sets the ProductLine presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProductLine presentation only field.
	 * @see #getProductLine
	 */
	public void setProductLine(String value) {
		productLine = value;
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
	public Date getLastChangeDate()
	{
		return lastChangeDate;
	}
		
	/**
	 * Sets the LastChangeDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChangeDate presentation only field.
	 * @see #getLastChangeDate
	 */
	public void setLastChangeDate(Date value) {
		lastChangeDate = value;
	}



    /**
	 * Returns the JSF UI component for the Distributor_product_lineModel table.
	 * @return the JSF UI component for the Distributor_product_lineModel table.
	 */
	public CustomHtmlDataTable getDistributor_product_lineModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:Distributor_product_lineModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getDistributor_product_lineModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for distributor_product_lineModel table.
	 */
	private String distributor_product_lineModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the Distributor_product_lineModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setDistributor_product_lineModelSelectedRows
	 */
		public String getDistributor_product_lineModelSelectedRows() {
		return distributor_product_lineModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void distributor_product_lineModelClearSelectedRows(ActionEvent e) {
		//distributor_product_lineModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the Distributor_product_lineModel table. 
	 * @param value the new selected rows.
	 * @see #getDistributor_product_lineModelSelectedRows
	 */
	public void setDistributor_product_lineModelSelectedRows(String value) {
		distributor_product_lineModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table distributor_product_lineModel.
	 * @return the selected object from table distributor_product_lineModel.
	 */
	protected Distributor_product_lineModel getDistributor_product_lineModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getDistributor_product_lineModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (Distributor_product_lineModel) distributor_product_lineModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int distributor_product_lineModelDataScrollerPage = 1;
    
    public int getDistributor_product_lineModelDataScrollerPage() {
    	return distributor_product_lineModelDataScrollerPage;
    }
    
    public void setDistributor_product_lineModelDataScrollerPage(int page) {
    	this.distributor_product_lineModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void distributor_product_lineModelDataClearSelectedPage() {
    	distributor_product_lineModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the Distributor_product_lineModelDataScroller to the last page.
     */
    public void setDistributor_product_lineModelDataScrollerToLastPage()
    {
    	getDistributor_product_lineModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportDistributor_product_lineModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for distributor_product_lineModel table.
	 */
	protected SortHelper distributor_product_lineModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Distributor_product_lineModel table.
	 * @return the SortHelper object for the Distributor_product_lineModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getDistributor_product_lineModelSorter() {
		return distributor_product_lineModelSorter;
	}
	
    /**
	 * Data model for distributor_product_lineModel table.
	 */
	protected List distributor_product_lineModelTableModel = null;

    /**
	 * Returns the data model for the distributor_product_lineModel table.
	 * @return the data model for the distributor_product_lineModel table.
	 */
	public List getDistributor_product_lineModelTableModel()
	{	
		List valuesBO = getDistributor_product_lineModel();

		// Build a new list so sorting doesn't affect business object.
		distributor_product_lineModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			distributor_product_lineModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		distributor_product_lineModelSorter.sort(distributor_product_lineModelTableModel);

		return distributor_product_lineModelTableModel;
	}
	

	/**
	 * Build list of choices for productLine.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductLineOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PRODUCT_LINE");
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