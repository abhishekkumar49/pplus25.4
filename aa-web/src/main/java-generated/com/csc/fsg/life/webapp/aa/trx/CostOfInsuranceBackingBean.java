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
import com.csc.fsg.life.aa.arch.bo.XatrxModel;




/**
 * Basic backing bean for the CostOfInsurance event.
 */
@SuppressWarnings("unused")
public class CostOfInsuranceBackingBean 
    extends AaBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "CostOfInsurance";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "";
	
	/** List supporting table for object XatrxModel. */
	protected List xatrxModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property selectRow. */
	protected String selectRow;

	
	/** Presentation only field for property cyclNo. */
	protected String cyclNo;

	
	/** Presentation only field for property companyCode. */
	protected String companyCode;

	
	/** Presentation only field for property policyNumber. */
	protected String policyNumber;

	
	/** Presentation only field for property reversalCode. */
	protected boolean reversalCode;

	
	/** Presentation only field for property effectiveDate. */
	protected Date effectiveDate;

	
	/** Presentation only field for property processDate. */
	protected Date processDate;

	
	/** Presentation only field for property trxAmount. */
	protected Double trxAmount;

	
	/** Presentation only field for property coverageQualifier. */
	protected String coverageQualifier;

	
	/** Presentation only field for property productCode1. */
	protected String productCode1;

	
	/** Presentation only field for property insuredLastName. */
	protected String insuredLastName;

	
	/** Presentation only field for property commRteVarCodeA. */
	protected String commRteVarCodeA;

	
	/** Presentation only field for property commRteVarCodeB. */
	protected String commRteVarCodeB;

	
	/** Presentation only field for property commRteVarCodeC. */
	protected String commRteVarCodeC;

	
	/** Presentation only field for property specialClassCode. */
	protected String specialClassCode;

	
	/** Presentation only field for property premiumClassCode. */
	protected String premiumClassCode;

	
	/** Presentation only field for property systemSorceCode. */
	protected String systemSorceCode;

	
	/** Presentation only field for property policyStatus. */
	protected String policyStatus;

	
	/** Presentation only field for property originatorCode. */
	protected String originatorCode;

	
	/** Presentation only field for property confirmationIdind. */
	protected boolean confirmationIdind;

	
	/** Presentation only field for property confirmationIdName. */
	protected String confirmationIdName;

	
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
		productCode1 = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		specialClassCode = SelectHelper.getDefaultValue(getUserContext(), "SPECIAL_CLASS_CODE");
		premiumClassCode = SelectHelper.getDefaultValue(getUserContext(), "PREMIUM_CLASS_CODE");
		systemSorceCode = SelectHelper.getDefaultValue(getUserContext(), "SystemSourceCode");
		policyStatus = SelectHelper.getDefaultValue(getUserContext(), "PolicyStatus");
		groupProcessInd = SelectHelper.getDefaultValue(getUserContext(), "GroupProcessIndicator");
		setInitialized(true);	
	}


	/**
	 * Returns the list of XatrxModel objects. 
	 * @return the list of XatrxModel objects. 
	 */
	public List getXatrxModel() {
		return xatrxModel;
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
	 * Returns the CommRteVarCodeA presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommRteVarCodeA presentation only field.
	 * @see #setCommRteVarCodeA
	 */
	public String getCommRteVarCodeA()
	{
		return commRteVarCodeA;
	}
		
	/**
	 * Sets the CommRteVarCodeA presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommRteVarCodeA presentation only field.
	 * @see #getCommRteVarCodeA
	 */
	public void setCommRteVarCodeA(String value) {
		commRteVarCodeA = value;
	}

	/**
	 * Returns the CommRteVarCodeB presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommRteVarCodeB presentation only field.
	 * @see #setCommRteVarCodeB
	 */
	public String getCommRteVarCodeB()
	{
		return commRteVarCodeB;
	}
		
	/**
	 * Sets the CommRteVarCodeB presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommRteVarCodeB presentation only field.
	 * @see #getCommRteVarCodeB
	 */
	public void setCommRteVarCodeB(String value) {
		commRteVarCodeB = value;
	}

	/**
	 * Returns the CommRteVarCodeC presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommRteVarCodeC presentation only field.
	 * @see #setCommRteVarCodeC
	 */
	public String getCommRteVarCodeC()
	{
		return commRteVarCodeC;
	}
		
	/**
	 * Sets the CommRteVarCodeC presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommRteVarCodeC presentation only field.
	 * @see #getCommRteVarCodeC
	 */
	public void setCommRteVarCodeC(String value) {
		commRteVarCodeC = value;
	}

	/**
	 * Returns the SpecialClassCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SpecialClassCode presentation only field.
	 * @see #setSpecialClassCode
	 */
	public String getSpecialClassCode()
	{
		return specialClassCode;
	}
		
	/**
	 * Sets the SpecialClassCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SpecialClassCode presentation only field.
	 * @see #getSpecialClassCode
	 */
	public void setSpecialClassCode(String value) {
		specialClassCode = value;
	}

	/**
	 * Returns the PremiumClassCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PremiumClassCode presentation only field.
	 * @see #setPremiumClassCode
	 */
	public String getPremiumClassCode()
	{
		return premiumClassCode;
	}
		
	/**
	 * Sets the PremiumClassCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PremiumClassCode presentation only field.
	 * @see #getPremiumClassCode
	 */
	public void setPremiumClassCode(String value) {
		premiumClassCode = value;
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
	 * Returns the JSF UI component for the XatrxModel table.
	 * @return the JSF UI component for the XatrxModel table.
	 */
	public CustomHtmlDataTable getXatrxModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:XatrxModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getXatrxModelColumnClasses()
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
	 * Selected rows for xatrxModel table.
	 */
	private String xatrxModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the XatrxModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setXatrxModelSelectedRows
	 */
		public String getXatrxModelSelectedRows() {
		return xatrxModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void xatrxModelClearSelectedRows(ActionEvent e) {
		//xatrxModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the XatrxModel table. 
	 * @param value the new selected rows.
	 * @see #getXatrxModelSelectedRows
	 */
	public void setXatrxModelSelectedRows(String value) {
		xatrxModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table xatrxModel.
	 * @return the selected object from table xatrxModel.
	 */
	protected XatrxModel getXatrxModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getXatrxModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (XatrxModel) xatrxModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int xatrxModelDataScrollerPage = 1;
    
    public int getXatrxModelDataScrollerPage() {
    	return xatrxModelDataScrollerPage;
    }
    
    public void setXatrxModelDataScrollerPage(int page) {
    	this.xatrxModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void xatrxModelDataClearSelectedPage() {
    	xatrxModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the XatrxModelDataScroller to the last page.
     */
    public void setXatrxModelDataScrollerToLastPage()
    {
    	getXatrxModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportXatrxModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for xatrxModel table.
	 */
	protected SortHelper xatrxModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the XatrxModel table.
	 * @return the SortHelper object for the XatrxModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getXatrxModelSorter() {
		return xatrxModelSorter;
	}
	
    /**
	 * Data model for xatrxModel table.
	 */
	protected List xatrxModelTableModel = null;

    /**
	 * Returns the data model for the xatrxModel table.
	 * @return the data model for the xatrxModel table.
	 */
	public List getXatrxModelTableModel()
	{	
		List valuesBO = getXatrxModel();

		// Build a new list so sorting doesn't affect business object.
		xatrxModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			xatrxModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		xatrxModelSorter.sort(xatrxModelTableModel);

		return xatrxModelTableModel;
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
	 * Build list of choices for specialClassCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSpecialClassCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "SPECIAL_CLASS_CODE");
	}
	/**
	 * Build list of choices for premiumClassCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPremiumClassCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PREMIUM_CLASS_CODE");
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
	 * Build list of choices for policyStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPolicyStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PolicyStatus");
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