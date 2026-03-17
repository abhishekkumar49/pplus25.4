package com.csc.fsg.life.webapp.pplus.organization;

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




/**
 * Basic backing bean for the OfficeHistoryNFDetail event.
 */
@SuppressWarnings("unused")
public class OfficeHistoryNFDetailBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "OfficeHistoryNFDetail";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** Presentation only field for property changeType. */
	protected String changeType;

	
	/** Presentation only field for property userId. */
	protected String userId;

	
	/** Presentation only field for property key1. */
	protected String key1;

	
	/** Presentation only field for property key2. */
	protected String key2;

	
	/** Presentation only field for property key3. */
	protected String key3;

	
	/** Presentation only field for property key4. */
	protected String key4;

	
	/** Presentation only field for property key5. */
	protected String key5;

	
	/** Presentation only field for property processedDate. */
	protected Date processedDate;

	
	/** Presentation only field for property processedTime. */
	protected String processedTime;

	
	/** Presentation only field for property field. */
	protected String field;

	
	/** Presentation only field for property oldValue. */
	protected String oldValue;

	
	/** Presentation only field for property newValue. */
	protected String newValue;

	
	/** Presentation only field for property oldValueArea. */
	protected String oldValueArea;

	
	/** Presentation only field for property newValueArea. */
	protected String newValueArea;

	
	/** Presentation only field for property disablingFlag. */
	protected String disablingFlag;

	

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
	 * Returns the ChangeType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ChangeType presentation only field.
	 * @see #setChangeType
	 */
	public String getChangeType()
	{
		return changeType;
	}
		
	/**
	 * Sets the ChangeType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ChangeType presentation only field.
	 * @see #getChangeType
	 */
	public void setChangeType(String value) {
		changeType = value;
	}

	/**
	 * Returns the UserId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the UserId presentation only field.
	 * @see #setUserId
	 */
	public String getUserId()
	{
		return userId;
	}
		
	/**
	 * Sets the UserId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the UserId presentation only field.
	 * @see #getUserId
	 */
	public void setUserId(String value) {
		userId = value;
	}

	/**
	 * Returns the Key1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Key1 presentation only field.
	 * @see #setKey1
	 */
	public String getKey1()
	{
		return key1;
	}
		
	/**
	 * Sets the Key1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Key1 presentation only field.
	 * @see #getKey1
	 */
	public void setKey1(String value) {
		key1 = value;
	}

	/**
	 * Returns the Key2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Key2 presentation only field.
	 * @see #setKey2
	 */
	public String getKey2()
	{
		return key2;
	}
		
	/**
	 * Sets the Key2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Key2 presentation only field.
	 * @see #getKey2
	 */
	public void setKey2(String value) {
		key2 = value;
	}

	/**
	 * Returns the Key3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Key3 presentation only field.
	 * @see #setKey3
	 */
	public String getKey3()
	{
		return key3;
	}
		
	/**
	 * Sets the Key3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Key3 presentation only field.
	 * @see #getKey3
	 */
	public void setKey3(String value) {
		key3 = value;
	}

	/**
	 * Returns the Key4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Key4 presentation only field.
	 * @see #setKey4
	 */
	public String getKey4()
	{
		return key4;
	}
		
	/**
	 * Sets the Key4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Key4 presentation only field.
	 * @see #getKey4
	 */
	public void setKey4(String value) {
		key4 = value;
	}

	/**
	 * Returns the Key5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Key5 presentation only field.
	 * @see #setKey5
	 */
	public String getKey5()
	{
		return key5;
	}
		
	/**
	 * Sets the Key5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Key5 presentation only field.
	 * @see #getKey5
	 */
	public void setKey5(String value) {
		key5 = value;
	}

	/**
	 * Returns the ProcessedDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessedDate presentation only field.
	 * @see #setProcessedDate
	 */
	public Date getProcessedDate()
	{
		return processedDate;
	}
		
	/**
	 * Sets the ProcessedDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessedDate presentation only field.
	 * @see #getProcessedDate
	 */
	public void setProcessedDate(Date value) {
		processedDate = value;
	}

	/**
	 * Returns the ProcessedTime presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessedTime presentation only field.
	 * @see #setProcessedTime
	 */
	public String getProcessedTime()
	{
		return processedTime;
	}
		
	/**
	 * Sets the ProcessedTime presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessedTime presentation only field.
	 * @see #getProcessedTime
	 */
	public void setProcessedTime(String value) {
		processedTime = value;
	}

	/**
	 * Returns the Field presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Field presentation only field.
	 * @see #setField
	 */
	public String getField()
	{
		return field;
	}
		
	/**
	 * Sets the Field presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Field presentation only field.
	 * @see #getField
	 */
	public void setField(String value) {
		field = value;
	}

	/**
	 * Returns the OldValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OldValue presentation only field.
	 * @see #setOldValue
	 */
	public String getOldValue()
	{
		return oldValue;
	}
		
	/**
	 * Sets the OldValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OldValue presentation only field.
	 * @see #getOldValue
	 */
	public void setOldValue(String value) {
		oldValue = value;
	}

	/**
	 * Returns the NewValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewValue presentation only field.
	 * @see #setNewValue
	 */
	public String getNewValue()
	{
		return newValue;
	}
		
	/**
	 * Sets the NewValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewValue presentation only field.
	 * @see #getNewValue
	 */
	public void setNewValue(String value) {
		newValue = value;
	}

	/**
	 * Returns the OldValueArea presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OldValueArea presentation only field.
	 * @see #setOldValueArea
	 */
	public String getOldValueArea()
	{
		return oldValueArea;
	}
		
	/**
	 * Sets the OldValueArea presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OldValueArea presentation only field.
	 * @see #getOldValueArea
	 */
	public void setOldValueArea(String value) {
		oldValueArea = value;
	}

	/**
	 * Returns the NewValueArea presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewValueArea presentation only field.
	 * @see #setNewValueArea
	 */
	public String getNewValueArea()
	{
		return newValueArea;
	}
		
	/**
	 * Sets the NewValueArea presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewValueArea presentation only field.
	 * @see #getNewValueArea
	 */
	public void setNewValueArea(String value) {
		newValueArea = value;
	}

	/**
	 * Returns the DisablingFlag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DisablingFlag presentation only field.
	 * @see #setDisablingFlag
	 */
	public String getDisablingFlag()
	{
		return disablingFlag;
	}
		
	/**
	 * Sets the DisablingFlag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DisablingFlag presentation only field.
	 * @see #getDisablingFlag
	 */
	public void setDisablingFlag(String value) {
		disablingFlag = value;
	}


    // Utility to retrieve the index of the selected Accordion Panel Tab.
    protected String selectedPanelIndex = "0";
    
    /**
	 * @return the selectedPanelIndex
	 */
	public String getSelectedPanelIndex() {
		return selectedPanelIndex;
	}

	/**
	 * @param selectedPanelIndex the selectedPanelIndex to set
	 */
	public void setSelectedPanelIndex(String selectedPanelIndex) {
		this.selectedPanelIndex = selectedPanelIndex;
	}
	
	protected boolean historyChangeType = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OfficeHistoryNonFinancialChangeDetails panelBarItem is rendered.
	 */
	public void renderHistoryChangeType(boolean historyChangeType) {	
		this.historyChangeType = historyChangeType;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OfficeHistoryNonFinancialChangeDetails panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isHistoryChangeType() {
		return historyChangeType;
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