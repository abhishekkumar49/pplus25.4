package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;

/* Modifications: ENH1290 */

public class AprAprPfContractAcrAddrDAOImpl extends BaseSqlSessionSupport implements AprAprPfContractAcrAddrDAO  {

public AprAprPfContractAcrAddrDAOImpl(UserContext context) {
		super(context);
		// TODO Auto-generated constructor stub
	}

@Override
public List<AprAprPfContractAcrAddrModel> selectListFromAprAprPfAcrAddrContract(AprAprPfContractAcrAddrModel model)
		throws DataAccessException {
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());
		String templateId = model.getTemplateId();
		//if (StringUtils.hasText(templateId))
			//model.setTemplateId(DAOUtils.getJustifiedString(templateId.trim(), 10).toUpperCase());
		return getSqlSession().selectList("selectListFromAprAprpfContractAcrAddr", model);
	}

@Override
public List<AprAprPfContractAcrAddrModel> selectListFromAprAprPfAcrAddrContractAddSearch(AprAprPfContractAcrAddrModel model)
		throws DataAccessException {
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());
		String templateId = model.getTemplateId();
		if (StringUtils.hasText(templateId))
			model.setTemplateId(DAOUtils.getJustifiedString(templateId.trim(), 10).toUpperCase());
		return getSqlSession().selectList("selectListFromAprAprpfContractAcrAddrAdd", model);
	}
}
