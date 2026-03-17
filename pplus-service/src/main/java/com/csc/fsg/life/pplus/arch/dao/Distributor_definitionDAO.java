package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.Distributor_definitionModel;

/* Modifications: T0199 */

/**
	Data access interface for table DISTRIBUTOR_DEFINITION.
**/
public interface Distributor_definitionDAO
{

	/**
	 *	Query DISTRIBUTOR_DEFINITION by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    producerType
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	//public Distributor_definitionModel selectByPrimaryKey(Distributor_definitionModel model);
	
	/**
	 *	Query DISTRIBUTOR_DEFINITION for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<Distributor_definitionModel> selectListFromDISTRIBUTOR_DEFINITION(Distributor_definitionModel model);

	public void insertDISTRIBUTOR_DEFINITION(Distributor_definitionModel model);

	public void updateDISTRIBUTOR_DEFINITION(Distributor_definitionModel model);

	public void deleteDISTRIBUTOR_DEFINITION(Distributor_definitionModel model);
}
