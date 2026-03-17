package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobwoModel;

/* Modifications: ENH1146, T0190, T0199 */

/**
	Data access class for table TOBWO.
**/
public class TobwoDAOImpl 
	extends BaseSqlSessionSupport
	implements TobwoDAO
{
	
	/**
	   Creates a new TobwoDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobwoDAOImpl(UserContext context)
    {
        super(context);
    }

	/**
	 *	Query TOBWO by using the primary keys in the given model.
     *    companyCode
     *    productGrouping
     *    schemaGroup
     *    occurNumber
     *    effectiveDate
     *    flexCompSchemaType
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobwoModel selectByPrimaryKey(TobwoModel model)
	{
		return (TobwoModel)getSqlSession().selectOne("selectByPrimaryKeyFromTOBWO", model);
	}
	
	/**
	 *	Query TOBWO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<TobwoModel> selectListFromTOBWO(TobwoModel model)
	{
		return getSqlSession().selectList("selectListFromTOBWO", model);
	}
	
	/**
	 *	Query TOBWO for 1 record. The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return The object that matched the query.
	 */
	public List<TobwoModel> selectSchemaGroups(TobwoModel model)
	{
		return getSqlSession().selectList("selectSchemaGroups", model);
	}
	
}
