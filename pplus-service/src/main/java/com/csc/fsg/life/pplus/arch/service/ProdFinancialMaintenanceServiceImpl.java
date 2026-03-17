package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.FinancialMaintenance;

/* Modifications: T0202 */

@Service("prodFinancialMaintenanceService")
public class ProdFinancialMaintenanceServiceImpl extends MasterProducerService
    implements ProdFinancialMaintenanceService
{

	public ProdFinancialMaintenanceServiceImpl() {
		eventId = "E0191";
	}
	
    // Add
    public void addFinMain(ServiceParam param, FinancialMaintenance financialMaintenance)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0192", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ProdFinMaintenanceService.add");
        smi.addInputObject(financialMaintenance);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void updateFinMain(ServiceParam param, FinancialMaintenance financialMaintenance)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0192", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProdFinMaintenanceService.update");
        smi.addInputObject(financialMaintenance);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void deleteFinMain(ServiceParam param, FinancialMaintenance financialMaintenance)
    	throws BusinessException, ServiceManagerException
    {
    	masterDeleteFinMain(param, financialMaintenance);
    }
}
