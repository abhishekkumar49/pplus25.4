package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;
import com.csc.fsg.life.pplus.arch.bo.Cgrps1Model;
import com.csc.fsg.life.pplus.arch.bo.CompfaModel;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="rules.compensation.compensationelementService")
public interface CompensationElementTableIndexService extends Service {

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<CgrpModel> selectListFromCGRP(UserContext userContext, CgrpModel requestModel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void insertCGRP(UserContext userContext, CgrpModel cgrp) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateCGRP(UserContext userContext, CgrpModel cgrp) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteCGRP(UserContext userContext, CgrpModel cgrpDel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteCGRPS1(UserContext userContext, Cgrps1Model cgrps1Del) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Cgrps1Model> selectListFromCGRPS1(UserContext userContext, Cgrps1Model cgrps1) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void insertCGRPS1(UserContext userContext, Cgrps1Model cgrps1) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateCGRPS1(UserContext userContext, Cgrps1Model cgrps1) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<CompfaModel> selectListFromCOMPFA(CompfaModel model, UserContext context) throws BusinessException, DataAccessException;
}
