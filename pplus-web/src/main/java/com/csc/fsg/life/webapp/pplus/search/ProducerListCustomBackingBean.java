package com.csc.fsg.life.webapp.pplus.search;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.springframework.beans.support.MutableSortDefinition;
import org.springframework.beans.support.PropertyComparator;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.TaxIdSearchService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerList;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1350 */

public class ProducerListCustomBackingBean extends ProducerListBackingBean {

	private QuickTabBackingBean quickTabBackingBean;
	private FacesErrorUtil errorUtil = null;

	/**
	 * Default constructor.
	 */
	public ProducerListCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.pplus.search.ProducerListCustom");
	}
	
	public QuickTabBackingBean getQuickTabBackingBean() {
		return quickTabBackingBean;
	}

	public void setQuickTabBackingBean(QuickTabBackingBean qt) {
		quickTabBackingBean = qt;
	}
	
	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException If there is an exception during initialization.
	 */
	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();
		performTaxIdSearch();
	}
	
	/**
	 * Method used to fetch data for Producer List Index.
	 *
	 * @throws BusinessObjectException If there is an exception while fetching record.
	 */
	private void performTaxIdSearch() throws BusinessObjectException {

		InquiryRequest inquiryReq = (InquiryRequest) getBean("inquiryRequest");
		inquiryReq.init(getUserContext());
		producerList = (ProducerList) getBean("producerList");
		producerList.init(getUserContext());

		try {
			ServiceParam param = buildServiceParam();

			inquiryReq.setMasterAgentId(DAOUtils.getJustifiedString(((PPlusUserContext) getUserContext())
					.getCurrentProducer().getMstrAgentId(),10));
			inquiryReq.setCompanyCode(getUserContext().getCompanyCode());
			if (((PPlusUserContext) getUserContext()).getCrdNo() != null
					&& !((PPlusUserContext) getUserContext()).getCrdNo().equalsIgnoreCase("")) {
				ProducerList crdProducerList;
				crdProducerList = ((ProducerList) ((TaxIdSearchService) getService("taxIdSearchService")).getAgentByTaxId(param,
						inquiryReq));

				if (crdProducerList.getProducerListAgtList() != null) {
					for (int i = 0; i < crdProducerList.getProducerListAgtList().size(); i++) {
						if (((PPlusUserContext) getUserContext()).getCrdNo()
								.equalsIgnoreCase(crdProducerList.getProducerListAgtList().get(i).getAgentCrd())) {
							producerList.getProducerListAgtList().add(crdProducerList.getProducerListAgtList().get(i));
						}
					}
				}
			} else {

				producerList = ((ProducerList) ((TaxIdSearchService) getService("taxIdSearchService"))
						.getAgentByTaxId(param, inquiryReq));
			}
			
		} catch (BusinessException e) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("tax_id_not_found"));
			
		} catch (Exception e) {
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			
		} 
	}
	
	/**
	 * Perform producer search and add producer to context.
	 * 
	 * @param id - Agent Id 
	 * @param company - Company Code
	 * 
	 * @return String literal used for JSF navigation.
	 * 
	 * @throws BusinessException if any error occurred while fetching producer.
	 */
	private String performProducerSearch(String id, String company)
			throws BusinessException {

		DetailedSearchCustomBackingBean searchBean = (DetailedSearchCustomBackingBean) FacesUtils
				.getManagedBean("DetailedSearchBackingBean");
		
		// Set "SUMMARY" as the default page for the Producer Type of Search.
		searchBean.setProducerTypeOfSearch("SUMMARY");

		return searchBean.performProducerSearch(id, company);
	}
	
	/**
	 * Event occurring when a row is selected from Producer List Index.
	 * 
	 * @param event
	 */
	public void producerListAgtListSelectedRowChanged(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {

		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		String pageValue = null;

		if (getProducerListAgtListSelectedObject() != null) {
			if (getPageName().equalsIgnoreCase("MAKESELECTION")) {
				FacesUtils.addErrorMessage("pageName", errorUtil.getMessage("page_unselected"));
				return;
			}
			pageValue = performProducerSearch(getProducerListAgtListSelectedObject().getAgentId(),
					getProducerListAgtListSelectedObject().getCompanyCode());
			if (pageValue.equalsIgnoreCase("SUMMARY"))
				pageValue = getPageName();
			else
				pageValue = "failure";

			FacesContext
					.getCurrentInstance()
					.getApplication()
					.getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, pageValue);

			FacesContext.getCurrentInstance().renderResponse();
		}

	}
	
	/**
	 * ValueChange Event occurring on changing the Page Name drop down.
	 * 
	 * @param event
	 */
	public void onPageSelectionChange(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) 
		{
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
	}
	
	/**
	 * Build list of choices for pageName.
	 * @return the list of choices.
	 */
	@Override
	public List<SelectItem> getPageNameOptions() {
		List<SelectItem> options = super.getPageNameOptions();
		PropertyComparator.sort(options, new MutableSortDefinition("label", true, true));
		options = getPageOptionsWithAccessAuthority(options);
		return options;
	}
	
	/**
	 * Remove those pages which don't have the access authority from the list of
	 * available page options
	 * 
	 * @param options
	 *            List of all the available page options
	 * @return List<SelectItem> of the page options having the access authority
	 */
	private List<SelectItem> getPageOptionsWithAccessAuthority(List<SelectItem> options) {
		
		Map<String, String> notAccessiblePageCache = ((PPlusSessionData) getSessionData()).getNotAccessiblePageCache();
		Set<String> notAccessiblePageSet = new HashSet<String>();
		
		for (Map.Entry<String, String> entry : notAccessiblePageCache.entrySet()) {
			if(entry.getKey().contains("PRODUCER")){
				notAccessiblePageSet.add(entry.getValue().toUpperCase());
			}
		}
		if (notAccessiblePageSet.isEmpty()) {
			return options;
		}
		List<SelectItem> accessiblePageOptions = new ArrayList<SelectItem>();
		for (SelectItem item : options) {
			if (!notAccessiblePageSet.contains(item.getLabel().toUpperCase())) {
				accessiblePageOptions.add(item);
			}
		}
		return accessiblePageOptions;
	}
		
	
}