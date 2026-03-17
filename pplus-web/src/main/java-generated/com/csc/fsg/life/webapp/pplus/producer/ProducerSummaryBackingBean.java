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
import com.csc.fsg.life.pplus.arch.bo.AprAprpfModel;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerSummaryService;

/**
 * Basic backing bean for the ProducerSummary event.
 */
@SuppressWarnings("unused")
public class ProducerSummaryBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerSummary";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** List supporting table for object AprAprpfModel. */
	protected List aprAprpfModel = new ArrayList();

	/** Presentation only field for property page. */
	protected String page;

	
	/** Presentation only field for property previousPage. */
	protected String previousPage;

	
	/** Presentation only field for property producerName. */
	protected String producerName;

	
	/** Presentation only field for property deferredAccountBalance. */
	protected Double deferredAccountBalance;

	
	/** Presentation only field for property taxID. */
	protected String taxID;

	
	/** Presentation only field for property deficitAccount1Balance. */
	protected Double deficitAccount1Balance;

	
	/** Presentation only field for property debtMgmtGroupNumName. */
	protected String debtMgmtGroupNumName;

	
	/** Presentation only field for property deficitAccount2Balance. */
	protected Double deficitAccount2Balance;

	
	/** Presentation only field for property primAccountBalance. */
	protected Double primAccountBalance;

	
	/** Presentation only field for property dtccAccountBalance. */
	protected Double dtccAccountBalance;

	
	/** Presentation only field for property pendingPayBalance. */
	protected Double pendingPayBalance;

	
	/** Presentation only field for property deductionsInd. */
	protected String deductionsInd;

	
	/** Presentation only field for property outstandingAdvanceBalance. */
	protected Double outstandingAdvanceBalance;

	
	/** Presentation only field for property distProcessingUsageInd. */
	protected String distProcessingUsageInd;

	
	/** Presentation only field for property pendingAdjustments. */
	protected Double pendingAdjustments;

	
	/** Presentation only field for property notesInd. */
	protected String notesInd;

	
	/** Presentation only field for property currentYearEarnings. */
	protected Double currentYearEarnings;

	
	/** Presentation only field for property achievementsInd. */
	protected String achievementsInd;

	
	/** Presentation only field for property priorYearEarnings. */
	protected Double priorYearEarnings;

	
	/** Presentation only field for property assignmentsInd. */
	protected String assignmentsInd;

	
	/** Presentation only field for property number. */
	protected String number;

	
	/** Presentation only field for property name. */
	protected String name;

	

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
	 * Gets the ProducerSummaryService business service.
	 * @return The service.
	 */
	public ProducerSummaryService getProducerSummaryService() {
		return (ProducerSummaryService)getService("producerSummaryService");
	}

	/**
	 * Returns the list of AprAprpfModel objects. 
	 * @return the list of AprAprpfModel objects. 
	 */
	public List getAprAprpfModel() {
		return aprAprpfModel;
	}

	/**
	 * Returns the Page presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Page presentation only field.
	 * @see #setPage
	 */
	public String getPage()
	{
		return page;
	}
		
	/**
	 * Sets the Page presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Page presentation only field.
	 * @see #getPage
	 */
	public void setPage(String value) {
		page = value;
	}

	/**
	 * Returns the PreviousPage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PreviousPage presentation only field.
	 * @see #setPreviousPage
	 */
	public String getPreviousPage()
	{
		return previousPage;
	}
		
	/**
	 * Sets the PreviousPage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PreviousPage presentation only field.
	 * @see #getPreviousPage
	 */
	public void setPreviousPage(String value) {
		previousPage = value;
	}

	/**
	 * Returns the ProducerName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerName presentation only field.
	 * @see #setProducerName
	 */
	public String getProducerName()
	{
		return producerName;
	}
		
	/**
	 * Sets the ProducerName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerName presentation only field.
	 * @see #getProducerName
	 */
	public void setProducerName(String value) {
		producerName = value;
	}

	/**
	 * Returns the DeferredAccountBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeferredAccountBalance presentation only field.
	 * @see #setDeferredAccountBalance
	 */
	public Double getDeferredAccountBalance()
	{
		return deferredAccountBalance;
	}
		
	/**
	 * Sets the DeferredAccountBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeferredAccountBalance presentation only field.
	 * @see #getDeferredAccountBalance
	 */
	public void setDeferredAccountBalance(Double value) {
		deferredAccountBalance = value;
	}

	/**
	 * Returns the TaxID presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TaxID presentation only field.
	 * @see #setTaxID
	 */
	public String getTaxID()
	{
		return taxID;
	}
		
	/**
	 * Sets the TaxID presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TaxID presentation only field.
	 * @see #getTaxID
	 */
	public void setTaxID(String value) {
		taxID = value;
	}

	/**
	 * Returns the DeficitAccount1Balance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeficitAccount1Balance presentation only field.
	 * @see #setDeficitAccount1Balance
	 */
	public Double getDeficitAccount1Balance()
	{
		return deficitAccount1Balance;
	}
		
	/**
	 * Sets the DeficitAccount1Balance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeficitAccount1Balance presentation only field.
	 * @see #getDeficitAccount1Balance
	 */
	public void setDeficitAccount1Balance(Double value) {
		deficitAccount1Balance = value;
	}

	/**
	 * Returns the DebtMgmtGroupNumName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DebtMgmtGroupNumName presentation only field.
	 * @see #setDebtMgmtGroupNumName
	 */
	public String getDebtMgmtGroupNumName()
	{
		return debtMgmtGroupNumName;
	}
		
	/**
	 * Sets the DebtMgmtGroupNumName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DebtMgmtGroupNumName presentation only field.
	 * @see #getDebtMgmtGroupNumName
	 */
	public void setDebtMgmtGroupNumName(String value) {
		debtMgmtGroupNumName = value;
	}

	/**
	 * Returns the DeficitAccount2Balance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeficitAccount2Balance presentation only field.
	 * @see #setDeficitAccount2Balance
	 */
	public Double getDeficitAccount2Balance()
	{
		return deficitAccount2Balance;
	}
		
	/**
	 * Sets the DeficitAccount2Balance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeficitAccount2Balance presentation only field.
	 * @see #getDeficitAccount2Balance
	 */
	public void setDeficitAccount2Balance(Double value) {
		deficitAccount2Balance = value;
	}

	/**
	 * Returns the PrimAccountBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PrimAccountBalance presentation only field.
	 * @see #setPrimAccountBalance
	 */
	public Double getPrimAccountBalance()
	{
		return primAccountBalance;
	}
		
	/**
	 * Sets the PrimAccountBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PrimAccountBalance presentation only field.
	 * @see #getPrimAccountBalance
	 */
	public void setPrimAccountBalance(Double value) {
		primAccountBalance = value;
	}

	/**
	 * Returns the DtccAccountBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DtccAccountBalance presentation only field.
	 * @see #setDtccAccountBalance
	 */
	public Double getDtccAccountBalance()
	{
		return dtccAccountBalance;
	}
		
	/**
	 * Sets the DtccAccountBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DtccAccountBalance presentation only field.
	 * @see #getDtccAccountBalance
	 */
	public void setDtccAccountBalance(Double value) {
		dtccAccountBalance = value;
	}

	/**
	 * Returns the PendingPayBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PendingPayBalance presentation only field.
	 * @see #setPendingPayBalance
	 */
	public Double getPendingPayBalance()
	{
		return pendingPayBalance;
	}
		
	/**
	 * Sets the PendingPayBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PendingPayBalance presentation only field.
	 * @see #getPendingPayBalance
	 */
	public void setPendingPayBalance(Double value) {
		pendingPayBalance = value;
	}

	/**
	 * Returns the DeductionsInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeductionsInd presentation only field.
	 * @see #setDeductionsInd
	 */
	public String getDeductionsInd()
	{
		return deductionsInd;
	}
		
	/**
	 * Sets the DeductionsInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeductionsInd presentation only field.
	 * @see #getDeductionsInd
	 */
	public void setDeductionsInd(String value) {
		deductionsInd = value;
	}

	/**
	 * Returns the OutstandingAdvanceBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OutstandingAdvanceBalance presentation only field.
	 * @see #setOutstandingAdvanceBalance
	 */
	public Double getOutstandingAdvanceBalance()
	{
		return outstandingAdvanceBalance;
	}
		
	/**
	 * Sets the OutstandingAdvanceBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OutstandingAdvanceBalance presentation only field.
	 * @see #getOutstandingAdvanceBalance
	 */
	public void setOutstandingAdvanceBalance(Double value) {
		outstandingAdvanceBalance = value;
	}

	/**
	 * Returns the DistProcessingUsageInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DistProcessingUsageInd presentation only field.
	 * @see #setDistProcessingUsageInd
	 */
	public String getDistProcessingUsageInd()
	{
		return distProcessingUsageInd;
	}
		
	/**
	 * Sets the DistProcessingUsageInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DistProcessingUsageInd presentation only field.
	 * @see #getDistProcessingUsageInd
	 */
	public void setDistProcessingUsageInd(String value) {
		distProcessingUsageInd = value;
	}

	/**
	 * Returns the PendingAdjustments presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PendingAdjustments presentation only field.
	 * @see #setPendingAdjustments
	 */
	public Double getPendingAdjustments()
	{
		return pendingAdjustments;
	}
		
	/**
	 * Sets the PendingAdjustments presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PendingAdjustments presentation only field.
	 * @see #getPendingAdjustments
	 */
	public void setPendingAdjustments(Double value) {
		pendingAdjustments = value;
	}

	/**
	 * Returns the NotesInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NotesInd presentation only field.
	 * @see #setNotesInd
	 */
	public String getNotesInd()
	{
		return notesInd;
	}
		
	/**
	 * Sets the NotesInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NotesInd presentation only field.
	 * @see #getNotesInd
	 */
	public void setNotesInd(String value) {
		notesInd = value;
	}

	/**
	 * Returns the CurrentYearEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CurrentYearEarnings presentation only field.
	 * @see #setCurrentYearEarnings
	 */
	public Double getCurrentYearEarnings()
	{
		return currentYearEarnings;
	}
		
	/**
	 * Sets the CurrentYearEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CurrentYearEarnings presentation only field.
	 * @see #getCurrentYearEarnings
	 */
	public void setCurrentYearEarnings(Double value) {
		currentYearEarnings = value;
	}

	/**
	 * Returns the AchievementsInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AchievementsInd presentation only field.
	 * @see #setAchievementsInd
	 */
	public String getAchievementsInd()
	{
		return achievementsInd;
	}
		
	/**
	 * Sets the AchievementsInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AchievementsInd presentation only field.
	 * @see #getAchievementsInd
	 */
	public void setAchievementsInd(String value) {
		achievementsInd = value;
	}

	/**
	 * Returns the PriorYearEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PriorYearEarnings presentation only field.
	 * @see #setPriorYearEarnings
	 */
	public Double getPriorYearEarnings()
	{
		return priorYearEarnings;
	}
		
	/**
	 * Sets the PriorYearEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PriorYearEarnings presentation only field.
	 * @see #getPriorYearEarnings
	 */
	public void setPriorYearEarnings(Double value) {
		priorYearEarnings = value;
	}

	/**
	 * Returns the AssignmentsInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AssignmentsInd presentation only field.
	 * @see #setAssignmentsInd
	 */
	public String getAssignmentsInd()
	{
		return assignmentsInd;
	}
		
	/**
	 * Sets the AssignmentsInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AssignmentsInd presentation only field.
	 * @see #getAssignmentsInd
	 */
	public void setAssignmentsInd(String value) {
		assignmentsInd = value;
	}

	/**
	 * Returns the Number presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Number presentation only field.
	 * @see #setNumber
	 */
	public String getNumber()
	{
		return number;
	}
		
	/**
	 * Sets the Number presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Number presentation only field.
	 * @see #getNumber
	 */
	public void setNumber(String value) {
		number = value;
	}

	/**
	 * Returns the Name presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Name presentation only field.
	 * @see #setName
	 */
	public String getName()
	{
		return name;
	}
		
	/**
	 * Sets the Name presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Name presentation only field.
	 * @see #getName
	 */
	public void setName(String value) {
		name = value;
	}



    /**
	 * Returns the JSF UI component for the AprAprpfModel table.
	 * @return the JSF UI component for the AprAprpfModel table.
	 */
	public CustomHtmlDataTable getAprAprpfModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AprAprpfModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAprAprpfModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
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

	private int aprAprpfModelDataScrollerPage = 1;
    
    public int getAprAprpfModelDataScrollerPage() {
    	return aprAprpfModelDataScrollerPage;
    }
    
    public void setAprAprpfModelDataScrollerPage(int page) {
    	this.aprAprpfModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void aprAprpfModelDataClearSelectedPage() {
    	aprAprpfModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the AprAprpfModelDataScroller to the last page.
     */
    public void setAprAprpfModelDataScrollerToLastPage()
    {
    	getAprAprpfModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for aprAprpfModel table.
	 */
	protected SortHelper aprAprpfModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AprAprpfModel table.
	 * @return the SortHelper object for the AprAprpfModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAprAprpfModelSorter() {
		return aprAprpfModelSorter;
	}
	
    /**
	 * Data model for aprAprpfModel table.
	 */
	protected List aprAprpfModelTableModel = null;

    /**
	 * Returns the data model for the aprAprpfModel table.
	 * @return the data model for the aprAprpfModel table.
	 */
	public List getAprAprpfModelTableModel()
	{	
		List valuesBO = getAprAprpfModel();

		// Build a new list so sorting doesn't affect business object.
		aprAprpfModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			aprAprpfModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		aprAprpfModelSorter.sort(aprAprpfModelTableModel);

		return aprAprpfModelTableModel;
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