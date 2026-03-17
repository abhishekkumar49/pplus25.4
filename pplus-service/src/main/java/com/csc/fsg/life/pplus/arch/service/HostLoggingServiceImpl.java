package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.VlogModel;
import com.csc.fsg.life.pplus.arch.bo.VlogaModel;
import com.csc.fsg.life.pplus.arch.bo.VlogeModel;
import com.csc.fsg.life.pplus.arch.bo.VlogsModel;
import com.csc.fsg.life.pplus.arch.bo.VlogtModel;
import com.csc.fsg.life.pplus.arch.dao.VlogDAO;
import com.csc.fsg.life.pplus.arch.dao.VlogDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.VlogaDAO;
import com.csc.fsg.life.pplus.arch.dao.VlogaDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.VlogeDAO;
import com.csc.fsg.life.pplus.arch.dao.VlogeDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.VlogsDAO;
import com.csc.fsg.life.pplus.arch.dao.VlogsDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.VlogtDAO;
import com.csc.fsg.life.pplus.arch.dao.VlogtDAOImpl;

/* Modifications: T0190, PPLUS-659 */

@Service("hostLoggingService")
public class HostLoggingServiceImpl 
	extends BusinessService
    implements HostLoggingService
{
    
	/**
	 * Fetch the host log items.
	 */
    public List<VlogModel> fetchLogItems(ServiceParam param, VlogModel model) throws BusinessException
    {
    	UserContext userContext = param.getUserContext();
    	VlogDAO dao = new VlogDAOImpl(userContext);
    	return dao.selectListFromVLOG(model);
    }
    
	/**
	 * Fetch the transaction log items.
	 */
    public List<VlogaModel> fetchTransactionLogItems(ServiceParam param, VlogaModel model) throws BusinessException
    {
    	UserContext userContext = param.getUserContext();
    	VlogaDAO dao = new VlogaDAOImpl(userContext);
    	return dao.selectListFromVLOGA(model);
    }
    
    /**
	 * Fetch the Maintenance Event log items.
	 */
    public List<VlogsModel> fetchMaintenanceEventLogItems(ServiceParam param, VlogsModel model) throws BusinessException
    {
    	UserContext userContext = param.getUserContext();
    	VlogsDAO dao = new VlogsDAOImpl(userContext);
    	return dao.selectListFromVLOGS(model);
    }
    
	/**
	 * Fetch the log items related to business rules.
	 */
    public List<VlogtModel> fetchBusinessRuleLogItems(ServiceParam param, VlogtModel model) throws BusinessException
    {
    	UserContext userContext = param.getUserContext();
    	VlogtDAO dao = new VlogtDAOImpl(userContext);
    	return dao.selectListFromVLOGT(model);
    }
    
	/**
	 * Fetch the log items related to extracts.
	 */
    public List<VlogeModel> fetchExtractLogItems(ServiceParam param, VlogeModel model) throws BusinessException
    {
    	UserContext userContext = param.getUserContext();
    	VlogeDAO dao = new VlogeDAOImpl(userContext);
    	return dao.selectListFromVLOGE(model);
    }
    
    /**
     * Clear all log items.
     */
    public void clearLog(ServiceParam param) throws BusinessException
    {
    	UserContext userContext = param.getUserContext();
    	
    	// delete VLOGT
    	VlogtDAO vlogtDao = new VlogtDAOImpl(userContext);
    	vlogtDao.deleteVLOGT();
    	
    	// delete VLOGE
    	VlogeDAO vlogeDao = new VlogeDAOImpl(userContext);
    	vlogeDao.deleteVLOGE();
    	
    	// delete VLOGA
    	VlogaDAO vlogaDao = new VlogaDAOImpl(userContext);
    	vlogaDao.deleteVLOGA();
    	
    	// delete VLOGS
    	VlogDAO vlogDao = new VlogDAOImpl(userContext);
    	vlogDao.deleteVLOG();
    	
    	// delete VLOG
    	VlogsDAO vlogsDao = new VlogsDAOImpl(userContext);
    	vlogsDao.deleteVLOGS();
    }
    
    /**
     * Clear all log items for the given transaction policy number.
     */
    @ServiceMetaData(transaction=true)
    public void clearLogForTransactionPolicyNumber(ServiceParam param, String policyNumber) throws BusinessException
    {
    	UserContext userContext = param.getUserContext();
    	
    	// delete VLOGT
    	VlogtDAO vlogtDao = new VlogtDAOImpl(userContext);
    	vlogtDao.deleteVLOGTForVLOGAPolicyNumber(policyNumber);
    	
    	// delete VLOGE
    	VlogeDAO vlogeDao = new VlogeDAOImpl(userContext);
    	vlogeDao.deleteVLOGEForVLOGAPolicyNumber(policyNumber);
    	
    	// delete VLOG
    	VlogDAO vlogDao = new VlogDAOImpl(userContext);
    	vlogDao.deleteVLOGForVLOGAPolicyNumber(policyNumber);
    	
    	// delete VLOGA
    	VlogaDAO vlogaDao = new VlogaDAOImpl(userContext);
    	vlogaDao.deleteVLOGAForPolicyNumber(policyNumber);
    	
    }
    
    /**
     * Clear all log items for the given transaction agent id.
     */
    @ServiceMetaData(transaction=true)
    public void clearLogForTransactionAgentId(ServiceParam param, String agentId) throws BusinessException
    {
    	UserContext userContext = param.getUserContext();
    	
    	// delete VLOGT
    	VlogtDAO vlogtDao = new VlogtDAOImpl(userContext);
    	vlogtDao.deleteVLOGTForVLOGAAgentId(agentId);
    	
    	// delete VLOGE
    	VlogeDAO vlogeDao = new VlogeDAOImpl(userContext);
    	vlogeDao.deleteVLOGEForVLOGAAgentId(agentId);
    	
    	// delete VLOG
    	VlogDAO vlogDao = new VlogDAOImpl(userContext);
    	vlogDao.deleteVLOGForVLOGAAgentId(agentId);
    	
    	// delete VLOGA
    	VlogaDAO vlogaDao = new VlogaDAOImpl(userContext);
    	vlogaDao.deleteVLOGAForAgentId(agentId);
    	
    }
    
    /**
     * Clear all log items for the given segment policy number.
     */
    @ServiceMetaData(transaction=true)
    public void clearLogForSegmentPolicyNumber(ServiceParam param, String policyNumber) throws BusinessException
    {
    	UserContext userContext = param.getUserContext();
    	
    	// delete VLOGT
    	VlogtDAO vlogtDao = new VlogtDAOImpl(userContext);
    	vlogtDao.deleteVLOGTForVLOGSPolicyNumber(policyNumber);
    	
    	// delete VLOGE
    	VlogeDAO vlogeDao = new VlogeDAOImpl(userContext);
    	vlogeDao.deleteVLOGEForVLOGSPolicyNumber(policyNumber);
    	
    	// delete VLOG
    	VlogDAO vlogDao = new VlogDAOImpl(userContext);
    	vlogDao.deleteVLOGForVLOGSPolicyNumber(policyNumber);
    	
    	// delete VLOGS
    	VlogsDAO vlogsDao = new VlogsDAOImpl(userContext);
    	vlogsDao.deleteVLOGSForPolicyNumber(policyNumber);
    }
    
    /**
     * Clear all log items for the given segment agent id.
     */
    @ServiceMetaData(transaction=true)
    public void clearLogForSegmentAgentId(ServiceParam param, String agentId) throws BusinessException
    {
    	UserContext userContext = param.getUserContext();
    	
    	// delete VLOGT
    	VlogtDAO vlogtDao = new VlogtDAOImpl(userContext);
    	vlogtDao.deleteVLOGTForVLOGSAgentId(agentId);
    	
    	// delete VLOGE
    	VlogeDAO vlogeDao = new VlogeDAOImpl(userContext);
    	vlogeDao.deleteVLOGEForVLOGSAgentId(agentId);
    	
    	// delete VLOG
    	VlogDAO vlogDao = new VlogDAOImpl(userContext);
    	vlogDao.deleteVLOGForVLOGSAgentId(agentId);
    	
    	// delete VLOGS
    	VlogsDAO vlogsDao = new VlogsDAOImpl(userContext);
    	vlogsDao.deleteVLOGSForAgentId(agentId);
    }
    
    /**
     * Clear all log items for the given segment agency id.
     */
    @ServiceMetaData(transaction=true)
    public void clearLogForSegmentAgencyId(ServiceParam param, String agencyId) throws BusinessException
    {
    	UserContext userContext = param.getUserContext();
    	
    	// delete VLOGT
    	VlogtDAO vlogtDao = new VlogtDAOImpl(userContext);
    	vlogtDao.deleteVLOGTForVLOGSAgencyId(agencyId);
    	
    	// delete VLOGE
    	VlogeDAO vlogeDao = new VlogeDAOImpl(userContext);
    	vlogeDao.deleteVLOGEForVLOGSAgencyId(agencyId);
    	
    	// delete VLOG
    	VlogDAO vlogDao = new VlogDAOImpl(userContext);
    	vlogDao.deleteVLOGForVLOGSAgencyId(agencyId);
    	
    	// delete VLOGS
    	VlogsDAO vlogsDao = new VlogsDAOImpl(userContext);
    	vlogsDao.deleteVLOGSForAgencyId(agencyId);
    }
    
    /**
     * Clear all log items for the given segment tax id.
     */
    @ServiceMetaData(transaction=true)
    public void clearLogForSegmentTaxId(ServiceParam param, String taxId) throws BusinessException
    {
    	UserContext userContext = param.getUserContext();
    	
    	// delete VLOGT
    	VlogtDAO vlogtDao = new VlogtDAOImpl(userContext);
    	vlogtDao.deleteVLOGTForVLOGSTaxId(taxId);
    	
    	// delete VLOGE
    	VlogeDAO vlogeDao = new VlogeDAOImpl(userContext);
    	vlogeDao.deleteVLOGEForVLOGSTaxId(taxId);
    	
    	// delete VLOG
    	VlogDAO vlogDao = new VlogDAOImpl(userContext);
    	vlogDao.deleteVLOGForVLOGSTaxId(taxId);
    	
    	// delete VLOGS
    	VlogsDAO vlogsDao = new VlogsDAOImpl(userContext);
    	vlogsDao.deleteVLOGSForTaxId(taxId);
    }
}
