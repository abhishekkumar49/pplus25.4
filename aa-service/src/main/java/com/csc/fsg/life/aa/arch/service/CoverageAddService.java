package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.GstrxAgtModel;
import com.csc.fsg.life.aa.arch.bo.GstrxModel;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;

public interface CoverageAddService extends Service{

	public List<GstrxModel> getCoverageAddData(UserContext context, GstrxModel model) throws BusinessException, DataAccessException;
	
	public GstrxModel getCoverageAddRecord(UserContext context, Long seqNumber) throws BusinessException, DataAccessException;
	
	public List<GstrxAgtModel> getCoverageAddAgentData(UserContext context, GstrxAgtModel model) throws BusinessException, DataAccessException;
	
	public void insertCoverageAddData(UserContext context,GstrxModel model) throws DataAccessException ;
	
	public Long getMaxSequenceNumber(UserContext context)throws DataAccessException;
	
	public void addCoverageAddAgentData(UserContext context, GstrxAgtModel model) throws BusinessException, DataAccessException;
	
	public void updateCoverageAddData(UserContext context, GstrxModel selectedObj) throws BusinessException, DataAccessException;
	
	public void deleteCoverageAddAgentData(UserContext context, Long seqNumber) throws BusinessException, DataAccessException;
	
	public void deleteCoverageAddData(UserContext context, Long seqNum) throws DataAccessException, BusinessException;
}
