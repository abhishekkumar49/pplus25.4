package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;

import com.csc.fsg.life.pplus.arch.bo.*;

/* Modifications: ENH1247, ENH1250 */
/**
	Data access interface for table BGCHECK.
**/
public interface BgcheckDAO
{

	/**
	 *	Query BGCHECK for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	@SuppressWarnings("rawtypes")
	public List selectListFromBGCHECK(BgcheckModel model);
	@SuppressWarnings("rawtypes")
	public List lookupBGCHECK(BgcheckModel model);
	
}
