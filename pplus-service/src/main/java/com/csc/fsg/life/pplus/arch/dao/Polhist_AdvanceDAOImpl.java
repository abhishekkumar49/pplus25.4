package com.csc.fsg.life.pplus.arch.dao;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Polhist_AdvanceModel;

public class Polhist_AdvanceDAOImpl extends BaseSqlSessionSupport implements Polhist_AdvanceDAO {

	public Polhist_AdvanceDAOImpl(UserContext context) {
		super(context);
		// TODO Auto-generated constructor stub
	}
	
	/**
	 *	Query POLHIST_ADVANCE by using the primary keys in the given model.
     *    companyCode
     *    policyNumber
     *    fileCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	
	public Polhist_AdvanceModel selectByPrimaryKey(Polhist_AdvanceModel model)
	{
		
		return (Polhist_AdvanceModel)getSqlSession().selectOne("selectByPrimaryKeyFromPOLHIST_ADVANCE", model);
	}
}
