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
import com.csc.fsg.life.pplus.arch.bo.ApptModel;
import com.csc.fsg.life.pplus.arch.bo.ApptctyModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.producer.bo.ProducerCountyAppointmentSegment;

/**
 *  Modification ENH905B, T0202, ENH1323
 */
@ServiceMetaData (functionalId = "producer.maintenance.producerauthorizationcountyService")
public interface ProducerAuthorizationCountyService extends Service
{
	@ServiceMetaData (serviceEventType=ServiceEventType.ADD)
    public void add(ServiceParam param, ProducerCountyAppointmentSegment producerCountyAppointmentSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData (serviceEventType=ServiceEventType.UPDATE)
    public void update(ServiceParam param, ProducerCountyAppointmentSegment producerCountyAppointmentSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Delete
	@ServiceMetaData (serviceEventType=ServiceEventType.DELETE)
    public void delete(ServiceParam param, ProducerCountyAppointmentSegment producerCountyAppointmentSegment)
    	throws BusinessException, ServiceManagerException;
    
    // inquire county List
	@ServiceMetaData (serviceEventType=ServiceEventType.INQUIRY)
    public List<ApptctyModel> inquireSelectListFromAPPTCTY(ApptctyModel model, UserContext context)
	throws BusinessException, DataAccessException;
    
    //Inquires a unique County Record
	@ServiceMetaData (serviceEventType=ServiceEventType.INQUIRY)
    public ApptctyModel getApptctyPrimaryDetails(ApptctyModel model,UserContext context)
	throws BusinessException;
    
 // inquire Apptlist
	@ServiceMetaData (serviceEventType=ServiceEventType.INQUIRY)
    public List<ApptModel> inquireAPPT(ApptModel model, UserContext context)
	throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) 
	throws BusinessException, DataAccessException;
	
	//Inquires a unique County Record
	@ServiceMetaData (serviceEventType=ServiceEventType.INQUIRY)
	public ApptctyModel getApptctyPrimaryDetailsForAPI(ApptctyModel model,UserContext context)
	throws BusinessException;
}
