package com.csc.fsg.life.webapp.pplus.iconbar;

import java.util.List;

import jakarta.faces.component.*;
import jakarta.faces.component.html.HtmlCommandButton;
import jakarta.servlet.http.HttpSession;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PendingEventsInq;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.arch.service.CompanyRulesMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.ErrorEventsService;
import com.csc.fsg.life.pplus.arch.service.PendingEventsService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.webapp.iconbar.IconBarBackingBean;
import com.csc.fsg.life.webapp.iconbar.IconBarState;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;

/* Modifications: T0180, PPLUS-518, ENH1260, PPLUS-2822 , PPLUS-3771, PPLUSDEV-17737*/

/**
 * This class is used to render the icon bar.
 */
public class PPlusIconBarBackingBean
	extends IconBarBackingBean implements LifeInitBean
{
	
	Producer producer;
	PolicyCommission policy;
	AgentPersonal agentPersonal;
	private String updateModeStatusInd;
	private boolean isDataCollectIconChange = false;
	private boolean isRevolvingErrorIconBlinking = false;
	
	/** PendingEventsInq Business Object. */
	protected PendingEventsInq pendingEventsInq;
	
	/**
     *  Lifecycle method used to initialize any beans prior to
     *  page load.
     */
    public void init() throws BusinessException
    {     
			PolicyCommission policy=((PPlusUserContext)getUserContext()).getCurrentPolicy();
		    Producer producer = ((PPlusUserContext)getUserContext()).getCurrentProducer();
		    
			if(policy != null || producer != null)
				{	
        			setIconState();
				}
			setUpdateModeStatus();
    }

    /**
     * Update the state of the icons based on the given context.
     * 
     */
    private void setIconState()
    {
    	isDataCollectIconChange = false;
		isRevolvingErrorIconBlinking = false;
    	InquiryRequest inquiryRequest;
    	ServiceParam param = buildServiceParam();
    	PolicyCommission polComm = (PolicyCommission)getBean("policyCommission");
    	 
		try {
			if (((PPlusUserContext) getUserContext()).getCurrentPolicy() != null
					&& ((PPlusUserContext) getUserContext()).getCurrentPolicy().getPolicyNumber() != null
					&& ((PPlusUserContext) getUserContext()).getCurrentPolicy().getPolicyNumber().trim().length() != 0) {
				inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				inquiryRequest.setCompanyCode(((PPlusUserContext) getUserContext()).getCurrentPolicy().getCompanyCode());

				inquiryRequest.setMasterId(DAOUtils.getJustifiedString(((PPlusUserContext)getUserContext()).getCurrentPolicy().getPolicyNumber(), 15));

				polComm = (PolicyCommission) ((ClassicSearchService) getService("classicSearchService"))
						.findPolicy(param, inquiryRequest);

				policy = polComm;

			}
			if (((PPlusUserContext) getUserContext()).getCurrentProducer() != null
					&& ((PPlusUserContext) getUserContext())
							.getCurrentProducer().getProducerId() != null
					&& ((PPlusUserContext) getUserContext())
							.getCurrentProducer().getProducerId().trim().length() != 0
					&& ((PPlusUserContext) getUserContext()).getMode() != 3) {
				InquiryRequest inqRequest;
				inqRequest = (InquiryRequest) getBean("inquiryRequest");
				inqRequest.init(getUserContext());

				inqRequest.setAgentId(DAOUtils.getJustifiedString(
						((PPlusUserContext) getUserContext()).getCurrentProducer().getProducerId(), 10));
				inqRequest.setCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());

				agentPersonal = (AgentPersonal) ((ProducerTemplateAddInitService) getService("producerTemplateAddInitService"))
						.inquireAgent(param, inqRequest);
			}
		} catch (BusinessException e) {
	      }
	    		
	    	producer = ((PPlusUserContext)getUserContext()).getCurrentProducer();
	    	//checking for Datacollect Event 
	    	if (getDataCollectComponent() != null){
	    		if(policy != null) {
	    			try
	    			{
	    			inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
					inquiryRequest.init(getUserContext());
					inquiryRequest.setCompanyCode(((PPlusUserContext) getUserContext()).getCurrentPolicy().getCompanyCode());
					inquiryRequest.setSearchCompanyCode("ALL"); // All company
					inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(((PPlusUserContext)getUserContext()).getCurrentPolicy().getPolicyNumber(), 15));
					inquiryRequest.setMoreIndicator("N");
					inquiryRequest.setPreviousIndicator("N");
						pendingEventsInq = (PendingEventsInq) ((PendingEventsService)getService("pendingEventsService")).inquire(param, inquiryRequest);
					} catch (ServiceManagerException e) {
					} catch (BusinessException e) {
					}
	    			String trx="";
	    			if(pendingEventsInq!=null&&pendingEventsInq.getPendingEventsInqDcIndexLine().size()!=0)
	    				trx = "Y";
	    			//String trx = policy.getTrxPendingInd();
	    			
	    			if(trx.equalsIgnoreCase("Y")){
	    				isDataCollectIconChange = true;
		    	  }
	    		}
	    		if(producer != null && agentPersonal!=null) {	
	    			String trx = agentPersonal.getTrxPendingInd();	
	    			if(trx != null && trx.equalsIgnoreCase("Y")){
	    				isDataCollectIconChange = true;
			    	}
	    	    }
	    	}
	    	//Checking for Error Event 
	    	if(getRevolvingErrorComponent() != null){
	    		RtrxModel rtrxModel = (RtrxModel)getBean("rtrxModel");
	    		if(policy != null && policy.getPolicyNumber() != null && policy.getPolicyNumber().trim().length() > 0) {
	    			rtrxModel.setCompanyCd(policy.getCompanyCode());
	    			rtrxModel.setPolicyNum(DAOUtils.getJustifiedString(policy.getPolicyNumber(), 15));
	    			blinkImage(rtrxModel);
	    		}
	    		if(producer != null && producer.getProducerId() != null && producer.getProducerId().trim().length() > 0) {
	    			rtrxModel.setCompanyCd(producer.getCompanyCode());
	    			rtrxModel.setAgentId(DAOUtils.getJustifiedString(producer.getProducerId(), 10));
	    			blinkImage(rtrxModel);
	    		}	
	    	}
    	
    }
    
    @SuppressWarnings("unused")
	public void blinkImage(RtrxModel rtrxModel )
    {
    	List<RtrxModel> indexList = null;
		try {
			indexList = ((ErrorEventsService) getService("errorEventsService")).SelectListFromRtrx(rtrxModel, getUserContext());
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		if(indexList != null){
			for (int i=0;i<indexList.size();i++){
				if(!(indexList.get(i).getRevCd().equalsIgnoreCase("R"))&&!(indexList.get(i).getRevCd().equalsIgnoreCase("D")))
					isRevolvingErrorIconBlinking = true;
					break;
			}
		}
    }
    
    public String gotoHome(){
    	PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
    	sessionData.initGeneral();
    	return "DETAILED_SEARCH";
    }
	
    public String getRenderedOutput()
    {
		// Don't render if not logged in.
		PPlusUserContext context = (PPlusUserContext)getUserContext();
		if (context == null)
			return "";

		if ( ! context.isLoggedIn() )
			return "";

		return "<span class=\"textLabel\">Producer/Policy:</span> <input type=\"text\" size=\"10\"/>";
//		+	super.getRenderedOutput();
	}
	
	/**
	   Return the application specific IconBarState object.
	**/
	protected IconBarState getIconBarState(HttpSession session)
	{
		return new PPlusIconBarState();
	}
	/**
     * Invalidate the current session and forward to login.
     */
    public String logout()
    {
        FacesUtils.getSession().invalidate();
        
        return "INVALID_SESSION";
    }
    
    /**
     * Forward to data collect with data collect flag set to true.
     */
    public String gotoDataCollect()
    {
       // FacesUtils.setRequestAttribute("dataCollectFlag", "true");
		FacesUtils.resetManagedBean("PendingEventsBackingBean");
    	FacesUtils.setRequestAttribute("selectedNavItem", "PendingEvents");
    	
        return "PendingEvents";
    }
    
    /**
     * Forward to data collect with data collect flag set to false.
     * Also, set the "selectedNavItem" request attribute so that
     * the navigation tabs can select the appropriate tab.
     */
    public String gotoRevolvingError()
    {
        //FacesUtils.setRequestAttribute("dataCollectFlag", "false");
		FacesUtils.resetManagedBean("ErrorEventsBackingBean");
        FacesUtils.setRequestAttribute("selectedNavItem", "errorEvents");
        
        return "ErrorEvents";
    }
    
    public HtmlCommandButton getDataCollectComponent()
    {
		return (HtmlCommandButton) FacesUtils
				.getViewComponent("iconform:dataCollectIcon");

    }

    public HtmlCommandButton getRevolvingErrorComponent()
    {
		return (HtmlCommandButton) FacesUtils
				.getViewComponent("iconform:revolvingErrorIcon");

    }
    
    public String getDataCollectIconStyleClass()
	{
		return isDataCollectIconChange ? "/resources/images/iconbar/icon_datacollect_pending.gif" :"/resources/images/iconbar/icon_datacollect.gif";
	}

	public String getRevolvingErrorIconStyleClass()
	{
		return isRevolvingErrorIconBlinking ? "blinkInit" : null;
	}
    
    /**
	 * @return the updateModeStatusInd
	 */
	public String getUpdateModeStatusInd() {
		return updateModeStatusInd;
	}

	/**
	 * @param updateModeInd the updateModeStatusInd to set
	 */
	public void setUpdateModeStatusInd(String updateModeStatusInd) {
		this.updateModeStatusInd = updateModeStatusInd;
	}
	
    /**
     * Update the Company Update Status.
     * 
     */
	private void setUpdateModeStatus() throws BusinessException{
		String currentPage = getCurrentViewShortId();
		
		CompModel compModel = (CompModel) getBean("compModel");
		compModel.setCompanyCd(((PPlusUserContext)getUserContext()).getCompanyCode());
		compModel = ((CompanyRulesMaintenanceService)getService("companyRulesMaintenanceService")).getUpdateModeIndicator(buildServiceParam(), compModel);
		if(compModel != null && compModel.getUpdateModeInd() != null && compModel.getUpdateModeInd().equalsIgnoreCase("I")){
			setUpdateModeStatusInd("No updates allowed");
		}else if(compModel != null && compModel.getUpdateModeInd() != null && compModel.getUpdateModeInd().equalsIgnoreCase("D")){
			// If the current page is Balancing Threshold, do not set any message in
			// the property UpdateModeStatusInd
			if (currentPage != null && !currentPage.equalsIgnoreCase("BalancingThreshold.xhtml")){
				setUpdateModeStatusInd("Updates to Pending Events only");
			}
		}
	}
}
