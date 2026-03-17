package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CompModel;

/* Modifications: T0190, ENH1154, T0199, ENH1148*/

/**
	Data access class for table COMP.
**/
public class CompDAOImpl 
	extends BaseSqlSessionSupport
	implements CompDAO
{
	
	/**
	   Creates a new CompDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public CompDAOImpl(UserContext context)
    {
        super(context);
    }
    
    /**
	 *	Query COMP for 1 record.The query will be
	 *	dynamically created based upon the populated companyCd value in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the row object that matched the query.
	 */
	public CompModel selectUpdateModeIndFromCOMP(CompModel model)
	{
		return (CompModel)getSqlSession().selectOne("selectUpdateModeIndFromCOMP", model);
	}
	
	/**
	 *	Query COMP for 1 record.The query will be
	 *	dynamically created based upon the populated companyCd value in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the row object that matched the query.
	 */
	public CompModel selectAppointmentIndFromCOMP(CompModel model)
	{
		return (CompModel)getSqlSession().selectOne("selectApptIndFromCOMP", model);
	}

	/**
	 *	Query COMP by using the primary keys in the given model.
     *    companyCd
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public CompModel selectByPrimaryKey(CompModel model)
	{
		return (CompModel)getSqlSession().selectOne("selectByPrimaryKeyFromCOMP", model);
	}
	
	/**
	 *	Query COMP for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromCOMP(CompModel model)
	{
		return getSqlSession().selectList("selectListFromCOMP", model);
	}

	/**
	 *	Query COMP for 1 record.The query will be
	 *	dynamically created based upon the populated companyCd value in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the row object that matched the query.
	 */
	public CompModel selectLastUsedDebtManagementGroupNumberFromCOMPByCompanyCode(CompModel model) {
		return (CompModel) getSqlSession().selectOne("selectLastUsedDebtManagementGroupNumberFromCOMPByCompanyCode", model);
	}
}
