package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.aa.arch.bo.GstrxModel;
import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;

@Component
public class GstrxDAOImpl extends BaseSqlSessionSupport implements GstrxDAO  {

	public GstrxDAOImpl(UserContext context) {
		super(context);
	}

	@Override
	public List<GstrxModel> selectCoverageAddRecordsFromGSTRX(GstrxModel model) {
		return getSqlSession().selectList("selectListFromGSTRX", model);
	}

	@Override
	public GstrxModel selectCoverageAddRecordByPrimaryKey(Long seqNumber) throws DataAccessException {
		return getSqlSession().selectOne("selectGSTRXByPrimaryKey", seqNumber);
	}

	@Override
	public List<GstrxModel> selectCoverageAddRecordsFromGSTRXandGSTRX_AGT(GstrxModel model) {
		return getSqlSession().selectList("selectListFromGSTRXandGSTRX_AGT", model);
	}
	
	@Override
	public void deleteCoverageAddData(Long seqNum)throws DataAccessException{
		getSqlSession().delete("deleteGSTRX", seqNum);
	}

	public void insertCoverageAddData(GstrxModel model)throws DataAccessException {
		 getSqlSession().insert("insertGSTRX", model);
	}
	
	@Override
	public Long selectMaxSequenceNumber() throws DataAccessException {
		return getSqlSession().selectOne("selectMaxSequenceNumFromGSTRX");
	}
	
	public void updateCoverageAddData(GstrxModel selectedObj) throws DataAccessException {
		getSqlSession().update("updateGSTRX", selectedObj);
	}
	

}
