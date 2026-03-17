package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.aa.arch.bo.EatrxAgtModel;
import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;

@Component
public class EatrxAgtDAOImpl extends BaseSqlSessionSupport implements EatrxAgtDAO {
	
	@Autowired
	public EatrxAgtDAOImpl(UserContext context) {
		super(context);
	}

	public List<EatrxAgtModel> selectPolicyAddRecordsFromEATRX_AGT(EatrxAgtModel model) {
		return getSqlSession().selectList("selectListFromEATRX_AGT", model);

	}

	public void insertPolicyAddAgentData(EatrxAgtModel model) throws DataAccessException {
		getSqlSession().insert("insertEATRX_AGT", model);
	}

	public void deletePolicyAddAgentData(Long seqNumber) throws DataAccessException {
		getSqlSession().delete("deleteEATRX_AGT", seqNumber);
	}
}
