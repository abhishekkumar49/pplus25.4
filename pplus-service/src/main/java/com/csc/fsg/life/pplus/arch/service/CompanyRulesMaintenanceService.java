package com.csc.fsg.life.pplus.arch.service;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.office.bo.CompanyRules;

/* Modifications: ENH1154, T0202 */

@ServiceMetaData (functionalId="rules.company.companyrulesService")
public interface CompanyRulesMaintenanceService extends Service {

	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, CompanyRules companyRules) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public CompModel getUpdateModeIndicator(ServiceParam param, CompModel model) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public CompModel getAppointmentIndicator(UserContext context, CompModel model) throws BusinessException, DataAccessException;
}
