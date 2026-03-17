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

@Service("hierarchyIndexService")
public class HierarchyIndexServiceImpl extends BusinessService implements HierarchyIndexService {

	/**
	 * Fetches CommissionHierarchyIndex
	 * 
	 * @param param
	 *            User session-specific run-time information
	 * @param inquiryRequest
	 *            Data container holding the key information used to identify
	 *            the fetched CommissionHierarchyIndex
	 * @return An instance of CommissionHierarchyIndex object
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 */
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException {
		// build service manager input

		ServiceManagerInput smi = new ServiceManagerInput(param, "E0184", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("HierarchyIndexService.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

}
