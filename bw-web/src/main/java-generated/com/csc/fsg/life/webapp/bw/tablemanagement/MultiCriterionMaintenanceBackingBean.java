package com.csc.fsg.life.webapp.bw.tablemanagement;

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
import com.csc.fsg.life.webapp.bw.common.*;

// business objects
import com.csc.fsg.life.bw.tablemanagement.bo.TableAccessCriteria;
import com.csc.fsg.life.bw.tablemanagement.bo.TableReturnValue;




/**
 * Basic backing bean for the MultiCriterionMaintenance event.
 */
@SuppressWarnings("unused")
public class MultiCriterionMaintenanceBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "MultiCriterionMaintenance";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object TableAccessCriteria. */
	protected List tableAccessCriteria = new ArrayList();

	/** List supporting table for object TableReturnValue. */
	protected List tableReturnValue = new ArrayList();

	/** Presentation only field for property pageMode. */
	protected String pageMode;

	
	/** Presentation only field for property operationAccessCriteria. */
	protected String operationAccessCriteria;

	
	/** Presentation only field for property operationReturnedValue. */
	protected String operationReturnedValue;

	
	/** Presentation only field for property validationStatus. */
	protected String validationStatus;

	
	/** Presentation only field for property tableId. */
	protected String tableId;

	
	/** Presentation only field for property tableIdName. */
	protected String tableIdName;

	
	/** Presentation only field for property creationDate. */
	protected Date creationDate;

	
	/** Presentation only field for property endDate. */
	protected Date endDate;

	
	/** Presentation only field for property ratchet. */
	protected String ratchet;

	
	/** Presentation only field for property accessCriteriaType. */
	protected String accessCriteriaType;

	
	/** Presentation only field for property accessCriteriaIntegerPart. */
	protected Long accessCriteriaIntegerPart;

	
	/** Presentation only field for property accessCriteriaUnit. */
	protected String accessCriteriaUnit;

	
	/** Presentation only field for property accessCriteriaLength. */
	protected Long accessCriteriaLength;

	
	/** Presentation only field for property accessCriteriaLabel. */
	protected String accessCriteriaLabel;

	
	/** Presentation only field for property accessCriteriaDecimalPart. */
	protected Long accessCriteriaDecimalPart;

	
	/** Presentation only field for property accessCriteriaRatio. */
	protected Double accessCriteriaRatio;

	
	/** Presentation only field for property sampling. */
	protected String sampling;

	
	/** Presentation only field for property from. */
	protected String from;

	
	/** Presentation only field for property to. */
	protected String to;

	
	/** Presentation only field for property fromDate. */
	protected Date fromDate;

	
	/** Presentation only field for property toDate. */
	protected Date toDate;

	
	/** Presentation only field for property returnedValueType. */
	protected String returnedValueType;

	
	/** Presentation only field for property returnedValueIntegerPart. */
	protected Long returnedValueIntegerPart;

	
	/** Presentation only field for property returnedValueUnit. */
	protected String returnedValueUnit;

	
	/** Presentation only field for property returnedValueLength. */
	protected Long returnedValueLength;

	
	/** Presentation only field for property returnedValueLabel. */
	protected String returnedValueLabel;

	
	/** Presentation only field for property returnedValueDecimalPart. */
	protected Long returnedValueDecimalPart;

	
	/** Presentation only field for property returnedValueRatio. */
	protected Double returnedValueRatio;

	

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
	 * Returns the list of TableAccessCriteria objects. 
	 * @return the list of TableAccessCriteria objects. 
	 */
	public List getTableAccessCriteria() {
		return tableAccessCriteria;
	}

	/**
	 * Returns the list of TableReturnValue objects. 
	 * @return the list of TableReturnValue objects. 
	 */
	public List getTableReturnValue() {
		return tableReturnValue;
	}

	/**
	 * Returns the PageMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PageMode presentation only field.
	 * @see #setPageMode
	 */
	public String getPageMode()
	{
		return pageMode;
	}
		
	/**
	 * Sets the PageMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PageMode presentation only field.
	 * @see #getPageMode
	 */
	public void setPageMode(String value) {
		pageMode = value;
	}

	/**
	 * Returns the OperationAccessCriteria presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OperationAccessCriteria presentation only field.
	 * @see #setOperationAccessCriteria
	 */
	public String getOperationAccessCriteria()
	{
		return operationAccessCriteria;
	}
		
	/**
	 * Sets the OperationAccessCriteria presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OperationAccessCriteria presentation only field.
	 * @see #getOperationAccessCriteria
	 */
	public void setOperationAccessCriteria(String value) {
		operationAccessCriteria = value;
	}

	/**
	 * Returns the OperationReturnedValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OperationReturnedValue presentation only field.
	 * @see #setOperationReturnedValue
	 */
	public String getOperationReturnedValue()
	{
		return operationReturnedValue;
	}
		
	/**
	 * Sets the OperationReturnedValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OperationReturnedValue presentation only field.
	 * @see #getOperationReturnedValue
	 */
	public void setOperationReturnedValue(String value) {
		operationReturnedValue = value;
	}

	/**
	 * Returns the ValidationStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ValidationStatus presentation only field.
	 * @see #setValidationStatus
	 */
	public String getValidationStatus()
	{
		return validationStatus;
	}
		
	/**
	 * Sets the ValidationStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ValidationStatus presentation only field.
	 * @see #getValidationStatus
	 */
	public void setValidationStatus(String value) {
		validationStatus = value;
	}

	/**
	 * Returns the TableId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TableId presentation only field.
	 * @see #setTableId
	 */
	public String getTableId()
	{
		return tableId;
	}
		
	/**
	 * Sets the TableId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TableId presentation only field.
	 * @see #getTableId
	 */
	public void setTableId(String value) {
		tableId = value;
	}

	/**
	 * Returns the TableIdName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TableIdName presentation only field.
	 * @see #setTableIdName
	 */
	public String getTableIdName()
	{
		return tableIdName;
	}
		
	/**
	 * Sets the TableIdName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TableIdName presentation only field.
	 * @see #getTableIdName
	 */
	public void setTableIdName(String value) {
		tableIdName = value;
	}

	/**
	 * Returns the CreationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CreationDate presentation only field.
	 * @see #setCreationDate
	 */
	public Date getCreationDate()
	{
		return creationDate;
	}
		
	/**
	 * Sets the CreationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CreationDate presentation only field.
	 * @see #getCreationDate
	 */
	public void setCreationDate(Date value) {
		creationDate = value;
	}

	/**
	 * Returns the EndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EndDate presentation only field.
	 * @see #setEndDate
	 */
	public Date getEndDate()
	{
		return endDate;
	}
		
	/**
	 * Sets the EndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EndDate presentation only field.
	 * @see #getEndDate
	 */
	public void setEndDate(Date value) {
		endDate = value;
	}

	/**
	 * Returns the Ratchet presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Ratchet presentation only field.
	 * @see #setRatchet
	 */
	public String getRatchet()
	{
		return ratchet;
	}
		
	/**
	 * Sets the Ratchet presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Ratchet presentation only field.
	 * @see #getRatchet
	 */
	public void setRatchet(String value) {
		ratchet = value;
	}

	/**
	 * Returns the AccessCriteriaType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccessCriteriaType presentation only field.
	 * @see #setAccessCriteriaType
	 */
	public String getAccessCriteriaType()
	{
		return accessCriteriaType;
	}
		
	/**
	 * Sets the AccessCriteriaType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccessCriteriaType presentation only field.
	 * @see #getAccessCriteriaType
	 */
	public void setAccessCriteriaType(String value) {
		accessCriteriaType = value;
	}

	/**
	 * Returns the AccessCriteriaIntegerPart presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccessCriteriaIntegerPart presentation only field.
	 * @see #setAccessCriteriaIntegerPart
	 */
	public Long getAccessCriteriaIntegerPart()
	{
		return accessCriteriaIntegerPart;
	}
		
	/**
	 * Sets the AccessCriteriaIntegerPart presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccessCriteriaIntegerPart presentation only field.
	 * @see #getAccessCriteriaIntegerPart
	 */
	public void setAccessCriteriaIntegerPart(Long value) {
		accessCriteriaIntegerPart = value;
	}

	/**
	 * Returns the AccessCriteriaUnit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccessCriteriaUnit presentation only field.
	 * @see #setAccessCriteriaUnit
	 */
	public String getAccessCriteriaUnit()
	{
		return accessCriteriaUnit;
	}
		
	/**
	 * Sets the AccessCriteriaUnit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccessCriteriaUnit presentation only field.
	 * @see #getAccessCriteriaUnit
	 */
	public void setAccessCriteriaUnit(String value) {
		accessCriteriaUnit = value;
	}

	/**
	 * Returns the AccessCriteriaLength presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccessCriteriaLength presentation only field.
	 * @see #setAccessCriteriaLength
	 */
	public Long getAccessCriteriaLength()
	{
		return accessCriteriaLength;
	}
		
	/**
	 * Sets the AccessCriteriaLength presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccessCriteriaLength presentation only field.
	 * @see #getAccessCriteriaLength
	 */
	public void setAccessCriteriaLength(Long value) {
		accessCriteriaLength = value;
	}

	/**
	 * Returns the AccessCriteriaLabel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccessCriteriaLabel presentation only field.
	 * @see #setAccessCriteriaLabel
	 */
	public String getAccessCriteriaLabel()
	{
		return accessCriteriaLabel;
	}
		
	/**
	 * Sets the AccessCriteriaLabel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccessCriteriaLabel presentation only field.
	 * @see #getAccessCriteriaLabel
	 */
	public void setAccessCriteriaLabel(String value) {
		accessCriteriaLabel = value;
	}

	/**
	 * Returns the AccessCriteriaDecimalPart presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccessCriteriaDecimalPart presentation only field.
	 * @see #setAccessCriteriaDecimalPart
	 */
	public Long getAccessCriteriaDecimalPart()
	{
		return accessCriteriaDecimalPart;
	}
		
	/**
	 * Sets the AccessCriteriaDecimalPart presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccessCriteriaDecimalPart presentation only field.
	 * @see #getAccessCriteriaDecimalPart
	 */
	public void setAccessCriteriaDecimalPart(Long value) {
		accessCriteriaDecimalPart = value;
	}

	/**
	 * Returns the AccessCriteriaRatio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccessCriteriaRatio presentation only field.
	 * @see #setAccessCriteriaRatio
	 */
	public Double getAccessCriteriaRatio()
	{
		return accessCriteriaRatio;
	}
		
	/**
	 * Sets the AccessCriteriaRatio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccessCriteriaRatio presentation only field.
	 * @see #getAccessCriteriaRatio
	 */
	public void setAccessCriteriaRatio(Double value) {
		accessCriteriaRatio = value;
	}

	/**
	 * Returns the Sampling presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Sampling presentation only field.
	 * @see #setSampling
	 */
	public String getSampling()
	{
		return sampling;
	}
		
	/**
	 * Sets the Sampling presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Sampling presentation only field.
	 * @see #getSampling
	 */
	public void setSampling(String value) {
		sampling = value;
	}

	/**
	 * Returns the From presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the From presentation only field.
	 * @see #setFrom
	 */
	public String getFrom()
	{
		return from;
	}
		
	/**
	 * Sets the From presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the From presentation only field.
	 * @see #getFrom
	 */
	public void setFrom(String value) {
		from = value;
	}

	/**
	 * Returns the To presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the To presentation only field.
	 * @see #setTo
	 */
	public String getTo()
	{
		return to;
	}
		
	/**
	 * Sets the To presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the To presentation only field.
	 * @see #getTo
	 */
	public void setTo(String value) {
		to = value;
	}

	/**
	 * Returns the FromDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FromDate presentation only field.
	 * @see #setFromDate
	 */
	public Date getFromDate()
	{
		return fromDate;
	}
		
	/**
	 * Sets the FromDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FromDate presentation only field.
	 * @see #getFromDate
	 */
	public void setFromDate(Date value) {
		fromDate = value;
	}

	/**
	 * Returns the ToDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ToDate presentation only field.
	 * @see #setToDate
	 */
	public Date getToDate()
	{
		return toDate;
	}
		
	/**
	 * Sets the ToDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ToDate presentation only field.
	 * @see #getToDate
	 */
	public void setToDate(Date value) {
		toDate = value;
	}

	/**
	 * Returns the ReturnedValueType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReturnedValueType presentation only field.
	 * @see #setReturnedValueType
	 */
	public String getReturnedValueType()
	{
		return returnedValueType;
	}
		
	/**
	 * Sets the ReturnedValueType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReturnedValueType presentation only field.
	 * @see #getReturnedValueType
	 */
	public void setReturnedValueType(String value) {
		returnedValueType = value;
	}

	/**
	 * Returns the ReturnedValueIntegerPart presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReturnedValueIntegerPart presentation only field.
	 * @see #setReturnedValueIntegerPart
	 */
	public Long getReturnedValueIntegerPart()
	{
		return returnedValueIntegerPart;
	}
		
	/**
	 * Sets the ReturnedValueIntegerPart presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReturnedValueIntegerPart presentation only field.
	 * @see #getReturnedValueIntegerPart
	 */
	public void setReturnedValueIntegerPart(Long value) {
		returnedValueIntegerPart = value;
	}

	/**
	 * Returns the ReturnedValueUnit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReturnedValueUnit presentation only field.
	 * @see #setReturnedValueUnit
	 */
	public String getReturnedValueUnit()
	{
		return returnedValueUnit;
	}
		
	/**
	 * Sets the ReturnedValueUnit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReturnedValueUnit presentation only field.
	 * @see #getReturnedValueUnit
	 */
	public void setReturnedValueUnit(String value) {
		returnedValueUnit = value;
	}

	/**
	 * Returns the ReturnedValueLength presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReturnedValueLength presentation only field.
	 * @see #setReturnedValueLength
	 */
	public Long getReturnedValueLength()
	{
		return returnedValueLength;
	}
		
	/**
	 * Sets the ReturnedValueLength presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReturnedValueLength presentation only field.
	 * @see #getReturnedValueLength
	 */
	public void setReturnedValueLength(Long value) {
		returnedValueLength = value;
	}

	/**
	 * Returns the ReturnedValueLabel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReturnedValueLabel presentation only field.
	 * @see #setReturnedValueLabel
	 */
	public String getReturnedValueLabel()
	{
		return returnedValueLabel;
	}
		
	/**
	 * Sets the ReturnedValueLabel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReturnedValueLabel presentation only field.
	 * @see #getReturnedValueLabel
	 */
	public void setReturnedValueLabel(String value) {
		returnedValueLabel = value;
	}

	/**
	 * Returns the ReturnedValueDecimalPart presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReturnedValueDecimalPart presentation only field.
	 * @see #setReturnedValueDecimalPart
	 */
	public Long getReturnedValueDecimalPart()
	{
		return returnedValueDecimalPart;
	}
		
	/**
	 * Sets the ReturnedValueDecimalPart presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReturnedValueDecimalPart presentation only field.
	 * @see #getReturnedValueDecimalPart
	 */
	public void setReturnedValueDecimalPart(Long value) {
		returnedValueDecimalPart = value;
	}

	/**
	 * Returns the ReturnedValueRatio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReturnedValueRatio presentation only field.
	 * @see #setReturnedValueRatio
	 */
	public Double getReturnedValueRatio()
	{
		return returnedValueRatio;
	}
		
	/**
	 * Sets the ReturnedValueRatio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReturnedValueRatio presentation only field.
	 * @see #getReturnedValueRatio
	 */
	public void setReturnedValueRatio(Double value) {
		returnedValueRatio = value;
	}



    /**
	 * Returns the JSF UI component for the TableAccessCriteria table.
	 * @return the JSF UI component for the TableAccessCriteria table.
	 */
	public CustomHtmlDataTable getTableAccessCriteriaTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:TableAccessCriteria"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTableAccessCriteriaColumnClasses()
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
	 * Selected rows for tableAccessCriteria table.
	 */
	private String tableAccessCriteriaSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the TableAccessCriteria table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setTableAccessCriteriaSelectedRows
	 */
		public String getTableAccessCriteriaSelectedRows() {
		return tableAccessCriteriaSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void tableAccessCriteriaClearSelectedRows(ActionEvent e) {
		//tableAccessCriteriaSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the TableAccessCriteria table. 
	 * @param value the new selected rows.
	 * @see #getTableAccessCriteriaSelectedRows
	 */
	public void setTableAccessCriteriaSelectedRows(String value) {
		tableAccessCriteriaSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table tableAccessCriteria.
	 * @return the selected object from table tableAccessCriteria.
	 */
	protected TableAccessCriteria getTableAccessCriteriaSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getTableAccessCriteriaSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (TableAccessCriteria) tableAccessCriteriaTableModel.get(Integer.parseInt(rowIndex));
	}

	private int tableAccessCriteriaDataScrollerPage = 1;
    
    public int getTableAccessCriteriaDataScrollerPage() {
    	return tableAccessCriteriaDataScrollerPage;
    }
    
    public void setTableAccessCriteriaDataScrollerPage(int page) {
    	this.tableAccessCriteriaDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void tableAccessCriteriaDataClearSelectedPage() {
    	tableAccessCriteriaDataScrollerPage = 1;
    }
    
    /**
     *	Set the TableAccessCriteriaDataScroller to the last page.
     */
    public void setTableAccessCriteriaDataScrollerToLastPage()
    {
    	getTableAccessCriteriaTableComponent().gotoLastPage();
    }
    



	public String tableAccessCriteriaGenerateCSVFile()
	{
		return "";
	}


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each row.<br>
	 *         For tables featuring conditionally styled rows, this list 
	 *         has to be dynamically adjusted .
	 */
	
	public String getTableAccessCriteriaRowClasses()
	{
		return "rowOdd,rowEven";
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
	 * Returns the data model for the tableAccessCriteria table.
	 * @return the data model for the tableAccessCriteria table.
	 */
	public List getTableAccessCriteriaTableModel()
	{	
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
	 * Returns the JSF UI component for the TableReturnValue table.
	 * @return the JSF UI component for the TableReturnValue table.
	 */
	public CustomHtmlDataTable getTableReturnValueTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:TableReturnValue"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTableReturnValueColumnClasses()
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
	 * Selected rows for tableReturnValue table.
	 */
	private String tableReturnValueSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the TableReturnValue table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setTableReturnValueSelectedRows
	 */
		public String getTableReturnValueSelectedRows() {
		return tableReturnValueSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void tableReturnValueClearSelectedRows(ActionEvent e) {
		//tableReturnValueSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the TableReturnValue table. 
	 * @param value the new selected rows.
	 * @see #getTableReturnValueSelectedRows
	 */
	public void setTableReturnValueSelectedRows(String value) {
		tableReturnValueSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table tableReturnValue.
	 * @return the selected object from table tableReturnValue.
	 */
	protected TableReturnValue getTableReturnValueSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getTableReturnValueSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (TableReturnValue) tableReturnValueTableModel.get(Integer.parseInt(rowIndex));
	}

	private int tableReturnValueDataScrollerPage = 1;
    
    public int getTableReturnValueDataScrollerPage() {
    	return tableReturnValueDataScrollerPage;
    }
    
    public void setTableReturnValueDataScrollerPage(int page) {
    	this.tableReturnValueDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void tableReturnValueDataClearSelectedPage() {
    	tableReturnValueDataScrollerPage = 1;
    }
    
    /**
     *	Set the TableReturnValueDataScroller to the last page.
     */
    public void setTableReturnValueDataScrollerToLastPage()
    {
    	getTableReturnValueTableComponent().gotoLastPage();
    }
    



	public String tableReturnValueGenerateCSVFile()
	{
		return "";
	}


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each row.<br>
	 *         For tables featuring conditionally styled rows, this list 
	 *         has to be dynamically adjusted .
	 */
	
	public String getTableReturnValueRowClasses()
	{
		return "rowOdd,rowEven";
	}


	
	/**
	 * Sorter for tableReturnValue table.
	 */
	protected SortHelper tableReturnValueSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TableReturnValue table.
	 * @return the SortHelper object for the TableReturnValue table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTableReturnValueSorter() {
		return tableReturnValueSorter;
	}
	
    /**
	 * Data model for tableReturnValue table.
	 */
	protected List tableReturnValueTableModel = null;

    /**
	 * Returns the data model for the tableReturnValue table.
	 * @return the data model for the tableReturnValue table.
	 */
	public List getTableReturnValueTableModel()
	{	
		List valuesBO = getTableReturnValue();

		// Build a new list so sorting doesn't affect business object.
		tableReturnValueTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tableReturnValueTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tableReturnValueSorter.sort(tableReturnValueTableModel);

		return tableReturnValueTableModel;
	}
	

	/**
	 * Build list of choices for accessCriteriaType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAccessCriteriaTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for sampling.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSamplingOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for returnedValueType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getReturnedValueTypeOptions()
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