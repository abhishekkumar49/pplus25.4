package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CompfaModel;

/* Modifications: T0202 */

@Service("companyFinancialAccountIndexService")
public class CompanyFinancialAccountIndexServiceImpl extends MasterRulesService
		implements CompanyFinancialAccountIndexService {
	
	public List<CompfaModel> selectListFromCOMPFA(CompfaModel model, UserContext context) 
			throws DataAccessException {
		return masterSelectListFromCOMPFA(model, context);
	}

	public void updateCOMPFA(CompfaModel model, UserContext context)
			throws DataAccessException {
		masterUpdateCOMPFA(model, context);
	}

	public void insertCOMPFA(CompfaModel model, UserContext context)
			throws DataAccessException {
		masterInsertCOMPFA(model, context);
	}
	
}
