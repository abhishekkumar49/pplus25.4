package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;
import com.csc.fsg.life.pplus.arch.bo.CompfaModel;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;
import com.csc.fsg.life.pplus.arch.dao.CgrpDAO;
import com.csc.fsg.life.pplus.arch.dao.CgrpDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.CompfaDAO;
import com.csc.fsg.life.pplus.arch.dao.CompfaDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PrhiDAO;
import com.csc.fsg.life.pplus.arch.dao.PrhiDAOImpl;

/* Modifications: T0202,PPLUSDEV-21568 */

public class MasterRulesService extends BatchEventsIndexServiceImpl {
	
	public List<CompfaModel> masterSelectListFromCOMPFA(CompfaModel model, UserContext context) 
			throws DataAccessException {
		
		List<CompfaModel> result = null;

		CompfaDAO compfaDao = new CompfaDAOImpl(context);
		result = compfaDao.selectListFromCOMPFA(model);

		if (result == null)
			result = new ArrayList<CompfaModel>();

		return result;
	}

	public void masterUpdateCOMPFA(CompfaModel model, UserContext context)
			throws DataAccessException {
		CompfaDAO compfaDao = new CompfaDAOImpl(context);
		compfaDao.updateCOMPFA(model);
	}

	public void masterInsertCOMPFA(CompfaModel model, UserContext context)
			throws DataAccessException {
		CompfaDAO compfaDao = new CompfaDAOImpl(context);
		compfaDao.insertCOMPFA(model);
	}

	public List<CgrpModel> masterSelectListFromCGRP(UserContext userContext, CgrpModel requestModel) 
			throws DataAccessException {
		return getCgrpDao(userContext).selectListFromCGRP(requestModel);
	}

	private CgrpDAO getCgrpDao(UserContext userContext) {
		return (new CgrpDAOImpl(userContext));
	}

	public List<PrhiModel> masterSelectListFromPRHI(UserContext userContext, PrhiModel model) 
			throws DataAccessException {
		return getPrhiDao(userContext).selectListFromPRHI(model);
	}

	private PrhiDAO getPrhiDao(UserContext userContext) {
		return (new PrhiDAOImpl(userContext));
	}

	public List<PrhiModel> masterSelectPlancodeListFromPRHI(UserContext userContext, PrhiModel model) 
			throws DataAccessException {
		return getPrhiDao(userContext).selectListPlanCodesFromPRHI(model);
	}
}
