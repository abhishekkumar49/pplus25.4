package com.csc.fsg.life.rest.pplus.service;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.PendingPayService;
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecords;
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecordsApayOccursData;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerPaymentRecordsCopyObject;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.param.SearchParam;
import com.csc.fsg.life.rest.pplus.model.Payment;
import com.csc.fsg.life.rest.pplus.response.PendingPayResponse;
import com.csc.fsg.life.rest.util.RestDateHelper;

/* Modifications: ENH1332 */ 

@Service
public class PendingPayRestServiceImpl extends PPlusBaseServiceImpl implements PendingPayRestService {
	
	@Autowired
	private CoreService coreService = null;
	
	@Autowired
	private PendingPayService pendingPayService;
	
	public PendingPayResponse getPendingPayData(RestServiceParam restParam, String companyCode, String producerId, SearchParam searchParam)
			throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();

		InquiryRequest pendingPayInput = (InquiryRequest) coreService.getBean("inquiryRequest");
		pendingPayInput.init(userContext);
		pendingPayInput.setCompanyCode(companyCode);
		pendingPayInput.setHistoryAgentId(DAOUtils.getJustifiedString(producerId, 10));
		buildServiceInput(pendingPayInput, searchParam);
		
		ProducerPaymentRecords paymentData =(ProducerPaymentRecordsCopyObject)pendingPayService.inquire(param, pendingPayInput);
		
		return buildPendingPaymentData(companyCode, producerId, paymentData);
	}
	
	private void buildServiceInput(InquiryRequest pendingPayInput, SearchParam searchParam) throws BusinessException {
		pendingPayInput.setAgentType(searchParam.getProducerType());
		
		if (searchParam.getPayHoldIndicator() == null)
			pendingPayInput.setPayHoldIndicator("");
		else	
			pendingPayInput.setPayHoldIndicator(searchParam.getPayHoldIndicator());
		
		if (searchParam.getPolicyNumber() != null && searchParam.getPolicyNumber().trim().length() > 0)
			pendingPayInput.setHistoryPolicyNumber(DAOUtils.getJustifiedString(searchParam.getPolicyNumber(), 15));
		
		if (searchParam.getDateBasedOn() != null && searchParam.getDateBasedOn().trim().length() > 0) {
			pendingPayInput.setFunctionType(searchParam.getDateBasedOn());
			try {
				if (searchParam.getStartDate() != null) {
					pendingPayInput.setStartDate(RestDateHelper.toDate(searchParam.getStartDate()));
				}
				if (searchParam.getEndDate() != null) {
					pendingPayInput.setEndDate(RestDateHelper.toDate(searchParam.getEndDate()));
				}
			} catch (ParseException pex) {
				throw new InternalServerErrorException(pex.getMessage());
			}
		}
	}
	
	private PendingPayResponse buildPendingPaymentData(String companyCode, String producerId, ProducerPaymentRecords paymentData) {
		PendingPayResponse pendingPayData = new PendingPayResponse();
		List<Payment> payments = null;
		
		if (paymentData != null) {
			pendingPayData.setCompanyCode(companyCode);
			pendingPayData.setProducerID(producerId);
			pendingPayData.setPrevAccountBalanceAmount(paymentData.getAgntPriAcctBal());
			pendingPayData.setNetPendingPayBalanceAmount(paymentData.getNetPendPayBal());
			
			if (paymentData.getProducerPaymentRecordsApayOccursData() != null && paymentData.getProducerPaymentRecordsApayOccursData().size() > 0) {
				payments = new ArrayList<Payment>();
				for (ProducerPaymentRecordsApayOccursData paymentRecord : paymentData.getProducerPaymentRecordsApayOccursData()) {
					Payment pendingPay = new Payment();
					pendingPay.setPaidAgentId(paymentRecord.getPaidAgentId());
					pendingPay.setProcessDate(paymentRecord.getProcessDate());
					pendingPay.setEffectiveDate(paymentRecord.getEffectiveDate());
					pendingPay.setPolicyNumber(paymentRecord.getPolicyNumber());
					pendingPay.setTransId(paymentRecord.getTransId());
					pendingPay.setDistributedAgentId(paymentRecord.getDistribAgentId());
					pendingPay.setDistributedAccountId(paymentRecord.getDistribAcctId());
					pendingPay.setOriginalTrxCode(paymentRecord.getOrigTrxCode());
					pendingPay.setReversalCode(paymentRecord.getReversalCode());
					pendingPay.setPaidAgentNumber(paymentRecord.getPaidAgentNumber());
					pendingPay.setDistributionSplit(paymentRecord.getDistributionSplit().toString());
					pendingPay.setDebitCreditInd(paymentRecord.getDebitCreditInd());
					pendingPay.setContraPremiumInd(paymentRecord.getContraPremiumInd());
					pendingPay.setHeldIndicator(paymentRecord.getHeldIndicator());
					pendingPay.setRealAmountPaid(paymentRecord.getRealAmountPaid().toString());
					payments.add(pendingPay);
				}
			}
		}
		pendingPayData.setPayments(payments);
		return pendingPayData;
	}

}
