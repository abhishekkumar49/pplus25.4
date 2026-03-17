package com.csc.fsg.life.aa.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.XttrxModel;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;

public interface TerminationService extends Service {

	public Long getMaxSequenceNumber(UserContext context) throws DataAccessException, BusinessException;

	public XttrxModel getPolicyTerminationRecord(UserContext context, Long seqNumber) throws DataAccessException, BusinessException;

	public void deletePolicyTerminationData(UserContext context, Long seqNumber) throws DataAccessException, BusinessException;

	public void updatePolicyTerminationData(UserContext context, XttrxModel model) throws DataAccessException, BusinessException;

	public void insertPolicyTerminationData(UserContext context, XttrxModel model) throws DataAccessException, BusinessException;

	public List<XttrxModel> getPolicyTerminationData(UserContext context, XttrxModel model) throws DataAccessException, BusinessException;

}
