package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;
import com.csc.fsg.life.pplus.arch.bo.PrcgxModel;
import com.csc.fsg.life.pplus.arch.bo.PrcgxPrhiModel;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;

/* Modifications: T0202,PPLUSDEV-21568 */

@ServiceMetaData (functionalId="rules.product.productgroupService")
public interface ProductGroupIndexService extends Service
{
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<PrcgxPrhiModel> selectListFromPrcgxPrhi(UserContext userContext, PrcgxPrhiModel model)
	throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.DELETE)
	public void deletePRCGX(UserContext userContext, PrcgxModel model)
	throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<PrcgxModel> selectDistinctCompElementFromPRCGX(UserContext userContext, PrcgxModel model)
	throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.ADD)
	public void insertPRCGX(UserContext userContext, PrcgxModel prcgxModel)
	throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<CgrpModel> selectListFromCGRP(UserContext userContext, CgrpModel requestModel)
	throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<PrhiModel> selectListFromPRHI(UserContext userContext, PrhiModel model) 
	throws BusinessException, DataAccessException;
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<PrhiModel> selectPlanCodeListFromPrhi(UserContext userContext, PrhiModel model)
	throws BusinessException, DataAccessException;

}
