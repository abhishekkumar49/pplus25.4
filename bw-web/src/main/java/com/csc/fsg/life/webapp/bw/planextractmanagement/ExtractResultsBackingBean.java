package com.csc.fsg.life.webapp.bw.planextractmanagement;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

import jakarta.faces.context.FacesContext;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.primefaces.component.datatable.DataTable;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtract;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractHeader;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractInfo;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractRequest;
import com.csc.fsg.life.bw.planextractmanagement.bo.ReturnDataRow;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.security.authorization.permissions.PermissionsList;
import com.csc.fsg.life.security.authorization.resourceidentity.ButtonAclIdentity;
import com.csc.fsg.life.webapp.bw.common.BWBaseBackingBean;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.SortHelper;

/* Modifications: T0180, PPREL14-220, ENH1220P */

/**
 * Basic backing bean for the ExtractResults event.
 */
public class ExtractResultsBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ExtractResults";

	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	public static final String COLUMN_TYPE_STRING    = "String";
	
	/** Non-Business Object field for property groupId. */
	protected String groupId;
	/** Non-Business Object field for property effectiveDate. */
	protected String effectiveDate;
	private List<ExtractLayoutBean> fields;
	private DataTable dataTable;
	private FacesErrorUtil errorUtil = null;
	/**
	 * Data model for tableRows table.
	 */
	private List<ReturnDataRow> tableRow = null;
	
	/** List supporting table columns for object TableColumnHeader. */
	private List<PlanExtractHeader> tableColumns = new ArrayList<PlanExtractHeader>();

	/**
	 * Data model for tableRows table.
	 */
	private List<ReturnDataRow> tableRowsDataModel = new ArrayList<ReturnDataRow>();
	
	private boolean columnDataRendered = false;
	
	/**
	 * @return the dataTable
	 */
	public DataTable getDataTable() {
		return dataTable;
	}
	/**
	 * @param dataTable the dataTable to set
	 */
	public void setDataTable(DataTable dataTable) {
		this.dataTable = dataTable;
	}

	/**
	 * @return the fields
	 */
	public List<ExtractLayoutBean> getFields() {
		return fields;
	}
	
	/**
	 * @param fields the fields to set
	 */
	public void setFields(List<ExtractLayoutBean> fields) {
		this.fields = fields;
	}

	/**
	 * @return the tableRow
	 */
	public List<ReturnDataRow> getTableRow() {
		return tableRow;
	}
	
	
	
	/**
	 * @return the list of TableColumnHeader objects. 
	 * @throws WebServiceException 
	 */
	public List<PlanExtractHeader> getTableColumns() throws WebServiceException {
			return tableColumns;
	}

	/**
	 * @param tableColumns the tableColumns to set
	 */
	public void setTableColumns(List<PlanExtractHeader> tableColumns) {
		this.tableColumns = tableColumns;
	}
	
	/**
	 * Default constructor.
	 */
	public ExtractResultsBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.bw.planextractmanagement.ExtractResults");
	}
	
	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException	{
		if (isInitialized())
			return;
		super.init(); 
		submitAuthority = checkAuthority();
		
		setColumnDataRendered(true);
		initializePageElements();
		setInitialized(true);	
	}

	/**
	 * Initialize the page fields
	 */
	private void initializePageElements() {
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		if (userContext != null && userContext.getPlanExtractInfo() != null) {
			setGroupId(userContext.getPlanExtractInfo().getGroupIdName());
			setEffectiveDate(userContext.getPlanExtractInfo().getEffectiveDate());
		}
	}
	
	/**
	 * Fetch the input data for Plan Extract
	 * @throws WebServiceException
	 */	
	private void fetchPlanExtractData() throws WebServiceException {
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		PlanExtract request = (PlanExtract) getBean("planExtract");
		
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		PlanExtractInfo sourceInfo = (PlanExtractInfo) getBean("planExtractInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
		if(userContext != null && userContext.getPlanExtractInfo() != null)
			sourceInfo.setSourceInfoOid(userContext.getPlanExtractInfo().getSourceInfoOid());
		
		PlanExtractRequest planExtractRequest = (PlanExtractRequest) getBean("planExtractRequest");
		planExtractRequest.setSourceInfo(sourceInfo);
		planExtractRequest.setTransRefGUID("PlanHier");
		planExtractRequest.setTransType("100");
		planExtractRequest.setTransSubType("view");
		request.setPlanExtractRequest(planExtractRequest);
		try {
			// Invoke Plan Inclusion Web Service
			PlanExtract response = (PlanExtract) getStub().process(request);
			if (response != null 
					&& response.getPlanExtractResponse() != null 
					&& response.getPlanExtractResponse().getPlanHierReturn() != null 
					&& response.getPlanExtractResponse().getPlanHierReturn().getReturnHeaders() != null) {
				
				setTableColumns(Arrays.asList(response.getPlanExtractResponse().getPlanHierReturn().getReturnHeaders()));
				setTableRow(response.getPlanExtractResponse().getPlanHierReturn().getReturnData());
				setColumnDataRendered(false);
				if (response.getPlanExtractResponse().getMoreIndicator() != null
						&& response.getPlanExtractResponse().getMoreIndicator().equalsIgnoreCase("yes")) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("search_refinement_required", ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount()));
				}
			} else {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_data"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
		}
	}
	
	private void setTableRow(List<ReturnDataRow> returnData) {
		this.tableRow = returnData;
		
	}
	
	public void createResults() throws WebServiceException {
		if (tableColumns.size() == 0) {
			fetchPlanExtractData();
		}
	}
	
	/**
	 * @return the tableRowsDataModel
	 */
	public List<ReturnDataRow> getTableRowsDataModel() {
		// Build a new list so sorting doesn't affect business object.
		tableRowsDataModel = new ArrayList<ReturnDataRow>();
			if (getTableRow() != null) {
				tableRowsDataModel.addAll(tableRow);
		}
		return tableRowsDataModel;
	}

	/**
	 * @param tableRowsDataModel the tableRowsDataModel to set
	 */
	public void setTableRowsDataModel(List<ReturnDataRow> tableRowsData) {
		this.tableRowsDataModel = tableRowsData;
	}
	
	/**
	 * @return the columnDataRendered
	 */
	public boolean isColumnDataRendered() {
		return columnDataRendered;
	}
	
	/**
	 * @param columnDataRendered the columnDataRendered to set
	 */
	public void setColumnDataRendered(boolean columnDataRendered) {
		this.columnDataRendered = columnDataRendered;
	}
	/**
	 * Returns the GroupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GroupId presentation only field.
	 * @see #setGroupId
	 */
	public String getGroupId()
	{
		return groupId;
	}
		
	/**
	 * Sets the GroupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GroupId presentation only field.
	 * @see #getGroupId
	 */
	public void setGroupId(String value)
	{
		groupId = value;
	}

	/**
	 * Returns the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffectiveDate presentation only field.
	 * @see #setEffectiveDate
	 */
	public String getEffectiveDate()
	{
		return effectiveDate;
	}
		
	/**
	 * Sets the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffectiveDate presentation only field.
	 * @see #getEffectiveDate
	 */
	public void setEffectiveDate(String value)
	{
		effectiveDate = value;
	}

	/**
	 * Sorter for tableRow table.
	 */
	protected SortHelper tableRowSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TableRow table.
	 * @return the SortHelper object for the TableRow table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTableRowSorter() {
		return tableRowSorter;
	}
	
	/**
	 * Sorter for MultiCriterion table.
	 */
	protected DynamicTableSortHelper tableColumnsSorter = new DynamicTableSortHelper();

    /**
	 * @return the DynamicTableSortHelper object for the TableReturnValue table.
	 */
	public DynamicTableSortHelper getTableColumnsSorter() {
		return tableColumnsSorter;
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
	 * Returns Use Case ID used for security for this page.
	 * 
	 * @return Use Case ID used for security for this page.
	 */
	@Override
	public String getUseCaseId()
	{
		return USE_CASE_ID;
	}

	/**
	 * Returns the business event type for this event.
	 * 
	 * @return the business event type for this event.
	 */
	@Override
	public String getBusinessEventType() {
		return BUSINESS_EVENT_TYPE;
	}
	
	public String generateCSVFile() {
		FacesContext facesContext = FacesContext.getCurrentInstance();
		String encodingType = "UTF-8";
		try {
			HttpServletResponse response = (HttpServletResponse) facesContext
					.getExternalContext().getResponse();
			OutputStream os = response.getOutputStream();
			OutputStreamWriter osw = new OutputStreamWriter(os, encodingType);
			PrintWriter writer = new PrintWriter(osw);
			if (tableColumns != null ) {
				for (PlanExtractHeader column :tableColumns) {
					writer.append(column.getColumnHeader()+",");
				}
				writer.append('\n');
			}
			if (tableRowsDataModel.size() > 0) {
				for (ReturnDataRow row :tableRowsDataModel) {
					for (String rowData :row.getColumnData()) {
						writer.append(rowData);
						writer.append(',');
					}
					writer.append('\n');
				}
			}
			response.setContentType("text/csv");
			response.setHeader("Expires", "0");
			response.setHeader("Cache-Control",
					"must-revalidate, post-check=0, pre-check=0");
			response.setHeader("Pragma", "public");
			response.setHeader("Content-disposition",
					"attachment;filename=extractResults.csv");

			writer.flush();
			response.getOutputStream().flush();
			writer.close();
			facesContext.responseComplete();
		} catch (IOException e1) {
			e1.printStackTrace();
			return "failure";
		}
		return "success";
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button. Cancels all the Result
	 * changes
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("ExtractResultsBackingBean");
		return "EXTRACT_RESULTS";
	}
	
	public boolean isCmdCreateResultsAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "createResults");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
	public boolean isCmdExportAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "export");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
}

/**
 * This Class is responsible for the sorting of the column data of the
 * dynamically selected Multi Criterion Table.
 */
class DynamicTableSortHelper extends SortHelper {
	
	/**
	 * Do the sort on the specified list of objects.
	 * 
	 * @param objects
	 *            The list of objects.
	 * @param tableColumns
	 *            The list of table columns.
	 */
    @SuppressWarnings("unchecked")
	public void sort(List objects, List<PlanExtractHeader> tableColumns) {
    	if (sort != null && !sort.trim().equals("")) {
    		//sort = "0";
    		Collections.sort(objects, new DynamicTableComparator(tableColumns, Integer.valueOf(sort).intValue()));
        	if (!ascending) {
        		Collections.reverse(objects);
        	}
    	}
    }
} // End Class DynamicTableSortHelper

/**
 * This Class is responsible for comparing any two rows of the dynamically
 * selected Multi Criterion Table.
 */
class DynamicTableComparator implements Comparator<String[][]> {
	
	private String colType;
	private int index;
	
	public DynamicTableComparator(List<PlanExtractHeader> columns, int index) {
		setColumnType(columns, index);
	}
	
	private void setColumnType(List<PlanExtractHeader> columns, int index) {
    	if (columns != null && columns.size() > 0 && index >= 0) {
    		this.colType = columns.get(index).getColumnType();
    		this.index = index;
    	}
    }
	
	
	@Override
	public int compare(String[][] o1, String[][] o2) {
		if (colType.equalsIgnoreCase(ExtractResultsBackingBean.COLUMN_TYPE_STRING)) {
			
		}
		return 0;
	}
} // End Class DynamicTableComparator

