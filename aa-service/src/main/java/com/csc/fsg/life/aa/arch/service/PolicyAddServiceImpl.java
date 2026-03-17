package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.aa.arch.bo.EatrxAgtModel;
import com.csc.fsg.life.aa.arch.bo.EatrxModel;
import com.csc.fsg.life.aa.arch.dao.EatrxAgtDAO;
import com.csc.fsg.life.aa.arch.dao.EatrxDAO;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;

@Service("policyAddService")
public class PolicyAddServiceImpl extends BusinessService implements PolicyAddService {
	@Autowired
	private EatrxDAO eatrxDao;

	@Autowired
	private EatrxAgtDAO eatrxAgtDao;

	@Override
	public List<EatrxModel> getPolicyAddData(UserContext context, EatrxModel model) throws DataAccessException {

		if (model.getL1AgentId() != null && !model.getL1AgentId().isEmpty())
			return eatrxDao.selectPolicyAddRecordsFromEATRXandEATRX_AGT(model);
		else
			return eatrxDao.selectPolicyAddRecordsFromEATRX(model);
	}

	@Override
	public List<EatrxAgtModel> getPolicyAddAgentData(UserContext context, EatrxAgtModel model)
			throws DataAccessException {
		return eatrxAgtDao.selectPolicyAddRecordsFromEATRX_AGT(model);
	}
	
	@Override
	public EatrxModel getPolicyAddRecord(UserContext context, Long seqNumber)
			throws DataAccessException {
		return eatrxDao.selectPolicyAddRecordByPrimaryKey(seqNumber);
	}

	@Override
	public void insertPolicyAddData(UserContext context, EatrxModel model) throws DataAccessException {
		eatrxDao.insertPolicyAddData(model);
	}

	@Override
	public void updatePolicyAddData(UserContext context, EatrxModel model) throws DataAccessException {
		eatrxDao.updatePolicyAddData(model);
	}

	@Override
	public void addPolicyAddAgentData(UserContext context, EatrxAgtModel model) throws DataAccessException {
		eatrxAgtDao.insertPolicyAddAgentData(model);
	}
	
	@Override
	public void deletePolicyAddAgentData(UserContext context, Long seqNumber)
			throws DataAccessException, BusinessException {
		eatrxAgtDao.deletePolicyAddAgentData(seqNumber);
	}

	@Override
	public void deletePolicyAddData(UserContext context, Long seqNumber)
			throws DataAccessException, BusinessException {
		eatrxDao.deletePolicyAddData(seqNumber);
	}

	@Override
	public Long getMaxSequenceNumber(UserContext context) throws DataAccessException {
		return eatrxDao.selectMaxSequenceNumber();
	}
}
