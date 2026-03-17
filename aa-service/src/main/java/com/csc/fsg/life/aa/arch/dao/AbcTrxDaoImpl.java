package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.aa.arch.bo.AbcTrxModel;
import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;

@Component
public class AbcTrxDaoImpl extends BaseSqlSessionSupport implements AbcTrxDao {

	public AbcTrxDaoImpl(UserContext context) {
		super(context);
	}

	@Override
	public List<AbcTrxModel> selectAbcRecordsFromABCTRX(AbcTrxModel model) {
		return getSqlSession().selectList("selectListFromABCTRX", model);
	}

	@Override
	public AbcTrxModel selectAbcRecordByPrimaryKey(Long seqNum) {
		return getSqlSession().selectOne("selectABCTRXByPrimaryKey", seqNum);
	}
	
	@Override
	public void insertAssetBasedCommissionData(AbcTrxModel model) throws DataAccessException {
		getSqlSession().insert("insertABCTRX", model);
	}

	@Override
	public Long selectMaxSequenceNumber() throws DataAccessException {
		return getSqlSession().selectOne("selectMaxSequenceNumFromABCTRX");
	}

	public void updateAssetBasedCommissionData(AbcTrxModel selectedObj) throws DataAccessException {
		getSqlSession().update("updateABCTRX", selectedObj);
	}

	@Override
	public void deleteAssetBasedCommissionData(Long seqNumber) throws DataAccessException {
		getSqlSession().delete("deleteABCTRX", seqNumber);
	}
}
