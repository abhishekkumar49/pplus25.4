package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;
import com.csc.fsg.life.pplus.arch.bo.AprAprpfModel;

/* Modifications: ENH1148, ENH1290 */

public class AprAprPfDAOImpl extends BaseSqlSessionSupport implements  AprAprPfDAO {

	/**
	 * Creates a new AprAprPfDAOImpl for the specified user context.
	 * 
	 * @param context
	 *            The user context.
	 **/
	public AprAprPfDAOImpl(UserContext context) {
		super(context);
	}

	private void fixupSelectColumns(AprAprpfModel model) {
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());
		
		String agentId = model.getProducerId();
		if (StringUtils.hasText(agentId))
			model.setProducerId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
		
		
	}

	@Override
	public List<AprAprpfModel> selectListFromAprAprpf(AprAprpfModel model) throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromAprAprpf", model);
	}
	
	@Override
	public List<AprAprPfContractAcrAddrModel> selectListFromAprByCompanyCodeAndTemplateId(
			AprAprPfContractAcrAddrModel model) throws DataAccessException {
		
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());
		
		String templateId = model.getTemplateId();
		if (StringUtils.hasText(templateId))
			model.setTemplateId(DAOUtils.getJustifiedString(templateId.trim(), 10).toUpperCase());
		return getSqlSession().selectList("selectListFromAprByCompanyCodeAndTemplateId", model);
	}

}
