package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Pprs1Model;

/* Modifications: ENH1146B, T0199 */

/**
Data access class for table PPRS1.
**/
public class Pprs1DAOImpl 
extends BaseSqlSessionSupport
implements Pprs1DAO{

	/**
	   Creates a new Pprs1DAOImpl for the specified user context.
	   @param context The user context.
	 **/
	public Pprs1DAOImpl(UserContext context) {
		super(context);
	}
	
	/**
	 *	Query PPRS1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<Pprs1Model> selectListFromPPRS1(Pprs1Model model)throws DataAccessException
	{
		return getSqlSession().selectList("selectListFromPPRS1", model);
	}

}
