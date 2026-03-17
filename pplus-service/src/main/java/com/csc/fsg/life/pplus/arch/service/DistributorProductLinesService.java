package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Distributor_product_lineModel;
import com.csc.fsg.life.pplus.producer.bo.DistributorProdLineRecord;

/* Modifications: T0202 */

@ServiceMetaData (functionalId = "producer.maintenance.AuthorizationService")
public interface DistributorProductLinesService extends Service
{
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List getDistributorProductLineList(UserContext userContext,
			Distributor_product_lineModel model);

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addDistributorProductLine(ServiceParam param,
			DistributorProdLineRecord model)throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteDistributorProductLine(ServiceParam param,
			DistributorProdLineRecord distributorProdLineRecord) throws ServiceManagerException, BusinessException;
}
