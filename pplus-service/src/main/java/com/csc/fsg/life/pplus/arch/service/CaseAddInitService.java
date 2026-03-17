package com.csc.fsg.life.pplus.arch.service;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;

/* Modifications: T0202 */

@ServiceMetaData(functionalId="case.add.caseaddInitService")
public interface CaseAddInitService extends Service {

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public boolean findCaseId(ServiceParam param, PolicyCommission policyComm) throws BusinessException, DataAccessException;
}
