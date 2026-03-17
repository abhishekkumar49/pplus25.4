package com.csc.fsg.life.webapp.pplus.performance;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.performance.PerformanceLogSegment.SegmentType;
import com.csc.fsg.life.webapp.lib.sql.SQLFormatter;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.pplus.performance.bo.PerformanceActivityModel;
import com.csc.fsg.life.pplus.performance.bo.VlogjModel;
import com.csc.fsg.life.pplus.performance.service.PerformanceLogService;

/* Modifications: T0190 */

/**
 * Customized backing bean class supporting the pages used to view and
 * optionally delete, data captured by the performance log facility.
 */
public class PerformanceLogCustomBackingBean
	extends PerformanceLogBackingBean
{
	private static final long serialVersionUID = 1886625694980183900L;

	private FacesErrorUtil errorUtil = null;

	public PerformanceLogCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.performance.PerformanceLogCustom");
	}

	/**
	 * Initialize the backing bean.
	 */
	@Override
	public void init()
		throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();
		filterBeginDate = new Date();
		fetchPerformanceActivities();
	}

	/**
	 * Respond to the click on the button used to refresh the list performance
	 * log activities.
	 * 
	 * @return A String value used by the JSF framework to determine the
	 *         applicable navigation upon exit from this event handler method.
	 */
	public String refreshActivities()
	{
		setActivityListDataScrollerPage(1);
		activityListClearSelectedRows(null);
		fetchPerformanceActivities();
		return null;
	}

	private String fetchPerformanceActivities()
	{
		try {
			Timestamp beginTimestamp = null;
			if (filterBeginDate != null) {
				GregorianCalendar cal = new GregorianCalendar();
				cal.setTime(filterBeginDate);
				cal.clear(Calendar.AM_PM);
				cal.clear(Calendar.HOUR);
				cal.clear(Calendar.HOUR_OF_DAY);
				cal.clear(Calendar.MINUTE);
				cal.clear(Calendar.SECOND);
				cal.clear(Calendar.MILLISECOND);
				beginTimestamp = new Timestamp(cal.getTimeInMillis());
			}

			activityList = new ArrayList<PerformanceActivityModelPresentation>();
			ServiceParam param = buildServiceParam();
			PerformanceLogService service = getPerformanceLogService();
			List<PerformanceActivityModel> activities = service.getActivityList(param, beginTimestamp);
			
			if(activities != null){
				for (PerformanceActivityModel activity : activities)
					activityList.add(new PerformanceActivityModelPresentationImpl(activity));
			}

		}
		catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		return null;
	}

	/**
	 * Respond to the click on the button used to delete all activities recorded
	 * for the current user and environment.
	 * 
	 * @return A String value used by the JSF framework to determine the
	 *         applicable navigation upon exit from this event handler method.
	 */
	public String deleteAllActivities()
	{
		try {
			ServiceParam param = buildServiceParam();
			PerformanceLogService service = getPerformanceLogService();
			service.deleteInactiveActivities(param);
			refreshActivities();
			errorUtil.addBundleMessage("successful_delete_message");
		}
		catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		return null;
	}

	/**
	 * Reset activity detail page fields, then retrieve and show the list of
	 * segments, and other detailed information, for the currently-selected
	 * performance log activity. This method uses blank value of log segment
	 * type, to indicate that all segment types are to be retrieved.
	 * 
	 * @return A String value used by the JSF framework to determine the
	 *         applicable navigation upon exit from this event handler method.
	 */
	public String detailSelectedActivity()
	{
		PerformanceActivityModelPresentation activity = getActivityListSelectedObject();
		if (activity == null)
			return null;

		logUserId = null;
		logActivityId = null;
		logHostIp = null;
		logIpPort = null;
		logLocation = null;
		filterSegmentType = " ";

		try {
			fetchPerformanceSegments(activity.getActivityId(), filterSegmentType);
		}
		catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		return "PERFORMANCE_LOG_DETAIL";
	}

	/**
	 * Re-fetch the list of segments, and other detailed information, for the
	 * currently-selected performance log activity. Return only segments with
	 * types matching the value currently selected on the page.
	 * 
	 * @return A String value used by the JSF framework to determine the
	 *         applicable navigation upon exit from this event handler method.
	 */
	public String filterSegments()
	{
		if (logActivityId == null)
			return null;

		setActivitySegmentDataScrollerPage(1);
		activitySegmentClearSelectedRows(null);

		try {
			fetchPerformanceSegments(logActivityId, filterSegmentType);
		}
		catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		return null;
	}

	private void fetchPerformanceSegments(String activityId, String segmentType)
		throws BusinessException
	{
		activitySegment = new ArrayList<VlogjModelPresentation>();
		setActivitySegmentDataScrollerPage(1);
		activitySegmentClearSelectedRows(null);

		ServiceParam param = buildServiceParam();
		PerformanceLogService service = getPerformanceLogService();

		List<VlogjModel> segments = service.getActivitySegments(param, activityId, segmentType);
		for (VlogjModel segment : segments)
			activitySegment.add(new VlogjModelPresentationImpl(segment));

		if (activitySegment != null && !activitySegment.isEmpty()) {
			VlogjModelPresentation firstRow = (VlogjModelPresentation) activitySegment.get(0);
			logUserId = firstRow.getLogUserId();
			logActivityId = firstRow.getLogActivityId();
			logHostIp = firstRow.getLogHostIp();
			logLocation = firstRow.getLogLocation();

			Integer port = firstRow.getLogIpPort();
			if (port != null) {
				long portValue = port.longValue();
				if (portValue < 0L)
					logIpPort = null;
				else
					logIpPort = Long.valueOf(portValue);
			}
		}
	}

	/**
	 * Retrieve and show the SQL query corresponding to the currently-selected
	 * performance log segment. If a segment of type other than JDBC is
	 * selected, then display a message indicating that an improper segment
	 * selection has been detected.
	 * 
	 * @return A String value used by the JSF framework to determine the
	 *         applicable navigation upon exit from this event handler method.
	 */
	public String viewSqlQuery()
	{
		VlogjModelPresentation segment = getActivitySegmentSelectedObject();
		if (segment == null)
			return null;

		if (!SegmentType.SERVICE_JDBC.toString().equals(segment.getLogSegmentType())) {
			errorUtil.addBundleMessage("must_select_jdbc_segment");
			return null;
		}

		jdbcSegmentSqlQuery = segment.getLogSqlQuery();
		if (!StringUtils.hasText(jdbcSegmentSqlQuery)) {
			errorUtil.addBundleMessage("no_sql_query");
			return null;
		}

		jdbcSegmentActivityId = segment.getLogActivityId();
		jdbcSegmentSequenceNo = Long.valueOf(segment.getLogSequenceNo().longValue());

		if (StringUtils.hasText(jdbcSegmentSqlQuery))
			jdbcSegmentSqlQuery = SQLFormatter.formatSql(jdbcSegmentSqlQuery);

		return "VIEW_PERFORMANCE_LOG_SQL_QUERY";
	}

	private PerformanceLogService getPerformanceLogService()
	{
		return (PerformanceLogService) getService("performanceLogService");
	}
}
