package com.csc.fsg.life.pplus.performance.service;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.ApplicationContextUtils;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.performance.PerformanceLogActivityStore;
import com.csc.fsg.life.performance.PerformanceLogSegment.SegmentType;
import com.csc.fsg.life.pplus.performance.bo.PerformanceActivityModel;
import com.csc.fsg.life.pplus.performance.bo.VlogjModel;
import com.csc.fsg.life.pplus.performance.dao.VlogjDAO;

/* Modifications:  T0190, T0247 */

/**
 * This service provides functionality supporting the pages used to view, and
 * optionally delete, data captured by the performance log facility.
 */
@Service("performanceLogService")
public class PerformanceLogServiceImpl
	extends BusinessService
	implements PerformanceLogService
{
	private static final long serialVersionUID = 3887856935078531504L;

	protected static final Log log = LogFactory.getLog("com.csc.fsg");

	@Autowired
	private VlogjDAO vlogjDao = null;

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
	public List<PerformanceActivityModel> getActivityList(ServiceParam param, Timestamp beginTimestamp)
		throws BusinessException
	{
		UserContext userContext = param.getUserContext();
		String environment = userContext.getApplicationEnvironmentName();
		String currentActivityId = getCurrentActivityId();

		VlogjModel model = (VlogjModel) ApplicationContextUtils.getBean("vlogjModel");
		model.setLogActivityId(currentActivityId);
		model.setLogEnvironment(environment);
		model.setLogBegTimestamp(beginTimestamp);

		try {
			List<VlogjModel> segments = vlogjDao.selectInactiveListFromVLOGJ(model);
			return formatActivitiesList(segments);
		}
		catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMessage());
		}
	}

	private List<PerformanceActivityModel> formatActivitiesList(List<VlogjModel> segments)
	{
		// Sort segments in the order of Activity Id and Sequence No
		Comparator<VlogjModel> segmentsComparator = new Comparator<VlogjModel>() {
			public int compare(VlogjModel m1, VlogjModel m2)
			{
				int activityComparison = m1.getLogActivityId().compareToIgnoreCase(m2.getLogActivityId());

				if (activityComparison == 0)
					return m1.getLogSequenceNo().compareTo(m2.getLogSequenceNo());
				else
					return activityComparison;
			}
		};

		Collections.sort(segments, segmentsComparator);
		Map<String, PerformanceActivityModel> modelMap = new HashMap<String, PerformanceActivityModel>();

		String prevActivityId = null;
		for (VlogjModel segment : segments) {
			addSegmentToActivityModel(modelMap, segment, prevActivityId);
			prevActivityId = segment.getLogActivityId();
		}

		return new ArrayList<PerformanceActivityModel>(modelMap.values());
	}

	private void addSegmentToActivityModel(Map<String, PerformanceActivityModel> modelMap, VlogjModel segment, String prevActivityId)
	{
		PerformanceActivityModel activityModel = null;

		if (!segment.getLogActivityId().equals(prevActivityId)) {
			activityModel = (PerformanceActivityModel) ApplicationContextUtils.getBean("performanceActivityModel");
			modelMap.put(segment.getLogActivityId(), activityModel);
			activityModel.setUserId(segment.getLogUserId());
			activityModel.setActivityId(segment.getLogActivityId());
			activityModel.setBeginTimestamp(segment.getLogBegTimestamp());
			activityModel.setSegmentType(segment.getLogSegmentType());
			activityModel.setViewId(segment.getLogViewId());
			activityModel.setDeclaringClass(segment.getLogDeclaringClass());
			activityModel.setSegmentCount(1);
		}
		else {
			activityModel = modelMap.get(segment.getLogActivityId());
			if (activityModel != null)
				activityModel.setSegmentCount(activityModel.getSegmentCount() + 1);
		}

		if (activityModel != null) {
			if (SegmentType.SERVICE_INTERCEPTOR.toString().equals(segment.getLogSegmentType())) {
				double serviceTime = activityModel.getServiceTime() + segment.getLogElapsedTime().doubleValue();
				activityModel.setServiceTime(serviceTime);
			}
			else if (SegmentType.SERVICE_JDBC.toString().equals(segment.getLogSegmentType())) {
				double jdbcTime = activityModel.getJdbcTime() + segment.getLogElapsedTime().doubleValue();
				activityModel.setJdbcTimeTime(jdbcTime);
			}
			else if (SegmentType.SERVICE_MANAGER.toString().equals(segment.getLogSegmentType())) {
				double serviceManagerTime = activityModel.getServiceManagerTime() + segment.getLogElapsedTime().doubleValue();
				activityModel.setServiceManagerTime(serviceManagerTime);
			}
			else if (SegmentType.SERVICE_EXTERNAL.toString().equals(segment.getLogSegmentType())) {
				// Cumulative value not shown at Activity level
			}
			else {
				double pageTime = activityModel.getPageTime() + segment.getLogElapsedTime().doubleValue();
				activityModel.setPageTime(pageTime);
			}
		}
	}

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
	public List<VlogjModel> getActivitySegments(ServiceParam param, String activityId, String segmentType)
		throws BusinessException
	{
		UserContext userContext = param.getUserContext();
		String environment = userContext.getApplicationEnvironmentName();
		boolean isPartialMatchingRequired = false;

		VlogjModel model = (VlogjModel) ApplicationContextUtils.getBean("vlogjModel");
		model.setLogActivityId(activityId);
		model.setLogEnvironment(environment);
		if (StringUtils.hasText(segmentType)) {
			if (segmentType.endsWith("*"))
				isPartialMatchingRequired = true;
			else
				model.setLogSegmentType(segmentType);
		}

		try {
			List<VlogjModel> segments = vlogjDao.selectListFromVLOGJ(model);
			if (isPartialMatchingRequired)
				return customFilterResults(segments, segmentType);
			else
				return segments;
		}
		catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMessage());
		}
	}

	/**
	 * Perform custom filtering based on wild-card character in the last
	 * position of the given <code>segmentType</code>.
	 */
	private List<VlogjModel> customFilterResults(List<VlogjModel> segments, String segmentType)
	{
		List<VlogjModel> filteredResults = new ArrayList<VlogjModel>();
		char matchChar = segmentType.charAt(0);

		for (VlogjModel segment : segments) {
			String type = segment.getLogSegmentType();
			if (StringUtils.hasText(type) && type.charAt(0) == matchChar)
				filteredResults.add(segment);
		}

		return filteredResults;

	}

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
	public void deleteInactiveActivities(ServiceParam param)
		throws BusinessException
	{
		UserContext userContext = param.getUserContext();
		String environment = userContext.getApplicationEnvironmentName();
		String currentActivityId = getCurrentActivityId();

		VlogjModel model = (VlogjModel) ApplicationContextUtils.getBean("vlogjModel");
		model.setLogActivityId(currentActivityId);
		model.setLogEnvironment(environment);

		try {
			vlogjDao.deleteInactive(model);
		}
		catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMessage());
		}
	}

	private String getCurrentActivityId()
	{
		String currentActivityId = null;
		PerformanceLogActivityStore activityStore = (PerformanceLogActivityStore) ApplicationContextUtils.getBean("performanceLogActivityStore");
		if (!activityStore.isEmpty())
			currentActivityId = activityStore.getActivity().getActivityId();

		return currentActivityId;
	}

}
