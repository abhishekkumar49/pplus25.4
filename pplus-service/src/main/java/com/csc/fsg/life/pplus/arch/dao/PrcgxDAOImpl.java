package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PrcgxModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table PRCGX.
**/
public class PrcgxDAOImpl 
	extends BaseSqlSessionSupport
	implements PrcgxDAO
{
	
	/**
	   Creates a new PrcgxDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public PrcgxDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query PRCGX by using the primary keys in the given model.
     *    companyCode
     *    productOrGroup
     *    compElemntOrGrp
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public PrcgxModel selectByPrimaryKey(PrcgxModel model) throws DataAccessException
	{
		return (PrcgxModel)getSqlSession().selectOne("selectByPrimaryKeyFromPRCGX", model);
	}
	
	/**
	 *	Query PRCGX for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<PrcgxModel> selectListFromPRCGX(PrcgxModel model) throws DataAccessException
	{
		return getSqlSession().selectList("selectListFromPRCGX", model);
	}
	
	/**
	 *	Query PRCGX for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<PrcgxModel> selectDistinctCompElementFromPRCGX(PrcgxModel model) throws DataAccessException
	{
		return getSqlSession().selectList("selectDistinctCompElementFromPRCGX", model);
	}
	
	/**
	 *	Update PRCGX for 1 record.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 */
	public void updatePRCGX(PrcgxModel model) throws DataAccessException
	{
		 getSqlSession().update("updatePRCGX", model);
	}
	
	/**
	 *	Insert PRCGX for 1 record.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 */
	public void insertPRCGX(PrcgxModel model) throws DataAccessException	
	{
		 getSqlSession().insert("insertPRCGX", model);
	}
	
	/**
	 *	Delete PRCGX for 1 record.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 */
	public void deletePRCGX(PrcgxModel model) throws DataAccessException
	{
		getSqlSession().delete("deletePRCGX", model);
	}
}
