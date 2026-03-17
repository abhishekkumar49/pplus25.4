package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.producer.bo.AddressDetailUpdate;

/* Modifications: T0202, ENH1290 */

@ServiceMetaData(functionalId = "producer.template.addresstemplateService")
public interface AddressTemplateMaintenanceService extends Service
{
    
	// Inquire
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
    
    // Add
	@ServiceMetaData (serviceEventType = ServiceEventType.ADD)
    public void add(ServiceParam param, AddressDetail addressDetail)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
    public void updateTemplateForDonot(ServiceParam param, AddressDetailUpdate addressDetailUpdateObj)
    	throws BusinessException, ServiceManagerException;
    
	// Update
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
	public Object updateTemplate(ServiceParam param, AddressDetailUpdate addressDetailUpdateObj)
	    	throws BusinessException, ServiceManagerException;
    // Delete
	@ServiceMetaData (serviceEventType = ServiceEventType.DELETE)
    public void delete(ServiceParam param, AddressDetail addressDetail)
    	throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AprAprPfContractAcrAddrModel> updateProducerAddressFilter(UserContext context, AprAprPfContractAcrAddrModel model)
			throws BusinessException, DataAccessException;
}
