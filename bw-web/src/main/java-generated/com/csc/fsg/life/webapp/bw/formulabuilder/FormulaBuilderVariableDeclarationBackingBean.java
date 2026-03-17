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
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaReturn;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaVariableData;




/**
 * Basic backing bean for the FormulaBuilderVariableDeclaration event.
 */
@SuppressWarnings("unused")
public class FormulaBuilderVariableDeclarationBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "FormulaBuilderVariableDeclaration";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** FormulaVariableData Business Object. */
	protected FormulaVariableData formulaVariableData;
	
	/** Presentation only field for property visibility. */
	protected String visibility;

	
	/** Presentation only field for property variable. */
	protected String variable;

	
	/** Presentation only field for property description. */
	protected String description;

	
	/** Presentation only field for property varLabel. */
	protected String varLabel;

	
	/** Presentation only field for property output_format. */
	protected String output_format;

	
	/** Presentation only field for property enumerator. */
	protected String enumerator;

	
	/** Presentation only field for property separatorRadio. */
	protected String separatorRadio;

	
	/** Presentation only field for property columnNumbers. */
	protected String columnNumbers;

	
	/** Presentation only field for property dflt_values. */
	protected String dflt_values;

	
	/** Presentation only field for property authorizedValues. */
	protected List<String> authorizedValues;

	
	/** Presentation only field for property minValue. */
	protected String minValue;

	
	/** Presentation only field for property maxValue. */
	protected String maxValue;

	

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
	 * Returns the VarLabel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the VarLabel presentation only field.
	 * @see #setVarLabel
	 */
	public String getVarLabel()
	{
		return varLabel;
	}
		
	/**
	 * Sets the VarLabel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the VarLabel presentation only field.
	 * @see #getVarLabel
	 */
	public void setVarLabel(String value) {
		varLabel = value;
	}

	/**
	 * Returns the Output_format presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Output_format presentation only field.
	 * @see #setOutput_format
	 */
	public String getOutput_format()
	{
		return output_format;
	}
		
	/**
	 * Sets the Output_format presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Output_format presentation only field.
	 * @see #getOutput_format
	 */
	public void setOutput_format(String value) {
		output_format = value;
	}

	/**
	 * Returns the Enumerator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Enumerator presentation only field.
	 * @see #setEnumerator
	 */
	public String getEnumerator()
	{
		return enumerator;
	}
		
	/**
	 * Sets the Enumerator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Enumerator presentation only field.
	 * @see #getEnumerator
	 */
	public void setEnumerator(String value) {
		enumerator = value;
	}

	/**
	 * Returns the SeparatorRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SeparatorRadio presentation only field.
	 * @see #setSeparatorRadio
	 */
	public String getSeparatorRadio()
	{
		return separatorRadio;
	}
		
	/**
	 * Sets the SeparatorRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SeparatorRadio presentation only field.
	 * @see #getSeparatorRadio
	 */
	public void setSeparatorRadio(String value) {
		separatorRadio = value;
	}

	/**
	 * Returns the ColumnNumbers presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ColumnNumbers presentation only field.
	 * @see #setColumnNumbers
	 */
	public String getColumnNumbers()
	{
		return columnNumbers;
	}
		
	/**
	 * Sets the ColumnNumbers presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ColumnNumbers presentation only field.
	 * @see #getColumnNumbers
	 */
	public void setColumnNumbers(String value) {
		columnNumbers = value;
	}

	/**
	 * Returns the Dflt_values presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Dflt_values presentation only field.
	 * @see #setDflt_values
	 */
	public String getDflt_values()
	{
		return dflt_values;
	}
		
	/**
	 * Sets the Dflt_values presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Dflt_values presentation only field.
	 * @see #getDflt_values
	 */
	public void setDflt_values(String value) {
		dflt_values = value;
	}

	/**
	 * Returns the AuthorizedValues presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AuthorizedValues presentation only field.
	 * @see #setAuthorizedValues
	 */
	public List<String> getAuthorizedValues()
	{
		return authorizedValues;
	}
		
	/**
	 * Sets the AuthorizedValues presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AuthorizedValues presentation only field.
	 * @see #getAuthorizedValues
	 */
	public void setAuthorizedValues(List<String> value) {
		authorizedValues = value;
	}

	/**
	 * Returns the MinValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MinValue presentation only field.
	 * @see #setMinValue
	 */
	public String getMinValue()
	{
		return minValue;
	}
		
	/**
	 * Sets the MinValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MinValue presentation only field.
	 * @see #getMinValue
	 */
	public void setMinValue(String value) {
		minValue = value;
	}

	/**
	 * Returns the MaxValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MaxValue presentation only field.
	 * @see #setMaxValue
	 */
	public String getMaxValue()
	{
		return maxValue;
	}
		
	/**
	 * Sets the MaxValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MaxValue presentation only field.
	 * @see #getMaxValue
	 */
	public void setMaxValue(String value) {
		maxValue = value;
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
	 * Build list of choices for formulaVariableDataType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFormulaVariableDataTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getFormulaVariableData(), "type", getFormulaVariableData().getType());
	}
	/**
	 * Build list of choices for formulaVariableDataGenericType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFormulaVariableDataGenericTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getFormulaVariableData(), "genericType", getFormulaVariableData().getGenericType());
	}
	/**
	 * Build list of choices for enumerator.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEnumeratorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for separatorRadio.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSeparatorRadioOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for authorizedValues.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAuthorizedValuesOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for formulaVariableDataFlow_type.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFormulaVariableDataFlow_typeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getFormulaVariableData(), "flow_type", getFormulaVariableData().getFlow_type());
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