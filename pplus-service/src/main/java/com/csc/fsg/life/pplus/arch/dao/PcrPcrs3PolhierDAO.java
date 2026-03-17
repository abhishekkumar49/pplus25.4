package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.PcrPcrs3PolhierModel;

/* Modifications: ENH1271, ENH0789 */

/**
	Data access interface for tables PCR, PCRS3 and POLHIER.
**/
public interface PcrPcrs3PolhierDAO
{
	/**
	 * Query PCR, PCRS3 and POLHIER for 1 or many records. The query
	 * will be dynamically created based upon the populated attributes in the
	 * given model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<PcrPcrs3PolhierModel> selectPolicyListByServicingOffice(PcrPcrs3PolhierModel model);
	
	public List<PcrPcrs3PolhierModel> selectPolicyListByServicingProducer(PcrPcrs3PolhierModel model);
	
	public List<PcrPcrs3PolhierModel> selectPolicyListByHierarchyProducer(PcrPcrs3PolhierModel model);
	
	public List<PcrPcrs3PolhierModel> selectPolicyListByTeamId(PcrPcrs3PolhierModel model);
}
