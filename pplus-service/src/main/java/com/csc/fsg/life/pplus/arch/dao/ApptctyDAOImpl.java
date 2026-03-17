package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.ApptctyModel;

/* Modifications: T0190, T0199, PPLUS-1939, ENH1323 */

/**
	Data access class for table APPTCTY.
**/
public class ApptctyDAOImpl 
	extends BaseSqlSessionSupport
	implements ApptctyDAO
{
	
	/**
	   Creates a new ApptctyDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public ApptctyDAOImpl(UserContext context)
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
	private void fixupSelectColumns(ApptctyModel model)
	{
		String msterCompanyCode = model.getMstrCompanyCode();
		if (StringUtils.hasText(msterCompanyCode))
			model.setMstrCompanyCode(msterCompanyCode.trim().toUpperCase());

		String mstrAgentId = model.getMstrAgentId();
		if (StringUtils.hasText(mstrAgentId))
			model.setMstrAgentId(DAOUtils.getJustifiedString(mstrAgentId.trim(), 10).toUpperCase());
	}
	
	/**
	 *	Query APPTCTY by using the primary keys in the given model.
     *    mstrCompanyCode
     *    mstrAgentId
     *    stateCode
     *    statCompanyCode
     *    apptType
     *    countyCode
     *    countyTermDt
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public ApptctyModel selectByPrimaryKey(ApptctyModel model)
	{
		fixupSelectColumns(model);
		return (ApptctyModel)getSqlSession().selectOne("selectByPrimaryKeyFromAPPTCTY", model);
	}
	
	/**
	 *	Query APPTCTY for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAPPTCTY(ApptctyModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromAPPTCTY", model);
	}
	
	public ApptctyModel selectByPrimaryKeyForAPI(ApptctyModel model)
	{
		fixupSelectColumns(model);
		return (ApptctyModel)getSqlSession().selectOne("selectByPrimaryKeyForAPIFromAPPTCTY", model);
	}
}
