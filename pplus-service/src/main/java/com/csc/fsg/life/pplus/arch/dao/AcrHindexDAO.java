package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.AdvisorBillingAbility;

/* Modifications : ENH1322, ENH1341 */

public interface AcrHindexDAO {

	public List <AcrHindexModel> selectListFromAcrHindex(AcrHindexModel model)
	throws DataAccessException;
	
	public List <AdvisorBillingAbility> selectListFromAcrHindexForBillingActivity(AcrHindexModel model)
			throws DataAccessException;
	
	public List<AcrHindexModel> selectAgreementListFromAcrHINDEXByAgentIdProfile(AcrHindexModel model)
			throws DataAccessException;
	
	
}
