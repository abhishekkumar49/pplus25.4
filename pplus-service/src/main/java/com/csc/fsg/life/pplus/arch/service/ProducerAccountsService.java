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
import com.csc.fsg.life.pplus.arch.bo.CompfaModel;
import com.csc.fsg.life.pplus.arch.bo.Dists1Model;
import com.csc.fsg.life.pplus.arch.bo.PfcfModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfacompfaModel;
import com.csc.fsg.life.pplus.producer.bo.ProducerDistFinancialMaintenanceRecord;

/* Modifications: PPREL14-6, T0202, ENH0784 */

@ServiceMetaData(functionalId = "producer.financial.accountsIndexService")
public interface ProducerAccountsService extends Service {
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<ProdfacompfaModel> selectProdFinancialAccAddIndexValues(ProdfacompfaModel model, UserContext context) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<ProdfaModel> selectListFromPRODFA(ProdfaModel prodfaModel, UserContext context) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PfcfModel> selectListFromPFCF(PfcfModel pfcfModel, UserContext context) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updatePRODFA(ProdfaModel model, UserContext context) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void insertPRODFA(ProdfaModel model, UserContext userContext) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deletePRODFA(ProdfaModel model, UserContext userContext) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public CompfaModel getCompfaDetails(CompfaModel model, UserContext context) throws BusinessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<CompfaModel> selectListFromCOMPFA(CompfaModel model, UserContext context) throws BusinessException, DataAccessException;
	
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
	public List<Dists1Model> getFinancialAccountData(UserContext context, Dists1Model dists1Model) throws BusinessException, DataAccessException;
}
