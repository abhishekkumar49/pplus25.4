package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.CovcommModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PolhierModel;
import com.csc.fsg.life.pplus.arch.bo.PolhierPcrCovcommPolhies1Pcrs3Model;
import com.csc.fsg.life.pplus.arch.dao.CovcommDAO;
import com.csc.fsg.life.pplus.arch.dao.CovcommDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PolhierDAO;
import com.csc.fsg.life.pplus.arch.dao.PolhierDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PolhierPcrCovcommPolhies1Pcrs3DAO;
import com.csc.fsg.life.pplus.arch.dao.PolhierPcrCovcommPolhies1Pcrs3DAOImpl;

/* Modifications: T0202, ENH1267, PPLUS-2164, PPLUS-2156  */

/**
 * This class provides services to the Account Number List page.
 */
@Service("accountlistService")
public class ProducerAccountListServiceImpl extends MasterPolicyService
		implements ProducerAccountListService {

	@Override
	public Object findPolicy(ServiceParam param, InquiryRequest inquiryRequest)
			throws BusinessException, ServiceManagerException {
		return this.masterFindPolicy(param, inquiryRequest);
	}
	
	@Override
	public List<PolhierModel> getAccounts(ServiceParam param, PolhierModel model)
		throws BusinessException
	{
		
		List<PolhierModel> queryOutput = null;

		try
		{
			PolhierDAO dao = new PolhierDAOImpl(param.getUserContext());
			queryOutput = dao.selectListFromPOLHIER(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (queryOutput == null)
			queryOutput = new ArrayList<PolhierModel>();

		return queryOutput;
	}

	@Override
	public List<AprModel> selectByMstrAgtIdFromAPR(UserContext userContext, AprModel aprModel) 
			throws DataAccessException {
		return this.masterSelectByMstrAgtIdFromAPR(userContext, aprModel);
	}
	
	@Override
	public List<PolhierModel> getPolicyProducerGrpListByCompanyCodeAgentIdFromPOLHIER(UserContext context, PolhierModel model)
			throws DataAccessException {
				
		PolhierDAO dao = new PolhierDAOImpl(context);
		return dao.selectPolicyProducerGrpListByCompanyCodeAgentIdFromPOLHIER(model);
	}
	
	public List<CovcommModel> inquireCOVCOMM(CovcommModel covcommModel, UserContext context)
		throws DataAccessException {
		
		CovcommDAO covcommDao = new CovcommDAOImpl(context);	
		return covcommDao.selectListFromCOVCOMM(covcommModel);
	}

	@Override
	public List<PolhierPcrCovcommPolhies1Pcrs3Model> getAgentCOVCOMMPolicy(UserContext userContext, PolhierPcrCovcommPolhies1Pcrs3Model model)
			throws DataAccessException {
		
		PolhierPcrCovcommPolhies1Pcrs3DAO dao = new PolhierPcrCovcommPolhies1Pcrs3DAOImpl(userContext);
		return dao.selectAgentCOVCOMMPolicy(model);
	}
	
	@Override
	public List<PolhierPcrCovcommPolhies1Pcrs3Model> getAgentPCRPolicy(UserContext userContext, PolhierPcrCovcommPolhies1Pcrs3Model model)
			throws DataAccessException {
		
		PolhierPcrCovcommPolhies1Pcrs3DAO dao = new PolhierPcrCovcommPolhies1Pcrs3DAOImpl(userContext);
		return dao.selectAgentPCRPolicy(model);
	}

	@Override
	public List<PolhierPcrCovcommPolhies1Pcrs3Model> getPolicyListByServicingAgentId(UserContext userContext, PolhierPcrCovcommPolhies1Pcrs3Model model)
			throws DataAccessException {
		
		PolhierPcrCovcommPolhies1Pcrs3DAO dao = new PolhierPcrCovcommPolhies1Pcrs3DAOImpl(userContext);
		return dao.selectPolicyListByServicingAgentId(model);
	}

}
