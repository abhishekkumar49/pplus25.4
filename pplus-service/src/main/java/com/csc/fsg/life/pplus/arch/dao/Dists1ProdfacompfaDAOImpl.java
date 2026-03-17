package com.csc.fsg.life.pplus.arch.dao;

/* Modifications: ENH0784 */

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfacompfaModel;

public class Dists1ProdfacompfaDAOImpl extends BaseSqlSessionSupport implements Dists1ProdfacompfaDAO {

	/**
	 * Creates a new Dists1ProdfacompfaDAOImpl for the specified user context.
	 * 
	 * @param context
	 *            The user context.
	 **/
	public Dists1ProdfacompfaDAOImpl(UserContext context) {
		super(context);
	}

	
	public List<ProdfacompfaModel> selectListFromDistProdfaCompfa(
			ProdfacompfaModel model) throws DataAccessException {
		// TODO Auto-generated method stub

		List<ProdfacompfaModel> result = getSqlSession()
				.selectList("selectListFromDistProdfaCompfa", model);

		if (result == null)
			result = new ArrayList<ProdfacompfaModel>();

		return result;
	}
	
	public List <ProdfacompfaModel> selectListFromProdfacompfaForDistribution(ProdfacompfaModel prodfaCompfa) throws DataAccessException
	{
		return getSqlSession().selectList("selectListFromProdfacompfaForDistribution", prodfaCompfa);
	}
}