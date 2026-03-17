package com.csc.fsg.life.webapp.aa.trx;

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
import com.csc.fsg.life.webapp.aa.common.*;

// business objects
import com.csc.fsg.life.aa.arch.bo.AbcTrxModel;




/**
 * Basic backing bean for the AssetBasedCommission event.
 */
@SuppressWarnings("unused")
public class AssetBasedCommissionBackingBean 
    extends AaBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "AssetBasedCommission";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "";
	
	/** List supporting table for object AbcTrxModel. */
	protected List abcTrxModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property selectRow. */
	protected String selectRow;

	
	/** Presentation only field for property cyclNo. */
	protected String cyclNo;

	
	/** Presentation only field for property companyCode. */
	protected String companyCode;

	
	/** Presentation only field for property statutoryCompanyCode. */
	protected String statutoryCompanyCode;

	
	/** Presentation only field for property policyNumber. */
	protected String policyNumber;

	
	/** Presentation only field for property planCode. */
	protected String planCode;

	
	/** Presentation only field for property lineOfBusiness. */
	protected String lineOfBusiness;

	
	/** Presentation only field for property reversalCode. */
	protected boolean reversalCode;

	
	/** Presentation only field for property trxAmount. */
	protected Double trxAmount;

	
	/** Presentation only field for property priorAccountValue. */
	protected Double priorAccountValue;

	
	/** Presentation only field for property currentAccountValue. */
	protected Double currentAccountValue;

	
	/** Presentation only field for property minimumAssetValue. */
	protected Double minimumAssetValue;

	
	/** Presentation only field for property productCode1. */
	protected String productCode1;

	
	/** Presentation only field for property effectiveDate. */
	protected Date effectiveDate;

	
	/** Presentation only field for property processDate. */
	protected Date processDate;

	
	/** Presentation only field for property lastValuationDate. */
	protected Date lastValuationDate;

	
	/** Presentation only field for property nextValuationDate. */
	protected Date nextValuationDate;

	
	/** Presentation only field for property abcValuationFrequency. */
	protected String abcValuationFrequency;

	
	/** Presentation only field for property abcValuationMethod. */
	protected String abcValuationMethod;

	
	/** Presentation only field for property waitingPeriod. */
	protected Long waitingPeriod;

	
	/** Presentation only field for property systemSorceCode. */
	protected String systemSorceCode;

	
	/** Presentation only field for property groupProcessInd. */
	protected String groupProcessInd;

	
	/** Presentation only field for property confirmationIdind. */
	protected boolean confirmationIdind;

	
	/** Presentation only field for property confirmationIdName. */
	protected String confirmationIdName;

	
	/** Presentation only field for property originatorCode. */
	protected String originatorCode;

	
	/** Presentation only field for property origProcessDate. */
	protected Date origProcessDate;

	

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
		productCode1 = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		abcValuationFrequency = SelectHelper.getDefaultValue(getUserContext(), "ABC_VAL_FREQ");
		abcValuationMethod = SelectHelper.getDefaultValue(getUserContext(), "ABC_VAL_METHOD");
		systemSorceCode = SelectHelper.getDefaultValue(getUserContext(), "SystemSourceCode");
		groupProcessInd = SelectHelper.getDefaultValue(getUserContext(), "GroupProcessIndicator");
		setInitialized(true);	
	}


	/**
	 * Returns the list of AbcTrxModel objects. 
	 * @return the list of AbcTrxModel objects. 
	 */
	public List getAbcTrxModel() {
		return abcTrxModel;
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
	 * Returns the SelectRow presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectRow presentation only field.
	 * @see #setSelectRow
	 */
	public String getSelectRow()
	{
		return selectRow;
	}
		
	/**
	 * Sets the SelectRow presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectRow presentation only field.
	 * @see #getSelectRow
	 */
	public void setSelectRow(String value) {
		selectRow = value;
	}

	/**
	 * Returns the CyclNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CyclNo presentation only field.
	 * @see #setCyclNo
	 */
	public String getCyclNo()
	{
		return cyclNo;
	}
		
	/**
	 * Sets the CyclNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CyclNo presentation only field.
	 * @see #getCyclNo
	 */
	public void setCyclNo(String value) {
		cyclNo = value;
	}

	/**
	 * Returns the CompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompanyCode presentation only field.
	 * @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return companyCode;
	}
		
	/**
	 * Sets the CompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompanyCode presentation only field.
	 * @see #getCompanyCode
	 */
	public void setCompanyCode(String value) {
		companyCode = value;
	}

	/**
	 * Returns the StatutoryCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatutoryCompanyCode presentation only field.
	 * @see #setStatutoryCompanyCode
	 */
	public String getStatutoryCompanyCode()
	{
		return statutoryCompanyCode;
	}
		
	/**
	 * Sets the StatutoryCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatutoryCompanyCode presentation only field.
	 * @see #getStatutoryCompanyCode
	 */
	public void setStatutoryCompanyCode(String value) {
		statutoryCompanyCode = value;
	}

	/**
	 * Returns the PolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyNumber presentation only field.
	 * @see #setPolicyNumber
	 */
	public String getPolicyNumber()
	{
		return policyNumber;
	}
		
	/**
	 * Sets the PolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyNumber presentation only field.
	 * @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value) {
		policyNumber = value;
	}

	/**
	 * Returns the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanCode presentation only field.
	 * @see #setPlanCode
	 */
	public String getPlanCode()
	{
		return planCode;
	}
		
	/**
	 * Sets the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanCode presentation only field.
	 * @see #getPlanCode
	 */
	public void setPlanCode(String value) {
		planCode = value;
	}

	/**
	 * Returns the LineOfBusiness presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LineOfBusiness presentation only field.
	 * @see #setLineOfBusiness
	 */
	public String getLineOfBusiness()
	{
		return lineOfBusiness;
	}
		
	/**
	 * Sets the LineOfBusiness presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LineOfBusiness presentation only field.
	 * @see #getLineOfBusiness
	 */
	public void setLineOfBusiness(String value) {
		lineOfBusiness = value;
	}

	/**
	 * Returns the ReversalCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReversalCode presentation only field.
	 * @see #setReversalCode
	 */
	public boolean getReversalCode()
	{
		return reversalCode;
	}
		
	/**
	 * Sets the ReversalCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReversalCode presentation only field.
	 * @see #getReversalCode
	 */
	public void setReversalCode(boolean value) {
		reversalCode = value;
	}

	/**
	 * Returns the TrxAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TrxAmount presentation only field.
	 * @see #setTrxAmount
	 */
	public Double getTrxAmount()
	{
		return trxAmount;
	}
		
	/**
	 * Sets the TrxAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TrxAmount presentation only field.
	 * @see #getTrxAmount
	 */
	public void setTrxAmount(Double value) {
		trxAmount = value;
	}

	/**
	 * Returns the PriorAccountValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PriorAccountValue presentation only field.
	 * @see #setPriorAccountValue
	 */
	public Double getPriorAccountValue()
	{
		return priorAccountValue;
	}
		
	/**
	 * Sets the PriorAccountValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PriorAccountValue presentation only field.
	 * @see #getPriorAccountValue
	 */
	public void setPriorAccountValue(Double value) {
		priorAccountValue = value;
	}

	/**
	 * Returns the CurrentAccountValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CurrentAccountValue presentation only field.
	 * @see #setCurrentAccountValue
	 */
	public Double getCurrentAccountValue()
	{
		return currentAccountValue;
	}
		
	/**
	 * Sets the CurrentAccountValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CurrentAccountValue presentation only field.
	 * @see #getCurrentAccountValue
	 */
	public void setCurrentAccountValue(Double value) {
		currentAccountValue = value;
	}

	/**
	 * Returns the MinimumAssetValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MinimumAssetValue presentation only field.
	 * @see #setMinimumAssetValue
	 */
	public Double getMinimumAssetValue()
	{
		return minimumAssetValue;
	}
		
	/**
	 * Sets the MinimumAssetValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MinimumAssetValue presentation only field.
	 * @see #getMinimumAssetValue
	 */
	public void setMinimumAssetValue(Double value) {
		minimumAssetValue = value;
	}

	/**
	 * Returns the ProductCode1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProductCode1 presentation only field.
	 * @see #setProductCode1
	 */
	public String getProductCode1()
	{
		return productCode1;
	}
		
	/**
	 * Sets the ProductCode1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProductCode1 presentation only field.
	 * @see #getProductCode1
	 */
	public void setProductCode1(String value) {
		productCode1 = value;
	}

	/**
	 * Returns the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffectiveDate presentation only field.
	 * @see #setEffectiveDate
	 */
	public Date getEffectiveDate()
	{
		return effectiveDate;
	}
		
	/**
	 * Sets the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffectiveDate presentation only field.
	 * @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value) {
		effectiveDate = value;
	}

	/**
	 * Returns the ProcessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessDate presentation only field.
	 * @see #setProcessDate
	 */
	public Date getProcessDate()
	{
		return processDate;
	}
		
	/**
	 * Sets the ProcessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessDate presentation only field.
	 * @see #getProcessDate
	 */
	public void setProcessDate(Date value) {
		processDate = value;
	}

	/**
	 * Returns the LastValuationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastValuationDate presentation only field.
	 * @see #setLastValuationDate
	 */
	public Date getLastValuationDate()
	{
		return lastValuationDate;
	}
		
	/**
	 * Sets the LastValuationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastValuationDate presentation only field.
	 * @see #getLastValuationDate
	 */
	public void setLastValuationDate(Date value) {
		lastValuationDate = value;
	}

	/**
	 * Returns the NextValuationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NextValuationDate presentation only field.
	 * @see #setNextValuationDate
	 */
	public Date getNextValuationDate()
	{
		return nextValuationDate;
	}
		
	/**
	 * Sets the NextValuationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NextValuationDate presentation only field.
	 * @see #getNextValuationDate
	 */
	public void setNextValuationDate(Date value) {
		nextValuationDate = value;
	}

	/**
	 * Returns the AbcValuationFrequency presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AbcValuationFrequency presentation only field.
	 * @see #setAbcValuationFrequency
	 */
	public String getAbcValuationFrequency()
	{
		return abcValuationFrequency;
	}
		
	/**
	 * Sets the AbcValuationFrequency presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AbcValuationFrequency presentation only field.
	 * @see #getAbcValuationFrequency
	 */
	public void setAbcValuationFrequency(String value) {
		abcValuationFrequency = value;
	}

	/**
	 * Returns the AbcValuationMethod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AbcValuationMethod presentation only field.
	 * @see #setAbcValuationMethod
	 */
	public String getAbcValuationMethod()
	{
		return abcValuationMethod;
	}
		
	/**
	 * Sets the AbcValuationMethod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AbcValuationMethod presentation only field.
	 * @see #getAbcValuationMethod
	 */
	public void setAbcValuationMethod(String value) {
		abcValuationMethod = value;
	}

	/**
	 * Returns the WaitingPeriod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the WaitingPeriod presentation only field.
	 * @see #setWaitingPeriod
	 */
	public Long getWaitingPeriod()
	{
		return waitingPeriod;
	}
		
	/**
	 * Sets the WaitingPeriod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the WaitingPeriod presentation only field.
	 * @see #getWaitingPeriod
	 */
	public void setWaitingPeriod(Long value) {
		waitingPeriod = value;
	}

	/**
	 * Returns the SystemSorceCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SystemSorceCode presentation only field.
	 * @see #setSystemSorceCode
	 */
	public String getSystemSorceCode()
	{
		return systemSorceCode;
	}
		
	/**
	 * Sets the SystemSorceCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SystemSorceCode presentation only field.
	 * @see #getSystemSorceCode
	 */
	public void setSystemSorceCode(String value) {
		systemSorceCode = value;
	}

	/**
	 * Returns the GroupProcessInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GroupProcessInd presentation only field.
	 * @see #setGroupProcessInd
	 */
	public String getGroupProcessInd()
	{
		return groupProcessInd;
	}
		
	/**
	 * Sets the GroupProcessInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GroupProcessInd presentation only field.
	 * @see #getGroupProcessInd
	 */
	public void setGroupProcessInd(String value) {
		groupProcessInd = value;
	}

	/**
	 * Returns the ConfirmationIdind presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ConfirmationIdind presentation only field.
	 * @see #setConfirmationIdind
	 */
	public boolean getConfirmationIdind()
	{
		return confirmationIdind;
	}
		
	/**
	 * Sets the ConfirmationIdind presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ConfirmationIdind presentation only field.
	 * @see #getConfirmationIdind
	 */
	public void setConfirmationIdind(boolean value) {
		confirmationIdind = value;
	}

	/**
	 * Returns the ConfirmationIdName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ConfirmationIdName presentation only field.
	 * @see #setConfirmationIdName
	 */
	public String getConfirmationIdName()
	{
		return confirmationIdName;
	}
		
	/**
	 * Sets the ConfirmationIdName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ConfirmationIdName presentation only field.
	 * @see #getConfirmationIdName
	 */
	public void setConfirmationIdName(String value) {
		confirmationIdName = value;
	}

	/**
	 * Returns the OriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OriginatorCode presentation only field.
	 * @see #setOriginatorCode
	 */
	public String getOriginatorCode()
	{
		return originatorCode;
	}
		
	/**
	 * Sets the OriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OriginatorCode presentation only field.
	 * @see #getOriginatorCode
	 */
	public void setOriginatorCode(String value) {
		originatorCode = value;
	}

	/**
	 * Returns the OrigProcessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OrigProcessDate presentation only field.
	 * @see #setOrigProcessDate
	 */
	public Date getOrigProcessDate()
	{
		return origProcessDate;
	}
		
	/**
	 * Sets the OrigProcessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OrigProcessDate presentation only field.
	 * @see #getOrigProcessDate
	 */
	public void setOrigProcessDate(Date value) {
		origProcessDate = value;
	}



    /**
	 * Returns the JSF UI component for the AbcTrxModel table.
	 * @return the JSF UI component for the AbcTrxModel table.
	 */
	public CustomHtmlDataTable getAbcTrxModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AbcTrxModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAbcTrxModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for abcTrxModel table.
	 */
	private String abcTrxModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AbcTrxModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAbcTrxModelSelectedRows
	 */
		public String getAbcTrxModelSelectedRows() {
		return abcTrxModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void abcTrxModelClearSelectedRows(ActionEvent e) {
		//abcTrxModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AbcTrxModel table. 
	 * @param value the new selected rows.
	 * @see #getAbcTrxModelSelectedRows
	 */
	public void setAbcTrxModelSelectedRows(String value) {
		abcTrxModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table abcTrxModel.
	 * @return the selected object from table abcTrxModel.
	 */
	protected AbcTrxModel getAbcTrxModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAbcTrxModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AbcTrxModel) abcTrxModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int abcTrxModelDataScrollerPage = 1;
    
    public int getAbcTrxModelDataScrollerPage() {
    	return abcTrxModelDataScrollerPage;
    }
    
    public void setAbcTrxModelDataScrollerPage(int page) {
    	this.abcTrxModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void abcTrxModelDataClearSelectedPage() {
    	abcTrxModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the AbcTrxModelDataScroller to the last page.
     */
    public void setAbcTrxModelDataScrollerToLastPage()
    {
    	getAbcTrxModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAbcTrxModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for abcTrxModel table.
	 */
	protected SortHelper abcTrxModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AbcTrxModel table.
	 * @return the SortHelper object for the AbcTrxModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAbcTrxModelSorter() {
		return abcTrxModelSorter;
	}
	
    /**
	 * Data model for abcTrxModel table.
	 */
	protected List abcTrxModelTableModel = null;

    /**
	 * Returns the data model for the abcTrxModel table.
	 * @return the data model for the abcTrxModel table.
	 */
	public List getAbcTrxModelTableModel()
	{	
		List valuesBO = getAbcTrxModel();

		// Build a new list so sorting doesn't affect business object.
		abcTrxModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			abcTrxModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		abcTrxModelSorter.sort(abcTrxModelTableModel);

		return abcTrxModelTableModel;
	}
	

	/**
	 * Build list of choices for productCode1.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductCode1Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProductCode");
	}
	/**
	 * Build list of choices for abcValuationFrequency.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAbcValuationFrequencyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ABC_VAL_FREQ");
	}
	/**
	 * Build list of choices for abcValuationMethod.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAbcValuationMethodOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ABC_VAL_METHOD");
	}
	/**
	 * Build list of choices for systemSorceCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSystemSorceCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "SystemSourceCode");
	}
	/**
	 * Build list of choices for groupProcessInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getGroupProcessIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "GroupProcessIndicator");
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