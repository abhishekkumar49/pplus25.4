package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.NatrxAgtModel;
import com.csc.fsg.life.aa.arch.bo.NatrxModel;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;

public interface PaymentService extends Service{
	
	public List<NatrxModel> getPaymentData(UserContext userContext,NatrxModel natrxModel)throws BusinessException, DataAccessException;
	
	public NatrxModel getPaymentDataByPrimarykey(UserContext userContext,Long seqNum)throws BusinessException, DataAccessException;

	public void insertPaymentData(UserContext context,NatrxModel model) throws DataAccessException ;

	public Long getMaxSequenceNumber(UserContext context)throws DataAccessException;
	
	public void addPaymentCommissionData(UserContext context, NatrxAgtModel model) throws BusinessException, DataAccessException;
	
	public void updatePaymentData(UserContext context, NatrxModel selectedObj) throws BusinessException, DataAccessException;
	
	public void deletePaymentCommissionData(UserContext context, Long seqNumber) throws BusinessException, DataAccessException;
	
	public List<NatrxAgtModel> getRetCommissionData(UserContext context, NatrxAgtModel model) throws BusinessException, DataAccessException;

	public void deletePaymentData(UserContext context, Long seqNumber) throws BusinessException, DataAccessException;
}
