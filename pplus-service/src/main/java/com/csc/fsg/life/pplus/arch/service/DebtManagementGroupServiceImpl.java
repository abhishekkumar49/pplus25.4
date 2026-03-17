package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.DebtManagementGroupModel;
import com.csc.fsg.life.pplus.arch.bo.MprAprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.dao.AprAprPfDAO;
import com.csc.fsg.life.pplus.arch.dao.AprAprPfDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.CompDAO;
import com.csc.fsg.life.pplus.arch.dao.CompDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.DebtManagementGroupDAO;
import com.csc.fsg.life.pplus.arch.dao.DebtManagementGroupDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.MprAprAprPfDAO;
import com.csc.fsg.life.pplus.arch.dao.MprAprAprPfDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.MprDAO;
import com.csc.fsg.life.pplus.arch.dao.MprDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.DebtManagementGroup;

/* Modifications: ENH1148 */

@Service("debtManagementGroupService")
public class DebtManagementGroupServiceImpl extends MasterSearchService implements DebtManagementGroupService {

	public List<DebtManagementGroupModel> getDebtManagementGroupData(UserContext context,
			DebtManagementGroupModel requestModel) throws BusinessException, DataAccessException {
		DebtManagementGroupDAO dmgDao = new DebtManagementGroupDAOImpl(context);
		return dmgDao.selectListFromDebtManagementGroup(requestModel);
	}

	@Override
	public List<MprAprAprpfModel> getProducerData(UserContext context, MprAprAprpfModel model)
			throws BusinessException, DataAccessException {
		MprAprAprPfDAO aprAprPfDAO = new MprAprAprPfDAOImpl(context);
		return aprAprPfDAO.selectListFromMprAprAprpf(model);
	}

	@Override
	public CompModel getLastUsedDebtMgmtGrpNum(UserContext context, CompModel model) {
		CompDAO compDao = new CompDAOImpl(context);
		return compDao.selectLastUsedDebtManagementGroupNumberFromCOMPByCompanyCode(model);
	}

	@Override
	public void add(ServiceParam param, DebtManagementGroup debtManagementGroup)
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0289", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("DebtManagementGroup.add");
		smi.addInputObject(debtManagementGroup);

		// invoke the event using Service Manager
		invoke(param, smi);

	}
	
	@Override
	public void updateProducer(ServiceParam param, DebtManagementGroup debtManagementGroup)
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0289", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("DebtManagementGroup.update");
		smi.addInputObject(debtManagementGroup);

		// invoke the event using Service Manager
		invoke(param, smi);

	}

	@Override
	public List<AprAprpfModel> getProducerDataFromAprAprpf(UserContext context, AprAprpfModel model)
			throws BusinessException, DataAccessException {
		AprAprPfDAO aprAprPfDAO = new AprAprPfDAOImpl(context);
		return aprAprPfDAO.selectListFromAprAprpf(model);
	}

}
