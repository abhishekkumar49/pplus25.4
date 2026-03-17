package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.DistModel;

/* Modifications: T0199 */

/**
	Data access interface for table DIST.
**/
public interface DistDAO
{

	/**
	 *	Query DIST by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    agentId
     *    distTableId
     *    serialKeyNo
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public DistModel selectByPrimaryKey(DistModel model)
	throws DataAccessException;
	
	/**
	 *	Query DIST for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<DistModel> selectListFromDIST(DistModel model)
	throws DataAccessException;
	
	public void insertDIST(DistModel model)
	throws DataAccessException;
	
	public void deleteDIST(DistModel model)
	throws DataAccessException;
	
	public void updateTermDIST(DistModel model)
	throws DataAccessException;
	
	public void updateValidDIST(DistModel model)
	throws DataAccessException ;
	
	public List<DistModel> selectTemplatesFromDIST(DistModel model)
	throws DataAccessException;
	
	public void updateDIST(DistModel model)
	throws DataAccessException;

	public List<DistModel> selectDistIDFromDIST(DistModel model)
	throws DataAccessException;

	public DistModel selectTemplateFromDIST(DistModel distModel)
	throws DataAccessException;
}
