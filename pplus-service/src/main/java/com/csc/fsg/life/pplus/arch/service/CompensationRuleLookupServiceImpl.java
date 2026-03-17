package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;
import com.csc.fsg.life.pplus.arch.bo.BusinessRuleModelKeyView;
import com.csc.fsg.life.pplus.arch.bo.Tob2oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob3oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob4oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob5oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob8oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob9oModel;
import com.csc.fsg.life.pplus.arch.bo.TobaoModel;
import com.csc.fsg.life.pplus.arch.bo.TobboModel;
import com.csc.fsg.life.pplus.arch.bo.TobcoModel;
import com.csc.fsg.life.pplus.arch.bo.TobdoModel;
import com.csc.fsg.life.pplus.arch.bo.TobeoModel;
import com.csc.fsg.life.pplus.arch.bo.TobfoModel;
import com.csc.fsg.life.pplus.arch.bo.TobgoModel;
import com.csc.fsg.life.pplus.arch.bo.TobhoModel;
import com.csc.fsg.life.pplus.arch.bo.TobioModel;
import com.csc.fsg.life.pplus.arch.bo.TobjoModel;
import com.csc.fsg.life.pplus.arch.bo.TobnoModel;
import com.csc.fsg.life.pplus.arch.bo.TobpoModel;
import com.csc.fsg.life.pplus.arch.bo.TobqoModel;
import com.csc.fsg.life.pplus.arch.bo.TobvrModel;
import com.csc.fsg.life.pplus.arch.bo.TobxoModel;
import com.csc.fsg.life.pplus.arch.bo.Toc2oModel;
import com.csc.fsg.life.pplus.arch.dao.Acrs1DAO;
import com.csc.fsg.life.pplus.arch.dao.Acrs1DAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Tob2oDAO;
import com.csc.fsg.life.pplus.arch.dao.Tob2oDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Tob3oDAO;
import com.csc.fsg.life.pplus.arch.dao.Tob3oDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Tob4oDAO;
import com.csc.fsg.life.pplus.arch.dao.Tob4oDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Tob5oDAO;
import com.csc.fsg.life.pplus.arch.dao.Tob5oDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Tob8oDAO;
import com.csc.fsg.life.pplus.arch.dao.Tob8oDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Tob9oDAO;
import com.csc.fsg.life.pplus.arch.dao.Tob9oDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobaoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobaoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobboDAO;
import com.csc.fsg.life.pplus.arch.dao.TobboDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobcoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobcoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobdoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobdoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobeoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobeoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobfoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobfoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobgoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobgoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobhoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobhoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobioDAO;
import com.csc.fsg.life.pplus.arch.dao.TobioDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobjoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobjoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobnoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobnoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobpoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobpoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobqoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobqoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobvrDAO;
import com.csc.fsg.life.pplus.arch.dao.TobvrDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobxoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobxoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Toc2oDAO;
import com.csc.fsg.life.pplus.arch.dao.Toc2oDAOImpl;

/* Modifications : ENH1261, ENH1319 */

@Service("compensationRuleLookupService")
public class CompensationRuleLookupServiceImpl
	extends BusinessService
	implements CompensationRuleLookupService
{
	private static final long serialVersionUID = -7484646576231245950L;

	/**
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for Plan Codes inquiry.
	 * 
	 * @return A list of plan codes matching key data supplied in
	 *         <em>model,</em> and retrieved from <em>TOB2O</em>.
	 * 
	 * @exception BusinessException
	 */
	public List<String> getPlanCodes(ServiceParam param, Tob2oModel model)
		throws BusinessException
	{
		Tob2oDAO dao = new Tob2oDAOImpl(param.getUserContext());
		Set<String> planCodes = new HashSet<String>();

		try
		{
			List<Tob2oModel> results = dao.selectWildcardListFromTOB2O(model);
			for (Tob2oModel result : results)
				planCodes.add(result.getBaseCovPlanCd());
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return new ArrayList<String>(planCodes);
	}

	/**
	 * Retrieve from table TOB2O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<Tob2oModel> lookupOb2Rules(ServiceParam param, Tob2oModel model)
		throws BusinessException
	{
		
		Tob2oDAO dao = new Tob2oDAOImpl(param.getUserContext());
		List<Tob2oModel> rules = null;

		try
		{
			rules = dao.selectWildcardListFromTOB2O(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
		if(rules == null)
			rules = new ArrayList<Tob2oModel>();

		// There is no need to remove obsolete rules here, because the SQL query
		// used to produce the result returns at most one database row.
		return rules;
	}

	/**
	 * Retrieve from table TOB3O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<Tob3oModel> lookupOb3Rules(ServiceParam param, Tob3oModel model)
		throws BusinessException
	{
		
		Tob3oDAO dao = new Tob3oDAOImpl(param.getUserContext());
		List<Tob3oModel> rules = null;

		try
		{
			rules = dao.selectListByTableSubsetFromTOB3O(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<Tob3oModel>();
		}
		else
		{
			//removeObsoleteRules(rules);
			return rules;
		}
	}
	
	
	/**
	 * Retrieve from table TOB3O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<Tob3oModel> lookupRateoverrideOb3Rules(ServiceParam param, Tob3oModel model)
		throws BusinessException
	{
		
		Tob3oDAO dao = new Tob3oDAOImpl(param.getUserContext());
		List<Tob3oModel> rules = null;

		try
		{
			rules = dao.selectRateOveerrideListByTableSubsetFromTOB3O(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<Tob3oModel>();
		}
		else
		{
			//removeObsoleteRules(rules);
			return rules;
		}
	}
	
	/**
	 * Retrieve from table TOB4O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<Tob4oModel> lookupOb4Rules(ServiceParam param, Tob4oModel model)
		throws BusinessException
	{
		
		Tob4oDAO dao = new Tob4oDAOImpl(param.getUserContext());
		List<Tob4oModel> rules = null;

		try
		{
			rules = dao.selectWildcardListFromTOB4O(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<Tob4oModel>();
		}
		else
		{
			//removeObsoleteRules(rules);
			return rules;
		}
	}

	/**
	 * Retrieve from table TOB5O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<Tob5oModel> lookupOb5Rules(ServiceParam param, Tob5oModel model)
		throws BusinessException
	{
		
		Tob5oDAO dao = new Tob5oDAOImpl(param.getUserContext());
		List<Tob5oModel> rules = null;

		try
		{
			rules = dao.selectWildcardListFromTOB5O(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<Tob5oModel>();
		}
		else
		{
			//removeObsoleteRules(rules);
			return rules;
		}
	}

	/**
	 * Retrieve from table TOBAO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<TobaoModel> lookupObaRules(ServiceParam param, TobaoModel model)
		throws BusinessException
	{
		
		TobaoDAO dao = new TobaoDAOImpl(param.getUserContext());
		List<TobaoModel> rules = null;

		try
		{
			 rules = dao.selectWildcardFromTOBAO(model);
			
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<TobaoModel>();
		}
		else
		{
			//removeObsoleteRules(rules);
			return rules;
		}
	}

	/**
	 * Retrieve from table TOBCO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<TobcoModel> lookupObcRules(ServiceParam param, TobcoModel model)
		throws BusinessException
	{
		
		TobcoDAO dao = new TobcoDAOImpl(param.getUserContext());
		List<TobcoModel> rules = null;

		try
		{
			 rules = dao.selectWildcardFromTOBCO(model);
			
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<TobcoModel>();
		}
		else
		{
			//removeObsoleteRules(rules);
			return rules;
		}
	}

	/**
	 * Retrieve from table TOBEO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<TobeoModel> lookupObeRules(ServiceParam param, TobeoModel model)
		throws BusinessException
	{
		
		TobeoDAO dao = new TobeoDAOImpl(param.getUserContext());
		List<TobeoModel> rules = null;

		try
		{
			rules = dao.selectWildcardListFromTOBEO(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<TobeoModel>();
		}
		else
		{
			//removeObsoleteRules(rules);
			return rules;
		}
	}
	
	/**
	 * Retrieve from table TOBFO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<TobfoModel> lookupObfRules(ServiceParam param, TobfoModel model)
		throws BusinessException
	{
		
		TobfoDAO dao = new TobfoDAOImpl(param.getUserContext());
		List<TobfoModel> rules = null;

		try
		{
			rules = dao.selectListFromTOBFO(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<TobfoModel>();
		}
		else
		{
			//removeObsoleteRules(rules);
			return rules;
		}
	}
	
	
	/**
	 * Retrieve from table TOBGO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<TobgoModel> lookupObgRules(ServiceParam param, TobgoModel model)
		throws BusinessException
	{
		
		TobgoDAO dao = new TobgoDAOImpl(param.getUserContext());
		List<TobgoModel> rules = null;

		try
		{
			rules = dao.selectWildcardFromTOBGO(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<TobgoModel>();
		}
		else
		{
			//removeObsoleteRules(rules);
			return rules;
		}
	}

	
	/**
	 * Retrieve from table TOBHO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<TobhoModel> lookupObhRules(ServiceParam param, TobhoModel model)
		throws BusinessException
	{
		
		TobhoDAO dao = new TobhoDAOImpl(param.getUserContext());
		List<TobhoModel> rules = null;

		try
		{
			rules = dao.selectListFromTOBHO(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<TobhoModel>();
		}
		else
		{
			//removeObsoleteRules(rules);
			return rules;
		}
	}
	
	
	/**
	 * Retrieve from table TOBIO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<TobioModel> lookupObiRules(ServiceParam param, TobioModel model)
		throws BusinessException
	{
		
		TobioDAO dao = new TobioDAOImpl(param.getUserContext());
		List<TobioModel> rules = null;

		try
		{
			rules = dao.selectListFromTOBIO(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<TobioModel>();
		}
		else
		{
			//removeObsoleteRules(rules);
			return rules;
		}
	}
	
	
	/**
	 * Retrieve from table TOBJO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<TobjoModel> lookupObjRules(ServiceParam param, TobjoModel model)
		throws BusinessException
	{
		
		TobjoDAO dao = new TobjoDAOImpl(param.getUserContext());
		List<TobjoModel> rules = null;

		try
		{
			rules = dao.selectListFromTOBJO(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<TobjoModel>();
		}
		else
		{
			//removeObsoleteRules(rules);
			return rules;
		}
	}
	
	


	

	/**
	 * Retrieve from table TOBVR business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<TobvrModel> lookupObvRules(ServiceParam param, TobvrModel model)
		throws BusinessException
	{
		
		TobvrDAO dao = new TobvrDAOImpl(param.getUserContext());
		List<TobvrModel> rules = null;

		try
		{
			rules = dao.selectWildcardListFromTOBVR(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<TobvrModel>();
		}
		else
		{
			//removeObsoleteRules(rules);
			return rules;
		}
	}

	/**
	 * Retrieve from table ACRS1 Commission Rate Overrides matching the key data
	 * in <em>model</em>.<br>
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the rate overrides lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<Acrs1Model> lookupCommissionRateOverrides(ServiceParam param, Acrs1Model model)
		throws BusinessException
	{
		
		Acrs1DAO dao = new Acrs1DAOImpl(param.getUserContext());
		List<Acrs1Model> overrides = null;

		try
		{
			overrides = dao.selectWildcardListFromACRS1(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (overrides == null)
			return new ArrayList<Acrs1Model>();
		else
			return overrides;
	}

	/**
	 * Iterate through all elements in <em>rules</em>, and identify those, that
	 * have been made obsolete by other elements with identical key data, except
	 * for more recent effective date. Remove all obsolete elements from
	 * <em>rules</em>.
	 */
	private void removeObsoleteRules(List<? extends BusinessRuleModelKeyView> rules)
	{
		// Identify and eliminate obsolete versions of all elements in rules.
		Map<String, BusinessRuleModelKeyView> latestRulesMap = new HashMap<String, BusinessRuleModelKeyView>();
		for (BusinessRuleModelKeyView rule : rules)
		{
			String partialKey = rule.getKeyStringWithNoEffectiveDate();
			BusinessRuleModelKeyView previousRule = latestRulesMap.get(partialKey);
			if (previousRule == null || previousRule.getEffectiveDate().before(rule.getEffectiveDate()))
				latestRulesMap.put(partialKey, rule);
		}

		// Build a collection of latest versions of all elements in rules.
		Set<Map.Entry<String, BusinessRuleModelKeyView>> latestRulesSet = latestRulesMap.entrySet();
		List<BusinessRuleModelKeyView> latestRulesCollection = new ArrayList<BusinessRuleModelKeyView>();
		for (Map.Entry<String, BusinessRuleModelKeyView> entry : latestRulesSet)
			latestRulesCollection.add(entry.getValue());

		// Remove all but the latest versions of all elements from the given
		// list of rules.
		rules.retainAll(latestRulesCollection);
	}

	/**
	 * Retrieve from table TOBDO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	public List<TobdoModel> lookupObdRules(ServiceParam param, TobdoModel model)
			throws BusinessException {
		TobdoDAO dao = new TobdoDAOImpl(param.getUserContext());
		List<TobdoModel> rules = null;

		try
		{
			rules = dao.selectListFromTOBDO(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<TobdoModel>();
		}
		else
			return rules;
	}
	
	/**
	 * Retrieve from table TOB8O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@SuppressWarnings("unchecked")
	public List<Tob8oModel> lookupOb8Rules(ServiceParam param, Tob8oModel model)
			throws BusinessException {
		Tob8oDAO dao = new Tob8oDAOImpl(param.getUserContext());
		List<Tob8oModel> rules = null;

		try
		{
			rules = dao.selectListFromTOB8O(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<Tob8oModel>();
		}
		else
			return rules;
	}
	
	
	/**
	 * Retrieve from table TOB9O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@SuppressWarnings("unchecked")
	public List<Tob9oModel> lookupOb9Rules(ServiceParam param, Tob9oModel model)
			throws BusinessException {
		Tob9oDAO dao = new Tob9oDAOImpl(param.getUserContext());
		List<Tob9oModel> rules = null;

		try
		{
			rules = dao.selectListFromTOB9O(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<Tob9oModel>();
		}
		else
			return rules;
	}
	
	
	
	/**
	 * Retrieve from table TOBqO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@SuppressWarnings("unchecked")
	public List<TobqoModel> lookupObqRules(ServiceParam param, TobqoModel model)
			throws BusinessException {
		TobqoDAO dao = new TobqoDAOImpl(param.getUserContext());
		List<TobqoModel> rules = null;

		try
		{
			rules = dao.selectListFromTOBQO(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<TobqoModel>();
		}
		else
			return rules;
	}
	
	
	
	/**
	 * Retrieve from table TOBbO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@SuppressWarnings("unchecked")
	public List<TobboModel> lookupObbRules(ServiceParam param, TobboModel model)
			throws BusinessException {
		TobboDAO dao = new TobboDAOImpl(param.getUserContext());
		List<TobboModel> rules = null;

		try
		{
			rules = dao.selectListFromTOBBO(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<TobboModel>();
		}
		else
			return rules;
	}

	/**
	 * Retrieve from table TOBnO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@SuppressWarnings("unchecked")
	public List<TobnoModel> lookupObnRules(ServiceParam param, TobnoModel model) throws BusinessServiceException {
		TobnoDAO dao = new TobnoDAOImpl(param.getUserContext());
		List<TobnoModel> rules = null;

		try
		{
			rules = dao.selectWildcardFromTOBNO(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<TobnoModel>();
		}
		else
			return rules;
	}

	/**
	 * Retrieve from table TOBpO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@SuppressWarnings("unchecked")
	public List<TobpoModel> lookupObpRules(ServiceParam param, TobpoModel model)
			throws BusinessException {
		TobpoDAO dao = new TobpoDAOImpl(param.getUserContext());
		List<TobpoModel> rules = null;

		try
		{
			rules = dao.selectWildcardFromTOBPO(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<TobpoModel>();
		}
		else
			return rules;
	}
	
	/**
	 * Retrieve from table TOBXO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@SuppressWarnings("unchecked")
	public List<TobxoModel> lookupObxRules(ServiceParam param, TobxoModel model)
			throws BusinessException {
		TobxoDAO dao = new TobxoDAOImpl(param.getUserContext());
		List<TobxoModel> rules = null;

		try {
			rules = dao.selectListFromTOBXO(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
		return rules;
	}
	
	/**
	 * Retrieve from table TOC2O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@Override
	public List<Toc2oModel> lookupOc2Rules(UserContext context, Toc2oModel model)
			throws BusinessException {
		Toc2oDAO dao = new Toc2oDAOImpl(context);
		List<Toc2oModel> rules = null;

		try {
			rules = dao.selectWildCardListFromTOC2O(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
		return rules;
	}
}
