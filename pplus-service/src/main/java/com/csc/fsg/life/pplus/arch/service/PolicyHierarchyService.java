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
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_schemaModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PolhierModel;
import com.csc.fsg.life.pplus.arch.bo.Pprs1Model;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="policy.maintain.compensationAccumulators")
public interface PolicyHierarchyService extends Service {
	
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
	
	// Inquire PPRS1
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Pprs1Model> selectListFromPPRS1(Pprs1Model model, UserContext userContext) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireProducerHierarchy(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Flexible_compensation_schemaModel getSchemaNameBySchemaId(Flexible_compensation_schemaModel model,  ServiceParam param) throws BusinessException, DataAccessException;
}
