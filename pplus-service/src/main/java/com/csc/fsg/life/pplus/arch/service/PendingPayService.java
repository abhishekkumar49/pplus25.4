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
import com.csc.fsg.life.pplus.arch.bo.ApayModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;

/* Modifications: T0202, ENH1291 */

@ServiceMetaData (functionalId="producer.financial.pendingpayService")
public interface PendingPayService extends Service {

	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Inquire next scheduled date from Aprpf Table
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AprpfModel getNextPayDate(AprpfModel model, UserContext context) throws BusinessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<ApayModel> getAllPendingPayRecords(ApayModel apayModel, UserContext context) throws BusinessException, DataAccessException;
}
