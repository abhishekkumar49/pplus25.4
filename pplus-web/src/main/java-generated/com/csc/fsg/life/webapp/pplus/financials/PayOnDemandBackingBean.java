package com.csc.fsg.life.webapp.pplus.financials;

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
import com.csc.fsg.life.pplus.producer.bo.PayOnDemand;
import com.csc.fsg.life.pplus.producer.bo.PayOnDemandPodArea;
import com.csc.fsg.life.pplus.producer.bo.PayOnDemandRecord;



// business services
import com.csc.fsg.life.pplus.arch.service.PayOnDemandService;

/**
 * Basic backing bean for the PayOnDemand event.
 */
@SuppressWarnings("unused")
public class PayOnDemandBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PayOnDemand";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** PayOnDemand Business Object. */
	protected PayOnDemand payOnDemand;
	
	/** PayOnDemandRecord Business Object. */
	protected PayOnDemandRecord payOnDemandRecord;
	
	/** Presentation only field for property disableAll. */
	protected String disableAll;

	
	/** Presentation only field for property deductions. */
	protected Double deductions;

	
	/** Presentation only field for property debtAdjAmt. */
	protected Double debtAdjAmt;

	
	/** Presentation only field for property deferredCompensation. */
	protected Double deferredCompensation;

	
	/** Presentation only field for property deficitAcctTerms. */
	protected Double deficitAcctTerms;

	
	/** Presentation only field for property podPctAllowed. */
	protected Double podPctAllowed;

	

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
		
		payOnDemand = (PayOnDemand)initObject(payOnDemand, PayOnDemand.class);
		payOnDemandRecord = (PayOnDemandRecord)initObject(payOnDemandRecord, PayOnDemandRecord.class);

		setInitialized(true);	
	}

	/**
	 * Gets the PayOnDemandService business service.
	 * @return The service.
	 */
	public PayOnDemandService getPayOnDemandService() {
		return (PayOnDemandService)getService("payOnDemandService");
	}

	/**
	 * Returns the PayOnDemand business object.
	 * @return the PayOnDemand business object.
	 * @see #setPayOnDemand
	 */
	public PayOnDemand getPayOnDemand() {
		return payOnDemand;
	}
	
	/**
	 * Sets the PayOnDemand business object.
	 * @param payOnDemand the new value for the PayOnDemand business object.
	 * @see #getPayOnDemand
	 */
	public void setPayOnDemand(PayOnDemand payOnDemand) {
		this.payOnDemand = payOnDemand;
	}

	/**
	 * Returns the PayOnDemandRecord business object.
	 * @return the PayOnDemandRecord business object.
	 * @see #setPayOnDemandRecord
	 */
	public PayOnDemandRecord getPayOnDemandRecord() {
		return payOnDemandRecord;
	}
	
	/**
	 * Sets the PayOnDemandRecord business object.
	 * @param payOnDemandRecord the new value for the PayOnDemandRecord business object.
	 * @see #getPayOnDemandRecord
	 */
	public void setPayOnDemandRecord(PayOnDemandRecord payOnDemandRecord) {
		this.payOnDemandRecord = payOnDemandRecord;
	}

	/**
	 * Returns the DisableAll presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DisableAll presentation only field.
	 * @see #setDisableAll
	 */
	public String getDisableAll()
	{
		return disableAll;
	}
		
	/**
	 * Sets the DisableAll presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DisableAll presentation only field.
	 * @see #getDisableAll
	 */
	public void setDisableAll(String value) {
		disableAll = value;
	}

	/**
	 * Returns the Deductions presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Deductions presentation only field.
	 * @see #setDeductions
	 */
	public Double getDeductions()
	{
		return deductions;
	}
		
	/**
	 * Sets the Deductions presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Deductions presentation only field.
	 * @see #getDeductions
	 */
	public void setDeductions(Double value) {
		deductions = value;
	}

	/**
	 * Returns the DebtAdjAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DebtAdjAmt presentation only field.
	 * @see #setDebtAdjAmt
	 */
	public Double getDebtAdjAmt()
	{
		return debtAdjAmt;
	}
		
	/**
	 * Sets the DebtAdjAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DebtAdjAmt presentation only field.
	 * @see #getDebtAdjAmt
	 */
	public void setDebtAdjAmt(Double value) {
		debtAdjAmt = value;
	}

	/**
	 * Returns the DeferredCompensation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeferredCompensation presentation only field.
	 * @see #setDeferredCompensation
	 */
	public Double getDeferredCompensation()
	{
		return deferredCompensation;
	}
		
	/**
	 * Sets the DeferredCompensation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeferredCompensation presentation only field.
	 * @see #getDeferredCompensation
	 */
	public void setDeferredCompensation(Double value) {
		deferredCompensation = value;
	}

	/**
	 * Returns the DeficitAcctTerms presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeficitAcctTerms presentation only field.
	 * @see #setDeficitAcctTerms
	 */
	public Double getDeficitAcctTerms()
	{
		return deficitAcctTerms;
	}
		
	/**
	 * Sets the DeficitAcctTerms presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeficitAcctTerms presentation only field.
	 * @see #getDeficitAcctTerms
	 */
	public void setDeficitAcctTerms(Double value) {
		deficitAcctTerms = value;
	}

	/**
	 * Returns the PodPctAllowed presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PodPctAllowed presentation only field.
	 * @see #setPodPctAllowed
	 */
	public Double getPodPctAllowed()
	{
		return podPctAllowed;
	}
		
	/**
	 * Sets the PodPctAllowed presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PodPctAllowed presentation only field.
	 * @see #getPodPctAllowed
	 */
	public void setPodPctAllowed(Double value) {
		podPctAllowed = value;
	}



    /**
	 * Returns the JSF UI component for the PayOnDemandPodArea table.
	 * @return the JSF UI component for the PayOnDemandPodArea table.
	 */
	public CustomHtmlDataTable getPayOnDemandPodAreaTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PayOnDemandPodArea"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPayOnDemandPodAreaColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for payOnDemandPodArea table.
	 */
	private String payOnDemandPodAreaSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PayOnDemandPodArea table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPayOnDemandPodAreaSelectedRows
	 */
		public String getPayOnDemandPodAreaSelectedRows() {
		return payOnDemandPodAreaSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void payOnDemandPodAreaClearSelectedRows(ActionEvent e) {
		//payOnDemandPodAreaSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PayOnDemandPodArea table. 
	 * @param value the new selected rows.
	 * @see #getPayOnDemandPodAreaSelectedRows
	 */
	public void setPayOnDemandPodAreaSelectedRows(String value) {
		payOnDemandPodAreaSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table payOnDemandPodArea.
	 * @return the selected object from table payOnDemandPodArea.
	 */
	protected PayOnDemandPodArea getPayOnDemandPodAreaSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPayOnDemandPodAreaSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PayOnDemandPodArea) payOnDemandPodAreaTableModel.get(Integer.parseInt(rowIndex));
	}

	private int payOnDemandPodAreaDataScrollerPage = 1;
    
    public int getPayOnDemandPodAreaDataScrollerPage() {
    	return payOnDemandPodAreaDataScrollerPage;
    }
    
    public void setPayOnDemandPodAreaDataScrollerPage(int page) {
    	this.payOnDemandPodAreaDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void payOnDemandPodAreaDataClearSelectedPage() {
    	payOnDemandPodAreaDataScrollerPage = 1;
    }
    
    /**
     *	Set the PayOnDemandPodAreaDataScroller to the last page.
     */
    public void setPayOnDemandPodAreaDataScrollerToLastPage()
    {
    	getPayOnDemandPodAreaTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportPayOnDemandPodAreaData()
	{
		return "";
	}



	
	/**
	 * Sorter for payOnDemandPodArea table.
	 */
	protected SortHelper payOnDemandPodAreaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PayOnDemandPodArea table.
	 * @return the SortHelper object for the PayOnDemandPodArea table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPayOnDemandPodAreaSorter() {
		return payOnDemandPodAreaSorter;
	}
	
    /**
	 * Data model for payOnDemandPodArea table.
	 */
	protected List payOnDemandPodAreaTableModel = null;

    /**
	 * Returns the data model for the payOnDemandPodArea table.
	 * @return the data model for the payOnDemandPodArea table.
	 */
	public List getPayOnDemandPodAreaTableModel()
	{	
		List valuesBO = getPayOnDemand().getPayOnDemandPodArea();

		// Build a new list so sorting doesn't affect business object.
		payOnDemandPodAreaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			payOnDemandPodAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		payOnDemandPodAreaSorter.sort(payOnDemandPodAreaTableModel);

		return payOnDemandPodAreaTableModel;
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