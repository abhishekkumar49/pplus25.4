package com.csc.fsg.life.webapp.pplus.policy;

import java.lang.reflect.Method;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.avm.RulesManagerAvmImpl;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.bo.TeamsAcrModel;
import com.csc.fsg.life.pplus.arch.bo.TeamsModel;
import com.csc.fsg.life.pplus.arch.bo.TeamsModelImpl;
import com.csc.fsg.life.pplus.arch.service.DebtManagementGroupService;
import com.csc.fsg.life.pplus.arch.service.PendingPayService;
import com.csc.fsg.life.pplus.arch.service.TeamsService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionServicingAgentsInfo;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecords;
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecords;
import com.csc.fsg.life.rules.IRulesManager;
import com.csc.fsg.life.webapp.util.CommandLink;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1259, PPLUS-910, ENH1261, PPLUS-1081, 
 * PPLUS-1719, T0202, PPLUS-1720, T0199, PPLUS-2433, ENH1289, ENH1395 */

/**
 * Basic backing bean for the PolicyGeneral event.
 */
public class PolicyGeneralCustomBackingBean 
    extends PolicyGeneralBackingBean

 {
	List<TeamsAcrModel> teamsAcrList = new ArrayList<TeamsAcrModel>();
	List<TeamsAcrModel> oldTeamsAcrList = new ArrayList<TeamsAcrModel>();
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public PolicyGeneralCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyGeneralCustom");
	}
	public void init()throws BusinessException
	{
		if(!isInitialized())
		{
			super.init();
			pageState = "PAGE_INITIAL" ;
			setPolicyGeneralPage();
		}
	}
	
	public void setPolicyGeneralPage()throws BusinessException
	{
		PolicyCommission policyComm = ((PPlusUserContext)getUserContext()).getCurrentPolicy();
		InquiryRequest inquiryRequest;
    	ServiceParam param = buildServiceParam();
		
		inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		inquiryRequest.setCompanyCode(policyComm.getCompanyCode());
		
		inquiryRequest.setMasterId(DAOUtils.getJustifiedString(policyComm.getPolicyNumber(), 15));
		
		policyComm =(PolicyCommission)getPolicyGeneralService().findPolicy(param, inquiryRequest);
		((PPlusUserContext)getUserContext()).setCurrentPolicy(policyComm);
		
		Map<String, String> keys = AllowableValuesHelper.createKeys(getUserContext(), false);
		// get the RulesManagerImpl from the Current Context
		IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
		Map<String, String> coreAndDisplayDomain = rulesManager.getCoreAndDisplayValues("ProductCode", keys);
		
		

		if(policyComm==null)
		{
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_pcr"));
			FacesUtils.redirectPage("/pages/producer/ProducerMain.jsf");
		}
		else
		{
			servicingAgentId = policyComm.getServicingAgent();
			servicingAgentProfile = policyComm.getServicingAgentProfile();
			
			for (PolicyCommissionServicingAgentsInfo servicingAgentInfo : policyComm.getPolicyCommissionServicingAgentsInfo()) {
				if (servicingAgentInfo.getServicingAgentId().equalsIgnoreCase(servicingAgentId)
						&& servicingAgentInfo.getServicingAgentProfile().equalsIgnoreCase(servicingAgentProfile)) {
					serviceTerminationDate = servicingAgentInfo.getServProdTermDate();
					serviceEffectiveDate = servicingAgentInfo.getServProdEffDate();
				}
				
			}
			
			Iterator i = coreAndDisplayDomain.entrySet().iterator();
			while(i.hasNext())
			{
				Map.Entry<String, String> me = (Map.Entry<String, String>) i.next();
				if(me.getKey().toString().equalsIgnoreCase((policyComm.getProductPrefix()+policyComm.getProductSuffix())))
				{
					setProductSuffix(me.getValue().toString());
				}
			}
				if(policyComm.getNetCommissionInd().equalsIgnoreCase("Y"))
					setNetCommissionInd(true);
				else
					setNetCommissionInd(false);
				
				if(policyComm.getAdvanceIndicator().equalsIgnoreCase("Y"))
					setAdvanceIndicator(true);
				else
					setAdvanceIndicator(false);
				if(policyComm.getRestrictionCode().trim().length() == 0)
					policyComm.setRestrictionCode("N");
				if(policyComm.getGroupIndCode().equalsIgnoreCase("C")||policyComm.getGroupIndCode().equalsIgnoreCase("G"))
					setDisableInsured("Y");
				else
					setDisableInsured("N");
			String temp = policyComm.getInsuredDob();
			String year = temp.substring(0, 4);
			String month = temp.substring(4, 6);
			String day = temp.substring(6, 8);
			setInsuredDob(month + "/" + day + "/" + year);
			setPolicyCommission(policyComm);
			verifyProdOff(false);
			
		}
	}
	
	/**
	 * Respond to a click on the <em>Verify Office/Producer</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String verifyOfficeProducerOnBtnClick() {
		
		return verifyProdOff(true);
	}
	
	public String verifyProdOff(boolean isButtonClicked)
	{
		try {
			if (isTelemarketingProducerType()) {
				if (isButtonClicked) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("telemarketing_dist_channel"));
				}
			} else {
				boolean agencyValid = false;
				if(policyCommission.getServicingAgencyCode()!= null && !policyCommission.getServicingAgencyCode().equalsIgnoreCase(""))
				{
					agencyValid = verifyOffice();
				}
				if(agencyValid){
					if(servicingAgentId != null && !servicingAgentId.equals(""))
						verifyProducer();
				}
				if(agencyValid) 
					return "success";
				else
					return "failure";
			}
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}
		
		return "success";
	}
	
	/**
	 * @return <code>true</code> if Producer Type of the first Writing Producer
	 *         is Telemarketing, otherwise <code>false</code>.
	 * @throws BusinessException 
	 * @throws DataAccessException 
	 */
	private boolean isTelemarketingProducerType() throws DataAccessException, BusinessException {
		String agentId = getWritingAgentId();
		if (agentId != null) {
			AprModel aprModel = (AprModel) getBean("aprModel");
			aprModel.setCompanyCode(policyCommission.getCompanyCode());
			aprModel.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10));
			aprModel = getPolicyGeneralService().inquireAPRByCompanyCodeAgentId(aprModel, getUserContext());
			
			if (aprModel != null && aprModel.getAgentType() != null && aprModel.getAgentType().equals("T")) {
				return true;
			}
		}
		
		return false;
	}
	
	private String getWritingAgentId() {
		try {
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(policyCommission.getCompanyCode());
			inquiryRequest.setMasterId(DAOUtils.getJustifiedString(policyCommission.getPolicyNumber().trim(), 15));
			
			ProducerGroupRecords producerGroupRecords = (ProducerGroupRecords)getPolicyGeneralService().inquireProducerGroup(buildServiceParam(), inquiryRequest);
			if (producerGroupRecords != null && producerGroupRecords.getProducerGroupRecordsProducerGroups() != null
					&& producerGroupRecords.getProducerGroupRecordsProducerGroups().size() > 0) {
				
				if (producerGroupRecords.getProducerGroupRecordsProducerGroups().get(0).getProducerGroupRecordsProducerGroupsProducerRecord() != null
						&& producerGroupRecords.getProducerGroupRecordsProducerGroups().get(0).getProducerGroupRecordsProducerGroupsProducerRecord().size() > 0)
				return producerGroupRecords.getProducerGroupRecordsProducerGroups().get(0).getProducerGroupRecordsProducerGroupsProducerRecord().get(0).getProdRecAgentId();
			}
		} catch (BusinessException e){
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return null;
		} 
		return null;
	}
	
	private void verifyProducer() throws DataAccessException, BusinessException {
		AprModel aprModel = (AprModel) getBean("aprModel");
		aprModel.setCompanyCode(policyCommission.getCompanyCode());
		aprModel.setAgentId(servicingAgentId);
		setServicingProducerName("");
		aprModel = getPolicyGeneralService().inquireAPRByCompanyCodeAgentId(aprModel, getUserContext());
		if (aprModel == null) {
			if (getSubmitClick() == null || (getSubmitClick() != null && (!getSubmitClick().trim().equalsIgnoreCase("Y"))))
				FacesUtils.addErrorMessage("policyCommissionServicingAgent",errorUtil.getMessage("no_prod"));
		} else if (!((aprModel.getEffectiveDte().before(new Date()) || aprModel
				.getEffectiveDte().equals(new Date())) && (aprModel.getTerminationDte().after(new Date())))) {
			if (getSubmitClick() == null || (getSubmitClick() != null && (!getSubmitClick().trim().equalsIgnoreCase("Y"))))
				FacesUtils.addErrorMessage("policyCommissionServicingAgent",errorUtil.getMessage("no_prod"));
		} else {
			MprModel mprModel = fetchMPRByMasterCompanyCodeAgentId(aprModel);
			if (mprModel != null) {
				if (mprModel.getPayNameCode().equalsIgnoreCase("I")) {
					setServicingProducerName(mprModel.getFirstName() + " "+ mprModel.getLastName());
				} else if (mprModel.getPayNameCode().equalsIgnoreCase("C") || mprModel.getPayNameCode().equalsIgnoreCase("N")) {
					setServicingProducerName(mprModel.getCorporateName());
				}
			}
		}
			
		if (getPolicyCommission().getServicingAgentProfile() != null
				&& getPolicyCommission().getServicingAgentProfile().trim().length() != 0) {
			AcrModel acrModel = (AcrModel) getBean("acrModel");
			acrModel.setCompanyCode(getUserContext().getCompanyCode());
			acrModel.setAgentId(DAOUtils.getJustifiedString(servicingAgentId.trim(), 10));
			acrModel.setAgentProfile(servicingAgentProfile);
			List<AcrModel> acrRecords = new ArrayList<AcrModel>();

			acrRecords = getPolicyGeneralService().selectListFromACR(acrModel, getUserContext());
			if (acrRecords.size() == 0) {
				if (getSubmitClick() == null || (getSubmitClick() != null && (!getSubmitClick().trim().equalsIgnoreCase("Y"))))
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_acr"));
			} else {
				int count = 0;
				for (int i = 0; i < acrRecords.size(); i++) {
					if ((acrRecords.get(i).getEffectiveDte().equals(new Date()) || acrRecords.get(i).getEffectiveDte().before(new Date()))
							&& (acrRecords.get(i).getTerminationDte().after(new Date()))) {
						count++;
						break;
					}
				}
				if (count == 0)
					if (getSubmitClick() == null || (getSubmitClick() != null && (!getSubmitClick().trim().equalsIgnoreCase("Y"))))
						FacesUtils.addErrorMessage(errorUtil.getMessage("no_acr"));
			}
			
		}
		setSubmitClick("");
	}
	
	private MprModel fetchMPRByMasterCompanyCodeAgentId(AprModel aprModel) throws DataAccessException, BusinessException {
		MprModel mprModel = (MprModel)getBean("mprModel");
		if(aprModel != null) {
			mprModel.setMstrCompanyCode(aprModel.getMstrCompanyCode());
			mprModel.setMstrAgentId(aprModel.getMstrAgentId());
			mprModel = getPolicyGeneralService().inquireMPRByMasterCompanyCodeAgentId(mprModel, getUserContext());
		}
		return mprModel;
	}
	
	private boolean verifyOffice() throws DataAccessException, BusinessException {
		AgencyModel requestModel = (AgencyModel) getBean("agencyModel");
		requestModel.setAgencyNumber(policyCommission.getServicingAgencyCode());
		requestModel.setCompanyCode(policyCommission.getCompanyCode());
		AgencyModel agencyModel = getPolicyGeneralService().selectByPrimaryKey(getUserContext(), requestModel);
		if (agencyModel == null) {
			FacesUtils.addErrorMessage("policyCommissionServicingAgencyCode", errorUtil.getMessage("no_off"));
			return false;
		} else {
			setServicingProducerOff(agencyModel.getAgencyName());
		}

		return true;
	}
	
	public String processSubmit() {
		String validationResult ; 
		try{
			validationResult = validateOnSubmit();
			
			if(validationResult.equalsIgnoreCase("fail"))
				return "GENERAL" ;
			
			update();
			ServiceParam param = buildServiceParam();
			getPolicyGeneralService().update(param, policyCommission);
			
			FacesUtils.resetManagedBean("PolicyGeneralBackingBean");
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		}
		catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
	        saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
	        saveMessages();
			return "failure";
		}

		return "success";
	}
	
	private String validateOnSubmit()
	throws CopyObjectException, BusinessObjectException, ParseException
	{
		String resCode = policyCommission.getRestrictionCode();
		Date resDate = policyCommission.getRestrictionEffectiveDate();
		
		if ((servicingAgentId == null || servicingAgentId.trim().equals("")) && (servicingAgentProfile != null && !servicingAgentProfile.trim().equals(""))) {
			FacesUtils.addErrorMessage("servicingAgentId",errorUtil.getMessage("no_servicing_prod_id"));
			return "fail";
		}
		
		if (servicingProducerChanged() && !servicingAgentId.trim().equals("")) {
			if (servicingProducerExist(servicingAgentId, servicingAgentProfile)) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("servicing_prod_exist"));
				return "fail";
			}
		}
		
		if(verifyProdOff(false).equalsIgnoreCase("failure"))
			return "fail";
		
		if(resCode.equalsIgnoreCase("F") && resDate == null)
		{
			FacesUtils.addErrorMessage("policyCommissionRestrictionCode",errorUtil.getMessage("no_res_eff_dte"));
			return "fail";
		}
		
		if(resCode.equalsIgnoreCase("S") || resCode.equalsIgnoreCase("X"))
		{
			FacesUtils.addErrorMessage("policyCommissionRestrictionCode",errorUtil.getMessage("sys_gen_rest_cde_entered"));
			policyCommission.setRestrictionCode("N");
			return "fail" ;
		}
		if(getInsuredDob()!=null&&getInsuredDob().trim().length()!=0){
			
			 SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy"); 
			    Date insuredDate = dateFormat.parse(getInsuredDob()); 
			if(insuredDate.after(policyCommission.getPolicyEffectiveDate())){
				FacesUtils.addErrorMessage("insuredDob",errorUtil.getMessage("insured_date_error"));
				return "fail";
			
			}
		}
		return "pass";
	}	
	
	/**
	 * On submit, update the servicing producer information if the servicing
	 * producer has been changed.
	 * 
	 * @throws BusinessObjectException
	 */
	private void updateServicingProducersInfo() throws BusinessObjectException {
		
		if (servicingProducerChanged()) {
			// Update servicing producer information only if the servicing
			// producer has been changed.
			
			if (servicingAgentId.trim().equals("") && servicingAgentProfile.trim().equals("")) {
				// Default servicing producer has been removed, so remove it from
				// the servicing producer list as well.
				removeServicingProducer(policyCommission.getServicingAgent(), policyCommission.getServicingAgentProfile());
			} else if (!servicingAgentId.trim().equals("")) {
				
				if (!policyCommission.getServicingAgent().trim().equals("")) {
					// Default servicing producer has been changed to new
					// servicing producer, so remove the old default servicing
					// producer from the servicing producer list.
					removeServicingProducer(policyCommission.getServicingAgent(), policyCommission.getServicingAgentProfile());
				}
				// Add the newly entered servicing agent information in the servicing agent list.
				List<PolicyCommissionServicingAgentsInfo> servicingAgents = policyCommission.getPolicyCommissionServicingAgentsInfo();
				if (servicingAgents != null) {
					PolicyCommissionServicingAgentsInfo servicingAgentInfo = (PolicyCommissionServicingAgentsInfo) getBean("policyCommissionServicingAgentsInfo");
					servicingAgentInfo.setServicingAgentId(DAOUtils.getJustifiedString(servicingAgentId.trim(), 10));
					servicingAgentInfo.setServicingAgentProfile(servicingAgentProfile);
					servicingAgents.add(servicingAgentInfo);
				}
			}
			policyCommission.setServicingAgent(DAOUtils.getJustifiedString(servicingAgentId.trim(), 10));
			policyCommission.setServicingAgentProfile(servicingAgentProfile);
		}
	}
	
	/**
	 * On submit, check whether the servicing producer has been changed or not.
	 * 
	 * @return
	 */
	private boolean servicingProducerChanged() {
		if (policyCommission.getServicingAgent().trim().equalsIgnoreCase(servicingAgentId.trim())
				&& policyCommission.getServicingAgentProfile().trim().equalsIgnoreCase(servicingAgentProfile.trim())) {
			return false;
		}
		return true;
	}
	
	/**
	 * Remove the servicing producer from the list.
	 * 
	 * @param servicingAgentId
	 *            ID of the producer to be removed.
	 * @param servicingAgentProfile
	 *            Profile of the producer to be removed.
	 */
	private void removeServicingProducer(String servicingAgentId, String servicingAgentProfile) {
		
		if (policyCommission.getPolicyCommissionServicingAgentsInfo() != null && policyCommission.getPolicyCommissionServicingAgentsInfo().size() > 0) {
			Iterator<PolicyCommissionServicingAgentsInfo> servicingAgentsItr = policyCommission.getPolicyCommissionServicingAgentsInfo().iterator();
		    while (servicingAgentsItr.hasNext()) {
		    	PolicyCommissionServicingAgentsInfo servicingAgentInfo = servicingAgentsItr.next();
		    	if (servicingAgentInfo.getServicingAgentId().trim().equalsIgnoreCase(servicingAgentId.trim())
						&& servicingAgentInfo.getServicingAgentProfile().trim().equalsIgnoreCase(servicingAgentProfile.trim())) {

		    		servicingAgentsItr.remove();
					break;
				}
		    }
		}
	}
	
	/**
	 * Check for the existence of servicing producer in the list.
	 * 
	 * @param servicingAgentId
	 *            ID of the producer to be checked.
	 * @param servicingAgentProfile
	 *            Profile of the producer to be checked.
	 */
	private boolean servicingProducerExist(String servicingAgentId, String servicingAgentProfile) {
		boolean isExist = false;
		if (policyCommission.getPolicyCommissionServicingAgentsInfo() != null && policyCommission.getPolicyCommissionServicingAgentsInfo().size() > 0) {
			for (PolicyCommissionServicingAgentsInfo servicingAgentInfo : policyCommission.getPolicyCommissionServicingAgentsInfo()) {
				if (servicingAgentInfo.getServicingAgentId().trim().equalsIgnoreCase(servicingAgentId.trim())
						&& servicingAgentInfo.getServicingAgentProfile().trim().equalsIgnoreCase(servicingAgentProfile.trim())) {
					isExist = true;
					break;
				}
			}
		}
		return isExist;
	}
	
	public void onRestrictionCodeChange(ValueChangeEvent event)throws BusinessObjectException
	{
		UIComponent component = event.getComponent();
		
		if(component instanceof UIInput) {
			UIInput input = (UIInput)component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		event.getNewValue();
		String resCode = policyCommission.getRestrictionCode();
		Date resDate = policyCommission.getRestrictionEffectiveDate();
		
		if(resCode.equalsIgnoreCase("S") || resCode.equalsIgnoreCase("X"))
		{
			FacesUtils.addErrorMessage("policyCommissionRestrictionCode",errorUtil.getMessage("sys_gen_rest_cde_entered"));
			policyCommission.setRestrictionCode("N");
		}
		pageState = "PAGE_CHANGED";	
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"GENERAL");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	private void update()
	throws CopyObjectException, BusinessObjectException
	{
		updateServicingProducersInfo();
		
		String temp = getInsuredDob();
		String month = temp.substring(0, 2);
		String day = temp.substring(3, 5);
		String year = temp.substring(6, 10);
		policyCommission.setInsuredDob(year + month + day);
		
		if(getNetCommissionInd())
			policyCommission.setNetCommissionInd("Y");
		else
			policyCommission.setNetCommissionInd("N");
		
		if(getAdvanceIndicator())
			policyCommission.setAdvanceIndicator("Y");
		else
			policyCommission.setAdvanceIndicator("N");
		
		policyCommission.setLastChangeDate(new Date(System.currentTimeMillis()));
		policyCommission.setLastChangeOperator(getUserContext().getUserId());
	}

	//Begin ** SPR 163 ** VA ** 8/4/2008 ** Rel 8.02
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("PolicyGeneralBackingBean");
		return "GENERAL";
	}
	//End ** SPR 163 ** VA ** 8/4/2008 ** Rel 8.02
	public boolean isTeamIdRendered() {
		return true;
	}

	public CommandLink getPolicyCommissionTeamIdCommandLink()
	{
		return new CommandLink("navigateToTeamId", this);
	}
	
	public void navigateToTeamId() {
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		TeamsAcrModel teamAcrModel = (TeamsAcrModel) getBean("teamsAcrModel");
		String teamId = policyCommission.getTeamId();
		teamAcrModel.setCompanyCode(context.getCompanyCode());
		TeamsModel model = (TeamsModel) getBean("teamsModel");
		model.setCompanyCode(context.getCompanyCode());
			if (teamId != null && teamId != "") {
				if (teamId.trim().isEmpty()) {
					teamAcrModel.setTeamID(null);
					model.setTeamID(null);}
				else {
					teamAcrModel.setTeamID(DAOUtils.getJustifiedString(teamId.trim().toUpperCase(), 10));
					model.setTeamID(DAOUtils.getJustifiedString(teamId.trim().toUpperCase(), 10));
				}
			}
			
			fetchTeams(teamAcrModel);
			setTeamProducerName(fetchTeams(model,teamId));
			setPage("PolicyGeneralTeamID");
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(
					FacesContext.getCurrentInstance(), null, "PolicyGeneralTeamID");
			FacesContext.getCurrentInstance().renderResponse();
	}
	public void fetchTeams(TeamsAcrModel teamAcrModel) {
		
		Class delegateClass;
		try {
			delegateClass = Class.forName("com.csc.fsg.life.webapp.pplus.policy.PolicyGeneralBackingBean");
			int count = 0;
			if (teamsAcrList != null)
				teamsAcrList.clear();

			try {
				teamsAcrList = ((TeamsService) getService("teamsService")).selectListFromTeamsAcrByHighestEffDate(teamAcrModel, getUserContext());
				oldTeamsAcrList.addAll(teamsAcrList);
			} catch (DataAccessException e) {
				if (e.getCause() instanceof SQLException) {
					String sqlState = ((SQLException) e.getCause()).getSQLState();
					FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				} else {
					e.printStackTrace();
					FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
				}
			} catch (BusinessException e) {
				String message = "Error ocurred while processing: " + e.getMessage();
				FacesUtils.addInfoMessage(message);
			}
			count = teamsAcrList.size();
			
				for (int i = 0; i < count; i++) {
					String setAgentId = "setProdRecAgentId" + (i + 1);
					String setAgentProfile = "setProdRecAgentProfile" + (i + 1);
					String setAgentName = "setProdRecAgentName" + (i + 1);
					String setCommSplit1st = "setCommFirstYear" + (i + 1);
					String setCommSplitRen = "setCommSplitRen" + (i + 1);
					String setProdSplit1st = "setProdFirstYear" + (i + 1);
					String setProdSplitRen = "setProdSplitRen" + (i + 1);

					Method method1 = delegateClass.getMethod(setAgentId, new Class[] { String.class });
					Method method2 = delegateClass.getMethod(setAgentProfile, new Class[] { String.class });
					Method method3 = delegateClass.getMethod(setAgentName, new Class[] { String.class });
					Method method4 = delegateClass.getMethod(setCommSplit1st, new Class[] { Double.class });
					Method method5 = delegateClass.getMethod(setCommSplitRen, new Class[] { Double.class });
					Method method6 = delegateClass.getMethod(setProdSplit1st, new Class[] { Double.class });
					Method method7 = delegateClass.getMethod(setProdSplitRen, new Class[] { Double.class });

					method1.invoke(this, (String) teamsAcrList.get(i).getAgentId());
					method2.invoke(this, (String) teamsAcrList.get(i).getAgentProfile());
					method3.invoke(this, fetchAgentName(teamsAcrList.get(i).getAgentId()));
					method4.invoke(this, teamsAcrList.get(i).getCommPctSplit1st()/100);
					method5.invoke(this, teamsAcrList.get(i).getCommPctSplitRnl()/100);
					method6.invoke(this, teamsAcrList.get(i).getProdPctSplit1st()/100);
					method7.invoke(this, teamsAcrList.get(i).getProdPctSplitRnl()/100);
					setTeamEffectiveDate(teamsAcrList.get(i).getEffectiveDte());
					setLastChgOperator(teamsAcrList.get(i).getLastChgOperator());
					setLastChangeDte(teamsAcrList.get(i).getLastChangeDte());
					setTeamProducerId(policyCommission.getTeamId());					
				}
		} catch (Exception e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
	}
	
	public String fetchAgentName(String agentId){
		AprModel request = (AprModel) getBean("aprModel");
		request.setCompanyCode(getUserContext().getCompanyCode());
		request.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		AprModel apr = null;
		String agentName = null;
		try {
			apr = ((TeamsService) getService("teamsService")).inquireProducerNameFromAPR(request, getUserContext());
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}
		if (apr != null) {
			if (apr.getSexCode().equalsIgnoreCase("E"))
				agentName = apr.getCorporateName();
			else
				agentName = apr.getFirstName() + " " + apr.getLastName();
		}
		return agentName;
	}
	public String fetchTeams(TeamsModel requestModel, String teamId) {
		Optional<String> teamName = null;
		try {
			List<TeamsModel> teamsModel = (List) ((TeamsService) getService("teamsService"))
					.getTeamsData(getUserContext(), requestModel);
			
			 teamName=teamsModel.stream()
            .filter(team -> teamId.equalsIgnoreCase(team.getTeamID()))
            .map(TeamsModel::getTeamName)
            .findFirst();
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}
		return teamName.orElse("");
	}
	
	public String backToPolicy() {	
		setPage("PolicyGeneral");
		return "GENERAL";
	}

	public String backToTeamId()
	{
		setPage("TeamProducerGroupPage");
		return "TEAM_ID";
	}
 }