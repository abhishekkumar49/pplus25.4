package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;

/* Modifications: ENH1290 */

public class AprAprPfContractDaoImpl extends BaseSqlSessionSupport implements AprAprPfContractDao {

	/**
	 * Creates a new AprAprPfContractDaoImpl for the specified user context.
	 * 
	 * @param context
	 *            The user context.
	 **/
	public AprAprPfContractDaoImpl(UserContext context) {
		super(context);
	}

	@Override
	public List<AprAprPfContractAcrAddrModel> selectListFromAprAprPfContract(AprAprPfContractAcrAddrModel model)
			throws DataAccessException {
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());
		String templateId = model.getTemplateId();
		if (StringUtils.hasText(templateId))
			model.setTemplateId(DAOUtils.getJustifiedString(templateId.trim(), 10).toUpperCase());
		return getSqlSession().selectList("selectListFromAprAprpfContract", model);
	}

	@Override
	public List<AprAprPfContractAcrAddrModel> selectListFromAprAprPfContractAdd(AprAprPfContractAcrAddrModel model)
			throws DataAccessException {
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());
		String templateId = model.getTemplateId();
		if (StringUtils.hasText(templateId))
			model.setTemplateId(DAOUtils.getJustifiedString(templateId.trim(), 10).toUpperCase());
		return getSqlSession().selectList("selectListFromAprAprpfContractAdd", model);
	}

	


}
