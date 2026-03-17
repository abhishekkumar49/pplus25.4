package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AgtecmModel;


/* Modifications: ENH1319 */

public class AgtecmDaoImpl extends BaseSqlSessionSupport implements AgtecmDao {

	public AgtecmDaoImpl(UserContext context) {
		super(context);
	}

	public List<AgtecmModel> selectListFromAgtecm(AgtecmModel model) {
		return getSqlSession().selectList("selectListFromAGTECM", model);
	}
}
