package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobuoModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table TOBUO.
**/
public class TobuoDAOImpl 
	extends BaseSqlSessionSupport
	implements TobuoDAO
{
	
	/**
	   Creates a new TobuoDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobuoDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOBUO by using the primary keys in the given model.
     *    companyCode
     *    variationCode1
     *    variationCode2
     *    duration
     *    trxCode
     *    premiumCategory
     *    occurNumber
     *    effectiveDate
     *    flexCompSchemaType
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobuoModel selectByPrimaryKey(TobuoModel model)
	{
		return (TobuoModel)getSqlSession().selectOne("selectByPrimaryKeyFromTOBUO", model);
	}
	
	/**
	 *	Query TOBUO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBUO(TobuoModel model)
	{
		return getSqlSession().selectList("selectListFromTOBUO", model);
	}
}
