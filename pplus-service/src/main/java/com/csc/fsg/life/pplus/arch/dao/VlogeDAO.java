package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.VlogeModel;

/* Modifications: T0190 */

/**
	Data access interface for table VLOGE.
**/
public interface VlogeDAO
{
	/**
	 *	Query VLOGE by using the primary keys in the given model.
	 *  Primary Keys are:
     *    logSequenceNo
     *    logSubSeqNo
     *    logSequenceKey
     *    logTimestamp
     *    logElapsedTimestamp
     *    logTaskId
     *    logExtrCompanyCode
     *    logExtrProductCode
     *    logExtrMasterId
     *    logExtrTrxCode
     *    logExtrEffectiveDate
     *    logExtrOriginatorCode
     *    logExtrType
     *    logExtrCopybook
     *    logExtrImage
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public VlogeModel selectByPrimaryKey(VlogeModel model);
	
	/**
	 *	Query VLOGE for all records.
	 *  @return a list of all rows in table.
	 */
	public List<VlogeModel> selectAllFromVLOGE();

	/**
	 *	Query VLOGE for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<VlogeModel> selectListFromVLOGE(VlogeModel model);
	
	/**
	 * Delete all records from VLOGE with the given transaction policy number.
	 */
	public void deleteVLOGEForVLOGAPolicyNumber(String policyNumber);
	
	/**
	 * Delete all records from VLOGE with the given transaction agent id.
	 */
	public void deleteVLOGEForVLOGAAgentId(String agentId);
	
	/**
	 * Delete all records from VLOGE with the given segment policy number.
	 */
	public void deleteVLOGEForVLOGSPolicyNumber(String policyNumber);
	
	/**
	 * Delete all records from VLOGE with the given segment agent id.
	 */
	public void deleteVLOGEForVLOGSAgentId(String agentId);
	
	/**
	 * Delete all records from VLOGE with the given segment agency id.
	 */
	public void deleteVLOGEForVLOGSAgencyId(String agencyId);
	
	/**
	 * Delete all records from VLOGE with the given segment tax id.
	 */
	public void deleteVLOGEForVLOGSTaxId(String taxId);
	
	/**
	 * Delete all records from VLOGE.
	 */
	public void deleteVLOGE();
}
