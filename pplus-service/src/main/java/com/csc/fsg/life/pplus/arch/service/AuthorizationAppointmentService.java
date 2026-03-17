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
import com.csc.fsg.life.pplus.arch.bo.AppointmentLoaModel;
import com.csc.fsg.life.pplus.arch.bo.ApptModel;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseModel;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;
import com.csc.fsg.life.pplus.arch.bo.NiprAppointment;
import com.csc.fsg.life.pplus.arch.bo.NiprLoa;
import com.csc.fsg.life.pplus.arch.bo.NiprModel;
import com.csc.fsg.life.pplus.arch.bo.TobdoModel;
import com.csc.fsg.life.pplus.producer.bo.AppointmentRecord;
import com.csc.fsg.life.pplus.producer.bo.ProducerAppointmentLoaSegment;

/**
 *  Modification ENH905B, ENH1249, T0202, ENH1312, ENH1382
 */
@ServiceMetaData(functionalId="producer.maintenance.appointmentsService")
public interface AuthorizationAppointmentService extends Service
{ 
  
  //Inquires Index 
    @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	 public List<ApptloaModel> getAppointmentIndex(ApptloaModel model, UserContext context)
	throws BusinessException, DataAccessException;
  
    //Inquires Detail fields from Apptloa Table
    @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public ApptloaModel getApptloaDetails(ApptloaModel model,UserContext context)
	throws BusinessException;
    
    //Inquires Detail fields from Appt Table
    @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public ApptModel getApptDetails(ApptModel model,UserContext context)
	throws BusinessException;
    
    @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public ApptModel getApptDetails1(ApptModel model,UserContext context)
	throws BusinessException;
    
  //Inquires the requirement of appointment
    @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public List<TobdoModel> getTobdoDetails(TobdoModel model,UserContext context)
	throws BusinessException;
 
    //Inquires the termination date of license
    @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public LicenseModel getPrimaryLicense(LicenseModel model,UserContext context)
	throws BusinessException;
   
    //inquires a list of record from appt table
    @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<ApptModel> getAppointmentList(ApptModel model,
			UserContext context) throws BusinessException, DataAccessException;
	
	//inquires AppointmentLoa 
    @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AppointmentLoaModel> selectListFromAppointmentLoa(AppointmentLoaModel model, UserContext context)
	throws BusinessException, DataAccessException;	
    
    //AddAppointment
    @ServiceMetaData (serviceEventType = ServiceEventType.ADD)
    public void addAppointments(ServiceParam param, AppointmentRecord appointmentAuthorizationRecord,List<ProducerAppointmentLoaSegment> appointmentLoaList)
	throws BusinessException, ServiceManagerException;
   
    //Add Loa
    @ServiceMetaData (serviceEventType = ServiceEventType.ADD)
    public void addLoas(ServiceParam param, ProducerAppointmentLoaSegment appointmentLOARecord)
	throws BusinessException, ServiceManagerException;
   
    //Delete Appointment
    @ServiceMetaData (serviceEventType = ServiceEventType.DELETE)
    public void deleteAppointments(ServiceParam param, AppointmentRecord appointmentAuthorizationRecord)
	throws BusinessException, ServiceManagerException;
    
    //Delete Loa
    @ServiceMetaData (serviceEventType = ServiceEventType.DELETE)
    public void  deleteLoas(ProducerAppointmentLoaSegment appointmentLOARecord,ServiceParam param)
	throws BusinessException, ServiceManagerException;
   
    // Updates Appointment
    @ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
    public void updateAppointments(ServiceParam param, AppointmentRecord appointmentAuthorizationRecord,List<ProducerAppointmentLoaSegment> appointmentLoaList)
    	throws BusinessException, ServiceManagerException;
   
    @ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
    public void updateAppointments(ServiceParam param,List<ProducerAppointmentLoaSegment> appointmentLoaList)
	throws BusinessException, ServiceManagerException;
   
    //Updates Loas
    @ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
    public void updateLoas(ServiceParam param, ProducerAppointmentLoaSegment appointmentLOARecord)
	throws BusinessException, ServiceManagerException;
       
    //fetches Appt loa Drop down
    @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public List<LicloaModel> getApptLoaList(LicloaModel model, UserContext context)
	throws BusinessException, DataAccessException;
    
    @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) throws BusinessException, DataAccessException;
	
    @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrModel> selectListFromACR(AcrModel acrmodel, UserContext userContext)
	throws BusinessException, DataAccessException;
	
    // inquire License
    @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public List<LicenseModel> inquireSelectListFromLICENSE(LicenseModel model, UserContext context)
	throws BusinessException, DataAccessException;
    
    //Export Appointment data
    @ServiceMetaData (serviceEventType = ServiceEventType.ADD)
    public void exportAppointmentData(AppointmentLoaModel model, UserContext context) 
    throws BusinessException, ServiceManagerException;
    
    //Select Data from APPTEXT table
  	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
  	public List<AppointmentLoaModel> selectListFromAPPTEXT(AppointmentLoaModel model, UserContext context) 
  	throws BusinessException, DataAccessException;
  	
  	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public CompModel getAppointmentIndicator(UserContext context, CompModel model) throws BusinessException, DataAccessException;
  	
	public List<NiprModel> selectListXmlDataWithDate(UserContext context, String npnNumber) throws BusinessException, DataAccessException ;

	public NiprLoa selectDataFromNiprLoa(UserContext context, String licenseClassCode)throws BusinessException, DataAccessException ;
	
	public List<NiprAppointment> selectDataFromNiprApptmnt(UserContext context, String StatCompCode)throws BusinessException, DataAccessException ;
		
	public List<NiprModel> selectListXmlDataFromNipr(UserContext context, String npnNumber);
}
