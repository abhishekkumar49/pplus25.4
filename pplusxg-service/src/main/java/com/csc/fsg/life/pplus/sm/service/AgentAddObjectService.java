package com.csc.fsg.life.pplus.sm.service;

import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.service.ProducerInitialService;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.copyobject.AgentPersonalCopyObject;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;

public class AgentAddObjectService extends XgObjectService {

	private ProducerInitialService service;

	@Override
	public Object internalService(ServiceParam serviceParam)
			throws BusinessException {
		CopybookData cdata = (CopybookData) getCopybookData().get(0);
		CopyObject copyObject = getCopyObject(cdata.getName(), serviceParam.getUserContext(), cdata.getByteArray());
		
		AgentPersonal agentAddCopyObject =(AgentPersonalCopyObject)copyObject;
		String companyCode = agentAddCopyObject.getCompanyCode();
		serviceParam.getUserContext().setCompanyCode(companyCode);
		service.add(serviceParam, agentAddCopyObject);		
		return null ;
	}

	/**
	 * @return the service
	 */
	public ProducerInitialService getService() {
		return service;
	}

	/**
	 * @param service the service to set
	 */
	public void setService(ProducerInitialService service) {
		this.service = service;
	}

}
