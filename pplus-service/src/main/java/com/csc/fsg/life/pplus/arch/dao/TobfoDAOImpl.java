package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobfoModel;

/* Modifications: T0199 */

/**
	Data access class for table TOBFO.
**/
public class TobfoDAOImpl 
	extends BaseSqlSessionSupport
	implements TobfoDAO
{
	
	/**
	   Creates a new TobfoDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobfoDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOBFO by using the primary keys in the given model.
     *    companyCode
     *    stateCode
     *    tableSubset
     *    effectiveDate
     *    licenseLoa
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobfoModel selectByPrimaryKey(TobfoModel model)
	{
		return (TobfoModel)getSqlSession().selectOne("selectByPrimaryKeyFromTOBFO", model);
	}
	
	/**
	 *	Query TOBFO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<TobfoModel> selectListFromTOBFO(TobfoModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromTOBFO", model);
	}
	
	public List<TobfoModel> selectDefaultLicLoaValueFromTOBFO(TobfoModel model)
	{
		return getSqlSession().selectList("selectDefaultLicLoaValueFromTOBFO", model);
	}
	
	/**
	 * Prepare key columns for the inquiry.
	 */
	private void fixupSelectColumns(TobfoModel model)
	{
		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());
		
		String stateCode = model.getStateCode();
		if (stateCode != null)
			model.setStateCode(stateCode.trim().toUpperCase());

		String tableSubset = model.getTableSubset();
		if (tableSubset != null)
			model.setTableSubset(tableSubset.trim().toUpperCase());


		String licenseLoa = model.getLicenseLoa();
		if (licenseLoa != null)
			model.setLicenseLoa(licenseLoa.trim().toUpperCase());
	}

}
