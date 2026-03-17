package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.AatrxModel;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;

public interface AdvanceService extends Service {

	public List<AatrxModel> getAdvanceData(UserContext context, AatrxModel model) throws DataAccessException;

	public AatrxModel getAdvanceRecordByKey(UserContext context, Long seqNumber) throws DataAccessException;
	
	public void insertAdvanceRecord(UserContext context,AatrxModel model) throws BusinessException,DataAccessException;
	
	public void updateAdvanceRecord(UserContext context,AatrxModel selectedObj) throws BusinessException,DataAccessException;
	
	public void deleteAdvanceRecord(UserContext context,Long seqNumber) throws BusinessException,DataAccessException;
	
	public Long getMaxSeqNumFromAdvance(UserContext context)throws BusinessException,DataAccessException;

}
