package com.csc.fsg.life.webapp.pplus.search;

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
import com.csc.fsg.life.pplus.arch.bo.RulesLookup;



// business services
import com.csc.fsg.life.pplus.arch.service.CompRuleLookupService;

/**
 * Basic backing bean for the CompRuleLookup event.
 */
@SuppressWarnings("unused")
public class CompRuleLookupBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "CompRuleLookup";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** RulesLookup Business Object. */
	protected RulesLookup rulesLookup;
	
	/** Presentation only field for property planCode. */
	protected SelectItem planCode;

	
	/** Presentation only field for property contractType. */
	protected SelectItem contractType;

	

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
		
		rulesLookup = (RulesLookup)initObject(rulesLookup, RulesLookup.class);

		setInitialized(true);	
	}

	/**
	 * Gets the CompRuleLookupService business service.
	 * @return The service.
	 */
	public CompRuleLookupService getCompRuleLookupService() {
		return (CompRuleLookupService)getService("compRuleLookupService");
	}

	/**
	 * Returns the RulesLookup business object.
	 * @return the RulesLookup business object.
	 * @see #setRulesLookup
	 */
	public RulesLookup getRulesLookup() {
		return rulesLookup;
	}
	
	/**
	 * Sets the RulesLookup business object.
	 * @param rulesLookup the new value for the RulesLookup business object.
	 * @see #getRulesLookup
	 */
	public void setRulesLookup(RulesLookup rulesLookup) {
		this.rulesLookup = rulesLookup;
	}



	/**
	 * Returns the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanCode presentation only field.
	 * @see #setPlanCode
	 */
	public SelectItem getPlanCode()
	{
		return planCode;
	}
		
	/**
	 * Sets the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanCode presentation only field.
	 * @see #getPlanCode
	 */
	public void setPlanCode(SelectItem value) {
		planCode = value;
	}

	/**
	 * Returns the ContractType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ContractType presentation only field.
	 * @see #setContractType
	 */
	public SelectItem getContractType()
	{
		return contractType;
	}
		
	/**
	 * Sets the ContractType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ContractType presentation only field.
	 * @see #getContractType
	 */
	public void setContractType(SelectItem value) {
		contractType = value;
	}


	/**
	 * Build list of choices for rulesLookupTrxType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupTrxTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "trxType", getRulesLookup().getTrxType());
	}
	/**
	 * Build list of choices for rulesLookupProductCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupProductCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "productCode", getRulesLookup().getProductCode());
	}
	/**
	 * Build list of choices for rulesLookupIssueState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupIssueStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "issueState", getRulesLookup().getIssueState());
	}
	/**
	 * Build list of choices for rulesLookupCommOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupCommOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "commOption", getRulesLookup().getCommOption());
	}
	/**
	 * Build list of choices for rulesLookupRole.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupRoleOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "role", getRulesLookup().getRole());
	}
	/**
	 * Build list of choices for rulesLookupSexCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupSexCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "sexCode", getRulesLookup().getSexCode());
	}
	/**
	 * Build list of choices for rulesLookupStatutoryCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupStatutoryCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "statutoryCompanyCode", getRulesLookup().getStatutoryCompanyCode());
	}
	/**
	 * Build list of choices for rulesLookupPremiumCategory.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupPremiumCategoryOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "premiumCategory", getRulesLookup().getPremiumCategory());
	}
	/**
	 * Build list of choices for rulesLookupAdvancePlanCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupAdvancePlanCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "advancePlanCode", getRulesLookup().getAdvancePlanCode());
	}
	/**
	 * Build list of choices for rulesLookupAdvTrx.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupAdvTrxOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "advTrx", getRulesLookup().getAdvTrx());
	}
	/**
	 * Build list of choices for rulesLookupPayCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupPayCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "payCode", getRulesLookup().getPayCode());
	}
	/**
	 * Build list of choices for rulesLookupBusinessType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupBusinessTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "businessType", getRulesLookup().getBusinessType());
	}
	/**
	 * Build list of choices for rulesLookupPremClassCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupPremClassCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "premClassCode", getRulesLookup().getPremClassCode());
	}
	/**
	 * Build list of choices for rulesLookupTermReason.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupTermReasonOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "termReason", getRulesLookup().getTermReason());
	}
	/**
	 * Build list of choices for rulesLookupIntpremiumIndicator.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupIntpremiumIndicatorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "intpremiumIndicator", getRulesLookup().getIntpremiumIndicator());
	}
	/**
	 * Build list of choices for rulesLookupPaynameType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupPaynameTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "paynameType", getRulesLookup().getPaynameType());
	}
	/**
	 * Build list of choices for rulesLookupPayType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupPayTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "payType", getRulesLookup().getPayType());
	}
	/**
	 * Build list of choices for rulesLookupLobCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupLobCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "lobCode", getRulesLookup().getLobCode());
	}
	/**
	 * Build list of choices for rulesLookupCommRateIndicator.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupCommRateIndicatorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRulesLookup(), "commRateIndicator", getRulesLookup().getCommRateIndicator());
	}
	/**
	 * Get a list of suggestions for planCode.
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * the actual data.
	 *
	 * @param partialInput
	 *        The partial input accumulated in the text control associated with 
	 *        the suggestion box, from which this method call is originating.
	 *
	 * @return The list of items used to populate the suggestion box
	 *         associated with planCode.   
	 */
	public List<SelectItem> getPlanCodeSuggestions(String partialInput) {
		return new ArrayList<SelectItem>();
	}

	/**
	 * Get a list of suggestions for contractType.
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * the actual data.
	 *
	 * @param partialInput
	 *        The partial input accumulated in the text control associated with 
	 *        the suggestion box, from which this method call is originating.
	 *
	 * @return The list of items used to populate the suggestion box
	 *         associated with contractType.   
	 */
	public List<SelectItem> getContractTypeSuggestions(String partialInput) {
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