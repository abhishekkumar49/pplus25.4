package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.policy.bo.PolicyAdvanceCommissionTransaction;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrx;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrx;

/* Modifications: T0202 */

/**
 * This interface must be implemented by a service used to add policies, with
 * optional coverage and advances information.
 * <p>
 * This service has been developed for XML Gateway.
 */
@ServiceMetaData(functionalId="producer.maintenance.agentadvancesXMLGService")
public interface AgentAdvancesService
	extends Service
{
	/**
	 * Add a policy with optional coverages and advances information.
	 * 
	 * @param param
	 *        User-session specific run-time information.
	 * 
	 * @param policies
	 *         A list of objects, each used to generate a Policy (NEA AND EA)
	 *        transaction. 
	 * 
	 * @param coverages
	 *        A list of objects, each used to generate a Coverage Submit (NGS)
	 *        transaction. If coverage information is not to be submitted,
	 *        <em>coverages</em> can either be <code>null</code>, or an empty
	 *        list.
	 * 
	 * @param advances
	 *        A list of objects, each used to generate an Advance Submit (NAA)
	 *        transaction. If coverage information is not to be submitted,
	 *        <em>advances</em> can either be <code>null</code>, or an empty
	 *        list.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData(serviceEventType=ServiceEventType.ADD)
	public void add(ServiceParam param, List<PolicyAddTrx> policies, List<CoverageAddTrx> coverages, List<PolicyAdvanceCommissionTransaction> advances)
		throws BusinessException;
}
