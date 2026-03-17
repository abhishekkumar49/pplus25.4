package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.AcrModel;

/* Modifications: ENH1271, PPLUSDEV-7078, ENH1290 */

/**
	Data access interface for table ACR.
**/
public interface AcrDAO
{

	/**
	 *	Query ACR by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    agentId
     *    agentProfile
     *    terminationDte
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AcrModel selectByPrimaryKey(AcrModel model);
	
	public AcrModel selectByPrimaryKeyForUnique(AcrModel model);
	
	/**
	 *	Query ACR for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<AcrModel> selectListFromACR(AcrModel model);
	
	/**
	 *	Query ACR by using the Company Code and Legay id in the given model.
	 * 
	 *  @param model The object containing Company Code and Legay id values to query on.
	 *  @return the row object that matched the query.
	 */
	public AcrModel selectByCompanyCodeLegacyId(AcrModel model);

	public List<AcrModel> selectAgentProfileFromACR(AcrModel acr);
	
	public AcrModel selectHierarchyLevelFromACR(AcrModel acr);

	public List<AcrModel> selectAgentProfileAndIdFromACR(AcrModel model);

	public List<AcrModel> selectAgentProfileAndAgentIdFromACR(AcrModel acrModel);

	public List<AcrModel> selectEffDateFromACR(AcrModel acrModel);
	
	
}
