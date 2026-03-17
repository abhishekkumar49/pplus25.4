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



// business services
import com.csc.fsg.life.aa.arch.service.VolumeReplicationProcessService;

/**
 * Basic backing bean for the VolumeReplicationProcess event.
 */
@SuppressWarnings("unused")
public class VolumeReplicationProcessBackingBean 
    extends AaBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "VolumeReplicationProcess";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "";
	
	/** Presentation only field for property export. */
	protected String export;

	
	/** Presentation only field for property advanceRecordCount. */
	protected Long advanceRecordCount;

	
	/** Presentation only field for property abcRecordCount. */
	protected Long abcRecordCount;

	
	/** Presentation only field for property policyDeleteRecordCount. */
	protected Long policyDeleteRecordCount;

	
	/** Presentation only field for property policyAddRecordCount. */
	protected Long policyAddRecordCount;

	
	/** Presentation only field for property paymentRecordCount. */
	protected Long paymentRecordCount;

	
	/** Presentation only field for property retainedCommissionRecordCount. */
	protected Long retainedCommissionRecordCount;

	
	/** Presentation only field for property covAddRecordCount. */
	protected Long covAddRecordCount;

	
	/** Presentation only field for property coiRecordCount. */
	protected Long coiRecordCount;

	
	/** Presentation only field for property terminationRecordCount. */
	protected Long terminationRecordCount;

	
	/** Presentation only field for property policyKeyChangeRecordCount. */
	protected Long policyKeyChangeRecordCount;

	
	/** Presentation only field for property policyNumber1. */
	protected String policyNumber1;

	
	/** Presentation only field for property startingPolicyNumber1. */
	protected String startingPolicyNumber1;

	
	/** Presentation only field for property timesToReplicate1. */
	protected Long timesToReplicate1;

	
	/** Presentation only field for property policyNumber2. */
	protected String policyNumber2;

	
	/** Presentation only field for property startingPolicyNumber2. */
	protected String startingPolicyNumber2;

	
	/** Presentation only field for property timesToReplicate2. */
	protected Long timesToReplicate2;

	
	/** Presentation only field for property policyNumber3. */
	protected String policyNumber3;

	
	/** Presentation only field for property startingPolicyNumber3. */
	protected String startingPolicyNumber3;

	
	/** Presentation only field for property timesToReplicate3. */
	protected Long timesToReplicate3;

	
	/** Presentation only field for property policyNumber4. */
	protected String policyNumber4;

	
	/** Presentation only field for property startingPolicyNumber4. */
	protected String startingPolicyNumber4;

	
	/** Presentation only field for property timesToReplicate4. */
	protected Long timesToReplicate4;

	
	/** Presentation only field for property policyNumber5. */
	protected String policyNumber5;

	
	/** Presentation only field for property startingPolicyNumber5. */
	protected String startingPolicyNumber5;

	
	/** Presentation only field for property timesToReplicate5. */
	protected Long timesToReplicate5;

	
	/** Presentation only field for property policyNumber6. */
	protected String policyNumber6;

	
	/** Presentation only field for property startingPolicyNumber6. */
	protected String startingPolicyNumber6;

	
	/** Presentation only field for property timesToReplicate6. */
	protected Long timesToReplicate6;

	
	/** Presentation only field for property policyNumber7. */
	protected String policyNumber7;

	
	/** Presentation only field for property startingPolicyNumber7. */
	protected String startingPolicyNumber7;

	
	/** Presentation only field for property timesToReplicate7. */
	protected Long timesToReplicate7;

	
	/** Presentation only field for property policyNumber8. */
	protected String policyNumber8;

	
	/** Presentation only field for property startingPolicyNumber8. */
	protected String startingPolicyNumber8;

	
	/** Presentation only field for property timesToReplicate8. */
	protected Long timesToReplicate8;

	
	/** Presentation only field for property policyNumber9. */
	protected String policyNumber9;

	
	/** Presentation only field for property startingPolicyNumber9. */
	protected String startingPolicyNumber9;

	
	/** Presentation only field for property timesToReplicate9. */
	protected Long timesToReplicate9;

	
	/** Presentation only field for property policyNumber10. */
	protected String policyNumber10;

	
	/** Presentation only field for property startingPolicyNumber10. */
	protected String startingPolicyNumber10;

	
	/** Presentation only field for property timesToReplicate10. */
	protected Long timesToReplicate10;

	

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
	 * Gets the VolumeReplicationProcessService business service.
	 * @return The service.
	 */
	public VolumeReplicationProcessService getVolumeReplicationProcessService() {
		return (VolumeReplicationProcessService)getService("volumeReplicationProcessService");
	}

	/**
	 * Returns the Export presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Export presentation only field.
	 * @see #setExport
	 */
	public String getExport()
	{
		return export;
	}
		
	/**
	 * Sets the Export presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Export presentation only field.
	 * @see #getExport
	 */
	public void setExport(String value) {
		export = value;
	}

	/**
	 * Returns the AdvanceRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvanceRecordCount presentation only field.
	 * @see #setAdvanceRecordCount
	 */
	public Long getAdvanceRecordCount()
	{
		return advanceRecordCount;
	}
		
	/**
	 * Sets the AdvanceRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvanceRecordCount presentation only field.
	 * @see #getAdvanceRecordCount
	 */
	public void setAdvanceRecordCount(Long value) {
		advanceRecordCount = value;
	}

	/**
	 * Returns the AbcRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AbcRecordCount presentation only field.
	 * @see #setAbcRecordCount
	 */
	public Long getAbcRecordCount()
	{
		return abcRecordCount;
	}
		
	/**
	 * Sets the AbcRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AbcRecordCount presentation only field.
	 * @see #getAbcRecordCount
	 */
	public void setAbcRecordCount(Long value) {
		abcRecordCount = value;
	}

	/**
	 * Returns the PolicyDeleteRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyDeleteRecordCount presentation only field.
	 * @see #setPolicyDeleteRecordCount
	 */
	public Long getPolicyDeleteRecordCount()
	{
		return policyDeleteRecordCount;
	}
		
	/**
	 * Sets the PolicyDeleteRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyDeleteRecordCount presentation only field.
	 * @see #getPolicyDeleteRecordCount
	 */
	public void setPolicyDeleteRecordCount(Long value) {
		policyDeleteRecordCount = value;
	}

	/**
	 * Returns the PolicyAddRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyAddRecordCount presentation only field.
	 * @see #setPolicyAddRecordCount
	 */
	public Long getPolicyAddRecordCount()
	{
		return policyAddRecordCount;
	}
		
	/**
	 * Sets the PolicyAddRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyAddRecordCount presentation only field.
	 * @see #getPolicyAddRecordCount
	 */
	public void setPolicyAddRecordCount(Long value) {
		policyAddRecordCount = value;
	}

	/**
	 * Returns the PaymentRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PaymentRecordCount presentation only field.
	 * @see #setPaymentRecordCount
	 */
	public Long getPaymentRecordCount()
	{
		return paymentRecordCount;
	}
		
	/**
	 * Sets the PaymentRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PaymentRecordCount presentation only field.
	 * @see #getPaymentRecordCount
	 */
	public void setPaymentRecordCount(Long value) {
		paymentRecordCount = value;
	}

	/**
	 * Returns the RetainedCommissionRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RetainedCommissionRecordCount presentation only field.
	 * @see #setRetainedCommissionRecordCount
	 */
	public Long getRetainedCommissionRecordCount()
	{
		return retainedCommissionRecordCount;
	}
		
	/**
	 * Sets the RetainedCommissionRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RetainedCommissionRecordCount presentation only field.
	 * @see #getRetainedCommissionRecordCount
	 */
	public void setRetainedCommissionRecordCount(Long value) {
		retainedCommissionRecordCount = value;
	}

	/**
	 * Returns the CovAddRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CovAddRecordCount presentation only field.
	 * @see #setCovAddRecordCount
	 */
	public Long getCovAddRecordCount()
	{
		return covAddRecordCount;
	}
		
	/**
	 * Sets the CovAddRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CovAddRecordCount presentation only field.
	 * @see #getCovAddRecordCount
	 */
	public void setCovAddRecordCount(Long value) {
		covAddRecordCount = value;
	}

	/**
	 * Returns the CoiRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CoiRecordCount presentation only field.
	 * @see #setCoiRecordCount
	 */
	public Long getCoiRecordCount()
	{
		return coiRecordCount;
	}
		
	/**
	 * Sets the CoiRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CoiRecordCount presentation only field.
	 * @see #getCoiRecordCount
	 */
	public void setCoiRecordCount(Long value) {
		coiRecordCount = value;
	}

	/**
	 * Returns the TerminationRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TerminationRecordCount presentation only field.
	 * @see #setTerminationRecordCount
	 */
	public Long getTerminationRecordCount()
	{
		return terminationRecordCount;
	}
		
	/**
	 * Sets the TerminationRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TerminationRecordCount presentation only field.
	 * @see #getTerminationRecordCount
	 */
	public void setTerminationRecordCount(Long value) {
		terminationRecordCount = value;
	}

	/**
	 * Returns the PolicyKeyChangeRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyKeyChangeRecordCount presentation only field.
	 * @see #setPolicyKeyChangeRecordCount
	 */
	public Long getPolicyKeyChangeRecordCount()
	{
		return policyKeyChangeRecordCount;
	}
		
	/**
	 * Sets the PolicyKeyChangeRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyKeyChangeRecordCount presentation only field.
	 * @see #getPolicyKeyChangeRecordCount
	 */
	public void setPolicyKeyChangeRecordCount(Long value) {
		policyKeyChangeRecordCount = value;
	}

	/**
	 * Returns the PolicyNumber1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyNumber1 presentation only field.
	 * @see #setPolicyNumber1
	 */
	public String getPolicyNumber1()
	{
		return policyNumber1;
	}
		
	/**
	 * Sets the PolicyNumber1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyNumber1 presentation only field.
	 * @see #getPolicyNumber1
	 */
	public void setPolicyNumber1(String value) {
		policyNumber1 = value;
	}

	/**
	 * Returns the StartingPolicyNumber1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StartingPolicyNumber1 presentation only field.
	 * @see #setStartingPolicyNumber1
	 */
	public String getStartingPolicyNumber1()
	{
		return startingPolicyNumber1;
	}
		
	/**
	 * Sets the StartingPolicyNumber1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StartingPolicyNumber1 presentation only field.
	 * @see #getStartingPolicyNumber1
	 */
	public void setStartingPolicyNumber1(String value) {
		startingPolicyNumber1 = value;
	}

	/**
	 * Returns the TimesToReplicate1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TimesToReplicate1 presentation only field.
	 * @see #setTimesToReplicate1
	 */
	public Long getTimesToReplicate1()
	{
		return timesToReplicate1;
	}
		
	/**
	 * Sets the TimesToReplicate1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TimesToReplicate1 presentation only field.
	 * @see #getTimesToReplicate1
	 */
	public void setTimesToReplicate1(Long value) {
		timesToReplicate1 = value;
	}

	/**
	 * Returns the PolicyNumber2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyNumber2 presentation only field.
	 * @see #setPolicyNumber2
	 */
	public String getPolicyNumber2()
	{
		return policyNumber2;
	}
		
	/**
	 * Sets the PolicyNumber2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyNumber2 presentation only field.
	 * @see #getPolicyNumber2
	 */
	public void setPolicyNumber2(String value) {
		policyNumber2 = value;
	}

	/**
	 * Returns the StartingPolicyNumber2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StartingPolicyNumber2 presentation only field.
	 * @see #setStartingPolicyNumber2
	 */
	public String getStartingPolicyNumber2()
	{
		return startingPolicyNumber2;
	}
		
	/**
	 * Sets the StartingPolicyNumber2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StartingPolicyNumber2 presentation only field.
	 * @see #getStartingPolicyNumber2
	 */
	public void setStartingPolicyNumber2(String value) {
		startingPolicyNumber2 = value;
	}

	/**
	 * Returns the TimesToReplicate2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TimesToReplicate2 presentation only field.
	 * @see #setTimesToReplicate2
	 */
	public Long getTimesToReplicate2()
	{
		return timesToReplicate2;
	}
		
	/**
	 * Sets the TimesToReplicate2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TimesToReplicate2 presentation only field.
	 * @see #getTimesToReplicate2
	 */
	public void setTimesToReplicate2(Long value) {
		timesToReplicate2 = value;
	}

	/**
	 * Returns the PolicyNumber3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyNumber3 presentation only field.
	 * @see #setPolicyNumber3
	 */
	public String getPolicyNumber3()
	{
		return policyNumber3;
	}
		
	/**
	 * Sets the PolicyNumber3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyNumber3 presentation only field.
	 * @see #getPolicyNumber3
	 */
	public void setPolicyNumber3(String value) {
		policyNumber3 = value;
	}

	/**
	 * Returns the StartingPolicyNumber3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StartingPolicyNumber3 presentation only field.
	 * @see #setStartingPolicyNumber3
	 */
	public String getStartingPolicyNumber3()
	{
		return startingPolicyNumber3;
	}
		
	/**
	 * Sets the StartingPolicyNumber3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StartingPolicyNumber3 presentation only field.
	 * @see #getStartingPolicyNumber3
	 */
	public void setStartingPolicyNumber3(String value) {
		startingPolicyNumber3 = value;
	}

	/**
	 * Returns the TimesToReplicate3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TimesToReplicate3 presentation only field.
	 * @see #setTimesToReplicate3
	 */
	public Long getTimesToReplicate3()
	{
		return timesToReplicate3;
	}
		
	/**
	 * Sets the TimesToReplicate3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TimesToReplicate3 presentation only field.
	 * @see #getTimesToReplicate3
	 */
	public void setTimesToReplicate3(Long value) {
		timesToReplicate3 = value;
	}

	/**
	 * Returns the PolicyNumber4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyNumber4 presentation only field.
	 * @see #setPolicyNumber4
	 */
	public String getPolicyNumber4()
	{
		return policyNumber4;
	}
		
	/**
	 * Sets the PolicyNumber4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyNumber4 presentation only field.
	 * @see #getPolicyNumber4
	 */
	public void setPolicyNumber4(String value) {
		policyNumber4 = value;
	}

	/**
	 * Returns the StartingPolicyNumber4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StartingPolicyNumber4 presentation only field.
	 * @see #setStartingPolicyNumber4
	 */
	public String getStartingPolicyNumber4()
	{
		return startingPolicyNumber4;
	}
		
	/**
	 * Sets the StartingPolicyNumber4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StartingPolicyNumber4 presentation only field.
	 * @see #getStartingPolicyNumber4
	 */
	public void setStartingPolicyNumber4(String value) {
		startingPolicyNumber4 = value;
	}

	/**
	 * Returns the TimesToReplicate4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TimesToReplicate4 presentation only field.
	 * @see #setTimesToReplicate4
	 */
	public Long getTimesToReplicate4()
	{
		return timesToReplicate4;
	}
		
	/**
	 * Sets the TimesToReplicate4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TimesToReplicate4 presentation only field.
	 * @see #getTimesToReplicate4
	 */
	public void setTimesToReplicate4(Long value) {
		timesToReplicate4 = value;
	}

	/**
	 * Returns the PolicyNumber5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyNumber5 presentation only field.
	 * @see #setPolicyNumber5
	 */
	public String getPolicyNumber5()
	{
		return policyNumber5;
	}
		
	/**
	 * Sets the PolicyNumber5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyNumber5 presentation only field.
	 * @see #getPolicyNumber5
	 */
	public void setPolicyNumber5(String value) {
		policyNumber5 = value;
	}

	/**
	 * Returns the StartingPolicyNumber5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StartingPolicyNumber5 presentation only field.
	 * @see #setStartingPolicyNumber5
	 */
	public String getStartingPolicyNumber5()
	{
		return startingPolicyNumber5;
	}
		
	/**
	 * Sets the StartingPolicyNumber5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StartingPolicyNumber5 presentation only field.
	 * @see #getStartingPolicyNumber5
	 */
	public void setStartingPolicyNumber5(String value) {
		startingPolicyNumber5 = value;
	}

	/**
	 * Returns the TimesToReplicate5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TimesToReplicate5 presentation only field.
	 * @see #setTimesToReplicate5
	 */
	public Long getTimesToReplicate5()
	{
		return timesToReplicate5;
	}
		
	/**
	 * Sets the TimesToReplicate5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TimesToReplicate5 presentation only field.
	 * @see #getTimesToReplicate5
	 */
	public void setTimesToReplicate5(Long value) {
		timesToReplicate5 = value;
	}

	/**
	 * Returns the PolicyNumber6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyNumber6 presentation only field.
	 * @see #setPolicyNumber6
	 */
	public String getPolicyNumber6()
	{
		return policyNumber6;
	}
		
	/**
	 * Sets the PolicyNumber6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyNumber6 presentation only field.
	 * @see #getPolicyNumber6
	 */
	public void setPolicyNumber6(String value) {
		policyNumber6 = value;
	}

	/**
	 * Returns the StartingPolicyNumber6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StartingPolicyNumber6 presentation only field.
	 * @see #setStartingPolicyNumber6
	 */
	public String getStartingPolicyNumber6()
	{
		return startingPolicyNumber6;
	}
		
	/**
	 * Sets the StartingPolicyNumber6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StartingPolicyNumber6 presentation only field.
	 * @see #getStartingPolicyNumber6
	 */
	public void setStartingPolicyNumber6(String value) {
		startingPolicyNumber6 = value;
	}

	/**
	 * Returns the TimesToReplicate6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TimesToReplicate6 presentation only field.
	 * @see #setTimesToReplicate6
	 */
	public Long getTimesToReplicate6()
	{
		return timesToReplicate6;
	}
		
	/**
	 * Sets the TimesToReplicate6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TimesToReplicate6 presentation only field.
	 * @see #getTimesToReplicate6
	 */
	public void setTimesToReplicate6(Long value) {
		timesToReplicate6 = value;
	}

	/**
	 * Returns the PolicyNumber7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyNumber7 presentation only field.
	 * @see #setPolicyNumber7
	 */
	public String getPolicyNumber7()
	{
		return policyNumber7;
	}
		
	/**
	 * Sets the PolicyNumber7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyNumber7 presentation only field.
	 * @see #getPolicyNumber7
	 */
	public void setPolicyNumber7(String value) {
		policyNumber7 = value;
	}

	/**
	 * Returns the StartingPolicyNumber7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StartingPolicyNumber7 presentation only field.
	 * @see #setStartingPolicyNumber7
	 */
	public String getStartingPolicyNumber7()
	{
		return startingPolicyNumber7;
	}
		
	/**
	 * Sets the StartingPolicyNumber7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StartingPolicyNumber7 presentation only field.
	 * @see #getStartingPolicyNumber7
	 */
	public void setStartingPolicyNumber7(String value) {
		startingPolicyNumber7 = value;
	}

	/**
	 * Returns the TimesToReplicate7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TimesToReplicate7 presentation only field.
	 * @see #setTimesToReplicate7
	 */
	public Long getTimesToReplicate7()
	{
		return timesToReplicate7;
	}
		
	/**
	 * Sets the TimesToReplicate7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TimesToReplicate7 presentation only field.
	 * @see #getTimesToReplicate7
	 */
	public void setTimesToReplicate7(Long value) {
		timesToReplicate7 = value;
	}

	/**
	 * Returns the PolicyNumber8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyNumber8 presentation only field.
	 * @see #setPolicyNumber8
	 */
	public String getPolicyNumber8()
	{
		return policyNumber8;
	}
		
	/**
	 * Sets the PolicyNumber8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyNumber8 presentation only field.
	 * @see #getPolicyNumber8
	 */
	public void setPolicyNumber8(String value) {
		policyNumber8 = value;
	}

	/**
	 * Returns the StartingPolicyNumber8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StartingPolicyNumber8 presentation only field.
	 * @see #setStartingPolicyNumber8
	 */
	public String getStartingPolicyNumber8()
	{
		return startingPolicyNumber8;
	}
		
	/**
	 * Sets the StartingPolicyNumber8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StartingPolicyNumber8 presentation only field.
	 * @see #getStartingPolicyNumber8
	 */
	public void setStartingPolicyNumber8(String value) {
		startingPolicyNumber8 = value;
	}

	/**
	 * Returns the TimesToReplicate8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TimesToReplicate8 presentation only field.
	 * @see #setTimesToReplicate8
	 */
	public Long getTimesToReplicate8()
	{
		return timesToReplicate8;
	}
		
	/**
	 * Sets the TimesToReplicate8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TimesToReplicate8 presentation only field.
	 * @see #getTimesToReplicate8
	 */
	public void setTimesToReplicate8(Long value) {
		timesToReplicate8 = value;
	}

	/**
	 * Returns the PolicyNumber9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyNumber9 presentation only field.
	 * @see #setPolicyNumber9
	 */
	public String getPolicyNumber9()
	{
		return policyNumber9;
	}
		
	/**
	 * Sets the PolicyNumber9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyNumber9 presentation only field.
	 * @see #getPolicyNumber9
	 */
	public void setPolicyNumber9(String value) {
		policyNumber9 = value;
	}

	/**
	 * Returns the StartingPolicyNumber9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StartingPolicyNumber9 presentation only field.
	 * @see #setStartingPolicyNumber9
	 */
	public String getStartingPolicyNumber9()
	{
		return startingPolicyNumber9;
	}
		
	/**
	 * Sets the StartingPolicyNumber9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StartingPolicyNumber9 presentation only field.
	 * @see #getStartingPolicyNumber9
	 */
	public void setStartingPolicyNumber9(String value) {
		startingPolicyNumber9 = value;
	}

	/**
	 * Returns the TimesToReplicate9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TimesToReplicate9 presentation only field.
	 * @see #setTimesToReplicate9
	 */
	public Long getTimesToReplicate9()
	{
		return timesToReplicate9;
	}
		
	/**
	 * Sets the TimesToReplicate9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TimesToReplicate9 presentation only field.
	 * @see #getTimesToReplicate9
	 */
	public void setTimesToReplicate9(Long value) {
		timesToReplicate9 = value;
	}

	/**
	 * Returns the PolicyNumber10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyNumber10 presentation only field.
	 * @see #setPolicyNumber10
	 */
	public String getPolicyNumber10()
	{
		return policyNumber10;
	}
		
	/**
	 * Sets the PolicyNumber10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyNumber10 presentation only field.
	 * @see #getPolicyNumber10
	 */
	public void setPolicyNumber10(String value) {
		policyNumber10 = value;
	}

	/**
	 * Returns the StartingPolicyNumber10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StartingPolicyNumber10 presentation only field.
	 * @see #setStartingPolicyNumber10
	 */
	public String getStartingPolicyNumber10()
	{
		return startingPolicyNumber10;
	}
		
	/**
	 * Sets the StartingPolicyNumber10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StartingPolicyNumber10 presentation only field.
	 * @see #getStartingPolicyNumber10
	 */
	public void setStartingPolicyNumber10(String value) {
		startingPolicyNumber10 = value;
	}

	/**
	 * Returns the TimesToReplicate10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TimesToReplicate10 presentation only field.
	 * @see #setTimesToReplicate10
	 */
	public Long getTimesToReplicate10()
	{
		return timesToReplicate10;
	}
		
	/**
	 * Sets the TimesToReplicate10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TimesToReplicate10 presentation only field.
	 * @see #getTimesToReplicate10
	 */
	public void setTimesToReplicate10(Long value) {
		timesToReplicate10 = value;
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