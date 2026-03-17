package com.csc.fsg.life.webapp.pplus.policy;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.faces.application.NavigationHandler;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.exception.InvalidParameterException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PolHistPremiumModel;
import com.csc.fsg.life.pplus.arch.bo.PolHistPremiumModelImpl;
import com.csc.fsg.life.pplus.arch.bo.PolhistValidationModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_AdvanceModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_asset_based_commModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_contract_changeModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_coverage_addModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_policy_addModel;
import com.csc.fsg.life.pplus.arch.service.PolicyHistoryService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.RestoreArchiveRecords;
import com.csc.fsg.life.webapp.pplus.producer.ProducerHistoryDetailCustomBackingBean;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: T0180, PP1402-31, PP1402-81, T0202, T0199, ENH1267, ENH1273, PPLUS-3303, PPLUS-3305, PPLUS-3315, PPLUS-3783, PPLUS-4065 ,PPLUSDEV-5643 ,
 * PPLUSDEV-6020, PPLUSDEV-6019, PPLUSDEV-6976, PPLUSDEV-12831, PPLUSDEV-15013 */
				
/*
 * Basic backing bean for the PolicyHistory event.
 * Modified by vverma on 04/17/2009 for enhancement Number ENH955 Database Normalization
 * 
 */
public class PolicyHistoryCustomBackingBean extends PolicyHistoryBackingBean {

	private static final String ACCOUNT_HISTORY_DETAIL_BOOKMARK = "AgthistModel";
	protected Object trxObject;
	private boolean isFromProducerDetail = false;
	private FacesErrorUtil errorUtil = null;
	private Map<String, Object> parameterMap = null;
	
	/**
	 * Default constructor.
	 */
	public PolicyHistoryCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.pplus.policy.PolicyHistoryCustom");
	}

	public Object getTrxObject() {
		return trxObject;
	}

	public void setTrxObject(Object obj) {
		trxObject = obj;
	}

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 *             If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();

		isFromProducerDetail = isParameterMapPresent();
		AgthistModel detailKey = null;
		if (isFromProducerDetail){
			parameterMap = (Map<String, Object>) getParametersMap();
			detailKey = buildSearchInputFromDetailDisplay();
		}
		populatePolicyHistoryIndex(getSearchType());

		if (detailKey!=null){		
		if (isFromProducerDetail) {
			highlightEvent(detailKey);
			scrollInstruction = ACCOUNT_HISTORY_DETAIL_BOOKMARK;
		 }
		}
	}

	/**
	 * Make any necessary adjustments to the input key data, to ensure, that
	 * when the event index list is displayed, it includes the row corresponding
	 * to the detail event display, which this page is navigating from.
	 */
	private AgthistModel buildSearchInputFromDetailDisplay()
			throws BusinessException {
		@SuppressWarnings("unchecked")
		Map<String, AgthistModel> parameters = (Map<String, AgthistModel>) getParametersMap();
		AgthistModel model = parameters
				.get(ProducerHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY);
		// Show reversals, because at this point it is not possible to tell
		// whether or not the original Policy-level event was a reversal.
		showReversals = true;
		return model;
	}

	/**
	 * Highlight the Policy History, and Producer History rows corresponding to
	 * the event identified by <em>detailKey</em>.
	 */
	private void highlightEvent(AgthistModel detailKey)
			throws BusinessException {

		List<PolHistPremiumModel> policyEvents = getPolHistPremiumModelTableModel();
		// Find the Policy History row corresponding to the event identified by
		// detailKey.
		int index = 0;
		int count=0;
		for (PolHistPremiumModel policyEvent : policyEvents) {
			index++;
			if (isEqual(policyEvent.getPolicyNumber(), detailKey
					.getPolicyNumber())
					&& isEqual(policyEvent.getFileCode(), detailKey
							.getPolicyFileCode())) {
				count++;
				
			}
			if(count>0)
				break;
		}

		if (index == 0)
			return;

		// Set data scroller to display the applicable table page, and highlight
		// the Policy History row corresponding to the identified event.

		//getPolHistPremiumModelData().setFirst((index / pageSize) * pageSize);
		int pageSize = getPolHistPremiumModelTableComponent().getRows();
		int pageNo = (index / pageSize) + 1;
		setPolHistPremiumModelDataScrollerPage(pageNo);
		setPolHistPremiumModelSelectedRows("PolHistPremiumModel_" + ((index-1)-(pageNo-1)*10));
		getPolHistPremiumModelSelectedObject();
		// Retrieve the list of matching Producer History events.

		populateProducerHistoryIndex();
		
	}

	/**
	 * A utility method used to determine if two integers are equal, taking into
	 * account the possibility that one or both of them may be null.
	 */

	private boolean isEqual(Integer s1, Integer s2) {
		if (s1 == null && s2 == null)
			return true;
		
		if (s1 == null || s2 == null)
			return false;
		
		return s1.toString().trim().equalsIgnoreCase(s2.toString().trim());
	}

	
	/**
	 * A utility method used to determine if two Strings are equal, taking into
	 * account the possibility that one or both of them may be null.
	 */
	private boolean isEqual(String s1, String s2) {
		if (s1 == null && s2 == null)
			return true;
		
		if (s1 == null || s2 == null)
			return false;
		
		return s1.trim().equalsIgnoreCase(s2.trim());
	}
	
	/**
	 * A utility method used to determine if two dates are equal, taking into
	 * account the possibility that one or both of them may be null.
	 */
	private boolean isEqual(Date d1, Date d2) {
		if (d1 == null && d2 == null)
			return true;

		if (d1 == null || d2 == null)
			return false;

		return DateHelper.toInt(d1) == DateHelper.toInt(d2);
	}


	/**
	 * Populate the Policy History data in the index
	 * @throws InvalidParameterException 
	 * 
	 */
	private void populatePolicyHistoryIndex(String searchType) throws InvalidParameterException {
		AgthistModel model=(AgthistModel)getBean("agthistModel");
		Map<String, AgthistModel> parameters = (Map<String, AgthistModel>) getParametersMap();
		if(parameters!=null){
		 model = parameters.get(ProducerHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY);}

		polHistPremiumModel.clear();
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		PolicyCommission polComm = context.getCurrentPolicy();
		setArchiveDate(polComm.getArchiveDate());
		try {

			PolHistPremiumModel request = (PolHistPremiumModel) getBean("polHistPremiumModel");			
			request.setCompanyCode(polComm.getCompanyCode());
			request.setPolicyNumber(polComm.getPolicyNumber());
			List<PolHistPremiumModel> indexRows = ((PolicyHistoryService) getService("policyHistoryService"))
					.getPolicyHistoryIndexRecords(request, context);

			polHistPremiumModel = new ArrayList<PolHistPremiumModel>();

			for (PolHistPremiumModel indexRow : indexRows) {
				// Checks if a custom search needs to be done.
				if (searchType.equalsIgnoreCase("B")) {
					if (getDateSearchType() != null) {
						if (getDateSearchType().equalsIgnoreCase("E")) {
							if (indexRow.getEffectiveDate() == null || getStartDate() == null || getEndDate() == null)
								continue;

							if (indexRow.getEffectiveDate().before(getStartDate())
									|| indexRow.getEffectiveDate().after(getEndDate()))
								continue;
						} else if (getDateSearchType().equalsIgnoreCase("P")) {
							if (indexRow.getProcessDate() == null || getStartDate() == null || getEndDate() == null)
								continue;

							if (indexRow.getProcessDate()
									.before(getStartDate())
									|| indexRow.getProcessDate().after(
											getEndDate()))
								continue;
						}
					}

					if ((getCoverageSeqCode() == null
							|| getCoverageSeqCode().equalsIgnoreCase("All") || indexRow
							.getCoverageSequenceNo().equalsIgnoreCase(
									getCoverageSeqCode()))
							&& (getEvents() == null
									|| getEvents().equalsIgnoreCase("")
									|| getEvents().trim().equalsIgnoreCase("") || getEvents()
									.equalsIgnoreCase(indexRow.getTrxCode().trim())))
						polHistPremiumModel.add(indexRow);
				} else {
					polHistPremiumModel.add(indexRow);
				}
			}
			if(parameters!=null){
			for(int i=0;i<polHistPremiumModel.size();i++)
			{
				PolHistPremiumModel obj=new PolHistPremiumModelImpl();
				obj=(PolHistPremiumModel)polHistPremiumModel.get(i);
				if(model!=null){
					if(obj.getFileCode().toString().equalsIgnoreCase(model.getPolicyFileCode().toString()))
					{
						setPolHistPremiumModelSelectedRows("PolHistPremiumModel_" + i);
					}
				}
			}
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
	}

	/**
	 * Populate the Producer History data in the index
	 * 
	 */
	private void populateProducerHistoryIndex() {
		
		AgthistModel inquiryRequest = (AgthistModel) getBean("agthistModel");		
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		PolicyCommission policyCommissionRecord = ((PPlusUserContext) getUserContext())
				.getCurrentPolicy();
		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setPolicyNumber(DAOUtils.getJustifiedString(
					policyCommissionRecord.getPolicyNumber().trim(), 15));
			inquiryRequest
					.setPolicyFileCode(getPolHistPremiumModelSelectedObject()
							.getFileCode());

			agthistModel = ((PolicyHistoryService) getService("policyHistoryService"))
					.getfetchProducerHistoryRecords(inquiryRequest, context);

		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessage(e.getMessage());
		} catch (BusinessException e) {
			for (BusinessMessage message : e.getMessages()) {
				if (!message.getCode().equalsIgnoreCase("C504"))
					FacesUtils.addErrorMessage(message.getMessage());
			}

		} finally {

			if (polHistPremiumModel == null)
				polHistPremiumModel = new ArrayList<PolHistPremiumModel>();
		}
	}

	/**
	 * Search option changed
	 * 
	 */
	public void searchOptionChanged(ValueChangeEvent event) {
		
		UIComponent component = event.getComponent();
		
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getSearchType().equalsIgnoreCase("A")) {
			agthistModel.clear();
			emptyfillDetails();			
			try {
				populatePolicyHistoryIndex("A");
			} catch (InvalidParameterException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		agthistModel.clear();
		emptyfillDetails();
		polHistPremiumModelDataClearSelectedPage();
		setPolHistPremiumModelSelectedRows("");
		resetSearchCriteria();
		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"POLHISTORY");
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Reversal Ind. CheckBox click event
	 * 
	 * @param event
	 * @throws BusinessObjectException
	 */
	public void showReversalIndChanged(ValueChangeEvent event)
			throws BusinessObjectException {

		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		polHistPremiumModelDataClearSelectedPage();
		setPolHistPremiumModelSelectedRows("");
		agthistModelDataClearSelectedPage();
		setAgthistModelSelectedRows("");
	}
	
	/**
	 * Restore Archived History Records
	 * 
	 */	
	public String restoreHistoryRecords() {
		ServiceParam param = buildServiceParam();
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		PolicyCommission polComm = context.getCurrentPolicy();
		RestoreArchiveRecords restoreArcRecords =(RestoreArchiveRecords)getBean("restoreArchiveRecords");
		
		try {
			restoreArcRecords.setCompanyCode(context.getCompanyCode());
			restoreArcRecords.setPolicyNumber(DAOUtils.getJustifiedString(
					polComm.getPolicyNumber().trim(), 15));
		    ((PolicyHistoryService) getService("policyHistoryService")).restoreHistoryRecords(param, restoreArcRecords);
			FacesUtils.addInfoMessage(errorUtil.getMessage("restore_archive_records"));
			polComm.setArchiveDate(null);
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);	
		} catch (BusinessException e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);	
		}
		FacesUtils.resetManagedBean("PolicyHistoryBackingBean");
		return "POLHISTORY";
	}

	@Override
	public List<PolHistPremiumModel> getPolHistPremiumModelTableModel()
	{
		@SuppressWarnings("unchecked")
		List<PolHistPremiumModel> allRows = super.getPolHistPremiumModelTableModel();
		if (showReversals)
			return allRows;	

		List<PolHistPremiumModel> visibleRows = new ArrayList<PolHistPremiumModel>();
		for (PolHistPremiumModel row : allRows)
			if(!(row.getReversalCode().equalsIgnoreCase("R")|| row.getReversalCode().equalsIgnoreCase("S")))
			
				visibleRows.add(row);

		polHistPremiumModelTableModel = visibleRows;
		return visibleRows;
		
	} 
	
	/**
	 * Process Search with search type
	 * 
	 */
	public void processSearch() {
		if (getSearchType().equalsIgnoreCase("B")) {
			if (preSearchValidation())
			
			polHistPremiumModelDataClearSelectedPage();
			setPolHistPremiumModelSelectedRows("");
			agthistModelDataClearSelectedPage();
			setAgthistModelSelectedRows("");
			agthistModel.clear();
			emptyfillDetails();
			try {
				populatePolicyHistoryIndex("B");
			} catch (InvalidParameterException e) {
				e.printStackTrace();
			}
		}
		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"POLHISTORY");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	public String processNonFinancial()
	{
		return "POLNONFINANCIAL";
	}
	/**
	 * Process Reverse event
	 * 
	 */	
	public String processReverseEvent() {
		PolHistPremiumModel data = getPolHistPremiumModelSelectedObject();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		ServiceParam param = buildServiceParam();
		String event = data.getTrxCode();

		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setRecordType("P");// for event reversal
			inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(data
					.getPolicyNumber().trim(), 15));
			inquiryRequest.setPolicyFileCode(data.getFileCode().longValue());
			inquiryRequest.setHistoryProcessDate(data.getProcessDate());

			trxObject = ((PolicyHistoryService) getService("policyHistoryService")).inquiryTrxArea(param, inquiryRequest);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}
		// CPK, CPW, CHR, CPH
		if (event.equalsIgnoreCase("Cpw")) {
			/** Render The Page */
			return "ProducerChange";
		} else if (event.equalsIgnoreCase("Cpd")) {
			/** Render The Page */
			return "ADVANCESPOL";
		} else if (event.equalsIgnoreCase("Cpk")) {
			/** Render The Page */
			return "ADJUSTMENT";
		} else if (event.equalsIgnoreCase("Cph")) {
			/** Render The Page */
			return "ProducerReplacement";
		} else if (event.equalsIgnoreCase("Chr")) {
			/** Render The Page */
			return "HierarchyReplacement";
		}
		// else if (event.equalsIgnoreCase("Na")) {
		// /** Render The Page */
		// return "DEPOSITS" ;
		// }

		return "POLHISTORY";
	}

	/**
	 * Validations for the Dates
	 * 
	 */

	private boolean preSearchValidation() {
		boolean result = true;

		if (getSearchType().equalsIgnoreCase("B")) {
			if (!(getDateSearchType() == null || getDateSearchType().equals(""))) {
				if (getStartDate() == null || getStartDate().equals("")) {
					FacesUtils.addErrorMessage("startDate", errorUtil.getMessage("invalid_strt_dte"));
					result = false;
				}

				if (getEndDate() == null || getEndDate().equals("")) {
					FacesUtils.addErrorMessage("endDate", errorUtil.getMessage("invalid_end_dte"));
					result = false;
					
				}

				if (getStartDate() != null && getEndDate() != null) {
					if (getStartDate() != null && getStartDate().after(getEndDate())) {
						FacesUtils.addErrorMessage("endDate", errorUtil.getMessage("end_dte_lt_strt_dte"));
						result = false;
					}
				}
			}
		}
		return result;
	}

	/**
	 * Populated the data when Producer History Index is selected
	 * 
	 */

	public void agthistModelSelectedRowChanged(ValueChangeEvent event) {
		AgthistModel record = null;
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (!getAgthistModelSelectedRows().trim().equalsIgnoreCase(""))
			record = getAgthistModelSelectedObject();

		if (record != null) {

			buildHistoryDetailKey(record);
			FacesContext facesContext = FacesContext.getCurrentInstance();
			NavigationHandler navigator = facesContext.getApplication()
					.getNavigationHandler();
			navigator.handleNavigation(facesContext, null,
					"PRODUCER_HISTORY_DETAIL");
		} else {

			populateProducerHistoryIndex();
			FacesContext.getCurrentInstance().getApplication()
					.getNavigationHandler().handleNavigation(
							FacesContext.getCurrentInstance(), null,
							"AgthistAhfs1ModelDistributionDetails");
			FacesContext.getCurrentInstance().renderResponse();
		}

		agthistModelDataClearSelectedPage();
		setAgthistModelSelectedRows("");
		if (parameterMap != null) {
			AgthistModel model = (AgthistModel) parameterMap.get(ProducerHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY);
			if(model != null)
				bindParametersMap(parameterMap);
		}
	}

	/**
	 * Populated the data when Policy History Index is selected Data populated
	 * in the Producer History Index Data populated in the Policy details
	 * fields.
	 * 
	 */

	public void polHistPremiumModelSelectedRowChanged(ValueChangeEvent event) {
		/**
		 * User selected a record from the Policy index... show them the detail
		 */

		PolHistPremiumModel record = null;
		setAdvanceBasics(null);
		setTargetBasicForAdvance(null);
		setPremiumBasicsForAdvance(null);
		setMipBasicsForAdvance(null);
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		scrollInstruction = ACCOUNT_HISTORY_DETAIL_BOOKMARK;
		String PolHistPremiumModel_SelectedRows = getPolHistPremiumModelSelectedRows();
		

		if (!PolHistPremiumModel_SelectedRows.trim().equalsIgnoreCase(""))
			record = getPolHistPremiumModelSelectedObject();

		if (record != null) {
			fillDetails(record);
			if (isValidationErrorsExist()) {
				hasValidationErrors = true;
			} else {
				hasValidationErrors = false;
			}

			String trxCode = record.getTrxCode();
			record.setTrxCode(trxCode.trim());

			setPlanCode("");
			setNumberOfLives("");
			setIssueState("");
			
			if (record.getTrxCode().equalsIgnoreCase("EA")
					|| record.getTrxCode().equalsIgnoreCase("ER")
					|| record.getTrxCode().equalsIgnoreCase("NEA")
					|| record.getTrxCode().equalsIgnoreCase("RPEA")) {
				setPolHistoryDetails();
			}
			if (record.getTrxCode().equalsIgnoreCase("GS")
					|| record.getTrxCode().equalsIgnoreCase("NGS")){	
			setCoverageHistoryDetails();
			}			
			if (record.getTrxCode().equalsIgnoreCase("LCI")) {
				setHistoryDetails();
			}
			if (record.getTrxCode().equalsIgnoreCase("ABC")) {
			    setPolicyAssetBasedCommHistoryDetails();
			}
			if(record.getTrxCode().equalsIgnoreCase("FA") ||
					record.getTrxCode().equalsIgnoreCase("AA")||
					record.getTrxCode().equalsIgnoreCase("NAA")){
				//System.out.println("call your method here");
				setPolicyHistoryAdvacnceDetails();
			}
			
			populateProducerHistoryIndex();
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
			.handleNavigation(FacesContext.getCurrentInstance(), null, "POLHISTORY");
			FacesContext.getCurrentInstance().renderResponse();
		}
	}

	public boolean isValidationErrorsExist() {

		List<PolhistValidationModel> validationErrors = getPolhistValidationErrors();
		if (validationErrors != null && validationErrors.size() > 0)
			return true;
		else
			return false;

	}
	
	public List<PolhistValidationModel> getPolhistValidationErrors() {

		PolhistValidationModel model = (PolhistValidationModel) getBean("polhistValidationModel");
		PolHistPremiumModel selectedObject = getPolHistPremiumModelSelectedObject();
		PPlusUserContext context = (PPlusUserContext) getUserContext();

		try {
			model.setCompanyCode(getUserContext().getCompanyCode());
			model.setPolicyNumber(DAOUtils.getJustifiedString(selectedObject.getPolicyNumber().trim(), 15));
			model.setFileCode(selectedObject.getFileCode());

			return ((PolicyHistoryService) getService("policyHistoryService")).getValidationErrors(model, context);

		} catch (BusinessException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			return null;
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
			return null;
		}
	}
	
	/**
	 * Build key information for navigation to Producer History Detail page.
	 */
	private void buildHistoryDetailKey(AgthistModel record) {
		AgthistModel keyModel = (AgthistModel) getBean("agthistModel");
		keyModel.setCompanyCode(getUserContext().getCompanyCode());
		keyModel.setPolicyNumber(record.getPolicyNumber());
		keyModel.setPolicyFileCode(new Integer(record.getPolicyFileCode()
				.intValue()));
		keyModel.setProcessDte(record.getProcessDte());
		keyModel.setAgentId(record.getAgentId());
		keyModel.setAgentFileCode(new Integer(record.getAgentFileCode()
				.intValue()));

		Map<String, AgthistModel> param = new HashMap<String, AgthistModel>();
		param.put(ProducerHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY,
				keyModel);
		bindParametersMap(param);
		isFromProducerDetail = true;
	}
	
	/**
	 * Resetting the fields for Search options
	 * 
	 */

	private void resetSearchCriteria() {
		setCoverageSeqCode("");
		setEvents("");
		setDateSearchType(null);
		setStartDate(null);
		setEndDate(null);
	}

	/**
	 * Build list of choices for coverageSeqCode. *
	 * 
	 * @return the list of choices.
	 */
	@Override
	public List<SelectItem> getCoverageSeqCodeOptions() {
		List<SelectItem> covSeqList = new ArrayList<SelectItem>();

		covSeqList.add(new SelectItem("All", "All"));
		int counter = ((PPlusUserContext)getUserContext()).getCurrentPolicy().getCoverageCounter().intValue();
		for (int i = 1; i <= counter; i++) {
			if (i < 10)
				covSeqList.add(new SelectItem("0" + new Integer(i).toString(),
						"0" + new Integer(i).toString()));
			else
				covSeqList.add(new SelectItem(new Integer(i).toString(),
						new Integer(i).toString()));
		}

		return covSeqList;
	}

	/**
	 * @return A flag indicating whether the <em>History Detail</em> button
	 *         should be rendered.
	 */
	public boolean isProducerHistoryDetailButtonVisible() {
		return isFromProducerDetail && !agthistModel.isEmpty()
				&& getPolHistPremiumModelSelectedObject()!= null;
	}

	/**
	 * Respond to a click on the <em>History Detail</em> button.
	 * 
	 * @return A string literal used for JSF navigation.
	 */
	public String showProducerHistoryDetail() {
		AgthistModel row = getAgthistModelSelectedObject();
		if (row == null) {
			return null;
		} else {
			buildHistoryDetailKey(row);
			AgthistModel model = (AgthistModel) parameterMap.get(ProducerHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY);
			if(model != null)
				bindParametersMap(parameterMap);
			scrollInstruction = ACCOUNT_HISTORY_DETAIL_BOOKMARK;
			return "PRODUCER_HISTORY_DETAIL";
		}

	}


	/**
	 * Fill the Policy detail fields
	 * 
	 */

	private void fillDetails(PolHistPremiumModel model) {

		setEffectiveDate(model.getEffectiveDate());
		setProcessDate(model.getProcessDate());
		setTrxCode(model.getTrxCode());
		setTrxAmount(model.getTrxAmount());
		if (model.getFundNumber()==null)
		{
			model.setFundNumber("");
		}			
		setFundNumber(model.getFundNumber().toString());
		setReversalFileCode(model.getReversalFileCode());
		if (model.getFileCode()==null)
		{
			model.setFileCode(0);
		}
		if (model.getReversalCode() != null && model.getReversalCode().trim().equals("R"))
			setBooleanReversalCode(true);
		else
			setBooleanReversalCode(false);
		
		setFileCode(model.getFileCode().toString());
		setCoverageSequenceNo(model.getCoverageSequenceNo());
		setAdmnPostNumber(model.getAdmnPostNumber());
		setBasisAmount(model.getBasisAmount());
		setContraPremiumInd(model.getContraPremiumInd());
		setTen35Ind(model.getTen35Indicator());
		setInsuredLastName(model.getInsuredLastName());
	}

	/**
	 * Empty the Policy detail fields
	 * 
	 */

	private void emptyfillDetails() {

		fillDetails((PolHistPremiumModel) getBean("polHistPremiumModel"));
		setPlanCode("");
		setNumberOfLives("");
		setIssueState("");
	}

	/**
	 * Setting the Policy details fields for the Transaction.
	 * 
	 */

	private void setPolHistoryDetails() {
		Polhist_policy_addModel polhistAddModel = null;
		Polhist_policy_addModel inquiryRequest = (Polhist_policy_addModel) getBean("polhist_policy_addModel");		
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		PolicyCommission policyCommissionRecord = ((PPlusUserContext) getUserContext())
				.getCurrentPolicy();
		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setPolicyNumber(DAOUtils.getJustifiedString(
					policyCommissionRecord.getPolicyNumber().trim(), 15));
			inquiryRequest.setFileCode(getPolHistPremiumModelSelectedObject()
					.getFileCode());

			polhistAddModel = (Polhist_policy_addModel) ((PolicyHistoryService) getService("policyHistoryService"))
					.getPolicyAddDetails(inquiryRequest, context);
			if (polhistAddModel != null) {
				setNumberOfLives(polhistAddModel.getNumberOfLives().toString());
				setIssueState(polhistAddModel.getIssueState());
				setPlanCode(polhistAddModel.getCoveragePlanCode());
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
		}
	}

	/**
	 * Setting the Policy details fields for the Transaction LCI
	 * 
	 */

	private void setHistoryDetails() {
		Polhist_contract_changeModel polContractModel = null;
		Polhist_contract_changeModel inquiryRequest = (Polhist_contract_changeModel) getBean("polhist_contract_changeModel");		
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		PolicyCommission policyCommissionRecord = ((PPlusUserContext) getUserContext())
				.getCurrentPolicy();
		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setPolicyNumber(DAOUtils.getJustifiedString(
					policyCommissionRecord.getPolicyNumber().trim(), 15));
			inquiryRequest.setFileCode(getPolHistPremiumModelSelectedObject()
					.getFileCode());

			polContractModel = (Polhist_contract_changeModel) ((PolicyHistoryService) getService("policyHistoryService"))
					.getPolicyContractDetails(inquiryRequest, context);
			if (polContractModel != null) {
				setIssueState(polContractModel.getIssueState());
				setNumberOfLives(polContractModel.getNumberOfLives().toString());
				setInsuredLastName(polContractModel.getInsuredLastName());
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
		}
	}

	/**
	 * Setting the Policy details fields for the Transaction GS And NGS
	 * 
	 */

	private void setCoverageHistoryDetails() {
		Polhist_coverage_addModel polCoverageModel = null;
		Polhist_coverage_addModel inquiryRequest = (Polhist_coverage_addModel) getBean("polhist_coverage_addModel");		
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		PolicyCommission policyCommissionRecord = ((PPlusUserContext) getUserContext())
				.getCurrentPolicy();
		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setPolicyNumber(DAOUtils.getJustifiedString(
					policyCommissionRecord.getPolicyNumber().trim(), 15));
			inquiryRequest.setFileCode(getPolHistPremiumModelSelectedObject()
					.getFileCode());

			polCoverageModel = (Polhist_coverage_addModel) ((PolicyHistoryService) getService("policyHistoryService"))
					.getPolicyCoverageDetails(inquiryRequest, context);
			if (polCoverageModel != null) {
				setIssueState(polCoverageModel.getCovIssueState());
				setPlanCode(polCoverageModel.getCoveragePlanCode());
				setInsuredLastName(polCoverageModel.getInsuredLastName());
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
		}
	}

	/**
	 * Setting the Policy details fields for the Transaction ABC
	 * 
	 */
	
	private void setPolicyAssetBasedCommHistoryDetails() {
		Polhist_asset_based_commModel polAssetBasedCommModel = null;
		Polhist_asset_based_commModel inquiryRequest = (Polhist_asset_based_commModel) getBean("polhist_asset_based_commModel");		
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		PolicyCommission policyCommissionRecord = ((PPlusUserContext) getUserContext())
				.getCurrentPolicy();
		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setPolicyNumber(DAOUtils.getJustifiedString(
					policyCommissionRecord.getPolicyNumber().trim(), 15));
			inquiryRequest.setFileCode(getPolHistPremiumModelSelectedObject()
					.getFileCode());

			polAssetBasedCommModel = (Polhist_asset_based_commModel) ((PolicyHistoryService) getService("policyHistoryService"))
					.getPolicyAssetBasedCommDetails(inquiryRequest, context);
			if (polAssetBasedCommModel != null) {				
				setPlanCode(polAssetBasedCommModel.getPlanCode());				
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
		}
	}
	
	/**
	 * Returns the JSF UI component for the PolhistValidationModel table.
	 * @return the JSF UI component for the PolhistValidationModel table.
	 */
	@Override
	public CustomHtmlDataTable getPolhistValidationModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("validationErrorInfoModalDialogForm:PolhistValidationModel"); 
	}
	
	/**
	 * Respond to a click on the <em>Validation Error Info</em> button 
	 * @return A String literal used for JSF navigation.
	 */
	public String showValidationErrors() {
		if (getPolHistPremiumModelSelectedObject() == null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_row_sel"));
			return "failure";
		}
		setIsValidationErrorInfoDialogVisible(true);
		polhistValidationModel.clear();
		polhistValidationModelDataClearSelectedPage();

		PolhistValidationModel request = (PolhistValidationModel) getBean("polhistValidationModel");
		PolHistPremiumModel selectedObject = getPolHistPremiumModelSelectedObject();
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		try {
			request.setCompanyCode(getUserContext().getCompanyCode());
			request.setPolicyNumber(DAOUtils.getJustifiedString(selectedObject.getPolicyNumber().trim(), 15));
			request.setFileCode(selectedObject.getFileCode());

			polhistValidationModel = ((PolicyHistoryService) getService("policyHistoryService"))
					.showValidationErrors(request, context);

			if (polhistValidationModel != null && polhistValidationModel.size() > 0) {
				for (int i = 0; i < polhistValidationModel.size(); i++) {
					PolhistValidationModel model = (PolhistValidationModel) polhistValidationModel.get(i);
					if (model.getErrorMessage() == null || model.getErrorMessage().trim().equals(""))
						model.setErrorMessage("ERROR NOT DEFINED IN BIZ RULES");
				}
			}
		} catch (ServiceManagerException e) {
			setIsValidationErrorInfoDialogVisible(false);
			FacesUtils.addErrorMessage(e.getMessage());
		} catch (BusinessException e) {
			setIsValidationErrorInfoDialogVisible(false);
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return "success";
	}

	public String submitModalDialog() throws BusinessObjectException {
		if (getIsValidationErrorInfoDialogVisible()) {
			setIsValidationErrorInfoDialogVisible(false);
			// Add only those components which needs to be rerendered on
			// submitting the Validation Error Information Modal Dialog.
			setComponentsToRerender(":mainform:hiddenPanelGroup");
		}
		return "success";
	}

	public String cancelModalDialog() {
		setIsValidationErrorInfoDialogVisible(false);
		return "success";
	}
	
	@Override
	public String generateExcelFileToExportPolHistPremiumModelData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Policy History Data");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
	        OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Policy History Data.xlsx");
	        workbook.write(os);
	        os.flush();
	        os.close();
	        FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		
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
		columnNames.add("Process Date");
		columnNames.add("Effective Date");
		columnNames.add("Event");
		columnNames.add("Rev");
		columnNames.add("Cv/Sq");
		columnNames.add("Contra");
		columnNames.add("Amount");
		columnNames.add("File Code");
		columnNames.add("Rev. Code");
		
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
	@SuppressWarnings("deprecation")
	private void addRowsInExcelSheet(Sheet sheet, int rowNum) {

		List<PolHistPremiumModel> policyList = getPolHistPremiumModelTableModel();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < policyList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(policyList.get(i).getProcessDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(policyList.get(i).getEffectiveDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolHistPremiumModel) policyList.get(i)).getTrxCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolHistPremiumModel) policyList.get(i)).getReversalCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolHistPremiumModel) policyList.get(i)).getCoverageSequenceNo());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolHistPremiumModel) policyList.get(i)).getContraPremiumInd());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			if (policyList.get(i).getTrxAmount() != null)
				cell.setCellValue(String.format("%.2f", policyList.get(i).getTrxAmount()));
			else
				cell.setCellValue("");

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolHistPremiumModel) policyList.get(i)).getFileCode().toString());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolHistPremiumModel) policyList.get(i)).getReversalFileCode().toString());
		}
	}
	
	@Override
	public String generateExcelFileToExportAgthistModelData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Producer History Data");
		addColumnsInExcelSheet1(sheet, 0);
		addRowsInExcelSheet1(sheet, 1);
		try {
	        OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Producer History Index Data.xlsx");
	        workbook.write(os);
	        os.flush();
	        os.close();
	        FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		
		return "success";
	}
	
	/**
	 * Add columns in the excel sheet.
	 * 
	 * @param sheet
	 * @param rowNum
	 *            row number in which columns need to be added.
	 */
	private void addColumnsInExcelSheet1(Sheet sheet, int rowNum) {
		List<String> columnNames = new ArrayList<String>();
		columnNames.add("Producer ID");
		columnNames.add("Profile");
		columnNames.add("Level");
		columnNames.add("Role");
		columnNames.add("Pay Type");
		columnNames.add("Amount");
		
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
	
	@SuppressWarnings("unchecked")
	private void addRowsInExcelSheet1(Sheet sheet, int rowNum) {

		List<AgthistModel> prodList = getAgthistModelTableModel();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < prodList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgthistModel) prodList.get(i)).getAgentId());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgthistModel) prodList.get(i)).getPaidAgentProfile());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgthistModel) prodList.get(i)).getPaidAgentLevel());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "RoleCode", prodList.get(i).getPaidAgtRoleCd()));
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgthistModel) prodList.get(i)).getTransId());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(String.format("%.2f", prodList.get(i).getAmountPaid()));
		}
	}
	
	@Override
	public String generateExcelFileToExportPolhistValidationModelData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Validation Error Info Data");
		addColumnsInValidationErrorExcelSheet(sheet, 0);
		addRowsInValidationErrorExcelSheet(sheet, 1);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Validation Error Info Data.xlsx");
			workbook.write(os);
			os.flush();
			os.close();
			FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "success";
	}

	/**
	 * Add columns in the excel sheet.
	 * 
	 * @param sheet
	 * @param rowNum
	 *            row number in which columns need to be added.
	 */
	private void addColumnsInValidationErrorExcelSheet(Sheet sheet, int rowNum) {
		List<String> columnNames = new ArrayList<String>();
		columnNames.add("Producer Group");
		columnNames.add("Level 1 Role");
		columnNames.add("Level 1 Producer");
		columnNames.add("Level 1 Profile");
		columnNames.add("Producer ID");
		columnNames.add("Profile");
		columnNames.add("Level");
		columnNames.add("Error Code");
		columnNames.add("Error Message");
		columnNames.add("State");
		columnNames.add("Validation Date");
		columnNames.add("Lic LOA");
		columnNames.add("Appt LOA");
		columnNames.add("County Code");
		columnNames.add("Finra Series Code");
		columnNames.add("Product Training");
		columnNames.add("Company Code");
		columnNames.add("Policy Number");
		columnNames.add("Event");
		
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
	private void addRowsInValidationErrorExcelSheet(Sheet sheet, int rowNum) {

		List<PolhistValidationModel> validationErrorList = getPolhistValidationModelTableModel();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < validationErrorList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhistValidationModel) validationErrorList.get(i)).getProducerGroup());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "RoleCode", validationErrorList.get(i).getLevel1AgentRoleCode()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhistValidationModel) validationErrorList.get(i)).getLevel1AgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhistValidationModel) validationErrorList.get(i)).getLevel1AgentProfile());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhistValidationModel) validationErrorList.get(i)).getHierarchyAgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhistValidationModel) validationErrorList.get(i)).getHierarchyAgentProfile());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhistValidationModel) validationErrorList.get(i)).getHierarchyLevel());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhistValidationModel) validationErrorList.get(i)).getErrorCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhistValidationModel) validationErrorList.get(i)).getErrorMessage());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "LicenseStateCode", validationErrorList.get(i).getStateCode()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(validationErrorList.get(i).getValidationDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "LobCode", validationErrorList.get(i).getLicenseLoa()).toUpperCase());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "LobCode", validationErrorList.get(i).getApptLoa()).toUpperCase());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "IssueCounty", validationErrorList.get(i).getCountyCode()).toUpperCase());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "FINRASeriesCode", validationErrorList.get(i).getFinraSeriesCode()).toUpperCase());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "ProductTraining", validationErrorList.get(i).getProductTraining()).toUpperCase());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhistValidationModel) validationErrorList.get(i)).getCompanyCode());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhistValidationModel) validationErrorList.get(i)).getPolicyNumber());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhistValidationModel) validationErrorList.get(i)).getTransactionCd());
		}
	}
	
	private void setPolicyHistoryAdvacnceDetails(){
        
		Polhist_AdvanceModel polhist_AdvanceModel = null;
		Polhist_AdvanceModel inquiryRequest = (Polhist_AdvanceModel) getBean("polhist_AdvanceModel");		
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		PolicyCommission policyCommissionRecord = ((PPlusUserContext) getUserContext())
				.getCurrentPolicy();
		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setPolicyNumber(DAOUtils.getJustifiedString(
					policyCommissionRecord.getPolicyNumber().trim(), 15));
			inquiryRequest.setFileCode((getPolHistPremiumModelSelectedObject().getFileCode()));

			polhist_AdvanceModel = (Polhist_AdvanceModel) ((PolicyHistoryService) getService("policyHistoryService"))
					.getPolicyHistoryAdvace(inquiryRequest, context);
			if (polhist_AdvanceModel != null) {			
				setAdvanceBasics(polhist_AdvanceModel.getAdvanceBasics());
				setTargetBasicForAdvance(polhist_AdvanceModel.getTargetBasicForAdvance());
				setPremiumBasicsForAdvance(polhist_AdvanceModel.getPremiumBasicsForAdvance());
				setMipBasicsForAdvance(polhist_AdvanceModel.getMipBasicsForAdvance());				
			}
		}catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
		}catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
		}
	
	}
}