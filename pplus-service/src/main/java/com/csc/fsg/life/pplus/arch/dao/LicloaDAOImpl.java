package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;

/* Modifications: T0190, T0199, PPLUS-1939 */

/**
	Data access class for table LICLOA.
**/
public class LicloaDAOImpl 
	extends BaseSqlSessionSupport
	implements LicloaDAO
{
	
	/**
	   Creates a new LicloaDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public LicloaDAOImpl(UserContext context)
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
	private void fixupSelectColumns(LicloaModel model)
	{
		String msterCompanyCode = model.getMstrCompanyCode();
		if (StringUtils.hasText(msterCompanyCode))
			model.setMstrCompanyCode(msterCompanyCode.trim().toUpperCase());

		String mstrAgentId = model.getMstrAgentId();
		if (StringUtils.hasText(mstrAgentId))
			model.setMstrAgentId(DAOUtils.getJustifiedString(mstrAgentId.trim(), 10).toUpperCase());
	}

	/**
	 *	Query LICLOA by using the primary keys in the given model.
     *    mstrCompanyCode
     *    mstrAgentId
     *    stateCode
     *    licenseType
     *    licLoaEffDt
     *    licenseLoa
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public LicloaModel selectByPrimaryKey(LicloaModel model)
	{
		fixupSelectColumns(model);
		return (LicloaModel)getSqlSession().selectOne("selectByPrimaryKeyFromLICLOA", model);
	}
	
	/**
	 *	Query LICLOA for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromLICLOA(LicloaModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromLICLOA", model);
	}
}
