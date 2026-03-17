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
import com.csc.fsg.life.pplus.arch.bo.AgtecmModel;
import com.csc.fsg.life.pplus.arch.bo.BgcheckModel;
import com.csc.fsg.life.pplus.arch.bo.Contracts;
import com.csc.fsg.life.pplus.arch.bo.DebtManagementGroupModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprAprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.NiprModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.dao.AgtecmDao;
import com.csc.fsg.life.pplus.arch.dao.AgtecmDaoImpl;
import com.csc.fsg.life.pplus.arch.dao.BgcheckDAO;
import com.csc.fsg.life.pplus.arch.dao.BgcheckDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.DebtManagementGroupDAO;
import com.csc.fsg.life.pplus.arch.dao.DebtManagementGroupDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.NiprDAO;
import com.csc.fsg.life.pplus.arch.dao.NiprDAOImpl;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.ProducerOnBoardingRecord;


/* Modifications: ENH1257, T0202, ENH1148, ENH1319, ENH1382 */

@Service("producerAddService")
public class ProducerAddServiceImpl extends MasterProducerService implements
		ProducerAddService {

	public ProducerAddServiceImpl() {
	}
	
	// Inquire
    public Object inquireMasterAgentByTaxId(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	return masterInquireMasterAgentByTaxId(param, inquiryRequest);
    }
    
    @Override
	public Producer findProducer(ServiceParam param, Producer producer)
			throws DataAccessException {
		return this.masterfindProducer(param, producer);
	}
    
    @Override
	public Object inquireTemplate(ServiceParam param,
			InquiryRequest inquiryRequest) throws BusinessException,
			ServiceManagerException {
		return this.masterInquireTemplate(param, inquiryRequest);
	}
    
	@Override
	public Object inquireOffice(ServiceParam param,
			InquiryRequest inquiryRequest) throws BusinessException,
			ServiceManagerException {
		return this.masterInquireOffice(param, inquiryRequest);
	}
	
	@Override
    @SuppressWarnings("unchecked")
	public List<BgcheckModel> selectListFromBGCHECK(BgcheckModel model, UserContext context)
    throws DataAccessException	{
    	List<BgcheckModel> result = null;

    	BgcheckDAO bgcheckDAO = new BgcheckDAOImpl(context);
    	result = bgcheckDAO.selectListFromBGCHECK(model);
    			
    	if (result == null)
    		result = new ArrayList<BgcheckModel>();

    	return result;
    }
	
	@Override
	public void add(ServiceParam param, AgentPersonal agentPersonal)
			throws BusinessException, ServiceManagerException {
		this.masterAddAgentPersonal(param, agentPersonal);
		
	}
	
	@Override
    public void addContracts(ServiceParam param, Contracts contracts)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0028", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ContractsMaintenanceService.add");
        smi.addInputObject(contracts);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
	
	@Override
    public void addAgreement(ServiceParam param, AgentCommission agentCommission)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0029", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("AgreementInquiryMaintenanceService.add");
        smi.addInputObject(agentCommission);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
	
	@Override
    public void addOnBoardingRecord(ServiceParam param, ProducerOnBoardingRecord producerOnBoardingRecord)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0101", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ProducerMaintenanceOnBoardingService.add");
        smi.addInputObject(producerOnBoardingRecord);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
	
	@Override
	public void update(ServiceParam param, AgentPersonal agentPersonal)
			throws BusinessException, ServiceManagerException {
		this.masterUpdateAgent(param,  agentPersonal);
	}
	
	@Override
   	public Object inquireNextAvailableAgentId(ServiceParam param,
   			InquiryRequest inquiryRequest) throws BusinessException,
   			ServiceManagerException {
   		// build service manager input
   		ServiceManagerInput smi = new ServiceManagerInput(param, "E0286", this,ServiceManagerInput.EVENT_MODE_INQUIRY);
   		smi.setEventName("CompanyRules.inquire");
   		smi.addInputObject(inquiryRequest);

   		// invoke the event using Service Manager
   		ServiceManagerResult result = invoke(param, smi);

   		// verify that we have a result
   		List returnObjects = result.getReturnObjects();
   		if (returnObjects == null || returnObjects.size() == 0)
   			throw new BusinessServiceException("No record found");

   		// return the first return object
   		return returnObjects.get(0);
   	}
	
	@Override
	public List<DebtManagementGroupModel> getDebtManagementGroups(UserContext context, MprAprAprpfModel model)
			throws BusinessException, DataAccessException {
		DebtManagementGroupDAO debtManagementDao = new DebtManagementGroupDAOImpl(context);
		return debtManagementDao.selectDebtMgmtGrpListFromAprAndDebtMgmtGroupByMasterAgentId(model);
	}
	
	@Override
	public List<AgtecmModel> checkAgtecm(UserContext context, AgtecmModel model)
			throws BusinessException, DataAccessException {
		AgtecmDao agtecmDao = new AgtecmDaoImpl(context);
		return agtecmDao.selectListFromAgtecm(model);
	}

	@Override
	public void addNiprDetails(UserContext context, NiprModel niprModel)
			throws BusinessException, ServiceManagerException {
		NiprDAO niprDao = new NiprDAOImpl(context);
		niprDao.addNiprDetails(niprModel);
		
	}
	
	@Override
	public NiprModel fetchNiprDetails(UserContext context, String npnNumber)
			throws BusinessException, ServiceManagerException {
		NiprDAO niprDao = new NiprDAOImpl(context);
		return niprDao.selectXmlDataFromNipr(npnNumber);
		
	}
	
	
}
