package com.csc.fsg.life.webapp.pplus.common;

import static com.csc.fsg.life.webapp.security.authorization.AuthorizationLevel.ENABLED;
import static com.csc.fsg.life.webapp.security.authorization.AuthorizationLevel.HIDDEN;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.Map;

import jakarta.el.ValueExpression;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.AbortProcessingException;
import jakarta.faces.event.ActionEvent;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.avm.RulesManagerAvmImpl;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.rules.IRulesManager;
import com.csc.fsg.life.security.authorization.resourceidentity.UseCaseAclIdentity;
import com.csc.fsg.life.webapp.common.BaseBackingBean;
import com.csc.fsg.life.webapp.pplus.session.PPlusNavigationHistory;
import com.csc.fsg.life.webapp.security.authorization.AuthorizationLevel;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1146B, ENH1220P, ENH1267 ,PP-8 */

public abstract class PPlusBaseBackingBean extends BaseBackingBean 
	implements Serializable, BackingBeanParameterMapper
{
    // utility for retrieving error messages
    protected FacesErrorUtil baseErrorUtil = null;
    
    // utility for retrieving error messages
    protected FacesErrorUtil sqlErrorUtil = null;
    
    /**
     **/
    public PPlusBaseBackingBean()
    {
        baseErrorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.common.PPlusBase");
        sqlErrorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.common.SQLErrorMessages");
    }
    
	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @exception BusinessException
	 */
	public void init()
		throws BusinessException
	{
		trackPageHistory();
	}
	
	/**
	 * Add the current page to the session history.<p>
	 * Note that pages hosted in any of the quick view tabs are ignored, 
	 * as they would disrupt linearity of the page sequence.<br>  
	 * Current implementation of the session history facility supports 
	 * only single-threaded history sequences. 
	 */
	protected void trackPageHistory()
	{
		if (isQuickView())
			return;
		
		String currentPageUrl = FacesContext.getCurrentInstance().getViewRoot().getViewId();
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		PPlusNavigationHistory history = sessionData.getNavigationHistory();
		history.trackPageDisplay(currentPageUrl, isNavigationToPendingEventsSupported(), isNavigationToErrorEventsSupported());
	}
    
	/**
	 * Default implementation of the method used to determine 
	 * whether the page supported by the current instance 
	 * of this class is rendered in a quick view tab.
	 * <p>
	 * This method is intended to be overriden in all 
	 * quick view backing beans.
	 * 
	 * @return A flag indicating whether the current page 
	 *         is rendered in a quick view tab.
	 */
	protected boolean isQuickView()
	{
		return false;
	}
	
	/**
	 * Default implementation of the method used to determine 
	 * whether the page supported by the current instance 
	 * of this class supports direct return navigation to 
	 * the Pending Events page.
	 * <p>
	 * This method is intended to be overriden in backing 
	 * beans corresponding to pages, support such navigation.
	 * 
	 * @return A flag indicating whether the current page
	 *         supports direct return navigation to  
	 *         the Pending Events page. 
	 */
	protected boolean isNavigationToPendingEventsSupported()
	{
		return false;
	}

	/**
	 * Default implementation of the method used to determine 
	 * whether the page supported by the current instance 
	 * of this class supports direct return navigation to 
	 * the Error Events page.
	 * <p>
	 * This method is intended to be overriden in backing 
	 * beans corresponding to pages, support such navigation.
	 * 
	 * @return A flag indicating whether the current page
	 *         supports direct return navigation to  
	 *         the Error Events page. 
	 */
	protected boolean isNavigationToErrorEventsSupported()
	{
		return false;
	}

	/**
     * The flag <em>isAllInputDiscarded</em> can be used by a page 
     * to indicate that all user input is in the process of being 
     * discarded.
     * <p>
     * An example of situation, where this flag would be used, 
     * is to bypass application-level edits triggered inside of 
     * a value change listener.  Fields associated with such 
     * listeners are generated with the attribute 
     * <code>immediate=true</code>, and thus the corresponding 
     * events are triggered even if the user is navigating away 
     * from the page, for example by using <em>Return</em> or 
     * <em>Cancel</em> buttons, which themselves are equipped 
     * with <code>immediate=true</code>.  In this scenario JSF 
     * converters and validators would not be invoked, but 
     * the value change event would still be triggered.  
     * <p>
     * By default, this flag always has a value of <em>false</em>.
     * It is intended to be set to <em>true</em> by using script
     * to change value of the corresponding HTML hidden input 
     * element, as part of response to click on <em>Return</em> or 
     * <em>Cancel</em>.
     * <p>
     * The returned value is obtained directly from the parameter map,
     * rather than through standard JSF model update.  This is due
     * to the fact, that when a page is navigated away from, using 
     * a command button with an immediate action, the JSF Apply Values
     * phase is bypassed. 
     *   
	 * @return Current value of the property <em>allInputDiscarded</em>.
	 */
	public boolean isAllInputDiscarded()
	{
		String isAllInputDiscarded = FacesUtils.getRequestParameter("isAllInputDiscarded");
		return Boolean.valueOf(isAllInputDiscarded).booleanValue();
	}
	
	/**
	 * Get the Producer Information.
	 * 
	 * @param companyCode
	 * @param agentId
	 * @return AgentPersonal object which contains the producer information.
	 * @throws ServiceManagerException
	 * @throws BusinessException
	 */
	public AgentPersonal getAgentPersonalInfo(String companyCode, String agentId)
			throws ServiceManagerException, BusinessException {
		
		AgentPersonal agentPersonal = null;
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.init(getUserContext());
		
		if (companyCode != null && agentId != null) {
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10));
			agentPersonal =  (AgentPersonal) ((ProducerTemplateAddInitService) getService("producerTemplateAddInitService"))
					.inquireAgent(buildServiceParam(), inquiryRequest);
		} else {
			agentPersonal = (AgentPersonal) getBean("agentPersonal");
			agentPersonal.init(getUserContext());
		}
		// Set the producer information in the user context.
		((PPlusUserContext) getUserContext()).setCurrentAgentPersonal(agentPersonal);
		return agentPersonal;
	}
	
	@Override
	protected boolean checkAuthority()
		throws SecurityException
	{	
		// security authorization check, if user group does not have update authority 
		// businessEventType is always update, as user has already navigated to the page passing the tab security
        String useCaseId = getUseCaseId();
        String businessEventType = getBusinessEventType(); 

        if (StringUtils.hasText(useCaseId)
         && StringUtils.hasText(businessEventType)) {
			UseCaseAclIdentity useCaseIdentity = UseCaseAclIdentity.getInstance(getUserContext(), useCaseId);
			AuthorizationLevel authorizationLevel = getAuthorizationLevel(useCaseIdentity);

			if (authorizationLevel == HIDDEN)
				throw new SecurityException(baseErrorUtil.getMessage("no_view_authorization"));

			if (authorizationLevel != ENABLED) {
				if (!"INQUIRY".equals(businessEventType)) {
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("no_submit_security"));
				}
				return false;
			}
        }
        
        return true;
	}

	public void pageClear()
    {
        if (getSessionData() != null){
            PPlusSessionData sessionData = (PPlusSessionData)getSessionData(); 
            // Reset the navigation tabs
            resetNavigationState();
         
        }
    }
	
	/**
	 * Get the Core and Display Allowable Values
	 * @param string
	 * @return
	 */
	protected Map<String, String> getAllowableValues(String string) {
		Map<String, String> keys = AllowableValuesHelper.createKeys(getUserContext(), false);
		IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
		return rulesManager.getCoreAndDisplayValues(string, keys);
	}
	
	/**
	 * 
	 * @param contentType
	 *            Type of the file to be exported.
	 * @param fileName
	 *            Name of the file to be exported.
	 * @return OutputStream
	 * @throws IOException
	 */
	public OutputStream getOutputStreamToExportFile(String contentType , String fileName) throws IOException {
		HttpServletResponse response = (HttpServletResponse) FacesContext.getCurrentInstance().getExternalContext().getResponse();
		response.setContentType(contentType);
		response.setHeader("Expires", "0");
		response.setHeader("Cache-Control", "must-revalidate, post-check=0, pre-check=0");
		response.setHeader("Pragma", "public");
		response.setHeader("Content-disposition", "attachment;filename=" + fileName);
		return response.getOutputStream();
	}
	public void validateDeleteEvent(ActionEvent e)
			throws AbortProcessingException
		{
			if (!isSubmitAuthority()) {
				String msg = getBaseMessage("no_delete_security");
				FacesUtils.addInfoMessage(msg);
				throw new AbortProcessingException(msg);
			}
		}
	/*
	 * @Override protected String getBaseMessage(String key) { return
	 * baseErrorUtil.getMessage(key); }
	 */
}
