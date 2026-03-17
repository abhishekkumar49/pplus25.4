package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CompfaModel;

/* Modifications: T0202 ,PPLUSDEV-4043*/

@ServiceMetaData(functionalId = "rules.company.companyfinancialaccountService")
public interface CompanyFinancialAccountService extends Service {
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<CompfaModel> selectListFromCOMPFA(CompfaModel model, UserContext context) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateCOMPFA(CompfaModel model, UserContext context) throws BusinessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void insertCOMPFA(CompfaModel model, UserContext context) throws BusinessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteCOMPFA(CompfaModel model, UserContext context) throws
	  BusinessException;
	 
}
