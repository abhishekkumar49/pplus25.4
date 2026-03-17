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
import com.csc.fsg.life.aa.arch.bo.BetrxModel;




/**
 * Basic backing bean for the PolicyDelete event.
 */
@SuppressWarnings("unused")
public class PolicyDeleteBackingBean 
    extends AaBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PolicyDelete";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "";
	
	/** List supporting table for object BetrxModel. */
	protected List betrxModel = new ArrayList();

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

	
	/** Presentation only field for property effectiveDate. */
	protected Date effectiveDate;

	
	/** Presentation only field for property processDate. */
	protected Date processDate;

	
	/** Presentation only field for property productCode1. */
	protected String productCode1;

	
	/** Presentation only field for property originatorCode. */
	protected String originatorCode;

	
	/** Presentation only field for property groupIndCode. */
	protected String groupIndCode;

	
	/** Presentation only field for property confirmationIdInd. */
	protected boolean confirmationIdInd;

	
	/** Presentation only field for property confirmationId. */
	protected String confirmationId;

	
	/** Presentation only field for property origProcessDate. */
	protected Date origProcessDate;

	
	/** Presentation only field for property oldPolicyNumber. */
	protected String oldPolicyNumber;

	
	/** Presentation only field for property newPolicyNumber. */
	protected String newPolicyNumber;

	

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
		trxCode = SelectHelper.getDefaultValue(getUserContext(), "AAPolDelTrx");
		productCode1 = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		groupIndCode = SelectHelper.getDefaultValue(getUserContext(), "GroupProcessIndicator");
		setInitialized(true);	
	}


	/**
	 * Returns the list of BetrxModel objects. 
	 * @return the list of BetrxModel objects. 
	 */
	public List getBetrxModel() {
		return betrxModel;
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
	 * Returns the GroupIndCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GroupIndCode presentation only field.
	 * @see #setGroupIndCode
	 */
	public String getGroupIndCode()
	{
		return groupIndCode;
	}
		
	/**
	 * Sets the GroupIndCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GroupIndCode presentation only field.
	 * @see #getGroupIndCode
	 */
	public void setGroupIndCode(String value) {
		groupIndCode = value;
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
	 * Returns the OldPolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OldPolicyNumber presentation only field.
	 * @see #setOldPolicyNumber
	 */
	public String getOldPolicyNumber()
	{
		return oldPolicyNumber;
	}
		
	/**
	 * Sets the OldPolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OldPolicyNumber presentation only field.
	 * @see #getOldPolicyNumber
	 */
	public void setOldPolicyNumber(String value) {
		oldPolicyNumber = value;
	}

	/**
	 * Returns the NewPolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewPolicyNumber presentation only field.
	 * @see #setNewPolicyNumber
	 */
	public String getNewPolicyNumber()
	{
		return newPolicyNumber;
	}
		
	/**
	 * Sets the NewPolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewPolicyNumber presentation only field.
	 * @see #getNewPolicyNumber
	 */
	public void setNewPolicyNumber(String value) {
		newPolicyNumber = value;
	}



    /**
	 * Returns the JSF UI component for the BetrxModel table.
	 * @return the JSF UI component for the BetrxModel table.
	 */
	public CustomHtmlDataTable getBetrxModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:BetrxModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getBetrxModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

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

	/**
	 * Selected rows for betrxModel table.
	 */
	private String betrxModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the BetrxModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setBetrxModelSelectedRows
	 */
		public String getBetrxModelSelectedRows() {
		return betrxModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void betrxModelClearSelectedRows(ActionEvent e) {
		//betrxModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the BetrxModel table. 
	 * @param value the new selected rows.
	 * @see #getBetrxModelSelectedRows
	 */
	public void setBetrxModelSelectedRows(String value) {
		betrxModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table betrxModel.
	 * @return the selected object from table betrxModel.
	 */
	protected BetrxModel getBetrxModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getBetrxModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (BetrxModel) betrxModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int betrxModelDataScrollerPage = 1;
    
    public int getBetrxModelDataScrollerPage() {
    	return betrxModelDataScrollerPage;
    }
    
    public void setBetrxModelDataScrollerPage(int page) {
    	this.betrxModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void betrxModelDataClearSelectedPage() {
    	betrxModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the BetrxModelDataScroller to the last page.
     */
    public void setBetrxModelDataScrollerToLastPage()
    {
    	getBetrxModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportBetrxModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for betrxModel table.
	 */
	protected SortHelper betrxModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the BetrxModel table.
	 * @return the SortHelper object for the BetrxModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getBetrxModelSorter() {
		return betrxModelSorter;
	}
	
    /**
	 * Data model for betrxModel table.
	 */
	protected List betrxModelTableModel = null;

    /**
	 * Returns the data model for the betrxModel table.
	 * @return the data model for the betrxModel table.
	 */
	public List getBetrxModelTableModel()
	{	
		List valuesBO = getBetrxModel();

		// Build a new list so sorting doesn't affect business object.
		betrxModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			betrxModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		betrxModelSorter.sort(betrxModelTableModel);

		return betrxModelTableModel;
	}
	

	/**
	 * Build list of choices for trxCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTrxCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AAPolDelTrx");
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
	 * Build list of choices for groupIndCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getGroupIndCodeOptions()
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