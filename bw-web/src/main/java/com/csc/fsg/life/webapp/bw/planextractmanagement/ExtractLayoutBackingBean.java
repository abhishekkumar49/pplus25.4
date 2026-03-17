package com.csc.fsg.life.webapp.bw.planextractmanagement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;


import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.primefaces.model.DualListModel;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtract;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractAvailableListReturnItem;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractInfo;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractOutputList;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractPlanHierReturn;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractRequest;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractSourceInfoUpdateList;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWBaseBackingBean;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;

/* Modifications: T0180, ENH1220P, ENH1281 */

/**
 * Basic backing bean for the ExtractLayout event.
 */
public class ExtractLayoutBackingBean extends BWBaseBackingBean implements LifeInitBean {
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ExtractLayout";

	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** Non-Business Object field for property groupId. */
	protected String groupId;
	/** Non-Business Object field for property effectiveDate. */
	protected String effectiveDate;
	private FacesErrorUtil errorUtil = null;
	
	private DualListModel<PlanExtractOutputList> fields;
	
	private PlanExtractPlanHierReturn planHierReturn;

	/**
	 * Returns the GroupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GroupId presentation only field.
	 * @see #setGroupId
	 */
	public String getGroupId()
	{
		return groupId;
	}
		
	/**
	 * Sets the GroupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GroupId presentation only field.
	 * @see #getGroupId
	 */
	public void setGroupId(String value)
	{
		groupId = value;
	}
	/**
	 * Returns the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffectiveDate presentation only field.
	 * @see #setEffectiveDate
	 */
	public String getEffectiveDate()
	{
		return effectiveDate;
	}
		
	/**
	 * Sets the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffectiveDate presentation only field.
	 * @see #getEffectiveDate
	 */
	public void setEffectiveDate(String value)
	{
		effectiveDate = value;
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
	 * @return the fields
	 */
	public DualListModel<PlanExtractOutputList> getFields() {
		return fields;
	}

	/**
	 * @param fields the fields to set
	 */
	public void setFields(DualListModel<PlanExtractOutputList> fields) {
		this.fields = fields;
	}

	/**
	 * @return the planHierReturn
	 */
	public PlanExtractPlanHierReturn getPlanHierReturn() {
		return planHierReturn;
	}

	/**
	 * @param planHierReturn the planHierReturn to set
	 */
	public void setPlanHierReturn(PlanExtractPlanHierReturn planHierReturn) {
		this.planHierReturn = planHierReturn;
	}

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 *             If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();
		submitAuthority = checkAuthority();
		
		initializePageElements();
		fetchPlanExtractData();
		setInitialized(true);	
	}

	/**
	 * Default constructor.
	 */
	public ExtractLayoutBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.planextractmanagement.ExtractLayout");
	}

	/**
	 * Fetch the input data for Plan Extract
	 * 
	 * @throws WebServiceException
	 */
	private void fetchPlanExtractData() throws WebServiceException {
		
		List<PlanExtractOutputList> source = new ArrayList<PlanExtractOutputList>();;
		List<PlanExtractOutputList> target = new ArrayList<PlanExtractOutputList>();
		
		fields = new DualListModel<PlanExtractOutputList>(source, target);
		
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		PlanExtract request = (PlanExtract) getBean("planExtract");
		
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		PlanExtractInfo sourceInfo = (PlanExtractInfo) getBean("planExtractInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
		if (userContext != null && userContext.getPlanExtractInfo() != null)
			sourceInfo.setSourceInfoOid(userContext.getPlanExtractInfo().getSourceInfoOid());
		
		PlanExtractRequest planExtractRequest = (PlanExtractRequest) getBean("planExtractRequest");
		planExtractRequest.setSourceInfo(sourceInfo);
		planExtractRequest.setTransRefGUID("PlanHier");
		planExtractRequest.setTransType("100");
		planExtractRequest.setTransSubType("getlayout");
		request.setPlanExtractRequest(planExtractRequest);
		try {
			// Invoke Extract Layout  Web Service
			PlanExtract response = (PlanExtract) getStub().process(request);
			if (response != null && response.getPlanExtractResponse() != null && response.getPlanExtractResponse().getPlanHierReturn() != null) {
				 if (response.getPlanExtractResponse().getPlanHierReturn().getReturnAvailableList() == null 
						 && response.getPlanExtractResponse().getPlanHierReturn().getReturnOutputList() == null) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("no_data"));
					} else {
						if (response.getPlanExtractResponse().getPlanHierReturn().getReturnAvailableList() != null)
							for (PlanExtractAvailableListReturnItem item :response.getPlanExtractResponse().getPlanHierReturn().getReturnAvailableList()) {
				    			PlanExtractOutputList list = new PlanExtractOutputList();
				    			list.setReturnClassName(item.getReturnClassName());
				    			list.setReturnFieldName(item.getReturnFieldName());
				    			list.setReturnItemType(item.getReturnItemType());
				    			list.setReturnStorage(item.getReturnStorage());
				    			list.setReturnPlanLink(item.getReturnPlanLink());
				    			list.setReturnClass(item.getReturnClass());
				    			list.setReturnField(item.getReturnField());
				    			list.setReturnItemFldPln(item.getReturnItemFldPln());
				    			source.add(list);
				    		}
						if (response.getPlanExtractResponse().getPlanHierReturn().getReturnOutputList() != null) {
							target.addAll((Arrays.asList(response.getPlanExtractResponse().getPlanHierReturn().getReturnOutputList())));
						}
					}
				}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
		}
	}

	/**
	 * Disable the remove All button if ExtractLayoutBackingBean.fields has a derived value.
	 */
	
	private void checkForDerivedValue(List<PlanExtractOutputList> extractOutputList) {
		for (PlanExtractOutputList outputList : extractOutputList) {
			if (outputList.getReturnField() != null 
					&& outputList.getReturnField().equalsIgnoreCase("derived_value")) {
				break;
			}
		}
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
		
		PlanExtractInfo sourceInfo = (PlanExtractInfo) getBean("planExtractInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
		if (userContext != null && userContext.getPlanExtractInfo() != null)
			sourceInfo.setSourceInfoOid(userContext.getPlanExtractInfo().getSourceInfoOid());
		List<PlanExtractSourceInfoUpdateList> updateList = new ArrayList<PlanExtractSourceInfoUpdateList>();
		
		for (PlanExtractOutputList targetList : fields.getTarget()) {
			PlanExtractSourceInfoUpdateList updateListObj = new PlanExtractSourceInfoUpdateList();
			if (targetList != null && targetList.getReturnItemFldPln() != null && targetList.getReturnItemFldPln().equalsIgnoreCase("fld")) {
				updateListObj.setUpdateClass(targetList.getReturnClass());
				updateListObj.setUpdateField(targetList.getReturnField());
				updateListObj.setUpdateItemType(targetList.getReturnItemFldPln());
				updateListObj.setUpdatePlanLink(targetList.getReturnPlanLink());
				updateList.add(updateListObj); 
			} else {
				updateListObj.setUpdateClass(targetList.getReturnClass());
				updateListObj.setUpdateField(targetList.getReturnField());
				updateListObj.setUpdateItemType(targetList.getReturnItemFldPln());
				updateListObj.setUpdatePlanRelation(targetList.getReturnPlanRelation());
				updateListObj.setUpdateGeneration(targetList.getReturnGeneration());
				updateList.add(updateListObj); 
			}
		}
		
		sourceInfo.setSourceInfoUpdateList(updateList);
		PlanExtractRequest planExtractRequest = (PlanExtractRequest) getBean("planExtractRequest");
		planExtractRequest.setSourceInfo(sourceInfo);
		planExtractRequest.setTransRefGUID("PlanHier");
		planExtractRequest.setTransType("100");
		planExtractRequest.setTransSubType("updatelayout");
		request.setPlanExtractRequest(planExtractRequest);
		try {
			// Invoke Extract Layout  Web Service
			PlanExtract response = (PlanExtract) getStub().process(request);
			if (response != null && response.getPlanExtractResponse() != null && response.getPlanExtractResponse().getPlanHierReturn() != null 
					&& response.getPlanExtractResponse().getPlanHierReturn().getPlanHierStatus().equalsIgnoreCase("updated")) {
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("ExtractLayoutBackingBean");
			} else {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
		}
		return null;
	}
	
	/**
	 * Disables the items in the list.
	 * 
	 * @param extractList
	 * @return
	 */
	public boolean isItemDisabled(PlanExtractOutputList extractList) {
		if (extractList.getReturnField().equalsIgnoreCase("derived_value"))
			return true;
		else
			return false;
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button. Cancels all the Result
	 * changes
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("ExtractLayoutBackingBean");
		return "EXTRACT_LAYOUT";
	}
}