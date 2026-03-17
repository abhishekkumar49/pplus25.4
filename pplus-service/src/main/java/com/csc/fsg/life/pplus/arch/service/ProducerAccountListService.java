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
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.CovcommModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PolhierModel;
import com.csc.fsg.life.pplus.arch.bo.PolhierPcrCovcommPolhies1Pcrs3Model;

/* Modifications: T0202, ENH1267, PPLUS-2164, PPLUS-2156  */

/**
 * This class provides services to the Account Number List page.
 */
@ServiceMetaData(functionalId = "producer.performance.accountlistService")
public interface ProducerAccountListService extends Service {

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public Object findPolicy(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	/**
	 * Retrieve a list of POLHIER table rows matching values in <em>model</em>.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated search input data.
	 * 
	 * @return A list of POLHIER table rows matching values in <em>model</em>.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PolhierModel> getAccounts(ServiceParam param, PolhierModel model) throws BusinessException;
	
	/**
	 * Fetches a list of APR records based on Master Agent ID
	 * 
	 * @param userContext
	 *            User session-specific run-time information
	 * @param requestData
	 *            Object containing query parameters
	 * @return List containing APR records
	 * @throws DataAccessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AprModel> selectByMstrAgtIdFromAPR(UserContext userContext, AprModel aprModel) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PolhierModel> getPolicyProducerGrpListByCompanyCodeAgentIdFromPOLHIER(UserContext context, PolhierModel model)
			throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<CovcommModel> inquireCOVCOMM(CovcommModel covcommModel, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PolhierPcrCovcommPolhies1Pcrs3Model> getAgentCOVCOMMPolicy(UserContext context, PolhierPcrCovcommPolhies1Pcrs3Model model)
			throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PolhierPcrCovcommPolhies1Pcrs3Model> getAgentPCRPolicy(UserContext context, PolhierPcrCovcommPolhies1Pcrs3Model model)
			throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PolhierPcrCovcommPolhies1Pcrs3Model> getPolicyListByServicingAgentId(UserContext context, PolhierPcrCovcommPolhies1Pcrs3Model model)
			throws BusinessException, DataAccessException;
	
}