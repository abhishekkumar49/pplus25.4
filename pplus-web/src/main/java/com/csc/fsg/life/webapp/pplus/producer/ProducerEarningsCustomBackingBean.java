package com.csc.fsg.life.webapp.pplus.producer;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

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

import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.avm.RulesManagerAvmImpl;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.Earnings;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.DtccEarningsIndex;
import com.csc.fsg.life.pplus.producer.bo.DtccEarningsIndexEarns;
import com.csc.fsg.life.pplus.producer.bo.EarningsIndex;
import com.csc.fsg.life.pplus.producer.bo.EarningsIndexEarns;
import com.csc.fsg.life.pplus.producer.bo.MiscellaneousEarnings;
import com.csc.fsg.life.pplus.producer.bo.MiscellaneousEarningsAccumEarnOcc;
import com.csc.fsg.life.pplus.producer.bo.MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators;
import com.csc.fsg.life.pplus.producer.bo.StateEarnings;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: T0180, PPREL14-213, ENH1267, PPLUS-2385, PPLUS-2599 PPLUS-4627, ENH1280, PPLUSDEV-4908, 
 * 				  PPLUSDEV-5079, ENH1331, T0241, PPLUSDEV-13240, PPLUSDEV-12500, ENH1322 */

public class ProducerEarningsCustomBackingBean extends ProducerEarningsBackingBean {

	private FacesErrorUtil errorUtil = null;

	Producer producer;
	MiscellaneousEarnings miscellaneousEarnings;
	EarningsIndex earningsIndexDisplay;
	// StateEarnings stateEarnings;
	Map<String, String> busCode;

	public static final String MISCELLANEOUS_EARNINGS = "1";
	public static final String PRODUCER_EARNINGS = "2";
	public static final String PRODUCER_EARNINGS_INDEX = "3";
	public static final String PRODUCER_STATE_EARNINGS = "0";
	public static final String PRODUCER_PROFILE_EARNINGS = "4";
	public static final String ACCORDION_PANEL_ID = "producerEarningsPanel";

	/**
	 * Default constructor.
	 */
	public ProducerEarningsCustomBackingBean() {
		super();
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerEarningsCustom");
	}

	public void init() throws BusinessException {
		if (isInitialized()) {
			return;
		}

		super.init();

		producer = ((PPlusUserContext) getUserContext()).getCurrentProducer();

		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.init(getUserContext());

		stateEarnings = (StateEarnings) getBean("stateEarnings");
		stateEarnings.init(getUserContext());

		if (getCompanyCode() == null)
			setCompanyCode(producer.getCompanyCode());

		if (getAgentId() == null)
			setAgentId(producer.getProducerId().trim());

		inquiryRequest.setCompanyCode(getCompanyCode());
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(getAgentId(), 10));
		miscellaneousEarnings = (MiscellaneousEarnings) getProducerEarningsService().inquire(buildServiceParam(),
				inquiryRequest);
		
		initializeMiscEarnings();
		operation = "init";
		// get the Business code from the AVM
		busCode = RulesManagerAvmImpl.getInstance().getCoreAndDisplayValues("BusinessCode",
				AllowableValuesHelper.createKeys(getUserContext(), false));
		
		dtccEarningsIndex = (DtccEarningsIndex) getBean("dtccEarningsIndex");
		dtccEarningsIndex.init(getUserContext());
		profileSegmentId = "CP"; // Set the default value
		setSelectedPanelIndex(PRODUCER_PROFILE_EARNINGS);

	}

	/**
	 * Loads the default values in case no data found
	 * 
	 * @throws BusinessObjectException
	 */
	private void initializeMiscEarnings() throws BusinessObjectException {
		miscellaneousEarningsAccumEarnOcc = (MiscellaneousEarningsAccumEarnOcc) getBean(
				"miscellaneousEarningsAccumEarnOcc");
		miscellaneousEarningsAccumEarnOcc.init(getUserContext());
		setSegmentId("CY");
		populateMiscEarningsDetail();
	}

	public String showEarnings() {
		try {
			ServiceParam param = buildServiceParam();

			if (miscellaneousEarnings == null) {
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(getCompanyCode());
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(getAgentId(), 10));

				miscellaneousEarnings = (MiscellaneousEarnings) getProducerEarningsService().inquire(param,
						inquiryRequest);

			}

			earnings.clear();
			for (int i = 0; i < miscellaneousEarnings.getMiscellaneousEarningsAccumEarnOcc().size(); i++) {
				MiscellaneousEarningsAccumEarnOcc miscEarnObj = miscellaneousEarnings
						.getMiscellaneousEarningsAccumEarnOcc().get(i);

				if (getEarningPeriod().contains(miscEarnObj.getSegmentId())) {
					if (miscEarnObj.getPeriodEndDate() != null) {

						if (getEarningPeriod().equalsIgnoreCase("PY1")
								&& !miscEarnObj.getPeriodEndDate().equals(getEarningsEndDate()))
							continue;

						if (getEarningPeriod().equalsIgnoreCase("PY2")
								&& !miscEarnObj.getPeriodEndDate().equals(getEarningsEndDate()))
							continue;

						if (getEarningPeriod().equalsIgnoreCase("PY3")
								&& !miscEarnObj.getPeriodEndDate().equals(getEarningsEndDate()))
							continue;

						if (getEarningPeriod().equalsIgnoreCase("PY4")
								&& !miscEarnObj.getPeriodEndDate().equals(getEarningsEndDate()))
							continue;

						if (getEarningPeriod().equalsIgnoreCase("PY5")
								&& !miscEarnObj.getPeriodEndDate().equals(getEarningsEndDate()))
							continue;

						for (int j = 0; j < miscEarnObj.getMiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators()
								.size(); j++) {

							MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators miscEarnAccumObj = miscEarnObj
									.getMiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators().get(j);

							if (getBusinessCode() != null && !getBusinessCode().equals("")
									&& !getBusinessCode().contains(miscEarnAccumObj.getBusinessCodeAlfa()))
								continue;

							Earnings earnObj = (Earnings) getBean("earnings");
							if (miscEarnAccumObj.getBusinessCode() != null)
								earnObj.setEarningCat(busCode.get(miscEarnAccumObj.getBusinessCodeAlfa()));
							earnObj.setOverWriting(null);
							earnObj.setWriting(null);
							earnings.add(earnObj);

							Earnings earnObj1 = (Earnings) getBean("earnings");
							earnObj1.setEarningCat("FIRST YEAR");
							earnObj1.setOverWriting(miscEarnAccumObj.getOverwriteFirstYear());
							earnObj1.setWriting(miscEarnAccumObj.getLevel1FirstYear());
							earnings.add(earnObj1);

							Earnings earnObj2 = (Earnings) getBean("earnings");
							earnObj2.setEarningCat("RENEWALS");
							earnObj2.setOverWriting(miscEarnAccumObj.getOverwriteRenewals());
							earnObj2.setWriting(miscEarnAccumObj.getLevel1Renewals());
							earnings.add(earnObj2);

							Earnings earnObj3 = (Earnings) getBean("earnings");
							earnObj3.setEarningCat("SERVICE FEES");
							earnObj3.setOverWriting(miscEarnAccumObj.getOverwriteServiceFees());
							earnObj3.setWriting(miscEarnAccumObj.getLevel1ServiceFees());
							earnings.add(earnObj3);

							Earnings earnObj4 = (Earnings) getBean("earnings");
							earnObj4.setEarningCat("ABC COMMISSIONS");
							earnObj4.setOverWriting(miscEarnAccumObj.getOverwriteAssetBasedComm());
							earnObj4.setWriting(miscEarnAccumObj.getLevel1AssetBasedComm());
							earnings.add(earnObj4);

							Earnings earnObj5 = (Earnings) getBean("earnings");
							earnObj5.setEarningCat("COST OF INSURANCE");
							earnObj5.setOverWriting(miscEarnAccumObj.getOverwriteCostOfInsurance());
							earnObj5.setWriting(miscEarnAccumObj.getLevel1CostOfInsurance());
							earnings.add(earnObj5);

							Earnings earnObj6 = (Earnings) getBean("earnings");
							earnObj6.setEarningCat("EXPENSE ALLOWANCE");
							earnObj6.setOverWriting(miscEarnAccumObj.getOverwriteExpenseAllowances());
							earnObj6.setWriting(miscEarnAccumObj.getLevel1ExpenseAllowances());
							earnings.add(earnObj6);
							
							Earnings earnObjRIA = (Earnings) getBean("earnings");
							earnObjRIA.setEarningCat("RIA FEES");
							earnObjRIA.setOverWriting(miscEarnAccumObj.getOverwriteRia());
							earnObjRIA.setWriting(miscEarnAccumObj.getLevel1Ria());
							earnings.add(earnObjRIA);

							Earnings earnObj7 = (Earnings) getBean("earnings");
							earnObj7.setEarningCat("TOTAL ADVANCES");
							earnObj7.setOverWriting(null);
							earnObj7.setWriting(miscEarnAccumObj.getTotalAdvances());
							earnings.add(earnObj7);

							Earnings earnObj8 = (Earnings) getBean("earnings");
							earnObj8.setEarningCat("ADVANCE OFFSET BY EARNINGS");
							earnObj8.setOverWriting(null);
							earnObj8.setWriting(miscEarnAccumObj.getAdvancesOffsetByEarnings());
							earnings.add(earnObj8);

							Earnings earnObj9 = (Earnings) getBean("earnings");
							earnObj9.setEarningCat("ADVANCE OFFSET BY RECOUPMENT");
							earnObj9.setOverWriting(null);
							earnObj9.setWriting(miscEarnAccumObj.getAdvancesOffsetByRecoupment());
							earnings.add(earnObj9);

							Earnings earnObj10 = (Earnings) getBean("earnings");
							earnObj10.setEarningCat("ADVANCE BALANCE");
							earnObj10.setOverWriting(null);
							earnObj10.setWriting(miscEarnAccumObj.getAdvanceBalance());
							earnings.add(earnObj10);

							Earnings earnObj11 = (Earnings) getBean("earnings");
							earnObj11.setEarningCat("RETAINED COMMISSION");
							earnObj11.setOverWriting(null);
							earnObj11.setWriting(miscEarnAccumObj.getRetainedCommBalance());
							earnings.add(earnObj11);
						}
					}
				}
			}

		} catch (BusinessObjectException businessObjectException) {
			FacesUtils.addErrorMessage(businessObjectException.getMessage());
			saveMessages();
		} catch (ServiceManagerException serviceManagerException) {
			FacesUtils.addErrorMessage(serviceManagerException.getMessage());
			saveMessages();
		} catch (BusinessException businessException) {
			FacesUtils.addErrorMessage(businessException.getMessage());
			saveMessages();
		}
		operation = "showEarnings";
		return "EARNINGS";
	}

	/**
	 * Fetches EarningIndex Records by E0040 and populates them in
	 * EarningsIndexEarnsTableModel.
	 */
	public String showEarningsIndexEarns() {
		ServiceParam param = buildServiceParam();
		writingFirstYearTotal = new Double(0);
		writingRenewalsTotal = new Double(0);
		overWritingFirstYearTotal = new Double(0);
		overWritingRenewalsTotal = new Double(0);

		try {
			if (earningsIndexDisplay == null) {
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				inquiryRequest.init(getUserContext());
				inquiryRequest.setMasterAgentId(producer.getMstrAgentId());
				inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
				earningsIndexDisplay = (EarningsIndex) getProducerEarningsService().inquireEarningsIndexEarns(param,
						inquiryRequest);
				earningsIndex = (EarningsIndex) getBean("earningsIndex");
				earningsIndex.createEarningsIndexEarns();
			}

			if (getEarningIndexBusinessCodeInd() != null)
				if (getEarningIndexPeriodInd() != null) {
					if (earningsIndex != null && earningsIndex.getEarningsIndexEarns() != null)
						earningsIndex.getEarningsIndexEarns().clear();
					else {
						earningsIndex = (EarningsIndex) getBean("earningsIndex");
						earningsIndex.createEarningsIndexEarns();
					}
					for (Iterator<EarningsIndexEarns> iterator = earningsIndexDisplay.getEarningsIndexEarns()
							.iterator(); iterator.hasNext();) {
						EarningsIndexEarns earnObj = iterator.next();

						if (getEarningIndexBusinessCodeInd().equalsIgnoreCase("B"))
							if (getEarningIndexBusinessCode() == null
									|| getEarningIndexBusinessCode().trim().length() == 0
									|| !earnObj.getBusinessCodeAlfa().equals(getEarningIndexBusinessCode()))
								continue;

						if (getEarningIndexPeriodInd().contains(earnObj.getSegmentId())) {
							if (getEarningIndexPeriodInd().equalsIgnoreCase("PY1")
									&& !earnObj.getPeriodEndDate().equals(getEarningsIndexEndDate()))
								continue;

							if (getEarningIndexPeriodInd().equalsIgnoreCase("PY2")
									&& !earnObj.getPeriodEndDate().equals(getEarningsIndexEndDate()))
								continue;

							if (getEarningIndexPeriodInd().equalsIgnoreCase("PY3")
									&& !earnObj.getPeriodEndDate().equals(getEarningsIndexEndDate()))
								continue;

							if (getEarningIndexPeriodInd().equalsIgnoreCase("PY4")
									&& !earnObj.getPeriodEndDate().equals(getEarningsIndexEndDate()))
								continue;

							if (getEarningIndexPeriodInd().equalsIgnoreCase("PY5")
									&& !earnObj.getPeriodEndDate().equals(getEarningsIndexEndDate()))
								continue;

							writingFirstYearTotal += earnObj.getLevel1FirstYear();
							writingRenewalsTotal += earnObj.getLevel1Renewals();
							overWritingFirstYearTotal += earnObj.getOverwriteFirstYear();
							overWritingRenewalsTotal += earnObj.getOverwriteRenewals();

							earningsIndex.getEarningsIndexEarns().add(earnObj);
						}
					}
				} else
					FacesUtils.addErrorMessage("earningIndexPeriodInd",
							errorUtil.getMessage("enter_valid_segmentIdIndicator"));
			else
				FacesUtils.addErrorMessage("earningIndexBusinessCodeInd",
						errorUtil.getMessage("enter_valid_businessCodeIndicator"));

			totalEarnings = writingFirstYearTotal + writingRenewalsTotal + overWritingFirstYearTotal
					+ overWritingRenewalsTotal;

		} catch (BusinessException e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return "EARNINGS";
	}

	/**
	 * @return the JSF UI component for the Earnings table.
	 */
	@Override
	public CustomHtmlDataTable getEarningsTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:" + ACCORDION_PANEL_ID + ":Earnings");
	}

	/**
	 * @return the JSF UI component for the EarningsIndexEarns table.
	 */
	@Override
	public CustomHtmlDataTable getEarningsIndexEarnsTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:" + ACCORDION_PANEL_ID + ":EarningsIndexEarns");
	}

	public String processCancel() {
		FacesUtils.resetManagedBean("ProducerEarningsBackingBean");
		return "EARNINGS";
	}

	/**
	 * Populates the detail fields
	 * 
	 * @throws BusinessObjectException
	 */
	private void populateMiscEarningsDetail() throws BusinessObjectException {
		MiscellaneousEarningsAccumEarnOcc miscellaneousEarningsAccumEarnOccCopy = null;
		if (miscellaneousEarnings != null)
			for (Iterator<MiscellaneousEarningsAccumEarnOcc> iterator = miscellaneousEarnings
					.getMiscellaneousEarningsAccumEarnOcc().iterator(); iterator.hasNext();) {
				MiscellaneousEarningsAccumEarnOcc miscellaneousEarningsAccumEarnOccLocal = iterator.next();
				if (getSegmentId().contains(miscellaneousEarningsAccumEarnOccLocal.getSegmentId())) {
					if (miscellaneousEarningsAccumEarnOccLocal.getPeriodEndDate() != null) {
						if (getSegmentId().contains("PY") && !miscellaneousEarningsAccumEarnOccLocal.getPeriodEndDate()
								.equals(getMiscPeriodEndDate()))
							continue;
						miscellaneousEarningsAccumEarnOccCopy = miscellaneousEarningsAccumEarnOccLocal;
						miscellaneousEarningsAccumEarnOcc = miscellaneousEarningsAccumEarnOccLocal;
						break;
					}
				}
			}
		if (miscellaneousEarningsAccumEarnOccCopy != null) {

			nonCommissionEarnings = miscellaneousEarningsAccumEarnOcc.getNonCommissionEarnings();
			salaryEarnings = miscellaneousEarningsAccumEarnOcc.getSalaryEarnings();
			expenseReimbursements = miscellaneousEarningsAccumEarnOcc.getExpenseReimbursements();
			// advanceInterestCharges=
			// miscellaneousEarningsAccumEarnOcc.getAdvanceInterestCharges();
			secondary1InterestCharges = miscellaneousEarningsAccumEarnOcc.getSecondary1InterestCharges();
			secondary2InterestCharges = miscellaneousEarningsAccumEarnOcc.getSecondary2InterestCharges();
			interestEarnings = miscellaneousEarningsAccumEarnOcc.getInterestEarnings();
			unrecognizedInterest = miscellaneousEarningsAccumEarnOcc.getUnrecognizedInterest();
			miscNonTaxableEarnings = miscellaneousEarningsAccumEarnOcc.getMiscNonTaxableEarnings();
			taxablePayeePaidEarnings = miscellaneousEarningsAccumEarnOcc.getTaxablePayeePaidEarnings();
			nontaxablePayeePaidEarnings = miscellaneousEarningsAccumEarnOcc.getNontaxablePayeePaidEarnings();
			totalMiscDeductions = miscellaneousEarningsAccumEarnOcc.getTotalMiscDeductions();
			setMiscPeriodEndDate(miscellaneousEarningsAccumEarnOcc.getPeriodEndDate());
		}
	}

	/**
	 * Show Earning button click event in the Misc. Earning Section.
	 * 
	 * @param event
	 * @return
	 * @throws BusinessObjectException
	 */
	public String showEarning() throws BusinessObjectException {
		populateMiscEarningsDetail();
		operation = "showEarnings";
		return "EARNINGS";
	}

	public String showProducerEarning() throws BusinessObjectException {
		
		if (stateEarnings != null && stateEarnings.getStateEarningsAgentStateEarnIndexArea() != null)
			stateEarnings.getStateEarningsAgentStateEarnIndexArea().clear();
		
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		try {
			inquiryRequest.init(getUserContext());
			inquiryRequest.setAgentId(((PPlusUserContext) getUserContext()).getCurrentProducer().getProducerId());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setSegmentId(getSegmentProdId().substring(0, 2));
			if (prodPeriodEndDate != null)
				inquiryRequest.setPeriodEndDate(prodPeriodEndDate);
			else {
				try {
					inquiryRequest.setPeriodEndDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				} catch (ParseException e) {
					e.printStackTrace();
				}
			}
			stateEarnings = (StateEarnings) getProducerEarningsService()
					.inquireProducerStateEarnings(buildServiceParam(), inquiryRequest);

		} catch (BusinessException e) {
			String errorCode = ((BusinessMessage) (e.getMessages().get(0))).getCode();
			if (errorCode == null || !errorCode.equalsIgnoreCase("C916"))
				FacesUtils.addErrorMessages(e);
		}

		operation = "showEarnings";
		return "EARNINGS";
	}

	public void earningsIndexEarningPeriodChanged(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (event.getNewValue() != null && !event.getNewValue().toString().trim().equalsIgnoreCase("")) {

			if (earningsIndex != null && earningsIndex.getEarningsIndexEarns() != null)
				earningsIndex.getEarningsIndexEarns().clear();
			writingFirstYearTotal = null;
			writingRenewalsTotal = null;
			overWritingFirstYearTotal = null;
			overWritingRenewalsTotal = null;
			totalEarnings = null;

			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			earningsIndexDisplay = (EarningsIndex) getBean("earningsIndex");

			SortedSet<java.util.Date> periodEndDateTempList = new TreeSet<java.util.Date>();
			try {
				inquiryRequest.init(getUserContext());
				inquiryRequest.setMasterAgentId(producer.getMstrAgentId());
				inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());

				earningsIndexDisplay = (EarningsIndex) getProducerEarningsService()
						.inquireEarningsIndexEarns(buildServiceParam(), inquiryRequest);
			} catch (BusinessException e1) {
				e1.printStackTrace();
			}

			// constructing a set of PeriodEndDates for Segment Id = PY
			for (Iterator iterator = earningsIndexDisplay.getEarningsIndexEarns().iterator(); iterator.hasNext();) {
				EarningsIndexEarns earnObj = (EarningsIndexEarns) iterator.next();
				if (earnObj.getSegmentId().equalsIgnoreCase("PY")) {
					if (periodEndDateTempList.contains(earnObj.getPeriodEndDate()))
						continue;
					periodEndDateTempList.add(earnObj.getPeriodEndDate());
				}
			}

			// Sequentially fetching the last element, that is highest in value.
			// Fetching a new list with sequentially removing the last element.
			try {
				Date indexFirstYear = null, indexSecondYear = null, indexThirdYear = null, indexFourthYear = null,
						indexFifthYear = null;
				if (periodEndDateTempList.size() != 0) {
					indexFirstYear = (periodEndDateTempList.last());
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					indexSecondYear = (periodEndDateTempList.last());
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					indexThirdYear = (periodEndDateTempList.last());
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					indexFourthYear = (periodEndDateTempList.last());
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					indexFifthYear = (periodEndDateTempList.last());
				}

				if (getEarningIndexPeriodInd().equalsIgnoreCase("PY1"))
					setEarningsIndexEndDate(indexFirstYear);
				else if (getEarningIndexPeriodInd().equalsIgnoreCase("PY2"))
					setEarningsIndexEndDate(indexSecondYear);
				else if (getEarningIndexPeriodInd().equalsIgnoreCase("PY3"))
					setEarningsIndexEndDate(indexThirdYear);
				else if (getEarningIndexPeriodInd().equalsIgnoreCase("PY4"))
					setEarningsIndexEndDate(indexFourthYear);
				else if (getEarningIndexPeriodInd().equalsIgnoreCase("PY4"))
					setEarningsIndexEndDate(indexFifthYear);
				else if (getEarningIndexPeriodInd().equalsIgnoreCase("CP"))
					setEarningsIndexEndDate(null);
				else if (getEarningIndexPeriodInd().equalsIgnoreCase("CY"))
					setEarningsIndexEndDate(null);
				else if (getEarningIndexPeriodInd().equalsIgnoreCase("PP"))
					setEarningsIndexEndDate(null);
				else if (getEarningIndexPeriodInd().equalsIgnoreCase("VE"))
					setEarningsIndexEndDate(null);
				else if (getEarningIndexPeriodInd().equalsIgnoreCase("XX"))
					setEarningsIndexEndDate(null);

			} catch (NoSuchElementException e) {
				// The SortedSet has now exhausted.
			}
		}
		event.getNewValue();
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "EARNINGS");
		FacesContext.getCurrentInstance().renderResponse();
		setSelectedPanelIndex(PRODUCER_EARNINGS_INDEX);

	}
	
	public void earningPeriodChangedOnStateEarningsPanel(ValueChangeEvent event) throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (event.getNewValue() != null && !event.getNewValue().toString().trim().equalsIgnoreCase("")) {
			if (stateEarnings != null && stateEarnings.getStateEarningsAgentStateEarnIndexArea() != null)
				stateEarnings.getStateEarningsAgentStateEarnIndexArea().clear();
			
			Date CP = null, CY = null, PP = null;

			List<MiscellaneousEarningsAccumEarnOcc> accumulators = miscellaneousEarnings
					.getMiscellaneousEarningsAccumEarnOcc();
			SortedSet<java.util.Date> periodEndDateTempList = new TreeSet<java.util.Date>();
			for (Iterator<MiscellaneousEarningsAccumEarnOcc> iterator = accumulators.iterator(); iterator.hasNext();) {
				MiscellaneousEarningsAccumEarnOcc miscellaneousEarningsAccumEarnOcc = iterator.next();

				if (miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("CP")) {
					CP = miscellaneousEarningsAccumEarnOcc.getPeriodEndDate();
					continue;
				}
				if (miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("CY")) {
					CY = miscellaneousEarningsAccumEarnOcc.getPeriodEndDate();
					continue;
				}
				if (miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("PP")) {
					PP = miscellaneousEarningsAccumEarnOcc.getPeriodEndDate();
					continue;
				}
				if (miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("PY")) {
					if (periodEndDateTempList.contains(miscellaneousEarningsAccumEarnOcc.getPeriodEndDate()))
						continue;
					periodEndDateTempList.add(miscellaneousEarningsAccumEarnOcc.getPeriodEndDate());
				}
			}

			// Sequentially fetching the last element, that is highest in value.
			// Fetching a new list with sequentially removing the last element.
			try {
				Date firstEndDate = null, secondEndDate = null, thirdEndDate = null, fourthEndDate = null,
						fifthEndDate = null;

				if (periodEndDateTempList.size() != 0) {
					firstEndDate = periodEndDateTempList.last();
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					secondEndDate = periodEndDateTempList.last();
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					thirdEndDate = periodEndDateTempList.last();
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					fourthEndDate = periodEndDateTempList.last();
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					fifthEndDate = periodEndDateTempList.last();
				}

				if (getSegmentProdId().equals("PY1"))
					setProdPeriodEndDate(firstEndDate);
				else if (getSegmentProdId().equals("PY2"))
					setProdPeriodEndDate(secondEndDate);
				else if (getSegmentProdId().equals("PY3"))
					setProdPeriodEndDate(thirdEndDate);
				else if (getSegmentProdId().equals("PY4"))
					setProdPeriodEndDate(fourthEndDate);
				else if (getSegmentProdId().equals("PY5"))
					setProdPeriodEndDate(fifthEndDate);
				else if (getSegmentProdId().equals("PP"))
					setProdPeriodEndDate(PP);
				else if (getSegmentProdId().equals("CY"))
					setProdPeriodEndDate(CY);
				else if (getSegmentProdId().equals("CP"))
					setProdPeriodEndDate(CP);
				else if (getSegmentProdId().equals("VE"))
					setProdPeriodEndDate(null);

			} catch (NoSuchElementException e) {
				// The SortedSet has now exhausted.
			}
		}
		event.getNewValue();
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "EARNINGS");
		FacesContext.getCurrentInstance().renderResponse();

		setSelectedPanelIndex(PRODUCER_STATE_EARNINGS);
		// getMiscellaneousEarningsAccumEarnOcc().setPeriodEndDate(null);

	}

	public void earningPeriodChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (event.getNewValue() != null && !event.getNewValue().toString().trim().equalsIgnoreCase("")) {
			earnings.clear();
			Date CP = null, CY = null, PP = null;

			List<MiscellaneousEarningsAccumEarnOcc> accumulators = miscellaneousEarnings
					.getMiscellaneousEarningsAccumEarnOcc();
			SortedSet<java.util.Date> periodEndDateTempList = new TreeSet<java.util.Date>();
			for (Iterator<MiscellaneousEarningsAccumEarnOcc> iterator = accumulators.iterator(); iterator.hasNext();) {
				MiscellaneousEarningsAccumEarnOcc miscellaneousEarningsAccumEarnOcc = iterator.next();

				if (miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("CP")) {
					CP = miscellaneousEarningsAccumEarnOcc.getPeriodEndDate();
					continue;
				}
				if (miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("CY")) {
					CY = miscellaneousEarningsAccumEarnOcc.getPeriodEndDate();
					continue;
				}
				if (miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("PP")) {
					PP = miscellaneousEarningsAccumEarnOcc.getPeriodEndDate();
					continue;
				}
				if (miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("PY")) {
					if (periodEndDateTempList.contains(miscellaneousEarningsAccumEarnOcc.getPeriodEndDate()))
						continue;
					periodEndDateTempList.add(miscellaneousEarningsAccumEarnOcc.getPeriodEndDate());
				}
			}

			// Sequentially fetching the last element, that is highest in value.
			// Fetching a new list with sequentially removing the last element.
			try {
				Date firstEndDate = null, secondEndDate = null, thirdEndDate = null, fourthEndDate = null,
						fifthEndDate = null;

				if (periodEndDateTempList.size() != 0) {
					firstEndDate = periodEndDateTempList.last();
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					secondEndDate = periodEndDateTempList.last();
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					thirdEndDate = periodEndDateTempList.last();
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					fourthEndDate = periodEndDateTempList.last();
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					fifthEndDate = periodEndDateTempList.last();
				}

				if (getEarningPeriod().equals("PY1"))
					setEarningsEndDate(firstEndDate);
				else if (getEarningPeriod().equals("PY2"))
					setEarningsEndDate(secondEndDate);
				else if (getEarningPeriod().equals("PY3"))
					setEarningsEndDate(thirdEndDate);
				else if (getEarningPeriod().equals("PY4"))
					setEarningsEndDate(fourthEndDate);
				else if (getEarningPeriod().equals("PY5"))
					setEarningsEndDate(fifthEndDate);
				else if (getEarningPeriod().equals("PP"))
					setEarningsEndDate(PP);
				else if (getEarningPeriod().equals("CY"))
					setEarningsEndDate(CY);
				else if (getEarningPeriod().equals("CP"))
					setEarningsEndDate(CP);
				else if (getEarningPeriod().equals("XX"))
					setEarningsEndDate(null);

			} catch (NoSuchElementException e) {
				// The SortedSet has now exhausted.
			}
		}
		event.getNewValue();
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "EARNINGS");
		FacesContext.getCurrentInstance().renderResponse();

		setSelectedPanelIndex(PRODUCER_EARNINGS);
		// getMiscellaneousEarningsAccumEarnOcc().setPeriodEndDate(null);

	}

	public void miscellaneousPeriodChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (event.getNewValue() != null && !event.getNewValue().toString().trim().equalsIgnoreCase("")) {
			nonCommissionEarnings = new Double(0.0);
			salaryEarnings = new Double(0.0);
			expenseReimbursements = new Double(0.0);
			miscellaneousEarningsAccumEarnOcc.setAdvanceInterestCharges(new Double(0.0));
			secondary1InterestCharges = new Double(0.0);
			secondary2InterestCharges = new Double(0.0);
			interestEarnings = new Double(0.0);
			unrecognizedInterest = new Double(0.0);
			miscNonTaxableEarnings = new Double(0.0);
			taxablePayeePaidEarnings = new Double(0.0);
			nontaxablePayeePaidEarnings = new Double(0.0);
			totalMiscDeductions = new Double(0.0);

			Date CP = null, CY = null, PP = null;

			List<MiscellaneousEarningsAccumEarnOcc> accumulators = miscellaneousEarnings
					.getMiscellaneousEarningsAccumEarnOcc();
			SortedSet<java.util.Date> periodEndDateTempList = new TreeSet<java.util.Date>();
			for (Iterator<MiscellaneousEarningsAccumEarnOcc> iterator = accumulators.iterator(); iterator.hasNext();) {
				MiscellaneousEarningsAccumEarnOcc miscellaneousEarningsAccumEarnOcc = iterator.next();

				if (miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("CP")) {
					CP = miscellaneousEarningsAccumEarnOcc.getPeriodEndDate();
					continue;
				}
				if (miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("CY")) {
					CY = miscellaneousEarningsAccumEarnOcc.getPeriodEndDate();
					continue;
				}
				if (miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("PP")) {
					PP = miscellaneousEarningsAccumEarnOcc.getPeriodEndDate();
					continue;
				}
				if (miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("PY")) {
					if (periodEndDateTempList.contains(miscellaneousEarningsAccumEarnOcc.getPeriodEndDate()))
						continue;
					periodEndDateTempList.add(miscellaneousEarningsAccumEarnOcc.getPeriodEndDate());
				}
			}

			// Sequentially fetching the last element, that is highest in value.
			// Fetching a new list with sequentially removing the last element.
			try {
				Date firstEndDate = null, secondEndDate = null, thirdEndDate = null, fourthEndDate = null,
						fifthEndDate = null;

				if (periodEndDateTempList.size() != 0) {
					firstEndDate = periodEndDateTempList.last();
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					secondEndDate = periodEndDateTempList.last();
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					thirdEndDate = periodEndDateTempList.last();
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					fourthEndDate = periodEndDateTempList.last();
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					fifthEndDate = periodEndDateTempList.last();
				}

				if (getSegmentId().equals("PY1"))
					setMiscPeriodEndDate(firstEndDate);
				else if (getSegmentId().equals("PY2"))
					setMiscPeriodEndDate(secondEndDate);
				else if (getSegmentId().equals("PY3"))
					setMiscPeriodEndDate(thirdEndDate);
				else if (getSegmentId().equals("PY4"))
					setMiscPeriodEndDate(fourthEndDate);
				else if (getSegmentId().equals("PY5"))
					setMiscPeriodEndDate(fifthEndDate);
				else if (getSegmentId().equals("PP"))
					setMiscPeriodEndDate(PP);
				else if (getSegmentId().equals("CY"))
					setMiscPeriodEndDate(CY);
				else if (getSegmentId().equals("CP"))
					setMiscPeriodEndDate(CP);
				else if (getSegmentId().equals("XX"))
					setMiscPeriodEndDate(null);

			} catch (NoSuchElementException e) {
				// The SortedSet has now exhausted.
			}
		}
		event.getNewValue();
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "EARNINGS");
		FacesContext.getCurrentInstance().renderResponse();
		setSelectedPanelIndex(MISCELLANEOUS_EARNINGS);
	}

	/**
	 * Returns the data model for the earningsIndexEarns table.
	 * 
	 * @return the data model for the earningsIndexEarns table.
	 */
	public List getEarningsIndexEarnsTableModel() {
		// Build a new list so sorting doesn't affect business object.
		earningsIndexEarnsTableModel = new ArrayList();
		if (getEarningsIndex() != null && getEarningsIndex().getEarningsIndexEarns() != null) {
			List valuesBO = getEarningsIndex().getEarningsIndexEarns();
			for (int i = 0; i < valuesBO.size(); i++) {
				earningsIndexEarnsTableModel.add(valuesBO.get(i));
			}
			// Sort list
			earningsIndexEarnsSorter.sort(earningsIndexEarnsTableModel);
		}
		return earningsIndexEarnsTableModel;
	}

	/**
	 * Returns the data model for the earningsIndexEarns table.
	 * 
	 * @return the data model for the earningsIndexEarns table.
	 */
	@Override
	public List getEarningsTableModel() {
		List valuesBO = miscellaneousEarnings.getMiscellaneousEarningsAccumEarnOcc();

		// Build a new list so sorting doesn't affect business object.
		earnings = new ArrayList();
		for (int i = 0; i < valuesBO.size(); i++) {
			MiscellaneousEarningsAccumEarnOcc miscEarnObj = miscellaneousEarnings.getMiscellaneousEarningsAccumEarnOcc()
					.get(i);

			
			if (getEarningPeriod().contains(miscEarnObj.getSegmentId())) {
				if (miscEarnObj.getPeriodEndDate() != null) {
					if (getEarningPeriod().equalsIgnoreCase("PY1")
							&& !miscEarnObj.getPeriodEndDate().equals(getEarningsEndDate()))
						continue;

					if (getEarningPeriod().equalsIgnoreCase("PY2")
							&& !miscEarnObj.getPeriodEndDate().equals(getEarningsEndDate()))
						continue;

					if (getEarningPeriod().equalsIgnoreCase("PY3")
							&& !miscEarnObj.getPeriodEndDate().equals(getEarningsEndDate()))
						continue;

					if (getEarningPeriod().equalsIgnoreCase("PY4")
							&& !miscEarnObj.getPeriodEndDate().equals(getEarningsEndDate()))
						continue;

					if (getEarningPeriod().equalsIgnoreCase("PY5")
							&& !miscEarnObj.getPeriodEndDate().equals(getEarningsEndDate()))
						continue;

					for (int j = 0; j < miscEarnObj.getMiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators()
							.size(); j++) {

						MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators miscEarnAccumObj = miscEarnObj
								.getMiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators().get(j);

						if (getBusinessCode() != null && !getBusinessCode().equals("")
								&& !getBusinessCode().contains(miscEarnAccumObj.getBusinessCodeAlfa()))
							continue;

						Earnings earnObj = (Earnings) getBean("earnings");
						if (miscEarnAccumObj.getBusinessCode() != null)
							earnObj.setEarningCat(busCode.get(miscEarnAccumObj.getBusinessCodeAlfa()));
						earnObj.setOverWriting(null);
						earnObj.setWriting(null);
						earnings.add(earnObj);

						Earnings earnObj1 = (Earnings) getBean("earnings");
						earnObj1.setEarningCat("FIRST YEAR");
						earnObj1.setOverWriting(miscEarnAccumObj.getOverwriteFirstYear());
						earnObj1.setWriting(miscEarnAccumObj.getLevel1FirstYear());
						earnings.add(earnObj1);

						Earnings earnObj2 = (Earnings) getBean("earnings");
						earnObj2.setEarningCat("RENEWALS");
						earnObj2.setOverWriting(miscEarnAccumObj.getOverwriteRenewals());
						earnObj2.setWriting(miscEarnAccumObj.getLevel1Renewals());
						earnings.add(earnObj2);

						Earnings earnObj3 = (Earnings) getBean("earnings");
						earnObj3.setEarningCat("SERVICE FEES");
						earnObj3.setOverWriting(miscEarnAccumObj.getOverwriteServiceFees());
						earnObj3.setWriting(miscEarnAccumObj.getLevel1ServiceFees());
						earnings.add(earnObj3);

						Earnings earnObj4 = (Earnings) getBean("earnings");
						earnObj4.setEarningCat("ABC COMMISSIONS");
						earnObj4.setOverWriting(miscEarnAccumObj.getOverwriteAssetBasedComm());
						earnObj4.setWriting(miscEarnAccumObj.getLevel1AssetBasedComm());
						earnings.add(earnObj4);

						Earnings earnObj5 = (Earnings) getBean("earnings");
						earnObj5.setEarningCat("COST OF INSURANCE");
						earnObj5.setOverWriting(miscEarnAccumObj.getOverwriteCostOfInsurance());
						earnObj5.setWriting(miscEarnAccumObj.getLevel1CostOfInsurance());
						earnings.add(earnObj5);

						Earnings earnObj6 = (Earnings) getBean("earnings");
						earnObj6.setEarningCat("EXPENSE ALLOWANCE");
						earnObj6.setOverWriting(miscEarnAccumObj.getOverwriteExpenseAllowances());
						earnObj6.setWriting(miscEarnAccumObj.getLevel1ExpenseAllowances());
						earnings.add(earnObj6);
						
						Earnings earnObjRIA = (Earnings) getBean("earnings");
						earnObjRIA.setEarningCat("RIA FEES");
						earnObjRIA.setOverWriting(miscEarnAccumObj.getOverwriteRia());
						earnObjRIA.setWriting(miscEarnAccumObj.getLevel1Ria());
						earnings.add(earnObjRIA);

						Earnings earnObj7 = (Earnings) getBean("earnings");
						earnObj7.setEarningCat("TOTAL ADVANCES");
						earnObj7.setOverWriting(null);
						earnObj7.setWriting(miscEarnAccumObj.getTotalAdvances());
						earnings.add(earnObj7);

						Earnings earnObj8 = (Earnings) getBean("earnings");
						earnObj8.setEarningCat("ADVANCE OFFSET BY EARNINGS");
						earnObj8.setOverWriting(null);
						earnObj8.setWriting(miscEarnAccumObj.getAdvancesOffsetByEarnings());
						earnings.add(earnObj8);

						Earnings earnObj9 = (Earnings) getBean("earnings");
						earnObj9.setEarningCat("ADVANCE OFFSET BY RECOUPMENT");
						earnObj9.setOverWriting(null);
						earnObj9.setWriting(miscEarnAccumObj.getAdvancesOffsetByRecoupment());
						earnings.add(earnObj9);

						Earnings earnObj10 = (Earnings) getBean("earnings");
						earnObj10.setEarningCat("ADVANCE BALANCE");
						earnObj10.setOverWriting(null);
						earnObj10.setWriting(miscEarnAccumObj.getAdvanceBalance());
						earnings.add(earnObj10);

						Earnings earnObj11 = (Earnings) getBean("earnings");
						earnObj11.setEarningCat("RETAINED COMMISSION");
						earnObj11.setOverWriting(null);
						earnObj11.setWriting(miscEarnAccumObj.getRetainedCommBalance());
						earnings.add(earnObj11);
					}
				}
			}
		}
		/*
		 * for(int i = 0; i < valuesBO.size(); i++) {
		 * earnings.add(valuesBO.get(i)); }
		 */
		// Sort list
		earningsSorter.sort(earnings);

		return earnings;
	}
		
	public List<SelectItem> getProfileOptions() {
		AcrModel acrModel = (AcrModel) getBean("acrModel");
		acrModel.setCompanyCode(getUserContext().getCompanyCode());
		acrModel.setAgentId(DAOUtils.getJustifiedString(getAgentId(), 10));
		List<AcrModel> profileList = null;
		List<String> profileListWithoutDuplicates = new ArrayList<String>();
		try {
			profileList = getProducerEarningsService().inquireAcrModel(acrModel, getUserContext());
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

		Set<String> hash_Set = new HashSet<String>();
		if (profileList != null && !profileList.isEmpty()) {
			for (int i = 0; i < profileList.size(); i++) {
				acrModel = profileList.get(i);
				if (acrModel.getAgentProfile() != null && !acrModel.getAgentProfile().trim().equals("")) {
					String acrProfile = acrModel.getAgentProfile();
					hash_Set.add(acrProfile);
				}
			}
			profileListWithoutDuplicates.addAll(hash_Set);
		}
		return SelectHelper.setUpSelectItem(profileListWithoutDuplicates);
	}
		
	public String showProfileEarning() throws BusinessObjectException {
		
		if (dtccEarningsIndex != null && dtccEarningsIndex.getDtccEarningsIndexEarns() != null)
			dtccEarningsIndex.getDtccEarningsIndexEarns().clear();
		
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		try {
			inquiryRequest.init(getUserContext());
			inquiryRequest.setMasterAgentId(producer.getMstrAgentId());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentProfile(getProfile());
			inquiryRequest.setSegmentId(getProfileSegmentId().substring(0, 2));
			
			if (profilePeriodEndDate != null)
				inquiryRequest.setPeriodEndDate(profilePeriodEndDate);
			
			DtccEarningsIndex dtccEarning = null;
			dtccEarning =  (DtccEarningsIndex) getProducerEarningsService()
					.inquireProfileStateEarning(buildServiceParam(), inquiryRequest);
			
			for (Iterator<DtccEarningsIndexEarns> iterator = dtccEarning.getDtccEarningsIndexEarns()
					.iterator(); iterator.hasNext();) {
				
				DtccEarningsIndexEarns dtccEarnsObj = iterator.next();


				if (getProfileSegmentId().contains(dtccEarnsObj.getSegmentId())) {

					if (getEarningPeriod().equalsIgnoreCase("PY1")
							&& !dtccEarnsObj.getPeriodEndDate().equals(getEarningsEndDate()))
						continue;

					if (getEarningPeriod().equalsIgnoreCase("PY2")
							&& !dtccEarnsObj.getPeriodEndDate().equals(getEarningsEndDate()))
						continue;

					if (getEarningPeriod().equalsIgnoreCase("PY3")
							&& !dtccEarnsObj.getPeriodEndDate().equals(getEarningsEndDate()))
						continue;

					if (getEarningPeriod().equalsIgnoreCase("PY4")
							&& !dtccEarnsObj.getPeriodEndDate().equals(getEarningsEndDate()))
						continue;

					if (getEarningPeriod().equalsIgnoreCase("PY5")
							&& !dtccEarnsObj.getPeriodEndDate().equals(getEarningsEndDate()))
						continue;
					
					dtccEarningsIndex.getDtccEarningsIndexEarns().add(dtccEarnsObj);
				}
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		operation = "showEarnings";
		return "EARNINGS";
	}
	
	public void earningPeriodChangedOnProducerProfile(ValueChangeEvent event) throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (event.getNewValue() != null && !event.getNewValue().toString().trim().equalsIgnoreCase("")) {
			if (dtccEarningsIndex != null && dtccEarningsIndex.getDtccEarningsIndexEarns() != null)
				dtccEarningsIndex.getDtccEarningsIndexEarns().clear();
			
			Date CP = null, CY = null, PP = null;

			List<MiscellaneousEarningsAccumEarnOcc> accumulators = miscellaneousEarnings
					.getMiscellaneousEarningsAccumEarnOcc();
			SortedSet<java.util.Date> periodEndDateTempList = new TreeSet<java.util.Date>();
			for (Iterator<MiscellaneousEarningsAccumEarnOcc> iterator = accumulators.iterator(); iterator.hasNext();) {
				MiscellaneousEarningsAccumEarnOcc miscellaneousEarningsAccumEarnOcc = iterator.next();

				if (miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("CP")) {
					CP = miscellaneousEarningsAccumEarnOcc.getPeriodEndDate();
					continue;
				}
				if (miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("CY")) {
					CY = miscellaneousEarningsAccumEarnOcc.getPeriodEndDate();
					continue;
				}
				if (miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("PP")) {
					PP = miscellaneousEarningsAccumEarnOcc.getPeriodEndDate();
					continue;
				}
				if (miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("PY")) {
					if (periodEndDateTempList.contains(miscellaneousEarningsAccumEarnOcc.getPeriodEndDate()))
						continue;
					periodEndDateTempList.add(miscellaneousEarningsAccumEarnOcc.getPeriodEndDate());
				}
			}

			// Sequentially fetching the last element, that is highest in value.
			// Fetching a new list with sequentially removing the last element.
			try {
				Date firstEndDate = null, secondEndDate = null, thirdEndDate = null, fourthEndDate = null,
						fifthEndDate = null;

				if (periodEndDateTempList.size() != 0) {
					firstEndDate = periodEndDateTempList.last();
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					secondEndDate = periodEndDateTempList.last();
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					thirdEndDate = periodEndDateTempList.last();
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					fourthEndDate = periodEndDateTempList.last();
					periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}

				if (periodEndDateTempList.size() != 0) {
					fifthEndDate = periodEndDateTempList.last();
				}

				if (getSegmentProdId().equals("PY1"))
					setProfilePeriodEndDate(firstEndDate);
				else if (getSegmentProdId().equals("PY2"))
					setProfilePeriodEndDate(secondEndDate);
				else if (getSegmentProdId().equals("PY3"))
					setProfilePeriodEndDate(thirdEndDate);
				else if (getSegmentProdId().equals("PY4"))
					setProfilePeriodEndDate(fourthEndDate);
				else if (getSegmentProdId().equals("PY5"))
					setProfilePeriodEndDate(fifthEndDate);
				else if (getSegmentProdId().equals("PP"))
					setProfilePeriodEndDate(PP);
				else if (getSegmentProdId().equals("CY"))
					setProfilePeriodEndDate(CY);
				else if (getSegmentProdId().equals("CP"))
					setProfilePeriodEndDate(CP);
				else if (getSegmentProdId().equals("VE"))
					setProfilePeriodEndDate(null);

			} catch (NoSuchElementException e) {
				// The SortedSet has now exhausted.
			}
		}
		event.getNewValue();
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "EARNINGS");
		FacesContext.getCurrentInstance().renderResponse();

		setSelectedPanelIndex(PRODUCER_PROFILE_EARNINGS);
		// getMiscellaneousEarningsAccumEarnOcc().setPeriodEndDate(null);

	}
	@Override
	public String generateExcelFileToExportEarningsData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("ProducerEarnings");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Producer Earnings Data.xlsx");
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
		columnNames.add("Business code/Earnings Category");
		columnNames.add("Writing");
		columnNames.add("Overwriting");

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

	private void addRowsInExcelSheet(Sheet sheet, int rowNum) {

		List<Earnings> earningList = getEarningsTableModel();
		Cell cell = null;
		Row row = null;
		for (int i = 0; i < earningList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Earnings) earningList.get(i)).getEarningCat());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellType(CellType.STRING);
			if (earningList.get(i).getEarningCat().equalsIgnoreCase("01-Fixed Annuity")
					|| earningList.get(i).getEarningCat().equalsIgnoreCase("02-Variable Annuity")
					|| earningList.get(i).getEarningCat().equalsIgnoreCase("03-Life")
					|| earningList.get(i).getEarningCat().equalsIgnoreCase("04-Universal Life")
					|| earningList.get(i).getEarningCat().equalsIgnoreCase("05-Variable Universal Life")
					|| earningList.get(i).getEarningCat().equalsIgnoreCase("06-Other")
					|| earningList.get(i).getEarningCat().equalsIgnoreCase("07-Misc"))
				cell.setCellValue("");
			else {
				if (earningList.get(i).getWriting() != null)
					cell.setCellValue(String.format("%.2f", earningList.get(i).getWriting()));
				else
					cell.setCellValue("");
			}

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellType(CellType.STRING);
			if (earningList.get(i).getEarningCat().equalsIgnoreCase("01-Fixed Annuity")
					|| earningList.get(i).getEarningCat().equalsIgnoreCase("02-Variable Annuity")
					|| earningList.get(i).getEarningCat().equalsIgnoreCase("03-Life")
					|| earningList.get(i).getEarningCat().equalsIgnoreCase("04-Universal Life")
					|| earningList.get(i).getEarningCat().equalsIgnoreCase("05-Variable Universal Life")
					|| earningList.get(i).getEarningCat().equalsIgnoreCase("06-Other")
					|| earningList.get(i).getEarningCat().equalsIgnoreCase("07-Misc")) {
				cell.setCellValue("");
			} else {
				if (earningList.get(i).getOverWriting() != null)
					cell.setCellValue(String.format("%.2f", earningList.get(i).getOverWriting()));
				else
					cell.setCellValue("");
			}
		}
	}

	@Override
	public String generateExcelFileToExportEarningsIndexEarnsData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("ProducerEarnings Index");
		addColumnsInExcelSheet1(sheet, 0);
		addRowsInExcelSheet1(sheet, 1);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Producer Earnings Index Data.xlsx");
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
		columnNames.add("Co");
		columnNames.add("Producer ID");
		columnNames.add("Bus CD");
		columnNames.add("Writing First Year");
		columnNames.add("Writing Renewals");
		columnNames.add("Overwriting First Year");
		columnNames.add("Overwriting Renewals");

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

	private void addRowsInExcelSheet1(Sheet sheet, int rowNum) {

		List<EarningsIndexEarns> earningsIndexList = getEarningsIndexEarnsTableModel();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < earningsIndexList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((EarningsIndexEarns) earningsIndexList.get(i)).getCompanyCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((EarningsIndexEarns) earningsIndexList.get(i)).getAgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "BusinessCode", earningsIndexList.get(i).getBusinessCodeAlfa())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(String.format("%.2f", earningsIndexList.get(i).getLevel1FirstYear()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(String.format("%.2f", earningsIndexList.get(i).getLevel1Renewals()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(String.format("%.2f", earningsIndexList.get(i).getOverwriteFirstYear()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(String.format("%.2f", earningsIndexList.get(i).getOverwriteRenewals()));
		}
	}

	public String getStateEarningsAgentStateEarnIndexAreaColumnClasses() {
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}
}
