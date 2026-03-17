package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.aa.arch.bo.GstrxAgtModel;
import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;

@Component
public class GstrxAgtDAOImpl extends BaseSqlSessionSupport implements GstrxAgtDAO{

	@Autowired
	public GstrxAgtDAOImpl(UserContext context) {
		super(context);
	}
	
	public List<GstrxAgtModel> selectCoverageAddRecordsFromGSTRX_AGT(GstrxAgtModel model) {
		return getSqlSession().selectList("selectListFromGSTRX_AGT", model);
	}
	
	public void insertCoverageAddAgentData(GstrxAgtModel model) throws DataAccessException {
		getSqlSession().insert("insertGSTRX_AGT", model);
	}
	
	public void deleteCoverageAddAgentData(Long seqNum) throws DataAccessException {
		getSqlSession().delete("deleteGSTRX_AGT", seqNum);
	}

}
