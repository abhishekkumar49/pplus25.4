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
import com.csc.fsg.life.pplus.arch.bo.AprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.DebtManagementGroupModel;
import com.csc.fsg.life.pplus.arch.bo.MprAprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.producer.bo.DebtManagementGroup;

/* Modifications: ENH1148 */

@ServiceMetaData(functionalId = "organization.maintenance.debtManagementGroupService")
public interface DebtManagementGroupService extends Service {

	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<DebtManagementGroupModel> getDebtManagementGroupData(UserContext context,
			DebtManagementGroupModel model) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<MprAprAprpfModel> getProducerData(UserContext context, MprAprAprpfModel model)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AprAprpfModel> getProducerDataFromAprAprpf(UserContext context, AprAprpfModel model)
			throws BusinessException, DataAccessException;

	public CompModel getLastUsedDebtMgmtGrpNum(UserContext context, CompModel model);

	public void add(ServiceParam param, DebtManagementGroup debtManagementGroup)
			throws BusinessException, ServiceManagerException;

	public void updateProducer(ServiceParam param, DebtManagementGroup debtManagementGroup)
			throws BusinessException, ServiceManagerException;
}
