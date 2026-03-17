package com.csc.fsg.life.webapp.bw.planextractmanagement;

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
import com.csc.fsg.life.webapp.bw.common.*;

// business objects
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractTiming;




/**
 * Basic backing bean for the ExtractTiming event.
 */
@SuppressWarnings("unused")
public class ExtractTimingBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ExtractTiming";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** PlanExtractTiming Business Object. */
	protected PlanExtractTiming planExtractTiming;
	
	/** Presentation only field for property groupId. */
	protected String groupId;

	
	/** Presentation only field for property effectiveDate. */
	protected String effectiveDate;

	
	/** Presentation only field for property nextEffDate. */
	protected Date nextEffDate;

	
	/** Presentation only field for property batchInd. */
	protected String batchInd;

	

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
		
		planExtractTiming = (PlanExtractTiming)initObject(planExtractTiming, PlanExtractTiming.class);

		setInitialized(true);	
	}


	/**
	 * Returns the PlanExtractTiming business object.
	 * @return the PlanExtractTiming business object.
	 * @see #setPlanExtractTiming
	 */
	public PlanExtractTiming getPlanExtractTiming() {
		return planExtractTiming;
	}
	
	/**
	 * Sets the PlanExtractTiming business object.
	 * @param planExtractTiming the new value for the PlanExtractTiming business object.
	 * @see #getPlanExtractTiming
	 */
	public void setPlanExtractTiming(PlanExtractTiming planExtractTiming) {
		this.planExtractTiming = planExtractTiming;
	}

	/**
	 * Returns the GroupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GroupId presentation only field.
	 * @see #setGroupId
	 */
	public String getGroupId()
	{
		return groupId;
	}
		
	/**
	 * Sets the GroupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GroupId presentation only field.
	 * @see #getGroupId
	 */
	public void setGroupId(String value) {
		groupId = value;
	}

	/**
	 * Returns the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffectiveDate presentation only field.
	 * @see #setEffectiveDate
	 */
	public String getEffectiveDate()
	{
		return effectiveDate;
	}
		
	/**
	 * Sets the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffectiveDate presentation only field.
	 * @see #getEffectiveDate
	 */
	public void setEffectiveDate(String value) {
		effectiveDate = value;
	}

	/**
	 * Returns the NextEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NextEffDate presentation only field.
	 * @see #setNextEffDate
	 */
	public Date getNextEffDate()
	{
		return nextEffDate;
	}
		
	/**
	 * Sets the NextEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NextEffDate presentation only field.
	 * @see #getNextEffDate
	 */
	public void setNextEffDate(Date value) {
		nextEffDate = value;
	}

	/**
	 * Returns the BatchInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BatchInd presentation only field.
	 * @see #setBatchInd
	 */
	public String getBatchInd()
	{
		return batchInd;
	}
		
	/**
	 * Sets the BatchInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BatchInd presentation only field.
	 * @see #getBatchInd
	 */
	public void setBatchInd(String value) {
		batchInd = value;
	}


	/**
	 * Build list of choices for planExtractTimingPeriodTypeValue.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanExtractTimingPeriodTypeValueOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPlanExtractTiming(), "periodTypeValue", getPlanExtractTiming().getPeriodTypeValue());
	}
	/**
	 * Build list of choices for planExtractTimingFrequencyValue.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanExtractTimingFrequencyValueOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPlanExtractTiming(), "frequencyValue", getPlanExtractTiming().getFrequencyValue());
	}
	/**
	 * Build list of choices for planExtractTimingBatchInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanExtractTimingBatchIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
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