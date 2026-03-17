package com.csc.fsg.life.webapp.bw.hierarchy;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.primefaces.event.DragDropEvent;
import org.primefaces.event.NodeExpandEvent;
import org.primefaces.event.NodeSelectEvent;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.hierarchy.bo.GroupPlanHierarchySourceInfo;
import com.csc.fsg.life.bw.hierarchy.bo.LOBHierarchy;
import com.csc.fsg.life.bw.hierarchy.bo.LOBHierarchyCompanyHier;
import com.csc.fsg.life.bw.hierarchy.bo.LOBHierarchyRequest;
import com.csc.fsg.life.bw.hierarchy.bo.LOBHierarchyReturn;
import com.csc.fsg.life.bw.hierarchy.bo.LOBHierarchyReturnHierarchy;
import com.csc.fsg.life.bw.hierarchy.bo.LOBHierarchySourceInfo;
import com.csc.fsg.life.bw.hierarchy.bo.LOBHierarchySourceInfoCoverage;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.security.authorization.permissions.PermissionsList;
import com.csc.fsg.life.security.authorization.resourceidentity.ButtonAclIdentity;
import com.csc.fsg.life.webapp.bw.common.BWBaseBackingBean;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.component.menu.BWMenuItem;
import com.csc.fsg.life.webapp.component.menu.MenuItem;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;

/* Modifications: T0180, PPLUS-635, PPLUS-634, ENH1220P, T0247 */

/**
 * Basic backing bean for the LOBHierarchyManagement event.
 *
 * @author hbhakuni
 */
public class LOBHierarchyManagementBackingBean extends BWBaseBackingBean
		implements LifeInitBean {
	
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "LOBHierarchyManagement";

	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	private HierarchyChangeStack allChanges = new HierarchyChangeStack();
	private FacesErrorUtil errorUtil = null;

	private Date effectiveDate;
	private String sourceCompany;
	private String targetCompany;
	private String sourceHierarchy;
	private String targetHierarchy;
	private String nodeType;
	private String aggregationID;
	private String aggregationName;
	private String hierarchyID;
	private String hierarchyName;
	private String company;
	private String covPlanID;
	private String statCompany;

	private TreeNode srcTreeModel = null;
	private TreeNode targetTreeModel = null;
	private TreeNode selectedNode;
	
	private boolean sourceCompanyDisabled = true;
	private boolean sourceHierarchyDisabled = true;
	private boolean targetHierarchyDisabled = true;
	private boolean srcTreeRendered;
	private boolean targetTreeRendered;

	private boolean newHierBtnDisabled = true;
	private boolean newAggregationBtnDisabled = true;
	private boolean viewBtnDisabled = true;
	private boolean modifyBtnDisabled = true;
	private boolean removeBtnDisabled = true;
	private boolean pasteBtnDisabled = true;
	private boolean copySelectionClicked = false;
	
	private String undoBtnDisabled = "true";
	private String submitBtnDisabled = "true";
	
	private boolean aggregationDialogVisible = false;
	private boolean hierarchyDialogVisible = false;
	private boolean planCodeDialogVisible = false;
	
	private LOBHierarchyCompanyHier[] companyHierList;
	private List<LOBHierarchyReturnHierarchy> lobHierList;
	private Collection<TreeNode> checkedPlanCodesNodes = null;
	private List<LOBHierarchySourceInfo> hierChangesSourceInfoList = new ArrayList<LOBHierarchySourceInfo>();
	private Set<String> cacheExpandedNodesKey = new HashSet<String>();
	
	private boolean disabledID;
	private boolean disabledName;
	private String hierarchyLabel;
	private String aggregationLabel;
	//private String viewMode;
	
	/**
	 * Constructor
	 */
	public LOBHierarchyManagementBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.hierarchy.LOBHierarchyManagement");
	}
	
	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();
		submitAuthority = checkAuthority();
		
		fetchLOBHierInitialData();
		// Set the Effective Date to the Current Date
		setEffectiveDate(new Date());
		setInitialized(true);
	}

	/**
	 * Returns the EffectiveDate presentation only field.
	 * 
	 * @return the EffectiveDate presentation only field.
	 */
	public Date getEffectiveDate()
	{
		return effectiveDate;
	}
		
	/**
	 * Sets the EffectiveDate presentation only field.
	 * 
	 * @param value the new value for the EffectiveDate presentation only field.
	 */
	public void setEffectiveDate(Date value)
	{
		effectiveDate = value;
	}

	/**
	 * Returns the SourceCompany presentation only field.
	 * 
	 * @return the SourceCompany presentation only field.
	 */
	public String getSourceCompany()
	{
		return sourceCompany;
	}
		
	/**
	 * Sets the SourceCompany presentation only field.
	 * 
	 * @param value the new value for the SourceCompany presentation only field.
	 */
	public void setSourceCompany(String value)
	{
		sourceCompany = value;
	}

	/**
	 * Returns the TargetCompany presentation only field.
	 * 
	 * @return the TargetCompany presentation only field.
	 */
	public String getTargetCompany()
	{
		return targetCompany;
	}
		
	/**
	 * Sets the TargetCompany presentation only field.
	 * 
	 * @param value the new value for the TargetCompany presentation only field.
	 */
	public void setTargetCompany(String value)
	{
		targetCompany = value;
	}

	/**
	 * Returns the SourceHierarchy presentation only field.
	 * 
	 * @return the SourceHierarchy presentation only field.
	 */
	public String getSourceHierarchy()
	{
		return sourceHierarchy;
	}
		
	/**
	 * Sets the SourceHierarchy presentation only field.
	 * 
	 * @param value the new value for the SourceHierarchy presentation only field.
	 */
	public void setSourceHierarchy(String value)
	{
		sourceHierarchy = value;
	}

	/**
	 * Returns the TargetHierarchy presentation only field.
	 * 
	 * @return the TargetHierarchy presentation only field.
	 */
	public String getTargetHierarchy()
	{
		return targetHierarchy;
	}
		
	/**
	 * Sets the TargetHierarchy presentation only field.
	 * 
	 * @param value the new value for the TargetHierarchy presentation only field.
	 */
	public void setTargetHierarchy(String value)
	{
		targetHierarchy = value;
	}
	
	/**
	 * @return the nodeType
	 */
	public String getNodeType() {
		return nodeType;
	}

	/**
	 * @param nodeType the nodeType to set
	 */
	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}
	
	/**
	 * @return the aggregationID
	 */
	public String getAggregationID() {
		return aggregationID;
	}

	/**
	 * @param aggregationID the aggregationID to set
	 */
	public void setAggregationID(String aggregationID) {
		this.aggregationID = aggregationID;
	}

	/**
	 * @return the aggregationName
	 */
	public String getAggregationName() {
		return aggregationName;
	}

	/**
	 * @param aggregationName the aggregationName to set
	 */
	public void setAggregationName(String aggregationName) {
		this.aggregationName = aggregationName;
	}

	/**
	 * @return the hierarchyID
	 */
	public String getHierarchyID() {
		return hierarchyID;
	}

	/**
	 * @param hierarchyID the hierarchyID to set
	 */
	public void setHierarchyID(String hierarchyID) {
		this.hierarchyID = hierarchyID;
	}

	/**
	 * @return the hierarchyName
	 */
	public String getHierarchyName() {
		return hierarchyName;
	}

	/**
	 * @param hierarchyName the hierarchyName to set
	 */
	public void setHierarchyName(String hierarchyName) {
		this.hierarchyName = hierarchyName;
	}

	/**
	 * @return the company
	 */
	public String getCompany() {
		return company;
	}

	/**
	 * @param company the company to set
	 */
	public void setCompany(String company) {
		this.company = company;
	}

	/**
	 * @return the covPlanID
	 */
	public String getCovPlanID() {
		return covPlanID;
	}

	/**
	 * @param covPlanID the covPlanID to set
	 */
	public void setCovPlanID(String covPlanID) {
		this.covPlanID = covPlanID;
	}

	/**
	 * @return the statCompany
	 */
	public String getStatCompany() {
		return statCompany;
	}

	/**
	 * @param statCompany the statCompany to set
	 */
	public void setStatCompany(String statCompany) {
		this.statCompany = statCompany;
	}

	/**
	 * @return the srcTreeModel
	 */
	public TreeNode getSrcTreeModel() {
		return srcTreeModel;
	}

	/**
	 * @param srcTreeModel the srcTreeModel to set
	 */
	public void setSrcTreeModel(TreeNode srcTreeModel) {
		this.srcTreeModel = srcTreeModel;
	}

	/**
	 * @return the targetTreeModel
	 */
	public TreeNode getTargetTreeModel() {
		return targetTreeModel;
	}

	/**
	 * @param targetTreeModel the targetTreeModel to set
	 */
	public void setTargetTreeModel(TreeNode targetTreeModel) {
		this.targetTreeModel = targetTreeModel;
	}
	
	/**
	 * @return the sourceCompanyDisabled
	 */
	public boolean isSourceCompanyDisabled() {
		return sourceCompanyDisabled;
	}

	/**
	 * @param sourceCompanyDisabled the sourceCompanyDisabled to set
	 */
	public void setSourceCompanyDisabled(boolean sourceCompanyDisabled) {
		this.sourceCompanyDisabled = sourceCompanyDisabled;
	}

	/**
	 * @return the sourceHierarchyDisabled
	 */
	public boolean isSourceHierarchyDisabled() {
		return sourceHierarchyDisabled;
	}

	/**
	 * @param sourceHierarchyDisabled the sourceHierarchyDisabled to set
	 */
	public void setSourceHierarchyDisabled(boolean sourceHierarchyDisabled) {
		this.sourceHierarchyDisabled = sourceHierarchyDisabled;
	}

	/**
	 * @return the targetHierarchyDisabled
	 */
	public boolean isTargetHierarchyDisabled() {
		return targetHierarchyDisabled;
	}

	/**
	 * @param targetHierarchyDisabled the targetHierarchyDisabled to set
	 */
	public void setTargetHierarchyDisabled(boolean targetHierarchyDisabled) {
		this.targetHierarchyDisabled = targetHierarchyDisabled;
	}
	
	/**
	 * @return the srcTreeRendered
	 */
	public boolean isSrcTreeRendered() {
		return srcTreeRendered;
	}

	/**
	 * @param srcTreeRendered the srcTreeRendered to set
	 */
	public void setSrcTreeRendered(boolean srcTreeRendered) {
		this.srcTreeRendered = srcTreeRendered;
	}

	/**
	 * @return the targetTreeRendered
	 */
	public boolean isTargetTreeRendered() {
		return targetTreeRendered;
	}

	/**
	 * @param targetTreeRendered the targetTreeRendered to set
	 */
	public void setTargetTreeRendered(boolean targetTreeRendered) {
		this.targetTreeRendered = targetTreeRendered;
	}

	/**
	 * @return the newHierBtnDisabled
	 */
	public boolean isNewHierBtnDisabled() {
		return newHierBtnDisabled;
	}

	/**
	 * @param newHierBtnDisabled the newHierBtnDisabled to set
	 */
	public void setNewHierBtnDisabled(boolean newHierBtnDisabled) {
		this.newHierBtnDisabled = newHierBtnDisabled;
	}

	/**
	 * @return the newAggregationBtnDisabled
	 */
	public boolean isNewAggregationBtnDisabled() {
		return newAggregationBtnDisabled;
	}

	/**
	 * @param newAggregationBtnDisabled the newAggregationBtnDisabled to set
	 */
	public void setNewAggregationBtnDisabled(boolean newAggregationBtnDisabled) {
		this.newAggregationBtnDisabled = newAggregationBtnDisabled;
	}
	
	/**
	 * @return the viewBtnDisabled
	 */
	public boolean isViewBtnDisabled() {
		return viewBtnDisabled;
	}

	/**
	 * @param viewBtnDisabled the viewBtnDisabled to set
	 */
	public void setViewBtnDisabled(boolean viewBtnDisabled) {
		this.viewBtnDisabled = viewBtnDisabled;
	}
	
	/**
	 * @return the modifyBtnDisabled
	 */
	public boolean isModifyBtnDisabled() {
		return modifyBtnDisabled;
	}

	/**
	 * @param modifyBtnDisabled the modifyBtnDisabled to set
	 */
	public void setModifyBtnDisabled(boolean modifyBtnDisabled) {
		this.modifyBtnDisabled = modifyBtnDisabled;
	}
	
	/**
	 * @return the removeBtnDisabled
	 */
	public boolean isRemoveBtnDisabled() {
		return removeBtnDisabled;
	}

	/**
	 * @param removeBtnDisabled the removeBtnDisabled to set
	 */
	public void setRemoveBtnDisabled(boolean removeBtnDisabled) {
		this.removeBtnDisabled = removeBtnDisabled;
	}
	
	/**
	 * @return the pasteBtnDisabled
	 */
	public boolean isPasteBtnDisabled() {
		return pasteBtnDisabled;
	}

	/**
	 * @param set the pasteBtnDisabled 
	 */
	public void setPasteBtnDisabled(boolean pasteBtnDisabled) {
		this.pasteBtnDisabled = pasteBtnDisabled;
	}

	/**
	 * @return the undoBtnDisabled
	 */
	public String getUndoBtnDisabled() {
		if(!allChanges.isEmpty()){
			undoBtnDisabled = "false";
		}else{
			undoBtnDisabled = "true";
		}
		return undoBtnDisabled;
	}
	
	/**
	 * @param undoBtnDisabled the undoBtnDisabled to set
	 */
	public void setUndoBtnDisabled(String undoBtnDisabled) {
		this.undoBtnDisabled = undoBtnDisabled;
	}
	
	/**
	 * @return the submitBtnDisabled
	 */
	public String getSubmitBtnDisabled() {
		if(hierChangesSourceInfoList.size() > 0 || !allChanges.isEmpty()){
			submitBtnDisabled = "false";
		}else{
			submitBtnDisabled = "true";
		}
		return submitBtnDisabled;
	}
	
	/**
	 * @param submitBtnDisabled the submitBtnDisabled to set
	 */
	public void setSubmitBtnDisabled(String submitBtnDisabled) {
		this.submitBtnDisabled = submitBtnDisabled;
	}

	/**
	 * @return the aggregationDialogVisible
	 */
	public boolean isAggregationDialogVisible() {
		return aggregationDialogVisible;
	}

	/**
	 * @param aggregationDialogVisible the aggregationDialogVisible to set
	 */
	public void setAggregationDialogVisible(boolean aggregationDialogVisible) {
		this.aggregationDialogVisible = aggregationDialogVisible;
	}

	/**
	 * @return the hierarchyDialogVisible
	 */
	public boolean isHierarchyDialogVisible() {
		return hierarchyDialogVisible;
	}

	/**
	 * @param hierarchyDialogVisible the hierarchyDialogVisible to set
	 */
	public void setHierarchyDialogVisible(boolean hierarchyDialogVisible) {
		this.hierarchyDialogVisible = hierarchyDialogVisible;
	}

	/**
	 * @return the planCodeDialogVisible
	 */
	public boolean isPlanCodeDialogVisible() {
		return planCodeDialogVisible;
	}

	/**
	 * @param planCodeDialogVisible the planCodeDialogVisible to set
	 */
	public void setPlanCodeDialogVisible(boolean planCodeDialogVisible) {
		this.planCodeDialogVisible = planCodeDialogVisible;
	}

	/**
	 * @return A flag indicating whether the node selector (i.e. checkboxes) in
	 *         any node of the source tree has been checked.
	 */
	public boolean isAtLeastOneSourceTreeCheckboxChecked()
	{
		return checkedPlanCodesNodes != null && checkedPlanCodesNodes.size() > 0;
	}
	
	 /**
	 * @return the companyHierList
	 */
	public LOBHierarchyCompanyHier[] getCompanyHierList() {
		return companyHierList;
	}

	/**
	 * @param companyHierList the companyHierList to set
	 */
	public void setCompanyHierList(LOBHierarchyCompanyHier[] companyHierList) {
		this.companyHierList = companyHierList;
	}
	
	/**
	 * @return the disabledID
	 */
	public boolean isDisabledID() {
		return disabledID;
	}

	/**
	 * @param disabledID the disabledID to set
	 */
	public void setDisabledID(boolean disabledID) {
		this.disabledID = disabledID;
	}

	/**
	 * @return the disabledName
	 */
	public boolean isDisabledName() {
		return disabledName;
	}

	/**
	 * @param disabledName the disabledName to set
	 */
	public void setDisabledName(boolean disabledName) {
		this.disabledName = disabledName;
	}
	
	/**
	 * @return the hierarchyLabel
	 */
	public String getHierarchyLabel() {
		return hierarchyLabel;
	}

	/**
	 * @param hierarchyLabel the hierarchyLabel to set
	 */
	public void setHierarchyLabel(String hierarchyLabel) {
		this.hierarchyLabel = hierarchyLabel;
	}

	/**
	 * @return the aggregationLabel
	 */
	public String getAggregationLabel() {
		return aggregationLabel;
	}

	/**
	 * @param aggregationLabel the aggregationLabel to set
	 */
	public void setAggregationLabel(String aggregationLabel) {
		this.aggregationLabel = aggregationLabel;
	}
	
	/**
	 * @return the viewMode
	 *//*
	public String getViewMode() {
		return viewMode;
	}

	*//**
	 * @param viewMode the viewMode to set
	 *//*
	public void setViewMode(String viewMode) {
		this.viewMode = viewMode;
	}*/
	
	/**
	 * Build list of choices for company.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyOptions()
	{
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// Add blank value
		selectItemsList.add(new SelectItem("", ""));
		if (companyHierList != null) {
			// create a JSF select item for each value
			for (int i = 0; i < companyHierList.length; i++) {
				selectItemsList.add(new SelectItem(companyHierList[i].getHierOid(),companyHierList[i].getHierLabel()));
			}
		}
		return selectItemsList;
	}

	/**
	 * Build list of choices for targetHierarchy.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTargetHierarchyOptions()
	{
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// Add blank value
		selectItemsList.add(new SelectItem("", ""));
		// Add the value "New Coverage Hierarchy", if user wants to add New Coverage Hierarchy
		//selectItemsList.add(new SelectItem("NCH", "New Coverage Hierarchy"));
		
		if (lobHierList != null  && lobHierList.size() > 0) {
			// create a JSF select item for each value
			for (int i = 0; i < lobHierList.size(); i++) {
				selectItemsList.add(new SelectItem(lobHierList.get(i).getHierObj(),lobHierList.get(i).getHierName()));
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Value Change Event for the target company changed by user.
	 */
	public void onTargetCompanyChange(ValueChangeEvent event) {
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
			return;
		}
		updateViewState((String) event.getNewValue(), true);
		disableButtons();
		setFieldChangeInd(true);
		hierChangesSourceInfoList.clear();
		cacheExpandedNodesKey.clear();
	}
	
	/**
	 * Value Change Event for the target hierarchy changed by user.
	 */
	public void onTargetHierarchyChange(ValueChangeEvent event) {
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
			return;
		}
		updateViewState((String) event.getNewValue(), false);
		disableButtons();
		hierChangesSourceInfoList.clear();
		cacheExpandedNodesKey.clear();
	}
	
	/**
	 * Update the page/view state, on changing either the Target Company or the Target Hierarchy
	 * 
	 * @param targetValue
	 * 		  new value selected by the User
	 * @param isTargetCompanyChanged
	 * 		  true if target company changed or false if target hierarchy changed
	 */
	private void updateViewState(String targetValue, boolean isTargetCompanyChanged){
		
		if (isTargetCompanyChanged) {
			setTargetCompany(targetValue);
			setTargetHierarchy("");
			setSourceCompany(targetValue);
			setTargetTreeRendered(false);
			setSrcTreeRendered(false);
			try {
				if (targetValue != null && !targetValue.equals("")) {
					setTargetHierarchyDisabled(false);
					setSourceCompanyDisabled(false);
					setNewHierBtnDisabled(false);
					fetchLOBHierList();
				} else {
					setTargetHierarchyDisabled(true);
					setSourceCompanyDisabled(true);
					setNewHierBtnDisabled(true);
				}
			} catch (WebServiceException e) {
				e.printStackTrace();
			}
		} else {
			setTargetHierarchy(targetValue);
			if (targetValue != null && !targetValue.equals("")) {
				setTargetTreeRendered(true);
				setSrcTreeRendered(true);
				buildTargetTreeRootNode();
				buildSourceTree();
			}else{
				setTargetTreeRendered(false);
				setSrcTreeRendered(false);
			}
		}
	}
	
	/**
	 * Value Change Event for the source company changed by user.
	 */
	public void onSourceCompanyChange(ValueChangeEvent event) {
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			 event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			 event.queue();
			 return;
		} 
		if (!event.getNewValue().toString().equals("")) {
			setSourceCompany((String) event.getNewValue());
			setTargetTreeRendered(true);
			setSrcTreeRendered(true);
			setViewBtnDisabled(true);
			buildSourceTree();
		} else {
			setSrcTreeRendered(false);
		}
	}
	
	/**
	 * Respond to a click on the <em>Undo</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String undo() {
		try {
			HierarchyChange change = allChanges.pop();
			change.rollback();
		} catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
		}
		return null;
	}
	
	/**
	 * Fetch the LOB Hierarchy Initial Data
	 * 
	 * @throws WebServiceException
	 */
	private void fetchLOBHierInitialData() throws WebServiceException {

		LOBHierarchy request = (LOBHierarchy) getBean("lobHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		LOBHierarchySourceInfo sourceInfo = (LOBHierarchySourceInfo) getBean("lobHierarchySourceInfo");
		sourceInfo.setTransactionMode(0);		
		LOBHierarchyRequest lobHierRequest = (LOBHierarchyRequest) getBean("lobHierarchyRequest");
		lobHierRequest.setSourceInfo(sourceInfo);
		lobHierRequest.setTransSubType("initial");
		request.setLobHierarchyRequest(lobHierRequest);
		try {
			// Invoke LOB Hierarchy Initial Web Service
			LOBHierarchy response = (LOBHierarchy) getStub().process(
					request);
			if(response != null && response.getLobHierarchyResponse() != null){
				companyHierList = response.getLobHierarchyResponse().getLobHierReturn().getCompanyHierList();
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 * Fetch the LOB Hierarchy List based on the selected target company
	 * 
	 * @throws WebServiceException
	 */
	private void fetchLOBHierList() throws WebServiceException {

		LOBHierarchy request = (LOBHierarchy) getBean("lobHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		LOBHierarchySourceInfo sourceInfo = (LOBHierarchySourceInfo) getBean("lobHierarchySourceInfo");
		LOBHierarchyRequest lobHierRequest = (LOBHierarchyRequest) getBean("lobHierarchyRequest");
		
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid(getTargetCompany());
		
		lobHierRequest.setSourceInfo(sourceInfo);
		lobHierRequest.setTransSubType("gethierarchy");
		request.setLobHierarchyRequest(lobHierRequest);
		try {
			// Invoke LOB Hierarchy Get Hierarchy Web Service
			LOBHierarchy response = (LOBHierarchy) getStub().process(
					request);
			lobHierList = null;
			if(response != null && response.getLobHierarchyResponse() != null && response.getLobHierarchyResponse().getLobHierReturn()!=null && response.getLobHierarchyResponse().getLobHierReturn().getReturnHierList()!=null){
				lobHierList = new ArrayList(Arrays.asList(response.getLobHierarchyResponse().getLobHierReturn().getReturnHierList()));
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 * Build Target Tree (LOB Hierarchy) Root Node
	 */
	private void buildTargetTreeRootNode() {
		
		String selectedLOBHier = null;
		if(lobHierList != null){
			for (int i = 0; i < lobHierList.size(); i++) {
				if(lobHierList.get(i).getHierObj().equalsIgnoreCase(getTargetHierarchy())){
					selectedLOBHier = lobHierList.get(i).getHierName();
				}
			}
		}
		DefaultTreeNode root = new DefaultTreeNode();
		// Set the Root LOB Hierarchy node
		HierarchyNodeData rootData = new HierarchyNodeData(getTargetHierarchy(),selectedLOBHier,"LOBHIER");
		DefaultTreeNode lobHierNode = new DefaultTreeNode(HierarchyNodeData.LOB_HIERARCHY, rootData, root);
		// If the node has children, then add the dummy child to indicate that it is not the leaf node.
		// The children of the node will be retrieved later on during the expansion of this node.
		HierarchyHelper.addDummyChildNode(lobHierNode);
		rootData.setHasChildren(true);
		setTargetTreeModel(root);
	}
	
	/**
	 * Build Source Tree as a list of all the available Coverage Plan Codes.
	 */
	private void buildSourceTree() {
		LOBHierarchyReturn lobHierReturn = fetchAvailablePlanCodes(null, "1");
		if (lobHierReturn != null) {
			DefaultTreeNode root = new DefaultTreeNode();
			HierarchyNodeData rootData = new HierarchyNodeData(
					lobHierReturn.getParent(),
					lobHierReturn.getParentDisplay(), HierarchyNodeData.COVERAGE_PLAN_HIERARCHY);
			DefaultTreeNode covPlanNode = new DefaultTreeNode(HierarchyNodeData.COVERAGE_PLAN_HIERARCHY, rootData, root);
			addPlanCodeNodesInSourceTree(covPlanNode, lobHierReturn,
					((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount());
			setSrcTreeModel(root);
		}
	}

	/**
	 * Add the fetched coverage plan codes in the source hierarchy.
	 * 
	 * @param parentNode
	 *            node in which the child nodes needs to be added as its
	 *            subordinates.
	 * @param lobHierReturn
	 *            contains an array having the list of all the Plan Codes.
	 * @param lastNodeIndex
	 *            Maximum Index of the node which could be fetched.
	 */
	private void addPlanCodeNodesInSourceTree(TreeNode parentNode, LOBHierarchyReturn lobHierReturn, String lastNodeIndex) {
		if (lobHierReturn != null && lobHierReturn.getReturnHierList() != null) {
			for (int i = 0; i < lobHierReturn.getReturnHierList().length; i++) {
				HierarchyNodeData data = new HierarchyNodeData(
						lobHierReturn.getReturnHierList()[i].getHierObj(),
						lobHierReturn.getReturnHierList()[i].getHierName(),
						HierarchyNodeData.LOB_PLAN_CODE);
				new DefaultTreeNode(HierarchyNodeData.LOB_PLAN_CODE, data, parentNode);
				
				if (lobHierReturn.getReturnHierList()[i].getRowGraphic().equalsIgnoreCase("idi_greenpea")){
					data.setPlanCodeInSelectedHier(true);
				} else if(lobHierReturn.getReturnHierList()[i].getRowGraphic().equalsIgnoreCase("idi_yellowpea")){
					data.setPlanCodeInAnyHier(true);
				}
			} // End For loop.
			
			if (lobHierReturn.getMoreIndicator() != null && lobHierReturn.getMoreIndicator().equalsIgnoreCase("yes")) {
				// Add the dummy child node, which indicates there are more child nodes, on clicking of
				// which the next set of child nodes of the parent of the dummy child node will be fetched.
				String nodeKey = HierarchyNodeData.MORE_ROWS_INDICATOR_NODE + String.valueOf(Long.valueOf(lastNodeIndex) + 1);
				HierarchyNodeData moreNodedata = new HierarchyNodeData(
						nodeKey, HierarchyNodeData.LOAD_MORE_ROWS,
						HierarchyNodeData.MORE_ROWS_IND);
				DefaultTreeNode moreIndChildNode = new DefaultTreeNode(HierarchyNodeData.MORE_ROWS_IND, moreNodedata, parentNode);
				HierarchyHelper.addDummyChildNode(moreIndChildNode);
				moreNodedata.setHasChildren(true);
			}
		}
	}
	
	/**
	 * Fetch all the Available Coverage Plan Codes.
	 * 
	 * @param parentNode
	 *            node in which child nodes needs to be appended as its
	 *            subordinates
	 * @param firstNodeIndex
	 *            Index of the first node from which the next set of child nodes
	 *            need to be fetched.
	 * 
	 * @return LOBHierarchyReturn contains an array which have the list of all
	 *         the Plan Codes
	 */
	private LOBHierarchyReturn fetchAvailablePlanCodes(TreeNode parentNode, String firstNodeIndex) {

		LOBHierarchy request = (LOBHierarchy) getBean("lobHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		LOBHierarchySourceInfo sourceInfo = (LOBHierarchySourceInfo) getBean("lobHierarchySourceInfo");
		LOBHierarchyRequest lobHierRequest = (LOBHierarchyRequest) getBean("lobHierarchyRequest");
		
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid(getSourceCompany());
		sourceInfo.setSourceInfoHierSlct(getTargetHierarchy());
		
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		long lastRowIndex = 0L;
		if (parentNode == null) {
			sourceInfo.setSourceInfoFirst(firstNodeIndex);
			sourceInfo.setSourceInfoLast(maxRecordCount);
		} else {
			lastRowIndex = Long.valueOf(firstNodeIndex) + Long.valueOf(maxRecordCount) - 1;
			sourceInfo.setSourceInfoFirst(firstNodeIndex);
			sourceInfo.setSourceInfoLast(Long.valueOf(lastRowIndex).toString());
		}
		
		lobHierRequest.setSourceInfo(sourceInfo);
		lobHierRequest.setTransSubType("getavailable");
		request.setLobHierarchyRequest(lobHierRequest);
		try {
			// Invoke LOB Hierarchy Get Hierarchy Web Service
			LOBHierarchy response = (LOBHierarchy) getStub().process(request);
			if (response != null && response.getLobHierarchyResponse() != null) {
				if (parentNode != null) {
					addPlanCodeNodesInSourceTree(parentNode, response.getLobHierarchyResponse().getLobHierReturn(), 
							Long.valueOf(lastRowIndex).toString());
					return null;
				}
				return response.getLobHierarchyResponse().getLobHierReturn();
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return null;
	}
	
	/**
	 * Respond to user clicking on the Target tree in order to expand or collapse a node.<br>
	 * The action taken in response will set a flag to prevent further automatic
	 * expansion of all tree nodes.
	 * 
	 * @param nodeExpandedEvent
	 *        The JSF-fired event encapsulating information associated with a
	 *        tree node being expanded or collapsed.
	 */
	public void onNodeExpand(NodeExpandEvent nodeExpandedEvent) {

		// get the model node of this node.
		TreeNode expandedTreeModelNode = nodeExpandedEvent.getTreeNode();
		if (expandedTreeModelNode != null) {
			HierarchyNodeData data = (HierarchyNodeData) expandedTreeModelNode.getData();
			if (!data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.COVERAGE_PLAN_HIERARCHY)) {
				// Fetch the child nodes only if the node has already been added
				// to the database.
				if (!data.getNodeKey().contains(HierarchyNodeData.NEW_NODE)) {
					// If the parent node has been expanded earlier, skip
					// fetching the child nodes again.
					if (!cacheExpandedNodesKey.contains(data.getNodeKey())) {
						fetchChildNodes(expandedTreeModelNode, "1");
						cacheExpandedNodesKey.add(data.getNodeKey());
					}
				}
			}
		}
	}
	
	/**
	 * Respond to user selecting a node in the source tree.<br>
	 * 
	 * @param nodeSelectedEvent
	 *        The JSF-fired event encapsulating information associated with a
	 *        tree node being selected.
	 */
	public void onSourceTreeNodeSelection(NodeSelectEvent nodeSelectedEvent) {
		TreeNode selectedNode = nodeSelectedEvent.getTreeNode();
		HierarchyNodeData data = (HierarchyNodeData) selectedNode.getData();
		// If the node is more indicator node.
		if (data.getNodeKey().contains(HierarchyNodeData.MORE_ROWS_INDICATOR_NODE))
			addMoreChildNodes(selectedNode.getParent(), data);
	}
	
	/**
	 * Respond to user selecting a node in the target tree.<br>
	 * 
	 * @param nodeSelectedEvent
	 *        The JSF-fired event encapsulating information associated with a
	 *        tree node being selected.
	 */
	public void onTargetTreeNodeSelection(NodeSelectEvent nodeSelectedEvent) {
		
		HierarchyNodeData data = (HierarchyNodeData) nodeSelectedEvent.getTreeNode().getData();
		// If the node is more indicator node.
		if (data.getNodeKey().contains(HierarchyNodeData.MORE_ROWS_INDICATOR_NODE))
			addMoreChildNodes(nodeSelectedEvent.getTreeNode().getParent(), data);
		else {
			if (selectedNode != null) {
				selectedNode.setSelected(false);
				((HierarchyNodeData)selectedNode.getData()).setLocated(false);
				selectedNode = null;
			}
			// Get the model node of this node.
			selectedNode = nodeSelectedEvent.getTreeNode();
			selectedNode.setSelected(true);
			// First check if the node is either dropped or added in the Target
			// Hierarchy and node is not of type "LOBHIER" or "AGGREGATION ", then
			// all the buttons, in the Right of the Target Hierarchy, should be disabled.
			if (data.isDroppedOrAdded()
					&& !(data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.LOB_HIERARCHY) || data.getNodeFace()
							.equalsIgnoreCase(HierarchyNodeData.AGGREGATION))) {
				disableButtons();
			} else if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.LOB_HIERARCHY)) {
				setViewBtnDisabled(false);
				setNewAggregationBtnDisabled(false);
				setModifyBtnDisabled(false);
				setRemoveBtnDisabled(false);
				setNodeType("LOB Hierarchy");
			} else if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION)) {
				setViewBtnDisabled(false);
				setNewAggregationBtnDisabled(false);
				setModifyBtnDisabled(false);
				setRemoveBtnDisabled(false);
				setNodeType("Aggregation");
			} else if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.LOB_PLAN_CODE)) {
				setViewBtnDisabled(false);
				setNewAggregationBtnDisabled(true);
				setModifyBtnDisabled(false);
				setRemoveBtnDisabled(false);
				setNodeType("lob");
			} else if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.MORE_ROWS_IND)) {
				setViewBtnDisabled(true);
				setNewAggregationBtnDisabled(true);
				setModifyBtnDisabled(true);
				setRemoveBtnDisabled(true);
			}
		}
		if (copySelectionClicked){
			setPasteBtnDisabled(false);
		}
	}
	
	/**
	 * Add the child nodes on clicking of the More Node.
	 * 
	 * @param parentNode
	 * @param data
	 */
	private void addMoreChildNodes(TreeNode parentNode, HierarchyNodeData data) {
		String nextNodeIndex = data.getNodeKey().split(":")[1];
		HierarchyHelper.removeChild(parentNode, data.getNodeKey());
		HierarchyNodeData parentData = (HierarchyNodeData) parentNode.getData();
		if (parentData != null
				&& parentData.getNodeFace().equalsIgnoreCase(HierarchyNodeData.COVERAGE_PLAN_HIERARCHY))
			fetchAvailablePlanCodes(parentNode, nextNodeIndex);
		else
			fetchChildNodes(parentNode, nextNodeIndex);
	}
	
	/**
	 * Disable all the buttons placed in the right of the Target Tree
	 */
	private void disableButtons(){
		setViewBtnDisabled(true);
		setNewAggregationBtnDisabled(true);
		setModifyBtnDisabled(true);
		setRemoveBtnDisabled(true);
	}
	
	/**
	 * Respond to user's dropping of a tree node in the right tree.
	 * 
	 * @param event
	 *        The JSF-fired event encapsulating information associated with a
	 *        tree node being dropped.
	 */
	public void onNodeDrop(DragDropEvent event)
	{
		TreeNode dragSourceNode = null;
        TreeNode dropTargetNode = null;
        String draggedFromTreeId = null;
		String droppedOnTreeId = null;
        
		String dragNodePath[] = event.getDragId().split(":");
		
		if (dragNodePath.length == 4) {
			draggedFromTreeId = dragNodePath[1];
			if (draggedFromTreeId != null && draggedFromTreeId.equals("sourceTree")) 
				dragSourceNode = HierarchyHelper.findTreeNode(srcTreeModel, dragNodePath[2]);
			else if (draggedFromTreeId != null && draggedFromTreeId.equals("targetTree")) 
				dragSourceNode = HierarchyHelper.findTreeNode(targetTreeModel, dragNodePath[2]);
		}
			
		String dropNodePath[] = event.getDropId().split(":");
		if (dropNodePath.length == 4) {
			droppedOnTreeId = dropNodePath[1];
			dropTargetNode = HierarchyHelper.findTreeNode(targetTreeModel, dropNodePath[2]);
		}
			
		try {
			HierarchyChange change = new HierarchyChange(errorUtil);
			change.execute(dragSourceNode, dropTargetNode, null, true);
			if (draggedFromTreeId != null && draggedFromTreeId.equals(droppedOnTreeId)) {
				// Moved within the Target Tree
				change.setTypeOfChange(HierarchyChange.RIGHT_TO_RIGHT);
			} else {
				// Moved from Source Tree to the Target Tree
				change.setTypeOfChange(HierarchyChange.LEFT_TO_RIGHT);
			}
			saveHierarchyChange(change);
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}
	}
	
	/**
	 * Save the given <em>change</em> to be used later to support functions
	 * associated with <em>Undo</em> and <em>Submit</em> buttons.
	 * 
	 * @param change
	 *        The change to be saved.
	 */
	public void saveHierarchyChange(HierarchyChange change) {
		allChanges.push(change);
	}
	
	/**
	 * Fetch the Child Nodes Data.
	 * 
	 * @param parentNode
	 *            node whose child nodes need to be fetched.
	 * @param firstNodeIndex
	 *            Index of the first node from which the next set of child nodes
	 *            need to be fetched.
	 * @return LOBHierarchyReturn contains an array which have the list of all
	 *         the Plan Codes.
	 */
	private LOBHierarchyReturn fetchChildNodes(TreeNode parentNode, String firstNodeIndex){
		
		LOBHierarchy request = (LOBHierarchy) getBean("lobHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		LOBHierarchySourceInfo sourceInfo = (LOBHierarchySourceInfo) getBean("lobHierarchySourceInfo");

		LOBHierarchyRequest lobHierRequest = (LOBHierarchyRequest) getBean("lobHierarchyRequest");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid(((HierarchyNodeData)parentNode.getData()).getNodeKey());
		
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		long lastRowIndex = Long.valueOf(firstNodeIndex) + Long.valueOf(maxRecordCount) - 1;
		
		sourceInfo.setSourceInfoFirst(firstNodeIndex);
		sourceInfo.setSourceInfoLast(Long.valueOf(lastRowIndex).toString());
		
		lobHierRequest.setSourceInfo(sourceInfo);
		lobHierRequest.setTransSubType("expandhierarchy");
		request.setLobHierarchyRequest(lobHierRequest);
		try {
			// Invoke Expand Hierarchy Web Service which returns the child node/nodes
			LOBHierarchy response = (LOBHierarchy) getStub().process(request);
			if (response != null && response.getLobHierarchyResponse() != null){
				addChildNodes(parentNode, response.getLobHierarchyResponse().getLobHierReturn(), Long.valueOf(lastRowIndex).toString());
				return response.getLobHierarchyResponse().getLobHierReturn();
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return null;
	}

	/**
	 * Adding the child nodes on the expansion of the parent node
	 * 
	 * @param parentNode
	 *            node in which child nodes needs to be appended as its
	 *            subordinates.
	 * @param LOBHierarchyReturn
	 *            contains an array which have the list of all child nodes to be
	 *            appended.
	 * @param lastNodeIndex
	 *            Maximum Index of the node which could be fetched.
	 */
	private void addChildNodes(TreeNode parentNode, LOBHierarchyReturn lobHierReturn, String lastNodeIndex) {
		
		// First remove the dummy child which was added during building of the nodes
		HierarchyHelper.removeChild(parentNode, HierarchyNodeData.DUMMY_CHILD_NODE_KEY);

		if (lobHierReturn != null && lobHierReturn.getReturnHierList() != null) {
			for (int i = 0; i < lobHierReturn.getReturnHierList().length; i++) {

				HierarchyNodeData data = new HierarchyNodeData(
						lobHierReturn.getReturnHierList()[i].getHierObj(),
						lobHierReturn.getReturnHierList()[i].getHierName(),
						lobHierReturn.getReturnHierList()[i].getHierType().toUpperCase());
				DefaultTreeNode child = new DefaultTreeNode(lobHierReturn.getReturnHierList()[i].getHierType().toUpperCase(), data, parentNode);
				if (lobHierReturn.getReturnHierList()[i].getHierExpand().equalsIgnoreCase("yes")) {
					// If the node has children, then add the dummy child to indicate that it is not the leaf node.
					// The children of the node will be retrieved later on during the expansion of this node.
					HierarchyHelper.addDummyChildNode(child);
					data.setHasChildren(true);
				}
			} // End For loop.
			
			if (lobHierReturn.getMoreIndicator() != null && lobHierReturn.getMoreIndicator().equalsIgnoreCase("yes")) {
				// Add the dummy child node, which indicates there are more child nodes, on clicking of
				// which the next set of child nodes of the parent of the dummy child node will be fetched.
				String nodeKey = HierarchyNodeData.MORE_ROWS_INDICATOR_NODE + String.valueOf(Long.valueOf(lastNodeIndex) + 1);
				HierarchyNodeData moreNodedata = new HierarchyNodeData(nodeKey,
						HierarchyNodeData.LOAD_MORE_ROWS,
						HierarchyNodeData.MORE_ROWS_IND);
				DefaultTreeNode moreIndChildNode = new DefaultTreeNode(HierarchyNodeData.MORE_ROWS_IND, moreNodedata, parentNode);
				HierarchyHelper.addDummyChildNode(moreIndChildNode);
				moreNodedata.setHasChildren(true);
			}
		}
	}
	
	/**
	 * Build a collection of node data keys corresponding to nodes, whose
	 * checkboxes have been checked in the hierarchy tree reflecting this
	 * object.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String copyCheckboxes() {
		checkedPlanCodesNodes = new ArrayList<TreeNode>();
		addCheckedNodes(srcTreeModel);
		copySelectionClicked = true;
		if (checkedPlanCodesNodes.isEmpty())
			errorUtil.addBundleMessage("no_nodes_checked");

		return null;
	}
	
	public void addCheckedNodes(TreeNode node) {
		if (node != null && node.getChildren() != null) {

			List<TreeNode> children = node.getChildren();
			for (TreeNode treeNode : children) {
				HierarchyNodeData nodeData = (HierarchyNodeData) treeNode.getData();
				if (nodeData != null && nodeData.isChecked())
					checkedPlanCodesNodes.add((DefaultTreeNode) treeNode);
				
				if (!treeNode.isLeaf())
					addCheckedNodes(treeNode);
			}
		}
	}
	
	public List<MenuItem> getContextMenuModel() {
		if (selectedNode != null) {
			if (HierarchyNodeData.LOB_HIERARCHY.equals(selectedNode.getType())
					|| HierarchyNodeData.AGGREGATION.equals(selectedNode.getType()))
				return buildMenu();
		}
		return new ArrayList<MenuItem>();
	}
	
	private List<MenuItem> buildMenu() {
		List<MenuItem> menuItems = new ArrayList<MenuItem>();

		BWMenuItem item = null;
		if (isAtLeastOneSourceTreeCheckboxChecked()) {
			item = new BWMenuItem();
			item.setDisabled(false);
			item.setLabelText(errorUtil.getMessage("context_menu_paste_Coverages"));
			item.setStyleClass("popupTextTable");
			item.setStyle("white-space: nowrap");
			item.setAction("pasteCheckedPlanCodes");
			item.setUpdate(":mainform:targetTree,:mainform:hiddenGroup");
			item.setOncomplete("onLoadMain();getById('paste').disabled = true;");
			item.buildArgument("nodeKey", ((HierarchyNodeData)selectedNode.getData()).getNodeKey());
			menuItems.add(item);
		}

		return menuItems;
	}
	
	/**
	 * Copy each of those nodes in the source hierarchy tree, whose checkboxes
	 * have been checked when the <em>Copy</em> button was pressed, to the
	 * location indicated by node attributes submitted along with the given
	 * <em>event</em>.
	 */
	public String pasteCheckedPlanCodes() {
		HierarchyChange change = new HierarchyChange(errorUtil);
		try {
			if (selectedNode != null) {
				change.copyMultipleNodes(selectedNode, checkedPlanCodesNodes);
				saveHierarchyChange(change);
			}
		} catch (BusinessObjectException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
		}
		setPasteBtnDisabled(true);
		copySelectionClicked = false;
		return null;
	}
	
	/**
	 * Uncheck all checkboxes in the hierarchy tree reflecting this object.
	 */
	public void clearCheckboxes() {
		checkedPlanCodesNodes = null;
		unCheckAllNodes(srcTreeModel);
	}
	
	public void unCheckAllNodes(TreeNode node) {
		if (node != null && node.getChildren() != null) {

			List<TreeNode> children = node.getChildren();
			for (TreeNode treeNode : children) {
				HierarchyNodeData nodeData = (HierarchyNodeData) treeNode.getData();
				if (nodeData != null)
					nodeData.setChecked(false);
				
				if (!treeNode.isLeaf())
					unCheckAllNodes(treeNode);
			}
		}
	}
	
	/**
	 * Respond to a click on the <em>Remove</em> button.
	 * Delete the selected node from the Target Tree
	 * Selected node could be LOB Hierarchy, Aggregation, or Plan Code
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String remove() {
		
		HierarchyNodeData selectedNodeData = (HierarchyNodeData) selectedNode.getData();
		LOBHierarchySourceInfo sourceInfo = (LOBHierarchySourceInfo) getBean("lobHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid(selectedNodeData.getNodeKey());
		if (selectedNode.getParent() != null && selectedNode.getParent().getData() != null)
			sourceInfo.setSourceInfoTarget(((HierarchyNodeData)selectedNode.getParent().getData()).getNodeKey());
		
		if (selectedNodeData.getNodeFace().equalsIgnoreCase(HierarchyNodeData.LOB_HIERARCHY)) {
			int nodeIndex = -1;
			// Find the Index of the LOB Hierarchy, to be deleted, in the LOB Hierarchy List 
			if (lobHierList != null) {
				for (int i = 0; i < lobHierList.size(); i++) {
					nodeIndex++;
					if(lobHierList.get(i).getHierObj().equalsIgnoreCase(getTargetHierarchy())){
						break;
					}
				}
			}
			// After Finding the Index of the LOB Hierarchy, removed it from the List
			lobHierList.remove(nodeIndex);
			setTargetHierarchy(null);
			setTargetTreeRendered(false);
			// Clear any prior updates done within the selected LOB hierarchy as 
			// the LOB hierarchy will be deleted on clicking the Submit button
			hierChangesSourceInfoList.clear();
			sourceInfo.setTransactionMode(LOBHierarchySourceInfo.DELETE_HIERARCHY);
		} else {
			//selectedNode.getParent().removeChild(selectedNodeData.getNodeKey());
			HierarchyHelper.removeChild(selectedNode.getParent(), selectedNodeData.getNodeKey());
			sourceInfo.setTransactionMode(LOBHierarchySourceInfo.DELETE_NODE);
			
			// If the child node/nodes of the removed node has been updated
			// earlier, remove them from the changes list.
			Iterator<LOBHierarchySourceInfo> changesIterator = hierChangesSourceInfoList.iterator();
			while (changesIterator.hasNext()) {
				LOBHierarchySourceInfo srcInfo = changesIterator.next();
				if (srcInfo.getSourceInfoTarget() != null && srcInfo.getSourceInfoTarget().equals(selectedNodeData.getNodeKey()))
					changesIterator.remove();
			}
			
			// Check if the node to be removed is of type Aggregation. If that Aggregation has been
			// updated earlier, but not been processed yet to the database, then find its index in
			// the List and removed its sourceInfo object from the List, which have the Transaction Mode "UPDATE_AGGREGATION"
			// and add new sourceInfo object in the List with the Transaction Mode set to "DELETE_NODE"
			if (selectedNodeData.getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION)) {
				int index = -1;
				boolean isExist = false;
				if (hierChangesSourceInfoList.size() > 0) {
					for (int i = 0; i < hierChangesSourceInfoList.size(); i++) {
						index++;
						LOBHierarchySourceInfo srcInfo = hierChangesSourceInfoList.get(i);
						if (srcInfo.getSourceInfoOid().trim().equals(sourceInfo.getSourceInfoOid().trim())) {
							isExist = true;
							break;
						}
					}
				}
				if (isExist)
					hierChangesSourceInfoList.remove(index);
			}
		} // End Else.
		
		if (!selectedNodeData.isDroppedOrAdded()) {
			// If the selected node (hierarchy/aggregation), to be removed, is not the newly
			// added node in the page and its information exists in the database, then only
			// add its information in the list.
			hierChangesSourceInfoList.add(sourceInfo);
		}
		
		setRemoveBtnDisabled(true);
		setNewAggregationBtnDisabled(true);
		setViewBtnDisabled(true);
		setModifyBtnDisabled(true);
		return null;
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * Submits all the changes done in the LOB hierarchy(Target Tree)
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processSubmit() {
		
		boolean isSuccess = false;
		int transactionMode = 0;
		Map<String, String> nodeTempKeyActualKeyMap = null;
		
		if (hierChangesSourceInfoList.size() > 0) {
			
			// Map which contains the temporary key of the newly added node in
			// the page as a Key and the actual Key of the node as a Value
			// when the node is actually added in the database.
			nodeTempKeyActualKeyMap = new HashMap<String, String>();
			
			for (int i = 0; i < hierChangesSourceInfoList.size(); i++) {
				LOBHierarchySourceInfo sourceInfo = hierChangesSourceInfoList.get(i);
				if (sourceInfo.getTransactionMode() == LOBHierarchySourceInfo.ADD_HIERARCHY) {
					transactionMode = LOBHierarchySourceInfo.ADD_HIERARCHY;
					try {
						isSuccess = processAddHierarchy(sourceInfo, nodeTempKeyActualKeyMap);
						if (isSuccess){
							FacesUtils.addInfoMessage(errorUtil.getMessage("hier_added_successfully"));
						}
					} catch (WebServiceException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if(sourceInfo.getTransactionMode() == LOBHierarchySourceInfo.UPDATE_HIERARCHY) {
					transactionMode = LOBHierarchySourceInfo.UPDATE_HIERARCHY;
					try {
						isSuccess = processUpdate(sourceInfo);
						if (isSuccess)
							FacesUtils.addInfoMessage(errorUtil.getMessage("hierarchy_updated_successfully"));
					} catch (WebServiceException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if(sourceInfo.getTransactionMode() == LOBHierarchySourceInfo.ADD_AGGREGATION) {
					try {
						isSuccess = false;
						if (sourceInfo.getSourceInfoTarget().contains(HierarchyNodeData.NEW_NODE) 
								&& nodeTempKeyActualKeyMap.get(sourceInfo.getSourceInfoTarget()) != null) {
							// If the parent of the new aggregation is also the new node which has just been
							// added in the database, set the actual key of the parent in the target.
							sourceInfo.setSourceInfoTarget(nodeTempKeyActualKeyMap.get(sourceInfo.getSourceInfoTarget()));
							isSuccess = processAddAggregation(sourceInfo, nodeTempKeyActualKeyMap);
						} else if (!sourceInfo.getSourceInfoTarget().contains(HierarchyNodeData.NEW_NODE)){
							// Parent is not the new node.
							isSuccess = processAddAggregation(sourceInfo, nodeTempKeyActualKeyMap);
						}
						if (isSuccess)
							FacesUtils.addInfoMessage(errorUtil.getMessage("aggregation_added_successfully"));
					} catch (WebServiceException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if(sourceInfo.getTransactionMode() == LOBHierarchySourceInfo.UPDATE_AGGREGATION) {
					try {
						isSuccess = processUpdate(sourceInfo);
						if (isSuccess)
							FacesUtils.addInfoMessage(errorUtil.getMessage("aggregation_updated_successfully"));
					} catch (WebServiceException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if(sourceInfo.getTransactionMode() == LOBHierarchySourceInfo.DELETE_NODE) {
					try {
						isSuccess = processDelete(sourceInfo);
						if (isSuccess)
							FacesUtils.addInfoMessage(errorUtil.getMessage("deleted_successfully"));
					} catch (WebServiceException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if(sourceInfo.getTransactionMode() == LOBHierarchySourceInfo.DELETE_HIERARCHY) {
					transactionMode = LOBHierarchySourceInfo.DELETE_HIERARCHY;
					try {
						isSuccess = processDelete(sourceInfo);
						if (isSuccess){
							FacesUtils.addInfoMessage(errorUtil.getMessage("hier_deleted_successfully"));
						}
					} catch (WebServiceException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				}
			}
			
		}
		// Process all the Drag and Drop hierarchy changes
		try {
			if (allChanges.size() > 0) {
				isSuccess = processHierarchyChange(nodeTempKeyActualKeyMap);
				if (isSuccess)
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			}
		} catch (WebServiceException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
		}
		postSubmitHook(transactionMode);
		return null;
	}
	
	/**
	 * Add the new hierarchy to the database
	 * 
	 * @return true if transaction processed successfully
	 * @throws WebServiceException
	 */
	private boolean processAddHierarchy(LOBHierarchySourceInfo sourceInfo, Map<String, String> nodeTempKeyActualKeyMap) throws WebServiceException {
		
		boolean isSuccess = false;
		LOBHierarchy request = (LOBHierarchy) getBean("lobHierarchy");
		LOBHierarchyRequest lobHierRequest = (LOBHierarchyRequest) getBean("lobHierarchyRequest");
		
		lobHierRequest.setSourceInfo(sourceInfo);
		lobHierRequest.setTransSubType("addhierarchy");
		request.setUserAuthRequest(buildUserAuthRequestObjParam());
		request.setLobHierarchyRequest(lobHierRequest);

		try {
			// Invoke LOB Hierarchy Add hierarchy Web Service
			LOBHierarchy response = (LOBHierarchy) getStub().process(
					request);
			if (response.getLobHierarchyResponse().getLobHierReturn()!= null && response.getLobHierarchyResponse()
							.getLobHierReturn().getLobHierStatus() != null) {
				if (response.getLobHierarchyResponse().getLobHierReturn().getLobHierStatus().equalsIgnoreCase("added")) {
					// Set the newly created LOB hierarchy as the current selected Target hierarchy
					setTargetHierarchy(response.getLobHierarchyResponse().getLobHierReturn().getReturnExpandedHier().getExpandedHierObj());
					nodeTempKeyActualKeyMap.put(sourceInfo.getSourceInfoOid(),
							response.getLobHierarchyResponse().getLobHierReturn().getReturnExpandedHier().getExpandedHierObj());
					isSuccess = true;
				} else if(response.getLobHierarchyResponse().getLobHierReturn().getLobHierStatus().equalsIgnoreCase("error")){
					FacesUtils.addErrorMessage(response.getLobHierarchyResponse().getLobHierReturn().getError_message());
				}
			} else if (response.getLobHierarchyResponse().getError_message() != null
					&& !response.getLobHierarchyResponse().getError_message().equals("")) {
				FacesUtils.addErrorMessage(response.getLobHierarchyResponse().getError_message());
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
		return isSuccess;
	}
	
	/**
	 * Add the new aggregation to the database
	 * 
	 * @return true if transaction processed successfully
	 * @throws WebServiceException
	 */
	private boolean processAddAggregation(LOBHierarchySourceInfo sourceInfo, Map<String, String> nodeTempKeyActualKeyMap) throws WebServiceException {
		
		boolean isSuccess = false;
		LOBHierarchy request = (LOBHierarchy) getBean("lobHierarchy");
		LOBHierarchyRequest lobHierRequest = (LOBHierarchyRequest) getBean("lobHierarchyRequest");
		lobHierRequest.setSourceInfo(sourceInfo);
		lobHierRequest.setTransSubType("addgroup");
		request.setUserAuthRequest(buildUserAuthRequestObjParam());
		request.setLobHierarchyRequest(lobHierRequest);

		try {
			// Invoke LOB Hierarchy Add Aggregation Web Service
			LOBHierarchy response = (LOBHierarchy) getStub().process(
					request);
			if (response.getLobHierarchyResponse().getLobHierReturn() != null) {
				if (response.getLobHierarchyResponse().getLobHierReturn().getLobHierStatus().equalsIgnoreCase("added")) {
					isSuccess = true;
					if (response.getLobHierarchyResponse().getLobHierReturn().getReturnExpandedHier() != null)
						nodeTempKeyActualKeyMap.put(sourceInfo.getSourceInfoOid(), 
								response.getLobHierarchyResponse().getLobHierReturn().getReturnExpandedHier().getExpandedHierObj());
					
				} else if(response.getLobHierarchyResponse().getLobHierReturn().getLobHierStatus().equalsIgnoreCase("error")){
					FacesUtils.addErrorMessage(response.getLobHierarchyResponse().getLobHierReturn().getError_message());
				}
			} else if (response.getLobHierarchyResponse().getError_message() != null
					&& !response.getLobHierarchyResponse().getError_message().equals("")) {
				FacesUtils.addErrorMessage(response.getLobHierarchyResponse().getError_message());
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return isSuccess;
	}
	
	/**
	 * Update the existing hierarchy/aggregation in the database.
	 * 
	 * @return true if transaction processed successfully
	 * @throws WebServiceException
	 */
	private boolean processUpdate(LOBHierarchySourceInfo sourceInfo) throws WebServiceException {
		
		boolean isSuccess = false;
		LOBHierarchy request = (LOBHierarchy) getBean("lobHierarchy");
		LOBHierarchyRequest lobHierRequest = (LOBHierarchyRequest) getBean("lobHierarchyRequest");
		
		lobHierRequest.setTransSubType("updategroup");
		sourceInfo.setSourceInfoID(null);
		lobHierRequest.setSourceInfo(sourceInfo);
		request.setUserAuthRequest(buildUserAuthRequestObjParam());
		request.setLobHierarchyRequest(lobHierRequest);
		try {
			// Invoke LOB Modify Aggregation Web Service
			LOBHierarchy response = (LOBHierarchy) getStub().process(request);
			if (response.getLobHierarchyResponse() != null
					&& response.getLobHierarchyResponse().getLobHierReturn() != null) {
				if (response.getLobHierarchyResponse().getLobHierReturn().getLobHierStatus().equals("updated")) {
					isSuccess = true;
				} else if (response.getLobHierarchyResponse().getLobHierReturn().getLobHierStatus().equals("error")) {
					FacesUtils.addErrorMessage(response.getLobHierarchyResponse().getLobHierReturn().getError_message());
				}
			} else if (response.getLobHierarchyResponse().getError_message() != null
					&& !response.getLobHierarchyResponse().getError_message().equals("")) {
				FacesUtils.addErrorMessage(response.getLobHierarchyResponse().getError_message());
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return isSuccess;
	}
	
	/**
	 * Delete the hierarchy tree node from the database
	 * 
	 * @return true if transaction processed successfully
	 * @throws WebServiceException
	 */
	public boolean processDelete(LOBHierarchySourceInfo sourceInfo) throws WebServiceException{
		
		boolean isSuccess = false;

		LOBHierarchy request = (LOBHierarchy) getBean("lobHierarchy");
		request.setUserAuthRequest(buildUserAuthRequestObjParam());
		LOBHierarchyRequest lobHierRequest = (LOBHierarchyRequest) getBean("lobHierarchyRequest");
		lobHierRequest.setTransSubType("delete");

		lobHierRequest.setSourceInfo(sourceInfo);
		request.setLobHierarchyRequest(lobHierRequest);
		try {
			// Invoke Delete Web Service
			LOBHierarchy response = (LOBHierarchy) getStub().process(
					request);
			if (response != null && response.getLobHierarchyResponse() != null && response.getLobHierarchyResponse().getLobHierReturn() != null) {
				if (response.getLobHierarchyResponse().getLobHierReturn().getLobHierStatus() != null
						&& response.getLobHierarchyResponse().getLobHierReturn().getLobHierStatus().equalsIgnoreCase("deleted")) {
					isSuccess = true;
				}
			}
		} catch (Exception e) {
			throw new WebServiceException(e.getMessage());
		}
		return isSuccess;
	}
	
	/**
	 * Invoke the Web Service which will process the hierarchy changes done in
	 * the Target Tree
	 * 
	 * @return true if transaction processed successfully
	 * @throws WebServiceException
	 */
	private boolean processHierarchyChange(Map<String, String> nodeTempKeyActualKeyMap) throws WebServiceException{
		boolean isSuccess = false;

		LOBHierarchy request = (LOBHierarchy) getBean("lobHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		LOBHierarchyRequest lobHierRequest = (LOBHierarchyRequest) getBean("lobHierarchyRequest");
		LOBHierarchySourceInfo sourceInfo = (LOBHierarchySourceInfo) getBean("lobHierarchySourceInfo");

		List<LOBHierarchySourceInfoCoverage> covPlanCodeList = new ArrayList<LOBHierarchySourceInfoCoverage>();
		for (HierarchyChange hierChange : allChanges) {
			
			String targetOId = null;
			
			if (hierChange.getMultipleTreeNodes() != null) {
				for (TreeNode node : hierChange.getMultipleTreeNodes()) {
					LOBHierarchySourceInfoCoverage sourceInfoCov = (LOBHierarchySourceInfoCoverage) getBean("lobHierarchySourceInfoCoverage");
					targetOId = ((HierarchyNodeData) hierChange.getTargetData()).getNodeKey();
					
					if (targetOId != null && targetOId.contains(HierarchyNodeData.NEW_NODE)) {
						// If the parent of the plan code is the new node which has just been
						// added in the database, set the actual key of the parent in the target.
						if (nodeTempKeyActualKeyMap != null && nodeTempKeyActualKeyMap.get(targetOId) != null)
							targetOId = nodeTempKeyActualKeyMap.get(targetOId);
						else
							targetOId = null;
					} 
					if (targetOId != null) {
						sourceInfoCov.setSourceInfoOid(((HierarchyNodeData) node.getData()).getNodeKey());
						sourceInfoCov.setSourceInfoTarget(targetOId);
						covPlanCodeList.add(sourceInfoCov);
					}
				}
			} else {
				LOBHierarchySourceInfoCoverage sourceInfoCov = (LOBHierarchySourceInfoCoverage) getBean("lobHierarchySourceInfoCoverage");
				targetOId = ((HierarchyNodeData) hierChange.getTargetParentData()).getNodeKey();
				
				if (targetOId != null && targetOId.contains(HierarchyNodeData.NEW_NODE)) {
					// If the parent of the plan code is the new node which has just been
					// added in the database, set the actual key of the parent in the target.
					if (nodeTempKeyActualKeyMap != null && nodeTempKeyActualKeyMap.get(targetOId) != null)
						targetOId = nodeTempKeyActualKeyMap.get(targetOId);
					else
						targetOId = null;
				} 
				if (targetOId != null) {
					sourceInfoCov.setSourceInfoOid(((HierarchyNodeData) hierChange.getTargetData()).getNodeKey());
					sourceInfoCov.setSourceInfoTarget(targetOId);
					covPlanCodeList.add(sourceInfoCov);
				}
			}
		}
		
		// If there are no plan codes, then return.
		if (covPlanCodeList.size() == 0)
			return false;
		
		sourceInfo.setSourceInfoCvrg((LOBHierarchySourceInfoCoverage[]) covPlanCodeList
						.toArray(new LOBHierarchySourceInfoCoverage[covPlanCodeList.size()]));
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));

		lobHierRequest.setSourceInfo(sourceInfo);
		lobHierRequest.setTransSubType("addcvrg");
		request.setLobHierarchyRequest(lobHierRequest);
		try {
			// Invoke Hierarchy Change Web Service
			LOBHierarchy response = (LOBHierarchy) getStub().process(request);
			if (response != null && response.getLobHierarchyResponse() != null
					&& response.getLobHierarchyResponse().getLobHierReturn() != null) {
				if(response.getLobHierarchyResponse().getLobHierReturn().getErrors() != null) {
					for (int i = 0; i < response.getLobHierarchyResponse().getLobHierReturn().getErrors().length; i++) {
						FacesUtils.addErrorMessage(response.getLobHierarchyResponse().getLobHierReturn().getErrors()[i].getError());
					}
				} else
					isSuccess = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
		return isSuccess;
	}
	
	/**
	 * 
	 */
	private void postSubmitHook(int transactionMode) {
		
		allChanges.clear();
		hierChangesSourceInfoList.clear();
		cacheExpandedNodesKey.clear();
		
		if (transactionMode == LOBHierarchySourceInfo.ADD_HIERARCHY || transactionMode == LOBHierarchySourceInfo.UPDATE_HIERARCHY) {
			try {
				// Fetch the list of LOB hierarchies again, containing the just added new hierarchy
				fetchLOBHierList();
			} catch (WebServiceException e) {
				e.printStackTrace();
			}
			// After the addition of new LOB Hierarchy, update the view state.
			// The state is same as it was on changing the Target Hierarchy
			updateViewState(getTargetHierarchy(), false);
		} else if (transactionMode == LOBHierarchySourceInfo.DELETE_HIERARCHY) {
			// After the deletion of LOB Hierarchy, update the view state.
			// The state is same as it was on changing the Target Company
			updateViewState(getTargetCompany(), true);
			setNewAggregationBtnDisabled(true);
		} else {
			buildSourceTree();
			buildTargetTreeRootNode();
			collapseAllNodes(targetTreeModel);
			collapseAllNodes(srcTreeModel);
		}
	}

	/**
	 * Respond to a click on the <em>Cancel</em> button.
	 * Submits all the hierarchy changes
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		redirectRequest(getCurrentViewShortId());
		return null;
	}
	
	/**
	 * Collapse all the nodes of a tree
	 * 
	 * @param tree
	 * 		  the tree component whose nodes needs to be collapsed
	 */		  
	private void collapseAllNodes(TreeNode node) {
		if (node != null && node.getChildren() != null) {
			List<TreeNode> children = node.getChildren();
			for (TreeNode treeNode : children) {
				treeNode.setExpanded(false);
				if (!treeNode.isLeaf())
					collapseAllNodes(treeNode);
			}
		}
	}

	/**
	 * Redirect a Request to the specified Page
	 * @param page The page to redirect the Request
	 */
	private void redirectRequest(String page) {
		ExternalContext externalContext = FacesContext.getCurrentInstance()
				.getExternalContext();
		String pageURL = externalContext.getRequestContextPath() + "/"+ page.replace("xhtml", "jsf");
		try {
			externalContext.redirect(pageURL);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Respond to a click on the <em>Add Hierarchy</em> button.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	public String newHierarchy() {
		hierarchyID = "";
		hierarchyName = "";
		hierarchyDialogVisible = true;
		//setViewMode("false");
		setDisabledID(false);
		setDisabledName(false);
		setHierarchyLabel("Add Hierarchy");
		return null;
	}
	
	/**
	 * Respond to a click on the <em>Add Aggregation</em> button.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	public String newAggregation() {
		aggregationID = "";
		aggregationName = "";
		aggregationDialogVisible = true;
		//setViewMode("false");
		setDisabledID(false);
		setDisabledName(false);
		setAggregationLabel("Add Aggregation");
		return null;
	}
	
	/**
	 * Respond to a click on the <em>View</em> button.
	 * 
	 * @return A String literal used for JSF navigation.
	 *//*
	public String view() {
		HierarchyNodeData selectedNodeData = (HierarchyNodeData) selectedNode.getData();
		setViewMode("true");
		setDisabledID(true);
		setDisabledName(true);
		if (selectedNodeData.getNodeFace().equalsIgnoreCase(HierarchyNodeData.LOB_HIERARCHY)) {
			initializeHierarchyModalDialog();
			setHierarchyLabel("View Hierarchy");
		} else if(selectedNodeData.getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION)) {
			initializeAggregationModalDialog();
			setAggregationLabel("View Aggregation");
		} else if(selectedNodeData.getNodeFace().equalsIgnoreCase(HierarchyNodeData.LOB_PLAN_CODE)) {
			viewPlanCode();
		}
		return null;
	}*/
	
	/**
	 * Respond to a click on the <em>Modify</em> button.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	public String modify() {
		HierarchyNodeData selectedNodeData = (HierarchyNodeData) selectedNode.getData();
		//setViewMode("false");
		setDisabledID(true);
		setDisabledName(false);
		if(selectedNodeData.getNodeFace().equalsIgnoreCase(HierarchyNodeData.LOB_HIERARCHY)) {
			initializeHierarchyModalDialog();
			setHierarchyLabel("View/Modify Hierarchy");
		} else if(selectedNodeData.getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION)) {
			initializeAggregationModalDialog();
			setAggregationLabel("View/Modify Aggregation");
		}else if(selectedNodeData.getNodeFace().equalsIgnoreCase(HierarchyNodeData.LOB_PLAN_CODE)) {
			viewPlanCode();
		}
		return null;
	}
	
	/**
	 * View the selected Plan Code information.
	 */
	public void viewPlanCode() {
		HierarchyNodeData selectedNodeData = (HierarchyNodeData) selectedNode.getData();
		FacesContext context = FacesContext.getCurrentInstance();
		UIComponent modalDialogForm = null;
		
		if (!viewBtnDisabled)
			modalDialogForm = context.getViewRoot().findComponent("planCodeModalDialogModalDialogForm");
		if (modalDialogForm != null)
			modalDialogForm.getChildren().clear();
		
		planCodeDialogVisible = true;
		company = selectedNodeData.getNodeLabel().split("- -")[1];
		statCompany = selectedNodeData.getNodeLabel().split("- -")[0].split(" ")[2];
		covPlanID = selectedNodeData.getNodeLabel().split("- -")[0].split(" ")[1].replaceAll("\\(", "").replaceAll("\\)", "");
	}
	
	/**
	 * Initialize the fields in the Hierarchy modal dialog on clicking of the
	 * View/Modify button.
	 */
	private void initializeHierarchyModalDialog() {
		HierarchyNodeData selectedNodeData = (HierarchyNodeData) selectedNode.getData();
		int index = selectedNodeData.getNodeLabel().indexOf(":");
		hierarchyID = selectedNodeData.getNodeLabel().substring(0, index).trim();
		hierarchyName = selectedNodeData.getNodeLabel().substring(index + 1, selectedNodeData.getNodeLabel().length()).trim();
		hierarchyDialogVisible = true;
	}
	
	/**
	 * Initialize the fields in the Aggregation modal dialog on clicking of the
	 * View/Modify button.
	 */
	private void initializeAggregationModalDialog() {
		HierarchyNodeData selectedNodeData = (HierarchyNodeData) selectedNode.getData();
		if(selectedNodeData.getNodeLabel() != null && selectedNodeData.getNodeLabel().contains(":")){
			int index = selectedNodeData.getNodeLabel().indexOf(":");
			aggregationID = selectedNodeData.getNodeLabel().substring(0, index).trim();
			aggregationName = selectedNodeData.getNodeLabel().substring(index + 1,selectedNodeData.getNodeLabel().length()).trim();
		}
		aggregationDialogVisible = true;
	}
	
	/**
	 * Respond to click on the OK button in the modal dialog.
	 * 
	 * @return String String constant used for JSF navigation.
	 * @throws BusinessObjectException
	 * @throws WebServiceException
	 */
	public String submitModalDialog() throws BusinessObjectException,
			WebServiceException {
		
		if (hierarchyDialogVisible) {
			hierarchyDialogVisible = false;
			if (disabledID && !disabledName)
				updateHierarchy();
			else if (!disabledID && !disabledName)
				addHierarchy();
			
		} else if (aggregationDialogVisible) {
			aggregationDialogVisible = false;
			if (disabledID && !disabledName)
				updateAggregation();
			else if (!disabledID && !disabledName)
				addAggregation();
		}
		FacesContext.getCurrentInstance().renderResponse();
		return FacesUtils.getCurrentViewId();
	}
	
	/**
	 * Respond to user clicking on the Cancel button in 
	 * a modal dialog.
	 * 
	 * @return String 
	 *          String constant used for JSF navigation.
	 */
	public String cancelModalDialog() {

		if (hierarchyDialogVisible)
			hierarchyDialogVisible = false;
		else if (aggregationDialogVisible)
			aggregationDialogVisible = false;
		else if (planCodeDialogVisible)
			planCodeDialogVisible = false;

		return null;
	}
	
	/**
	 * Respond to click on the OK button in the New Hierarchy modal dialog.
	 * 
	 * @throws WebServiceException
	 */
	private void addHierarchy() throws WebServiceException {
		
		// Create the new LOB source info object and put it in the list, so that this source info object
		// can be processed later, on clicking the Submit button
		LOBHierarchySourceInfo sourceInfo = (LOBHierarchySourceInfo) getBean("lobHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper
				.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoCompany(this.targetCompany);
		sourceInfo.setSourceInfoID(hierarchyID.toUpperCase());
		sourceInfo.setSourceInfoName(hierarchyName.toUpperCase());
		sourceInfo.setTransactionMode(LOBHierarchySourceInfo.ADD_HIERARCHY);
		hierChangesSourceInfoList.add(sourceInfo);
		
		// Add the new LOB hierarchy in the Target Tree
		DefaultTreeNode root = new DefaultTreeNode();
		HierarchyNodeData rootData = new HierarchyNodeData(buildTemporaryKey(),hierarchyID.toUpperCase() + " : " + hierarchyName.toUpperCase(), HierarchyNodeData.LOB_HIERARCHY);
		new DefaultTreeNode(HierarchyNodeData.LOB_HIERARCHY, rootData, root);
		// To Indicate new hierarchy has been added to the tree, but not to the database
		rootData.setDroppedOrAdded(true);
		setTargetTreeModel(root);
		setTargetTreeRendered(true);
		hierarchyDialogVisible = false;
	}
	
	/**
	 * Respond to click on the OK button in the Modify Hierarchy modal dialog.
	 */
	private void updateHierarchy() {
		// Create the new Group Plan source info object and put it in the list, so that this source info object
		// can be processed later, on clicking the Submit button
		LOBHierarchySourceInfo sourceInfo = (LOBHierarchySourceInfo) getBean("lobHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid(((HierarchyNodeData)selectedNode.getData()).getNodeKey());
		sourceInfo.setSourceInfoName(hierarchyName.toUpperCase());
		sourceInfo.setSourceInfoID(hierarchyID.toUpperCase());
		sourceInfo.setTransactionMode(LOBHierarchySourceInfo.UPDATE_HIERARCHY);
		
		// First check whether the selected hierarchy has been updated earlier as well.
		// If yes, then remove the earlier one and put the latest updated hierarchy data in the list
		int index = -1;
		boolean isExist = false;
		if (hierChangesSourceInfoList.size() > 0) {
			for (int i = 0; i < hierChangesSourceInfoList.size(); i++) {
				index++;
				LOBHierarchySourceInfo lobHierSourceInfo = hierChangesSourceInfoList.get(i);
				if (sourceInfo.getSourceInfoOid().trim().equals(lobHierSourceInfo.getSourceInfoOid().trim())) {
					if (lobHierSourceInfo.getTransactionMode() == GroupPlanHierarchySourceInfo.ADD_HIERARCHY) {
						lobHierSourceInfo.setSourceInfoName(hierarchyName.toUpperCase());
						sourceInfo = lobHierSourceInfo;
					}
					isExist = true;
					break;
				}
			}
		}
		if (isExist)
			hierChangesSourceInfoList.remove(index);
		
		if (isExist) {
			// Remove the old hierarchy information.
			hierChangesSourceInfoList.remove(index);
			// Add the new hierarchy information at the same index from where
			// the old information is removed.
			hierChangesSourceInfoList.add(index, sourceInfo);
		} else
			hierChangesSourceInfoList.add(sourceInfo);

		
		// Set the updated values to the Selected hierarchy Node
		((HierarchyNodeData)selectedNode.getData()).setNodeLabel(hierarchyID.toUpperCase() + " : " + hierarchyName.toUpperCase());
		hierarchyDialogVisible = false;
	}
	
	/**
	 * Respond to click on the OK button in the Add Aggregation modal dialog.
	 */
	private void addAggregation() {
		
		// Add the new Aggregation as the child of the Selected node in the Target Tree
		HierarchyNodeData aggNodeData = new HierarchyNodeData(buildTemporaryKey(), aggregationID.toUpperCase() + " : " + aggregationName.toUpperCase(), HierarchyNodeData.AGGREGATION);
		new DefaultTreeNode(HierarchyNodeData.AGGREGATION, aggNodeData, selectedNode);
		// To indicate graphically the New Aggregation record has been added
		aggNodeData.setDroppedOrAdded(true);
		
		// Create the new LOB source info object and put it in the list, so that this source info object
		// can be processed later, on clicking the Submit button
		LOBHierarchySourceInfo sourceInfo = (LOBHierarchySourceInfo) getBean("lobHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper
				.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoID(aggregationID);
		sourceInfo.setSourceInfoName(aggregationName);
		sourceInfo.setSourceInfoTarget(((HierarchyNodeData)selectedNode.getData()).getNodeKey());
		sourceInfo.setTransactionMode(LOBHierarchySourceInfo.ADD_AGGREGATION);
		sourceInfo.setSourceInfoOid(aggNodeData.getNodeKey());
		hierChangesSourceInfoList.add(sourceInfo);
		aggregationDialogVisible = false;
	}
	
	/**
	 * Respond to click on the OK button in the Aggregation Details modal dialog.
	 */
	private void updateAggregation() {
		// Create the new LOB source info object and put it in the list, so that this source info object
		// can be processed later, on clicking the Submit button
		LOBHierarchySourceInfo sourceInfo = (LOBHierarchySourceInfo) getBean("lobHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper
				.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid(((HierarchyNodeData)selectedNode.getData())
				.getNodeKey());
		sourceInfo.setSourceInfoName(aggregationName);
		sourceInfo.setSourceInfoID(aggregationID);
		sourceInfo.setTransactionMode(LOBHierarchySourceInfo.UPDATE_AGGREGATION);
		
		// First check whether the selected aggregation has been updated earlier as well.
		// If yes, then remove the earlier one and put the latest updated aggregation data in the list
		int index = -1;
		boolean isExist = false;
		if(hierChangesSourceInfoList.size() > 0){
			for (int i = 0; i < hierChangesSourceInfoList.size(); i++) {
				index++;
				LOBHierarchySourceInfo lobHiersourceInfo = hierChangesSourceInfoList.get(i);
				if (sourceInfo.getSourceInfoOid().trim().equals(lobHiersourceInfo.getSourceInfoOid().trim())) {
					if (lobHiersourceInfo.getTransactionMode() == LOBHierarchySourceInfo.ADD_AGGREGATION) {
						lobHiersourceInfo.setSourceInfoName(aggregationName);
						sourceInfo = lobHiersourceInfo;
					}
					isExist = true;
					break;
				}
			}
		}
		
		if (isExist) {
			// Remove the old aggregation information.
			hierChangesSourceInfoList.remove(index);
			// Add the new aggregation information at the same index from where
			// the old information is removed.
			hierChangesSourceInfoList.add(index, sourceInfo);
		} else
			hierChangesSourceInfoList.add(sourceInfo);
		
		// Set the updated values to the Selected Aggregation Node
		((HierarchyNodeData)selectedNode.getData()).setNodeLabel(aggregationID.toUpperCase() + " : " + aggregationName.toUpperCase());
		aggregationDialogVisible = false;
	}
	
	/**
	 * Create the Temporary key for the newly created node in the Target
	 * Tree, so that it can be added to the tree, before actually added it to
	 * the database.
	 * 
	 * @return String key
	 */
	private String buildTemporaryKey() {
		return HierarchyNodeData.NEW_NODE + new Long(System.currentTimeMillis()).toString();
	}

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
	
	public boolean isCmdNewHierarchyAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "newHierarchy");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
	public boolean isCmdNewAggregationAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "newAggregation");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
	public boolean isCmdModifyAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "modify");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
	public boolean isCmdUndoAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "undo");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
	public boolean isCmdRemoveAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "remove");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
	public boolean isCmdPasteAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "paste");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
	public boolean isCmdCopyCheckboxesAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "copyCheckboxes");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
	public boolean isCmdClearCheckboxesAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "clearCheckboxes");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
}