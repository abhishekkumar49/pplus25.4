package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.MasterRecordChange;

/* Modifications: T0202 */

@Service("masterRecordChangeService")
public class MasterRecordChangeServiceImpl extends MasterProducerService
		implements MasterRecordChangeService {

	public MasterRecordChangeServiceImpl() {
	}

	// Inquire
	public Object inquire(ServiceParam param, InquiryRequest masterRecordChange)
			throws BusinessException, ServiceManagerException {
		// build service manager input
		return this.masterRecordChangeInquire(param, masterRecordChange);
	}

	// Update
	public void update(ServiceParam param, MasterRecordChange masterRecordChange)
			throws BusinessException, ServiceManagerException {
		this.masterRecordChangeUpdate(param, masterRecordChange);
	}
	
}
