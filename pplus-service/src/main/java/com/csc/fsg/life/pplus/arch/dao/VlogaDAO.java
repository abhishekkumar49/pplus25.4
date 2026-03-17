package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.VlogaModel;

/* Modifications: T0190 */

/**
 * Data access interface for table VLOGA.
 */
public interface VlogaDAO
{
	/**
	 *	Query VLOGA for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<VlogaModel> selectListFromVLOGA(VlogaModel model);
	
	/**
	 * Delete all records from VLOGA with the given policy number.
	 */
	public void deleteVLOGAForPolicyNumber(String policyNumber);
	
	/**
	 * Delete all records from VLOGA with the given agent id.
	 */
	public void deleteVLOGAForAgentId(String agentId);
	
	/**
	 * Delete all records from VLOGA.
	 */
	public void deleteVLOGA();
}

