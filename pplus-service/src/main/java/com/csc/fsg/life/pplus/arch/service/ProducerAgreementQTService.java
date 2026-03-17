package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;
import com.csc.fsg.life.pplus.arch.bo.HindexModel;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="producer.maintain.agreementQTService")
public interface ProducerAgreementQTService extends Service
{
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public void findSuperiorAgentInfo(HindexModel hindexModel,  ServiceParam param);
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<Acrs1Model> inquireACRS1(Acrs1Model model, UserContext context)
	throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrHindexModel> inquireACRHINDEX(AcrHindexModel model, UserContext context)
	throws BusinessException, DataAccessException;
}
