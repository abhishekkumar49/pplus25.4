package com.csc.fsg.life.webapp.bw.tablemanagement;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.UnselectEvent;
import org.primefaces.model.file.UploadedFile;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.tablemanagement.bo.TableAccessCriteria;
import com.csc.fsg.life.bw.tablemanagement.bo.TableColumnHeader;
import com.csc.fsg.life.bw.tablemanagement.bo.TableData;
import com.csc.fsg.life.bw.tablemanagement.bo.TableDataRowInfo;
import com.csc.fsg.life.bw.tablemanagement.bo.TableInfo;
import com.csc.fsg.life.bw.tablemanagement.bo.TableManagement;
import com.csc.fsg.life.bw.tablemanagement.bo.TableRequest;
import com.csc.fsg.life.bw.tablemanagement.bo.TableReturnValue;
import com.csc.fsg.life.bw.tablemanagement.bo.TableRow;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.security.authorization.permissions.PermissionsList;
import com.csc.fsg.life.security.authorization.resourceidentity.ButtonAclIdentity;
import com.csc.fsg.life.webapp.bw.common.BWBaseBackingBean;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.SortHelper;

/* Modifications: T0180, PPLUS-620, ENH1220P, PPLUSDEV-4927, PPLUSDEV-4826, T0234 */

/**
 * Basic backing bean for the MultiCriterionTable event.
 *
 * @author hbhakuni
 */
public class MultiCriterionTableBackingBean extends BWBaseBackingBean implements
		LifeInitBean {
	
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "MultiCriterionTable";

	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	private FacesErrorUtil errorUtil = null;
	
	/** List supporting table for object TableAccessCriteria. */
	private List<TableAccessCriteria> tableAccessCriteria = new ArrayList<TableAccessCriteria>();

	/** List supporting table columns for object TableColumnHeader. */
	private List<TableColumnHeader> tableColumns = new ArrayList<TableColumnHeader>();
	
	/**
	 * Data model for tableRows table.
	 */
	private List<TableRow> tableRowsDataModel = new ArrayList<TableRow>();
	
	private String operation;
	private String tableId;
	private String tableIdName;
	private Date creationDate;
	private Date endDate;
	private String dataType;
	private String selectedCriteria;
	private String fromValue;
	private String textChangedManually;
	private String showErrorReport;
	private String accessCriteriaOldValue;
	private boolean renderFromValue;
	private boolean updateDetailsBtnDisabled = true;
	private boolean removeDetailsBtnDisabled = true;

	private boolean selectCriteriaDialogVisible = false;
	private boolean importDialogVisible = false;
	private ArrayList<UploadedFile> uploadedFiles = new ArrayList<UploadedFile>();
	private boolean importDisabled;
	
	Map<String, TableAccessCriteria> accessCriteriaMap = null;
	Map<Integer, String> colIndexUnitValMap = new HashMap<Integer, String>();
	Map<Integer, Set<String>> accCrtToColIndexRangeSetMap = null;
	
	private TableData tableData = null;
	private List<String> cacheRemovedRowsKeys = new ArrayList<String>();
	private TableRow selectedRow;
	private String updatedRowColInfo;
	
	private static final String ADD_ROW    = "add";
	private static final String UPDATE_ROW = "modify";
	private static final String DELETE_ROW = "delete";
	
	private static final String OPERATION_ADD = "Add";
	private static final String OPERATION_UPDATE = "Update";
	private static final String OPERATION_REMOVE = "Remove";
	private static final String OPERATION_IMPORT = "Import";
	
	public static final String COLUMN_TYPE_INTEGER   = "Integer";
	public static final String COLUMN_TYPE_REAL 	 = "Real";
	public static final String COLUMN_TYPE_DATE      = "Date";
	public static final String COLUMN_TYPE_STRING    = "String";
	public static final String DATE_STRING_FORMAT 	 = "MM/dd/yyyy";
	public static final String DATE_STRING_FORMAT_yyyyMMdd 	 = "yyyyMMdd";
	
	private static final String ACCESS_CRITERIA_FROM = "From";
	private static final String ACCESS_CRITERIA_TO   = "To";
	
	private static final String INVALID_TEXT_LABEL_STYLE_CLASS = "invalidTextLabel";
	private static final int ROWS_PER_PAGE_IN_MULTICRITERIA_TABLE = 10;
	
	/**
	 * Default constructor.
	 */
	public MultiCriterionTableBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.tablemanagement.MultiCriterionTable");
	}
	
	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();
		submitAuthority = checkAuthority();
		
		BWSessionData sessionData = (BWSessionData) getSessionData();
		fetchTableData(((BWUserContext) sessionData.getUserContext()).getTableData().getTableOid());
		
		if (tableData != null) {
			setTableId(tableData.getCode());
			setTableIdName(tableData.getLabel());
			try {
				setCreationDate(DateHelper.parseDate0s9s(tableData.getEffectiveDate(), DATE_STRING_FORMAT_yyyyMMdd));
				setEndDate(DateHelper.parseDate0s9s(tableData.getEndDate(), DATE_STRING_FORMAT_yyyyMMdd));
			} catch (ParseException e) {
				e.printStackTrace();
			}

			if (tableData.getCriteriaList() != null && tableData.getCriteriaList().length > 0) {
				tableAccessCriteria.addAll(Arrays.asList(tableData.getCriteriaList()));
			}
			buildColumns();
			buildAccessCriteriaMap();
			populateTableOnPageLoad();
			buildColumnUnitMap();
		}
		
		setInitialized(true);	
	}

	/**
	 * @return the list of TableAccessCriteria objects. 
	 */
	public List getTableAccessCriteria() {
		return tableAccessCriteria;
	}
	
	/**
	 * @return the list of TableColumnHeader objects. 
	 */
	public List<TableColumnHeader> getTableColumns() {
		return tableColumns;
	}
	
	/**
	 *  Build the table's Columns.
	 */
	private void buildColumns() {
		if (tableData.getTableColumns() != null && tableData.getTableColumns().length > 0) {
			for (int i = 0; i < tableData.getTableColumns().length; i++)
					tableColumns.add(tableData.getTableColumns()[i]);
		}
	}
	
	/**
	 * @return the tableRowsDataModel
	 */
	public List<TableRow> getTableRowsDataModel() {
		formatDateTypeColumns();
		formatRealTypeColumns();
		
		// Sort list
		// Before sorting remove the Unit values from the Integer and Real type columns.
		removeOrAppendUnitValue(true);
		tableColumnsSorter.setAscending(true);
		tableColumnsSorter.setSort("1");
		tableColumnsSorter.sort(tableRowsDataModel, tableColumns);
		
		// Append Unit values to the Integer and Real type columns to be displayed in the Page.
		removeOrAppendUnitValue(false);
		
		return tableRowsDataModel;
	}
	
	
	/**
	 * @param tableRowsDataModel the tableRowsDataModel to set
	 */
	public void setTableRowsDataModel(List<TableRow> tableRowsData) {
		this.tableRowsDataModel = tableRowsData;
	}
	
	/**
	 * @return the Operation presentation only field.
	 */
	public String getOperation() {
		return operation;
	}
		
	/**
	 * @param value the new value for the Operation presentation only field.
	 */
	public void setOperation(String value) {
		operation = value;
	}
	
	/**
	 * @return the TableId presentation only field.
	 * @see #setTableId
	 */
	public String getTableId() {
		return tableId;
	}
		
	/**
	 * @param value the new value for the TableId presentation only field.
	 * @see #getTableId
	 */
	public void setTableId(String value) {
		tableId = value;
	}

	/**
	 * @return the TableIdName presentation only field.
	 * @see #setTableIdName
	 */
	public String getTableIdName() {
		return tableIdName;
	}
		
	/**
	 * @param value the new value for the TableIdName presentation only field.
	 * @see #getTableIdName
	 */
	public void setTableIdName(String value) {
		tableIdName = value;
	}
	

	/**
	 * @return the creationDate
	 */
	public Date getCreationDate() {
		return creationDate;
	}

	/**
	 * @param creationDate the creationDate to set
	 */
	public void setCreationDate(Date creationDate) {
		this.creationDate = creationDate;
	}

	/**
	 * @return the endDate
	 */
	public Date getEndDate() {
		return endDate;
	}

	/**
	 * @param endDate the endDate to set
	 */
	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}
	
	/**
	 * @return the dataType
	 */
	public String getDataType() {
		return dataType;
	}

	/**
	 * @param dataType the dataType to set
	 */
	public void setDataType(String dataType) {
		this.dataType = dataType;
	}

	/**
	 * @return the selectedCriteria
	 */
	public String getSelectedCriteria() {
		return selectedCriteria;
	}

	/**
	 * @param selectedCriteria the selectedCriteria to set
	 */
	public void setSelectedCriteria(String selectedCriteria) {
		this.selectedCriteria = selectedCriteria;
	}
	
	/**
	 * @return the fromValue
	 */
	public String getFromValue() {
		return fromValue;
	}

	/**
	 * @param fromValue the fromValue to set
	 */
	public void setFromValue(String fromValue) {
		this.fromValue = fromValue;
	}
	
	/**
	 * @return the textChangedManually
	 */
	public String getTextChangedManually() {
		return textChangedManually;
	}

	/**
	 * @param textChangedManually the textChangedManually to set
	 */
	public void setTextChangedManually(String textChangedManually) {
		this.textChangedManually = textChangedManually;
	}
	
	/**
	 * @return the showErrorReport
	 */
	public String getShowErrorReport() {
		return showErrorReport;
	}

	/**
	 * @param showErrorReport the showErrorReport to set
	 */
	public void setShowErrorReport(String showErrorReport) {
		this.showErrorReport = showErrorReport;
	}
	
	/**
	 * @return the renderFromValue
	 */
	public boolean isRenderFromValue() {
		return renderFromValue;
	}

	/**
	 * @param renderFromValue the renderFromValue to set
	 */
	public void setRenderFromValue(boolean renderFromValue) {
		this.renderFromValue = renderFromValue;
	}
	
	/**
	 * @return the updateDetailsBtnDisabled
	 */
	public boolean isUpdateDetailsBtnDisabled() {
		return updateDetailsBtnDisabled;
	}

	/**
	 * @param updateDetailsBtnDisabled the updateDetailsBtnDisabled to set
	 */
	public void setUpdateDetailsBtnDisabled(boolean updateDetailsBtnDisabled) {
		this.updateDetailsBtnDisabled = updateDetailsBtnDisabled;
	}
	
	/**
	 * @return the removeDetailsBtnDisabled
	 */
	public boolean isRemoveDetailsBtnDisabled() {
		if (selectedRow == null)
			return true;
		else
			return false;
	}

	/**
	 * @param removeDetailsBtnDisabled the removeDetailsBtnDisabled to set
	 */
	public void setRemoveDetailsBtnDisabled(boolean removeDetailsBtnDisabled) {
		this.removeDetailsBtnDisabled = removeDetailsBtnDisabled;
	}
	
	/**
	 * @return the importDialogVisible
	 */
	public boolean isImportDialogVisible() {
		return importDialogVisible;
	}

	/**
	 * @param importDialogVisible the importDialogVisible to set
	 */
	public void setImportDialogVisible(boolean importDialogVisible) {
		this.importDialogVisible = importDialogVisible;
	}
	
	/**
	 * @return the selectCriteriaDialogVisible
	 */
	public boolean isSelectCriteriaDialogVisible() {
		return selectCriteriaDialogVisible;
	}

	/**
	 * @param selectCriteriaDialogVisible the selectCriteriaDialogVisible to set
	 */
	public void setSelectCriteriaDialogVisible(boolean selectCriteriaDialogVisible) {
		this.selectCriteriaDialogVisible = selectCriteriaDialogVisible;
	}
	
	/**
	 * @return the UploadedFile presentation only field.
	 */
	public ArrayList<UploadedFile> getUploadedFiles() {
		return uploadedFiles;
	}
		
	/**
	 * @param value the new value for the uploadedFiles presentation only field.
	 */
	public void setUploadedFiles(ArrayList<UploadedFile> value) {
		uploadedFiles = value;
	}
	
	/**
	 * @return the importBtnDisabled
	 */
	public boolean isImportBtnDisabled() {
		if(uploadedFiles != null && uploadedFiles.size() > 0) {
			return false;
		} else
			return true;
	}
	
	/**
	 * @return the importDisabled
	 */
	public boolean isImportDisabled() {
		return this.importDisabled;
	}

	/**
	 * @param importDisabled the importDisabled to set
	 */
	public void setImportDisabled(boolean importDisabled) {
		this.importDisabled = importDisabled;
	}
	
	/**
	 * @return the updatedRowColIndex
	 */
	public String getUpdatedRowColInfo() {
		return updatedRowColInfo;
	}

	/**
	 * @param updatedRowColIndex the updatedRowColIndex to set
	 */
	public void setUpdatedRowColInfo(String updatedRowColInfo) {
		this.updatedRowColInfo = updatedRowColInfo;
	}

	/**
	 * @return the selectedRow
	 */
	public TableRow getSelectedRow() {
		return selectedRow;
	}

	/**
	 * @param selectedRow the selectedRow to set
	 */
	public void setSelectedRow(TableRow selectedRow) {
		this.selectedRow = selectedRow;
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTableAccessCriteriaColumnClasses() {
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}
	
	/**
	 * Sorter for tableAccessCriteria table.
	 */
	protected SortHelper tableAccessCriteriaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TableAccessCriteria table.
	 * @return the SortHelper object for the TableAccessCriteria table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTableAccessCriteriaSorter() {
		return tableAccessCriteriaSorter;
	}
	
   /**
	 * Data model for tableAccessCriteria table.
	 */
	protected List tableAccessCriteriaTableModel = null;

    /**
	 * @return the data model for the tableAccessCriteria table.
	 */
	public List getTableAccessCriteriaTableModel() {	
		List valuesBO = getTableAccessCriteria();

		// Build a new list so sorting doesn't affect business object.
		tableAccessCriteriaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tableAccessCriteriaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tableAccessCriteriaSorter.sort(tableAccessCriteriaTableModel);

		return tableAccessCriteriaTableModel;
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getMultiCriteriaTableColumnClasses() {
		StringBuilder buf = new StringBuilder();
		
		if (tableColumns != null ) {
			buf.append("list-column-center,");
			for (int i = 0; i < tableColumns.size(); i++) {
				TableColumnHeader column = tableColumns.get(i);
				if (column.getColumnType().equalsIgnoreCase(COLUMN_TYPE_REAL) || column.getColumnType().equalsIgnoreCase(COLUMN_TYPE_INTEGER)) {
					buf.append("list-column-right,");
				} else {
					buf.append("list-column-left,");
				}
			}
		}

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}
	
	/**
	 * Selected rows for tableReturnValue table.
	 */
	private String multiCriteriaTableSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the TableReturnValue table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setTableReturnValueSelectedRows
	 */
	public String getMultiCriteriaTableSelectedRows() {
		return multiCriteriaTableSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void multiCriteriaTableClearSelectedRows(ActionEvent e) {
		//tableReturnValueSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the MultiCriteriaTable table. 
	 * @param value the new selected rows.
	 * @see #getMultiCriteriaTableSelectedRows
	 */
	public void setMultiCriteriaTableSelectedRows(String value) {
		multiCriteriaTableSelectedRows = value;
	}
    
	/**
	 * @return Comma-delimited list of CSS class names to be applied to each row.<br>
	 *         For tables featuring conditionally styled rows, this list 
	 *         has to be dynamically adjusted .
	 */
	public String getMultiCriteriaTableRowClasses() {
		
		String rowStyles = "";
		int count = 2;
		
		if (tableRowsDataModel != null) {
			Iterator<TableRow> rowsIter = tableRowsDataModel.iterator();
			while (rowsIter.hasNext()) {
				TableRow row = rowsIter.next();
				if (row != null && selectedRow != null && row.getRowOid().equals(selectedRow.getRowOid())) {
					rowStyles += "highlight";
				} else if (count % 2 == 0) {
					rowStyles += "rowEven";
				} else if (count % 2 == 1) {
					rowStyles += "rowOdd";
				}
				rowStyles += ",";
				count++;
			}
		}
		if (rowStyles.equals("")) {
			rowStyles = "rowOdd,rowEven";
		} else {
			rowStyles = rowStyles.substring(0, rowStyles.length() - 1);// remove last comma;

		}
		return rowStyles;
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
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isSubmitRendered() {	return !isSuccessful(); }

	/**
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
	
	/**
	 * @return the list of choices for the data type radio button.
	 */
	public List<SelectItem> getDataTypeOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// create a JSF select item for each value
		selectItemsList.add(new SelectItem("F", "Free"));
		selectItemsList.add(new SelectItem("C", "Checked"));
		return selectItemsList;
	}
	
	/**
	 * @return the list of choices for the Select Criteria.
	 */
	public List<SelectItem> getSelectCriteriaOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		if (tableData.getCriteriaList() != null && tableData.getCriteriaList().length > 0) {
			for (int i = 0; i < tableData.getCriteriaList().length; i++) {
				// create a JSF select item for each value
				selectItemsList.add(new SelectItem(tableData.getCriteriaList()[i].getLabel(), tableData.getCriteriaList()[i].getLabel()));
			}
		}
		return selectItemsList;
	}

	/**
	 * Fetch the Table Data
	 * 
	 * @param tableOid
	 * @throws WebServiceException
	 */
	private void fetchTableData(String tableOid) throws WebServiceException {

		TableManagement request = (TableManagement) getBean("tableManagement");

		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		TableInfo tableInfo = (TableInfo) getBean("tableInfo");
		tableInfo.setSourceInfoDate(DateHelper.toFormattedNumericString0s9s(new Date()));
		tableInfo.setSourceInfoOid(tableOid);
		
		TableRequest tableRequest = (TableRequest) getBean("tableRequest");
		tableRequest.setSourceInfo(tableInfo);
		tableRequest.setTransRefGUID("TableMgmt");
		tableRequest.setTransType("data");
		tableRequest.setTransSubType("open");
		request.setTableRequest(tableRequest);
		try {
			// Invoke Table Management Open Web Service
			TableManagement response = (TableManagement) getStub().process(request);
			if (response != null && response.getTableResponse() != null && response.getTableResponse().getTableResults() != null) {
				tableData = response.getTableResponse().getTableResults();
			} else {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			}
			setFieldChangeInd(false);
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		} catch (Throwable e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Populate the table on the very first access request of the page.
	 */
	private void populateTableOnPageLoad() {
		
		List<TableRow> tableRowsData = new ArrayList<TableRow>();
		if(tableData.getTableData() != null && tableData.getTableData().length > 0) {
			// Iterate over all the table rows
			for (int i = 0; i < tableData.getTableData().length; i++) {
				TableRow row = tableData.getTableData()[i];
				row.setInvalidTextLabelStyleClass(getInvalidTextLabelDefaultStyleClass());
				tableRowsData.add(row);
			}
			tableRowsDataModel = tableRowsData;
			// If table already have data, then disabled File Upload control
			setImportDisabled(true);
			// If data is not consistent with the Checked mode, default to Free mode.
			if (!validateOnCheckedMode(true))
				setDataType("F");
			else
				setDataType("C");
		} else {
			// If table is empty, create the new row and add the default value of the columns.
			createDefaultRow();
		}
	}
	
	private void createDefaultRow() {
		TableRow newRow = createNewRow();
		addDefaultValues(newRow);
		tableRowsDataModel.add(newRow);
		setDataType("C");
	}
	
	/**
	 * @return Array of default Style Class for the Text label
	 */
	private String [] getInvalidTextLabelDefaultStyleClass() {
		
		String [] styleClassArray = new String[tableColumns.size()];
		for (int j = 0; j < tableColumns.size(); j++) {
			styleClassArray[j] = "";
		}
		return styleClassArray;
	}
	
	/**
	 * A helper method which converts the value in the Date type columns into a
	 * date string having the format MM/dd/yyyy
	 **/
	private void formatDateTypeColumns() {
		if (tableColumns != null && tableRowsDataModel != null) {
			for (TableRow row : tableRowsDataModel) {
				for (int i = 0; i < tableColumns.size(); i++) {
					TableColumnHeader column = tableColumns.get(i);
					if (column.getColumnType().equalsIgnoreCase(COLUMN_TYPE_DATE)) {
						if (row.getCellData(i) != null && !row.getCellData(i).trim().equals(""))
							try {
								row.setCellData(i, DateHelper.toFormattedString(DateHelper
												.parseDate0s9s(row.getCellData(i).trim(), DATE_STRING_FORMAT_yyyyMMdd)));
							} catch (ParseException e) {
								e.printStackTrace();
							}
					}
				}
			}
		}
	}
	
	/**
	 * A helper method to format the Real type columns.
	 **/
	private void formatRealTypeColumns() {
		
		// Iterate each row
		for (TableRow row : tableRowsDataModel) {
			
			// Iterate each column
			for (int i = 0; i < tableColumns.size(); i++) {
				TableColumnHeader column = tableColumns.get(i);
				
				// Check for Real Type columns only
				if (column.getColumnType().equalsIgnoreCase(COLUMN_TYPE_REAL)) {
					Map<String, Long> realTypeColMap = buildRealTypeColumnsMap();
					String colName = null;
					
					if (column.getColumnHeader().contains(ACCESS_CRITERIA_FROM))
						colName = column.getColumnHeader().replace(ACCESS_CRITERIA_FROM, "").toUpperCase().trim();
					else if (column.getColumnHeader().contains(ACCESS_CRITERIA_TO))
						colName = column.getColumnHeader().replace(ACCESS_CRITERIA_TO, "").toUpperCase().trim();
					else
						colName = column.getColumnHeader().toUpperCase().trim();
					
					Long maxDecimalDigit = realTypeColMap.get(colName);
					
					if (row.getCellData(i) != null && !row.getCellData(i).trim().equals("")) {
						String realData = null;
						String[] realDataArr = row.getCellData(i).trim().split("\\.");

						if (realDataArr.length > 1)
							realData = realDataArr[0] + "." + appendZero(realDataArr[1], maxDecimalDigit.intValue());
						else
							realData = row.getCellData(i).trim() + "." + appendZero("", maxDecimalDigit.intValue());

						row.setCellData(i, realData);

					}
				}
			} // End For - column iteration
		} // End For - row iteration
	}
	
	/**
	 * Build a map of all the real type columns as a key value pair. Put column name as Key
	 * and max decimal digits allowed as Value.
	 **/
	private Map<String, Long> buildRealTypeColumnsMap() {
		Map<String, Long> realTypeColMap = new HashMap<String, Long>();
		if(tableData.getCriteriaList() != null && tableData.getCriteriaList().length > 0) {
			for (int i = 0; i < tableData.getCriteriaList().length; i++) {
				TableAccessCriteria accessCriteria = tableData.getCriteriaList()[i];
				if(accessCriteria.getType().equalsIgnoreCase(COLUMN_TYPE_REAL)){
					realTypeColMap.put(accessCriteria.getLabel().toUpperCase().trim(), new Long(accessCriteria.getDecimal()));
				}
			}
		}
		if(tableData.getReturnValueList() != null && tableData.getReturnValueList().length > 0) {
			for (int i = 0; i < tableData.getReturnValueList().length; i++) {
				TableReturnValue returnValue = tableData.getReturnValueList()[i];
				if(returnValue.getType().equalsIgnoreCase(COLUMN_TYPE_REAL)){
					realTypeColMap.put(returnValue.getLabel().toUpperCase().trim(), new Long(returnValue.getDecimal()));
				}
			}
		}
		return realTypeColMap;
	}
	
	/**
	 * A helper method which either appends the Unit value to the Integer or the
	 * Real type columns values or removes it from the Integer or the Real type
	 * columns values.
	 * 
	 * @param isRemove
	 *            <code>true</code> indicates remove the Unit Value, otherwise
	 *            <code>false</code> indicates append the Unit Value.
	 */
	private void removeOrAppendUnitValue(boolean isRemove) {
		
		// Iterate each row
		for (TableRow row : tableRowsDataModel) {
			// Iterate each column
			for (int i = 0; i < tableColumns.size(); i++) {
				TableColumnHeader column = tableColumns.get(i);
				
				// Check for Integer or Real Type columns only
				if (column.getColumnType().equalsIgnoreCase(COLUMN_TYPE_INTEGER)
						|| column.getColumnType().equalsIgnoreCase(COLUMN_TYPE_REAL)) {
					
					if(colIndexUnitValMap.get(i) != null) {
						if(isRemove) {
							//row.setCellData(i, row.getCellData(i).substring(0, row.getCellData(i).length() - colIndexUnitValMap.get(i).length()));
							row.setCellData(i, row.getCellData(i).replace(colIndexUnitValMap.get(i), ""));
						} else {
							if(!row.getCellData(i).contains(colIndexUnitValMap.get(i)))
								row.setCellData(i, row.getCellData(i) + colIndexUnitValMap.get(i));
						}
					}
				}
			} // End For - column iteration
		} // End For - row iteration
	}
	
	/**
	 * Build a map of key value pair. Put column's index as Key and Unit Value
	 * as Value.
	 **/
	private void buildColumnUnitMap() {

		int totalAccCriteriaColumns = getNumberOfAccessCriteriaColumns();
		// Iterate each column
		for (int i = 0; i < tableColumns.size(); i++) {
			TableColumnHeader column = tableColumns.get(i);

			// Check for Integer or Real Type columns only
			if (column.getColumnType().equalsIgnoreCase(COLUMN_TYPE_INTEGER)
					|| column.getColumnType().equalsIgnoreCase(COLUMN_TYPE_REAL)) {

				String columnName = null;

				if (column.getColumnHeader().contains(ACCESS_CRITERIA_FROM))
					columnName = column.getColumnHeader().replace(ACCESS_CRITERIA_FROM, "").trim();
				else if (column.getColumnHeader().contains(ACCESS_CRITERIA_TO))
					columnName = column.getColumnHeader().replace(ACCESS_CRITERIA_TO, "").trim();
				else
					columnName = column.getColumnHeader().trim();

				String unitValue = "";

				if (i < totalAccCriteriaColumns)
					unitValue = getUnitValue(columnName, true);
				else
					unitValue = getUnitValue(columnName, false);
				
				colIndexUnitValMap.put(i, unitValue);
			}
		} // End For - column iteration
	}
	
	/**
	 * Get the Unit value of the column.
	 * 
	 * @param columnName
	 *            Name of the column whose unit value needs to be fetched.
	 * @param isAccessCriteria
	 *            Indicates whether the column is Access Criteria or Returned
	 *            Value column.
	 * @return Unit value of the column.
	 */
	private String getUnitValue(String columnName, boolean isAccessCriteria) {
		String unitValue = "";
		
		if(isAccessCriteria) {
			for (int i = 0; i < tableData.getCriteriaList().length; i++) {
				if(tableData.getCriteriaList()[i].getLabel().equalsIgnoreCase(columnName)) {
					unitValue = tableData.getCriteriaList()[i].getUnit();
				}
			}
		} else {
			for (int i = 0; i < tableData.getReturnValueList().length; i++) {
				if(tableData.getReturnValueList()[i].getLabel().equalsIgnoreCase(columnName)) {
					unitValue = tableData.getReturnValueList()[i].getUnit();
				}
			}
		}
		return unitValue;
	}
	
	/**
	 * A helper method which converts the value in the Date type columns into a
	 * date string having the format yyyyMMdd
	 **/
	private void convertToDatabaseDateFormat(TableRow row) {
		if (tableColumns != null && tableRowsDataModel != null) {
				for (int i = 0; i < tableColumns.size(); i++) {
					TableColumnHeader column = tableColumns.get(i);
					if (column.getColumnType().equalsIgnoreCase(COLUMN_TYPE_DATE)) {
						if (row.getCellData(i) != null && !row.getCellData(i).trim().equals(""))
							try {
								row.setCellData(i, DateHelper.toFormattedNumericString0s9s(DateHelper.parseDate0s9s(row.getCellData(i).trim(), DATE_STRING_FORMAT)));
							} catch (ParseException e) {
								e.printStackTrace();
							}
					}
				}
		}
	}
	
	/**
	 * Update the rows on change of the value.
	 */
	public void onColumnTextChanged() {

		if (updatedRowColInfo == null || updatedRowColInfo.trim().equals(""))
			return;
		
		setFieldChangeInd(true);
		setOperation(OPERATION_UPDATE);
		removeOrAppendUnitValue(true);
		
		String[] rowColInfo = updatedRowColInfo.split(":");
		int columnIndex = Integer.valueOf(rowColInfo[1]);
		int fromColumnIndex = -1;

		String newValue = null;
		if (colIndexUnitValMap.get(columnIndex) != null) {
			accessCriteriaOldValue = rowColInfo[2].replace(colIndexUnitValMap.get(columnIndex), "");
			newValue = rowColInfo[3].replace(colIndexUnitValMap.get(columnIndex), "");
		} else {
			accessCriteriaOldValue = rowColInfo[2];
			newValue = rowColInfo[3];
		}

		String columnHeader = null;
		// Get the column header name.
		if (tableColumns.get(columnIndex).getColumnHeader().contains(ACCESS_CRITERIA_TO)) {
			columnHeader = tableColumns.get(columnIndex).getColumnHeader().replace(ACCESS_CRITERIA_TO, "").trim();
			fromColumnIndex = columnIndex - 1;
		} else {
			columnHeader = tableColumns.get(columnIndex).getColumnHeader().trim();
		}

		int selectedRowIndex = -1;
		selectedRowIndex = Integer.valueOf(rowColInfo[0]);

		// Changed column is Returned Value column.
		if (columnIndex >= getNumberOfAccessCriteriaColumns()) {
			TableReturnValue retValueInfo = buildReturnValueMap().get(columnHeader.toUpperCase());
			if (retValueInfo != null && newValue != null && !newValue.trim().equals("")) {
				// Check whether the entered value is of correct data type or not.
				if (!checkForDataType(retValueInfo.getType(), newValue)) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_value", newValue.toUpperCase())
							+ " " + retValueInfo.getLabel());
				} else {
					if (!tableRowsDataModel.get(selectedRowIndex).getRowOid().equals("0")) {
						tableRowsDataModel.get(selectedRowIndex).setCellData(columnIndex, newValue);
						tableRowsDataModel.get(selectedRowIndex).setDirty(true);
					}
				}

			}
		} else { // Changed column is Access Criteria column.
			TableAccessCriteria accessCriteriaInfo = accessCriteriaMap.get(columnHeader.toUpperCase());
			if (accessCriteriaInfo != null) { // Indicates the data is changed on the Access Criteria column.
				if (!validateNewValue(accessCriteriaInfo, newValue, columnIndex, true)) {
					// If the new value is not valid, reset the old value.
					tableRowsDataModel.get(selectedRowIndex).setCellData(columnIndex, accessCriteriaOldValue);
				} else {
					// If it is the existing row, set dirty to "true" which
					// indicates whether the existing row has been changed.
					if (!tableRowsDataModel.get(selectedRowIndex).getRowOid().equals("0"))
						tableRowsDataModel.get(selectedRowIndex).setDirty(true);
					// Set all the other old values in other rows of the
					// editable access criteria columns to the new value, if
					// any.
					if (getDataType().equalsIgnoreCase("C")) { // Checked mode
						for (TableRow row : tableRowsDataModel) {
							if (isEqual(accessCriteriaInfo.getType(), accessCriteriaOldValue, row.getCellData(columnIndex))) {
								row.setCellData(columnIndex, newValue);
								if (!row.getRowOid().equals("0"))
									row.setDirty(true);
							}
						}
					}
					updateAccessCriteriaRows(fromColumnIndex, columnIndex,accessCriteriaInfo);
				}
				setUpdateDetailsBtnDisabled(false);
			}
		} // End else for Access Criteria column
	}
	
	/**
	 * Validates the entered new value.
	 * 
	 * @param accessCriteriaInfo
	 * @param valueToValidate
	 * @param accessCriteriaIndex
	 * @param onTextChange
	 *            Indicates whether the new value corresponds to the changing of
	 *            an existing value in the Page or the new value which is
	 *            entered in the "Select Criteria" modal dialog.
	 * @return <code>true</code> if the validation is successful or
	 *         <code>false</code> otherwise.
	 */
	private boolean validateNewValue(TableAccessCriteria accessCriteriaInfo, String valueToValidate, int accessCriteriaIndex, boolean onTextChange) {
		
		boolean isValidationSuccessful = true;
		// Check the data type of the value. 
		if(!checkForDataType(accessCriteriaInfo.getType(), valueToValidate)) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_value", valueToValidate.toUpperCase()) 
					+ " " + accessCriteriaInfo.getLabel());
			return false;
		}
		
		// Calculate the actual value to be added on the table, based on the
		// ratio of the selected Access Criteria.
		String originalValue = valueToValidate;
		if(!onTextChange) {
			if (accessCriteriaInfo.getType().equalsIgnoreCase(COLUMN_TYPE_REAL)) {
				Double inputValue = Double.valueOf(valueToValidate);
				Double ratio = Double.valueOf(accessCriteriaInfo.getRatio());
				Double newInputValue = inputValue/ratio;
				// Update the entered new value.
				valueToValidate = newInputValue.toString();
			}
		}
		
		if (accessCriteriaInfo.getType().equalsIgnoreCase(COLUMN_TYPE_INTEGER)) {
			int inputValue = Integer.valueOf(valueToValidate);
			int from = Integer.valueOf(accessCriteriaInfo.getFrom());
			int to = Integer.valueOf(accessCriteriaInfo.getTo());
			if(inputValue < from || inputValue > to) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("value_out_of_limit"));
				isValidationSuccessful = false;
			}
		} else if (accessCriteriaInfo.getType().equalsIgnoreCase(COLUMN_TYPE_REAL)) {
			double inputValue = Double.valueOf(valueToValidate);
			double from = Double.valueOf(accessCriteriaInfo.getFrom());
			double to = Double.valueOf(accessCriteriaInfo.getTo());
			if(inputValue < from || inputValue > to) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("value_out_of_limit"));
				isValidationSuccessful = false;
			}
		} else if (accessCriteriaInfo.getType().equalsIgnoreCase(COLUMN_TYPE_DATE)) {
			
			try {
				Date inputDateValue = DateHelper.parseDate0s9s(valueToValidate, DATE_STRING_FORMAT_yyyyMMdd);
				Date fromDate = DateHelper.parseDate0s9s(accessCriteriaInfo.getFrom(), DATE_STRING_FORMAT_yyyyMMdd);
				Date toDate = DateHelper.parseDate0s9s(accessCriteriaInfo.getTo(), DATE_STRING_FORMAT_yyyyMMdd);
				if(inputDateValue.before(fromDate) || inputDateValue.after(toDate)) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("value_out_of_limit"));
					isValidationSuccessful = false;
				}
			} catch (ParseException e) {
				e.printStackTrace();
			}
		} 
		
		if (accessCriteriaInfo.getSampling().equalsIgnoreCase("Continuous")) {
			if(isEqual(accessCriteriaInfo.getType(), valueToValidate, accessCriteriaInfo.getFrom())) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("cannot_enter_minimum"));
				isValidationSuccessful = false;
			}
			
		} else if (accessCriteriaInfo.getSampling().equalsIgnoreCase("Discrete") && getDataType().equalsIgnoreCase("C")) {
			if(isEqual(accessCriteriaInfo.getType(), valueToValidate, accessCriteriaInfo.getFrom())) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("cannot_enter_minimum"));
				isValidationSuccessful = false;
			}
		}
		
		// Validations for the Checked mode only.
		if (getDataType().equalsIgnoreCase("C")) { 
			if (isEqual(accessCriteriaInfo.getType(), valueToValidate, accessCriteriaInfo.getTo())) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("cannot_enter_maximum"));
				isValidationSuccessful = false;
			}

			// Get the maximum range of the column and do not allow the user to
			// change the maximum value.
			if (onTextChange && isEqual(accessCriteriaInfo.getType(), accessCriteriaOldValue, accessCriteriaInfo.getTo())) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("cannot_change_maximum"));
				isValidationSuccessful = false;
			} else if (onTextChange && isEqual(accessCriteriaInfo.getType(), accessCriteriaOldValue, accessCriteriaInfo.getFrom())) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("cannot_change_minimum"));
				isValidationSuccessful = false;
			}
				
			if (onTextChange) {
				int valueCount = 0;
				for (TableRow row : tableRowsDataModel) {
					if (isEqual(accessCriteriaInfo.getType(), valueToValidate, row.getCellData(accessCriteriaIndex))) {
						valueCount = valueCount + 1;
					}
				}
				if (valueCount > 1) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("value_exist", originalValue) + " " + accessCriteriaInfo.getLabel());
				}
			} else {
				for (TableRow row : tableRowsDataModel) {
					// Input "From value" cannot be equal to the "To" value of any row.
					if (isEqual(accessCriteriaInfo.getType(), valueToValidate,row.getCellData(accessCriteriaIndex))) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("value_exist", originalValue) + " " + accessCriteriaInfo.getLabel());
						isValidationSuccessful = false;
						break;
					}
				}
			}
		}
		// End Validations for the Checked mode only.
		
		if (isValidationSuccessful && !onTextChange) {
			// If the valueToValidate has been changed earlier based on the ratio, update the
			// "from value" as well to be used later for the data manipulation.
			this.fromValue = valueToValidate;
		}
		
		return isValidationSuccessful;
	}
	
	/**
	 * Value Change Event for the radio button clicked by user.
	 */
	public void onDataTypeChange(ValueChangeEvent event) {
		
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			 event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			 event.queue();
			 return;
		}
		
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if (((String)event.getNewValue()).equalsIgnoreCase("C")) {
			if(!validateOnCheckedMode(false)) {
				setShowErrorReport("Y");
				setDataType("F");
			}
		}
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}

	/**
	 * Event triggers on the selection of the Table's row.
	 * 
	 * @param event
	 */
	public void onRowSelection(SelectEvent event) {
		selectedRow = (TableRow) event.getObject();
		setOperation(OPERATION_UPDATE);
		if (selectedRow != null)
			clearErrorImages();
	}
	
	/**
	 * @param event
	 */
	public void onRowUnSelection(UnselectEvent event) {
		selectedRow = null;
	}
	
	/**
	 * Clear the Error Images, if any, from the unselected rows.
	 */
	private void clearErrorImages() {

		if (tableColumns != null && tableRowsDataModel != null) {
			for (TableRow row : tableRowsDataModel) {
				if (!row.getRowOid().equals(selectedRow.getRowOid()))
					row.setInvalidTextLabelStyleClass(getInvalidTextLabelDefaultStyleClass());
			}
		}
	}
	
	/**
	 * Build a map of all the Access Criteria columns as a key value pair. Put
	 * column name as Key and TableAccessCriteria object as Value.
	 **/
	private Map<String, TableAccessCriteria> buildAccessCriteriaMap() {
		accessCriteriaMap = new HashMap<String, TableAccessCriteria>();
		if(tableAccessCriteria != null && tableAccessCriteria.size() > 0) {
			for (TableAccessCriteria accessCriteriaInfo : tableAccessCriteria) {
				if(accessCriteriaInfo.getType().equalsIgnoreCase(COLUMN_TYPE_REAL)) {
					accessCriteriaInfo.setFrom(formatRealNumber(accessCriteriaInfo.getFrom(), accessCriteriaInfo.getDecimal()));
					accessCriteriaInfo.setTo(formatRealNumber(accessCriteriaInfo.getTo(), accessCriteriaInfo.getDecimal()));
				} else if(accessCriteriaInfo.getType().equalsIgnoreCase(COLUMN_TYPE_DATE)) {
					try {
						accessCriteriaInfo.setFrom(DateHelper.toFormattedString(DateHelper
								.parseDate0s9s(accessCriteriaInfo.getFrom().trim(), DATE_STRING_FORMAT_yyyyMMdd)));
						accessCriteriaInfo.setTo(DateHelper.toFormattedString(DateHelper
								.parseDate0s9s(accessCriteriaInfo.getTo().trim(), DATE_STRING_FORMAT_yyyyMMdd)));
					} catch (ParseException e) {
						e.printStackTrace();
					}
				}
				accessCriteriaMap.put(accessCriteriaInfo.getLabel().toUpperCase().trim(), accessCriteriaInfo);
			}
		}
		return accessCriteriaMap;
	}
	
	/**
	 * 
	 * @param realValue
	 * @param decimalDigits
	 */
	private String formatRealNumber(String realValue, String decimalDigits) {
    	String[] realValueArr = realValue.trim().split("\\.");

		if (realValueArr.length > 1)
			realValue = realValueArr[0] + "." + appendZero(realValueArr[1], Integer.valueOf(decimalDigits));
		else
			realValue = realValue.trim() + "." + appendZero("", Integer.valueOf(decimalDigits));
		return realValue;
    }
	
	/**
	 * Build a map of all the Return Value columns as a key value pair. Put
	 * column name as Key and TableReturnValue object as Value.
	 **/
	private Map<String, TableReturnValue> buildReturnValueMap() {
		Map<String, TableReturnValue> returnValueMap = new HashMap<String, TableReturnValue>();
		if(tableData.getReturnValueList() != null && tableData.getReturnValueList().length > 0) {
			for (int i = 0; i < tableData.getReturnValueList().length; i++) {
				returnValueMap.put(tableData.getReturnValueList()[i].getLabel().toUpperCase().trim(), tableData.getReturnValueList()[i]);
			}
		}
		return returnValueMap;
	}
	
	/**
	 * Respond to a click on the <em>Add Details</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processAddDetails() {
		
		setOperation(OPERATION_ADD);
		
		if (getDataType() != null && getDataType().equalsIgnoreCase("C")) { // Checked mode
			selectCriteriaDialogVisible = true;
			setFromValue("");
			setSelectedCriteria("");
			setRenderFromValue(true);
		} else if (getDataType() != null && getDataType().equalsIgnoreCase("F")) { // Free mode
			if (tableRowsDataModel != null) {
				removeOrAppendUnitValue(true);
				TableRow newRow = null;
				if (tableRowsDataModel.size() == 0) {
					// If table is empty, create the new row and add the default value of the columns.
					newRow = createNewRow();
					addDefaultValues(newRow);
				} else {
					newRow = createNewRow();
					addValuesToNewRow(newRow);
				}
				
				if (tableRowsDataModel.size() < ROWS_PER_PAGE_IN_MULTICRITERIA_TABLE)
					tableRowsDataModel.add(tableRowsDataModel.size(), newRow);
				else
					tableRowsDataModel.add(ROWS_PER_PAGE_IN_MULTICRITERIA_TABLE - 1, newRow);
				
				setFieldChangeInd(true);
			}
		}
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
	
	/**
	 * Create new row with blank data
	 * 
	 * @return new row to be added
	 */
	private TableRow createNewRow() {
			// Create and Add new row
			TableRow newRow = new TableRow();
			// Set temporary Row Oid of newly added row to 0
			newRow.setRowOid("0");
			newRow.setInvalidTextLabelStyleClass(getInvalidTextLabelDefaultStyleClass());
			
			if (tableColumns != null && tableColumns.size() > 0)
				newRow.setCellData(new String[tableColumns.size()]);
			
		return newRow;
	}
	
	/**
	 * @param newRow
	 *            row to be added to the table with the default values of the
	 *            columns.
	 */
	private void addValuesToNewRow(TableRow newRow) {

		for (int i = 0; i < tableColumns.size(); i++) {
			TableAccessCriteria accessCriteriaInfo = null;
			int fromCrtPos = -1;
			int toCrtPos = -1;
			if (tableColumns.get(i).getColumnHeader().contains(ACCESS_CRITERIA_FROM)) {
				continue;
			} else if (tableColumns.get(i).getColumnHeader().contains(ACCESS_CRITERIA_TO)) {
				toCrtPos = i;
				fromCrtPos = toCrtPos - 1;
				accessCriteriaInfo = accessCriteriaMap.get(tableColumns.get(i).getColumnHeader().replace(ACCESS_CRITERIA_TO, "").toUpperCase().trim());
				
			} else if (accessCriteriaMap.get(tableColumns.get(i).getColumnHeader().toUpperCase().trim()) != null) {
				// If access criteria is of discrete type, put the column index in the "toCrtPos", in this case value of
				// "fromCrtPos" is equal to -1 which will indicate that the access criteria is of discrete type.
				toCrtPos = i;
				accessCriteriaInfo = accessCriteriaMap.get(tableColumns.get(i).getColumnHeader().toUpperCase().trim());
			} else {
				String columnValue =  "";
				Map<String, TableReturnValue> returnValueMap = buildReturnValueMap();
				TableReturnValue retValueInfo = returnValueMap.get(tableColumns.get(i).getColumnHeader().toUpperCase().trim());
				if(retValueInfo.getType().equalsIgnoreCase(COLUMN_TYPE_INTEGER)) {
					columnValue = "0";
				} else if(retValueInfo.getType().equalsIgnoreCase(COLUMN_TYPE_REAL)) {
					columnValue = "0" + "." + appendZero("", Integer.valueOf(retValueInfo.getDecimal()).intValue());
				} else if(retValueInfo.getType().equalsIgnoreCase(COLUMN_TYPE_DATE)) {
					columnValue = "99999999";
				}
				newRow.setCellData(i, columnValue);
			}
			
			if(tableRowsDataModel.size() > 0) {
				if(toCrtPos != -1) { // Indicates the column is of Access Criteria in the current iteration.
					// First Sort the list in the ascending order of the access criteria.
					tableColumnsSorter.setAscending(true);
					tableColumnsSorter.setSort("" + toCrtPos);
					tableColumnsSorter.sort(tableRowsDataModel, tableColumns);
					
					// Get the last row as it contains the maximum value entered in the access criteria column
					TableRow lastRow = tableRowsDataModel.get(tableRowsDataModel.size() - 1);
					
					// If last row "To" column's value is not equal to the Maximum allowed value for the Access criteria, then copy
					// the Maximum value in the "To" column's of the new row.
					if(!isEqual(accessCriteriaInfo.getType(), lastRow.getCellData(toCrtPos), accessCriteriaInfo.getTo())) {
						newRow.setCellData(toCrtPos, accessCriteriaInfo.getTo());
						if(fromCrtPos != -1) {
							newRow.setCellData(fromCrtPos, lastRow.getCellData(toCrtPos));
						}
					}
					else {
						newRow.setCellData(toCrtPos, lastRow.getCellData(toCrtPos));
						if(fromCrtPos != -1) {
							newRow.setCellData(fromCrtPos, lastRow.getCellData(fromCrtPos));
						}
					}
				}
			}
		} // End columns iteration For loop.
	}
	
	
	/**
	 * @param newRow
	 *            row to be added to the table with the default values of the
	 *            columns.
	 */
	private void addDefaultValues(TableRow newRow) {
		if(tableColumns != null && tableColumns.size() > 0) {
			for (int i = 0; i < tableColumns.size(); i++) {
				String colVal = "";
				if(tableColumns.get(i).getColumnHeader().contains(ACCESS_CRITERIA_FROM)) {
					TableAccessCriteria accCrt = accessCriteriaMap.get(tableColumns.get(i).getColumnHeader().replace(ACCESS_CRITERIA_FROM, "").toUpperCase().trim());
					colVal = getDefaultAccessCriteriaValue(accCrt, true);
				} else if(tableColumns.get(i).getColumnHeader().contains(ACCESS_CRITERIA_TO)) {
					TableAccessCriteria accCrt = accessCriteriaMap.get(tableColumns.get(i).getColumnHeader().replace(ACCESS_CRITERIA_TO, "").toUpperCase().trim());
					colVal = getDefaultAccessCriteriaValue(accCrt, false);
				} else {
					TableAccessCriteria accCrt = accessCriteriaMap.get(tableColumns.get(i).getColumnHeader().toUpperCase().trim());
					if(accCrt != null) // "Access Criteria" type column with "Discrete" sampling.
						colVal = getDefaultAccessCriteriaValue(accCrt, null);
					else { // "Returned Value" type column
						Map<String, TableReturnValue> returnValueMap = buildReturnValueMap();
						TableReturnValue retValueInfo = returnValueMap.get(tableColumns.get(i).getColumnHeader().toUpperCase().trim());
						if(retValueInfo.getType().equalsIgnoreCase(COLUMN_TYPE_INTEGER)) {
							colVal = "0";
						} else if(retValueInfo.getType().equalsIgnoreCase(COLUMN_TYPE_REAL)) {
							colVal = "0" + "." + appendZero("", Integer.valueOf(retValueInfo.getDecimal()).intValue());
						} else if(retValueInfo.getType().equalsIgnoreCase(COLUMN_TYPE_DATE)) {
							colVal = "99999999";
						}
					}
				}
				// set the default value to the newly created row
				newRow.setCellData(i, colVal);
			}
		}
	}
	
	/**
	 * 
	 * @param accCrtInfo
	 *            Object of TableAccessCriteria having the access criteria
	 *            information
	 * @param isFromVal
	 * @return the default value of the access criteria
	 */
	private String getDefaultAccessCriteriaValue(TableAccessCriteria accCrtInfo, Boolean isFromVal) {
		
		String colVal = "";
		if(accCrtInfo == null) {
			return colVal;
		}
		// Set default value for Integer type column.
		if(accCrtInfo.getType().equalsIgnoreCase(COLUMN_TYPE_INTEGER)) { 
			if(isFromVal == null) // Indicates Access Criteria of Discrete sampling.
				colVal =  accCrtInfo.getTo();
			else if(isFromVal) // Indicates "From" Access Criteria of Continuous sampling.
				colVal = accCrtInfo.getFrom();
			else // Indicates "To" Access Criteria of Continuous sampling.
				colVal = accCrtInfo.getTo();
		} 
		// Set default value for Real type column.
		else if(accCrtInfo.getType().equalsIgnoreCase(COLUMN_TYPE_REAL)) {
			String[] valArr = null;
			if(isFromVal == null)
				valArr = accCrtInfo.getTo().trim().split("\\.");
			else if(isFromVal)
				valArr = accCrtInfo.getFrom().trim().split("\\.");
			else
				valArr = accCrtInfo.getTo().trim().split("\\.");
			
			if (valArr.length > 1)
				colVal = valArr[0] + "." + appendZero(valArr[1], Integer.valueOf(accCrtInfo.getDecimal()).intValue());
			else
				colVal = valArr[0] + "." + appendZero("", Integer.valueOf(accCrtInfo.getDecimal()).intValue());
		} 
		// Set default value for Date type column.
		else if(accCrtInfo.getType().equalsIgnoreCase(COLUMN_TYPE_DATE)) { 
			if(isFromVal == null)
				try {
					colVal = DateHelper.toFormattedString(DateHelper.parseDate0s9s(accCrtInfo.getTo(), DATE_STRING_FORMAT_yyyyMMdd));
				} catch (ParseException e) {
					e.printStackTrace();
				}
			else if(isFromVal)
				try {
					colVal = DateHelper.toFormattedString(DateHelper.parseDate0s9s(accCrtInfo.getFrom(), DATE_STRING_FORMAT_yyyyMMdd));
				} catch (ParseException e1) {
					e1.printStackTrace();
				}
			else
				try {
					colVal = DateHelper.toFormattedString(DateHelper.parseDate0s9s(accCrtInfo.getTo(), DATE_STRING_FORMAT_yyyyMMdd));
				} catch (ParseException e) {
					e.printStackTrace();
				}
		} 
		// Set default value for String type column.
		else if(accCrtInfo.getType().equalsIgnoreCase(COLUMN_TYPE_STRING)) {
			colVal = "";
		}
		return colVal;
	}
	
	/**
	 * Respond to a click on the <em>Update Details</em> button. Update the rows
	 * of the table in the Page, not on the database, based on the value entered
	 * in the access criteria <em>To<em> column.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processUpdateDetails() {
		
		setOperation(OPERATION_UPDATE);
		// After updating the rows, disabled the Update Details button.
		setUpdateDetailsBtnDisabled(true);
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
	
	/**
	 * Add and update the table rows based on the value entered on the selected
	 * Access Criteria.
	 */
	private boolean performAddOnCheckedMode() {

		TableAccessCriteria accessCriteriaInfo = accessCriteriaMap.get(selectedCriteria.toUpperCase());

		int fromAccCrtIndex = -1;
		int editableAccCrtIndex = -1;
		
		if (accessCriteriaInfo.getSampling().equalsIgnoreCase("Continuous")) {
			fromAccCrtIndex = getSelectedAccessCriteriaIndex(ACCESS_CRITERIA_FROM + " ");
			editableAccCrtIndex = fromAccCrtIndex + 1;
		} else if (accessCriteriaInfo.getSampling().equalsIgnoreCase("Discrete")) {
			editableAccCrtIndex = getSelectedAccessCriteriaIndex("");
		}
		
		// First Check the validity of the entered "From Value" in the Select Criteria dialog, if validation is
		// unsuccessful, return from the function and display the error message.
		
		// If the validation is not successful, return from the function.
		if (!validateNewValue(accessCriteriaInfo, fromValue, editableAccCrtIndex, false))
			return false;
		
		if(tableRowsDataModel.size() == 0) {
			// If table is empty, create the new row and add the default value of the columns.
			TableRow newRow = createNewRow();
			addDefaultValues(newRow);
			tableRowsDataModel.add(newRow);
		}
		
		// Add all the default rows having all the combinations of minimum and maximum value of all those
		// Access Criteria having "Discrete" sampling, if any.
		if(tableRowsDataModel.size() == 1) {
			addAllDefaultRows(tableRowsDataModel.get(0));
		}

		// First Sort the list in the ascending order of the selected criteria
		tableColumnsSorter.setAscending(true);
		tableColumnsSorter.setSort("" + editableAccCrtIndex);
		tableColumnsSorter.sort(tableRowsDataModel, tableColumns);

		Set<Long> accCrtColIndexes = new HashSet<Long>();
		if (fromAccCrtIndex != -1)
			accCrtColIndexes.add(new Long(fromAccCrtIndex));
		accCrtColIndexes.add(new Long(editableAccCrtIndex));
		// The list contains the set of rows having duplicate values, if there is only one row in the Set indicates that row do not
		// have any duplicate values.
		List<Set<Long>> duplicateRows = getAllDistictRowSet(accCrtColIndexes);

		// Initialize list of new rows to be added.
		List<TableRow> newRows = new ArrayList<TableRow>();

		String oldFromColValue = accessCriteriaInfo.getFrom();
		String newFromColValue = accessCriteriaInfo.getFrom();
		boolean fromValueAdded = false;
		for (int i = 0; i < duplicateRows.size(); i++) {
			Set<Long> rowSet = duplicateRows.get(i);
			TableRow row = null;
			
			if (fromValueAdded) // If added, set the value to NULL, so that it cannot be used further.
				fromValue = null;
			
			for (Long rowIndex : rowSet) {
				row = tableRowsDataModel.get(rowIndex.intValue());
				
				// Set the From column value, only for Access Criteria having Continuous sampling.
				if(fromAccCrtIndex != -1) {
					// If New "From" column value is equal to the "To" column value
					// of the current row, set the previous iteration row's "From"
					// column value to the current iteration row's "From" column.
					if (isEqual(accessCriteriaInfo.getType(), newFromColValue, row.getCellData(editableAccCrtIndex))) {
						row.setCellData(fromAccCrtIndex, oldFromColValue);
					} else {
						row.setCellData(fromAccCrtIndex, newFromColValue);
					}
				}

				// Set the value in the "To" column.
				if (fromValue != null && compare(accessCriteriaInfo.getType(), fromValue, row.getCellData(editableAccCrtIndex)) < 0) {
					// Add a new row with now the "From Value" as the access
					// criteria "From" column's value
					// and "toAcCrt" as the access criteria "To" column's value
					newRows.add(getNewRow(row, fromValue, row.getCellData(editableAccCrtIndex), fromAccCrtIndex, editableAccCrtIndex));
					newFromColValue = row.getCellData(editableAccCrtIndex);
					row.setCellData(editableAccCrtIndex, fromValue);
					fromValueAdded = true;
				} else {
					row.setCellData(editableAccCrtIndex, row.getCellData(editableAccCrtIndex));
					newFromColValue = row.getCellData(editableAccCrtIndex);
				}
			}
			if (row != null) {
				oldFromColValue = newFromColValue;
			}
		}

		tableRowsDataModel.addAll(newRows);
		return true;
	}
	
	/**
	 * Add all the default rows having all the combinations of minimum and
	 * maximum value of all those Access Criteria having "Discrete" sampling, if
	 * any.
	 */
	private void addAllDefaultRows(TableRow defaultRow) {
		
		List<String> allRows = createDefaultRowsForDiscreteAccessCriteria();
		if(allRows.size() > 0) {
			List<Integer> discreteAccCrtIndex = new ArrayList<Integer>();
			// Iterate the columns and get the list of indexes of all the "Access Criteria" columns having "Discrete" sampling, if any.
			for (int i = 0; i < getNumberOfAccessCriteriaColumns(); i++) {
				if(tableColumns.get(i).getColumnHeader().contains(ACCESS_CRITERIA_FROM) || tableColumns.get(i).getColumnHeader().contains(ACCESS_CRITERIA_TO))
					continue;
				// "Access Criteria" column having "Discrete" sampling.
				else if(accessCriteriaMap.get(tableColumns.get(i).getColumnHeader().toUpperCase().trim()) != null) {
					TableAccessCriteria accCrt = accessCriteriaMap.get(tableColumns.get(i).getColumnHeader().toUpperCase().trim());
					if(!accCrt.getType().equalsIgnoreCase(COLUMN_TYPE_STRING)) {
						discreteAccCrtIndex.add(i);
					}
				}
			}
			
			if(discreteAccCrtIndex.size() > 0) {
				tableRowsDataModel.clear();
				for (String row : allRows) {
					TableRow updatedDefaultRow = null;
					updatedDefaultRow = createNewRow();
					updatedDefaultRow.setCellData(defaultRow.getCellData().clone());
					String [] colValues = row.split(":");
					for (int i = 0; i < discreteAccCrtIndex.size(); i++) {
						updatedDefaultRow.setCellData(discreteAccCrtIndex.get(i), colValues[i]);
					}
					tableRowsDataModel.add(updatedDefaultRow);
				}
			}
		}
	}
	
	/**
	 * Create all the default rows by taking all the combinations of minimum and
	 * maximum values of all the Access Criteria columns having "Discrete"
	 * sampling.
	 */
	private List<String> createDefaultRowsForDiscreteAccessCriteria() {
		List<String> allRows = new ArrayList<String>();
		
			for (int i = 0; i < tableColumns.size(); i++) {
				if(tableColumns.get(i).getColumnHeader().contains(ACCESS_CRITERIA_FROM) || tableColumns.get(i).getColumnHeader().contains(ACCESS_CRITERIA_TO)) {
					continue;
				} else {
					TableAccessCriteria accCrt = accessCriteriaMap.get(tableColumns.get(i).getColumnHeader().toUpperCase().trim());
					// "Access Criteria" type column having "Discrete" sampling.
					if(accCrt != null) {
						if(allRows.size() > 0) {
							List<String> updatedRows = new ArrayList<String>();
							for (int j = 0; j < allRows.size(); j++) {
								// Use ":" as delimiter to delimit the values of the columns.
								updatedRows.add(allRows.get(j) + ":" + accCrt.getFrom());
								updatedRows.add(allRows.get(j) + ":" + accCrt.getTo());
							}
							// First clear the previously added rows.
							allRows.clear();
							// Add the updated rows, updated with the current column value to the existing row value.
							allRows.addAll(updatedRows);
						} else {
							allRows.add(accCrt.getFrom());
							allRows.add(accCrt.getTo());
						}
					}
				}
			}
			return allRows;
	}
	
	/**
	 * 
	 * @param row
	 * @param fromAccCrtVal
	 * @param toAccCrtVal
	 * @param fromCrtPos
	 * @return
	 */
	private TableRow getNewRow(TableRow row, String fromAccCrtVal, String toAccCrtVal, int fromCrtPos, int toCrtPos) {
		TableRow newRow = createNewRow();
		// First clone the row data to the newly added row.
		newRow.setCellData(row.getCellData().clone());
		
		if(fromCrtPos != -1) {
			// Copy the last row "To Criteria" value to the "From Criteria" of the new row
			newRow.setCellData(fromCrtPos, fromAccCrtVal);
		}
		// Copy the maximum value to the "To Criteria" of the new row
		newRow.setCellData(toCrtPos, toAccCrtVal);
		return newRow;
	}
	
	/**
	 * Update the Access Criteria rows.
	 * 
	 * @param fromAccessCriteriaIndex
	 * @param accessCriteriaIndex
	 * @param accessCriteriaInfo
	 */
	private void updateAccessCriteriaRows(int fromAccessCriteriaIndex, int accessCriteriaIndex,
			TableAccessCriteria accessCriteriaInfo) {

		// First Sort the list in the ascending order of the Access Criteria.
		tableColumnsSorter.setAscending(true);
		tableColumnsSorter.setSort("" + accessCriteriaIndex);
		tableColumnsSorter.sort(tableRowsDataModel, tableColumns);
		
		if (accessCriteriaInfo.getSampling().equalsIgnoreCase("Continuous")) {
			Set<Long> accCrtColIndexes = new HashSet<Long>();
			if (fromAccessCriteriaIndex != -1)
				accCrtColIndexes.add(new Long(fromAccessCriteriaIndex));
			accCrtColIndexes.add(new Long(accessCriteriaIndex));

			// The list contains the set of rows having duplicate values
			List<Set<Long>> duplicateRows = getAllDistictRowSet(accCrtColIndexes);
			String oldFromColValue = accessCriteriaInfo.getFrom();
			String newFromColValue = accessCriteriaInfo.getFrom();
			for (int i = 0; i < duplicateRows.size(); i++) {
				Set<Long> set = duplicateRows.get(i);
				TableRow row = null;
				for (Long long1 : set) {
					row = tableRowsDataModel.get(long1.intValue());

					// If New "From" column value is equal to the "To" column value
					// of the current row, set the previous iteration row's "From"
					// column value to the current iteration row's "From" column.
					if (isEqual(accessCriteriaInfo.getType(), newFromColValue, row.getCellData(accessCriteriaIndex))) {
						row.setCellData(fromAccessCriteriaIndex, oldFromColValue);
					} else {
						row.setCellData(fromAccessCriteriaIndex, newFromColValue);
					}
					row.setCellData(accessCriteriaIndex, row.getCellData(accessCriteriaIndex));
				}
				if (row != null) {
					oldFromColValue = newFromColValue;
					newFromColValue = row.getCellData(accessCriteriaIndex);
				}
			}
		} // End If for Continuous Sampling.
	}
	
	/**
	 * Update the rows of all the Access Criteria.
	 */
	private void updateAllAccessCriteriaRows() {

		// Iterate through all the Access Criteria Columns and update the Access
		// Criteria rows, if required.
		for (int i = 0; i < getNumberOfAccessCriteriaColumns(); i++) {
			TableAccessCriteria accCriteria = null;
			int toAccessCriteriaIndex = -1;
			int fromAccessCriteriaIndex = -1;
			String columnHeader = tableColumns.get(i).getColumnHeader();
			
			if (columnHeader.contains(ACCESS_CRITERIA_FROM)) {
				// Index of the Access Criteria having "Continuous" Sampling.
				fromAccessCriteriaIndex = i;
				toAccessCriteriaIndex = fromAccessCriteriaIndex + 1;
				accCriteria = accessCriteriaMap.get(columnHeader.replace(ACCESS_CRITERIA_FROM, "").toUpperCase().trim());
			} else if (columnHeader.contains(ACCESS_CRITERIA_TO)) {
				// "To" column has already been processed in the previous
				// iteration, so skip the current iteration.
				continue;
			} else {
				// Index of the Access Criteria having "Discrete" Sampling.
				toAccessCriteriaIndex = i;
				accCriteria = accessCriteriaMap.get(columnHeader.toUpperCase().trim());
			}
			if (toAccessCriteriaIndex != -1)
				updateAccessCriteriaRows(fromAccessCriteriaIndex,
						toAccessCriteriaIndex, accCriteria);
		} // End For Loop
	}
	
	/**
	 * @return total number of Access Criteria Columns in the Multi Criterion
	 *         Table including "From" and "To" columns as well, if any.
	 */
	private int getNumberOfAccessCriteriaColumns() {
		int numberOfCols = 0;
		if (tableData.getCriteriaList() != null && tableData.getCriteriaList().length > 0) {
			for (int i = 0; i < tableData.getCriteriaList().length; i++) {
				if (tableData.getCriteriaList()[i].getSampling().equalsIgnoreCase("Continuous"))
					numberOfCols = numberOfCols + 2; // In this case there are "From" and "To" columns.
				else
					numberOfCols = numberOfCols + 1;
			}
		}
		return numberOfCols;
	}
	
	/**
	 * @return the index of the selected Access Criteria column
	 */
	private int getSelectedAccessCriteriaIndex(String colPrefix) {
		int accCrtindex = -1;
		for (int index = 0; index < tableColumns.size(); index++) {
			if(tableColumns.get(index).getColumnHeader().equalsIgnoreCase(colPrefix + selectedCriteria)) {
				accCrtindex = index;
				break;
			}
		}
		return accCrtindex;
	}
	
	/**
	 * Respond to a click on the <em>Remove Details</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processRemoveDetails() {

		setOperation(OPERATION_REMOVE);
		setFieldChangeInd(true);

		if (getDataType() != null && getDataType().equalsIgnoreCase("C")) { // Checked mode
			// Open the "Select Criteria" modal dialog. 
			selectCriteriaDialogVisible = true;
			setSelectedCriteria("");
			setRenderFromValue(false);
		} else if (getDataType() != null && getDataType().equalsIgnoreCase("F")) { // Free mode
			removeOrAppendUnitValue(true);
			if (selectedRow != null) {
				if (!selectedRow.getRowOid().equals("0")) {
					// If the selected row is the newly added row, then no
					// need to cache
					cacheRemovedRowsKeys.add(selectedRow.getRowOid());
				}
				tableRowsDataModel.remove(selectedRow);
			}
			// After removing the selected row, update the values of the other rows.
			updateAllAccessCriteriaRows();
			selectedRow = null;
			
		} // End Else if Loop.
		
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
	
	/**
	 * Respond to a click on the <em>Import Details</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processImportDetails() {

		importDialogVisible = true;
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
	
	/**
	 * Upload Event triggers on uploading a file by user.
	 * 
	 * @param event
	 */
	public void handleFileUpload(FileUploadEvent event) {
		if (event.getFile() != null)
			uploadedFiles.add(event.getFile());
	}
	
	/**
	 * Respond to click on the OK button in the Import or Select Criteria modal
	 * dialog.
	 * 
	 * @return String String constant used for JSF navigation.
	 * @throws BusinessObjectException
	 * @throws WebServiceException
	 */
	public String submitModalDialog() throws BusinessObjectException,
			WebServiceException {
		
		if (importDialogVisible) {
			try {
				if (uploadedFiles != null && uploadedFiles.size() > 0) {
					tableRowsDataModel.clear();
					for (UploadedFile uploadedFile : uploadedFiles) {
						List<String[]> inputData = parseInputFile(createBufferedReader(uploadedFile), uploadedFile.getFileName());
						if (inputData != null && inputData.size() > 0) {
							boolean rowImported = false;
							String invalidRows = "";
							for (int i = 0; i < inputData.size(); i++) {
								rowImported = addImportedDataToTable(inputData.get(i));
								if (!rowImported) {
									if (StringUtils.hasText(invalidRows))
										invalidRows =  invalidRows + ", "  + (i + 1);
									else
										invalidRows =  invalidRows + (i + 1);
								}
							}
							if (StringUtils.hasText(invalidRows))
								FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_row", invalidRows));
							
							setOperation(OPERATION_IMPORT);
							importDialogVisible = false;
							setFieldChangeInd(true);
						} 
					}
				}
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			}
			if (tableRowsDataModel.size() == 0)
				createDefaultRow();
			
			// Clear the data of the uploaded files.
			uploadedFiles.clear();
			if(!importDialogVisible) { // Indicates that the data has been imported.
				formatDateTypeColumns();
				formatRealTypeColumns();
			}
		}
		// On submitting the "Select Criteria" modal dialog.
		if (selectCriteriaDialogVisible) {
			removeOrAppendUnitValue(true);
			// For Add operation
			if (getOperation().equalsIgnoreCase(OPERATION_ADD)) {
				// If Add operation successful, then only hide the modal dialog.
				if(performAddOnCheckedMode()) {
					setFieldChangeInd(true);
					selectCriteriaDialogVisible = false;
				}
			}
			// For Remove operation
			else if (getOperation().equalsIgnoreCase(OPERATION_REMOVE)) {
				performRemoveOnCheckedMode();
				selectCriteriaDialogVisible = false;
			}
		}
		
		FacesContext.getCurrentInstance().renderResponse();
		return FacesUtils.getCurrentViewId();
	}
	
	
	/**
	 * Remove row/rows when remove operation is triggered, on the Checked mode,
	 * for the selected access criteria.
	 */
	private void performRemoveOnCheckedMode() {

		if (selectedRow == null)
			return;

		TableAccessCriteria selectedAccCrtInfo = accessCriteriaMap.get(selectedCriteria.toUpperCase());
		
		int fromAccCrtIndex = -1;
		int editableAccCrtIndex = -1;
		
		if (selectedAccCrtInfo.getSampling().equalsIgnoreCase("Continuous")) {
			editableAccCrtIndex = getSelectedAccessCriteriaIndex(ACCESS_CRITERIA_TO + " ");
			fromAccCrtIndex = editableAccCrtIndex - 1;
		} else if (selectedAccCrtInfo.getSampling().equalsIgnoreCase("Discrete")) {
			editableAccCrtIndex = getSelectedAccessCriteriaIndex("");
		}

		// If the selected row contains the maximum allowed value for the
		// selected access criteria, then in this case row cannot be removed.
		boolean isValidRemove = true;
		if (isEqual(selectedAccCrtInfo.getType(), selectedRow.getCellData(editableAccCrtIndex), selectedAccCrtInfo.getTo())) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("cannot_remove_maximum"));
			isValidRemove = false;
		}
		// In case of the Discrete sampling, cannot remove the row, if it contains the minimum value.
		else if (selectedAccCrtInfo.getSampling().equalsIgnoreCase("Discrete")) {
			if (isEqual(selectedAccCrtInfo.getType(), selectedRow.getCellData(editableAccCrtIndex), selectedAccCrtInfo.getFrom())) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("cannot_remove_minimum")); 
				isValidRemove = false;
			}
		}

		// If not a valid remove, then return from the function.
		if (!isValidRemove) {
			return;
		}
		
		Iterator<TableRow> rowsIter = null;

		// Iterate and remove the rows
		rowsIter = tableRowsDataModel.iterator();
		String selectedRowFromColValue = null;
		while (rowsIter.hasNext()) {
			TableRow row = rowsIter.next();
			if (isEqual(selectedAccCrtInfo.getType(), row.getCellData(editableAccCrtIndex), selectedRow.getCellData(editableAccCrtIndex))) {
				if(fromAccCrtIndex != -1)
					selectedRowFromColValue = row.getCellData(fromAccCrtIndex);
				if (!row.getRowOid().equals("0")) {
					// If the selected row is not the newly added row in the page, save the row to the cache so that
					// it can be retrieved later on clicking the Submit button, for its actual deletion from the database.
					cacheRemovedRowsKeys.add(row.getRowOid());
				}
				// Remove the row from the table in the page, not from the database.
				rowsIter.remove();
			}
		} // End While loop.
		
		// Indicates Access Criteria of Continuous sampling.
		if(selectedRowFromColValue != null) { 
			// The selected access criteria "To" column's value, of the selected row,
			// also exists in the "From" column of some other row/rows.
			// That value needs to be replaced with the "From" column value of the selected row.
			// Iterate the rows again to update the row/rows as explained above.
			rowsIter = tableRowsDataModel.iterator();
			while (rowsIter.hasNext()) {
				TableRow row = rowsIter.next();
				if (isEqual(selectedAccCrtInfo.getType(), row.getCellData(fromAccCrtIndex), selectedRow.getCellData(editableAccCrtIndex)))
					row.setCellData(fromAccCrtIndex, selectedRowFromColValue);
			} // End While loop.
		} // End If condition.
		selectedRow = null;
	}
	
	/**
	 * Respond to user clicking on the Cancel button in 
	 * a import modal dialog.
	 * 
	 * @return String 
	 *          String constant used for JSF navigation.
	 */
	public String cancelModalDialog() {
		// Clear the data of the uploaded files, if any.
		uploadedFiles.clear();
		
		if (importDialogVisible)
			importDialogVisible = false;
		else if (selectCriteriaDialogVisible)
			selectCriteriaDialogVisible = false;
		
		return null;
	}
	
	/**
	 * @return An instance of BufferedReader, which can be used to access
	 *         contents of the uploaded file <em>uploadFile</em>.
	 * 
	 * @exception FileNotFoundException
	 */
	private BufferedReader createBufferedReader(UploadedFile uploadedFile)
			throws FileNotFoundException {
		InputStreamReader input = null;
		if(uploadedFile != null) {
			InputStream byteStream = new ByteArrayInputStream(uploadedFile.getContent());
			input = new InputStreamReader(byteStream);
		}
		return new BufferedReader(input);
	}
	
	/**
	 * Read all lines in the input csv file used to provide <em>input</em> 
	 * table's data, and create a list of objects representing each of these
	 * lines.
	 * 
	 * @param input
	 *            A Reader set up to provide contents of the input file.
	 * @param fileName
	 *            Name of the input csv file.
	 * 
	 * @exception IOException
	 */
	private List<String[]> parseInputFile(BufferedReader input, String fileName)
			throws IOException {
		List<String[]> tableRowsData = new ArrayList<String[]>();
		boolean columnNumberMismatch = false;
		
		// First line contains column labels.
		String[] headers = buildHeadersArray(input);
		if (headers == null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_data", fileName));
			return tableRowsData;
		} 
		if (headers.length != tableColumns.size()) {
			columnNumberMismatch = true;
		} else {
			// Check if the first line actually contains the columns label or it
			// contains the columns data.
			boolean headerContainColLabel = false;
			for (int j = 0; j < tableColumns.size(); j++) {
				if (headers[j].equalsIgnoreCase(tableColumns.get(j).getColumnHeader())) {
					headerContainColLabel = true;
					break;
				}
			}
			// If the first line contains the columns data, add the data in the list.
			if (!headerContainColLabel)
				tableRowsData.add(headers);
		}
		
		// Subsequent lines contain input data.
		String lineContents = input.readLine();
		if (lineContents == null && tableRowsData.isEmpty()) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_data", fileName));
			return tableRowsData;
		}
		
		while (lineContents != null) {
			// A line must contain plain text with no tabs.
			/*
			 * if (lineContents.matches("^.*\\p{Cntrl}.*$"))
			 */
			// A line must have at least one character other than white space
			// and a comma, in order to be considered source of data to import.
			if (lineContents.matches("^.*[^\\s,].*$")) {
				String[] tableRowData = lineContents.split(",", -1);
				
				if(tableRowData.length != tableColumns.size()) {
					columnNumberMismatch = true;
				} else {
					tableRowsData.add(tableRowData);
				}
			}
			lineContents = input.readLine();
		}
		
		if(columnNumberMismatch) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("column_numbers_mismatch", fileName));
			tableRowsData = null;
		}
		
		return tableRowsData;
	}
	
	/**
	 * Read the first line of the input csv file, and create an array of String
	 * values, representing column header labels.
	 * 
	 * @param input
	 *            A Reader set up to provide contents of the input file.
	 * 
	 * @exception IOException
	 */
	private String[] buildHeadersArray(BufferedReader input) throws IOException {
		String headerRow = input.readLine();
		if (headerRow == null)
			return null;

		/*if (headerRow.matches("^.*\\p{Cntrl}.*$"))
			throw new Exception();*/

		String[] headers = headerRow.split(",", -1);
		for (int i = 0, n = headers.length; i < n; i++)
			headers[i] = headers[i].trim();

		// If empty cells are found at the end of the header row, then remove
		// them.
		List<String> fixedHeaderList = Arrays.asList(headers);
		List<String> headerList = new ArrayList<String>(fixedHeaderList);
		for (int i = headerList.size() - 1; i >= 0; i--) {
			if (headerList.get(i).length() == 0)
				headerList.remove(i);
			else
				break;
		}
		return headers;
	}
	
	/**
	 * @param cellData
	 *            Imported data to be added to the table
	 */
	private boolean addImportedDataToTable(String [] cellData) {
		
		boolean importedDataValid = true;
		if (tableRowsDataModel != null) {
			// Create and Add new row
			TableRow newRow = new TableRow();
			// Set 0 as the temporary Row Key of newly added row
			newRow.setRowOid("0");
			newRow.setCellData(cellData);
			newRow.setInvalidTextLabelStyleClass(getInvalidTextLabelDefaultStyleClass());
			
			importedDataValid = validateTableData(newRow);
			
			if (importedDataValid) {
				if (tableRowsDataModel.size() < ROWS_PER_PAGE_IN_MULTICRITERIA_TABLE)
					tableRowsDataModel.add(tableRowsDataModel.size(), newRow);
				else
					tableRowsDataModel.add(ROWS_PER_PAGE_IN_MULTICRITERIA_TABLE - 1, newRow);
			}
		}
		return importedDataValid;
	}
	
	/**
	 * @return Set of all the columns of type Return Value.
	 */
	private Set<String> getReturnValueColumnSet() {
		Set<String> retValueColSet = new HashSet<String>();
		if(tableData.getReturnValueList() != null && tableData.getReturnValueList().length > 0) {
			for (int i = 0; i < tableData.getReturnValueList().length; i++) {
				retValueColSet.add(tableData.getReturnValueList()[i].getLabel().toUpperCase());
			}
		}
		return retValueColSet;
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processSubmit() throws WebServiceException {
		removeOrAppendUnitValue(true);
		if(!validateOnSubmit()) {
			return "";
		}

		BWSessionData sessionData = (BWSessionData) getSessionData();
		TableManagement request = (TableManagement) getBean("tableManagement");

		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		TableInfo tableInfo = (TableInfo) getBean("tableInfo");
		tableInfo.setSourceInfoOid(((BWUserContext) sessionData.getUserContext()).getTableData().getTableOid());
		tableInfo.setSourceInfoDate(tableData.getEffectiveDate());
		tableInfo.setSourceInfoLabel(getTableIdName().toUpperCase());
		if(getEndDate() == null || getEndDate().equals(""))
			tableInfo.setSourceInfoEndDate("99999999");
		else
			tableInfo.setSourceInfoEndDate(DateHelper.toFormattedNumericString0s9s(getEndDate()));

		List<TableDataRowInfo> sourceDataRow = new ArrayList<TableDataRowInfo>();
		
		// Add the removed rows for processing
		if (cacheRemovedRowsKeys != null && cacheRemovedRowsKeys.size() > 0) {
			for (String rowKey : cacheRemovedRowsKeys) {
				TableDataRowInfo rowInfo = new TableDataRowInfo();
				rowInfo.setSourceRowAction(DELETE_ROW);
				rowInfo.setSourceRowOid(rowKey);
				sourceDataRow.add(rowInfo);
			}
		}
		if (tableRowsDataModel != null) {
			boolean isNewRangesExist = newRangesExist();
			for (int index = 0; index < tableRowsDataModel.size(); index++) {
				TableRow row = tableRowsDataModel.get(index);
				if (row != null) {
					
					TableDataRowInfo rowInfo = new TableDataRowInfo();
					if (row.getRowOid().equals("0")) { // Indicates new added row
						// Before submitting the data, convert the value in date
						// type columns to string date format supported by BW Database.
						convertToDatabaseDateFormat(row);
						rowInfo.setSourceRowAction(ADD_ROW);
						rowInfo.setSourceRowData(row.getCellData());
						sourceDataRow.add(rowInfo);
					} else if(isNewRangesExist) {
						convertToDatabaseDateFormat(row);
						rowInfo.setSourceRowAction(UPDATE_ROW);
						rowInfo.setSourceRowOid(row.getRowOid());
						rowInfo.setSourceRowData(row.getCellData());
						sourceDataRow.add(rowInfo);
					} else if (row.isDirty()) { // Indicates existing row has been changed.
						convertToDatabaseDateFormat(row);
						rowInfo.setSourceRowAction(UPDATE_ROW);
						rowInfo.setSourceRowOid(row.getRowOid());
						rowInfo.setSourceRowData(row.getCellData());
						sourceDataRow.add(rowInfo);
					}
				}
			}
		}
		
		tableInfo.setSourceDataRow(sourceDataRow.toArray(new TableDataRowInfo[sourceDataRow.size()]));
		TableRequest tableRequest = (TableRequest) getBean("tableRequest");
		tableRequest.setSourceInfo(tableInfo);
		tableRequest.setTransRefGUID("TableMgmt");
		tableRequest.setTransType("data");
		tableRequest.setTransSubType("modify");
		request.setTableRequest(tableRequest);
		try {
			// Invoke Modify table data Web Service
			TableManagement response = (TableManagement) getStub().process(
					request);
			if (response != null && response.getTableResponse() != null
					&& response.getTableResponse().getTableResults() != null) {
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("MultiCriterionTableBackingBean");
			} else {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		} catch (Throwable e) {
			e.printStackTrace();
		}
		return "";
	}
	
	/**
	 * Check for the existence of any new ranges.
	 * 
	 * @return <code>true</code> if the new range exists <code>false</code>
	 *         otherwise.
	 */
	private boolean newRangesExist() {
		boolean isNewRangeExist = false;
		
		if(accCrtToColIndexRangeSetMap != null) {
			for (TableRow row : tableRowsDataModel) {
				for (Iterator<Integer> iterator = accCrtToColIndexRangeSetMap
						.keySet().iterator(); iterator.hasNext();) {
					int colIndex = iterator.next();
					String rangeStr = row.getCellData(colIndex - 1) + "-" + row.getCellData(colIndex);
					if (!accCrtToColIndexRangeSetMap.get(colIndex).contains(rangeStr)) {
						isNewRangeExist = true;
						break;
					}
				}
				if (isNewRangeExist)
					break;
			}
		}

		return isNewRangeExist;
	}
	
	/**
	 * Validates form input data.
	 * 
	 * @return <code>true</code> if the validation is successful or
	 *         <code>false</code> otherwise.
	 */
	private boolean validateOnSubmit() {
		
		if(getTableIdName() == null || getTableIdName().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_table_id_name"));
		}
		
		if(getCreationDate() != null && getEndDate() != null && getEndDate().before(getCreationDate())) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("end_date_before_creation_date"));
		}
		
		// Checks the validity of the table data
		if(!validateTableData(selectedRow)) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_valid_data"));
		} else {
			// If all the entered data is valid, check for the duplicate rows
			List<Set<Long>> duplicateRows = getAllDistictRowSet(null);
			if(duplicateRows != null && duplicateRows.size() > 0) {
				for (Set<Long> set : duplicateRows) {
					if(set.size() > 1) {
						String duplicate = "";
						for (Iterator<Long> iterator = set.iterator(); iterator.hasNext();) {
							duplicate = duplicate + ((Long) iterator.next() + 1) + ", ";
						}
						FacesUtils.addErrorMessage(errorUtil.getMessage("duplicate_rows") + duplicate.trim().substring(0, duplicate.length() - 2));
					}
				}
			}
		}
		
		if(getDataType() != null && getDataType().equalsIgnoreCase("C")) {
			if(!validateOnCheckedMode(false)) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("checked_mode_consistency_errors"));
			}
		}
		
		if(FacesUtils.hasErrorMessages()) {
			return false;
		}
		return true;
	}
	
	/**
	 * Validates the Table data.
	 * 
	 * @return <code>true</code> if the validation is successful or
	 *         <code>false</code> otherwise.
	 */
	private boolean validateTableData(TableRow row) {
		
		boolean isValidationSuccessful = true;

		if (row != null) { 
			for (int j = 0; j < tableColumns.size(); j++) {
				TableColumnHeader column = tableColumns.get(j);
				// First check for the blank value on the Access criteria type
				// columns only
				if (!getReturnValueColumnSet().contains(column.getColumnHeader().toUpperCase())
						&& (row.getCellData(j) == null || row.getCellData(j).trim().equals(""))) {
					isValidationSuccessful = false;
					row.setInvalidTextLabelStyleClass(j, INVALID_TEXT_LABEL_STYLE_CLASS);
				} else if (!checkForDataType(column.getColumnType(), row.getCellData(j))) {
					isValidationSuccessful = false;
					row.setInvalidTextLabelStyleClass(j, INVALID_TEXT_LABEL_STYLE_CLASS);
				} else {
					// Text box having the valid value
					row.setInvalidTextLabelStyleClass(j, "");
				}
			}
		}
		
		return isValidationSuccessful;
	}
	
	/**
	 * Validates the Column data.
	 * 
	 * @param columnType
	 *            The Column Type indicates the data type of the column.
	 * @param columnValueToValidate
	 *            The value of the Column to be validated.
	 * 
	 * @return <code>true</code> if the validation is successful or
	 *         <code>false</code> otherwise.
	 */
	private boolean checkForDataType(String columnType, String columnValueToValidate) {
		boolean isValidationSuccessful = true;
		if (columnValueToValidate == null || columnValueToValidate.equals(""))
			return isValidationSuccessful;

		if (columnType != null) {
			if (columnType.equalsIgnoreCase(COLUMN_TYPE_INTEGER)) {
				try {
					Long.valueOf(columnValueToValidate);
				} catch (NumberFormatException e) {
					isValidationSuccessful = false;
				}
			} else if (columnType.equalsIgnoreCase(COLUMN_TYPE_REAL)) {
				try {
					Double.valueOf(columnValueToValidate);
				} catch (NumberFormatException e) {
					isValidationSuccessful = false;
				}
			} else if (columnType.equalsIgnoreCase(COLUMN_TYPE_DATE)) {
				try {
					columnValueToValidate = DateHelper.toFormattedString(DateHelper.parseDate0s9s(columnValueToValidate, DATE_STRING_FORMAT_yyyyMMdd));
				} catch (ParseException e) {
					e.printStackTrace();
				}
				isValidationSuccessful = isValidDateString(columnValueToValidate, DATE_STRING_FORMAT);
			}
		}
		return isValidationSuccessful;
	}
	
	/**
	 * Validates the Date String.
	 * 
	 * @param dateToValidate
	 *            The value of the date to check.
	 * @param dateFormat
	 * 
	 * @return <code>true</code> if the validation is successful or
	 *         <code>false</code> otherwise.
	 */
	private boolean isValidDateString(String dateToValidate, String dateFormat) {

		if (dateToValidate == null) {
			return false;
		}
		SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
		sdf.setLenient(false);
		try {
			// If not valid, it will throw ParseException
			sdf.parse(dateToValidate);
		} catch (ParseException e) {
			return false;
		}
		
		// Check the length of the date's year
		String[] dateArr = dateToValidate.split("/");
		if (dateArr.length == 3) {
			// If the length is not equal to 4, indicates the invalid date.
			if (dateArr[2].length() != 4)
				return false;
		}
		
		return true;
	}
	
	/**
	 * Validates the table data on switching to the Checked Mode.
	 * 
	 * @return boolean true if the validation is successful or false if not.
	 */
	private boolean validateOnCheckedMode(boolean onPageLoad) {
		
		if(tableRowsDataModel.size() == 0) {
			return true;
		}
		
		formatDateTypeColumns();
		formatRealTypeColumns();
		removeOrAppendUnitValue(true);
		
		Set<Integer> accCrtIndexes = buildAccessCriteriaColIndexList(onPageLoad);
		
		// Build a map of editable Access Criteria values. Put Index of Access Criteria as a Key and 
		// Set object as a Value, the Set contains all the distinct values exist in the Access Criteria column. 
		Map<Integer,Set<String>> accCrtUniqueValuesMap = new HashMap<Integer, Set<String>>();
		
		for (Iterator<Integer> iterator = accCrtIndexes.iterator(); iterator.hasNext();) {
			Integer accCrtIndex = (Integer) iterator.next();
			accCrtUniqueValuesMap.put(accCrtIndex, new HashSet<String>());
		}
		
		// Get all the distinct values currently exists in the Access Criteria editable columns. 
		for (TableRow row : tableRowsDataModel) {
			String currentRow = null;
			for (int i = 0; i < tableColumns.size(); i++) {
				if(accCrtIndexes.contains(i)) {
					// Get the Set corresponding to the index and add the current value of the columns in the set.
					// We are using Set as we need to find all the distinct values.
					accCrtUniqueValuesMap.get(i).add(row.getCellData(i));
				}
				/*if(onPageLoad) {
					if(currentRow == null)
						currentRow = "";
					currentRow = currentRow + row.getCellData(i) + ":";
				}*/
			}
			/*if(onPageLoad) {
				if(accCrtToColIndexRangeSetMap == null)
					accCrtToColIndexRangeSetMap = new HashMap<String, String>();
				accCrtToColIndexRangeSetMap.put(row.getRowOid(), currentRow);
			}*/
		}
		// If error report is generated, return "false" as validation is not successful, otherwise return "true".
		return !isErrorReportGenerated(accCrtUniqueValuesMap, onPageLoad);
	}
	
	/**
	 * 
	 * @return
	 */
	private Set<Integer> buildAccessCriteriaColIndexList(boolean onPageLoad) {
		Set<Integer> accCrtIndexes = new TreeSet<Integer>();
		// Get the indexes of the editable Access Criteria columns.
		for (int i = 0; i < getNumberOfAccessCriteriaColumns(); i++) {
			if(tableColumns.get(i).getColumnHeader().contains(ACCESS_CRITERIA_TO)) {
				accCrtIndexes.add(i);
				if(onPageLoad) {
					if(accCrtToColIndexRangeSetMap == null) {
						accCrtToColIndexRangeSetMap = new HashMap<Integer, Set<String>>();
						accCrtToColIndexRangeSetMap.put(i, new HashSet<String>());
					} else
						accCrtToColIndexRangeSetMap.put(i, new HashSet<String>());
				} // End if on page load.
			}
			else if(accessCriteriaMap.get(tableColumns.get(i).getColumnHeader().toUpperCase().trim()) != null)
				accCrtIndexes.add(i);
		}
		
		return accCrtIndexes;
	}
	
	/**
	 * 
	 * @param map
	 * @return boolean true if the Error Report is generated.
	 */
	private boolean isErrorReportGenerated(Map<Integer,Set<String>> accCrtUniqueValuesMap, boolean onPageLoad) {
		
		Set<String> currentRows = buildCurrentRows(accCrtUniqueValuesMap, onPageLoad);
		List<String> allRows = buildAllPossibleRows(accCrtUniqueValuesMap);
		Set<String> missingRows = new HashSet<String>();
		
		Set<String> allPossibleRowSet = new HashSet<String>();
		allPossibleRowSet.addAll(allRows);
		
		for (Iterator<String> iterator = allPossibleRowSet.iterator(); iterator.hasNext();) {
			String row = iterator.next();
			if(!currentRows.contains(row)) {
				missingRows.add(row);
			}
		}
		if(missingRows.size() > 0) {
			FacesUtils.setSessionAttribute("MissingRows", missingRows);
			return true;
		} else if (FacesUtils.getSessionAttribute("DuplicateRows") != null) {
			FacesUtils.removeSessionAttribute("DuplicateRows");
			return true;
		}
		return false;
	}
	
	/**
	 * Build the Set of the unique rows currently present in the page, with each row
	 * contains the editable Access Criteria columns value separated by ":".
	 * 
	 * @param map
	 * @return
	 */
	private Set<String> buildCurrentRows(Map<Integer,Set<String>> accCrtUniqueValuesMap, boolean onPageLoad) {
		
		Set<String> currentRows = new HashSet<String>();
		Set<String> duplicateRows = new HashSet<String>();
		
		for (TableRow row : tableRowsDataModel) {
			String currentRow = "";
			for (Iterator<Integer> iterator = accCrtUniqueValuesMap.keySet().iterator(); iterator.hasNext();) {
				int index = iterator.next();
				currentRow = currentRow + row.getCellData(index) + ":";
				if(onPageLoad)
					buildAccessCriteriaRanges(index, row);
			}
			if(!currentRow.equals("")) {
				if(currentRows.contains(currentRow.substring(0, currentRow.length() - 1)))
					duplicateRows.add(currentRow.substring(0, currentRow.length() - 1));
				else
					currentRows.add(currentRow.substring(0, currentRow.length() - 1));
			}
			
		}
		
		if(duplicateRows.size() > 0) {
			FacesUtils.setSessionAttribute("DuplicateRows", duplicateRows);
		}
		
		return currentRows;
	}
	
	/**
	 * 
	 * @param accCrtUniqueValuesMap
	 * @return
	 */
	private List<String> buildAllPossibleRows(Map<Integer, Set<String>> accCrtUniqueValuesMap) {

		// Get all the distinct values currently exists in the editable Access Criteria columns.
		Set<Integer> indexes = accCrtUniqueValuesMap.keySet();
		TableAccessCriteria accCrtInfo = null;

		for (Integer index : indexes) {
			if (tableColumns.get(index).getColumnHeader().contains(ACCESS_CRITERIA_TO)) {
				accCrtInfo = accessCriteriaMap.get(tableColumns.get(index).getColumnHeader().replace(ACCESS_CRITERIA_TO, "")
						.toUpperCase().trim());
				accCrtUniqueValuesMap.get(index).add(accCrtInfo.getTo());
			} else {
				// If Access Criteria is having "Discrete" sampling, then add
				// both "From and "To" values to the Set of all the distinct
				// values of the Access Criteria.
				accCrtInfo = accessCriteriaMap.get(tableColumns.get(index).getColumnHeader().toUpperCase().trim());

				accCrtUniqueValuesMap.get(index).add(accCrtInfo.getFrom());
				accCrtUniqueValuesMap.get(index).add(accCrtInfo.getTo());
			}
		}
		List<String> allRows = new ArrayList<String>();

		for (int accCrtIndex = 0; accCrtIndex < getNumberOfAccessCriteriaColumns(); accCrtIndex++) {
			if (accCrtUniqueValuesMap.get(accCrtIndex) != null) {
				Set<String> accCrtUniqueValues = accCrtUniqueValuesMap.get(accCrtIndex);
				if (allRows.size() > 0) {
					List<String> updatedRows = new ArrayList<String>();
					for (int j = 0; j < allRows.size(); j++) {
						
						for (String accCrtValue : accCrtUniqueValues) {
							// Use ":" as delimiter to separate the values of the columns.
							updatedRows.add(allRows.get(j) + ":" + accCrtValue);
						}
					}
					// First clear the previously added rows.
					allRows.clear();
					// Add the updated rows, updated with the current column
					// value to the existing row value.
					allRows.addAll(updatedRows);
				}
				// Add First Access Criteria column value to the list.
				else {
					for (String accCrtValue : accCrtUniqueValues)
						allRows.add(accCrtValue);
				}
			}

		}
		return allRows;
	}
	
	/**
	 * Build all the stored ranges of the access criteria of continuous
	 * sampling.
	 * 
	 * @param index
	 *            Index of the "To" Access Criteria column
	 * @param row
	 *            Indicates a table row.
	 */
	private void buildAccessCriteriaRanges(int index, TableRow row) {
		if(accCrtToColIndexRangeSetMap != null && accCrtToColIndexRangeSetMap.get(index) != null) { // Indicates the access criteria is of continuous sampling.
			String rangeStr = row.getCellData(index - 1) + "-" + row.getCellData(index);
			accCrtToColIndexRangeSetMap.get(index).add(rangeStr);
		}
	}
	
	/**
	 * Identify all the duplicate rows for the given set of columns.
	 * 
	 * @param columns
	 * @return List of all the duplicate rows set.
	 */
	private List<Set<Long>> getAllDistictRowSet(Set<Long> columns) {

		List<Set<Long>> duplicateRows = new ArrayList<Set<Long>>();
		
		if (tableRowsDataModel.size() == 1) {
			Set<Long> rowSet = new HashSet<Long>();
			rowSet.add(new Long(tableRowsDataModel.size()-1));
			duplicateRows.add(rowSet);
			return duplicateRows;
		}
		
		for (int i = 0; i < tableRowsDataModel.size() - 1; i++) {
			// If the current row's duplicate rows are already identified, by
			// pass the current iteration.
			if (rowExistInDuplicateRowSet(duplicateRows, i)) {
				continue;
			}
			
			TableRow row1 = tableRowsDataModel.get(i);
			Set<Long> duplicateRowSet = new TreeSet<Long>();
			duplicateRowSet.add(new Long(i));
			
			for (int j = i + 1; j < tableRowsDataModel.size(); j++) {
				boolean isDuplicate = true;
				
				TableRow row2 = tableRowsDataModel.get(j);
				
				for (int k = 0; k < tableColumns.size(); k++) {
					if(columns != null) {
						// Check the duplicate rows for the columns in the set only, not in the entire table.
						if(!columns.contains(Long.valueOf(k)))
							continue;
					}
					TableColumnHeader column = tableColumns.get(k);
					boolean equal =  isEqual(column.getColumnType(), row1.getCellData(k), row2.getCellData(k));
					if(!equal) {
						isDuplicate = false;
						break;
					}
				} // End for loop k
				
				if(isDuplicate) {
					duplicateRowSet.add(new Long(j));
				}
			} // End for loop j
			
			duplicateRows.add(duplicateRowSet);
		} // End for loop i
		
		if (tableRowsDataModel.size() > 0 && !rowExistInDuplicateRowSet(duplicateRows, tableRowsDataModel.size()-1)) {
			Set<Long> duplicateRowSet = new HashSet<Long>();
			duplicateRowSet.add(new Long(tableRowsDataModel.size()-1));
			duplicateRows.add(duplicateRowSet);
		}
		
		return duplicateRows;
	}
	
	/**
	 * To check whether the current row has already been added to any set of the
	 * duplicate rows.
	 * 
	 * @param duplicateRows
	 *            List containing all the duplicate rows set.
	 * @param rowIndex
	 *            index of the current row
	 * @return true of false.
	 */
	private boolean rowExistInDuplicateRowSet(List<Set<Long>> duplicateRows, int rowIndex) {
		boolean isExist = false;
		if (duplicateRows.size() > 0) {
			for (Set<Long> rowSet : duplicateRows) {
				if (rowSet.contains(new Long(rowIndex))) {
					isExist = true;
					break;
				}
			}
		}
		return isExist;
	}
	
	/**
	 * Utility method which compares two values for equality based on the data type of the values.
	 * 
	 * @param columnType
	 *            The Column Type indicates the data type of the column.
	 * @param valColRow1
	 * 			  The value of the Column of a row to be compared.
	 * @param valColRow2
	 * 			  The value of the Column of the other row to be compared.
	 *            
	 * @return boolean true if the two column values are equal.
	 */
	private boolean isEqual(String columnType, String valColRow1, String valColRow2) {
		boolean isEqual = false;

		if ((valColRow1 == null || valColRow1.equals("")) && (valColRow2 == null || valColRow2.equals(""))) {
			isEqual = true;
		} else if ((valColRow1 != null && !valColRow1.equals("")) && (valColRow2 == null || valColRow2.equals(""))) {
			isEqual = false;
		} else if ((valColRow1 == null || valColRow1.equals("")) && (valColRow2 != null && !valColRow2.equals(""))) {
			isEqual = false;
		} else {
			if (columnType.equalsIgnoreCase(COLUMN_TYPE_INTEGER)) {
				try {
					if (Long.valueOf(valColRow1).equals(Long.valueOf(valColRow2))) {
						isEqual = true;
					}
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}
			} else if (columnType.equalsIgnoreCase(COLUMN_TYPE_REAL)) {
				try {
					if (Double.valueOf(valColRow1).equals(Double.valueOf(valColRow2))) {
						isEqual = true;
					}
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}
			} else if (columnType.equalsIgnoreCase(COLUMN_TYPE_DATE)) {
				try {
					if (DateHelper.parseDate0s9s(valColRow1, DATE_STRING_FORMAT_yyyyMMdd).equals(DateHelper.parseDate0s9s(valColRow2, DATE_STRING_FORMAT_yyyyMMdd))) {
						isEqual = true;
					}
				} catch (ParseException e) {
					e.printStackTrace();
				}

			} else {
				if (valColRow1.equalsIgnoreCase(valColRow2)) {
					isEqual = true;
				}
			}
		}

		return isEqual;
	}
	
	/**
	 *  Utility method to compare two values.
	 *  
	 * @param columnType
	 * @param value
	 * @param anotherValue
	 * @return
	 */
	private int compare(String columnType, String value, String anotherValue) {

		try {
			if (columnType.equalsIgnoreCase(MultiCriterionTableBackingBean.COLUMN_TYPE_STRING)) {
				return value.compareTo(anotherValue);
			} else if (columnType.equalsIgnoreCase(MultiCriterionTableBackingBean.COLUMN_TYPE_INTEGER)) {
				return Integer.valueOf(value).compareTo(Integer.valueOf(anotherValue));
			} else if (columnType.equalsIgnoreCase(MultiCriterionTableBackingBean.COLUMN_TYPE_REAL)) {
				return Double.valueOf(value).compareTo(Double.valueOf(anotherValue));
			} else if (columnType.equalsIgnoreCase(MultiCriterionTableBackingBean.COLUMN_TYPE_DATE)) {
				Date dateValue = DateHelper.parseDate0s9s(value, MultiCriterionTableBackingBean.DATE_STRING_FORMAT);
				Date dateAnotherValue = DateHelper.parseDate0s9s(anotherValue, MultiCriterionTableBackingBean.DATE_STRING_FORMAT);
				return dateValue.compareTo(dateAnotherValue);
			}
		} catch (Exception ex) {
			
		}

		return 0;
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button. Cancels all the Result
	 * changes
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("MultiCriterionTableBackingBean");
		return "MULTICRITERIONTABLE";
	}
	
	public void processDelete() throws WebServiceException{
		BWSessionData sessionData = (BWSessionData) getSessionData();
		TableManagement request = (TableManagement) getBean("tableManagement");

		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		TableInfo tableInfo = (TableInfo) getBean("tableInfo");
		
		tableInfo.setSourceInfoOid(((BWUserContext) sessionData.getUserContext()).getTableData().getTableOid());
		tableInfo.setSourceInfoDate(tableData.getEffectiveDate());
		tableInfo.setSourceInfoLabel(getTableIdName().toUpperCase());
		if(getEndDate() == null || getEndDate().equals(""))
			tableInfo.setSourceInfoEndDate("99999999");
		else
			tableInfo.setSourceInfoEndDate(DateHelper.toFormattedNumericString0s9s(getEndDate()));
		
		TableRequest tableRequest = (TableRequest) getBean("tableRequest");
		tableRequest.setSourceInfo(tableInfo);
		tableRequest.setTransRefGUID("TableMgmt");
		tableRequest.setTransType("delete");
		tableRequest.setTransSubType("modify");
		request.setTableRequest(tableRequest);
		
		try {
			// Invoke Table Management Create Web Service
			TableManagement response = (TableManagement) getStub().process(request);
			if (response != null && response.getTableResponse() != null && response.getTableResponse().getTableResults() != null) {
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("MultiCriterionTableBackingBean");
			} else {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		} catch (Throwable e) {
			e.printStackTrace();
		}
	}
	
	private String appendZero(String decimalStr, int size) {
		// Sanity check size
		if (size < 0)
			return decimalStr;

		if (decimalStr.length() < size) {
			StringBuilder sb = new StringBuilder();
			sb.append(decimalStr);
			char ch = '0';
			int count = size - decimalStr.length();
			for (int i = 0; i < count; i++) {
				sb.append(ch);
			}
			return sb.toString();
			
		} else if(decimalStr.length() > size) {
			decimalStr = decimalStr.substring(0, size);
		}

		return decimalStr;
	}
	
	public boolean isCmdAddDetailsBtnAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "addDetailsBtn");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
	public boolean isCmdRemoveDetailsBtnAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "removeDetailsBtn");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
	public boolean isCmdImportBtnAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "importBtn");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
} // End Class MultiCriterionTableBackingBean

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
	public void sort(List objects, List tableColumns) {
    	if(sort != null && !sort.trim().equals("")) {
    		//sort = "0";
    		Collections.sort(objects, new DynamicTableComparator(tableColumns, Integer.valueOf(sort).intValue()));
        	if(!ascending) {
        		Collections.reverse(objects);
        	}
    	}
    }
} // End Class DynamicTableSortHelper

/**
 * This Class is responsible for comparing any two rows of the dynamically
 * selected Multi Criterion Table.
 */
class DynamicTableComparator implements Comparator<TableRow> {
	
	private String colType;
	private int index;
	
	public DynamicTableComparator(List<TableColumnHeader> columns, int index) {
		setColumnType(columns, index);
	}
	
	private void setColumnType(List<TableColumnHeader> columns, int index) {
    	if(columns != null && columns.size() > 0 && index >= 0) {
    		this.colType = columns.get(index).getColumnType();
    		this.index = index;
    	}
    }
	
	@Override
	public int compare(TableRow row1, TableRow row2) {

		try {
			if (colType.equalsIgnoreCase(MultiCriterionTableBackingBean.COLUMN_TYPE_STRING)) {
				return row1.getCellData(index).compareTo(row2.getCellData(index));
			} else if (colType.equalsIgnoreCase(MultiCriterionTableBackingBean.COLUMN_TYPE_INTEGER)) {
				return Integer.valueOf(row1.getCellData(index)).compareTo(Integer.valueOf(row2.getCellData(index)));
			} else if (colType.equalsIgnoreCase(MultiCriterionTableBackingBean.COLUMN_TYPE_REAL)) {
				return Double.valueOf(row1.getCellData(index)).compareTo(Double.valueOf(row2.getCellData(index)));
			} else if (colType.equalsIgnoreCase(MultiCriterionTableBackingBean.COLUMN_TYPE_DATE)) {
				Date dateRow1 = DateHelper.parseDate0s9s(row1.getCellData(index), MultiCriterionTableBackingBean.DATE_STRING_FORMAT);
				Date dateRow2 = DateHelper.parseDate0s9s(row2.getCellData(index), MultiCriterionTableBackingBean.DATE_STRING_FORMAT);
				return dateRow1.compareTo(dateRow2);
			}
		} catch (Exception e) {
			// Method only compares the values not validating the values. So
			// just suppress the exception comes due to the invalid data.
			// Data validation logic is handled by the another method and
			// that method throws the appropriate message on encountering the invalid data.
		}

		return 0;
	}
} // End Class DynamicTableComparator

