package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.aa.arch.bo.EatrxModel;
import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;

@Component
public class EatrxDAOImpl extends BaseSqlSessionSupport implements EatrxDAO {
	
	@Autowired
	public EatrxDAOImpl(UserContext context) {
		super(context);
	}

	public List<EatrxModel> selectPolicyAddRecordsFromEATRX(EatrxModel model) {
		return getSqlSession().selectList("selectListFromEATRX", model);
	}

	public List<EatrxModel> selectPolicyAddRecordsFromEATRXandEATRX_AGT(EatrxModel model) {
		return getSqlSession().selectList("selectListFromEATRXandEATRX_AGT", model);
	}
	
	@Override
	public EatrxModel selectPolicyAddRecordByPrimaryKey(Long seqNumber)throws DataAccessException{
		return getSqlSession().selectOne("selectEATRXByPrimaryKey", seqNumber);
	}
	
	public void insertPolicyAddData(EatrxModel model)throws DataAccessException {
		 getSqlSession().insert("insertEATRX", model);
	}
	
	public void updatePolicyAddData(EatrxModel selectedObj) throws DataAccessException {
		getSqlSession().update("updateEATRX", selectedObj);
	}
	
	@Override
	public void deletePolicyAddData(Long seqNumber)throws DataAccessException{
		getSqlSession().delete("deleteEATRX", seqNumber);
	}

	@Override
	public Long selectMaxSequenceNumber() throws DataAccessException {
		return getSqlSession().selectOne("selectMaxSequenceNumFromEATRX");
	}
	
}

