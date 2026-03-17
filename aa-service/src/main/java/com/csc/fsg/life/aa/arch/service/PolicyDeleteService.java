package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.BetrxModel;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;

public interface PolicyDeleteService extends Service {

	public List<BetrxModel> getPolicyDeleteData(UserContext context, BetrxModel model) throws DataAccessException;

	public void insertPolicyDeleteData(UserContext context, BetrxModel model) throws DataAccessException;

	public void updatePolicyDeleteData(UserContext context, BetrxModel model) throws DataAccessException;

	public void deletePolicyDeleteData(UserContext context, Long seqNumber) throws DataAccessException, BusinessException;

	public BetrxModel getPolicyDeleteRecord(UserContext context, Long seqNumber) throws DataAccessException;

	public Long getMaxSequenceNumber(UserContext context) throws DataAccessException;

}
