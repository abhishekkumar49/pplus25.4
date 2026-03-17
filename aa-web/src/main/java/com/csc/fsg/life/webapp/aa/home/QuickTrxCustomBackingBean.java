package com.csc.fsg.life.webapp.aa.home;

import java.sql.SQLException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.AatrxModel;
import com.csc.fsg.life.aa.arch.bo.EatrxModel;
import com.csc.fsg.life.aa.arch.bo.NatrxModel;
import com.csc.fsg.life.aa.arch.service.QuickTrxService;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications : PPLUSDEV-15756 */

public class QuickTrxCustomBackingBean extends QuickTrxBackingBean {

	private FacesErrorUtil errorUtil = null;
	List<EatrxModel> paymentToAddInNatrx = new ArrayList<EatrxModel>();
	List<EatrxModel> advanceToAddInNatrx = new ArrayList<EatrxModel>();
	List<NatrxModel> initialNatrxList = new ArrayList<NatrxModel>();
	List<Date> datesList = new ArrayList<Date>();
	List<AatrxModel> initialAatrxList=new ArrayList<>();
	
	/**
	 * Default constructor.
	 */
	public QuickTrxCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.aa.home.QuickTrxCustom");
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

	}

	public String processSubmit() throws ParseException, BusinessException {
		if (validateData()) {
			if ((getPayments() && getAdvances()) || getPayments()) {
				if (checkIfExistInNatrx() && checkIfExistInEatrx()) {
					processAddInNatrx();
					try {
						getQuickTrxService().addPaymentData(getUserContext(), initialNatrxList);
					} catch (DataAccessException e) {
						if (e.getCause() instanceof SQLException) {
							String sqlState = ((SQLException) e.getCause()).getSQLState();
							FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
						} else {
							e.printStackTrace();
							FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
						}
					}
				} else
					return "QUICKTRX";

				if (getAdvances()) {
					if (checkIfExistInAatrx()) {
						processAddInAatrx();
						try {
							getQuickTrxService().addAdvanceData(getUserContext(), initialAatrxList);
						} catch (DataAccessException e) {
							if (e.getCause() instanceof SQLException) {
								String sqlState = ((SQLException) e.getCause()).getSQLState();
								FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
							} else {
								e.printStackTrace();
								FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
							}
						}
					} /*
						 * else return "QUICKTRX";
						 */
				}
			} else if (getAdvances()) {
				if (checkIfExistInEatrx() && checkIfExistInAatrx()) {
					processAddInAatrx();
					try {
						getQuickTrxService().addAdvanceData(getUserContext(), initialAatrxList);
					} catch (DataAccessException e) {
						if (e.getCause() instanceof SQLException) {
							String sqlState = ((SQLException) e.getCause()).getSQLState();
							FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
						} else {
							e.printStackTrace();
							FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
						}
					}
				} else
					return "QUICKTRX";
			}
		} else
			return "QUICKTRX";

		setFieldChangeInd(false);
		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		FacesUtils.resetManagedBean("QuickTrxBackingBean");
		return "QUICKTRX";
	}
	
	private void processAddInNatrx() throws ParseException {
		if (paymentToAddInNatrx != null || paymentToAddInNatrx.size() > 0) {
			for (int i = 0; i < paymentToAddInNatrx.size(); i++) {
				int billFreq = Integer.parseInt(paymentToAddInNatrx.get(i).getBillingFreq());
				int recordCount = billFreq * getDuration().intValue();
				datesList.clear();
				if (recordCount > 0) {
					for (int j = 0; j < recordCount; j++) {
						LocalDate returnvalue = null;
						LocalDate returnvalue1 = null;
						if (j == 0) {
							datesList.add(paymentToAddInNatrx.get(i).getEffectiveDate());
						} else if (j > 0) {
							Date date = datesList.get(datesList.size() - 1);
							String dateStr = date.toString();
							Date parseDate;
							parseDate = DateHelper.parseDate(dateStr, "yyyy/MM/dd");
							if (parseDate == null)
								returnvalue = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
							else
								returnvalue = parseDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
							if (billFreq == 1)
								returnvalue1 = returnvalue.plusMonths(12);
							else if (billFreq == 4)
								returnvalue1 = returnvalue.plusMonths(3);
							else if (billFreq == 2)
								returnvalue1 = returnvalue.plusMonths(6);
							else if (billFreq == 12)
								returnvalue1 = returnvalue.plusMonths(1);
							else if (billFreq == 0)
								returnvalue1 = returnvalue;

							Date returnDate = java.sql.Date.valueOf(returnvalue1);
							datesList.add(returnDate);
						}

					}
				} else
					datesList.add(paymentToAddInNatrx.get(i).getEffectiveDate());

				if (datesList != null) {
					for (int j = 0; j < datesList.size(); j++) {
						NatrxModel natrxmodel = (NatrxModel) getBean("natrxModel");
						EatrxModel eatrxModel = paymentToAddInNatrx.get(i);
						buildInputData(natrxmodel, eatrxModel);
						if (j == 0)
							natrxmodel.setInitialPayInd("Y");
						else
							natrxmodel.setInitialPayInd("N");
						natrxmodel.setEffectiveDate(datesList.get(j));
						natrxmodel.setProcessDate(datesList.get(j));
						initialNatrxList.add(natrxmodel);
					}
				}
			}
		}
	}

	private void buildInputData(NatrxModel selectedObj, EatrxModel eatrxModel) {
		selectedObj.setSeqNum(selectedObj.getSeqNum());
		selectedObj.setCyclNo(eatrxModel.getCyclNo());
		selectedObj.setCompanyCode(eatrxModel.getCompanyCode());
		selectedObj.setPolicyNumber(DAOUtils.getJustifiedString(eatrxModel.getPolicyNumber(), 15));
		selectedObj.setTrxCode("NA");
		if (!eatrxModel.getReversalCode().equalsIgnoreCase(""))
			selectedObj.setReversalCode(eatrxModel.getReversalCode());
		else
			selectedObj.setReversalCode(" ");

		if (eatrxModel.getModelPremium() != null && !eatrxModel.getModelPremium().equals(0.0))
			selectedObj.setTrxAmount(eatrxModel.getModelPremium());
		else
			selectedObj.setTrxAmount(0.0);

		if (eatrxModel.getModelPremium() != null && !eatrxModel.getModelPremium().equals(0.0))
			selectedObj.setBasisAmount(eatrxModel.getModelPremium());
		else
			selectedObj.setBasisAmount(0.0);

		selectedObj.setCommissionInd("Y");
		if (eatrxModel.getProductCode1() != null && !eatrxModel.getProductCode1().equalsIgnoreCase(""))
			selectedObj.setProductCode(eatrxModel.getProductCode1());
		else
			selectedObj.setProductCode(" ");

		if (eatrxModel.getCoverageQualifier() != null && !eatrxModel.getCoverageQualifier().equalsIgnoreCase(""))
			selectedObj.setCoverageQualifier(eatrxModel.getCoverageQualifier());
		else
			selectedObj.setCoverageQualifier(" ");

		selectedObj.setInsuredLastName(eatrxModel.getInsuredLastName());
		selectedObj.setPolicyStatus("A");
		selectedObj.setTen35Indicator("N");

		if (eatrxModel.getOriginatorCode() != null && !eatrxModel.getOriginatorCode().equalsIgnoreCase(""))
			selectedObj.setOriginatorCode(eatrxModel.getOriginatorCode());
		else
			selectedObj.setOriginatorCode(" ");

		if (eatrxModel.getSystemSourceCode() != null && !eatrxModel.getSystemSourceCode().equalsIgnoreCase(""))
			selectedObj.setSystemSorceCode(eatrxModel.getSystemSourceCode());
		else
			selectedObj.setSystemSorceCode(" ");

		if (eatrxModel.getProductCode1().startsWith("A"))
			selectedObj.setPremiumCategory("1");
		else
			selectedObj.setPremiumCategory("2");

		if (eatrxModel.getGroupProcessesInd() != null && !eatrxModel.getGroupProcessesInd().equalsIgnoreCase(""))
			selectedObj.setGroupProcessInd(eatrxModel.getGroupProcessesInd());
		else
			selectedObj.setGroupProcessInd(" ");
	}

	public boolean checkIfExistInNatrx() {
		NatrxModel model = (NatrxModel) getBean("natrxModel");
		if (getPolicyNumber() != null && !getPolicyNumber().isEmpty())
			model.setPolicyNumber(DAOUtils.getJustifiedString(getPolicyNumber().trim(), 15));

		if (getCompanyCode() != null && !getCompanyCode().isEmpty())
			model.setCompanyCode(getCompanyCode());

		model.setSearchInd("Q");
		List<NatrxModel> quickTrxModel = new ArrayList<NatrxModel>();
		quickTrxModel = getQuickTrxService().getNatrxData(getUserContext(), model);
		if (quickTrxModel != null && quickTrxModel.size() > 0) {
			FacesUtils.addErrorMessage("natrx", errorUtil.getMessage("natrx_exist"));
			return false;
		}
		return true;
	}

	@SuppressWarnings("unused")
	public boolean checkIfExistInEatrx() {
		EatrxModel model = (EatrxModel) getBean("eatrxModel");
		paymentToAddInNatrx.clear();
		advanceToAddInNatrx.clear();
		List<EatrxModel> advanceToAddInNatrx1 = new ArrayList<EatrxModel>();
		advanceToAddInNatrx1.clear();
		if (getPolicyNumber() != null && !getPolicyNumber().isEmpty())
			model.setPolicyNumber(DAOUtils.getJustifiedString(getPolicyNumber().trim(), 15));

		if (getCompanyCode() != null && !getCompanyCode().isEmpty())
			model.setCompanyCode(getCompanyCode());

		model.setSearchInd("Q");

		try {
			List<EatrxModel> quickTrxModel = getQuickTrxService().getEatrxData(getUserContext(), model);
			if (quickTrxModel != null && quickTrxModel.size() > 0) {
				if (getPayments() || getAdvances()) {
					for (int i = 0; i < quickTrxModel.size(); i++) {
						if (quickTrxModel.get(i).getTrxCode().equalsIgnoreCase("EA")) {
							paymentToAddInNatrx.add(quickTrxModel.get(i));
							advanceToAddInNatrx.add(quickTrxModel.get(i));
						} else if (quickTrxModel.get(i).getTrxCode().equalsIgnoreCase("NEA")){
							advanceToAddInNatrx1.add(quickTrxModel.get(i));
							advanceToAddInNatrx.add(quickTrxModel.get(i));
						}
					}

					if (paymentToAddInNatrx == null || paymentToAddInNatrx.size() == 0) {
						if (getPayments()) {
							FacesUtils.addErrorMessage("eatrx", errorUtil.getMessage("EA_doesnot_exist"));
							return false;
						} else if (getAdvances() && getTrxCode().equalsIgnoreCase("AA")) {
							FacesUtils.addErrorMessage("advance", errorUtil.getMessage("EA_doesnot_exist_for_advance"));
							return false;
						}
					}

					if (advanceToAddInNatrx1 == null || advanceToAddInNatrx1.size() == 0) {
						if (getAdvances() && getTrxCode().equalsIgnoreCase("NAA")) {
							FacesUtils.addErrorMessage("advance", errorUtil.getMessage("EA_doesnot_exist_for_advance"));
							return false;
						}
					}
				}

			} else {
				FacesUtils.addErrorMessage("policy", errorUtil.getMessage("policy_doesnot_exist"));
				return false;
			}
		} catch (DataAccessException de) {
			if (de.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) de.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				System.out.println(sqlState);
			} else {
				de.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + de.getMessage());
			}
		}
		return true;
	}

	public boolean validateData() {

		if (getPolicyNumber() == null || getPolicyNumber().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage("policyNo", errorUtil.getMessage("policy_required"));
			return false;
		}

		if (getCompanyCode() == null || getCompanyCode().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage("companyCd", errorUtil.getMessage("company_cd_required"));
			return false;
		}

		if (!getPayments() && !getAdvances()) {
			FacesUtils.addErrorMessage("companyCd", errorUtil.getMessage("select_one"));
			return false;
		}
		
		if (getPayments()) {
			if (getDuration().intValue() == 0 || getDuration() == null) {
				FacesUtils.addErrorMessage("payment", errorUtil.getMessage("duration_req"));
				return false;
			}
		}

		if (getAdvances()) {
			if (getTrxCode().equalsIgnoreCase("") || getTrxCode() == null) {
				FacesUtils.addErrorMessage("advances", errorUtil.getMessage("trx_cd_req"));
				return false;
			} else if (getTrxCode().equalsIgnoreCase("FA") && !getPayments()) {
				FacesUtils.addErrorMessage("advances", errorUtil.getMessage("payment_must_be_selctd"));
				return false;
			}
		}
		return true;
	}
	
	public boolean checkIfExistInAatrx() {
		AatrxModel model = (AatrxModel) getBean("aatrxModel");
		if (getPolicyNumber() != null && !getPolicyNumber().isEmpty())
			model.setPolicyNumber(DAOUtils.getJustifiedString(getPolicyNumber().trim(), 15));

		if (getCompanyCode() != null && !getCompanyCode().isEmpty())
			model.setCompanyCode(getCompanyCode());

		model.setSearchInd("Q");
		List<AatrxModel> quickTrxModel = new ArrayList<AatrxModel>();
		quickTrxModel = getQuickTrxService().getAatrxData(getUserContext(), model);
		if (quickTrxModel != null && quickTrxModel.size() > 0) {
			for (int i = 0; i < quickTrxModel.size(); i++) {
				if (getTrxCode().equalsIgnoreCase("AA")) {
					if (quickTrxModel.get(i).getTrxCode().equalsIgnoreCase("AA")) {
						if (!getPayments()) {
							FacesUtils.addErrorMessage("advance", errorUtil.getMessage("aatrx_exist"));
						}
						return false;
					}
				}
				if (getTrxCode().equalsIgnoreCase("FA")) {
					if (quickTrxModel.get(i).getTrxCode().equalsIgnoreCase("FA")) {
						if (!getPayments()) {
							FacesUtils.addErrorMessage("advance", errorUtil.getMessage("aatrx_exist"));
						}
						return false;
					}

				}
				if (getTrxCode().equalsIgnoreCase("NAA")) {
					if (quickTrxModel.get(i).getTrxCode().equalsIgnoreCase("NAA")) {
						if (!getPayments()) {
							FacesUtils.addErrorMessage("advance", errorUtil.getMessage("aatrx_exist"));
						}
						return false;
					}
				}
			}
		}
		return true;
	}

	public void buildInputData(AatrxModel model, EatrxModel modelData) {
		model.setCyclNumber(modelData.getCyclNo());
		model.setCompanyCode(modelData.getCompanyCode());
		model.setPolicyNumber(DAOUtils.getJustifiedString(modelData.getPolicyNumber().trim(), 15));
		model.setTrxCode(trxCode);
		if (!modelData.getReversalCode().equalsIgnoreCase(""))
			model.setReversalCode(modelData.getReversalCode());
		else
			model.setReversalCode("  ");

		model.setTrxAmount(modelData.getAntAnualPrem());
		model.setMipBasicForAdvance(modelData.getAntAnualPrem());
		model.setPremBasicForAdvance(modelData.getAntAnualPrem());
		model.setTargetBasicForAdvance(modelData.getAntAnualPrem());
		model.setAdvanceBasic(modelData.getAntAnualPrem());
		model.setGroupProcessInd(modelData.getGroupProcessesInd());
		model.setEffectiveDate(modelData.getEffectiveDate());
		model.setProcessDate(modelData.getProcessDate());
		if (getTrxCode().equalsIgnoreCase("NAA"))
			model.setGeneratingTrxCode("NEA");
		else if (getTrxCode().equalsIgnoreCase("AA"))
			model.setGeneratingTrxCode("EA");
		else
			model.setGeneratingTrxCode("NA");
		model.setProductCode1(modelData.getProductCode1());

		if (modelData.getCoverageQualifier() != null && !modelData.getCoverageQualifier().equalsIgnoreCase(""))
			model.setCoverageQualifier(modelData.getCoverageQualifier());
		else
			model.setCoverageQualifier(" ");

		if (!modelData.getOriginatorCode().equalsIgnoreCase(""))
			model.setOriginatorCode(modelData.getOriginatorCode());
		else
			model.setOriginatorCode(" ");

		if (modelData.getSystemSourceCode() != null && !modelData.getSystemSourceCode().equalsIgnoreCase(""))
			model.setSystemSorceCode(modelData.getSystemSourceCode());
		else
			model.setSystemSorceCode(" ");

		if (modelData.getBillOptionCode() != null && !modelData.getBillOptionCode().equalsIgnoreCase(""))
			model.setBillOptionCode(modelData.getBillOptionCode());
		else
			model.setBillOptionCode(" ");

		model.setConfirmationIdInd(" ");
		model.setConfirmationId(" ");
		model.setAdminSequenceNumber(0.0);
		model.setCoverageSeqNumber("  ");
		model.setFundNumber("   ");
		// modelDataList.add(model);
	}

	private void processAddInAatrx() throws ParseException{
		if (advanceToAddInNatrx != null || advanceToAddInNatrx.size() > 0) {
			for (int i = 0; i < advanceToAddInNatrx.size(); i++) {
				AatrxModel aatrxmodel = (AatrxModel) getBean("aatrxModel");
				EatrxModel eatrxModel = advanceToAddInNatrx.get(i);
				buildInputData(aatrxmodel, eatrxModel);
				initialAatrxList.add(aatrxmodel);
			}
		}
	}

	/**
	 * Respond to a click on the <em>Cancel</em> button. Reset the page to its
	 * initial state
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("QuickTrxBackingBean");
		return "QUICKTRX";
	}
	
	/**
	 * Gets the Quick Trx service.
	 * 
	 * @return The service.
	 */
	public QuickTrxService getQuickTrxService() {
		return (QuickTrxService) getService("quickTrxService");
	}
}
