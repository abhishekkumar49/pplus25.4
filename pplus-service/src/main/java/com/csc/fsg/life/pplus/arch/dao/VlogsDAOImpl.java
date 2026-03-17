package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.VlogsModel;

/* Modifications: T0190, T0199 */

/**
 * Data access class for table VLOGS.
 */
public class VlogsDAOImpl 
	extends BaseSqlSessionSupport	
	implements VlogsDAO
{
	/**
	 * Creates a new VlogsDAOImpl for the specified user context.
	 * 
	 * @param context The user context.
	 **/
    public VlogsDAOImpl(UserContext context)
    {
        super(context);
    }
    
	/**
	 * Fixes select columns.  Handles performing upper-case,
	 * right justification, etc.
	 * @param model The object to fixup values in.
	 */
    public void fixupSelectColumns(VlogsModel model)
	{
	    if (model.getLogSegCompanyCode() != null && model.getLogSegCompanyCode().trim().length() > 0 ){
			String f = model.getLogSegCompanyCode();
            f = f.toUpperCase();
            model.setLogSegCompanyCode(f);
		}
	}
	
	/**
	 *	Query VLOGS by using the primary keys in the given model.
     *     logSequenceNo;
	 *     logSubSeqNo;
	 *     logSequenceUow;
	 *     logSequenceTrx;
	 *     logSequenceSub;
	 *     logBegTimestamp;
	 *     logEndTimestamp;
	 *     logElapsedTime;
	 *     logTaskId;
	 *     logSegCompanyCode;
	 *     logSegProductCode;
	 *     logSegPolicyNumber;
	 *     logSegAgentId;
	 *     logSegAgencyId;
	 *     logSegStartTypeDate;
	 *     logSegEndTypeDate;
	 *     logSegStatCoCode;
	 *     logSegPlanCode;
	 *     logSegCvgQualifier;
	 *     logSegAgentProfile;
	 *     logSegLvl1AgentId;
	 *     logSegLvl1AgentProf;
	 *     logSegProdGroupCode;
	 *     logSegRoleCode;
	 *     logSegTaxId;
	 *     logSegAddressType;
	 *     logSegFrequencyCode;
	 *     logSegContractType;
	 *     logSegHierLevel;
	 *     logSegStateCode;
	 *     logSegLicenseType;
	 *     logSegFinraSeriesCode;
	 *     logSegAppointmentType;
	 *     logSegProductTraining;
	 *     logSegProducerType;
	 *     logSegProductLine;
	 *     logSegNoteType;
	 *     logSeggoalType;
	 *     logSegGoalLevel;
	 *     logSegDistTblId;
	 *     logSegAgentAccountId;
	 *     logSegCompElemOrGrp;
	 *     logSegProductOrGrp;
	 *     logSegCheckpointId;
	 *     logSegSchemaId;
	 *     logSegOriginatorCode;
	 *     logSegErrorArea;
	 *     logSegCopybook;
	 *     logSegImage;
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public VlogsModel selectByPrimaryKey(VlogsModel model)
	{
		fixupSelectColumns(model);
		return (VlogsModel)getSqlSession().selectOne("selectByPrimaryKeyFromVLOGS", model);
	}
	
	/**
	 *	Query VLOGS for all records.
	 *  @return a list of all rows in table.
	 */
	@SuppressWarnings("unchecked")
	public List<VlogsModel> selectAllFromVLOGS()
	{
		return getSqlSession().selectList("selectAllFromVLOGS", null);
	}

	/**
	 *	Query VLOGS for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	@SuppressWarnings("unchecked")
	public List<VlogsModel> selectListFromVLOGS(VlogsModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromVLOGS", model);
	}
	
	/**
	 *	Delete the VLOGS records for the given policy number.
	 */
	public void deleteVLOGSForPolicyNumber(String policyNumber)
	{
		policyNumber = DAOUtils.getJustifiedString(policyNumber, 15);
		getSqlSession().delete("deleteVLOGSForPolicyNumber", policyNumber);
	}
	
	/**
	 *	Delete the VLOGS records for the given agent id.
	 */
	public void deleteVLOGSForAgentId(String agentId)
	{
		agentId = DAOUtils.getJustifiedString(agentId, 10);
		getSqlSession().delete("deleteVLOGSForAgentId", agentId);
	}
	
	/**
	 *	Delete the VLOGS records for the given agency id.
	 */
	public void deleteVLOGSForAgencyId(String agencyId)
	{
		agencyId = DAOUtils.getJustifiedString(agencyId, 6);
		getSqlSession().delete("deleteVLOGSForAgencyId", agencyId);
	}
	
	/**
	 *	Delete the VLOGS records for the given tax id.
	 */
	public void deleteVLOGSForTaxId(String taxId){
		taxId = DAOUtils.getJustifiedString(taxId, 10);
		getSqlSession().delete("deleteVLOGSForTaxId", taxId);
	}
	
	/**
	 * Delete all records from VLOGS.
	 */
	public void deleteVLOGS()
	{
		getSqlSession().delete("deleteVLOGS");
	}
}

