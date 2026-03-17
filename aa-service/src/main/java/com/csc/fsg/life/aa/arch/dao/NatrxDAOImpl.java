package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.aa.arch.bo.NatrxModel;
import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.biz.dao.SqlSessionTemplateDelegate;
import com.csc.fsg.life.context.UserContext;

@Component
public class NatrxDAOImpl extends BaseSqlSessionSupport implements NatrxDAO{
	
	@Autowired
	public NatrxDAOImpl(UserContext context) {
		super(context);
	}
	
	@Override
	public List<NatrxModel> selectPaymentRecordsfromNATRX(NatrxModel natrxModel) {
		return getSqlSession().selectList("selectListFromNATRX", natrxModel);
	}

	@Override
	public List<NatrxModel> selectPaymentRecordsfromNATRXandNATR_AGT(NatrxModel natrxModel) {
		return getSqlSession().selectList("selectListFromNATRXandNATRX_AGT", natrxModel);
	}
	
	@Override
	public List<NatrxModel> selectQuickTrxRecordfromNATRX(NatrxModel natrxModel) {
		return getSqlSession().selectList("selectQuickTrxListFromNATRX", natrxModel);
	}

	@Override
	public NatrxModel selectPaymentRecordByPrimeryKey(Long seqNum) {
		return getSqlSession().selectOne("selectNATRXByPrimaryKey",seqNum);
	}

	
	public void insertPaymentData(NatrxModel model)throws DataAccessException {
		 getSqlSession().insert("insertNATRX", model);
	}
	
	@Override
	public Long selectMaxSequenceNumber() throws DataAccessException {
		return getSqlSession().selectOne("selectMaxSequenceNumFromNATRX");
	}
	
	public void updatePaymentData(NatrxModel selectedObj) throws DataAccessException {
		getSqlSession().update("updateNATRX", selectedObj);
	}
	
	@Override
	public void deletePaymentData(Long seqNumber) throws DataAccessException {
		getSqlSession().delete("deleteNATRX", seqNumber);
	}
	
	@Override
	public void batchInsertPaymentDataFromQuickTrx(final List<NatrxModel> rowList) throws DataAccessException {
		SqlSessionTemplateDelegate sqlSessionTemplateDelegate = getSqlSessionTemplateDelegate();
		try {
			sqlSessionTemplateDelegate.beginBatch();
			for (NatrxModel model : rowList) {
				sqlSessionTemplateDelegate.insert("insertNATRXFromQuickTrx", model);
			}
		} finally {
			sqlSessionTemplateDelegate.endBatch();
		}
	}
}
