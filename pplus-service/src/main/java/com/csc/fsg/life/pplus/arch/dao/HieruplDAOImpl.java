package com.csc.fsg.life.pplus.arch.dao;

import java.util.Date;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.HieruplModel;

/* Modifications: T0190, T0199 */

/**
 * Data access class for table HIERUPL.
 */
public class HieruplDAOImpl
	extends BaseSqlSessionSupport
	implements HieruplDAO
{
	/**
	 * Creates a new HieruplDAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public HieruplDAOImpl(UserContext context)
	{
		super(context);
	}

	private void formatDates(HieruplModel model) {

		Date hindexEffDate = model.getHindexEffDte();
		if(hindexEffDate != null)
			model.setHindexEffDte(format(hindexEffDate));
		
		Date acrTermDate = model.getAcrTermDte();
		if(acrTermDate != null)
			model.setAcrTermDte(format(acrTermDate));
	}

	private Date format(Date date) {
		return java.sql.Date.valueOf(DateHelper.toFormattedISOShortString(date));
	}

	/**
	 * Query HIERUPL by using the primary keys in the given model. taskKey
	 * companyCode hierarchyLevel agentId agentProfile superiorAgentId
	 * superiorAgtPro acrTermDte hindexCmpEffDte lastName firstName
	 * corporateName acrTimeStamp hindexTimeStamp contractType subordinateInd
	 * 
	 * @param model
	 *        The object containing primary key values to query on.
	 * @return the row object that matched the query.
	 */
	public HieruplModel selectByPrimaryKey(HieruplModel model) throws DataAccessException
	{
		formatDates(model);
		return (HieruplModel) getSqlSession().selectOne("selectByPrimaryKeyFromHIERUPL", model);
	}

	/**
	 * Query HIERUPL for 1 or many records. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	@SuppressWarnings("unchecked")
	public List<HieruplModel> selectListFromHIERUPL(HieruplModel model) throws DataAccessException
	{
		formatDates(model);
		return getSqlSession().selectList("selectListFromHIERUPL", model);
	}

	/**
	 * Query HIERUPL for rows comprising outcome of a Hierarchy Management task.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	@SuppressWarnings("unchecked")
	public List<HieruplModel> selectTaskOutcomeFromHIERUPL(HieruplModel model) throws DataAccessException
	{
		formatDates(model);
		return getSqlSession().selectList("selectTaskOutcomeFromHIERUPL", model);
	}

	/**
	 * Delete from HIERUPL rows comprising outcome of hierarchy upline search.
	 * 
	 * @param model
	 *        The object containing values indicating what to delete.
	 */
	public void deleteFromHIERUPL(HieruplModel model) throws DataAccessException
	{
		getSqlSession().delete("deleteFromHIERUPL", model);
	}
}
