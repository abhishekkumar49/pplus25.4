package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.VlogModel;

/* Modifications: T0190 */

/**
 * Data access interface for table VLOG.
 */
public interface VlogDAO
{
	/**
	 *	Query VLOG by using the primary keys in the given model.
	 *  Primary Keys are:
     *    logSequenceNo
     *    logTimestamp
     *    logElapsedTimestamp
     *    logTaskId
     *    log1stProgram
     *    log2ndProgram
     *    log3rdProgram
     *    log4thProgram
     *    log5thProgram
     *    logOverrideCode
     *    logTableAction
     *    logLabel
     *    logResponseCode
     *    logMsgCopybook
     *    logMsgImage
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public VlogModel selectByPrimaryKey(VlogModel model);
	
	/**
	 *	Query VLOG for all records.
	 *  @return a list of all rows in table.
	 */
	public List<VlogModel> selectAllFromVLOG();

	/**
	 *	Query VLOG for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<VlogModel> selectListFromVLOG(VlogModel model);
	
	/**
	 * Delete all records from VLOG.
	 */
	public void deleteVLOG();
	
	/**
	 * Delete all records from VLOG with the given transaction policy number.
	 */
	public void deleteVLOGForVLOGAPolicyNumber(String policyNumber);
	
	/**
	 * Delete all records from VLOG with the given transaction agent id.
	 */
	public void deleteVLOGForVLOGAAgentId(String agentId);
	
	/**
	 * Delete all records from VLOG with the given segment policy number.
	 */
	public void deleteVLOGForVLOGSPolicyNumber(String policyNumber);
	
	/**
	 * Delete all records from VLOG with the given segment agent id.
	 */
	public void deleteVLOGForVLOGSAgentId(String agentId);
	
	/**
	 * Delete all records from VLOG with the given segment agency id.
	 */
	public void deleteVLOGForVLOGSAgencyId(String agencyId);
	
	/**
	 * Delete all records from VLOG with the given segment tax id.
	 */
	public void deleteVLOGForVLOGSTaxId(String taxId);
	
}