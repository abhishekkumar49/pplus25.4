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
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecords;
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecordsApayOccursData;



// business services
import com.csc.fsg.life.pplus.arch.service.PendingPayService;

/**
 * Basic backing bean for the PendingPay event.
 */
@SuppressWarnings("unused")
public class PendingPayBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PendingPay";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** ProducerPaymentRecords Business Object. */
	protected ProducerPaymentRecords producerPaymentRecords;
	
	/** ProducerPaymentRecordsApayOccursData Business Object. */
	protected ProducerPaymentRecordsApayOccursData producerPaymentRecordsApayOccursData;
	
	/** Presentation only field for property enableNextBtn. */
	protected String enableNextBtn;

	
	/** Presentation only field for property enablePrevBtn. */
	protected String enablePrevBtn;

	
	/** Presentation only field for property searchType. */
	protected String searchType;

	
	/** Presentation only field for property dateSearchType. */
	protected String dateSearchType;

	
	/** Presentation only field for property lowLevelSearchType. */
	protected String lowLevelSearchType;

	
	/** Presentation only field for property eventList. */
	protected String eventList;

	
	/** Presentation only field for property account. */
	protected SelectItem account;

	
	/** Presentation only field for property startDate. */
	protected Date startDate;

	
	/** Presentation only field for property endDate. */
	protected Date endDate;

	
	/** Presentation only field for property nextSchDate. */
	protected Date nextSchDate;

	
	/** Presentation only field for property agntPriAcctBal. */
	protected Double agntPriAcctBal;

	
	/** Presentation only field for property netPendPayBal. */
	protected Double netPendPayBal;

	
	/** Presentation only field for property dtccAccBal. */
	protected Double dtccAccBal;

	
	/** Presentation only field for property transId. */
	protected String transId;

	
	/** Presentation only field for property eventId. */
	protected String eventId;

	
	/** Presentation only field for property advanceBasis. */
	protected String advanceBasis;

	
	/** Presentation only field for property basisPoints. */
	protected String basisPoints;

	
	/** Presentation only field for property surrenderedPremium. */
	protected String surrenderedPremium;

	
	/** Presentation only field for property chargebackRate. */
	protected String chargebackRate;

	
	/** Presentation only field for property surrenderedCommission. */
	protected String surrenderedCommission;

	
	/** Presentation only field for property prevSupId. */
	protected String prevSupId;

	
	/** Presentation only field for property newSupId. */
	protected String newSupId;

	
	/** Presentation only field for property prevInfo. */
	protected String prevInfo;

	
	/** Presentation only field for property newInfo. */
	protected String newInfo;

	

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
		
		producerPaymentRecords = (ProducerPaymentRecords)initObject(producerPaymentRecords, ProducerPaymentRecords.class);
		producerPaymentRecordsApayOccursData = (ProducerPaymentRecordsApayOccursData)initObject(producerPaymentRecordsApayOccursData, ProducerPaymentRecordsApayOccursData.class);

		
		// Presentation only default values
		searchType = SelectHelper.getDefaultValue(getUserContext(), "SearchOptionsPendingPay");
		dateSearchType = SelectHelper.getDefaultValue(getUserContext(), "PendingPaySearchDateOptions");
		lowLevelSearchType = SelectHelper.getDefaultValue(getUserContext(), "SearchOptionsLowLevelPendingPay");
		eventList = SelectHelper.getDefaultValue(getUserContext(), "TransID");
		transId = SelectHelper.getDefaultValue(getUserContext(), "TransID");
		setInitialized(true);	
	}

	/**
	 * Gets the PendingPayService business service.
	 * @return The service.
	 */
	public PendingPayService getPendingPayService() {
		return (PendingPayService)getService("pendingPayService");
	}

	/**
	 * Returns the ProducerPaymentRecords business object.
	 * @return the ProducerPaymentRecords business object.
	 * @see #setProducerPaymentRecords
	 */
	public ProducerPaymentRecords getProducerPaymentRecords() {
		return producerPaymentRecords;
	}
	
	/**
	 * Sets the ProducerPaymentRecords business object.
	 * @param producerPaymentRecords the new value for the ProducerPaymentRecords business object.
	 * @see #getProducerPaymentRecords
	 */
	public void setProducerPaymentRecords(ProducerPaymentRecords producerPaymentRecords) {
		this.producerPaymentRecords = producerPaymentRecords;
	}

	/**
	 * Returns the ProducerPaymentRecordsApayOccursData business object.
	 * @return the ProducerPaymentRecordsApayOccursData business object.
	 * @see #setProducerPaymentRecordsApayOccursData
	 */
	public ProducerPaymentRecordsApayOccursData getProducerPaymentRecordsApayOccursData() {
		return producerPaymentRecordsApayOccursData;
	}
	
	/**
	 * Sets the ProducerPaymentRecordsApayOccursData business object.
	 * @param producerPaymentRecordsApayOccursData the new value for the ProducerPaymentRecordsApayOccursData business object.
	 * @see #getProducerPaymentRecordsApayOccursData
	 */
	public void setProducerPaymentRecordsApayOccursData(ProducerPaymentRecordsApayOccursData producerPaymentRecordsApayOccursData) {
		this.producerPaymentRecordsApayOccursData = producerPaymentRecordsApayOccursData;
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
	 * Returns the DateSearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DateSearchType presentation only field.
	 * @see #setDateSearchType
	 */
	public String getDateSearchType()
	{
		return dateSearchType;
	}
		
	/**
	 * Sets the DateSearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DateSearchType presentation only field.
	 * @see #getDateSearchType
	 */
	public void setDateSearchType(String value) {
		dateSearchType = value;
	}

	/**
	 * Returns the LowLevelSearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LowLevelSearchType presentation only field.
	 * @see #setLowLevelSearchType
	 */
	public String getLowLevelSearchType()
	{
		return lowLevelSearchType;
	}
		
	/**
	 * Sets the LowLevelSearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LowLevelSearchType presentation only field.
	 * @see #getLowLevelSearchType
	 */
	public void setLowLevelSearchType(String value) {
		lowLevelSearchType = value;
	}

	/**
	 * Returns the EventList presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EventList presentation only field.
	 * @see #setEventList
	 */
	public String getEventList()
	{
		return eventList;
	}
		
	/**
	 * Sets the EventList presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EventList presentation only field.
	 * @see #getEventList
	 */
	public void setEventList(String value) {
		eventList = value;
	}

	/**
	 * Returns the Account presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Account presentation only field.
	 * @see #setAccount
	 */
	public SelectItem getAccount()
	{
		return account;
	}
		
	/**
	 * Sets the Account presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Account presentation only field.
	 * @see #getAccount
	 */
	public void setAccount(SelectItem value) {
		account = value;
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
	 * Returns the NextSchDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NextSchDate presentation only field.
	 * @see #setNextSchDate
	 */
	public Date getNextSchDate()
	{
		return nextSchDate;
	}
		
	/**
	 * Sets the NextSchDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NextSchDate presentation only field.
	 * @see #getNextSchDate
	 */
	public void setNextSchDate(Date value) {
		nextSchDate = value;
	}

	/**
	 * Returns the AgntPriAcctBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgntPriAcctBal presentation only field.
	 * @see #setAgntPriAcctBal
	 */
	public Double getAgntPriAcctBal()
	{
		return agntPriAcctBal;
	}
		
	/**
	 * Sets the AgntPriAcctBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgntPriAcctBal presentation only field.
	 * @see #getAgntPriAcctBal
	 */
	public void setAgntPriAcctBal(Double value) {
		agntPriAcctBal = value;
	}

	/**
	 * Returns the NetPendPayBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NetPendPayBal presentation only field.
	 * @see #setNetPendPayBal
	 */
	public Double getNetPendPayBal()
	{
		return netPendPayBal;
	}
		
	/**
	 * Sets the NetPendPayBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NetPendPayBal presentation only field.
	 * @see #getNetPendPayBal
	 */
	public void setNetPendPayBal(Double value) {
		netPendPayBal = value;
	}

	/**
	 * Returns the DtccAccBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DtccAccBal presentation only field.
	 * @see #setDtccAccBal
	 */
	public Double getDtccAccBal()
	{
		return dtccAccBal;
	}
		
	/**
	 * Sets the DtccAccBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DtccAccBal presentation only field.
	 * @see #getDtccAccBal
	 */
	public void setDtccAccBal(Double value) {
		dtccAccBal = value;
	}

	/**
	 * Returns the TransId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransId presentation only field.
	 * @see #setTransId
	 */
	public String getTransId()
	{
		return transId;
	}
		
	/**
	 * Sets the TransId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransId presentation only field.
	 * @see #getTransId
	 */
	public void setTransId(String value) {
		transId = value;
	}

	/**
	 * Returns the EventId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EventId presentation only field.
	 * @see #setEventId
	 */
	public String getEventId()
	{
		return eventId;
	}
		
	/**
	 * Sets the EventId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EventId presentation only field.
	 * @see #getEventId
	 */
	public void setEventId(String value) {
		eventId = value;
	}

	/**
	 * Returns the AdvanceBasis presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvanceBasis presentation only field.
	 * @see #setAdvanceBasis
	 */
	public String getAdvanceBasis()
	{
		return advanceBasis;
	}
		
	/**
	 * Sets the AdvanceBasis presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvanceBasis presentation only field.
	 * @see #getAdvanceBasis
	 */
	public void setAdvanceBasis(String value) {
		advanceBasis = value;
	}

	/**
	 * Returns the BasisPoints presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BasisPoints presentation only field.
	 * @see #setBasisPoints
	 */
	public String getBasisPoints()
	{
		return basisPoints;
	}
		
	/**
	 * Sets the BasisPoints presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BasisPoints presentation only field.
	 * @see #getBasisPoints
	 */
	public void setBasisPoints(String value) {
		basisPoints = value;
	}

	/**
	 * Returns the SurrenderedPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SurrenderedPremium presentation only field.
	 * @see #setSurrenderedPremium
	 */
	public String getSurrenderedPremium()
	{
		return surrenderedPremium;
	}
		
	/**
	 * Sets the SurrenderedPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SurrenderedPremium presentation only field.
	 * @see #getSurrenderedPremium
	 */
	public void setSurrenderedPremium(String value) {
		surrenderedPremium = value;
	}

	/**
	 * Returns the ChargebackRate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ChargebackRate presentation only field.
	 * @see #setChargebackRate
	 */
	public String getChargebackRate()
	{
		return chargebackRate;
	}
		
	/**
	 * Sets the ChargebackRate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ChargebackRate presentation only field.
	 * @see #getChargebackRate
	 */
	public void setChargebackRate(String value) {
		chargebackRate = value;
	}

	/**
	 * Returns the SurrenderedCommission presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SurrenderedCommission presentation only field.
	 * @see #setSurrenderedCommission
	 */
	public String getSurrenderedCommission()
	{
		return surrenderedCommission;
	}
		
	/**
	 * Sets the SurrenderedCommission presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SurrenderedCommission presentation only field.
	 * @see #getSurrenderedCommission
	 */
	public void setSurrenderedCommission(String value) {
		surrenderedCommission = value;
	}

	/**
	 * Returns the PrevSupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PrevSupId presentation only field.
	 * @see #setPrevSupId
	 */
	public String getPrevSupId()
	{
		return prevSupId;
	}
		
	/**
	 * Sets the PrevSupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PrevSupId presentation only field.
	 * @see #getPrevSupId
	 */
	public void setPrevSupId(String value) {
		prevSupId = value;
	}

	/**
	 * Returns the NewSupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewSupId presentation only field.
	 * @see #setNewSupId
	 */
	public String getNewSupId()
	{
		return newSupId;
	}
		
	/**
	 * Sets the NewSupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewSupId presentation only field.
	 * @see #getNewSupId
	 */
	public void setNewSupId(String value) {
		newSupId = value;
	}

	/**
	 * Returns the PrevInfo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PrevInfo presentation only field.
	 * @see #setPrevInfo
	 */
	public String getPrevInfo()
	{
		return prevInfo;
	}
		
	/**
	 * Sets the PrevInfo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PrevInfo presentation only field.
	 * @see #getPrevInfo
	 */
	public void setPrevInfo(String value) {
		prevInfo = value;
	}

	/**
	 * Returns the NewInfo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewInfo presentation only field.
	 * @see #setNewInfo
	 */
	public String getNewInfo()
	{
		return newInfo;
	}
		
	/**
	 * Sets the NewInfo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewInfo presentation only field.
	 * @see #getNewInfo
	 */
	public void setNewInfo(String value) {
		newInfo = value;
	}



    /**
	 * Returns the JSF UI component for the ProducerPaymentRecordsApayOccursData table.
	 * @return the JSF UI component for the ProducerPaymentRecordsApayOccursData table.
	 */
	public CustomHtmlDataTable getProducerPaymentRecordsApayOccursDataTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ProducerPaymentRecordsApayOccursData"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getProducerPaymentRecordsApayOccursDataColumnClasses()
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
	 * Selected rows for producerPaymentRecordsApayOccursData table.
	 */
	private String producerPaymentRecordsApayOccursDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProducerPaymentRecordsApayOccursData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProducerPaymentRecordsApayOccursDataSelectedRows
	 */
		public String getProducerPaymentRecordsApayOccursDataSelectedRows() {
		return producerPaymentRecordsApayOccursDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void producerPaymentRecordsApayOccursDataClearSelectedRows(ActionEvent e) {
		//producerPaymentRecordsApayOccursDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProducerPaymentRecordsApayOccursData table. 
	 * @param value the new selected rows.
	 * @see #getProducerPaymentRecordsApayOccursDataSelectedRows
	 */
	public void setProducerPaymentRecordsApayOccursDataSelectedRows(String value) {
		producerPaymentRecordsApayOccursDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table producerPaymentRecordsApayOccursData.
	 * @return the selected object from table producerPaymentRecordsApayOccursData.
	 */
	protected ProducerPaymentRecordsApayOccursData getProducerPaymentRecordsApayOccursDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProducerPaymentRecordsApayOccursDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProducerPaymentRecordsApayOccursData) producerPaymentRecordsApayOccursDataTableModel.get(Integer.parseInt(rowIndex));
	}

	private int producerPaymentRecordsApayOccursDataDataScrollerPage = 1;
    
    public int getProducerPaymentRecordsApayOccursDataDataScrollerPage() {
    	return producerPaymentRecordsApayOccursDataDataScrollerPage;
    }
    
    public void setProducerPaymentRecordsApayOccursDataDataScrollerPage(int page) {
    	this.producerPaymentRecordsApayOccursDataDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void producerPaymentRecordsApayOccursDataDataClearSelectedPage() {
    	producerPaymentRecordsApayOccursDataDataScrollerPage = 1;
    }
    
    /**
     *	Set the ProducerPaymentRecordsApayOccursDataDataScroller to the last page.
     */
    public void setProducerPaymentRecordsApayOccursDataDataScrollerToLastPage()
    {
    	getProducerPaymentRecordsApayOccursDataTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportProducerPaymentRecordsApayOccursDataData()
	{
		return "";
	}



	
	/**
	 * Sorter for producerPaymentRecordsApayOccursData table.
	 */
	protected SortHelper producerPaymentRecordsApayOccursDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProducerPaymentRecordsApayOccursData table.
	 * @return the SortHelper object for the ProducerPaymentRecordsApayOccursData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProducerPaymentRecordsApayOccursDataSorter() {
		return producerPaymentRecordsApayOccursDataSorter;
	}
	
    /**
	 * Data model for producerPaymentRecordsApayOccursData table.
	 */
	protected List producerPaymentRecordsApayOccursDataTableModel = null;

    /**
	 * Returns the data model for the producerPaymentRecordsApayOccursData table.
	 * @return the data model for the producerPaymentRecordsApayOccursData table.
	 */
	public List getProducerPaymentRecordsApayOccursDataTableModel()
	{	
		List valuesBO = getProducerPaymentRecords().getProducerPaymentRecordsApayOccursData();

		// Build a new list so sorting doesn't affect business object.
		producerPaymentRecordsApayOccursDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			producerPaymentRecordsApayOccursDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		producerPaymentRecordsApayOccursDataSorter.sort(producerPaymentRecordsApayOccursDataTableModel);

		return producerPaymentRecordsApayOccursDataTableModel;
	}
	

	/**
	 * Build list of choices for searchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "SearchOptionsPendingPay");
	}
	/**
	 * Build list of choices for dateSearchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDateSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PendingPaySearchDateOptions");
	}
	/**
	 * Build list of choices for lowLevelSearchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLowLevelSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "SearchOptionsLowLevelPendingPay");
	}
	/**
	 * Build list of choices for eventList.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEventListOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TransID");
	}
	/**
	 * Build list of choices for transId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTransIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TransID");
	}
	/**
	 * Get a list of suggestions for account.
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * the actual data.
	 *
	 * @param partialInput
	 *        The partial input accumulated in the text control associated with 
	 *        the suggestion box, from which this method call is originating.
	 *
	 * @return The list of items used to populate the suggestion box
	 *         associated with account.   
	 */
	public List<SelectItem> getAccountSuggestions(String partialInput) {
		return new ArrayList<SelectItem>();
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