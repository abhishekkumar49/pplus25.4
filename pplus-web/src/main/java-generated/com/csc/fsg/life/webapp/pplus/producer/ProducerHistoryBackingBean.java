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
import com.csc.fsg.life.pplus.arch.bo.AgthistAhfs1Model;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.Ahfs1Model;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerHistoryService;

/**
 * Basic backing bean for the ProducerHistory event.
 */
@SuppressWarnings("unused")
public class ProducerHistoryBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerHistory";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** Ahfs1Model Business Object. */
	protected Ahfs1Model ahfs1Model;
	
	/** List supporting table for object AgthistAhfs1Model. */
	protected List agthistAhfs1Model = new ArrayList();

	/** Presentation only field for property enableNextBtn. */
	protected String enableNextBtn;

	
	/** Presentation only field for property enablePrevBtn. */
	protected String enablePrevBtn;

	
	/** Presentation only field for property searchType. */
	protected String searchType;

	
	/** Presentation only field for property searchTypeOption. */
	protected String searchTypeOption;

	
	/** Presentation only field for property trxCode. */
	protected String trxCode;

	
	/** Presentation only field for property dateType. */
	protected String dateType;

	
	/** Presentation only field for property historyPolicyNumber. */
	protected String historyPolicyNumber;

	
	/** Presentation only field for property startDate. */
	protected Date startDate;

	
	/** Presentation only field for property profile. */
	protected String profile;

	
	/** Presentation only field for property endDate. */
	protected Date endDate;

	
	/** Presentation only field for property distAcct. */
	protected String distAcct;

	
	/** Presentation only field for property payorProdId. */
	protected String payorProdId;

	
	/** Presentation only field for property plan. */
	protected String plan;

	
	/** Presentation only field for property distrProdId. */
	protected String distrProdId;

	
	/** Presentation only field for property showReversalsOnly. */
	protected boolean showReversalsOnly;

	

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
		
		ahfs1Model = (Ahfs1Model)initObject(ahfs1Model, Ahfs1Model.class);

		
		// Presentation only default values
		searchType = SelectHelper.getDefaultValue(getUserContext(), "ProducerHistorySelectOptions");
		searchTypeOption = SelectHelper.getDefaultValue(getUserContext(), "ProducerHistorySearchOptions");
		trxCode = SelectHelper.getDefaultValue(getUserContext(), "TransId");
		dateType = SelectHelper.getDefaultValue(getUserContext(), "ProducerHistorySearchByOptions");
		plan = SelectHelper.getDefaultValue(getUserContext(), "PLAN");
		setInitialized(true);	
	}

	/**
	 * Gets the ProducerHistoryService business service.
	 * @return The service.
	 */
	public ProducerHistoryService getProducerHistoryService() {
		return (ProducerHistoryService)getService("producerHistoryService");
	}

	/**
	 * Returns the Ahfs1Model business object.
	 * @return the Ahfs1Model business object.
	 * @see #setAhfs1Model
	 */
	public Ahfs1Model getAhfs1Model() {
		return ahfs1Model;
	}
	
	/**
	 * Sets the Ahfs1Model business object.
	 * @param ahfs1Model the new value for the Ahfs1Model business object.
	 * @see #getAhfs1Model
	 */
	public void setAhfs1Model(Ahfs1Model ahfs1Model) {
		this.ahfs1Model = ahfs1Model;
	}

	/**
	 * Returns the list of AgthistAhfs1Model objects. 
	 * @return the list of AgthistAhfs1Model objects. 
	 */
	public List getAgthistAhfs1Model() {
		return agthistAhfs1Model;
	}

	/**
	 * Returns the EnableNextBtn presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EnableNextBtn presentation only field.
	 * @see #setEnableNextBtn
	 */
	public String getEnableNextBtn()
	{
		return enableNextBtn;
	}
		
	/**
	 * Sets the EnableNextBtn presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EnableNextBtn presentation only field.
	 * @see #getEnableNextBtn
	 */
	public void setEnableNextBtn(String value) {
		enableNextBtn = value;
	}

	/**
	 * Returns the EnablePrevBtn presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EnablePrevBtn presentation only field.
	 * @see #setEnablePrevBtn
	 */
	public String getEnablePrevBtn()
	{
		return enablePrevBtn;
	}
		
	/**
	 * Sets the EnablePrevBtn presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EnablePrevBtn presentation only field.
	 * @see #getEnablePrevBtn
	 */
	public void setEnablePrevBtn(String value) {
		enablePrevBtn = value;
	}

	/**
	 * Returns the SearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchType presentation only field.
	 * @see #setSearchType
	 */
	public String getSearchType()
	{
		return searchType;
	}
		
	/**
	 * Sets the SearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchType presentation only field.
	 * @see #getSearchType
	 */
	public void setSearchType(String value) {
		searchType = value;
	}

	/**
	 * Returns the SearchTypeOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchTypeOption presentation only field.
	 * @see #setSearchTypeOption
	 */
	public String getSearchTypeOption()
	{
		return searchTypeOption;
	}
		
	/**
	 * Sets the SearchTypeOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchTypeOption presentation only field.
	 * @see #getSearchTypeOption
	 */
	public void setSearchTypeOption(String value) {
		searchTypeOption = value;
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
	 * Returns the DateType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DateType presentation only field.
	 * @see #setDateType
	 */
	public String getDateType()
	{
		return dateType;
	}
		
	/**
	 * Sets the DateType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DateType presentation only field.
	 * @see #getDateType
	 */
	public void setDateType(String value) {
		dateType = value;
	}

	/**
	 * Returns the HistoryPolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HistoryPolicyNumber presentation only field.
	 * @see #setHistoryPolicyNumber
	 */
	public String getHistoryPolicyNumber()
	{
		return historyPolicyNumber;
	}
		
	/**
	 * Sets the HistoryPolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HistoryPolicyNumber presentation only field.
	 * @see #getHistoryPolicyNumber
	 */
	public void setHistoryPolicyNumber(String value) {
		historyPolicyNumber = value;
	}

	/**
	 * Returns the StartDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StartDate presentation only field.
	 * @see #setStartDate
	 */
	public Date getStartDate()
	{
		return startDate;
	}
		
	/**
	 * Sets the StartDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StartDate presentation only field.
	 * @see #getStartDate
	 */
	public void setStartDate(Date value) {
		startDate = value;
	}

	/**
	 * Returns the Profile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Profile presentation only field.
	 * @see #setProfile
	 */
	public String getProfile()
	{
		return profile;
	}
		
	/**
	 * Sets the Profile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Profile presentation only field.
	 * @see #getProfile
	 */
	public void setProfile(String value) {
		profile = value;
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
	 * Returns the DistAcct presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DistAcct presentation only field.
	 * @see #setDistAcct
	 */
	public String getDistAcct()
	{
		return distAcct;
	}
		
	/**
	 * Sets the DistAcct presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DistAcct presentation only field.
	 * @see #getDistAcct
	 */
	public void setDistAcct(String value) {
		distAcct = value;
	}

	/**
	 * Returns the PayorProdId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PayorProdId presentation only field.
	 * @see #setPayorProdId
	 */
	public String getPayorProdId()
	{
		return payorProdId;
	}
		
	/**
	 * Sets the PayorProdId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PayorProdId presentation only field.
	 * @see #getPayorProdId
	 */
	public void setPayorProdId(String value) {
		payorProdId = value;
	}

	/**
	 * Returns the Plan presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Plan presentation only field.
	 * @see #setPlan
	 */
	public String getPlan()
	{
		return plan;
	}
		
	/**
	 * Sets the Plan presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Plan presentation only field.
	 * @see #getPlan
	 */
	public void setPlan(String value) {
		plan = value;
	}

	/**
	 * Returns the DistrProdId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DistrProdId presentation only field.
	 * @see #setDistrProdId
	 */
	public String getDistrProdId()
	{
		return distrProdId;
	}
		
	/**
	 * Sets the DistrProdId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DistrProdId presentation only field.
	 * @see #getDistrProdId
	 */
	public void setDistrProdId(String value) {
		distrProdId = value;
	}

	/**
	 * Returns the ShowReversalsOnly presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ShowReversalsOnly presentation only field.
	 * @see #setShowReversalsOnly
	 */
	public boolean getShowReversalsOnly()
	{
		return showReversalsOnly;
	}
		
	/**
	 * Sets the ShowReversalsOnly presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ShowReversalsOnly presentation only field.
	 * @see #getShowReversalsOnly
	 */
	public void setShowReversalsOnly(boolean value) {
		showReversalsOnly = value;
	}



    /**
	 * Returns the JSF UI component for the AgthistAhfs1Model table.
	 * @return the JSF UI component for the AgthistAhfs1Model table.
	 */
	public CustomHtmlDataTable getAgthistAhfs1ModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AgthistAhfs1Model"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAgthistAhfs1ModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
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
	 * Selected rows for agthistAhfs1Model table.
	 */
	private String agthistAhfs1ModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgthistAhfs1Model table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgthistAhfs1ModelSelectedRows
	 */
		public String getAgthistAhfs1ModelSelectedRows() {
		return agthistAhfs1ModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agthistAhfs1ModelClearSelectedRows(ActionEvent e) {
		//agthistAhfs1ModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgthistAhfs1Model table. 
	 * @param value the new selected rows.
	 * @see #getAgthistAhfs1ModelSelectedRows
	 */
	public void setAgthistAhfs1ModelSelectedRows(String value) {
		agthistAhfs1ModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agthistAhfs1Model.
	 * @return the selected object from table agthistAhfs1Model.
	 */
	protected AgthistAhfs1Model getAgthistAhfs1ModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgthistAhfs1ModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgthistAhfs1Model) agthistAhfs1ModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int agthistAhfs1ModelDataScrollerPage = 1;
    
    public int getAgthistAhfs1ModelDataScrollerPage() {
    	return agthistAhfs1ModelDataScrollerPage;
    }
    
    public void setAgthistAhfs1ModelDataScrollerPage(int page) {
    	this.agthistAhfs1ModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agthistAhfs1ModelDataClearSelectedPage() {
    	agthistAhfs1ModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the AgthistAhfs1ModelDataScroller to the last page.
     */
    public void setAgthistAhfs1ModelDataScrollerToLastPage()
    {
    	getAgthistAhfs1ModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAgthistAhfs1ModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for agthistAhfs1Model table.
	 */
	protected SortHelper agthistAhfs1ModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgthistAhfs1Model table.
	 * @return the SortHelper object for the AgthistAhfs1Model table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgthistAhfs1ModelSorter() {
		return agthistAhfs1ModelSorter;
	}
	
    /**
	 * Data model for agthistAhfs1Model table.
	 */
	protected List agthistAhfs1ModelTableModel = null;

    /**
	 * Returns the data model for the agthistAhfs1Model table.
	 * @return the data model for the agthistAhfs1Model table.
	 */
	public List getAgthistAhfs1ModelTableModel()
	{	
		List valuesBO = getAgthistAhfs1Model();

		// Build a new list so sorting doesn't affect business object.
		agthistAhfs1ModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agthistAhfs1ModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agthistAhfs1ModelSorter.sort(agthistAhfs1ModelTableModel);

		return agthistAhfs1ModelTableModel;
	}
	

	/**
	 * Build list of choices for searchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerHistorySelectOptions");
	}
	/**
	 * Build list of choices for searchTypeOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerHistorySearchOptions");
	}
	/**
	 * Build list of choices for trxCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTrxCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TransId");
	}
	/**
	 * Build list of choices for dateType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDateTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerHistorySearchByOptions");
	}
	/**
	 * Build list of choices for plan.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PLAN");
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