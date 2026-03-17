package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.aa.arch.bo.BetrxModel;
import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;

@Component
public class BetrxDAOImpl extends BaseSqlSessionSupport implements BetrxDAO {

	@Autowired
	public BetrxDAOImpl(UserContext context) {
		super(context);
	}

	public List<BetrxModel> selectPolicyDeleteRecordsFromBETRX(BetrxModel model) {
		return getSqlSession().selectList("selectListFromBETRX", model);

	}

	public void insertPolicyDeleteData(BetrxModel model) throws DataAccessException {
		getSqlSession().insert("insertBETRX", model);
	}

	public void updatePolicyDeleteData(BetrxModel selectedObj) throws DataAccessException {
		getSqlSession().update("updateBETRX", selectedObj);
	}

	public void deletePolicyDeleteData(Long seqNumber) throws DataAccessException {
		getSqlSession().delete("deleteBETRX", seqNumber);
	}

	@Override
	public BetrxModel selectPolicyDeleteRecordByPrimaryKey(Long seqNumber) throws DataAccessException {
		return getSqlSession().selectOne("selectBETRXByPrimaryKey", seqNumber);
	}

	@Override
	public Long selectMaxSequenceNumber() throws DataAccessException {
		return getSqlSession().selectOne("selectMaxSequenceNumFromBETRX");
	}
}
