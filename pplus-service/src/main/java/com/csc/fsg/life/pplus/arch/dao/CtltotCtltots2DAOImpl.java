package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CtltotModel;

/* Modifications: T0190, T0199 */

public class CtltotCtltots2DAOImpl extends BaseSqlSessionSupport
implements CtltotCtltots2DAO{

	public CtltotCtltots2DAOImpl(UserContext context)
    {
        super(context);
    }
	
	/**
	 *	Query CTLTOT and CTLTOTS2 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List <CtltotModel> selectListFromCtltotCtltots2(CtltotModel model)throws DataAccessException
	{
		return getSqlSession().selectList("selectListFromCtltotCtltots2", model);
	}
	
}
