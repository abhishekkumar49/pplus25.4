package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Ahfs1agthistModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table AHFS1.
**/
public class Ahfs1agthistDAOImpl 
	extends BaseSqlSessionSupport
	implements Ahfs1agthistDAO
{
	
	/**
	   Creates a new Ahfs1DAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Ahfs1agthistDAOImpl(UserContext context)
    {
        super(context);
    }
    
	
	/**
	 *	Query AHFS1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAhfs1agthist(Ahfs1agthistModel model)
	{
		return getSqlSession().selectList("selectListFromAhfs1agthist", model);
	}
}
