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
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerAgreementQTService;

/**
 * Basic backing bean for the ProducerAgreementQT event.
 */
@SuppressWarnings("unused")
public class ProducerAgreementQTBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerAgreementQT";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** List supporting table for object AcrHindexModel. */
	protected List acrHindexModel = new ArrayList();

	/** Presentation only field for property showActiveAgreementInd. */
	protected boolean showActiveAgreementInd;

	
	/** Presentation only field for property effectiveDate. */
	protected Date effectiveDate;

	
	/** Presentation only field for property terminationDate. */
	protected Date terminationDate;

	
	/** Presentation only field for property terminationReason. */
	protected String terminationReason;

	
	/** Presentation only field for property commissionOverrideInd. */
	protected String commissionOverrideInd;

	
	/** Presentation only field for property advanceRule. */
	protected String advanceRule;

	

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
		terminationReason = SelectHelper.getDefaultValue(getUserContext(), "TerminationReason");
		advanceRule = SelectHelper.getDefaultValue(getUserContext(), "AdvancePlanCode");
		setInitialized(true);	
	}

	/**
	 * This method is used to indicate that the page is displayed 
	 * in a quick view tab.
	 * 
	 * @return A flag indicating that the page supported by this  
	 *         backing bean is rendered in a quick view tab.
	 */
	@Override
	protected boolean isQuickView()
	{
		return true;
	}

	/**
	 * Gets the ProducerAgreementQTService business service.
	 * @return The service.
	 */
	public ProducerAgreementQTService getProducerAgreementQTService() {
		return (ProducerAgreementQTService)getService("producerAgreementQTService");
	}

	/**
	 * Returns the list of AcrHindexModel objects. 
	 * @return the list of AcrHindexModel objects. 
	 */
	public List getAcrHindexModel() {
		return acrHindexModel;
	}

	/**
	 * Returns the ShowActiveAgreementInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ShowActiveAgreementInd presentation only field.
	 * @see #setShowActiveAgreementInd
	 */
	public boolean getShowActiveAgreementInd()
	{
		return showActiveAgreementInd;
	}
		
	/**
	 * Sets the ShowActiveAgreementInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ShowActiveAgreementInd presentation only field.
	 * @see #getShowActiveAgreementInd
	 */
	public void setShowActiveAgreementInd(boolean value) {
		showActiveAgreementInd = value;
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
	 * Returns the TerminationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TerminationDate presentation only field.
	 * @see #setTerminationDate
	 */
	public Date getTerminationDate()
	{
		return terminationDate;
	}
		
	/**
	 * Sets the TerminationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TerminationDate presentation only field.
	 * @see #getTerminationDate
	 */
	public void setTerminationDate(Date value) {
		terminationDate = value;
	}

	/**
	 * Returns the TerminationReason presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TerminationReason presentation only field.
	 * @see #setTerminationReason
	 */
	public String getTerminationReason()
	{
		return terminationReason;
	}
		
	/**
	 * Sets the TerminationReason presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TerminationReason presentation only field.
	 * @see #getTerminationReason
	 */
	public void setTerminationReason(String value) {
		terminationReason = value;
	}

	/**
	 * Returns the CommissionOverrideInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOverrideInd presentation only field.
	 * @see #setCommissionOverrideInd
	 */
	public String getCommissionOverrideInd()
	{
		return commissionOverrideInd;
	}
		
	/**
	 * Sets the CommissionOverrideInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOverrideInd presentation only field.
	 * @see #getCommissionOverrideInd
	 */
	public void setCommissionOverrideInd(String value) {
		commissionOverrideInd = value;
	}

	/**
	 * Returns the AdvanceRule presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvanceRule presentation only field.
	 * @see #setAdvanceRule
	 */
	public String getAdvanceRule()
	{
		return advanceRule;
	}
		
	/**
	 * Sets the AdvanceRule presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvanceRule presentation only field.
	 * @see #getAdvanceRule
	 */
	public void setAdvanceRule(String value) {
		advanceRule = value;
	}



    /**
	 * Returns the JSF UI component for the AcrHindexModel table.
	 * @return the JSF UI component for the AcrHindexModel table.
	 */
	public CustomHtmlDataTable getAcrHindexModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AcrHindexModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAcrHindexModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-right,");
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
	 * Selected rows for acrHindexModel table.
	 */
	private String acrHindexModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AcrHindexModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAcrHindexModelSelectedRows
	 */
		public String getAcrHindexModelSelectedRows() {
		return acrHindexModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void acrHindexModelClearSelectedRows(ActionEvent e) {
		//acrHindexModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AcrHindexModel table. 
	 * @param value the new selected rows.
	 * @see #getAcrHindexModelSelectedRows
	 */
	public void setAcrHindexModelSelectedRows(String value) {
		acrHindexModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table acrHindexModel.
	 * @return the selected object from table acrHindexModel.
	 */
	protected AcrHindexModel getAcrHindexModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAcrHindexModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AcrHindexModel) acrHindexModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int acrHindexModelDataScrollerPage = 1;
    
    public int getAcrHindexModelDataScrollerPage() {
    	return acrHindexModelDataScrollerPage;
    }
    
    public void setAcrHindexModelDataScrollerPage(int page) {
    	this.acrHindexModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void acrHindexModelDataClearSelectedPage() {
    	acrHindexModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the AcrHindexModelDataScroller to the last page.
     */
    public void setAcrHindexModelDataScrollerToLastPage()
    {
    	getAcrHindexModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for acrHindexModel table.
	 */
	protected SortHelper acrHindexModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AcrHindexModel table.
	 * @return the SortHelper object for the AcrHindexModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAcrHindexModelSorter() {
		return acrHindexModelSorter;
	}
	
    /**
	 * Data model for acrHindexModel table.
	 */
	protected List acrHindexModelTableModel = null;

    /**
	 * Returns the data model for the acrHindexModel table.
	 * @return the data model for the acrHindexModel table.
	 */
	public List getAcrHindexModelTableModel()
	{	
		List valuesBO = getAcrHindexModel();

		// Build a new list so sorting doesn't affect business object.
		acrHindexModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			acrHindexModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		acrHindexModelSorter.sort(acrHindexModelTableModel);

		return acrHindexModelTableModel;
	}
	

	/**
	 * Build list of choices for terminationReason.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTerminationReasonOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TerminationReason");
	}
	/**
	 * Build list of choices for advanceRule.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAdvanceRuleOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AdvancePlanCode");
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