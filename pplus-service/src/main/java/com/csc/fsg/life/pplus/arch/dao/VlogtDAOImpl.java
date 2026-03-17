package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.VlogtModel;

/* Modifications: T0190, T0199 */

/**
 * Data access class for table VLOGT.
 */
public class VlogtDAOImpl 
	extends BaseSqlSessionSupport	
	implements VlogtDAO
{
	/**
	 * Creates a new VlogtDAOImpl for the specified user context.
	 * 
	 * @param context The user context.
	 **/
    public VlogtDAOImpl(UserContext context)
    {
        super(context);
    }
    
	/**
	 * Fixes select columns.  Handles performing upper-case,
	 * right justification, etc.
	 * @param model The object to fixup values in.
	 */
    public void fixupSelectColumns(VlogtModel model)
	{
	    if (model.getLogItaxCompanyCode() != null && model.getLogItaxCompanyCode().trim().length() > 0 ){
			String f = model.getLogItaxCompanyCode();
            f = f.toUpperCase();
            model.setLogItaxCompanyCode(f);
		}
	}
	
	/**
	 *	Query VLOGT by using the primary keys in the given model.
     *    logSequenceNo
     *    logSubSeqNo
     *    logSequenceKey
     *    logTimestamp
     *    logElapsedTimestamp
     *    logTaskId
     *    logItaxTableId
     *    logItaxRequestType
     *    logItaxCompanyCode
     *    logItaxPlanCode
     *    logItaxProductCode
     *    logItaxEffectiveDate
     *    logItaxReturnStatus
     *    logItaxEntryNumber
     *    logItaxVariation
     *    logItaxIssueState
     *    logItaxLob
     *    logItaxFavCode
     *    logItaxFundNumber
     *    logItaxProgramIdent
     *    logItaxRequestEntry
     *    logItaxCopybook
     *    logItaxImage
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public VlogtModel selectByPrimaryKey(VlogtModel model)
	{
		fixupSelectColumns(model);
		return (VlogtModel)getSqlSession().selectOne("selectByPrimaryKeyFromVLOGT", model);
	}
	
	/**
	 *	Query VLOGT for all records.
	 *  @return a list of all rows in table.
	 */
	@SuppressWarnings("unchecked")
	public List<VlogtModel> selectAllFromVLOGT()
	{
		return getSqlSession().selectList("selectAllFromVLOGT", null);
	}

	/**
	 *	Query VLOGT for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	@SuppressWarnings("unchecked")
	public List<VlogtModel> selectListFromVLOGT(VlogtModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromVLOGT", model);
	}
	
	/**
	 * Delete all records from VLOGT with the given transaction policy number.
	 */
	public void deleteVLOGTForVLOGAPolicyNumber(String policyNumber)
	{
		policyNumber = DAOUtils.getJustifiedString(policyNumber, 15);
		getSqlSession().delete("deleteVLOGTForVLOGAPolicyNumber", policyNumber);
	}
	
	/**
	 * Delete all records from VLOGT with the given transaction agent id.
	 */
	public void deleteVLOGTForVLOGAAgentId(String agentId)
	{
		agentId = DAOUtils.getJustifiedString(agentId, 10);
		getSqlSession().delete("deleteVLOGTForVLOGAAgentId", agentId);
	}
	
	/**
	 * Delete all records from VLOGT with the given segment policy number.
	 */
	public void deleteVLOGTForVLOGSPolicyNumber(String policyNumber)
	{
		policyNumber = DAOUtils.getJustifiedString(policyNumber, 15);
		getSqlSession().delete("deleteVLOGTForVLOGSPolicyNumber", policyNumber);
	}
	
	/**
	 * Delete all records from VLOGT with the given segment agent id.
	 */
	public void deleteVLOGTForVLOGSAgentId(String agentId)
	{
		agentId = DAOUtils.getJustifiedString(agentId, 10);
		getSqlSession().delete("deleteVLOGTForVLOGSAgentId", agentId);
	}
	
	/**
	 * Delete all records from VLOGT with the given segment agency id.
	 */
	public void deleteVLOGTForVLOGSAgencyId(String agencyId)
	{
		agencyId = DAOUtils.getJustifiedString(agencyId, 6);
		getSqlSession().delete("deleteVLOGTForVLOGSAgencyId", agencyId);
	}
	
	/**
	 * Delete all records from VLOGT with the given segment tax id.
	 */
	public void deleteVLOGTForVLOGSTaxId(String taxId)
	{
		taxId = DAOUtils.getJustifiedString(taxId, 10);
		getSqlSession().delete("deleteVLOGTForVLOGSTaxId", taxId);
	}
	
	/**
	 * Delete all records from VLOGT.
	 */
	public void deleteVLOGT()
	{
		getSqlSession().delete("deleteVLOGT");
	}
}

