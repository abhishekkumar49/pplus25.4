package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.VlogtModel;

/* Modifications: T0190 */

/**
 * Data access interface for table VLOGT.
 */
public interface VlogtDAO
{
	/**
	 *	Query VLOGT by using the primary keys in the given model.
	 *  Primary Keys are:
     *    logSequenceNo
     *    logSubSeqNo
     *    logSequenceKey
     *    logTimestamp
     *    logElapsedTimestamp
     *    logTaskId
     *    logItaxTableId
     *    logItaxRequestType
     *    logItaxCompanyCode
     *    logItaxPlanCode
     *    logItaxProductCode
     *    logItaxEffectiveDate
     *    logItaxReturnStatus
     *    logItaxEntryNumber
     *    logItaxVariation
     *    logItaxIssueState
     *    logItaxLob
     *    logItaxFavCode
     *    logItaxFundNumber
     *    logItaxProgramIdent
     *    logItaxRequestEntry
     *    logItaxCopybook
     *    logItaxImage
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public VlogtModel selectByPrimaryKey(VlogtModel model);
	
	/**
	 *	Query VLOGT for all records.
	 *  @return a list of all rows in table.
	 */
	public List<VlogtModel> selectAllFromVLOGT();

	/**
	 *	Query VLOGT for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<VlogtModel> selectListFromVLOGT(VlogtModel model);
	
	/**
	 * Delete all records from VLOGT with the given transaction policy number.
	 */
	public void deleteVLOGTForVLOGAPolicyNumber(String policyNumber);
	
	/**
	 * Delete all records from VLOGT with the given transaction agent id.
	 */
	public void deleteVLOGTForVLOGAAgentId(String agentId);
	
	/**
	 * Delete all records from VLOGT with the given segment policy number.
	 */
	public void deleteVLOGTForVLOGSPolicyNumber(String policyNumber);
	
	/**
	 * Delete all records from VLOGT with the given segment agent id.
	 */
	public void deleteVLOGTForVLOGSAgentId(String agentId);
	
	/**
	 * Delete all records from VLOGT with the given segment agency id.
	 */
	public void deleteVLOGTForVLOGSAgencyId(String agencyId);
	
	/**
	 * Delete all records from VLOGT with the given segment tax id.
	 */
	public void deleteVLOGTForVLOGSTaxId(String taxId);
	
	/**
	 * Delete all records from VLOGT.
	 */
	public void deleteVLOGT();
}

