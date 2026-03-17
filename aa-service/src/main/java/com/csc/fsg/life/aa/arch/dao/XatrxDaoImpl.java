package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.aa.arch.bo.XatrxModel;
import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;

@Component
public class XatrxDaoImpl extends BaseSqlSessionSupport implements XatrxDao {

	public XatrxDaoImpl(UserContext context) {
		super(context);
	}

	@Override
	public List<XatrxModel> selectCostOfInsuranceRecordsFromXATRX(XatrxModel model) throws DataAccessException {
		return getSqlSession().selectList("selectListFromXATRX",model);
	}

	@Override
	public XatrxModel selectCostOfInsuranceRecordByPrimaryKey(Long seqNum) throws DataAccessException {
		return getSqlSession().selectOne("selectXATRXByPrimaryKey", seqNum);
	}
	
	@Override
	public void insertCostOfInsuranceData(XatrxModel model) throws DataAccessException {
		getSqlSession().insert("insertXATRX", model);
	}

	@Override
	public Long selectMaxSequenceNumber() throws DataAccessException {
		return getSqlSession().selectOne("selectMaxSequenceNumFromXATRX");
	}

	public void updateCostOfInsuranceData(XatrxModel selectedObj) throws DataAccessException {
		getSqlSession().update("updateXATRX", selectedObj);
	}

	@Override
	public void deleteCostOfInsuranceData(Long seqNumber) throws DataAccessException {
		getSqlSession().delete("deleteXATRX", seqNumber);
	}

}
