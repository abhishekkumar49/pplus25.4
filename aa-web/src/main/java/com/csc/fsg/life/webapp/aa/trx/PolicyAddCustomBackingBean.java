package com.csc.fsg.life.webapp.aa.trx;

import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.EatrxAgtModel;
import com.csc.fsg.life.aa.arch.bo.EatrxModel;
import com.csc.fsg.life.aa.arch.service.PolicyAddService;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.webapp.aa.common.AaSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: ENH0789, PPLUSDEV-15756, ENH1524, ENH1452*/

/**
 * Basic backing bean for the Policy Add.
 */
public class PolicyAddCustomBackingBean extends PolicyAddBackingBean {

	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";
	private static final String OPERATION_CLONE = "CLONE";
	List<EatrxAgtModel> eatrxAgtModelList = new ArrayList<EatrxAgtModel>();

	private FacesErrorUtil errorUtil = null;
	
	/**
	 * Default constructor.
	 */
	public PolicyAddCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.aa.trx.PolicyAddCustom");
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
		setPolicyAddIndex();
	}

	/**
	 * Sets Policy Add Transaction Index List box with the current records from
	 * the EATRX Table
	 */
	private void setPolicyAddIndex() {
		AaSessionData session = (AaSessionData) getSessionData();
		EatrxModel model = (EatrxModel) getBean("eatrxModel");

		try {
			if (session.getSeqNum() != null && session.getSeqNum() > 0) {
				this.eatrxModel.add(getPolicyAddService().getPolicyAddRecord(getUserContext(), session.getSeqNum()));
			} else {
				model.setPolicyNumber(session.getPolicyNumber());
				model.setCoveragePlan(session.getPlanCode());
				model.setCyclNo(session.getCycleIdentifier());
				model.setL1AgentId(session.getProducerId());
				model.setL1AgentProfile(session.getProfile());
				this.eatrxModel = getPolicyAddService().getPolicyAddData(getUserContext(), model);
				if (eatrxModel != null && eatrxModel.size() == 1)
					selectRow = "Y";
				else
					selectRow = "N";
			}
			
			if (eatrxModel.size() > 200) {
				errorUtil.addBundleMessage("search_refinement_required");
				eatrxModel.remove(200);
			}

		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Set the page to initiate Add operation
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String initiateAddProcess() {

		setOperation(OPERATION_ADD);
		resetPolicyData();
		resetAgentData();
		setEatrxModelSelectedRows("");
		if (selectRow != null && selectRow == "Y")
			selectRow = "N";
		
		return "POLADD";
	}
	
	private void resetPolicyData() {
		setCyclNo(null);
		setCompanyCode(null);
		setStatutoryCompanyCode(null);
		setPolicyNumber(null);
		setAdminCompanyCd(null);
		setPlanCode(null);
		setIssueState(null);
		setResidentState(null);
		setApplicationState(null);
		setDeliveryState(null);
		setIssueCounty(null);
		setEffectiveDate(null);
		setProcessDate(null);
		setOrigProcessDate(null);
		setIssueDate(null);
		setApplicationDate(null);
		setHoRecivedDate(null);
		setProductCode1(null);
		setUnderAcceptDate(null);
		setCoverageQualifier(null);
		setIssueAge(null);
		setInsuredSex(null);
		setInsuredLastName(null);
		setInsuredDob(null);
		setLobCode(null);
		setServicingOffice(null);
		setServiceingProdId(null);
		setServiceAgentpro(null);
		setOriginatorCode(null);
		setTrxAmt(null);
		setFaceAmt(null);
		setModelPrem(null);
		setAap(null);
		setPolicyStatus(null);
		setParticipationCode(null);
		setQualificationCode(null);
		setPensionCode(null);
		setSystemSourceCode(null);
		setCommoptionCode(null);
		setPremiumClassCode(null);
		setGroupIndCode(null);
		setBillingFreq(null);
		setBillOptionCode(null);
		setConfirmationIdind(false);
		setConfirmationIdName(null);
		setAdvances(false);
		setSpecialCases(false);
		setJointPolicy(false);
		setTargetPolicy(null);
		setBillingCountNo(null);
		setAdminPolicyNo(null);
		setSigningAgt(null);
		setPlanId(null);
		setPlanName(null);
		setPlanEffDate(null);
		setTeamId(null);
		
		trxCode = SelectHelper.getDefaultValue(getUserContext(), "AAPolAddTrx");
		issueState = SelectHelper.getDefaultValue(getUserContext(), "StateCode ");
		adminCompanyCd = SelectHelper.getDefaultValue(getUserContext(), "AdminCompCode");
		applicationState = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		residentState = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		deliveryState = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		issueCounty = SelectHelper.getDefaultValue(getUserContext(), "IssueCounty");
		productCode1 = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		systemSourceCode = SelectHelper.getDefaultValue(getUserContext(), "SystemSourceCode");
		participationCode = SelectHelper.getDefaultValue(getUserContext(), "ParticipationCode");
		qualificationCode = SelectHelper.getDefaultValue(getUserContext(), "QualificationCode");
		pensionCode = SelectHelper.getDefaultValue(getUserContext(), "PensionCode");
		policyStatus = SelectHelper.getDefaultValue(getUserContext(), "PolicyStatus");
		premiumClassCode = SelectHelper.getDefaultValue(getUserContext(), "PREMIUM_CLASS_CODE");
		billingFreq = SelectHelper.getDefaultValue(getUserContext(), "BillingFrequency");
		billOptionCode = SelectHelper.getDefaultValue(getUserContext(), "BillOptionCode");
	}
	
	private void resetAgentData() {
		for (int index = 1; index <= 10; index++) {
			callSetter(this, "prodRecAgentId" + index, null);
			callSetter(this, "prodRecAgentProfile" + index, null);
			callSetter(this, "commFirstYear" + index, null);
			callSetter(this, "commSplitRen" + index, null);
			callSetter(this, "prodFirstYear" + index, null);
			callSetter(this, "prodSplitRen" + index, null);
		}

		prodRecCommSplit1st_Total = null;
		prodRecCommSplitRen_Total = null;
		prodRecProdSplit1st_Total = null;
		prodRecProdSplitRen_Total = null;
	}
	
	private void callSetter(Object obj, String fieldName, Object value) {
		try {
			PropertyDescriptor pd = new PropertyDescriptor(fieldName, obj.getClass());
			pd.getWriteMethod().invoke(obj, value);
		} catch (IntrospectionException | IllegalAccessException | IllegalArgumentException
				| InvocationTargetException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void eatrxModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getEatrxModelSelectedObject() != null) {
			populateDetailFields(getEatrxModelSelectedObject());
			populateAgtDetailFields(getEatrxModelSelectedObject());
			setOperation(OPERATION_UPDATE);
			setIsIssueStateChanged(false);
		} else {
			resetPolicyData();
			resetAgentData();
			setOperation("");
			setIsIssueStateChanged(true);
		}
		
		if (selectRow != null && selectRow == "Y")
			selectRow = "N";
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "POLADD");

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Populate the data entry fields on the selection of particular row on the
	 * Policy Add Transaction List box
	 * 
	 * @param eatrxModel
	 *            Model corresponding to the Table EATRX
	
	 */
	private void populateDetailFields(EatrxModel  record) {
		
		setCyclNo(record.getCyclNo());
		setCompanyCode(record.getCompanyCode());
		setStatutoryCompanyCode(record.getStateCompanyCode());
		setPolicyNumber(record.getPolicyNumber());
		setTrxCode(record.getTrxCode());
		setAdminCompanyCd(record.getAdminCompanyCd());
		setPlanCode(record.getCoveragePlan());
		setIssueState(record.getIssueState());
		setResidentState(record.getResidentState());
		setApplicationState(record.getApplicationState());
		setDeliveryState(record.getDeliveryState());
		setIssueCounty(record.getIssueCountry());
		setEffectiveDate(record.getEffectiveDate());
		setProcessDate(record.getProcessDate());
		setOrigProcessDate(record.getOrigProcessDate());
		setIssueDate(record.getIssueDate());
		setApplicationDate(record.getAppSignedDate());
		setHoRecivedDate(record.getHomeOffcRecDate());
		setProductCode1(record.getProductCode1());
		setUnderAcceptDate(record.getUnderAcceptDate());
		setCoverageQualifier(record.getCoverageQualifier());
		setIssueAge(record.getIssueAge().longValue());
		setInsuredSex(record.getInsureerSex());
		setInsuredLastName(record.getInsuredLastName());
		setInsuredDob(record.getInsuredDob());
		setLobCode(record.getLobCode());
		setServicingOffice(record.getServiceAgency());
		setServiceingProdId(record.getServiceAgent());
		setServiceAgentpro(record.getServiceAgentpro());
		setOriginatorCode(record.getOriginatorCode());
		setTrxAmt(record.getTrxAmt());
		setFaceAmt(record.getCoverageFaceAmt());
		setModelPrem(record.getModelPremium());
		setAap(record.getAntAnualPrem());
		setPolicyStatus(record.getPolicyStatus());
		setParticipationCode(record.getParticipationCode());
		setQualificationCode(record.getQualificationCode());
		setPensionCode(record.getPensionCode());
		setSystemSourceCode(record.getSystemSourceCode());
		setCommoptionCode(record.getCommoptionCode());
		setPremiumClassCode(record.getPremiumClassCode());
		setGroupIndCode(record.getGroupIndCode());
		setBillingFreq(record.getBillingFreq());
		setBillOptionCode(record.getBillOptionCode());
		
		if (record.getConfirmationIdind().equalsIgnoreCase("Y"))
			setConfirmationIdind(true);
		else
			setConfirmationIdind(false);
		setConfirmationIdName(record.getConfirmationIdName());
		
		if (record.getAdvanceInd().equalsIgnoreCase("Y"))
			setAdvances(true);
		else
			setAdvances(false);
		
		if (record.getSpecialCaseInd().equalsIgnoreCase("Y"))
			setSpecialCases(true);
		else
			setSpecialCases(false);
		
		if (record.getJoinedId().equalsIgnoreCase("Y"))
			setJointPolicy(true);
		else
			setJointPolicy(false);
		
		if (record.getTargetInd().equalsIgnoreCase("Y"))
			setTargetPolicy("Y");
		if (record.getTargetInd().equalsIgnoreCase("T"))
			setTargetPolicy("T");
		else
			setTargetPolicy("N");
		
		setBillingCountNo(record.getBillingCountNo());
		setAdminPolicyNo(record.getAdminPolicyNo());
		setSigningAgt(record.getSigningAgt());
		setPlanId(record.getPlanId());
		setPlanName(record.getPlanName());
		setPlanEffDate(record.getPlanEffDate());
		setGroupProcessInd(record.getGroupProcessesInd());
		setTeamId(record.getTeamId());
	}

	private void populateAgtDetailFields(EatrxModel record) {
		EatrxAgtModel eatrxAgtModel = (EatrxAgtModel) getBean("eatrxAgtModel");
		eatrxAgtModel.setSeqNo(record.getSeqNo());
		if (eatrxAgtModelList != null)
			eatrxAgtModelList.clear();
		
		try {
			eatrxAgtModelList = getPolicyAddService().getPolicyAddAgentData(getUserContext(), eatrxAgtModel);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}

		if (eatrxAgtModelList != null && eatrxAgtModelList.size() > 0) {
			for (int i = 0; i < eatrxAgtModelList.size(); i++) {
				if (i == 0 && eatrxAgtModelList.get(i).getL1AgtId().trim().length() != 0) {
					setProdRecAgentId1(eatrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile1(eatrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear1(eatrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen1(eatrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear1(eatrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen1(eatrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 0 && eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear1(0.0);
					setCommSplitRen1(0.0);
					setProdFirstYear1(0.0);
					setProdSplitRen1(0.0);
				}
				if (i == 1 && !eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId2(eatrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile2(eatrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear2(eatrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen2(eatrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear2(eatrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen2(eatrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 1 && eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear2(0.0);
					setCommSplitRen2(0.0);
					setProdFirstYear2(0.0);
					setProdSplitRen2(0.0);
				}
				if (i == 2 && !eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId3(eatrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile3(eatrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear3(eatrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen3(eatrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear3(eatrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen3(eatrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 2 && eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear3(0.0);
					setCommSplitRen3(0.0);
					setProdFirstYear3(0.0);
					setProdSplitRen3(0.0);
				}
				if (i == 3 && !eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId4(eatrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile4(eatrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear4(eatrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen4(eatrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear4(eatrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen4(eatrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 3 && eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear4(0.0);
					setCommSplitRen4(0.0);
					setProdFirstYear4(0.0);
					setProdSplitRen4(0.0);
				}
				if (i == 4 && !eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId5(eatrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile5(eatrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear5(eatrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen5(eatrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear5(eatrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen5(eatrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 4 && eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear5(0.0);
					setCommSplitRen5(0.0);
					setProdFirstYear5(0.0);
					setProdSplitRen5(0.0);
				}
				if (i == 5 && !eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId6(eatrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile6(eatrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear6(eatrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen6(eatrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear6(eatrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen6(eatrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 5 && eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear6(0.0);
					setCommSplitRen6(0.0);
					setProdFirstYear6(0.0);
					setProdSplitRen6(0.0);
				}
				if (i == 6 && !eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId7(eatrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile7(eatrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear7(eatrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen7(eatrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear7(eatrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen7(eatrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 6 && eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear7(0.0);
					setCommSplitRen7(0.0);
					setProdFirstYear7(0.0);
					setProdSplitRen7(0.0);
				}
				if (i == 7 && !eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId8(eatrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile8(eatrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear8(eatrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen8(eatrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear8(eatrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen8(eatrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 7 && eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear8(0.0);
					setCommSplitRen8(0.0);
					setProdFirstYear8(0.0);
					setProdSplitRen8(0.0);
				}
				if (i == 8 && !eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId9(eatrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile9(eatrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear9(eatrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen9(eatrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear9(eatrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen9(eatrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 8 && eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear9(0.0);
					setCommSplitRen9(0.0);
					setProdFirstYear9(0.0);
					setProdSplitRen9(0.0);
				}
				if (i == 9 && !eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setProdRecAgentId10(eatrxAgtModelList.get(i).getL1AgtId());
					setProdRecAgentProfile10(eatrxAgtModelList.get(i).getL1AgtPro());
					setCommFirstYear10(eatrxAgtModelList.get(i).getCommPct1st());
					setCommSplitRen10(eatrxAgtModelList.get(i).getCommPctRnl());
					setProdFirstYear10(eatrxAgtModelList.get(i).getProdPct1st());
					setProdSplitRen10(eatrxAgtModelList.get(i).getProdPctRnl());
					continue;
				} else if (i == 9 && eatrxAgtModelList.get(i).getL1AgtId().equalsIgnoreCase("")) {
					setCommFirstYear10(0.0);
					setCommSplitRen10(0.0);
					setProdFirstYear10(0.0);
					setProdSplitRen10(0.0);
				}
			}

			if (eatrxAgtModelList.size() == 0) {
				setProdRecCommSplit1st_Total(0.00);
				setProdRecCommSplitRen_Total(0.00);
				setProdRecProdSplit1st_Total(0.00);
				setProdRecProdSplitRen_Total(0.00);
			} else if (eatrxAgtModelList.size() == 1) {
				setProdRecCommSplit1st_Total(getCommFirstYear1());
				setProdRecCommSplitRen_Total(getCommSplitRen1());
				setProdRecProdSplit1st_Total(getProdFirstYear1());
				setProdRecProdSplitRen_Total(getProdSplitRen1());
			} else if (eatrxAgtModelList.size() == 2) {
				setProdRecCommSplit1st_Total(getCommFirstYear1() + getCommFirstYear2());
				setProdRecCommSplitRen_Total(getCommSplitRen1() + getCommSplitRen2());
				setProdRecProdSplit1st_Total(getProdFirstYear1() + getProdFirstYear1());
				setProdRecProdSplitRen_Total(getProdSplitRen1() + getProdSplitRen1());
			} else if (eatrxAgtModelList.size() == 3) {
				setProdRecCommSplit1st_Total(getCommFirstYear1() + getCommFirstYear2() + getCommFirstYear3());
				setProdRecCommSplitRen_Total(getCommSplitRen1() + getCommSplitRen2() + getCommSplitRen3());
				setProdRecProdSplit1st_Total(getProdFirstYear1() + getProdFirstYear2() + getProdFirstYear3());
				setProdRecProdSplitRen_Total(getProdSplitRen1() + getProdSplitRen2() + getProdSplitRen3());
			} else if (eatrxAgtModelList.size() == 4) {
				setProdRecCommSplit1st_Total(
						getCommFirstYear1() + getCommFirstYear2() + getCommFirstYear3() + getCommFirstYear4());
				setProdRecCommSplitRen_Total(
						getCommSplitRen1() + getCommSplitRen2() + getCommSplitRen3() + getCommSplitRen4());
				setProdRecProdSplit1st_Total(
						getProdFirstYear1() + getProdFirstYear2() + getProdFirstYear3() + getProdFirstYear4());
				setProdRecProdSplitRen_Total(
						getProdSplitRen1() + getProdSplitRen2() + getProdSplitRen3() + getProdSplitRen4());
			} else if (eatrxAgtModelList.size() == 5) {
				setProdRecCommSplit1st_Total(getCommFirstYear1() + getCommFirstYear2() + getCommFirstYear3()
						+ getCommFirstYear4() + getCommFirstYear5());
				setProdRecCommSplitRen_Total(getCommSplitRen1() + getCommSplitRen2() + getCommSplitRen3()
						+ getCommSplitRen4() + getCommSplitRen5());
				setProdRecProdSplit1st_Total(getProdFirstYear1() + getProdFirstYear2() + getProdFirstYear3()
						+ getProdFirstYear4() + getProdFirstYear5());
				setProdRecProdSplitRen_Total(getProdSplitRen1() + getProdSplitRen2() + getProdSplitRen3()
						+ getProdSplitRen4() + getProdSplitRen5());
			} else if (eatrxAgtModelList.size() == 6) {
				setProdRecCommSplit1st_Total(getCommFirstYear1() + getCommFirstYear2() + getCommFirstYear3()
						+ getCommFirstYear4() + getCommFirstYear5() + getCommFirstYear6());
				setProdRecCommSplitRen_Total(getCommSplitRen1() + getCommSplitRen2() + getCommSplitRen3()
						+ getCommSplitRen4() + getCommSplitRen5() + getCommSplitRen6());
				setProdRecProdSplit1st_Total(getProdFirstYear1() + getProdFirstYear2() + getProdFirstYear3()
						+ getProdFirstYear4() + getProdFirstYear5() + getProdFirstYear6());
				setProdRecProdSplitRen_Total(getProdSplitRen1() + getProdSplitRen2() + getProdSplitRen3()
						+ getProdSplitRen4() + getProdSplitRen5() + getProdSplitRen6());
			} else if (eatrxAgtModelList.size() == 7) {
				setProdRecCommSplit1st_Total(getCommFirstYear1() + getCommFirstYear2() + getCommFirstYear3()
						+ getCommFirstYear4() + getCommFirstYear5() + getCommFirstYear6() + getCommFirstYear7());
				setProdRecCommSplitRen_Total(getCommSplitRen1() + getCommSplitRen2() + getCommSplitRen3()
						+ getCommSplitRen4() + getCommSplitRen5() + getCommSplitRen6() + getCommSplitRen7());
				setProdRecProdSplit1st_Total(getProdFirstYear1() + getProdFirstYear2() + getProdFirstYear3()
						+ getProdFirstYear4() + getProdFirstYear5() + getProdFirstYear6() + getProdFirstYear7());
				setProdRecProdSplitRen_Total(getProdSplitRen1() + getProdSplitRen2() + getProdSplitRen3()
						+ getProdSplitRen4() + getProdSplitRen5() + getProdSplitRen6() + getProdFirstYear7());
			} else if (eatrxAgtModelList.size() == 8) {
				setProdRecCommSplit1st_Total(getCommFirstYear1() + getCommFirstYear2() + getCommFirstYear3()
						+ getCommFirstYear4() + getCommFirstYear5() + getCommFirstYear6() + getCommFirstYear7()
						+ getCommFirstYear8());
				setProdRecCommSplitRen_Total(
						getCommSplitRen1() + getCommSplitRen2() + getCommSplitRen3() + getCommSplitRen4()
								+ getCommSplitRen5() + getCommSplitRen6() + getCommSplitRen7() + getCommSplitRen8());
				setProdRecProdSplit1st_Total(getProdFirstYear1() + getProdFirstYear2() + getProdFirstYear3()
						+ getProdFirstYear4() + getProdFirstYear5() + getProdFirstYear6() + getProdFirstYear7()
						+ getProdFirstYear8());
				setProdRecProdSplitRen_Total(
						getProdSplitRen1() + getProdSplitRen2() + getProdSplitRen3() + getProdSplitRen4()
								+ getProdSplitRen5() + getProdSplitRen6() + getProdFirstYear7() + getProdFirstYear8());
			} else if (eatrxAgtModelList.size() == 9) {
				setProdRecCommSplit1st_Total(getCommFirstYear1() + getCommFirstYear2() + getCommFirstYear3()
						+ getCommFirstYear4() + getCommFirstYear5() + getCommFirstYear6() + getCommFirstYear7()
						+ getCommFirstYear8() + getCommFirstYear9());
				setProdRecCommSplitRen_Total(getCommSplitRen1() + getCommSplitRen2() + getCommSplitRen3()
						+ getCommSplitRen4() + getCommSplitRen5() + getCommSplitRen6() + getCommSplitRen7()
						+ getCommSplitRen8() + getCommSplitRen9());
				setProdRecProdSplit1st_Total(getProdFirstYear1() + getProdFirstYear2() + getProdFirstYear3()
						+ getProdFirstYear4() + getProdFirstYear5() + getProdFirstYear6() + getProdFirstYear7()
						+ getProdFirstYear8() + getProdFirstYear9());
				setProdRecProdSplitRen_Total(getProdSplitRen1() + getProdSplitRen2() + getProdSplitRen3()
						+ getProdSplitRen4() + getProdSplitRen5() + getProdSplitRen6() + getProdFirstYear7()
						+ getProdFirstYear8() + getProdFirstYear9());
			} else if (eatrxAgtModelList.size() == 10) {
				setProdRecCommSplit1st_Total(getCommFirstYear1() + getCommFirstYear2() + getCommFirstYear3()
						+ getCommFirstYear4() + getCommFirstYear5() + getCommFirstYear6() + getCommFirstYear7()
						+ getCommFirstYear8() + getCommFirstYear9() + getCommFirstYear10());
				setProdRecCommSplitRen_Total(getCommSplitRen1() + getCommSplitRen2() + getCommSplitRen3()
						+ getCommSplitRen4() + getCommSplitRen5() + getCommSplitRen6() + getCommSplitRen7()
						+ getCommSplitRen8() + getCommSplitRen9() + getCommSplitRen10());
				setProdRecProdSplit1st_Total(getProdFirstYear1() + getProdFirstYear2() + getProdFirstYear3()
						+ getProdFirstYear4() + getProdFirstYear5() + getProdFirstYear6() + getProdFirstYear7()
						+ getProdFirstYear8() + getProdFirstYear9() + getProdFirstYear10());
				setProdRecProdSplitRen_Total(getProdSplitRen1() + getProdSplitRen2() + getProdSplitRen3()
						+ getProdSplitRen4() + getProdSplitRen5() + getProdSplitRen6() + getProdFirstYear7()
						+ getProdFirstYear8() + getProdFirstYear9() + getProdFirstYear10());
			}

		}
	}
	
			
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws BusinessException 
	 */
	public String processSubmit() throws BusinessException {

	
		if (validateGrid()) {
			boolean result = true;
			if (operation.equalsIgnoreCase(OPERATION_ADD))
				result = processMainAdd();
			else if (operation.equalsIgnoreCase(OPERATION_UPDATE))
				result = processUpdate();
			else if (operation.equalsIgnoreCase(OPERATION_CLONE))
				result = processClone();
			

			if (result) {
				postSuccessFulTransaction();
			}
		}
		return "POLADD";
	}
	
	private void postSuccessFulTransaction() {
		AaSessionData session = (AaSessionData) getSessionData();
		session.reset();
		if (operation.equalsIgnoreCase(OPERATION_ADD) || operation.equalsIgnoreCase(OPERATION_CLONE))
			session.setSeqNum(getPolicyAddService().getMaxSequenceNumber(getUserContext()));
		else if (operation.equalsIgnoreCase(OPERATION_UPDATE))
			session.setSeqNum(getEatrxModelSelectedObject().getSeqNo());
		
		setFieldChangeInd(false);
		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		FacesUtils.resetManagedBean("PolicyAddBackingBean");
	}

	/**
	 * Execute Add new record process in the Tables EATRX and EATRX_AGT
	 * 
	 * @return boolean to indicate whether Add process is successful or not
	 */
	private boolean processMainAdd() {
		boolean result = false;
		EatrxModel eatrxmodel = (EatrxModel) getBean("eatrxModel");
		buildInputData(eatrxmodel);
		try {
			getPolicyAddService().insertPolicyAddData(getUserContext(), eatrxmodel);
			Long seqNum = getPolicyAddService().getMaxSequenceNumber(getUserContext());
			List<EatrxAgtModel> agentModelList = buildAgentData(seqNum);
			for (EatrxAgtModel model : agentModelList) {
				getPolicyAddService().addPolicyAddAgentData(getUserContext(), model);
			}
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
			eatrxmodel = null;
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			eatrxmodel = null;
		}
		if (eatrxmodel != null)
			result = true;
		return result;
	}


	/** creating objects for agent table */
	private List<EatrxAgtModel> buildEatrxAgentModelList() {
		List<EatrxAgtModel> agentModelList = new ArrayList<>();
		if (getProdRecAgentId1() != null && !getProdRecAgentId1().isEmpty()) {
			EatrxAgtModel model1 = (EatrxAgtModel) getBean("eatrxAgtModel");
			agentModelList.add(model1);
		}
		if (getProdRecAgentId2() != null && !getProdRecAgentId2().isEmpty()) {
			EatrxAgtModel model2 = (EatrxAgtModel) getBean("eatrxAgtModel");
			agentModelList.add(model2);
		}
		if (getProdRecAgentId3() != null && !getProdRecAgentId3().isEmpty()) {
			EatrxAgtModel model3 = (EatrxAgtModel) getBean("eatrxAgtModel");
			agentModelList.add(model3);
		}
		if (getProdRecAgentId4() != null && !getProdRecAgentId4().isEmpty()) {
			EatrxAgtModel model4 = (EatrxAgtModel) getBean("eatrxAgtModel");
			agentModelList.add(model4);
		}
		if (getProdRecAgentId5() != null && !getProdRecAgentId5().isEmpty()) {
			EatrxAgtModel model5 = (EatrxAgtModel) getBean("eatrxAgtModel");
			agentModelList.add(model5);
		}
		if (getProdRecAgentId6() != null && !getProdRecAgentId6().isEmpty()) {
			EatrxAgtModel model6 = (EatrxAgtModel) getBean("eatrxAgtModel");
			agentModelList.add(model6);
		}
		if (getProdRecAgentId7() != null && !getProdRecAgentId7().isEmpty()) {
			EatrxAgtModel model7 = (EatrxAgtModel) getBean("eatrxAgtModel");
			agentModelList.add(model7);
		}
		if (getProdRecAgentId8() != null && !getProdRecAgentId8().isEmpty()) {
			EatrxAgtModel model8 = (EatrxAgtModel) getBean("eatrxAgtModel");
			agentModelList.add(model8);
		}
		if (getProdRecAgentId9() != null && !getProdRecAgentId9().isEmpty()) {
			EatrxAgtModel model9 = (EatrxAgtModel) getBean("eatrxAgtModel");
			agentModelList.add(model9);
		}
		if (getProdRecAgentId10() != null && !getProdRecAgentId9().isEmpty()) {
			EatrxAgtModel model10 = (EatrxAgtModel) getBean("eatrxAgtModel");
			agentModelList.add(model10);
		}
		return agentModelList;
	}


	/**
	 * Execute Update existing record process in the Tables EATRX and EATRX_AGT
	 * 
	 * @return boolean to indicate whether Update process is successful or not
	 * @throws BusinessException 
	 */
	private boolean processUpdate() throws BusinessException {
		EatrxModel selectedObj = getEatrxModelSelectedObject();
		buildInputData(selectedObj);
		try {
			getPolicyAddService().updatePolicyAddData(getUserContext(), selectedObj);
			List<EatrxAgtModel> agentModelList = buildAgentData(selectedObj.getSeqNo());
			
			EatrxAgtModel agentModel = (EatrxAgtModel) getBean("eatrxAgtModel");
			agentModel.setSeqNo(selectedObj.getSeqNo());
			getPolicyAddService().deletePolicyAddAgentData(getUserContext(), selectedObj.getSeqNo());

			/** Add current agent data */
			for (EatrxAgtModel model : agentModelList) {
				getPolicyAddService().addPolicyAddAgentData(getUserContext(), model);
			}

		} catch (DataAccessException de) {
			if(de.getCause() instanceof SQLException){
				String sqlState = ((SQLException) de.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState)); 
				System.out.println(sqlState);
			} else {
				de.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + de.getMessage());
			} 
		}
		eatrxAgtModelList.clear();
		return true;
	}

	public void initiateCloneProcess() {

		setOperation(OPERATION_CLONE);
	}
	
	private boolean processClone() {
		boolean result = false;
		EatrxModel eatrxModelObj = (EatrxModel) getBean("eatrxModel");
		buildInputData(eatrxModelObj);
		try {
			getPolicyAddService().insertPolicyAddData(getUserContext(), eatrxModelObj);
			Long newSeqNumGenerated = getPolicyAddService().getMaxSequenceNumber(getUserContext());
			List<EatrxAgtModel> agentModelList = buildAgentData(newSeqNumGenerated);
			for (EatrxAgtModel model : agentModelList)
				getPolicyAddService().addPolicyAddAgentData(getUserContext(), model);

			result = true;
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}

		return result;
	}
		
	/**
	 * Build the input data to be added/updated to the Table EATRX
	 * 
	 * @param model
	 *            Model corresponding to the Table EATRX
	 */
	private void buildInputData(EatrxModel selectedObj) {
		
		selectedObj.setSeqNo(selectedObj.getSeqNo());
		selectedObj.setCyclNo(getCyclNo());
		selectedObj.setCompanyCode(getCompanyCode());
		if (getStatutoryCompanyCode() != null && !getStatutoryCompanyCode().equalsIgnoreCase(""))
			selectedObj.setStateCompanyCode(getStatutoryCompanyCode());
		else
			selectedObj.setStateCompanyCode(" ");
		
		selectedObj.setPolicyNumber(DAOUtils.getJustifiedString(getPolicyNumber(), 15));
		selectedObj.setTrxCode(getTrxCode());
		
		if (getAdminCompanyCd() != null && !getAdminCompanyCd().equalsIgnoreCase(""))
			selectedObj.setAdminCompanyCd(getAdminCompanyCd());
		else
			selectedObj.setAdminCompanyCd(" ");
		
		if (getPlanCode() != null && !getPlanCode().equalsIgnoreCase(""))
			selectedObj.setCoveragePlan(getPlanCode());
		else
			selectedObj.setCoveragePlan(" ");
		
		selectedObj.setIssueState(getIssueState());
		selectedObj.setResidentState(getResidentState());
		selectedObj.setApplicationState(getApplicationState());
		selectedObj.setDeliveryState(getDeliveryState());
		if (getIssueCounty() != null && !getIssueCounty().equalsIgnoreCase(""))
			selectedObj.setIssueCountry(getIssueCounty());
		else
			selectedObj.setIssueCountry(" ");
		
		selectedObj.setEffectiveDate(getEffectiveDate());
		selectedObj.setProcessDate(getProcessDate());
		if(getOrigProcessDate()== null) {
			try {
				selectedObj.setOrigProcessDate(DateHelper.parseDate9s("00010101", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}else
			selectedObj.setOrigProcessDate(getOrigProcessDate());
		selectedObj.setIssueDate(getIssueDate());
		selectedObj.setAppSignedDate(getApplicationDate());
		selectedObj.setHomeOffcRecDate(getHoRecivedDate());
		selectedObj.setProductCode1(getProductCode1());
		selectedObj.setUnderAcceptDate(getUnderAcceptDate());
		if (getCoverageQualifier() != null && !getCoverageQualifier().equalsIgnoreCase(""))
			selectedObj.setCoverageQualifier(getCoverageQualifier());
		else
			selectedObj.setCoverageQualifier(" ");
		
		selectedObj.setIssueAge(getIssueAge().intValue());
		
		if (getOriginatorCode() != null && !getOriginatorCode().equalsIgnoreCase(""))
			selectedObj.setOriginatorCode(getOriginatorCode());
		else
			selectedObj.setOriginatorCode(" ");
		
		if (getInsuredSex() != null && !getInsuredSex().equalsIgnoreCase(""))
			selectedObj.setInsureerSex(getInsuredSex());
		else
			selectedObj.setInsureerSex(" ");
		
		selectedObj.setInsuredLastName(getInsuredLastName());
		selectedObj.setInsuredDob(getInsuredDob());
		selectedObj.setLobCode(getLobCode());
		
		if (getServicingOffice() != null && !getServicingOffice().equalsIgnoreCase(""))
			selectedObj.setServiceAgency(DAOUtils.getJustifiedString(getServicingOffice(), 6));
		else
			selectedObj.setServiceAgency(DAOUtils.getJustifiedString("", 6));
		
		if (getServiceingProdId() != null && !getServiceingProdId().equalsIgnoreCase(""))
			selectedObj.setServiceAgent(DAOUtils.getJustifiedString(getServiceingProdId(), 10));
		else
			selectedObj.setServiceAgent(DAOUtils.getJustifiedString("", 10));
		
		if (getServiceAgentpro() != null && !getServiceAgentpro().equalsIgnoreCase(""))
			selectedObj.setServiceAgentpro(getServiceAgentpro());
		else
			selectedObj.setServiceAgentpro(" ");
		
		if (getTrxAmt() != null)
			selectedObj.setTrxAmt(getTrxAmt());
		else
			selectedObj.setTrxAmt(0.0);
		
		if (getFaceAmt() != null)
			selectedObj.setCoverageFaceAmt(getFaceAmt());
		else
			selectedObj.setCoverageFaceAmt(0.0);
		
		if (getModelPrem() != null)
			selectedObj.setModelPremium(getModelPrem());
		else
			selectedObj.setModelPremium(0.0);
		
		if (getAap() != null)
			selectedObj.setAntAnualPrem(getAap());
		else
			selectedObj.setAntAnualPrem(0.0);
		
		if (getPolicyStatus() != null && !getPolicyStatus().equalsIgnoreCase(""))
			selectedObj.setPolicyStatus(getPolicyStatus());
		else
			selectedObj.setPolicyStatus(" ");
		
		if (getParticipationCode() != null && !getParticipationCode().equalsIgnoreCase(""))
			selectedObj.setParticipationCode(getParticipationCode());
		else
			selectedObj.setParticipationCode(" ");
		
		if (getQualificationCode() != null && !getQualificationCode().equalsIgnoreCase(""))
			selectedObj.setQualificationCode(getQualificationCode());
		else
			selectedObj.setQualificationCode(" ");
		
		if (getPensionCode() != null && !getPensionCode().equalsIgnoreCase(""))
			selectedObj.setPensionCode(getPensionCode());
		else
			selectedObj.setPensionCode(" ");
		
		if (getSystemSourceCode() != null && !getSystemSourceCode().equalsIgnoreCase(""))
			selectedObj.setSystemSourceCode(getSystemSourceCode());
		else
			selectedObj.setSystemSourceCode(" ");
		
		if (getCommoptionCode() != null && !getCommoptionCode().equalsIgnoreCase(""))
			selectedObj.setCommoptionCode(getCommoptionCode());
		else
			selectedObj.setCommoptionCode(" ");
		
		if (getPremiumClassCode() != null && !getPremiumClassCode().equalsIgnoreCase(""))
			selectedObj.setPremiumClassCode(getPremiumClassCode());
		else
			selectedObj.setPremiumClassCode(" ");
		
		if (getGroupIndCode() != null && !getGroupIndCode().equalsIgnoreCase(""))
			selectedObj.setGroupIndCode(getGroupIndCode());
		else
			selectedObj.setGroupIndCode(" ");
		
		if (getBillingFreq() != null && !getBillingFreq().equalsIgnoreCase(""))
			selectedObj.setBillingFreq(getBillingFreq());
		else
			selectedObj.setBillingFreq(" ");
		
		if (getBillOptionCode() != null && !getBillOptionCode().equalsIgnoreCase(""))
			selectedObj.setBillOptionCode(getBillOptionCode());
		else
			selectedObj.setBillOptionCode(" "); 
		
		if (getConfirmationIdind())
			selectedObj.setConfirmationIdind("Y");
		else
			selectedObj.setConfirmationIdind("N");

		if(!getConfirmationIdName().equalsIgnoreCase(""))
			selectedObj.setConfirmationIdName(getConfirmationIdName());
		else
			selectedObj.setConfirmationIdName(" ");
		
		if (getAdvances())
			selectedObj.setAdvanceInd("Y");
		else
			selectedObj.setAdvanceInd("N");

		if (getSpecialCases())
			selectedObj.setSpecialCaseInd("Y");
		else
			selectedObj.setSpecialCaseInd("N");

		if (getJointPolicy())
			selectedObj.setJoinedId("Y");
		else
			selectedObj.setJoinedId("N");

		if (getTargetPolicy() != null && getTargetPolicy().trim().equalsIgnoreCase("Y"))
			selectedObj.setTargetInd("Y");
		if (getTargetPolicy() != null && getTargetPolicy().trim().equalsIgnoreCase("T"))
			selectedObj.setTargetInd("T");
		else
			selectedObj.setTargetInd("N");
		
		if (getBillingCountNo() != null && !getBillingCountNo().equalsIgnoreCase(""))
			selectedObj.setBillingCountNo(getBillingCountNo());
		else
			selectedObj.setBillingCountNo(" ");
		
		if (getAdminPolicyNo() != null && !getAdminPolicyNo().equalsIgnoreCase(""))
			selectedObj.setAdminPolicyNo(getAdminPolicyNo());
		else
			selectedObj.setAdminPolicyNo(" ");
		
		if (getSigningAgt() != null && !getSigningAgt().equalsIgnoreCase(""))
			selectedObj.setSigningAgt(getSigningAgt());
		else
			selectedObj.setSigningAgt(" ");
		
		if (getPlanId() != null && !getPlanId().equalsIgnoreCase(""))
			selectedObj.setPlanId(getPlanId());
		else
			selectedObj.setPlanId(" ");
		
		if (getPlanName() != null && !getPlanName().equalsIgnoreCase(""))
			selectedObj.setPlanName(getPlanName());
		else
			selectedObj.setPlanName(" ");
		
		selectedObj.setPlanEffDate(getPlanEffDate());
		selectedObj.setProductCode2(getProductCode1());
		
		if (getGroupProcessInd() != null && !getGroupProcessInd().equalsIgnoreCase(""))
			selectedObj.setGroupProcessesInd(getGroupProcessInd());
		else
			selectedObj.setGroupProcessesInd(" ");

		if (getTeamId() != null && !getTeamId().equalsIgnoreCase(""))
			selectedObj.setTeamId(DAOUtils.getJustifiedString(getTeamId(), 10));
		else
			selectedObj.setTeamId(DAOUtils.getJustifiedString("", 10));
		
		selectedObj.setNoOflives(0.0);
		selectedObj.setCommisionInd(" ");
		selectedObj.setReversalCode(" ");
		selectedObj.setCoverageSeqNo(" ");
		selectedObj.setAdminSeqNo(0.0);
		selectedObj.setFundNo(" ");
		selectedObj.setMarketGroupCode(" ");
		selectedObj.setCommisionMethod(" ");
		selectedObj.setSpecialClassCode(" ");
		selectedObj.setReplacementType(" ");
		selectedObj.setNonStdInd(" ");
		selectedObj.setSpecialClassCommison(" ");
		selectedObj.setRatingFactorcommison(" ");
		selectedObj.setUnderWritingState(" ");
		selectedObj.setAgtConfolOver(" ");
		selectedObj.setDeleteOrigCode(" ");
		selectedObj.setAdminClassCode(" ");
		selectedObj.setConcurrencuyCode(" ");
	}
		
	/**
	 * Build the input data to be added/updated to the Table EATRX_AGT
	 * 
	 * @param model
	 *            Model corresponding to the Table EATRX_AGT
	 */
	private List<EatrxAgtModel> buildAgentData(Long seqNum) {
		List<EatrxAgtModel> agentModelList = new ArrayList<EatrxAgtModel>();
		for (int index = 1; index <= 10; index++) {
			String agentId = (String) callGetter(this, "prodRecAgentId" + index);
			if (agentId != null && agentId.trim().length() != 0) {
				EatrxAgtModel model = (EatrxAgtModel) getBean("eatrxAgtModel");
				String agentProfile = (String) callGetter(this, "prodRecAgentProfile" + index);
				Double commSplit1st = (Double) callGetter(this, "commFirstYear" + index);
				Double commSplitRen = (Double) callGetter(this, "commSplitRen" + index);
				Double prodSplit1st = (Double) callGetter(this, "prodFirstYear" + index);
				Double prodSplitRen = (Double) callGetter(this, "prodSplitRen" + index);

				model.setSeqNo(seqNum);
				model.setL1AgtId(DAOUtils.getJustifiedString(agentId, 10));
				model.setL1AgtPro(agentProfile == null ? "" : agentProfile);
				model.setCommPct1st(commSplit1st == null ? 0.0 : commSplit1st);
				model.setCommPctRnl(commSplitRen == null ? 0.0 : commSplitRen);
				model.setProdPct1st(prodSplit1st == null ? 0.0 : prodSplit1st);
				model.setProdPctRnl(prodSplitRen == null ? 0.0 : prodSplitRen);
				agentModelList.add(model);
			}
		}

		return agentModelList;
	}
	
	private Object callGetter(Object obj, String fieldName) {
		try {
			PropertyDescriptor pd = new PropertyDescriptor(fieldName, obj.getClass());
			return pd.getReadMethod().invoke(obj);
		} catch (IntrospectionException | IllegalAccessException | IllegalArgumentException
				| InvocationTargetException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	/**
	 * Respond to a click on the <em>Delete</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processDelete() {
		EatrxModel selectedObj = getEatrxModelSelectedObject();
		try {
			getPolicyAddService().deletePolicyAddAgentData(getUserContext(), selectedObj.getSeqNo());
			getPolicyAddService().deletePolicyAddData(getUserContext(), selectedObj.getSeqNo());
			setOperation("");
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("PolicyAddBackingBean");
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
		return "POLADD";
	}
	
	/**
	 * validate the entered data
	 * 
	 * @return boolean
	 */

	private boolean validateGrid() {
		if ((getProdRecAgentId1() != null && !getProdRecAgentId1().isEmpty())
				|| (getProdRecAgentProfile1() != null && !getProdRecAgentProfile1().isEmpty())) {
			if (getProdRecCommSplit1st_Total().compareTo(new Double("100")) != 0) {
				FacesUtils.addErrorMessage("commission1stTot", errorUtil.getMessage("first_yr_split_lt_100"));
				return false;
			}
			if (getProdRecCommSplitRen_Total().compareTo(new Double("100")) != 0) {
				FacesUtils.addErrorMessage("commissionRnlTot", errorUtil.getMessage("ren_splits_lt_100"));
				return false;
			}
			if (getProdRecProdSplit1st_Total().compareTo(new Double("100")) != 0) {
				FacesUtils.addErrorMessage("production1stTot", errorUtil.getMessage("first_yr_prod_splits_lt_100"));
				return false;
			}
			if (getProdRecProdSplitRen_Total().compareTo(new Double("100")) != 0) {
				FacesUtils.addErrorMessage("productionRnlTot", errorUtil.getMessage("ren_prod_splits_lt_100"));
				return false;
			}
		}
		return true;
	}
	/**
	 * Respond to a click on the <em>Cancel</em> button. Reset the page to its
	 * initial state
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("PolicyAddBackingBean");
		return "POLADD";
	}

	/**
	 * Gets the Policy Add business service.
	 * 
	 * @return The service.
	 */
	public PolicyAddService getPolicyAddService() {
		return (PolicyAddService) getService("policyAddService");
	}

}
