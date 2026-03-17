package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.AbcTrxModel;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;

public interface AssetBasedCommissionService extends Service{
	
	public List<AbcTrxModel> getAbcTrxData(UserContext context,AbcTrxModel model)throws BusinessException, DataAccessException;
	
	public AbcTrxModel getDataByPrimaryKey(UserContext context,Long seqNum)throws BusinessException,DataAccessException;
	
	public void insertAssetBasedCommissionData(UserContext context,AbcTrxModel model) throws DataAccessException ;
	
	public void updateAssetBasedCommissionData(UserContext context, AbcTrxModel model) throws DataAccessException;
	
	public void deleteAssetBasedCommissionData(UserContext context, Long seqNumber) throws BusinessException, DataAccessException;
	
	public Long getMaxSequenceNumber(UserContext context)throws DataAccessException;
}
