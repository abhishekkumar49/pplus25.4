package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.aa.arch.bo.AatrxModel;
import com.csc.fsg.life.aa.arch.bo.EatrxModel;
import com.csc.fsg.life.aa.arch.bo.NatrxModel;
import com.csc.fsg.life.aa.arch.dao.AatrxDao;
import com.csc.fsg.life.aa.arch.dao.EatrxDAO;
import com.csc.fsg.life.aa.arch.dao.NatrxDAO;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;

@Service("quickTrxService")
public class QuickTrxServiceImpl extends BusinessService implements QuickTrxService{
	
	@Autowired
	private NatrxDAO natrxDao;
	
	@Autowired
	private EatrxDAO eatrxDao;
	
	@Autowired
	private AatrxDao aatrxDao;
	
	@Override
	public List<NatrxModel> getNatrxData(UserContext context, NatrxModel model) throws DataAccessException {
		return natrxDao.selectPaymentRecordsfromNATRX(model);
	}

	@Override
	public List<EatrxModel> getEatrxData(UserContext context, EatrxModel model) throws DataAccessException {
		return eatrxDao.selectPolicyAddRecordsFromEATRX(model);
	}

	@Override
	public void addPaymentData(UserContext context, List<NatrxModel> rowList) throws DataAccessException {
		natrxDao.batchInsertPaymentDataFromQuickTrx(rowList);
	}
	
	@Override
	public List<AatrxModel> getAatrxData(UserContext context, AatrxModel model) throws DataAccessException {
		return aatrxDao.selectAdvanceRecordsFromAATRX(model);
	}

	@Override
	public void addAdvanceData(UserContext context, List<AatrxModel> rowList) throws DataAccessException {
		aatrxDao.batchInsertAdvanceDataFromQuickTrx(rowList);
	}
}
