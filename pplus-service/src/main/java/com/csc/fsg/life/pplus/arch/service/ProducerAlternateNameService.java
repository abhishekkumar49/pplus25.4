package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.ProducerAlternateNamesNameRecords;

/* Modifications: ENH1260, T0202 */

@ServiceMetaData(functionalId = "producer.maintenance.demographics.producerAlternateNameService")
public interface ProducerAlternateNameService extends Service {

	// Update Alternate Names
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateProdAltNames(ServiceParam param, ProducerAlternateNamesNameRecords prodAltNames) throws BusinessException, ServiceManagerException;
	
	// Add Alternate Names
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addProdAltNames(ServiceParam param, ProducerAlternateNamesNameRecords prodAltNames) throws BusinessException, ServiceManagerException;
	
	// Delete Alternate Names
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void deleteProdAltNames(ServiceParam param, ProducerAlternateNamesNameRecords prodAltNames) throws BusinessException, ServiceManagerException;
	
	 // Inquire for Producer Alternate Names
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public Object inquire(ServiceParam param, InquiryRequest altNamesInquiryRequest) throws BusinessException, ServiceManagerException;

}
