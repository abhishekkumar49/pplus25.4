package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.RevalModel;

/* Modifications: T0190, T0199, PPLUS-3773 */

/**
	Data access class for table REVAL.
**/
public class RevalDAOImpl 
	extends BaseSqlSessionSupport
	implements RevalDAO
{
	
	/**
	   Creates a new RevalDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public RevalDAOImpl(UserContext context)
    {
        super(context);
    }
    
    /**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *        The object to fixup values in.
	 */
	private void fixupSelectColumns(RevalModel model)
	{
		String masterAgentId = model.getMstrAgentId();
		if (StringUtils.hasText(masterAgentId))
			model.setMstrAgentId(DAOUtils.getJustifiedString(masterAgentId.trim(), 10).toUpperCase());
		
	}

	/**
	 *	Query REVAL by using the primary keys in the given model.
     *    mstrAgentId
     *    stateCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public RevalModel selectByPrimaryKey(RevalModel model)
	{
		fixupSelectColumns(model);
		return (RevalModel)getSqlSession().selectOne("selectByPrimaryKeyFromREVAL", model);
	}
	
	/**
	 *	Query REVAL for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List <RevalModel> selectListFromREVAL(RevalModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromREVAL", model);
	}
	
	public void insertREVAL(RevalModel revalModel) throws DataAccessException
	{
		fixupSelectColumns(revalModel);
		getSqlSession().insert("insertREVAL", revalModel);
	}
}
