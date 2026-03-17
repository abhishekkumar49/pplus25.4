package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrPayModel;

/* Modifications: ENH1331 */

public class AcrPayDAOImpl extends BaseSqlSessionSupport implements AcrPayDAO {

	/**
	 * Creates a new AcrDAOImpl for the specified user context.
	 * 
	 * @param context
	 *            The user context.
	 **/
	public AcrPayDAOImpl(UserContext context) {
		super(context);
	}

	/**
	 * Query ACRPAY for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<AcrPayModel> selectPayMethodFromACRPAY(AcrPayModel model) throws DataAccessException {
		return getSqlSession().selectList("selectPayMethodFromACRPAY", model);
	}
}
