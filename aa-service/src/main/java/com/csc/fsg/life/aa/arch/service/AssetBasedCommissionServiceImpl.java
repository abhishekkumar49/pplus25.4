package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.aa.arch.bo.AbcTrxModel;
import com.csc.fsg.life.aa.arch.dao.AbcTrxDao;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;

@Service("assetBasedCommissionService")
public class AssetBasedCommissionServiceImpl extends BusinessService implements AssetBasedCommissionService {
	
	@Autowired
	private AbcTrxDao abcTrxDao;

	@Override
	public List<AbcTrxModel> getAbcTrxData(UserContext context, AbcTrxModel model)
			throws BusinessException, DataAccessException {
		return abcTrxDao.selectAbcRecordsFromABCTRX(model);
	}

	@Override
	public AbcTrxModel getDataByPrimaryKey(UserContext context, Long seqNum)
			throws BusinessException, DataAccessException {
		return abcTrxDao.selectAbcRecordByPrimaryKey(seqNum);
	}

	@Override
	public void insertAssetBasedCommissionData(UserContext context, AbcTrxModel model) throws DataAccessException {
		abcTrxDao.insertAssetBasedCommissionData(model);
	}
	
	@Override
	public void updateAssetBasedCommissionData(UserContext context, AbcTrxModel model) throws DataAccessException {
		abcTrxDao.updateAssetBasedCommissionData(model);
	}
	
	@Override
	public void deleteAssetBasedCommissionData(UserContext context, Long seqNumber)
			throws DataAccessException, BusinessException {
		abcTrxDao.deleteAssetBasedCommissionData(seqNumber);
	}
	
	@Override
	public Long getMaxSequenceNumber(UserContext context) throws DataAccessException {
		return abcTrxDao.selectMaxSequenceNumber();
	}
}
