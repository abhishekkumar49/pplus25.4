package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.VlogeModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table VLOGE.
**/
public class VlogeDAOImpl 
	extends BaseSqlSessionSupport
	implements VlogeDAO
{
	/**
	   Creates a new VlogeDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public VlogeDAOImpl(UserContext context)
    {
        super(context);
    }
    
	/**
	 * Fixes select columns.  Handles performing upper-case,
	 * right justification, etc.
	 * @param model The object to fixup values in.
	 */
    public void fixupSelectColumns(VlogeModel model)
	{
	    if (model.getLogExtrCompanyCode() != null && model.getLogExtrCompanyCode().trim().length() > 0 ) {
			String f = model.getLogExtrCompanyCode();
            f = f.toUpperCase();
            model.setLogExtrCompanyCode(f);
		}
	    if (model.getLogExtrPolicyNumber() != null && model.getLogExtrPolicyNumber().trim().length() > 0 ) {
			String f = model.getLogExtrPolicyNumber();
            f = DAOUtils.getJustifiedString(f, 15);
            f = f.toUpperCase();
            model.setLogExtrPolicyNumber(f);
		}
	}
	
	/**
	 *	Query VLOGE by using the primary keys in the given model.
     *    logSequenceNo
     *    logSubSeqNo
     *    logSequenceKey
     *    logTimestamp
     *    logElapsedTimestamp
     *    logTaskId
     *    logExtrCompanyCode
     *    logExtrProductCode
     *    logExtrMasterId
     *    logExtrTrxCode
     *    logExtrEffectiveDate
     *    logExtrOriginatorCode
     *    logExtrType
     *    logExtrCopybook
     *    logExtrImage
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public VlogeModel selectByPrimaryKey(VlogeModel model)
	{
		fixupSelectColumns(model);
		return (VlogeModel)getSqlSession().selectOne("selectByPrimaryKeyFromVLOGE", model);
	}
	
	/**
	 *	Query VLOGE for all records.
	 *  @return a list of all rows in table.
	 */
	@SuppressWarnings("unchecked")
	public List<VlogeModel> selectAllFromVLOGE()
	{
		return getSqlSession().selectList("selectAllFromVLOGE", null);
	}

	/**
	 *	Query VLOGE for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	@SuppressWarnings("unchecked")
	public List<VlogeModel> selectListFromVLOGE(VlogeModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromVLOGE", model);
	}
	
	/**
	 * Delete all records from VLOGE with the given transaction policy number.
	 */
	public void deleteVLOGEForVLOGAPolicyNumber(String policyNumber)
	{
		policyNumber = DAOUtils.getJustifiedString(policyNumber, 15);
		getSqlSession().delete("deleteVLOGEForVLOGAPolicyNumber", policyNumber);
	}
	
	/**
	 * Delete all records from VLOGE with the given transaction agent id.
	 */
	public void deleteVLOGEForVLOGAAgentId(String agentId)
	{
		agentId = DAOUtils.getJustifiedString(agentId, 10);
		getSqlSession().delete("deleteVLOGEForVLOGAAgentId", agentId);
	}
	
	/**
	 * Delete all records from VLOGE with the given segment policy number.
	 */
	public void deleteVLOGEForVLOGSPolicyNumber(String policyNumber)
	{
		policyNumber = DAOUtils.getJustifiedString(policyNumber, 15);
		getSqlSession().delete("deleteVLOGEForVLOGSPolicyNumber", policyNumber);
	}
	
	/**
	 * Delete all records from VLOGE with the given segment agent id.
	 */
	public void deleteVLOGEForVLOGSAgentId(String agentId)
	{
		agentId = DAOUtils.getJustifiedString(agentId, 10);
		getSqlSession().delete("deleteVLOGEForVLOGSAgentId", agentId);
	}
	
	/**
	 * Delete all records from VLOGE with the given segment agency id.
	 */
	public void deleteVLOGEForVLOGSAgencyId(String agencyId)
	{
		agencyId = DAOUtils.getJustifiedString(agencyId, 6);
		getSqlSession().delete("deleteVLOGEForVLOGSAgencyId", agencyId);
	}
	
	/**
	 * Delete all records from VLOGE with the given segment tax id.
	 */
	public void deleteVLOGEForVLOGSTaxId(String taxId)
	{
		taxId = DAOUtils.getJustifiedString(taxId, 10);
		getSqlSession().delete("deleteVLOGEForVLOGSTaxId", taxId);
	}
	
	/**
	 * Delete all records from VLOGE.
	 */
	public void deleteVLOGE()
	{
		getSqlSession().delete("deleteVLOGE");
	}
}
