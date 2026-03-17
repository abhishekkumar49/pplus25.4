package com.csc.fsg.life.webapp.pplus.portal.general;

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
import com.csc.fsg.life.webapp.pplus.portal.common.*;

// business objects




/**
 * Basic backing bean for the ProducerSummary event.
 */
@SuppressWarnings("unused")
public class ProducerSummaryBackingBean 
    extends PPlusPortalBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerSummary";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** Presentation only field for property ytdEarnings. */
	protected Double ytdEarnings;

	
	/** Presentation only field for property priorYearEarnings. */
	protected Double priorYearEarnings;

	
	/** Presentation only field for property primaryAccountBalance. */
	protected Double primaryAccountBalance;

	
	/** Presentation only field for property dtccAccountBalance. */
	protected Double dtccAccountBalance;

	
	/** Presentation only field for property pendingAdjustments. */
	protected Double pendingAdjustments;

	
	/** Presentation only field for property pendingPayBalance. */
	protected Double pendingPayBalance;

	
	/** Presentation only field for property outstandingAdvanceBalance. */
	protected Double outstandingAdvanceBalance;

	
	/** Presentation only field for property deferredAccountBalance. */
	protected Double deferredAccountBalance;

	
	/** Presentation only field for property deficitAcct1Balance. */
	protected Double deficitAcct1Balance;

	
	/** Presentation only field for property deficitAcct2Balance. */
	protected Double deficitAcct2Balance;

	
	/** Presentation only field for property deficitBalanceDate. */
	protected Date deficitBalanceDate;

	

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
	 * Returns the YtdEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the YtdEarnings presentation only field.
	 * @see #setYtdEarnings
	 */
	public Double getYtdEarnings()
	{
		return ytdEarnings;
	}
		
	/**
	 * Sets the YtdEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the YtdEarnings presentation only field.
	 * @see #getYtdEarnings
	 */
	public void setYtdEarnings(Double value) {
		ytdEarnings = value;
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
	 * Returns the PrimaryAccountBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PrimaryAccountBalance presentation only field.
	 * @see #setPrimaryAccountBalance
	 */
	public Double getPrimaryAccountBalance()
	{
		return primaryAccountBalance;
	}
		
	/**
	 * Sets the PrimaryAccountBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PrimaryAccountBalance presentation only field.
	 * @see #getPrimaryAccountBalance
	 */
	public void setPrimaryAccountBalance(Double value) {
		primaryAccountBalance = value;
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
	 * Returns the DeficitAcct1Balance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeficitAcct1Balance presentation only field.
	 * @see #setDeficitAcct1Balance
	 */
	public Double getDeficitAcct1Balance()
	{
		return deficitAcct1Balance;
	}
		
	/**
	 * Sets the DeficitAcct1Balance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeficitAcct1Balance presentation only field.
	 * @see #getDeficitAcct1Balance
	 */
	public void setDeficitAcct1Balance(Double value) {
		deficitAcct1Balance = value;
	}

	/**
	 * Returns the DeficitAcct2Balance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeficitAcct2Balance presentation only field.
	 * @see #setDeficitAcct2Balance
	 */
	public Double getDeficitAcct2Balance()
	{
		return deficitAcct2Balance;
	}
		
	/**
	 * Sets the DeficitAcct2Balance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeficitAcct2Balance presentation only field.
	 * @see #getDeficitAcct2Balance
	 */
	public void setDeficitAcct2Balance(Double value) {
		deficitAcct2Balance = value;
	}

	/**
	 * Returns the DeficitBalanceDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeficitBalanceDate presentation only field.
	 * @see #setDeficitBalanceDate
	 */
	public Date getDeficitBalanceDate()
	{
		return deficitBalanceDate;
	}
		
	/**
	 * Sets the DeficitBalanceDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeficitBalanceDate presentation only field.
	 * @see #getDeficitBalanceDate
	 */
	public void setDeficitBalanceDate(Date value) {
		deficitBalanceDate = value;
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