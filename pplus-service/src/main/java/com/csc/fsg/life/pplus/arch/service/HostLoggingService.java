package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.VlogModel;
import com.csc.fsg.life.pplus.arch.bo.VlogaModel;
import com.csc.fsg.life.pplus.arch.bo.VlogeModel;
import com.csc.fsg.life.pplus.arch.bo.VlogsModel;
import com.csc.fsg.life.pplus.arch.bo.VlogtModel;

/* Modifications: T0190, PPLUS-659 */

@ServiceMetaData(functionalId = "mainSearch.search.hostlogging")
public interface HostLoggingService 
	extends Service
{
	/**
	 * Fetch the host log items.
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public List<VlogModel> fetchLogItems(ServiceParam param, VlogModel model) throws BusinessException;
    
	/**
	 * Fetch the transaction log items.
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public List<VlogaModel> fetchTransactionLogItems(ServiceParam param, VlogaModel model) throws BusinessException;
	
	/**
	 * Fetch the Maintenance Event log items.
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<VlogsModel> fetchMaintenanceEventLogItems(ServiceParam param, VlogsModel model) throws BusinessException;
    
	/**
	 * Fetch the log items related to business rules.
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public List<VlogtModel> fetchBusinessRuleLogItems(ServiceParam param, VlogtModel model) throws BusinessException;
    
	/**
	 * Fetch the log items related to extracts.
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public List<VlogeModel> fetchExtractLogItems(ServiceParam param, VlogeModel model) throws BusinessException;
    
    /**
     * Clear all log items.
     */
    @ServiceMetaData(transaction=true)
    public void clearLog(ServiceParam param) throws BusinessException;
    
    /**
     * Clear all log items for the given transaction policy number.
     */
    @ServiceMetaData(transaction=true)
    public void clearLogForTransactionPolicyNumber(ServiceParam param, String policyNumber) throws BusinessException;
    
    /**
     * Clear all log items for the given transaction agent id.
     */
    @ServiceMetaData(transaction=true)
    public void clearLogForTransactionAgentId(ServiceParam param, String agentId) throws BusinessException;
    
    /**
     * Clear all log items for the given segment policy number.
     */
    @ServiceMetaData(transaction=true)
    public void clearLogForSegmentPolicyNumber(ServiceParam param, String policyNumber) throws BusinessException;
    
    /**
     * Clear all log items for the given segment agent id.
     */
    @ServiceMetaData(transaction=true)
    public void clearLogForSegmentAgentId(ServiceParam param, String agentId) throws BusinessException;
    
    /**
     * Clear all log items for the given segment agency id.
     */
    @ServiceMetaData(transaction=true)
    public void clearLogForSegmentAgencyId(ServiceParam param, String agencyId) throws BusinessException;
    
    /**
     * Clear all log items for the given segment tax id.
     */
    @ServiceMetaData(transaction=true)
    public void clearLogForSegmentTaxId(ServiceParam param, String taxId) throws BusinessException;

	
}
