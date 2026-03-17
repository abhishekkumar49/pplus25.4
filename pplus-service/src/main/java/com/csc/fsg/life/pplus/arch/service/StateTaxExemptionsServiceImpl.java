package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.StateTaxExemptionsModel;
import com.csc.fsg.life.pplus.arch.dao.StateTaxExemptionsDAO;
import com.csc.fsg.life.pplus.arch.dao.StateTaxExemptionsDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.StateTaxExemptions;

/* Modifications: ENH1280, ENH1312 */

@Service("stateTaxExemptionsService")
public class StateTaxExemptionsServiceImpl extends MasterSearchService implements StateTaxExemptionsService {

	public List<StateTaxExemptionsModel> getStateTaxExemptionsData(UserContext context,
			StateTaxExemptionsModel requestModel) throws BusinessException, DataAccessException {
		StateTaxExemptionsDAO dmgDao = new StateTaxExemptionsDAOImpl(context);
		return dmgDao.getStateTaxExemptionsData(requestModel);
	}
	
	@Override
	public StateTaxExemptionsModel getStateTaxExemptionsRecord(UserContext context, StateTaxExemptionsModel model)
			throws BusinessException, DataAccessException {
		StateTaxExemptionsDAO dmgDao = new StateTaxExemptionsDAOImpl(context);
		return dmgDao.getStateTaxExemptionRecord(model);
	}
	

	@Override
	public void add(ServiceParam param, StateTaxExemptions stateTaxExemp)
			throws BusinessException, ServiceManagerException {
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0290", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("StateTaxExempetion.add");
		smi.addInputObject(stateTaxExemp);
		invoke(param, smi);
	}

	@Override
	public void delete(ServiceParam param, StateTaxExemptions stateTaxExemp)
			throws BusinessException, ServiceManagerException {
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0290", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("StateTaxExempetion.delete");
		smi.addInputObject(stateTaxExemp);
		invoke(param, smi);

	}
}
