package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.Dists1Model;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfacompfaModel;
import com.csc.fsg.life.pplus.arch.bo.Vvsova1;
import com.csc.fsg.life.pplus.arch.dao.DistDAO;
import com.csc.fsg.life.pplus.arch.dao.DistDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Dists1DAO;
import com.csc.fsg.life.pplus.arch.dao.Dists1DAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Dists1ProdfacompfaDAO;
import com.csc.fsg.life.pplus.arch.dao.Dists1ProdfacompfaDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.Notepad;
import com.csc.fsg.life.pplus.producer.bo.ProducerDistFinancialMaintenanceRecord;

/* Modifications: PPREL14-6, T0202, T0199, ENH0784 */

@Service("producerDistributionTableIndexService")
public class ProducerDistributionTableIndexServiceImpl extends MasterProducerService 
		implements ProducerDistributionTableIndexService {

	public ProducerDistributionTableIndexServiceImpl() {
		eventId = "E0007";
	}
    
    // Inquire
	public Object validate(ServiceParam param, Vvsova1 validate)
    	throws BusinessException, ServiceManagerException
    {
    	param.getUserContext();
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0502", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("ProducerDistributionTableIndexService.inquire");
        smi.addInputObject(validate);

		// invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List<Object> returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            throw new BusinessServiceException("No record found");
        
        // return the first return object
    	return returnObjects.get(0);
    }

	public void delete2DISTS1(UserContext context, Dists1Model dists1Model)
			throws DataAccessException {
		getDists1Dao(context).delete2DISTS1(dists1Model);
	}

	public void deleteDIST(UserContext context, DistModel distModel)
			throws DataAccessException {
		getDistDao(context).deleteDIST(distModel);
	}

	public void deleteDISTS1(UserContext context, Dists1Model dists1Model)
			throws DataAccessException {
		getDists1Dao(context).deleteDISTS1(dists1Model);
	}

	public void insert1DISTS1(UserContext context,
			Dists1Model dists1Model) throws DataAccessException {
		getDists1Dao(context).insert1DISTS1(dists1Model);
	}

	public void insertDISTS1(UserContext context, Dists1Model dists1Model)
			throws DataAccessException {
		getDists1Dao(context).insertDISTS1(dists1Model);
	}

	public DistModel selectByPrimaryKey(UserContext context, DistModel distModel)
			throws DataAccessException {
		return getDistDao(context).selectByPrimaryKey(distModel);
	}

	public Dists1Model selectByPrimaryKey(UserContext context,
			Dists1Model dists1Model) throws DataAccessException {
		return getDists1Dao(context).selectByPrimaryKey(dists1Model);
	}

	public List<DistModel> selectDistIDFromDIST(UserContext context,
			DistModel distModel) throws DataAccessException {
		return getDistDao(context).selectDistIDFromDIST(distModel);
	}

	public List<DistModel> selectListFromDIST(UserContext context,
			DistModel distModel) throws DataAccessException {
		return getDistDao(context).selectListFromDIST(distModel);
	}

	public List<Dists1Model> selectListFromDISTS1(UserContext context,
			Dists1Model dists1Model) throws DataAccessException {
		return getDists1Dao(context).selectListFromDISTS1(dists1Model);
	}

	public int selectSerialKeyNoChildFromDISTS1(UserContext context,
			Dists1Model dists1Model) throws DataAccessException {
		return getDists1Dao(context).selectSerialKeyNoChildFromDISTS1(dists1Model);
	}

	public DistModel selectTemplateFromDIST(UserContext context,
			DistModel distModel) throws DataAccessException {
		return getDistDao(context).selectTemplateFromDIST(distModel);
	}

	public List<DistModel> selectTemplatesFromDIST(UserContext context,
			DistModel distModel) throws DataAccessException {
		return getDistDao(context).selectTemplatesFromDIST(distModel);
	}

	public void updateDIST(UserContext context, DistModel distModel)
			throws DataAccessException {
		getDistDao(context).updateDIST(distModel);
	}

	public void updateDISTS1(UserContext context, Dists1Model dists1Model)
			throws DataAccessException {
		getDists1Dao(context).updateDISTS1(dists1Model);
	}

	public void updateTermDIST(UserContext context, DistModel distModel)
			throws DataAccessException {
		getDistDao(context).updateTermDIST(distModel);
	}
	
	public void updateValidDIST(UserContext context, DistModel distModel)
	throws DataAccessException {
		getDistDao(context).updateValidDIST(distModel);
}

	public void updateTermDISTS1(UserContext context, Dists1Model dists1Model)
			throws DataAccessException {
		getDists1Dao(context).updateTermDISTS1(dists1Model);
	}

	public void insertDIST(UserContext context, DistModel distModel)
			throws DataAccessException {
		getDistDao(context).insertDIST(distModel);
	}

	private DistDAO getDistDao(UserContext context) {
		return (new DistDAOImpl(context));
	}

	private Dists1DAO getDists1Dao(UserContext context) {
		return (new Dists1DAOImpl(context));
	}
	
	// Add
    public void add(ServiceParam param, ProducerDistFinancialMaintenanceRecord producerDistFinancialMaintenanceRecord)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ProducerAccountsService.add");
        smi.addInputObject(producerDistFinancialMaintenanceRecord);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param, ProducerDistFinancialMaintenanceRecord producerDistFinancialMaintenanceRecord)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerAccountsService.update");
        smi.addInputObject(producerDistFinancialMaintenanceRecord);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void delete(ServiceParam param, ProducerDistFinancialMaintenanceRecord producerDistFinancialMaintenanceRecord)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProducerAccountsService.delete");
        smi.addInputObject(producerDistFinancialMaintenanceRecord);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
	public List<AcrModel> selectAgentProfileFromACR(UserContext userContext, AcrModel model) throws DataAccessException {
		return this.masterSelectAgentProfileFromACR(userContext, model);
	}

	public Object inquireNotepad(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException,
			ServiceManagerException {
		return this.masterInquireNotepad(param, inquiryRequest);
	}
	
	@Override
	public Object inquireNotepads(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException,
			ServiceManagerException {
		return this.masterInquireNotepads(param, inquiryRequest);
	}
	
	public void addNotepad(ServiceParam param, Notepad notepad)
			throws BusinessException, ServiceManagerException {
		this.masterAddNotepad(param, notepad);
	}

	public void updateNotepad(ServiceParam param, Notepad notepad)
			throws BusinessException, ServiceManagerException {
		this.masterUpdateNotepad(param, notepad);
	}

	public void deleteNotepad(ServiceParam param, Notepad notepad)
			throws BusinessException, ServiceManagerException {
		this.masterDeleteNotepad(param, notepad);
	}

	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model,
			UserContext context) throws DataAccessException {
		return this.masterInquireAPRByCompanyCodeAgentId(model, context);
	}

	public List<ProdfaModel> selectListFromPRODFA(ProdfaModel prodfaModel,
			UserContext context) throws DataAccessException {
		return this.masterSelectListFromPRODFA(prodfaModel, context);
	}

	public List<CgrpModel> selectListFromCGRP(UserContext userContext,
			CgrpModel requestModel) throws DataAccessException {
		return this.masterSelectListFromCGRP(userContext, requestModel);
	}
	
	public List<PrhiModel> selectListFromPRHI(UserContext userContext,
			PrhiModel model) throws DataAccessException {
		return this.masterSelectListFromPRHI(userContext, model);
	}
	
	public List<Dists1Model> selectFinancialAcctListFromDISTS1(UserContext context,
			Dists1Model dists1Model) throws DataAccessException {
		return getDists1Dao(context).selectFinancialAcctListFromDISTS1(dists1Model);
	}
	
	public List<ProdfacompfaModel> selectListFromProdfacompfaForDistribution(ProdfacompfaModel prodfaCompfa, UserContext context)
			throws DataAccessException {
		List<ProdfacompfaModel> result = null;

		Dists1ProdfacompfaDAO prodfacompfaDao = new Dists1ProdfacompfaDAOImpl(context);
		result = prodfacompfaDao.selectListFromProdfacompfaForDistribution(prodfaCompfa);

		if (result == null)
			result = new ArrayList<ProdfacompfaModel>();

		return result;
	}
	
	public List<ProdfacompfaModel> selectListFromDistProdfaCompfa(ProdfacompfaModel prodfaCompfa, UserContext context)
			throws DataAccessException {
		
		Dists1ProdfacompfaDAO dists1ProdfacompfaDao = new Dists1ProdfacompfaDAOImpl(context);
		//Dists1ProdfacompfaDAO dao = new Dists1ProdfacompfaDAOImpl(context);
		return dists1ProdfacompfaDao.selectListFromDistProdfaCompfa(prodfaCompfa);

		
	}
}
