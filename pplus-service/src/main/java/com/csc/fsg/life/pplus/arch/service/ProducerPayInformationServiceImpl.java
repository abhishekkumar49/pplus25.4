package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrPayModel;
import com.csc.fsg.life.pplus.arch.bo.AgtecmModel;
import com.csc.fsg.life.pplus.arch.dao.AcrPayDAO;
import com.csc.fsg.life.pplus.arch.dao.AcrPayDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AgtecmDao;
import com.csc.fsg.life.pplus.arch.dao.AgtecmDaoImpl;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;

/* Modifications: ENH1267, ENH1319, ENH1331 */

@Service("producerPayInformationService")
public class ProducerPayInformationServiceImpl extends MasterProducerService
implements ProducerPayInformationService {

	public ProducerPayInformationServiceImpl() {
	}
	
	 public void updateProdPayInfo(ServiceParam param, AgentPersonal agentPersonal) throws BusinessException, ServiceManagerException{
	    	// build service manager input
	       	
	        ServiceManagerInput smi = new ServiceManagerInput(param, "E0026", this, ServiceManagerInput.EVENT_MODE_UPDATE);
			smi.setEventName("PayInformation.update");
	        smi.addInputObject(agentPersonal);

			// invoke the event using Service Manager
	    	invoke(param, smi);
	    }
	 
	 @Override
		public List<AgtecmModel> checkAgtecm(UserContext context, AgtecmModel model)
				throws BusinessException, DataAccessException {
			AgtecmDao agtecmDao = new AgtecmDaoImpl(context);
			return agtecmDao.selectListFromAgtecm(model);
		}
	 
	@Override
	public List<AcrPayModel> inquireACRPAY(AcrPayModel model, UserContext context)
			throws DataAccessException, BusinessException {
		AcrPayDAO dao = new AcrPayDAOImpl(context);
		List<AcrPayModel> result = null;

		try {
			result = dao.selectPayMethodFromACRPAY(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return result;
	}
}
