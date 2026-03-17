package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;

/* Modifications: ENH1267 */

/**
 * This class provides services to the Policy History Non Financial page.
 */
@Service("policyHistoryNonFinancialService")
public class PolicyHistoryNonFinancialServiceImpl extends BusinessService
		implements PolicyHistoryNonFinancialService {

	public PolicyHistoryNonFinancialServiceImpl() {
		eventId = "E0272";
	}

	/**
	 * Retrieve non financial history records.
	 * 
	 * @param param User session-specific run-time information.
	 * 
	 * @param InquiryRequest Data container holding the key information used to identify
	 *            			 the fetched non financial history records.
	 * 
	 * @return The retrieved instance of non financial history records.
	 * 
	 * @exception BusinessException
	 * @exception ServiceManagerException
	 */
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
			throws ServiceManagerException, BusinessException {
		/*
		 * build service manager input
		 */
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyHistoryNonFinancialService.inquire");
		smi.addInputObject(inquiryRequest);

		/*
		 * invoke the event using Service Manager
		 */
		ServiceManagerResult result = invoke(param, smi);

		/*
		 * verify that we have a result
		 */
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		/*
		 * return the first return object
		 */
		return returnObjects.get(0);
	}
}

