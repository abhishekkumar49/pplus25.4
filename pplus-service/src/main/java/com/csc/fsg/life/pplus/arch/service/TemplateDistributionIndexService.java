package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.Dists1Model;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;

/* Modifications: T0202, T0199 */

@ServiceMetaData (functionalId="producer.template.distributionService")
public interface TemplateDistributionIndexService extends Service
{

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<CgrpModel> selectListFromCGRP(UserContext userContext, CgrpModel requestModel) throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<PrhiModel> selectListFromPRHI(UserContext userContext, PrhiModel model) throws BusinessException, DataAccessException;
    
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public List<Dists1Model> selectListFromDISTS1(UserContext context, Dists1Model dists1Model) throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public List<DistModel> selectListFromDIST(UserContext context, DistModel distModel) throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.ADD)
	public void insertDIST(UserContext context, DistModel distModel)  throws BusinessException, DataAccessException;
    
	@ServiceMetaData (serviceEventType = ServiceEventType.ADD)
    public void insertDISTS1(UserContext context, Dists1Model dists1Model) throws BusinessException, DataAccessException;
    
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
    public void updateDIST(UserContext context, DistModel distModel) throws BusinessException, DataAccessException;
    
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
    public void updateDISTS1(UserContext context, Dists1Model dists1Model) throws BusinessException, DataAccessException;
    
	@ServiceMetaData (serviceEventType = ServiceEventType.DELETE)
	public void delete2DISTS1(UserContext context, Dists1Model dists1Model) throws BusinessException, DataAccessException;
	
}
