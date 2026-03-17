package com.csc.fsg.life.pplus.arch.dao;

/* Modifications: ENH1273 */

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.PolhistValidationModel;

public interface PolhistValidationDAO {

	/**
	 *	Query POLHIST_VALIDATION by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    policyNumber
     *    transaction
     *    producerGroupCode
     *    lvl1AgentRoleCd
     *    level1AgentId
     *    level1AgentPro
     *    hierarchyLevel
     *    agentId
     *    agentProfile
     *    errorCode
     *    errorMessage
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	
	public PolhistValidationModel selectByPrimaryKey(PolhistValidationModel model);

	/**
	 * Query POLHIST_VALIDATION for 1 or many records. The query will be
	 * dynamically created based upon the populated attributes in the given
	 * model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<PolhistValidationModel> selectListFromPOLHIST_VALIDATION(PolhistValidationModel model);
	
	public List<PolhistValidationModel> selectListFromPOLHIST_VALIDATIONAndTOBRO(PolhistValidationModel model);
}
