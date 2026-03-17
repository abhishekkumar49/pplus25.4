package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.aa.arch.bo.NatrxAgtModel;
import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;

@Component
public class NatrxAgtDAOImpl extends BaseSqlSessionSupport implements NatrxAgtDAO{
	
	@Autowired
	public NatrxAgtDAOImpl(UserContext context) {
		super(context);
	}

	public void insertPaymentCommissionData(NatrxAgtModel model) throws DataAccessException {
		getSqlSession().insert("insertNATRX_AGT", model);
	}
	
	public void deletePaymentCommissionData(Long seqNumber) throws DataAccessException {
		getSqlSession().delete("deleteNATRX_AGT", seqNumber);
	}
	
	public List<NatrxAgtModel> selectRetCommissionRecordsFromNATRX_AGT(NatrxAgtModel model) {
		return getSqlSession().selectList("selectListFromNATRX_AGT", model);

	}
}
