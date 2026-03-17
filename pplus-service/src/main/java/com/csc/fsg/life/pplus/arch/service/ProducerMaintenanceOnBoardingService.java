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
import com.csc.fsg.life.pplus.arch.bo.BgcextModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.ProducerOnBoardingRecord;

/* Modifications: ENH1247, PPLUS-313, T0202 */

@ServiceMetaData(functionalId = "producer.maintenance.onboardingService")
public interface ProducerMaintenanceOnBoardingService extends Service
{
	
	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
    
    // Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
    public void add(ServiceParam param, ProducerOnBoardingRecord producerOnBoardingRecord)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
    public void update(ServiceParam param, ProducerOnBoardingRecord producerOnBoardingRecord)
    	throws BusinessException, ServiceManagerException;
    
    // Delete
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
    public void delete(ServiceParam param, ProducerOnBoardingRecord producerOnBoardingRecord)
    	throws BusinessException, ServiceManagerException;
	
	 // Insert data in BGCEXT table for extract
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void insertExtractData(BgcextModel model, UserContext context)
	throws BusinessException;
	
	//Select Data from BGCEXT table
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<BgcextModel> selectListFromBGCEXT(BgcextModel model, UserContext context) 
	throws BusinessException, DataAccessException;
}
