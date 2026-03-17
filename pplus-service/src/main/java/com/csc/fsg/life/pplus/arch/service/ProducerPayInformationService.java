package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrPayModel;
import com.csc.fsg.life.pplus.arch.bo.AgtecmModel;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;

/* Modifications: ENH1267, ENH1319, ENH1331 */

public interface ProducerPayInformationService {

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
    public void updateProdPayInfo(ServiceParam param, AgentPersonal agentPersonal)
    	throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	List<AgtecmModel> checkAgtecm(UserContext context, AgtecmModel model) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrPayModel> inquireACRPAY(AcrPayModel model, UserContext context) throws BusinessException, DataAccessException;

}
