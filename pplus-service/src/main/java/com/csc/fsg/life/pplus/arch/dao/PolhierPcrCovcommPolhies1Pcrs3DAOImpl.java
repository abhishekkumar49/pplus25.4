package com.csc.fsg.life.pplus.arch.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.PolhierPcrCovcommPolhies1Pcrs3Model;

/* Modifications: ENH1267, PPLUS-2164, PPLUS-2156 */

/**
 * Data access class for tables POLHIER, PCR, COVCOMM, POLHIES1 and PCRS3.
 */
public class PolhierPcrCovcommPolhies1Pcrs3DAOImpl
	extends BaseSqlSessionSupport
	implements PolhierPcrCovcommPolhies1Pcrs3DAO
{
	/**
	 * Creates a new PolhierDAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public PolhierPcrCovcommPolhies1Pcrs3DAOImpl(UserContext context)
	{
		super(context);
	}

	/**
	 * Query POLHIER, PCR, COVCOMM and POLHIES1 for 1 or many records. The query
	 * will be dynamically created based upon the populated attributes in the
	 * given model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<PolhierPcrCovcommPolhies1Pcrs3Model> selectAgentCOVCOMMPolicy(PolhierPcrCovcommPolhies1Pcrs3Model model) throws DataAccessException
	{
		fixupSelectColumns(model);
		List<PolhierPcrCovcommPolhies1Pcrs3Model> result = getSqlSession().selectList("selectAgentCOVCOMMPolicy", model);

		if (result == null)
			result = new ArrayList<PolhierPcrCovcommPolhies1Pcrs3Model>();

		return result;
	}
	
	/**
	 * Query POLHIER, PCR, COVCOMM and POLHIES1 for 1 or many records. The query
	 * will be dynamically created based upon the populated attributes in the
	 * given model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<PolhierPcrCovcommPolhies1Pcrs3Model> selectAgentPCRPolicy(PolhierPcrCovcommPolhies1Pcrs3Model model) throws DataAccessException
	{
		fixupSelectColumns(model);
		List<PolhierPcrCovcommPolhies1Pcrs3Model> result = getSqlSession().selectList("selectAgentPCRPolicy", model);

		if (result == null)
			result = new ArrayList<PolhierPcrCovcommPolhies1Pcrs3Model>();

		return result;
	}
	
	/**
	 * Query PCRS3, PCR and COVCOMM for 1 or many records. The query will be
	 * dynamically created based upon the populated attributes in the given
	 * model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<PolhierPcrCovcommPolhies1Pcrs3Model> selectPolicyListByServicingAgentId(PolhierPcrCovcommPolhies1Pcrs3Model model) throws DataAccessException
	{
		fixupSelectColumns(model);
		List<PolhierPcrCovcommPolhies1Pcrs3Model> result = getSqlSession().selectList("selectPolicyListByServicingAgentId", model);

		if (result == null)
			result = new ArrayList<PolhierPcrCovcommPolhies1Pcrs3Model>();

		return result;
	}

	private void fixupSelectColumns(PolhierPcrCovcommPolhies1Pcrs3Model model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String policyNumber = model.getPolicyNumber();
		if (StringUtils.hasText(policyNumber))
			model.setPolicyNumber(DAOUtils.getJustifiedString(policyNumber.trim(), 15).toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
	}
}
