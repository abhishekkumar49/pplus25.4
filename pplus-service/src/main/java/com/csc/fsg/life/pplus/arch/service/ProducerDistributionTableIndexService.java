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
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.Dists1Model;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfacompfaModel;
import com.csc.fsg.life.pplus.arch.bo.Vvsova1;
import com.csc.fsg.life.pplus.producer.bo.Notepad;
import com.csc.fsg.life.pplus.producer.bo.ProducerDistFinancialMaintenanceRecord;

/* Modifications: PPREL14-6, T0202, T0199, ENH0784 */

@ServiceMetaData (functionalId="producer.financial.distributionService")
public interface ProducerDistributionTableIndexService extends Service {

	// Validate
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object validate(ServiceParam param, Vvsova1 validate) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public DistModel selectByPrimaryKey(UserContext context, DistModel distModel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<DistModel> selectListFromDIST(UserContext context, DistModel distModel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void insertDIST(UserContext context, DistModel distModel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteDIST(UserContext context, DistModel distModel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateTermDIST(UserContext context, DistModel distModel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateValidDIST(UserContext context, DistModel distModel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<DistModel> selectTemplatesFromDIST(UserContext context, DistModel distModel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateDIST(UserContext context, DistModel distModel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<DistModel> selectDistIDFromDIST(UserContext context, DistModel distModel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public DistModel selectTemplateFromDIST(UserContext context, DistModel distModel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Dists1Model selectByPrimaryKey(UserContext context, Dists1Model dists1Model) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Dists1Model> selectListFromDISTS1(UserContext context, Dists1Model dists1Model) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public void deleteDISTS1(UserContext context, Dists1Model dists1Model) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void insertDISTS1(UserContext context, Dists1Model dists1Model) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateTermDISTS1(UserContext context, Dists1Model dists1Model) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void delete2DISTS1(UserContext context, Dists1Model dists1Model) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateDISTS1(UserContext context, Dists1Model dists1Model) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void insert1DISTS1(UserContext context, Dists1Model dists1Model) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public int selectSerialKeyNoChildFromDISTS1(UserContext context, Dists1Model dists1Model) throws BusinessException, DataAccessException;
	
	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void add(ServiceParam param, ProducerDistFinancialMaintenanceRecord producerDistFinancialMaintenanceRecord) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, ProducerDistFinancialMaintenanceRecord producerDistFinancialMaintenanceRecord) throws BusinessException, ServiceManagerException;

	// Delete
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void delete(ServiceParam param, ProducerDistFinancialMaintenanceRecord producerDistFinancialMaintenanceRecord) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrModel> selectAgentProfileFromACR(UserContext userContext, AcrModel model) throws BusinessException, DataAccessException;
	
	// Inquire Note
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireNotepad(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	// Inquire Notes
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireNotepads(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	// Add Notes
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
    public void addNotepad(ServiceParam param, Notepad notepad) throws BusinessException, ServiceManagerException;
	
	// Update Notes
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
    public void updateNotepad(ServiceParam param, Notepad notepad) throws BusinessException, ServiceManagerException;
	
    // Delete Notes
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
    public void deleteNotepad(ServiceParam param, Notepad notepad) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<ProdfaModel> selectListFromPRODFA(ProdfaModel prodfaModel, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<CgrpModel> selectListFromCGRP(UserContext userContext, CgrpModel requestModel) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PrhiModel> selectListFromPRHI(UserContext userContext, PrhiModel model)throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Dists1Model> selectFinancialAcctListFromDISTS1(UserContext context, Dists1Model dists1Model) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<ProdfacompfaModel> selectListFromProdfacompfaForDistribution(ProdfacompfaModel prodfaCompfa, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<ProdfacompfaModel> selectListFromDistProdfaCompfa(ProdfacompfaModel prodfaCompfa, UserContext context) throws BusinessException, DataAccessException;

}
