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
import com.csc.fsg.life.pplus.arch.bo.Dtrxs2Model;
import com.csc.fsg.life.pplus.arch.bo.PcrPcrs3PolhierModel;
import com.csc.fsg.life.pplus.arch.bo.PprModel;
import com.csc.fsg.life.pplus.producer.bo.MassPolicyProducerOfficeChange;

/* Modifications: ENH1271, ENH0789 */

/**
 * This class provides services to the Mass Policy Producer Change page.
 */
@ServiceMetaData(functionalId = "producer.performance.massPolicyProducerOfficeChangeService")
public interface MassPolicyProducerOfficeChangeService extends Service {
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PcrPcrs3PolhierModel> getPolicyListByServicingOffice(UserContext context, PcrPcrs3PolhierModel model)
			throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PcrPcrs3PolhierModel> getPolicyListByServicingProducer(UserContext context, PcrPcrs3PolhierModel model)
			throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PcrPcrs3PolhierModel> getPolicyListByHierarchyProducer(UserContext context, PcrPcrs3PolhierModel model)
			throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AcrModel getHierarchyLevel(UserContext context, AcrModel model) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Dtrxs2Model getMaxSequenceId(UserContext context) throws BusinessException, DataAccessException;
	
	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
    public void add(ServiceParam param, MassPolicyProducerOfficeChange massPolicyProducerOfficeChange)
    	throws BusinessException, ServiceManagerException;
	
    // Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
    public void update(ServiceParam param, MassPolicyProducerOfficeChange massPolicyProducerOfficeChange)
    	throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PcrPcrs3PolhierModel> getPolicyListByTeamId(UserContext context, PcrPcrs3PolhierModel model)
			throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PprModel> getPprListByTeamId(UserContext context, PprModel model)
			throws BusinessException, DataAccessException;
	
}