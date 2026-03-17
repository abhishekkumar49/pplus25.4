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
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.ErrorEvent;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.bo.Rtrxs2TobroModel;
import com.csc.fsg.life.pplus.arch.bo.TobroModel;

/* Modifications: T0202, ENH1273, ENH1291 */

@ServiceMetaData (functionalId="reports.error.errorEventsService")
public interface ErrorEventsService extends Service {

	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Delete
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void delete(ServiceParam param, ErrorEvent errorEvent) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteTrxFromRtrx(RtrxModel model, UserContext context) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<RtrxModel> SelectListFromRtrx(RtrxModel model, UserContext context) throws BusinessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<RtrxModel> getAllErrorEventRecords(RtrxModel requestData, UserContext context) throws BusinessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<TobroModel> selectErrorMessagesFromTOBROByErrorCodes(TobroModel model, UserContext context) throws BusinessException;
	
	// Pending Events Inquiry
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public Object inquiryTrxArea(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Producer findProducer(ServiceParam param, Producer producer) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object findPolicy(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireAgent(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AgencyModel selectByPrimaryKey(UserContext context, AgencyModel requestModel)throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Rtrxs2TobroModel> selectListFromRtrxs2Tobro(UserContext context, Rtrxs2TobroModel model)throws BusinessException, DataAccessException;

}
