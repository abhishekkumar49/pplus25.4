package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.Dists1Model;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;
import com.csc.fsg.life.pplus.arch.dao.DistDAO;
import com.csc.fsg.life.pplus.arch.dao.DistDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Dists1DAO;
import com.csc.fsg.life.pplus.arch.dao.Dists1DAOImpl;

/* Modifications: T0202, T0199 */

@Service("templateDistributionIndexService")
public class TemplateDistributionIndexServiceImpl extends MasterRulesService
    implements TemplateDistributionIndexService
{

	public List<CgrpModel> selectListFromCGRP(UserContext userContext, CgrpModel requestModel) 
			throws DataAccessException{
		return masterSelectListFromCGRP(userContext, requestModel);
	}

	public List<PrhiModel> selectListFromPRHI(UserContext userContext, PrhiModel model) 
			throws DataAccessException {
		return masterSelectListFromPRHI(userContext, model);
	}

	public List<Dists1Model> selectListFromDISTS1(UserContext context, Dists1Model dists1Model) 
			throws DataAccessException {
		return getDists1Dao(context).selectListFromDISTS1(dists1Model);
	}

	public List<DistModel> selectListFromDIST(UserContext context, DistModel distModel) 
			throws DataAccessException {
		return getDistDao(context).selectListFromDIST(distModel);
	}
	
	public void insertDIST(UserContext context, DistModel distModel)
			throws DataAccessException {
		getDistDao(context).insertDIST(distModel);
	}

	public void insertDISTS1(UserContext context, Dists1Model dists1Model)
			throws DataAccessException {
		getDists1Dao(context).insertDISTS1(dists1Model);
	}

	public void updateDIST(UserContext context, DistModel distModel)
			throws DataAccessException {
		getDistDao(context).updateDIST(distModel);
	}

	public void updateDISTS1(UserContext context, Dists1Model dists1Model)
			throws DataAccessException {
		getDists1Dao(context).updateDISTS1(dists1Model);
	}

	public void delete2DISTS1(UserContext context, Dists1Model dists1Model)
			throws DataAccessException {
		getDists1Dao(context).delete2DISTS1(dists1Model);
	}

	private DistDAO getDistDao(UserContext context) {
		return (new DistDAOImpl(context));
	}

	private Dists1DAO getDists1Dao(UserContext context) {
		return (new Dists1DAOImpl(context));
	}
}
