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
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.PcrModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustment;

/* Modifications: T0202, ENH1319 */

@ServiceMetaData (functionalId="producer.financial.prodPreCalcAdjustmentsService")
public interface ProdPreCalcAdjustmentsService extends Service
{
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrModel> selectAgentProfileFromACR(UserContext userContext, AcrModel model)throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<ProdfaModel> selectListFromPRODFA(ProdfaModel prodfaModel, UserContext context) throws BusinessException, DataAccessException;
	
    // Add PreCalc
	@ServiceMetaData (serviceEventType = ServiceEventType.ADD)
	public void addPreCalc(ServiceParam param,PreCalculatedAdjustment preCalculatedAdjustment)
	throws BusinessException, ServiceManagerException;

	// Update PreCalc
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
	public void updatePreCalc(ServiceParam param,PreCalculatedAdjustment preCalculatedAdjustment)
	throws BusinessException, ServiceManagerException;
    
    // Delete PreCalc
	@ServiceMetaData (serviceEventType = ServiceEventType.DELETE)
 	public void deletePreCalc(ServiceParam param,PreCalculatedAdjustment preCalculatedAdjustment)
		throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AprpfModel getPaymentMethod(AprpfModel model, UserContext context) throws BusinessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PcrModel> selectListFromPCR(PcrModel pcrModel, UserContext context) throws BusinessException;

}
