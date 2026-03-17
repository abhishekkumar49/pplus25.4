package com.csc.fsg.life.webapp.pplus.search;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AgencyImpl;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.NameSearch;
import com.csc.fsg.life.pplus.arch.bo.NameSearchSearchReturn;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.ProducerImpl;
import com.csc.fsg.life.pplus.arch.service.NameSearchService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.NotepadMain;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: ENH1260, PPLUS-1089, PPLUS-1381, T0202, PPLUS-1412, PPLUS-1411, T0202, T0199, PPLUS-2500, PPLUS-3807 */

public class NameSearchCustomBackingBean extends NameSearchBackingBean {

	private QuickTabBackingBean quickTabBackingBean;
	private String selectedNavItem;
	private boolean renderDropDown;
	// Property which holds the producer Type Of Search while coming from
	// detailed search page.
	private String producerTypeOfSearch;

	public static final String SEARCH_TAB_NAME = "search";
	public static final String INDIVIDUAL_TAB_NAME = "IndividualNameSearch_ID";
	public static final String CORPORATE_TAB_NAME = "CorporateNameSearch_ID";
	public static final String OFFICE_TAB_NAME = "OfficeNameSearch_ID";
	public static final String ALL_TAB_NAME = "AllNameSearch_ID";

	/**
	 * Controls the rendering of drop down on the screen
	 * 
	 * @return
	 */
	public boolean isRenderDropDown() {

		if (selectedNavItem != null) {
			if (selectedNavItem.equalsIgnoreCase(CORPORATE_TAB_NAME)
					|| selectedNavItem.equalsIgnoreCase(INDIVIDUAL_TAB_NAME)
					|| selectedNavItem.equalsIgnoreCase(OFFICE_TAB_NAME)) {
				return true;
			} else {
				return false;
			}
		}
		return false;
	}

	public void setRenderDropDown(boolean renderDropDown) {
		this.renderDropDown = renderDropDown;
	}

	public QuickTabBackingBean getQuickTabBackingBean() {
		return quickTabBackingBean;
	}

	public void setQuickTabBackingBean(QuickTabBackingBean qt) {
		quickTabBackingBean = qt;
	}

	public void init() throws BusinessException {

		// Call framework first.
		if (!isInitialized()) {
			super.init();

			String navType = null;
			InquiryRequest inquiryRequest = (InquiryRequest) FacesUtils.getRequestAttribute("InquiryRequest");
			if (inquiryRequest != null)
				navType = inquiryRequest.getEnteredRecordType();

			producerTypeOfSearch = ((PPlusUserContext) getUserContext()).getTypeOfSearch();

			if (FacesUtils.getRequestValue("navForm:selectedNavItem") == null) {
				if (navType != null) {
					if (navType.equalsIgnoreCase("A")) { // Office
						FacesUtils.setRequestAttribute("navForm:selectedNavItem", OFFICE_TAB_NAME);
						selectedNavItem = OFFICE_TAB_NAME;
						setPageName(SelectHelper.getDefaultValue(getUserContext(), "OfficeTypeOfSearch"));

					} else if (navType.equalsIgnoreCase("C")) { // Corporation
						FacesUtils.setRequestAttribute("navForm:selectedNavItem", CORPORATE_TAB_NAME);
						selectedNavItem = CORPORATE_TAB_NAME;
						setPageName(SelectHelper.getDefaultValue(getUserContext(), "ProducerTypeOfSearch"));
					} else if (navType.equalsIgnoreCase("I")) { // Producer
						FacesUtils.setRequestAttribute("navForm:selectedNavItem", INDIVIDUAL_TAB_NAME);
						selectedNavItem = INDIVIDUAL_TAB_NAME;
					} else { // "X" All
						FacesUtils.setRequestAttribute("navForm:selectedNavItem", ALL_TAB_NAME);
						selectedNavItem = ALL_TAB_NAME;
					}
				}
			} else {
				// Set the table scroller to initial state when moving on a new
				// tab
				nameSearchSearchReturnDataClearSelectedPage();
				setNameSearchSearchReturnSelectedRows("");
				selectedNavItem = (String) FacesUtils.getRequestValue("navForm:selectedNavItem");
				if (selectedNavItem.equalsIgnoreCase(SEARCH_TAB_NAME))
					// On clicking of the parent tab "search", the first child
					// tab "Individual "is displayed.
					selectedNavItem = INDIVIDUAL_TAB_NAME;
			}

			populateNameIndexListBox();
		}
	}

	private String populateNameIndexListBox() {

		if (FacesUtils.getSessionAttribute("NameSearch") == null) {
			return "success";
		}

		List<NameSearchSearchReturn> nameList = ((NameSearch) FacesUtils.getSessionAttribute("NameSearch"))
				.getNameSearchSearchReturn();

		try {
			nameSearch = (NameSearch) getBean("nameSearch");
			nameSearch.init(getUserContext());
			if (selectedNavItem.equalsIgnoreCase(OFFICE_TAB_NAME)) {
				for (int i = 0; i < nameList.size(); i++) {
					NameSearchSearchReturn nameSearchSearchReturn = (NameSearchSearchReturn) nameList.get(i);
					if (nameSearchSearchReturn.getAprNameType().equalsIgnoreCase("00"))
						nameSearchSearchReturn.setAprNameType("");
					if (nameSearchSearchReturn.getRecordType() == 2) {
						nameSearchSearchReturn.setCorporateName(nameSearchSearchReturn.getAgencyName());
						nameSearch.getNameSearchSearchReturn().add(nameSearchSearchReturn);
					}
				}
			} else if (selectedNavItem.equalsIgnoreCase(CORPORATE_TAB_NAME)) {
				for (int i = 0; i < nameList.size(); i++) {
					NameSearchSearchReturn nameSearchSearchReturn = (NameSearchSearchReturn) nameList.get(i);
					if (nameSearchSearchReturn.getAprNameType().equalsIgnoreCase("00"))
						nameSearchSearchReturn.setAprNameType("");
					if (nameSearchSearchReturn.getRecordType() == 1
							&& nameSearchSearchReturn.getIndvCorpAgcyInd().equals("C")) {
						nameSearchSearchReturn.setTaxNumber(nameSearchSearchReturn.getCorpTaxNumber());
						nameSearchSearchReturn.setTaxSuffix(nameSearchSearchReturn.getCorpTaxSuffix());
						nameSearch.getNameSearchSearchReturn().add(nameSearchSearchReturn);
					}
				}
			} else if (selectedNavItem.equalsIgnoreCase(INDIVIDUAL_TAB_NAME)) {
				for (int i = 0; i < nameList.size(); i++) {
					NameSearchSearchReturn nameSearchSearchReturn = (NameSearchSearchReturn) nameList.get(i);
					if (nameSearchSearchReturn.getAprNameType().equalsIgnoreCase("00"))
						nameSearchSearchReturn.setAprNameType("");
					if (nameSearchSearchReturn.getRecordType() == 1
							&& nameSearchSearchReturn.getIndvCorpAgcyInd().equals("I")) {
						nameSearchSearchReturn.setCorporateName(nameSearchSearchReturn.getLastName() + " "
								+ nameSearchSearchReturn.getFirstName() + " " + nameSearchSearchReturn.getMiddleName());
						nameSearch.getNameSearchSearchReturn().add(nameSearchSearchReturn);
					}
				}
			} else if (selectedNavItem.equalsIgnoreCase(ALL_TAB_NAME)) {
				for (int i = 0; i < nameList.size(); i++) {
					NameSearchSearchReturn nameSearchSearchReturn = (NameSearchSearchReturn) nameList.get(i);
					if (nameSearchSearchReturn.getAprNameType().equalsIgnoreCase("00"))
						nameSearchSearchReturn.setAprNameType("");
					if (nameSearchSearchReturn.getRecordType() == 2) {
						nameSearchSearchReturn.setCorporateName(nameSearchSearchReturn.getAgencyName());
						nameSearch.getNameSearchSearchReturn().add(nameSearchSearchReturn);
					} else if (nameSearchSearchReturn.getRecordType() == 1
							&& nameSearchSearchReturn.getIndvCorpAgcyInd().equals("C")) {
						nameSearchSearchReturn.setTaxNumber(nameSearchSearchReturn.getCorpTaxNumber());
						nameSearchSearchReturn.setTaxSuffix(nameSearchSearchReturn.getCorpTaxSuffix());
						nameSearch.getNameSearchSearchReturn().add(nameSearchSearchReturn);
					} else if (nameSearchSearchReturn.getRecordType() == 1
							&& nameSearchSearchReturn.getIndvCorpAgcyInd().equals("I")) {
						nameSearchSearchReturn.setCorporateName(nameSearchSearchReturn.getLastName() + " "
								+ nameSearchSearchReturn.getFirstName() + " " + nameSearchSearchReturn.getMiddleName());
						nameSearch.getNameSearchSearchReturn().add(nameSearchSearchReturn);
					}
				}
			}
		} catch (Exception e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}
		return "success";
	}

	/**
	 * Maintain a selected record
	 */
	public void nameSearchSearchReturnSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		String page = null;

		if (getNameSearchSearchReturnSelectedObject() != null) {
			if (selectedNavItem.equalsIgnoreCase(ALL_TAB_NAME)) {
				FacesUtils.setRequestAttribute("selectedNavItem", ALL_TAB_NAME);

				if (getNameSearchSearchReturnSelectedObject().getAgentId().trim().length() != 0)
					try {
						page = performProducerSearch(getNameSearchSearchReturnSelectedObject().getAgentId(),
								getNameSearchSearchReturnSelectedObject().getCompanyCode(), "");
					} catch (DataAccessException e) {
						if (e.getCause() instanceof SQLException) {
							String sqlState = ((SQLException) e.getCause()).getSQLState();
							FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
						} else {
							e.printStackTrace();
							FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
						}
						page = "NAME_SEARCH";
					} catch (BusinessException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessages(e);
						page = "NAME_SEARCH";
					}
				else if ((getNameSearchSearchReturnSelectedObject().getOfficeId().trim().length() != 0))
					try {
						page = performAgencySearch(getNameSearchSearchReturnSelectedObject().getOfficeId(),
								getNameSearchSearchReturnSelectedObject().getCompanyCode(), "");
					} catch (DataAccessException e) {
						if (e.getCause() instanceof SQLException) {
							String sqlState = ((SQLException) e.getCause()).getSQLState();
							FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
						} else {
							e.printStackTrace();
							FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
						}
						page = "NAME_SEARCH";
					} catch (BusinessException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessages(e);
						page = "NAME_SEARCH";
					}
			} else if (selectedNavItem.equalsIgnoreCase(CORPORATE_TAB_NAME)
					|| selectedNavItem.equalsIgnoreCase(INDIVIDUAL_TAB_NAME))
				try {
					page = performProducerSearch(getNameSearchSearchReturnSelectedObject().getAgentId(),
							getNameSearchSearchReturnSelectedObject().getCompanyCode(), getPageName());
				} catch (DataAccessException e) {
					if (e.getCause() instanceof SQLException) {
						String sqlState = ((SQLException) e.getCause()).getSQLState();
						FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
					} else {
						e.printStackTrace();
						FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
					}
					page = "NAME_SEARCH";
				} catch (BusinessException e) {
					e.printStackTrace();
					FacesUtils.addErrorMessages(e);
					page = "NAME_SEARCH";
				}
			else
				try {
					page = performAgencySearch(getNameSearchSearchReturnSelectedObject().getOfficeId(),
							getNameSearchSearchReturnSelectedObject().getCompanyCode(), getPageName());
				} catch (DataAccessException e) {
					if (e.getCause() instanceof SQLException) {
						String sqlState = ((SQLException) e.getCause()).getSQLState();
						FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
					} else {
						e.printStackTrace();
						FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
					}
					page = "NAME_SEARCH";
				} catch (BusinessException e) {
					e.printStackTrace();
					FacesUtils.addErrorMessages(e);
					page = "NAME_SEARCH";
				}
		}
		if (page == null)
			page = "SUMMARY";

		// Before navigating to the selected page remove the session attribute
		// as it will not be required.
		FacesUtils.removeSessionAttribute("NameSearch");
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, page);
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Perform Office Search. Add Agency to the Context
	 * 
	 * @param agency
	 * @param compCode
	 * @return
	 * @throws BusinessException
	 * @throws DataAccessException
	 */
	private String performAgencySearch(String agency, String company, String pageName)
			throws DataAccessException, BusinessException {

		ServiceParam param = buildServiceParam();

		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();

		Agency office = new AgencyImpl();
		office.setAgencyNumber(DAOUtils.getJustifiedString(agency.trim().toUpperCase(), 6));
		office.setCompanyCode(company);
		office = getNameSearchService().findOfficeAgency(param, office);

		boolean success = setNotesColourSeverity(company, agency, false);
		if (!success) {
			return "NAME_SEARCH";
		}

		((PPlusUserContext) getUserContext()).clearContext();
		// Set Type Of Search info of the application
		((PPlusUserContext) getUserContext()).setTypeOfSearch("OFFICEMAINTENAN");
		((PPlusUserContext) getUserContext()).setCompanyCode(company);
		sessionData.initAgency(office);

		// Set active tab as null as quick tabs need to be shown only on demand.
		// If the Office slider isn't the currently open one, then open it.
		/*
		 * String activeTab = quickTabBackingBean.getActiveTab(); if ((activeTab
		 * == null) || (activeTab.trim().length() == 0))
		 * quickTabBackingBean.setActiveTab("ProducerSlider");
		 * quickTabBackingBean.setActiveTab("ClassicSearchSlider");
		 */
		quickTabBackingBean.setActiveTab(null);

		if (selectedNavItem.equalsIgnoreCase(ALL_TAB_NAME))
			return ((PPlusUserContext) getUserContext()).getTypeOfSearch();
		else
			return pageName;
	}

	/**
	 * Perform producer search and add producer to context.
	 * 
	 * @throws BusinessException
	 * @throws DataAccessException
	 */
	private String performProducerSearch(String id, String company, String pageName)
			throws DataAccessException, BusinessException {

		ServiceParam param = buildServiceParam();

		// DO the actual search.
		Producer requestData = new ProducerImpl();
		requestData.setCompanyCode(company);
		requestData.setProducerId(id);
		Producer p = getNameSearchService().findProducer(param, requestData);

		boolean success = setNotesColourSeverity(company, id, true);
		if (!success) {
			return "NAME_SEARCH";
		}

		// Add producer to user context and set MODE
		((PPlusUserContext) getUserContext()).clearContext();
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		// Set Type Of Search info of the application
		if (p != null)
			((PPlusUserContext) getUserContext()).setTypeOfSearch("SUMMARY");
		else if (producerTypeOfSearch != null && !producerTypeOfSearch.equals(""))
			((PPlusUserContext) getUserContext()).setTypeOfSearch(producerTypeOfSearch);
		sessionData.initProducer(p);
		((PPlusUserContext) getUserContext()).setCompanyCode(company);

		// Set active tab as null as quick tabs need to be shown only on demand.
		// quickTabBackingBean.setActiveTab("ProducerSlider");
		quickTabBackingBean.setActiveTab(null);

		// Navigate to page used to fetch and display the data
		if (selectedNavItem.equalsIgnoreCase(ALL_TAB_NAME))
			return ((PPlusUserContext) getUserContext()).getTypeOfSearch();
		else
			return pageName;
	}

	private boolean setNotesColourSeverity(String company, String id, boolean isProducer)
			throws BusinessObjectException {
		NotepadMain notepadMain = (NotepadMain) getBean("notepadMain");
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.init(getUserContext());
		inquiryRequest.setCompanyCode(company);

		if (isProducer)
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(id.trim(), 10));
		else
			inquiryRequest.setAgencyId(DAOUtils.getJustifiedString(id.trim().toUpperCase(), 6));

		try {
			notepadMain = (NotepadMain) getNameSearchService().inquireNotepads(buildServiceParam(), inquiryRequest);
			int x = 0;
			for (int i = 0; i < notepadMain.getNotepadMainNotepadArea().size(); i++) {
				if (notepadMain.getNotepadMainNotepadArea().get(i).getEndDate() == null
						|| notepadMain.getNotepadMainNotepadArea().get(i).getEndDate().after(new Date())) {
					String severity = notepadMain.getNotepadMainNotepadArea().get(i).getNoteSeverity();
					if (severity.equalsIgnoreCase("C"))
						severity = "3";
					else if (severity.equalsIgnoreCase("M"))
						severity = "2";
					else if (severity.equalsIgnoreCase("G"))
						severity = "1";
					x = (severity != null && Integer.parseInt(severity) > x) ? (Integer.parseInt(severity)) : x;
				}
			}
			FacesUtils.setSessionAttribute("colourSeverity", x);
		} catch (BusinessException e) {
			String errorCode = ((BusinessMessage) (e.getMessages().get(0))).getCode();
			if (errorCode == null || !errorCode.equalsIgnoreCase("S888")) {
				FacesUtils.addErrorMessages(e);
				return false;
			} else
				FacesUtils.setSessionAttribute("colourSeverity", 0);
		}
		return true;
	}

	@Override
	public List<SelectItem> getPageNameOptions() {
		List<SelectItem> pageNameOptions = new ArrayList<SelectItem>();
		if (selectedNavItem.equalsIgnoreCase(CORPORATE_TAB_NAME)
				|| selectedNavItem.equalsIgnoreCase(INDIVIDUAL_TAB_NAME)) {
			pageNameOptions = SelectHelper.setUpSelectItem(getUserContext(), "ProducerTypeOfSearch");
			pageNameOptions = getPageOptionsWithAccessAuthority("PRODUCER", pageNameOptions);
			if (pageName == null && pageNameOptions.size() > 0)
				pageName = (String) pageNameOptions.get(0).getValue();
		} else if (selectedNavItem.equalsIgnoreCase(OFFICE_TAB_NAME)) {
			pageNameOptions = SelectHelper.setUpSelectItem(getUserContext(), "OfficeTypeOfSearch");
			pageNameOptions = getPageOptionsWithAccessAuthority("OFFICE", pageNameOptions);
			if (pageName == null && pageNameOptions.size() > 0)
				pageName = (String) pageNameOptions.get(0).getValue();
		}
		return pageNameOptions;
	}

	/**
	 * Remove those pages which don't have the access authority from the list of
	 * available page options
	 * 
	 * @param typeOfPage
	 *            Identifies the Type of Page
	 * @param options
	 *            List of all the available page options
	 * @return List<SelectItem> of the page options having the access authority
	 */
	private List<SelectItem> getPageOptionsWithAccessAuthority(String typeOfPage, List<SelectItem> options) {

		Map<String, String> notAccessiblePageCache = ((PPlusSessionData) getSessionData()).getNotAccessiblePageCache();
		Set<String> notAccessiblePageSet = new HashSet<String>();

		for (Map.Entry<String, String> entry : notAccessiblePageCache.entrySet()) {
			if (entry.getKey().contains(typeOfPage)) {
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

	public void onPageSelectionChange(ValueChangeEvent event) throws ServiceManagerException, BusinessException {
		if (event.getPhaseId() == PhaseId.ANY_PHASE) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		}
	}

	private NameSearchService getNameSearchService() {
		return (NameSearchService) getService("nameSearchService");
	}
}