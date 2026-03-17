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
import com.csc.fsg.life.pplus.producer.bo.DistributorProductLineRecords;
import com.csc.fsg.life.pplus.producer.bo.DistributorProductLineRecordsDistributorProductLineIndex;
import com.csc.fsg.life.pplus.producer.bo.ProductTrainingRecords;
import com.csc.fsg.life.pplus.producer.bo.ProductTrainingRecordsTrainingCourseIndex;
import com.csc.fsg.life.pplus.producer.bo.ProductTrainingRecordsContinuingEducationIndex;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerDistributorProductLinesService;

/**
 * Basic backing bean for the ProducerDistributorProductLines event.
 */
@SuppressWarnings("unused")
public class ProducerDistributorProductLinesBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerDistributorProductLines";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** DistributorProductLineRecords Business Object. */
	protected DistributorProductLineRecords distributorProductLineRecords;
	
	/** ProductTrainingRecords Business Object. */
	protected ProductTrainingRecords productTrainingRecords;
	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property state. */
	protected String state;

	
	/** Presentation only field for property reciprocityStatesArea. */
	protected String reciprocityStatesArea;

	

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
		
		distributorProductLineRecords = (DistributorProductLineRecords)initObject(distributorProductLineRecords, DistributorProductLineRecords.class);
		productTrainingRecords = (ProductTrainingRecords)initObject(productTrainingRecords, ProductTrainingRecords.class);

		
		// Presentation only default values
		state = SelectHelper.getDefaultValue(getUserContext(), "STATE_CODE");
		setInitialized(true);	
	}

	/**
	 * Gets the ProducerDistributorProductLinesService business service.
	 * @return The service.
	 */
	public ProducerDistributorProductLinesService getProducerDistributorProductLinesService() {
		return (ProducerDistributorProductLinesService)getService("producerDistributorProductLinesService");
	}

	/**
	 * Returns the DistributorProductLineRecords business object.
	 * @return the DistributorProductLineRecords business object.
	 * @see #setDistributorProductLineRecords
	 */
	public DistributorProductLineRecords getDistributorProductLineRecords() {
		return distributorProductLineRecords;
	}
	
	/**
	 * Sets the DistributorProductLineRecords business object.
	 * @param distributorProductLineRecords the new value for the DistributorProductLineRecords business object.
	 * @see #getDistributorProductLineRecords
	 */
	public void setDistributorProductLineRecords(DistributorProductLineRecords distributorProductLineRecords) {
		this.distributorProductLineRecords = distributorProductLineRecords;
	}

	/**
	 * Returns the ProductTrainingRecords business object.
	 * @return the ProductTrainingRecords business object.
	 * @see #setProductTrainingRecords
	 */
	public ProductTrainingRecords getProductTrainingRecords() {
		return productTrainingRecords;
	}
	
	/**
	 * Sets the ProductTrainingRecords business object.
	 * @param productTrainingRecords the new value for the ProductTrainingRecords business object.
	 * @see #getProductTrainingRecords
	 */
	public void setProductTrainingRecords(ProductTrainingRecords productTrainingRecords) {
		this.productTrainingRecords = productTrainingRecords;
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
	 * Returns the State presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the State presentation only field.
	 * @see #setState
	 */
	public String getState()
	{
		return state;
	}
		
	/**
	 * Sets the State presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the State presentation only field.
	 * @see #getState
	 */
	public void setState(String value) {
		state = value;
	}

	/**
	 * Returns the ReciprocityStatesArea presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReciprocityStatesArea presentation only field.
	 * @see #setReciprocityStatesArea
	 */
	public String getReciprocityStatesArea()
	{
		return reciprocityStatesArea;
	}
		
	/**
	 * Sets the ReciprocityStatesArea presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReciprocityStatesArea presentation only field.
	 * @see #getReciprocityStatesArea
	 */
	public void setReciprocityStatesArea(String value) {
		reciprocityStatesArea = value;
	}



    /**
	 * Returns the JSF UI component for the DistributorProductLineRecordsDistributorProductLineIndex table.
	 * @return the JSF UI component for the DistributorProductLineRecordsDistributorProductLineIndex table.
	 */
	public CustomHtmlDataTable getDistributorProductLineRecordsDistributorProductLineIndexTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:DistributorProductLineRecordsDistributorProductLineIndex"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getDistributorProductLineRecordsDistributorProductLineIndexColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int distributorProductLineRecordsDistributorProductLineIndexDataScrollerPage = 1;
    
    public int getDistributorProductLineRecordsDistributorProductLineIndexDataScrollerPage() {
    	return distributorProductLineRecordsDistributorProductLineIndexDataScrollerPage;
    }
    
    public void setDistributorProductLineRecordsDistributorProductLineIndexDataScrollerPage(int page) {
    	this.distributorProductLineRecordsDistributorProductLineIndexDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void distributorProductLineRecordsDistributorProductLineIndexDataClearSelectedPage() {
    	distributorProductLineRecordsDistributorProductLineIndexDataScrollerPage = 1;
    }
    
    /**
     *	Set the DistributorProductLineRecordsDistributorProductLineIndexDataScroller to the last page.
     */
    public void setDistributorProductLineRecordsDistributorProductLineIndexDataScrollerToLastPage()
    {
    	getDistributorProductLineRecordsDistributorProductLineIndexTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for distributorProductLineRecordsDistributorProductLineIndex table.
	 */
	protected SortHelper distributorProductLineRecordsDistributorProductLineIndexSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the DistributorProductLineRecordsDistributorProductLineIndex table.
	 * @return the SortHelper object for the DistributorProductLineRecordsDistributorProductLineIndex table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getDistributorProductLineRecordsDistributorProductLineIndexSorter() {
		return distributorProductLineRecordsDistributorProductLineIndexSorter;
	}
	
    /**
	 * Data model for distributorProductLineRecordsDistributorProductLineIndex table.
	 */
	protected List distributorProductLineRecordsDistributorProductLineIndexTableModel = null;

    /**
	 * Returns the data model for the distributorProductLineRecordsDistributorProductLineIndex table.
	 * @return the data model for the distributorProductLineRecordsDistributorProductLineIndex table.
	 */
	public List getDistributorProductLineRecordsDistributorProductLineIndexTableModel()
	{	
		List valuesBO = getDistributorProductLineRecords().getDistributorProductLineRecordsDistributorProductLineIndex();

		// Build a new list so sorting doesn't affect business object.
		distributorProductLineRecordsDistributorProductLineIndexTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			distributorProductLineRecordsDistributorProductLineIndexTableModel.add(valuesBO.get(i));
		}

		// Sort list
		distributorProductLineRecordsDistributorProductLineIndexSorter.sort(distributorProductLineRecordsDistributorProductLineIndexTableModel);

		return distributorProductLineRecordsDistributorProductLineIndexTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the ProductTrainingRecordsTrainingCourseIndex table.
	 * @return the JSF UI component for the ProductTrainingRecordsTrainingCourseIndex table.
	 */
	public CustomHtmlDataTable getProductTrainingRecordsTrainingCourseIndexTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ProductTrainingRecordsTrainingCourseIndex"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getProductTrainingRecordsTrainingCourseIndexColumnClasses()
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

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int productTrainingRecordsTrainingCourseIndexDataScrollerPage = 1;
    
    public int getProductTrainingRecordsTrainingCourseIndexDataScrollerPage() {
    	return productTrainingRecordsTrainingCourseIndexDataScrollerPage;
    }
    
    public void setProductTrainingRecordsTrainingCourseIndexDataScrollerPage(int page) {
    	this.productTrainingRecordsTrainingCourseIndexDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void productTrainingRecordsTrainingCourseIndexDataClearSelectedPage() {
    	productTrainingRecordsTrainingCourseIndexDataScrollerPage = 1;
    }
    
    /**
     *	Set the ProductTrainingRecordsTrainingCourseIndexDataScroller to the last page.
     */
    public void setProductTrainingRecordsTrainingCourseIndexDataScrollerToLastPage()
    {
    	getProductTrainingRecordsTrainingCourseIndexTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for productTrainingRecordsTrainingCourseIndex table.
	 */
	protected SortHelper productTrainingRecordsTrainingCourseIndexSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProductTrainingRecordsTrainingCourseIndex table.
	 * @return the SortHelper object for the ProductTrainingRecordsTrainingCourseIndex table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProductTrainingRecordsTrainingCourseIndexSorter() {
		return productTrainingRecordsTrainingCourseIndexSorter;
	}
	
    /**
	 * Data model for productTrainingRecordsTrainingCourseIndex table.
	 */
	protected List productTrainingRecordsTrainingCourseIndexTableModel = null;

    /**
	 * Returns the data model for the productTrainingRecordsTrainingCourseIndex table.
	 * @return the data model for the productTrainingRecordsTrainingCourseIndex table.
	 */
	public List getProductTrainingRecordsTrainingCourseIndexTableModel()
	{	
		List valuesBO = getProductTrainingRecords().getProductTrainingRecordsTrainingCourseIndex();

		// Build a new list so sorting doesn't affect business object.
		productTrainingRecordsTrainingCourseIndexTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			productTrainingRecordsTrainingCourseIndexTableModel.add(valuesBO.get(i));
		}

		// Sort list
		productTrainingRecordsTrainingCourseIndexSorter.sort(productTrainingRecordsTrainingCourseIndexTableModel);

		return productTrainingRecordsTrainingCourseIndexTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the ProductTrainingRecordsContinuingEducationIndex table.
	 * @return the JSF UI component for the ProductTrainingRecordsContinuingEducationIndex table.
	 */
	public CustomHtmlDataTable getProductTrainingRecordsContinuingEducationIndexTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ProductTrainingRecordsContinuingEducationIndex"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getProductTrainingRecordsContinuingEducationIndexColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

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

	private int productTrainingRecordsContinuingEducationIndexDataScrollerPage = 1;
    
    public int getProductTrainingRecordsContinuingEducationIndexDataScrollerPage() {
    	return productTrainingRecordsContinuingEducationIndexDataScrollerPage;
    }
    
    public void setProductTrainingRecordsContinuingEducationIndexDataScrollerPage(int page) {
    	this.productTrainingRecordsContinuingEducationIndexDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void productTrainingRecordsContinuingEducationIndexDataClearSelectedPage() {
    	productTrainingRecordsContinuingEducationIndexDataScrollerPage = 1;
    }
    
    /**
     *	Set the ProductTrainingRecordsContinuingEducationIndexDataScroller to the last page.
     */
    public void setProductTrainingRecordsContinuingEducationIndexDataScrollerToLastPage()
    {
    	getProductTrainingRecordsContinuingEducationIndexTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for productTrainingRecordsContinuingEducationIndex table.
	 */
	protected SortHelper productTrainingRecordsContinuingEducationIndexSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProductTrainingRecordsContinuingEducationIndex table.
	 * @return the SortHelper object for the ProductTrainingRecordsContinuingEducationIndex table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProductTrainingRecordsContinuingEducationIndexSorter() {
		return productTrainingRecordsContinuingEducationIndexSorter;
	}
	
    /**
	 * Data model for productTrainingRecordsContinuingEducationIndex table.
	 */
	protected List productTrainingRecordsContinuingEducationIndexTableModel = null;

    /**
	 * Returns the data model for the productTrainingRecordsContinuingEducationIndex table.
	 * @return the data model for the productTrainingRecordsContinuingEducationIndex table.
	 */
	public List getProductTrainingRecordsContinuingEducationIndexTableModel()
	{	
		List valuesBO = getProductTrainingRecords().getProductTrainingRecordsContinuingEducationIndex();

		// Build a new list so sorting doesn't affect business object.
		productTrainingRecordsContinuingEducationIndexTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			productTrainingRecordsContinuingEducationIndexTableModel.add(valuesBO.get(i));
		}

		// Sort list
		productTrainingRecordsContinuingEducationIndexSorter.sort(productTrainingRecordsContinuingEducationIndexTableModel);

		return productTrainingRecordsContinuingEducationIndexTableModel;
	}
	

	/**
	 * Build list of choices for state.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "STATE_CODE");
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