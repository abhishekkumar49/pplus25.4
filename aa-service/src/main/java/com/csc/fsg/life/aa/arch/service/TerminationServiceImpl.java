package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.aa.arch.bo.XttrxModel;
import com.csc.fsg.life.aa.arch.dao.XttrxDao;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;

@Service("terminationService")
public class TerminationServiceImpl extends BusinessService implements TerminationService {

	@Autowired
	private XttrxDao xttrxDao;

	@Override
	public List<XttrxModel> getPolicyTerminationData(UserContext context, XttrxModel model) throws DataAccessException {
		return xttrxDao.selectPolicyDeleteRecordsFromXTTRX(model);
	}

	@Override
	public void insertPolicyTerminationData(UserContext context, XttrxModel model) throws DataAccessException {
		xttrxDao.insertPolicyTerminationData(model);
	}

	@Override
	public void updatePolicyTerminationData(UserContext context, XttrxModel model) throws DataAccessException {
		xttrxDao.updatePolicyTerminationData(model);

	}

	@Override
	public void deletePolicyTerminationData(UserContext context, Long seqNumber)
			throws DataAccessException, BusinessException {
		xttrxDao.deletePolicyTerminationData(seqNumber);
	}

	@Override
	public XttrxModel getPolicyTerminationRecord(UserContext context, Long seqNumber) throws DataAccessException {
		return xttrxDao.selectPolicyTerminationRecordByPrimaryKey(seqNumber);
	}

	@Override
	public Long getMaxSequenceNumber(UserContext context) throws DataAccessException {
		return xttrxDao.selectMaxSequenceNumber();
	}
}
