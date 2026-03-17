package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.PolhierPcrCovcommPolhies1Pcrs3Model;

/* Modifications: ENH1267, PPLUS-2164, PPLUS-2156 */

/**
	Data access interface for tables POLHIER, PCR, COVCOMM, POLHIES1 and PCRS3.
**/
public interface PolhierPcrCovcommPolhies1Pcrs3DAO
{
	/**
	 * Query POLHIER, PCR, COVCOMM and POLHIES1 for 1 or many records. The query
	 * will be dynamically created based upon the populated attributes in the
	 * given model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<PolhierPcrCovcommPolhies1Pcrs3Model> selectAgentCOVCOMMPolicy(PolhierPcrCovcommPolhies1Pcrs3Model model);
	
	/**
	 * Query POLHIER, PCR, COVCOMM and POLHIES1 for 1 or many records. The query
	 * will be dynamically created based upon the populated attributes in the
	 * given model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<PolhierPcrCovcommPolhies1Pcrs3Model> selectAgentPCRPolicy(PolhierPcrCovcommPolhies1Pcrs3Model model);
	
	/**
	 * Query PCRS3, PCR and COVCOMM for 1 or many records. The query will be
	 * dynamically created based upon the populated attributes in the given
	 * model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<PolhierPcrCovcommPolhies1Pcrs3Model> selectPolicyListByServicingAgentId(PolhierPcrCovcommPolhies1Pcrs3Model model);
}
