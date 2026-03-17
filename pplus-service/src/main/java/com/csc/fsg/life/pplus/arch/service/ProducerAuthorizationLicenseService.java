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
import com.csc.fsg.life.pplus.producer.bo.ProducerLicenseLoaSegment;
import com.csc.fsg.life.pplus.producer.bo.ProducerLicenseSegment;

/* Modifications: T0202, PPLUSDEV-10836, ENH1382 */

@ServiceMetaData(functionalId="producer.maintenance.licenseService")
public interface ProducerAuthorizationLicenseService extends Service
{
    
    // Add License
	@ServiceMetaData (serviceEventType = ServiceEventType.ADD)
    public void addLicense(ServiceParam param, ProducerLicenseSegment producerLicenseSegment, List<ProducerLicenseLoaSegment> producerLicenseLoaSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Update License
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
    public void updateLicense(ServiceParam param, ProducerLicenseSegment producerLicenseSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Terminate License
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
    public void updateLicense(ServiceParam param, List<ProducerLicenseLoaSegment> producerLicenseLoaSegment,ProducerLicenseSegment producerLicenseSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Terminate License
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
    public void updateLicense(ServiceParam param, List<ProducerLicenseLoaSegment> producerLicenseLoaSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Delete License
	@ServiceMetaData (serviceEventType = ServiceEventType.DELETE)
    public void deleteLicense(ServiceParam param, ProducerLicenseSegment producerLicenseSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Add Loa
	@ServiceMetaData (serviceEventType = ServiceEventType.ADD)
    public void addLoa(ServiceParam param, ProducerLicenseLoaSegment producerLicenseLoaSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Update Loa
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
    public void updateLoa(ServiceParam param, ProducerLicenseLoaSegment producerLicenseLoaSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Delete Loa
	@ServiceMetaData (serviceEventType = ServiceEventType.DELETE)
    public void deleteLoa(ServiceParam param, ProducerLicenseLoaSegment producerLicenseLoaSegment)
    	throws BusinessException, ServiceManagerException;
    
    // inquire License
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public List<LicenseModel> inquireSelectListFromLICENSE(LicenseModel model, UserContext context)
	throws BusinessException, DataAccessException;
    
    // inquire License by Primary key
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public LicenseModel selectByPrimaryKeyFromLICENSE(LicenseModel model, UserContext context)
	throws BusinessException, DataAccessException;
    
    // inquire LOA
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public List<LicloaModel> inquireSelectListFromLICLOA(LicloaModel model, UserContext context)
	throws BusinessException, DataAccessException;
    
    // inquire TOB80
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public List<Tob8oModel> inquireSelectListFromTOB8O(Tob8oModel model, UserContext context)
	throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public List<Tob8oModel> getListFromTOB8OByStateCode(Tob8oModel model, UserContext context)
	throws BusinessException, DataAccessException;
    
    // inquire License
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public List<TobfoModel> inquireSelectListFromTOBFO(TobfoModel model, UserContext context)
	throws BusinessException, DataAccessException;
    
    //inquire LOA
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public List<TobfoModel> selectDefaultLicLoaValueFromTOBFO(TobfoModel model, UserContext context)
	throws BusinessException, DataAccessException;
    
    //inquire LOA
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public List<LicenseLoaModel> selectListFromLicenseLoa(LicenseLoaModel model, UserContext context)
	throws BusinessException, DataAccessException;
	
	/**
	 * Fetches a APR record based upon Company Code and Agent ID
	 * 
	 * @param userContext
	 *            User session-specific run-time information
	 * @param model
	 *            Object containing query parameters
	 * @return AprModel APR record present in the database
	 * @throws DataAccessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) throws BusinessException, DataAccessException;
	
	 // inquire Apptlist
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public List<ApptModel> inquireAPPT(ApptModel model, UserContext context) throws BusinessException, DataAccessException;

	//public NiprModel selectXmlDataFromNipr(UserContext context, String npnNumber);
	
	public List<NiprModel> selectListXmlDataFromNipr(UserContext context, String npnNumber);
	
	public NiprLicense selectDataFromNiprLicense(UserContext context, Integer licenseClassCode);
	
	public NiprLoa selectDataFromNiprLoa(UserContext context, String string);
}
