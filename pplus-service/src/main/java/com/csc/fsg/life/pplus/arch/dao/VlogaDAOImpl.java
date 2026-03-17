package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.VlogaModel;

/* Modifications: T0190, T0199 */

/**
 * Data access class for table VLOGA.
 */
public class VlogaDAOImpl 
	extends BaseSqlSessionSupport	
	implements VlogaDAO
{
	/**
	 * Creates a new VlogaDAOImpl for the specified user context.
	 * 
	 * @param context The user context.
	 **/
    public VlogaDAOImpl(UserContext context)
    {
        super(context);
    }

	/**
	 * Fixes select columns.  Handles performing upper-case,
	 * right justification, etc.
	 * @param model The object to fixup values in.
	 */
    public void fixupSelectColumns(VlogaModel model)
	{
	    if (model.getLogTrxCompanyCode() != null && model.getLogTrxCompanyCode().trim().length() > 0 ) {
			String f = model.getLogTrxCompanyCode();
            f = f.toUpperCase();
            model.setLogTrxCompanyCode(f);
		}
	    if (model.getLogTrxPolicyNumber() != null && model.getLogTrxPolicyNumber().trim().length() > 0 ) {
			String f = model.getLogTrxPolicyNumber();
            f = DAOUtils.getJustifiedString(f, 15);
            f = f.toUpperCase();
            model.setLogTrxPolicyNumber(f);
		}
	    if (model.getLogTrxOriginatorCode() != null && model.getLogTrxOriginatorCode().trim().length() > 0 ) {
			String f = model.getLogTrxOriginatorCode();
            f = f.toUpperCase();
            model.setLogTrxOriginatorCode(f);
		}
	}
	
	/**
	 *	Query VLOGA for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	@SuppressWarnings("unchecked")
	public List<VlogaModel> selectListFromVLOGA(VlogaModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromVLOGA", model);
	}
	
	/**
	 * Delete all records from VLOGA with the given policy number.
	 */
	public void deleteVLOGAForPolicyNumber(String policyNumber)
	{
		policyNumber = DAOUtils.getJustifiedString(policyNumber, 15);
		getSqlSession().delete("deleteVLOGAForPolicyNumber", policyNumber);
	}
	
	/**
	 * Delete all records from VLOGA with the given agent id.
	 */
	public void deleteVLOGAForAgentId(String agentId){
		agentId = DAOUtils.getJustifiedString(agentId, 10);
		getSqlSession().delete("deleteVLOGAForAgentId", agentId);
	}
	
	/**
	 * Delete all records from VLOGA.
	 */
	public void deleteVLOGA()
	{
		getSqlSession().delete("deleteVLOGA");
	}
}
