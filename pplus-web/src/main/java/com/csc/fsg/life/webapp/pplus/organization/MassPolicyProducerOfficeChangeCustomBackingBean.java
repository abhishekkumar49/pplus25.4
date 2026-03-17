package com.csc.fsg.life.webapp.pplus.organization;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.Dtrxs2Model;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PcrPcrs3PolhierModel;
import com.csc.fsg.life.pplus.arch.bo.PprModel;
import com.csc.fsg.life.pplus.arch.bo.TeamsModel;
import com.csc.fsg.life.pplus.arch.service.MassPolicyProducerOfficeChangeService;
import com.csc.fsg.life.pplus.arch.service.OfficeService;
import com.csc.fsg.life.pplus.arch.service.PolicyProducerChangeService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.arch.service.TeamsService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.office.bo.AgencyCB;
import com.csc.fsg.life.pplus.producer.bo.AgentName;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.MassPolicyProducerOfficeChange;
import com.csc.fsg.life.pplus.producer.bo.MassPolicyProducerOfficeChangeAgentMassChgPolicyData;
import com.csc.fsg.life.pplus.producer.copyobject.MassPolicyProducerOfficeChangeAgentMassChgPolicyDataCopyObject;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1271, PPLUSDEV-8068, ENH0789, PPLUS-75 */
/**
 * Basic backing bean for the MassPolicyProducerOfficeChange event.
 */
public class MassPolicyProducerOfficeChangeCustomBackingBean extends MassPolicyProducerOfficeChangeBackingBean {
	private FacesErrorUtil errorUtil = null;
	
	private Object pendingEventTrxObject;
	private Map<String, String> servicingAgentMap = new HashMap<String, String>();
	private Map<String, String> servicingAgencyMap = new HashMap<String, String>();
	List<PcrPcrs3PolhierModel> finalList = new ArrayList<PcrPcrs3PolhierModel>();

	public Object getPendingEventTrxObject() {
		return pendingEventTrxObject;
	}

	public void setPendingEventTrxObject(Object trxObj) {
		pendingEventTrxObject = trxObj;
	}

	private Object errorEventTrxObject;

	public Object getErrorEventTrxObject() {
		return errorEventTrxObject;
	}

	public void setErrorEventTrxObject(Object trxObj) {
		errorEventTrxObject = trxObj;
	}

	public MassPolicyProducerOfficeChangeCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.organization.MassPolicyProducerOfficeChangeCustom");
	}

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 *             If there is an exception during initialization.
	 */
	public void init() throws BusinessException {
		if (isInitialized())
			return;

		/**
		 * To avoid rendering of unwanted Summary Bar, clear context
		 */
		((PPlusUserContext) getUserContext()).clearContext();
		super.init();

		initMassPolicyProducerOfficeChangeBO();
		massChangeAction = "HRPROD";
		
		if (operation == null)
			setOperation("ADD");
		
		if (((PPlusUserContext) getUserContext()).isMassPolicyProducerOfficeFromPending_ErrorEvent()) {
			if ((getPendingEventTrxObject() instanceof MassPolicyProducerOfficeChange)
					|| (getErrorEventTrxObject() instanceof MassPolicyProducerOfficeChange)) {
				
				if (getErrorEventTrxObject() != null)
					massPolicyProducerOfficeChange = (MassPolicyProducerOfficeChange) getErrorEventTrxObject();
				else
					massPolicyProducerOfficeChange = (MassPolicyProducerOfficeChange) getPendingEventTrxObject();
				
				initPageOnNavigationFromPendingOrErrorEvents();
			}
		}
	}

	private void initMassPolicyProducerOfficeChangeBO() throws CopyObjectException, BusinessObjectException {
		massPolicyProducerOfficeChange = (MassPolicyProducerOfficeChange) getBean("massPolicyProducerOfficeChange");
		massPolicyProducerOfficeChange.init(getUserContext());
		massPolicyProducerOfficeChange.setCompanyCode(getUserContext().getCompanyCode());
	}
	
	private void initPageOnNavigationFromPendingOrErrorEvents() throws BusinessException {
		
		String newAgentId = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentId();
		String oldAgentId = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId();
		String newAgentProfile = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentProfile();
		String oldAgentProfile = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentProfile();
		String oldServAgentId = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldServicingAgent();
		String newServAgentId = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewServicingAgent();
		String oldTeamId = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldTeamId();
		String newTeamId = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewTeamId();

		if (oldServAgentId != null && newServAgentId != null && !oldServAgentId.equals("") && !newServAgentId.equals("")) {
			setServicingAgentData(false);
			massChangeAction = "SRPROD";
		} else if (newAgentId != null && !newAgentId.equals("") && oldAgentId != null && !oldAgentId.equals("") && newAgentProfile != null 
				&& !newAgentProfile.equals("") && oldAgentProfile != null && !oldAgentProfile.equals("")) {
			massChangeAction = "HRPROD";
			currentProducerHierLevel = getHierarchyLevel(null, oldAgentId, oldAgentProfile);
		} else if(oldTeamId != null && newTeamId != null && !oldTeamId.equals("") && !newTeamId.equals("")){
			massChangeAction = "TEAMID";
			setCurrentTeamID(oldTeamId);
			setNewTeamID(newTeamId);
			setOperation("UPDATE_ERROR_PENDING");
		}
		else
			massChangeAction = "SROFFC";

		if (massChangeAction == "TEAMID")
			setOperation("UPDATE_ERROR_PENDING");
		else
			setOperation("UPDATE");
		
		 if (massPolicyProducerOfficeChange.getReversalCode().equalsIgnoreCase("R")) 
			 setReverse(true); 
		 else
			 setReverse(false);
		
		if (!reverse)
			updatePolicyInformation();
		else
			policySelected = "NA";
	}
	
	private void updatePolicyInformation() throws BusinessException {
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
				.getPolicySelectionInd().equalsIgnoreCase("S"))
			policySelected = "Y";
		else if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
				.getPolicySelectionInd().equalsIgnoreCase("A"))
			policySelected = "A";
		else
			policySelected = "N";
		
		Map<String, String> policyHierReplaceHierMap = null;
		if (massPolicyProducerOfficeChange .getMassPolicyProducerOfficeChangeAgentMassChgPolicyData().size() > 0) {
			fetchPolicyData();
			searchClicked = "Y";
			if (massChangeAction.equals("HRPROD")) {
				policyHierReplaceHierMap = new HashMap<String, String>();
				for (MassPolicyProducerOfficeChangeAgentMassChgPolicyData polData : massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeAgentMassChgPolicyData()) {
					String polHierData = buildPolicyHierarchyDataString(polData, null);
					policyHierReplaceHierMap.put(polHierData, polData.getRepHierInd());
				}
			}
			
		}
		
		selectedRecordCount = 0l;
		selectedReplaceHierarchyCount = 0l;
		if (pcrPcrs3PolhierModel != null && pcrPcrs3PolhierModel.size() > 0) {
			Iterator<PcrPcrs3PolhierModel> iterPcrPcrs3PolhierModel = pcrPcrs3PolhierModel.iterator();
			
			while (iterPcrPcrs3PolhierModel.hasNext()) {
				PcrPcrs3PolhierModel model = iterPcrPcrs3PolhierModel.next();
				if (massChangeAction.equals("HRPROD")) {
					String polHierData = buildPolicyHierarchyDataString(null, model);
					if (policyHierReplaceHierMap != null && policyHierReplaceHierMap.get(polHierData) != null) {
						model.setPolicySelected(true);
						selectedRecordCount = selectedRecordCount + 1;
						if (policyHierReplaceHierMap.get(polHierData).equals("Y")) {
							model.setReplaceHierarchy(true);
							selectedReplaceHierarchyCount = selectedReplaceHierarchyCount + 1;
						}
					} else {
						iterPcrPcrs3PolhierModel.remove();
					}
				} else {
					model.setPolicySelected(true);
					selectedRecordCount = selectedRecordCount + 1;
					if (massChangeAction.equals("TEAMID")) {
						policyHierReplaceHierMap = new HashMap<String, String>();
						for (MassPolicyProducerOfficeChangeAgentMassChgPolicyData polData : massPolicyProducerOfficeChange
								.getMassPolicyProducerOfficeChangeAgentMassChgPolicyData()) {
							policyHierReplaceHierMap.put(polData.getCpmPolicyNum(), polData.getRepHierInd());
						}
						Iterator<String> envItt = policyHierReplaceHierMap.keySet().iterator();
						while (envItt.hasNext()) {
							String key = envItt.next();
							if (key.equalsIgnoreCase(model.getPolicyNumber())) {
								String value = policyHierReplaceHierMap.get(key);
								if (value.equalsIgnoreCase("Y"))
									model.setReplaceHierarchy(true);
							}
						}
					}
				}
			}
			totalRecordCount = Integer.valueOf(pcrPcrs3PolhierModel.size()).longValue();
			setSelectAll(true);
			if (selectedReplaceHierarchyCount == totalRecordCount)
				setReplaceAll(true);
		} else
			totalRecordCount = 0l;
	}
	
	private String buildPolicyHierarchyDataString(MassPolicyProducerOfficeChangeAgentMassChgPolicyData policyData,
			PcrPcrs3PolhierModel model) {
		StringBuffer sb = new StringBuffer();
		
		if (policyData != null) {
			if (policyData.getCpmPolicyNum() != null) {
				sb.append(policyData.getCpmPolicyNum().trim());
			}
			if (policyData.getLevel1AgentId() != null) {
				sb.append(policyData.getLevel1AgentId().trim());
			}
			if (policyData.getLevel1AgentPro() != null) {
				sb.append(policyData.getLevel1AgentPro().trim());
			}
			if (policyData.getProducerGrpCode() != null) {
				sb.append(policyData.getProducerGrpCode().trim());
			}
			if (policyData.getAgentId() != null) {
				sb.append(policyData.getAgentId().trim());
			}
			if (policyData.getAgentProfile() != null) {
				sb.append(policyData.getAgentProfile().trim());
			}
			if (policyData.getHierarchyLevel() != null) {
				sb.append(policyData.getHierarchyLevel().trim());
			}
		} else if (model != null) {
			if (model.getPolicyNumber() != null) {
				sb.append(model.getPolicyNumber().trim());
			}
			if (model.getLevel1AgentId() != null) {
				sb.append(model.getLevel1AgentId().trim());
			}
			if (model.getLevel1AgentPro() != null) {
				sb.append(model.getLevel1AgentPro().trim());
			}
			if (model.getProducerGrpCode() != null) {
				sb.append(model.getProducerGrpCode().trim());
			}
			if (model.getAgentId() != null) {
				sb.append(model.getAgentId().trim());
			}
			if (model.getAgentProfile() != null) {
				sb.append(model.getAgentProfile().trim());
			}
			if (model.getHierarchyLevel() != null) {
				sb.append(model.getHierarchyLevel().trim());
			}
		}
		
		return sb.toString();
	}
	
	public String verify_1() {
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		ServiceParam param = buildServiceParam();
		setOldAgentName("");
		setNewAgentName("");
		setOldServicingAgencyName("");
		setNewServicingAgencyName("");
		
		if (validateMainSelectionCriteria(false, true).equalsIgnoreCase("fail"))
			return "fail";
		
		if (massChangeAction.equalsIgnoreCase("HRPROD")) {
			String newAgentId = massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentId();
			String oldAgentId = massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId();
			String newAgentProfile = massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentProfile();
			String oldAgentProfile = massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentProfile();
			
			AgentName agtName = null;
			try {
				inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
				// Inquire for NewAgentName
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(newAgentId, 10));
				inquiryRequest.setAgentProfile(newAgentProfile);
				agtName = (AgentName) ((PolicyProducerChangeService) getService("policyProducerChangeService")).inquireAgentName(param, inquiryRequest);
				setNewAgentName(buildAgentDisplayName(agtName));
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
				saveMessages();
			} catch (Exception e) {
				e.printStackTrace();
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
				saveMessages();
			}
			// Inquire for OldAgentName
			try {
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(oldAgentId, 10));
				inquiryRequest.setAgentProfile(oldAgentProfile);
				agtName = (AgentName) ((PolicyProducerChangeService) getService("policyProducerChangeService"))
						.inquireAgentName(param, inquiryRequest);
				setOldAgentName(buildAgentDisplayName(agtName));
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
				saveMessages();
			} catch (Exception e) {
				e.printStackTrace();
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
				saveMessages();
			}
		} else if (massChangeAction.equalsIgnoreCase("SRPROD")) {
			String oldServicingAgentId = massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId();
			String oldServicingAgentProfile = massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentProfile();
			String newServicingAgentId = massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentId();
			String newServicingAgentProfile = massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentProfile();

			verifyOldServicingAgent(oldServicingAgentId, oldServicingAgentProfile);
			verifyNewServicingAgent(newServicingAgentId, newServicingAgentProfile);
		}

		else if (massChangeAction.equalsIgnoreCase("SROFFC")) {
			String oldServicingAgency = massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getOldServicingAgency();
			String newServicingAgency = massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getNewServicingAgency();

			verifyOldServicingAgency(oldServicingAgency);
			verifyNewServicingAgency(newServicingAgency);

		}
		else if (massChangeAction.equalsIgnoreCase("TEAMID")) {
			String oldTeamId = getCurrentTeamID();
			String newTeamId = getNewTeamID();
			TeamsModel teamModel = (TeamsModel) getBean("teamsModel");
			teamModel.setCompanyCode(getUserContext().getCompanyCode());
			if (getCurrentTeamID() != null || !getCurrentTeamID().equalsIgnoreCase("")) {
				teamModel.setTeamID(DAOUtils.getJustifiedString(oldTeamId.trim().toUpperCase(), 10));
				TeamsService agentService = (TeamsService) getService("teamsService");
				List<TeamsModel> teamName;
				try {
					teamName = agentService.getTeamsData(getUserContext(), teamModel);
					if (teamName.size() > 0) {
						setCurrentTeamName(teamName.get(0).getTeamName());
					} else
						setCurrentTeamName("");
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
			if (getNewTeamID() != null || !getNewTeamID().equalsIgnoreCase("")) {
				teamModel.setTeamID(DAOUtils.getJustifiedString(newTeamId.trim().toUpperCase(), 10));
				TeamsService agentService = (TeamsService) getService("teamsService");
				List<TeamsModel> teamName;
				try {
					teamName = agentService.getTeamsData(getUserContext(), teamModel);
					if (teamName.size() > 0) {
						setNewTeamName(teamName.get(0).getTeamName());
					} else
						setNewTeamName("");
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

		}
		return "success";
	}

	private void verifyOldServicingAgent(String oldServicingAgentId, String oldServicingAgentProfile) {

		if (oldServicingAgentId.trim().equals("")) {
			// setOldServicingAgentName("");
			setOldAgentName("");
			oldServicingAgentExist = null;
			servicingAgentMap.put("O", null);
		} else {
			boolean isServicingAgentSet = false;
			if (servicingAgentMap.get("O") != null) {
				String servAgentIdAndName = servicingAgentMap.get("O");
				String servAgentArr[] = servAgentIdAndName.split(":");
				if (servAgentArr[0].equalsIgnoreCase(oldServicingAgentId.trim())) {
					isServicingAgentSet = true;
					
					if (servAgentArr.length == 2)
					//setOldServicingAgentName(servAgentArr[1]); 
					setOldAgentName(servAgentArr[1]);
					else
					//setOldServicingAgentName("");
					setOldAgentName("");
					
				}
			}

			if (!isServicingAgentSet) {
				String agentName = "";
				AgentPersonal agtPrsnl = inquireAgent(oldServicingAgentId.trim().toUpperCase(),
						oldServicingAgentProfile);
				if (agtPrsnl != null) {
					oldServicingAgentExist = "Y";
					if (agtPrsnl.getCorporateName() != null && agtPrsnl.getCorporateName().trim().length() > 0)
						agentName = agtPrsnl.getCorporateName();
					else
						agentName = agtPrsnl.getFirstName() + " " + agtPrsnl.getLastName();
				} else {
					oldServicingAgentExist = "N";
				}
				servicingAgentMap.put("O", oldServicingAgentId.trim() + ":" + agentName);
				// setOldServicingAgentName(agentName);
				setOldAgentName(agentName);
				submitOperation = null;
			}
		}
	}

	private void verifyNewServicingAgent(String newServicingAgentId, String newServicingAgentProfile) {
		if (newServicingAgentId.trim().equals("")) {
			// setNewServicingAgentName("");
			setNewAgentName("");
			newServicingAgentExist = null;
			servicingAgentMap.put("N", null);
		} else {
			boolean isServicingAgentSet = false;
			if (servicingAgentMap.get("N") != null) {
				String servAgentIdAndName = servicingAgentMap.get("N");
				String servAgentArr[] = servAgentIdAndName.split(":");
				if (servAgentArr[0].equalsIgnoreCase(newServicingAgentId.trim())) {
					isServicingAgentSet = true;
					
					 if (servAgentArr.length == 2)
					 //setNewServicingAgentName(servAgentArr[1]);
					 setNewAgentName(servAgentArr[1]);
					 else
					 //setNewServicingAgentName("");
					 setNewAgentName("");
					 
				}
			}

			if (!isServicingAgentSet) {
				String agentName = "";
				AgentPersonal agtPrsnl = inquireAgent(newServicingAgentId.trim().toUpperCase(),
						newServicingAgentProfile);
				if (agtPrsnl != null) {
					newServicingAgentExist = "Y";
					if (agtPrsnl.getCorporateName() != null && agtPrsnl.getCorporateName().trim().length() > 0)
						agentName = agtPrsnl.getCorporateName();
					else
						agentName = agtPrsnl.getFirstName() + " " + agtPrsnl.getLastName();
				} else {
					newServicingAgentExist = "N";
				}
				servicingAgentMap.put("N", newServicingAgentId.trim() + ":" + agentName);
				// setNewServicingAgentName(agentName);
				setNewAgentName(agentName);
				submitOperation = null;
			}
		}
	}

	private AgentPersonal inquireAgent(String agentId, String agentProfile) {
		ProducerTemplateAddInitService agentService = (ProducerTemplateAddInitService) getService(
				"producerTemplateAddInitService");
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
			inquiryRequest.setAgentProfile(agentProfile);
			return (AgentPersonal) agentService.inquireAgent(buildServiceParam(), inquiryRequest);
		} catch (ServiceManagerException e) {
			e.printStackTrace();
		} catch (BusinessException e) {
			e.printStackTrace();
		}
		return null;
	}

	private void verifyOldServicingAgency(String oldServicingAgencyId) {

		if (oldServicingAgencyId.trim().equals("")) {
			setOldServicingAgencyName("");
			oldServicingAgencyExist = null;
			servicingAgencyMap.put("O", null);
		} else {
			boolean isServicingAgencySet = false;
			if (servicingAgencyMap.get("O") != null) {
				String servAgencyIdAndName = servicingAgencyMap.get("O");
				String servAgencyArr[] = servAgencyIdAndName.split(":");
				if (servAgencyArr[0].equalsIgnoreCase(oldServicingAgencyId.trim())) {
					isServicingAgencySet = true;
					if (servAgencyArr.length == 2)
						setOldServicingAgencyName(servAgencyArr[1]);
					else
						setOldServicingAgencyName("");
				}
			}

			if (!isServicingAgencySet) {
				String agencyName = "";
				AgencyCB agency = inquireAgency(oldServicingAgencyId.trim().toUpperCase());
				if (agency != null) {
					oldServicingAgencyExist = "Y";
					agencyName = agency.getAgencyName();
				} else {
					oldServicingAgencyExist = "N";
				}
				servicingAgencyMap.put("O", oldServicingAgencyId.trim() + ":" + agencyName);
				setOldServicingAgencyName(agencyName);
				submitOperation = null;
			}
		}
	}

	private void verifyNewServicingAgency(String newServicingAgencyId) {
		if (newServicingAgencyId.trim().equals("")) {
			setNewServicingAgencyName("");
			newServicingAgencyId = null;
			servicingAgencyMap.put("N", null);
		} else {
			boolean isServicingAgencySet = false;
			if (servicingAgencyMap.get("N") != null) {
				String servAgencyIdAndName = servicingAgencyMap.get("N");
				String servAgencyArr[] = servAgencyIdAndName.split(":");
				if (servAgencyArr[0].equalsIgnoreCase(newServicingAgencyId.trim())) {
					isServicingAgencySet = true;
					if (servAgencyArr.length == 2)
						setNewServicingAgencyName(servAgencyArr[1]);
					else
						setNewServicingAgencyName("");
				}
			}

			if (!isServicingAgencySet) {
				String agencyName = "";
				AgencyCB agency = inquireAgency(newServicingAgencyId.trim().toUpperCase());
				if (agency != null) {
					newServicingAgencyExist = "Y";
					agencyName = agency.getAgencyName();
				} else {
					newServicingAgencyExist = "N";
				}
				servicingAgencyMap.put("N", newServicingAgencyId.trim() + ":" + agencyName);
				setNewServicingAgencyName(agencyName);
				submitOperation = null;
			}
		}
	}

	private AgencyCB inquireAgency(String agencyId) {
		ProducerTemplateAddInitService agentService = (ProducerTemplateAddInitService) getService(
				"producerTemplateAddInitService");
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgencyId(DAOUtils.getJustifiedString(agencyId, 6));
			return (AgencyCB) ((OfficeService) getService("officeService")).inquire(buildServiceParam(),
					inquiryRequest);
		} catch (ServiceManagerException e) {
			e.printStackTrace();
		} catch (BusinessException e) {
			e.printStackTrace();
		}
		return null;
	}

	// this is action for 'verify' button click, in Selection Criteria Area
	public String verify_2() {
		AgentName agtName;
		String agentId = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
				.getAgentId();
		String agentProfile = massPolicyProducerOfficeChange
				.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentProfile();
		String servicingAgent = massPolicyProducerOfficeChange
				.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgent();
		String servicingAgentProfile = massPolicyProducerOfficeChange
				.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgentProfile();
		String servicingAgency = massPolicyProducerOfficeChange
				.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgency();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		ServiceParam param = buildServiceParam();
		setAgentName("");
		setServicingAgentName("");
		setServicingAgencyName("");
		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());

			if (agentId.trim().length() != 0) {
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
				if (agentProfile != null && agentProfile.trim().length() != 0)
				inquiryRequest.setAgentProfile(agentProfile);
				agtName = (AgentName) ((PolicyProducerChangeService) getService("policyProducerChangeService"))
						.inquireAgentName(param, inquiryRequest);
				setAgentName(buildAgentDisplayName(agtName));
			} else {
				setAgentName("");
			}

			if (servicingAgent.trim().length() == 0 && servicingAgentProfile.trim().length() != 0) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_servicing_prod_id"));
				return "failure";
			}
			if (servicingAgent.trim().length() != 0) {
				verifyServicingAgent(servicingAgent.trim(), servicingAgentProfile);
			} else {
				setServicingAgentName("");
			}

			if (servicingAgency.trim().length() != 0) {
				verifyServicingAgency(servicingAgency.trim());
			} else {
				setServicingAgencyName("");
			}

		} catch (BusinessException e) {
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

	private void verifyServicingAgent(String servicingAgentId, String servicingAgentProfile) {
		if (servicingAgentId.trim().equals("")) {
			setServicingAgentName("");
			servicingAgentExist = null;
			servicingAgentMap.put("S", null);
		} else {
			boolean isServicingAgentSet = false;
			if (servicingAgentMap.get("S") != null) {
				String servAgentIdAndName = servicingAgentMap.get("S");
				String servAgentArr[] = servAgentIdAndName.split(":");
				if (servAgentArr[0].equalsIgnoreCase(servicingAgentId.trim())) {
					isServicingAgentSet = true;
					if (servAgentArr.length == 2)
						setServicingAgentName(servAgentArr[1]);
					else
						setServicingAgentName("");
				}
			}

			if (!isServicingAgentSet) {
				String agentName = "";
				AgentPersonal agtPrsnl = inquireAgent(servicingAgentId.trim().toUpperCase(), servicingAgentProfile);
				if (agtPrsnl != null) {
					servicingAgentExist = "Y";
					if (agtPrsnl.getPayNameCode().equalsIgnoreCase("N") || agtPrsnl.getSexCode().equalsIgnoreCase("E"))
						agentName = agtPrsnl.getCorporateName();
					else
						agentName = agtPrsnl.getFirstName() + " " + agtPrsnl.getLastName();
				} else {
					servicingAgentExist = "N";
				}
				servicingAgentMap.put("S", servicingAgentId.trim() + ":" + agentName);
				setServicingAgentName(agentName);
				submitOperation = null;
			}
		}
	}

	private void verifyServicingAgency(String servicingAgencyId) {
		if (servicingAgencyId.trim().equals("")) {
			setServicingAgencyName("");
			servicingAgencyId = null;
			servicingAgencyMap.put("S", null);
		} else {
			boolean isServicingAgencySet = false;
			if (servicingAgencyMap.get("S") != null) {
				String servAgencyIdAndName = servicingAgencyMap.get("S");
				String servAgencyArr[] = servAgencyIdAndName.split(":");
				if (servAgencyArr[0].equalsIgnoreCase(servicingAgencyId.trim())) {
					isServicingAgencySet = true;
					if (servAgencyArr.length == 2)
						setServicingAgencyName(servAgencyArr[1]);
					else
						setServicingAgencyName("");
				}
			}

			if (!isServicingAgencySet) {
				String agencyName = "";
				AgencyCB agency = inquireAgency(servicingAgencyId.trim().toUpperCase());
				if (agency != null) {
					servicingAgencyExist = "Y";
					agencyName = agency.getAgencyName();
				} else {
					servicingAgencyExist = "N";
				}
				servicingAgencyMap.put("S", servicingAgencyId.trim() + ":" + agencyName);
				setServicingAgencyName(agencyName);
				submitOperation = null;
			}
		}
	}
	
	/**
	 * Executed when the user clicks "Search" button
	 */
	public String search() 
	{
		searchClicked = "Y";
		if (pcrPcrs3PolhierModel != null && pcrPcrs3PolhierModel.size() > 0)
			pcrPcrs3PolhierModel.clear();
		
		if (validate(false).equalsIgnoreCase("fail"))
			return FacesUtils.getCurrentViewId();
		
		try {
			if (!massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldTeamId()
					.equalsIgnoreCase(getCurrentTeamID())
					&& (getErrorEventTrxObject() != null || getPendingEventTrxObject() != null)) {
				setOperation("UPDATE");
			}
			fetchPolicyData();
			selectAll = false;
			replaceAll = false;
			selectedRecordCount = 0l;
			selectedReplaceHierarchyCount = 0l;
			if (pcrPcrs3PolhierModel != null && pcrPcrs3PolhierModel.size() > 0)
				totalRecordCount = Integer.valueOf(pcrPcrs3PolhierModel.size()).longValue();
			else
				totalRecordCount = 0l;
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		// Set the first to 0 as we need to show the 1st page on fetching the
		// new set of records.
		getPcrPcrs3PolhierModelTableComponent().setFirst(0);
		return FacesUtils.getCurrentViewId();
	}
	
	private long getHierarchyLevel(Date effDate, String agentId, String agentProfile ) {
		AcrModel acrModel = (AcrModel)getBean("acrModel");
		acrModel.setCompanyCode(getUserContext().getCompanyCode());
		acrModel.setAgentId(agentId);
		acrModel.setAgentProfile(agentProfile);
		acrModel.setEffectiveDte(effDate);
		try {
			acrModel = ((MassPolicyProducerOfficeChangeService) getService("massPolicyProducerOfficeChangeService")).getHierarchyLevel((PPlusUserContext) getUserContext(), acrModel);
			if (acrModel != null && acrModel.getHierarchyLevel() != null && !acrModel.getHierarchyLevel().equals("")) 
				return acrModel.getHierarchyLevel().longValue();
			
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		return 0;
	}
	
	private void fetchPolicyData() throws BusinessException {
		PPlusUserContext userContext = (PPlusUserContext) getUserContext();
		if (massChangeAction.equalsIgnoreCase("SROFFC")) {
			pcrPcrs3PolhierModel = ((MassPolicyProducerOfficeChangeService) getService(
					"massPolicyProducerOfficeChangeService")).getPolicyListByServicingOffice(userContext, buildSearchInputModel());
		} else if (massChangeAction.equalsIgnoreCase("SRPROD")) {
			pcrPcrs3PolhierModel = ((MassPolicyProducerOfficeChangeService) getService(
					"massPolicyProducerOfficeChangeService")).getPolicyListByServicingProducer(userContext, buildSearchInputModel());
		} else if (massChangeAction.equalsIgnoreCase("HRPROD")) {
			pcrPcrs3PolhierModel = ((MassPolicyProducerOfficeChangeService) getService(
					"massPolicyProducerOfficeChangeService")).getPolicyListByHierarchyProducer(userContext, buildSearchInputModel());
		} else if (massChangeAction.equalsIgnoreCase("TEAMID")) {
			if (!getOperation().equalsIgnoreCase("UPDATE_ERROR_PENDING")) {
				List<PprModel> pprTeamIdList = new ArrayList<PprModel>();
				List<PcrPcrs3PolhierModel> pcrPcrs3PolhierList = new ArrayList<PcrPcrs3PolhierModel>();
				pcrPcrs3PolhierModel.clear();
				pprTeamIdList.clear();
				pcrPcrs3PolhierList.clear();
				pprTeamIdList = ((MassPolicyProducerOfficeChangeService) getService(
						"massPolicyProducerOfficeChangeService")).getPprListByTeamId(getUserContext(),
								buildTeamIdModel());
				if (pprTeamIdList.size() > 0) {
					for (int i = 0; i < pprTeamIdList.size(); i++) {
						PcrPcrs3PolhierModel model = (PcrPcrs3PolhierModel) getBean("pcrPcrs3PolhierModel");
						// model.setPolicySelected(false);
						model.setPolicyNumber(pprTeamIdList.get(i).getPolicyNumber());
						model.setPolicyStatus("");
						model.setPolicyEffectDte(pprTeamIdList.get(i).getEffectiveDte());
						model.setProducerGrpCode(pprTeamIdList.get(i).getProducerGrpCode());
						model.setLvl1AgentRoleCd(pprTeamIdList.get(i).getLvl1AgentRoleCd());
						model.setLevel1AgentId("");
						model.setLevel1AgentPro("");
						model.setProductCode("");
						model.setPlanCode("");
						model.setIssueState("");
						model.setResidentState("");
						model.setCommOptionCode("");
						model.setOutstandingAdvanceBalance("");
						model.setServicingOffice("");
						model.setServicingProducerId("");
						model.setServicingProducerProfile("");
						model.setCurrentAgentId("");
						model.setCurrentAgentProfile("");
						model.setHierarchyLevel("");
						model.setContractTypeCode("");
						pcrPcrs3PolhierList.add(model);
					}
				}
				if (pcrPcrs3PolhierList.size() > 0) {
					PcrPcrs3PolhierModel model = (PcrPcrs3PolhierModel) getBean("pcrPcrs3PolhierModel");
					List<PcrPcrs3PolhierModel> pprList2 = new ArrayList<PcrPcrs3PolhierModel>();
					pcrPcrs3PolhierModel.clear();
					for (int i = 0; i < pcrPcrs3PolhierList.size(); i++) {
						model.setPolicySelected(false);
						model.setCompanyCode(pprTeamIdList.get(i).getCompanyCode());
						model.setPolicyNumber(DAOUtils
								.getJustifiedString(pcrPcrs3PolhierList.get(i).getPolicyNumber().toUpperCase(), 15));
						model.setPolicyEffectDte(massPolicyProducerOfficeChange.getEffectiveDate());
						model.setProducerGrpCode(pcrPcrs3PolhierList.get(i).getProducerGrpCode());
						buildTeamIdModelAfterPprSearch(model);

						try {

							pcrPcrs3PolhierModel = ((MassPolicyProducerOfficeChangeService) getService(
									"massPolicyProducerOfficeChangeService")).getPolicyListByTeamId(userContext, model);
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
						finalList.addAll(pcrPcrs3PolhierModel);
					}
					pcrPcrs3PolhierModel.clear();
					pcrPcrs3PolhierModel.addAll(finalList);
					finalList.clear();
				}

			} else if (getOperation().equalsIgnoreCase("UPDATE_ERROR_PENDING")) {
				if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeAgentMassChgPolicyData()
						.size() > 0) {
					for (int i = 0; i < massPolicyProducerOfficeChange
							.getMassPolicyProducerOfficeChangeAgentMassChgPolicyData().size(); i++) {
						PcrPcrs3PolhierModel model = (PcrPcrs3PolhierModel) getBean("pcrPcrs3PolhierModel");
						model.setCompanyCode(massPolicyProducerOfficeChange.getCompanyCode());
						model.setPolicyNumber(DAOUtils.getJustifiedString(
								massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeAgentMassChgPolicyData()
										.get(i).getCpmPolicyNum().toUpperCase(),
								15));
						model.setPolicyEffectDte(massPolicyProducerOfficeChange.getEffectiveDate());
						model.setProducerGrpCode(massPolicyProducerOfficeChange
								.getMassPolicyProducerOfficeChangeAgentMassChgPolicyData().get(i).getProducerGrpCode());

						try {

							pcrPcrs3PolhierModel = ((MassPolicyProducerOfficeChangeService) getService(
									"massPolicyProducerOfficeChangeService")).getPolicyListByTeamId(userContext, model);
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
						finalList.addAll(pcrPcrs3PolhierModel);
					}
					pcrPcrs3PolhierModel.clear();
					pcrPcrs3PolhierModel.addAll(finalList);
					setOperation("UPDATE");
				}
			}
		}
	}
	
	private PprModel buildTeamIdModel(){
		PprModel pprModel = (PprModel)getBean("pprModel");
		pprModel.setCompanyCode(getUserContext().getCompanyCode());
		pprModel.setTeamID(DAOUtils.getJustifiedString(getCurrentTeamID().toUpperCase(), 10));
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
				.getPolicyFromNumber() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getPolicyFromNumber().equals("")) {

			pprModel.setPolicyNumberFrom(DAOUtils.getJustifiedString(massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromNumber(), 15));
		}
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruNumber() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruNumber().equals("")) {
			
			pprModel.setPolicyNumberTo(DAOUtils.getJustifiedString(massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruNumber(), 15));
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromDate() != null
																																																											&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getPolicyFromDate().equals("")) {
			
			pprModel.setPolicyFromDate(massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromDate());
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruDate() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getPolicyThruDate().equals("")) {
			
			pprModel.setPolicyThruDate(massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruDate());
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentRoleCode() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getAgentRoleCode().trim().equals("")) {
			
			pprModel.setLvl1AgentRoleCd(massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentRoleCode());
		}

		return pprModel;
	}
	
	private PcrPcrs3PolhierModel buildTeamIdModelAfterPprSearch(PcrPcrs3PolhierModel model) {
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
				.getPolicyFromDate() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getPolicyFromDate().equals("")) {

			model.setPolicyFromDate(massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromDate());
		}

		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
				.getPolicyThruDate() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getPolicyThruDate().equals("")) {

			model.setPolicyThruDate(massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruDate());
		}

		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
				.getAgentRoleCode() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getAgentRoleCode().trim().equals("")) {

			model.setLvl1AgentRoleCd(massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentRoleCode());
		}

		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
				.getPolicyStatus() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getPolicyStatus().trim().equals("")) {

			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.getPolicyStatus().equalsIgnoreCase("A")) {
				model.setPolicyStatusList(Arrays.asList("A", "E", "P", "Q", "U", "W", "X", "Y"));
			} else if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.getPolicyStatus().equalsIgnoreCase("T")) {
				model.setPolicyStatusList(Arrays.asList("B", "C", "D", "F", "G", "H", "I", "J", "K", "L", "M", "N", "R",
						"S", "T", "V", "Z"));
			}
		}

		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
				.getCoveragePlanCode() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getCoveragePlanCode().trim().equals("")) {

			model.setPlanCode(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.getCoveragePlanCode());
		}

		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
				.getResidentState() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getResidentState().trim().equals("")) {

			model.setResidentState(massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getResidentState());
		}

		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
				.getIssueState() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getIssueState().trim().equals("")) {

			model.setIssueState(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.getIssueState());
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getCommissionOptionCode() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getCommissionOptionCode().trim().equals("")) {
			
			model.setCommOptionCode(massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getCommissionOptionCode());
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgency() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgency().trim().equals("")) {
			
			model.setServicingOffice(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgency().trim().toUpperCase());
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgent() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgent().trim().equals("")) {
			
			model.setServicingProducerId(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgent());
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgentProfile() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgentProfile().trim().equals("")) {
			
			model.setServicingProducerProfile(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgentProfile());
		}
		return model;
	}
	private PcrPcrs3PolhierModel buildSearchInputModel() {
		PcrPcrs3PolhierModel requestData = (PcrPcrs3PolhierModel) getBean("pcrPcrs3PolhierModel");
		requestData.setCompanyCode(((PPlusUserContext)getUserContext()).getCompanyCode());
		
		if (massChangeAction.equalsIgnoreCase("HRPROD")) { // Hierarchy Producer
				
			if (currentProducerHierLevel == 1) {
				requestData.setCurrentLevel1AgentId(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId());
				requestData.setCurrentLevel1AgentProfile(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentProfile());
			} else {
				requestData.setCurrentAgentId(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId());
				requestData.setCurrentAgentProfile(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentProfile());
			}
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentId() != null
					&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentId().equals("")) {
				
				requestData.setLevel1AgentId(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentId());
			}
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentProfile() != null
					&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentProfile().equals("")) {
				
				requestData.setLevel1AgentPro(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentProfile());
			}
		} else {
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentId() != null
					&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentId().equals("")) {
				
				requestData.setAgentId(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentId());
			}
			
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentProfile() != null
					&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentProfile().equals("")) {
				
				requestData.setAgentProfile(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentProfile());
			}
		}
		
		if (massChangeAction.equalsIgnoreCase("SROFFC")) { // Servicing Office
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldServicingAgency() != null
					&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldServicingAgency().trim().equals("")) {
				
				requestData.setServicingOffice(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldServicingAgency().trim().toUpperCase());
			}
		} else {
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgency() != null
					&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgency().trim().equals("")) {
				
				requestData.setServicingOffice(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgency().trim().toUpperCase());
			}
		}
			
		if (massChangeAction.equalsIgnoreCase("SRPROD")) { // Servicing Producer
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId() != null
					&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId().trim().equals("")) {
				
				requestData.setServicingProducerId(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId());
			}
			
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentProfile() != null
					&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentProfile().trim().equals("")) {
				
				requestData.setServicingProducerProfile(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentProfile());
			}
		} else {
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgent() != null
					&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgent().trim().equals("")) {
				
				requestData.setServicingProducerId(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgent());
			}
			
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgentProfile() != null
					&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgentProfile().trim().equals("")) {
				
				requestData.setServicingProducerProfile(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgentProfile());
			}
		}
		
		if (massPolicyProducerOfficeChange.getEffectiveDate() != null && !massPolicyProducerOfficeChange.getEffectiveDate().equals("")) {
			requestData.setPolicyEffectDte(massPolicyProducerOfficeChange.getEffectiveDate());
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromNumber() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromNumber().equals("")) {
			
			requestData.setPolicyNumberFrom(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromNumber());
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruNumber() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruNumber().equals("")) {
			
			requestData.setPolicyNumberTo(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruNumber());
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromDate() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getPolicyFromDate().equals("")) {
			
			requestData.setPolicyFromDate(massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromDate());
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruDate() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getPolicyThruDate().equals("")) {
			
			requestData.setPolicyThruDate(massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruDate());
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getProductCode() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getProductCode().trim().equals("")) {
			
			requestData.setProductCode(massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getProductCode());
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyStatus() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyStatus().trim().equals("")) {
			
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyStatus().equalsIgnoreCase("A")) {
				requestData.setPolicyStatusList(Arrays.asList("A", "E", "P", "Q", "U", "W", "X", "Y"));
			} else if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyStatus().equalsIgnoreCase("T")) {
				requestData.setPolicyStatusList(Arrays.asList("B", "C", "D", "F", "G", "H", "I", "J", "K", "L", "M", "N", "R", "S", "T", "V", "Z"));
			}
		} 
			
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getCoveragePlanCode() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getCoveragePlanCode().trim().equals("")) {
			
			requestData.setPlanCode(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getCoveragePlanCode());
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getResidentState() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getResidentState().trim().equals("")) {
			
			requestData.setResidentState(massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getResidentState());
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getIssueState() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getIssueState().trim().equals("")) {
			
			requestData.setIssueState(massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getIssueState());
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentRoleCode() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getAgentRoleCode().trim().equals("")) {
			
			requestData.setLvl1AgentRoleCd(massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentRoleCode());
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getCommissionOptionCode() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.getCommissionOptionCode().trim().equals("")) {
			
			requestData.setCommOptionCode(massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getCommissionOptionCode());
		}
		
		if (policySelected != null && policySelected.equals("Y")) {
			List<String> polList = new ArrayList<String>();
			for (MassPolicyProducerOfficeChangeAgentMassChgPolicyData polData : massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeAgentMassChgPolicyData()) {
				polList.add(DAOUtils.getJustifiedString(polData.getCpmPolicyNum().trim(), 15).toUpperCase());
			}
			if (polList.size() > 0)
				requestData.setPolicyList(polList);
			else
				requestData.setPolicyList(null);
		}
		
		return requestData;
	}
	
	public void selectAllChanged(ValueChangeEvent event) throws BusinessObjectException {

		if (event.getPhaseId() == PhaseId.ANY_PHASE) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		}
		if (event.getPhaseId() == PhaseId.UPDATE_MODEL_VALUES) {
			if (selectAllClicked != null && selectAllClicked.equals("Y")) {
				if (event.getNewValue() != null && !event.getNewValue().toString().trim().equals("")) {
					if (event.getNewValue().equals(true)) {
						for (int i = 0; i < pcrPcrs3PolhierModel.size(); i++) {
							PcrPcrs3PolhierModel model = (PcrPcrs3PolhierModel) pcrPcrs3PolhierModel.get(i);
							model.setPolicySelected(true);
							selectedRecordCount = Integer.valueOf(pcrPcrs3PolhierModel.size()).longValue();
						}
					}
					if (event.getOldValue().equals(true) && event.getNewValue().equals(false)) {
						for (int i = 0; i < pcrPcrs3PolhierModel.size(); i++) {
							PcrPcrs3PolhierModel model = (PcrPcrs3PolhierModel) pcrPcrs3PolhierModel.get(i);
							model.setPolicySelected(false);
							model.setReplaceHierarchy(false);
						}
						selectedRecordCount = 0l;
						selectedReplaceHierarchyCount = 0l;
					}
					selectAllClicked = null;
				}
			}
		}
	}
	
	public void replaceAllChanged(ValueChangeEvent event) throws BusinessObjectException {

		if (event.getPhaseId() == PhaseId.ANY_PHASE) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		}
		if (event.getPhaseId() == PhaseId.UPDATE_MODEL_VALUES) {
			if (replaceAllClicked != null && replaceAllClicked.equals("Y")) {
				if (event.getNewValue() != null && !event.getNewValue().toString().trim().equals("")) {
					if (event.getNewValue().equals(true)) {
						for (int i = 0; i < pcrPcrs3PolhierModel.size(); i++) {
							PcrPcrs3PolhierModel model = (PcrPcrs3PolhierModel) pcrPcrs3PolhierModel.get(i);
							model.setReplaceHierarchy(true);
						}
						selectedReplaceHierarchyCount = totalRecordCount;
					}
					if (event.getOldValue().equals(true) && event.getNewValue().equals(false)) {
						for (int i = 0; i < pcrPcrs3PolhierModel.size(); i++) {
							PcrPcrs3PolhierModel model = (PcrPcrs3PolhierModel) pcrPcrs3PolhierModel.get(i);
							model.setReplaceHierarchy(false);
						}
						selectedReplaceHierarchyCount = 0l;
					}
				}
				replaceAllClicked = null;
			}
		}
	}
	
	public String processSubmit() {
		// delegate to business service for add processing
		try {
			if (!(submitOperation != null && submitOperation.equals("SUBMIT_YES"))) {
				
				if (validate(true).equalsIgnoreCase("fail"))
					return FacesUtils.getCurrentViewId();
				
				if (!massChangeAction.equalsIgnoreCase("HRPROD") && (!checkServicingAgentsExist() || !checkServicingAgencyExist())) {
					submitOperation = "SHOW_WARNING";
				} else {
					submitOperation = "CONFIRM_SUBMIT";
				}
				if (!(getReverse() && submitOperation.equals("CONFIRM_SUBMIT")))
					return "MassPolicyProducerOfficeChange";
			}
			
			submitOperation = null;
			ServiceParam param = buildServiceParam();
			PPlusUserContext pplusContext = (PPlusUserContext) (getUserContext());
			preSubmitHook(pplusContext);
			if (massChangeAction.equalsIgnoreCase("SRPROD")) {
				setServicingAgentData(true);
			}
			if (operation.equals("ADD")) {
				justifyFields();
				massPolicyProducerOfficeChange.setActionInd("A");
				if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeAgentMassChgPolicyData().size() > 0)
					setSequenceId();
				else
					massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().setSequenceId(0l);
				((MassPolicyProducerOfficeChangeService) getService("massPolicyProducerOfficeChangeService")).add(param, massPolicyProducerOfficeChange);
			} else {
				justifyFields();
				massPolicyProducerOfficeChange.setActionInd("R");
				if (policySelected != null && (policySelected.equals("A") || policySelected.equals("N"))
						&& massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeAgentMassChgPolicyData().size() > 0)
					setSequenceId();
				
				if (getErrorEventTrxObject() != null) {
					massPolicyProducerOfficeChange.setRecordType("R");
				}
				((MassPolicyProducerOfficeChangeService) getService("massPolicyProducerOfficeChangeService")).update(param, massPolicyProducerOfficeChange);
			}
			FacesUtils.resetManagedBean("MassPolicyProducerOfficeChangeBackingBean");
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			reset();

		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			if (massChangeAction.equalsIgnoreCase("SRPROD")) {
				setServicingAgentData(false);
			}
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			if (massChangeAction.equalsIgnoreCase("SRPROD")) {
				setServicingAgentData(false);
			}
			return "failure";
		}

		return FacesUtils.getCurrentViewId();
	}
	
	private boolean checkServicingAgentsExist() {
		if (massChangeAction.equals("SRPROD")) {
			if ((oldServicingAgentExist != null && oldServicingAgentExist.equals("N"))
					|| (newServicingAgentExist != null && newServicingAgentExist.equals("N"))) {
				return false;
			}
		} else {
			if (servicingAgentExist != null && servicingAgentExist.equals("N"))
				return false;
		}
		return true;
	}

	private boolean checkServicingAgencyExist() {
		if (massChangeAction.equals("SROFFC")) {
			if ((oldServicingAgencyExist != null && oldServicingAgencyExist.equals("N"))
					|| (newServicingAgencyExist != null && newServicingAgencyExist.equals("N"))) {
				return false;
			}
		} else {
			if (servicingAgencyExist != null && servicingAgencyExist.equals("N"))
				return false;
		}
		return true;
	}

	private void justifyFields() throws BusinessObjectException {
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId().equals(""))
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.setOldAgentId(DAOUtils.getJustifiedString(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId().trim(), 10));
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentId() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentId().equals(""))
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.setNewAgentId(DAOUtils.getJustifiedString(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentId().trim(), 10));

		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentId() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentId().equals(""))
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.setAgentId(DAOUtils.getJustifiedString(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentId().trim(), 10));

		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgency() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgency().equals(""))
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.setServicingAgency(DAOUtils.getJustifiedString(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgency(), 6));

		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldServicingAgent() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldServicingAgent().equals(""))
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.setOldServicingAgent(DAOUtils.getJustifiedString(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldServicingAgent().trim(), 10));
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewServicingAgent() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewServicingAgent().equals(""))
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.setNewServicingAgent(DAOUtils.getJustifiedString(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewServicingAgent().trim(), 10));
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgent() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgent().equals(""))
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.setServicingAgent(DAOUtils.getJustifiedString(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgent().trim(), 10));

		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromNumber() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromNumber().equals(""))
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.setPolicyFromNumber(DAOUtils.getJustifiedString(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromNumber(), 15));

		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruNumber() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruNumber().equals(""))
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.setPolicyThruNumber(DAOUtils.getJustifiedString(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruNumber(), 15));
	}

	private String validate(boolean onSubmit) {
		String validationResult = "pass";
		
		if (validateMainSelectionCriteria(onSubmit, false).equalsIgnoreCase("fail"))
			return "fail";
		
		if (massChangeAction.equalsIgnoreCase("HRPROD") && currentProducerHierLevel == 1) {
			if ((massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentId() != null
					&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentId().equals(""))
					|| (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentProfile() != null
							&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentProfile().equals(""))) {

				FacesUtils.addErrorMessage(errorUtil.getMessage("cannot_enter_hier_prod_profile"));
				validationResult = "fail";
			}
		}
		
		if ((massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromNumber() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromNumber().trim().equals(""))
				&& (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruNumber() == null
						|| massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruNumber().trim().equals(""))) {

			FacesUtils.addErrorMessage(errorUtil.getMessage("no_pol_num_thru"));
			validationResult = "fail";
		}

		if ((massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromNumber() == null
				|| massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromNumber().trim().equals(""))
				&& (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruNumber() != null
						&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruNumber().trim().equals(""))) {

			FacesUtils.addErrorMessage(errorUtil.getMessage("no_pol_num_from"));
			validationResult = "fail";
		}
		
		if ((massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromNumber() != null
				&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromNumber().trim().equals(""))
				&& (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruNumber() != null
						&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruNumber().trim().equals(""))) {
			
			int result = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.getPolicyFromNumber().trim().compareToIgnoreCase(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruNumber().trim());
			if (result > 0) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_pol_num_range"));
				validationResult = "fail";
			}
		}
		
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruDate() == null
				&& massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromDate() != null) {
			FacesUtils.addErrorMessage("agentMassChangeFlexibleMassPolicyProducerChangeTransactionInformationPolicyThruDate",
					errorUtil.getMessage("no_pol_num_to_dte"));
			validationResult = "fail";
		}
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromDate() == null
				&& massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruDate() != null) {
			FacesUtils.addErrorMessage("agentMassChangeFlexibleMassPolicyProducerChangeTransactionInformationPolicyFromDate",
					errorUtil.getMessage("no_pol_num_from_dte"));
			validationResult = "fail";
		}
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyThruDate() != null
				&& massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromDate() != null) {
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.getPolicyThruDate().before(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getPolicyFromDate())) {
				FacesUtils.addErrorMessage("agentMassChangeFlexibleMassPolicyProducerChangeTransactionInformationPolicyThruDate",errorUtil.getMessage("pol_dte_to_bef_frm"));
				validationResult = "fail";
			}
		}
		
		if (massChangeAction.equalsIgnoreCase("SROFFC")) {
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgency() != null
					&& !massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgency().trim().equals("")) {
					
				FacesUtils.addErrorMessage(errorUtil.getMessage("cannot_enter_serv_office"));
				validationResult = "fail";
			}
		}
		
		if (!verify_1().equalsIgnoreCase("success")) {
			validationResult = "fail";
		}
		if (!verify_2().equalsIgnoreCase("success")) {
			validationResult = "fail";
		}

		return validationResult;
	}

	// This will validate the main selection criteria ;
	private String validateMainSelectionCriteria(boolean onSubmit, boolean onVerify) {
		
		boolean isValidData = true;
		
		if (massPolicyProducerOfficeChange.getEffectiveDate() == null) {
			FacesUtils.addErrorMessage("agentMassChangeEffectiveDate", errorUtil.getMessage("no_eff_date"));
			isValidData = false;
		}
		
		if (massChangeAction.equalsIgnoreCase("HRPROD")) {
			long newProducerHierLevel = 0;
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId() == null
					|| massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId().trim().length() == 0
					|| massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentProfile() == null
					|| massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentProfile().trim().length() == 0) {
				setOldAgentName("");
				setNewAgentName("");
				FacesUtils.addErrorMessage("agentMassChangeFlexibleMassPolicyProducerChangeTransactionInformationOldAgent",
						errorUtil.getMessage("no_curr_prod_pro"));
				isValidData = false;
			} else {
				currentProducerHierLevel = getHierarchyLevel(null,
						massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId(),
						massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentProfile());
				if (currentProducerHierLevel == 0) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_acr_for_curr_prod"));
					isValidData = false;
				}
			}
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentId().trim().length() == 0
					|| massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentId() == null
					|| massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentProfile().trim().length() == 0
					|| massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentProfile() == null) {
				setOldAgentName("");
				setNewAgentName("");
				FacesUtils.addErrorMessage("agentMassChangeFlexibleMassPolicyProducerChangeTransactionInformationNewAgentId",
						errorUtil.getMessage("no_new_prod_pro"));
				isValidData = false;
			} else {
				newProducerHierLevel = getHierarchyLevel(massPolicyProducerOfficeChange.getEffectiveDate(),
						massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentId(),
						massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentProfile());
				if (newProducerHierLevel == 0) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_active_acr_for_new_prod"));
					isValidData = false;
				}
			}
			
			String oldAgentID = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId();
			String newAgentID = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentId();
			String oldAgentProfile = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentProfile();
			String newAgentProfile = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentProfile();
			
			if (oldAgentID != null && oldAgentID.trim().length() != 0 && oldAgentProfile != null
					&& oldAgentProfile.trim().length() != 0 && newAgentID != null && newAgentID.trim().length() != 0
					&& newAgentProfile != null && newAgentProfile.trim().length() != 0) {
				
				if (oldAgentID.concat(oldAgentProfile).equalsIgnoreCase(newAgentID.concat(newAgentProfile))) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("curr_new_same"));
					isValidData = false;
				}
			}
			
			if (!onVerify) {
				if (currentProducerHierLevel != null && currentProducerHierLevel != 0 && newProducerHierLevel != 0) {
					if ((currentProducerHierLevel == 1 && newProducerHierLevel != 1) || (currentProducerHierLevel != 1 && newProducerHierLevel == 1)) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("curr_new_hierarchy_levels_invalid"));
						isValidData = false;
					}
				}
				
				if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentId().trim().length() == 0
						&& massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentProfile().trim().length() != 0) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_prod"));
					isValidData = false;
				}
				String agentID = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentId().trim();
				String agentProfile = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getAgentProfile().trim();
				
				if (oldAgentID != null && oldAgentID.trim().length() != 0 && oldAgentProfile != null
						&& oldAgentProfile.trim().length() != 0) {
					if (oldAgentID.trim().concat(oldAgentProfile.trim()).equalsIgnoreCase(agentID.concat(agentProfile))) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("curr_serv_prod_same"));
						isValidData = false;
					}
				}
			}
		} else if (massChangeAction.equalsIgnoreCase("SRPROD")) {
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId().trim().length() == 0
					|| massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId() == null) {
				
				setOldAgentName("");
				setNewAgentName("");
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_curr_ser_prod"));
				isValidData = false;
			}
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentId().trim().length() == 0
					|| massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentId() == null) {
				
				setOldAgentName("");
				setNewAgentName("");
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_new_ser_prod"));
				isValidData = false;
			}
			String oldAgentID = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId();
			String newAgentID = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentId();
			String oldAgentProfile = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentProfile();
			String newAgentProfile = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentProfile();
			
			if (oldAgentID != null && oldAgentID.trim().length() != 0 && oldAgentProfile != null
					&& oldAgentProfile.trim().length() != 0 && newAgentID != null && newAgentID.trim().length() != 0
					&& newAgentProfile != null && newAgentProfile.trim().length() != 0) {
				
				if (oldAgentID.concat(oldAgentProfile).equalsIgnoreCase(newAgentID.concat(newAgentProfile))) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("curr_new_serv_prod_same"));
					isValidData = false;
				}
			}
			
			if (!onVerify) {
				if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgent().trim().length() != 0) {
					if (!massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId().trim()
							.equalsIgnoreCase(massPolicyProducerOfficeChange
									.getMassPolicyProducerOfficeChangeTransactionInformation().getServicingAgent().trim())) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("curr_ser_agt_diff"));
						isValidData = false;
					}
				}
			}
			
		} else if (massChangeAction.equalsIgnoreCase("SROFFC")) {
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldServicingAgency().trim().length() == 0
					|| massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldServicingAgency() == null) {
				setOldServicingAgencyName("");
				setNewServicingAgencyName("");
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_curr_ser_agncy"));
				isValidData = false;
			}
			if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewServicingAgency().trim().length() == 0
					|| massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewServicingAgency() == null) {
				setOldServicingAgencyName("");
				setNewServicingAgencyName("");
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_new_ser_agncy"));
				isValidData = false;
			}
			
			if (onSubmit) {
				if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldServicingAgency() != null
						&& massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldServicingAgency().trim().length() != 0
						&& massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewServicingAgency() != null
						&& massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewServicingAgency().trim().length() != 0) {

					if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldServicingAgency().equalsIgnoreCase(massPolicyProducerOfficeChange
									.getMassPolicyProducerOfficeChangeTransactionInformation().getNewServicingAgency())) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("old_ser_agncy_new_ser_agncy_cannot_be_same"));
						isValidData = false;
					}
				}
			}
		} else if (massChangeAction.equalsIgnoreCase("TEAMID")) {
			String oldTeamId = getCurrentTeamID();
			String newTeamId = getNewTeamID();
			if (oldTeamId == null || oldTeamId.equalsIgnoreCase("")) {
				setCurrentTeamName("");
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_current_team_id"));
				isValidData = false;
			}
			if (newTeamId == null || newTeamId.equalsIgnoreCase("")) {
				setNewTeamName("");
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_new_team_id"));
				isValidData = false;
			}

			if (oldTeamId != null && !oldTeamId.equalsIgnoreCase("") && newTeamId != null
					&& !newTeamId.equalsIgnoreCase("")) {
				if (oldTeamId.equalsIgnoreCase(newTeamId)) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("curr_new_team_id_same"));
					isValidData = false;
				}
			}
		}
		
		if (isValidData)
			return "pass";
		else
			return "fail";
			
	}

	private void preSubmitHook(PPlusUserContext context) throws BusinessException {
		
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		ServiceParam param = buildServiceParam();
		AgentName agtName;
		inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
		
		if (massChangeAction.equalsIgnoreCase("HRPROD")) {
			String newAgentId = massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentId();
			String oldAgentId = massPolicyProducerOfficeChange
					.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId();

			// Inquire for NewAgentName
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(newAgentId, 10));

			agtName = (AgentName) ((PolicyProducerChangeService) getService("policyProducerChangeService"))
					.inquireAgentName(param, inquiryRequest);

			if (agtName.getSexCode().equalsIgnoreCase("E"))
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.setNewName(agtName.getCorporateName().length() > 5
								? agtName.getCorporateName().substring(0, 5) : agtName.getCorporateName());
			else
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.setNewName(agtName.getLastName().length() > 5 ? agtName.getLastName().substring(0, 5)
								: agtName.getLastName());

			// Inquire for OldAgentName
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(oldAgentId, 10));

			agtName = (AgentName) ((PolicyProducerChangeService) getService("policyProducerChangeService"))
					.inquireAgentName(param, inquiryRequest);
			if (agtName.getSexCode().equalsIgnoreCase("E"))
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.setOldName(agtName.getCorporateName().length() > 5
								? agtName.getCorporateName().substring(0, 5) : agtName.getCorporateName());
			else
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.setOldName(agtName.getLastName().length() > 5 ? agtName.getLastName().substring(0, 5)
								: agtName.getLastName());

		}

		else if (massChangeAction.equalsIgnoreCase("SRPROD")) {
			String oldServicingAgentId = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId();
			String newServicingAgentId = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentId();
			
			/* Processing Inquiry to fetch old/new Servicing Producers name */
			if (newServicingAgentExist != null && newServicingAgentExist.equals("Y")) {
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(newServicingAgentId, 10));
				agtName = (AgentName) ((PolicyProducerChangeService) getService("policyProducerChangeService"))
						.inquireAgentName(param, inquiryRequest);
				if (agtName.getSexCode().equalsIgnoreCase("E"))
					massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
							.setNewName(agtName.getCorporateName().length() > 5
									? agtName.getCorporateName().substring(0, 5) : agtName.getCorporateName());

				else
					massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
							.setNewName(agtName.getLastName().length() > 5 ? agtName.getLastName().substring(0, 5)
									: agtName.getLastName());

			} else {
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().setNewName("");
			}
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.setNewServicingAgent(DAOUtils.getJustifiedString(newServicingAgentId, 10));

			if (oldServicingAgentExist != null && oldServicingAgentExist.equals("Y")) {
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(oldServicingAgentId, 10));
				agtName = (AgentName) ((PolicyProducerChangeService) getService("policyProducerChangeService"))
						.inquireAgentName(param, inquiryRequest);
				if (agtName.getSexCode().equalsIgnoreCase("E"))
					massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
							.setOldName(agtName.getCorporateName().length() > 5
									? agtName.getCorporateName().substring(0, 5) : agtName.getCorporateName());
				else
					massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
							.setOldName(agtName.getLastName().length() > 5 ? agtName.getLastName().substring(0, 5)
									: agtName.getLastName());
			} else {
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().setOldName("");
			}
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.setOldServicingAgent(DAOUtils.getJustifiedString(oldServicingAgentId, 10));
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().setReplacementHierInd("");
		}

		else if (massChangeAction.equalsIgnoreCase("SROFFC")) {
			String oldServicingAgency = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldServicingAgency();
			String newServicingAgency = massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewServicingAgency();

			/* Processing Inquiry to fetch old/new Servicing Agency name */

			if (newServicingAgencyExist != null && newServicingAgencyExist.equals("Y")) {
				inquiryRequest.setAgencyId(DAOUtils.getJustifiedString(newServicingAgency, 6));
				AgencyCB agency = (AgencyCB) ((OfficeService) getService("officeService")).inquire(param,
						inquiryRequest);
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.setNewName(agency.getAgencyName().length() > 5 ? agency.getAgencyName().substring(0, 5)
								: agency.getAgencyName());
			} else {
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().setNewName("");
			}

			if (oldServicingAgencyExist != null && oldServicingAgencyExist.equals("Y")) {
				inquiryRequest.setAgencyId(DAOUtils.getJustifiedString(oldServicingAgency, 6));
				AgencyCB agency = (AgencyCB) ((OfficeService) getService("officeService")).inquire(param, inquiryRequest);
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.setOldName(agency.getAgencyName().length() > 5 ? agency.getAgencyName().substring(0, 5)
								: agency.getAgencyName());
			} else {
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().setOldName("");
			}

			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().setReplacementHierInd("");
		}
		else if (massChangeAction.equalsIgnoreCase("TEAMID")) {
			String oldTeamId = getCurrentTeamID();
			String newTeamId = getNewTeamID();
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.setOldTeamId(DAOUtils.getJustifiedString(oldTeamId.trim().toUpperCase(), 10));
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.setNewTeamId(DAOUtils.getJustifiedString(newTeamId.trim().toUpperCase(), 10));

		}
		massPolicyProducerOfficeChange.setTrxCode("CPM");
		if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeAgentMassChgPolicyData() != null
				&& massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeAgentMassChgPolicyData().size() > 0)
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeAgentMassChgPolicyData().clear();
		if (getReverse()) {
			massPolicyProducerOfficeChange.setReversalCode("R");
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.setPolicySelectionInd("A");
			if (massChangeAction.equalsIgnoreCase("HRPROD")) 
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().setReplacementHierInd("N");
		} else {
			massPolicyProducerOfficeChange.setReversalCode(" ");
			buildPolicyData();
		}
	}
	
	private void setServicingAgentData (boolean beforeSubmit) {
		
		try {
			if (beforeSubmit) {
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.setOldServicingAgent(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentId());
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.setNewServicingAgent(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentId());
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.setOldServicingAgentProfile(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldAgentProfile());
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.setNewServicingAgentProfile(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewAgentProfile());

				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().setOldAgentId(null);
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().setNewAgentId(null);
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().setOldAgentProfile(null);
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().setNewAgentProfile(null);
			} else {
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.setOldAgentId(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldServicingAgent());
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.setNewAgentId(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewServicingAgent());
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.setOldAgentProfile(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getOldServicingAgentProfile());
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.setNewAgentProfile(massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().getNewServicingAgentProfile());

			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}
	}
	
	private void buildPolicyData() throws BusinessException {

		if (selectAll && (policySelected == null || !policySelected.equals("Y"))) {
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.setPolicySelectionInd("A");
			if (massChangeAction.equalsIgnoreCase("HRPROD") && replaceAll)
				massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
						.setReplacementHierInd("Y");
			else if ((massChangeAction.equalsIgnoreCase("HRPROD") && !replaceAll)||
					(massChangeAction.equalsIgnoreCase("SROFFC") && !replaceAll) ||
					(massChangeAction.equalsIgnoreCase("SRPROD") && !replaceAll) ||
					(massChangeAction.equalsIgnoreCase("TEAMID") && !replaceAll)) {
				/* to build all data when select all checkbox */
				if (pcrPcrs3PolhierModel != null && pcrPcrs3PolhierModel.size() > 0) {
					for (int i = 0; i < pcrPcrs3PolhierModel.size(); i++) {
						PcrPcrs3PolhierModel model = (PcrPcrs3PolhierModel) pcrPcrs3PolhierModel.get(i);
						MassPolicyProducerOfficeChangeAgentMassChgPolicyData policyData = new MassPolicyProducerOfficeChangeAgentMassChgPolicyDataCopyObject();
						policyData.setCpmPolicyNum(
								DAOUtils.getJustifiedString(model.getPolicyNumber().trim(), 15).toUpperCase());
						if (massChangeAction.equalsIgnoreCase("HRPROD")) {
							buildPolicyHierarchyData(policyData, model);
							if (model.getReplaceHierarchy()) {
								policyData.setRepHierInd("Y");
								massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
										.setReplacementHierInd("Y");
							} else
								policyData.setRepHierInd("N");
						} else if (massChangeAction.equalsIgnoreCase("TEAMID")) {
							policyData.setProducerGrpCode(model.getProducerGrpCode());
							if (model.getReplaceHierarchy()) {
								massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
										.setReplacementHierInd("Y");
								policyData.setRepHierInd("Y");
							} else {
								massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
										.setReplacementHierInd("N");
								policyData.setRepHierInd("N");
							}
						}

						massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeAgentMassChgPolicyData()
								.add(policyData);
					}
					if (selectedReplaceHierarchyCount > 0) {
						massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
								.setReplacementHierInd("Y");
						massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
								.setPolicySelectionInd("S");
						for (int i = 0; i < pcrPcrs3PolhierModel.size(); i++) {
							PcrPcrs3PolhierModel model = (PcrPcrs3PolhierModel) pcrPcrs3PolhierModel.get(i);
							MassPolicyProducerOfficeChangeAgentMassChgPolicyDataCopyObject policyData = new MassPolicyProducerOfficeChangeAgentMassChgPolicyDataCopyObject();
							policyData.setCpmPolicyNum(
									DAOUtils.getJustifiedString(model.getPolicyNumber().trim(), 15).toUpperCase());
							if (model.getReplaceHierarchy())
								policyData.setRepHierInd("Y");
							else
								policyData.setRepHierInd("N");
							buildPolicyHierarchyData(policyData, model);
							massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeAgentMassChgPolicyData()
									.add(policyData);
						}
					} /*
						 * else massPolicyProducerOfficeChange.
						 * getMassPolicyProducerOfficeChangeTransactionInformation()
						 * .setReplacementHierInd("N");
						 */
				}
			}
		} else {
			if (pcrPcrs3PolhierModel != null && pcrPcrs3PolhierModel.size() > 0) {
				for (int i = 0; i < pcrPcrs3PolhierModel.size(); i++) {
					PcrPcrs3PolhierModel model = (PcrPcrs3PolhierModel) pcrPcrs3PolhierModel.get(i);
					if (model.getPolicySelected()) {
						MassPolicyProducerOfficeChangeAgentMassChgPolicyData policyData = new MassPolicyProducerOfficeChangeAgentMassChgPolicyDataCopyObject();
						policyData.setCpmPolicyNum(
								DAOUtils.getJustifiedString(model.getPolicyNumber().trim(), 15).toUpperCase());
						if (massChangeAction.equalsIgnoreCase("HRPROD")) {
							buildPolicyHierarchyData(policyData, model);
							if (model.getReplaceHierarchy()) {
								policyData.setRepHierInd("Y");
								massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
										.setReplacementHierInd("Y");
							} else
								policyData.setRepHierInd("N");
						} else if (massChangeAction.equalsIgnoreCase("TEAMID")) {
							policyData.setProducerGrpCode(model.getProducerGrpCode());
							if (model.getReplaceHierarchy()) {
								massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
										.setReplacementHierInd("Y");
								policyData.setRepHierInd("Y");
							} else {
								massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
										.setReplacementHierInd("N");
								policyData.setRepHierInd("N");
							}
						}
						massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeAgentMassChgPolicyData()
								.add(policyData);
					}
				}
				if (massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeAgentMassChgPolicyData().size() > 0)
					massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
							.setPolicySelectionInd("S");
				else
					massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
							.setPolicySelectionInd("");

			}
		}
		if (massChangeAction.equalsIgnoreCase("HRPROD") && !massPolicyProducerOfficeChange
				.getMassPolicyProducerOfficeChangeTransactionInformation().getReplacementHierInd().equals("Y"))
			massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation()
					.setReplacementHierInd("N");
	}
	
	private void buildPolicyHierarchyData(MassPolicyProducerOfficeChangeAgentMassChgPolicyData policyData,
			PcrPcrs3PolhierModel model) throws BusinessException {
		
		policyData.setAgentId(model.getAgentId());
		policyData.setAgentProfile(model.getAgentProfile());
		policyData.setLevel1AgentId(model.getLevel1AgentId());
		policyData.setLevel1AgentPro(model.getLevel1AgentPro());
		policyData.setLvl1AgentRoleCd(model.getLvl1AgentRoleCd());
		policyData.setProducerGrpCode(model.getProducerGrpCode());
		policyData.setHierarchyLevel(model.getHierarchyLevel());
		policyData.setTerminationDte(model.getTerminationDte());
	}
	
	private void setSequenceId() throws BusinessException {
		Long sequenceId = 0L;
		Dtrxs2Model dtrxs2Model = ((MassPolicyProducerOfficeChangeService) getService("massPolicyProducerOfficeChangeService")).getMaxSequenceId(getUserContext());
		if (dtrxs2Model != null) {
			sequenceId = dtrxs2Model.getSequenceId();
		}
		massPolicyProducerOfficeChange.getMassPolicyProducerOfficeChangeTransactionInformation().setSequenceId(sequenceId + 1);
	}

	public void massChangeActionChanged(ValueChangeEvent event) throws BusinessObjectException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if (event.getNewValue() != null && !event.getNewValue().toString().trim().equals("")) {
			Date effdate = massPolicyProducerOfficeChange.getEffectiveDate();
			reset();
			massPolicyProducerOfficeChange.setEffectiveDate(effdate);
		}
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "MassPolicyProducerOfficeChange");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	private void reset() throws BusinessObjectException {
		initMassPolicyProducerOfficeChangeBO();
		massPolicyProducerOfficeChange.setEffectiveDate(null);
		setOldAgentName("");
		setNewAgentName("");
		setOldServicingAgencyName("");
		setNewServicingAgencyName("");
		setAgentName("");
		setServicingAgentName("");
		setServicingAgencyName("");
		// setReversalCode(false);
		setReverse(false);
		setSubmitOperation("");
		setSelectAll(false);
		setReplaceAll(false);
		setSearchClicked(null);
		setCurrentTeamID("");
		setNewTeamID("");
		setCurrentTeamName("");
		setNewTeamName("");
		if (pcrPcrs3PolhierModel != null && pcrPcrs3PolhierModel.size() > 0)
			pcrPcrs3PolhierModel.clear();
	}

	/**
	 * Reset the page to its initial state
	 */
	public String processCancel() {
		if (super.isInitialized() && operation.equals("ADD")) {
			FacesUtils.resetManagedBean("FlexibleMassPolicyProducerChangeBackingBean");
		}
		return "MassPolicyProducerOfficeChange";
	}

	public String processDelete() {
		try {
			ServiceParam param = buildServiceParam();
			massPolicyProducerOfficeChange = (MassPolicyProducerOfficeChange) getPendingEventTrxObject();
			massPolicyProducerOfficeChange.setTrxCode("CPM");
			massPolicyProducerOfficeChange.setActionInd("D");
			((MassPolicyProducerOfficeChangeService) getService("massPolicyProducerOfficeChangeService")).update(param, massPolicyProducerOfficeChange);
			FacesUtils.resetManagedBean("FlexibleMassPolicyProducerChangeBackingBean");
			((PPlusUserContext) getUserContext()).setMassPolicyProducerOfficeFromPending_ErrorEvent(false);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));
			initMassPolicyProducerOfficeChangeBO();
		} catch (Exception e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}
		return "success";
	}

	/**
	 * @return The information in the given <em>name</em>, formatted for
	 *         display.
	 */
	private String buildAgentDisplayName(AgentName name) {
		if (name.getCorporateName() != null && name.getCorporateName().trim().length() > 0)
			return name.getCorporateName();

		String firstName = name.getFirstName();
		String lastName = name.getLastName();
		StringBuffer buf = new StringBuffer();

		if (StringUtils.hasText(name.getFirstName())) {
			buf.append(firstName.trim());
			buf.append(' ');
		}
		if (StringUtils.hasText(lastName))
			buf.append(lastName.trim());

		return buf.toString();
	}
	
	public void reverseChanged(ValueChangeEvent event) {
		if (event.getNewValue() != null && !event.getNewValue().toString().trim().equals("")) {
			if (event.getNewValue().equals(true))
				pcrPcrs3PolhierModel.clear();
		}
	}
	
}