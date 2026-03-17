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
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.NpadModel;
import com.csc.fsg.life.pplus.producer.bo.Notepad;

/* Modifications: T0202, ENH1312 */

@ServiceMetaData(functionalId = "producer.maintenance.producerNotepadService")
public interface ProducerNotepadService extends Service
{
	// InquireNotepads
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireNotepads(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// InquireNotepad
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireNotepad(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	 // Add
	@ServiceMetaData (serviceEventType = ServiceEventType.ADD)
    public void add(ServiceParam param, Notepad notepad) throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
    public void update(ServiceParam param, Notepad notepad) throws BusinessException, ServiceManagerException;
    
    // Delete
	@ServiceMetaData (serviceEventType = ServiceEventType.DELETE)
    public void delete(ServiceParam param, Notepad notepad) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public List<DistModel> selectDistIDFromDIST(UserContext context, DistModel distModel) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public NpadModel getNotepadRecord(UserContext context, NpadModel model) throws BusinessException, DataAccessException;
	
}
