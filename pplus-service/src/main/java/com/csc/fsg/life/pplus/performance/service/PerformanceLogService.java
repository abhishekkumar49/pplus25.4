package com.csc.fsg.life.pplus.performance.service;

import java.sql.Timestamp;
import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.performance.bo.PerformanceActivityModel;
import com.csc.fsg.life.pplus.performance.bo.VlogjModel;

/* Modifications: T0190 */

/**
 * The service implementing this interface provides functionality supporting the
 * pages used to view, and optionally delete, data captured by the performance
 * log facility.
 */
@ServiceMetaData(functionalId = "mainSearch.search.performancelogging")
public interface PerformanceLogService
	extends Service
{
	/**
	 * Retrieve a list of performance log activities, whose initial segment is
	 * timestamped at or after the time indicated by the provided
	 * <code>beginTimestamp</code>.
	 * 
	 * @param param
	 *        Encapsulated run-time environment parameters
	 * @param beginTimestamp
	 *        Only activities initiated at this time or later are returned from
	 *        this inquiry.
	 * @return A list of activities matching the given search criteria.
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PerformanceActivityModel> getActivityList(ServiceParam param, Timestamp beginTimestamp)
		throws BusinessException;

	/**
	 * Retrieve a list of performance log activity segments, matching the given
	 * <code>activityId</code>, and <code>segmentType</code>, if its value is
	 * provided.
	 * 
	 * @param param
	 *        Encapsulated run-time environment parameters;
	 * @param activityId
	 *        The unique Id of the activity, whose segments are to be retrieved.
	 * @param segmentType
	 *        If null or blank value is specified, then all segment types will
	 *        be returned. Otherwise, only segments matching the provided
	 *        <code>segmentType</code> are retrieved. The value of "*" in the
	 *        last position of segment type will be interpreted as a wild card;
	 *        if found, any character in this position will be considered a
	 *        match.
	 * @return A list of segments matching the given search criteria.
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<VlogjModel> getActivitySegments(ServiceParam param, String activityId, String segmentType)
		throws BusinessException;

	/**
	 * Delete all performance log activities matching the current user and
	 * environment. The only exception to this logic is the currently-active
	 * activity, i.e. the one reflecting the delete request; it will be allowed
	 * to remain, in order to avoid introductionof inconsistent data in the
	 * database table.
	 * 
	 * @param param
	 *        Encapsulated run-time environment parameters;
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void deleteInactiveActivities(ServiceParam param)
		throws BusinessException;
}
