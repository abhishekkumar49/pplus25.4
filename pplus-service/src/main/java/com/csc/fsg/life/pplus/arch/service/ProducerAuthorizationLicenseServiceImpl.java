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
import com.csc.fsg.life.pplus.arch.bo.ApptModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseLoaModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseModel;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;
import com.csc.fsg.life.pplus.arch.bo.NiprLicense;
import com.csc.fsg.life.pplus.arch.bo.NiprLoa;
import com.csc.fsg.life.pplus.arch.bo.NiprModel;
import com.csc.fsg.life.pplus.arch.bo.Tob8oModel;
import com.csc.fsg.life.pplus.arch.bo.TobfoModel;
import com.csc.fsg.life.pplus.arch.dao.ApptDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.LicenseDAO;
import com.csc.fsg.life.pplus.arch.dao.LicenseDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.LicenseLoaDAO;
import com.csc.fsg.life.pplus.arch.dao.LicenseLoaDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.LicloaDAO;
import com.csc.fsg.life.pplus.arch.dao.LicloaDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.NiprDAO;
import com.csc.fsg.life.pplus.arch.dao.NiprDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Tob8oDAO;
import com.csc.fsg.life.pplus.arch.dao.Tob8oDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobfoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobfoDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.ProducerLicenseLoaSegment;
import com.csc.fsg.life.pplus.producer.bo.ProducerLicenseSegment;

/* Modifications: T0202, PPLUSDEV-10836, ENH1382 */

@Service("producerAuthorizationLicenseService")
public class ProducerAuthorizationLicenseServiceImpl extends
		MasterProducerService implements ProducerAuthorizationLicenseService {
	
	public ProducerAuthorizationLicenseServiceImpl() {
		eventId = "E0504";
	}
    
    // Add
    public void addLicense(ServiceParam param, ProducerLicenseSegment producerLicenseSegment, List<ProducerLicenseLoaSegment> producerLicenseLoaSegment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this , ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ProducerAuthorizationLicenseService.addLicense");
        smi.addInputObject(producerLicenseSegment);
        for(int i = 0;i<producerLicenseLoaSegment.size(); i++)
        	smi.addInputObject(producerLicenseLoaSegment.get(i));
        
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void updateLicense(ServiceParam param, ProducerLicenseSegment producerLicenseSegment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerAuthorizationLicenseService.updateLicense");
        smi.addInputObject(producerLicenseSegment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void updateLicense(ServiceParam param, List<ProducerLicenseLoaSegment> producerLicenseLoaSegment,ProducerLicenseSegment producerLicenseSegment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerAuthorizationLicenseService.updateLicense");
		smi.addInputObject(producerLicenseSegment);
        for(int i = 0;i<producerLicenseLoaSegment.size(); i++)
        	smi.addInputObject(producerLicenseLoaSegment.get(i));
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void updateLicense(ServiceParam param, List<ProducerLicenseLoaSegment> producerLicenseLoaSegment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerAuthorizationLicenseService.updateLicense");
        for(int i = 0;i<producerLicenseLoaSegment.size(); i++)
        	smi.addInputObject(producerLicenseLoaSegment.get(i));
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    // Delete
    public void deleteLicense(ServiceParam param, ProducerLicenseSegment producerLicenseSegment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProducerAuthorizationLicenseService.deleteLicense");
        smi.addInputObject(producerLicenseSegment);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Add
    public void addLoa(ServiceParam param, ProducerLicenseLoaSegment producerLicenseLoaSegment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ProducerAuthorizationLicenseService.addLoa");
        smi.addInputObject(producerLicenseLoaSegment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void updateLoa(ServiceParam param, ProducerLicenseLoaSegment producerLicenseLoaSegment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerAuthorizationLicenseService.updateLoa");
        smi.addInputObject(producerLicenseLoaSegment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void deleteLoa(ServiceParam param, ProducerLicenseLoaSegment producerLicenseLoaSegment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProducerAuthorizationLicenseService.deleteLoa");
        smi.addInputObject(producerLicenseLoaSegment);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // inquire License
    public List<LicenseModel> inquireSelectListFromLICENSE(LicenseModel model, UserContext context)
	throws DataAccessException
	{
    	return getLicenseDAO(context).selectListFromLICENSE(model);
	}
    
    // inquire License by Primary key
    public LicenseModel selectByPrimaryKeyFromLICENSE(LicenseModel model, UserContext context)
	throws DataAccessException
	{
    	return getLicenseDAO(context).selectByPrimaryKey(model);
	}
    
    // inquire LOA
    public List<LicloaModel> inquireSelectListFromLICLOA(LicloaModel model, UserContext context)
	throws DataAccessException
	{
    	return getLicloaDAO(context).selectListFromLICLOA(model);
	}
    
    // inquire TOB8O
    public List<Tob8oModel> inquireSelectListFromTOB8O(Tob8oModel model, UserContext context)
	throws DataAccessException
	{
    	return getTob8oDAO(context).selectListFromTOB8O(model);
	}
    
    public List<Tob8oModel> getListFromTOB8OByStateCode(Tob8oModel model, UserContext context)
    		throws DataAccessException
    		{
    	    	return getTob8oDAO(context).selectListFromTOB8OByStateCode(model);
    		}
    
    public List<TobfoModel> inquireSelectListFromTOBFO(TobfoModel model, UserContext context)
	throws DataAccessException
	{
    	return getTobfoDAO(context).selectListFromTOBFO(model);
	}
    
    //inquire LOA
    public List<TobfoModel> selectDefaultLicLoaValueFromTOBFO(TobfoModel model, UserContext context)
	throws DataAccessException
	{
    	return getTobfoDAO(context).selectDefaultLicLoaValueFromTOBFO(model);
	}
    
    //inquire LicenseLOA
    public List<LicenseLoaModel> selectListFromLicenseLoa(LicenseLoaModel model, UserContext context)
	throws DataAccessException
	{
    	return getLicenseLoaDAO(context).selectListFromLicenseLoa(model);
	}
    
    @Override
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model,
			UserContext context) throws DataAccessException {
		return this.masterInquireAPRByCompanyCodeAgentId(model, context);
	}

	@Override
    public List<ApptModel> inquireAPPT(ApptModel model, UserContext context)
	throws DataAccessException
	{
    	List<ApptModel> result = null;
    	
		try
		{
			ApptDAOImpl dao = new ApptDAOImpl(context);
			result = dao.selectListFromAPPT(model);
		}
		catch (DataAccessException e)
		{
			try {
				throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
			} catch (BusinessServiceException e1) {
				e1.printStackTrace();
			}
		}
	
		if (result == null)
			result = new ArrayList<ApptModel>();
	
		return result;
	}
    	
    
    private LicenseDAO getLicenseDAO(UserContext userContext) {
		return (new LicenseDAOImpl(userContext));
	}
    
    private LicloaDAO getLicloaDAO(UserContext userContext) {
		return (new LicloaDAOImpl(userContext));
	}
    
    private Tob8oDAO getTob8oDAO(UserContext userContext) {
		return (new Tob8oDAOImpl(userContext));
	}
    
    private TobfoDAO getTobfoDAO(UserContext userContext) {
		return (new TobfoDAOImpl(userContext));
	}
    
    private LicenseLoaDAO getLicenseLoaDAO(UserContext userContext) {
		return (new LicenseLoaDAOImpl(userContext));
	}
    
	/*
	 * @Override public NiprModel selectXmlDataFromNipr(UserContext context, String
	 * npnNumber) { NiprDAO niprDao = new NiprDAOImpl(context); return
	 * niprDao.selectXmlDataFromNipr(npnNumber); }
	 */
    
    @Override
	public List<NiprModel> selectListXmlDataFromNipr(UserContext context, String npnNumber) {
		NiprDAO niprDao = new NiprDAOImpl(context);
		return niprDao.selectListXmlDataFromNipr(npnNumber);
	}

	@Override
	public NiprLicense selectDataFromNiprLicense(UserContext context, Integer licenseClassCode) {
		NiprDAO niprDao = new NiprDAOImpl(context);
		return niprDao.selectDataFromNiprLicense(licenseClassCode);
	}
	
	@Override
	public NiprLoa selectDataFromNiprLoa(UserContext context, String licenseClassCode) {
		NiprDAO niprDao = new NiprDAOImpl(context);
		return niprDao.selectDataFromNiprLoa(licenseClassCode);
	}
}
