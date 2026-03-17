package com.csc.fsg.life.webapp.pplus.search;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jakarta.faces.model.SelectItem;

import org.springframework.beans.support.MutableSortDefinition;
import org.springframework.beans.support.PropertyComparator;
import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.bo.NameSearch;
import com.csc.fsg.life.pplus.arch.bo.PolhistModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.SearchRequest;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.ContractInq;
import com.csc.fsg.life.pplus.producer.bo.MasterRecordChange;
import com.csc.fsg.life.pplus.producer.bo.NotepadMain;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: PP1402-75, ENH1260, PPLUS-1092, PPLUS-1721, T0202, PPLUS-1745, T0199, PPLUS-2475, PPLUS-2701, ENH1362 */

public class DetailedSearchCustomBackingBean
extends DetailedSearchBackingBean
{
	private FacesErrorUtil errorUtil = null;
	MasterRecordChange masterRecordChange;
	private QuickTabBackingBean quickTabBackingBean;

	public QuickTabBackingBean getQuickTabBackingBean() { return quickTabBackingBean; }
	public void setQuickTabBackingBean(QuickTabBackingBean qt) { quickTabBackingBean = qt; }

	ContractInq contractInq;

	/**
	 */
	public DetailedSearchCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.search.DetailedSearchCustom");
	}

	/**
	 *	Lifecycle method used to initialize any beans prior to
	 *	page load.
	 */
	public void init() throws BusinessException
	{
		// Default the name type to X - All types.
		SearchRequest request = getSearchRequest();
		if(!isInitialized()){
			/**
			 * To avoid rendering of unwanted Summary Bar, clear context
			 */
			((PPlusUserContext)getUserContext()).clearContext();
			super.init();
			
			
			if(request!=null)
			request.setCompanyCode(getUserContext().getCompanyCode());
			
			if (FacesUtils.getSessionAttribute("NameSearch") != null)
				FacesUtils.removeSessionAttribute("NameSearch"); 
		}
		
		//clear out the navigation bean so that tab state is defaulted
//		pageClear();
		
		if (request!= null)
		{
			String nameType = request.getNameType();
			if ((nameType == null) || (nameType.trim().length() == 0))
				request.setNameType("X");
		}
		
	}

	// Called to implement the search.
	public String search()
	{
		// Make sure that input data is supplied
		if (searchRequest.getCompanyCode() != null && searchRequest.getCompanyCode().trim().length() == 0)
		{
			errorUtil.addBundleMessage("company_error");
			return "DETAILED_SEARCH";
		}

		int searchTypeCount = getSearchTypeCount();
		if (searchTypeCount < 1)
		{
			errorUtil.addBundleMessage("no_search_input");
			return "DETAILED_SEARCH";
		}else if(searchTypeCount>1){
			errorUtil.addBundleMessage("multiple_search_types");
			return "DETAILED_SEARCH";
		}

		if(searchRequest.getFirstName()!=null && !searchRequest.getFirstName().trim().equalsIgnoreCase("")){
			if(searchRequest.getName()==null || searchRequest.getName().trim().equalsIgnoreCase("")){
				errorUtil.addBundleMessage("no_lastName_input");
				return "DETAILED_SEARCH";
			}
		}
		// Build Directory and/or Name search input data
		Map<String,String> inputData = buildSearchInput();
		bindParametersMap(inputData);


		// Search for producer, policy, office.
		String producerId = searchRequest.getProducerId();
		String policyNum = null;
		if (searchRequest.getAccountId() != null)
			policyNum = DAOUtils.getJustifiedString(searchRequest.getAccountId().trim(), 15);
		String caseId = searchRequest.getCaseId();
		String companyCode = searchRequest.getCompanyCode();
		String agency = searchRequest.getOfficeId();
		String lastName= searchRequest.getName();
		String socialSecurityNumber = searchRequest.getSocialSecurityNumber();
		String npn = searchRequest.getNpn();
		String crdNo = searchRequest.getCrd();
		// Whenever a new search is performed clear the existing objects from the session.
		FacesUtils.removeSessionAttribute("pcrxrefModelSessionObj");
		
		//Set the default width 23 of quicktab to hide quick tab pages on the initial search.
		quickTabBackingBean.setWidth(23);
		try
		{
			if (producerId != null && producerId.trim().length() > 0){
				return performProducerSearch(producerId , companyCode);
			}else if (policyNum != null && policyNum.trim().length() > 0){
				return performPolicySearch(policyNum , companyCode);
			}else if(caseId != null && caseId.trim().length() > 0){
				return performCaseSearch(caseId , companyCode);
			}else if (agency != null && agency.trim().length() > 0){
				return performAgencySearch(agency , companyCode);
			}else if (socialSecurityNumber != null && socialSecurityNumber.trim().length()>0 ){
				return performTaxIdSearch(socialSecurityNumber , companyCode);
			} else if (npn != null && npn.trim().length() > 0) {
				return performNpnSearch(npn, companyCode);
			} else if (crdNo != null && crdNo.trim().length() > 0) {
				return performCrdNoSearch(crdNo, companyCode);
			}else if (isNameSearch()){
				if(companyCode.trim().equalsIgnoreCase("")){
					errorUtil.addBundleMessage("company_error");
					return "DETAILED_SEARCH";
				}
				if(lastName==null || lastName.trim().equalsIgnoreCase("")){
					errorUtil.addBundleMessage("no_lastName_input");
					return "DETAILED_SEARCH";
				}
				return performNameSearch(lastName , companyCode);
			}
		}
		catch(BusinessException bse)
		{
			FacesUtils.addErrorMessages(bse);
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

	/**
	 * Perform Office Search. Add Agency to the Context
	 * @param agency
	 * @param compCode
	 * @return
	 * @throws BusinessException 
	 */
	private String performAgencySearch(String agency, String compCode) throws DataAccessException, BusinessException{
		ServiceParam param = buildServiceParam();

		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();

		log.debug("Office Id: " + agency);
		log.debug("Company: " + compCode);

		Agency requestData = (Agency)getBean("agency");
		requestData.setAgencyNumber(agency);
		requestData.setCompanyCode(compCode);

		Agency office= (Agency)getBean("agency");
		if(!(requestData.getAgencyNumber().length()>6)) {
		office = getDetailedSearchService().findOfficeAgency(param, requestData);
		}
		else {
			office=null;
		}
		// Deal with null office id.
				if (office == null)
				{
					errorUtil.addBundleMessage("no_office");
					return "DETAILED_SEARCH";
				}
		try {
		NotepadMain notepadMain=(NotepadMain)getBean("notepadMain");
		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		inquiryRequest.init(getUserContext());
		
		inquiryRequest.setCompanyCode(compCode);
		//inquiryRequest.setAgentId(agentId);
		inquiryRequest.setAgencyId(DAOUtils.getJustifiedString(agency.trim(),6));
		notepadMain = (NotepadMain)getDetailedSearchService().inquireNotepads(param, inquiryRequest);
		int x=0;
		for(int i=0;i<notepadMain.getNotepadMainNotepadArea().size();i++)
		{
			if(notepadMain.getNotepadMainNotepadArea().get(i).getEndDate()==null || notepadMain.getNotepadMainNotepadArea().get(i).getEndDate().after(new Date())){
				String severity=notepadMain.getNotepadMainNotepadArea().get(i).getNoteSeverity();
				if(severity.equalsIgnoreCase("C"))
					severity="3";
				else if (severity.equalsIgnoreCase("M"))
					severity="2";
				else if (severity.equalsIgnoreCase("G"))
					severity="1";
				 x=(severity != null && Integer.parseInt(severity) > x)? (Integer.parseInt(severity)):x;
			}
		}
		
		FacesUtils.setSessionAttribute("colourSeverity", x);
		}
		catch (BusinessException e)
		{
	 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		if(errorCode == null || !errorCode.equalsIgnoreCase("S888"))
	 			FacesUtils.addErrorMessages(e);
	 		else
	 			FacesUtils.setSessionAttribute("colourSeverity", 0);
		}
		
		
		

		// Set Type Of Search info of the application
		((PPlusUserContext)getUserContext()).setTypeOfSearch(getOfficeTypeOfSearch());
		((PPlusUserContext)getUserContext()).clearContext();
		sessionData.initAgency(office);

		// Set active tab as null on initial search as quick tabs need to be shown only on demand.
		// If the Office slider isn't the currently open one, then open it.
		/*String activeTab = quickTabBackingBean.getActiveTab();
		if ((activeTab == null) || (activeTab.trim().length() == 0))
			quickTabBackingBean.setActiveTab("ProducerSlider");
		quickTabBackingBean.setActiveTab("ClassicSearchSlider");*/		
		quickTabBackingBean.setActiveTab(null);

		return getOfficeTypeOfSearch();
	}

	/**
	 * Determine how many types of search have been requested by the user.
	 */
	private int getSearchTypeCount()
	{
		int count = 0;

		// Contract search
		if (searchRequest.getProducerId() != null && searchRequest.getProducerId().trim().length() > 0)
			count++;

		// Office ID search
		if (searchRequest.getOfficeId() != null && searchRequest.getOfficeId().trim().length() > 0)
			count++;

		// Account ID search
		if (searchRequest.getAccountId() != null && searchRequest.getAccountId().trim().length() > 0)
			count++;

		// Case ID search
		if (searchRequest.getCaseId() != null && searchRequest.getCaseId().trim().length() > 0)
			count++;

		// Tax ID search
		if (searchRequest.getSocialSecurityNumber() != null && searchRequest.getSocialSecurityNumber().trim().length() > 0)
			count++;

		if (searchRequest.getNpn() != null && searchRequest.getNpn().trim().length() > 0)
			count++;

		if (searchRequest.getCrd() != null && searchRequest.getCrd().trim().length() > 0)
			count++;

		// Search by Name
		if (isNameSearch())
			count++;

		return count;
	}

	/**
	 **/
	private boolean isNameSearch()
	{
		if ((searchRequest.getName() != null && searchRequest.getName().trim().length() > 0)
				|| (searchRequest.getFirstName() != null && searchRequest.getFirstName().trim().length() > 0))
			return true;

		return false;
	}		


	/**
	 */
	private Map<String,String> buildSearchInput() 
	{
		Map<String,String> data = new HashMap<String,String>();
		data.put(PRODUCER_ID, searchRequest.getProducerId());
		data.put(ACCOUNT_ID, searchRequest.getAccountId());
		data.put(NAME_TYPE, searchRequest.getNameType());
		data.put(NAME, searchRequest.getName());
		data.put(FIRST_NAME, searchRequest.getFirstName());
		data.put(SOCIAL_SECURITY_NUMBER, searchRequest.getSocialSecurityNumber());
		data.put(NPN,searchRequest.getNpn());
		return data;
	}	

	/**
	 * Perform policy search and add policy to context.
	 * 
	 * @throws BusinessObjectException
	 **/
	private String performPolicySearch(String id , String company) throws BusinessException 
	{	
		ServiceParam param = buildServiceParam();
		PPlusUserContext pplusContext = (PPlusUserContext)getUserContext() ;
		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		PolicyCommission policyComm  = (PolicyCommission)getBean("policyCommission");
		
		String pageType = getAccountTypeOfSearch();
		PolhistModel polhistModel = (PolhistModel) getBean("polhistModel");

		log.debug("Policy Id: " + id);

		// Polhist Search
		polhistModel.init(getUserContext());
		polhistModel.setCompanyCode(company);
		polhistModel.setPolicyNumber(id);

		List<PolhistModel> polhistRecords = getDetailedSearchService().findPolicyHistory(polhistModel, param);
		
		if (polhistRecords == null || polhistRecords.size() == 0 || (pageType != null && pageType.equals("CAJXHISTORY"))) {
			
			policyComm.setCompanyCode(company);
			policyComm.setPolicyNumber(id);
			quickTabBackingBean.setActiveTab(null);
			
			 // If pageType is equal to 'CAJXHISTORY' navigates to CAJX History page.
			if (pageType != null && pageType.equals("CAJXHISTORY")) {
				// Set Precalc History Context.
				pplusContext.setTypeOfSearch("CAJXHISTORY");
				sessionData.initPreCalcHistory(policyComm);
				return pageType;
			} else {
				// If 'POLHIST' search fails then search 'AGTHIST'.
				AgthistModel agthistModel = (AgthistModel) getBean("agthistModel");
				agthistModel.setCompanyCode(company);
				agthistModel.setPolicyNumber(id.toUpperCase());
				agthistModel.setOriginalTrxCode("CAJX");

				List<AgthistModel> agthistRecords = getDetailedSearchService().selectListFromAGTHIST(getUserContext(), agthistModel);

				if (agthistRecords.size() > 0) {
					// Set Precalc History Context.
					pplusContext.setTypeOfSearch("CAJXHISTORY");
					sessionData.initPreCalcHistory(policyComm);
					// Render Precalc History Page.
					return "CAJXHISTORY";
				}
			}
		} else {
			InquiryRequest inquiryReq = (InquiryRequest) getBean("inquiryRequest");
			try {
				inquiryReq.setCompanyCode(company);
				inquiryReq.setMasterId(id);
				policyComm = (PolicyCommission) getDetailedSearchService().findPolicy(param, inquiryReq);
			} catch (BusinessException e) {
				errorUtil.addBundleMessage("no_policy");
				FacesUtils.addErrorMessages(e);
				return "DETAILED_SEARCH";
			}
			if (pageType == null || pageType.equals(""))
				pageType = "GENERAL";
			else if (pageType.equalsIgnoreCase("USER INTERFACE")) {
				pageType = "POLICYUSERINTERFACE";
			} else if (pageType.equalsIgnoreCase("COVERAGE/SEQUENCE")) {
				if (policyComm.getPremiumIndicator().equalsIgnoreCase("P")) {
					pageType = "POLICY_SEQUENCE";
				} else if (policyComm.getPremiumIndicator().equalsIgnoreCase("C")) {
					pageType = "POLICY_COVERAGE";
				}
			}
			setPolicyNotesSeverity(DAOUtils.getJustifiedString(policyComm.getPolicyNumber(), 15), company);
			// Set Policy Context
			pplusContext.setCompanyCode(company);
			pplusContext.setTypeOfSearch(pageType);
			sessionData.initPolicy(policyComm);
			// Set active tab as null on initial search as quick tabs need to be
			// display only on demand.
			// quickTabBackingBean.setActiveTab("PolicyProducerSlider");
			quickTabBackingBean.setActiveTab(null);
			return pageType;
		} 
		
	    errorUtil.addBundleMessage("no_policy");
		return "DETAILED_SEARCH" ;
	}
	
	/**
	 * Fetch the Policy Notes Severity and set the maximum severity in the
	 * session.
	 * 
	 * @param policyNumber
	 * @param company
	 * @throws BusinessObjectException
	 */
	private void setPolicyNotesSeverity(String policyNumber, String company)
			throws BusinessObjectException {
		NotepadMain notepadMain = (NotepadMain) getBean("notepadMain");
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.init(getUserContext());
		inquiryRequest.setCompanyCode(company);
		inquiryRequest.setPplusPolNum(policyNumber);
		try {
			notepadMain = (NotepadMain) getDetailedSearchService().inquireNotepads(buildServiceParam(), inquiryRequest);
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
			if (errorCode == null || !errorCode.equalsIgnoreCase("S888"))
				FacesUtils.addErrorMessages(e);
			else
				FacesUtils.setSessionAttribute("colourSeverity", 0);
		}
	}

	/**
	   Perform Case search and add Case to context.
	 * @throws DataAccessException
	 * @throws BusinessException 
	 **/
	private String performCaseSearch(String id , String company) throws DataAccessException, BusinessException 
	{
		ServiceParam param = buildServiceParam();
		log.debug("Case Id: " + id);
		PolicyCommission policyComm = (PolicyCommission)getBean("policyCommission");;
		String pageType;
		// DO the actual search.
		policyComm.setPlanId(id);
		policyComm.setCompanyCode(company);

		if(!((ClassicSearchService)getService("classicSearchService")).findCaseId(param, policyComm)){
			errorUtil.addBundleMessage("no_case");
			return "DETAILED_SEARCH";
		}else{
			pageType = "CASE MAINTENANCE";
		}

		// Add producer to user context and set MODE
		((PPlusUserContext)getUserContext()).setCompanyCode(company);
		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		// Set Type Of Search info of the application
		((PPlusUserContext)getUserContext()).setTypeOfSearch(pageType);
		sessionData.initCase(policyComm);

		// If the Search slider isn't the currently open one, then open it.
		String activeTab = quickTabBackingBean.getActiveTab();

		if ((activeTab == null) || (activeTab.trim().length() == 0) || !activeTab.equalsIgnoreCase("ClassicSearchSlider"))
			quickTabBackingBean.setActiveTab("ClassicSearchSlider");
		// Navigate to page used to fetch and display the data
		return pageType;
	}

	/**
	 * Perform producer search and add producer to context.
	 * 
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 **/
	public String performProducerSearch(String id, String company)
			throws DataAccessException, ServiceManagerException,
			BusinessException {
		ServiceParam param = buildServiceParam();
		log.debug("Producer Id: " + id);

		// DO the actual search.
		Producer requestData = (Producer)getBean("producer");
		requestData.setCompanyCode(company);
		requestData.setProducerId(id);
		DetailedSearchService service = (DetailedSearchService)getService("detailedSearchService");
		Producer producer = service.findProducer(param,requestData);
		
		// Deal with null producer.
		if (producer == null) {
			errorUtil.addBundleMessage("no_producer");
			return "DETAILED_SEARCH";
		}
		
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.init(getUserContext());
		inquiryRequest.setCompanyCode(company);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(id.trim(), 10));
		
		AgentPersonal agentPersonal = getAgentPersonalInfo(company, id);
		
		NotepadMain notepadMain=(NotepadMain)getBean("notepadMain");
		
		try {
			notepadMain = (NotepadMain) getDetailedSearchService().inquireNotepads(param, inquiryRequest);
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
			if (errorCode == null || !"S888".equalsIgnoreCase(errorCode))
				FacesUtils.addErrorMessages(e);
			else
				FacesUtils.setSessionAttribute("colourSeverity", 0);
		}
		if((getProducerTypeOfSearch() != null && getProducerTypeOfSearch().equalsIgnoreCase("AGREEMENTS") ) && !isContractExist(company, id)){
			errorUtil.addBundleMessage("no_contracts");
			return "DETAILED_SEARCH";
		}

		/**
		 * To avoid rendering of unwanted Summary Bar, clear context
		 */
		((PPlusUserContext)getUserContext()).clearContext();

		// Add producer to user context and set Mode.
		((PPlusUserContext)getUserContext()).setCompanyCode(company);
		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		// Set Type Of Search info of the application
		if(getProducerTypeOfSearch() != null && !getProducerTypeOfSearch().equals(""))
			((PPlusUserContext) getUserContext()).setTypeOfSearch(getProducerTypeOfSearch());
		else
			((PPlusUserContext) getUserContext()).setTypeOfSearch("SUMMARY");
		FacesUtils.removeSessionAttribute("showActiveAgreements");
		sessionData.initProducer(producer);
		((PPlusUserContext) getUserContext()).setCurrentAgentPersonal(agentPersonal);	
		
		// Set active tab as null on initial search as quick tabs need to be display only on demand
		quickTabBackingBean.setActiveTab(null);

		// Navigate to the page used to fetch and display the data.
		return getProducerTypeOfSearch();
	}

	private String performNameSearch(String lastName, String companyCode)
			throws BusinessException {
		
		InquiryRequest inquiryReq = (InquiryRequest)getBean("inquiryRequest");
		inquiryReq.init(getUserContext());
		inquiryReq.setEnteredName(lastName);
		inquiryReq.setCompanyCode(companyCode);

		if(searchRequest.getNameType().equalsIgnoreCase("A")) {		//Office
			inquiryReq.setEnteredRecordType("A");
		} else if(searchRequest.getNameType().equalsIgnoreCase("C")) {	//Corporation
			inquiryReq.setEnteredRecordType("C");
		} else if(searchRequest.getNameType().equalsIgnoreCase("I")) {			//Producer
			inquiryReq.setEnteredFirstName(searchRequest.getFirstName());
			inquiryReq.setEnteredMiddleName(searchRequest.getMiddleName());
			inquiryReq.setEnteredRecordType("I");
		} else {											//"X" All
			inquiryReq.setEnteredRecordType("X");
		}
		
		/**
		 * To avoid rendering of unwanted Summary Bar, clear context
		 */
		((PPlusUserContext)getUserContext()).clearContext();
		NameSearch nameSearch = null;
		try {
			ServiceParam param = buildServiceParam();

			nameSearch = (NameSearch)getDetailedSearchService().findNameRecords(param, inquiryReq);
			
			if (nameSearch != null && nameSearch.getMoreOccursIndicator().equals("Y"))
				errorUtil.addBundleMessage("search_refinement_required");
			
			// Set producer type of search in the user context
			((PPlusUserContext)getUserContext()).setCompanyCode(companyCode);
			if(getProducerTypeOfSearch() != null && !getProducerTypeOfSearch().equals(""))
				((PPlusUserContext) getUserContext()).setTypeOfSearch(getProducerTypeOfSearch());
			else
				((PPlusUserContext) getUserContext()).setTypeOfSearch("SUMMARY");
			FacesUtils.removeSessionAttribute("showActiveAgreements");
		}
		catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "DETAILED_SEARCH";
		}
		catch (Exception e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "DETAILED_SEARCH";
		} finally {
			if (nameSearch == null) {
				nameSearch = (NameSearch) getBean("nameSearch");
				nameSearch.init(getUserContext());
			}
		}
		if(inquiryReq.getEnteredRecordType().equalsIgnoreCase("A")) {		//Office
			((PPlusUserContext)getUserContext()).setOfficeAlphaSearchPerformed(true);
		} else if(inquiryReq.getEnteredRecordType().equalsIgnoreCase("C")){	//Corporation
			((PPlusUserContext)getUserContext()).setCorporateAlphaSearchPerformed(true);
		} else if(inquiryReq.getEnteredRecordType().equalsIgnoreCase("I")){			//Producer
			((PPlusUserContext)getUserContext()).setIndividualAlphaSearchPerformed(true);
		} else {											//"X" All
			((PPlusUserContext)getUserContext()).setAllAlphaSearchPerformed(true);
		}
		FacesUtils.setRequestAttribute("InquiryRequest", inquiryReq);
		FacesUtils.setSessionAttribute("NameSearch", nameSearch);
		return "NAME_SEARCH";
	}
	
	private String performTaxIdSearch(String taxId, String companyCode)
			throws DataAccessException, BusinessException {	
		AprModel requestData = (AprModel) getBean("aprModel");
		requestData.setTaxNumber(taxId);
		List<AprModel> aprList= getDetailedSearchService().selectByTaxIdFromAPR(getUserContext(), requestData); 
		if (aprList.isEmpty()) {
			errorUtil.addBundleMessage("no_Tax");
			return "DETAILED_SEARCH";
		}

		((PPlusUserContext)getUserContext()).clearContext();
		Producer request = (Producer)getBean("producer");
		request.setCompanyCode(aprList.get(0).getCompanyCode());
		request.setMstrAgentId(aprList.get(0).getMstrAgentId());
		request.setProducerId(aprList.get(0).getAgentId());
		ServiceParam param = buildServiceParam();
		Producer producer = getDetailedSearchService().findProducer(param,request);

		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		sessionData.initTax(producer);

		((PPlusUserContext)getUserContext()).setTaxId(taxId);
		
		if (!StringUtils.hasText(taxTypeOfSearch))
			taxTypeOfSearch = "PRODUCERS";
		
		((PPlusUserContext)getUserContext()).setCompanyCode(companyCode);
		((PPlusUserContext) getUserContext()).setTypeOfSearch(taxTypeOfSearch);
		
		// Set active tab as null on initial search as quick tabs need to be display only on demand.
		//quickTabBackingBean.setActiveTab("ClassicSearchSlider");
		quickTabBackingBean.setActiveTab(null);
		((PPlusUserContext) getUserContext()).setCrdNo("");
		
		return ((PPlusUserContext)getUserContext()).getTypeOfSearch();
	}
	
	private String performNpnSearch(String npn, String companyCode) throws DataAccessException, BusinessException {
		MprModel requestData = (MprModel) getBean("mprModel");
		requestData.setNationalProdNo(npn);
		List<MprModel> mprList = new ArrayList<MprModel>();
		mprList = getDetailedSearchService().selectByNpnFromMPR(getUserContext(), requestData);
		if (mprList.isEmpty()) {
			errorUtil.addBundleMessage("no_Npn");
			return "DETAILED_SEARCH";
		}
		if (mprList.size() > 0) {
			for (int i = 0; i < mprList.size(); i++) {

				AprModel requestData1 = (AprModel) getBean("aprModel");
				if (!mprList.get(i).getTaxNumber().equalsIgnoreCase("")) {
					requestData1.setTaxNumber(mprList.get(i).getTaxNumber());
				} else if (!mprList.get(i).getCorpTaxNumber().equalsIgnoreCase("")) {
					requestData1.setTaxNumber(mprList.get(i).getCorpTaxNumber());
				}
				List<AprModel> aprList = getDetailedSearchService().selectByTaxIdFromAPR(getUserContext(),
						requestData1);
				if (aprList.isEmpty()) {
					errorUtil.addBundleMessage("no_Tax");
					return "DETAILED_SEARCH";
				}

				((PPlusUserContext) getUserContext()).clearContext();
				Producer request = (Producer) getBean("producer");
				request.setCompanyCode(aprList.get(0).getCompanyCode());
				request.setMstrAgentId(aprList.get(0).getMstrAgentId());
				request.setProducerId(aprList.get(0).getAgentId());
				ServiceParam param = buildServiceParam();
				Producer producer = getDetailedSearchService().findProducer(param, request);

				PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
				sessionData.initNpn(producer);

				((PPlusUserContext) getUserContext()).setTaxId(mprList.get(i).getTaxNumber());
			}
		}
		if (!StringUtils.hasText(npnTypeOfSearch))
			npnTypeOfSearch = "PRODUCERS";

		((PPlusUserContext) getUserContext()).setCompanyCode(companyCode);
		((PPlusUserContext) getUserContext()).setTypeOfSearch(npnTypeOfSearch);
		((PPlusUserContext) getUserContext()).setCrdNo("");

		// Set active tab as null on initial search as quick tabs need to be display
		// only on demand.
		// quickTabBackingBean.setActiveTab("ClassicSearchSlider");
		quickTabBackingBean.setActiveTab(null);

		return ((PPlusUserContext) getUserContext()).getTypeOfSearch();

	}
	
	/**
	 * Perform CRD search and add producer to context.
	 * 
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 **/
	public String performCrdNoSearch(String crdNo, String companyCode)
			throws DataAccessException, ServiceManagerException, BusinessException {
		AprModel requestData = (AprModel) getBean("aprModel");
		requestData.setCrdNumber(crdNo);
		List<AprModel> aprList = new ArrayList<AprModel>();
		aprList = getDetailedSearchService().selectByCrdFromAPR(getUserContext(), requestData);

		if (aprList.isEmpty()) {
			errorUtil.addBundleMessage("no_Crd");
			return "DETAILED_SEARCH";
		}
		if (aprList.size() > 0) {
			for (int i = 0; i < aprList.size(); i++) {

				AprModel requestData1 = (AprModel) getBean("aprModel");
				if (!aprList.get(i).getTaxNumber().equalsIgnoreCase("")) {
					requestData1.setTaxNumber(aprList.get(i).getTaxNumber());
				} else if (!aprList.get(i).getCorpTaxNumber().equalsIgnoreCase("")) {
					requestData1.setTaxNumber(aprList.get(i).getCorpTaxNumber());
				}
				List<AprModel> aprList1 = getDetailedSearchService().selectByTaxIdFromAPR(getUserContext(),
						requestData1);
				if (aprList1.isEmpty()) {
					errorUtil.addBundleMessage("no_Tax");
					return "DETAILED_SEARCH";
				}

				((PPlusUserContext) getUserContext()).clearContext();
				Producer request = (Producer) getBean("producer");
				request.setCompanyCode(aprList.get(0).getCompanyCode());
				request.setMstrAgentId(aprList.get(0).getMstrAgentId());
				request.setProducerId(aprList.get(0).getAgentId());
				ServiceParam param = buildServiceParam();
				Producer producer = getDetailedSearchService().findProducer(param, request);

				PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
				sessionData.initCrd(producer);

				((PPlusUserContext) getUserContext()).setTaxId(aprList.get(i).getTaxNumber());
			}
		}
		if (!StringUtils.hasText(crdTypeOfSearch))
			crdTypeOfSearch = "PRODUCERS";

		((PPlusUserContext) getUserContext()).setCompanyCode(companyCode);
		((PPlusUserContext) getUserContext()).setCrdNo(crdNo);
		((PPlusUserContext) getUserContext()).setTypeOfSearch(crdTypeOfSearch);

		// Set active tab as null on initial search as quick tabs need to be display
		// only on demand.
		// quickTabBackingBean.setActiveTab("ClassicSearchSlider");
		quickTabBackingBean.setActiveTab(null);
		return ((PPlusUserContext) getUserContext()).getTypeOfSearch();
	}

	/**
	 * Determines whether the Contracts exist or not for the entered Producer
	 * Id.
	 * 
	 * @return boolean <code>true</code> if contract exists, otherwise
	 *         <code>false</code>.
	 * 
	 * @throws BusinessException
	 * @throws DataAccessException
	 */
	private boolean isContractExist(String company, String producerId) throws DataAccessException, BusinessException {
		ContractModel contractModel = (ContractModel) getBean("contractModel");
		contractModel.init(getUserContext());
		contractModel.setCompanyCode(company);
		contractModel.setAgentId(DAOUtils.getJustifiedString(producerId.trim().toUpperCase(), 10));

		List contractList = ((DetailedSearchService) getService("detailedSearchService"))
				.selectListFromCONTRACT(getUserContext(), contractModel);
		if (!contractList.isEmpty())
			return true;
		return false;
	}
	
	/**
	 * An override of the base class is provided in order to add logic required to sort
	 * the dropdown options.
	 * 
	 * @return A list of options to populate the dropdown <em>Type of Search</em>
	 *         in the Producer tab of Classic Search Quick Tab.
	 */
	@Override
	public List<SelectItem> getProducerTypeOfSearchOptions() {
		@SuppressWarnings("unchecked")
		List<SelectItem> options = super.getProducerTypeOfSearchOptions();
		PropertyComparator.sort(options, new MutableSortDefinition("label", true, true));
		options = getPageOptionsWithAccessAuthority("PRODUCER", options);
		return options;
	}
	
	/**
	 * An override of the base class is provided in order to add logic required to sort
	 * the dropdown options.
	 * 
	 * @return A list of options to populate the dropdown <em>Type of Search</em>
	 *         in the Policy tab of Classic Search Quick Tab.
	 */
	@Override
	public List<SelectItem> getAccountTypeOfSearchOptions() {
		@SuppressWarnings("unchecked")
		List<SelectItem> options = super.getAccountTypeOfSearchOptions();
		PropertyComparator.sort(options, new MutableSortDefinition("label", true, true));
		options = getPageOptionsWithAccessAuthority("POLICY", options);
		// Account type of search also includes the Case type of Pages, so need to add those
		// Case pages only which have the access authority
		options = getPageOptionsWithAccessAuthority("CASE", options);
		return options;
	}
	
	/**
	 * Build list of choices for taxTypeOfSearch.
	 * @return the list of choices.
	 */
	@Override
	public List<SelectItem> getTaxTypeOfSearchOptions() {
		@SuppressWarnings("unchecked")
		List<SelectItem> options = super.getTaxTypeOfSearchOptions();
		PropertyComparator.sort(options, new MutableSortDefinition("label", true, true));
		options = getPageOptionsWithAccessAuthority("TAX",options);
		// Tax type of search also includes Producer type of Pages, so need to add those
		// Producer pages only which have the access authority
		options = getPageOptionsWithAccessAuthority("PRODUCER",options);
		return options;
	}
	
	/**
	 * Build list of choices for officeTypeOfSearch.
	 * @return the list of choices.
	 */
	@Override
	public List<SelectItem> getOfficeTypeOfSearchOptions() {
		@SuppressWarnings("unchecked")
		List<SelectItem> options = super.getOfficeTypeOfSearchOptions();
		PropertyComparator.sort(options, new MutableSortDefinition("label", true, true));
		options = getPageOptionsWithAccessAuthority("OFFICE",options);
		return options;
	}
	
	/**
	 * Remove those pages which don't have the access authority from the list of available page options
	 * 
	 * @param typeOfPage
	 *            Identifies the Type of Page (PRODUCER, POLICY, CASE, TAX, OFFICE , TEMPLATE)
	 * @param options
	 *            List of all the available page options
	 * @return List<SelectItem> of the page options having the access authority
	 */
	private List<SelectItem> getPageOptionsWithAccessAuthority(String typeOfPage,
			List<SelectItem> options) {
		
		Map<String, String> notAccessiblePageCache = ((PPlusSessionData) getSessionData()).getNotAccessiblePageCache();
		Set<String> notAccessiblePageSet = new HashSet<String>();
		
		for (Map.Entry<String, String> entry : notAccessiblePageCache.entrySet()) {
			if (entry.getKey().contains(typeOfPage)) {
				if (typeOfPage.equalsIgnoreCase("POLICY")) {
					if ("COVERAGE/SEQUENCE".contains(entry.getValue().toUpperCase())) {
						notAccessiblePageSet.add("COVERAGE/SEQUENCE");
						continue;
					}
				}
				notAccessiblePageSet.add(entry.getValue().toUpperCase());
			}
		}
		
		if(notAccessiblePageSet.contains("POLICY USER INTERFACE"))
			notAccessiblePageSet.add("USER INTERFACE");
		if(notAccessiblePageSet.contains("POLICY SUMMARY"))
			notAccessiblePageSet.add("SUMMARY");
		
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