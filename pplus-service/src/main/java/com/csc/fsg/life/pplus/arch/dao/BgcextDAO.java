package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;

import com.csc.fsg.life.pplus.arch.bo.*;

/* Modifications: ENH1247 */
/**
	Data access interface for table BGCEXT.
**/
public interface BgcextDAO
{

	/**
	 *	Query BGCEXT by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    agentId
     *    mstrCompanyCode
     *    mstrAgentId
     *    requestType
     *    timeStamp
     *    identityNumber
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public BgcextModel selectByPrimaryKey(BgcextModel model);
	
	/**
	 *	Query BGCEXT for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromBGCEXT(BgcextModel model);
	
	public void insertBGCEXT(BgcextModel model) ;
}
