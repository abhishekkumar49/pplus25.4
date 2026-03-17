package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.ContedModel;

/* Modifications: T0190, T0199, PPLUS-1939 */

/**
	Data access class for table CONTED.
**/
public class ContedDAOImpl 
	extends BaseSqlSessionSupport
	implements ContedDAO
{
	
	/**
	   Creates a new ContedDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public ContedDAOImpl(UserContext context)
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
	private void fixupSelectColumns(ContedModel model)
	{
		String msterCompanyCode = model.getMstrCompanyCode();
		if (StringUtils.hasText(msterCompanyCode))
			model.setMstrCompanyCode(msterCompanyCode.trim().toUpperCase());

		String mstrAgentId = model.getMstrAgentId();
		if (StringUtils.hasText(mstrAgentId))
			model.setMstrAgentId(DAOUtils.getJustifiedString(mstrAgentId.trim(), 10).toUpperCase());
	}
	
	/**
	 *	Query CONTED by using the primary keys in the given model.
     *    mstrCompanyCode
     *    mstrAgentId
     *    stateCode
     *    productTraining
     *    ceuEffectiveDt
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public ContedModel selectByPrimaryKey(ContedModel model)
	{
		fixupSelectColumns(model);
		return (ContedModel)getSqlSession().selectOne("selectByPrimaryKeyFromCONTED", model);
	}
	
	/**
	 *	Query CONTED for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromCONTED(ContedModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromCONTED", model);
	}
	
	/**
	 *	Query CONTED for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromCONTEDReport(ContedModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromCONTEDReport", model);
	}
	

	public void insertDataCONTED(ContedModel model) {
		fixupSelectColumns(model);
		getSqlSession().insert("insertDataCONTED", model);
		
	}
	  /**
     *  Count the CONTED records related to a particular record.
     */
    public Integer selectContedExportRecordCount(ContedModel model)
    {
    	fixupSelectColumns(model);
        return (Integer)getSqlSession().selectOne("countFromCONTED", model);
    }
}
