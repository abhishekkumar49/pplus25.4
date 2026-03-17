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
import com.csc.fsg.life.aa.arch.bo.AatrxModel;




/**
 * Basic backing bean for the Advance event.
 */
@SuppressWarnings("unused")
public class AdvanceBackingBean 
    extends AaBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "Advance";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "";
	
	/** List supporting table for object AatrxModel. */
	protected List aatrxModel = new ArrayList();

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

	
	/** Presentation only field for property mipBasicForAdvance. */
	protected Double mipBasicForAdvance;

	
	/** Presentation only field for property premBasicForAdvance. */
	protected Double premBasicForAdvance;

	
	/** Presentation only field for property targetBasicForAdvance. */
	protected Double targetBasicForAdvance;

	
	/** Presentation only field for property advanceBasic. */
	protected Double advanceBasic;

	
	/** Presentation only field for property effectiveDate. */
	protected Date effectiveDate;

	
	/** Presentation only field for property processDate. */
	protected Date processDate;

	
	/** Presentation only field for property productCode1. */
	protected String productCode1;

	
	/** Presentation only field for property coverageQualifier. */
	protected String coverageQualifier;

	
	/** Presentation only field for property originatorCode. */
	protected String originatorCode;

	
	/** Presentation only field for property systemSorceCode. */
	protected String systemSorceCode;

	
	/** Presentation only field for property billOptionCode. */
	protected String billOptionCode;

	
	/** Presentation only field for property groupProcessInd. */
	protected String groupProcessInd;

	
	/** Presentation only field for property confirmationIdInd. */
	protected boolean confirmationIdInd;

	
	/** Presentation only field for property confirmationId. */
	protected String confirmationId;

	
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
		trxCode = SelectHelper.getDefaultValue(getUserContext(), "AAAdvTrx");
		productCode1 = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		systemSorceCode = SelectHelper.getDefaultValue(getUserContext(), "SystemSourceCode");
		billOptionCode = SelectHelper.getDefaultValue(getUserContext(), "BillOptionCode");
		groupProcessInd = SelectHelper.getDefaultValue(getUserContext(), "GroupProcessIndicator");
		setInitialized(true);	
	}


	/**
	 * Returns the list of AatrxModel objects. 
	 * @return the list of AatrxModel objects. 
	 */
	public List getAatrxModel() {
		return aatrxModel;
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
	 * Returns the MipBasicForAdvance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MipBasicForAdvance presentation only field.
	 * @see #setMipBasicForAdvance
	 */
	public Double getMipBasicForAdvance()
	{
		return mipBasicForAdvance;
	}
		
	/**
	 * Sets the MipBasicForAdvance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MipBasicForAdvance presentation only field.
	 * @see #getMipBasicForAdvance
	 */
	public void setMipBasicForAdvance(Double value) {
		mipBasicForAdvance = value;
	}

	/**
	 * Returns the PremBasicForAdvance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PremBasicForAdvance presentation only field.
	 * @see #setPremBasicForAdvance
	 */
	public Double getPremBasicForAdvance()
	{
		return premBasicForAdvance;
	}
		
	/**
	 * Sets the PremBasicForAdvance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PremBasicForAdvance presentation only field.
	 * @see #getPremBasicForAdvance
	 */
	public void setPremBasicForAdvance(Double value) {
		premBasicForAdvance = value;
	}

	/**
	 * Returns the TargetBasicForAdvance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TargetBasicForAdvance presentation only field.
	 * @see #setTargetBasicForAdvance
	 */
	public Double getTargetBasicForAdvance()
	{
		return targetBasicForAdvance;
	}
		
	/**
	 * Sets the TargetBasicForAdvance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TargetBasicForAdvance presentation only field.
	 * @see #getTargetBasicForAdvance
	 */
	public void setTargetBasicForAdvance(Double value) {
		targetBasicForAdvance = value;
	}

	/**
	 * Returns the AdvanceBasic presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvanceBasic presentation only field.
	 * @see #setAdvanceBasic
	 */
	public Double getAdvanceBasic()
	{
		return advanceBasic;
	}
		
	/**
	 * Sets the AdvanceBasic presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvanceBasic presentation only field.
	 * @see #getAdvanceBasic
	 */
	public void setAdvanceBasic(Double value) {
		advanceBasic = value;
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
	 * Returns the CoverageQualifier presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CoverageQualifier presentation only field.
	 * @see #setCoverageQualifier
	 */
	public String getCoverageQualifier()
	{
		return coverageQualifier;
	}
		
	/**
	 * Sets the CoverageQualifier presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CoverageQualifier presentation only field.
	 * @see #getCoverageQualifier
	 */
	public void setCoverageQualifier(String value) {
		coverageQualifier = value;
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
	 * Returns the BillOptionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BillOptionCode presentation only field.
	 * @see #setBillOptionCode
	 */
	public String getBillOptionCode()
	{
		return billOptionCode;
	}
		
	/**
	 * Sets the BillOptionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BillOptionCode presentation only field.
	 * @see #getBillOptionCode
	 */
	public void setBillOptionCode(String value) {
		billOptionCode = value;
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
	 * Returns the JSF UI component for the AatrxModel table.
	 * @return the JSF UI component for the AatrxModel table.
	 */
	public CustomHtmlDataTable getAatrxModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AatrxModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAatrxModelColumnClasses()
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
	 * Selected rows for aatrxModel table.
	 */
	private String aatrxModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AatrxModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAatrxModelSelectedRows
	 */
		public String getAatrxModelSelectedRows() {
		return aatrxModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void aatrxModelClearSelectedRows(ActionEvent e) {
		//aatrxModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AatrxModel table. 
	 * @param value the new selected rows.
	 * @see #getAatrxModelSelectedRows
	 */
	public void setAatrxModelSelectedRows(String value) {
		aatrxModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table aatrxModel.
	 * @return the selected object from table aatrxModel.
	 */
	protected AatrxModel getAatrxModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAatrxModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AatrxModel) aatrxModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int aatrxModelDataScrollerPage = 1;
    
    public int getAatrxModelDataScrollerPage() {
    	return aatrxModelDataScrollerPage;
    }
    
    public void setAatrxModelDataScrollerPage(int page) {
    	this.aatrxModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void aatrxModelDataClearSelectedPage() {
    	aatrxModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the AatrxModelDataScroller to the last page.
     */
    public void setAatrxModelDataScrollerToLastPage()
    {
    	getAatrxModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAatrxModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for aatrxModel table.
	 */
	protected SortHelper aatrxModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AatrxModel table.
	 * @return the SortHelper object for the AatrxModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAatrxModelSorter() {
		return aatrxModelSorter;
	}
	
    /**
	 * Data model for aatrxModel table.
	 */
	protected List aatrxModelTableModel = null;

    /**
	 * Returns the data model for the aatrxModel table.
	 * @return the data model for the aatrxModel table.
	 */
	public List getAatrxModelTableModel()
	{	
		List valuesBO = getAatrxModel();

		// Build a new list so sorting doesn't affect business object.
		aatrxModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			aatrxModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		aatrxModelSorter.sort(aatrxModelTableModel);

		return aatrxModelTableModel;
	}
	

	/**
	 * Build list of choices for trxCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTrxCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AAAdvTrx");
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
	 * Build list of choices for systemSorceCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSystemSorceCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "SystemSourceCode");
	}
	/**
	 * Build list of choices for billOptionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBillOptionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "BillOptionCode");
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