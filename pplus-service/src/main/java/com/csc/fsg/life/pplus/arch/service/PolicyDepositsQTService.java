package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.pplus.arch.bo.PcrModel;
import com.csc.fsg.life.pplus.context.PPlusUserContext;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="policy.maintain.policyDepositQTService")
public interface PolicyDepositsQTService extends Service
{
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List <PcrModel> selectListFromPCR(PcrModel model, PPlusUserContext context) throws BusinessException, DataAccessException;
}
