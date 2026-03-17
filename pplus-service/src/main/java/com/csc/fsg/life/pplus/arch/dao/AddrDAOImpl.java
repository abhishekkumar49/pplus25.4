package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AddrModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table ADDR.
**/
public class AddrDAOImpl 
	extends BaseSqlSessionSupport
	implements AddrDAO
{
	
	/**
	   Creates a new AddrDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public AddrDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query ADDR by using the primary keys in the given model.
     *    companyCode
     *    addressId
     *    recordType
     *    addressType
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AddrModel selectByPrimaryKey(AddrModel model)
	{
		return (AddrModel)getSqlSession().selectOne("selectByPrimaryKeyFromADDR", model);
	}
	
	/**
	 *	Query ADDR for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromADDR(AddrModel model)
	{
		return getSqlSession().selectList("selectListFromADDR", model);
	}
}
