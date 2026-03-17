package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.VlogModel;

/* Modifications: T0190, T0199 */

/**
 * Data access class for table VLOG.
 */
public class VlogDAOImpl 
	extends BaseSqlSessionSupport 
	implements VlogDAO
{
	/**
	 * Creates a new VlogDAOImpl for the specified user context.
	 * 
	 * @param context The user context.
	 **/
    public VlogDAOImpl(UserContext context)
    {
        super(context);
    }
    
	/**
	 *	Query VLOG by using the primary keys in the given model.
     *    logSequenceNo
     *    logTimestamp
     *    logElapsedTimestamp
     *    logTaskId
     *    log1stProgram
     *    log2ndProgram
     *    log3rdProgram
     *    log4thProgram
     *    log5thProgram
     *    logOverrideCode
     *    logTableAction
     *    logLabel
     *    logResponseCode
     *    logMsgCopybook
     *    logMsgImage
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public VlogModel selectByPrimaryKey(VlogModel model)
	{
		return (VlogModel)getSqlSession().selectOne("selectByPrimaryKeyFromVLOG", model);
	}
	
	/**
	 *	Query VLOG for all records.
	 *  @return a list of all rows in table.
	 */
	@SuppressWarnings("unchecked")
	public List<VlogModel> selectAllFromVLOG()
	{
		return getSqlSession().selectList("selectAllFromVLOG", null);
	}

	/**
	 *	Query VLOG for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	@SuppressWarnings("unchecked")
	public List<VlogModel> selectListFromVLOG(VlogModel model)
	{
		return getSqlSession().selectList("selectListFromVLOG", model);
	}
	
	/**
	 * Delete all records from VLOG.
	 */
	public void deleteVLOG()
	{
		getSqlSession().delete("deleteVLOG");
	}
	
	/**
	 * Delete all records from VLOG with the given transaction policy number.
	 */
	public void deleteVLOGForVLOGAPolicyNumber(String policyNumber)
	{
		policyNumber = DAOUtils.getJustifiedString(policyNumber, 15);
		getSqlSession().delete("deleteVLOGForVLOGAPolicyNumber", policyNumber);
	}
	
	/**
	 * Delete all records from VLOG with the given transaction agent id.
	 */
	public void deleteVLOGForVLOGAAgentId(String agentId)
	{
		agentId = DAOUtils.getJustifiedString(agentId, 10);
		getSqlSession().delete("deleteVLOGForVLOGAAgentId", agentId);
	}
	
	/**
	 * Delete all records from VLOG with the given segment policy number.
	 */
	public void deleteVLOGForVLOGSPolicyNumber(String policyNumber)
	{
		policyNumber = DAOUtils.getJustifiedString(policyNumber, 15);
		getSqlSession().delete("deleteVLOGForVLOGSPolicyNumber", policyNumber);
	}
	
	/**
	 * Delete all records from VLOG with the given segment agent id.
	 */
	public void deleteVLOGForVLOGSAgentId(String agentId)
	{
		agentId = DAOUtils.getJustifiedString(agentId, 10);
		getSqlSession().delete("deleteVLOGForVLOGSAgentId", agentId);
	}
	
	/**
	 * Delete all records from VLOG with the given segment agency id.
	 */
	public void deleteVLOGForVLOGSAgencyId(String agencyId)
	{
		agencyId = DAOUtils.getJustifiedString(agencyId, 6);
		getSqlSession().delete("deleteVLOGForVLOGSAgencyId", agencyId);
	}
	
	/**
	 * Delete all records from VLOG with the given segment tax id.
	 */
	public void deleteVLOGForVLOGSTaxId(String taxId)
	{
		taxId = DAOUtils.getJustifiedString(taxId, 10);
		getSqlSession().delete("deleteVLOGForVLOGSTaxId", taxId);
	}
}

