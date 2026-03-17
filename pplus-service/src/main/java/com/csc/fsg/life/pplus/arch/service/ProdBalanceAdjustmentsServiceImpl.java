package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PayeeModel;
import com.csc.fsg.life.pplus.arch.dao.PayeeDAO;
import com.csc.fsg.life.pplus.arch.dao.PayeeDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.BalanceAdjustment;

/* Modifications: T0202 */

@Service("prodBalanceAdjustmentsService")
public class ProdBalanceAdjustmentsServiceImpl extends MasterProducerService
    implements ProdBalanceAdjustmentsService {

	public ProdBalanceAdjustmentsServiceImpl() {
		eventId = "E0191";
	}

    //Add
    public void addBalAdj(ServiceParam param, BalanceAdjustment balanceAdjustment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("FinBalAdjService.add");
        smi.addInputObject(balanceAdjustment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    //Update
    public void updateBalAdj(ServiceParam param, BalanceAdjustment balanceAdjustment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("FinBalAdjService.update");
        smi.addInputObject(balanceAdjustment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    //Delete
    public void deleteBalAdj(ServiceParam param, BalanceAdjustment balanceAdjustment)
    	throws BusinessException, ServiceManagerException
    {
    	masterDeleteBalAdj(param, balanceAdjustment);
    }
    
    // Inquire PAYEE
	public List<PayeeModel> inquirePAYEE(PayeeModel model, UserContext context)
	throws DataAccessException
	{
		List<PayeeModel> result = null;

		PayeeDAO payeeDAO = getPayeeDAO(context);
		result = payeeDAO.selectListFromPAYEE(model);
		
		if (result == null)
			result = new ArrayList<PayeeModel>();

		return result;
	}
	private PayeeDAO getPayeeDAO(UserContext context) {
		return (new PayeeDAOImpl(context));
	}
	
}