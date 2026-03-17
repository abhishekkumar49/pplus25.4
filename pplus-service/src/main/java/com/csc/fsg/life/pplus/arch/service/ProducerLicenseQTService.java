package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.ApptctyModel;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModel;
import com.csc.fsg.life.pplus.arch.bo.ContedModel;
import com.csc.fsg.life.pplus.arch.bo.FinraModel;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="producer.maintain.licenseQTService")
public interface ProducerLicenseQTService extends Service
{
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List <LicloaModel> selectListFromLICLOA(UserContext userContext,
			LicloaModel licloaModel) throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<ApptloaModel> selectListFromAPPTLOA(UserContext userContext,
			ApptloaModel apptloaModel) throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<FinraModel> selectListFromFINRA(UserContext userContext,
			FinraModel finraModel) throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<ContedModel> selectListFromCONTED(UserContext userContext,
			ContedModel contedModel) throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<ApptctyModel> selectListFromAPPTCTY(UserContext userContext,
			ApptctyModel apptctyModel) throws BusinessException, DataAccessException;

}
