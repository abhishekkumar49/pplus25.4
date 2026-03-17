package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;
import com.csc.fsg.life.pplus.arch.bo.Prhis1Model;

/* Modifications: T0202 */

@ServiceMetaData(functionalId = "rules.product.hierachyService")
public interface ProductHierarchyIndexService extends Service {

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PrhiModel> selectListFromPRHI(UserContext userContext, PrhiModel model) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Prhis1Model> selectListFromPRHIS1(UserContext userContext, Prhis1Model model) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void insertPRHI(UserContext userContext, PrhiModel prhiModel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updatePRHI(UserContext userContext, PrhiModel prhiModel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void insertPRHIS1(UserContext userContext, Prhis1Model prhis1TempModel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updatePRHIS1(UserContext userContext, Prhis1Model prhis1TempModel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deletePRHIS1(UserContext userContext, Prhis1Model prhis1TempModel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deletePRHI(UserContext userContext, PrhiModel prhiModel) throws BusinessException, DataAccessException;
}
