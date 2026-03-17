package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;
import com.csc.fsg.life.pplus.arch.bo.PrcgxModel;
import com.csc.fsg.life.pplus.arch.bo.PrcgxPrhiModel;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;
import com.csc.fsg.life.pplus.arch.dao.PrcgxDAO;
import com.csc.fsg.life.pplus.arch.dao.PrcgxDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PrcgxPrhiDAO;
import com.csc.fsg.life.pplus.arch.dao.PrcgxPrhiDAOImpl;

/* Modifications: T0202,PPLUSDEV-21568 */

@Service("productGroupIndexService")
public class ProductGroupIndexServiceImpl extends MasterRulesService implements
		ProductGroupIndexService {

	public List<PrcgxPrhiModel> selectListFromPrcgxPrhi(
			UserContext userContext, PrcgxPrhiModel model)
			throws DataAccessException {
		return getPrcgxPrhiDAO(userContext).selectListFromPrcgxPrhi(model);
	}

	public void deletePRCGX(UserContext userContext, PrcgxModel model)
			throws DataAccessException {
		getPrcgxDAO(userContext).deletePRCGX(model);
	}

	public List<PrcgxModel> selectDistinctCompElementFromPRCGX(
			UserContext userContext, PrcgxModel model)
			throws DataAccessException {
		return getPrcgxDAO(userContext).selectDistinctCompElementFromPRCGX(model);
	}

	public void insertPRCGX(UserContext userContext, PrcgxModel prcgxModel)
			throws DataAccessException {
		getPrcgxDAO(userContext).insertPRCGX(prcgxModel);
	}
	
	public List<CgrpModel> selectListFromCGRP(UserContext userContext, CgrpModel requestModel) throws DataAccessException{
		return masterSelectListFromCGRP(userContext, requestModel);
	}

	public List<PrhiModel> selectListFromPRHI(UserContext userContext, PrhiModel model) throws DataAccessException {
		return masterSelectListFromPRHI(userContext, model);
	}

	private PrcgxPrhiDAO getPrcgxPrhiDAO(UserContext userContext) {
		return (new PrcgxPrhiDAOImpl(userContext));
	}

	private PrcgxDAO getPrcgxDAO(UserContext userContext) {
		return (new PrcgxDAOImpl(userContext));
	}
	
	public List<PrhiModel> selectPlanCodeListFromPrhi(UserContext userContext, PrhiModel model)
			throws  DataAccessException {
		return masterSelectPlancodeListFromPRHI(userContext, model);
	}

	

	
}
