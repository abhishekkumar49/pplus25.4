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
import com.csc.fsg.life.pplus.arch.bo.SearchRequest;



// business services
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;

/**
 * Basic backing bean for the DetailedSearch event.
 */
@SuppressWarnings("unused")
public class DetailedSearchBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "DetailedSearch";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** SearchRequest Business Object. */
	protected SearchRequest searchRequest;
	
	/** Presentation only field for property producerTypeOfSearch. */
	protected String producerTypeOfSearch;

	
	/** Presentation only field for property accountTypeOfSearch. */
	protected String accountTypeOfSearch;

	
	/** Presentation only field for property taxTypeOfSearch. */
	protected String taxTypeOfSearch;

	
	/** Presentation only field for property npnTypeOfSearch. */
	protected String npnTypeOfSearch;

	
	/** Presentation only field for property crdTypeOfSearch. */
	protected String crdTypeOfSearch;

	
	/** Presentation only field for property officeTypeOfSearch. */
	protected String officeTypeOfSearch;

	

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
		
		searchRequest = (SearchRequest)initObject(searchRequest, SearchRequest.class);

		
		// Presentation only default values
		producerTypeOfSearch = SelectHelper.getDefaultValue(getUserContext(), "ProducerTypeOfSearch");
		accountTypeOfSearch = SelectHelper.getDefaultValue(getUserContext(), "AccountCaseSearch");
		taxTypeOfSearch = SelectHelper.getDefaultValue(getUserContext(), "TaxTypeOfSearch");
		npnTypeOfSearch = SelectHelper.getDefaultValue(getUserContext(), "NPNTypeOfSearch");
		crdTypeOfSearch = SelectHelper.getDefaultValue(getUserContext(), "NPNTypeOfSearch");
		officeTypeOfSearch = SelectHelper.getDefaultValue(getUserContext(), "OfficeTypeOfSearch");
		setInitialized(true);	
	}

	/**
	 * Gets the DetailedSearchService business service.
	 * @return The service.
	 */
	public DetailedSearchService getDetailedSearchService() {
		return (DetailedSearchService)getService("detailedSearchService");
	}

	/**
	 * Returns the SearchRequest business object.
	 * @return the SearchRequest business object.
	 * @see #setSearchRequest
	 */
	public SearchRequest getSearchRequest() {
		return searchRequest;
	}
	
	/**
	 * Sets the SearchRequest business object.
	 * @param searchRequest the new value for the SearchRequest business object.
	 * @see #getSearchRequest
	 */
	public void setSearchRequest(SearchRequest searchRequest) {
		this.searchRequest = searchRequest;
	}

	/**
	 * Returns the ProducerTypeOfSearch presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerTypeOfSearch presentation only field.
	 * @see #setProducerTypeOfSearch
	 */
	public String getProducerTypeOfSearch()
	{
		return producerTypeOfSearch;
	}
		
	/**
	 * Sets the ProducerTypeOfSearch presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerTypeOfSearch presentation only field.
	 * @see #getProducerTypeOfSearch
	 */
	public void setProducerTypeOfSearch(String value) {
		producerTypeOfSearch = value;
	}

	/**
	 * Returns the AccountTypeOfSearch presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccountTypeOfSearch presentation only field.
	 * @see #setAccountTypeOfSearch
	 */
	public String getAccountTypeOfSearch()
	{
		return accountTypeOfSearch;
	}
		
	/**
	 * Sets the AccountTypeOfSearch presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccountTypeOfSearch presentation only field.
	 * @see #getAccountTypeOfSearch
	 */
	public void setAccountTypeOfSearch(String value) {
		accountTypeOfSearch = value;
	}

	/**
	 * Returns the TaxTypeOfSearch presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TaxTypeOfSearch presentation only field.
	 * @see #setTaxTypeOfSearch
	 */
	public String getTaxTypeOfSearch()
	{
		return taxTypeOfSearch;
	}
		
	/**
	 * Sets the TaxTypeOfSearch presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TaxTypeOfSearch presentation only field.
	 * @see #getTaxTypeOfSearch
	 */
	public void setTaxTypeOfSearch(String value) {
		taxTypeOfSearch = value;
	}

	/**
	 * Returns the NpnTypeOfSearch presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NpnTypeOfSearch presentation only field.
	 * @see #setNpnTypeOfSearch
	 */
	public String getNpnTypeOfSearch()
	{
		return npnTypeOfSearch;
	}
		
	/**
	 * Sets the NpnTypeOfSearch presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NpnTypeOfSearch presentation only field.
	 * @see #getNpnTypeOfSearch
	 */
	public void setNpnTypeOfSearch(String value) {
		npnTypeOfSearch = value;
	}

	/**
	 * Returns the CrdTypeOfSearch presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CrdTypeOfSearch presentation only field.
	 * @see #setCrdTypeOfSearch
	 */
	public String getCrdTypeOfSearch()
	{
		return crdTypeOfSearch;
	}
		
	/**
	 * Sets the CrdTypeOfSearch presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CrdTypeOfSearch presentation only field.
	 * @see #getCrdTypeOfSearch
	 */
	public void setCrdTypeOfSearch(String value) {
		crdTypeOfSearch = value;
	}

	/**
	 * Returns the OfficeTypeOfSearch presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OfficeTypeOfSearch presentation only field.
	 * @see #setOfficeTypeOfSearch
	 */
	public String getOfficeTypeOfSearch()
	{
		return officeTypeOfSearch;
	}
		
	/**
	 * Sets the OfficeTypeOfSearch presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OfficeTypeOfSearch presentation only field.
	 * @see #getOfficeTypeOfSearch
	 */
	public void setOfficeTypeOfSearch(String value) {
		officeTypeOfSearch = value;
	}


	/**
	 * Build list of choices for searchRequestCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchRequestCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getSearchRequest(), "companyCode", getSearchRequest().getCompanyCode());
	}
	/**
	 * Build list of choices for producerTypeOfSearch.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerTypeOfSearchOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerTypeOfSearch");
	}
	/**
	 * Build list of choices for accountTypeOfSearch.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAccountTypeOfSearchOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AccountCaseSearch");
	}
	/**
	 * Build list of choices for taxTypeOfSearch.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTaxTypeOfSearchOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TaxTypeOfSearch");
	}
	/**
	 * Build list of choices for npnTypeOfSearch.
	 * @return the list of choices.
	 */
	public List<SelectItem> getNpnTypeOfSearchOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "NPNTypeOfSearch");
	}
	/**
	 * Build list of choices for crdTypeOfSearch.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCrdTypeOfSearchOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "NPNTypeOfSearch");
	}
	/**
	 * Build list of choices for officeTypeOfSearch.
	 * @return the list of choices.
	 */
	public List<SelectItem> getOfficeTypeOfSearchOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "OfficeTypeOfSearch");
	}
	/**
	 * Build list of choices for searchRequestNameType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchRequestNameTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getSearchRequest(), "nameType", getSearchRequest().getNameType());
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