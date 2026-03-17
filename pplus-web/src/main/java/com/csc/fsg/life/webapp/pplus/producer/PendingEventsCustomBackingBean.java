package com.csc.fsg.life.webapp.pplus.producer;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.common.util.FixedSizeArrayList;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.ApproverModel;
import com.csc.fsg.life.pplus.arch.bo.DtrxModel;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PendingEventsInq;
import com.csc.fsg.life.pplus.arch.bo.PendingEventsInqDcIndexLine;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.office.bo.MassSupProdChange;
import com.csc.fsg.life.pplus.policy.bo.AdvanceBalanceAdjustmentTrx;
import com.csc.fsg.life.pplus.policy.bo.AdvanceBalanceAdjustmentTrxTransactionInformationApproverArea;
import com.csc.fsg.life.pplus.policy.bo.AgentChangeTransaction;
import com.csc.fsg.life.pplus.policy.bo.AgentChangeTransactionTransactionInformationApproverArea;
import com.csc.fsg.life.pplus.policy.bo.AgentPolicyCommissionAdjustment;
import com.csc.fsg.life.pplus.policy.bo.AgentPolicyCommissionAdjustmentTransactionDataApproverArea;
import com.csc.fsg.life.pplus.policy.bo.PaymentTransaction;
import com.csc.fsg.life.pplus.policy.bo.PaymentTransactionApproverArea;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.RepositionTrx;
import com.csc.fsg.life.pplus.policy.bo.RepositionTrxTransactionInformationApproverArea;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransaction;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransactionApproverArea;
import com.csc.fsg.life.pplus.policy.copyobject.AdvanceBalanceAdjustmentTrxTransactionInformationApproverAreaCopyObject;
import com.csc.fsg.life.pplus.policy.copyobject.AgentChangeTransactionTransactionInformationApproverAreaCopyObject;
import com.csc.fsg.life.pplus.policy.copyobject.AgentPolicyCommissionAdjustmentTransactionDataApproverAreaCopyObject;
import com.csc.fsg.life.pplus.policy.copyobject.PaymentTransactionApproverAreaCopyObject;
import com.csc.fsg.life.pplus.policy.copyobject.RepositionTrxTransactionInformationApproverAreaCopyObject;
import com.csc.fsg.life.pplus.policy.copyobject.WritingAgentChangeTransactionApproverAreaCopyObject;
import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrx;
import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrxTransactionInformationApproverArea;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.BalanceAdjustment;
import com.csc.fsg.life.pplus.producer.bo.BalanceAdjustmentApproverArea;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrx;
import com.csc.fsg.life.pplus.producer.bo.FinancialMaintenance;
import com.csc.fsg.life.pplus.producer.bo.FinancialMaintenanceApproverArea;
import com.csc.fsg.life.pplus.producer.bo.MailingLabelRequestAdd;
import com.csc.fsg.life.pplus.producer.bo.MassPolicyProducerOfficeChange;
import com.csc.fsg.life.pplus.producer.bo.PendingMassTerminationRecord;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrx;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustment;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustmentTransactionDataApproverArea;
import com.csc.fsg.life.pplus.producer.copyobject.AgentHierarchyChangeTrxTransactionInformationApproverAreaCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.BalanceAdjustmentApproverAreaCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.FinancialMaintenanceApproverAreaCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.PreCalculatedAdjustmentTransactionDataApproverAreaCopyObject;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: ENH1243, T0202, T0199, ENH1267, PPLUS-2111, ENH1152, PPLUS-2532, PPLUS-2536, PPLUS-2583, PPLUS-2539,  */
/* 				  PPLUS-2581, PPLUS-2613, PPLUS-2688, PPLUS-2705, PPLUS-2685, PPLUS-2802, PPLUSDEV-6434, ENH1296, ENH1291, PPLUSDEV-8458,
 * 					ENH1518 */

/**
 * Basic backing bean for the PendingEvents event.
 */
public class PendingEventsCustomBackingBean extends PendingEventsBackingBean {
	private FacesErrorUtil errorUtil = null;
	private QuickTabBackingBean quickTabBackingBean;
	protected Object trxObject;
	private String trxCode;
	private boolean isNextBtnClicked;
	private boolean isPrevBtnClicked;

	private boolean isEventListRefreshScheduled = false;
	// public AgentMassChange agentMassChange = (AgentMassChange)
	// getBean("agentMassChange");
	public MassPolicyProducerOfficeChange massPolicyProducerOfficeChange = (MassPolicyProducerOfficeChange) getBean(
			"massPolicyProducerOfficeChange");
	public WritingAgentChangeTransaction writingAgentChangeTransaction = (WritingAgentChangeTransaction) getBean(
			"writingAgentChangeTransaction");

	public RepositionTrx repositionTrx = (RepositionTrx) getBean("repositionTrx");
	public AgentChangeTransaction agentChangeTransaction = (AgentChangeTransaction) getBean("agentChangeTransaction");
	public AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx = (AdvanceBalanceAdjustmentTrx) getBean(
			"advanceBalanceAdjustmentTrx");
	public AgentHierarchyChangeTrx agentHierarchyChangeTrx = (AgentHierarchyChangeTrx) getBean(
			"agentHierarchyChangeTrx");
	public PaymentTransaction paymentTransaction = (PaymentTransaction) getBean("paymentTransaction");
	public IdChange idChange = (IdChange) getBean("idChange");
	public PreCalculatedAdjustment preCalculatedAdjustment = (PreCalculatedAdjustment) getBean(
			"preCalculatedAdjustment");
	public ApproverModel approverModel = (ApproverModel) getBean("approverModel");
	public FinancialMaintenance financialMaintenance = (FinancialMaintenance) getBean("financialMaintenance");
	public BalanceAdjustment balanceAdjustment = (BalanceAdjustment) getBean("balanceAdjustment");
	public MassSupProdChange massSupProdChange = (MassSupProdChange) getBean("massSupProdChange");
	public CoverageAddTrx coverageAddTrx = (CoverageAddTrx) getBean("coverageAddTrx");
	public PolicyAddTrx policyAddTrx = (PolicyAddTrx) getBean("policyAddTrx");
	public MailingLabelRequestAdd mailingLabelRequestAdd = (MailingLabelRequestAdd) getBean("mailingLabelRequestAdd");
	public PendingMassTerminationRecord pendingMassTerminationRecord = (PendingMassTerminationRecord) getBean(
			"pendingMassTerminationRecord");
	public AgentPolicyCommissionAdjustment agentPolicyCommissionAdjustment = (AgentPolicyCommissionAdjustment) getBean(
			"agentPolicyCommissionAdjustment");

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

	/**
	 * Constructor
	 */
	public PendingEventsCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.PendingEventsCustom");

		pendingEventsInq = (PendingEventsInq) getBean("pendingEventsInq");

	}

	public void init() throws BusinessException {
		if (isInitialized()) {
			trackPageHistory();
			if (isEventListRefreshScheduled)
				refreshEventList();
			return;
		}

		PPlusUserContext context = (PPlusUserContext) getUserContext();
		String savedPolicyNbr = null;
		String savedAgent = null;
		revDelIndicator = true;
		/*
		 * This is to check if the pending icon has been clicked after a Policy
		 * has been searched for which will search for the policy if it has
		 * pending events otherwise a unfilled screen is returned
		 */
		if (context.getCurrentPolicy() != null) {
			// if
			// (context.getCurrentPolicy().getTrxPendingInd().equalsIgnoreCase("Y"))
			savedPolicyNbr = context.getCurrentPolicy().getPolicyNumber();
		}

		if (context.getCurrentProducer() != null) {
			// if (context.getCurrentProducer().getTrxPendingInd() != null &&
			// context.getCurrentProducer().getTrxPendingInd().equalsIgnoreCase("OL"))
			savedAgent = context.getCurrentProducer().getProducerId();
		}

		/*
		 * To avoid rendering of unwanted Summary Bar, clear context.
		 * 
		 * This must happen before a call to super.init(), during which a
		 * snapshot of context state is taken, in order to allow it to be
		 * restored when the user navigates from an event detail page directly
		 * back to Pending Events.
		 */
		context.clearContext();

		super.init();

		// There is a policy with pending events, set the fields
		if (savedPolicyNbr != null) {
			setAgentId("");
			setAgentProfile("");
			setMasterId(savedPolicyNbr);
			setOriginatorCode("");
			setEffectiveDate(null);
			setDcTrx("**");
			search();
			if (pendingEventsInq.getPendingEventsInqDcIndexLine().size() == 0)
				setMasterId("");
			return;
		}

		if (savedAgent != null) {
			setAgentId(savedAgent);
			setAgentProfile("");
			setMasterId("");
			setOriginatorCode("");
			setEffectiveDate(null);
			setDcTrx("**");
			search();
			return;
		}
		
		pendingEventsInq = (PendingEventsInq) getBean("pendingEventsInq");
	}

	public void pendingEventsSearchOptionChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext();
		searchType = (String) event.getNewValue();
		if (event.getNewValue().equals("A")) {
			try {
				// setting the index of first row to 0
				getPendingEventsInqDcIndexLineTableComponent().initDataScroller();
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				ServiceParam param = buildServiceParam();
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(pplusContext.getCompanyCode());
				inquiryRequest.setSearchCompanyCode("ALL"); // All company
				// search
				if (getRevDelIndicator())
					inquiryRequest.setDeletedRevisedInd("Y");
				else
					inquiryRequest.setDeletedRevisedInd("N");
				
				inquiryRequest.setMoreIndicator("N");
				inquiryRequest.setPreviousIndicator("N");
				pendingEventsInq = (PendingEventsInq) getPendingEventsService().inquire(param, inquiryRequest);
				if (pendingEventsInq != null) {
					if (pendingEventsInq.getMoreOccursIndicator().equals("Y")) {
						errorUtil.addBundleMessage("search_refinement_required");
						enableNextBtn = "Y";
					} else {
						enableNextBtn = "N";
					}
				}
			} catch (BusinessException be) {
				be.printStackTrace();
				FacesUtils.addErrorMessages(be);
			}
			criteriaDisabled = true;
			resetSearchCriteria();
		} else {
			criteriaDisabled = false;
			pendingEventsInq.getPendingEventsInqDcIndexLine().clear();
			resetSearchCriteria();
		}
		pendingEventsInqDcIndexLineDataClearSelectedPage();
		setPendingEventsInqDcIndexLineSelectedRows("");
		//getProducerPaymentRecordsApayOccursDataTableComponent().initDataScroller();
		getPendingEventsInqDcIndexLineTableComponent().initDataScroller();
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "PendingEvents");
		FacesContext.getCurrentInstance().renderResponse();
	}

	private void resetSearchCriteria() {
		setAgentId("");
		setAgentProfile("");
		setMasterId("");
		setOriginatorCode("");
		setEffectiveDate(null);
		setDcTrx("**");
		setSearchCompanyCode("ALL");
		if (!searchType.equalsIgnoreCase("A")) {
			enableNextBtn = null;
			enablePrevBtn = null;
		}
	}

	private String search() {
		
		if (!isPrevBtnClicked && !isNextBtnClicked) {
			enableNextBtn = null;
			enablePrevBtn = null;
		}
		// setting the index of first row to 0
		getPendingEventsInqDcIndexLineTableComponent().initDataScroller();
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext();
		try {
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			ServiceParam param = buildServiceParam();

			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(pplusContext.getCompanyCode());

			if (searchType.equalsIgnoreCase("A")) {
				inquiryRequest.setSearchCompanyCode("ALL");
			} else {
				inquiryRequest.setSearchCompanyCode(getSearchCompanyCode());
			}

			if (getAgentId() != null && getAgentId().trim().length() > 0)
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(getAgentId(), 10));

			if (getAgentProfile() != null && getAgentProfile().trim().length() > 0)
				inquiryRequest.setAgentProfile(getAgentProfile());

			if (getMasterId() != null && getMasterId().trim().length() > 0)
				inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(getMasterId(), 15));

			if (getOriginatorCode() != null && getOriginatorCode().trim().length() > 0)
				inquiryRequest.setOriginatorCode(getOriginatorCode());

			if (getEffectiveDate() != null && getEffectiveDate() != null)
				inquiryRequest.setEffectiveDate(getEffectiveDate());

			if (getDcTrx() != null && getDcTrx().trim().length() > 0 && !(getDcTrx().equalsIgnoreCase("**")))
				inquiryRequest.setDcTrx(getDcTrx());

			if (getIsSearchForApprover() == true) {
				inquiryRequest.setApprovalInd("P");
				setIsSearchForApprover(false);
			} else {
				inquiryRequest.setApprovalInd("");
			}
			
			if (getRevDelIndicator())
				inquiryRequest.setDeletedRevisedInd("Y");
			else
				inquiryRequest.setDeletedRevisedInd("N");
			
			if (isPrevBtnClicked) {
				inquiryRequest.setNextInquiryRetrievalKey(pendingEventsInq.getPrevKey());
				inquiryRequest.setPreviousIndicator(pendingEventsInq.getPrevOccursIndicator());
			} else if (isNextBtnClicked) {
				inquiryRequest.setNextInquiryRetrievalKey(pendingEventsInq.getNextKey());
				inquiryRequest.setMoreIndicator(pendingEventsInq.getMoreOccursIndicator());
			}
			pendingEventsInq = (PendingEventsInq) getPendingEventsService().inquire(param, inquiryRequest);

			if (pendingEventsInq != null) {
				if (pendingEventsInq.getMoreOccursIndicator().equals("Y")) {
					if (!isPrevBtnClicked && !isNextBtnClicked)
						errorUtil.addBundleMessage("search_refinement_required");
					enableNextBtn = "Y";
				} else {
					enableNextBtn = "N";
				}
				if (pendingEventsInq.getPrevOccursIndicator().equals("Y")) {
					enablePrevBtn = "Y";
				} else {
					enablePrevBtn = "N";
				}
			}
		} catch (BusinessException be) {
			be.printStackTrace();
			FacesUtils.addErrorMessages(be);
			pendingEventsInq.getPendingEventsInqDcIndexLine().clear();
		}
		pendingEventsInqDcIndexLineDataClearSelectedPage();
		setPendingEventsInqDcIndexLineSelectedRows("");
		isNextBtnClicked = false;
		isPrevBtnClicked = false;	
		if (searchType.equalsIgnoreCase("A")) {
			resetSearchCriteria();
		}
		return FacesUtils.getCurrentViewId();
	}

	public String processSearch() {
		// setting the index of first row to 0
		pendingEventsInqDcIndexLineDataClearSelectedPage();
		return search();
	}

	public void displayPendingTransactions() {
		if (searchType.equalsIgnoreCase("A"))
			setSearchCompanyCode(SelectHelper.getDefaultValue(getUserContext(), "Search_Company_Code"));
		pendingEventsInqDcIndexLineDataClearSelectedPage();
		setPendingEventsInqDcIndexLineSelectedRows("");
		setIsSearchForApprover(true);
		search();
	}

	public void pendingEventsInqDcIndexLineSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		PendingEventsInqDcIndexLine selectedObj = getPendingEventsInqDcIndexLineSelectedObject();

		if (selectedObj != null) {
			if (selectedObj.getDeletedRevisedInd().equalsIgnoreCase("D")) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("deleted_trx"));
				FacesUtils.redirectPage(FacesUtils.getCurrentViewId());
				FacesContext.getCurrentInstance().renderResponse();
				return;
			} else if (selectedObj.getDeletedRevisedInd().equalsIgnoreCase("R")) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("revised_trx"));
				FacesUtils.redirectPage(FacesUtils.getCurrentViewId());
				FacesContext.getCurrentInstance().renderResponse();
				return;
			}
			trxCode = selectedObj.getTrxCode();

			// Reconstructing the Trx Business Object from PendingEvent
			// Transactions.
			setTrxObject(reterieveTrxFromPendingEvents(selectedObj));
			checkAlreadyApprover();
			// Forwarding Control to the respective Business page.
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "PendingEvents");
			FacesContext.getCurrentInstance().renderResponse();
		}
	}

	private String actionForward() {
		// cpw
		if (trxCode.equalsIgnoreCase("Cpw")) {
			/** Set The Context */
			setPolicyContext();
			((PPlusUserContext) getUserContext()).setProducerChangeFromPending_ErrorEvent(true);

			/** Manage The Navigation Look & Feel */

			/** Render The Page */
			return "ProducerChange";
		}
		// cpr
		/* else */if (trxCode.equalsIgnoreCase("Cpr")) {
			/** Set The Context */
			setPolicyContext();
			((PPlusUserContext) getUserContext()).setRepositionFromPending_ErrorEvent(true);

			/** Render The Page */
			return "REPOSITION";
		}
		// cpk
		else if (trxCode.equalsIgnoreCase("Cpk")) {
			/** Set The Context */
			setPolicyContext();
			((PPlusUserContext) getUserContext()).setAdjustmentFromPending_ErrorEvent(true);

			/** Render The Page */
			return "ADJUSTMENT";
		}
		// cph
		else if (trxCode.equalsIgnoreCase("Cph")) {
			/** Set The Context */
			setPolicyContext();
			((PPlusUserContext) getUserContext()).setProducerReplacementFromPending_ErrorEvent(true);

			/** Render The Page */
			return "ProducerReplacement";
		}
		// //cpd
		// else if ( trxCode.equalsIgnoreCase("Cpd") )
		// {
		// /** Set The Context */
		// setPolicyContext();
		//
		// FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"ProducerChange");
		// FacesContext.getCurrentInstance().renderResponse();
		//
		// }
		// //cpd
		else if (trxCode.equalsIgnoreCase("Cpd")) {
			/** Set The Context */
			setPolicyContext();
			((PPlusUserContext) getUserContext()).setPolicyAdvancesFromPending_ErrorEvent(true);

			/** Render The Page */
			return "ADVANCESPOL";
		}
		// chr
		else if (trxCode.equalsIgnoreCase("Chr")) {
			/** Set The Context */
			setPolicyContext();
			((PPlusUserContext) getUserContext()).setHierarchyReplacementFromPending_ErrorEvent(true);

			/** Render The Page */
			return "HierarchyReplacement";
		}
		// cpe
		// else if ( trxCode.equalsIgnoreCase("Cpe") )
		// {
		// /** Set The Context */
		// setPolicyContext();
		//
		// FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"GENERAL");
		// FacesContext.getCurrentInstance().renderResponse();
		//
		// }
		// Ma & Na
		else if (trxCode.equalsIgnoreCase("Ma") || trxCode.equalsIgnoreCase("Na")
				|| trxCode.equalsIgnoreCase("Nd")
				|| trxCode.equalsIgnoreCase("Ra")) {
			/** Set The Context */
			setPolicyContext();
			((PPlusUserContext) getUserContext()).setDepositsFromPending_ErrorEvent(true);

			/** Render The Page */
			return "DEPOSITS";
		}
		// cpm ** No context settings needed.
		else if (trxCode.equalsIgnoreCase("Cpm")) {
			PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
			sessionData.initGeneral();
			((PPlusUserContext) getUserContext()).setMassPolicyProducerOfficeFromPending_ErrorEvent(true);
			return "MassPolicyProducerOfficeChange";
		}
		// if(for all producer pages)
		// ckca, ckcb, ckcc, ckcd
		else if (trxCode.equalsIgnoreCase("Ckca") || trxCode.equalsIgnoreCase("Ckcb")
				|| trxCode.equalsIgnoreCase("Ckcc") || trxCode.equalsIgnoreCase("Ckcd")) {
			initIdChange(trxCode);
			((PPlusUserContext) getUserContext()).setIdChangeFromPending_ErrorEvent(true);

			return "IdChange";
		}
		// caj, cai, cajx
		else if (trxCode.equalsIgnoreCase("Caj") || trxCode.equalsIgnoreCase("Cai")
				|| trxCode.equalsIgnoreCase("cajx")) {
			setProducerContext();
			((PPlusUserContext) getUserContext()).setProdAdjFromPending_ErrorEvent(true);

			return "PRODADJUSTMENT";
		}
		// csm
		else if (trxCode.equalsIgnoreCase("Csm")) {

			PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
			sessionData.initGeneral();
			((PPlusUserContext) getUserContext()).setMassSuperiorFromPending_ErrorEvent(true);

			return "MassSuperiorProducerChange";
		}
		// Ea
		else if ((trxCode.equalsIgnoreCase("Ea")) || (trxCode.equalsIgnoreCase("gs"))
				|| (trxCode.equalsIgnoreCase("Ngs")) || (trxCode.equalsIgnoreCase("Nea"))
				|| (trxCode.equalsIgnoreCase("gr")) || (trxCode.equalsIgnoreCase("Er"))) {
			PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
			sessionData.initGeneral();
			((PPlusUserContext) getUserContext()).setProducerCorrectionFromPending_ErrorEvent(true);
			((PPlusUserContext) getUserContext()).setMode(PPlusUserContext.MODE_MISC);

			return "PRODUCER_CORRECTION";
		}
		// Cla
		else if (trxCode.equalsIgnoreCase("Cla")) {
			PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
			sessionData.initGeneral();
			((PPlusUserContext) getUserContext()).setMailingFromPending_ErrorEvent(true);

			return "mailings";
		}
		// MCPD
		else if (trxCode.equalsIgnoreCase("MCPD")) {
			PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
			sessionData.initGeneral();
			((PPlusUserContext) getUserContext()).setMassProducerTerminationPending_ErrorEvent(true);

			return "MASS_TERMINATION";
		}

		return "PendingEvents";
	}

	private Object reterieveTrxFromPendingEvents(PendingEventsInqDcIndexLine pendingEventsInqDcIndexLine) {
		Object obj = null;
		if (pendingEventsInqDcIndexLine != null) {
			try {
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				ServiceParam param = buildServiceParam();
				inquiryRequest.setRecordType("D");
				inquiryRequest.setCompanyCode(pendingEventsInqDcIndexLine.getCompanyCode());
				inquiryRequest.setPplusPolNum(
						DAOUtils.getJustifiedString(pendingEventsInqDcIndexLine.getPolicyNumber().trim(), 15));
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(pendingEventsInqDcIndexLine.getAgentId(), 10));
				inquiryRequest.setAgentProfile(pendingEventsInqDcIndexLine.getAgentProfile());
				inquiryRequest.setDcTrx(pendingEventsInqDcIndexLine.getTrxCode());
				inquiryRequest.setOrigEffectiveDate(pendingEventsInqDcIndexLine.getEffectiveDate());

				if (pendingEventsInqDcIndexLine.getDateProcessed() != null)
					inquiryRequest.setFetchDate(pendingEventsInqDcIndexLine.getDateProcessed());

				inquiryRequest.setFetchTime(pendingEventsInqDcIndexLine.getTimeProcessed());
				inquiryRequest.setGroupProcessInd(pendingEventsInqDcIndexLine.getGroupProcInd());

				obj = getPendingEventsService().inquiryTrxArea(param, inquiryRequest);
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

	private void setProducerContext() {
		ServiceParam param = buildServiceParam();

		String agentId = getPendingEventsInqDcIndexLineSelectedObject().getAgentId();

		// DO the actual search.
		Producer requestData = (Producer) getBean("producer");
		requestData.setCompanyCode(getUserContext().getCompanyCode());
		requestData.setProducerId(agentId);

		try {
			Producer newProducer = getPendingEventsService().findProducer(param, requestData);
			// Deal with null producer.
			if (newProducer == null) {
				FacesUtils.addErrorMessage(agentId + " " + errorUtil.getMessage("no_agt"));
				return;
			}

			// Add producer to user context and set MODE
			PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
			sessionData.initProducer(newProducer);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
			return;
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return;
		}

		// Set active tab as NULL as quick tabs need to be shown only on demand.
		// If the Producer slider isn't the currently open one, then open it.
		/*
		 * String activeTab = quickTabBackingBean.getActiveTab(); if ((activeTab
		 * == null) || (activeTab.trim().length() == 0))
		 * quickTabBackingBean.setActiveTab("ProducerSlider");
		 */
		quickTabBackingBean.setActiveTab(null);

	}

	private void setPolicyContext() {
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext();
		String companyCode = pplusContext.getCompanyCode();
		String policyId = getPendingEventsInqDcIndexLineSelectedObject().getPolicyNumber();

		ServiceParam param = buildServiceParam();
		// DO the actual search.
		try {
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setMasterId(DAOUtils.getJustifiedString(policyId, 15));

			PolicyCommission policyComm = (PolicyCommission) getPendingEventsService().findPolicy(param,
					inquiryRequest);

			if (policyComm == null) {
				FacesUtils.addErrorMessage(policyId + " " + errorUtil.getMessage("no_policy"));
				return;
			}

			// Add policy to user context and set MODE
			((PPlusUserContext) getUserContext()).setTypeOfSearch("GENERAL");
			PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
			sessionData.initPolicy(policyComm);
		} catch (BusinessObjectException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			saveMessages();
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			saveMessages();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			saveMessages();
		}

		// If the Search slider isn't the currently open one, then open it.
		String activeTab = quickTabBackingBean.getActiveTab();

		if ((activeTab == null) || (activeTab.trim().length() == 0)
				|| !activeTab.equalsIgnoreCase("ClassicSearchSlider"))
			quickTabBackingBean.setActiveTab("ClassicSearchSlider");

	}

	/**
	 * Initialize context to the specified producer or agency according to the
	 * transaction.
	 */
	private void initIdChange(String trxCode) {
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		IdChange idChange = (IdChange) getBean("idChange");
		idChange = (IdChange) reterieveTrxFromPendingEvents(getPendingEventsInqDcIndexLineSelectedObject());

		if (trxCode.equalsIgnoreCase("ckcb") || trxCode.equalsIgnoreCase("ckcc") || trxCode.equalsIgnoreCase("ckcd")) {
			try {
				AgentPersonal agtPrsnl = (AgentPersonal) getBean("agentPersonal");
				Producer producer = (Producer) getBean("producer");
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				ServiceParam param = buildServiceParam();
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(idChange.getCompanyCode());
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(idChange.getAgentId(), 10));
				agtPrsnl = (AgentPersonal) getPendingEventsService().inquireAgent(param, inquiryRequest);

				producer.setCompanyCode(idChange.getCompanyCode());
				producer.setProducerId(idChange.getAgentId());

				if (agtPrsnl != null) {
					producer.setLegacyId(agtPrsnl.getNationalProdNo());
					producer.setSexCode(agtPrsnl.getSexCode());
					if (agtPrsnl.getSexCode().equalsIgnoreCase("E")) {
						producer.setTaxId(agtPrsnl.getCorpTaxNumber());
						producer.setTaxSuffix(agtPrsnl.getCorpTaxSuffix());
						producer.setCorporateName(agtPrsnl.getCorporateName());
					} else {
						producer.setSuffix(agtPrsnl.getNameSuffix());
						producer.setPrefix(agtPrsnl.getNamePrefix());
						producer.setFirstName(agtPrsnl.getFirstName());
						producer.setMiddleName(agtPrsnl.getMiddleName());
						producer.setLastName(agtPrsnl.getLastName());
						producer.setTaxId(agtPrsnl.getTaxNumber());
						producer.setTaxSuffix(agtPrsnl.getTaxSuffix());
					}

					idChange.setOldTaxIdNumber19(agtPrsnl.getTaxNumber());
					idChange.setOldTaxIdSuffix(agtPrsnl.getTaxSuffix());
				}
				sessionData.initProducer(producer);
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
			Agency agency = (Agency) getBean("agency");

			AgencyModel requestData = (AgencyModel) getBean("agencyModel");
			requestData.setCompanyCode(idChange.getCompanyCode());
			requestData.setAgencyNumber(idChange.getOldAgencyNumber());

			try {
				AgencyModel agencyData = getPendingEventsService().selectByPrimaryKey(getUserContext(), requestData);

				agency.setCompanyCode(idChange.getCompanyCode());
				agency.setAgencyNumber(idChange.getOldAgencyNumber());
				if (agencyData != null)
					agency.setAgencyName(agencyData.getAgencyName());
				sessionData.initAgency(agency);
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
		search();
	}

	public void processDelete() {
		if (getDeleteStatus().equalsIgnoreCase("yes")) {
			/*
			 * if (getPendingEventsInqDcIndexLineSelectedObject() != null) { try
			 * { getPendingEventsInqDcIndexLineSelectedObject().
			 * setDeletedRevisedInd("D"); } catch (BusinessObjectException e) {
			 * // TODO Auto-generated catch block e.printStackTrace(); } }
			 */ServiceParam param = buildServiceParam();
			try {

				if (getTrxCode().equalsIgnoreCase("Cpw")) {
					writingAgentChangeTransaction = (WritingAgentChangeTransaction) getTrxObject();
					writingAgentChangeTransaction.setActionInd("D");
					getPendingEventsService().update(param, writingAgentChangeTransaction);
				}

				if (getTrxCode().equalsIgnoreCase("Cpr")) {
					repositionTrx = (RepositionTrx) getTrxObject();
					repositionTrx.setActionInd("D");
					getPendingEventsService().update(param, repositionTrx);
				}

				if (getTrxCode().equalsIgnoreCase("Cpk")) {
					agentPolicyCommissionAdjustment = (AgentPolicyCommissionAdjustment) getTrxObject();
					agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey()
							.setPolicyNumber(DAOUtils.getJustifiedString(agentPolicyCommissionAdjustment
									.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getPolicyNumber(), 15));

					agentPolicyCommissionAdjustment.setActionInd("D");
					getPendingEventsService().update(param, agentPolicyCommissionAdjustment);

				}

				if (getTrxCode().equalsIgnoreCase("Cph")) {
					agentChangeTransaction = (AgentChangeTransaction) getTrxObject();
					if (agentChangeTransaction != null) {
						if (agentChangeTransaction.getOriginatorCode().equalsIgnoreCase("CPM")) {
							FacesUtils.addErrorMessage(errorUtil.getMessage("CA13"));
							return;
						}
						agentChangeTransaction.setActionInd("D");
						getPendingEventsService().update(param, agentChangeTransaction);
					}

				}
				if (getTrxCode().equalsIgnoreCase("Cpd")) {
					advanceBalanceAdjustmentTrx = (AdvanceBalanceAdjustmentTrx) getTrxObject();
					advanceBalanceAdjustmentTrx.setActionInd("D");
					getPendingEventsService().update(param, advanceBalanceAdjustmentTrx);

				}
				if (getTrxCode().equalsIgnoreCase("Chr")) {
					agentHierarchyChangeTrx = (AgentHierarchyChangeTrx) getTrxObject();
					agentHierarchyChangeTrx.setActionInd("D");
					getPendingEventsService().update(param, agentHierarchyChangeTrx);
				}
				if (getTrxCode().equalsIgnoreCase("Ma") || getTrxCode().equalsIgnoreCase("Na")) {
					paymentTransaction = (PaymentTransaction) getTrxObject();
					paymentTransaction.setActionInd("D");
					getPendingEventsService().update(param, paymentTransaction);
				}

				if (getTrxCode().equalsIgnoreCase("Cpm")) {

					massPolicyProducerOfficeChange = (MassPolicyProducerOfficeChange) getTrxObject();
					massPolicyProducerOfficeChange.setTrxCode("CPM");
					massPolicyProducerOfficeChange.setActionInd("D");

					getPendingEventsService().update(param, massPolicyProducerOfficeChange);
					((PPlusUserContext) getUserContext()).setMassPolicyProducerOfficeFromPending_ErrorEvent(false);
				}

				if (trxCode.equalsIgnoreCase("Ckca") || trxCode.equalsIgnoreCase("Ckcb")
						|| trxCode.equalsIgnoreCase("Ckcc") || trxCode.equalsIgnoreCase("Ckcd")) {
					idChange = (IdChange) getTrxObject();
					idChange.setActionInd("D");
					idChange.setEffectiveDate(new Date(System.currentTimeMillis()));
					getPendingEventsService().update(param, idChange);
				}
				if (trxCode.equalsIgnoreCase("Caj") || trxCode.equalsIgnoreCase("Cai")
						|| trxCode.equalsIgnoreCase("cajx")) {

					if (trxCode.equalsIgnoreCase("cajx")) {
						preCalculatedAdjustment = (PreCalculatedAdjustment) getTrxObject();

						if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getReasonCode() != null
								&& preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getReasonCode()
										.trim().equals("01")) {
							FacesUtils.addErrorMessage(errorUtil.getMessage("cannot_delete_pod_adj"));
							return;
						}
						preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().setTrxCode("CAJX");
						preCalculatedAdjustment.getPreCalculatedAdjustmentHeaderInfo().setActionInd("D");
						getPendingEventsService().deletePreCalc(param, preCalculatedAdjustment);
					}
					if (trxCode.equalsIgnoreCase("Caj")) {
						balanceAdjustment = (BalanceAdjustment) getTrxObject();

						if (balanceAdjustment.getReasonCode() != null
								&& balanceAdjustment.getReasonCode().trim().equals("01")) {
							FacesUtils.addErrorMessage(errorUtil.getMessage("cannot_delete_pod_adj"));
							return;
						}
						balanceAdjustment.setTrxCode("CAJ");
						balanceAdjustment.setActionInd("D");
						getPendingEventsService().deleteBalAdj(param, balanceAdjustment);
					}
					if (trxCode.equalsIgnoreCase("Cai")) {
						financialMaintenance = (FinancialMaintenance) getTrxObject();
						financialMaintenance.setTrxCode("CAI");
						financialMaintenance.setRecordType("D");
						financialMaintenance.setActionInd("D");
						getPendingEventsService().deleteFinMain(param, financialMaintenance);
					}

				}

				if (getTrxCode().equalsIgnoreCase("Csm")) {

					massSupProdChange = (MassSupProdChange) getTrxObject();

					massSupProdChange.setActionInd("D");
					getPendingEventsService().update(param, massSupProdChange);
				}

				if ((trxCode.equalsIgnoreCase("gs")) || (trxCode.equalsIgnoreCase("Ngs"))
						|| (trxCode.equalsIgnoreCase("gr"))) {
					coverageAddTrx = (CoverageAddTrx) getTrxObject();
					coverageAddTrx.setRecordType("D");
					coverageAddTrx.setActionInd("D");
					getPendingEventsService().deleteCoverageAddTransaction(param, coverageAddTrx);
				}
				if ((trxCode.equalsIgnoreCase("Ea")) || (trxCode.equalsIgnoreCase("Nea"))
						|| (trxCode.equalsIgnoreCase("Er"))) {
					policyAddTrx = (PolicyAddTrx) getTrxObject();
					policyAddTrx.setRecordType("D");
					policyAddTrx.setActionInd("D");
					getPendingEventsService().deletePolicyAddTransaction(param, policyAddTrx);
				}

				if (getTrxCode().equalsIgnoreCase("Cla")) {
					mailingLabelRequestAdd = (MailingLabelRequestAdd) getTrxObject();
					mailingLabelRequestAdd.setActionInd("D");
					getPendingEventsService().delete(param, mailingLabelRequestAdd);
				}
				if (getTrxCode().equalsIgnoreCase("MCPD")) {
					pendingMassTerminationRecord = (PendingMassTerminationRecord) getTrxObject();
					pendingMassTerminationRecord.setActionInd("D");
					getPendingEventsService().delete(param, pendingMassTerminationRecord);

				}

				// transaction processed successfully
				setSuccessful(true);
				setFieldChangeInd(false);
				processSearch();
				setSearchCompanyCode(SelectHelper.getDefaultValue(getUserContext(), "Search_Company_Code"));
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));
			} catch (ServiceManagerException e) {
				FacesUtils.addErrorMessages(e);
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
			}
			setDeleteStatus("");
		}

	}

	public void processView() {
		PendingEventsInqDcIndexLine selectedObj = getPendingEventsInqDcIndexLineSelectedObject();

		if (selectedObj != null) {
			((PPlusUserContext) getUserContext()).setCompanyCode(selectedObj.getCompanyCode());
			// Forwarding Control to the respective Business page.
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, actionForward());
			FacesContext.getCurrentInstance().renderResponse();
		}

		FacesUtils.redirectPage(FacesUtils.getCurrentViewId());
	}

	@Override
	public String generateExcelFileToExportPendingEventsInqDcIndexLineData() {
		createExcelSheetForPendingEventData(false, pendingEventsInq.getPendingEventsInqDcIndexLine());
		return "success";
	}

	private void createExcelSheetForPendingEventData(boolean exportAll, List pendingEventRecords) {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("PendingEvents");
		addColumnsInExcelSheet(sheet, 0);
		if (exportAll)
			addAllPendingEventRecordsInExcelSheet(sheet, 1, pendingEventRecords);
		else
			addRowsInExcelSheet(sheet, 1, pendingEventRecords);
			
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Pending Event Data.xlsx");
			workbook.write(os);
			os.flush();
			os.close();
			FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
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
		columnNames.add("Producer");
		columnNames.add("Profile");
		columnNames.add("Effective Date");
		columnNames.add("Event");
		columnNames.add("Trans Amount");
		columnNames.add("Last Changed ID");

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
	private void addRowsInExcelSheet(Sheet sheet, int rowNum, List<PendingEventsInqDcIndexLine> pendingEventsList) {

		Row row = null;
		Cell cell = null;
		for (int i = 0; i < pendingEventsList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PendingEventsInqDcIndexLine) pendingEventsList.get(i)).getDeletedRevisedInd());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PendingEventsInqDcIndexLine) pendingEventsList.get(i)).getCompanyCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PendingEventsInqDcIndexLine) pendingEventsList.get(i)).getPolicyNumber());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PendingEventsInqDcIndexLine) pendingEventsList.get(i)).getAgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PendingEventsInqDcIndexLine) pendingEventsList.get(i)).getAgentProfile());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(pendingEventsList.get(i).getEffectiveDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PendingEventsInqDcIndexLine) pendingEventsList.get(i)).getTrxCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			double d = pendingEventsList.get(i).getTrxAmount();
			cell.setCellValue(String.format("%.2f", d));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PendingEventsInqDcIndexLine) pendingEventsList.get(i)).getOriginatorCode());
		}
	}

	public String showApprovers() {
		if (getPendingEventsInqDcIndexLineSelectedObject() == null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_row_sel"));
			return "failure";
		}
		setIsApproverInfoDialogVisible(true);
		getApproverModel().clear();
		try {
			fetchApproverInfo(getPendingEventsInqDcIndexLineSelectedObject());
		} catch (ServiceManagerException e) {
			setIsApproverInfoDialogVisible(false);
			FacesUtils.addErrorMessage(e.getMessage());
		} catch (BusinessException e) {
			setIsApproverInfoDialogVisible(false);
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return "success";
	}

	@SuppressWarnings("unused")
	private void fetchApproverInfo(PendingEventsInqDcIndexLine selectedObj)
			throws ServiceManagerException, BusinessException {

		if (selectedObj.getTrxCode().equalsIgnoreCase("cajx")) {
			preCalculatedAdjustment = (PreCalculatedAdjustment) getTrxObject();
			setTransactionCode(preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getTrxCode());
			setTransactionAmount(
					preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPreCalculatedAmount());
			setNumOfApprovers(
					preCalculatedAdjustment.getPreCalculatedAdjustmentHeaderInfo().getNumberApproversNeeded());
			setOriginalUserId(preCalculatedAdjustment.getPreCalculatedAdjustmentHeaderInfo().getOriginalUserId());
			List<PreCalculatedAdjustmentTransactionDataApproverArea> valuesBO = new FixedSizeArrayList<>(10);
			valuesBO = preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData()
					.getPreCalculatedAdjustmentTransactionDataApproverArea();

			// Build a new list so sorting doesn't affect business object.
			for (int i = 0; i < valuesBO.size(); i++) {
				ApproverModel approverModel = (ApproverModel) getBean("approverModel");
				approverModel.setApproverUserId(valuesBO.get(i).getApproverUserId());
				approverModel.setApprovalDate(valuesBO.get(i).getApprovalDate());
				getApproverModel().add(approverModel);
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("cpr")) {
			repositionTrx = (RepositionTrx) getTrxObject();
			setTransactionCode(repositionTrx.getTrxCode());
			setTransactionAmount(repositionTrx.getTrxAmount());
			setNumOfApprovers(repositionTrx.getNumberApproversNeeded());
			setOriginalUserId(repositionTrx.getOriginalUserId());
			List<RepositionTrxTransactionInformationApproverArea> valuesBO = new FixedSizeArrayList<>(10);
			valuesBO = repositionTrx.getRepositionTrxTransactionInformation()
					.getRepositionTrxTransactionInformationApproverArea();
			// Build a new list so sorting doesn't affect business object.
			for (int i = 0; i < valuesBO.size(); i++) {
				ApproverModel approverModel = (ApproverModel) getBean("approverModel");
				approverModel.setApproverUserId(valuesBO.get(i).getApproverUserId());
				approverModel.setApprovalDate(valuesBO.get(i).getApprovalDate());
				getApproverModel().add(approverModel);
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("ma") || selectedObj.getTrxCode().equalsIgnoreCase("na")) {
			paymentTransaction = (PaymentTransaction) getTrxObject();
			setTransactionCode(paymentTransaction.getTrxCode());
			setTransactionAmount(paymentTransaction.getTrxAmount());
			setNumOfApprovers(paymentTransaction.getNumberApproversNeeded());
			setOriginalUserId(paymentTransaction.getOriginalUserId());
			List<PaymentTransactionApproverArea> valuesBO = new FixedSizeArrayList<>(10);
			valuesBO = paymentTransaction.getPaymentTransactionApproverArea();
			// Build a new list so sorting doesn't affect business object.
			for (int i = 0; i < valuesBO.size(); i++) {
				ApproverModel approverModel = (ApproverModel) getBean("approverModel");
				approverModel.setApproverUserId(valuesBO.get(i).getApproverUserId());
				approverModel.setApprovalDate(valuesBO.get(i).getApprovalDate());
				getApproverModel().add(approverModel);
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("cpw")) {
			writingAgentChangeTransaction = (WritingAgentChangeTransaction) getTrxObject();
			setTransactionCode(writingAgentChangeTransaction.getTrxCode());
			setTransactionAmount(writingAgentChangeTransaction.getTrxAmount());
			setNumOfApprovers(writingAgentChangeTransaction.getNumberApproversNeeded());
			setOriginalUserId(writingAgentChangeTransaction.getOriginalUserId());
			List<WritingAgentChangeTransactionApproverArea> valuesBO = new FixedSizeArrayList<>(10);
			valuesBO = writingAgentChangeTransaction.getWritingAgentChangeTransactionApproverArea();
			// Build a new list so sorting doesn't affect business object.
			for (int i = 0; i < valuesBO.size(); i++) {
				ApproverModel approverModel = (ApproverModel) getBean("approverModel");
				approverModel.setApproverUserId(valuesBO.get(i).getApproverUserId());
				approverModel.setApprovalDate(valuesBO.get(i).getApprovalDate());
				getApproverModel().add(approverModel);
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("cph")) {
			agentChangeTransaction = (AgentChangeTransaction) getTrxObject();
			setTransactionCode(agentChangeTransaction.getTrxCode());
			setTransactionAmount(agentChangeTransaction.getTrxAmount());
			setNumOfApprovers(agentChangeTransaction.getNumberApproversNeeded());
			setOriginalUserId(agentChangeTransaction.getOriginalUserId());
			List<AgentChangeTransactionTransactionInformationApproverArea> valuesBO = new FixedSizeArrayList<>(10);
			valuesBO = agentChangeTransaction.getAgentChangeTransactionTransactionInformation()
					.getAgentChangeTransactionTransactionInformationApproverArea();
			// Build a new list so sorting doesn't affect business object.
			for (int i = 0; i < valuesBO.size(); i++) {
				ApproverModel approverModel = (ApproverModel) getBean("approverModel");
				approverModel.setApproverUserId(valuesBO.get(i).getApproverUserId());
				approverModel.setApprovalDate(valuesBO.get(i).getApprovalDate());
				getApproverModel().add(approverModel);
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("chr")) {
			agentHierarchyChangeTrx = (AgentHierarchyChangeTrx) getTrxObject();
			setTransactionCode(agentHierarchyChangeTrx.getTrxCode());
			setTransactionAmount(agentHierarchyChangeTrx.getTrxAmount());
			setNumOfApprovers(agentHierarchyChangeTrx.getNumberApproversNeeded());
			setOriginalUserId(agentHierarchyChangeTrx.getOriginalUserId());
			List<AgentHierarchyChangeTrxTransactionInformationApproverArea> valuesBO = new FixedSizeArrayList<>(10);
			valuesBO = agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation()
					.getAgentHierarchyChangeTrxTransactionInformationApproverArea();
			// Build a new list so sorting doesn't affect business object.
			for (int i = 0; i < valuesBO.size(); i++) {
				ApproverModel approverModel = (ApproverModel) getBean("approverModel");
				approverModel.setApproverUserId(valuesBO.get(i).getApproverUserId());
				approverModel.setApprovalDate(valuesBO.get(i).getApprovalDate());
				getApproverModel().add(approverModel);
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("cai")) {
			financialMaintenance = (FinancialMaintenance) getTrxObject();
			setTransactionCode(financialMaintenance.getTrxCode());
			setTransactionAmount(financialMaintenance.getTrxAmount());
			setNumOfApprovers(financialMaintenance.getNumberApproversNeeded());
			setOriginalUserId(financialMaintenance.getOriginalUserId());
			List<FinancialMaintenanceApproverArea> valuesBO = new FixedSizeArrayList<>(10);
			valuesBO = financialMaintenance.getFinancialMaintenanceApproverArea();
			// Build a new list so sorting doesn't affect business object.
			for (int i = 0; i < valuesBO.size(); i++) {
				// approverModelTableModel.add(valuesBO.get(i));
				ApproverModel approverModel = (ApproverModel) getBean("approverModel");
				approverModel.setApproverUserId(valuesBO.get(i).getApproverUserId());
				approverModel.setApprovalDate(valuesBO.get(i).getApprovalDate());
				getApproverModel().add(approverModel);
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("caj")) {
			balanceAdjustment = (BalanceAdjustment) getTrxObject();
			setTransactionCode(balanceAdjustment.getTrxCode());
			setTransactionAmount(balanceAdjustment.getAdjustmentAmount());
			setNumOfApprovers(balanceAdjustment.getNumberApproversNeeded());
			setOriginalUserId(balanceAdjustment.getOriginalUserId());
			List<BalanceAdjustmentApproverArea> valuesBO = new FixedSizeArrayList<>(10);
			valuesBO = balanceAdjustment.getBalanceAdjustmentApproverArea();
			// Build a new list so sorting doesn't affect business object.
			for (int i = 0; i < valuesBO.size(); i++) {
				ApproverModel approverModel = (ApproverModel) getBean("approverModel");
				approverModel.setApproverUserId(valuesBO.get(i).getApproverUserId());
				approverModel.setApprovalDate(valuesBO.get(i).getApprovalDate());
				getApproverModel().add(approverModel);
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("cpk")) {
			agentPolicyCommissionAdjustment = (AgentPolicyCommissionAdjustment) getTrxObject();
			setTransactionCode(
					agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getTrxCode());
			setTransactionAmount(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData()
					.getCommAdjAmt());
			setNumOfApprovers(agentPolicyCommissionAdjustment.getNumberApproversNeeded());
			setOriginalUserId(agentPolicyCommissionAdjustment.getOriginalUserId());
			List<AgentPolicyCommissionAdjustmentTransactionDataApproverArea> valuesBO = new FixedSizeArrayList<>(10);
			valuesBO = agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData()
					.getAgentPolicyCommissionAdjustmentTransactionDataApproverArea();
			// Build a new list so sorting doesn't affect business object.
			for (int i = 0; i < valuesBO.size(); i++) {
				ApproverModel approverModel = (ApproverModel) getBean("approverModel");
				approverModel.setApproverUserId(valuesBO.get(i).getApproverUserId());
				approverModel.setApprovalDate(valuesBO.get(i).getApprovalDate());
				getApproverModel().add(approverModel);
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("cpd")) {
			advanceBalanceAdjustmentTrx = (AdvanceBalanceAdjustmentTrx) getTrxObject();
			setTransactionCode(advanceBalanceAdjustmentTrx.getTrxCode());
			setTransactionAmount(advanceBalanceAdjustmentTrx.getTrxAmount());
			setNumOfApprovers(advanceBalanceAdjustmentTrx.getNumberApproversNeeded());
			setOriginalUserId(advanceBalanceAdjustmentTrx.getOriginalUserId());
			List<AdvanceBalanceAdjustmentTrxTransactionInformationApproverArea> valuesBO = new FixedSizeArrayList<>(10);
			valuesBO = advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation()
					.getAdvanceBalanceAdjustmentTrxTransactionInformationApproverArea();
			// Build a new list so sorting doesn't affect business object.
			for (int i = 0; i < valuesBO.size(); i++) {
				ApproverModel approverModel = (ApproverModel) getBean("approverModel");
				approverModel.setApproverUserId(valuesBO.get(i).getApproverUserId());
				approverModel.setApprovalDate(valuesBO.get(i).getApprovalDate());
				getApproverModel().add(approverModel);
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("ckca") || selectedObj.getTrxCode().equalsIgnoreCase("ckcb")
				|| selectedObj.getTrxCode().equalsIgnoreCase("ckcc")
				|| selectedObj.getTrxCode().equalsIgnoreCase("ckcd") || selectedObj.getTrxCode().equalsIgnoreCase("cla")
				|| selectedObj.getTrxCode().equalsIgnoreCase("cpe") || selectedObj.getTrxCode().equalsIgnoreCase("cpm")
				|| selectedObj.getTrxCode().equalsIgnoreCase("cre2") || selectedObj.getTrxCode().equalsIgnoreCase("csm")
				|| selectedObj.getTrxCode().equalsIgnoreCase("ea")
				|| selectedObj.getTrxCode().equalsIgnoreCase("ckerca")
				|| selectedObj.getTrxCode().equalsIgnoreCase("gs") || selectedObj.getTrxCode().equalsIgnoreCase("mcpd")
				|| selectedObj.getTrxCode().equalsIgnoreCase("nea") || selectedObj.getTrxCode().equalsIgnoreCase("ngs")
				|| selectedObj.getTrxCode().equalsIgnoreCase("tb")) {
			setTransactionCode("");
			setTransactionAmount(null);
			setNumOfApprovers("");
			setOriginalUserId("");
			approverModelTableModel = null;
		}
	}

	public String submitModalDialog() throws BusinessObjectException {
		if (getIsApproverInfoDialogVisible() == true) {
			setIsApproverInfoDialogVisible(false);
			// Add only those components which needs to be rerendered on
			// submitting the ID Change Modal Dialog.
			setComponentsToRerender(":mainform:hiddenPanelGroup");
		}
		return "success";
	}

	public String cancelModalDialog() {
		setIsApproverInfoDialogVisible(false);
		return "success";
	}

	public void checkAlreadyApprover() {
		setIsAlreadyApprover(false);
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext();
		PendingEventsInqDcIndexLine selectedObj = getPendingEventsInqDcIndexLineSelectedObject();
		if (selectedObj.getTrxCode().equalsIgnoreCase("ma") || selectedObj.getTrxCode().equalsIgnoreCase("na")) {
			paymentTransaction = (PaymentTransaction) getTrxObject();
			if (paymentTransaction != null) {
				List<PaymentTransactionApproverArea> valuesBO = new FixedSizeArrayList<>(10);
				valuesBO = paymentTransaction.getPaymentTransactionApproverArea();
				for (int i = 0; i < valuesBO.size(); i++) {
					if (pplusContext.getUserId().equalsIgnoreCase(valuesBO.get(i).getApproverUserId())) {
						setIsAlreadyApprover(true);
						break;
					} else {
						setIsAlreadyApprover(false);
					}
				}
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("cajx")) {
			preCalculatedAdjustment = (PreCalculatedAdjustment) getTrxObject();
			if (preCalculatedAdjustment != null) {
				List<PreCalculatedAdjustmentTransactionDataApproverArea> valuesBO = new FixedSizeArrayList<>(10);
				valuesBO = preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData()
						.getPreCalculatedAdjustmentTransactionDataApproverArea();
				for (int i = 0; i < valuesBO.size(); i++) {
					if (pplusContext.getUserId().equalsIgnoreCase(valuesBO.get(i).getApproverUserId())) {
						setIsAlreadyApprover(true);
						break;
					} else {
						setIsAlreadyApprover(false);
					}
				}
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("cpr")) {
			repositionTrx = (RepositionTrx) getTrxObject();
			if (repositionTrx != null) {
				List<RepositionTrxTransactionInformationApproverArea> valuesBO = new FixedSizeArrayList<>(10);
				valuesBO = repositionTrx.getRepositionTrxTransactionInformation()
						.getRepositionTrxTransactionInformationApproverArea();
				for (int i = 0; i < valuesBO.size(); i++) {
					if (pplusContext.getUserId().equalsIgnoreCase(valuesBO.get(i).getApproverUserId())) {
						setIsAlreadyApprover(true);
						break;
					} else {
						setIsAlreadyApprover(false);
					}
				}
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("cpw")) {
			writingAgentChangeTransaction = (WritingAgentChangeTransaction) getTrxObject();
			if (writingAgentChangeTransaction != null) {
				List<WritingAgentChangeTransactionApproverArea> valuesBO = new FixedSizeArrayList<>(10);
				valuesBO = writingAgentChangeTransaction.getWritingAgentChangeTransactionApproverArea();
				for (int i = 0; i < valuesBO.size(); i++) {
					if (pplusContext.getUserId().equalsIgnoreCase(valuesBO.get(i).getApproverUserId())) {
						setIsAlreadyApprover(true);
						break;
					} else {
						setIsAlreadyApprover(false);
					}
				}
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("cph")) {
			agentChangeTransaction = (AgentChangeTransaction) getTrxObject();
			if (agentChangeTransaction != null) {
				List<AgentChangeTransactionTransactionInformationApproverArea> valuesBO = new FixedSizeArrayList<>(10);
				valuesBO = agentChangeTransaction.getAgentChangeTransactionTransactionInformation()
						.getAgentChangeTransactionTransactionInformationApproverArea();
				;
				for (int i = 0; i < valuesBO.size(); i++) {
					if (pplusContext.getUserId().equalsIgnoreCase(valuesBO.get(i).getApproverUserId())) {
						setIsAlreadyApprover(true);
						break;
					} else {
						setIsAlreadyApprover(false);
					}
				}
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("chr")) {
			agentHierarchyChangeTrx = (AgentHierarchyChangeTrx) getTrxObject();
			if (agentHierarchyChangeTrx != null) {
				List<AgentHierarchyChangeTrxTransactionInformationApproverArea> valuesBO = new FixedSizeArrayList<>(10);
				valuesBO = agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation()
						.getAgentHierarchyChangeTrxTransactionInformationApproverArea();
				for (int i = 0; i < valuesBO.size(); i++) {
					if (pplusContext.getUserId().equalsIgnoreCase(valuesBO.get(i).getApproverUserId())) {
						setIsAlreadyApprover(true);
						break;
					} else {
						setIsAlreadyApprover(false);
					}
				}
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("cai")) {
			financialMaintenance = (FinancialMaintenance) getTrxObject();
			if (financialMaintenance != null) {
				List<FinancialMaintenanceApproverArea> valuesBO = new FixedSizeArrayList<>(10);
				valuesBO = financialMaintenance.getFinancialMaintenanceApproverArea();
				for (int i = 0; i < valuesBO.size(); i++) {
					if (pplusContext.getUserId().equalsIgnoreCase(valuesBO.get(i).getApproverUserId())) {
						setIsAlreadyApprover(true);
						break;
					} else {
						setIsAlreadyApprover(false);
					}
				}
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("caj")) {
			balanceAdjustment = (BalanceAdjustment) getTrxObject();
			if (balanceAdjustment != null) {
				List<BalanceAdjustmentApproverArea> valuesBO = new FixedSizeArrayList<>(10);
				valuesBO = balanceAdjustment.getBalanceAdjustmentApproverArea();
				for (int i = 0; i < valuesBO.size(); i++) {
					if (pplusContext.getUserId().equalsIgnoreCase(valuesBO.get(i).getApproverUserId())) {
						setIsAlreadyApprover(true);
						break;
					} else {
						setIsAlreadyApprover(false);
					}
				}
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("cpk")) {
			agentPolicyCommissionAdjustment = (AgentPolicyCommissionAdjustment) getTrxObject();
			if (agentPolicyCommissionAdjustment != null) {
				List<AgentPolicyCommissionAdjustmentTransactionDataApproverArea> valuesBO = new FixedSizeArrayList<>(
						10);
				valuesBO = agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData()
						.getAgentPolicyCommissionAdjustmentTransactionDataApproverArea();
				for (int i = 0; i < valuesBO.size(); i++) {
					if (pplusContext.getUserId().equalsIgnoreCase(valuesBO.get(i).getApproverUserId())) {
						setIsAlreadyApprover(true);
						break;
					} else {
						setIsAlreadyApprover(false);
					}
				}
			}
		}

		if (selectedObj.getTrxCode().equalsIgnoreCase("cpd")) {
			advanceBalanceAdjustmentTrx = (AdvanceBalanceAdjustmentTrx) getTrxObject();
			if (advanceBalanceAdjustmentTrx != null) {
				List<AdvanceBalanceAdjustmentTrxTransactionInformationApproverArea> valuesBO = new FixedSizeArrayList<>(
						10);
				valuesBO = advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation()
						.getAdvanceBalanceAdjustmentTrxTransactionInformationApproverArea();
				for (int i = 0; i < valuesBO.size(); i++) {
					if (pplusContext.getUserId().equalsIgnoreCase(valuesBO.get(i).getApproverUserId())) {
						setIsAlreadyApprover(true);
						break;
					} else {
						setIsAlreadyApprover(false);
					}
				}
			}
		}
	}

	public String processApproveWithdraw() throws ServiceManagerException, BusinessException {
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext();
		PendingEventsInqDcIndexLine selectedObj = getPendingEventsInqDcIndexLineSelectedObject();
		ServiceParam param = buildServiceParam();

		if (getWithdrawApproval()) {
			getPendingEventsService().withdrawApproval(param, getTrxObject());
			FacesUtils.addErrorMessage(errorUtil.getMessage("approval_withdrawn"));
			setWithdrawApproval(false);
			selectedObj.setApprovalInd("P");
			setTrxObject(reterieveTrxFromPendingEvents(selectedObj));
			checkAlreadyApprover();
			return "success";
		}

		try {
			if (selectedObj.getTrxCode().equalsIgnoreCase("ma") || selectedObj.getTrxCode().equalsIgnoreCase("na")) {
				paymentTransaction = (PaymentTransaction) getTrxObject();
				if (paymentTransaction.getNumberApproversNeeded() != "00")
					if (pplusContext.getUserId().equalsIgnoreCase(paymentTransaction.getOriginatorCode())
							|| pplusContext.getUserId().equalsIgnoreCase(paymentTransaction.getOriginalUserId())) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_approver"));
					} else {
						PaymentTransactionApproverAreaCopyObject approverArea = new PaymentTransactionApproverAreaCopyObject();
						approverArea.setApproverUserId(pplusContext.getUserId());
						paymentTransaction.getPaymentTransactionApproverArea().add(approverArea);
						paymentTransaction = (PaymentTransaction) getPendingEventsService()
								.approvePaymentTransaction(param, paymentTransaction);
						if (paymentTransaction.getApprovalInd().equalsIgnoreCase("A")) {
							FacesUtils.addErrorMessage(errorUtil.getMessage("final_approver"));
							selectedObj.setApprovalInd("A");
						}
						FacesUtils.addInfoMessage(errorUtil.getMessage("approval_successful"));
						setTrxObject(reterieveTrxFromPendingEvents(selectedObj));
						checkAlreadyApprover();
						return "success";
					}
			}

			if (selectedObj.getTrxCode().equalsIgnoreCase("cajx")) {
				preCalculatedAdjustment = (PreCalculatedAdjustment) getTrxObject();
				if (preCalculatedAdjustment.getPreCalculatedAdjustmentHeaderInfo().getNumberApproversNeeded() != "00")
					if (pplusContext.getUserId().equalsIgnoreCase(
							preCalculatedAdjustment.getPreCalculatedAdjustmentHeaderInfo().getOriginatorCode())
							|| pplusContext.getUserId().equalsIgnoreCase(preCalculatedAdjustment
									.getPreCalculatedAdjustmentHeaderInfo().getOriginalUserId())) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_approver"));
					} else {
						PreCalculatedAdjustmentTransactionDataApproverAreaCopyObject approverArea = new PreCalculatedAdjustmentTransactionDataApproverAreaCopyObject();
						approverArea.setApproverUserId(pplusContext.getUserId());
						preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData()
								.getPreCalculatedAdjustmentTransactionDataApproverArea().add(approverArea);
						preCalculatedAdjustment = (PreCalculatedAdjustment) getPendingEventsService()
								.approvePreCalculatedAdjustmentTransaction(param, preCalculatedAdjustment);
						if (preCalculatedAdjustment.getPreCalculatedAdjustmentHeaderInfo().getApprovalInd()
								.equalsIgnoreCase("A")) {
							FacesUtils.addErrorMessage(errorUtil.getMessage("final_approver"));
							selectedObj.setApprovalInd("A");
						}
						FacesUtils.addInfoMessage(errorUtil.getMessage("approval_successful"));
						setTrxObject(reterieveTrxFromPendingEvents(selectedObj));
						checkAlreadyApprover();
						return "success";
					}
			}

			if (selectedObj.getTrxCode().equalsIgnoreCase("cpr")) {
				repositionTrx = (RepositionTrx) getTrxObject();
				if (repositionTrx.getNumberApproversNeeded() != "00")
					if (pplusContext.getUserId().equalsIgnoreCase(repositionTrx.getOriginatorCode())
							|| pplusContext.getUserId().equalsIgnoreCase(repositionTrx.getOriginalUserId())) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_approver"));
					} else {
						RepositionTrxTransactionInformationApproverAreaCopyObject approverArea = new RepositionTrxTransactionInformationApproverAreaCopyObject();
						approverArea.setApproverUserId(pplusContext.getUserId());
						repositionTrx.getRepositionTrxTransactionInformation()
								.getRepositionTrxTransactionInformationApproverArea().add(approverArea);
						repositionTrx = (RepositionTrx) getPendingEventsService().approveRepositionTrx(param,
								repositionTrx);
						if (repositionTrx.getApprovalInd().equalsIgnoreCase("A")) {
							FacesUtils.addErrorMessage(errorUtil.getMessage("final_approver"));
							selectedObj.setApprovalInd("A");
						}
						FacesUtils.addInfoMessage(errorUtil.getMessage("approval_successful"));
						setTrxObject(reterieveTrxFromPendingEvents(selectedObj));
						checkAlreadyApprover();
						return "success";
					}
			}

			if (selectedObj.getTrxCode().equalsIgnoreCase("cpw")) {
				writingAgentChangeTransaction = (WritingAgentChangeTransaction) getTrxObject();
				if (writingAgentChangeTransaction.getNumberApproversNeeded() != "00")
					if (pplusContext.getUserId().equalsIgnoreCase(writingAgentChangeTransaction.getOriginatorCode())
							|| pplusContext.getUserId()
									.equalsIgnoreCase(writingAgentChangeTransaction.getOriginalUserId())) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_approver"));
					} else {
						WritingAgentChangeTransactionApproverAreaCopyObject approverArea = new WritingAgentChangeTransactionApproverAreaCopyObject();
						approverArea.setApproverUserId(pplusContext.getUserId());
						writingAgentChangeTransaction.getWritingAgentChangeTransactionApproverArea().add(approverArea);
						writingAgentChangeTransaction = (WritingAgentChangeTransaction) getPendingEventsService()
								.approveWritingAgentChangeTransaction(param, writingAgentChangeTransaction);
						if (writingAgentChangeTransaction.getApprovalInd().equalsIgnoreCase("A")) {
							FacesUtils.addErrorMessage(errorUtil.getMessage("final_approver"));
							selectedObj.setApprovalInd("A");
						}
						FacesUtils.addInfoMessage(errorUtil.getMessage("approval_successful"));
						setTrxObject(reterieveTrxFromPendingEvents(selectedObj));
						checkAlreadyApprover();
						return "success";
					}
			}

			if (selectedObj.getTrxCode().equalsIgnoreCase("cph")) {
				agentChangeTransaction = (AgentChangeTransaction) getTrxObject();
				if (!agentChangeTransaction.getNumberApproversNeeded().equals("00"))
					if (pplusContext.getUserId().equalsIgnoreCase(agentChangeTransaction.getOriginatorCode())
							|| pplusContext.getUserId().equalsIgnoreCase(agentChangeTransaction.getOriginalUserId())) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_approver"));
					} else {
						AgentChangeTransactionTransactionInformationApproverAreaCopyObject approverArea = new AgentChangeTransactionTransactionInformationApproverAreaCopyObject();
						approverArea.setApproverUserId(pplusContext.getUserId());
						agentChangeTransaction.getAgentChangeTransactionTransactionInformation()
								.getAgentChangeTransactionTransactionInformationApproverArea().add(approverArea);
						agentChangeTransaction = (AgentChangeTransaction) getPendingEventsService()
								.approveAgentChangeTransaction(param, agentChangeTransaction);
						if (agentChangeTransaction.getApprovalInd().equalsIgnoreCase("A")) {
							FacesUtils.addErrorMessage(errorUtil.getMessage("final_approver"));
							selectedObj.setApprovalInd("A");
						}
						FacesUtils.addInfoMessage(errorUtil.getMessage("approval_successful"));
						setTrxObject(reterieveTrxFromPendingEvents(selectedObj));
						checkAlreadyApprover();
						return "success";
					}
			}

			if (selectedObj.getTrxCode().equalsIgnoreCase("chr")) {
				agentHierarchyChangeTrx = (AgentHierarchyChangeTrx) getTrxObject();
				if (agentHierarchyChangeTrx.getNumberApproversNeeded() != "00")
					if (pplusContext.getUserId().equalsIgnoreCase(agentHierarchyChangeTrx.getOriginatorCode())
							|| pplusContext.getUserId().equalsIgnoreCase(agentHierarchyChangeTrx.getOriginalUserId())) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_approver"));
					} else {
						AgentHierarchyChangeTrxTransactionInformationApproverAreaCopyObject approverArea = new AgentHierarchyChangeTrxTransactionInformationApproverAreaCopyObject();
						approverArea.setApproverUserId(pplusContext.getUserId());
						agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation()
								.getAgentHierarchyChangeTrxTransactionInformationApproverArea().add(approverArea);
						agentHierarchyChangeTrx = (AgentHierarchyChangeTrx) getPendingEventsService()
								.approveAgentHierarchyChangeTrx(param, agentHierarchyChangeTrx);
						if (agentHierarchyChangeTrx.getApprovalInd().equalsIgnoreCase("A")) {
							FacesUtils.addErrorMessage(errorUtil.getMessage("final_approver"));
							selectedObj.setApprovalInd("A");
						}
						FacesUtils.addInfoMessage(errorUtil.getMessage("approval_successful"));
						setTrxObject(reterieveTrxFromPendingEvents(selectedObj));
						checkAlreadyApprover();
						return "success";
					}
			}

			if (selectedObj.getTrxCode().equalsIgnoreCase("cai")) {
				financialMaintenance = (FinancialMaintenance) getTrxObject();
				if (financialMaintenance.getNumberApproversNeeded() != "00")
					if (pplusContext.getUserId().equalsIgnoreCase(financialMaintenance.getOriginatorCode())
							|| pplusContext.getUserId().equalsIgnoreCase(financialMaintenance.getOriginalUserId())) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_approver"));
					} else {
						FinancialMaintenanceApproverAreaCopyObject approverArea = new FinancialMaintenanceApproverAreaCopyObject();
						approverArea.setApproverUserId(pplusContext.getUserId());
						financialMaintenance.getFinancialMaintenanceApproverArea().add(approverArea);
						financialMaintenance = (FinancialMaintenance) getPendingEventsService()
								.approveFinancialMaintenance(param, financialMaintenance);
						if (financialMaintenance.getApprovalInd().equalsIgnoreCase("A")) {
							FacesUtils.addErrorMessage(errorUtil.getMessage("final_approver"));
							selectedObj.setApprovalInd("A");
						}
						FacesUtils.addInfoMessage(errorUtil.getMessage("approval_successful"));
						setTrxObject(reterieveTrxFromPendingEvents(selectedObj));
						checkAlreadyApprover();
						return "success";
					}
			}

			if (selectedObj.getTrxCode().equalsIgnoreCase("caj")) {
				balanceAdjustment = (BalanceAdjustment) getTrxObject();
				if (balanceAdjustment.getNumberApproversNeeded() != "00")
					if (pplusContext.getUserId().equalsIgnoreCase(balanceAdjustment.getOriginatorCode())
							|| pplusContext.getUserId().equalsIgnoreCase(balanceAdjustment.getOriginalUserId())) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_approver"));
					} else {
						BalanceAdjustmentApproverAreaCopyObject approverArea = new BalanceAdjustmentApproverAreaCopyObject();
						approverArea.setApproverUserId(pplusContext.getUserId());
						balanceAdjustment.getBalanceAdjustmentApproverArea().add(approverArea);
						balanceAdjustment = (BalanceAdjustment) getPendingEventsService()
								.approveBalanceAdjustment(param, balanceAdjustment);
						if (balanceAdjustment.getApprovalInd().equalsIgnoreCase("A")) {
							FacesUtils.addErrorMessage(errorUtil.getMessage("final_approver"));
							selectedObj.setApprovalInd("A");
						}
						FacesUtils.addInfoMessage(errorUtil.getMessage("approval_successful"));
						setTrxObject(reterieveTrxFromPendingEvents(selectedObj));
						checkAlreadyApprover();
						return "success";
					}
			}

			if (selectedObj.getTrxCode().equalsIgnoreCase("cpk")) {
				agentPolicyCommissionAdjustment = (AgentPolicyCommissionAdjustment) getTrxObject();
				if (agentPolicyCommissionAdjustment.getNumberApproversNeeded() != "00")
					if (pplusContext.getUserId().equalsIgnoreCase(agentPolicyCommissionAdjustment.getOriginatorCode())
							|| pplusContext.getUserId()
									.equalsIgnoreCase(agentPolicyCommissionAdjustment.getOriginalUserId())) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_approver"));
					} else {
						AgentPolicyCommissionAdjustmentTransactionDataApproverAreaCopyObject approverArea = new AgentPolicyCommissionAdjustmentTransactionDataApproverAreaCopyObject();
						approverArea.setApproverUserId(pplusContext.getUserId());
						agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData()
								.getAgentPolicyCommissionAdjustmentTransactionDataApproverArea().add(approverArea);
						agentPolicyCommissionAdjustment = (AgentPolicyCommissionAdjustment) getPendingEventsService()
								.approveAgentPolicyCommissionAdjustment(param, agentPolicyCommissionAdjustment);
						if (agentPolicyCommissionAdjustment.getApprovalInd().equalsIgnoreCase("A")) {
							FacesUtils.addErrorMessage(errorUtil.getMessage("final_approver"));
							selectedObj.setApprovalInd("A");
						}
						FacesUtils.addInfoMessage(errorUtil.getMessage("approval_successful"));
						setTrxObject(reterieveTrxFromPendingEvents(selectedObj));
						checkAlreadyApprover();
						return "success";
					}
			}

			if (selectedObj.getTrxCode().equalsIgnoreCase("cpd")) {
				advanceBalanceAdjustmentTrx = (AdvanceBalanceAdjustmentTrx) getTrxObject();
				if (advanceBalanceAdjustmentTrx.getNumberApproversNeeded() != "00")
					if (pplusContext.getUserId().equalsIgnoreCase(advanceBalanceAdjustmentTrx.getOriginatorCode())
							|| pplusContext.getUserId()
									.equalsIgnoreCase(advanceBalanceAdjustmentTrx.getOriginalUserId())) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_approver"));
					} else {
						AdvanceBalanceAdjustmentTrxTransactionInformationApproverAreaCopyObject approverArea = new AdvanceBalanceAdjustmentTrxTransactionInformationApproverAreaCopyObject();
						approverArea.setApproverUserId(pplusContext.getUserId());
						advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation()
								.getAdvanceBalanceAdjustmentTrxTransactionInformationApproverArea().add(approverArea);
						advanceBalanceAdjustmentTrx = (AdvanceBalanceAdjustmentTrx) getPendingEventsService()
								.approveAdvanceBalanceAdjustmentTrx(param, advanceBalanceAdjustmentTrx);
						if (advanceBalanceAdjustmentTrx.getApprovalInd().equalsIgnoreCase("A")) {
							FacesUtils.addErrorMessage(errorUtil.getMessage("final_approver"));
							selectedObj.setApprovalInd("A");
						}
						FacesUtils.addInfoMessage(errorUtil.getMessage("approval_successful"));
						setTrxObject(reterieveTrxFromPendingEvents(selectedObj));
						checkAlreadyApprover();
						return "success";
					}
			}

			setSuccessful(true);
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (BusinessException e) {
			e.printStackTrace();
			String errorCode = ((BusinessMessage) (e.getMessages().get(0))).getCode();
			if (errorCode != null && errorCode.equalsIgnoreCase("C895")) {
				setTrxObject(reterieveTrxFromPendingEvents(selectedObj));
				FacesUtils.addErrorMessage(errorUtil.getMessage("C895"));
			} else
				FacesUtils.addErrorMessage(e.getMessage());

			return "failure";
		}
		return "success";
	}

	@Override
	public List getPendingEventsInqDcIndexLineTableModel() {
		List<PendingEventsInqDcIndexLine> valuesBO = getPendingEventsInq().getPendingEventsInqDcIndexLine();
		// Build a new list so sorting doesn't affect business object.
		pendingEventsInqDcIndexLineTableModel = new ArrayList<PendingEventsInqDcIndexLine>();

		for (int i = 0; i < valuesBO.size(); i++) {
			if (!revDelIndicator) {
				PendingEventsInqDcIndexLine pendingEventsInqDcIndexLine = valuesBO.get(i);
				if (!(pendingEventsInqDcIndexLine.getDeletedRevisedInd().trim().equals("R")
						|| pendingEventsInqDcIndexLine.getDeletedRevisedInd().trim().equals("D"))) {
					pendingEventsInqDcIndexLineTableModel.add(pendingEventsInqDcIndexLine);
				}
			} else {
				pendingEventsInqDcIndexLineTableModel.add(valuesBO.get(i));
			}
		}

		// Sort list
		pendingEventsInqDcIndexLineSorter.sort(pendingEventsInqDcIndexLineTableModel);
		return pendingEventsInqDcIndexLineTableModel;
	}
	
	public String getPreviousSetOfRecords() {
		isPrevBtnClicked = true;
		return search();
	}

	public String getNextSetOfRecords() {
		isNextBtnClicked = true;
		return search();
	}
	
	public void exportAllRecords() {
		List<DtrxModel> allPendingEventRecords = null;
		DtrxModel dtrxModel = (DtrxModel) getBean("dtrxModel");
		setInquiryDataForExportAll(dtrxModel);
		try {
			allPendingEventRecords = getPendingEventsService().getAllPendingEventRecords(dtrxModel, (PPlusUserContext) getUserContext());
			createExcelSheetForPendingEventData(true, allPendingEventRecords);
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
	
	private void setInquiryDataForExportAll(DtrxModel dtrxModel) {
		
		if (getSearchCompanyCode() != null && getSearchCompanyCode().trim().length() > 0 && !getSearchCompanyCode().equalsIgnoreCase("ALL"))
			dtrxModel.setCompanyCd(getSearchCompanyCode());

		if (getAgentId() != null && getAgentId().trim().length() > 0)
			dtrxModel.setAgentId(DAOUtils.getJustifiedString(getAgentId(), 10));

		if (getAgentProfile() != null && getAgentProfile().trim().length() > 0)
			dtrxModel.setAgentProfile(getAgentProfile());

		if (getMasterId() != null && getMasterId().trim().length() > 0)
			dtrxModel.setPolicyNum(DAOUtils.getJustifiedString(getMasterId(), 15));

		if (getOriginatorCode() != null && getOriginatorCode().trim().length() > 0)
			dtrxModel.setOriginatorCd(getOriginatorCode());

		if (getEffectiveDate() != null && getEffectiveDate() != null)
			dtrxModel.setEffDtR(getEffectiveDate());

		if (getDcTrx() != null && getDcTrx().trim().length() > 0 && !(getDcTrx().equalsIgnoreCase("**")))
			dtrxModel.setTrxCd(getDcTrx());
		if (getRevDelIndicator())
			dtrxModel.setOnlineDelRevInd("Y");
		else
			dtrxModel.setOnlineDelRevInd("N");
	}
	
	private void addAllPendingEventRecordsInExcelSheet(Sheet sheet, int rowNum, List<DtrxModel> allPendingEventRecords) {
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < allPendingEventRecords.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((DtrxModel) allPendingEventRecords.get(i)).getOnlineDelRevInd());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((DtrxModel) allPendingEventRecords.get(i)).getCompanyCd());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((DtrxModel) allPendingEventRecords.get(i)).getPolicyNum());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((DtrxModel) allPendingEventRecords.get(i)).getAgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((DtrxModel) allPendingEventRecords.get(i)).getAgentProfile());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(allPendingEventRecords.get(i).getEffDtR()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((DtrxModel) allPendingEventRecords.get(i)).getTrxCd());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			double d = allPendingEventRecords.get(i).getTrxAmt();
			cell.setCellValue(String.format("%.2f", d));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((DtrxModel) allPendingEventRecords.get(i)).getOriginatorCd());
		}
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
