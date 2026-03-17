package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.RegModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table REG.
**/
public class RegDAOImpl 
	extends BaseSqlSessionSupport
	implements RegDAO
{
	
	/**
	   Creates a new RegDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public RegDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query REG by using the primary keys in the given model.
     *    recordKey
     *    fileMaintTrxCd
     *    logDtR
     *    logTime
     *    imageInd
     *    originatorCd
     *    termId
     *    operId
     *    syncFileInd
     *    recordArea
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public RegModel selectByPrimaryKey(RegModel model) throws DataAccessException
	{
		return (RegModel)getSqlSession().selectOne("selectByPrimaryKeyFromREG", model);
	}
	
	/**
	 *	Query REG for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<RegModel> selectListFromREG(RegModel model) throws DataAccessException
	{
		return getSqlSession().selectList("selectListFromREG", model);
	}


	public void insert(RegModel auditModel) throws DataAccessException
	{
		getSqlSession().insert("insertREG", auditModel);
		
	}
}
