package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.aa.arch.bo.AatrxModel;
import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.biz.dao.SqlSessionTemplateDelegate;
import com.csc.fsg.life.context.UserContext;

@Component
public class AatrxDaoImpl extends BaseSqlSessionSupport implements AatrxDao {

	public AatrxDaoImpl(UserContext context) {
		super(context);
	}

	public List<AatrxModel> selectAdvanceRecordsFromAATRX(AatrxModel model) {
		return getSqlSession().selectList("selectListFromAATRX", model);

	}

	@Override
	public AatrxModel selectAdvanceRecordByPrimaryKey(Long seqNumber) throws DataAccessException {
		return getSqlSession().selectOne("selectAATRXByPrimaryKey", seqNumber);
	}

	@Override
	public void updateAdvanceData(AatrxModel selectedObj) throws DataAccessException {
		getSqlSession().update("updateAATRX", selectedObj);
	}

	@Override
	public void deleteAdvanceData(Long seqNumber) throws DataAccessException {
		getSqlSession().delete("deleteAATRX",seqNumber);
	}

	@Override
	public void insertAdvanceData(AatrxModel model) throws DataAccessException {
		getSqlSession().insert("insertAATRX", model);
	}

	@Override
	public Long selectMaxSequenceNumber() throws DataAccessException {
		return getSqlSession().selectOne("selectMaxSequenceNumFromAATRX");
	}
	
	@Override
	public void batchInsertAdvanceDataFromQuickTrx(List<AatrxModel> rowList) throws DataAccessException {
		SqlSessionTemplateDelegate sqlSessionTemplateDelegate = getSqlSessionTemplateDelegate();
		try {
			sqlSessionTemplateDelegate.beginBatch();
			for (AatrxModel model : rowList) {
				sqlSessionTemplateDelegate.insert("insertAATRXFromQuickTrx", model);
			}
		} finally {
			sqlSessionTemplateDelegate.endBatch();
		}
	}
}
