package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.aa.arch.bo.XatrxModel;
import com.csc.fsg.life.aa.arch.dao.XatrxDao;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;

@Service("costOfInsuranceService")
public class CostOfInsuranceServiceImpl extends BusinessService implements CostOfInsuranceService {

	@Autowired
	private XatrxDao xatrxDao;
	
	@Override
	public List<XatrxModel> getCostOfInsuranceData(UserContext context, XatrxModel model) throws DataAccessException {
		return xatrxDao.selectCostOfInsuranceRecordsFromXATRX(model);
	}

	@Override
	public XatrxModel getCostOfInsuranceRecordByKey(UserContext context, Long seqNum) throws DataAccessException {
		return xatrxDao.selectCostOfInsuranceRecordByPrimaryKey(seqNum);
	}
	
	@Override
	public void insertCostOfInsuranceData(UserContext context, XatrxModel model) throws DataAccessException {
		xatrxDao.insertCostOfInsuranceData(model);
	}
	
	@Override
	public void updateCostOfInsuranceData(UserContext context, XatrxModel model) throws DataAccessException {
		xatrxDao.updateCostOfInsuranceData(model);
	}
	
	@Override
	public void deleteCostOfInsuranceData(UserContext context, Long seqNumber)
			throws DataAccessException, BusinessException {
		xatrxDao.deleteCostOfInsuranceData(seqNumber);
	}
	
	@Override
	public Long getMaxSequenceNumber(UserContext context) throws DataAccessException {
		return xatrxDao.selectMaxSequenceNumber();
	}

}
