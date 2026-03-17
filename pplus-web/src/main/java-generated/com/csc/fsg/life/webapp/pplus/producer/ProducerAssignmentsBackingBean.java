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
import com.csc.fsg.life.pplus.producer.bo.PayeeMain;
import com.csc.fsg.life.pplus.producer.bo.PayeeMainPayeeArea;
import com.csc.fsg.life.pplus.arch.bo.Payee;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerAssignmentsService;

/**
 * Basic backing bean for the ProducerAssignments event.
 */
@SuppressWarnings("unused")
public class ProducerAssignmentsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerAssignments";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** PayeeMain Business Object. */
	protected PayeeMain payeeMain;
	
	/** Payee Business Object. */
	protected Payee payee;
	
	/** Presentation only field for property taxid. */
	protected String taxid;

	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property flag. */
	protected String flag;

	
	/** Presentation only field for property ssnVerifyInd. */
	protected boolean ssnVerifyInd;

	
	/** Presentation only field for property taxableInd. */
	protected boolean taxableInd;

	
	/** Presentation only field for property revocableAssignInd. */
	protected boolean revocableAssignInd;

	
	/** Presentation only field for property assgHoldIndicator. */
	protected boolean assgHoldIndicator;

	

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
		
		payeeMain = (PayeeMain)initObject(payeeMain, PayeeMain.class);
		payee = (Payee)initObject(payee, Payee.class);

		setInitialized(true);	
	}

	/**
	 * Gets the ProducerAssignmentsService business service.
	 * @return The service.
	 */
	public ProducerAssignmentsService getProducerAssignmentsService() {
		return (ProducerAssignmentsService)getService("producerAssignmentsService");
	}

	/**
	 * Returns the PayeeMain business object.
	 * @return the PayeeMain business object.
	 * @see #setPayeeMain
	 */
	public PayeeMain getPayeeMain() {
		return payeeMain;
	}
	
	/**
	 * Sets the PayeeMain business object.
	 * @param payeeMain the new value for the PayeeMain business object.
	 * @see #getPayeeMain
	 */
	public void setPayeeMain(PayeeMain payeeMain) {
		this.payeeMain = payeeMain;
	}

	/**
	 * Returns the Payee business object.
	 * @return the Payee business object.
	 * @see #setPayee
	 */
	public Payee getPayee() {
		return payee;
	}
	
	/**
	 * Sets the Payee business object.
	 * @param payee the new value for the Payee business object.
	 * @see #getPayee
	 */
	public void setPayee(Payee payee) {
		this.payee = payee;
	}

	/**
	 * Returns the Taxid presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Taxid presentation only field.
	 * @see #setTaxid
	 */
	public String getTaxid()
	{
		return taxid;
	}
		
	/**
	 * Sets the Taxid presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Taxid presentation only field.
	 * @see #getTaxid
	 */
	public void setTaxid(String value) {
		taxid = value;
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
	 * Returns the Flag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Flag presentation only field.
	 * @see #setFlag
	 */
	public String getFlag()
	{
		return flag;
	}
		
	/**
	 * Sets the Flag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Flag presentation only field.
	 * @see #getFlag
	 */
	public void setFlag(String value) {
		flag = value;
	}

	/**
	 * Returns the SsnVerifyInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SsnVerifyInd presentation only field.
	 * @see #setSsnVerifyInd
	 */
	public boolean getSsnVerifyInd()
	{
		return ssnVerifyInd;
	}
		
	/**
	 * Sets the SsnVerifyInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SsnVerifyInd presentation only field.
	 * @see #getSsnVerifyInd
	 */
	public void setSsnVerifyInd(boolean value) {
		ssnVerifyInd = value;
	}

	/**
	 * Returns the TaxableInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TaxableInd presentation only field.
	 * @see #setTaxableInd
	 */
	public boolean getTaxableInd()
	{
		return taxableInd;
	}
		
	/**
	 * Sets the TaxableInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TaxableInd presentation only field.
	 * @see #getTaxableInd
	 */
	public void setTaxableInd(boolean value) {
		taxableInd = value;
	}

	/**
	 * Returns the RevocableAssignInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RevocableAssignInd presentation only field.
	 * @see #setRevocableAssignInd
	 */
	public boolean getRevocableAssignInd()
	{
		return revocableAssignInd;
	}
		
	/**
	 * Sets the RevocableAssignInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RevocableAssignInd presentation only field.
	 * @see #getRevocableAssignInd
	 */
	public void setRevocableAssignInd(boolean value) {
		revocableAssignInd = value;
	}

	/**
	 * Returns the AssgHoldIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AssgHoldIndicator presentation only field.
	 * @see #setAssgHoldIndicator
	 */
	public boolean getAssgHoldIndicator()
	{
		return assgHoldIndicator;
	}
		
	/**
	 * Sets the AssgHoldIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AssgHoldIndicator presentation only field.
	 * @see #getAssgHoldIndicator
	 */
	public void setAssgHoldIndicator(boolean value) {
		assgHoldIndicator = value;
	}



    /**
	 * Returns the JSF UI component for the PayeeMainPayeeArea table.
	 * @return the JSF UI component for the PayeeMainPayeeArea table.
	 */
	public CustomHtmlDataTable getPayeeMainPayeeAreaTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PayeeMainPayeeArea"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPayeeMainPayeeAreaColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for payeeMainPayeeArea table.
	 */
	private String payeeMainPayeeAreaSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PayeeMainPayeeArea table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPayeeMainPayeeAreaSelectedRows
	 */
		public String getPayeeMainPayeeAreaSelectedRows() {
		return payeeMainPayeeAreaSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void payeeMainPayeeAreaClearSelectedRows(ActionEvent e) {
		//payeeMainPayeeAreaSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PayeeMainPayeeArea table. 
	 * @param value the new selected rows.
	 * @see #getPayeeMainPayeeAreaSelectedRows
	 */
	public void setPayeeMainPayeeAreaSelectedRows(String value) {
		payeeMainPayeeAreaSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table payeeMainPayeeArea.
	 * @return the selected object from table payeeMainPayeeArea.
	 */
	protected PayeeMainPayeeArea getPayeeMainPayeeAreaSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPayeeMainPayeeAreaSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PayeeMainPayeeArea) payeeMainPayeeAreaTableModel.get(Integer.parseInt(rowIndex));
	}

	private int payeeMainPayeeAreaDataScrollerPage = 1;
    
    public int getPayeeMainPayeeAreaDataScrollerPage() {
    	return payeeMainPayeeAreaDataScrollerPage;
    }
    
    public void setPayeeMainPayeeAreaDataScrollerPage(int page) {
    	this.payeeMainPayeeAreaDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void payeeMainPayeeAreaDataClearSelectedPage() {
    	payeeMainPayeeAreaDataScrollerPage = 1;
    }
    
    /**
     *	Set the PayeeMainPayeeAreaDataScroller to the last page.
     */
    public void setPayeeMainPayeeAreaDataScrollerToLastPage()
    {
    	getPayeeMainPayeeAreaTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportPayeeMainPayeeAreaData()
	{
		return "";
	}



	
	/**
	 * Sorter for payeeMainPayeeArea table.
	 */
	protected SortHelper payeeMainPayeeAreaSorter = new SortHelper("assgPriorityNumber", true);

    /**
	 * Returns the SortHelper object for the PayeeMainPayeeArea table.
	 * @return the SortHelper object for the PayeeMainPayeeArea table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPayeeMainPayeeAreaSorter() {
		return payeeMainPayeeAreaSorter;
	}
	
    /**
	 * Data model for payeeMainPayeeArea table.
	 */
	protected List payeeMainPayeeAreaTableModel = null;

    /**
	 * Returns the data model for the payeeMainPayeeArea table.
	 * @return the data model for the payeeMainPayeeArea table.
	 */
	public List getPayeeMainPayeeAreaTableModel()
	{	
		List valuesBO = getPayeeMain().getPayeeMainPayeeArea();

		// Build a new list so sorting doesn't affect business object.
		payeeMainPayeeAreaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			payeeMainPayeeAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		payeeMainPayeeAreaSorter.sort(payeeMainPayeeAreaTableModel);

		return payeeMainPayeeAreaTableModel;
	}
	

	/**
	 * Build list of choices for payeePayeeStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayeePayeeStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPayee(), "payeeStatus", getPayee().getPayeeStatus());
	}
	/**
	 * Build list of choices for payeePayCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayeePayCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPayee(), "payCode", getPayee().getPayCode());
	}
	/**
	 * Build list of choices for payeeStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayeeStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPayee(), "stateCode", getPayee().getStateCode());
	}
	/**
	 * Build list of choices for payeeCountryCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayeeCountryCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPayee(), "countryCode", getPayee().getCountryCode());
	}
	/**
	 * Build list of choices for payeePayeeDefinitionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayeePayeeDefinitionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPayee(), "payeeDefinitionCode", getPayee().getPayeeDefinitionCode());
	}
	/**
	 * Build list of choices for payeeFirstYrRenewCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayeeFirstYrRenewCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPayee(), "firstYrRenewCode", getPayee().getFirstYrRenewCode());
	}
	/**
	 * Build list of choices for payeeAssgPaymentFrequency.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayeeAssgPaymentFrequencyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPayee(), "assgPaymentFrequency", getPayee().getAssgPaymentFrequency());
	}
	/**
	 * Build list of choices for payeePayeePaymentMethod.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayeePayeePaymentMethodOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPayee(), "payeePaymentMethod", getPayee().getPayeePaymentMethod());
	}
	/**
	 * Build list of choices for payeeEftInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayeeEftIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPayee(), "eftInd", getPayee().getEftInd());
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