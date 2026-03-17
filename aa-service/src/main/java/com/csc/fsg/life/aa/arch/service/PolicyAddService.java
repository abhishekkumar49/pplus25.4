package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.EatrxAgtModel;
import com.csc.fsg.life.aa.arch.bo.EatrxModel;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;


public interface PolicyAddService extends Service {
	
	public List<EatrxModel> getPolicyAddData(UserContext context, EatrxModel model) throws BusinessException, DataAccessException;

	public List<EatrxAgtModel> getPolicyAddAgentData(UserContext context, EatrxAgtModel model) throws BusinessException, DataAccessException;
	
	public EatrxModel getPolicyAddRecord(UserContext context, Long seqNumber) throws BusinessException, DataAccessException;
	
	public void insertPolicyAddData(UserContext context,EatrxModel model) throws DataAccessException ;

	public void updatePolicyAddData(UserContext context, EatrxModel selectedObj) throws BusinessException, DataAccessException;
	
	public void addPolicyAddAgentData(UserContext context, EatrxAgtModel model) throws BusinessException, DataAccessException;
	
	public void deletePolicyAddAgentData(UserContext context, Long seqNumber) throws BusinessException, DataAccessException;
	
	public void deletePolicyAddData(UserContext context, Long seqNumber) throws BusinessException, DataAccessException;
	
	public Long getMaxSequenceNumber(UserContext context)throws DataAccessException;
	
}
