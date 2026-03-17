package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.Acrs3Model;

/* Modifications: ENH1146, T0199 */
/**
	Data access interface for table ACRS3.
**/
public interface Acrs3DAO
{

	/**
	 *	Query ACRS3 by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    agentId
     *    agentProfile
     *    terminationDte
     *    sequenceNumber
     *    productGrouping
     *    flexCompSchemaType
     *    flexCompSchemaId
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Acrs3Model selectByPrimaryKey(Acrs3Model model);
	
	/**
	 *	Query ACRS3 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromACRS3(Acrs3Model model);
	
	/**
	 *	Insert record in ACRS3.
	 *	@param  model The object containing values to be inserted.
	 */
	public void insert(Acrs3Model model);
	
}
