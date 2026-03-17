package com.csc.fsg.life.webapp.pplus.portal.financials;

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
 * Basic backing bean for the PayOnDemand event.
 */
@SuppressWarnings("unused")
public class PayOnDemandBackingBean 
    extends PPlusPortalBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PayOnDemand";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** Presentation only field for property disableAll. */
	protected String disableAll;

	
	/** Presentation only field for property currentGrossComp. */
	protected Double currentGrossComp;

	
	/** Presentation only field for property outstandingPodAmt. */
	protected Double outstandingPodAmt;

	
	/** Presentation only field for property deductions. */
	protected Double deductions;

	
	/** Presentation only field for property deferredCompensation. */
	protected Double deferredCompensation;

	
	/** Presentation only field for property deficitAcctTerms. */
	protected Double deficitAcctTerms;

	
	/** Presentation only field for property assignmentsAmt. */
	protected Double assignmentsAmt;

	
	/** Presentation only field for property pendGrossComp. */
	protected Double pendGrossComp;

	
	/** Presentation only field for property podPctAllowed. */
	protected Double podPctAllowed;

	
	/** Presentation only field for property netPodAvail. */
	protected Double netPodAvail;

	
	/** Presentation only field for property podRequest. */
	protected Double podRequest;

	
	/** Presentation only field for property percentageAllowed. */
	protected Double percentageAllowed;

	
	/** Presentation only field for property minimumPodAmt. */
	protected Double minimumPodAmt;

	
	/** Presentation only field for property maximumPodAmt. */
	protected Double maximumPodAmt;

	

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
	 * Returns the CurrentGrossComp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CurrentGrossComp presentation only field.
	 * @see #setCurrentGrossComp
	 */
	public Double getCurrentGrossComp()
	{
		return currentGrossComp;
	}
		
	/**
	 * Sets the CurrentGrossComp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CurrentGrossComp presentation only field.
	 * @see #getCurrentGrossComp
	 */
	public void setCurrentGrossComp(Double value) {
		currentGrossComp = value;
	}

	/**
	 * Returns the OutstandingPodAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OutstandingPodAmt presentation only field.
	 * @see #setOutstandingPodAmt
	 */
	public Double getOutstandingPodAmt()
	{
		return outstandingPodAmt;
	}
		
	/**
	 * Sets the OutstandingPodAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OutstandingPodAmt presentation only field.
	 * @see #getOutstandingPodAmt
	 */
	public void setOutstandingPodAmt(Double value) {
		outstandingPodAmt = value;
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
	 * Returns the AssignmentsAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AssignmentsAmt presentation only field.
	 * @see #setAssignmentsAmt
	 */
	public Double getAssignmentsAmt()
	{
		return assignmentsAmt;
	}
		
	/**
	 * Sets the AssignmentsAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AssignmentsAmt presentation only field.
	 * @see #getAssignmentsAmt
	 */
	public void setAssignmentsAmt(Double value) {
		assignmentsAmt = value;
	}

	/**
	 * Returns the PendGrossComp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PendGrossComp presentation only field.
	 * @see #setPendGrossComp
	 */
	public Double getPendGrossComp()
	{
		return pendGrossComp;
	}
		
	/**
	 * Sets the PendGrossComp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PendGrossComp presentation only field.
	 * @see #getPendGrossComp
	 */
	public void setPendGrossComp(Double value) {
		pendGrossComp = value;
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
	 * Returns the NetPodAvail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NetPodAvail presentation only field.
	 * @see #setNetPodAvail
	 */
	public Double getNetPodAvail()
	{
		return netPodAvail;
	}
		
	/**
	 * Sets the NetPodAvail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NetPodAvail presentation only field.
	 * @see #getNetPodAvail
	 */
	public void setNetPodAvail(Double value) {
		netPodAvail = value;
	}

	/**
	 * Returns the PodRequest presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PodRequest presentation only field.
	 * @see #setPodRequest
	 */
	public Double getPodRequest()
	{
		return podRequest;
	}
		
	/**
	 * Sets the PodRequest presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PodRequest presentation only field.
	 * @see #getPodRequest
	 */
	public void setPodRequest(Double value) {
		podRequest = value;
	}

	/**
	 * Returns the PercentageAllowed presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PercentageAllowed presentation only field.
	 * @see #setPercentageAllowed
	 */
	public Double getPercentageAllowed()
	{
		return percentageAllowed;
	}
		
	/**
	 * Sets the PercentageAllowed presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PercentageAllowed presentation only field.
	 * @see #getPercentageAllowed
	 */
	public void setPercentageAllowed(Double value) {
		percentageAllowed = value;
	}

	/**
	 * Returns the MinimumPodAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MinimumPodAmt presentation only field.
	 * @see #setMinimumPodAmt
	 */
	public Double getMinimumPodAmt()
	{
		return minimumPodAmt;
	}
		
	/**
	 * Sets the MinimumPodAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MinimumPodAmt presentation only field.
	 * @see #getMinimumPodAmt
	 */
	public void setMinimumPodAmt(Double value) {
		minimumPodAmt = value;
	}

	/**
	 * Returns the MaximumPodAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MaximumPodAmt presentation only field.
	 * @see #setMaximumPodAmt
	 */
	public Double getMaximumPodAmt()
	{
		return maximumPodAmt;
	}
		
	/**
	 * Sets the MaximumPodAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MaximumPodAmt presentation only field.
	 * @see #getMaximumPodAmt
	 */
	public void setMaximumPodAmt(Double value) {
		maximumPodAmt = value;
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