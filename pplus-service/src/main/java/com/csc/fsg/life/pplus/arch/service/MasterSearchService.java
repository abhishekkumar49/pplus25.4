package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.dao.AgencyDAO;
import com.csc.fsg.life.pplus.arch.dao.AgencyDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AprDAO;
import com.csc.fsg.life.pplus.arch.dao.AprDAOImpl;

/* Modifications: T0202 */

public class MasterSearchService extends MasterPolicyService {

	/**
	 * Fetches a list of APR records based on Master Agent ID
	 * 
	 * @param userContext
	 *            User session-specific run-time information
	 * @param requestData
	 *            Object containing query parameters
	 * @return List containing APR records
	 * @throws DataAccessException
	 */
	public List<AprModel> masterSelectByMstrAgtIdFromAPR(UserContext userContext, AprModel aprModel) 
			throws DataAccessException {
		return getAprDAO(userContext).selectByMstrAgtIdFromAPR(aprModel);
	}

	private AprDAO getAprDAO(UserContext userContext) {
		return (new AprDAOImpl(userContext));
	}

	public AgencyModel masterSelectAgencyByPrimaryKey(UserContext context, AgencyModel requestModel)
			throws DataAccessException {
		return getAgencyDao(context).selectByPrimaryKey(requestModel);
	}

	private AgencyDAO getAgencyDao(UserContext context) {
		return (new AgencyDAOImpl(context));
	}
	
}
