package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_percentModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table FLEXIBLE_COMPENSATION_PERCENT.
**/
public class Flexible_compensation_percentDAOImpl 
	extends BaseSqlSessionSupport
	implements Flexible_compensation_percentDAO
{
	
	/**
	   Creates a new Flexible_compensation_percentDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Flexible_compensation_percentDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query FLEXIBLE_COMPENSATION_PERCENT by using the primary keys in the given model.
     *    schemaId
     *    sequenceNumber
     *    hierarchyPosition
     *    hierarchyPercent
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Flexible_compensation_percentModel selectByPrimaryKey(Flexible_compensation_percentModel model)
	{
		return (Flexible_compensation_percentModel)getSqlSession().selectOne("selectByPrimaryKeyFromFLEXIBLE_COMPENSATION_PERCENT", model);
	}
	
	/**
	 *	Query FLEXIBLE_COMPENSATION_PERCENT for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromFLEXIBLE_COMPENSATION_PERCENT(Flexible_compensation_percentModel model)
	{
		return getSqlSession().selectList("selectListFromFLEXIBLE_COMPENSATION_PERCENT", model);
	}


	@Override
	public void insert(Flexible_compensation_percentModel model)	throws DataAccessException {
		getSqlSession().insert("insertFLEXIBLE_COMPENSATION_PERCENT", model);
	}
}
