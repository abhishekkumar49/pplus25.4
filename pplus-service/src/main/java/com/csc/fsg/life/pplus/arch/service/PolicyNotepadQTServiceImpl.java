package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;

/* Modifications: T0202 */

@Service("policyNotepadQTService")
public class PolicyNotepadQTServiceImpl extends MasterPolicyService
    implements PolicyNotepadQTService
{

	@Override
	public Object inquireNotepads(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		return this.masterInquirePolicyNotepads(param, inquiryRequest);
	}

	@Override
	public Object inquireNotepad(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		return this.masterInquirePolicyNotepad(param, inquiryRequest);
	}
	
}
