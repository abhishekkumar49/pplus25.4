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
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.FinraModel;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerFinraLicenseSegment;

/**
 *  Modification ENH905B, T0202, ENH1312 
 */
@ServiceMetaData (functionalId = "producer.maintenance.producerauthorizationfinraService")
public interface ProducerAuthorizationFinraService extends Service
{
    //Inquires the Index
    @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public List<FinraModel> getFinraIndex(FinraModel model, UserContext context)
	throws BusinessException;
    
    //Inquires Detail fields from Apptloa Table
    @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public FinraModel getFinraDetails(FinraModel model,PPlusUserContext context)
	throws BusinessException;
   
    // Add
    @ServiceMetaData (serviceEventType = ServiceEventType.ADD)
    public void add(ServiceParam param, ProducerFinraLicenseSegment producerFinraLicenseSegment)
    	throws BusinessException, ServiceManagerException;
    
    @ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
    public void update(ServiceParam param, ProducerFinraLicenseSegment producerFinraLicenseSegment)
	throws BusinessException, ServiceManagerException;
    
    @ServiceMetaData (serviceEventType = ServiceEventType.DELETE)
    public void delete(ServiceParam param, ProducerFinraLicenseSegment producerFinraLicenseSegment)
	throws BusinessException, ServiceManagerException;
    
    @ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) 
	throws BusinessException, DataAccessException;
    
    @ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
   	public FinraModel getAmiFinraRecordbyKeyFields(UserContext context,FinraModel model)
   			throws BusinessException, DataAccessException;
	
}
