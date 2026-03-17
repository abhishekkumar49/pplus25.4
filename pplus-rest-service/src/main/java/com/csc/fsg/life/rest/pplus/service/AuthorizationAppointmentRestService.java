package com.csc.fsg.life.rest.pplus.service;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.AppointmentInput;
import com.csc.fsg.life.rest.pplus.model.AppointmentLoaDeleteInput;
import com.csc.fsg.life.rest.pplus.model.AppointmentLoaUpdateInput;
import com.csc.fsg.life.rest.pplus.response.AppointmentLoaResponse;
import com.csc.fsg.life.rest.pplus.response.AppointmentResponse;

/* Modifications: ENH1323 */

public interface AuthorizationAppointmentRestService {

	public AppointmentResponse getProducerAppointments(RestServiceParam restParam, String companyCode,
			String producerId) throws BusinessException;

	public boolean addProducerAppointment(RestServiceParam restParam, AppointmentInput appointmentInput,
			String decryptedCompanyCode, String decryptedProducerId) throws DataAccessException, BusinessException;

	public AppointmentLoaResponse getProducerAppointmentLoa(RestServiceParam restParam, String decryptedCompanyCode,
			String decryptedProducerId, String apptType, String stateCode)
			throws DataAccessException, BusinessException;
	
	public boolean deleteAppointment(RestServiceParam restParam, String decryptedCompanyCode,
			String decryptedProducerId, String action, AppointmentLoaDeleteInput appointmentLoaDeleteInput)
			throws ServiceManagerException, BusinessException;
	
	public boolean updateProducerAppointmentLoa(RestServiceParam restParam, String decryptedCompanyCode,
			String decryptedProducerId, AppointmentLoaUpdateInput appointmentLoaUpdateInput)
			throws DataAccessException, BusinessException;
}
