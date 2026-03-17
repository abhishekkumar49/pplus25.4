package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.Dtrxs2Model;
import com.csc.fsg.life.pplus.arch.bo.PcrPcrs3PolhierModel;
import com.csc.fsg.life.pplus.arch.bo.PprModel;
import com.csc.fsg.life.pplus.arch.dao.Dtrxs2DAO;
import com.csc.fsg.life.pplus.arch.dao.Dtrxs2DAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PcrPcrs3PolhierDAO;
import com.csc.fsg.life.pplus.arch.dao.PcrPcrs3PolhierDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PprDAO;
import com.csc.fsg.life.pplus.arch.dao.PprDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.MassPolicyProducerOfficeChange;

/* Modifications: ENH1271, ENH0789  */

/**
 * This class provides services to the Mass Policy Producer Office Change page.
 */
@Service("massPolicyProducerOfficeChangeService")
public class MassPolicyProducerOfficeChangeServiceImpl extends MasterPolicyService
		implements MassPolicyProducerOfficeChangeService {

	@Override
	public List<PcrPcrs3PolhierModel> getPolicyListByServicingOffice(UserContext userContext, PcrPcrs3PolhierModel model)
			throws DataAccessException {
		
		PcrPcrs3PolhierDAO dao = new PcrPcrs3PolhierDAOImpl(userContext);
		return dao.selectPolicyListByServicingOffice(model);
	}
	
	@Override
	public List<PcrPcrs3PolhierModel> getPolicyListByServicingProducer(UserContext userContext, PcrPcrs3PolhierModel model)
			throws DataAccessException {
		
		PcrPcrs3PolhierDAO dao = new PcrPcrs3PolhierDAOImpl(userContext);
		return dao.selectPolicyListByServicingProducer(model);
	}
	
	@Override
	public List<PcrPcrs3PolhierModel> getPolicyListByHierarchyProducer(UserContext userContext, PcrPcrs3PolhierModel model)
			throws DataAccessException {
		
		PcrPcrs3PolhierDAO dao = new PcrPcrs3PolhierDAOImpl(userContext);
		return dao.selectPolicyListByHierarchyProducer(model);
	}
	
	@Override
	public AcrModel getHierarchyLevel(UserContext userContext, AcrModel model) throws DataAccessException {
		return masterSelectHierarchyLevelFromACR(model, userContext);
	}
	
	@Override
	public Dtrxs2Model getMaxSequenceId(UserContext userContext) throws BusinessException, DataAccessException {
		Dtrxs2DAO dao = new Dtrxs2DAOImpl(userContext);
		return dao.selectMaxSequenceId();
	}
	
	// Add
    public void add(ServiceParam param, MassPolicyProducerOfficeChange massPolicyProducerOfficeChange)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0196", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("MassPolicyProducerOfficeChangeService.add");
        smi.addInputObject(massPolicyProducerOfficeChange);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param, MassPolicyProducerOfficeChange massPolicyProducerOfficeChange)
    	throws BusinessException, ServiceManagerException
    {
    	masterUpdateMassPolicyProducerOfficeChange(param, massPolicyProducerOfficeChange);
    }

    @Override
	public List<PcrPcrs3PolhierModel> getPolicyListByTeamId(UserContext userContext, PcrPcrs3PolhierModel model)
			throws DataAccessException {
		
    	PcrPcrs3PolhierDAO dao = new PcrPcrs3PolhierDAOImpl(userContext);
		return dao.selectPolicyListByTeamId(model);
	}
	
    @Override
	public List<PprModel> getPprListByTeamId(UserContext userContext, PprModel model)
			throws DataAccessException {
		
    	PprDAO dao = new PprDAOImpl(userContext);
		return dao.selectListFromPPRByTeamId(model);
	}
}
