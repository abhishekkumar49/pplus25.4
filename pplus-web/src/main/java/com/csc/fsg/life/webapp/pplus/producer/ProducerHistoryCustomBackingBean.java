package com.csc.fsg.life.webapp.pplus.producer;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.faces.application.NavigationHandler;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.ValueChangeEvent;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AgthistAhfs1Model;
import com.csc.fsg.life.pplus.arch.bo.AgthistAhfs1ModelImpl;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.Ahfs1Model;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ProducerHistoryService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: ENH1119, T0180, PP1402-55, PP1402-31, PP1402-81, ENH1267, PPLUS-2375, PPLUS-2425, ENH1294, ENH1291,
 *  PPLUSDEV-8587, ENH1349 */

public class ProducerHistoryCustomBackingBean
	extends ProducerHistoryBackingBean
{
	private String oneHistory_SelectedRow_Pos;
	private QuickTabBackingBean quickTabBackingBean;
	private boolean isFromProducerDetail = false;
	private static final String searchAllOptionInd = "SEARCHALLOPTIONIND";
	private static final String searchTypeObj = "SEARCHTYPEOBJ";
	private FacesErrorUtil errorUtil = null;
	private String page = FIRST_PAGE;
	
	private static final String FIRST_PAGE = "F";
	private static final String NEXT_PAGE = "N";
	private static final String PREVIOUS_PAGE = "P";
	

	/**
	 * Getter method for <code>quickTabBackingBean</code>
	 * 
	 * @return quickTabBackingBean
	 */
	public QuickTabBackingBean getQuickTabBackingBean() { return quickTabBackingBean; }
	
	/**
	 * Setter method for <code>quickTabBackingBean</code>
	 * @param qt
	 */
	public void setQuickTabBackingBean(QuickTabBackingBean qt) { quickTabBackingBean = qt; }
	
	/**
	 * Default constructor.
	 * 
	 */
	public ProducerHistoryCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerHistoryDetailCustom");
	}
	
	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 * If there is an exception during initialization.
	 */
	public void init() throws BusinessException {
		boolean isInitialized = isInitialized();
		super.init();
		
		if(FacesUtils.getSessionAttribute(searchTypeObj)!= null){
			setSearchType(FacesUtils.getSessionAttribute(searchTypeObj).toString());
			FacesUtils.removeSessionAttribute(searchTypeObj);
		}

		if (getAgthistAhfs1ModelSelectedRows().equals("") && !isInitialized) {
			PPlusUserContext context = (PPlusUserContext) getUserContext();
			context.setMode(PPlusUserContext.MODE_PRODUCER);
			Producer producer = context.getCurrentProducer();

			// If isFromProducerDetail is true, the user is navigating
			// from Producer History Detail page, which in turn had been
		    // displayed from the Policy History page.
			isFromProducerDetail = isParameterMapPresent();
			AgthistModel detailKey = null;
			if (isFromProducerDetail) {
				detailKey = buildSearchInputFromDetailDisplay();
				if (detailKey != null) {
					search();
					highlightEvent(detailKey);
				} else
					setSearchTypeOption("B");
			} else {
				AgthistAhfs1ModelImpl requestData = new AgthistAhfs1ModelImpl();
				requestData.setCompanyCode(producer.getCompanyCode());
				requestData.setAgentId(producer.getProducerId());

				// Get the last 30 days worth of history
				GregorianCalendar gc = new GregorianCalendar();
				gc.add(Calendar.MONTH, -1);
				requestData.setProcessDateBegin(gc.getTime());

				if (FacesUtils.getSessionAttribute(searchAllOptionInd) == null
						|| !FacesUtils.getSessionAttribute(searchAllOptionInd).toString().equalsIgnoreCase("YES")) {
					setSearchTypeOption("B");
					setStartDate(gc.getTime());
					setEndDate(new Date());
					setDateType("PD");
					requestData.setProcessDateEnd(getEndDate());
				}

				try {
					if (FacesUtils.getSessionAttribute(searchAllOptionInd) != null
							&& FacesUtils.getSessionAttribute(searchAllOptionInd).toString().equalsIgnoreCase("YES")) {
						requestData.setProcessDateBegin(null);
					}
					requestData.setPage(FIRST_PAGE);
					ProducerHistoryService service = (ProducerHistoryService) getService("producerHistoryService");
					if (searchType.equals("PO")) {
						agthistAhfs1Model = service.getProducerHistoryRecords(requestData, context);
					} else if (searchType.equals("DO")) {
						agthistAhfs1Model = service.getDistributionHistoryRecords(requestData, context);
					} else if (searchType.equals("PD")) {
						agthistAhfs1Model = service.getProducerHistoryAndDistributionHistoryRecords(requestData, context);
					}
					
					if (agthistAhfs1Model != null && agthistAhfs1Model.size() > 0) {
						updateHistoryRecord();
					}

					FacesUtils.removeSessionAttribute(searchAllOptionInd);
				} catch (BusinessException e) {
					FacesUtils.addErrorMessages(e);
					e.printStackTrace();
				}
			}
			
			if (agthistAhfs1Model == null)
				agthistAhfs1Model = new ArrayList<AgthistAhfs1Model>();

		}
	}
	
	/**
	 * Make any necessary adjustments to the input key data, to ensure, 
	 * that when the event index list is displayed, it includes 
	 * the row corresponding to the detail event display, which this page 
	 * is navigating from. 
	 * 
	 * 
	 * @return AgthistModel
	 */
	private AgthistModel buildSearchInputFromDetailDisplay()
		throws BusinessException
	{
		@SuppressWarnings("unchecked")
		Map<String, AgthistModel> parameters = (Map<String, AgthistModel>) getParametersMap();
		AgthistModel model = parameters.get(ProducerHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY);
		Map<String, ProducerHistoryCustomBackingBean> searchParam = (Map<String, ProducerHistoryCustomBackingBean>) getParametersMap();
		ProducerHistoryCustomBackingBean prodHist  = searchParam.get(ProducerHistoryDetailCustomBackingBean.PRODUCER_SEARCH_CRITERIA_KEY);
		if(prodHist != null){
			if(prodHist.getTrxCode() != null && !prodHist.getTrxCode().equals(""))	
				setTrxCode(prodHist.getTrxCode());
		
			if(prodHist.getHistoryPolicyNumber() != null && !prodHist.getHistoryPolicyNumber().equals(""))
				setHistoryPolicyNumber(prodHist.getHistoryPolicyNumber());
		
			if(prodHist.getProfile() != null && !prodHist.getProfile().equals(""))
				setProfile(prodHist.getProfile());
		
			if(prodHist.getDistAcct() != null && !prodHist.getDistAcct().equals(""))
				setDistAcct(prodHist.getDistAcct());
		
			if(prodHist.getDistrProdId() != null && !prodHist.getDistrProdId().equals(""))
				setDistrProdId(prodHist.getDistrProdId());
		
			if(prodHist.getPayorProdId() != null && !prodHist.getPayorProdId().equals(""))
				setPayorProdId(prodHist.getPayorProdId());
		
			if(prodHist.getDateType() != null && !prodHist.getDateType().equals(""))
				setDateType(prodHist.getDateType());
		
			if(prodHist.getStartDate() != null && !prodHist.getStartDate().equals(""))
				setStartDate(prodHist.getStartDate());
		
			if(prodHist.getEndDate() != null && !prodHist.getEndDate().equals(""))
				setEndDate(prodHist.getEndDate());
		
			if(prodHist.getPlan() != null && !prodHist.getPlan().equals(""))
				setPlan(prodHist.getPlan());
		
			if(prodHist.getSearchType() != null && !prodHist.getSearchType().equals(""))
				setSearchType(prodHist.getSearchType());
		
			if(prodHist.getSearchTypeOption() != null && !prodHist.getSearchTypeOption().equals(""))
				setSearchTypeOption(prodHist.getSearchTypeOption());
		
			return model;
		}	
		else
			return null;
	}

	/**
	 * Highlight the row corresponding to the event identified 
	 * by <em>detailKey</em>.
	 * 
	 * @param detailKey
	 */
	private void highlightEvent(AgthistModel detailKey)
	{
		@SuppressWarnings("unchecked")
		List<AgthistAhfs1Model> events = getAgthistAhfs1ModelTableModel();
		
		// Find the row corresponding to the event identified by detailKey.
		int idx = -1;
		for (int i = 0, n = events.size(); i < n; i++)
		{
			AgthistAhfs1Model event = events.get(i);
			if (isEqual(event.getType(), "PROD")
			 && isEqual(event.getCompanyCode(), detailKey.getCompanyCode())
			 && isEqual(event.getPolicyNumber(), detailKey.getPolicyNumber())
			 && isEqual(event.getPolicyFileCode(), detailKey.getPolicyFileCode())
			 && isEqual(event.getAgentId(), detailKey.getAgentId())
			 && isEqual(event.getAgentFileCode(), detailKey.getAgentFileCode()))
			{
				idx = i;
				break;
			}
		}
		
		// Set data scroller to display the applicable table page, 
		// and highlight the row corresponding to the identified event.
		if (idx >= 0)
		{
			//getAgthistAhfs1ModelData().setFirst((idx / pageSize) * pageSize);
			int pageSize = getAgthistAhfs1ModelTableComponent().getRows();
			int pageNo = (idx / pageSize) + 1;
			setAgthistAhfs1ModelDataScrollerPage(pageNo);
			setAgthistAhfs1ModelSelectedRows("AgthistAhfs1Model_" + idx);
		}
	}

	/**
     * Populated the data when main Index is selected
     *
     * @param event
	 * @throws BusinessException 
	 * @throws DataAccessException 
     */
	public void agthistAhfs1ModelSelectedRowChanged(ValueChangeEvent event) throws DataAccessException, BusinessException {
		AgthistAhfs1Model record = null;
		UIComponent component = event.getComponent();
		if(component instanceof UIInput) {
			UIInput input = (UIInput)component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		oneHistory_SelectedRow_Pos = getAgthistAhfs1ModelSelectedRows();

		if (!oneHistory_SelectedRow_Pos.trim().equalsIgnoreCase(""))
			record = (AgthistAhfs1Model) getAgthistAhfs1ModelSelectedObject();

		if (record != null) {
			if (record.getType().equals("PROD")) {
				 // AGTHIST Record detail
				buildHistoryDetailKey(record);

				FacesContext facesContext = FacesContext.getCurrentInstance();
				NavigationHandler navigator = facesContext.getApplication().getNavigationHandler();
				navigator.handleNavigation(facesContext, null, "PRODUCER_HISTORY_DETAIL");
				facesContext.renderResponse();
			} else {
				// AHFS1 Record detail
				Ahfs1Model ahfs1ModelImpl = (Ahfs1Model) getBean("ahfs1Model");
				ahfs1ModelImpl.setCompanyCode(record.getCompanyCode());
				ahfs1ModelImpl.setPolicyNumber(record.getPolicyNumber());
				ahfs1ModelImpl.setPolicyFileCode(record.getPolicyFileCode());
				ahfs1ModelImpl.setAgentId(record.getAgentId());
				ahfs1ModelImpl.setAgentFileCode(record.getAgentFileCode());
				ahfs1ModelImpl.setDistribAgentId(record.getDistribAgentId());
				ahfs1ModelImpl.setDistribFileCode(record.getDistribFileCode());
				ahfs1ModelImpl.setDistribAcctId(record.getDistribAcctId());

				ahfs1Model = ((ProducerHistoryService) getService("producerHistoryService"))
						.selectByPrimaryKeyAhfs1Model(ahfs1ModelImpl, getUserContext());

				/** Render The Page */
				FacesContext
						.getCurrentInstance()
						.getApplication()
						.getNavigationHandler()
						.handleNavigation(FacesContext.getCurrentInstance(), null, "AgthistAhfs1ModelDistributionDetails");
				FacesContext.getCurrentInstance().renderResponse();
			}
		}
	}
	
	/**
	 * Build key information for navigation to Producer History Detail page.
	 * 
	 * @param record
	 */
	private void buildHistoryDetailKey(AgthistAhfs1Model record)
	{
		Map<String, Object> param = new HashMap<String, Object>();
		AgthistModel keyModel = (AgthistModel) getBean("agthistModel");
		keyModel.setCompanyCode(record.getCompanyCode());
		keyModel.setPolicyNumber(record.getPolicyNumber());
		keyModel.setPolicyFileCode(record.getPolicyFileCode());
		keyModel.setProcessDte(record.getProcessDate());
		keyModel.setAgentId(record.getAgentId());
		keyModel.setAgentFileCode(record.getAgentFileCode());
		keyModel.setReversalCode(record.getReversalCode());
		//begin abansal21 *** adding "plan" to producer history detail page 
		if(record.getPayEvent().trim().equalsIgnoreCase("AX"))
			keyModel.setBonusPlanId(record.getBonusPlanId());// only for AX events
		else keyModel.setBonusPlanId("");
		//end abansal21 *** adding "plan" to producer history detail page 
		param.put(ProducerHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY, keyModel);
		
		//cache history search criteria keys
		cacheSearchCriteria(param);
		bindParametersMap(param);
		isFromProducerDetail = true;
	}
	
	/**
	 *  Cache the History Search Criteria
	 * @param param
	 */
	private void cacheSearchCriteria(Map<String, Object> param) {
		ProducerHistoryCustomBackingBean prodHist = (ProducerHistoryCustomBackingBean)FacesUtils.getManagedBean("ProducerHistoryBackingBean");
		prodHist.setSearchTypeOption(getSearchTypeOption());
		if (getTrxCode()!=null && !getTrxCode().trim().equals(""))
			prodHist.setTrxCode(getTrxCode());
		
		if (getHistoryPolicyNumber()!=null && !getHistoryPolicyNumber().equals(""))
			prodHist.setHistoryPolicyNumber(getHistoryPolicyNumber());
		
		if (getProfile()!=null && !getProfile().equals(""))
			prodHist.setProfile(getProfile());
		
		if (getDistAcct()!=null && !getDistAcct().equals(""))
			prodHist.setDistAcct(getDistAcct());
		
		if (getDistrProdId()!=null && !getDistrProdId().equals(""))
			prodHist.setDistrProdId(getDistrProdId());
		
		if (getPayorProdId()!=null && !getPayorProdId().equals(""))
			prodHist.setPayorProdId(getPayorProdId());
		
		if (getDateType()!=null && !getDateType().equals(""))
			prodHist.setDateType(getDateType());
		
		if (getStartDate()!=null && !getStartDate().equals(""))
			prodHist.setStartDate(getStartDate());
		
		if (getEndDate()!=null && !getEndDate().equals(""))
			prodHist.setEndDate(getEndDate());
		
		if (getPlan()!=null && !getPlan().equals(""))
			prodHist.setPlan(getPlan());
		
		if (getSearchType()!=null && !getSearchType().equals(""))
			prodHist.setSearchType(getSearchType());
		
		param.put(ProducerHistoryDetailCustomBackingBean.PRODUCER_SEARCH_CRITERIA_KEY, prodHist);
	}
	
	/**
	 * Respond to a click on the <em>Non-Financial</em> button.
	 *
	 * @return String literal used for JSF navigation.
	 */
	public String processNonFinancial()
	{
		return "NONFINANCIALDETAILS";
	}
	
	/**
	 * Executed when the user clicks "Search" button
	 */
	public List<AgthistAhfs1Model> search() 
	{
		/*if (agthistAhfs1Model != null && agthistAhfs1Model.size() > 0)
			agthistAhfs1Model.clear();*/
		
		if (page.equalsIgnoreCase(FIRST_PAGE)) {
			enableNextBtn = null;
			enablePrevBtn = null;
		}
		
		PPlusUserContext puc= (PPlusUserContext)getUserContext();
		((PPlusUserContext)getUserContext()).setMode(PPlusUserContext.MODE_PRODUCER);
		Producer p = puc.getCurrentProducer();
	
		UserContext context = getUserContext();

		AgthistAhfs1ModelImpl requestData = new AgthistAhfs1ModelImpl();
		requestData.setCompanyCode(p.getCompanyCode());
		requestData.setAgentId(p.getProducerId());
		
		if(getSearchTypeOption().equalsIgnoreCase("B"))
		//Begin *** abansal21 *** 4/9/2010
		{
			if(getPlan()!=null &&!(getPlan().trim().equalsIgnoreCase("00")))
				//requestData.setBonusPlanId(DAOUtils.getJustifiedString(getPlan().trim().toUpperCase(), 8));
				requestData.setBonusPlanId(getPlan().trim().toUpperCase());
		}
		//End *** abansal21 *** 4/9/2010
		
		//
		// determine items used in the search
		//
		if (trxCode!=null && !trxCode.trim().equals(""))
		{
			requestData.setPayEvent(trxCode);
		}
		
		if (historyPolicyNumber!=null && !historyPolicyNumber.equals(""))
		{
			requestData.setPolicyNumber(historyPolicyNumber);
		}
		
		if (profile!=null && !profile.equals(""))
		{
			requestData.setProfile(profile);
		}
		
		if (distAcct!=null && !distAcct.equals(""))
		{
			requestData.setDistribAcctId(distAcct);
			requestData.setIsDistributionDriven("T"); // make producer records subject to distribution related fields
		}
		
		if (payorProdId!=null && !payorProdId.equals(""))
		{
			// TODO: Implement payorProdId
			//requestData.setPolicyNumber(payorProdId);
		}
		
		if (distrProdId!=null && !distrProdId.equals(""))
		{
			requestData.setDistribAgentId(distrProdId);
			requestData.setIsDistributionDriven("T"); // make producer records subject to distribution related fields
		}
		
		if (payorProdId!=null && !payorProdId.equals(""))
		{
			requestData.setPayorAgentId(payorProdId);
			requestData.setIsDistributionDriven("T"); // make producer records subject to distribution related fields
		}
		
		if ((dateType!=null && dateType.equals("ED"))||(dateType!=null && dateType.equals("SD")))
		{
			// Search based on Effective Date on the AGTHIST records
			requestData.setEffectiveDateBegin(startDate);
			requestData.setEffectiveDateEnd(endDate);
		} 
		else if ((dateType!=null && dateType.equals("PD"))||(dateType!=null && dateType.equals("SD")))
		{
			// Search based on the Process/Posting Date on the AGTHIST/AHFS1
			requestData.setProcessDateBegin(startDate);
			requestData.setProcessDateEnd(endDate);
		}
		requestData.setPage(page);
		try {

			if (searchType.equals("PO")) {
				setProducerHistoryPagingKeys(requestData);
				agthistAhfs1Model = ((ProducerHistoryService) getService("producerHistoryService"))
						.getProducerHistoryRecords(requestData, context);
			} else if (searchType.equals("DO")) {
				setProducerDistHistoryPagingKeys(requestData);
				agthistAhfs1Model = ((ProducerHistoryService) getService("producerHistoryService"))
						.getDistributionHistoryRecords(requestData, context);
			} else if (searchType.equals("PD")) {
				setProducerDistHistoryPagingKeys(requestData);
				agthistAhfs1Model = ((ProducerHistoryService) getService("producerHistoryService"))
						.getProducerHistoryAndDistributionHistoryRecords(requestData, context);
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		
		if (agthistAhfs1Model == null)
			agthistAhfs1Model = new ArrayList<AgthistAhfs1Model>();
		
		if (agthistAhfs1Model != null && agthistAhfs1Model.size() > 0) {
			updateHistoryRecord();
		}
		
		// Set the first to 0 as we need to show the 1st page on fetching the
		// new set of records.
		getAgthistAhfs1ModelTableComponent().setFirst(0);
		page = FIRST_PAGE;
		return agthistAhfs1Model;
	}	
	
	private void updateHistoryRecord() {
		if (agthistAhfs1Model.size() > 400) {
			agthistAhfs1Model.remove(agthistAhfs1Model.size() - 1);
			if (page.equalsIgnoreCase(FIRST_PAGE)) {
				errorUtil.addBundleMessage("search_refinement_required");
				enablePrevBtn = "N";
			} else
				enablePrevBtn = "Y";
				
			enableNextBtn = "Y";
		} else {
			if (page.equalsIgnoreCase(FIRST_PAGE)) {
				enablePrevBtn = "N";
				enableNextBtn = "N";
			} else if (page.equalsIgnoreCase(NEXT_PAGE)) {
				enablePrevBtn = "Y";
				enableNextBtn = "N";
			} else if (page.equalsIgnoreCase(PREVIOUS_PAGE)) {
				enablePrevBtn = "N";
				enableNextBtn = "Y";
			}
		}

		// Reverse the list, since previous page records are fetched by descending order of key columns.
		if (page.equalsIgnoreCase(PREVIOUS_PAGE)) {
			Collections.reverse(agthistAhfs1Model);
		}

		for (int i = 0; i < agthistAhfs1Model.size(); i++) {
			Double otherAmount = ((AgthistAhfs1Model) agthistAhfs1Model.get(i)).getOtherRealAmount();
			String type = ((AgthistAhfs1Model) agthistAhfs1Model.get(i)).getType();
			if (searchType.equals("DO")) {
				if (otherAmount == null) {
					((AgthistAhfs1Model) agthistAhfs1Model.get(i)).setPaymentAccount("");
				}
			}
			if (searchType.equals("PO") || searchType.equals("PD")) {
				if (otherAmount == 0.00) {
					((AgthistAhfs1Model) agthistAhfs1Model.get(i)).setPaymentAccount("");
				}
			}
			if (searchType.equals("PD")) {
				if (type.equalsIgnoreCase("DIST")) {
					((AgthistAhfs1Model) agthistAhfs1Model.get(i)).setDistributionInd("");
				}
			}
		}
	}
	
	public void getNextSetOfRecords() {
		page = NEXT_PAGE;
		setDateType(SelectHelper.getDefaultValue(getUserContext(), "ProducerHistorySearchByOptions"));
		search();
	}

	public void getPreviousSetOfRecords() {
		page = PREVIOUS_PAGE;
		setDateType(SelectHelper.getDefaultValue(getUserContext(), "ProducerHistorySearchByOptions"));
		search();
	}
	
	
	/**
	 * Respond to a click on the <em>Producer History</em> button.
	 * 
	 * Navigate to the history page.
	 */
	public void backToIndex() {
		
		if(!oneHistory_SelectedRow_Pos.equals(""))
			setAgthistAhfs1ModelSelectedRows(oneHistory_SelectedRow_Pos);
		
		/** Render The Page */
		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(), null, "HISTORY");
		FacesContext.getCurrentInstance().renderResponse();

	}
/**	
	public String licenseBtnClick() {
		showPage = "LISC" ;
		if(getLicenseModelSelectedObject() != null)
			return "LICENSES";
		else
		{
			FacesUtils.addErrorMessage("Please Select atleast one license before processing UPDATE");
			return "" ;
		}
	}	
**/
	
	/**
	 * Respond to a click on the <em>Cancel</em> button.
	 * 
	 * Cancel any changes and change the state of the page to its initial State
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		if (super.isInitialized()) {
			FacesUtils.resetManagedBean("ProducerHistoryBackingBean");
		}
		return "HISTORY";
	}
	 
	/**
	* Respond to a value change on the <code>searchTypeOption</code> radio group.
	*
	*  Reset Search Criteria
	*/
	public void searchOptionChanged(ValueChangeEvent event) {
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		} else if (phaseId.equals(PhaseId.UPDATE_MODEL_VALUES)){
			
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
			
			FacesUtils.setSessionAttribute(searchTypeObj, getSearchType());
			if (getSearchTypeOption().equalsIgnoreCase("A")) {
				FacesUtils.resetManagedBean("ProducerHistoryBackingBean");
				FacesUtils.setSessionAttribute(searchAllOptionInd, "YES");
			}
			else {
				FacesUtils.removeSessionAttribute(searchAllOptionInd);
				agthistAhfs1Model = new ArrayList();
			}
			resetSearchCriteria();
			FacesUtils.redirectPage(FacesUtils.getCurrentViewId());
			FacesContext.getCurrentInstance().renderResponse();
			
		}
	}
	 
	/**
	*  Reset Search Criteria on change of the <code>searchTypeOption</code> radio group
	*/
	private void resetSearchCriteria(){
		setTrxCode("");
		setHistoryPolicyNumber("");
		setProfile("");
		setDistAcct("");
		setDistrProdId("");
		setPayorProdId("");
		setDateType(null);
		setStartDate(null);
		setEndDate(null);
		page = FIRST_PAGE;
		enableNextBtn = null;
		enablePrevBtn = null;
		showReversalsOnly = false;
	}
	
	/**
	 * @return A flag indicating whether the <em>History Detail</em> 
	 *         button should be rendered.
	 */
	public boolean isProducerHistoryDetailButtonVisible()
	{
		return isFromProducerDetail && !agthistAhfs1Model.isEmpty() && getAgthistAhfs1ModelSelectedObject() != null;
	}
	
	/**
	 * Respond to a click on the <em>History Detail</em> button.
	 * 
	 * @return A string literal used for JSF navigation.
	 */
	public String showProducerHistoryDetail()
	{
		AgthistAhfs1Model row = getAgthistAhfs1ModelSelectedObject();
		
		if (row == null)
		{
			return null;
		}
		else
		{
			buildHistoryDetailKey(row);
			return "PRODUCER_HISTORY_DETAIL";
		}
	}
	
	/**
	 * A utility method used to determine if two Strings are equal, taking into account the
	 *  possibility that one or both of them may be null.
	 * 
	 * @param s1
	 * @param s2
	 *  
	 * @return boolean true if the two strings are equal or false. 
	 */
	private boolean isEqual(String s1, String s2) {
		if (s1 == null && s2 == null)
			return true;
		
		if (s1 == null || s2 == null)
			return false;
		
		return s1.trim().equalsIgnoreCase(s2.trim());
	}
	
	/**
	 * A utility method used to determine if two integers are equal, taking into account
	 *  the possibility that one or both of them may be null.
	 * 
	 * @param i1
	 * @param i2
	 *  
	 * @return boolean true if the two integers are equal or false. 
	 */
	private boolean isEqual(Integer i1, Integer i2) {
		if (i1 == null && i2 == null)
			return true;
		
		if (i1 == null || i2 == null)
			return false;
		
		return i1.equals(i2);
	}
	
	public String exportAllRecords() {
		List<AgthistAhfs1Model> listProd = fetchProdData();
		createExcelSheetForHistoryData(listProd);
		return null;
	}

	private void createExcelSheetForHistoryData(List<AgthistAhfs1Model> listProd) {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Producer History");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1, listProd);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Producer History Data.xlsx");
			workbook.write(os);
			os.flush();
			os.close();
			FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
	}
	
	@Override
	public String generateExcelFileToExportAgthistAhfs1ModelData() {
		createExcelSheetForHistoryData(getAgthistAhfs1ModelTableModel());
		return "success";
	}

    /**
     * Add columns in the excel sheet.
     * 
     * @param sheet
     * @param rowNum
     *            row number in which columns need to be added.
     */
	private void addColumnsInExcelSheet(Sheet sheet, int rowNum) {
		List<String> columnNames = new ArrayList<String>();
		columnNames.add("Type");
		columnNames.add("Policy");
		columnNames.add("Proc Date");
		columnNames.add("Event");
		columnNames.add("Rev");
		columnNames.add("Contra");
		columnNames.add("Prod ID");
		columnNames.add("Profile");
		columnNames.add("Distrib Prod ID");
		columnNames.add("Distrib %");
		columnNames.add("Paid");
		columnNames.add("Dist");
		columnNames.add("Statement Date");
		columnNames.add("Amount");
		columnNames.add("Real Amount-Other");
		columnNames.add("Distr +/-");
		columnNames.add("Distr Acct ID");
		columnNames.add("Eff Date");

		Cell cell = null;
		Row row = sheet.createRow(rowNum++);
		for (int i = 0; i < columnNames.size(); i++) {
			cell = row.createCell(i);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(columnNames.get(i));
		}
	}
	
    /**
     * Add rows in the excel sheet.
     * 
     * @param sheet
     * @param rowNum
     *            Starting index of row from which all rows need to be added.
     */
	private void addRowsInExcelSheet(Sheet sheet, int rowNum, List<AgthistAhfs1Model> listProd) {

		if (searchType.equals("PO")) {
		
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < listProd.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getType());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getPolicyNumber());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(listProd.get(i).getProcessDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getPayEvent());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getReversalCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getContraPremiumInd());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getAgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getProfile());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getDistribAgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getDistribPercent());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getPayInd());

			cell = row.createCell(colNum++);
			cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getDistributionInd());
			
			cell = row.createCell(colNum++);
			cell.setCellValue(DateHelper.toFormattedString(listProd.get(i).getReleaseDte()));
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			if (listProd.get(i).getRealAmountPaid() != null)
				cell.setCellValue(String.format("%.2f", listProd.get(i).getRealAmountPaid()));
			else
				cell.setCellValue("");

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			if (listProd.get(i).getOtherRealAmount() != null)
				cell.setCellValue(String.format("%.2f", listProd.get(i).getOtherRealAmount()));
			else
				cell.setCellValue("");
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getAmountSign());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getDistribAcctId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(listProd.get(i).getEffectiveDate()));
		}
		} else if (searchType.equals("DO")) {
			Row row = null;
			Cell cell = null;
			for (int i = 0; i < listProd.size(); i++) {
				int colNum = 0;
				row = sheet.createRow(rowNum++);
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getType());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getPolicyNumber());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(DateHelper.toFormattedString(listProd.get(i).getProcessDate()));

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getPayEvent());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getReversalCode());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getContraPremiumInd());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getAgentId());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getProfile());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getDistribAgentId());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getDistribPercent());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getPayInd());
				
				cell = row.createCell(colNum++);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getDistributionInd());
				
				cell = row.createCell(colNum++);
				cell.setCellValue(DateHelper.toFormattedString(listProd.get(i).getReleaseDte()));

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				if (listProd.get(i).getRealAmountPaid() != null)
					cell.setCellValue(String.format("%.2f", listProd.get(i).getRealAmountPaid()));
				else
					cell.setCellValue("");
				
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				if (listProd.get(i).getOtherRealAmount() != null)
				cell.setCellValue(String.format("%.2f", listProd.get(i).getOtherRealAmount()));
				else
					cell.setCellValue("");
				
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getAmountSign());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getDistribAcctId());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(DateHelper.toFormattedString(listProd.get(i).getEffectiveDate()));
			}
			
		} else if (searchType.equals("PD")) {
			Row row = null;
			Cell cell = null;
			for (int i = 0; i < listProd.size(); i++) {
				int colNum = 0;
				row = sheet.createRow(rowNum++);
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getType());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getPolicyNumber());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(DateHelper.toFormattedString(listProd.get(i).getProcessDate()));

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getPayEvent());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getReversalCode());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getContraPremiumInd());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getAgentId());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getProfile());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getDistribAgentId());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getDistribPercent());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getPayInd());

				cell = row.createCell(colNum++);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getDistributionInd());
				
				cell = row.createCell(colNum++);
				cell.setCellValue(DateHelper.toFormattedString(listProd.get(i).getReleaseDte()));
				
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				if (listProd.get(i).getRealAmountPaid() != null)
					cell.setCellValue(String.format("%.2f", listProd.get(i).getRealAmountPaid()));
				else
					cell.setCellValue("");
				
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				if (listProd.get(i).getOtherRealAmount() != null)
				cell.setCellValue(String.format("%.2f", listProd.get(i).getOtherRealAmount()));
				else
					cell.setCellValue("");
				
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getAmountSign());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AgthistAhfs1Model) listProd.get(i)).getDistribAcctId());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(DateHelper.toFormattedString(listProd.get(i).getEffectiveDate()));
			}
		}
	}
    
    private List<AgthistAhfs1Model> fetchProdData() {
    	//AgthistAhfs1ModelImpl requestData = (AgthistAhfs1ModelImpl) getBean("agthistAhfs1ModelImpl");
    	AgthistAhfs1ModelImpl requestData = new AgthistAhfs1ModelImpl();
    	PPlusUserContext context = (PPlusUserContext) getUserContext();
    	Producer producer = context.getCurrentProducer();
    	requestData.setCompanyCode(producer.getCompanyCode());
    	requestData.setAgentId(producer.getProducerId());
        List<AgthistAhfs1Model> listProd = new ArrayList<AgthistAhfs1Model>();
        if(getSearchTypeOption().equalsIgnoreCase("B"))
    		//Begin *** abansal21 *** 4/9/2010
    		{
    			if(getPlan()!=null &&!(getPlan().trim().equalsIgnoreCase("00")))
    				//requestData.setBonusPlanId(DAOUtils.getJustifiedString(getPlan().trim().toUpperCase(), 8));
    				requestData.setBonusPlanId(getPlan().trim().toUpperCase());
    		}
    		//End *** abansal21 *** 4/9/2010
    		
    		//
    		// determine items used in the search
    		//
    		if (trxCode!=null && !trxCode.trim().equals(""))
    		{
    			requestData.setPayEvent(trxCode);
    		}
    		
    		if (historyPolicyNumber!=null && !historyPolicyNumber.equals(""))
    		{
    			requestData.setPolicyNumber(historyPolicyNumber);
    		}
    		
    		if (profile!=null && !profile.equals(""))
    		{
    			requestData.setProfile(profile);
    		}
    		
    		if (distAcct!=null && !distAcct.equals(""))
    		{
    			requestData.setDistribAcctId(distAcct);
    			requestData.setIsDistributionDriven("T"); // make producer records subject to distribution related fields
    		}
    		
    		if (payorProdId!=null && !payorProdId.equals(""))
    		{
    			// TODO: Implement payorProdId
    			//requestData.setPolicyNumber(payorProdId);
    		}
    		
    		if (distrProdId!=null && !distrProdId.equals(""))
    		{
    			requestData.setDistribAgentId(distrProdId);
    			requestData.setIsDistributionDriven("T"); // make producer records subject to distribution related fields
    		}
    		
    		if (payorProdId!=null && !payorProdId.equals(""))
    		{
    			requestData.setPayorAgentId(payorProdId);
    			requestData.setIsDistributionDriven("T"); // make producer records subject to distribution related fields
    		}
    		
    		if ((dateType!=null && dateType.equals("ED"))||(dateType!=null && dateType.equals("SD")))
    		{
    			// Search based on Effective Date on the AGTHIST records
    			requestData.setEffectiveDateBegin(startDate);
    			requestData.setEffectiveDateEnd(endDate);
    		} 
    		else if ((dateType!=null && dateType.equals("PD"))||(dateType!=null && dateType.equals("SD")))
    		{
    			// Search based on the Process/Posting Date on the AGTHIST/AHFS1
    			requestData.setProcessDateBegin(startDate);
    			requestData.setProcessDateEnd(endDate);
    		}
    		
    	requestData.setPage("A");
		ProducerHistoryService service = (ProducerHistoryService) getService("producerHistoryService");
		try{
		if (searchType.equals("PO")) {
			
			listProd = service.getProducerHistoryRecords(requestData, context);
		} else if (searchType.equals("DO")) {
			
			listProd = service.getDistributionHistoryRecords(requestData, context);
		} else if (searchType.equals("PD")) {
			
			listProd = service.getProducerHistoryAndDistributionHistoryRecords(requestData, context);
		}
        } catch (DataAccessException e) {
              if (e.getCause() instanceof SQLException) {
            	  String sqlState = ((SQLException) e.getCause()).getSQLState();
            	  FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
              } else {
            	  e.printStackTrace();
            	  FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
              }
        } catch (BusinessException e) {
              FacesUtils.addErrorMessages(e);
        }
		return listProd ;
    }
    
    private void setProducerHistoryPagingKeys(AgthistAhfs1Model model) {
		if (agthistAhfs1Model != null && agthistAhfs1Model.size() > 0) {
			if (page.equalsIgnoreCase(NEXT_PAGE)) {
				AgthistAhfs1Model lastRecord = (AgthistAhfs1Model)agthistAhfs1Model.get(agthistAhfs1Model.size() - 1);
				model.setCompanyCodePagingKey(lastRecord.getCompanyCode());
				model.setPolicyNumberPagingKey(lastRecord.getPolicyNumber());
				model.setPolicyFileCodePagingKey(lastRecord.getPolicyFileCode());
				model.setAgentIdPagingKey(lastRecord.getAgentId());
				model.setAgentFileCodePagingKey(lastRecord.getAgentFileCode());
			} else if (page.equalsIgnoreCase(PREVIOUS_PAGE)) {
				AgthistAhfs1Model firstRecord = (AgthistAhfs1Model)agthistAhfs1Model.get(0);
				model.setCompanyCodePagingKey(firstRecord.getCompanyCode());
				model.setPolicyNumberPagingKey(firstRecord.getPolicyNumber());
				model.setPolicyFileCodePagingKey(firstRecord.getPolicyFileCode());
				model.setAgentIdPagingKey(firstRecord.getAgentId());
				model.setAgentFileCodePagingKey(firstRecord.getAgentFileCode());
			}
			agthistAhfs1Model.clear();
		}
	}
    
    private void setProducerDistHistoryPagingKeys(AgthistAhfs1Model model) {
		if (agthistAhfs1Model != null && agthistAhfs1Model.size() > 0) {
			if (page.equalsIgnoreCase(NEXT_PAGE)) {
				AgthistAhfs1Model lastRecord = (AgthistAhfs1Model)agthistAhfs1Model.get(agthistAhfs1Model.size() - 1);
				model.setCompanyCodePagingKey(lastRecord.getCompanyCode());
				model.setPolicyNumberPagingKey(lastRecord.getPolicyNumber());
				model.setPolicyFileCodePagingKey(lastRecord.getPolicyFileCode());
				model.setAgentIdPagingKey(lastRecord.getAgentId());
				model.setAgentFileCodePagingKey(lastRecord.getAgentFileCode());
				model.setDistributionAgentPagingKey(lastRecord.getDistribAgentId());
				model.setDistributionAgentFileCodePagingKey(lastRecord.getDistribFileCode());
				model.setDistributionAccountIdPagingKey(lastRecord.getDistribAcctId());
			} else if (page.equalsIgnoreCase(PREVIOUS_PAGE)) {
				AgthistAhfs1Model firstRecord = (AgthistAhfs1Model)agthistAhfs1Model.get(0);
				model.setCompanyCodePagingKey(firstRecord.getCompanyCode());
				model.setPolicyNumberPagingKey(firstRecord.getPolicyNumber());
				model.setPolicyFileCodePagingKey(firstRecord.getPolicyFileCode());
				model.setAgentIdPagingKey(firstRecord.getAgentId());
				model.setAgentFileCodePagingKey(firstRecord.getAgentFileCode());
				model.setDistributionAgentPagingKey(firstRecord.getDistribAgentId());
				model.setDistributionAgentFileCodePagingKey(firstRecord.getDistribFileCode());
				model.setDistributionAccountIdPagingKey(firstRecord.getDistribAcctId());
			}
			agthistAhfs1Model.clear();
		}
	}
    
    @Override
	public List getAgthistAhfs1ModelTableModel() {
		List valuesBO = getAgthistAhfs1Model();

		// Build a new list so sorting doesn't affect business object.
		agthistAhfs1ModelTableModel = new ArrayList();
		for (int i = 0; i < valuesBO.size(); i++) {
			AgthistAhfs1Model model = (AgthistAhfs1Model) valuesBO.get(i);
			if (showReversalsOnly && model.getReversalCode() != null && (model.getReversalCode().equalsIgnoreCase("R") || model.getReversalCode().equalsIgnoreCase("S")))
				agthistAhfs1ModelTableModel.add(model);
			else if (!showReversalsOnly)
				agthistAhfs1ModelTableModel.add(model);
		}

		// Sort list
		agthistAhfs1ModelSorter.sort(agthistAhfs1ModelTableModel);

		return agthistAhfs1ModelTableModel;
	}
    
    public void showReversalOnlyChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		// Set the first to 0 as we need to show the 1st page on fetching the
		// new set of records.
		getAgthistAhfs1ModelTableComponent().setFirst(0);
		page = FIRST_PAGE;
		setAgthistAhfs1ModelSelectedRows("");
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);

		FacesContext.getCurrentInstance().renderResponse();
	}
    
    
}
