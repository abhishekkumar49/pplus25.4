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
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModelImpl;
import com.csc.fsg.life.pplus.arch.bo.PcrModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;
import com.csc.fsg.life.pplus.arch.dao.AprpfDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PcrDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustment;

/* Modifications: T0202, ENH1319 */

@Service("prodPreCalcAdjustmentsService")
public class ProdPreCalcAdjustmentsServiceImpl extends MasterPolicyService
    implements ProdPreCalcAdjustmentsService
{
	public ProdPreCalcAdjustmentsServiceImpl() {
		eventId = "E0191";
	}
	
	@Override
	public List<AcrModel> selectAgentProfileFromACR(UserContext userContext, AcrModel model) throws DataAccessException {
		return masterSelectAgentProfileFromACR(userContext, model);
	}

	@Override
	public List<ProdfaModel> selectListFromPRODFA(ProdfaModel prodfaModel, UserContext context) throws DataAccessException {
		return masterSelectListFromPRODFA(prodfaModel, context);
	}

    // Add
    public void addPreCalc(ServiceParam param, PreCalculatedAdjustment preCalculatedAdjustment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0216", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("PreCalcAdjustmentsService.add");
        smi.addInputObject(preCalculatedAdjustment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void updatePreCalc(ServiceParam param, PreCalculatedAdjustment preCalculatedAdjustment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0216", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PreCalcAdjustmentsService.update");
        smi.addInputObject(preCalculatedAdjustment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void deletePreCalc(ServiceParam param, PreCalculatedAdjustment preCalculatedAdjustment)
    	throws BusinessException, ServiceManagerException
    {
    	masterDeletePreCalc(param, preCalculatedAdjustment);
    }
    
	public AprpfModel getPaymentMethod(AprpfModel model, UserContext context) throws BusinessException {
		AprpfModel result = new AprpfModelImpl();

		try {
			AprpfDAOImpl dao = new AprpfDAOImpl(context);
			result = dao.selectByPrimaryKey(model);

		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
		return result;
	}

	public List<PcrModel> selectListFromPCR(PcrModel pcrModel, UserContext context) throws BusinessException {
		return this.masterSelectListFromPCR(pcrModel, context);
	}
}
