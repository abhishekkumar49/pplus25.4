package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.aa.arch.bo.AatrxModel;
import com.csc.fsg.life.aa.arch.dao.AatrxDao;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;

@Service("advanceService")
public class AdvanceServiceImpl extends BusinessService implements AdvanceService {

	@Autowired
	private AatrxDao aatrxDao;

	@Override
	public List<AatrxModel> getAdvanceData(UserContext context, AatrxModel model) throws DataAccessException {
		return aatrxDao.selectAdvanceRecordsFromAATRX(model);
	}

	@Override
	public AatrxModel getAdvanceRecordByKey(UserContext context, Long seqNumber) throws DataAccessException {
		return aatrxDao.selectAdvanceRecordByPrimaryKey(seqNumber);
	}

	@Override
	public void insertAdvanceRecord(UserContext context, AatrxModel model)
			throws BusinessException, DataAccessException {
		aatrxDao.insertAdvanceData(model);
	}

	@Override
	public void updateAdvanceRecord(UserContext context, AatrxModel selectedObj)
			throws BusinessException, DataAccessException {
		aatrxDao.updateAdvanceData(selectedObj);
	}

	@Override
	public void deleteAdvanceRecord(UserContext context, Long seqNumber) throws BusinessException, DataAccessException {
		aatrxDao.deleteAdvanceData(seqNumber);
	}

	@Override
	public Long getMaxSeqNumFromAdvance(UserContext context) throws BusinessException, DataAccessException {
		return aatrxDao.selectMaxSequenceNumber();
	}
	
}
