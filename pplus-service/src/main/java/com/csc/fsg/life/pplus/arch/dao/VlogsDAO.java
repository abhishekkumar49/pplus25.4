package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.VlogsModel;

/* Modifications: T0190 */

/**
 * Data access interface for table VLOGT.
 */
public interface VlogsDAO
{
	/**
	 *	Query VLOGS by using the primary keys in the given model.
	 *  Primary Keys are:
     *     logSequenceNo;
	 *     logSubSeqNo;
	 *     logSequenceUow;
	 *     logSequenceTrx;
	 *     logSequenceSub;
	 *     logBegTimestamp;
	 *     logEndTimestamp;
	 *     logElapsedTime;
	 *     logTaskId;
	 *     logSegCompanyCode;
	 *     logSegProductCode;
	 *     logSegPolicyNumber;
	 *     logSegAgentId;
	 *     logSegAgencyId;
	 *     logSegStartTypeDate;
	 *     logSegEndTypeDate;
	 *     logSegStatCoCode;
	 *     logSegPlanCode;
	 *     logSegCvgQualifier;
	 *     logSegAgentProfile;
	 *     logSegLvl1AgentId;
	 *     logSegLvl1AgentProf;
	 *     logSegProdGroupCode;
	 *     logSegRoleCode;
	 *     logSegTaxId;
	 *     logSegAddressType;
	 *     logSegFrequencyCode;
	 *     logSegContractType;
	 *     logSegHierLevel;
	 *     logSegStateCode;
	 *     logSegLicenseType;
	 *     logSegFinraSeriesCode;
	 *     logSegAppointmentType;
	 *     logSegProductTraining;
	 *     logSegProducerType;
	 *     logSegProductLine;
	 *     logSegNoteType;
	 *     logSeggoalType;
	 *     logSegGoalLevel;
	 *     logSegDistTblId;
	 *     logSegAgentAccountId;
	 *     logSegCompElemOrGrp;
	 *     logSegProductOrGrp;
	 *     logSegCheckpointId;
	 *     logSegSchemaId;
	 *     logSegOriginatorCode;
	 *     logSegErrorArea;
	 *     logSegCopybook;
	 *     logSegImage;
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public VlogsModel selectByPrimaryKey(VlogsModel model);
	
	/**
	 *	Query VLOGS for all records.
	 *  @return a list of all rows in table.
	 */
	public List<VlogsModel> selectAllFromVLOGS();

	/**
	 *	Query VLOGS for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<VlogsModel> selectListFromVLOGS(VlogsModel model);
	
	/**
	 *	Delete the VLOGS records for the given policy number.
	 */
	public void deleteVLOGSForPolicyNumber(String policyNumber);
	
	/**
	 *	Delete the VLOGS records for the given agent id.
	 */
	public void deleteVLOGSForAgentId(String agentId);
	
	/**
	 *	Delete the VLOGS records for the given agency id.
	 */
	public void deleteVLOGSForAgencyId(String agencyId);
	
	/**
	 *	Delete the VLOGS records for the given tax id.
	 */
	public void deleteVLOGSForTaxId(String taxId);
	
	/**
	 * Delete all records from VLOGS.
	 */
	public void deleteVLOGS();
}

