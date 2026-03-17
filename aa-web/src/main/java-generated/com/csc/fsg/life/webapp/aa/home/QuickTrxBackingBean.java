package com.csc.fsg.life.webapp.aa.home;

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




/**
 * Basic backing bean for the QuickTrx event.
 */
@SuppressWarnings("unused")
public class QuickTrxBackingBean 
    extends AaBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "QuickTrx";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "";
	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property selectRow. */
	protected String selectRow;

	
	/** Presentation only field for property companyCode. */
	protected String companyCode;

	
	/** Presentation only field for property policyNumber. */
	protected String policyNumber;

	
	/** Presentation only field for property payments. */
	protected boolean payments;

	
	/** Presentation only field for property advances. */
	protected boolean advances;

	
	/** Presentation only field for property duration. */
	protected Long duration;

	
	/** Presentation only field for property trxCode. */
	protected String trxCode;

	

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
		trxCode = SelectHelper.getDefaultValue(getUserContext(), "AAAdvTrx");
		setInitialized(true);	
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
	 * Returns the Payments presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Payments presentation only field.
	 * @see #setPayments
	 */
	public boolean getPayments()
	{
		return payments;
	}
		
	/**
	 * Sets the Payments presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Payments presentation only field.
	 * @see #getPayments
	 */
	public void setPayments(boolean value) {
		payments = value;
	}

	/**
	 * Returns the Advances presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Advances presentation only field.
	 * @see #setAdvances
	 */
	public boolean getAdvances()
	{
		return advances;
	}
		
	/**
	 * Sets the Advances presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Advances presentation only field.
	 * @see #getAdvances
	 */
	public void setAdvances(boolean value) {
		advances = value;
	}

	/**
	 * Returns the Duration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Duration presentation only field.
	 * @see #setDuration
	 */
	public Long getDuration()
	{
		return duration;
	}
		
	/**
	 * Sets the Duration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Duration presentation only field.
	 * @see #getDuration
	 */
	public void setDuration(Long value) {
		duration = value;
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
	 * Build list of choices for trxCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTrxCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AAAdvTrx");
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