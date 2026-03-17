package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AppointmentLoaModel;

/* Modifications: T0190, ENH1249, T0199 */

public class AppointmentLoaDAOImpl extends BaseSqlSessionSupport implements AppointmentLoaDAO
{
	public AppointmentLoaDAOImpl(UserContext context)
    {
        super(context);
    }
    
	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *  The object to fixup values in.
	 */
	
	private void fixupSelectColumns(AppointmentLoaModel model)
	{
		String companyCode = model.getMstrCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setMstrCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getMstrAgentId();
		if (StringUtils.hasText(agentId))
			model.setMstrAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
	}

	public List<AppointmentLoaModel> selectListFromAppointmentLoa(AppointmentLoaModel model)
			throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromAppointmentLoa", model);
	}
	
	public void insertDataAppointment(AppointmentLoaModel model) {
		getSqlSession().insert("insertDataAppointment", model);
		
	}
	
	/**
	 *	Query APPTEXT for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAPPTEXT(AppointmentLoaModel model)
	{
		return getSqlSession().selectList("selectListFromAPPTEXT", model);
	}

}
