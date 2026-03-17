package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;

/* Modifications: T0190, T0199, ENH1291 */

/**
	Data access class for table RTRX.
**/
public class RtrxDAOImpl 
	extends BaseSqlSessionSupport
	implements RtrxDAO
{
	
	/**
	   Creates a new RtrxDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public RtrxDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query RTRX by using the primary keys in the given model.
     *    companyCd
     *    policyNum
     *    agentId
     *    agentProfile
     *    trxCd
     *    effDtR
     *    dtProcessed
     *    timeProcessed
     *    groupProcessInd
     *    operId
     *    termId
     *    originatorCd
     *    onlineDelRevInd
     *    sortClassCd
     *    sortSeq
     *    sortDtR
     *    fileCd
     *    processDtR
     *    sysSourceCd
     *    revCd
     *    revDtR
     *    revFileCd
     *    sourceOfTrxCd
     *    trxAmt
     *    adminSeqNo
     *    covSeqNo
     *    explodeInd
     *    prodCdPrefix
     *    prodCdSuffix
     *    clientControlNum
     *    clientIdNum
     *    admnPostNumber
     *    errArea
     *    fundNumber
     *    tradePtnrIdNum
     *    clrngHouseName
     *    tradePtnrCtlNum
     *    clrngHousCtlNum
     *    distrCustActNum
     *    distrTrxIdNum
     *    applCtlNum
     *    transactInfo
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public RtrxModel selectByPrimaryKey(RtrxModel model) throws DataAccessException
	{
		return (RtrxModel)getSqlSession().selectOne("selectByPrimaryKeyFromRTRX", model);
	}
	
	/**
	 *	Query RTRX for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<RtrxModel> selectListFromRTRX(RtrxModel model) throws DataAccessException
	{
		return getSqlSession().selectList("selectListFromRTRX", model);
	}
	
	public int deleteRtrx(RtrxModel rtrxModel) throws DataAccessException
	{
		return getSqlSession().update("deleteRtrx", rtrxModel);
	}

	public List<RtrxModel> selectAllErrorEventRecords(RtrxModel requestData) throws DataAccessException
	{
		return getSqlSession().selectList("selectAllErrorEventRecords", requestData);
	}
	
}
