package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.Pcrs3Model;

/* Modifications: ENH1267 */

/**
	Data access interface for table PCRS3.
**/
public interface Pcrs3DAO
{

	/**
	 *	Query PCRS3 by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    policyNumber
     *    servAgentId
     *    servAgentProfile
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Pcrs3Model selectByPrimaryKey(Pcrs3Model model) throws DataAccessException;
	
	/**
	 *	Query PCRS3 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<Pcrs3Model> selectListFromPCRS3(Pcrs3Model model) throws DataAccessException;
}
