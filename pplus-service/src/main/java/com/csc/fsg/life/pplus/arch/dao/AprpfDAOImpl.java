package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table APRPF.
**/
public class AprpfDAOImpl 
	extends BaseSqlSessionSupport
	implements AprpfDAO
{
	
	/**
	   Creates a new AprpfDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public AprpfDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query APRPF by using the primary keys in the given model.
     *    companyCode
     *    agentId
     *    productType
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AprpfModel selectByPrimaryKey(AprpfModel model)
	{
		return (AprpfModel)getSqlSession().selectOne("selectByPrimaryKeyFromAPRPF", model);
	}
	
	/**
	 *	Query APRPF for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List <AprpfModel> selectListFromAPRPF(AprpfModel model)
	throws DataAccessException
	{
		return getSqlSession().selectList("selectListFromAPRPF", model);
	}
}
