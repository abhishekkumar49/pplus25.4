package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.DistModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table DIST.
**/
public class DistDAOImpl 
	extends BaseSqlSessionSupport
	implements DistDAO
{
	
	/**
	   Creates a new DistDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public DistDAOImpl(UserContext context)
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
	private void fixupSelectColumns(DistModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
	}

	/**
	 *	Query DIST by using the primary keys in the given model.
     *    companyCode
     *    agentId
     *    distTableId
     *    serialKeyNo
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public DistModel selectByPrimaryKey(DistModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return (DistModel)getSqlSession().selectOne("selectByPrimaryKeyFromDIST", model);
	}
	
	/**
	 *	Query DIST for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<DistModel> selectListFromDIST(DistModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromDIST", model);
	}


	public void deleteDIST(DistModel model) throws DataAccessException
	{
		fixupSelectColumns(model);
		getSqlSession().delete("deleteDIST", model);
	}


	public void insertDIST(DistModel model) throws DataAccessException
	{
		fixupSelectColumns(model);
		getSqlSession().insert("insertDIST", model);
	}


	public void updateTermDIST(DistModel model)throws DataAccessException {
		fixupSelectColumns(model);
		getSqlSession().update("updateTermDIST", model);
	}
	
	public void updateValidDIST(DistModel model)throws DataAccessException {
		fixupSelectColumns(model);
		getSqlSession().update("updateValidDIST", model);
	}


	public List<DistModel> selectTemplatesFromDIST(DistModel model)throws DataAccessException 
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectTemplatesFromDIST", model);
	}


	public void updateDIST(DistModel model) throws DataAccessException
	{
		fixupSelectColumns(model);
		getSqlSession().update("updateDIST", model);
	}

	public List<DistModel> selectDistIDFromDIST(DistModel model)throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectDistIDFromDIST", model);
	}

	public DistModel selectTemplateFromDIST(DistModel distModel)throws DataAccessException {
		fixupSelectColumns(distModel);
		return (DistModel) getSqlSession().selectOne("selectTemplateFromDIST", distModel);
	}
}
