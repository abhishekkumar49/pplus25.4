package com.csc.fsg.life.rest.pplus.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.PayOnDemandService;
import com.csc.fsg.life.pplus.producer.bo.PayOnDemandRecord;
import com.csc.fsg.life.pplus.producer.copyobject.PayOnDemandRecordCopyObject;
import com.csc.fsg.life.rest.exception.NotFoundException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.PotentialCompensationRecord;
import com.csc.fsg.life.rest.pplus.model.PotentialCompensationResource;

@Service
public class PayOnDemandRestServiceImpl extends PPlusBaseServiceImpl implements PayOnDemandRestService {

	@Autowired
	private CoreService coreService = null;

	@Autowired
	private PayOnDemandService service = null;
	private double netPodAvail = 0;

	public PotentialCompensationResource getPotentialCompensationByProducerId(RestServiceParam restParam,
			String companyCode, String producerId) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();

		InquiryRequest inquiryRequest = (InquiryRequest) coreService.getBean("inquiryRequest");
		inquiryRequest.init(userContext);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(producerId);

		PayOnDemandRecord payOnDemandRecord = (PayOnDemandRecordCopyObject) service.inquireProducer(param, inquiryRequest);
		if (payOnDemandRecord == null)
			throw new NotFoundException("POD Details not found");
		try {
			PotentialCompensationResource potentialCompensationRecord = new PotentialCompensationResource();
			potentialCompensationRecord.setAgentId(payOnDemandRecord.getAgentId());
			potentialCompensationRecord.setAssignmentsAmt(payOnDemandRecord.getAssignmentsAmt());
			potentialCompensationRecord.setCompanyCode(payOnDemandRecord.getCompanyCode());
			potentialCompensationRecord.setCurrentGrossComp(payOnDemandRecord.getCurrentGrossComp());
			potentialCompensationRecord.setDeferredComp(payOnDemandRecord.getDeferredComp());
			potentialCompensationRecord.setDeficitAcctPayoff(payOnDemandRecord.getDeficitAcctPayoff());
			potentialCompensationRecord.setMaximumPodAmt(payOnDemandRecord.getMaximumPodAmt());
			potentialCompensationRecord.setMinimumPodAmt(payOnDemandRecord.getMinimumPodAmt());
			potentialCompensationRecord.setMiscDeductionAmt(payOnDemandRecord.getMiscDeductionAmt());
			potentialCompensationRecord.setNetPodAvail(payOnDemandRecord.getNetPodAvail());
			potentialCompensationRecord.setNumRequestAllowed(payOnDemandRecord.getNumRequestAllowed());
			potentialCompensationRecord.setPodPctAllowed(payOnDemandRecord.getPodPctAllowed());
			potentialCompensationRecord.setTimeStamp(payOnDemandRecord.getTimeStamp());
			potentialCompensationRecord.setOutstandingPodAmt(payOnDemandRecord.getOutstandingPodAmt());
			potentialCompensationRecord.setPendGrossComp(payOnDemandRecord.getPendGrossComp());
			potentialCompensationRecord.setPodOccurrences(payOnDemandRecord.getPodOccurrences());
			potentialCompensationRecord.setPaymentMethod(payOnDemandRecord.getPaymentMethod());
			potentialCompensationRecord.setMprPodEligibility(payOnDemandRecord.getMprPodEligibility());
			potentialCompensationRecord.setPodExclusion(payOnDemandRecord.getPodExclusion());
			potentialCompensationRecord.setEftStatus(payOnDemandRecord.getEftStatus());

			return potentialCompensationRecord;

		} finally {
			userContext.setProductCode(null);
		}
	}

	public boolean addPayOnDemand(RestServiceParam restParam, String companyCode, String agentId,
			PotentialCompensationRecord potentialCompensationRecord) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		boolean counter = false;
		try {
			InquiryRequest inquiryRequest = (InquiryRequest) coreService.getBean("inquiryRequest");
			inquiryRequest.init(userContext);
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(agentId);

			PayOnDemandRecord payOnDemandRecord = (PayOnDemandRecordCopyObject) service.inquireProducer(param, inquiryRequest);
			if (payOnDemandRecord == null) {
				throw new NotFoundException("POD Details not found");
			} else {
				calculateNetPodAmount(payOnDemandRecord);
				buidInput(potentialCompensationRecord, payOnDemandRecord, companyCode, agentId);
				validate(payOnDemandRecord);
				param.getUserContext().setCompanyCode(companyCode);
				service.add(param, payOnDemandRecord);
				counter = true;
				return counter;
			}
		} finally {
			userContext.setProductCode(null);
		}
	}

	public void buidInput(PotentialCompensationRecord potentialCompensationRecord,
			PayOnDemandRecord payOnDemandRecord, String companyCode, String agentId) throws BusinessException {

		if (!potentialCompensationRecord.getAssignmentsAmt().equals(null))
			payOnDemandRecord.setAssignmentsAmt(potentialCompensationRecord.getAssignmentsAmt());

		if (!potentialCompensationRecord.getCurrentGrossComp().equals(null))
			payOnDemandRecord.setCurrentGrossComp(potentialCompensationRecord.getCurrentGrossComp());

		if (!potentialCompensationRecord.getDeferredComp().equals(null))
			payOnDemandRecord.setDeferredComp(potentialCompensationRecord.getDeferredComp());

		if (!potentialCompensationRecord.getDeficitAcctPayoff().equals(null))
			payOnDemandRecord.setDeficitAcctPayoff(potentialCompensationRecord.getDeficitAcctPayoff());

		if (!potentialCompensationRecord.getMaximumPodAmt().equals(null))
			payOnDemandRecord.setMaximumPodAmt(potentialCompensationRecord.getMaximumPodAmt());

		if (!potentialCompensationRecord.getMinimumPodAmt().equals(null))
			payOnDemandRecord.setMinimumPodAmt(potentialCompensationRecord.getMinimumPodAmt());

		if (!potentialCompensationRecord.getMiscDeductionAmt().equals(null))
			payOnDemandRecord.setMiscDeductionAmt(potentialCompensationRecord.getMiscDeductionAmt());

		if (potentialCompensationRecord.getMprPodEligibility().equals(null) 
				&& !potentialCompensationRecord.getMprPodEligibility().isEmpty())
			payOnDemandRecord.setMprPodEligibility(potentialCompensationRecord.getMprPodEligibility());

		if (!(potentialCompensationRecord.getPodRequest().equals(null)
				|| potentialCompensationRecord.getPodRequest().equals(Double.valueOf("0.0")))) {
			payOnDemandRecord.setNetPodAvail(potentialCompensationRecord.getPodRequest());
		} else {
			throw new NotFoundException("Pod request field cannot be empty or 0");
		}
		if (!potentialCompensationRecord.getNumRequestAllowed().equals(null))
			payOnDemandRecord.setNumRequestAllowed(potentialCompensationRecord.getNumRequestAllowed());

		if (!potentialCompensationRecord.getOutstandingPodAmt().equals(null))
			payOnDemandRecord.setOutstandingPodAmt(potentialCompensationRecord.getOutstandingPodAmt());

		if (potentialCompensationRecord.getPaymentMethod().equals(null) 
				&& !potentialCompensationRecord.getPaymentMethod().isEmpty())
			payOnDemandRecord.setPaymentMethod(potentialCompensationRecord.getPaymentMethod());

		if (!potentialCompensationRecord.getPendGrossComp().equals(null))
			payOnDemandRecord.setPendGrossComp(potentialCompensationRecord.getPendGrossComp());

		if (potentialCompensationRecord.getPodExclusion().equals(null)
				&& potentialCompensationRecord.getPodExclusion().isEmpty())
			payOnDemandRecord.setPodExclusion(potentialCompensationRecord.getPodExclusion());

		if (!potentialCompensationRecord.getPodOccurrences().equals(null))
			payOnDemandRecord.setPodOccurrences(potentialCompensationRecord.getPodOccurrences());

		if (!potentialCompensationRecord.getPodPctAllowed().equals(null))
			payOnDemandRecord.setPodPctAllowed(potentialCompensationRecord.getPodPctAllowed());

	}

	private void calculateNetPodAmount(PayOnDemandRecord payOnDemand) {
		double newNetPodAvail = (payOnDemand.getPendGrossComp() * payOnDemand.getPodPctAllowed()) / 100;
		if (newNetPodAvail < payOnDemand.getMinimumPodAmt())
			netPodAvail = new Double(0.0);
		else if (newNetPodAvail >= payOnDemand.getMaximumPodAmt())
			netPodAvail = payOnDemand.getMaximumPodAmt();
		else
			netPodAvail = newNetPodAvail;
	}

	private void validate(PayOnDemandRecord payOnDemandRecord) {

		if (Double.valueOf(payOnDemandRecord.getPodOccurrences()) >= Double.valueOf(payOnDemandRecord.getNumRequestAllowed())) {
			throw new NotFoundException("The maximum number of POD requests has been reached for this Producer for the pay period");
		}
		
		if (payOnDemandRecord.getPendGrossComp() <= 0) {
			throw new NotFoundException("No funds available for POD");
		}
		
		if (payOnDemandRecord.getPaymentMethod() == null
				|| !(payOnDemandRecord.getPaymentMethod().trim().equals("E")
						|| payOnDemandRecord.getPaymentMethod().trim().equals("7"))) {
			throw new NotFoundException("Payment method must be EFT to process a POD transaction");
		}

		if (payOnDemandRecord.getNetPodAvail() == null || payOnDemandRecord.getNetPodAvail().equals("")) {
			throw new NotFoundException("POD request cannot be empty");
		}

		if (payOnDemandRecord.getNetPodAvail() > netPodAvail) {
			throw new NotFoundException("POD request cannot be more than Net POD available");
		}

		if (payOnDemandRecord.getNetPodAvail() < payOnDemandRecord.getMinimumPodAmt()) {
			throw new NotFoundException("POD request cannot be less than Minimum Amount");
		}

		if ((payOnDemandRecord.getMprPodEligibility() != null && payOnDemandRecord.getMprPodEligibility().equalsIgnoreCase("N"))
				|| (payOnDemandRecord.getPodExclusion() != null && payOnDemandRecord.getPodExclusion().equalsIgnoreCase("Y"))
				|| payOnDemandRecord.getEftStatus() == null || !payOnDemandRecord.getEftStatus().equalsIgnoreCase("A")) {
			throw new NotFoundException("Producer not eligible for POD");
		}
	}

}
