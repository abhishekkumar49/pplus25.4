package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Distributor_product_lineModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table DISTRIBUTOR_PRODUCT_LINE.
**/
public class Distributor_product_lineDAOImpl 
	extends BaseSqlSessionSupport
	implements Distributor_product_lineDAO
{
	
	/**
	   Creates a new Distributor_product_lineDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Distributor_product_lineDAOImpl(UserContext context)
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
	private void fixupSelectColumns(Distributor_product_lineModel model)
	{
		String companyCode = model.getMstrCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setMstrCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getMstrAgentId();
		if (StringUtils.hasText(agentId))
			model.setMstrAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
	}

	/**
	 *	Query DISTRIBUTOR_PRODUCT_LINE by using the primary keys in the given model.
     *    mstrCompanyCode
     *    mstrAgentId
     *    productLine
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
//	public Distributor_product_lineModel selectByPrimaryKey(Distributor_product_lineModel model)
//	{
//		fixupSelectColumns(model);
//		return (Distributor_product_lineModel)getSqlSession().selectOne("selectByPrimaryKeyFromDISTRIBUTOR_PRODUCT_LINE", model);
//	}
	
	/**
	 *	Query DISTRIBUTOR_PRODUCT_LINE for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<Distributor_product_lineModel> selectListFromDISTRIBUTOR_PRODUCT_LINE(Distributor_product_lineModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromDISTRIBUTOR_PRODUCT_LINE", model);
	}


	@Override
	public void insertIntoDISTRIBUTOR_PRODUCT_LINE(Distributor_product_lineModel model) {
		fixupSelectColumns(model);
		getSqlSession().insert("insertIntoDISTRIBUTOR_PRODUCT_LINE", model);
	}


	@Override
	public void updateDISTRIBUTOR_PRODUCT_LINE(Distributor_product_lineModel model) {
		fixupSelectColumns(model);
		getSqlSession().update("updateDISTRIBUTOR_PRODUCT_LINE", model);
	}


	@Override
	public void deleteFromDISTRIBUTOR_PRODUCT_LINE(Distributor_product_lineModel model) {
		fixupSelectColumns(model);
		getSqlSession().delete("deleteFromDISTRIBUTOR_PRODUCT_LINE", model);
	}
}
