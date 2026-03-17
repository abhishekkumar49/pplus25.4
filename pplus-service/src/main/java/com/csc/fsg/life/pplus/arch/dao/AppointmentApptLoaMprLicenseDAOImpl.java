package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AppointmentApptLoaMprLicenseModel;

/* Modifications: ENH1246, T0199, ENH1291 */

public class AppointmentApptLoaMprLicenseDAOImpl extends BaseSqlSessionSupport
		implements AppointmentApptLoaMprLicenseDAO {
	
	public AppointmentApptLoaMprLicenseDAOImpl(UserContext context) {
		super(context);
	}

	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *            The object to fixup values in.
	 */
	private void fixupSelectColumns(AppointmentApptLoaMprLicenseModel model) {
		String companyCode = model.getMstrCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setMstrCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getMstrAgentId();
		if (StringUtils.hasText(agentId))
			model.setMstrAgentId(DAOUtils
					.getJustifiedString(agentId.trim(), 10).toUpperCase());
		
		String mstrAgentIdPagingKey = model.getMstrAgentIdPagingKey();
		if (StringUtils.hasText(mstrAgentIdPagingKey))
			model.setMstrAgentIdPagingKey(DAOUtils
					.getJustifiedString(mstrAgentIdPagingKey.trim(), 10).toUpperCase());
		
		String companyCodePagingKey = model.getMstrCompanyCodePagingKey();
		if (StringUtils.hasText(companyCodePagingKey))
			model.setMstrCompanyCodePagingKey(companyCodePagingKey.trim().toUpperCase());
	}

	public List<AppointmentApptLoaMprLicenseModel> selectListFromAppointmentApptLoaAprMprLicense(
			AppointmentApptLoaMprLicenseModel model) throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromAppointmentApptLoaMprLicense", model);
	}

}
