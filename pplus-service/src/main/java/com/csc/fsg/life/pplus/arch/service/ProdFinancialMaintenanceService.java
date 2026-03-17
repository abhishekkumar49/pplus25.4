package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.FinancialMaintenance;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="producer.financial.prodFinancialMaintenanceService")
public interface ProdFinancialMaintenanceService extends Service
{
    // Add Fin Main
	@ServiceMetaData (serviceEventType = ServiceEventType.ADD)
	public void addFinMain(ServiceParam param,FinancialMaintenance financialMaintenance)
	throws BusinessException, ServiceManagerException;

    // Update Fin Main
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
	public void updateFinMain(ServiceParam param,FinancialMaintenance financialMaintenance)
	throws BusinessException, ServiceManagerException;

	// Delete Fin Main
	@ServiceMetaData (serviceEventType = ServiceEventType.DELETE)
	public void deleteFinMain(ServiceParam param,FinancialMaintenance financialMaintenance)
		throws BusinessException, ServiceManagerException;
	
}
