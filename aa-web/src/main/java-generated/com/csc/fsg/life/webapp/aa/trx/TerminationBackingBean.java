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
import com.csc.fsg.life.aa.arch.bo.XttrxModel;




/**
 * Basic backing bean for the Termination event.
 */
@SuppressWarnings("unused")
public class TerminationBackingBean 
    extends AaBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "Termination";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "";
	
	/** List supporting table for object XttrxModel. */
	protected List xttrxModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property selectRow. */
	protected String selectRow;

	
	/** Presentation only field for property cycleNumber. */
	protected String cycleNumber;

	
	/** Presentation only field for property companyCode. */
	protected String companyCode;

	
	/** Presentation only field for property policyNumber. */
	protected String policyNumber;

	
	/** Presentation only field for property trxCode. */
	protected String trxCode;

	
	/** Presentation only field for property reversalCode. */
	protected boolean reversalCode;

	
	/** Presentation only field for property trxAmount. */
	protected Double trxAmount;

	
	/** Presentation only field for property processAmount. */
	protected Double processAmount;

	
	/** Presentation only field for property freeWithdrawAmt. */
	protected Double freeWithdrawAmt;

	
	/** Presentation only field for property ten35Indicator. */
	protected String ten35Indicator;

	
	/** Presentation only field for property effectiveDate. */
	protected Date effectiveDate;

	
	/** Presentation only field for property processDate. */
	protected Date processDate;

	
	/** Presentation only field for property productCode1. */
	protected String productCode1;

	
	/** Presentation only field for property insuredLastName. */
	protected String insuredLastName;

	
	/** Presentation only field for property policyStatus. */
	protected String policyStatus;

	
	/** Presentation only field for property systemSourceCode. */
	protected String systemSourceCode;

	
	/** Presentation only field for property originatorCode. */
	protected String originatorCode;

	
	/** Presentation only field for property confirmationIdInd. */
	protected boolean confirmationIdInd;

	
	/** Presentation only field for property confirmationId. */
	protected String confirmationId;

	
	/** Presentation only field for property groupProcessInd. */
	protected String groupProcessInd;

	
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
		trxCode = SelectHelper.getDefaultValue(getUserContext(), "AATermTrx");
		ten35Indicator = SelectHelper.getDefaultValue(getUserContext(), "Indicator1035");
		productCode1 = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		policyStatus = SelectHelper.getDefaultValue(getUserContext(), "PolicyStatus");
		systemSourceCode = SelectHelper.getDefaultValue(getUserContext(), "SystemSourceCode");
		groupProcessInd = SelectHelper.getDefaultValue(getUserContext(), "GroupProcessIndicator");
		setInitialized(true);	
	}


	/**
	 * Returns the list of XttrxModel objects. 
	 * @return the list of XttrxModel objects. 
	 */
	public List getXttrxModel() {
		return xttrxModel;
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
	 * Returns the CycleNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CycleNumber presentation only field.
	 * @see #setCycleNumber
	 */
	public String getCycleNumber()
	{
		return cycleNumber;
	}
		
	/**
	 * Sets the CycleNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CycleNumber presentation only field.
	 * @see #getCycleNumber
	 */
	public void setCycleNumber(String value) {
		cycleNumber = value;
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
	 * Returns the TrxCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TrxCode presentation only field.
	 * @see #setTrxCode
	 */
	public String getTrxCode()
	{
		return trxCode;
	}
		
	/**
	 * Sets the TrxCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TrxCode presentation only field.
	 * @see #getTrxCode
	 */
	public void setTrxCode(String value) {
		trxCode = value;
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
	 * Returns the ProcessAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessAmount presentation only field.
	 * @see #setProcessAmount
	 */
	public Double getProcessAmount()
	{
		return processAmount;
	}
		
	/**
	 * Sets the ProcessAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessAmount presentation only field.
	 * @see #getProcessAmount
	 */
	public void setProcessAmount(Double value) {
		processAmount = value;
	}

	/**
	 * Returns the FreeWithdrawAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FreeWithdrawAmt presentation only field.
	 * @see #setFreeWithdrawAmt
	 */
	public Double getFreeWithdrawAmt()
	{
		return freeWithdrawAmt;
	}
		
	/**
	 * Sets the FreeWithdrawAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FreeWithdrawAmt presentation only field.
	 * @see #getFreeWithdrawAmt
	 */
	public void setFreeWithdrawAmt(Double value) {
		freeWithdrawAmt = value;
	}

	/**
	 * Returns the Ten35Indicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Ten35Indicator presentation only field.
	 * @see #setTen35Indicator
	 */
	public String getTen35Indicator()
	{
		return ten35Indicator;
	}
		
	/**
	 * Sets the Ten35Indicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Ten35Indicator presentation only field.
	 * @see #getTen35Indicator
	 */
	public void setTen35Indicator(String value) {
		ten35Indicator = value;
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
	 * Returns the InsuredLastName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InsuredLastName presentation only field.
	 * @see #setInsuredLastName
	 */
	public String getInsuredLastName()
	{
		return insuredLastName;
	}
		
	/**
	 * Sets the InsuredLastName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InsuredLastName presentation only field.
	 * @see #getInsuredLastName
	 */
	public void setInsuredLastName(String value) {
		insuredLastName = value;
	}

	/**
	 * Returns the PolicyStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyStatus presentation only field.
	 * @see #setPolicyStatus
	 */
	public String getPolicyStatus()
	{
		return policyStatus;
	}
		
	/**
	 * Sets the PolicyStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyStatus presentation only field.
	 * @see #getPolicyStatus
	 */
	public void setPolicyStatus(String value) {
		policyStatus = value;
	}

	/**
	 * Returns the SystemSourceCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SystemSourceCode presentation only field.
	 * @see #setSystemSourceCode
	 */
	public String getSystemSourceCode()
	{
		return systemSourceCode;
	}
		
	/**
	 * Sets the SystemSourceCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SystemSourceCode presentation only field.
	 * @see #getSystemSourceCode
	 */
	public void setSystemSourceCode(String value) {
		systemSourceCode = value;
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
	 * Returns the ConfirmationIdInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ConfirmationIdInd presentation only field.
	 * @see #setConfirmationIdInd
	 */
	public boolean getConfirmationIdInd()
	{
		return confirmationIdInd;
	}
		
	/**
	 * Sets the ConfirmationIdInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ConfirmationIdInd presentation only field.
	 * @see #getConfirmationIdInd
	 */
	public void setConfirmationIdInd(boolean value) {
		confirmationIdInd = value;
	}

	/**
	 * Returns the ConfirmationId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ConfirmationId presentation only field.
	 * @see #setConfirmationId
	 */
	public String getConfirmationId()
	{
		return confirmationId;
	}
		
	/**
	 * Sets the ConfirmationId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ConfirmationId presentation only field.
	 * @see #getConfirmationId
	 */
	public void setConfirmationId(String value) {
		confirmationId = value;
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
	 * Returns the JSF UI component for the XttrxModel table.
	 * @return the JSF UI component for the XttrxModel table.
	 */
	public CustomHtmlDataTable getXttrxModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:XttrxModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getXttrxModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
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
	 * Selected rows for xttrxModel table.
	 */
	private String xttrxModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the XttrxModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setXttrxModelSelectedRows
	 */
		public String getXttrxModelSelectedRows() {
		return xttrxModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void xttrxModelClearSelectedRows(ActionEvent e) {
		//xttrxModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the XttrxModel table. 
	 * @param value the new selected rows.
	 * @see #getXttrxModelSelectedRows
	 */
	public void setXttrxModelSelectedRows(String value) {
		xttrxModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table xttrxModel.
	 * @return the selected object from table xttrxModel.
	 */
	protected XttrxModel getXttrxModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getXttrxModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (XttrxModel) xttrxModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int xttrxModelDataScrollerPage = 1;
    
    public int getXttrxModelDataScrollerPage() {
    	return xttrxModelDataScrollerPage;
    }
    
    public void setXttrxModelDataScrollerPage(int page) {
    	this.xttrxModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void xttrxModelDataClearSelectedPage() {
    	xttrxModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the XttrxModelDataScroller to the last page.
     */
    public void setXttrxModelDataScrollerToLastPage()
    {
    	getXttrxModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportXttrxModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for xttrxModel table.
	 */
	protected SortHelper xttrxModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the XttrxModel table.
	 * @return the SortHelper object for the XttrxModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getXttrxModelSorter() {
		return xttrxModelSorter;
	}
	
    /**
	 * Data model for xttrxModel table.
	 */
	protected List xttrxModelTableModel = null;

    /**
	 * Returns the data model for the xttrxModel table.
	 * @return the data model for the xttrxModel table.
	 */
	public List getXttrxModelTableModel()
	{	
		List valuesBO = getXttrxModel();

		// Build a new list so sorting doesn't affect business object.
		xttrxModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			xttrxModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		xttrxModelSorter.sort(xttrxModelTableModel);

		return xttrxModelTableModel;
	}
	

	/**
	 * Build list of choices for trxCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTrxCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AATermTrx");
	}
	/**
	 * Build list of choices for ten35Indicator.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTen35IndicatorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Indicator1035");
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
	 * Build list of choices for policyStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPolicyStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PolicyStatus");
	}
	/**
	 * Build list of choices for systemSourceCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSystemSourceCodeOptions()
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