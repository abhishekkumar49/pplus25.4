package com.csc.fsg.life.pplus.arch.service;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;

/* Modifications: T0202 */

@Service("nameSearchService")
public class NameSearchServiceImpl extends MasterProducerService implements
		NameSearchService {

	@Override
	public Agency findOfficeAgency(ServiceParam param, Agency requestData)
			throws DataAccessException {
		return this.masterFindOfficeAgency(param, requestData);
	}

	@Override
	public Object inquireNotepads(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException,
			ServiceManagerException {
		return this.masterInquireNotepads(param, inquiryRequest);
	}

	@Override
	public Producer findProducer(ServiceParam param, Producer producer)
			throws DataAccessException {
		return this.masterfindProducer(param, producer);
	}

}
