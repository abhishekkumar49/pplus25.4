package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CompfaModel;
import com.csc.fsg.life.pplus.arch.bo.CompfaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Dists1Model;
import com.csc.fsg.life.pplus.arch.bo.PfcfModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfacompfaModel;
import com.csc.fsg.life.pplus.arch.dao.CompfaDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Dists1DAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PfcfDAO;
import com.csc.fsg.life.pplus.arch.dao.PfcfDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.ProdfaDAO;
import com.csc.fsg.life.pplus.arch.dao.ProdfaDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.ProdfacompfaDAO;
import com.csc.fsg.life.pplus.arch.dao.ProdfacompfaDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.ProducerDistFinancialMaintenanceRecord;

/* Modifications: PPREL14-6, T0202, ENH0784 */

@Service("producerAccountsService")
public class ProducerAccountsServiceImpl extends MasterProducerService
		implements ProducerAccountsService {
	
	public ProducerAccountsServiceImpl() {
		eventId = "E0007";
	}
	
	public List <ProdfacompfaModel> selectProdFinancialAccAddIndexValues(ProdfacompfaModel model, UserContext context)
	throws DataAccessException
	{
			List<ProdfacompfaModel> result = null;

			ProdfacompfaDAO prodfacompfaDao = new ProdfacompfaDAOImpl(context);
				result = prodfacompfaDao.selectProdFinancialAccAddIndexValues(model);
			
			if (result == null)
				result = new ArrayList<ProdfacompfaModel>();

			return result;
	}
	
	public List<ProdfaModel> selectListFromPRODFA(ProdfaModel prodfaModel, UserContext context)
	throws DataAccessException
	{
		List<ProdfaModel> result = null;

		ProdfaDAO prodfaDao = new ProdfaDAOImpl(context);
			result = prodfaDao.selectListFromPRODFA(prodfaModel);
		
		if (result == null)
			result = new ArrayList<ProdfaModel>();

		return result;
	}
	
	public List<PfcfModel> selectListFromPFCF(PfcfModel pfcfModel, UserContext context)
	throws DataAccessException
	{
		List<PfcfModel> result = null;

		PfcfDAO pfcfDao = new PfcfDAOImpl(context);
			result = pfcfDao.selectListFromPFCF(pfcfModel);
		
		if (result == null)
			result = new ArrayList<PfcfModel>();

		return result;
	}
	
	public void updatePRODFA(ProdfaModel model, UserContext context)
	throws DataAccessException
	{
		ProdfaDAOImpl prodfaDAO = new ProdfaDAOImpl(context);
		prodfaDAO.updatePRODFA(model);
	}
	
	public void insertPRODFA(ProdfaModel model, UserContext context)
	throws DataAccessException
	{
		ProdfaDAOImpl prodfaDAO = new ProdfaDAOImpl(context);
		prodfaDAO.insertPRODFA(model);
	}
	
	public void deletePRODFA(ProdfaModel model, UserContext context)
	throws DataAccessException
	{
		ProdfaDAOImpl prodfaDAO = new ProdfaDAOImpl(context);
		prodfaDAO.deletePRODFA(model);
	}
	
	public CompfaModel getCompfaDetails(CompfaModel model, UserContext context)
	throws BusinessException {
	CompfaModel result = new CompfaModelImpl();
	
	try {
		CompfaDAOImpl dao = new CompfaDAOImpl(context);
		result = dao.selectByPrimaryKey(model);
	} catch (DataAccessException e) {
		throw new BusinessServiceException(e.getMostSpecificCause()
				.getMessage());
	}
	
	/*
	 * if (result == null) result = new CompfaModelImpl();
	 */
	
	return result;
}
	
	public List<CompfaModel> selectListFromCOMPFA(CompfaModel model, UserContext context) throws DataAccessException
	{
		return this.masterSelectListFromCOMPFA(model, context);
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
    
    public List<Dists1Model> getFinancialAccountData(UserContext context,
			Dists1Model dists1Model) throws DataAccessException {
		return (new Dists1DAOImpl(context)).selectFinancialAcctListFromDISTS1(dists1Model);
	}
    
}
