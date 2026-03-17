package com.csc.fsg.life.pplus.performance.service;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.config.PerformanceLogEffectiveConfig;
import com.csc.fsg.life.common.util.ApplicationContextUtils;
import com.csc.fsg.life.performance.PerformanceLogActivity;
import com.csc.fsg.life.performance.PerformanceLogSegment;
import com.csc.fsg.life.performance.PerformanceLogSegmentOrigin;
import com.csc.fsg.life.performance.PerformanceLogWriterService;
import com.csc.fsg.life.pplus.performance.bo.VlogjModel;
import com.csc.fsg.life.pplus.performance.dao.VlogjDAO;

/* Modifications: T0190, T0247 */

/**
 * This service is used by the performance log mechanism to persist captured
 * performance data.
 */
@Service("performanceLogWriterService")
public class PerformanceLogWriterServiceImpl
	extends BusinessService
	implements PerformanceLogWriterService
{
	protected static final Log log = LogFactory.getLog("com.csc.fsg");

	@Autowired
	private VlogjDAO vlogjDao = null;

	/**
	 * Persist the data captured in the provided <code>activity</code>.
	 * 
	 * @param param
	 *        Encapsulated run-time information
	 * @param activity
	 *        Performance log activity to be persisted
	 */
	public void writePerformanceLogData(@SuppressWarnings("unused") ServiceParam param, PerformanceLogActivity activity)
		throws BusinessException
	{
		List<PerformanceLogSegment> segmentsForLogging = activity.getSegmentsForLogging();
		List<VlogjModel> modelList = new ArrayList<VlogjModel>();
		long minimumElapsedTime = getMinimumElapsedTime();

		for (PerformanceLogSegment segment : segmentsForLogging) {
			if (!segment.isExternal() && segment.getElapsedTime() >= minimumElapsedTime) {
				VlogjModel model = buildSegmentModel(activity, segment);
				modelList.add(model);
			}
		}

		int count = modelList.size();
		log.debug("Writing " + count + " performance log segment" + ((count > 1) ? "s" : "") + "; Activity ID = " + activity.getActivityId());

		try {
			vlogjDao.insertVLOGJ(modelList);
		}
		catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMessage());
		}
	}

	private long getMinimumElapsedTime()
	{
		PerformanceLogEffectiveConfig logConfigBean = (PerformanceLogEffectiveConfig) ApplicationContextUtils.getBean("performanceLogEffectiveConfig");
		if (logConfigBean == null)
			return 0L;
		else
			return logConfigBean.getMinimumElapsedTime();
	}

	/**
	 * Build a data model containing information corresponding to a performance
	 * log activity segment.<br>
	 * The constructed model will contain data specific to the provided
	 * <code>segment</code>, as well as applicable information from the supplied
	 * <code>activity</code>.
	 * 
	 * @param activity
	 *        The instance of performance log activity, to be used for
	 *        construction of VLOGJ data model
	 * @param segment
	 *        The instance of performance log activity segment, to be used for
	 *        construction of VLOGJ data model
	 * @return The new initialized data model
	 */
	private VlogjModel buildSegmentModel(PerformanceLogActivity activity, PerformanceLogSegment segment)
	{
		VlogjModel model = (VlogjModel) ApplicationContextUtils.getBean("vlogjModel");

		model.setLogUserId(activity.getUserId());
		model.setLogEnvironment(activity.getEnvironment());
		model.setLogHostIp(activity.getRemoteAddress());
		model.setLogIpPort(Integer.valueOf(activity.getRemotePort()));
		model.setLogSegmentType(segment.getSegmentType());
		model.setLogBegTimestamp(segment.getTimestamp());
		model.setLogElapsedTime(Double.valueOf((double) (segment.getElapsedTime()) / 1000d));
		model.setLogViewId(segment.getViewId());
		model.setLogSqlQuery(segment.getSqlQuery());

		PerformanceLogSegmentOrigin origin = segment.getOrigin();
		if (origin != null) {
			model.setLogEnclosingClass(origin.getEnclosingClassName());
			model.setLogDeclaringClass(origin.getDeclaringClassName());
			model.setLogJavaMethod(origin.getMethodName());
		}

		model.setLogActivityId(activity.getActivityId());
		model.setLogSequenceNo(Integer.valueOf(segment.getSequenceNo()));
		return model;
	}

}
