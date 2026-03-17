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
import com.csc.fsg.life.pplus.arch.bo.BgcheckModel;
import com.csc.fsg.life.pplus.template.bo.ProducerOnBoardingTemplateRecord;

/* Modifications: ENH1247, ENH1250, T0202 */

@ServiceMetaData(functionalId = "producer.template.onboardingtemplateService")
public interface ProducerOnBoardingTemplateService extends Service
{
	
    // Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
    public void add(ServiceParam param, ProducerOnBoardingTemplateRecord producerOnBoardingTemplateRecord)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
    public void update(ServiceParam param, ProducerOnBoardingTemplateRecord producerOnBoardingTemplateRecord)
    	throws BusinessException, ServiceManagerException;
    
    // Delete
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
    public void delete(ServiceParam param, ProducerOnBoardingTemplateRecord producerOnBoardingTemplateRecord)
    	throws BusinessException, ServiceManagerException;
	
	//Inquiry
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<BgcheckModel> selectListFromBGCHECK(BgcheckModel model, UserContext context) 
	throws BusinessException, DataAccessException;

	//Inquiry
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<BgcheckModel> lookupBGCHECK(BgcheckModel model, UserContext context) 
	throws BusinessException, DataAccessException;
}
