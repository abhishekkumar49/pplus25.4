package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.aa.arch.bo.GstrxAgtModel;
import com.csc.fsg.life.aa.arch.bo.GstrxModel;
import com.csc.fsg.life.aa.arch.dao.GstrxAgtDAO;
import com.csc.fsg.life.aa.arch.dao.GstrxDAO;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;

@Service("coverageAddService")
public class CoverageAddServiceImpl extends BusinessService implements CoverageAddService {

	@Autowired
	private GstrxDAO gstrxDao;

	@Autowired
	private GstrxAgtDAO gstrxAgtDAO;

	@Override
	public List<GstrxModel> getCoverageAddData(UserContext context, GstrxModel model)
			throws BusinessException, DataAccessException {
		if (model.getL1AgentId() != null && !model.getL1AgentId().isEmpty())
			return gstrxDao.selectCoverageAddRecordsFromGSTRXandGSTRX_AGT(model);
		else
			return gstrxDao.selectCoverageAddRecordsFromGSTRX(model);
	}

	@Override
	public GstrxModel getCoverageAddRecord(UserContext context, Long seqNumber)
			throws BusinessException, DataAccessException {
		return gstrxDao.selectCoverageAddRecordByPrimaryKey(seqNumber);
	}

	@Override
	public List<GstrxAgtModel> getCoverageAddAgentData(UserContext context, GstrxAgtModel model)
			throws DataAccessException {
		return gstrxAgtDAO.selectCoverageAddRecordsFromGSTRX_AGT(model);
	}

	@Override
	public void insertCoverageAddData(UserContext context, GstrxModel model) throws DataAccessException {
		gstrxDao.insertCoverageAddData(model);
	}

	@Override
	public Long getMaxSequenceNumber(UserContext context) throws DataAccessException {
		return gstrxDao.selectMaxSequenceNumber();
	}

	@Override
	public void addCoverageAddAgentData(UserContext context, GstrxAgtModel model) throws DataAccessException {
		gstrxAgtDAO.insertCoverageAddAgentData(model);
	}

	@Override
	public void updateCoverageAddData(UserContext context, GstrxModel model) throws DataAccessException {
		gstrxDao.updateCoverageAddData(model);
	}

	@Override
	public void deleteCoverageAddAgentData(UserContext context, Long seqNumber)
			throws DataAccessException, BusinessException {
		gstrxAgtDAO.deleteCoverageAddAgentData(seqNumber);
	}

	@Override
	public void deleteCoverageAddData(UserContext context, Long seqNum) throws DataAccessException, BusinessException {
		gstrxDao.deleteCoverageAddData(seqNum);
	}

}
