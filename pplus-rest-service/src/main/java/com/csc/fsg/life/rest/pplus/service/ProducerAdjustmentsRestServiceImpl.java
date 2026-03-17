package com.csc.fsg.life.rest.pplus.service;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PendingEventsInq;
import com.csc.fsg.life.pplus.arch.service.PendingEventsService;
import com.csc.fsg.life.pplus.arch.service.ProdBalanceAdjustmentsService;
import com.csc.fsg.life.pplus.arch.service.ProdPreCalcAdjustmentsService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.BalanceAdjustment;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustment;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustmentTransactionData;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.NotFoundException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.PolicyGroupInput;
import com.csc.fsg.life.rest.pplus.model.ProducerBalanceAdjustment;
import com.csc.fsg.life.rest.pplus.model.ProducerBalanceAdjustmentInitData;
import com.csc.fsg.life.rest.pplus.model.ProducerBalanceAdjustmentInput;
import com.csc.fsg.life.rest.pplus.model.ProducerGroup;
import com.csc.fsg.life.rest.pplus.model.ProducerPreCalcAdjustment;
import com.csc.fsg.life.rest.pplus.model.ProducerPreCalcAdjustmentInput;
import com.csc.fsg.life.rest.pplus.response.ProducerBalanceAdjPendingEventResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerBalanceAdjustmentResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerPreCalcAdjustmentPendingEventResponse;
import com.csc.fsg.life.rest.util.RestDateHelper;

/* Modifications : ENH1359 */

@Service
public class ProducerAdjustmentsRestServiceImpl extends PPlusBaseServiceImpl implements ProducerAdjustmentsRestService {

	@Autowired
	CoreService coreService = null;

	@Autowired
	private ProdBalanceAdjustmentsService prodBalanceAdjustmentsService = null;

	@Autowired
	private PendingEventsService pendingEventsService = null;

	List<ProducerBalanceAdjustment> producerBalAdjList = new ArrayList<ProducerBalanceAdjustment>();

	@Autowired
	private ProdPreCalcAdjustmentsService prodPreCalcAdjustmentsService = null;

	List<ProducerPreCalcAdjustment> producerPreCalcList = new ArrayList<ProducerPreCalcAdjustment>();

	@Autowired
	ProducerTemplateAddInitService producerTemplateAddInitService = null;

	@Override
	public ProducerBalanceAdjustmentResponse getProducerBalAdjInitData(RestServiceParam restParam, String companyCode,
			String producerId) throws BusinessException {
		AgentPersonal agentPersonal = (AgentPersonal) getAgentPersonalInfo(restParam, companyCode, producerId);

		ProducerBalanceAdjustmentResponse producerBalAdjResponse = new ProducerBalanceAdjustmentResponse();
		ProducerBalanceAdjustmentInitData producerBalAdjInitRecord = new ProducerBalanceAdjustmentInitData();

		producerBalAdjInitRecord
				.setDeferredAccountBalance(agentPersonal.getAgentPersonalDeferredCommissionArea().getAccountBalance());
		producerBalAdjInitRecord.setDeficitAccount1Balance(agentPersonal.getAccountBalance1());
		producerBalAdjInitRecord.setDeficitAccount2Balance(agentPersonal.getAccountBalance2());
		producerBalAdjInitRecord.setPrimaryAccountBalance(
				agentPersonal.getAgentPersonalPayInformation().get(0).getPrimaryAccountBalance());
		producerBalAdjResponse.setProducerBalanceAdjustmentInitData(producerBalAdjInitRecord);

		return producerBalAdjResponse;
	}

	/**
	 * Get the Producer Information.
	 */
	public AgentPersonal getAgentPersonalInfo(RestServiceParam restParam, String companyCode, String agentId)
			throws ServiceManagerException, BusinessException {

		AgentPersonal agentPersonal = null;
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.init(restParam.getUserContext());

		if (companyCode != null && agentId != null) {
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10));
			agentPersonal = (AgentPersonal) producerTemplateAddInitService.inquireAgent(restParam.getServiceParam(),
					inquiryRequest);
		} else {
			agentPersonal = (AgentPersonal) getBean("agentPersonal");
			agentPersonal.init(restParam.getUserContext());
		}
		return agentPersonal;
	}

	public boolean compareDate(String date) {
		try {
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
			Date dateStart = dateFormat.parse("1900-01-01");
			Date dateEnd = dateFormat.parse("9999-12-31");
			if (date != null) {
				Date enteredDate = dateFormat.parse(date);
				if (enteredDate.after(dateStart) && enteredDate.before(dateEnd))
					return true;
				else
					return false;

			}
		} catch (ParseException e) {
			throw new RestServiceException(new ErrorDetails("Please enter valid Date format", HttpStatus.BAD_REQUEST));
		}
		return false;
	}

	@Override
	public boolean addProducerBalAdjustmentRecord(RestServiceParam restParam,
			ProducerBalanceAdjustmentInput producerBalAdjInput, String companyCode, String producerId)
			throws DataAccessException, BusinessException {
		boolean status = false;
		AgentPersonal agentPersonal = (AgentPersonal) getAgentPersonalInfo(restParam, companyCode, producerId);

		if (agentPersonal == null)
			throw new NotFoundException("Producer not found");
		try {
			if (validateForAddBalAdj(restParam, producerBalAdjInput)) {

				BalanceAdjustment balAdjustment = (BalanceAdjustment) coreService.getBean("balanceAdjustment");
				balAdjustment.setCompanyCode(companyCode);
				balAdjustment.setAgentId(DAOUtils.getJustifiedString(producerId, 10));
				balAdjustment.setActionInd("A");
				balAdjustment.setDecreaseTaxInc("N");
				balAdjustment.setTrxCode("CAJ");
				balAdjustment.setAccountAffected(producerBalAdjInput.getAccountAffected());
				balAdjustment.setAcctgGenerationInd(producerBalAdjInput.getGenerateAccountingEntries());
				balAdjustment.setAdjustmentAmount(producerBalAdjInput.getAmount());
				balAdjustment.setEffectiveDate(RestDateHelper.toDate(producerBalAdjInput.getEventDate()));
				if (!producerBalAdjInput.getCheckNumber().equalsIgnoreCase(""))
					balAdjustment.setCheckNumber(new Long(producerBalAdjInput.getCheckNumber()));
				else
					balAdjustment.setCheckNumber(new Long("00"));
				balAdjustment.setDebitCreditCode(producerBalAdjInput.getDebitCreditCode());
				balAdjustment.setEarningsSourceR(producerBalAdjInput.getEarningsSourceR());
				balAdjustment.setBusinessCodeR(producerBalAdjInput.getBusinessCodeR());
				balAdjustment.setDescription(producerBalAdjInput.getDescriptionOfTransaction());
				balAdjustment.setReasonCode(producerBalAdjInput.getReasonCode());
				balAdjustment.setOffsetAccountNumber(producerBalAdjInput.getGeneralLedgerAccountNumber());
				balAdjustment.setAssigneeTaxNumber(producerBalAdjInput.getAssigneeTaxID());
				if (!producerBalAdjInput.getCheckDate().equalsIgnoreCase(""))
					balAdjustment.setCheckDate(RestDateHelper.toDate(producerBalAdjInput.getCheckDate()));
				else
					balAdjustment.setCheckDate(null);

				restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
				prodBalanceAdjustmentsService.addBalAdj(restParam.getServiceParam(), balAdjustment);
				status = true;
			} else {
				throw new RestServiceException(new ErrorDetails("Invalid Data", HttpStatus.BAD_REQUEST));
			}

		} catch (ParseException e) {
			throw new InternalServerErrorException(e);
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;

	}

	private boolean validateForAddBalAdj(RestServiceParam restParam, ProducerBalanceAdjustmentInput producerBalAdjInput)
			throws BusinessObjectException {
		boolean isValidData = true;

		if (producerBalAdjInput.getAccountAffected() == null
				|| producerBalAdjInput.getAccountAffected().equalsIgnoreCase("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Account Affected ", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), BalanceAdjustment.class, "AccountAffected",
				producerBalAdjInput.getAccountAffected())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Account Affected", HttpStatus.BAD_REQUEST));
		}

		if (producerBalAdjInput.getAmount().equals(new Double(0.0))) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Amount", HttpStatus.BAD_REQUEST));
		}

		if (producerBalAdjInput.getEarningsSourceR() == null
				|| producerBalAdjInput.getEarningsSourceR().equalsIgnoreCase("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Earnings Source ", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), BalanceAdjustment.class, "EarningsSourceR",
				producerBalAdjInput.getEarningsSourceR())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Earnings Source", HttpStatus.BAD_REQUEST));
		}

		if (producerBalAdjInput.getAccountAffected().equals("ASSN")
				&& (producerBalAdjInput.getAssigneeTaxID().trim().equals(""))) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails(
					"Please Enter Assignee Tax Id if Account Affected is Equal to Assignee", HttpStatus.BAD_REQUEST));
		}

		if (producerBalAdjInput.getEventDate().equalsIgnoreCase("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Event Date", HttpStatus.BAD_REQUEST));
		} else if (!compareDate(producerBalAdjInput.getEventDate())) {
			throw new RestServiceException(
					new ErrorDetails("Event Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
		}

		if ((!producerBalAdjInput.getCheckDate().equalsIgnoreCase(""))
				&& producerBalAdjInput.getCheckNumber().equalsIgnoreCase("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Both Check Number and Check Date is Required when Entering the Check Information",
							HttpStatus.BAD_REQUEST));
		}

		if (!producerBalAdjInput.getCheckNumber().equalsIgnoreCase("")
				&& (producerBalAdjInput.getCheckDate().equalsIgnoreCase(""))) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Please Enter a Valid Check date", HttpStatus.BAD_REQUEST));
		}

		if (!producerBalAdjInput.getGenerateAccountingEntries().equalsIgnoreCase("")) {
			if (!(producerBalAdjInput.getGenerateAccountingEntries().equalsIgnoreCase("Y")
					|| producerBalAdjInput.getGenerateAccountingEntries().equalsIgnoreCase("N")
					|| producerBalAdjInput.getGenerateAccountingEntries().trim().equals(""))) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Generate Accounting Ind ", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerBalAdjInput.getGenerateAccountingEntries().equalsIgnoreCase("Y")) {
			if (producerBalAdjInput.getGeneralLedgerAccountNumber().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Please Enter the G/L Account Number", HttpStatus.BAD_REQUEST));
			}
		} else if (!producerBalAdjInput.getGeneralLedgerAccountNumber().equals("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails(
					"The General Ledger Account Number Should not be Entered if Generate Accounting Entries is No",
					HttpStatus.BAD_REQUEST));
		}

		if (!producerBalAdjInput.getEarningsSourceR().equalsIgnoreCase("")
				&& !producerBalAdjInput.getEarningsSourceR().trim().equals("")) {
			int earningsSource = Integer.parseInt(producerBalAdjInput.getEarningsSourceR());
			if (earningsSource >= 11 && earningsSource <= 22
					&& producerBalAdjInput.getBusinessCodeR().trim().equals("")) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails(
						"Please Select a Business Code That This Adjustment Relates To", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerBalAdjInput.getDebitCreditCode() == null || producerBalAdjInput.getDebitCreditCode().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Debit Credit Code", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), BalanceAdjustment.class, "DebitCreditCode",
				producerBalAdjInput.getDebitCreditCode())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Debit Credit Ind", HttpStatus.BAD_REQUEST));
		}

		if (producerBalAdjInput.getReasonCode().equalsIgnoreCase("01")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Reason code cannot be (01) POD for manual entries", HttpStatus.BAD_REQUEST));
		}

		if (!producerBalAdjInput.getCheckDate().equalsIgnoreCase("")) {
			if (!compareDate(producerBalAdjInput.getCheckDate())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Check Date must be between 01/01/1900 and 12/31/9999",
						HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerBalAdjInput.getReasonCode().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), BalanceAdjustment.class, "ReasonCode",
					producerBalAdjInput.getReasonCode())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Reason Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerBalAdjInput.getBusinessCodeR().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), BalanceAdjustment.class, "BusinessCodeR",
					producerBalAdjInput.getBusinessCodeR())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Business Code", HttpStatus.BAD_REQUEST));
			}
		}
		return isValidData;
	}

	public ProducerBalanceAdjPendingEventResponse getProducerBalanceAdjDataFromPendingEvents(RestServiceParam restParam,
			String companyCode, String producerId) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		PendingEventsInq pendingEventsInq = (PendingEventsInq) getBean("pendingEventsInq");
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		BalanceAdjustment balanceAdjustment = (BalanceAdjustment) getBean("balanceAdjustment");
		producerBalAdjList.clear();
		AgentPersonal agentPersonal = (AgentPersonal) getAgentPersonalInfo(restParam, companyCode, producerId);

		inquiryRequest.init(userContext);

		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(producerId, 10));
		inquiryRequest.setSearchCompanyCode(companyCode);
		inquiryRequest.setDcTrx("CAJ");
		pendingEventsInq = (PendingEventsInq) pendingEventsService.inquire(param, inquiryRequest);
		ProducerBalanceAdjPendingEventResponse producerBalanceAdjustmentDtrxResponse = new ProducerBalanceAdjPendingEventResponse();
		if (pendingEventsInq.getPendingEventsInqDcIndexLine().size() > 0) {
			for (int i = 0; i < pendingEventsInq.getPendingEventsInqDcIndexLine().size(); i++) {
				if (pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getDeletedRevisedInd()
						.equalsIgnoreCase("")) {
					inquiryRequest.setRecordType("D");
					inquiryRequest
							.setCompanyCode(pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getCompanyCode());
					inquiryRequest.setAgentId(DAOUtils.getJustifiedString(
							pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getAgentId(), 10));
					inquiryRequest.setDcTrx(pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getTrxCode());
					inquiryRequest.setOrigEffectiveDate(
							pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getEffectiveDate());
					if (pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getDateProcessed() != null) {

						inquiryRequest.setFetchDate(
								pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getDateProcessed());
					}

					if (pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getTimeProcessed() != null) {

						inquiryRequest.setFetchTime(
								pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getTimeProcessed());
					}
					inquiryRequest.setGroupProcessInd(
							pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getGroupProcInd());

					balanceAdjustment = (BalanceAdjustment) pendingEventsService.inquiryTrxArea(param, inquiryRequest);

					if (balanceAdjustment != null) {
						ProducerBalanceAdjustment producerBalAdjCAJRecord = new ProducerBalanceAdjustment();
						producerBalAdjCAJRecord.setCompanyCode(balanceAdjustment.getCompanyCode());
						producerBalAdjCAJRecord.setAgentId(balanceAdjustment.getAgentId());
						producerBalAdjCAJRecord.setAccountAffected(balanceAdjustment.getAccountAffected());
						producerBalAdjCAJRecord.setAmount(balanceAdjustment.getAdjustmentAmount());
						producerBalAdjCAJRecord.setAssigneeTaxID(balanceAdjustment.getAssigneeTaxNumber());
						producerBalAdjCAJRecord.setBusinessCodeR(balanceAdjustment.getBusinessCodeR());
						if (balanceAdjustment.getCheckDate() != null) {
							Date date = balanceAdjustment.getCheckDate();
							SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
							String strDate = formatter.format(date);
							producerBalAdjCAJRecord.setCheckDate(strDate);
						} else
							producerBalAdjCAJRecord.setCheckDate("");
						producerBalAdjCAJRecord.setCheckNumber(balanceAdjustment.getCheckNumber());
						producerBalAdjCAJRecord.setDebitCreditCode(balanceAdjustment.getDebitCreditCode());
						producerBalAdjCAJRecord.setDescriptionOfTransaction(balanceAdjustment.getDescription());
						producerBalAdjCAJRecord.setEarningsSourceR(balanceAdjustment.getEarningsSourceR());
						producerBalAdjCAJRecord.setEventDate(balanceAdjustment.getEffectiveDate());
						producerBalAdjCAJRecord
								.setGeneralLedgerAccountNumber(balanceAdjustment.getOffsetAccountNumber());
						producerBalAdjCAJRecord.setGenerateAccountingEntries(balanceAdjustment.getAcctgGenerationInd());
						producerBalAdjCAJRecord.setReasonCode(balanceAdjustment.getReasonCode());
						producerBalAdjCAJRecord.setDeferredAccountBalance(
								agentPersonal.getAgentPersonalDeferredCommissionArea().getAccountBalance());
						producerBalAdjCAJRecord.setDeficitAccount1Balance(agentPersonal.getAccountBalance1());
						producerBalAdjCAJRecord.setDeficitAccount2Balance(agentPersonal.getAccountBalance2());
						producerBalAdjCAJRecord.setPrimaryAccountBalance(
								agentPersonal.getAgentPersonalPayInformation().get(0).getPrimaryAccountBalance());
						producerBalAdjList.add(producerBalAdjCAJRecord);
					}

				}
			}

		}
		producerBalanceAdjustmentDtrxResponse.setProdBalAdjList(producerBalAdjList);
		return producerBalanceAdjustmentDtrxResponse;
	}

	@Override
	public boolean addProducerPreCalcAdjustmentRecord(RestServiceParam restParam,
			ProducerPreCalcAdjustmentInput producerPreCalcAdjustmentInput, String companyCode, String producerId)
			throws DataAccessException, BusinessException {
		boolean status = false;
		AgentPersonal agentPersonal = (AgentPersonal) getAgentPersonalInfo(restParam, companyCode, producerId);

		if (agentPersonal == null)
			throw new NotFoundException("Producer not found");
		try {
			if (validateForAddPreCalcAdj(restParam, producerPreCalcAdjustmentInput, companyCode, producerId)) {

				PreCalculatedAdjustment preCalculatedAdjustmentRecord = (PreCalculatedAdjustment) coreService
						.getBean("preCalculatedAdjustment");
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTrxCommonAreaKey().setCompanyCode(companyCode);
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTrxCommonAreaKey()
						.setAgentId(DAOUtils.getJustifiedString(producerId, 10));
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentHeaderInfo().setActionInd("A");
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTrxCommonAreaKey().setTrxCode("CAJX");
				if (producerPreCalcAdjustmentInput.getUpdateEarnings().equalsIgnoreCase("Y"))
					preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData().setPaymentIndicator("Y");
				else
					preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData().setPaymentIndicator("N");

				if (producerPreCalcAdjustmentInput.getUpdateStatementExtract().equalsIgnoreCase("Y"))
					preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
							.setStatementIndicator("Y");
				else
					preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
							.setStatementIndicator("N");

				if (producerPreCalcAdjustmentInput.getUpdateCheckAmount().equalsIgnoreCase("Y"))
					preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData().setUpdateCheckAmtInd("Y");
				else
					preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData().setUpdateCheckAmtInd("N");

				if (producerPreCalcAdjustmentInput.getGenerateAccountingEntries().equalsIgnoreCase("Y"))
					preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
							.setAcctgGenerationInd("Y");
				else
					preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
							.setAcctgGenerationInd("N");

				String tempAccounntNumber = producerPreCalcAdjustmentInput.getAccountNumber();
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
						.setAccountNumber(getLeftJustifiedString(tempAccounntNumber.trim(), 11));

				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTrxCommonAreaKey()
						.setEffectiveDate(RestDateHelper.toDate(producerPreCalcAdjustmentInput.getEventDate()));
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
						.setEarningsSourceR(producerPreCalcAdjustmentInput.getEarningsSource());
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
						.setBusinessCodeR(producerPreCalcAdjustmentInput.getBusinessCode());
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
						.setCommissionType(producerPreCalcAdjustmentInput.getCommissionType());
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
						.setBwPlanId(producerPreCalcAdjustmentInput.getPlanId());
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
						.setPolicyDuration(producerPreCalcAdjustmentInput.getDuration());
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
						.setDebitCreditCode(producerPreCalcAdjustmentInput.getEffectOnPrimaryAccount());
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
						.setPreCalculatedAmount(producerPreCalcAdjustmentInput.getPreCalculatedCommissionAmount());
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
						.setAgentAccountId(producerPreCalcAdjustmentInput.getAccountId());
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTrxCommonAreaKey()
						.setAgentProfile(producerPreCalcAdjustmentInput.getProfile());
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
						.setProductGroup(producerPreCalcAdjustmentInput.getProductGroup());
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
						.setCompElementOrGroup(producerPreCalcAdjustmentInput.getCompElementGroup());
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
						.setBatchControlNumber(producerPreCalcAdjustmentInput.getControlNumber());
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
						.setDistMemoCode(producerPreCalcAdjustmentInput.getVariationCode());
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
						.setDescription(producerPreCalcAdjustmentInput.getDescription());
				preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
						.setReasonCode(producerPreCalcAdjustmentInput.getReasonCode());

				if (producerPreCalcAdjustmentInput.getPolicyGroup() != null) {
					if (!producerPreCalcAdjustmentInput.getPolicyGroup().getPolicy().equalsIgnoreCase("")) {
						preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData().setPolicyNumber(
								DAOUtils.getJustifiedString(producerPreCalcAdjustmentInput.getPolicyGroup().getPolicy(),
										15));
					}
					if (!producerPreCalcAdjustmentInput.getPolicyGroup().getInsuredName().equalsIgnoreCase("")) {
						preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
								.setInsuredName(producerPreCalcAdjustmentInput.getPolicyGroup().getInsuredName());
					}

					if (!producerPreCalcAdjustmentInput.getPolicyGroup().getPlanCode().equalsIgnoreCase("")) {
						preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
								.setPlanCode(producerPreCalcAdjustmentInput.getPolicyGroup().getPlanCode());
					}

					if (producerPreCalcAdjustmentInput.getPolicyGroup().getPremium() != null) {
						preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
								.setPremiumAmount(producerPreCalcAdjustmentInput.getPolicyGroup().getPremium());
					}

					if (!producerPreCalcAdjustmentInput.getPolicyGroup().getStatutoryCompany().equalsIgnoreCase("")) {
						preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
								.setStatutoryCompanyCode(
										producerPreCalcAdjustmentInput.getPolicyGroup().getStatutoryCompany());
					}

				}

				if (producerPreCalcAdjustmentInput.getProducerGroup() != null) {
					if (!producerPreCalcAdjustmentInput.getProducerGroup().getWritingProducerId()
							.equalsIgnoreCase("")) {
						preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
								.setWritingAgentId(DAOUtils.getJustifiedString(
										producerPreCalcAdjustmentInput.getProducerGroup().getWritingProducerId(), 10));
					}

					if (!producerPreCalcAdjustmentInput.getProducerGroup().getWritingProducerProfile()
							.equalsIgnoreCase("")) {
						preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
								.setWritingAgentProfile(
										producerPreCalcAdjustmentInput.getProducerGroup().getWritingProducerProfile());
					}

					if (!producerPreCalcAdjustmentInput.getProducerGroup().getSplit().equalsIgnoreCase("")) {
						preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData().setCommPercentSplit(
								Double.parseDouble(producerPreCalcAdjustmentInput.getProducerGroup().getSplit()));

					}

					if (producerPreCalcAdjustmentInput.getProducerGroup().getRate() != null) {
						preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
								.setCommissionRate(producerPreCalcAdjustmentInput.getProducerGroup().getRate());

					}

					if (!producerPreCalcAdjustmentInput.getProducerGroup().getPaidProducerLevel()
							.equalsIgnoreCase("")) {
						preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData().setPaidAgentLevelR(
								producerPreCalcAdjustmentInput.getProducerGroup().getPaidProducerLevel());

						if (preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
								.getPaidAgentLevelR().length() < 2)
							preCalculatedAdjustmentRecord.getPreCalculatedAdjustmentTransactionData()
									.setPaidAgentLevelR("0" + preCalculatedAdjustmentRecord
											.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevelR());
					}
				}
				restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
				prodPreCalcAdjustmentsService.addPreCalc(restParam.getServiceParam(), preCalculatedAdjustmentRecord);
				status = true;
			} else {
				throw new RestServiceException(new ErrorDetails("Invalid Data", HttpStatus.BAD_REQUEST));
			}

		} catch (ParseException e) {
			throw new InternalServerErrorException(e);
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;

	}

	private boolean validateForAddPreCalcAdj(RestServiceParam restParam,
			ProducerPreCalcAdjustmentInput producerPreCalcAdjustmentInput, String companyCode, String agentId)
			throws BusinessObjectException {
		boolean isValidData = true;

		if (producerPreCalcAdjustmentInput.getEventDate() == null
				|| producerPreCalcAdjustmentInput.getEventDate().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Event Date ", HttpStatus.BAD_REQUEST));
		} else if (!compareDate(producerPreCalcAdjustmentInput.getEventDate())) {
			throw new RestServiceException(
					new ErrorDetails("Event Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
		}

		if (producerPreCalcAdjustmentInput.getEarningsSource() == null
				|| producerPreCalcAdjustmentInput.getEarningsSource().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Earnings Source", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), PreCalculatedAdjustmentTransactionData.class,
				"EarningsSourceR", producerPreCalcAdjustmentInput.getEarningsSource())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Earnings Source", HttpStatus.BAD_REQUEST));
		}

		if (producerPreCalcAdjustmentInput.getEffectOnPrimaryAccount() == null
				|| producerPreCalcAdjustmentInput.getEffectOnPrimaryAccount().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Effect On Primary Account", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), PreCalculatedAdjustmentTransactionData.class,
				"DebitCreditCode", producerPreCalcAdjustmentInput.getEffectOnPrimaryAccount())) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Invalid Effect On Primary Account", HttpStatus.BAD_REQUEST));
		}

		if (!producerPreCalcAdjustmentInput.getBusinessCode().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PreCalculatedAdjustmentTransactionData.class,
					"BusinessCodeR", producerPreCalcAdjustmentInput.getBusinessCode())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Business Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerPreCalcAdjustmentInput.getCommissionType() == null
				|| producerPreCalcAdjustmentInput.getCommissionType().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Commission Type", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), PreCalculatedAdjustmentTransactionData.class,
				"CommissionType", producerPreCalcAdjustmentInput.getCommissionType())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Commission Type", HttpStatus.BAD_REQUEST));
		}

		if (!producerPreCalcAdjustmentInput.getPlanId().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PreCalculatedAdjustmentTransactionData.class,
					"BwPlanId", producerPreCalcAdjustmentInput.getPlanId())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Plan Id", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerPreCalcAdjustmentInput.getUpdateEarnings().equalsIgnoreCase("")) {
			if (!(producerPreCalcAdjustmentInput.getUpdateEarnings().equalsIgnoreCase("Y")
					|| producerPreCalcAdjustmentInput.getUpdateEarnings().equalsIgnoreCase("N")
					|| producerPreCalcAdjustmentInput.getUpdateEarnings().trim().equals(""))) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Update Earnings", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerPreCalcAdjustmentInput.getUpdateCheckAmount().equalsIgnoreCase("")) {
			if (!(producerPreCalcAdjustmentInput.getUpdateCheckAmount().equalsIgnoreCase("Y")
					|| producerPreCalcAdjustmentInput.getUpdateCheckAmount().equalsIgnoreCase("N")
					|| producerPreCalcAdjustmentInput.getUpdateCheckAmount().trim().equals(""))) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Update Check Amount", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerPreCalcAdjustmentInput.getUpdateStatementExtract().equalsIgnoreCase("")) {
			if (!(producerPreCalcAdjustmentInput.getUpdateStatementExtract().equalsIgnoreCase("Y")
					|| producerPreCalcAdjustmentInput.getUpdateStatementExtract().equalsIgnoreCase("N")
					|| producerPreCalcAdjustmentInput.getUpdateStatementExtract().trim().equals(""))) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Update Statement Extract", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerPreCalcAdjustmentInput.getGenerateAccountingEntries().equalsIgnoreCase("")) {
			if (!(producerPreCalcAdjustmentInput.getGenerateAccountingEntries().equalsIgnoreCase("Y")
					|| producerPreCalcAdjustmentInput.getGenerateAccountingEntries().equalsIgnoreCase("N")
					|| producerPreCalcAdjustmentInput.getGenerateAccountingEntries().trim().equals(""))) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Generate Accounting Ind ", HttpStatus.BAD_REQUEST));
			}
		}
		if (producerPreCalcAdjustmentInput.getPreCalculatedCommissionAmount() == null
				|| producerPreCalcAdjustmentInput.getPreCalculatedCommissionAmount().equals("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails(
					"Missing Value in the Field Pre Calculated Commission Amount", HttpStatus.BAD_REQUEST));
		}

		if (producerPreCalcAdjustmentInput.getAccountId().equals("")) {
			if (producerPreCalcAdjustmentInput.getProductGroup().equals("")) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Product Group is required", HttpStatus.BAD_REQUEST));
			}

			if (producerPreCalcAdjustmentInput.getCompElementGroup().equals("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Compensation Element Group is required", HttpStatus.BAD_REQUEST));
			}

			if (producerPreCalcAdjustmentInput.getProfile() == null
					|| producerPreCalcAdjustmentInput.getProfile().trim().equals("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Please Enter the Agent Profile", HttpStatus.BAD_REQUEST));
			}

		}

		if (!producerPreCalcAdjustmentInput.getCompElementGroup().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PreCalculatedAdjustmentTransactionData.class,
					"CompElementOrGroup", producerPreCalcAdjustmentInput.getCompElementGroup())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Comp Element or Group", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerPreCalcAdjustmentInput.getProductGroup().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PreCalculatedAdjustmentTransactionData.class,
					"ProductGroup", producerPreCalcAdjustmentInput.getProductGroup())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Product Group", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerPreCalcAdjustmentInput.getVariationCode().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PreCalculatedAdjustmentTransactionData.class,
					"DistMemoCode", producerPreCalcAdjustmentInput.getVariationCode())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Variation Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerPreCalcAdjustmentInput.getReasonCode().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PreCalculatedAdjustmentTransactionData.class,
					"ReasonCode", producerPreCalcAdjustmentInput.getReasonCode())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Reason Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerPreCalcAdjustmentInput.getAccountNumber().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Please Enter in the G/L Account Number", HttpStatus.BAD_REQUEST));
		}

		if (producerPreCalcAdjustmentInput.getCommissionType().equals("R")
				&& (producerPreCalcAdjustmentInput.getEarningsSource().equals("15")
						|| producerPreCalcAdjustmentInput.getEarningsSource().equals("16"))) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Earnings Source cannot be 15 or 16 for Commission Type", HttpStatus.BAD_REQUEST));
		}

		if (!producerPreCalcAdjustmentInput.getBusinessCode().trim().equals("")
				&& producerPreCalcAdjustmentInput.getDuration() == 0) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Please Enter the Policy Duration", HttpStatus.BAD_REQUEST));
		}

		if (producerPreCalcAdjustmentInput.getDuration() < 0) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Policy Duration entered", HttpStatus.BAD_REQUEST));
		}

		if (producerPreCalcAdjustmentInput.getPreCalculatedCommissionAmount().equals(new Double(0.0))) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Please Enter the Pre Calc Amount", HttpStatus.BAD_REQUEST));
		}

		if (producerPreCalcAdjustmentInput.getEarningsSource() != null
				&& !producerPreCalcAdjustmentInput.getEarningsSource().equals("")) {
			if (new Long(producerPreCalcAdjustmentInput.getEarningsSource()) > 10
					&& producerPreCalcAdjustmentInput.getBusinessCode().equals("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Earnings Source is in conflict with Business Code", HttpStatus.BAD_REQUEST));
			}
		}

		if ((producerPreCalcAdjustmentInput.getDuration() > 2 && producerPreCalcAdjustmentInput.getDuration() < 99)
				&& (producerPreCalcAdjustmentInput.getEarningsSource().equals("11")
						|| producerPreCalcAdjustmentInput.getEarningsSource().equals("12"))) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Earnings Source cannot be 11 or 12 for Duration 02-99", HttpStatus.BAD_REQUEST));
		}

		if (producerPreCalcAdjustmentInput.getDuration().equals(new Long(1))
				&& (producerPreCalcAdjustmentInput.getEarningsSource().equals("13")
						|| producerPreCalcAdjustmentInput.getEarningsSource().equals("14"))) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Earnings Source cannot be 13 or 14 for Duration 01", HttpStatus.BAD_REQUEST));
		}

		if (producerPreCalcAdjustmentInput.getCommissionType().equalsIgnoreCase("T")
				&& !(producerPreCalcAdjustmentInput.getEarningsSource().equalsIgnoreCase("15")
						|| producerPreCalcAdjustmentInput.getEarningsSource().equalsIgnoreCase("16"))) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Please Enter a Valid Earnings Source", HttpStatus.BAD_REQUEST));
		}

		if (producerPreCalcAdjustmentInput.getReasonCode().equalsIgnoreCase("01")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Reason code cannot be (01) POD for manual entries", HttpStatus.BAD_REQUEST));
		}

		if (!producerPreCalcAdjustmentInput.getDuration().equals("")) {
			String d1 = Long.toString(producerPreCalcAdjustmentInput.getDuration());
			if (d1.length() > 2) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Please enter valid duration", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerPreCalcAdjustmentInput.getControlNumber().equals("")) {
			String d1 = Long.toString(producerPreCalcAdjustmentInput.getControlNumber());
			if (d1.length() > 6) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid Control Number", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerPreCalcAdjustmentInput.getProducerGroup().getWritingProducerId().equals("")
				&& producerPreCalcAdjustmentInput.getProducerGroup().getWritingProducerProfile().equals("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("AGENT PROFILE NOT ENTERED", HttpStatus.BAD_REQUEST));
		}

		if (producerPreCalcAdjustmentInput.getProducerGroup().getWritingProducerId().equals("")
				&& !producerPreCalcAdjustmentInput.getProducerGroup().getWritingProducerProfile().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Writing Producer Identification not entered", HttpStatus.BAD_REQUEST));
		}

		if (!producerPreCalcAdjustmentInput.getProducerGroup().getWritingProducerId().equalsIgnoreCase("")
				&& !producerPreCalcAdjustmentInput.getProducerGroup().getWritingProducerProfile()
						.equalsIgnoreCase("")) {

			AcrModel acr = (AcrModel) getBean("acrModel");
			try {
				acr.init(restParam.getUserContext());
			} catch (BusinessObjectException e) {
				e.printStackTrace();
			}
			acr.setCompanyCode(companyCode);
			acr.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
			acr.setAgentProfile(producerPreCalcAdjustmentInput.getProducerGroup().getWritingProducerProfile());
			List<AcrModel> profileList = null;
			try {
				profileList = prodPreCalcAdjustmentsService.selectAgentProfileFromACR(restParam.getUserContext(), acr);
			} catch (DataAccessException e) {
				if (e.getCause() instanceof SQLException) {
					String sqlState = ((SQLException) e.getCause()).getSQLState();
					throw new NotFoundException(sqlState);
				} else {
					e.printStackTrace();
					throw new NotFoundException("Error ocurred while processing: " + e.getMessage());
				}
			} catch (BusinessException e) {
				throw new NotFoundException(e.getMessage());
			}
			if (profileList != null && profileList.size() == 0) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("C477 - AGENT PROFILE NOT VALID", HttpStatus.BAD_REQUEST));
			}
		}

		if ((producerPreCalcAdjustmentInput.getProducerGroup().getRate() > 100.000
				|| producerPreCalcAdjustmentInput.getProducerGroup().getRate() < 0.000)) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Commission Rate entered", HttpStatus.BAD_REQUEST));
		}

		if (!producerPreCalcAdjustmentInput.getPolicyGroup().getStatutoryCompany().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PreCalculatedAdjustmentTransactionData.class,
					"StatutoryCompanyCode", producerPreCalcAdjustmentInput.getPolicyGroup().getStatutoryCompany())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Statutory Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerPreCalcAdjustmentInput.getProducerGroup().getSplit().equalsIgnoreCase("")) {
			Long l = Long.valueOf(producerPreCalcAdjustmentInput.getProducerGroup().getSplit());
			if (l > 100) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Split Percent", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerPreCalcAdjustmentInput.getProducerGroup().getRate() != null) {
			String d1 = Double.toString(producerPreCalcAdjustmentInput.getProducerGroup().getRate());
			if (d1.length() > 6) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid Rate Amt", HttpStatus.BAD_REQUEST));
			}
		}
		return isValidData;
	}

	private String getLeftJustifiedString(String str, int size) {
		if (str == null)
			return "";
		else {
			StringBuffer justifyString = new StringBuffer();
			int adjustmentLength = size - str.trim().length();
			for (int i = 0; i < adjustmentLength; i++)
				justifyString.append(' ');
			return str.trim() + justifyString.toString();
		}
	}

	public ProducerPreCalcAdjustmentPendingEventResponse getProducerPreCalcAdjDataFromPendingEvents(
			RestServiceParam restParam, String companyCode, String producerId) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		PendingEventsInq pendingEventsInq = (PendingEventsInq) getBean("pendingEventsInq");
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		PreCalculatedAdjustment preCalcAdjustment = (PreCalculatedAdjustment) getBean("preCalculatedAdjustment");
		producerPreCalcList.clear();
		inquiryRequest.init(userContext);

		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(producerId, 10));
		inquiryRequest.setSearchCompanyCode(companyCode);
		inquiryRequest.setDcTrx("CAJX");
		pendingEventsInq = (PendingEventsInq) pendingEventsService.inquire(param, inquiryRequest);
		ProducerPreCalcAdjustmentPendingEventResponse producerPreCalcAdjustmentDtrxResponse = new ProducerPreCalcAdjustmentPendingEventResponse();
		if (pendingEventsInq.getPendingEventsInqDcIndexLine().size() > 0) {
			for (int i = 0; i < pendingEventsInq.getPendingEventsInqDcIndexLine().size(); i++) {
				if (pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getDeletedRevisedInd()
						.equalsIgnoreCase("")) {
					inquiryRequest.setRecordType("D");
					inquiryRequest
							.setCompanyCode(pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getCompanyCode());
					inquiryRequest.setAgentId(DAOUtils.getJustifiedString(
							pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getAgentId(), 10));
					inquiryRequest.setAgentProfile(
							pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getAgentProfile());
					inquiryRequest.setDcTrx(pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getTrxCode());
					inquiryRequest.setOrigEffectiveDate(
							pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getEffectiveDate());
					if (pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getDateProcessed() != null) {

						inquiryRequest.setFetchDate(
								pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getDateProcessed());
					}

					if (pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getTimeProcessed() != null) {

						inquiryRequest.setFetchTime(
								pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getTimeProcessed());
					}
					inquiryRequest.setGroupProcessInd(
							pendingEventsInq.getPendingEventsInqDcIndexLine().get(i).getGroupProcInd());

					preCalcAdjustment = (PreCalculatedAdjustment) pendingEventsService.inquiryTrxArea(param,
							inquiryRequest);

					if (preCalcAdjustment != null) {
						ProducerPreCalcAdjustment preCalculatedAdjustmentRecord = new ProducerPreCalcAdjustment();
						preCalculatedAdjustmentRecord.setCompanyCode(
								preCalcAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getCompanyCode());
						preCalculatedAdjustmentRecord.setAgentId(
								preCalcAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getAgentId());
						preCalculatedAdjustmentRecord.setAccountNumber(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getAccountNumber());
						preCalculatedAdjustmentRecord.setBusinessCode(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getBusinessCodeR());
						preCalculatedAdjustmentRecord.setCommissionType(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionType());
						preCalculatedAdjustmentRecord.setCompElementGroup(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getCompElementOrGroup());
						preCalculatedAdjustmentRecord.setControlNumber(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getBatchControlNumber());
						preCalculatedAdjustmentRecord.setDescription(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getDescription());
						preCalculatedAdjustmentRecord.setDuration(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyDuration());
						preCalculatedAdjustmentRecord.setEarningsSource(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR());
						preCalculatedAdjustmentRecord.setEffectOnPrimaryAccount(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getDebitCreditCode());
						preCalculatedAdjustmentRecord.setEventDate(
								preCalcAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getEffectiveDate());
						preCalculatedAdjustmentRecord.setGenerateAccountingEntries(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getAcctgGenerationInd());
						preCalculatedAdjustmentRecord
								.setPlanId(preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getBwPlanId());
						preCalculatedAdjustmentRecord.setPreCalculatedCommissionAmount(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getPreCalculatedAmount());
						preCalculatedAdjustmentRecord.setProfile(
								preCalcAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getAgentProfile());
						preCalculatedAdjustmentRecord.setAccountId(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getAgentAccountId());
						preCalculatedAdjustmentRecord.setReasonCode(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getReasonCode());
						preCalculatedAdjustmentRecord.setProductGroup(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getProductGroup());
						preCalculatedAdjustmentRecord.setUpdateCheckAmount(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getUpdateCheckAmtInd());
						preCalculatedAdjustmentRecord.setUpdateEarnings(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getPaymentIndicator());
						preCalculatedAdjustmentRecord.setUpdateStatementExtract(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getStatementIndicator());
						preCalculatedAdjustmentRecord.setVariationCode(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getDistMemoCode());
						PolicyGroupInput policyGroupRecord = new PolicyGroupInput();
						policyGroupRecord.setInsuredName(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getInsuredName());
						policyGroupRecord.setPlanCode(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getPlanCode());
						policyGroupRecord.setPolicy(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyNumber());
						policyGroupRecord.setPremium(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getPremiumAmount());
						policyGroupRecord.setStatutoryCompany(preCalcAdjustment
								.getPreCalculatedAdjustmentTransactionData().getStatutoryCompanyCode());
						preCalculatedAdjustmentRecord.setPolicyGroup(policyGroupRecord);
						ProducerGroup producerGroup = new ProducerGroup();
						producerGroup.setPaidProducerLevel(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevelR());
						producerGroup.setRate(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionRate());
						producerGroup.setSplit(Double.toString(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getCommPercentSplit()));
						;
						producerGroup.setWritingProducerId(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentId());
						producerGroup.setWritingProducerProfile(
								preCalcAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentProfile());
						preCalculatedAdjustmentRecord.setProducerGroup(producerGroup);
						producerPreCalcList.add(preCalculatedAdjustmentRecord);
					}

				}
			}

		}
		producerPreCalcAdjustmentDtrxResponse.setProdPreCalcAdjList(producerPreCalcList);
		return producerPreCalcAdjustmentDtrxResponse;
	}
}
