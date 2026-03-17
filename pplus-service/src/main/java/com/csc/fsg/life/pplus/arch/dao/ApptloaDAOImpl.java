package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModel;

/* Modifications: T0190, T0199, PPLUS-1939 */

/**
	Data access class for table APPTLOA.
**/
public class ApptloaDAOImpl 
	extends BaseSqlSessionSupport
	implements ApptloaDAO
{
	
	/**
	   Creates a new ApptloaDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public ApptloaDAOImpl(UserContext context)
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
	private void fixupSelectColumns(ApptloaModel model)
	{
		String msterCompanyCode = model.getMstrCompanyCode();
		if (StringUtils.hasText(msterCompanyCode))
			model.setMstrCompanyCode(msterCompanyCode.trim().toUpperCase());

		String mstrAgentId = model.getMstrAgentId();
		if (StringUtils.hasText(mstrAgentId))
			model.setMstrAgentId(DAOUtils.getJustifiedString(mstrAgentId.trim(), 10).toUpperCase());
	}

	/**
	 *	Query APPTLOA by using the primary keys in the given model.
     *    mstrCompanyCode
     *    mstrAgentId
     *    stateCode
     *    statCompanyCode
     *    apptType
     *    loaCode
     *    apptLoaTermDt
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public ApptloaModel selectByPrimaryKey(ApptloaModel model)
	{
		fixupSelectColumns(model);
		return (ApptloaModel)getSqlSession().selectOne("selectByPrimaryKeyFromAPPTLOA", model);
	}
	
	/**
	 *	Query APPTLOA for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAPPTLOA(ApptloaModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromAPPTLOA", model);
	}
}
