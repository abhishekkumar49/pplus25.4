package com.csc.fsg.life.rest.pplus.service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ProducerPayInformationService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAllocationArea;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.NotFoundException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.AdditionalEftAllocationView;
import com.csc.fsg.life.rest.pplus.model.AdditionalEftAllocationViewDel;
import com.csc.fsg.life.rest.pplus.model.PaymentInformationDelEftAllocation;
import com.csc.fsg.life.rest.pplus.model.ProducerPayInformation;
import com.csc.fsg.life.rest.pplus.model.ProducerPayInformationUpdate;
import com.csc.fsg.life.rest.pplus.response.ProducerPayInfoResponse;

/* Modifications : ENH1359, ENH1371 */

@Service
public class ProducerPayInfoRestServiceImpl extends PPlusBaseServiceImpl implements ProducerPayInfoRestService {

	@Autowired
	ProducerTemplateAddInitService producerTemplateAddInitService = null;
	
	@Autowired
	ProducerPayInformationService producerPayInformationService = null;
	
	List<AgentPersonalAllocationArea>  agentPersonalAllocationAreaList = new ArrayList<AgentPersonalAllocationArea>();
	
	AdditionalEftAllocationViewDel agentPersonalAllocationArea = new AdditionalEftAllocationViewDel();

	@Override
	public ProducerPayInfoResponse getProducerPayInfo(RestServiceParam restParam, String companyCode, String producerId)
			throws DataAccessException, BusinessException {

		ProducerPayInfoResponse producerPayInfoResponse = new ProducerPayInfoResponse();
		List<AdditionalEftAllocationView> additionalEFTList = new ArrayList<AdditionalEftAllocationView>();
		List<ProducerPayInformation> prodPayList = new ArrayList<ProducerPayInformation>();
		ServiceParam param = restParam.getServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.init(param.getUserContext());
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(producerId.trim(), 10));

		AgentPersonal agentPersonal = getAgentPersonalInfo(restParam, companyCode, producerId);

		if (agentPersonal != null) {
			ProducerPayInformation prodPayInfo = new ProducerPayInformation();
			prodPayInfo.setPaymentMethod(agentPersonal.getAgentPersonalPayInformation().get(0).getPaymentMethod());
			prodPayInfo.setPaymentFrequency(agentPersonal.getAgentPersonalPayInformation().get(0).getFrequencyCode());
			prodPayInfo.setStatementMethod(agentPersonal.getAgentPersonalPayInformation().get(0).getStatementMethod());
			prodPayInfo.setNextPayDate(agentPersonal.getAgentPersonalPayInformation().get(0).getNextPayDate());
			prodPayInfo.setLastPayDate(agentPersonal.getAgentPersonalPayInformation().get(0).getLastPaymentDate());
			prodPayInfo.setCompanyCode(agentPersonal.getCompanyCode());
			prodPayInfo.setAgentId(agentPersonal.getAgentId());
			prodPayInfo.setLastChangedBy(agentPersonal.getLastChangeOperator());
			prodPayInfo.setLastChangedDate(agentPersonal.getLastChangeDate());

			if (agentPersonal.getAgentPersonalAllocationArea().size() > 0) {
				for (AgentPersonalAllocationArea agentPersonalAllocationArea : agentPersonal
						.getAgentPersonalAllocationArea())
					if (agentPersonalAllocationArea.getEftPriorityNumber().equals(10L)) {

						prodPayInfo.setAccountNumber(agentPersonalAllocationArea.getAccountNum());
						prodPayInfo.setRoutingNumber(agentPersonalAllocationArea.getTransRouteNum().toString());
						prodPayInfo.setPaymentAccount(agentPersonalAllocationArea.getEftAccountType());
						prodPayInfo.setStatus(agentPersonalAllocationArea.getEftStatus());

					} else {
						AdditionalEftAllocationView additionalEftAllocationView = new AdditionalEftAllocationView();
						;
						additionalEftAllocationView
								.setAllocationAmount(agentPersonalAllocationArea.getAllocationAmount());
						additionalEftAllocationView.setAmountOrPercent(agentPersonalAllocationArea.getAllocationType());
						additionalEftAllocationView.setEftAccountNumber(agentPersonalAllocationArea.getAccountNum());
						additionalEftAllocationView.setEftRoutingNumber(agentPersonalAllocationArea.getTransRouteNum());
						additionalEftAllocationView.setPaymentAccount(agentPersonalAllocationArea.getEftAccountType());
						additionalEftAllocationView.setEftStatus(agentPersonalAllocationArea.getEftStatus());
						additionalEftAllocationView
								.setPriority(agentPersonalAllocationArea.getEftPriorityNumber().toString());
						additionalEFTList.add(additionalEftAllocationView);
					}
			}
			prodPayInfo.setAdditionalEftAllocationList(additionalEFTList);
			prodPayList.add(prodPayInfo);

		}
		producerPayInfoResponse.setProducerPayInformationList(prodPayList);
		return producerPayInfoResponse;

	}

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

	@Override
	public boolean updateProducerPayInfoRecord(RestServiceParam restParam,
			ProducerPayInformationUpdate producerPayInformation, String companyCode, String producerId)
			throws BusinessException, DataAccessException {

		boolean status = false;

		try {
			if (validateProducerPayInfo(restParam, producerPayInformation, producerId)) {
				AgentPersonal agentPersonal = getAgentPersonalInfo(restParam, companyCode, producerId);

				agentPersonal = buildPayData(restParam, producerPayInformation, producerId, companyCode, agentPersonal);
				agentPersonalAllocationAreaList.clear();
				for (AdditionalEftAllocationView additonalEFTAllocationRecord : producerPayInformation
						.getAdditionalEftAllocationView()) {
					AgentPersonalAllocationArea agentPersonalAllocationArea1 = (AgentPersonalAllocationArea) getBean(
							"agentPersonalAllocationArea");
					if (additonalEFTAllocationRecord.getPriority() != null
							&& !additonalEFTAllocationRecord.getPriority().trim().equals("")) {
						String priorityNo = additonalEFTAllocationRecord.getPriority();
						Long finalPriorityNo = Long.parseLong(priorityNo);
						agentPersonalAllocationArea1.setEftPriorityNumber(finalPriorityNo);
					} else {
						agentPersonalAllocationArea1.setEftPriorityNumber(0L);
					}
					if (!additonalEFTAllocationRecord.getPaymentAccount().trim().equals("")) {
						agentPersonalAllocationArea1
								.setEftAccountType(additonalEFTAllocationRecord.getPaymentAccount());
					}
					if (additonalEFTAllocationRecord.getAllocationAmount() != null
							&& !additonalEFTAllocationRecord.getAllocationAmount().equals(0.0)) {
						agentPersonalAllocationArea1
								.setAllocationAmount(additonalEFTAllocationRecord.getAllocationAmount());
					}
					if (additonalEFTAllocationRecord.getEftRoutingNumber() != null
							&& !additonalEFTAllocationRecord.getEftRoutingNumber().trim().equals("")) {
						agentPersonalAllocationArea1
								.setTransRouteNum(additonalEFTAllocationRecord.getEftRoutingNumber());
					} else {
						agentPersonalAllocationArea1.setTransRouteNum("0");
					}
					if (!additonalEFTAllocationRecord.getEftAccountNumber().trim().equals("")) {
						agentPersonalAllocationArea1.setAccountNum(additonalEFTAllocationRecord.getEftAccountNumber());
					}
					if (additonalEFTAllocationRecord.getEftStatus() != null) {
						agentPersonalAllocationArea1.setEftStatus(additonalEFTAllocationRecord.getEftStatus());
					}
					if (additonalEFTAllocationRecord.getAmountOrPercent() != null
							&& !additonalEFTAllocationRecord.getAmountOrPercent().trim().equals("")) {
						agentPersonalAllocationArea1
								.setAllocationType(additonalEFTAllocationRecord.getAmountOrPercent());
					}
					agentPersonalAllocationAreaList.add(agentPersonalAllocationArea1);
				}
				if (validateEFTAllocation(agentPersonalAllocationAreaList, restParam)) {
					if (agentPersonalAllocationAreaList != null && agentPersonalAllocationAreaList.size() > 0) {
						for (int i = 0; i < agentPersonalAllocationAreaList.size(); i++) {
							Long priority1 = agentPersonalAllocationAreaList.get(i).getEftPriorityNumber();
							String routingNumber1 = agentPersonalAllocationAreaList.get(i).getTransRouteNum();
							String accNumber1 = agentPersonalAllocationAreaList.get(i).getAccountNum();
							for (int j = i + 1; j < agentPersonalAllocationAreaList.size(); j++) {
								Long priority2 = agentPersonalAllocationAreaList.get(j).getEftPriorityNumber();
								String routingNumber2 = agentPersonalAllocationAreaList.get(j).getTransRouteNum();
								String accNumber2 = agentPersonalAllocationAreaList.get(j).getAccountNum();
								if (priority1.equals(priority2))
									throw new RestServiceException(new ErrorDetails("Records cannot have same priority",
											HttpStatus.BAD_REQUEST));
								else if (routingNumber1.equals(routingNumber2) && accNumber1.equals(accNumber2))
									throw new RestServiceException(new ErrorDetails(
											"Duplicate account number/routing number", HttpStatus.BAD_REQUEST));
							}
						}
					}
				} else
					agentPersonalAllocationAreaList.clear();

				if (agentPersonalAllocationAreaList != null && agentPersonalAllocationAreaList.size() > 0) {
					List<String> priorityList = new ArrayList<String>();
					ArrayList<String> routingList = new ArrayList<String>();
					ArrayList<String> accountNumList = new ArrayList<String>();
					String routingNumber1 = null;
					String accNumber1 = null;
					for (int i = 0; i < agentPersonal.getAgentPersonalAllocationArea().size(); i++) {
						String s = agentPersonal.getAgentPersonalAllocationArea().get(i).getEftPriorityNumber()
								.toString();
						routingNumber1 = agentPersonal.getAgentPersonalAllocationArea().get(i).getTransRouteNum();
						accNumber1 = agentPersonal.getAgentPersonalAllocationArea().get(i).getAccountNum();
						priorityList.add(s);
						routingList.add(routingNumber1);
						accountNumList.add(accNumber1);
					}
					for (int j = 0; j < agentPersonalAllocationAreaList.size(); j++) {
						String priority2 = agentPersonalAllocationAreaList.get(j).getEftPriorityNumber().toString();
						String routingNumber2 = agentPersonalAllocationAreaList.get(j).getTransRouteNum();
						String accNumber2 = agentPersonalAllocationAreaList.get(j).getAccountNum();
						AgentPersonalAllocationArea model = agentPersonalAllocationAreaList.get(j);
						for (int i = 0; i < routingList.size(); i++) {
							if ((!priority2.equals(priorityList.get(i))) && (routingNumber2.equals(routingList.get(i)))
									&& (accNumber2.equals(accountNumList.get(i))))
								throw new RestServiceException(new ErrorDetails(
										"Duplicate account number/routing number", HttpStatus.BAD_REQUEST));
						}
						if (priorityList.contains(priority2))
						{
							List<AgentPersonalAllocationArea> agentPersonalAllocationArealist = agentPersonal
									.getAgentPersonalAllocationArea();
							Iterator<AgentPersonalAllocationArea> iterator = agentPersonalAllocationArealist.iterator();
							while (iterator.hasNext()) {
								AgentPersonalAllocationArea agentPersonalAllocationArea = iterator.next();
								if (agentPersonalAllocationArea.getEftPriorityNumber()
										.equals(model.getEftPriorityNumber())) {
									iterator.remove();
									break;
								}
							}
							agentPersonal.getAgentPersonalAllocationArea().add(model);

						}

						else {
							agentPersonal.getAgentPersonalAllocationArea().add(model);

						}

					}
				}
				if (agentPersonal.getAgentPersonalAllocationArea() != null
						&& agentPersonal.getAgentPersonalAllocationArea().size() > 0) {
					double percentAmount = 0;
					for (int i = 0; i < agentPersonal.getAgentPersonalAllocationArea().size(); i++) {
						if (agentPersonal.getAgentPersonalAllocationArea().get(i).getAllocationType()
								.equalsIgnoreCase("P")) {
							percentAmount = percentAmount
									+ agentPersonal.getAgentPersonalAllocationArea().get(i).getAllocationAmount();
						}
					}

					if (percentAmount > 100)
						throw new RestServiceException(
								new ErrorDetails("Sum of % allocation cannot exceed 100%", HttpStatus.BAD_REQUEST));
				}

				agentPersonal.setTimeStamp(agentPersonal.getTimeStamp());
				restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
				agentPersonal.setPayInfoCtr(01L);
				producerPayInformationService.updateProdPayInfo(restParam.getServiceParam(), agentPersonal);
				status = true;
			} else {
				throw new RestServiceException(new ErrorDetails("Invalid Data", HttpStatus.BAD_REQUEST));
			}
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;
	}

	private boolean validateProducerPayInfo(RestServiceParam restParam,
			ProducerPayInformationUpdate producerPayInformation, String producerId) {
		boolean isValidData = true;
		if (producerPayInformation.getPaymentMethod().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Please enter Payment Method", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalPayInformation.class,
				"PaymentMethod", producerPayInformation.getPaymentMethod())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Payment Method", HttpStatus.BAD_REQUEST));
		} else if (producerPayInformation.getPaymentMethod().equalsIgnoreCase("E")
				&& ((producerPayInformation.getPaymentAccount().trim().equals(""))
						|| (producerPayInformation.getAccountNumber().trim().equals(""))
						|| (producerPayInformation.getRoutingNumber().trim().equals("")))) {
			isValidData = false;
			throw new NotFoundException("Please Enter Payment Account, Routing Number And Account Number ");
		} else if (!producerPayInformation.getPaymentMethod().equalsIgnoreCase("E")) {
			if (producerPayInformation.getRoutingNumber().trim().length() > 0
					|| !producerPayInformation.getAccountNumber().trim().equals("")) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails(
						"Payment Method must be Electronic Fund If Account, Account Type and/or Routing Number is entered",
						HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerPayInformation.getPaymentMethod().equalsIgnoreCase("E")) {
			if (!producerPayInformation.getPaymentAccount().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails(
						"Payment Method must be electronic if Payment Account is entered", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerPayInformation.getPaymentMethod().equalsIgnoreCase("E")) {
			if (producerPayInformation.getPaymentAccount().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Payment Account is required if Payment method is electronic funds transfer",
								HttpStatus.BAD_REQUEST));
			} else if (producerPayInformation.getStatus().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("EFT status should not be blank when payment method is Electronic Funds",
								HttpStatus.BAD_REQUEST));
			}
		}

		if (producerPayInformation.getPaymentFrequency().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Please enter Payment Frequency", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), ProducerPayInformationUpdate.class,
				"PaymentFrequency", producerPayInformation.getPaymentFrequency())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Payment Frequency", HttpStatus.BAD_REQUEST));
		}

		if (producerPayInformation.getStatementMethod().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Please enter Statement Method", HttpStatus.BAD_REQUEST));
		} else if (producerPayInformation.getStatementMethod() != null
				&& !producerPayInformation.getStatementMethod().trim().equals("")
				&& !producerPayInformation.getStatementMethod().equalsIgnoreCase("E")
				&& !producerPayInformation.getStatementMethod().equalsIgnoreCase("N")
				&& !producerPayInformation.getStatementMethod().trim().equals("P")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Statement Method", HttpStatus.BAD_REQUEST));
		}

		if (producerPayInformation.getStatus().equals("")
				&& producerPayInformation.getPaymentMethod().equalsIgnoreCase("E")) {
			isValidData = false;
			throw new NotFoundException("EFT status should not be blank when payment method is Electronic Funds ");
		} else if (!producerPayInformation.getStatus().trim().equals("")
				&& !validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAllocationArea.class,
						"eftStatus", producerPayInformation.getStatus())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Status ", HttpStatus.BAD_REQUEST));
		}

		if (producerPayInformation.getPaymentMethod().equalsIgnoreCase("E")) {
			if (producerPayInformation.getRoutingNumber() != null
					&& producerPayInformation.getRoutingNumber().trim().length() > 0) {
				if ((producerPayInformation.getRoutingNumber().length() != 9)
						|| (!producerPayInformation.getRoutingNumber().matches("[0-9]+"))) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Please enter 9 digit valid Routing Number", HttpStatus.BAD_REQUEST));
				}
			}
		}

		if (!producerPayInformation.getPaymentAccount().trim().equals("")
				&& !validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAllocationArea.class,
						"EftAccountType", producerPayInformation.getPaymentAccount())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Payment Account ", HttpStatus.BAD_REQUEST));
		}

		return isValidData;
	}

	private AgentPersonal buildPayData(RestServiceParam param, ProducerPayInformationUpdate producerPayInformation,
			String producerId, String companyCode, AgentPersonal agentPersonal) throws BusinessException {

		AgentPersonalAllocationArea defaultPayInformation = null;
		AgentPersonalPayInformation agentPersonalPayInformationRecord = (AgentPersonalPayInformation) getBean(
				"agentPersonalPayInformation");
		Iterator<AgentPersonalAllocationArea> agentPersonalAllocationAreaIter = agentPersonal
				.getAgentPersonalAllocationArea().iterator();
		boolean defaultExist = false;
		while (agentPersonalAllocationAreaIter.hasNext()) {
			AgentPersonalAllocationArea payInformation = agentPersonalAllocationAreaIter.next();
			if (payInformation.getEftPriorityNumber().equals(10L)) {
				if (producerPayInformation.getPaymentMethod().equalsIgnoreCase("C")
						|| producerPayInformation.getPaymentMethod().equalsIgnoreCase("D")) {
					agentPersonalAllocationAreaIter.remove();
				} else {
					defaultPayInformation = payInformation;
					defaultExist = true;
				}
				break;
			}
		}
		if (producerPayInformation.getPaymentMethod().equalsIgnoreCase("E")) {

			if (!defaultExist) {
				defaultPayInformation = (AgentPersonalAllocationArea) getBean("agentPersonalAllocationArea");
				defaultPayInformation.init(param.getUserContext());
				defaultPayInformation.setEftPriorityNumber(10L);
				defaultPayInformation.setAllocationType("D");
				defaultPayInformation.setAllocationAmount(0.00);
				agentPersonal.getAgentPersonalAllocationArea().add(defaultPayInformation);
			}

			defaultPayInformation.setEftAccountType(producerPayInformation.getPaymentAccount());
			if (producerPayInformation.getRoutingNumber() != null
					&& !producerPayInformation.getRoutingNumber().trim().equals("")) {
				defaultPayInformation.setTransRouteNum(producerPayInformation.getRoutingNumber());
			} else {
				defaultPayInformation.setTransRouteNum("0");
			}
			defaultPayInformation.setAccountNum(producerPayInformation.getAccountNumber());
			defaultPayInformation.setEftStatus(producerPayInformation.getStatus());
			// agentPersonal.getAgentPersonalAllocationArea().add(defaultPayInformation);
		}
		agentPersonalPayInformationRecord.setPaymentMethod(producerPayInformation.getPaymentMethod());
		agentPersonalPayInformationRecord.setStatementMethod(producerPayInformation.getStatementMethod());
		agentPersonalPayInformationRecord.setFrequencyCode(producerPayInformation.getPaymentFrequency());
		agentPersonalPayInformationRecord
				.setLastPaymentDate(agentPersonal.getAgentPersonalPayInformation().get(0).getLastPaymentDate());
		agentPersonalPayInformationRecord
				.setNextPayDate(agentPersonal.getAgentPersonalPayInformation().get(0).getNextPayDate());
		agentPersonal.getAgentPersonalPayInformation().clear();
		agentPersonal.getAgentPersonalPayInformation().add(agentPersonalPayInformationRecord);
		return agentPersonal;
	}
	
	private boolean validateEFTAllocation(List<AgentPersonalAllocationArea> agentPersonalAllocationAreaList,
			RestServiceParam restParam) {
		boolean isValidData = true;
		for (int i = 0; i < agentPersonalAllocationAreaList.size(); i++) {
			AgentPersonalAllocationArea agentPersonalAllocationArea1 = agentPersonalAllocationAreaList.get(i);
			if (agentPersonalAllocationArea1.getEftPriorityNumber().equals(0L)) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Please Enter Priority", HttpStatus.BAD_REQUEST));
			} else if ((Double.valueOf(String.valueOf(agentPersonalAllocationArea1.getEftPriorityNumber()))).isNaN()) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Priority Number", HttpStatus.BAD_REQUEST));
			} else if (agentPersonalAllocationArea1.getEftPriorityNumber() < 0L
					|| agentPersonalAllocationArea1.getEftPriorityNumber() > 9L) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Priority Number", HttpStatus.BAD_REQUEST));
			}

			if (agentPersonalAllocationArea1.getEftAccountType().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field Payment Account", HttpStatus.BAD_REQUEST));
			} else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAllocationArea.class,
					"EftAccountType", agentPersonalAllocationArea1.getEftAccountType().toString())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Payment Account", HttpStatus.BAD_REQUEST));
			}

			if (agentPersonalAllocationArea1.getAllocationType().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field AmountOrPercent", HttpStatus.BAD_REQUEST));
			} else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAllocationArea.class,
					"AllocationType", agentPersonalAllocationArea1.getAllocationType().toString())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Amount or Percent Allocation Type", HttpStatus.BAD_REQUEST));
			}

			if (agentPersonalAllocationArea1.getAllocationAmount().equals(0.0)) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field Allocation Amount", HttpStatus.BAD_REQUEST));
			}

			if (agentPersonalAllocationArea1.getTransRouteNum().equals("0")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field Eft Routing Number", HttpStatus.BAD_REQUEST));
			}

			if (agentPersonalAllocationArea1.getAccountNum().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field Account Number", HttpStatus.BAD_REQUEST));
			}

			if (agentPersonalAllocationArea1.getTransRouteNum().trim().length() > 0) {
				if (agentPersonalAllocationArea1.getTransRouteNum().length() != 9) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Please enter 9 digit valid Routing Number", HttpStatus.BAD_REQUEST));
				} else if (!agentPersonalAllocationArea1.getTransRouteNum().matches("[0-9]+")) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Routing Number is invalid", HttpStatus.BAD_REQUEST));
				}
			}

			if (agentPersonalAllocationArea1.getEftStatus().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Please Enter Status", HttpStatus.BAD_REQUEST));
			} else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAllocationArea.class,
					"EftStatus", agentPersonalAllocationArea1.getEftStatus().toString())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Status", HttpStatus.BAD_REQUEST));

			}

		}
		return isValidData;
	}
	
	@Override
	public boolean updateProducerPayInfoDelEFT(RestServiceParam restParam,
			PaymentInformationDelEftAllocation producerPayInformation, String companyCode, String producerId)
			throws BusinessException, DataAccessException {

		boolean status = false;

		try {
			if (validateProdPayInfo(restParam, producerPayInformation, producerId)) {
				AgentPersonal agentPersonal = getAgentPersonalInfo(restParam, companyCode, producerId);
				agentPersonal = buildProdPayData(restParam, producerPayInformation, producerId, companyCode,
						agentPersonal);
				AdditionalEftAllocationViewDel additionalEftAllocationViewDel = producerPayInformation
						.getAdditionalEftAllocationDel();
				if (additionalEftAllocationViewDel != null
						&& validateDelEFTAllocation(additionalEftAllocationViewDel, restParam)) {
					List<String> priorityList = new ArrayList<String>();
					for (int i = 0; i < agentPersonal.getAgentPersonalAllocationArea().size(); i++) {
						String s = agentPersonal.getAgentPersonalAllocationArea().get(i).getEftPriorityNumber()
								.toString();
						priorityList.add(s);
					}
					String priority = additionalEftAllocationViewDel.getPriority();
					if (priorityList.contains(priority)) {
						List<AgentPersonalAllocationArea> agentPersonalAllocationArealist = agentPersonal
								.getAgentPersonalAllocationArea();
						Iterator<AgentPersonalAllocationArea> iterator = agentPersonalAllocationArealist.iterator();
						while (iterator.hasNext()) {
							AgentPersonalAllocationArea agentPersonalAllocationArea = iterator.next();
							if (agentPersonalAllocationArea.getEftPriorityNumber().equals(Long.valueOf(priority))) {
								iterator.remove();
								break;
							}
						}
					}

					else {
						throw new RestServiceException(
								new ErrorDetails("Priority Does Not Exist", HttpStatus.BAD_REQUEST));
					}
				}
				agentPersonal.setTimeStamp(agentPersonal.getTimeStamp());
				restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
				agentPersonal.setPayInfoCtr(01L);
				producerPayInformationService.updateProdPayInfo(restParam.getServiceParam(), agentPersonal);
				status = true;
			} else {
				throw new RestServiceException(new ErrorDetails("Invalid Data", HttpStatus.BAD_REQUEST));
			}
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;
	}

	private boolean validateProdPayInfo(RestServiceParam restParam,
			PaymentInformationDelEftAllocation producerPayInformation, String producerId) {
		boolean isValidData = true;
		if (producerPayInformation.getPaymentMethod().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Please enter Payment Method", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalPayInformation.class,
				"PaymentMethod", producerPayInformation.getPaymentMethod())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Payment Method", HttpStatus.BAD_REQUEST));
		} else if (producerPayInformation.getPaymentMethod().equalsIgnoreCase("E")
				&& ((producerPayInformation.getPaymentAccount().trim().equals(""))
						|| (producerPayInformation.getAccountNumber().trim().equals(""))
						|| (producerPayInformation.getRoutingNumber().trim().equals("")))) {
			isValidData = false;
			throw new NotFoundException("Please Enter Payment Account, Routing Number And Account Number ");
		} else if (!producerPayInformation.getPaymentMethod().equalsIgnoreCase("E")) {
			if (producerPayInformation.getRoutingNumber().trim().length() > 0
					|| !producerPayInformation.getAccountNumber().trim().equals("")) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails(
						"Payment Method must be Electronic Fund If Account, Account Type and/or Routing Number is entered",
						HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerPayInformation.getPaymentMethod().equalsIgnoreCase("E")) {
			if (!producerPayInformation.getPaymentAccount().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails(
						"Payment Method must be electronic if Payment Account is entered", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerPayInformation.getPaymentMethod().equalsIgnoreCase("E")) {
			if (producerPayInformation.getPaymentAccount().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Payment Account is required if Payment method is electronic funds transfer",
								HttpStatus.BAD_REQUEST));
			} else if (producerPayInformation.getStatus().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("EFT status should not be blank when payment method is Electronic Funds",
								HttpStatus.BAD_REQUEST));
			}
		}

		if (producerPayInformation.getPaymentFrequency().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Please enter Payment Frequency", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), ProducerPayInformationUpdate.class,
				"PaymentFrequency", producerPayInformation.getPaymentFrequency())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Payment Frequency", HttpStatus.BAD_REQUEST));
		}

		if (producerPayInformation.getStatementMethod().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Please enter Statement Method", HttpStatus.BAD_REQUEST));
		} else if (producerPayInformation.getStatementMethod() != null
				&& !producerPayInformation.getStatementMethod().trim().equals("")
				&& !producerPayInformation.getStatementMethod().equalsIgnoreCase("E")
				&& !producerPayInformation.getStatementMethod().equalsIgnoreCase("N")
				&& !producerPayInformation.getStatementMethod().trim().equals("P")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Statement Method", HttpStatus.BAD_REQUEST));
		}

		if (producerPayInformation.getStatus().equals("")
				&& producerPayInformation.getPaymentMethod().equalsIgnoreCase("E")) {
			isValidData = false;
			throw new NotFoundException("EFT status should not be blank when payment method is Electronic Funds ");
		} else if (!producerPayInformation.getStatus().trim().equals("")
				&& !validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAllocationArea.class,
						"eftStatus", producerPayInformation.getStatus())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Status ", HttpStatus.BAD_REQUEST));
		}

		if (producerPayInformation.getPaymentMethod().equalsIgnoreCase("E")) {
			if (producerPayInformation.getRoutingNumber() != null
					&& producerPayInformation.getRoutingNumber().trim().length() > 0) {
				if ((producerPayInformation.getRoutingNumber().length() != 9)
						|| (!producerPayInformation.getRoutingNumber().matches("[0-9]+"))) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Please enter 9 digit valid Routing Number", HttpStatus.BAD_REQUEST));
				}
			}
		}

		if (!producerPayInformation.getPaymentAccount().trim().equals("")
				&& !validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAllocationArea.class,
						"EftAccountType", producerPayInformation.getPaymentAccount())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Payment Account ", HttpStatus.BAD_REQUEST));
		}

		return isValidData;
	}

	private AgentPersonal buildProdPayData(RestServiceParam param,
			PaymentInformationDelEftAllocation producerPayInformation, String producerId, String companyCode,
			AgentPersonal agentPersonal) throws BusinessException {

		AgentPersonalAllocationArea defaultPayInformation = null;
		AgentPersonalPayInformation agentPersonalPayInformationRecord = (AgentPersonalPayInformation) getBean(
				"agentPersonalPayInformation");
		Iterator<AgentPersonalAllocationArea> agentPersonalAllocationAreaIter = agentPersonal
				.getAgentPersonalAllocationArea().iterator();
		boolean defaultExist = false;
		while (agentPersonalAllocationAreaIter.hasNext()) {
			AgentPersonalAllocationArea payInformation = agentPersonalAllocationAreaIter.next();
			if (payInformation.getEftPriorityNumber().equals(10L)) {
				if (producerPayInformation.getPaymentMethod().equalsIgnoreCase("C")
						|| producerPayInformation.getPaymentMethod().equalsIgnoreCase("D")) {
					agentPersonalAllocationAreaIter.remove();
				} else {
					defaultPayInformation = payInformation;
					defaultExist = true;
				}
				break;
			}
		}
		if (producerPayInformation.getPaymentMethod().equalsIgnoreCase("E")) {

			if (!defaultExist) {
				defaultPayInformation = (AgentPersonalAllocationArea) getBean("agentPersonalAllocationArea");
				defaultPayInformation.init(param.getUserContext());
				defaultPayInformation.setEftPriorityNumber(10L);
				defaultPayInformation.setAllocationType("D");
				defaultPayInformation.setAllocationAmount(0.00);
				agentPersonal.getAgentPersonalAllocationArea().add(defaultPayInformation);
			}

			defaultPayInformation.setEftAccountType(producerPayInformation.getPaymentAccount());
			if (producerPayInformation.getRoutingNumber() != null
					&& !producerPayInformation.getRoutingNumber().trim().equals("")) {
				defaultPayInformation.setTransRouteNum(producerPayInformation.getRoutingNumber());
			} else {
				defaultPayInformation.setTransRouteNum("0");
			}
			defaultPayInformation.setAccountNum(producerPayInformation.getAccountNumber());
			defaultPayInformation.setEftStatus(producerPayInformation.getStatus());
			// agentPersonal.getAgentPersonalAllocationArea().add(defaultPayInformation);
		}
		agentPersonalPayInformationRecord.setPaymentMethod(producerPayInformation.getPaymentMethod());
		agentPersonalPayInformationRecord.setStatementMethod(producerPayInformation.getStatementMethod());
		agentPersonalPayInformationRecord.setFrequencyCode(producerPayInformation.getPaymentFrequency());
		agentPersonalPayInformationRecord
				.setLastPaymentDate(agentPersonal.getAgentPersonalPayInformation().get(0).getLastPaymentDate());
		agentPersonalPayInformationRecord
				.setNextPayDate(agentPersonal.getAgentPersonalPayInformation().get(0).getNextPayDate());
		agentPersonal.getAgentPersonalPayInformation().clear();
		agentPersonal.getAgentPersonalPayInformation().add(agentPersonalPayInformationRecord);
		return agentPersonal;
	}

	private boolean validateDelEFTAllocation(AdditionalEftAllocationViewDel agentPersonalAllocationArea,
			RestServiceParam restParam) {
		boolean isValidData = true;
		if (!(agentPersonalAllocationArea.getPriority().matches("[1-9]"))) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Priority Number", HttpStatus.BAD_REQUEST));

		}
		return isValidData;
	}
}
