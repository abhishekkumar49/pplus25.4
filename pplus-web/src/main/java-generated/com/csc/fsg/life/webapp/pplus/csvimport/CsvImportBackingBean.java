package com.csc.fsg.life.webapp.pplus.csvimport;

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



// business services
import com.csc.fsg.life.pplus.arch.service.CsvImportService;

/**
 * Basic backing bean for the CsvImport event.
 */
@SuppressWarnings("unused")
public class CsvImportBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "CsvImport";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "ADD";
	
	/** List supporting table for object OutputSummary. */
	protected List outputSummary = new ArrayList();


	
	/** Presentation only field for property uploadedFilesList. */
	protected List<String> uploadedFilesList;

	
	/** Presentation only field for property importPercentageComplete. */
	protected Double importPercentageComplete;

	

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
	 * Gets the CsvImportService business service.
	 * @return The service.
	 */
	public CsvImportService getCsvImportService() {
		return (CsvImportService)getService("csvImportService");
	}

	/**
	 * Returns the list of OutputSummary objects. 
	 * @return the list of OutputSummary objects. 
	 */
	public List getOutputSummary() {
		return outputSummary;
	}

	/**
	 * Returns the UploadedFilesList presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the UploadedFilesList presentation only field.
	 * @see #setUploadedFilesList
	 */
	public List<String> getUploadedFilesList()
	{
		return uploadedFilesList;
	}
		
	/**
	 * Sets the UploadedFilesList presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the UploadedFilesList presentation only field.
	 * @see #getUploadedFilesList
	 */
	public void setUploadedFilesList(List<String> value) {
		uploadedFilesList = value;
	}

	/**
	 * Returns the ImportPercentageComplete presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ImportPercentageComplete presentation only field.
	 * @see #setImportPercentageComplete
	 */
	public Double getImportPercentageComplete()
	{
		return importPercentageComplete;
	}
		
	/**
	 * Sets the ImportPercentageComplete presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ImportPercentageComplete presentation only field.
	 * @see #getImportPercentageComplete
	 */
	public void setImportPercentageComplete(Double value) {
		importPercentageComplete = value;
	}



    /**
	 * Returns the JSF UI component for the OutputSummary table.
	 * @return the JSF UI component for the OutputSummary table.
	 */
	public CustomHtmlDataTable getOutputSummaryTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:OutputSummary"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getOutputSummaryColumnClasses()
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
	 * Selected rows for outputSummary table.
	 */
	private String outputSummarySelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the OutputSummary table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setOutputSummarySelectedRows
	 */
		public String getOutputSummarySelectedRows() {
		return outputSummarySelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void outputSummaryClearSelectedRows(ActionEvent e) {
		//outputSummarySelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the OutputSummary table. 
	 * @param value the new selected rows.
	 * @see #getOutputSummarySelectedRows
	 */
	public void setOutputSummarySelectedRows(String value) {
		outputSummarySelectedRows = value;
	}
	
	/**
	 * Get the selected object from table outputSummary.
	 * @return the selected object from table outputSummary.
	 */
	protected CsvImportReportPresentation getOutputSummarySelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getOutputSummarySelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (CsvImportReportPresentation) outputSummaryTableModel.get(Integer.parseInt(rowIndex));
	}

	private int outputSummaryDataScrollerPage = 1;
    
    public int getOutputSummaryDataScrollerPage() {
    	return outputSummaryDataScrollerPage;
    }
    
    public void setOutputSummaryDataScrollerPage(int page) {
    	this.outputSummaryDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void outputSummaryDataClearSelectedPage() {
    	outputSummaryDataScrollerPage = 1;
    }
    
    /**
     *	Set the OutputSummaryDataScroller to the last page.
     */
    public void setOutputSummaryDataScrollerToLastPage()
    {
    	getOutputSummaryTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportOutputSummaryData()
	{
		return "";
	}



	
	/**
	 * Sorter for outputSummary table.
	 */
	protected SortHelper outputSummarySorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the OutputSummary table.
	 * @return the SortHelper object for the OutputSummary table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getOutputSummarySorter() {
		return outputSummarySorter;
	}
	
    /**
	 * Data model for outputSummary table.
	 */
	protected List outputSummaryTableModel = null;

    /**
	 * Returns the data model for the outputSummary table.
	 * @return the data model for the outputSummary table.
	 */
	public List getOutputSummaryTableModel()
	{	
		List valuesBO = getOutputSummary();

		// Build a new list so sorting doesn't affect business object.
		outputSummaryTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			outputSummaryTableModel.add(valuesBO.get(i));
		}

		// Sort list
		outputSummarySorter.sort(outputSummaryTableModel);

		return outputSummaryTableModel;
	}
	

	/**
	 * Build list of choices for uploadedFilesList.
	 * @return the list of choices.
	 */
	public List<SelectItem> getUploadedFilesListOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for outputSummaryEntityTypeText.
	 * @return the list of choices.
	 */
	public List<SelectItem> getOutputSummaryEntityTypeTextOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), CsvImportReportPresentation.class, "entityTypeText");
	}
	protected String componentsToRerenderOnFileUpload;
	
	/**
	 * @return Comma-delimited list of components to be rerendered on uploading a file.
	 */
	public String getComponentsToRerenderOnFileUpload() {	
		if(componentsToRerenderOnFileUpload == null || componentsToRerenderOnFileUpload.trim().equals(""))
			return ":mainform";
		return componentsToRerenderOnFileUpload;
	}
	
	/**
	 * Set the Comma-delimited list of components to be rerendered on uploading a file.
	 */
	public void setComponentsToRerenderOnFileUpload(String value) {
		componentsToRerenderOnFileUpload = value;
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