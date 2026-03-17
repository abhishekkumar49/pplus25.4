package com.csc.fsg.life.pplus.arch.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.PcrPcrs3PolhierModel;

/* Modifications: ENH1271, ENH0789 */

/**
	Data access interface for tables PCR, PCRS3 and POLHIER.
**/
public class PcrPcrs3PolhierDAOImpl extends BaseSqlSessionSupport implements PcrPcrs3PolhierDAO {
	
	/**
	 * Creates a new PcrPcrs3PolhierDAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public PcrPcrs3PolhierDAOImpl(UserContext context)
	{
		super(context);
	}

	/**
	 * Query PCR, PCRS3, POLHIER and ADVANCE for 1 or many records. The query
	 * will be dynamically created based upon the populated attributes in the
	 * given model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<PcrPcrs3PolhierModel> selectPolicyListByServicingOffice(PcrPcrs3PolhierModel model) throws DataAccessException
	{
		fixupSelectColumns(model);
		List<PcrPcrs3PolhierModel> result = getSqlSession().selectList("selectPolicyListByServicingOffice", model);

		if (result == null)
			result = new ArrayList<PcrPcrs3PolhierModel>();

		return result;
	}
	
	public List<PcrPcrs3PolhierModel> selectPolicyListByServicingProducer(PcrPcrs3PolhierModel model) throws DataAccessException
	{
		fixupSelectColumns(model);
		List<PcrPcrs3PolhierModel> result = getSqlSession().selectList("selectPolicyListByServicingProducer", model);

		if (result == null)
			result = new ArrayList<PcrPcrs3PolhierModel>();

		return result;
	}
	
	public List<PcrPcrs3PolhierModel> selectPolicyListByHierarchyProducer(PcrPcrs3PolhierModel model) throws DataAccessException
	{
		fixupSelectColumns(model);
		List<PcrPcrs3PolhierModel> result = getSqlSession().selectList("selectPolicyListByHierarchyProducer", model);

		if (result == null)
			result = new ArrayList<PcrPcrs3PolhierModel>();

		return result;
	}
	
	public List<PcrPcrs3PolhierModel> selectPolicyListByTeamId(PcrPcrs3PolhierModel model) throws DataAccessException
	{
		fixupSelectColumns(model);
		List<PcrPcrs3PolhierModel> result = getSqlSession().selectList("selectPolicyListByTeamId", model);

		if (result == null)
			result = new ArrayList<PcrPcrs3PolhierModel>();

		return result;
	}
	
	private void fixupSelectColumns(PcrPcrs3PolhierModel model)
	{
		String policyNumber = model.getPolicyNumber();
		if (StringUtils.hasText(policyNumber))
			model.setPolicyNumber(DAOUtils.getJustifiedString(policyNumber.trim(), 15).toUpperCase());
		
		String policyNumberFrom = model.getPolicyNumberFrom();
		if (StringUtils.hasText(policyNumberFrom))
			model.setPolicyNumberFrom(DAOUtils.getJustifiedString(policyNumberFrom.trim(), 15).toUpperCase());
		
		String policyNumberTo = model.getPolicyNumberTo();
		if (StringUtils.hasText(policyNumberTo))
			model.setPolicyNumberTo(DAOUtils.getJustifiedString(policyNumberTo.trim(), 15).toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
		
		String level1AgentId = model.getLevel1AgentId();
		if (StringUtils.hasText(level1AgentId))
			model.setLevel1AgentId(DAOUtils.getJustifiedString(level1AgentId.trim(), 10).toUpperCase());
		
		String currentAgentId = model.getCurrentAgentId();
		if (StringUtils.hasText(currentAgentId))
			model.setCurrentAgentId(DAOUtils.getJustifiedString(currentAgentId.trim(), 10).toUpperCase());
		
		String currentLevel1AgentId = model.getCurrentLevel1AgentId();
		if (StringUtils.hasText(currentLevel1AgentId))
			model.setCurrentLevel1AgentId(DAOUtils.getJustifiedString(currentLevel1AgentId.trim(), 10).toUpperCase());
		
		String servicingAgentId = model.getServicingProducerId();
		if (StringUtils.hasText(servicingAgentId))
			model.setServicingProducerId(DAOUtils.getJustifiedString(servicingAgentId.trim(), 10).toUpperCase());
		
		String servicingOffice = model.getServicingOffice();
		if (StringUtils.hasText(servicingOffice))
			model.setServicingOffice(DAOUtils.getJustifiedString(servicingOffice.trim(), 6).toUpperCase());
	}
}
