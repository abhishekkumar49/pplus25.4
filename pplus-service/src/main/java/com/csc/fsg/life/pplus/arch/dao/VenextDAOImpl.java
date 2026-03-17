package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.VenextModel;

/* Modifications: ENH1247, T0199 */

/**
	Data access class for table VENEXT.
**/
public class VenextDAOImpl 
	extends BaseSqlSessionSupport
	implements VenextDAO
{
	
	/**
	   Creates a new VenextDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public VenextDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query VENEXT by using the primary keys in the given model.
     *    vendorId
     *    extractType
     *    courseId
     *    vendorCourseId
     *    extractFrequency
     *    nextExtractDate
     *    lastExtractDate
     *    lastChgOperator
     *    lastChgDate
     *    timeStamp
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public VenextModel selectByPrimaryKey(VenextModel model)
	{
		return (VenextModel)getSqlSession().selectOne("selectByPrimaryKeyFromVENEXT", model);
	}
	
	/**
	 *	Query VENEXT for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromVENEXT(VenextModel model)
	{
		return getSqlSession().selectList("selectListFromVENEXT", model);
	}
	/**
	 *	Query VENEXT to Insert a new record.
	 *
	 *  @param model The object containing values to be inserted.
	 *  @return the object model containing the inserted values.
	 */
	public VenextModel insertVENEXT(VenextModel model) throws DataAccessException
	{
		return null;
	}
	
	/**
	 *	Query VENEXT to Update an existing record.
	 *
	 *  @param model The object containing values to be updated.
	 *  @return integer to indicate whether update is successful or not.
	 */
	public int updateVENEXT(VenextModel model) throws DataAccessException
	{
		return 0;
	}
	
	/**
	 * Query VENEXT to Delete an existing record.
	 * 
	 * @param model
	 *            The object containing key values corresponding to the table
	 *            row to be deleted.
	 * @return integer to indicate whether delete is successful or not.
	 */
	public int deleteVENEXT(VenextModel model) throws DataAccessException
	{
		return 0;
	}
}
