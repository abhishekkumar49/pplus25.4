package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;
import com.csc.fsg.life.pplus.arch.bo.HindexModel;
import com.csc.fsg.life.pplus.arch.bo.HindexModelImpl;
import com.csc.fsg.life.pplus.arch.dao.Acrs1DAO;
import com.csc.fsg.life.pplus.arch.dao.Acrs1DAOImpl;
import com.csc.fsg.life.pplus.arch.dao.HindexDAO;
import com.csc.fsg.life.pplus.arch.dao.HindexDAOImpl;

/* Modifications: T0202, ENH1322 */

@Service("producerAgreementQTService")
public class ProducerAgreementQTServiceImpl extends MasterProducerService
		implements ProducerAgreementQTService {
	// Populate the Superior Agent information from the Hindex table
	public void findSuperiorAgentInfo(HindexModel hindexModel,  ServiceParam param)
	{
		
		HindexDAO hindexDAO = new HindexDAOImpl(param.getUserContext());
		List hindexData = hindexDAO.getSuperiorAgentInfo(hindexModel);
		HindexModel hindexModel1 = new HindexModelImpl();
		for(Iterator itt = hindexData.iterator(); itt.hasNext();)
		{
		
			hindexModel1 = (HindexModel)itt.next();
			Date effdate = hindexModel1.getEffectiveDte();
			if(effdate.after( hindexModel.getEffectiveDte())|| effdate.equals(hindexModel.getEffectiveDte()))
				break;
		
		}
		hindexModel.setSuperiorAgentId(hindexModel1.getSuperiorAgentId());
		hindexModel.setSuperiorAgtPro(hindexModel1.getSuperiorAgtPro());
	}
	
	public List<Acrs1Model> inquireACRS1(Acrs1Model model, UserContext context)
	throws DataAccessException
	{
		List<Acrs1Model> result = null;

		
		Acrs1DAO acrs1DAO = new Acrs1DAOImpl(context);
		result = acrs1DAO.selectListFromACRS1(model);
		

		if (result == null)
			result = new ArrayList<Acrs1Model>();

		return result;
	}
	
	@Override
	public List<AcrHindexModel> inquireACRHINDEX(AcrHindexModel model,
			UserContext context) throws DataAccessException {
		return this.masterInquireACRHINDEX(model, context);
	}
}
