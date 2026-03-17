package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.aa.arch.bo.XttrxModel;
import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;

@Component
public class XttrxDaoImpl extends BaseSqlSessionSupport implements XttrxDao {

	@Autowired
	public XttrxDaoImpl(UserContext context) {
		super(context);
	}

	public List<XttrxModel> selectPolicyDeleteRecordsFromXTTRX(XttrxModel model) {
		return getSqlSession().selectList("selectListFromXTTRX", model);

	}

	public void insertPolicyTerminationData(XttrxModel model) throws DataAccessException {
		getSqlSession().insert("insertXTTRX", model);
	}

	public void updatePolicyTerminationData(XttrxModel selectedObj) throws DataAccessException {
		getSqlSession().update("updateXTTRX", selectedObj);
	}

	public void deletePolicyTerminationData(Long seqNumber) throws DataAccessException {
		getSqlSession().delete("deleteXTTRX", seqNumber);
	}

	@Override
	public XttrxModel selectPolicyTerminationRecordByPrimaryKey(Long seqNumber) throws DataAccessException {
		return getSqlSession().selectOne("selectXTTRXByPrimaryKey", seqNumber);
	}

	@Override
	public Long selectMaxSequenceNumber() throws DataAccessException {
		return getSqlSession().selectOne("selectMaxSequenceNumFromXTTRX");
	}
}
