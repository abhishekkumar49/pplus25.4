package com.csc.fsg.life.webapp.pplus.policy;

import java.util.Calendar;
import java.util.Vector;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.servlet.ServletContext;

import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.PolicyCoverageService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.PolicyCoverageInq;
import com.csc.fsg.life.pplus.policy.bo.PolicyCoverageInqCoverageIoArea;
import com.csc.fsg.life.webapp.pplus.webservice.CyberLifeConfigBean;
import com.csc.fsg.life.webapp.pplus.webservice.CyberLifeCoverage;
import com.csc.fsg.life.webapp.pplus.webservice.PolicyInformation;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: PPLUS-2122, ENH1330 */

public class PolicyCoverageCustomBackingBean extends  PolicyCoverageBackingBean
{
	boolean flag;
	public void init() throws BusinessException
	{
		if (isInitialized())
		return;

		super.init();
		 
		 setIndexDetails();
	}
	
	/**
	 * fill the Coverage index details
	 */
	private void setIndexDetails() 
	{
		try
		{
			ServiceParam param = buildServiceParam();
			PolicyCommission policyCommission = ((PPlusUserContext) getUserContext()).getCurrentPolicy();
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(policyCommission.getCompanyCode());
			inquiryRequest.setMasterId(DAOUtils.getJustifiedString(policyCommission.getPolicyNumber(), 15));
			PolicyCoverageService service = (PolicyCoverageService)getService("policyCoverageService");
			policyCoverageInq  = (PolicyCoverageInq)service.inquire(param, inquiryRequest);
			if(policyCoverageInq == null)
				return;
			// set application environment 
			ServletContext servletContext = FacesUtils.getServletContext();
	        ApplicationContext context = 
	            WebApplicationContextUtils.getWebApplicationContext(servletContext);
			CyberLifeConfigBean cyberlifeConfig = (CyberLifeConfigBean)context.getBean("cyberLifeConfigBean");
			PolicyInformation pInfo = new PolicyInformation(cyberlifeConfig);			
			
			boolean isWSEnabled = cyberlifeConfig.isWSEnabled();
			if(isWSEnabled)
			{
				pInfo.makeCall(((PPlusUserContext) getUserContext()).getCurrentPolicy().getPolicyNumber(), getUserContext().getCompanyCode());
			}

			Vector vCoverages = (Vector)pInfo.pCyberLifeCoverage.clone();
			CyberLifeCoverage clCov = new CyberLifeCoverage();
			for(int i=0;i<policyCoverageInq.getPolicyCoverageInqCoverageIoArea().size();i++)
			{
				/*java.util.GregorianCalendar today = new java.util.GregorianCalendar();
				int todayYear = today.get(Calendar.YEAR);
				int todayMonth = today.get(Calendar.MONTH) + 1;
				int todayDay = today.get(Calendar.DAY_OF_MONTH);
				
				java.text.SimpleDateFormat form = new java.text.SimpleDateFormat();
				form.format(policyCoverageInq.getPolicyCoverageInqCoverageIoArea().get(i).getEffectiveDate());	
				int effectiveYear = form.getCalendar().get(Calendar.YEAR);
				int effectiveMonth = form.getCalendar().get(Calendar.MONTH) + 1;
				int effectiveDay = form.getCalendar().get(Calendar.DAY_OF_MONTH);
				
				int duration = Math.max(1,todayYear - effectiveYear);
				if (effectiveMonth < todayMonth)
					duration++;
				else if ( effectiveMonth == todayMonth)
						if(effectiveDay <= todayDay)
							duration++;*/
				//policyCoverageInq.getPolicyCoverageInqCoverageIoArea().get(i).setUnderwritingStatusCode(String.valueOf(duration));
				
				if(isWSEnabled)
				{
					if(vCoverages.size()!=0 || vCoverages.size()>i)
					{
						clCov = (CyberLifeCoverage)vCoverages.get(i);
						flag = true;
						policyCoverageInq.getPolicyCoverageInqCoverageIoArea().get(i).setPlanCode(clCov.getCoveragePlanCode());
						policyCoverageInq.getPolicyCoverageInqCoverageIoArea().get(i).setStatusCode(clCov.getLifeCovStatus());
						policyCoverageInq.getPolicyCoverageInqCoverageIoArea().get(i).setUserArea1(clCov.getCoveragePlanName());
						policyCoverageInq.getPolicyCoverageInqCoverageIoArea().get(i).setUserArea2(clCov.getCoverageTargetPremium());
						policyCoverageInq.getPolicyCoverageInqCoverageIoArea().get(i).setInsuredDob(clCov.getPaymentAmount());
				
					}
				}
			}
		}catch(BusinessObjectException businessObjectException)
		{
			FacesUtils.addErrorMessage(businessObjectException.getMessage());
			saveMessages();
		}
		catch(ServiceManagerException serviceManagerException)
		{
			FacesUtils.addErrorMessage(serviceManagerException.getMessage());
			saveMessages();
		}
		catch(BusinessException businessException)
		{
			FacesUtils.addErrorMessage(businessException.getMessage());
			saveMessages();
		}
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void policyCoverageInqCoverageIoAreaSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if(getPolicyCoverageInqCoverageIoAreaSelectedObject()!=null )
			setGroupFields();
		
		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"POLICY_COVERAGE");
		
		if(event.getNewValue()==""){
			setPolicyCoverageInqCoverageIoAreaSelectedRows(String.valueOf(event.getOldValue()));
		}
		
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * fill the Coverage detail,
	 * Deposit Allocation details
	 * Non-Standard Deposit & Commission Codes fields details
	 */
	private void setGroupFields() {
		
		PolicyCommission policyCommission = ((PPlusUserContext) getUserContext()).getCurrentPolicy();
		policyCoverageInqCoverageIoArea = getPolicyCoverageInqCoverageIoAreaSelectedObject();
		
		if(flag)
		{
			setPlanName(policyCoverageInqCoverageIoArea.getUserArea1());
			setTargetPremium(policyCoverageInqCoverageIoArea.getUserArea2());
			setAnnualPremium(policyCoverageInqCoverageIoArea.getInsuredDob());
		}
		else
		{
			setTargetPremium("");
			setAnnualPremium("");
			for(int i=0;i<policyCoverageInq.getPolicyCoverageInqCoverageIoArea().size();i++)
			{
				if(policyCoverageInq.getPolicyCoverageInqCoverageIoArea().get(i).getCoveragePhase().equalsIgnoreCase("01"))
					setPlanName(policyCoverageInq.getPolicyCoverageInqCoverageIoArea().get(i).getPlanCode());
			}
		}
		setDuration(policyCoverageInqCoverageIoArea.getCovDuration().toString());
		
			if(policyCoverageInqCoverageIoArea.getStatusCode().equalsIgnoreCase("A"))
				setStatusCode("Active");
			if(policyCoverageInqCoverageIoArea.getStatusCode().equalsIgnoreCase("S"))
				setStatusCode("Submit Advance");
			if(policyCoverageInqCoverageIoArea.getStatusCode().equalsIgnoreCase("T"))
				setStatusCode("Terminated");
			
		setFirstYrDepositTotalDeposit(policyCoverageInqCoverageIoArea.getFregularPremiums()+policyCoverageInqCoverageIoArea.getFdumpInPremiums());
		setRenewalDepositTotalDeposit(policyCoverageInqCoverageIoArea.getRregularPremiums()+policyCoverageInqCoverageIoArea.getRdumpInPremiums());
		setFirstYrDepositTotalCategoryDep(policyCoverageInqCoverageIoArea.getFcategory1Premiums()+policyCoverageInqCoverageIoArea.getFcategory2Premiums()+policyCoverageInqCoverageIoArea.getFcategory3Premiums());
		setRenewalDepositTotalCategoryDep(policyCoverageInqCoverageIoArea.getRcategory1Premiums()+policyCoverageInqCoverageIoArea.getRcategory2Premiums()+policyCoverageInqCoverageIoArea.getRcategory3Premiums());
		setStandardDeposit(policyCoverageInqCoverageIoArea.getModalPremium());
		setSpecialClassCode(policyCoverageInqCoverageIoArea.getSpecialClassCode());
		
		if(policyCoverageInqCoverageIoArea.getPolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode().size() != 0)
			setFlatExtraCommissionCode(policyCoverageInqCoverageIoArea.getPolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode().get(0).getFlatExtraCommissionCode());

		if (policyCoverageInq != null) {
			for (int i = 0; i < policyCoverageInq.getPolicyCoverageInqCoverageIoArea().size(); i++) {
				PolicyCoverageInqCoverageIoArea policyCov = policyCoverageInq.getPolicyCoverageInqCoverageIoArea()
						.get(i);

				setCovIssueState(
						SelectHelper.getDisplayValue(getUserContext(), "StateCode", policyCov.getCovIssueState()));
				setCovResidentState(
						SelectHelper.getDisplayValue(getUserContext(), "StateCode", policyCov.getCovResidentState()));
				setCovDeliveryState(
						SelectHelper.getDisplayValue(getUserContext(), "StateCode", policyCov.getCovDeliveryState()));
				setCovApplnState(
						SelectHelper.getDisplayValue(getUserContext(), "StateCode", policyCov.getCovApplnState()));
				setCovIssueCounty(
						SelectHelper.getDisplayValue(getUserContext(), "IssueCounty", policyCov.getCovIssueCounty()));
			}
		}
	}
	
	/**
	 * redirect to PolicyProducer page
	 * @return
	 */
	public String processProducerInfo(){
		FacesUtils.setRequestAttribute("prodGrp", policyCoverageInqCoverageIoArea.getProducerGroupCode());		
		return "POLPRODUCER";
	}

	/**
	 * redirect to PolicyAdvances page
	 * @return
	 */
	public String processAdvanceInfo(){
		FacesUtils.setRequestAttribute("covSeq", Long.valueOf(policyCoverageInqCoverageIoArea.getCoveragePhase()));
		FacesUtils.setRequestAttribute("prodGrp", policyCoverageInqCoverageIoArea.getProducerGroupCode());
		return "ADVANCESPOL";
	}
}
