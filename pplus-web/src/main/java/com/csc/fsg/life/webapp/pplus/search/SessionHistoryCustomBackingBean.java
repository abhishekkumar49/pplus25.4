package com.csc.fsg.life.webapp.pplus.search;

import java.io.Serializable;
import java.util.List;

import jakarta.faces.model.SelectItem;

import org.springframework.beans.factory.annotation.Autowired;

import com.csc.fsg.life.biz.bo.XgreposModel;
import com.csc.fsg.life.biz.bo.XgreposModelImpl;
import com.csc.fsg.life.biz.dao.XgreposDAO;
import com.csc.fsg.life.biz.dao.XgreposDAOImpl;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.common.config.PerformanceLogConfigBean;
import com.csc.fsg.life.common.config.PerformanceLogEffectiveConfig;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0190, PPLUS-659, T0247 */

public class SessionHistoryCustomBackingBean 
	extends SessionHistoryBackingBean 
{
	private FacesErrorUtil errorUtil = null;
	private Integer repositoryCount;
	private PerformanceLogConfigProxy distLogConfigBeanProxy = null;

	@Autowired
	protected void establishConfigProxy(PerformanceLogConfigBean distLogConfigBean)
	{
		this.distLogConfigBeanProxy = new PerformanceLogConfigProxy(distLogConfigBean);
	}
	
	@Autowired
	private PerformanceLogEffectiveConfig distLogEffConfigBean = null;

	public SessionHistoryCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.performance.SessionHistoryCustom");
	}

	@Override
	public void init() 
		throws BusinessException
	{
		UserContext context = getUserContext();

		// Update repository count number.
		XgreposModel model = new XgreposModelImpl();
		model.setUserId(context.getUserId12().toUpperCase());
		XgreposDAO dao = new XgreposDAOImpl(context);
		repositoryCount = dao.countUserFromXGREPOS(model);

		if (isInitialized())
			return;

		super.init();
		
		serviceHistoryItem = context.getServiceHistory();
		logSwitch = context.getLogSwitch();
		logDestination = context.getLogDestination();
		logFormat = context.getLogFormat();
		if (context.getLogDetail() != null
		 && context.getLogDetail().trim().equalsIgnoreCase("D"))
			logDetail = true;
		else
			logDetail = false;

		
		distWebLevelActive = distLogEffConfigBean.isLoggingEnabledAtWebLevel();
		distServiceLevelActive = distLogEffConfigBean.isLoggingEnabledAtServiceLevel();
		distMinimumElapsedTime = Double.valueOf(distLogEffConfigBean.getMinimumElapsedTime() / 1000d);
	}
	
	public String getNumberRowsLabel()
	{
		return errorUtil.getMessage("row_count_label", repositoryCount);
	}

	public String clean()
	{
		// Clear the repository rows for the current user.
		UserContext context = getUserContext();
		XgreposModel model = new XgreposModelImpl();
		model.setUserId(context.getUserId12().toUpperCase());
		XgreposDAO dao = new XgreposDAOImpl(context);
		dao.deleteUserFromXGREPOS(model);
		return "SUCCESS";
	}

    /**
     * Determine if the debugging specific field is displayed.
     */
    public boolean isDebugItemRendered()
    {
		UserContext context = getUserContext();
		return context.getDebugAllowed();
    }
    
	/**
	 * Build list of choices for logSwitch.
	 * @return the list of choices.
	 */
    @Override
	public List<SelectItem> getLogSwitchOptions()
	{    	
		List<SelectItem> items = super.getLogSwitchOptions();
		
		// mark the default with an asterisk
    	UserContext context = getUserContext();
    	String defaultLogSwitch = context.getApplicationEnvironment().getDefaultLogSwitch();
		for (SelectItem item : items) {
			Object value = item.getValue();
			if (value.equals(defaultLogSwitch)) {
				item.setLabel(item.getLabel() + "*");
				break;
			}
		}
		
		return items;
	}

	public boolean isDistributedLoggingRendered()
	{
		return distLogConfigBeanProxy.isLoggingEnabledAtWebLevel() 
			|| distLogConfigBeanProxy.isLoggingEnabledAtServiceLevel();
	}

	public boolean isDistWebLevelDisabled()
	{
		return !distLogConfigBeanProxy.isLoggingEnabledAtWebLevel();
	}

	public boolean isDistServiceLevelDisabled()
	{
		return !distLogConfigBeanProxy.isLoggingEnabledAtServiceLevel();
	}

	public boolean isMinElapsedTimeDisabled()
	{
		return isDistWebLevelDisabled() 
			&& isDistServiceLevelDisabled();
	}

    public String viewLog()
    {
    	return "VIEW_LOG";
    }
    
    public String viewTransactionLog()
    {
    	FacesUtils.setRequestAttribute("transaction.log", true);
    	return "VIEW_TRX_LOG";
    }
    
    public String viewMaintenanceEventLog()
    {
    	FacesUtils.setRequestAttribute("MaintenanceEvent.log", true);
    	return "VIEW_MAINTENANCE_EVENT_LOG";
    }
    
    /**
	 * Respond on click of Cancel and OK button
	 */
	public String process() {
		UserContext context = getUserContext();
		
		context.setLogSwitch(logSwitch);
    	context.setLogDestination(logDestination);
    	context.setLogFormat(logFormat);
    	if (logDetail)
    		context.setLogDetail("D");
    	else
    		context.setLogDetail("");

		distLogEffConfigBean.setLoggingEnabledAtWebLevel(distWebLevelActive);
		distLogEffConfigBean.setLoggingEnabledAtServiceLevel(distServiceLevelActive);
		distLogEffConfigBean.setMinimumElapsedTime(Double.valueOf(distMinimumElapsedTime.doubleValue() * 1000d).longValue());

    	return "COMPLETE";
	}
	
	/**
	 * This class serves as a container for locally-relevant configuration
	 * information; it is used instead of the original configuration bean
	 * instance, because <code>PerformanceLogConfigBean</code> cannot be made
	 * Serializable, due to contained references to non-serializable types.
	 */
	private static class PerformanceLogConfigProxy
		implements Serializable
	{
		private static final long serialVersionUID = 889497275024639405L;

		private boolean isLoggingEnabledAtWebLevel = false;
		private boolean isLoggingEnabledAtServiceLevel = false;

		private PerformanceLogConfigProxy(PerformanceLogConfigBean distLogConfigBean)
		{
			this.isLoggingEnabledAtWebLevel = distLogConfigBean.isLoggingEnabledAtWebLevel();
			this.isLoggingEnabledAtServiceLevel = distLogConfigBean.isLoggingEnabledAtServiceLevel();
		}

		private boolean isLoggingEnabledAtWebLevel()
		{
			return isLoggingEnabledAtWebLevel;
		}

		private boolean isLoggingEnabledAtServiceLevel()
		{
			return isLoggingEnabledAtServiceLevel;
		}
	}
}
