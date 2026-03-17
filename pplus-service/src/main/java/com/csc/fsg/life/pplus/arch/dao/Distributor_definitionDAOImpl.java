package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Distributor_definitionModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table DISTRIBUTOR_DEFINITION.
**/
public class Distributor_definitionDAOImpl 
	extends BaseSqlSessionSupport
	implements Distributor_definitionDAO
{
	
	/**
	   Creates a new Distributor_definitionDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Distributor_definitionDAOImpl(UserContext context)
    {
        super(context);
    }
    
    /**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *        The object to fixup values in.
	 */
	private void fixupSelectColumns(Distributor_definitionModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());
	}

	/**
	 *	Query DISTRIBUTOR_DEFINITION by using the primary keys in the given model.
     *    companyCode
     *    producerType
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
//	public Distributor_definitionModel selectByPrimaryKey(Distributor_definitionModel model)
//	{
//		return (Distributor_definitionModel)getSqlSession().selectOne("selectByPrimaryKeyFromDISTRIBUTOR_DEFINITION", model);
//	}
	
	/**
	 *	Query DISTRIBUTOR_DEFINITION for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<Distributor_definitionModel> selectListFromDISTRIBUTOR_DEFINITION(Distributor_definitionModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromDISTRIBUTOR_DEFINITION", model);
	}


	/**
	 *	Query DISTRIBUTOR_DEFINITION to Insert a new record.
	 *
	 *  @param model The object containing values to be inserted.
	 */
	public void insertDISTRIBUTOR_DEFINITION(Distributor_definitionModel model) {
		fixupSelectColumns(model);
		getSqlSession().insert("insertDISTRIBUTOR_DEFINITION", model);
		
	}

	/**
	 *	Query DISTRIBUTOR_DEFINITION to update a new record.
	 *
	 *  @param model The object containing values to be inserted.
	 */
	public void updateDISTRIBUTOR_DEFINITION(Distributor_definitionModel model) {
		fixupSelectColumns(model);
		getSqlSession().update("updateDISTRIBUTOR_DEFINITION", model);
	}


	/**
	 *	Query DISTRIBUTOR_DEFINITION to Delete a new record.
	 *
	 *  @param model 
	 */
	public void deleteDISTRIBUTOR_DEFINITION(Distributor_definitionModel model) {
		fixupSelectColumns(model);
		getSqlSession().delete("deleteDISTRIBUTOR_DEFINITION", model);
	}
}
