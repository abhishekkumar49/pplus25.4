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
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.DebtManagementGroupModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.NpadModel;

/* Modifications: T0202, ENH1148 */

@ServiceMetaData (functionalId="producer.maintenance.producersummaryService")
public interface ProducerSummaryService extends Service
{
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<NpadModel> inquireNPAD(NpadModel model, UserContext context)
	throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireProducerSummaryRecord(ServiceParam param, InquiryRequest InquiryRequest)
	throws BusinessException, ServiceManagerException;
	
	 @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	 public List<AcrModel> selectListFromACR(AcrModel acrmodel, UserContext userContext)
	 throws BusinessException, DataAccessException;
	 
	 @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public DebtManagementGroupModel getDebtManagementGroupName(UserContext context, DebtManagementGroupModel requestModel) 
			throws BusinessException, DataAccessException;
	
}
