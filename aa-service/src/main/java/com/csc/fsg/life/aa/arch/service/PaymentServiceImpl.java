package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.aa.arch.bo.NatrxAgtModel;
import com.csc.fsg.life.aa.arch.bo.NatrxModel;
import com.csc.fsg.life.aa.arch.dao.NatrxAgtDAO;
import com.csc.fsg.life.aa.arch.dao.NatrxDAO;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;

@Service("paymentService")
public class PaymentServiceImpl extends BusinessService implements PaymentService{
	
	@Autowired
	private NatrxDAO natrxDao;

	@Autowired
	private NatrxAgtDAO natrxAgtDao;


	@Override
	public List<NatrxModel> getPaymentData(UserContext userContext, NatrxModel natrxModel)throws BusinessException, DataAccessException {
		if(natrxModel.getRetAgentID()!=null && !natrxModel.getRetAgentID().isEmpty())
			return natrxDao.selectPaymentRecordsfromNATRXandNATR_AGT(natrxModel);
		else
			return natrxDao.selectPaymentRecordsfromNATRX(natrxModel);
		
	}

	@Override
	public NatrxModel getPaymentDataByPrimarykey(UserContext userContext, Long seqNum)throws BusinessException, DataAccessException {
		return natrxDao.selectPaymentRecordByPrimeryKey(seqNum);
	}

	@Override
	public void insertPaymentData(UserContext context, NatrxModel model) throws DataAccessException {
		natrxDao.insertPaymentData(model);
	}
	
	@Override
	public Long getMaxSequenceNumber(UserContext context) throws DataAccessException {
		return natrxDao.selectMaxSequenceNumber();
	}
	
	@Override
	public void addPaymentCommissionData(UserContext context, NatrxAgtModel model) throws DataAccessException {
		natrxAgtDao.insertPaymentCommissionData(model);
	}
	
	@Override
	public void updatePaymentData(UserContext context, NatrxModel model) throws DataAccessException {
		natrxDao.updatePaymentData(model);
	}
	
	@Override
	public void deletePaymentCommissionData(UserContext context, Long seqNumber)
			throws DataAccessException, BusinessException {
		natrxAgtDao.deletePaymentCommissionData(seqNumber);
	}
	
	@Override
	public List<NatrxAgtModel> getRetCommissionData(UserContext context, NatrxAgtModel model)
			throws DataAccessException {
		return natrxAgtDao.selectRetCommissionRecordsFromNATRX_AGT(model);
	}
	
	@Override
	public void deletePaymentData(UserContext context, Long seqNumber)
			throws DataAccessException, BusinessException {
		natrxDao.deletePaymentData(seqNumber);
	}
}
