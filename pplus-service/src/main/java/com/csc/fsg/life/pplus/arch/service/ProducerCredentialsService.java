package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AppointmentApptLoaMprLicenseModel;
import com.csc.fsg.life.pplus.arch.bo.ContedMprModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseLicLoaMprModel;

/* Modifications: ENH1246, T0202 */

@ServiceMetaData (functionalId = "reports.producer.producerCredentialsService")
public interface ProducerCredentialsService extends Service {

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<ContedMprModel> getContedReport(ContedMprModel model, UserContext context) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<LicenseLicLoaMprModel> getLicenseReport(LicenseLicLoaMprModel model, UserContext context) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AppointmentApptLoaMprLicenseModel> getAppointmentReport(AppointmentApptLoaMprLicenseModel model, UserContext context)
			throws BusinessException, DataAccessException;
	
}
