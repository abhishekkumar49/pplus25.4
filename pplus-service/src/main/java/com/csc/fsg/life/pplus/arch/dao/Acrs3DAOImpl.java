package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Acrs3Model;

/* Modifications: ENH1146, T0190, T0199 */
/**
	Data access class for table ACRS3.
**/
public class Acrs3DAOImpl 
	extends BaseSqlSessionSupport
	implements Acrs3DAO
{
	
	/**
	   Creates a new Acrs3DAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Acrs3DAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query ACRS3 by using the primary keys in the given model.
     *    companyCode
     *    agentId
     *    agentProfile
     *    terminationDte
     *    sequenceNumber
     *    productGrouping
     *    flexCompSchemaType
     *    flexCompSchemaId
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Acrs3Model selectByPrimaryKey(Acrs3Model model)
	{
		return (Acrs3Model)getSqlSession().selectOne("selectByPrimaryKeyFromACRS3", model);
	}
	
	/**
	 *	Query ACRS3 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromACRS3(Acrs3Model model)
	{
		return getSqlSession().selectList("selectListFromACRS3", model);
	}


	@Override
	public void insert(Acrs3Model model) {
		getSqlSession().insert("insertACRS3_DATA", model);
	}
	
}
