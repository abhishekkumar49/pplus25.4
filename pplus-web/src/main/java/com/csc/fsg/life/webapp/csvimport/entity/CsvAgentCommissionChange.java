package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.ACRCHG;

import java.io.IOException;
import java.text.ParseException;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AgtecmModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.AgreementInquiryMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.ProducerPayInformationService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.policy.copyobject.AgentCommissionAgentCommissionDataCopyObject;
import com.csc.fsg.life.pplus.policy.copyobject.AgentCommissionCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;
import com.csc.fsg.life.webapp.csvimport.entitykey.CsvAgentCommissionKey;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1312, PPLUSDEV-10742, ENH1331, PPLUSDEV-13253, ENH1322 */

public class CsvAgentCommissionChange
	extends CsvAgentCommission
{
	private static final long serialVersionUID = -4613552320550753882L;
	private transient AgentCommissionCopyObject commission = null;
	private transient AgentCommissionAgentCommissionDataCopyObject commissionData = null;
	private transient AgentCommission agreementRecord = null;
	private transient List<AcrModel> agreementsList = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.producer.AgreementInquiryMaintenanceCustom");
	
	/**
	 * Constructor.
	 * 
	 * @param userContext
	 *        Encapsulation of user-related information in the current session.
	 * 
	 * @param beanFactory
	 *        An object, which facilitates access to the framework-provided
	 *        managed bean functionality.
	 * 
	 * @param headers
	 *        An array of strings, whose values reflect column headers, as
	 *        specified in the first line of the input csv file.<br>
	 *        Length of this array represents number of columns in the imported
	 *        file.
	 * 
	 * @param inputLine
	 *        A text line holding a series of comma-separated values, which will
	 *        be used to populate fields of this Entity.
	 * 
	 * @param lineNbr
	 *        Line number indicating current position in the input csv file.
	 * 
	 * @exception IOException
	 */
	public CsvAgentCommissionChange(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(userContext, beanFactory, headers, inputLine, lineNbr);
		logParseActivity(ACRCHG, lineNbr);
		setTrxType(ServiceManagerInput.EVENT_MODE_UPDATE);
		if (isComment())
			return;

		try {
			buildBusinessTransaction(userContext, beanFactory, lineNbr);
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	protected void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
			throws BusinessObjectException {
		commission = (AgentCommissionCopyObject) beanFactory.getManagedBean("agentCommission");
		commission.init(userContext);
		commission.setLastChangeOperator(userContext.getUserId8());
		commission.setLastChangeDate(new Date());
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);
		setPropertyValue(commission, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commission, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commission, "agentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
	
		commissionData = (AgentCommissionAgentCommissionDataCopyObject) commission.getAgentCommissionAgentCommissionData();
		commissionData.setCompanyCode(commission.getCompanyCode());
		commissionData.setAgentId(commission.getAgentId());
		commissionData.setAgentProfile(commission.getAgentProfile());
		fetchAgentCommission();
		setNonKeyFields(values, lineNbr);
		checkAllRequiredValues(commissionData);
		checkAllRequiredValues(commission);
		validate();
		setBillingPermission();
		buildBusinessKey();
	}
	
	private void setBillingPermission() throws BusinessObjectException {
		if (isValidRIAContract(commission)) {
			if (commission.getSuperiorAgentId() != null && commission.getSuperiorAgentId().equals("**********"))
				commission.getAgentCommissionAgentCommissionData().setBillingPermission("Y");
		}
	}
	
	public String fetchACRByProfile() throws BusinessObjectException {
		// delegate to business service for fetch processing
		try {
			AcrModel acrModel = (AcrModel) getBean("acrModel");
			acrModel.setAgentId(DAOUtils.getJustifiedString(commission.getAgentId().trim().toUpperCase(), 10));
			acrModel.setAgentProfile(commission.getAgentProfile());
			acrModel.setCompanyCode(commission.getCompanyCode());
			agreementsList = getAgreementInquiryMaintenanceService().selectListFromACR(acrModel, getUserContext());

		} catch (BusinessException e) {
			indicateFailure(e.getMessage());
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage("Error ocurred while processing: " + e.getMessage());
			return "failure";
		}
		return "success";
	}
	
	@SuppressWarnings("unchecked")
	private String fetchAgentCommission() {
		try {
			agreementRecord = null;
			ServiceParam param = buildServiceParam();

			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(commission.getCompanyCode());
			inquiryRequest.setAgentId(commission.getAgentId());
			inquiryRequest.setAgentProfile(commission.getAgentProfile());
			fetchACRByProfile();
			if (agreementsList != null && agreementsList.size() > 0) {
				for (int i = 0; i < agreementsList.size(); i++) {
					if ((commission.getAgentId().equalsIgnoreCase(agreementsList.get(i).getAgentId())
							&& (commission.getAgentProfile().equalsIgnoreCase(agreementsList.get(i).getAgentProfile())
									&& (commission.getCompanyCode()
											.equalsIgnoreCase(agreementsList.get(i).getCompanyCode()))))) {
						if (agreementsList.get(i).getTerminationDte()
								.equals(DateHelper.parseDate9s("99999999", "yyyyMMdd"))) {
							inquiryRequest.setPplusTermDate(agreementsList.get(i).getTerminationDte());
							break;
						}
					}
				}
			}
			agreementRecord = (AgentCommission) getAgreementInquiryMaintenanceService().inquireAgentCommission(param,
					inquiryRequest);

		} catch (BusinessException e) {
			indicateFailure(e.getMessage());
			return "failure";
		} catch (ParseException e) {
			e.printStackTrace();
		} 
		agreementsList.clear();
		return "success";
	}

	private void setNonKeyFields(ValueTracker values, int lineNbr) {
		try {
			String effDate = null;
			String hierLevel = null;
			String contractTypeCode = null;
			String advPlanCode = null;
			String distTable = null;
			String supAgent = null;
			String supAgtProfile = null;
			String referralFee = null;
			String expAllow = null;
			String servFee = null;
			String netComm = null;
			String netCommEligDate = null;
			String transNum = null;
			String regionNo = null;
			String genDown = null;
			String serDate = null;
			String accEffDate = null;
			String accEndDate = null;
			String usrArea1 = null;
			String usrArea2 = null;
			String houseAcc = null;
			String ficInd = null;
			String posType = null;
			String brokerDealerNumb = null;
			String bdBranch = null;
			String otherBd = null;
			String osjAmiInd = null;
			String skipCal = null;
			String replace = null;
			String termDate = null;
			String termReason = null;
			String agtTermStatus = null;
			String newTerm = null;
			String reversionTo = null;
			String revertLvl = null;
			String revertAgtId = null;
			String revertAgtPro = null;
			String payAtAcrLevel = null;
			String paymentMethod = null;

			effDate = values.getNextValue();
			if (agreementRecord != null && effDate.equals("*")) {
				commission.setEffectiveDteInd("N");
				commissionData.setEffectiveDate(agreementRecord.getAgentCommissionAgentCommissionData().getEffectiveDate());
			} else {
				commission.setEffectiveDteInd("Y");
				setPropertyValue(commissionData, "effectiveDate", effDate, lineNbr, values.getLatest1BasedColumn());
			}

			hierLevel = values.getNextValue();
			if (agreementRecord != null && hierLevel.equals("*")) {
				commission.setHierarchyLevelInd("N");
				setPropertyValue(commissionData, "hierarchyLevel",
						agreementRecord.getAgentCommissionAgentCommissionData().getHierarchyLevel().toString(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setHierarchyLevelInd("Y");
				setPropertyValue(commissionData, "hierarchyLevel", hierLevel, lineNbr, values.getLatest1BasedColumn());
			}

			contractTypeCode = values.getNextValue();
			if (agreementRecord != null && contractTypeCode.equals("*")) {
				commission.setAmiContractTypeCodeInd("N");
				setPropertyValue(commissionData, "contractTypeCode",
						agreementRecord.getAgentCommissionAgentCommissionData().getContractTypeCode(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setAmiContractTypeCodeInd("Y");
				setPropertyValue(commissionData, "contractTypeCode", contractTypeCode, lineNbr,
						values.getLatest1BasedColumn());
			}

			advPlanCode = values.getNextValue();
			if (agreementRecord != null && advPlanCode.equals("*")) {
				commission.setAmiAdvancePlanCodeInd("N");
				setPropertyValue(commissionData, "advancePlanCode",
						agreementRecord.getAgentCommissionAgentCommissionData().getAdvancePlanCode(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setAmiAdvancePlanCodeInd("Y");
				setPropertyValue(commissionData, "advancePlanCode", advPlanCode, lineNbr,
						values.getLatest1BasedColumn());
			}

			distTable = values.getNextValue();
			if (agreementRecord != null && distTable.equals("*")) {
				commission.setDistTableInd("N");
				setPropertyValue(commissionData, "distTableId",
						agreementRecord.getAgentCommissionAgentCommissionData().getDistTableId(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setDistTableInd("Y");
				setPropertyValue(commissionData, "distTableId", distTable, lineNbr, values.getLatest1BasedColumn());
			}

			supAgent = values.getNextValue();
			if ((agreementRecord != null) && (supAgent
					.equals("*") /* || supAgent.equals("**********") */)) {
				commission.setSupAgentIdInd("N");
				setPropertyValue(commission, "superiorAgentId", agreementRecord.getSuperiorAgentId(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setSupAgentIdInd("Y");
				setPropertyValue(commission, "superiorAgentId", supAgent, lineNbr, values.getLatest1BasedColumn());
			}

			supAgtProfile = values.getNextValue();
			if ((agreementRecord != null) && (supAgtProfile
					.equals("*") /* || supAgtProfile.equals("***") */)) {
				commission.setSupAgentProInd("N");
				setPropertyValue(commission, "superiorAgentProfile", agreementRecord.getSuperiorAgentProfile(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setSupAgentProInd("Y");
				setPropertyValue(commission, "superiorAgentProfile", supAgtProfile, lineNbr,
						values.getLatest1BasedColumn());
			}

			referralFee = values.getNextValue();
			if (agreementRecord != null && referralFee.equals("*")) {
				commission.setAmiReferralFeeInd("N");
				setPropertyValue(commissionData, "referralFeeInd",
						agreementRecord.getAgentCommissionAgentCommissionData().getReferralFeeInd(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setAmiReferralFeeInd("Y");
				setPropertyValue(commissionData, "referralFeeInd", referralFee, lineNbr,
						values.getLatest1BasedColumn());
			}

			expAllow = values.getNextValue();
			if (agreementRecord != null && expAllow.equals("*")) {
				commission.setAmiExpenseAllowInd("N");
				setPropertyValue(commissionData, "expenseAllowanceInd",
						agreementRecord.getAgentCommissionAgentCommissionData().getExpenseAllowanceInd(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setAmiExpenseAllowInd("Y");
				setPropertyValue(commissionData, "expenseAllowanceInd", expAllow, lineNbr,
						values.getLatest1BasedColumn());
			}

			servFee = values.getNextValue();
			if (agreementRecord != null && servFee.equals("*")) {
				commission.setAmiServiceFeeInd("N");
				setPropertyValue(commissionData, "serviceFeeInd",
						agreementRecord.getAgentCommissionAgentCommissionData().getServiceFeeInd(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setAmiServiceFeeInd("Y");
				setPropertyValue(commissionData, "serviceFeeInd", servFee, lineNbr, values.getLatest1BasedColumn());
			}

			netComm = values.getNextValue();
			if (agreementRecord != null && netComm.equals("*")) {
				commission.setAmiNetCommissionInd("N");
				setPropertyValue(commissionData, "netCommissionInd",
						agreementRecord.getAgentCommissionAgentCommissionData().getNetCommissionInd(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setAmiNetCommissionInd("Y");
				setPropertyValue(commissionData, "netCommissionInd", netComm, lineNbr, values.getLatest1BasedColumn());
			}

			netCommEligDate = values.getNextValue();
			if (agreementRecord != null && netCommEligDate.equals("*")) {
				commission.setNetCommEligDteInd("N");
				commissionData.setNetCommEligibilityDate(
						agreementRecord.getAgentCommissionAgentCommissionData().getNetCommEligibilityDate());
			} else {
				commission.setNetCommEligDteInd("Y");
				setPropertyValue(commissionData, "netCommEligibilityDate", netCommEligDate, lineNbr,
						values.getLatest1BasedColumn());
			}

			transNum = values.getNextValue();
			if (agreementRecord != null && transNum.equals("*")) {
				commission.setLegCodeIdInd("N");
				setPropertyValue(commissionData, "translNumber",
						agreementRecord.getAgentCommissionAgentCommissionData().getTranslNumber(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setLegCodeIdInd("Y");
				setPropertyValue(commissionData, "translNumber", transNum, lineNbr, values.getLatest1BasedColumn());
			}

			regionNo = values.getNextValue();
			if (agreementRecord != null && regionNo.equals("*")) {
				commission.setRegionNumberInd("N");
				setPropertyValue(commissionData, "regionNumber",
						agreementRecord.getAgentCommissionAgentCommissionData().getRegionNumber(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setRegionNumberInd("Y");
				setPropertyValue(commissionData, "regionNumber", regionNo, lineNbr, values.getLatest1BasedColumn());
			}

			genDown = values.getNextValue();
			if (agreementRecord != null && genDown.equals("*")) {
				commission.setGenDownExtractInd("N");
				setPropertyValue(commissionData, "waccIndicator",
						agreementRecord.getAgentCommissionAgentCommissionData().getWaccIndicator(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setGenDownExtractInd("Y");
				setPropertyValue(commissionData, "waccIndicator", genDown, lineNbr, values.getLatest1BasedColumn());
			}

			serDate = values.getNextValue();
			if (agreementRecord != null && serDate.equals("*")) {
				commission.setServDateInd("N");
				commissionData.setServiceDate(agreementRecord.getAgentCommissionAgentCommissionData().getServiceDate());
			} else {
				commission.setServDateInd("Y");
				setPropertyValue(commissionData, "serviceDate", serDate, lineNbr, values.getLatest1BasedColumn());
			}

			accEffDate = values.getNextValue();
			if (agreementRecord != null && accEffDate.equals("*")) {
				commission.setAccessEffDateInd("N");
				commissionData.setDartEffectiveDate(
						agreementRecord.getAgentCommissionAgentCommissionData().getDartEffectiveDate());
			} else {
				commission.setAccessEffDateInd("Y");
				setPropertyValue(commissionData, "dartEffectiveDate", accEffDate, lineNbr,
						values.getLatest1BasedColumn());
			}

			accEndDate = values.getNextValue();
			if (agreementRecord != null && accEndDate.equals("*")) {
				commission.setAccessEndDateInd("N");
				try {
					if (agreementRecord.getAgentCommissionAgentCommissionData().getDartTerminDate()
							.compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd")) == 0) {
						agreementRecord.getAgentCommissionAgentCommissionData().setDartTerminDate(null);

					} else {
						commissionData.setDartTerminDate(
								agreementRecord.getAgentCommissionAgentCommissionData().getDartTerminDate());
					}
				} catch (BusinessObjectException e) {
					e.printStackTrace();
				} catch (ParseException e) {
					e.printStackTrace();
				}
			} else {
				commission.setAccessEndDateInd("Y");
				setPropertyValue(commissionData, "dartTerminDate", accEndDate, lineNbr, values.getLatest1BasedColumn());
			}

			usrArea1 = values.getNextValue();
			if (agreementRecord != null && usrArea1.equals("*")) {
				commission.setUserArea1Ind("N");
				setPropertyValue(commissionData, "userArea1",
						agreementRecord.getAgentCommissionAgentCommissionData().getUserArea1(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setUserArea1Ind("Y");
				setPropertyValue(commissionData, "userArea1", usrArea1, lineNbr, values.getLatest1BasedColumn());
			}

			usrArea2 = values.getNextValue();
			if (agreementRecord != null && usrArea2.equals("*")) {
				commission.setUserArea2Ind("N");
				setPropertyValue(commissionData, "userArea2",
						agreementRecord.getAgentCommissionAgentCommissionData().getUserArea2(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setUserArea2Ind("Y");
				setPropertyValue(commissionData, "userArea2", usrArea2, lineNbr, values.getLatest1BasedColumn());
			}

			houseAcc = values.getNextValue();
			if (agreementRecord != null && houseAcc.equals("*")) {
				commission.setHouseAcctInd("N");
				setPropertyValue(commissionData, "houseAccount",
						agreementRecord.getAgentCommissionAgentCommissionData().getHouseAccount(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setHouseAcctInd("Y");
				setPropertyValue(commissionData, "houseAccount", houseAcc, lineNbr, values.getLatest1BasedColumn());
			}

			ficInd = values.getNextValue();
			if (agreementRecord != null && ficInd.equals("*")) {
				commission.setAmiFicaInd("N");
				setPropertyValue(commissionData, "ficaInd",
						agreementRecord.getAgentCommissionAgentCommissionData().getFicaInd(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setAmiFicaInd("Y");
				setPropertyValue(commissionData, "ficaInd", ficInd, lineNbr, values.getLatest1BasedColumn());
			}

			posType = values.getNextValue();
			if (agreementRecord != null && posType.equals("*")) {
				commission.setAmiPositionTypeInd("N");
				setPropertyValue(commissionData, "positionTypeInd", agreementRecord.getAmiPositionTypeInd(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setAmiPositionTypeInd("Y");
				setPropertyValue(commissionData, "positionTypeInd", posType, lineNbr, values.getLatest1BasedColumn());
			}

			brokerDealerNumb = values.getNextValue();
			if (agreementRecord != null && brokerDealerNumb.equals("*")) {
				commission.setBrokerDealerNumInd("N");
				setPropertyValue(commissionData, "brokerDealerNum",
						agreementRecord.getAgentCommissionAgentCommissionData().getBrokerDealerNum(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setBrokerDealerNumInd("Y");
				setPropertyValue(commissionData, "brokerDealerNum", brokerDealerNumb, lineNbr,
						values.getLatest1BasedColumn());
			}

			bdBranch = values.getNextValue();
			if (agreementRecord != null && bdBranch.equals("*")) {
				commission.setBdBranchNumInd("N");
				setPropertyValue(commissionData, "bdBranchNum",
						agreementRecord.getAgentCommissionAgentCommissionData().getBdBranchNum(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setBdBranchNumInd("Y");
				setPropertyValue(commissionData, "bdBranchNum", bdBranch, lineNbr, values.getLatest1BasedColumn());
			}

			otherBd = values.getNextValue();
			if (agreementRecord != null && otherBd.equals("*")) {
				commission.setOtherBdCodeInd("N");
				setPropertyValue(commissionData, "otherBdCode",
						agreementRecord.getAgentCommissionAgentCommissionData().getOtherBdCode(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setOtherBdCodeInd("Y");
				setPropertyValue(commissionData, "otherBdCode", otherBd, lineNbr, values.getLatest1BasedColumn());
			}

			osjAmiInd = values.getNextValue();
			if (agreementRecord != null && osjAmiInd.equals("*")) {
				commission.setAmiOsjInd("N");
				setPropertyValue(commissionData, "osjInd",
						agreementRecord.getAgentCommissionAgentCommissionData().getOsjInd(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setAmiOsjInd("Y");
				setPropertyValue(commissionData, "osjInd", osjAmiInd, lineNbr, values.getLatest1BasedColumn());
			}

			skipCal = values.getNextValue();
			if (agreementRecord != null && skipCal.equals("*")) {
				commission.setAmiSkipCalcInd("N");
				setPropertyValue(commissionData, "skipCalculationsInd",
						agreementRecord.getAgentCommissionAgentCommissionData().getSkipCalculationsInd(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setAmiSkipCalcInd("Y");
				setPropertyValue(commissionData, "skipCalculationsInd", skipCal, lineNbr,
						values.getLatest1BasedColumn());
			}

			replace = values.getNextValue();
			if (agreementRecord != null && replace.equals("*")) {
				commission.setAmiReplaceInd("N");
				setPropertyValue(commission, "replaceInd", agreementRecord.getReplaceInd(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setAmiReplaceInd("Y");
				setPropertyValue(commission, "replaceInd", replace, lineNbr, values.getLatest1BasedColumn());
			}

			termDate = values.getNextValue();
			if (agreementRecord != null && termDate.equals("*")) {
				commission.setTermDateInd("N");
				if (agreementRecord.getAgentCommissionAgentCommissionData().getTerminationDate() == null) {
					try {
						commissionData.setTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
					} catch (ParseException e) {
						e.printStackTrace();
					}
				} else
					setPropertyValue(commissionData, "terminationDate",
							agreementRecord.getAgentCommissionAgentCommissionData().getTerminationDate().toString(),
							lineNbr, values.getLatest1BasedColumn());
			} else {
				commission.setTermDateInd("Y");
				setPropertyValue(commissionData, "terminationDate", termDate, lineNbr, values.getLatest1BasedColumn());
			}

			termReason = values.getNextValue();
			if (agreementRecord != null && termReason.equals("*")) {
				commission.setTermReasonInd("N");
				setPropertyValue(commissionData, "terminationReason",
						agreementRecord.getAgentCommissionAgentCommissionData().getTerminationReason(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setTermReasonInd("Y");
				setPropertyValue(commissionData, "terminationReason", termReason, lineNbr,
						values.getLatest1BasedColumn());
			}

			agtTermStatus = values.getNextValue();
			if (agreementRecord != null && agtTermStatus.equals("*")) {
				commission.setAgentTermStatusInd("N");
				setPropertyValue(commissionData, "agentTermStatus",
						agreementRecord.getAgentCommissionAgentCommissionData().getAgentTermStatus(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setAgentTermStatusInd("Y");
				setPropertyValue(commissionData, "agentTermStatus", agtTermStatus, lineNbr,
						values.getLatest1BasedColumn());
			}

			newTerm = values.getNextValue();
			if (agreementRecord != null && newTerm.equals("*")) {
				commission.setNewTermDateInd("N");
				if (agreementRecord.getNewTerminationDate() == null) {
					try {
						commission.setNewTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
					} catch (ParseException e) {
						e.printStackTrace();
					}

				} else
					setPropertyValue(commission, "newTerminationDate",
							agreementRecord.getNewTerminationDate().toString(), lineNbr,
							values.getLatest1BasedColumn());
			} else {
				commission.setNewTermDateInd("Y");
				setPropertyValue(commission, "newTerminationDate", newTerm, lineNbr, values.getLatest1BasedColumn());
			}

			reversionTo = values.getNextValue();
			if (agreementRecord != null && reversionTo.equals("*")) {
				commission.setReversionToInd("N");
				setPropertyValue(commissionData, "reversionCode",
						agreementRecord.getAgentCommissionAgentCommissionData().getReversionCode(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setReversionToInd("Y");
				setPropertyValue(commissionData, "reversionCode", reversionTo, lineNbr, values.getLatest1BasedColumn());
			}

			revertLvl = values.getNextValue();
			if (agreementRecord != null && revertLvl.equals("*")) {
				commission.setRevertLevelInd("N");
				setPropertyValue(commissionData, "revertLevel",
						agreementRecord.getAgentCommissionAgentCommissionData().getRevertLevel().toString(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setRevertLevelInd("Y");
				setPropertyValue(commissionData, "revertLevel", revertLvl, lineNbr, values.getLatest1BasedColumn());
			}

			revertAgtId = values.getNextValue();
			if (agreementRecord != null && revertAgtId.equals("*")) {
				commission.setRevertAgtIdInd("N");
				setPropertyValue(commissionData, "revertAgentId",
						agreementRecord.getAgentCommissionAgentCommissionData().getRevertAgentId(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setRevertAgtIdInd("Y");
				setPropertyValue(commissionData, "revertAgentId", revertAgtId, lineNbr, values.getLatest1BasedColumn());
			}

			revertAgtPro = values.getNextValue();
			if (agreementRecord != null && revertAgtPro.equals("*")) {
				commission.setRevertAgtProfileInd("N");
				setPropertyValue(commissionData, "revertAgentPro",
						agreementRecord.getAgentCommissionAgentCommissionData().getRevertAgentPro(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setRevertAgtProfileInd("Y");
				setPropertyValue(commissionData, "revertAgentPro", revertAgtPro, lineNbr,
						values.getLatest1BasedColumn());
			}

			setPropertyValue(commissionData, "roleType", values.getNextValue(), lineNbr,
					values.getLatest1BasedColumn());
			
			payAtAcrLevel = values.getNextValue();
			if (agreementRecord != null && payAtAcrLevel.equals("*")) {
				commission.setAmiPayAtAcrLevelInd("N");
				setPropertyValue(commission, "payAtAcrLevel", agreementRecord.getPayAtAcrLevel(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setAmiPayAtAcrLevelInd("Y");
				setPropertyValue(commission, "payAtAcrLevel", payAtAcrLevel, lineNbr, values.getLatest1BasedColumn());
			}
			
			paymentMethod = values.getNextValue();
			if (agreementRecord != null && paymentMethod.equals("*")) {
				commission.setAmiPaymentMethodInd("N");
				setPropertyValue(commission, "paymentMethod", agreementRecord.getPaymentMethod(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				commission.setAmiPaymentMethodInd("Y");
				setPropertyValue(commission, "paymentMethod", paymentMethod, lineNbr, values.getLatest1BasedColumn());
			}
		} catch (CopyObjectException e) {
			e.printStackTrace();
		}
	}
	
	protected void validate() {
		if (commissionData.getNetCommissionInd().equalsIgnoreCase("Y")) {
			if (commissionData.getNetCommEligibilityDate() == null) {
				indicateFailure(messages.getString("C479"));
			}
		}

		if (commissionData.getDartEffectiveDate() == null) {
			if (commissionData.getDartTerminDate() != null) {
				indicateFailure(messages.getString("acc_term_dte_entered"));
			}
		}
		
		if (commissionData.getNetCommissionInd().equalsIgnoreCase("Y")) {
			if (commissionData.getNetCommEligibilityDate() != null && commissionData.getEffectiveDate() != null) {
				if (commissionData.getNetCommEligibilityDate().before(commissionData.getEffectiveDate())) {
					indicateFailure(messages.getString("net_comm_dte_lt_eff_dte"));
				}
			}
		}

		if (!commission.getPayAtAcrLevel().isEmpty())
			checkAllowableValue("PaymentAtACRLevel?IND", "payAtAcrLevel", commission.getPayAtAcrLevel());

		if (!commission.getPaymentMethod().isEmpty())
			checkAllowableValue("ACRPaymentMethod", "paymentMethod", commission.getPaymentMethod());

		if (commission.getPayAtAcrLevel().equalsIgnoreCase("N") || commission.getPayAtAcrLevel().isEmpty()) {
			if (!commission.getPaymentMethod().isEmpty()) {
				indicateFailure(messages.getString("pay_method_to_be_blank"));
			}
		} else if (commission.getPayAtAcrLevel().equalsIgnoreCase("Y")) {
			if (commission.getPaymentMethod().isEmpty()) {
				indicateFailure(messages.getString("pay_method_cant_be_blank"));
			}
		}
		
		if (commission.getPayAtAcrLevel().equalsIgnoreCase("Y") && commission.getPaymentMethod().trim().equalsIgnoreCase("D")) {
			AprpfModel model = (AprpfModel) getBean("aprpfModel");
			model.setCompanyCode(commission.getCompanyCode());
			model.setAgentId(DAOUtils.getJustifiedString(commission.getAgentId().trim().toUpperCase(), 10));
			List<AprpfModel> aprpf = null;
			try {
				aprpf = getAgreementInquiryMaintenanceService().inquirePaymentMethodFromAPRPF(model, getUserContext());

				if (aprpf.size() > 0) {
					for (int i = 0; i < aprpf.size(); i++) {
						if (aprpf.get(i).getPaymentMethod().equalsIgnoreCase("D")) {
							indicateFailure(messages.getString("payment_method_dtcc"));
							break;
						}
					}
				}
			} catch (BusinessException e) {
				indicateFailure(e.getMessage());
			}
			
			
			AgtecmModel agtecmModel = (AgtecmModel) getBean("agtecmModel");
			agtecmModel.setAgentId(DAOUtils.getJustifiedString(commission.getAgentId().trim().toUpperCase(), 10));
			agtecmModel.setCompanyCode(commission.getCompanyCode());
			//agtecmModel.setClearingHouseName("NSCC");
			
			try {
				List<AgtecmModel> tpIdList = ((ProducerPayInformationService) getService(
						"producerPayInformationService")).checkAgtecm(getUserContext(), agtecmModel);
				if (tpIdList.size() == 0) {
					indicateFailure(messages.getString("valid_trading_part"));
				} else {
					boolean tpExist = false;
					for (int i = 0; i < tpIdList.size(); i++) {
						
						if (!tpIdList.get(i).getClearingHouseName().equalsIgnoreCase("NSCC")) {
							if (tpIdList.size() == 1) {
								tpExist = true;
								break;
							} else {
								tpExist = true;
							}
						} else if (tpIdList.get(i).getClearingHouseName().equalsIgnoreCase("NSCC")) {
							
							if (!tpIdList.get(i).getStartDate().before(new Date())) {
								tpExist = true;
								break;
							}
							if (!tpIdList.get(i).getEndDate().after(new Date())) {
								tpExist = true;
								break;
							}
						}

					}
					if (tpExist)
						indicateFailure(messages.getString("valid_trading_part"));

				}
			} catch (BusinessException e) {
				indicateFailure(e.getMessage());
			}
		}
	}

	/**
	 * Build parent entity key corresponding to this entity.
	 */
	@Override
	protected void buildBusinessKey()
	{
		String companyCode = commission.getCompanyCode();
		String agentId = commission.getAgentId();
		String profile = commission.getAgentProfile();
		Date termDate = commission.getAgentCommissionAgentCommissionData().getTerminationDate();

		CsvAgentCommissionKey key = new CsvAgentCommissionKey(companyCode, agentId, profile, termDate);
		parentEntityKey = key;
	}
	
	@Override
	protected void buildCustomDefaultValues()
		throws BusinessObjectException
	{
		commission.getAgentCommissionAgentCommissionData().setTemplateInd("N");
	}
	
	@Override
	public CopyObject getCopyObject()
	{
		return commission;
	}
	
	@Override
	public Class<? extends CopyObject> getCopyObjectClass()
	{
		return AgentCommissionCopyObject.class;
	}


	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType()
	{
		return ACRCHG;
	}
	
	@Override
	public BatchInputItem getImportInputItem()
	{
		return new BatchInputItem("E0302", getCopyObject(),getTrxType());
	}
	
	@Override
	public String toString() {
		if (commission != null)
			return commission.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}

	public AgreementInquiryMaintenanceService getAgreementInquiryMaintenanceService() {
		return (AgreementInquiryMaintenanceService) getService("agreementInquiryMaintenanceService");
	}
}
