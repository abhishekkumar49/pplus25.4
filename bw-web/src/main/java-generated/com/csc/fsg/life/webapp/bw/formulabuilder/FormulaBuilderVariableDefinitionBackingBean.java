package com.csc.fsg.life.webapp.bw.formulabuilder;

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
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaVariableData;
import com.csc.fsg.life.bw.formulabuilder.bo.AggregationConstraints;




/**
 * Basic backing bean for the FormulaBuilderVariableDefinition event.
 */
@SuppressWarnings("unused")
public class FormulaBuilderVariableDefinitionBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "FormulaBuilderVariableDefinition";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** FormulaVariableData Business Object. */
	protected FormulaVariableData formulaVariableData;
	
	/** Presentation only field for property noChangeInd. */
	protected String noChangeInd;

	
	/** Presentation only field for property visibility. */
	protected String visibility;

	
	/** Presentation only field for property variable. */
	protected String variable;

	
	/** Presentation only field for property description. */
	protected String description;

	
	/** Presentation only field for property domain. */
	protected String domain;

	
	/** Presentation only field for property itemType. */
	protected List<String> itemType;

	
	/** Presentation only field for property domainItem. */
	protected String domainItem;

	
	/** Presentation only field for property durationBasis. */
	protected String durationBasis;

	
	/** Presentation only field for property start. */
	protected String start;

	
	/** Presentation only field for property end. */
	protected String end;

	
	/** Presentation only field for property unit. */
	protected String unit;

	
	/** Presentation only field for property frequency. */
	protected String frequency;

	
	/** Presentation only field for property direction. */
	protected String direction;

	
	/** Presentation only field for property period. */
	protected String period;

	
	/** Presentation only field for property periodType. */
	protected String periodType;

	
	/** Presentation only field for property dayType. */
	protected String dayType;

	
	/** Presentation only field for property fixedDay. */
	protected String fixedDay;

	
	/** Presentation only field for property adjustmentPeriod. */
	protected String adjustmentPeriod;

	
	/** Presentation only field for property commission. */
	protected List<String> commission;

	
	/** Presentation only field for property premium. */
	protected List<String> premium;

	
	/** Presentation only field for property status. */
	protected List<String> status;

	
	/** Presentation only field for property roles. */
	protected List<String> roles;

	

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
		
		formulaVariableData = (FormulaVariableData)initObject(formulaVariableData, FormulaVariableData.class);

		setInitialized(true);	
	}


	/**
	 * Returns the FormulaVariableData business object.
	 * @return the FormulaVariableData business object.
	 * @see #setFormulaVariableData
	 */
	public FormulaVariableData getFormulaVariableData() {
		return formulaVariableData;
	}
	
	/**
	 * Sets the FormulaVariableData business object.
	 * @param formulaVariableData the new value for the FormulaVariableData business object.
	 * @see #getFormulaVariableData
	 */
	public void setFormulaVariableData(FormulaVariableData formulaVariableData) {
		this.formulaVariableData = formulaVariableData;
	}

	/**
	 * Returns the NoChangeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NoChangeInd presentation only field.
	 * @see #setNoChangeInd
	 */
	public String getNoChangeInd()
	{
		return noChangeInd;
	}
		
	/**
	 * Sets the NoChangeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NoChangeInd presentation only field.
	 * @see #getNoChangeInd
	 */
	public void setNoChangeInd(String value) {
		noChangeInd = value;
	}

	/**
	 * Returns the Visibility presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Visibility presentation only field.
	 * @see #setVisibility
	 */
	public String getVisibility()
	{
		return visibility;
	}
		
	/**
	 * Sets the Visibility presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Visibility presentation only field.
	 * @see #getVisibility
	 */
	public void setVisibility(String value) {
		visibility = value;
	}

	/**
	 * Returns the Variable presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Variable presentation only field.
	 * @see #setVariable
	 */
	public String getVariable()
	{
		return variable;
	}
		
	/**
	 * Sets the Variable presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Variable presentation only field.
	 * @see #getVariable
	 */
	public void setVariable(String value) {
		variable = value;
	}

	/**
	 * Returns the Description presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Description presentation only field.
	 * @see #setDescription
	 */
	public String getDescription()
	{
		return description;
	}
		
	/**
	 * Sets the Description presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Description presentation only field.
	 * @see #getDescription
	 */
	public void setDescription(String value) {
		description = value;
	}

	/**
	 * Returns the Domain presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Domain presentation only field.
	 * @see #setDomain
	 */
	public String getDomain()
	{
		return domain;
	}
		
	/**
	 * Sets the Domain presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Domain presentation only field.
	 * @see #getDomain
	 */
	public void setDomain(String value) {
		domain = value;
	}

	/**
	 * Returns the ItemType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ItemType presentation only field.
	 * @see #setItemType
	 */
	public List<String> getItemType()
	{
		return itemType;
	}
		
	/**
	 * Sets the ItemType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ItemType presentation only field.
	 * @see #getItemType
	 */
	public void setItemType(List<String> value) {
		itemType = value;
	}

	/**
	 * Returns the DomainItem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DomainItem presentation only field.
	 * @see #setDomainItem
	 */
	public String getDomainItem()
	{
		return domainItem;
	}
		
	/**
	 * Sets the DomainItem presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DomainItem presentation only field.
	 * @see #getDomainItem
	 */
	public void setDomainItem(String value) {
		domainItem = value;
	}

	/**
	 * Returns the DurationBasis presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DurationBasis presentation only field.
	 * @see #setDurationBasis
	 */
	public String getDurationBasis()
	{
		return durationBasis;
	}
		
	/**
	 * Sets the DurationBasis presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DurationBasis presentation only field.
	 * @see #getDurationBasis
	 */
	public void setDurationBasis(String value) {
		durationBasis = value;
	}

	/**
	 * Returns the Start presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Start presentation only field.
	 * @see #setStart
	 */
	public String getStart()
	{
		return start;
	}
		
	/**
	 * Sets the Start presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Start presentation only field.
	 * @see #getStart
	 */
	public void setStart(String value) {
		start = value;
	}

	/**
	 * Returns the End presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the End presentation only field.
	 * @see #setEnd
	 */
	public String getEnd()
	{
		return end;
	}
		
	/**
	 * Sets the End presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the End presentation only field.
	 * @see #getEnd
	 */
	public void setEnd(String value) {
		end = value;
	}

	/**
	 * Returns the Unit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Unit presentation only field.
	 * @see #setUnit
	 */
	public String getUnit()
	{
		return unit;
	}
		
	/**
	 * Sets the Unit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Unit presentation only field.
	 * @see #getUnit
	 */
	public void setUnit(String value) {
		unit = value;
	}

	/**
	 * Returns the Frequency presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Frequency presentation only field.
	 * @see #setFrequency
	 */
	public String getFrequency()
	{
		return frequency;
	}
		
	/**
	 * Sets the Frequency presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Frequency presentation only field.
	 * @see #getFrequency
	 */
	public void setFrequency(String value) {
		frequency = value;
	}

	/**
	 * Returns the Direction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Direction presentation only field.
	 * @see #setDirection
	 */
	public String getDirection()
	{
		return direction;
	}
		
	/**
	 * Sets the Direction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Direction presentation only field.
	 * @see #getDirection
	 */
	public void setDirection(String value) {
		direction = value;
	}

	/**
	 * Returns the Period presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Period presentation only field.
	 * @see #setPeriod
	 */
	public String getPeriod()
	{
		return period;
	}
		
	/**
	 * Sets the Period presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Period presentation only field.
	 * @see #getPeriod
	 */
	public void setPeriod(String value) {
		period = value;
	}

	/**
	 * Returns the PeriodType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PeriodType presentation only field.
	 * @see #setPeriodType
	 */
	public String getPeriodType()
	{
		return periodType;
	}
		
	/**
	 * Sets the PeriodType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PeriodType presentation only field.
	 * @see #getPeriodType
	 */
	public void setPeriodType(String value) {
		periodType = value;
	}

	/**
	 * Returns the DayType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DayType presentation only field.
	 * @see #setDayType
	 */
	public String getDayType()
	{
		return dayType;
	}
		
	/**
	 * Sets the DayType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DayType presentation only field.
	 * @see #getDayType
	 */
	public void setDayType(String value) {
		dayType = value;
	}

	/**
	 * Returns the FixedDay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FixedDay presentation only field.
	 * @see #setFixedDay
	 */
	public String getFixedDay()
	{
		return fixedDay;
	}
		
	/**
	 * Sets the FixedDay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FixedDay presentation only field.
	 * @see #getFixedDay
	 */
	public void setFixedDay(String value) {
		fixedDay = value;
	}

	/**
	 * Returns the AdjustmentPeriod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdjustmentPeriod presentation only field.
	 * @see #setAdjustmentPeriod
	 */
	public String getAdjustmentPeriod()
	{
		return adjustmentPeriod;
	}
		
	/**
	 * Sets the AdjustmentPeriod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdjustmentPeriod presentation only field.
	 * @see #getAdjustmentPeriod
	 */
	public void setAdjustmentPeriod(String value) {
		adjustmentPeriod = value;
	}

	/**
	 * Returns the Commission presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Commission presentation only field.
	 * @see #setCommission
	 */
	public List<String> getCommission()
	{
		return commission;
	}
		
	/**
	 * Sets the Commission presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Commission presentation only field.
	 * @see #getCommission
	 */
	public void setCommission(List<String> value) {
		commission = value;
	}

	/**
	 * Returns the Premium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Premium presentation only field.
	 * @see #setPremium
	 */
	public List<String> getPremium()
	{
		return premium;
	}
		
	/**
	 * Sets the Premium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Premium presentation only field.
	 * @see #getPremium
	 */
	public void setPremium(List<String> value) {
		premium = value;
	}

	/**
	 * Returns the Status presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Status presentation only field.
	 * @see #setStatus
	 */
	public List<String> getStatus()
	{
		return status;
	}
		
	/**
	 * Sets the Status presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Status presentation only field.
	 * @see #getStatus
	 */
	public void setStatus(List<String> value) {
		status = value;
	}

	/**
	 * Returns the Roles presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Roles presentation only field.
	 * @see #setRoles
	 */
	public List<String> getRoles()
	{
		return roles;
	}
		
	/**
	 * Sets the Roles presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Roles presentation only field.
	 * @see #getRoles
	 */
	public void setRoles(List<String> value) {
		roles = value;
	}


	/**
	 * Build list of choices for visibility.
	 * @return the list of choices.
	 */
	public List<SelectItem> getVisibilityOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for variable.
	 * @return the list of choices.
	 */
	public List<SelectItem> getVariableOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for formulaVariableDataDomain_type.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFormulaVariableDataDomain_typeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getFormulaVariableData(), "domain_type", getFormulaVariableData().getDomain_type());
	}
	/**
	 * Build list of choices for domain.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDomainOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for formulaVariableDataContext.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFormulaVariableDataContextOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getFormulaVariableData(), "context", getFormulaVariableData().getContext());
	}
	/**
	 * Build list of choices for formulaVariableDataOpe.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFormulaVariableDataOpeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getFormulaVariableData(), "ope", getFormulaVariableData().getOpe());
	}
	/**
	 * Build list of choices for itemType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getItemTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for domainItem.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDomainItemOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for durationBasis.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDurationBasisOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for unit.
	 * @return the list of choices.
	 */
	public List<SelectItem> getUnitOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for frequency.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFrequencyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for direction.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDirectionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for period.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPeriodOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for periodType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPeriodTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for dayType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDayTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for commission.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCommissionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for premium.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPremiumOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for status.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for roles.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRolesOptions()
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