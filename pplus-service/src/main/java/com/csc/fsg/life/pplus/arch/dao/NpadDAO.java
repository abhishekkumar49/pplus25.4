package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

// Data Models
import com.csc.fsg.life.pplus.arch.bo.NpadModel;

/* Modifications: ENH1312  */

/**
	Data access interface for table NPAD.
**/
public interface NpadDAO
{

	/**
	 *	Query NPAD by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCd
     *    policyNumber
     *    agencyNum
     *    agentId
     *    noteType
     *    originalOperid
     *    originalDtR
     *    changedOperid
     *    changedDtR
     *    beginDtR
     *    endDtR
     *    noteOrigination
     *    noteResolution
     *    noteSeverity
     *    notepadData
     *    timeStamp
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public NpadModel selectByPrimaryKey(NpadModel model);
	
	/**
	 *	AMI Query NPAD by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCd
     *    policyNumber
     *    agencyNum
     *    agentId
     *    noteType
     *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public NpadModel selectAmiRecordByPrimaryKey(NpadModel model);
	
	/**
	 *	Query NPAD for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromNPAD(NpadModel model);
}
