/*
 * Modifications: ENH1243
 */
package com.csc.fsg.life.pplus.sm.service;

import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.service.PayOnDemandService;
import com.csc.fsg.life.pplus.producer.bo.PayOnDemandRecord;
import com.csc.fsg.life.pplus.producer.copyobject.PayOnDemandRecordCopyObject;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgCopyobjectService;

public class PayOnDemandPaymentObjectService extends XgCopyobjectService  
{
	private PayOnDemandService service;
	
	/**
	 * PayOnDemandService service
	 * 
	 * @param ServiceParam	
	 * @throws BusinessException
	 */
	public Object internalService(ServiceParam param) throws BusinessException 
    {
    	CopybookData cdata = getCopybookData().get(0);
		CopyObject copyObject = getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());
		
		PayOnDemandRecord payOnDemand =(PayOnDemandRecordCopyObject)copyObject;
		String companyCode = payOnDemand.getCompanyCode();
		param.getUserContext().setCompanyCode(companyCode);
		service.add(param, payOnDemand);
			
		Object obj = new Object();
		return obj ;
    }
	
	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	
	public PayOnDemandService getService() {

		return service;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */

	public void setService(PayOnDemandService service) {

		this.service = service;
	}
}
