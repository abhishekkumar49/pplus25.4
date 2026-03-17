package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.APRCHG;

import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AgtecmModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ProducerAddService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAllocationArea;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;
import com.csc.fsg.life.pplus.producer.copyobject.AgentPersonalAllocationAreaCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgentPersonalCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgentPersonalPayInformationCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;
import com.csc.fsg.life.webapp.csvimport.entitykey.CsvAgentPersonalKey;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1312, PPLUSDEV-16873 */

public class CsvAgentPersonalChange
	extends CsvAgentPersonal
{
	
	private static final long serialVersionUID = 6159300059998875051L;
	private transient AgentPersonalCopyObject personal = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.producer.ProducerAddCustom");
	private static final ResourceBundle messages1 = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.producer.ProducerInqChgDelCustom");
	private static final ResourceBundle sqlErrorUtil = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.common.SQLErrorMessages");
	boolean isEftPayment;
	boolean isEftInd;
	boolean isAccountEntered;
	boolean isRoutingEntered;
	private AgentPersonal agentPersonal = null;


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
	 * 
	 * 
	 */
	public CsvAgentPersonalChange(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(userContext, beanFactory, headers, inputLine, lineNbr);
		logParseActivity(APRCHG, lineNbr);
		setTrxType(ServiceManagerInput.EVENT_MODE_UPDATE);
		if (isComment())
			return;

		try
		{
			buildBusinessTransaction(userContext, beanFactory, lineNbr);
		}
		catch (BusinessException e)
		{
			e.printStackTrace();
		}
		catch (ParseException e) {
			e.printStackTrace();
		}
	}

	@Override
	protected void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
			throws BusinessObjectException, ParseException {
		personal = (AgentPersonalCopyObject) beanFactory.getManagedBean("agentPersonal");
		personal.init(userContext);
		personal.setLastChangeOperator(userContext.getUserId8());
		personal.setLastChangeDate(new Date());
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);
		setPropertyValue(personal, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		try {
			getAgentPersonalInfo(personal.getCompanyCode(), personal.getAgentId());
		} catch (ServiceManagerException e) {
			e.printStackTrace();
		} catch (BusinessException e) {
			indicateFailure(e.getMessage());
			return;
		}
		setNonKeyFields(values, lineNbr);

	}

	@SuppressWarnings("unused")
	private void setNonKeyFields(ValueTracker values, int lineNbr) throws CopyObjectException, ParseException{
		try {
			String agtStatus = null;
			String taxNo = null;
			String taxSuffx = null;
			String effectiveDte = null;
			String sexCode = null;
			String payNameCode = null;
			String prodType = null;
			String npnNo = null;
			String brkDealerId = null;
			String crdNo = null;
			String nmePrefix = null;
			String fstName = null;
			String middleNme = null;
			String lstName = null;
			String nmeSuffix = null;
			String corpName = null;
			String agncyNo = null;
			String regionCde = null;
			String birthdte = null;
			String addr1 = null;
			String addr2 = null;
			String addr3 = null;
			String addr4 = null;
			String cityCd = null;
			String stateCd = null;
			String zipPrfx = null;
			String zipSuffx = null;
			String countryCd = null;
			String freqCode = null;
			String payMethod = null;
			String statMethod = null;
			String transRoutNo = null;
			String accNo = null;
			String maxAdvBal = null;
			String advIntCode = null;
			String netCommInd = null;
			String netCommDate = null;
			String protCommLimit = null;
			String minCheckOr = null;
			String holdCd = null;
			String employInd = null;
			String eoPolicyNo = null;
			String eoStartDate = null;
			String eoEndDte = null;
			String usrArea1 = null;
			String usrArea2 = null;
			String inactiveBeginDte = null;
			String inactiveEndDte = null;
			String inactiveReasonCd = null;
			String terminationDte = null;
			String termReason = null;
			String payCount = null;
			String nickName = null;
			String spouseName = null;
			String podEligibility = null;
			String podExclsion = null;
			String eftStatus = null;
			String dbtMgmtGrpNo = null;
			String excludeDebt = null;

			agtStatus = values.getNextValue();
			if (agentPersonal != null && agtStatus.equals("*")) {
				personal.setAgentStatusInd("N");
				personal.setAgentStatus(agentPersonal.getAgentStatus());
			} else {
				personal.setAgentStatusInd("Y");
				setPropertyValue(personal, "agentStatus", agtStatus, lineNbr, values.getLatest1BasedColumn());
			}

			taxNo = values.getNextValue();
			personal.setTaxNumberInd("N");
			personal.setTaxNumber(agentPersonal.getTaxNumber());

			taxSuffx = values.getNextValue();
			personal.setTaxSuffixInd("N");
			personal.setTaxSuffix(agentPersonal.getTaxSuffix());

			effectiveDte = values.getNextValue();
			personal.setEffectiveDateInd("N");
			personal.setEffectiveDate(agentPersonal.getEffectiveDate());
			
			sexCode = values.getNextValue();
			personal.setGenderCodeInd("N");
			personal.setSexCode(agentPersonal.getSexCode());

			payNameCode = values.getNextValue();
			personal.setPayNameCodeInd("N");
			personal.setMprPayNameCode(agentPersonal.getMprPayNameCode());
			

			prodType = values.getNextValue();
			if (agentPersonal != null && prodType.equals("*")) {
				personal.setProducerTypeInd("N");
				personal.setAgentType(agentPersonal.getAgentType());
			} else {
				personal.setProducerTypeInd("Y");
				setPropertyValue(personal, "agentType", prodType, lineNbr, values.getLatest1BasedColumn());
			}

			npnNo = values.getNextValue();
			personal.setNpnNumberInd("N");
			personal.setNationalProdNo(agentPersonal.getNationalProdNo());
			

			brkDealerId = values.getNextValue();
			personal.setBrkDealerIdInd("N");
			personal.setOverCtrNumber(agentPersonal.getOverCtrNumber());

			crdNo = values.getNextValue();
			if (agentPersonal != null && crdNo.equals("*")) {
				personal.setCrdNumInd("N");
				personal.setCrdNumber(agentPersonal.getCrdNumber());
			} else {
				personal.setCrdNumInd("Y");
				setPropertyValue(personal, "crdNumber", crdNo, lineNbr, values.getLatest1BasedColumn());
			}
			
			nmePrefix = values.getNextValue();
			personal.setNamePrefixInd("N");
			personal.setNamePrefix(agentPersonal.getNamePrefix());

			fstName = values.getNextValue();
			personal.setFirstNameInd("N");
			personal.setFirstName(agentPersonal.getFirstName());

			middleNme = values.getNextValue();
			personal.setMiddleNameInd("N");
			personal.setMiddleName(agentPersonal.getMiddleName());

			lstName = values.getNextValue();
			personal.setLastNameInd("N");
			personal.setLastName(agentPersonal.getLastName());
			
			nmeSuffix = values.getNextValue();
			personal.setNameSuffixInd("N");
			personal.setNameSuffix(agentPersonal.getNameSuffix());
			
			corpName = values.getNextValue();
			personal.setCorpNameInd("N");
			personal.setCorporateName(agentPersonal.getCorporateName());

			agncyNo = values.getNextValue();
			if (agentPersonal != null && agncyNo.equals("*")) {
				personal.setAgencyNumberInd("N");
				personal.setAgencyNumber(agentPersonal.getAgencyNumber());
			} else {
				personal.setAgencyNumberInd("Y");
				setPropertyValue(personal, "agencyNumber", agncyNo, lineNbr, values.getLatest1BasedColumn());
			}

			regionCde = values.getNextValue();
			if (agentPersonal != null && regionCde.equals("*")) {
				personal.setRegionCodeInd("N");
				personal.setRegionCode(agentPersonal.getRegionCode());
			} else {
				personal.setRegionCodeInd("Y");
				setPropertyValue(personal, "regionCode", regionCde, lineNbr, values.getLatest1BasedColumn());
			}

			birthdte = values.getNextValue();
			personal.setBirthDateInd("N");
			personal.setBirthDate(agentPersonal.getBirthDate());

			addr1 = values.getNextValue();
			personal.setAddressLine1Ind("N");
			personal.setAddressLine1(agentPersonal.getAddressLine1());

			addr2 = values.getNextValue();
			personal.setAddressLine2Ind("N");
			personal.setAddressLine2(agentPersonal.getAddressLine2());

			addr3 = values.getNextValue();
			personal.setAddressLine3(agentPersonal.getAddressLine3());
			personal.setAddressLine3Ind("N");
			
			addr4 = values.getNextValue();
			personal.setAddressLine4(agentPersonal.getAddressLine4());
			personal.setAddressLine4Ind("N");
			
			cityCd = values.getNextValue();
			personal.setCityCodeInd("N");
			personal.setCityCode(agentPersonal.getCityCode());
			
			stateCd = values.getNextValue();
			personal.setStateCodeInd("N");
			personal.setStateCode(agentPersonal.getStateCode());
			
			zipPrfx = values.getNextValue();
			personal.setZipPrefixInd("N");
			personal.setZipPrefix(agentPersonal.getZipPrefix());
			
			zipSuffx = values.getNextValue();
			personal.setZipSuffixInd("N");
			personal.setZipSuffix(agentPersonal.getZipSuffix());

			countryCd = values.getNextValue();
			personal.setCountryCodeInd("N");
			personal.setCountryCode(agentPersonal.getCountryCode());
			
			AgentPersonalPayInformationCopyObject payInfo = (AgentPersonalPayInformationCopyObject) personal
					.createAgentPersonalPayInformation();
			personal.getAgentPersonalPayInformation().add(payInfo);
			freqCode = values.getNextValue();
			personal.setFrequencyCodeInd("N");
			payInfo.setFrequencyCode(agentPersonal.getAgentPersonalPayInformation().get(0).getFrequencyCode());
			
			payMethod = values.getNextValue();
			personal.setPaymentMethodInd("N");
			payInfo.setPaymentMethod(agentPersonal.getAgentPersonalPayInformation().get(0).getPaymentMethod());

			statMethod = values.getNextValue();
			personal.setStatementMethodInd("N");
			payInfo.setStatementMethod(agentPersonal.getAgentPersonalPayInformation().get(0).getStatementMethod());

			AgentPersonalAllocationAreaCopyObject defaultPayInformation = (AgentPersonalAllocationAreaCopyObject) personal
					.createAgentPersonalAllocationArea();
			if (payInfo.getPaymentMethod() != null && payInfo.getPaymentMethod().equalsIgnoreCase("E")) {
				personal.getAgentPersonalAllocationArea().add(defaultPayInformation);
				defaultPayInformation.setEftPriorityNumber(10L);
				defaultPayInformation.setAllocationType("D");
				defaultPayInformation.setAllocationAmount(0.00);
			}

			transRoutNo = values.getNextValue();
			personal.setTransRouteNumInd("N");
			if (agentPersonal.getAgentPersonalAllocationArea() != null && agentPersonal.getAgentPersonalAllocationArea().size() > 0) {
				if (agentPersonal.getAgentPersonalAllocationArea().get(0).getTransRouteNum() != null
						&& !agentPersonal.getAgentPersonalAllocationArea().get(0).getTransRouteNum().trim().equals(""))
					defaultPayInformation
							.setTransRouteNum(agentPersonal.getAgentPersonalAllocationArea().get(0).getTransRouteNum());
				else
					defaultPayInformation.setTransRouteNum("0");

			}
			
			accNo = values.getNextValue();
			personal.setAccountNumInd("N");
			if (agentPersonal.getAgentPersonalAllocationArea() != null && agentPersonal.getAgentPersonalAllocationArea().size() > 0) {
				defaultPayInformation
						.setAccountNum(agentPersonal.getAgentPersonalAllocationArea().get(0).getAccountNum());
			}			
			
			maxAdvBal = values.getNextValue();
			if (agentPersonal != null && maxAdvBal.equals("*")) {
				personal.setMaxAdvBalInd("N");
				personal.setMaximumAdvanceBalance(agentPersonal.getMaximumAdvanceBalance());
			} else {
				personal.setMaxAdvBalInd("Y");
				setPropertyValue(personal, "maximumAdvanceBalance", maxAdvBal, lineNbr, values.getLatest1BasedColumn());
			}

			advIntCode = values.getNextValue();
			if (agentPersonal != null && advIntCode.equals("*")) {
				personal.setAdvIntRateInd("N");
				personal.setAdvanceInterestRateCode(agentPersonal.getAdvanceInterestRateCode());
			} else {
				personal.setAdvIntRateInd("Y");
				setPropertyValue(personal, "advanceInterestRateCode", advIntCode, lineNbr,
						values.getLatest1BasedColumn());
			}

			netCommInd = values.getNextValue();
			if (agentPersonal != null && netCommInd.equals("*")) {
				personal.setNetCommIndInd("N");
				personal.setNetCommissionInd(agentPersonal.getNetCommissionInd());
			} else {
				personal.setNetCommIndInd("Y");
				setPropertyValue(personal, "netCommissionInd", netCommInd, lineNbr, values.getLatest1BasedColumn());
			}

			netCommDate = values.getNextValue();
			if (agentPersonal != null && netCommDate.equals("*")) {
				personal.setNetCommEligDateInd("N");
				personal.setNetCommEligibilityDate(agentPersonal.getNetCommEligibilityDate());
			} else {
				personal.setNetCommEligDateInd("Y");
				setPropertyValue(personal, "netCommEligibilityDate", netCommDate, lineNbr,
						values.getLatest1BasedColumn());
			}

			protCommLimit = values.getNextValue();
			if (agentPersonal != null && protCommLimit.equals("*")) {
				personal.setProtCommLimitInd("N");
				personal.setProtectedCommissionLimit(agentPersonal.getProtectedCommissionLimit());
			} else {
				personal.setProtCommLimitInd("Y");
				setPropertyValue(personal, "protectedCommissionLimit", protCommLimit, lineNbr,
						values.getLatest1BasedColumn());
			}

			minCheckOr = values.getNextValue();
			if (agentPersonal != null && minCheckOr.equals("*")) {
				personal.setMinCheckOrInd("N");
				personal.setMinCheckOverride(agentPersonal.getMinCheckOverride());
			} else {
				personal.setMinCheckOrInd("Y");
				setPropertyValue(personal, "minCheckOverride", minCheckOr, lineNbr, values.getLatest1BasedColumn());
			}

			holdCd = values.getNextValue();
			if (agentPersonal != null && holdCd.equals("*")) {
				personal.setHoldCodeInd("N");
				personal.setHoldCode(agentPersonal.getHoldCode());
			} else {
				personal.setHoldCodeInd("Y");
				setPropertyValue(personal, "holdCode", holdCd, lineNbr, values.getLatest1BasedColumn());
			}

			employInd = values.getNextValue();
			if (agentPersonal != null && employInd.equals("*")) {
				personal.setEmployeeIndInd("N");
				personal.setEmployeeInd(agentPersonal.getEmployeeInd());
			} else {
				personal.setEmployeeIndInd("Y");
				setPropertyValue(personal, "employeeInd", employInd, lineNbr, values.getLatest1BasedColumn());
			}

			eoPolicyNo = values.getNextValue();
			if (agentPersonal != null && eoPolicyNo.equals("*")) {
				personal.setEoPolicyInd("N");
				personal.setEoPolicyNumber(agentPersonal.getEoPolicyNumber());
			} else {
				personal.setEoPolicyInd("Y");
				setPropertyValue(personal, "eoPolicyNumber", eoPolicyNo, lineNbr,
						values.getLatest1BasedColumn());
			}

			eoStartDate = values.getNextValue();
			if (agentPersonal != null && eoStartDate.equals("*")) {
				personal.setEoStartDateInd("N");
				personal.setEoEffectiveDate(agentPersonal.getEoEffectiveDate());
			} else {
				personal.setEoStartDateInd("Y");
				setPropertyValue(personal, "eoEffectiveDate", eoStartDate, lineNbr, values.getLatest1BasedColumn());
			}

			eoEndDte = values.getNextValue();
			if (agentPersonal != null && eoEndDte.equals("*")) {
				personal.setEoStopDateInd("N");
				personal.setEoEndDate(agentPersonal.getEoEndDate());
			} else {
				personal.setEoStopDateInd("Y");
				setPropertyValue(personal, "eoEndDate", eoEndDte, lineNbr, values.getLatest1BasedColumn());
			}

			usrArea1 = values.getNextValue();
			if (agentPersonal != null && usrArea1.equals("*")) {
				personal.setUserArea1Ind("N");
				personal.setUserArea1(agentPersonal.getUserArea1());
			} else {
				personal.setUserArea1Ind("Y");
				setPropertyValue(personal, "userArea1", usrArea1, lineNbr, values.getLatest1BasedColumn());
			}

			usrArea2 = values.getNextValue();
			if (agentPersonal != null && usrArea2.equals("*")) {
				personal.setUserArea2Ind("N");
				personal.setUserArea2(agentPersonal.getUserArea2());
			} else {
				personal.setUserArea2Ind("Y");
				setPropertyValue(personal, "userArea2", usrArea2, lineNbr, values.getLatest1BasedColumn());
			}

			inactiveBeginDte = values.getNextValue();
			if (agentPersonal != null && inactiveBeginDte.equals("*")) {
				personal.setInactiveBeginDateInd("N");
				personal.setInactiveBeginDate(agentPersonal.getInactiveBeginDate());
			} else {
				personal.setInactiveBeginDateInd("Y");
				setPropertyValue(personal, "inactiveBeginDate", inactiveBeginDte, lineNbr,
						values.getLatest1BasedColumn());
			}

			inactiveEndDte = values.getNextValue();
			if (agentPersonal != null && inactiveEndDte.equals("*")) {
				personal.setInactiveEndDateInd("N");
				personal.setInactiveEndDate(agentPersonal.getInactiveBeginDate());
			} else {
				personal.setInactiveEndDateInd("Y");
				setPropertyValue(personal, "inactiveEndDate", inactiveEndDte, lineNbr, values.getLatest1BasedColumn());
			}

			inactiveReasonCd = values.getNextValue();
			if (agentPersonal != null && inactiveReasonCd.equals("*")) {
				personal.setInactiveReasonCodeInd("N");
				personal.setInactiveReasonCode(agentPersonal.getInactiveReasonCode());
			} else {
				personal.setInactiveReasonCodeInd("Y");
				setPropertyValue(personal, "inactiveReasonCode", inactiveReasonCd, lineNbr,
						values.getLatest1BasedColumn());
			}

			terminationDte = values.getNextValue();
			if (agentPersonal != null && terminationDte.equals("*")) {
				personal.setTermDateInd("N");
				personal.setTerminationDate(agentPersonal.getTerminationDate());
				
			} else if (terminationDte != null && terminationDte.trim().equalsIgnoreCase("")) {
				personal.setTermDateInd("Y");
				try {
					personal.setTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				} catch (ParseException e) {
					e.printStackTrace();
				}
			} else if (terminationDte != null && !terminationDte.trim().equalsIgnoreCase("")) {
				personal.setTermDateInd("Y");
				setPropertyValue(personal, "terminationDate", terminationDte, lineNbr, values.getLatest1BasedColumn());
			}

			termReason = values.getNextValue();
			if (agentPersonal != null && termReason.equals("*")) {
				personal.setTermReasonCodeInd("N");
				personal.setTerminationReasonCode(agentPersonal.getTerminationReasonCode());
			} else {
				personal.setTermReasonCodeInd("Y");
				setPropertyValue(personal, "terminationReasonCode", termReason, lineNbr,
						values.getLatest1BasedColumn());
			}

			payCount = values.getNextValue();
			personal.setPayAccountInd("N");
			if (agentPersonal.getAgentPersonalAllocationArea() != null
					&& agentPersonal.getAgentPersonalAllocationArea().size() > 0) {
				defaultPayInformation
						.setEftAccountType(agentPersonal.getAgentPersonalAllocationArea().get(0).getEftAccountType());
			}
			// setPropertyValue(defaultPayInformation, "eftAccountType",
			// values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

			nickName = values.getNextValue();
			personal.setNickNameInd("N");
			personal.setMprNickName(agentPersonal.getMprNickName());
			// setPropertyValue(personal, "mprNickName", values.getNextValue(),
			// lineNbr, values.getLatest1BasedColumn());

			spouseName = values.getNextValue();
			personal.setSpouseNameInd("N");
			personal.setMprSpouseName(agentPersonal.getMprSpouseName());
			// setPropertyValue(personal, "mprSpouseName",
			// values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			podEligibility = values.getNextValue();
			personal.setPodEligibilityInd("N");
			personal.setMprPodEligibility(agentPersonal.getMprPodEligibility());

			podExclsion = values.getNextValue();
			if (agentPersonal != null && podExclsion.equals("*")) {
				personal.setPodExclusionInd("N");
				personal.setPodExclusion(agentPersonal.getPodExclusion());
			} else {
				personal.setPodExclusionInd("Y");
				setPropertyValue(personal, "podExclusion", podExclsion, lineNbr, values.getLatest1BasedColumn());
			}

			eftStatus = values.getNextValue();
			personal.setEftStatusInd("N");
			if (agentPersonal.getAgentPersonalAllocationArea() != null
					&& agentPersonal.getAgentPersonalAllocationArea().size() > 0) {
				defaultPayInformation
						.setEftStatus(agentPersonal.getAgentPersonalAllocationArea().get(0).getEftStatus());
			}
			
			dbtMgmtGrpNo = values.getNextValue();
			personal.setDebtMgmtGroupNumInd("N");
			personal.setDebtMgmtGroupNum(agentPersonal.getDebtMgmtGroupNum());

			excludeDebt = values.getNextValue();
			personal.setExcludeFromDebtMgmtInd("N");
			if (agentPersonal.getDebtMgmtGroupInd() != null
					&& !agentPersonal.getDebtMgmtGroupInd().equalsIgnoreCase("")) {
				personal.setDebtMgmtGroupInd(agentPersonal.getDebtMgmtGroupInd());
			} else {
				personal.setDebtMgmtGroupInd("N");
			}

			if (sexCode.equalsIgnoreCase("C"))
				personal.setPayNameCode("C");
			else
				personal.setPayNameCode("I");
			personal.setPayAddrCode("1");

			if (personal.getMinCheckOverride() > 0)
				personal.setMinCheckOverrideInd("Y");
			else
				personal.setMinCheckOverrideInd("N");
			
			checkAllRequiredValues(payInfo);
			checkAllRequiredValues(personal);
			validateCorpnameAndLastName();
			validate();
			validateEFT(defaultPayInformation, payInfo);
			tradingParterValidation(personal, payInfo);
			buildBusinessKey();
			
		} catch (CopyObjectException e) {
			e.printStackTrace();
		}
		
	}
	
	private void validateCorpnameAndLastName() {
		
		if(personal.getPayNameCode() != null && 
				personal.getPayNameCode().equalsIgnoreCase("C") &&
				(personal.getLastName() == null || personal.getLastName().isEmpty()) &&
				(personal.getCorporateName() == null || personal.getCorporateName().isEmpty())
				) {
			indicateFailure(messages.getString("corp_name_missing"));
		}else if(personal.getPayNameCode() != null && 
				personal.getPayNameCode().equalsIgnoreCase("C") &&
				(personal.getLastName() != null || !personal.getLastName().isEmpty()) &&
				(personal.getCorporateName() == null || personal.getCorporateName().isEmpty())
				) {
			indicateFailure(messages.getString("corp_name_missing"));
		}else if( (personal.getPayNameCode().equalsIgnoreCase("C") || personal.getPayNameCode().equalsIgnoreCase("I") )
			&& ((personal.getLastName() != null && !personal.getLastName().isEmpty()) && 
			(personal.getCorporateName() != null && !personal.getCorporateName().isEmpty()) )
				){
						
			indicateFailure(messages.getString("pay_name_code_mismatch"));
					}
	}

	public AgentPersonal getAgentPersonalInfo(String companyCode, String agentId)
			throws ServiceManagerException, BusinessException {

		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.init(getUserContext());

		if (companyCode != null && agentId != null) {
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10));
			agentPersonal = (AgentPersonal) ((ProducerTemplateAddInitService) getService(
					"producerTemplateAddInitService")).inquireAgent(buildServiceParam(), inquiryRequest);
		} else {
			agentPersonal = (AgentPersonal) getBean("agentPersonal");
			agentPersonal.init(getUserContext());
		}
		// Set the producer information in the user context.
		((PPlusUserContext) getUserContext()).setCurrentAgentPersonal(agentPersonal);
		return agentPersonal;
	}

	@Override
	protected void validate() {

		isEftPayment = false;
		for (int i = 0; i < personal.getAgentPersonalPayInformation().size(); i++) {
			AgentPersonalPayInformation payInfo = personal.getAgentPersonalPayInformation().get(i);
			if (payInfo.getPaymentMethod() != null)
				if (payInfo.getPaymentMethod().equalsIgnoreCase("E")) {
					isEftPayment = true;
					break;
				}
		}

		if (isEftPayment) {
			AgentPersonalAllocationArea agentPersonalAllocationArea = personal.getAgentPersonalAllocationArea().get(0);
			isEftInd = false;
			isAccountEntered = false;
			isRoutingEntered = false;

			if (agentPersonalAllocationArea.getEftAccountType() != null
					&& agentPersonalAllocationArea.getEftAccountType().trim().length() > 0)
				isEftInd = true;

			if (agentPersonalAllocationArea.getAccountNum() != null
					&& agentPersonalAllocationArea.getAccountNum().trim().length() > 0)
				isAccountEntered = true;

			if (agentPersonalAllocationArea.getTransRouteNum() != null
					&& agentPersonalAllocationArea.getTransRouteNum().trim().length() > 0) {
				if (agentPersonalAllocationArea.getTransRouteNum().length() != 9)
					indicateFailure(messages.getString("invalid_routing_numbers"));
				else if (!agentPersonalAllocationArea.getTransRouteNum().matches("[0-9]+"))
					indicateFailure(messages.getString("invalid_routing_num"));
				else
					isRoutingEntered = true;
			}

			if (!(isEftInd))
				indicateFailure(messages.getString("no_eftInd"));
			if (!(isAccountEntered && isRoutingEntered)) {
				indicateFailure(messages.getString("C112"));
			}

			if (agentPersonalAllocationArea.getEftStatus() == null
					|| agentPersonalAllocationArea.getEftStatus().trim().length() == 0)
				indicateMissingRequiredValue("eftStatus");

		}

		if (personal.getMprPodEligibility() == null || personal.getMprPodEligibility().trim().length() == 0
				|| !(personal.getMprPodEligibility().equals("Y") || personal.getMprPodEligibility().equals("N"))) {
			indicateFailure(messages.getString("invalid_pod_eligibility"));
		}

		if (personal.getDebtMgmtGroupInd() != null)
			checkAllowableValue("ExcludeDebtMgmtGroup", "Exclude from Debt Management Group ",
					personal.getDebtMgmtGroupInd());

		else if (!personal.getDebtMgmtGroupNum().toString().matches("[0-9]+"))
			indicateFailure(messages.getString("invalid_debt_num"));

		if (personal.getNetCommissionInd() == null || personal.getNetCommissionInd().trim().length() == 0) {
			checkAllowableValue("NetCommissionInd", "netCommissionInd", personal.getNetCommissionInd());
		}
		
		if (personal.getInactiveEndDate() != null
				&& personal.getInactiveEndDate().before(personal.getInactiveBeginDate())) {
			indicateFailure(messages1.getString("end_dte_lt_beg_dte"));
		}
	}

	@Override
	protected void validateEFT(AgentPersonalAllocationAreaCopyObject defaultPayInformation,
			AgentPersonalPayInformationCopyObject payInfo) {
		if (payInfo != null && defaultPayInformation != null && defaultPayInformation.getEftAccountType() != null) {
			if (!payInfo.getPaymentMethod().equalsIgnoreCase("E") && !(defaultPayInformation.getEftStatus() == null
					|| defaultPayInformation.getEftStatus().trim().length() == 0)) {
				indicateFailure(messages.getString("payment_method_check_eft_status_should_be_blank"));
			}
		}
	}

	@Override
	protected void tradingParterValidation(AgentPersonalCopyObject personal,
			AgentPersonalPayInformationCopyObject payInfo) {
		if (payInfo.getPaymentMethod().equalsIgnoreCase("D")) {
			AgtecmModel agtecmModel = (AgtecmModel) getBean("agtecmModel");
			buildAgtecmInput(agtecmModel);
			try {
				List<AgtecmModel> modelList = ((ProducerAddService) getService("producerAddService"))
						.checkAgtecm(getUserContext(), agtecmModel);
				if (modelList.size() == 0) {
					indicateFailure(messages.getString("valid_trading_part"));
				} else {
					if (!modelList.get(0).getStartDate().before(new Date()))
						indicateFailure(messages.getString("valid_trading_part_date"));

					if (!modelList.get(0).getEndDate().after(new Date()))
						indicateFailure(messages.getString("valid_trading_part_date"));
				}
			} catch (DataAccessException e) {
				if (e.getCause() instanceof SQLException) {
					String sqlState = ((SQLException) e.getCause()).getSQLState();
					FacesUtils.addErrorMessage(sqlErrorUtil.getString(sqlState));
					e.printStackTrace();
				} else {
					e.printStackTrace();
				}
			} catch (BusinessException e) {
				e.printStackTrace();
			}
		}
	}

	@Override
	protected void buildAgtecmInput(AgtecmModel agtecmModel) {
		agtecmModel.setAgentId(DAOUtils.getJustifiedString(personal.getAgentId().trim(), 10));
		agtecmModel.setCompanyCode(personal.getCompanyCode());
		agtecmModel.setClearingHouseName("NSCC");
		agtecmModel.setCurrentdate(new Date());
	}

	@Override
	protected void buildBusinessKey() {
		CsvAgentPersonalKey key = new CsvAgentPersonalKey(personal.getCompanyCode(), personal.getAgentId());
		parentEntityKey = key;
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType()
	{
		return APRCHG;
	}

	@Override
	public CopyObject getCopyObject()
	{
		return personal;
	}

	@Override
	public Class<? extends CopyObject> getCopyObjectClass()
	{
		return AgentPersonalCopyObject.class;
	}
	
	@Override
	public BatchInputItem getImportInputItem()
	{
		return new BatchInputItem("E0301", getCopyObject(), getTrxType());
	}
	
	@Override
	protected void buildCustomDefaultValues()
		throws BusinessObjectException
	{
		personal.setTemplateInd("N");
	}

}
