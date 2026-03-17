package com.csc.fsg.life.webapp.pplus.search;

import java.sql.SQLException;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.pplus.arch.bo.SearchRequest;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.pplus.common.BackingBeanParameterMapper;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;


/* Modifications: ENH1260, T0199, ENH1220P */

public class SimpleSearchCustomBackingBean
	extends SimpleSearchBackingBean
	implements BackingBeanParameterMapper
{
	private FacesErrorUtil errorUtil = null;
	
	private QuickTabBackingBean quickTabBackingBean;


	/**
	 */
	public SimpleSearchCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.search.DetailedSearchCustom");
	}

	public QuickTabBackingBean getQuickTabBackingBean()
	{
		return quickTabBackingBean; 
	}
	
	public void setQuickTabBackingBean(QuickTabBackingBean qt) 
	{ 
		quickTabBackingBean = qt;
	}
    
	
	public void init() throws BusinessException
	{
		if (!isInitialized()) {
			super.init();
		}
	}
	
	public String search() throws BusinessException
	{
		String searchType = simpleSearchRequest.getSearchType();
		DetailedSearchCustomBackingBean searchBean = (DetailedSearchCustomBackingBean) FacesUtils.getManagedBean("DetailedSearchBackingBean");

		try
		{
			searchBean.init();
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		try {
			if (simpleSearchRequest.getName() != null && simpleSearchRequest.getName().trim().length() > 0){
				((PPlusUserContext)getUserContext()).clearContext();
				if (searchType.equals("P")) {
					return searchByProducer(searchBean);
				}
				else if (searchType.equals("A")) {
					return searchByPolicy(searchBean);
				}
				else if (searchType.equals("O")) {
					return searchByOffice(searchBean);
				}
				else if (searchType.equals("T")) {
					return searchByTaxID(searchBean);
				}
				else if (searchType.equals("C")) {
					return searchByCRDNumber(searchBean);
				}
			}
		} catch(BusinessException bse) {
			errorUtil.addBundleMessage("search_error");
			return "DETAILED_SEARCH";
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
			return "DETAILED_SEARCH";
		}
		// Should never get here, but add error anyway.
		errorUtil.addBundleMessage("no_search_input");
		return "DETAILED_SEARCH";
	}

	private String searchByOffice(DetailedSearchCustomBackingBean searchBean) throws DataAccessException{

		SearchRequest searchRequest = searchBean.getSearchRequest();
		searchRequest.setCompanyCode(getUserContext().getCompanyCode());
		searchRequest.setProducerId("");
		searchRequest.setAccountId("");
		searchRequest.setOfficeId(simpleSearchRequest.getName().trim());
		searchRequest.setSocialSecurityNumber("");

		return searchBean.search();
	}

	private String searchByProducer(DetailedSearchCustomBackingBean searchBean)throws DataAccessException
	{
		String name = getSimpleSearchRequest().getName();
		SearchRequest searchRequest = searchBean.getSearchRequest();
		searchRequest.setCompanyCode(getUserContext().getCompanyCode());
		searchRequest.setProducerId(name.trim());
		searchRequest.setAccountId("");
		searchRequest.setOfficeId("");
		searchRequest.setSocialSecurityNumber("");

		return searchBean.search();
	}


	/**
	   Perform policy search and add policy to context.
	 * @param searchBean 
	 * @throws BusinessObjectException 
	 **/
	private String searchByPolicy(DetailedSearchCustomBackingBean searchBean) throws BusinessObjectException 
	{	
		ClassicSearchCustomBackingBean classicSearchBean = (ClassicSearchCustomBackingBean) FacesUtils.getManagedBean("ClassicSearchBackingBean");
		if (!classicSearchBean.isAccountIdVisibleOnDetailedSearch()) {
			errorUtil.addBundleMessage("account_search_not_allowed");
			return "DETAILED_SEARCH";
		}

		SearchRequest searchRequest = searchBean.getSearchRequest();
		searchRequest.setCompanyCode(getUserContext().getCompanyCode());
		searchRequest.setProducerId("");
		searchRequest.setAccountId(simpleSearchRequest.getName().trim());
		searchRequest.setOfficeId("");
		searchRequest.setSocialSecurityNumber("");

		return searchBean.search();
	}
 
	private String searchByTaxID(DetailedSearchCustomBackingBean searchBean)throws DataAccessException
	{
		String name = getSimpleSearchRequest().getName();
		SearchRequest searchRequest = searchBean.getSearchRequest();
		searchRequest.setCompanyCode(getUserContext().getCompanyCode());
		searchRequest.setProducerId("");
		searchRequest.setAccountId("");
		searchRequest.setOfficeId("");
		searchRequest.setSocialSecurityNumber(name.trim());

		return searchBean.search();
	}
	private String searchByCRDNumber(DetailedSearchCustomBackingBean searchBean)throws DataAccessException
	{
		String name = getSimpleSearchRequest().getName();
		SearchRequest searchRequest = searchBean.getSearchRequest();
		searchRequest.setCompanyCode(getUserContext().getCompanyCode());
		searchRequest.setProducerId("");
		searchRequest.setAccountId("");
		searchRequest.setOfficeId("");
		searchRequest.setSocialSecurityNumber("");
		searchRequest.setCrd(name.trim());

		return searchBean.search();
	}
}
