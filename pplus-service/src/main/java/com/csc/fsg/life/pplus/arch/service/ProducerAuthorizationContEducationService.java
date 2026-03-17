package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ContedModel;
import com.csc.fsg.life.pplus.arch.bo.ContedModelImpl;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerContEducationSegment;

/* Modifications: ENH1248, T0202, ENH1312*/

@ServiceMetaData (functionalId = "producer.maintenance.producerauthorizationconteducationService")
public interface ProducerAuthorizationContEducationService extends Service {

	// Inquires MasterCompanyCode and MastrerAgentIdb from Apr Table
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AprModel getCmpnyCodeAgntId(AprModelImpl model, UserContext context) throws BusinessException;

	// Inquires the Index
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<ContedModel> getContedIndex(ContedModelImpl model, UserContext context) throws BusinessException;

	// Inquires Detail fields from Conted Table
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<ContedModel> getContedIndexReport(ContedModel model, UserContext context) throws BusinessException;
	
	public void exportData(ContedModel model, UserContext context) throws BusinessException, ServiceManagerException;
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public ContedModel getContedDetails(ContedModelImpl model, PPlusUserContext context) throws BusinessException;

	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void add(ServiceParam param, ProducerContEducationSegment producerContEducationSegment) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, ProducerContEducationSegment producerContEducationSegment) throws BusinessException,
			ServiceManagerException;

	// Delete
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void delete(ServiceParam param, ProducerContEducationSegment producerContEducationSegment) throws BusinessException,
			ServiceManagerException;
	// Inquires the Conted Export Table
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public int getContedExportRecord(ContedModel model, UserContext context) throws  BusinessServiceException ;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public ContedModel getContinuedEducationRecord(UserContext context,ContedModel model) throws BusinessException, DataAccessException;
}
