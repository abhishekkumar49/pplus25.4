package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.aa.arch.bo.BetrxModel;
import com.csc.fsg.life.aa.arch.dao.BetrxDAO;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;

@Service("policyDeleteService")
public class PolicyDeleteServiceImpl extends BusinessService implements PolicyDeleteService {

	@Autowired
	private BetrxDAO betrxDao;
	
	@Override
	public List<BetrxModel> getPolicyDeleteData(UserContext context, BetrxModel model) throws DataAccessException {
		return betrxDao.selectPolicyDeleteRecordsFromBETRX(model);
	}

	@Override
	public void insertPolicyDeleteData(UserContext context, BetrxModel model) throws DataAccessException {
		betrxDao.insertPolicyDeleteData(model);
	}
	
	@Override
	public void updatePolicyDeleteData(UserContext context, BetrxModel model) throws DataAccessException {
		betrxDao.updatePolicyDeleteData(model);

	}
	
	@Override
	public void deletePolicyDeleteData(UserContext context, Long seqNumber)
			throws DataAccessException, BusinessException {
		betrxDao.deletePolicyDeleteData(seqNumber);
	}
	
	@Override
	public BetrxModel getPolicyDeleteRecord(UserContext context, Long seqNumber)
			throws DataAccessException {
		return betrxDao.selectPolicyDeleteRecordByPrimaryKey(seqNumber);
	}
	
	@Override
	public Long getMaxSequenceNumber(UserContext context) throws DataAccessException {
		return betrxDao.selectMaxSequenceNumber();
	}
}
