package com.csc.fsg.life.webapp.pplus.producer;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.ErrorEvent;
import com.csc.fsg.life.pplus.arch.bo.ErrorEventReverrIndexLine;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.bo.Rtrxs2TobroModel;
import com.csc.fsg.life.pplus.arch.bo.TobroModel;
import com.csc.fsg.life.pplus.arch.service.CompanyRulesMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: GAFG-30, T0202, T0199, ENH1267, PPLUS-2111, PPLUS-2705, PPLUS-2487, PPLUS-2791, ENH1273, PPLUS-3319, PPLUS-3316, PPLUS-3551, 
 * 				  ENH2612, PPLUSDEV-3935, PPLUSDEV-8015, ENH1296, ENH1291, PPLUSDEV-8458, PPLUSDEV-8499, PPLUSDEV-8146, PPLUSDEV-11105 , PPLUSDEV-20448-PP49,
 * 					ENH1518	 */

public class ErrorEventsCustomBackingBean extends ErrorEventsBackingBean {
	private FacesErrorUtil errorUtil = null;

	private QuickTabBackingBean quickTabBackingBean;
	protected Object trxObject;
	private boolean isNextBtnClicked;
	private boolean isPrevBtnClicked;
	
	public QuickTabBackingBean getQuickTabBackingBean() {
		return quickTabBackingBean;
	}

	public Object getTrxObject() {
		return trxObject;
	}

	public void setQuickTabBackingBean(QuickTabBackingBean qt) {
		quickTabBackingBean = qt;
	}

	public void setTrxObject(Object obj) {
		trxObject = obj;
	}

	List<ErrorEventReverrIndexLine> errorEventsTemp;
	List<ErrorEventReverrIndexLine> primaryErrorEvents;
	private String trxCode;

	private boolean isEventListRefreshScheduled = false;

	/**
	 * Constructor
	 */
	public ErrorEventsCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ErrorEventsCustom");
	}

	public void init() throws BusinessException {
		if (isInitialized()) {
			trackPageHistory();
			if (isEventListRefreshScheduled)
				refreshEventList();
			return;
		}

		super.init();
		errorEvent = (ErrorEvent) getBean("errorEvent");
		//setChkBox(true);
		showPrimaryErrorsOnly = true;
		revDelIndicator = true;
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		String savedPolicyNbr = null;
		String savedAgent = null;

		/*
		 * This is to check if the error icon has been clicked after a Policy
		 * has been searched for which will search for the policy if it has
		 * error events otherwise a unfilled screen is returned
		 */
		if (context.getCurrentPolicy() != null) {
			savedPolicyNbr = context.getCurrentPolicy().getPolicyNumber();
		}

		if (context.getCurrentProducer() != null) {
			savedAgent = context.getCurrentProducer().getProducerId();
		}

		/*
		 * To avoid rendering of unwanted Summary Bar, clear context. This must
		 * happen before a call to super.init(), during which a snapshot of
		 * context state is taken, in order to allow it to be restored when the
		 * user navigates from an event detail page directly back to Pending
		 * Events.
		 * 
		 */
		((PPlusUserContext) getUserContext()).clearContext();

		// There is a policy with error events, set the fields
		if (savedPolicyNbr != null) {
			setProducerId("");
			setAccountId(savedPolicyNbr);
			setOriginatorCode("");
			setErrorCd("");
			processSearch();
			if (errorEvent.getErrorEventReverrIndexLine().size() == 0)
				setAccountId("");
			return;
		}

		if (savedAgent != null) {
			setProducerId(savedAgent);
			setAccountId("");
			setOriginatorCode("");
			setErrorCd("");
			processSearch();
			return;
		}
	}

	public void PendingEventsSearchOptionChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (event.getNewValue().equals("A")) {
			try {
				resetValues();
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				ServiceParam param = buildServiceParam();
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(((PPlusUserContext) getUserContext()).getCompanyCode());
				inquiryRequest.setSearchCompanyCode("ALL"); // All company search
				if (showPrimaryErrorsOnly)
					inquiryRequest.setErrorCode("PRIM");
				if (getRevDelIndicator())
					inquiryRequest.setDeletedRevisedInd("Y");
				else
					inquiryRequest.setDeletedRevisedInd("N");
				
				inquiryRequest.setMoreIndicator("N");
				inquiryRequest.setPreviousIndicator("N");
				errorEvent = (ErrorEvent) getErrorEventsService().inquire(param, inquiryRequest);
				if (errorEvent != null) {
					processConversions();
					if (errorEvent.getMoreOccursIndicator().equals("Y")){
						errorUtil.addBundleMessage("search_refinement_required");
						enableNextBtn = "Y";
					} else
						enableNextBtn = "N";
				}
			} catch (BusinessException be) {
				be.printStackTrace();
				FacesUtils.addErrorMessages(be);
			}
		} else {
			errorEvent.getErrorEventReverrIndexLine().clear();
			resetValues();
			if (errorEventsTemp != null)
				errorEventsTemp.clear();
			if (primaryErrorEvents != null)
				primaryErrorEvents.clear();
		}

		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "ErrorEvents");

		FacesContext.getCurrentInstance().renderResponse();
	}

	private void resetValues() {
		setAccountId("");
		setOriginatorCode("");
		setProducerId("");
		setErrorCd("");
		setEventType("**");
		setNumberOfDays(0L);
		setStartDate(null);
		setEndDate(null);
		setTypeOfDate(null);
		enableNextBtn = null;
		enablePrevBtn = null;
		setSearchCompanyCode(SelectHelper.getDefaultValue(getUserContext(), "Search_Company_Code"));
		errorEventReverrIndexLineDataClearSelectedPage();
		getErrorEventReverrIndexLineTableComponent().initDataScroller();
	}

	public String processSearch() {
		if (!isPrevBtnClicked && !isNextBtnClicked) {
			enableNextBtn = null;
			enablePrevBtn = null;
		}
		// setting the index of first row to 0
		errorEventReverrIndexLineDataClearSelectedPage();
		getErrorEventReverrIndexLineTableComponent().initDataScroller();
		try {
			if (validate().equalsIgnoreCase("success")) {

				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				ServiceParam param = buildServiceParam();

				inquiryRequest.init(getUserContext());

				inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());

				if (getSearchType().equalsIgnoreCase("A"))
					inquiryRequest.setSearchCompanyCode("ALL");
				else
					inquiryRequest.setSearchCompanyCode(getSearchCompanyCode());

				if (getErrorCd().trim().length() > 0)
					inquiryRequest.setErrorCode(getErrorCd());
				else if (showPrimaryErrorsOnly)
					inquiryRequest.setErrorCode("PRIM");
				else
					inquiryRequest.setErrorCode("");

				if (getAccountId().trim().length() > 0)
					inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(getAccountId(), 15));

				if (getProducerId().trim().length() > 0)
					inquiryRequest.setAgentId(DAOUtils.getJustifiedString(getProducerId(), 10));

				if (getOriginatorCode().trim().length() > 0)
					inquiryRequest.setOriginatorCode(getOriginatorCode());

				if (getEventType().trim().length() > 0 && !(getEventType().equalsIgnoreCase("**")))
					inquiryRequest.setDcTrx(getEventType());

				if (getTypeOfDate() != null) {
					if (getTypeOfDate().equalsIgnoreCase("D")) {
						inquiryRequest.setFunctionType("P");
						java.util.Calendar cal = java.util.Calendar.getInstance();
						cal.add(java.util.Calendar.DATE, -getNumberOfDays().intValue());
						java.util.Date adjustedDate = cal.getTime();
						java.util.Date today = new Date();
						inquiryRequest.setStartDate(adjustedDate);
						inquiryRequest.setEndDate(today);

					} else if (getTypeOfDate().equalsIgnoreCase("E")) {
						inquiryRequest.setFunctionType("E");
						inquiryRequest.setStartDate(getStartDate());
						inquiryRequest.setEndDate(getEndDate());
						if (getStartDate() != null && getEndDate() == null) {
							FacesUtils.addErrorMessage(errorUtil.getMessage("no_end_dte"));
						}

					} else if (getTypeOfDate().equalsIgnoreCase("P")) {
						inquiryRequest.setFunctionType("P");
						inquiryRequest.setStartDate(getStartDate());
						inquiryRequest.setEndDate(getEndDate());
					}
				}
				
				if (getRevDelIndicator())
					inquiryRequest.setDeletedRevisedInd("Y");
				else
					inquiryRequest.setDeletedRevisedInd("N");
				
				if (isNextBtnClicked) {
					inquiryRequest.setMoreIndicator("Y");
					inquiryRequest.setNextInquiryRetrievalKey(errorEvent.getNextKey());
				} else {
					inquiryRequest.setMoreIndicator("N");
					inquiryRequest.setNextInquiryRetrievalKey(null);
				}
				
				if (isPrevBtnClicked) {
					inquiryRequest.setNextInquiryRetrievalKey(errorEvent.getPrevKey());
					inquiryRequest.setPreviousIndicator("Y");
				} else {
					inquiryRequest.setPreviousIndicator("N");
				}
				
				errorEvent = (ErrorEvent) getErrorEventsService().inquire(param, inquiryRequest);
				if (errorEvent != null) {
					processConversions();
					if (errorEvent.getMoreOccursIndicator().equals("Y")) {
						if (!isPrevBtnClicked && !isNextBtnClicked)
							errorUtil.addBundleMessage("search_refinement_required");
						enableNextBtn = "Y";

					} else
						enableNextBtn = "N";
				if (errorEvent.getPrevOccursIndicator().equals("Y"))
					enablePrevBtn = "Y";
				else
					enablePrevBtn = "N";
				}
			}
		} catch (BusinessException be) {
			be.printStackTrace();
			FacesUtils.addErrorMessages(be);
			errorEvent.getErrorEventReverrIndexLine().clear();
			if (errorEventsTemp != null)
				errorEventsTemp.clear();
			if (primaryErrorEvents != null)
				primaryErrorEvents.clear();
		}
		isNextBtnClicked = false;
		isPrevBtnClicked = false;
 		return FacesUtils.getCurrentViewId();
	}
	
	public String getNextSetOfRecords() {
		isNextBtnClicked = true;
		return this.processSearch();
		
	}
	
	public String getPreviousSetOfRecords() {
		isPrevBtnClicked = true;
		return this.processSearch();
	}
	
	public void exportAllRecords() throws BusinessException {
		List<RtrxModel> errorEventList = fetchErrorEventData();
		if (errorEventList != null && errorEventList.size() > 0) {
			updateErrorEventRecord(errorEventList);
		}
		createExcelSheetForErrorData(true, errorEventList);
	}
	
	public void updateErrorEventRecord(List<RtrxModel> errorEventList) throws BusinessException, NullPointerException {
		TobroModel model = (TobroModel) getBean("tobroModel");
		String errorCode = null;
		Set<String> errorCodes = new HashSet<>();
		Map<String, String> parameters = new HashMap<String, String>();
		for (int i = 0; i < errorEventList.size(); i++) {
			errorCode = null;
			if (errorEventList.get(i).getErrArea() != null) {
				if (errorEventList.get(i).getErrArea().length() > 4)
					errorCode = errorEventList.get(i).getErrArea().substring(0, 4);
				else
					errorCode = errorEventList.get(i).getErrArea();
			}
			if (showPrimaryErrorsOnly) {
				if (errorEventList.get(i).getErrArea().trim().equalsIgnoreCase("C506")) {
					errorEventList.remove(errorEventList.get(i));
					i--;
					continue;
				}
			}
			if (errorCode != null)
				errorCodes.add(errorCode);
		}
		model.getErrorCodeList().addAll(errorCodes);
		List<TobroModel> errors = getErrorEventsService().selectErrorMessagesFromTOBROByErrorCodes(model, getUserContext());

		if (errors != null) {
			for (int j = 0; j < errors.size(); j++) {
				parameters.put(errors.get(j).getErrorCode(), errors.get(j).getErrorMessage());
			}
		}
		for (int k = 0; k < errorEventList.size(); k++) {
			errorCode = null;
			RtrxModel rtrxModel = (RtrxModel) errorEventList.get(k);
			if (rtrxModel.getErrArea().length() > 4)
				errorCode = rtrxModel.getErrArea().substring(0, 4);
			else
				errorCode = rtrxModel.getErrArea();
			
			if (parameters.get(errorCode) != null)
				rtrxModel.setErrorMessage(parameters.get(errorCode));
			setFinalDate(rtrxModel);
		}
	}
	
	private void setFinalDate(RtrxModel rtrxModel) throws BusinessException {
		Date today = new Date();
		long dateInitial = 0;
		if (rtrxModel.getProcessDtR() != null) {
			dateInitial = rtrxModel.getProcessDtR().getTime();
			long dateFinal = today.getTime();
			dateFinal = ((dateFinal - dateInitial) / (1000 * 60 * 60 * 24));
			rtrxModel.setLastName(String.valueOf(dateFinal));
		}
	}

	private void createExcelSheetForErrorData(boolean exportAll, List errorEventRecords) {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Error Events");
		addColumnsInExcelSheet(sheet, 0);
		if (exportAll)
			addAllRowsInExcelSheet(sheet, 1, errorEventRecords);
		else
			addRowsInExcelSheet(sheet, 1, errorEventRecords);
		
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Error Events Data.xlsx");
			workbook.write(os);
			os.flush();
			os.close();
			FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
	}
	
	private List<RtrxModel> fetchErrorEventData() {
		List<RtrxModel> errorEventsList = null;
		RtrxModel requestData = (RtrxModel) getBean("rtrxModel");
		if (getSearchCompanyCode().equalsIgnoreCase("ALL")) {
			requestData.setCompanyCd("");
		} else
			requestData.setCompanyCd(getSearchCompanyCode());
			
		if (getErrorCd().trim().length() > 0)
			requestData.setErrorCode(getErrorCd());
		else
			requestData.setErrorCode("");

		if (getAccountId().trim().length() > 0)
			requestData.setPolicyNum(DAOUtils.getJustifiedString(getAccountId(), 15));

		if (getProducerId().trim().length() > 0)
			requestData.setAgentId(DAOUtils.getJustifiedString(getProducerId(), 10));

		if (getOriginatorCode().trim().length() > 0)
			requestData.setOriginatorCd(getOriginatorCode());

		if (getEventType().trim().length() > 0 && !(getEventType().equalsIgnoreCase("**")))
			requestData.setTrxCd(getEventType());

		if (getTypeOfDate() != null) {
			if (getTypeOfDate().equalsIgnoreCase("D")) {
				java.util.Calendar cal = java.util.Calendar.getInstance();
				cal.add(java.util.Calendar.DATE, -getNumberOfDays().intValue());
				java.util.Date adjustedDate = cal.getTime();
				java.util.Date today = new Date();
				requestData.setProcessStartDate(adjustedDate);
				requestData.setProcessEndDate(today);
			} else if (getTypeOfDate().equalsIgnoreCase("E")) {
				requestData.setEffectiveStartDate(getStartDate());
				requestData.setEffectiveEndDate(getEndDate());
				if (getStartDate() != null && getEndDate() == null) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_end_dte"));
				}
			} else if (getTypeOfDate().equalsIgnoreCase("P")) {
				requestData.setProcessStartDate(getStartDate());
				requestData.setProcessEndDate(getEndDate());
			}
			if (getRevDelIndicator())
				requestData.setOnlineDelRevInd("Y");
			else
				requestData.setOnlineDelRevInd("N");
		}
		try {
			errorEventsList = getErrorEventsService().getAllErrorEventRecords(requestData, getUserContext());
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return errorEventsList;
		
	}
	/**
	 * Returns the JSF UI component for the Rtrxs2TobroModel table.
	 * 
	 * @return the JSF UI component for the Rtrxs2TobroModel table.
	 */
	@Override
	public CustomHtmlDataTable getRtrxs2TobroModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("validationErrorInfoModalDialogForm:Rtrxs2TobroModel");
	}

	public String showValidationErrors() {
		if (getErrorEventReverrIndexLineSelectedObject() == null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_row_sel"));
			return "failure";
		}
		// Set the first to 0 as we need to show the 1st page on fetching the
		// new set of records.
		getRtrxs2TobroModelTableComponent().setFirst(0);
		Rtrxs2TobroModel requestData = (Rtrxs2TobroModel) getBean("rtrxs2TobroModel");
		requestData.setCompanyCode(getErrorEventReverrIndexLineSelectedObject().getCompanyCode());
		requestData.setPolicyNumber(getErrorEventReverrIndexLineSelectedObject().getPolicyNumber());
		requestData.setAgentId(getErrorEventReverrIndexLineSelectedObject().getAgentId());
		requestData.setAgentProfile(getErrorEventReverrIndexLineSelectedObject().getAgentProfile());
		requestData.setTransactionCd(getErrorEventReverrIndexLineSelectedObject().getTrxCode());
		requestData.setEffDate(getErrorEventReverrIndexLineSelectedObject().getEffDate());
		requestData.setDateProcessed(getErrorEventReverrIndexLineSelectedObject().getDateProcessed());
		requestData.setTimeProcessed(getErrorEventReverrIndexLineSelectedObject().getTimeProcessed());
		requestData.setGroupProcessInd(getErrorEventReverrIndexLineSelectedObject().getGroupProcessInd());

		try {
			rtrxs2TobroModel = getErrorEventsService().selectListFromRtrxs2Tobro(getUserContext(), requestData);
			if (rtrxs2TobroModel != null && rtrxs2TobroModel.size() > 0) {
				for (int i = 0; i < rtrxs2TobroModel.size(); i++) {
					Rtrxs2TobroModel model = (Rtrxs2TobroModel) rtrxs2TobroModel.get(i);
					if (model.getErrorMessage() == null || model.getErrorMessage().trim().equals(""))
						model.setErrorMessage("ERROR NOT DEFINED IN BIZ RULES");
				}
			}
			setIsValidationErrorInfoDialogVisible(true);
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

	public String viewDetail() {
		if (getErrorEventReverrIndexLineSelectedObject() != null) {
			String sysSourceCode;
			trxCode = getErrorEventReverrIndexLineSelectedObject().getTrxCode();
			sysSourceCode = getErrorEventReverrIndexLineSelectedObject().getSystemSourceCode();
			if (trxCode.equalsIgnoreCase("AA") || trxCode.equalsIgnoreCase("FA") || trxCode.equalsIgnoreCase("NAA")
					|| trxCode.equalsIgnoreCase("BE") || trxCode.equalsIgnoreCase("EE")
					|| trxCode.equalsIgnoreCase("ME") || trxCode.equalsIgnoreCase("NBE")
					|| trxCode.equalsIgnoreCase("ND") || trxCode.equalsIgnoreCase("NP")
					|| trxCode.equalsIgnoreCase("NV") || trxCode.equalsIgnoreCase("PA")
					|| trxCode.equalsIgnoreCase("PJ") || trxCode.equalsIgnoreCase("RA")
					|| trxCode.equalsIgnoreCase("RC") || trxCode.equalsIgnoreCase("TA")
					|| trxCode.equalsIgnoreCase("TB") || trxCode.equalsIgnoreCase("TK")
					|| trxCode.equalsIgnoreCase("TL") || trxCode.equalsIgnoreCase("TQ")
					|| trxCode.equalsIgnoreCase("TW") || trxCode.equalsIgnoreCase("TY")
					|| trxCode.equalsIgnoreCase("TZ") || trxCode.equalsIgnoreCase("ABC")
					|| trxCode.equalsIgnoreCase("LCI")) {

				FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_revisable_evnt"));
				return "ERROR";
			}

			if ((trxCode.equalsIgnoreCase("MA") || trxCode.equalsIgnoreCase("NA"))
					&& !sysSourceCode.equalsIgnoreCase("OL")) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_revisable_evnt"));
				return "ERROR";
			}

			if (getErrorEventReverrIndexLineSelectedObject().getDeletedRevisedInd().equalsIgnoreCase("D")) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("revise_invalid_if_deleted"));
				return "ERROR";
			} else if (getErrorEventReverrIndexLineSelectedObject().getDeletedRevisedInd().equalsIgnoreCase("R")) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("already_revised_record"));
				return "ERROR";
			} else {
				trxCode = getErrorEventReverrIndexLineSelectedObject().getTrxCode();
				// Reconstructing the Trx Business Object from ErrorEvent
				// Transactions.
				setTrxObject(reterieveTrxFromErrorEvents());
				((PPlusUserContext) getUserContext())
						.setCompanyCode(getErrorEventReverrIndexLineSelectedObject().getCompanyCode());
				// Forwarding Control to the respective Business page.
				return actionForward();
			}
		}
		return "ERROR";
	}

	private Object reterieveTrxFromErrorEvents() {
		ErrorEventReverrIndexLine errorEventReverrIndexLine = getErrorEventReverrIndexLineSelectedObject();
		Object obj = null;
		if (errorEventReverrIndexLine != null) {
			try {
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				ServiceParam param = buildServiceParam();
				inquiryRequest.setRecordType("R");
				inquiryRequest.setCompanyCode(errorEventReverrIndexLine.getCompanyCode());
				inquiryRequest.setPplusPolNum(
						DAOUtils.getJustifiedString(errorEventReverrIndexLine.getPolicyNumber().trim(), 15));
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(errorEventReverrIndexLine.getAgentId(), 10));
				inquiryRequest.setAgentProfile(errorEventReverrIndexLine.getAgentProfile());
				inquiryRequest.setDcTrx(errorEventReverrIndexLine.getTrxCode());
				inquiryRequest.setOrigEffectiveDate(errorEventReverrIndexLine.getEffDate());

				if (errorEventReverrIndexLine.getDateProcessed() != null)
					inquiryRequest.setFetchDate(errorEventReverrIndexLine.getDateProcessed());
				inquiryRequest.setFetchTime(errorEventReverrIndexLine.getTimeProcessed());
				inquiryRequest.setGroupProcessInd(errorEventReverrIndexLine.getGroupProcessInd());

				obj = getErrorEventsService().inquiryTrxArea(param, inquiryRequest);
			} catch (BusinessObjectException businessObjectException) {
				FacesUtils.addErrorMessage(businessObjectException.getMessage());
				saveMessages();
			} catch (ServiceManagerException serviceManagerException) {
				FacesUtils.addErrorMessage(serviceManagerException.getMessage());
				saveMessages();
			} catch (BusinessException businessException) {
				FacesUtils.addErrorMessages(businessException);
				saveMessages();
			}

		}

		return obj;
	}

	private String actionForward() {
		// cpm
		if (getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("cpm")) {
			/** Set The Context */
			setProducerContext();
			/** Manage The Navigation Look & Feel */

			/** Render The Page */
			return "mass_office";
		}
		// csm
		else if (getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("csm")) {

			/** Manage The Navigation Look & Feel */

			((PPlusUserContext) getUserContext()).setProducerCorrectionFromPending_ErrorEvent(true);
			PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
			sessionData.initGeneral();

			/** Render The Page */
			return "MassSuperiorProducerChange";
		}

		// cph
		else if (getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("cph")) {
			/** Set The Context */
			setPolicyContext();
			((PPlusUserContext) getUserContext()).setProducerReplacementFromPending_ErrorEvent(true);
			/** Manage The Navigation Look & Feel */

			/** Render The Page */
			return "ProducerReplacement";
		}
		// cpw
		else if (getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("Cpw")) {
			/** Set The Context */
			setPolicyContext();

			/** Manage The Navigation Look & Feel */

			/** Render The Page */
			return "ProducerChange";
		}
		// cpd
		else if (getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("cpd")) {
			/** Set The Context */
			setPolicyContext();

			/** Manage The Navigation Look & Feel */

			/** Render The Page */
			return "ADVANCESPOL";
		}
		// cpr
		else if (getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("Cpr")) {
			/** Set The Context */
			setPolicyContext();

			return "REPOSITION";
		}
		// caj, cai, cajx
		else if (getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("Caj")
				|| getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("Cai")
				|| getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("cajx")) {
			setProducerContext();
			String agentExist = (String) FacesUtils.getRequestAttribute("Agent_Exist");
			if (agentExist == null || !agentExist.equalsIgnoreCase("false"))
				return "PRODADJUSTMENT";
		}
		// cla
		else if (getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("cla")) {
			/** Set The Context */
			setProducerContext();

			/** Manage The Navigation Look & Feel */

			/** Render The Page */
			return "mailings";
		}
		// chr
		else if (getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("chr")) {
			/** Set The Context */
			setPolicyContext();

			/** Manage The Navigation Look & Feel */

			/** Render The Page */
			return "HierarchyReplacement";
		}
		// cpk
		else if (getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("cpk")) {
			/** Set The Context */
			setPolicyContext();
			/** Manage The Navigation Look & Feel */

			/** Render The Page */
			return "ADJUSTMENT";
		}

		else if (getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("ma")
				|| getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("na")
				|| getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("nd")
				|| getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("ra")) {
			/** Set The Context */
			setPolicyContext();
			((PPlusUserContext) getUserContext()).setDepositsFromPending_ErrorEvent(true);
			/** Manage The Navigation Look & Feel */

			/** Render The Page */
			return "DEPOSITS";
		}

		// cpk
		else if (getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("ckca")
				|| getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("ckcb")
				|| getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("ckcc")
				|| getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("ckcd")) {
			/** Set The Context */
			initIdChange(getErrorEventReverrIndexLineSelectedObject().getTrxCode());
			/** Manage The Navigation Look & Feel */
			((PPlusUserContext) getUserContext()).setIdChangeFromPending_ErrorEvent(true);
			((PPlusUserContext) getUserContext()).setMode(PPlusUserContext.MODE_MISC);

			/** Render The Page */
			return "IdChange";
		}
		// ea,ngs,gr,gs,nea,er
		else if (getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("ea")
				|| getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("ngs")
				|| getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("gr")
				|| getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("nea")
				|| getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("er")
				|| getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("gs")) {

			PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
			sessionData.initMisc(null);
			
			/** Manage The Navigation Look & Feel */
			((PPlusUserContext) getUserContext()).setProducerCorrectionFromPending_ErrorEvent(true);
			
			/** Render The Page */
			return "PRODUCER_CORRECTION";
		}
		return "ErrorEvents";
	}

	private void setProducerContext() {
		ServiceParam param = buildServiceParam();

		String companyCode = ((PPlusUserContext) getUserContext()).getCompanyCode();
		String agentId = getErrorEventReverrIndexLineSelectedObject().getAgentId();

		// DO the actual search.
		Producer requestData = (Producer) getBean("producer");
		requestData.setCompanyCode(((PPlusUserContext) getUserContext()).getCompanyCode());
		requestData.setProducerId(DAOUtils.getJustifiedString(agentId.trim(), 10));

		try {
			Producer newProducer = getErrorEventsService().findProducer(param, requestData);

			// Deal with null producer.
			if (newProducer == null) {
				FacesUtils.addErrorMessage(agentId + " " + errorUtil.getMessage("no_agt_id"));
				FacesUtils.setRequestAttribute("Agent_Exist", "false");
			} else {
				// Add producer to user context and set MODE
				((PPlusUserContext) getUserContext()).setCurrentProducer(newProducer);
				((PPlusUserContext) getUserContext()).setCompanyCode(companyCode);
				PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
				sessionData.initProducer(newProducer);

				// If the Producer slider isn't the currently open one, then
				// open it.
				String activeTab = quickTabBackingBean.getActiveTab();
				if ((activeTab == null) || (activeTab.trim().length() == 0))
					quickTabBackingBean.setActiveTab("ProducerSlider");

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
	}

	private void setPolicyContext() {
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext();
		String companyCode = ((PPlusUserContext) getUserContext()).getCompanyCode();
		String policyId = getErrorEventReverrIndexLineSelectedObject().getPolicyNumber();

		ServiceParam param = buildServiceParam();
		// DO the actual search.
		try {
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setMasterId(DAOUtils.getJustifiedString(policyId, 15));

			PolicyCommission policyComm = (PolicyCommission) getErrorEventsService().findPolicy(param, inquiryRequest);

			if (policyComm == null) {
				FacesUtils.addErrorMessage(policyId + " " + errorUtil.getMessage("no_policy"));
				FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
						.handleNavigation(FacesContext.getCurrentInstance(), null, "ERROR");
				FacesContext.getCurrentInstance().renderResponse();
			}

			// Add policy to user context and set MODE
			pplusContext.setCurrentPolicy(policyComm);

			PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
			sessionData.initPolicy(policyComm);
		} catch (BusinessObjectException businessObjectException) {
			FacesUtils.addErrorMessage(businessObjectException.getMessage());
			saveMessages();
		} catch (ServiceManagerException serviceManagerException) {
			FacesUtils.addErrorMessage(serviceManagerException.getMessage());
			saveMessages();
		} catch (BusinessException businessException) {
			FacesUtils.addErrorMessages(businessException);
			saveMessages();
		}

		// If the Search slider isn't the currently open one, then open it.
		String activeTab = quickTabBackingBean.getActiveTab();

		if ((activeTab == null) || (activeTab.trim().length() == 0)
				|| !activeTab.equalsIgnoreCase("ClassicSearchSlider"))
			quickTabBackingBean.setActiveTab("ClassicSearchSlider");

	}

	public String processDelete() throws BusinessObjectException {

		if (!(isUpdateAllowed())) {
			return FacesUtils.getCurrentViewId();
		}

		ErrorEventReverrIndexLine selectedObj = getErrorEventReverrIndexLineSelectedObject();
		if (selectedObj != null) {

			RtrxModel rtrxModel = (RtrxModel) getBean("rtrxModel");

			rtrxModel.setCompanyCd(selectedObj.getCompanyCode());
			rtrxModel.setPolicyNum(DAOUtils.getJustifiedString(selectedObj.getPolicyNumber(), 15));
			rtrxModel.setAgentId(DAOUtils.getJustifiedString(selectedObj.getAgentId().trim(), 10));
			rtrxModel.setAgentProfile(selectedObj.getAgentProfile());
			rtrxModel.setTrxCd(selectedObj.getTrxCode());
			rtrxModel.setEffDtR(selectedObj.getEffDate());
			rtrxModel.setDtProcessed(selectedObj.getDateProcessed().intValue());
			rtrxModel.setTimeProcessed(selectedObj.getTimeProcessed().intValue());
			rtrxModel.setGroupProcessInd(selectedObj.getGroupProcessInd());
			if (selectedObj.getDeletedRevisedInd().equalsIgnoreCase("")) {
				rtrxModel.setOnlineDelRevInd("D");
			} else if (selectedObj.getDeletedRevisedInd().equalsIgnoreCase("D")) {
				rtrxModel.setOnlineDelRevInd("");
			}
			try {
				getErrorEventsService().deleteTrxFromRtrx(rtrxModel, getUserContext());
				if (selectedObj.getDeletedRevisedInd().equalsIgnoreCase("")) {
					getErrorEventReverrIndexLineSelectedObject().setDeletedRevisedInd("D");
				} else if (selectedObj.getDeletedRevisedInd().equalsIgnoreCase("D")) {
					getErrorEventReverrIndexLineSelectedObject().setDeletedRevisedInd("");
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
		}

		setErrorEventReverrIndexLineSelectedRows("");
		return FacesUtils.getCurrentViewId();
	}

	private void initIdChange(String trxCode) {
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		IdChange idChange = (IdChange) getBean("idChange");
		idChange = (IdChange) reterieveTrxFromErrorEvents();
		AgentPersonal agtPrsnl = (AgentPersonal) getBean("agentPersonal");
		Producer p = (Producer) getBean("producer");

		if (trxCode.equalsIgnoreCase("ckcb") || trxCode.equalsIgnoreCase("ckcc") || trxCode.equalsIgnoreCase("ckcd")) {
			try {

				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				ServiceParam param = buildServiceParam();
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(idChange.getCompanyCode());
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(idChange.getAgentId(), 10));
				agtPrsnl = (AgentPersonal) getErrorEventsService().inquireAgent(param, inquiryRequest);

				p.setCompanyCode(idChange.getCompanyCode());
				p.setProducerId(idChange.getAgentId());

				if (agtPrsnl != null) {
					p.setLegacyId(agtPrsnl.getNationalProdNo());
					p.setPrefix(agtPrsnl.getNamePrefix());
					p.setFirstName(agtPrsnl.getFirstName());
					p.setMiddleName(agtPrsnl.getMiddleName());
					p.setLastName(agtPrsnl.getLastName());
					p.setSuffix(agtPrsnl.getNameSuffix());
					p.setTaxId(agtPrsnl.getTaxNumber() + agtPrsnl.getTaxSuffix());
					idChange.setOldTaxIdNumber19(agtPrsnl.getTaxNumber());
					idChange.setOldTaxIdSuffix(agtPrsnl.getTaxSuffix());
				}
				sessionData.initProducer(p);
			} catch (BusinessObjectException businessObjectException) {
				FacesUtils.addErrorMessage(businessObjectException.getMessage());
				saveMessages();
			} catch (ServiceManagerException serviceManagerException) {
				FacesUtils.addErrorMessage(serviceManagerException.getMessage());
				saveMessages();
			} catch (BusinessException businessException) {
				FacesUtils.addErrorMessages(businessException);
				saveMessages();
			}
		}
		if (trxCode.equalsIgnoreCase("ckca")) {
			Agency a = (Agency) getBean("agency");

			AgencyModel requestData = (AgencyModel) getBean("agencyModel");
			requestData.setCompanyCode(idChange.getCompanyCode());
			requestData.setAgencyNumber(idChange.getOldAgencyNumber());

			try {
				AgencyModel agencyDataList = getErrorEventsService().selectByPrimaryKey(getUserContext(), requestData);
				a.setCompanyCode(idChange.getCompanyCode());
				a.setAgencyNumber(idChange.getOldAgencyNumber());
				if (agencyDataList != null)
					a.setAgencyName(agencyDataList.getAgencyName());
				sessionData.initAgency(a);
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
		}
		((PPlusUserContext) getUserContext()).setMode(PPlusUserContext.MODE_MISC);
	}

	/*public void dispPrimaryErrorChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException {

		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (getChkBox()) {
			filterPrimaryErrors();
		} else {
			if (errorEvent.getErrorEventReverrIndexLine().size() > 0) {
				errorEvent.getErrorEventReverrIndexLine().clear();
				errorEvent.getErrorEventReverrIndexLine().addAll(errorEventsTemp);
			}
		}
	}*/

	private void processConversions() throws BusinessObjectException {
		for (int i = 0; i < errorEvent.getErrorEventReverrIndexLine().size(); i++) {
			Date today = new Date();
			long dateInitial = 0;
			if (errorEvent.getErrorEventReverrIndexLine().get(i).getProcessDate() != null) {
				dateInitial = errorEvent.getErrorEventReverrIndexLine().get(i).getProcessDate().getTime();
				long dateFinal = today.getTime();
				dateFinal = ((dateFinal - dateInitial) / (1000 * 60 * 60 * 24));
				if (dateFinal < 0)
					errorEvent.getErrorEventReverrIndexLine().get(i).setDaysOnFile(0l);
				else
					errorEvent.getErrorEventReverrIndexLine().get(i).setDaysOnFile(dateFinal);
			}
		}
		errorEventsTemp = new ArrayList<ErrorEventReverrIndexLine>();
		errorEventsTemp.addAll(errorEvent.getErrorEventReverrIndexLine());

		/*if (getChkBox()) {
			filterPrimaryErrors();
		}*/
	}

	/*private void filterPrimaryErrors() {
		if (errorEventsTemp != null) {

			primaryErrorEvents = new ArrayList<ErrorEventReverrIndexLine>();
			primaryErrorEvents.clear();
			for (int i = 0; i < errorEventsTemp.size(); i++) {
				if (!errorEventsTemp.get(i).getErrorCode().equalsIgnoreCase("C506")) {
					primaryErrorEvents.add(errorEventsTemp.get(i));
				}
			}
			errorEvent.getErrorEventReverrIndexLine().clear();
			errorEvent.getErrorEventReverrIndexLine().addAll(primaryErrorEvents);
		}
	}*/

	private String validate() {
		if (getErrorCd().trim().equalsIgnoreCase("") && getAccountId().trim().equalsIgnoreCase("")
				&& getOriginatorCode().trim().equalsIgnoreCase("") && getProducerId().trim().equalsIgnoreCase("")
				&& getStartDate() == null && getEndDate() == null && getEventType().equalsIgnoreCase("**")) { // none
																												// of
																												// the
																												// search
																												// parameter
																												// is
																												// input
			if (getTypeOfDate() != null && getTypeOfDate().equalsIgnoreCase("D")) {
				if (getNumberOfDays() == 0) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_search_criteria"));
					return "failure";
				}
			}
			if (getNumberOfDays() == null) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_search_criteria"));
				return "failure";
			}
		}
		if (getTypeOfDate() != null) {
			if (getTypeOfDate().equalsIgnoreCase("E") || getTypeOfDate().equalsIgnoreCase("P")) {
				if (getStartDate() == null && getEndDate() == null) {
					FacesUtils.addErrorMessage("startDate", errorUtil.getMessage("invalid_strt_dte_end_dte"));
					return "failure";
				}
				if (getStartDate() != null && getEndDate() == null) {
					FacesUtils.addErrorMessage("startDate", errorUtil.getMessage("no_end_dte"));
					return "failure";
				}
				if (getStartDate() == null && getEndDate() != null) {
					FacesUtils.addErrorMessage("startDate", errorUtil.getMessage("no_strt_dte"));
					return "failure";
				}

				if (getStartDate() != null && getEndDate() != null) {
					if (getEndDate().compareTo(getStartDate()) < 0) {
						FacesUtils.addErrorMessage("startDate", errorUtil.getMessage("end_dte_lt_strt_dte"));
						return "failure";
					}
				}
			}
		}
		return "success";
	}

	public String processCancel() {
		errorEvent.getErrorEventReverrIndexLine().clear();
		resetValues();
		if (errorEventsTemp != null)
			errorEventsTemp.clear();
		if (primaryErrorEvents != null)
			primaryErrorEvents.clear();
		return "ErrorEvents";
	}

	/**
	 * @return the trxCode
	 */
	public String getTrxCode() {
		return trxCode;
	}

	/**
	 * @param trxCode
	 *            the trxCode to set
	 */
	public void setTrxCode(String trxCode) {
		this.trxCode = trxCode;
	}

	/**
	 * Indicate that next time this page is to be displayed, the list of events
	 * must be refreshed.
	 */
	public void scheduleEventListRefresh() {
		isEventListRefreshScheduled = true;
	}

	/**
	 * Clear the flag used to schedule a refresh, and retrieve updated list of
	 * events.
	 */
	private void refreshEventList() {
		isEventListRefreshScheduled = false;
		errorEventReverrIndexLineDataClearSelectedPage();
		setErrorEventReverrIndexLineSelectedRows("");
		processSearch();
	}

	private boolean isUpdateAllowed() {
		boolean updateAllowed = true;
		CompModel compModel = (CompModel) getBean("compModel");
		compModel.setCompanyCd(((PPlusUserContext) getUserContext()).getCompanyCode());
		try {
			compModel = ((CompanyRulesMaintenanceService) getService("companyRulesMaintenanceService"))
					.getUpdateModeIndicator(buildServiceParam(), compModel);
			if (compModel.getUpdateModeInd() != null && (compModel.getUpdateModeInd().equalsIgnoreCase("D")
					|| compModel.getUpdateModeInd().equalsIgnoreCase("I"))) {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("UPDATE_NOT_ALLOWED"));
				updateAllowed = false;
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

		return updateAllowed;
	}

	@Override
	public String generateExcelFileToExportErrorEventReverrIndexLineData() {
		createExcelSheetForErrorData(false, errorEvent.getErrorEventReverrIndexLine());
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
			columnNames.add("R/D");
			columnNames.add("Company Code");
			columnNames.add("Policy");
			columnNames.add("Cov/Seq");
			columnNames.add("Event");
			columnNames.add("Rev");
			columnNames.add("ErrorCode");
			columnNames.add("Error Message");
			columnNames.add("Producer Id");
			columnNames.add("Effective Date");
			columnNames.add("Process Date");
			columnNames.add("Trans Amount");
			columnNames.add("Originator Code");
			columnNames.add("Days on File");

		Cell cell = null;
		Row row = sheet.createRow(rowNum++);
		for (int i = 0; i < columnNames.size(); i++) {
			cell = row.createCell(i);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(columnNames.get(i));
		}
	}

	private void addAllRowsInExcelSheet(Sheet sheet, int rowNum, List<RtrxModel> errorEventList) {

		Row row = null;
		Cell cell = null;
		for (int i = 0; i < errorEventList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxModel) errorEventList.get(i)).getOnlineDelRevInd());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxModel) errorEventList.get(i)).getCompanyCd());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxModel) errorEventList.get(i)).getPolicyNum());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxModel) errorEventList.get(i)).getCovSeqNo());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxModel) errorEventList.get(i)).getTrxCd());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxModel) errorEventList.get(i)).getRevCd());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxModel) errorEventList.get(i)).getErrArea());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxModel) errorEventList.get(i)).getErrorMessage());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxModel) errorEventList.get(i)).getAgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(errorEventList.get(i).getEffDtR()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(errorEventList.get(i).getProcessDtR()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			
			if (errorEventList.get(i).getTrxAmt() == null)
				errorEventList.get(i).setTrxAmt(0.0); 
			
			double d = errorEventList.get(i).getTrxAmt();
			cell.setCellValue(String.format("%.2f", d));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxModel) errorEventList.get(i)).getOriginatorCd());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxModel) errorEventList.get(i)).getLastName());
		}
	}
	
	/**
	 * Add rows in the excel sheet.
	 * 
	 * @param sheet
	 * @param rowNum
	 *            Starting index of row from which all rows need to be added.
	 */
	private void addRowsInExcelSheet(Sheet sheet, int rowNum,List<ErrorEventReverrIndexLine> errorEventList) {
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < errorEventList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ErrorEventReverrIndexLine) errorEventList.get(i)).getDeletedRevisedInd());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ErrorEventReverrIndexLine) errorEventList.get(i)).getCompanyCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ErrorEventReverrIndexLine) errorEventList.get(i)).getPolicyNumber());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ErrorEventReverrIndexLine) errorEventList.get(i)).getCoverageSeqNum());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ErrorEventReverrIndexLine) errorEventList.get(i)).getTrxCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ErrorEventReverrIndexLine) errorEventList.get(i)).getReversalCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ErrorEventReverrIndexLine) errorEventList.get(i)).getErrorCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ErrorEventReverrIndexLine) errorEventList.get(i)).getErrorMessage());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ErrorEventReverrIndexLine) errorEventList.get(i)).getAgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(errorEventList.get(i).getEffDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(errorEventList.get(i).getProcessDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			double d = errorEventList.get(i).getTrxAmount();
			cell.setCellValue(String.format("%.2f", d));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ErrorEventReverrIndexLine) errorEventList.get(i)).getOriginatorCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ErrorEventReverrIndexLine) errorEventList.get(i)).getDaysOnFile());
		}
	}

	@Override
	public String generateExcelFileToExportRtrxs2TobroModelData() {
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

		List<Rtrxs2TobroModel> validationErrorList = getRtrxs2TobroModelTableModel();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < validationErrorList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Rtrxs2TobroModel) validationErrorList.get(i)).getProducerGroup());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "RoleCode", validationErrorList.get(i).getLevel1AgentRoleCode())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Rtrxs2TobroModel) validationErrorList.get(i)).getLevel1AgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Rtrxs2TobroModel) validationErrorList.get(i)).getLevel1AgentProfile());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Rtrxs2TobroModel) validationErrorList.get(i)).getHierarchyAgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Rtrxs2TobroModel) validationErrorList.get(i)).getHierarchyAgentProfile());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Rtrxs2TobroModel) validationErrorList.get(i)).getHierarchyLevel());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Rtrxs2TobroModel) validationErrorList.get(i)).getErrorCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Rtrxs2TobroModel) validationErrorList.get(i)).getErrorMessage());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "LicenseStateCode", validationErrorList.get(i).getStateCode())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(validationErrorList.get(i).getValidationDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "LobCode", validationErrorList.get(i).getLicenseLoa())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(
					SelectHelper.getDisplayValue(getUserContext(), "LobCode", validationErrorList.get(i).getApptLoa())
							.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "IssueCounty", validationErrorList.get(i).getCountyCode())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "FINRASeriesCode",
					validationErrorList.get(i).getFinraSeriesCode()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "ProductTraining",
					validationErrorList.get(i).getProductTraining()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Rtrxs2TobroModel) validationErrorList.get(i)).getCompanyCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Rtrxs2TobroModel) validationErrorList.get(i)).getPolicyNumber());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Rtrxs2TobroModel) validationErrorList.get(i)).getTransactionCd());
		}
	}
	
	public void showPrimaryErrorsOnlyChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
	}

	@Override
	public List getErrorEventReverrIndexLineTableModel() {
		List<ErrorEventReverrIndexLine> valuesBO = getErrorEvent().getErrorEventReverrIndexLine();

		// Build a new list so sorting doesn't affect business object.
		errorEventReverrIndexLineTableModel = new ArrayList<ErrorEventReverrIndexLine>();
		for (int i = 0; i < valuesBO.size(); i++) {
			if (!revDelIndicator) {
				ErrorEventReverrIndexLine errorEventReverrIndexLine = valuesBO.get(i);
				if (!(errorEventReverrIndexLine.getDeletedRevisedInd().trim().equals("R")
						|| errorEventReverrIndexLine.getDeletedRevisedInd().trim().equals("D"))) {
					errorEventReverrIndexLineTableModel.add(errorEventReverrIndexLine);
				}
			} else {
				errorEventReverrIndexLineTableModel.add(valuesBO.get(i));
			}
		}
		// Sort list
		errorEventReverrIndexLineSorter.sort(errorEventReverrIndexLineTableModel);
		return errorEventReverrIndexLineTableModel;
	}
	
	public void showRevDelIndChanged(ValueChangeEvent event) {
		if (getRevDelIndicator()) {
			revDelIndicator = false;
		} else {
			revDelIndicator = true;
		}
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
	}
}
