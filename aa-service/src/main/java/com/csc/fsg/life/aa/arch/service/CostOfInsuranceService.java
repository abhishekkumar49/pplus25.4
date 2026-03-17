package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.XatrxModel;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;

public interface CostOfInsuranceService extends Service{

	public List<XatrxModel> getCostOfInsuranceData(UserContext context, XatrxModel model) throws BusinessException, DataAccessException;

	public XatrxModel getCostOfInsuranceRecordByKey(UserContext context, Long seqNum) throws BusinessException, DataAccessException;
	
	public void insertCostOfInsuranceData(UserContext context,XatrxModel model) throws BusinessException, DataAccessException ;
	
	public void updateCostOfInsuranceData(UserContext context, XatrxModel model) throws BusinessException, DataAccessException;
	
	public void deleteCostOfInsuranceData(UserContext context, Long seqNumber) throws BusinessException, DataAccessException;
	
	public Long getMaxSequenceNumber(UserContext context)throws BusinessException, DataAccessException;
}
