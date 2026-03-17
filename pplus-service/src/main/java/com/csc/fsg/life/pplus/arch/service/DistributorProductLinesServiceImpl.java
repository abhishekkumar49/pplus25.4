package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Distributor_product_lineModel;
import com.csc.fsg.life.pplus.arch.dao.Distributor_product_lineDAO;
import com.csc.fsg.life.pplus.arch.dao.Distributor_product_lineDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.DistributorProdLineRecord;


@Service("distributorProductLinesService")
public class DistributorProductLinesServiceImpl extends BusinessService
    implements DistributorProductLinesService
{
	
	public DistributorProductLinesServiceImpl() {
		eventId = "E0003";
	}
    

	@Override
	public List getDistributorProductLineList(UserContext userContext,
			Distributor_product_lineModel model) {
		return getDistributor_product_lineDao(userContext).selectListFromDISTRIBUTOR_PRODUCT_LINE(model);
	}

	/**
	 * Add Distributor Product Line
	 * 
	 * @param context
	 *            User session-specific run-time information.
	 * 
	 * @param model
	 *            Encapsulated input data to be added to DISTRIBUTOR_PRODUCT_LINE.
	 *            
	 * @return 
	 * 
	 * @exception DataAccessException
	 */
	public void addDistributorProductLine(ServiceParam param,
			DistributorProdLineRecord distributorProdLineRecord) throws BusinessException, ServiceManagerException{
		// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("distributorProductLinesService.add");
        smi.addInputObject(distributorProdLineRecord);

		// invoke the event using Service Manager
    	invoke(param, smi);
	}

	/**
	 * 
	 */
	public void deleteDistributorProductLine(ServiceParam param,
			DistributorProdLineRecord distributorProdLineRecord) throws ServiceManagerException, BusinessException {
		// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("distributorProductLinesService.delete");
        smi.addInputObject(distributorProdLineRecord);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
		
	}
	
	private Distributor_product_lineDAO getDistributor_product_lineDao(UserContext context) {
		return (new Distributor_product_lineDAOImpl(context));
	}

	
}
