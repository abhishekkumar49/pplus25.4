package com.csc.fsg.life.webapp.bw.planextractmanagement;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.primefaces.event.TransferEvent;
import org.primefaces.model.DualListModel;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtract;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractAvailListReturnAvail;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractExpandedHier;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractInfo;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractRequest;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractReturnHierList;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanHierDelete;
import com.csc.fsg.life.bw.planextractmanagement.bo.ReturnGeneration;
import com.csc.fsg.life.bw.planextractmanagement.bo.SourceGeneration;
import com.csc.fsg.life.bw.planextractmanagement.bo.SourceInfoAdd;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWBaseBackingBean;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;

/* Modifications: T0180, PPREL14-969, ENH1220P, ENH1281 */

/**
 * Basic backing bean for the PlanInclusion event.
 */
public class PlanInclusionBackingBean extends BWBaseBackingBean implements LifeInitBean {
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PlanInclusion";

	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** Non-Business Object field for property groupId. */
	protected String groupId;

	/** Non-Business Object field for property effectiveDate. */
	protected String effectiveDate;

	private DualListModel<PlanExtractReturnHierList> bonusPlans;

	/** Non-Business Object field for property bonusPlanId. */
	protected String bonusPlanId;

	/** Non-Business Object field for property bonusPlanName. */
	protected String bonusPlanName;

	/** Non-Business Object field for property generation. */
	protected String generation;

	private FacesErrorUtil errorUtil = null;
	private List<PlanExtractReturnHierList> planHierReturnList;
	private Map<String,String> sourceValuesMap = new HashMap <String,String> ();
	private Map<String,String> targetValuesMap = new HashMap <String,String> ();
	private List<PlanExtractInfo> extractInfoList = new ArrayList<PlanExtractInfo>();
	private Map<String,PlanExtractReturnHierList> extractReturnHierMap = new HashMap<String,PlanExtractReturnHierList>();
	protected boolean submitBtnDisabled;
	private String selectedTargetItem;

	/**
	 * Returns the GroupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GroupId presentation only field.
	 * @see #setGroupId
	 */
	public String getGroupId() {
		return groupId;
	}
		
	/**
	 * Sets the GroupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GroupId presentation only field.
	 * @see #getGroupId
	 */
	public void setGroupId(String value) {
		groupId = value;
	}

	/**
	 * Returns the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffectiveDate presentation only field.
	 * @see #setEffectiveDate
	 */
	public String getEffectiveDate() {
		return effectiveDate;
	}
		
	/**
	 * Sets the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffectiveDate presentation only field.
	 * @see #getEffectiveDate
	 */
	public void setEffectiveDate(String value) {
		effectiveDate = value;
	}

	/**
	 * @return the bonusPlans
	 */
	public DualListModel<PlanExtractReturnHierList> getBonusPlans() {
		return bonusPlans;
	}

	/**
	 * @param bonusPlans the bonusPlans to set
	 */
	public void setBonusPlans(DualListModel<PlanExtractReturnHierList> bonusPlans) {
		this.bonusPlans = bonusPlans;
	}
	
	/**
	 * Returns the BonusPlanId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BonusPlanId presentation only field.
	 * @see #setBonusPlanId
	 */
	public String getBonusPlanId() {
		return bonusPlanId;
	}
		
	/**
	 * Sets the BonusPlanId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BonusPlanId presentation only field.
	 * @see #getBonusPlanId
	 */
	public void setBonusPlanId(String value) {
		bonusPlanId = value;
	}

	/**
	 * Returns the BonusPlanName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BonusPlanName presentation only field.
	 * @see #setBonusPlanName
	 */
	public String getBonusPlanName() {
		return bonusPlanName;
	}
		
	/**
	 * Sets the BonusPlanName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BonusPlanName presentation only field.
	 * @see #getBonusPlanName
	 */
	public void setBonusPlanName(String value) {
		bonusPlanName = value;
	}

	/**
	 * Returns the Generation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Generation presentation only field.
	 * @see #setGeneration
	 */
	public String getGeneration() {
		return generation;
	}
		
	/**
	 * Sets the Generation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Generation presentation only field.
	 * @see #getGeneration
	 */
	public void setGeneration(String value) {
		generation = value;
	}
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the submit button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isSubmitRendered() {	return !isSuccessful(); }

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the delete button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isDeleteRendered() {	return !isSuccessful(); }    

	/**
	 * Returns Use Case ID used for security for this page.
	 * 
	 * @return Use Case ID used for security for this page.
	 */
	@Override
	public String getUseCaseId()
	{
		return USE_CASE_ID;
	}

	/**
	 * Returns the business event type for this event.
	 * 
	 * @return the business event type for this event.
	 */
	@Override
	public String getBusinessEventType() {
		return BUSINESS_EVENT_TYPE;
	}
	
	/**
	 * @return the planHierReturnList
	 */
	public List<PlanExtractReturnHierList> getPlanHierReturnList() {
		return planHierReturnList;
	}
	
	/**
	 * @param planHierReturn the planHierReturnList to set
	 */
	public void setPlanHierReturnList(List<PlanExtractReturnHierList> planHierReturnList) {
		this.planHierReturnList = planHierReturnList;
	}
		
	/**
	 * @return the submitBtnDisabled
	 */
	public boolean isSubmitBtnDisabled() {
		return submitBtnDisabled;
	}

	/**
	 * @param submitBtnDisabled the submitBtnDisabled to set
	 */
	public void setSubmitBtnDisabled(boolean submitBtnDisabled) {
		this.submitBtnDisabled = submitBtnDisabled;
	}
	
	/**
	 * Default constructor.
	 */
	public PlanInclusionBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.planextractmanagement.PlanInclusion");
	}

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException  {
		if (isInitialized())
			return;
	
		super.init();
		submitAuthority = checkAuthority();
		
		initializePageElements();
		fetchPlanExtractData();
		setInitialized(true);	
	}
	
	/**
	 * Initialize the page fields
	 */
	private void initializePageElements() {
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		if (userContext != null && userContext.getPlanExtractInfo() != null) {
			setGroupId(userContext.getPlanExtractInfo().getGroupIdName());
			setEffectiveDate(userContext.getPlanExtractInfo().getEffectiveDate());
		}
	}
	
	/**
	 * Fetch the input data for Plan Extract
	 * @throws WebServiceException
	 */
	private void fetchPlanExtractData() throws WebServiceException {
		
		List<PlanExtractReturnHierList> source = new ArrayList<PlanExtractReturnHierList>();
		List<PlanExtractReturnHierList> target = new ArrayList<PlanExtractReturnHierList>();
		
		bonusPlans = new DualListModel<PlanExtractReturnHierList>(source, target);
		
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		PlanExtract request = (PlanExtract) getBean("planExtract");
		
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		PlanExtractInfo sourceInfo = (PlanExtractInfo) getBean("planExtractInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString0s9s(DateHelper.parseDate(userContext.getPlanExtractInfo().getEffectiveDate())));
		
		if (userContext != null && userContext.getPlanExtractInfo() != null)
			sourceInfo.setSourceInfoOid(userContext.getPlanExtractInfo().getSourceInfoOid());
		PlanExtractRequest planExtractRequest = (PlanExtractRequest) getBean("planExtractRequest");
		planExtractRequest.setSourceInfo(sourceInfo);
		planExtractRequest.setTransRefGUID("PlanHier");
		planExtractRequest.setTransType("100");
		planExtractRequest.setTransSubType("initial");
		request.setPlanExtractRequest(planExtractRequest);
		try {
			// Invoke Plan Inclusion Web Service
			PlanExtract response = (PlanExtract) getStub().process(request);
			if (response != null && response.getPlanExtractResponse() != null && response.getPlanExtractResponse().getPlanHierReturn() != null) {
				if (response.getPlanExtractResponse().getPlanHierReturn().getPlanAvailListArray() != null) {
					setSubmitBtnDisabled(true);
					for (PlanExtractAvailListReturnAvail avail : response.getPlanExtractResponse().getPlanHierReturn().getPlanAvailListArray()) {
						if (avail.getReturnAvailName() != null) {
							PlanExtractReturnHierList hier = new PlanExtractReturnHierList();
							hier.setReturnHierName(avail.getReturnAvailName());
							hier.setReturnHierOid(avail.getReturnAvailOid());
							sourceValuesMap.put(avail.getReturnAvailOid(), avail.getReturnAvailName());
							source.add(hier);
						}
					}
				}
				if (response.getPlanExtractResponse().getPlanHierReturn().getPlanExtractReturnHierList() != null) {
					bonusPlans.setTarget(response.getPlanExtractResponse().getPlanHierReturn().getPlanExtractReturnHierList());
					for (PlanExtractReturnHierList hierObj : response.getPlanExtractResponse().getPlanHierReturn().getPlanExtractReturnHierList()) {
						targetValuesMap.put(hierObj.getReturnHierOid(), hierObj.getReturnHierName());
					}
				}
			} 
			else {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_data"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
		}
	}
	
	/**
	 * Build list of choices for planExtractReturnHierListReturnHierObj.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanExtractReturnHierListReturnHierObjOptions() {
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("", ""));
		if (planHierReturnList != null) {
			for (PlanExtractReturnHierList hier : planHierReturnList)
			selectItemsList.add(new SelectItem(hier.getReturnHierObj(), hier.getReturnHierName()));
		}
		return selectItemsList;
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * Submits all the changes done in the Plan Inclusion
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processSubmit() throws WebServiceException {
		
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		
		PlanExtract request = (PlanExtract) getBean("planExtract");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		PlanExtractInfo targetSourceInfo = (PlanExtractInfo) getBean("planExtractInfo");
		targetSourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
		
		List<SourceInfoAdd> sourceAddList = new ArrayList<SourceInfoAdd>();
		for (int i = 0; i < bonusPlans.getTarget().size(); i++) {
			PlanExtractReturnHierList target = bonusPlans.getTarget().get(i);
			if (target.getReturnHierOid().contains("$pims:cd_compensation_plan")) {
				if (extractReturnHierMap.containsKey(target.getReturnHierOid())) {
					PlanExtractReturnHierList value = extractReturnHierMap.get(target.getReturnHierOid().toString());
					SourceInfoAdd sourceAddObj = new SourceInfoAdd();
					sourceAddObj.setSourceGeneration(value.getReturnGeneration());
					sourceAddObj.setSourceInfoOid(target.getReturnHierOid());
					sourceAddList.add(sourceAddObj);
					extractReturnHierMap.remove(target.getReturnHierOid());
				} else {
					SourceInfoAdd sourceAddObj = new SourceInfoAdd();
					sourceAddObj.setSourceInfoOid(target.getReturnHierOid());
					sourceAddList.add(sourceAddObj);
				}
				targetSourceInfo.setTransactionMode(PlanExtractInfo.ADD);
			}
		}
		
		if (sourceAddList.size() > 0) {
			targetSourceInfo.setSourceInfoAdd(sourceAddList.toArray(new SourceInfoAdd[sourceAddList.size()]));
			targetSourceInfo.setSourceInfoTarget(userContext.getPlanExtractInfo().getSourceInfoOid()[0]);
			extractInfoList.add(targetSourceInfo);
		}
		
		PlanExtractInfo sourceInfo = (PlanExtractInfo) getBean("planExtractInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
		List<String> sourceOid = new ArrayList<String>();
		
		for (int i = 0; i < bonusPlans.getSource().size(); i++) {
			PlanExtractReturnHierList source = bonusPlans.getSource().get(i);
			if (source.getReturnHierOid().contains("$pims:ct_plan_rltn")) {
				sourceOid.add(source.getReturnHierOid());
				sourceInfo.setTransactionMode(PlanExtractInfo.DELETE);
			}
		}
		if (sourceOid.size() > 0) {
			sourceInfo.setSourceInfoOid(sourceOid.toArray(new String[sourceOid.size()]));
			sourceInfo.setSourceInfoTarget("");
			extractInfoList.add(sourceInfo);
		}
		
		int i = 0;
		for (PlanExtractInfo extractInfo : extractInfoList) {
			if (extractInfo.getTransactionMode() == 1) {
				addBonusPlan(extractInfoList.get(i),request);
				i++;
			} else if (extractInfo.getTransactionMode() == 2) {
				deleteExtractId(extractInfoList.get(i),request);
				i++;
			}
		}
		
		/*
		 * Update generation
		 */
		List<SourceGeneration> sourceGenList = new ArrayList<SourceGeneration>();
		if (extractReturnHierMap.size() > 0) {
			PlanExtractInfo planInfo = (PlanExtractInfo) getBean("planExtractInfo");
			planInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
			
			
			for (Entry<String, PlanExtractReturnHierList> entry : extractReturnHierMap.entrySet()) {
				String key = entry.getKey();
				PlanExtractReturnHierList value = entry.getValue();
				SourceGeneration sourceGenObj = new SourceGeneration();
				sourceGenObj.setSourceGeneration(value.getReturnGeneration());
				sourceGenObj.setSourceOid(key);
				sourceGenList.add(sourceGenObj);
			}
				
			planInfo.setSourceInfoTarget(userContext.getPlanExtractInfo().getSourceInfoOid()[0]);
			planInfo.setSourceGeneration(sourceGenList.toArray(new SourceGeneration[sourceGenList.size()]));
			PlanExtractRequest planExtractRequest = (PlanExtractRequest) getBean("planExtractRequest");
			planExtractRequest.setSourceInfo(planInfo);
			planExtractRequest.setTransRefGUID("PlanHier");
			planExtractRequest.setTransType("100");
			planExtractRequest.setTransSubType("updategeneration");
			request.setPlanExtractRequest(planExtractRequest);
			try {
				// Invoke Plan Inclusion Web Service
				PlanExtract response = (PlanExtract) getStub().process(request);
				if (response != null && response.getPlanExtractResponse() != null && response.getPlanExtractResponse().getPlanHierReturn() != null) {
					if (response.getPlanExtractResponse().getPlanHierReturn().getReturnGeneration2() != null) {
						int index=0;
						for (ReturnGeneration returnGen : response.getPlanExtractResponse().getPlanHierReturn().getReturnGeneration2()) {
							if (returnGen.getReturnStatus().equals("no_update")) {
								PlanExtractReturnHierList hierList = extractReturnHierMap.get(returnGen.getReturnOid());
								FacesUtils.addErrorMessage("Generation for "+hierList.getReturnHierName()+" not updated ");
							} else if (returnGen.getReturnStatus().equals("success")) {
								FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
							}
							index++;
						}
					}
				} else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_data"));
				}
			} catch (Exception e) {
				e.printStackTrace();
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			}
		}
		setContextElements();
		FacesUtils.resetManagedBean("PlanInclusionBackingBean");
		return null;
	}
	
	/**
	 * Removes the Extract Id's
	 */
	private void deleteExtractId(PlanExtractInfo planExtractInfo, PlanExtract request) throws WebServiceException {

		PlanExtractRequest planExtractRequest = (PlanExtractRequest) getBean("planExtractRequest");
		planExtractRequest.setSourceInfo(planExtractInfo);
		planExtractRequest.setTransRefGUID("PlanHier");
		planExtractRequest.setTransType("100");
		planExtractRequest.setTransSubType("delete");
		
		request.setPlanExtractRequest(planExtractRequest);
		try {
			// Invoke Plan Inclusion Web Service
			PlanExtract response = (PlanExtract) getStub().process(request);
			if (response != null && response.getPlanExtractResponse() != null 
					&& response.getPlanExtractResponse().getPlanHierReturn() != null) {
				if (response.getPlanExtractResponse().getPlanHierReturn().getPlanHierDelete() != null) {
					int i=0;
					for (PlanHierDelete deleteHier : response.getPlanExtractResponse().getPlanHierReturn().getPlanHierDelete()) {
						deleteHier.setPlanHierStatus(response.getPlanExtractResponse().getPlanHierReturn().getPlanHierDelete()[i].getPlanHierStatus());
						if (deleteHier.getPlanHierStatus().equals("bad_oid")) {
							deleteHier.setPlanHierOid(response.getPlanExtractResponse().getPlanHierReturn().getPlanHierDelete()[i].getPlanHierOid());
							FacesUtils.addErrorMessage(deleteHier.getPlanHierStatus()+" while deleting Extract Id's " + targetValuesMap.get(deleteHier.getPlanHierOid())+" to Extract ID's" );
						}
						if (deleteHier.getPlanHierStatus().equals("deleted")) {
							FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
						}
						i++;
					}
				}
			} 
			else {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_data"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
		}
	}

	/**
	 * Add the Bonus Plans to the Extract ID's
	 */
	private void addBonusPlan(PlanExtractInfo planExtractInfo, PlanExtract request) throws WebServiceException {
		
		PlanExtractRequest planExtractRequest = (PlanExtractRequest) getBean("planExtractRequest");
		planExtractRequest.setSourceInfo(planExtractInfo);
		planExtractRequest.setTransRefGUID("PlanHier");
		planExtractRequest.setTransType("100");
		planExtractRequest.setTransSubType("add");
		request.setPlanExtractRequest(planExtractRequest);
		try {
			// Invoke Plan Inclusion Web Service
			PlanExtract response = (PlanExtract) getStub().process(request);
			if (response != null && response.getPlanExtractResponse() != null && response.getPlanExtractResponse().getPlanHierReturn() != null) {
				if (response.getPlanExtractResponse().getPlanHierReturn().getReturnExpandedHier() != null) {
					int i=0;
					for (PlanExtractExpandedHier expandHier : response.getPlanExtractResponse().getPlanHierReturn().getReturnExpandedHier()) {
						expandHier.setPlanHierStatus(response.getPlanExtractResponse().getPlanHierReturn().getReturnExpandedHier()[i].getPlanHierStatus());
						if (expandHier.getPlanHierStatus().equals("error")) {
							expandHier.setPlanOid(response.getPlanExtractResponse().getPlanHierReturn().getReturnExpandedHier()[i].getPlanOid());
							FacesUtils.addErrorMessage(expandHier.getPlanHierStatus()+" while adding Bonus plan " + sourceValuesMap.get(expandHier.getPlanOid())+" to Extract ID's" );
						} else if (expandHier.getPlanHierStatus().equals("added")) {
								FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
						}
						i++;
					}
				}
			} 
			else {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_data"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
		}
		
	}
	
	/**
	 * Sets values to the user context.
	 */
	private void setContextElements() {
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		
		PlanExtractInfo planExtractInfo = (PlanExtractInfo) getBean("planExtractInfo");
		planExtractInfo.setEnablePlanInclusion(true);
		planExtractInfo.setDiasbleOtherExtractTabs(false);
		planExtractInfo.setGroupIdName(userContext.getPlanExtractInfo().getGroupIdName());
		planExtractInfo.setEffectiveDate(userContext.getPlanExtractInfo().getEffectiveDate());
		planExtractInfo.setSourceInfoOid(userContext.getPlanExtractInfo().getSourceInfoOid());
		planExtractInfo.setSourceInfoTermination(userContext.getPlanExtractInfo().getSourceInfoTermination());
		sessionData.initPlanExtract(planExtractInfo);
	}
	
	/**
	 * Transfer Event triggers on transferring an item from on list to another
	 * list.
	 * 
	 * @param event
	 */
	public void onTransfer(TransferEvent event) {
		if (event.isAdd())
			setSubmitBtnDisabled(false);
		else if (event.isRemove()) {
			setBonusPlanId("");
			setBonusPlanName("");
			setGeneration("");
			selectedTargetItem = null;
			if (bonusPlans.getTarget().size() <= 1) {
				setSubmitBtnDisabled(true);
			} else
				setSubmitBtnDisabled(false);
		}
	}
	
	/**
	 * Sets the bonus plan Id/Name on the selection of the Bonus Plan in the
	 * list.
	 */
	public void onBonusPlanSelection() {
		
		selectedTargetItem =  FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("param");
		
		if (selectedTargetItem != null) {
			String[] selectedItems = selectedTargetItem.split("#");
			if (selectedItems != null && selectedItems.length >= 2) {
				if (extractReturnHierMap.containsKey(selectedItems[1])) {
					PlanExtractReturnHierList returnHierList = extractReturnHierMap.get(selectedItems[1]);
					String[] hierInfo = returnHierList.getReturnHierName().split(":");
					setBonusPlanId(hierInfo[1]);
					setBonusPlanName(hierInfo[0]);
					setGeneration(returnHierList.getReturnGeneration());
				} else {
					String[] hierInfo = selectedItems[0].split(":");
					setBonusPlanId(hierInfo[1]);
					setBonusPlanName(hierInfo[0]);
					if (selectedItems.length == 3)
						setGeneration(selectedItems[2]);
					else
						setGeneration(null);
				}
			}
		}
	}
	
	/**
	 * Value Change Event for the Generation changed by user.
	 */
	public void generationChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if (selectedTargetItem != null) {
			String[] selectedItems = selectedTargetItem.split("#");
			PlanExtractReturnHierList newHierList = new PlanExtractReturnHierList();
			newHierList.setReturnGeneration(event.getNewValue().toString());
			newHierList.setReturnHierOid(selectedItems[1]);
			newHierList.setReturnHierName(selectedItems[0]);

			if (extractReturnHierMap.size() > 0 && extractReturnHierMap.containsKey(newHierList.getReturnHierOid()))
				extractReturnHierMap.remove(newHierList.getReturnHierOid());
			
			extractReturnHierMap.put(newHierList.getReturnHierOid(), newHierList);
		}
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button. Cancels all the Result
	 * changes
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws WebServiceException 
	 */
	public String processCancel() throws WebServiceException {
		FacesUtils.resetManagedBean("PlanInclusionBackingBean");
		return "PLANINCLUSION";
	}
}