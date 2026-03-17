package com.csc.fsg.life.pplus.arch.dao;

import java.util.ArrayList;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;

/*Modifications: ENH1290*/

public class AprAddrDAOImpl extends BaseSqlSessionSupport implements AprAddrDAO {

	public AprAddrDAOImpl(UserContext context) {
		super(context);
	}

	@Override
	public List<AprAprPfContractAcrAddrModel> selectListFromAprAddrByCompanyCodeAndTemplateId(
			AprAprPfContractAcrAddrModel model) throws DataAccessException {
		// TODO Auto-generated method stub

		List<AprAprPfContractAcrAddrModel> result = getSqlSession()
				.selectList("selectListFromAprAddrByCompanyCodeAndTemplateId", model);

		if (result == null)
			result = new ArrayList<AprAprPfContractAcrAddrModel>();

		return result;
	}
}

