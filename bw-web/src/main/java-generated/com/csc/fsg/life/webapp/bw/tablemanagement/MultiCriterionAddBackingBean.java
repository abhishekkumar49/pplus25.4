package com.csc.fsg.life.webapp.bw.tablemanagement;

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
import com.csc.fsg.life.bw.tablemanagement.bo.TableInfo;




/**
 * Basic backing bean for the MultiCriterionAdd event.
 */
@SuppressWarnings("unused")
public class MultiCriterionAddBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "MultiCriterionAdd";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "ADD";
	
	/** TableInfo Business Object. */
	protected TableInfo tableInfo;
	
	/** Presentation only field for property creationDate. */
	protected Date creationDate;

	
	/** Presentation only field for property endDate. */
	protected Date endDate;

	
	/** Presentation only field for property bandingMethod. */
	protected String bandingMethod;

	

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
		
		tableInfo = (TableInfo)initObject(tableInfo, TableInfo.class);

		setInitialized(true);	
	}


	/**
	 * Returns the TableInfo business object.
	 * @return the TableInfo business object.
	 * @see #setTableInfo
	 */
	public TableInfo getTableInfo() {
		return tableInfo;
	}
	
	/**
	 * Sets the TableInfo business object.
	 * @param tableInfo the new value for the TableInfo business object.
	 * @see #getTableInfo
	 */
	public void setTableInfo(TableInfo tableInfo) {
		this.tableInfo = tableInfo;
	}

	/**
	 * Returns the CreationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CreationDate presentation only field.
	 * @see #setCreationDate
	 */
	public Date getCreationDate()
	{
		return creationDate;
	}
		
	/**
	 * Sets the CreationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CreationDate presentation only field.
	 * @see #getCreationDate
	 */
	public void setCreationDate(Date value) {
		creationDate = value;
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
	 * Returns the BandingMethod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BandingMethod presentation only field.
	 * @see #setBandingMethod
	 */
	public String getBandingMethod()
	{
		return bandingMethod;
	}
		
	/**
	 * Sets the BandingMethod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BandingMethod presentation only field.
	 * @see #getBandingMethod
	 */
	public void setBandingMethod(String value) {
		bandingMethod = value;
	}


	/**
	 * Build list of choices for bandingMethod.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBandingMethodOptions()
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