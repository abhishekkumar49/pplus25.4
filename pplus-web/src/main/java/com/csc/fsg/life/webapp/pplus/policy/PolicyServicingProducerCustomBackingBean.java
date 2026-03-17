package com.csc.fsg.life.webapp.pplus.policy;

import static com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.REPORT_EFF_DATE;
import static com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.REPORT_SELECTED_ACRS;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.service.PolicyServicingProducerService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionServicingAgentsInfo;
import com.csc.fsg.life.pplus.producer.bo.CommissionHierarchyIndex;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1259, PPLUS-912, ENH1261, T0202, T0199, ENH1289, PPLUSDEV-8004, PPLUSDEV-8009, PPLUSDEV-9514, ENH1341 */

/**
 * Basic backing bean for the PolicyServicing Producer event.
 */
public class PolicyServicingProducerCustomBackingBean extends PolicyServicingProducerBackingBean {

	private static final long serialVersionUID = 1L;
	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";
	private static final String OPERATION_INQUIRY = "INQUIRY";

	private FacesErrorUtil errorUtil = null;

	/**
	 * Default constructor.
	 */
	public PolicyServicingProducerCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyServicingProducerCustom");
	}

	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();
		policyCommission = ((PPlusUserContext) getUserContext()).getCurrentPolicy();
		
		setOperation(OPERATION_INQUIRY);
		setDefaultServicingProducer();
	}
	
	private void setDefaultServicingProducer() throws BusinessException {
		 boolean status = false; 
		
		for (PolicyCommissionServicingAgentsInfo servicingAgentInfo : policyCommission.getPolicyCommissionServicingAgentsInfo()) {
			try {
				if (servicingAgentInfo.getServicingAgentId().equals(policyCommission.getServicingAgent())
						&& servicingAgentInfo.getServicingAgentProfile().equals(policyCommission.getServicingAgentProfile())) {
					if (servicingAgentInfo.getServProdTermDate().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd"))) {
						servicingAgentInfo.setDefaultServProd("Y");
						status = true;
					}
				}

			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		if (!status){
			setServicingProducerAsDefaultHavingHighestTermDate();
		}
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void policyCommissionServicingAgentsInfoSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException {
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
			
			setDetailFields(getPolicyCommissionServicingAgentsInfoSelectedObject());
			setOperation(OPERATION_UPDATE);
			setFieldChangeInd(false);
			verifyProducer(false);
			setAcrHindexModelSelectedRows("");
			setDisplayHierarchyBtnMode("DISABLE");
			setPrintEntireHierarchyBtnMode("DISABLE");
			populateAgreementIndexListBox(getPolicyCommissionServicingAgentsInfoSelectedObject());
				
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "SERVICINGPROD");

			FacesContext.getCurrentInstance().renderResponse();
		}
	}

	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processSubmit() {

		if (!isUpdateAllowed()) {
			return FacesUtils.getCurrentViewId();
		}
		if (!continueSubmit.equalsIgnoreCase("Y") && !validateData()) {
			return "error";
		}
		boolean result = true;
		try {
			if (getDefaultServProdIndicator()) {
				if (!continueSubmit.equalsIgnoreCase("Y")) {
					if (!policyCommission.getServicingAgent().equals(servicingAgentId.trim())
							|| !policyCommission.getServicingAgentProfile().equalsIgnoreCase(servicingAgentProfile)) {
						
						if (!getServProdTermDate().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd"))) {
							isRealtimeValidationWarningMessageDialogVisible = true;
							return "success";
						} else {
							isValidationWarningMessageDialogVisible = true;
							return "success";
						}
					}
				}
			} 
			if (operation.equalsIgnoreCase(OPERATION_ADD))
				result = processMainAdd();
			else if (operation.equalsIgnoreCase(OPERATION_UPDATE))
				result = processUpdate();
			
			setFieldChangeInd(false);
			if (result) {	
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			}
			FacesUtils.resetManagedBean("PolicyServicingProducerBackingBean");
			verifyProducer(false);
			// since the policyCommission is most likely dirty, reset the policyCommission
			resetPolicyInUserContext();
			continueSubmit = "";
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return "SERVICINGPROD";
	}

	private void resetPolicyInUserContext() {
		InquiryRequest inquiryRequest;
    	ServiceParam param = buildServiceParam();
    	
    	PolicyCommission policyComm = ((PPlusUserContext) getUserContext()).getCurrentPolicy();
		inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		try {
			inquiryRequest.setCompanyCode(policyComm.getCompanyCode());
			inquiryRequest.setMasterId(DAOUtils.getJustifiedString(policyComm.getPolicyNumber(), 15));
			policyComm = (PolicyCommission) ((PolicyServicingProducerService) getService("policyServicingProducerService")).findPolicy(param, inquiryRequest);
			PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
			sessionData.initPolicy(policyComm);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
		}
	}

	public String processDelete() {
		
		if (defaultServicingProducerSelected()) {
			return "SERVICINGPROD";
		}
		try {
			List<PolicyCommissionServicingAgentsInfo> servicingAgents = policyCommission.getPolicyCommissionServicingAgentsInfo();

			if (servicingAgents != null && !servicingAgents.isEmpty()) {
				PolicyCommissionServicingAgentsInfo selectedObject = getPolicyCommissionServicingAgentsInfoSelectedObject();
				if (selectedObject != null) {
					policyCommission.getPolicyCommissionServicingAgentsInfo().remove(selectedObject);
					ServiceParam param = buildServiceParam();
					policyCommission.setLastChangeDate(new Date());
					policyCommission.setLastChangeOperator(((PPlusUserContext) getUserContext()).getUserId().toUpperCase());
					((PolicyServicingProducerService) getService("policyServicingProducerService")).update(param, policyCommission);
					resetPolicyInUserContext();
					setFieldChangeInd(false);
//					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					FacesUtils.resetManagedBean("PolicyServicingProducerBackingBean");
				}
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
		} catch (Exception e) {
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
		}
		return "SERVICINGPROD";
	}

	private boolean validateData() {
		
		boolean validData = true;
		
		if (getServProdEffDate() == null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("serv_prod_eff_date_require"));
			validData = false;
		}
		if (getServProdTermDate() == null) {
			try {
				setServProdTermDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		if (getServProdEffDate() != null && getServProdEffDate().before(policyCommission.getPolicyEffectiveDate())) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("effDate_noBefor_polEffDate"));
			validData = false;
		}
		if (getServProdEffDate() != null && getServProdTermDate().before(getServProdEffDate())) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("termDate_notBefore_effDate"));
			validData = false;
		}
		if (checkForOperlappingDate()) {
			validData = false;
		}
		
		if (validData && getDefaultServProdIndicator() && !defaultServAgentContainsHighestTermDate()) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("default_set_on_high_term_date_only"));
			validData = false;
		}
			
		return validData;
	}
	
	private boolean defaultServAgentContainsHighestTermDate() {
		
		List<PolicyCommissionServicingAgentsInfo> servicingAgentInfoList = buildServicingAgentList(policyCommission.getPolicyCommissionServicingAgentsInfo());
		if (servicingAgentInfoList != null && servicingAgentInfoList.size() > 0) {
			for (PolicyCommissionServicingAgentsInfo servicingAgentInfo : servicingAgentInfoList) {
				// For Add
				if ((operation != null && operation.equalsIgnoreCase(OPERATION_ADD))) {
					if (servProdTermDate.before(servicingAgentInfo.getServProdTermDate())) {
						return false;
					}
				} 
				// For Update
				else if ((operation != null && operation.equalsIgnoreCase(OPERATION_UPDATE))) {
					if (!(servicingAgentInfo.getServProdEffDate().equals(getPolicyCommissionServicingAgentsInfoSelectedObject().getServProdEffDate())
							&& servicingAgentInfo.getServProdTermDate().equals(getPolicyCommissionServicingAgentsInfoSelectedObject().getServProdTermDate()))) {
						if (servProdTermDate.before(servicingAgentInfo.getServProdTermDate())) {
							return false;
						}
					}
				}
			} // End For Loop
		}
		return true;
	}
	
	/** Build the list of all Servicing Agents having same Producer ID and Profile */
	public List<PolicyCommissionServicingAgentsInfo> buildServicingAgentList(List<PolicyCommissionServicingAgentsInfo> list) {
		List<PolicyCommissionServicingAgentsInfo> servicingAgentInfoList = new ArrayList<PolicyCommissionServicingAgentsInfo>();

		for (PolicyCommissionServicingAgentsInfo servicingAgentInfo : list) {
			if (servicingAgentInfo.getServicingAgentId().trim().equalsIgnoreCase(servicingAgentId.trim())
					&& servicingAgentInfo.getServicingAgentProfile().equalsIgnoreCase(servicingAgentProfile)) {
				servicingAgentInfoList.add(servicingAgentInfo);
			}
		}
		return servicingAgentInfoList;
	}
	
	private boolean processUpdate() {
		
		try {
			PolicyCommissionServicingAgentsInfo selectedObject = getPolicyCommissionServicingAgentsInfoSelectedObject();
			if (selectedObject != null) {
				ServiceParam param = buildServiceParam();
				if (getDefaultServProdIndicator()) {
					policyCommission.setServicingAgent(DAOUtils.getJustifiedString(servicingAgentId.trim(), 10));
					policyCommission.setServicingAgentProfile(servicingAgentProfile);
				}
				selectedObject.setServProdEffDate(getServProdEffDate());
				selectedObject.setServProdTermDate(getServProdTermDate());
				policyCommission.setLastChangeDate(new Date());
				policyCommission.setLastChangeOperator(((PPlusUserContext) getUserContext()).getUserId().toUpperCase());
				((PolicyServicingProducerService) getService("policyServicingProducerService")).update(param, policyCommission);
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return false;
		} catch (Exception e) {
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return false;
		}
		return true;
	}

	private boolean processMainAdd() {
		try {
			List<PolicyCommissionServicingAgentsInfo> servicingAgents = policyCommission.getPolicyCommissionServicingAgentsInfo();

			if (servicingAgents != null) {
				PolicyCommissionServicingAgentsInfo policyCommissionServicingAgentsInfo = (PolicyCommissionServicingAgentsInfo) getBean("policyCommissionServicingAgentsInfo");
				policyCommissionServicingAgentsInfo.setServicingAgentId(DAOUtils.getJustifiedString(servicingAgentId.trim(), 10));
				policyCommissionServicingAgentsInfo.setServicingAgentProfile(servicingAgentProfile);
				policyCommissionServicingAgentsInfo.setServProdEffDate(getServProdEffDate());
				policyCommissionServicingAgentsInfo.setServProdTermDate(getServProdTermDate());
				if (getDefaultServProdIndicator()) {
					policyCommissionServicingAgentsInfo.setDefaultServProd("Y");
					policyCommission.setServicingAgent(DAOUtils.getJustifiedString(servicingAgentId.trim(), 10));
					policyCommission.setServicingAgentProfile(servicingAgentProfile);
				}
				servicingAgents.add(policyCommissionServicingAgentsInfo);
			}
			ServiceParam param = buildServiceParam();
			policyCommission.setLastChangeDate(new Date());
			policyCommission.setLastChangeOperator(((PPlusUserContext) getUserContext()).getUserId().toUpperCase());
			
			((PolicyServicingProducerService) getService("policyServicingProducerService")).update(param, policyCommission);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return false;
		}
		return true;
	}
	
	private boolean checkForOperlappingDate() {
		boolean dateOperlapped = false;
		int count = 0;
		String rowIndex = parseSelectedTableRowIds(getPolicyCommissionServicingAgentsInfoSelectedRows());
		if (policyCommission.getPolicyCommissionServicingAgentsInfo() != null
				&& policyCommission.getPolicyCommissionServicingAgentsInfo().size() > 0) {
			for (PolicyCommissionServicingAgentsInfo servicingAgentInfo : policyCommission.getPolicyCommissionServicingAgentsInfo()) {
				if (servicingAgentInfo.getServicingAgentId().trim().equalsIgnoreCase(servicingAgentId.trim())
						&& servicingAgentInfo.getServicingAgentProfile().trim()
								.equalsIgnoreCase(servicingAgentProfile.trim())) {
					if (getServProdTermDate().after(servicingAgentInfo.getServProdEffDate())
							&& getServProdEffDate().before(servicingAgentInfo.getServProdTermDate())) {
						if (operation.equalsIgnoreCase(OPERATION_UPDATE) && !rowIndex.isEmpty()) {
							if (count != Integer.parseInt(rowIndex)) {
								dateOperlapped = true;
								FacesUtils.addErrorMessage(errorUtil.getMessage("date_overLap"));
								break;
							}

						}
						if (operation.equalsIgnoreCase(OPERATION_ADD)) {
							dateOperlapped = true;
							FacesUtils.addErrorMessage(errorUtil.getMessage("date_overLap"));
							break;
						}
					}
				}
				count++;
			}
		}
		return dateOperlapped;
	}
	
	/**
	 * Check whether the selected servicing producer is default servicing
	 * producer or not.
	 * 
	 * @return
	 */
	private boolean defaultServicingProducerSelected() {
		PolicyCommissionServicingAgentsInfo selectedServicingAgent = getPolicyCommissionServicingAgentsInfoSelectedObject();
		if (selectedServicingAgent.getServicingAgentId().trim().equalsIgnoreCase(policyCommission.getServicingAgent().trim())
				&& selectedServicingAgent.getServicingAgentProfile().trim().equalsIgnoreCase(policyCommission.getServicingAgentProfile().trim())) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("cannot_delete"));
			return true;
		}
		return false;
	}

	private boolean isUpdateAllowed() {
		return true;
	}

	/**
	 * fill the detail fields
	 * 
	 * @param obj
	 * @throws BusinessException 
	 * @throws DataAccessException 
	 */
	private void setDetailFields(PolicyCommissionServicingAgentsInfo obj) throws DataAccessException, BusinessException {

		if (obj == null) {
			return;
		}
		setServicingAgentId(obj.getServicingAgentId());
		setServicingAgentProfile(obj.getServicingAgentProfile());
		if (isTelemarketingProducerType())
			setServicingProducerName("");
	    else
			setServicingProducerName(policyCommission.getServicingAgent());
		setLastChgDate(policyCommission.getLastChangeDate());
		setLastChgOperator(policyCommission.getLastChangeOperator());
		setServProdEffDate(obj.getServProdEffDate());
		setServProdTermDate(obj.getServProdTermDate());
		if (obj.getDefaultServProd().equals("Y")) {
			setDefaultServProdIndicator(true);
			disableDefaultServProducer = "Y";
		} else {
			setDefaultServProdIndicator(false);
			disableDefaultServProducer = "N";
		}
	}

	/**
	 * redirect to Policy Servicing Produce page
	 * 
	 * @return
	 */
	public String addServicingProducer() {
		setOperation(OPERATION_ADD);
		setPolicyCommissionServicingAgentsInfoSelectedRows("");
		setAcrHindexModelSelectedRows("");
		setServicingAgentId(null);
		setServicingAgentProfile(null);
		setServicingProducerName(null);
		setServProdEffDate(null);
		setServProdTermDate(null);
		setLastChgDate(null);
		setLastChgOperator(null);
		setFieldChangeInd(false);
		setDisplayHierarchyBtnMode("DISABLE");
		setPrintEntireHierarchyBtnMode("DISABLE");

		return "SERVICINGPROD";
	}
	
	/**
	 * Respond to a click on the <em>Verify Producer</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String verifyProducerOnBtnClick() {

		verifyProducer(true);

		return "SERVICINGPROD";
	}
	
	/**
	 * @return <code>true</code> if Producer Type of the first Writing Producer
	 *         is Telemarketing, otherwise <code>false</code>.
	 * @throws BusinessException 
	 * @throws DataAccessException 
	 */
	private boolean isTelemarketingProducerType() throws DataAccessException, BusinessException {
		
		if (policyCommission.getPolicyCommissionOriginalLevel1Info() != null && policyCommission.getPolicyCommissionOriginalLevel1Info().size() > 0) {
			AprModel aprModel = (AprModel) getBean("aprModel");
			aprModel.setCompanyCode(policyCommission.getCompanyCode());
			aprModel.setAgentId(DAOUtils.getJustifiedString(policyCommission.getPolicyCommissionOriginalLevel1Info().get(0).getOriginalLevel1AgentId().trim(), 10));
			aprModel = ((PolicyServicingProducerService) getService("policyServicingProducerService")).inquireAPRByCompanyCodeAgentId(aprModel, getUserContext());
			
			if (aprModel != null && aprModel.getAgentType() != null && aprModel.getAgentType().equals("T")) {
				return true;
			}
		}
		
		return false;
	}

	private void verifyProducer(boolean isbuttonClicked) {
		
		try {
			if (isTelemarketingProducerType()) {
				if (isbuttonClicked) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("telemarketing_dist_channel"));
				}
				return;
			}
			
			AprModel aprModel = (AprModel) getBean("aprModel");
			aprModel.setCompanyCode(policyCommission.getCompanyCode());
			aprModel.setAgentId(servicingAgentId);
			setServicingProducerName("");
			aprModel = ((PolicyServicingProducerService) getService("policyServicingProducerService")).inquireAPRByCompanyCodeAgentId(aprModel, getUserContext());
			if (aprModel == null) {
				FacesUtils.addErrorMessage("policyCommissionServicingAgent", errorUtil.getMessage("no_prod", servicingAgentId.toUpperCase() ));
			} else if (!((aprModel.getEffectiveDte().before(new Date()) || aprModel.getEffectiveDte().equals(new Date())) && (aprModel.getTerminationDte()
					.after(new Date())))) {
				FacesUtils.addErrorMessage("policyCommissionServicingAgent", errorUtil.getMessage("no_prod", servicingAgentId.toUpperCase()));
			} else {
				MprModel mprModel = fetchMPRByMasterCompanyCodeAgentId(aprModel);
				if (mprModel != null) {
					if (mprModel.getPayNameCode().equalsIgnoreCase("I")) {
						setServicingProducerName(mprModel.getFirstName() + " " + mprModel.getLastName());
					} else if (mprModel.getPayNameCode().equalsIgnoreCase("C") || mprModel.getPayNameCode().equalsIgnoreCase("N")) {
						setServicingProducerName(mprModel.getCorporateName());
					}
				}
			}
			
			if (servicingAgentId != null && servicingAgentProfile.trim().length() != 0) {
				AcrModel acrModel = (AcrModel) getBean("acrModel");
				acrModel.setCompanyCode(getUserContext().getCompanyCode());
				acrModel.setAgentId(DAOUtils.getJustifiedString(servicingAgentId.trim().toUpperCase(), 10));
				acrModel.setAgentProfile(servicingAgentProfile.toUpperCase());
				List<AcrModel> acrRecords = new ArrayList<AcrModel>();
				acrRecords = ((PolicyServicingProducerService) getService("policyServicingProducerService")).selectListFromACR(acrModel, getUserContext());
				if (acrRecords.size() == 0) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_acr", servicingAgentId.toUpperCase() + "-" + servicingAgentProfile.toUpperCase()));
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
						FacesUtils.addErrorMessage(errorUtil.getMessage("no_acr", servicingAgentId.toUpperCase() + "-" + servicingAgentProfile.toUpperCase()));
				}
				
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
		
	}
	
	private MprModel fetchMPRByMasterCompanyCodeAgentId(AprModel aprModel) throws DataAccessException, BusinessException {
		MprModel mprModel = (MprModel) getBean("mprModel");
		if (aprModel != null) {
			mprModel.setMstrCompanyCode(aprModel.getMstrCompanyCode());
			mprModel.setMstrAgentId(aprModel.getMstrAgentId());
			mprModel = ((PolicyServicingProducerService) getService("policyServicingProducerService")).inquireMPRByMasterCompanyCodeAgentId(mprModel, getUserContext());
		}
		return mprModel;
	}
	
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("PolicyServicingProducerBackingBean");
		return "SERVICINGPROD";
	}
	
	public String submitModalDialog() throws BusinessObjectException {
		if(getHierarchyIndexDisplayMode().equalsIgnoreCase("Y")) {
			setHierarchyIndexDisplayMode("");
			// Add only those components which needs to be rerendered on submitting the ID Change Modal Dialog.
			setComponentsToRerender(":mainform:hiddenPanelGroup"); 
			return "SERVICINGPROD";
		}
		
		if (isRealtimeValidationWarningMessageDialogVisible) {
			isRealtimeValidationWarningMessageDialogVisible = false;
		}
		if (isValidationWarningMessageDialogVisible) {
			isValidationWarningMessageDialogVisible = false;
		}
		continueSubmit = "Y";
		return "SERVICINGPROD";

	}
	
	public String cancelModalDialog() {
		if (isRealtimeValidationWarningMessageDialogVisible) {
			isRealtimeValidationWarningMessageDialogVisible = false;
		}
		if (isValidationWarningMessageDialogVisible) {
			isValidationWarningMessageDialogVisible = false;
		}
		
		setHierarchyIndexDisplayMode("");
		setHierarchyDate(null);
		return "SERVICINGPROD";
	}
	
	public void setServicingProducerAsDefaultHavingHighestTermDate() {
		Date date = null;
		List<Date> termDateList = new ArrayList<Date>();
		for (PolicyCommissionServicingAgentsInfo servicingAgentInfo : policyCommission.getPolicyCommissionServicingAgentsInfo()) {
			if (servicingAgentInfo.getServicingAgentId().equals(policyCommission.getServicingAgent())
					&& servicingAgentInfo.getServicingAgentProfile().equals(policyCommission.getServicingAgentProfile())) {
				termDateList.add(servicingAgentInfo.getServProdTermDate());
			}
		}
		if (termDateList.size() > 0) {
			date = termDateList.get(termDateList.size() - 1);
			for (PolicyCommissionServicingAgentsInfo servicingAgentInfo : policyCommission.getPolicyCommissionServicingAgentsInfo()) {
				if (servicingAgentInfo.getServicingAgentId().equals(policyCommission.getServicingAgent())
						&& servicingAgentInfo.getServicingAgentProfile().equals(policyCommission.getServicingAgentProfile())
						&& servicingAgentInfo.getServProdTermDate().equals(date)) {
					try {
						servicingAgentInfo.setDefaultServProd("Y");
						
					} catch (BusinessException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessages(e);
					}
				}
			}
		}
	}

	private void populateAgreementIndexListBox(PolicyCommissionServicingAgentsInfo obj) {
		AcrHindexModel model = null;
		try {
			model = (AcrHindexModel) getBean("acrHindexModel");
			model.init(getUserContext());
			model.setCompanyCode(getUserContext().getCompanyCode());
			model.setAgentId(obj.getServicingAgentId());
			model.setAgentProfile(obj.getServicingAgentProfile());
			model.setRecordType("CX");

			try {
				acrHindexModel = ((PolicyServicingProducerService) getService("policyServicingProducerService"))
						.getAgreementListByAgentIdProfile(model, getUserContext());
			} catch (DataAccessException e) {
				if (e.getCause() instanceof SQLException) {
					String sqlState = ((SQLException) e.getCause()).getSQLState();
					FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				} else {
					e.printStackTrace();
					FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
				}
			}

		} catch (BusinessException e) {
			e.printStackTrace();
			String errorCode = ((BusinessMessage) (e.getMessages().get(0))).getCode();
			if (errorCode == null || !errorCode.equalsIgnoreCase("C050"))
				FacesUtils.addErrorMessages(e);
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage("Error ocurred while processing: " + e.getMessage());
		}
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void acrHindexModelSelectedRowChanged(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		setOperation("UPDATE");
		if (getAcrHindexModelSelectedObject() != null) {
			changeButtonsMode();
		}
		if (event.getNewValue() != null && event.getNewValue().equals("")) {
			setAcrHindexModelSelectedRows(String.valueOf(event.getOldValue()));
		}
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, "SERVICINGPROD");

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	private void changeButtonsMode() {
		AcrHindexModel model = getAcrHindexModelSelectedObject();
		if (model != null) {
			if (model.getHierarchyLevel().intValue() == 1
					|| ((model.getEffectiveDte() != null && model.getEffectiveDte().after(new Date()))
							|| (model.getTerminationDte() != null && model.getTerminationDte().before(new Date())))) {

				setPrintEntireHierarchyBtnMode("DISABLE");
			} else {
				setPrintEntireHierarchyBtnMode("ENABLE");
			}

			if (model.getSuperiorAgentId() != null && model.getSuperiorAgentId().startsWith("*")) {
				setDisplayHierarchyBtnMode("DISABLE");
			} else {
				setDisplayHierarchyBtnMode("ENABLE");
			}
		} else {
			setDisplayHierarchyBtnMode("DISABLE");
			setPrintEntireHierarchyBtnMode("DISABLE");
		}
	}
	
	/**
	 * Respond to a click on the <em>Display Hierarchy</em> button by navigating
	 * to the Hierarchy Management page, and passing current Producer Id and
	 * Profile selection.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	public String displayHierarchy() {
		if (getPolicyCommissionServicingAgentsInfoSelectedObject() == null || getAcrHindexModelSelectedObject() == null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_row_sel"));
			return "failure";
		}
		setHierarchyIndexDisplayMode("Y");
		try {
			fetchHierarchyInfo();
		} catch (ServiceManagerException e) {
			setHierarchyIndexDisplayMode("");
			FacesUtils.addErrorMessage(e.getMessage());
		} catch (BusinessException e) {
			setHierarchyIndexDisplayMode("");
			FacesUtils.addErrorMessages(e);
		}
		return "success";
	}
	
	/**
	 * Method to fetch the Hierarchy of selected agent
	 * 
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 */
	private void fetchHierarchyInfo() throws ServiceManagerException,
			BusinessException {
		if (getPolicyCommissionServicingAgentsInfoSelectedObject() == null) {
			FacesUtils.addErrorMessage("no_row_sel");
		} else {
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());			
			commissionHierarchyIndex = (CommissionHierarchyIndex) getBean("commissionHierarchyIndex");
			commissionHierarchyIndex.init(getUserContext());
			
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils
					.getJustifiedString(
							getPolicyCommissionServicingAgentsInfoSelectedObject().getServicingAgentId().trim(), 10)
					.toUpperCase());
			inquiryRequest
					.setAgentProfile(getPolicyCommissionServicingAgentsInfoSelectedObject().getServicingAgentProfile());
			inquiryRequest.setPplusDateKey(getAcrHindexModelSelectedObject().getTerminationDte());
			inquiryRequest.setPplusTermDate(getAcrHindexModelSelectedObject().getTerminationDte());
			
			if (getHierarchyDate() == null) {
				setHierarchyDate(new Date());
			}
				
			inquiryRequest.setStartDate(getHierarchyDate());
			inquiryRequest.setEffectiveDate(getHierarchyDate());
			
			FacesContext context = FacesContext.getCurrentInstance();
			UIComponent modalDialogForm = null;

			modalDialogForm = context.getViewRoot().findComponent("hierarchyIndexModalDialogModalDialogForm");
			if (modalDialogForm != null)
				modalDialogForm.getChildren().clear();
			
			commissionHierarchyIndex = (CommissionHierarchyIndex) ((PolicyServicingProducerService) getService(
					"policyServicingProducerService")).inquireHierarchyIndex(buildServiceParam(), inquiryRequest);
		}
	}

	@Override
	public CustomHtmlDataTable getCommissionHierarchyIndexCommHierIndexTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("hierarchyIndexModalDialogForm:CommissionHierarchyIndexCommHierIndex"); 
	}
	
	/**
	 * Returns the data model for the commissionHierarchyIndexCommHierIndex
	 * table.
	 * 
	 * @return the data model for the commissionHierarchyIndexCommHierIndex
	 *         table.
	 */
	public List getCommissionHierarchyIndexCommHierIndexTableModel() {	
		// Build a new list so sorting doesn't affect business object.
		commissionHierarchyIndexCommHierIndexTableModel = new ArrayList();
		if (getCommissionHierarchyIndex() != null) { 
			List valuesBO = getCommissionHierarchyIndex().getCommissionHierarchyIndexCommHierIndex();
			if (valuesBO != null)
				for (int i = 0; i < valuesBO.size(); i++) {
					commissionHierarchyIndexCommHierIndexTableModel.add(valuesBO.get(i));
				}
		}
		// Sort list
		commissionHierarchyIndexCommHierIndexSorter.sort(commissionHierarchyIndexCommHierIndexTableModel);
		return commissionHierarchyIndexCommHierIndexTableModel;
	}
	
	/**
	 * Invoked when Print Entire Hierarchy button is pressed.
	 */
	public void processPrintEntireHierarchy() {
		
		setPrintEntireHierarchyBtnMode("SHOW_POPUP");
		List<AcrHindexModel> selectedACR = new ArrayList<AcrHindexModel>();
		
		if (getAcrHindexModelSelectedObject() != null) {
			getAcrHindexModelSelectedObject().setCompanyCode(getUserContext().getCompanyCode());
			getAcrHindexModelSelectedObject().setAgentId(DAOUtils
					.getJustifiedString(getPolicyCommissionServicingAgentsInfoSelectedObject().getServicingAgentId().trim(), 10)
					.toUpperCase());
			getAcrHindexModelSelectedObject().setAgentProfile(getPolicyCommissionServicingAgentsInfoSelectedObject().getServicingAgentProfile());
			selectedACR.add(getAcrHindexModelSelectedObject());
		}
		
		// Put report input parameters in user context, for the report generator
		// to access.
		PPlusUserContext userContext = (PPlusUserContext) getUserContext();

		// Build report input parameters.
		HashMap<String, Object> parameterMap = new HashMap<String, Object>();
		parameterMap.put(REPORT_SELECTED_ACRS, selectedACR);
		parameterMap.put(REPORT_EFF_DATE, new Date()); // Set current date

		userContext.setUserData(parameterMap);
		
	}
	
	/**
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	public void hierachySearch() throws BusinessObjectException {
		try {
			if (validateHierachySearch()) {
				fetchHierarchyInfo();
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
			saveMessages();

		}
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Method to validate the Hierarchy Search Parameters
	 * 
	 * @return flag to indicate that parameters are valid or not
	 */
	private boolean validateHierachySearch() {
		boolean isCorrectFlag = true;
		if (getHierarchyDate() == null) {
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("status", errorUtil.getMessage("noHierarcyDate_error"));
		}
		return isCorrectFlag;
	}
	
}
