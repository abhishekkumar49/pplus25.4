package com.csc.fsg.life.webapp.bw.hierarchy;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.primefaces.component.api.UITree;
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
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchy;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyACRSearchResult;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyAgentSearchResult;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyCompanyHier;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyExpandedHier;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyOfficeSearchResult;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyRequest;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyResponse;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyReturn;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchySearchHierLevel;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchySourceInfo;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.security.authorization.permissions.PermissionsList;
import com.csc.fsg.life.security.authorization.resourceidentity.ButtonAclIdentity;
import com.csc.fsg.life.webapp.bw.common.BWBaseBackingBean;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.SortHelper;

/* Modifications: T0180, PPLUS-628, ENH1220P, T0247 */

/**
 * Basic backing bean for the PhysicalHierarchy event.
 * 
 * @author hbhakuni
 */
public class PhysicalHierarchySummaryBackingBean extends BWBaseBackingBean
		implements LifeInitBean {
	/** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");

	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PhysicalHierarchySummary";

	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";

	/** List supporting table for object PhysicalHierarchyOfficeSearchResult. */
	protected List<PhysicalHierarchyOfficeSearchResult> physicalHierarchyOfficeSearchResult = new ArrayList<PhysicalHierarchyOfficeSearchResult>();

	/** List supporting table for object PhysicalHierarchyACRSearchResult. */
	protected List physicalHierarchyACRSearchResult = new ArrayList();
	
	/** List supporting table for object PhysicalHierarchyACRSearchResult. */
	protected List physicalHierarchyAgentList = new ArrayList();

	protected Date effectiveDate;
	protected String company;
	protected String companyName;
	protected String selectedHierarchyName;
	protected String selectedParentName;
	protected String agencyList;
	protected String locateID;
	protected String locateType;
	private String operation="";
	private String undoBtnDisabled;
	private String nodeType;
	private String submitBtnDisabled = "true";

	private FacesErrorUtil errorUtil = null;
	private HierarchyChangeStack allChanges = new HierarchyChangeStack();

	private UITree srcTree = null;
	private UITree targetTree = null;
	private TreeNode srcTreeModel = null;
	private TreeNode targetTreeModel = null;
	private Object targetTreeState;

	private TreeNode selectedPhyHierNode = null;
	private TreeNode selectedNode = null;
	private TreeNode locatedNode = null;

	private String agencyNodeOid;
	private String agencyNodeRootName;

	private boolean agencyTableRendered;
	private boolean agentTableRendered;
	private boolean agentListTableRendered = true;//Agent search
	private boolean clearBtnRendered;
	private boolean clearAgentListBtnRendered = true;
	private boolean targetTreeRendered;

	private boolean searchBtnDisabled = true;
	private boolean newHierBtnDisabled = true;
	private boolean assignAgencyBtnDisabled = true;
	private boolean addAggregationBtnDisabled = true;
	//private boolean viewBtnDisabled = true;
	private boolean modifyBtnDisabled = true;
	private boolean removeBtnDisabled = true;
	
	protected boolean hierarchyModalDialogVisible;
	protected boolean aggregationModalDialogVisible;
	
	private PhysicalHierarchyCompanyHier[] companyHierList;
	private PhysicalHierarchySourceInfo physicalHierarchySourceInfo;
	private PhysicalHierarchyReturn physicalHierarchyReturn;
	private List<PhysicalHierarchySourceInfo> hierChangesSourceInfoList = new ArrayList<PhysicalHierarchySourceInfo>();
	private Set<String> cacheExpandedNodesKey = new HashSet<String>();
	
	private boolean disabledID;
	private boolean disabledName;
	private String hierarchyLabel;
	private String aggregationLabel;
	//private String viewMode;
	private String enabledLocate;
	
	/**
	 * Constructor
	 */
	public PhysicalHierarchySummaryBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.hierarchy.PhysicalHierarchySummary");
	}

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 *             If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException {
		if (isInitialized())
			return;
		
		super.init();
		submitAuthority = checkAuthority();
		
		fetchPhysicalHierInitialData();
		// Set the Effective Date to the Current Date
		setEffectiveDate(new Date());
		setInitialized(true);
		if (FacesUtils.getRequestAttribute("PHYSHIERSOURCEINFO") != null) {
			restorePageState();
		}
		physicalHierarchyReturn = (PhysicalHierarchyReturn) getBean("physicalHierarchyReturn");
		physicalHierarchyAgentList = null;
	}

	/**
	 * Restore the Page state existed before navigating to the Assign Agency
	 * Page.
	 */
	private void restorePageState(){
		
		PhysicalHierarchySourceInfo assignAgencySourceInfo = (PhysicalHierarchySourceInfo) FacesUtils.getRequestAttribute("PHYSHIERSOURCEINFO");
		setCompany(assignAgencySourceInfo.getSourceInfoCompany());
		setEffectiveDate(assignAgencySourceInfo.getEffDate());
		try {
			fetchPhysicalHierarchyData();
		} catch (WebServiceException e) {
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
		}
		// Retrieve the Page State from the session.
		Map pageState = (HashMap)FacesUtils.getSessionAttribute("PageState");
		setTargetTreeModel((TreeNode)pageState.get("targetTreemodel"));
		setTargetTreeState(pageState.get("targetState"));
		setSrcTreeModel((TreeNode)pageState.get("srcTreemodel"));
		hierChangesSourceInfoList = (List<PhysicalHierarchySourceInfo>) pageState.get("hierarchyChanges");
		
		// Remove the Session attribute after retrieving all the required data
		FacesUtils.removeSessionAttribute("PageState");
		
		// Search for the Node which was selected prior to navigate to Assign Agency Page
		selectedNode = searchNode(targetTreeModel, assignAgencySourceInfo.getSourceInfoTarget());
		enableDisableButtons((HierarchyNodeData)selectedNode.getData());
		
		if (FacesUtils.getRequestAttribute("SELECTEDAGENCIES") != null) {
			List<PhysicalHierarchyOfficeSearchResult> selectedAgencies = (List<PhysicalHierarchyOfficeSearchResult>) FacesUtils
					.getRequestAttribute("SELECTEDAGENCIES");
			addSelectedAgencies(selectedNode, selectedAgencies);
		}
		assignAgencySourceInfo.setTransactionMode(PhysicalHierarchySourceInfo.ASSIGN_AGENCY);
		hierChangesSourceInfoList.add(assignAgencySourceInfo);
	}

	/**
	 * Add all the agencies, selected on the Assign Agency Page, to the Selected
	 * node on the Physical Hierarchy Tree
	 */
	private void addSelectedAgencies(TreeNode parentNode,
			List<PhysicalHierarchyOfficeSearchResult> selectedAgencies) {

		if (selectedAgencies != null && selectedAgencies.size() > 0) {
			for (int i = 0; i < selectedAgencies.size(); i++) {
				PhysicalHierarchyOfficeSearchResult agency = selectedAgencies.get(i);
				HierarchyNodeData data = new HierarchyNodeData(agency.getOfficeOid(), agency.getOfficeFullName(), HierarchyNodeData.AGENCY);
				// To indicate graphically the New Agency has been added.
				data.setDroppedOrAdded(true);
				new DefaultTreeNode(HierarchyNodeData.AGENCY, data, parentNode);
			}
		}
	}

	/**
	 * @return the companyName
	 */
	public String getCompanyName() {
		// find the selected company name
		for (int i = 0; i < companyHierList.length; i++) {
			if (companyHierList[i].getHierOid().equalsIgnoreCase(getCompany()))
				companyName = companyHierList[i].getHierLabel();
		}
		return companyName;
	}

	/**
	 * @param companyName
	 *            the companyName to set
	 */
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	/**
	 * @return the physicalHierarchyReturn
	 */
	public PhysicalHierarchyReturn getPhysicalHierarchyReturn() {
		return physicalHierarchyReturn;
	}


	/**
	 * @param physicalHierarchyReturn the physicalHierarchyReturn to set
	 */
	public void setPhysicalHierarchyReturn(
			PhysicalHierarchyReturn physicalHierarchyReturn) {
		this.physicalHierarchyReturn = physicalHierarchyReturn;
	}


	/**
	 * @return the physHierSourceInfo
	 */
	public PhysicalHierarchySourceInfo getPhysicalHierarchySourceInfo() {
		return physicalHierarchySourceInfo;
	}


	/**
	 * @param physHierSourceInfo the physHierSourceInfo to set
	 */
	public void setPhysicalHierarchySourceInfo(PhysicalHierarchySourceInfo physHierSourceInfo) {
		this.physicalHierarchySourceInfo = physHierSourceInfo;
	}


	/**
	 * @return the companyHierList
	 */
	public PhysicalHierarchyCompanyHier[] getCompanyHierList() {
		return companyHierList;
	}


	/**
	 * @param companyHierList the companyHierList to set
	 */
	public void setCompanyHierList(PhysicalHierarchyCompanyHier[] companyHierList) {
		this.companyHierList = companyHierList;
	}


	/**
	 * @return the hierarchyModalDialogVisible
	 */
	public boolean isHierarchyModalDialogVisible() {
		return hierarchyModalDialogVisible;
	}


	/**
	 * @param hierarchyModalDialogVisible the hierarchyModalDialogVisible to set
	 */
	public void setHierarchyModalDialogVisible(boolean hierarchyModalDialogVisible) {
		this.hierarchyModalDialogVisible = hierarchyModalDialogVisible;
	}

	/**
	 * @return the aggregationModalDialogVisible
	 */
	public boolean isAggregationModalDialogVisible() {
		return aggregationModalDialogVisible;
	}


	/**
	 * @param aggregationModalDialogVisible the aggregationModalDialogVisible to set
	 */
	public void setAggregationModalDialogVisible(boolean aggregationModalDialogVisible) {
		this.aggregationModalDialogVisible = aggregationModalDialogVisible;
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
	 * @return the enabledLocate
	 */
	public String getEnabledLocate() {
		if (selectedPhyHierNode == null)
			return "N";
		else
			return "Y";
	}

	/**
	 * @param enabledLocate the enabledLocate to set
	 */
	public void setEnabledLocate(String enabledLocate) {
		this.enabledLocate = enabledLocate;
	}

	/**
	 * @return the list of PhysicalHierarchyOfficeSearchResult objects.
	 */
	public List getPhysicalHierarchyOfficeSearchResult() {
		return physicalHierarchyOfficeSearchResult;
	}

	/**
	 * @return the list of PhysicalHierarchyACRSearchResult objects.
	 */
	public List getPhysicalHierarchyACRSearchResult() {
		return physicalHierarchyACRSearchResult;
	}

	/**
	 * @return the list of PhysicalHierarchyACRSearchResult objects.
	 */
	public List getPhysicalHierarchyAgentList() {
		return physicalHierarchyAgentList;
	}
	
	/**
	 * @return the EffectiveDate presentation only field.
	 */
	public Date getEffectiveDate() {
		return effectiveDate;
	}
		
	/**
	 * Sets the EffectiveDate presentation only field. This field is not
	 * directly associated with a business object.
	 * 
	 * @param value
	 *            the new value for the EffectiveDate presentation only field.
	 */
	public void setEffectiveDate(Date value) {
		effectiveDate = value;
	}

	/**
	 * @return the Company presentation only field.
	 */
	public String getCompany() {
		return company;
	}
		
	/**
	 * Sets the Company presentation only field. This field is not directly
	 * associated with a business object.
	 * 
	 * @param value
	 *            the new value for the Company presentation only field.
	 */
	public void setCompany(String value) {
		company = value;
	}

	/**
	 * @return the selectedHierarchyName
	 */
	public String getSelectedHierarchyName() {
		return selectedHierarchyName;
	}

	/**
	 * @param selectedHierarchyName
	 *            the selectedHierarchyName to set
	 */
	public void setSelectedHierarchyName(String selectedHierarchyName) {
		this.selectedHierarchyName = selectedHierarchyName;
	}
	/**
	 * @return the selectedHierarchyName
	 */
	public String getSelectedParentName() {
		return selectedParentName;
	}

	/**
	 * @param selectedHierarchyName
	 *            the selectedHierarchyName to set
	 */
	public void setSelectedParentName(String selectedParentName) {
		this.selectedParentName = selectedParentName;
	}
	/**
	 * @return the AgencyList presentation only field.
	 * @see #setAgencyList
	 */
	public String getAgencyList() {
		return agencyList;
	}
		
	/**
	 * Sets the AgencyList presentation only field. This field is not directly
	 * associated with a business object.
	 * 
	 * @param value
	 *            the new value for the AgencyList presentation only field.
	 */
	public void setAgencyList(String value) {
		agencyList = value;
	}

	/**
	 * @return the LocateID presentation only field.
	 */
	public String getLocateID() {
		return locateID;
	}

	/**
	 * @param value
	 *            the new value for the LocateID presentation only field.
	 */
	public void setLocateID(String value) {
		locateID = value;
	}

	/**
	 * @return the LocateType presentation only field.
	 */
	public String getLocateType() {
		return locateType;
	}

	/**
	 * @param value
	 *            the new value for the LocateType presentation only field.
	 */
	public void setLocateType(String value) {
		locateType = value;
	}

	/**
	 * @return the operation
	 */
	public String getOperation() {
		return operation;
	}

	/**
	 * @param operation the operation to set
	 */
	public void setOperation(String operation) {
		this.operation = operation;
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
	 * @return the srcTree
	 */
	public UITree getSrcTree() {
		return srcTree;
	}

	/**
	 * @param srcTree the srcTree to set
	 */
	public void setSrcTree(UITree srcTree) {
		this.srcTree = srcTree;
	}

	/**
	 * @return the targetTree
	 */
	public UITree getTargetTree() {
		return targetTree;
	}

	/**
	 * @param targetTree the targetTree to set
	 */
	public void setTargetTree(UITree targetTree) {
		this.targetTree = targetTree;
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
	 * @return the targetTreeState
	 */
	public Object getTargetTreeState() {
		return targetTreeState;
	}

	/**
	 * @param targetTreeState the targetTreeState to set
	 */
	public void setTargetTreeState(Object treeState) {
		this.targetTreeState = treeState;
	}

	/**
	 * @return the agencyTableRendered
	 */
	public boolean isAgencyTableRendered() {
		return agencyTableRendered;
	}

	/**
	 * @param agencyTableRendered the agencyTableRendered to set
	 */
	public void setAgencyTableRendered(boolean agencyTableRendered) {
		this.agencyTableRendered = agencyTableRendered;
	}

	/**
	 * @return the agentTableRendered
	 */
	public boolean isAgentTableRendered() {
		return agentTableRendered;
	}

	/**
	 * @param agentTableRendered the agentTableRendered to set
	 */
	public void setAgentTableRendered(boolean agentTableRendered) {
		this.agentTableRendered = agentTableRendered;
	}
	
	/**
	 * @return the agentListTableRendered
	 */
	public boolean isAgentListTableRendered() {
		return agentListTableRendered;
	}

	/**
	 * @param agentListTableRendered the agentListTableRendered to set
	 */
	public void setAgentListTableRendered(boolean agentListTableRendered) {
		this.agentListTableRendered = agentListTableRendered;
	}

	/**
	 * @return the clearBtnRendered
	 */
	public boolean isClearBtnRendered() {
		return clearBtnRendered;
	}

	/**
	 * @param clearBtnRendered the clearBtnRendered to set
	 */
	public void setClearBtnRendered(boolean clearBtnRendered) {
		this.clearBtnRendered = clearBtnRendered;
	}
	
	/**
	 * @return the clearAgentListBtnRendered
	 */
	public boolean isClearAgentListBtnRendered() {
		return clearAgentListBtnRendered;
	}

	/**
	 * @param clearAgentListBtnRendered the clearAgentListBtnRendered to set
	 */
	public void setClearAgentListBtnRendered(boolean clearAgentListBtnRendered) {
		this.clearAgentListBtnRendered = clearAgentListBtnRendered;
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
	 * @return the searchBtnDisabled
	 */
	public boolean isSearchBtnDisabled() {
		return searchBtnDisabled;
	}

	/**
	 * @param searchBtnDisabled the searchBtnDisabled to set
	 */
	public void setSearchBtnDisabled(boolean searchBtnDisabled) {
		this.searchBtnDisabled = searchBtnDisabled;
	}

	/**
	 * @return the newHierBtnDisabled
	 */
	public boolean isNewHierBtnDisabled() {
		return newHierBtnDisabled;
	}

	/**
	 * @param newHierBtnDisabled the newHierDisabled to set
	 */
	public void setNewHierBtnDisabled(boolean newHierBtnDisabled) {
		this.newHierBtnDisabled = newHierBtnDisabled;
	}
	
	/**
	 * @return the assignAgencyBtnDisabled
	 */
	public boolean isAssignAgencyBtnDisabled() {
		return assignAgencyBtnDisabled;
	}

	/**
	 * @param assignAgencyBtnDisabled the assignAgencyBtnDisabled to set
	 */
	public void setAssignAgencyBtnDisabled(boolean assignAgencyBtnDisabled) {
		this.assignAgencyBtnDisabled = assignAgencyBtnDisabled;
	}

	/**
	 * @return the addAggregationBtnDisabled
	 */
	public boolean isAddAggregationBtnDisabled() {
		return addAggregationBtnDisabled;
	}

	/**
	 * @param addAggregationBtnDisabled the addAggregationBtnDisabled to set
	 */
	public void setAddAggregationBtnDisabled(boolean addAggregationBtnDisabled) {
		this.addAggregationBtnDisabled = addAggregationBtnDisabled;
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
	 * @return the viewBtnDisabled
	 *//*
	public boolean isViewBtnDisabled() {
		return viewBtnDisabled;
	}

	*//**
	 * @param viewBtnDisabled the viewBtnDisabled to set
	 *//*
	public void setViewBtnDisabled(boolean viewBtnDisabled) {
		this.viewBtnDisabled = viewBtnDisabled;
	}*/
	
	/**
	 * @return the modifyBtnDisabled
	 */
	public boolean ismodifyBtnDisabled() {
		return modifyBtnDisabled;
	}

	/**
	 * @param modifyBtnDisabled the modifyBtnDisabled to set
	 */
	public void setModifyBtnDisabled(boolean modifyBtnDisabled) {
		this.modifyBtnDisabled = modifyBtnDisabled;
	}

	/**
	 * @return the undoBtnDisabled
	 */
	public String getUndoBtnDisabled() {
		if (!allChanges.isEmpty()) {
			undoBtnDisabled = "false";
		} else {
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
		if (hierChangesSourceInfoList.size() > 0 || !allChanges.isEmpty()) {
			submitBtnDisabled = "false";
		} else {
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
	 * @return the locateBtnDisabled
	 */
	public boolean isLocateBtnDisabled() {
		return !(targetTreeModel != null);
	}

	/**
	 * @return A flag indicating whether the Physical hierarchy tree should be
	 *         rendered.
	 */
	public boolean isRightTreeRendered() {
		return targetTreeModel != null;
	}

	/**
	 * Respond to a click on the <em>Search</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String search() {
		if (!validateSearch()) {
			return null;
		}
		try {
			cacheExpandedNodesKey.clear();
			setOperation("SEARCH");
			fetchPhysicalHierarchyData();
		} catch (WebServiceException e) {
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
		}
		return null;
	}
	
	/**
	 * Validate search functionality.
	 * 
	 * @return <code>true</code>if validation is successful, <code>false</code>
	 *         otherwise.
	 */
	private boolean validateSearch() {

		if (getEffectiveDate() == null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_effective_date"));
		}
		if (getCompany() == null || getCompany().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_selected_company"));
		}
		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
	}
	
	/**
	 * Respond to a click on the <em>Assign Agencies</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String assignAgencies() {
		physicalHierarchySourceInfo = (PhysicalHierarchySourceInfo) getBean("physicalHierarchySourceInfo");
		physicalHierarchySourceInfo.setSourceInfoCompany(getCompany());
		physicalHierarchySourceInfo.setCompanyName(getCompanyName());
		physicalHierarchySourceInfo.setSourceInfoHierarchy(agencyNodeOid);
		HierarchyNodeData data = (HierarchyNodeData) selectedNode.getData();
		physicalHierarchySourceInfo.setSourceInfoTarget(data.getNodeKey());
		setSelectedHierarchyName(data.getNodeLabel());
		physicalHierarchySourceInfo.setSourceInfoDate(DateHelper
				.toFormattedNumericString(getEffectiveDate()));
		FacesUtils.setRequestAttribute("PhyHierRequestParam", physicalHierarchySourceInfo);
		setPageStateInSession();
		return "PHYSHIERASSIGNAGENCIES";
	}
	
	/**
	 * Setting the current Page State to the Session before navigation to Assign
	 * Agency Page, so that the saved state could be restored later, on coming
	 * back from Assign Agency Page.
	 */
	private void setPageStateInSession() {
		Map<String, Object> pageState = new HashMap<String, Object>();
		pageState.put("srcTreemodel", getSrcTreeModel());
		pageState.put("targetTreemodel", getTargetTreeModel());
		pageState.put("targetState", getTargetTreeState());
		pageState.put("hierarchyChanges", hierChangesSourceInfoList);
		FacesUtils.setSessionAttribute("PageState", pageState);
	}

	public void companyChanged(ValueChangeEvent event) {
		if (!event.getNewValue().toString().equals("")) {
			setCompany((String) event.getNewValue());
		}
	}

	/**
	 * Fetch the Physical Hierarchy Data
	 * 
	 * @throws WebServiceException
	 */
	private void fetchPhysicalHierarchyData() throws WebServiceException {

		PhysicalHierarchy request = (PhysicalHierarchy) getBean("physicalHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		PhysicalHierarchySourceInfo sourceInfo = (PhysicalHierarchySourceInfo) getBean("physicalHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid(new String []{getCompany()});
		
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		sourceInfo.setSourceInfoFirst("1");
		sourceInfo.setSourceInfoLast(maxRecordCount);
		
		PhysicalHierarchyRequest physicalHierRequest = (PhysicalHierarchyRequest) getBean("physicalHierarchyRequest");
		physicalHierRequest.setSourceInfo(sourceInfo);
		physicalHierRequest.setTransSubType("gethierarchy");
		request.setPhysicalHierarchyRequest(physicalHierRequest);
		try {
			// Invoke Physical Hierarchy Get Hierarchy Web Service
			PhysicalHierarchy response = (PhysicalHierarchy) getStub().process(request);
			if (response != null && response.getPhysicalHierarchyResponse() != null ) {
				buildPhysicalHierTree(response.getPhysicalHierarchyResponse().getPhysHierReturn());
				buildUnassAgencyHier(null, response.getPhysicalHierarchyResponse().getPhysHierReturn(), maxRecordCount);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 * Fetch the additional unassigned agencies list of the selected Physical Hierarchy.
	 * 
	 * @throws WebServiceException
	 */
	private void fetchUnassignedAgencies(TreeNode parentNode, String firstNodeIndex) {
		
		if (selectedPhyHierNode == null)
			return;
		
		PhysicalHierarchy request = (PhysicalHierarchy) getBean("physicalHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		PhysicalHierarchySourceInfo sourceInfo = (PhysicalHierarchySourceInfo) getBean("physicalHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid(new String []{getCompany()});
		
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		long lastRowIndex = Long.valueOf(firstNodeIndex) + Long.valueOf(maxRecordCount) - 1;
		
		sourceInfo.setSourceInfoFirst(firstNodeIndex);
		sourceInfo.setSourceInfoLast(Long.valueOf(lastRowIndex).toString());
		
		PhysicalHierarchyRequest physicalHierRequest = (PhysicalHierarchyRequest) getBean("physicalHierarchyRequest");
		physicalHierRequest.setSourceInfo(sourceInfo);
		physicalHierRequest.setTransSubType("getunassigned");
		request.setPhysicalHierarchyRequest(physicalHierRequest);
		try {
			// Invoke the get unassigned agencies Web Service
			PhysicalHierarchy response = (PhysicalHierarchy) getStub().process(request);
			if (response != null && response.getPhysicalHierarchyResponse() != null) {
				buildUnassAgencyHier(parentNode, response
						.getPhysicalHierarchyResponse().getPhysHierReturn(), Long.valueOf(lastRowIndex).toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
	}
	
	/**
	 * Fetch the Physical Hierarchy Initial Data
	 * 
	 * @throws WebServiceException
	 */
	private void fetchPhysicalHierInitialData() throws WebServiceException {

		PhysicalHierarchy request = (PhysicalHierarchy) getBean("physicalHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		PhysicalHierarchySourceInfo sourceInfo = (PhysicalHierarchySourceInfo) getBean("physicalHierarchySourceInfo");

		PhysicalHierarchyRequest physicalHierRequest = (PhysicalHierarchyRequest) getBean("physicalHierarchyRequest");
		physicalHierRequest.setSourceInfo(sourceInfo);
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		sourceInfo.setSourceInfoFirst("1");
		sourceInfo.setSourceInfoLast(maxRecordCount);
		
		physicalHierRequest.setTransSubType("initial");
		request.setPhysicalHierarchyRequest(physicalHierRequest);
		try {
			// Invoke Physical Hierarchy Initial Web Service
			PhysicalHierarchy response = (PhysicalHierarchy) getStub().process(request);
			if (response != null && response.getPhysicalHierarchyResponse() != null) {
				companyHierList = response.getPhysicalHierarchyResponse().getPhysHierReturn().getCompanyHierList();
				buildUnassAgencyHier(null, response.getPhysicalHierarchyResponse().getPhysHierReturn(), maxRecordCount);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 * Build list of choices for company.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyOptions() {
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
	 * Build list of radio button choices for locate.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getLocateTypeOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("O","Locate Agency ID"));
		selectItemsList.add(new SelectItem("A","Locate Agent ID"));
		return selectItemsList;
	}
	
	/**
	 * Build Unassigned Agencies Hierarchy as a left tree.
	 * 
	 * @param parentNode
	 * 		  node in which child nodes needs to be appended as its subordinates
	 * @param phyHierReturn
	 * 		  contains an array which have the list of all child nodes to be appended
	 * @param lastNodeIndex
	 * 		  Maximum Index of the node which could be fetched.
	 */
	private void buildUnassAgencyHier(TreeNode parentNode, PhysicalHierarchyReturn phyHierReturn, String lastNodeIndex) {
		
		TreeNode root = null;
		DefaultTreeNode agencyNode = null;
		if (parentNode == null) {
			root = new DefaultTreeNode();
			if (agencyNodeOid == null && agencyNodeRootName == null) {
				agencyNodeOid = phyHierReturn.getPhysHeirRootOid();
				agencyNodeRootName = phyHierReturn.getPhysHierRootName();
			}
			HierarchyNodeData rootData = new HierarchyNodeData(agencyNodeOid, agencyNodeRootName, "COMPANY");
			agencyNode = new DefaultTreeNode("COMPANY", rootData, root);
			cacheExpandedNodesKey.add(agencyNodeOid);
		} else
			agencyNode = (DefaultTreeNode)parentNode;
		
		if (phyHierReturn != null && phyHierReturn.getUnassOffices() != null
				&& phyHierReturn.getUnassOffices().getReturnUnassOffice() != null) {
			for (int i = 0; i < phyHierReturn.getUnassOffices().getReturnUnassOffice().length; i++) {
				if (phyHierReturn.getUnassOffices().getReturnUnassOffice()[i].getOfficeOid() != null) {
					HierarchyNodeData data = new HierarchyNodeData(
							phyHierReturn.getUnassOffices().getReturnUnassOffice()[i].getOfficeOid(),
							phyHierReturn.getUnassOffices().getReturnUnassOffice()[i].getOfficeName(),
							HierarchyNodeData.AGENCY);
					
					new DefaultTreeNode(HierarchyNodeData.AGENCY, data, agencyNode);
				}
			} //End For loop.
			
			if (phyHierReturn.getUnassOffices().getMoreIndicator() != null
					&& phyHierReturn.getUnassOffices().getMoreIndicator().equalsIgnoreCase("yes")) {
				// Add the dummy child node, which indicates there are more child nodes, on clicking of
				// which the next set of child nodes of the parent of the dummy child node will be fetched.
				String nodeKey = HierarchyNodeData.MORE_ROWS_INDICATOR_NODE + String.valueOf(Long.valueOf(lastNodeIndex) + 1);
				HierarchyNodeData moreNodedata = new HierarchyNodeData(nodeKey,
						HierarchyNodeData.LOAD_MORE_ROWS,
						HierarchyNodeData.MORE_ROWS_IND);
				
				new DefaultTreeNode(HierarchyNodeData.MORE_ROWS_IND, moreNodedata, agencyNode);
			}
		}
		
		if (parentNode == null)
			setSrcTreeModel(root);
	}

	/**
	 * Build Physical Hierarchy as a Right tree
	 */
	private void buildPhysicalHierTree(PhysicalHierarchyReturn phyHierReturn) {

		// find the selected company name
		String selectedCompName = getCompanyName();
		TreeNode root = new DefaultTreeNode();
		
		// Set the Root Company node
		HierarchyNodeData rootData = new HierarchyNodeData(getCompany(), selectedCompName, "COMPANY");
		DefaultTreeNode compNode = new DefaultTreeNode("COMPANY", rootData, root);
		
		// First check whether to build the new hierarchy which is just added
		if (phyHierReturn != null && phyHierReturn.getPhysHierStatus() != null && phyHierReturn.getPhysHierStatus().equals("added")) {
			HierarchyNodeData phyHierNodeData = new HierarchyNodeData(
					phyHierReturn.getExpandedHier(0).getExpandedHierObj(),
					phyHierReturn.getExpandedHier(0).getExpandedHierName(),
					HierarchyNodeData.PHYSICAL_HIERARCHY, 
					phyHierReturn.getExpandedHier(0).getAssignmentObj(),
					phyHierReturn.getExpandedHier(0).getAssignmentName());
			
			DefaultTreeNode phyHierNode = new DefaultTreeNode(HierarchyNodeData.PHYSICAL_HIERARCHY, phyHierNodeData, compNode);
			selectedPhyHierNode = phyHierNode;
			setTargetTreeModel(root);
			setNewHierBtnDisabled(true);
			setTargetTreeRendered(true);

		} else if (phyHierReturn.getReturnHier() != null && phyHierReturn.getReturnHier().length > 0) {

			for (int i = 0; i < phyHierReturn.getReturnHier().length; i++) {
				// Set the Top Level Hierarchy
				HierarchyNodeData phyHierNodeData = new HierarchyNodeData(
						phyHierReturn.getReturnHier()[i].getHierObj(),
						phyHierReturn.getReturnHier()[i].getHierName(),
						HierarchyNodeData.PHYSICAL_HIERARCHY);
				DefaultTreeNode phyHierNode = new DefaultTreeNode(HierarchyNodeData.PHYSICAL_HIERARCHY, phyHierNodeData, compNode);
				selectedPhyHierNode = phyHierNode;
				
				if (phyHierReturn.getReturnHier()[i].getExpandedHier() != null) {
					for (int j = 0; j < phyHierReturn.getReturnHier()[i].getExpandedHier().length; j++) {
						
						HierarchyNodeData data = new HierarchyNodeData(
								phyHierReturn.getReturnHier()[i].getExpandedHier()[j].getExpandedHierObj(),
								phyHierReturn.getReturnHier()[i].getExpandedHier()[j].getExpandedHierName(),
								phyHierReturn.getReturnHier()[i].getExpandedHier()[j].getExpandedHierType().toUpperCase(),
								phyHierReturn.getReturnHier()[i].getExpandedHier()[j].getAssignmentObj(),
								phyHierReturn.getReturnHier()[i].getExpandedHier()[j].getAssignmentName());
						
						DefaultTreeNode child = new DefaultTreeNode(phyHierReturn.getReturnHier()[i].getExpandedHier()[j].getExpandedHierType().toUpperCase(),
								data, phyHierNode);
						
						if (phyHierReturn.getReturnHier()[i].getExpandedHier()[j].getExpandedHierExpandable().equalsIgnoreCase("yes")) {
							// If the node has children, then add the dummy child to indicate that it is not the leaf node.
							// The children of the node will be retrieved later on during the expansion of this node.
							HierarchyHelper.addDummyChildNode(child);
							data.setHasChildren(true);
						}
					} // End For loop.
					if (phyHierReturn.getReturnHier()[i].getMoreIndicator() != null
							&& phyHierReturn.getReturnHier()[i].getMoreIndicator().equalsIgnoreCase("yes")) {
						// Add the dummy child node, which indicates there are more child nodes, on clicking of
						// which the next set of child nodes of the parent of the dummy child node will be fetched.
						String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
						String nodeKey = HierarchyNodeData.MORE_ROWS_INDICATOR_NODE + String.valueOf(Long.valueOf(maxRecordCount) + 1);
						HierarchyNodeData moreNodedata = new HierarchyNodeData(nodeKey,
								HierarchyNodeData.LOAD_MORE_ROWS,
								HierarchyNodeData.MORE_ROWS_IND);
						
						new DefaultTreeNode(HierarchyNodeData.MORE_ROWS_IND, moreNodedata, phyHierNode);
					}
				}
			}
			
			setTargetTreeModel(root);
			setNewHierBtnDisabled(true);
			setTargetTreeRendered(true);
		} else {
			setNewHierBtnDisabled(false);
			setTargetTreeRendered(false);
			FacesUtils.addInfoMessage(errorUtil.getMessage("no_phy_hier_found"));
		}
	}

	/**
	 * Respond to user clicking on a tree in order to expand or collapse a node.<br>
	 * The action taken in response will set a flag to prevent further automatic
	 * expansion of all tree nodes.
	 * 
	 * @param event
	 *        The JSF-fired event encapsulating information associated with a
	 *        tree node being expanded or collapsed.
	 */
	public void onNodeExpand(NodeExpandEvent nodeExpandedEvent) {

		// Get the model node of this node.
		TreeNode expandedTreeModelNode = nodeExpandedEvent.getTreeNode();
		if (expandedTreeModelNode != null) {
			HierarchyNodeData data = (HierarchyNodeData) expandedTreeModelNode.getData();
			if (!(data.getNodeFace().equalsIgnoreCase("COMPANY") || data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.PHYSICAL_HIERARCHY))) {

				// Fetch the child nodes only if the node has already been added
				// to the database.
				if (!data.getNodeKey().contains(HierarchyNodeData.NEW_NODE)) {
					// If the node is more rows indicator node.
					if (data.getNodeKey().contains(HierarchyNodeData.MORE_ROWS_INDICATOR_NODE)) {
						String nextNodeIndex = data.getNodeKey().split(":")[1];
						TreeNode parentNode = expandedTreeModelNode.getParent();
						HierarchyHelper.removeChild(parentNode, data.getNodeKey());
						HierarchyNodeData parentData = (HierarchyNodeData) parentNode.getData();
						if (parentData != null && parentData.getNodeKey() != null && parentData.getNodeKey().equals(agencyNodeOid)) {
							fetchUnassignedAgencies(parentNode, nextNodeIndex);
						} else
							fetchChildNodes(parentNode, nextNodeIndex);
					}
					// If the parent node has been expanded earlier, skip fetching the child nodes again.
					else if (!cacheExpandedNodesKey.contains(data.getNodeKey())) {
						fetchChildNodes(expandedTreeModelNode, "1");
						cacheExpandedNodesKey.add(data.getNodeKey());
					}
				}
			}
		}
	}

	/**
	 * Fetch the Child Nodes Data.
	 * 
	 * @param parentNode
	 *            node whose child nodes need to be fetched
	 */
	private void fetchChildNodes(TreeNode parentNode, String firstNodeIndex) {
		PhysicalHierarchy request = (PhysicalHierarchy) getBean("physicalHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		PhysicalHierarchySourceInfo sourceInfo = (PhysicalHierarchySourceInfo) getBean("physicalHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid( new String[] {((HierarchyNodeData)parentNode.getData()).getNodeKey()});
		
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		long lastRowIndex = Long.valueOf(firstNodeIndex) + Long.valueOf(maxRecordCount) - 1;
		
		sourceInfo.setSourceInfoFirst(firstNodeIndex);
		sourceInfo.setSourceInfoLast(Long.valueOf(lastRowIndex).toString());
		
		PhysicalHierarchyRequest physicalHierRequest = (PhysicalHierarchyRequest) getBean("physicalHierarchyRequest");
		physicalHierRequest.setSourceInfo(sourceInfo);
		physicalHierRequest.setTransSubType("expandhierarchy");
		request.setPhysicalHierarchyRequest(physicalHierRequest);
		try {
			// Invoke Expand Hierarchy Web Service which returns the child node/nodes
			PhysicalHierarchy response = (PhysicalHierarchy) getStub().process(request);
			if (response != null && response.getPhysicalHierarchyResponse() != null) {
				addChildNodes(parentNode, response.getPhysicalHierarchyResponse().getPhysHierReturn(), Long.valueOf(lastRowIndex).toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
	}

	/**
	 * Adding the child nodes on the expansion of the parent node
	 * 
	 * @param parentNode
	 * 		  node in which child nodes needs to be appended as its subordinates
	 * @param phyHierReturn
	 * 		  contains an array which have the list of all child nodes to be appended
	 * @param lastNodeIndex
	 * 		  Maximum Index of the node which could be fetched.
	 */
	private void addChildNodes(TreeNode parentNode, PhysicalHierarchyReturn phyHierReturn, String lastNodeIndex) {
		
		// First remove the dummy child which was added while building the nodes
		HierarchyHelper.removeChild(parentNode, HierarchyNodeData.DUMMY_CHILD_NODE_KEY);

		if (phyHierReturn != null && phyHierReturn.getExpandedHier() != null) {
			for (int i = 0; i < phyHierReturn.getExpandedHier().length; i++) {

				HierarchyNodeData data = new HierarchyNodeData(
						phyHierReturn.getExpandedHier()[i].getExpandedHierObj(),
						phyHierReturn.getExpandedHier()[i].getExpandedHierName(),
						phyHierReturn.getExpandedHier()[i].getExpandedHierType().toUpperCase(),
						phyHierReturn.getExpandedHier()[i].getAssignmentObj(),
						phyHierReturn.getExpandedHier()[i].getAssignmentName());
				
				DefaultTreeNode child = new DefaultTreeNode(phyHierReturn.getExpandedHier()[i].getExpandedHierType().toUpperCase(), data, parentNode);
				
				if (phyHierReturn.getExpandedHier()[i].getExpandedHierExpandable().equalsIgnoreCase("yes")) {
					// If the node has children, then add the dummy child to indicate that it is not the leaf node.
					// The children of the node will be retrieved later on during the expansion of this node.
					HierarchyHelper.addDummyChildNode(child);
					data.setHasChildren(true);
				}
			} // End For loop.
			
			if (phyHierReturn.getMoreIndicator() != null && phyHierReturn.getMoreIndicator().equalsIgnoreCase("yes")) {
				// Add the dummy child node, which indicates there are more child nodes, on clicking of
				// which the next set of child nodes of the parent of the dummy child node will be fetched.
				String nodeKey = HierarchyNodeData.MORE_ROWS_INDICATOR_NODE + String.valueOf(Long.valueOf(lastNodeIndex) + 1);
				HierarchyNodeData moreNodedata = new HierarchyNodeData(nodeKey,
						HierarchyNodeData.LOAD_MORE_ROWS,
						HierarchyNodeData.MORE_ROWS_IND);
				new DefaultTreeNode(HierarchyNodeData.MORE_ROWS_IND, moreNodedata, parentNode);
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
		HierarchyNodeData data = (HierarchyNodeData) nodeSelectedEvent.getTreeNode().getData();
		// If the node is more indicator node.
		if (data.getNodeKey().contains(HierarchyNodeData.MORE_ROWS_INDICATOR_NODE))
			addMoreChildNodes(selectedNode.getParent(), data);
	}
	
	/**
	 * Respond to user selecting a node in the target tree.<br>
	 * 
	 * @param event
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
			selectedNode = nodeSelectedEvent.getTreeNode();
			selectedNode.setSelected(true);
			enableDisableButtons((HierarchyNodeData) selectedNode.getData());
		}
	}
	
	/**
	 * 
	 * @param parentNode
	 * @param data
	 */
	private void addMoreChildNodes(TreeNode parentNode, HierarchyNodeData data) {
		String nextNodeIndex = data.getNodeKey().split(":")[1];
		HierarchyHelper.removeChild(parentNode, data.getNodeKey());
		fetchChildNodes(parentNode, nextNodeIndex);
	}
	
	/**
	 * To Enable or Disable buttons on the node selection
	 * 
	 * @param HierarchyNodeData
	 *        Data corresponding to the selected Node
	 */
	public void enableDisableButtons(HierarchyNodeData data) {
		
		// First check if the node is either dropped or added in the Target
		// Hierarchy and node is not of type "PHYSICALHIER" or "AGGREGATION ", then all the
		// buttons, in the Right of the Target Hierarchy, should be disabled.
		if (data.isDroppedOrAdded() && !(data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.PHYSICAL_HIERARCHY) 
						|| data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION))) {
			disableAllButtons();
			if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGENCY))
				enableRemoveButtonForAssignedAgencyNodes(data);
				
		} else if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.PHYSICAL_HIERARCHY)) {
			setNodeType("Physical Hierarchy");
			setSelectedHierarchyName(data.getNodeLabel());
			setSelectedParentName(((HierarchyNodeData)selectedNode.getParent().getData()).getNodeLabel());
			setAssignAgencyBtnDisabled(false);
			setAddAggregationBtnDisabled(false);
			//setViewBtnDisabled(false);
			setModifyBtnDisabled(false);
			setRemoveBtnDisabled(false);
		} else if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION)) {
			setNodeType("Aggregation");
			setAssignAgencyBtnDisabled(false);
			setAddAggregationBtnDisabled(false);
			//setViewBtnDisabled(false);
			setModifyBtnDisabled(false);
			setRemoveBtnDisabled(false);
		} else if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGENCY)) {
			setNodeType("Agency");
			setAssignAgencyBtnDisabled(true);
			setAddAggregationBtnDisabled(true);
			//setViewBtnDisabled(true);
			setModifyBtnDisabled(true);
			setRemoveBtnDisabled(false);
		} else if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.MORE_ROWS_IND)) {
			setAssignAgencyBtnDisabled(true);
			setAddAggregationBtnDisabled(true);
			//setViewBtnDisabled(true);
			setModifyBtnDisabled(true);
			setRemoveBtnDisabled(true);
		}
	}
	
	/**
	 * Enable the remove button for the node of AGENCY type which is added from the
	 * Assign Agency Page.
	 * 
	 * @param data
	 *            Data associated with the selected Agency node.
	 */
	private void enableRemoveButtonForAssignedAgencyNodes(HierarchyNodeData data) {
		for (int i = 0; i < hierChangesSourceInfoList.size(); i++) {
			PhysicalHierarchySourceInfo sourceInfo = hierChangesSourceInfoList.get(i);
			boolean isFound = false;
			if (sourceInfo != null && sourceInfo.getTransactionMode() == PhysicalHierarchySourceInfo.ASSIGN_AGENCY) {
				if (sourceInfo.getSourceInfoOid() != null && sourceInfo.getSourceInfoOid().length > 0) {
					for (int j = 0; j < sourceInfo.getSourceInfoOid().length; j++) {
						if (data.getNodeKey().equals(sourceInfo.getSourceInfoOid()[j])) {
							// Enable the remove button for the node of type "AGENCY"
							// which is added from the Assign Agency page.
							setRemoveBtnDisabled(false);
							setNodeType("Agency");
							isFound = true;
							break;
						}
					} //End Inner For Loop.
				}
			}
			if (isFound)
				break;
		} //End Outer For Loop.
	}
	
	/**
	 * Respond to user's dropping of a tree node in the right tree.
	 * 
	 * @param event
	 *        The JSF-fired event encapsulating information associated with a
	 *        tree node being dropped.
	 */
	public void onNodeDrop(DragDropEvent event) {
		TreeNode dragSourceNode = null;
        TreeNode dropTargetNode = null;
        String draggedFromTreeId = null;
		String droppedOnTreeId = null;
		String nodePath[] = null;
		
		nodePath = event.getDragId().split(":");
		
		if (nodePath.length == 4) {
			draggedFromTreeId = nodePath[1];
			if (draggedFromTreeId != null && draggedFromTreeId.equals("agencyTree")) 
				dragSourceNode = HierarchyHelper.findTreeNode(srcTreeModel, nodePath[2]);
			else if (draggedFromTreeId != null && draggedFromTreeId.equals("targetTree")) 
				dragSourceNode = HierarchyHelper.findTreeNode(targetTreeModel, nodePath[2]);
		}
			
		nodePath = event.getDropId().split(":");
		if (nodePath.length == 4) {
			droppedOnTreeId = nodePath[1];
			dropTargetNode = HierarchyHelper.findTreeNode(targetTreeModel, nodePath[2]);
		}
		
		try {
			HierarchyChange change = new HierarchyChange(errorUtil);
			change.execute(dragSourceNode, dropTargetNode, null, ((HierarchyNodeData)dragSourceNode.getData()).isHasChildren());
			if (draggedFromTreeId != null && draggedFromTreeId.equals(droppedOnTreeId)) {
				// Moved within the same hierarchy
				change.setTypeOfChange(HierarchyChange.RIGHT_TO_RIGHT);
			} else {
				change.setTypeOfChange(HierarchyChange.LEFT_TO_RIGHT);
			}
			saveHierarchyChange(change);
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}
	}

	/**
	 * Respond to user's dropping of a tree node in the left tree.
	 * 
	 * @param event
	 *        The JSF-fired event encapsulating information associated with a
	 *        tree node being dropped.
	 */
	public void onNodeDropOnLeft(DragDropEvent event) {
		TreeNode dragSourceNode = null;
        TreeNode dropTargetNode = null;
        
        String nodePath[] = null;
        nodePath = event.getDragId().split(":");
		
		if (nodePath.length == 4)
			dragSourceNode = HierarchyHelper.findTreeNode(targetTreeModel, nodePath[2]);
		
		nodePath = event.getDropId().split(":");
		if (nodePath.length == 4)
			dropTargetNode = HierarchyHelper.findTreeNode(srcTreeModel, nodePath[2]);
		
		try {
			HierarchyChange change = new HierarchyChange(errorUtil);
			change.execute(dragSourceNode, dropTargetNode, null, false);
			change.setTypeOfChange(HierarchyChange.RIGHT_TO_LEFT);
			saveHierarchyChange(change);
		} catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
		}
	}

	/**
	 * Save the given <em>change</em> to be used later to support functions
	 * associated with <em>Undo</em> and <em>Submit</em> buttons.
	 * 
	 * @param change
	 *            The change to be saved.
	 */
	public void saveHierarchyChange(HierarchyChange change) {
		allChanges.push(change);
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
	 * Respond to a click on the <em>Locate</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */

	public String locate() {
		
		boolean isFound = false;
		setPhysicalHierarchyOfficeSearchResultSelectedRows("");
		setPhysicalHierarchyACRSearchResultSelectedRows("");
		clearLocatedNode(targetTreeModel);
		// Reset the data scroller to the 1st page.
		setPhysicalHierarchyOfficeSearchResultDataScrollerPage(1);
		setPhysicalHierarchyACRSearchResultDataScrollerPage(1);
		
		if (!validateLocate()) {
			return null;
		}
		if (getLocateType() != null && getLocateType().equalsIgnoreCase("O")) {
			try {
				setAgentTableRendered(false);
				isFound = locateAgencyAgentData(getLocateID(), false);
				if (isFound)
					setAgencyTableRendered(true);
			} catch (WebServiceException e) {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			}
		} else if (getLocateType() != null && getLocateType().equalsIgnoreCase("A")) {
			try {
				setAgencyTableRendered(false);
				isFound = locateAgencyAgentData(getLocateID(), true);
				if (isFound)
					setAgentTableRendered(true);
			} catch (WebServiceException e) {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			}
		} 
		if (isFound) {
			setOperation("LOCATE");
			setSearchBtnDisabled(true);
			// Render Clear Button
			setClearBtnRendered(true);
		}
		return null;
	}
	
	/**
	 * Validate locate functionality.
	 * 
	 * @return <code>true</code>if validation is successful, <code>false</code>
	 *         otherwise.
	 */
	private boolean validateLocate(){
		
		if (getLocateType() == null || getLocateType().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_locate_selected"));
		}
		if (getLocateID() == null || getLocateID().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_locate_id"));
		}
		
		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
	}

	/**
	 * Locate the Agency/Agent Data
	 * 
	 * @throws WebServiceException
	 */
	private boolean locateAgencyAgentData(String id, boolean isLocateAgent) throws WebServiceException {

		boolean isFound = false;

		PhysicalHierarchy request = (PhysicalHierarchy) getBean("physicalHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		PhysicalHierarchyRequest physicalHierRequest = (PhysicalHierarchyRequest) getBean("physicalHierarchyRequest");
		PhysicalHierarchySourceInfo sourceInfo = (PhysicalHierarchySourceInfo) getBean("physicalHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		
		if (selectedPhyHierNode != null)
			sourceInfo.setSourceInfoHierarchy(((HierarchyNodeData)selectedPhyHierNode.getData()).getNodeKey());
		
		if (isLocateAgent) {
			// Locate for Agent
			sourceInfo.setSourceInfoAgentID(id);
			if (locateAgentList) {
				physicalHierRequest.setTransType("agentid");
				sourceInfo.setSourceInfoHierarchy(null);
			} else
				physicalHierRequest.setTransType("agent");
		} else {
			// Locate for Agency
			sourceInfo.setSourceInfoOfficeID(id.toUpperCase());
			physicalHierRequest.setTransType("hieroffice");
		}
		
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		sourceInfo.setSourceInfoLast(maxRecordCount);
		physicalHierRequest.setSourceInfo(sourceInfo);
		physicalHierRequest.setTransSubType("search");
		request.setPhysicalHierarchyRequest(physicalHierRequest);
		try {
			// Invoke Search Agent/Agency Web Service
			PhysicalHierarchy response = (PhysicalHierarchy) getStub().process(request);
			if (response != null && response.getPhysicalHierarchyResponse() != null) {
				if (isLocateAgent) {
					if (response.getPhysicalHierarchyResponse().getSearchResult() == null) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("no_agent_record"));
					} else {
						isFound = true;
						if (locateAgentList) {
							if (response.getPhysicalHierarchyResponse().getSearchResult().getAgentResultArr() != null)
								physicalHierarchyAgentList = Arrays.asList(response.getPhysicalHierarchyResponse()
										.getSearchResult().getAgentResultArr());
							else
								FacesUtils.addErrorMessage(errorUtil.getMessage("no_agent_record"));
							agentListTableRendered = true;
							locateAgentList = false;
							clearAgentListBtnRendered = true;
						} else {
							if (response.getPhysicalHierarchyResponse().getSearchResult().getAcrResultArr() != null)
								physicalHierarchyACRSearchResult = Arrays.asList(response.getPhysicalHierarchyResponse()
										.getSearchResult().getAcrResultArr());
							else
								FacesUtils.addErrorMessage(errorUtil.getMessage("no_agent_record"));
						}
					}
				}
				else {
					if (response.getPhysicalHierarchyResponse().getSearchResult() == null) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("no_agency_record"));
					} else {
						isFound = true;
						if (response.getPhysicalHierarchyResponse().getSearchResult().getOfficeResultArr() != null)
							physicalHierarchyOfficeSearchResult = Arrays.asList(response.getPhysicalHierarchyResponse()
									.getSearchResult().getOfficeResultArr());
						else
							FacesUtils.addErrorMessage(errorUtil.getMessage("no_agency_record"));
					}
				}
				
				if (response.getPhysicalHierarchyResponse().getSearchResult() != null
						&& response.getPhysicalHierarchyResponse().getSearchResult().getMoreIndicator() != null
						&& response.getPhysicalHierarchyResponse().getSearchResult().getMoreIndicator().equalsIgnoreCase("yes")) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("search_refinement_required", maxRecordCount));
				}
		  }
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
		return isFound;
	}
	
	
	/**
	 * Respond to a click on the <em>Clear</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String clear() {
		setLocateID("");
		setLocateType("");
		setAgencyTableRendered(false);
		setAgentTableRendered(false);
		setClearBtnRendered(false);
		setSearchBtnDisabled(false);
		setAssignAgencyBtnDisabled(true);
		setAddAggregationBtnDisabled(true);
		//setViewBtnDisabled(true);
		setModifyBtnDisabled(true);
		setOperation("");
		clearLocatedNode(targetTreeModel);
		if (selectedNode != null) {
			selectedNode.setSelected(false);
			((HierarchyNodeData)selectedNode.getData()).setLocated(false);
			selectedNode = null;
		}

		return null;
	}
	
	/**
	 * Respond to a click on the <em>Clear Agent List</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String clearAgentList() {
		physicalHierarchyAgentList = null;
		physicalHierarchyAgentSearchResultTableModel=null;
		FacesContext.getCurrentInstance().renderResponse();
		return FacesUtils.getCurrentViewId();
	}
	
	/**
	 * 	Clear the located node
	 * 
	 * @return A flag indicating whether the node to be located was found.
	 */
	private void clearLocatedNode(TreeNode node) {
		if (node != null && node.getChildren() != null) {
			List<TreeNode> children = node.getChildren();
			for (TreeNode treeNode : children) {
				HierarchyNodeData nodeData = (HierarchyNodeData) treeNode.getData();
				if (nodeData != null && nodeData.isLocated())
					nodeData.setLocated(false);
				
				if (!treeNode.isLeaf())
					clearLocatedNode(treeNode);
			}
		}
	}
	
	/**
	 * Respond to a click on the <em>Remove</em> button. Delete either the
	 * selected Aggregation, Agency or ACR tree node component from the Target
	 * Tree component
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String remove() {
		
		HierarchyHelper.removeChild(selectedNode.getParent(), ((HierarchyNodeData) selectedNode.getData()).getNodeKey());
		PhysicalHierarchySourceInfo sourceInfo = (PhysicalHierarchySourceInfo) getBean("physicalHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid(new String[] { ((HierarchyNodeData) selectedNode.getData()).getNodeKey() });
		
		if (selectedNode.getParent() != null && selectedNode.getParent().getData() != null)
			sourceInfo.setSourceInfoTarget(((HierarchyNodeData)selectedNode.getParent().getData()).getNodeKey());
		
		if (((HierarchyNodeData) selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.PHYSICAL_HIERARCHY)) {
			setTargetTree(null);
			setTargetTreeRendered(false);
			sourceInfo.setTransactionMode(physicalHierarchySourceInfo.DELETE_HIERARCHY);
			
			// Clear any updates done previously within the selected Physical hierarchy as  
			// the Physical hierarchy will be deleted on clicking the Submit button
			cacheExpandedNodesKey.clear();
			hierChangesSourceInfoList.clear();
			selectedPhyHierNode = null;
			targetTreeModel = null;
		} else {
			sourceInfo.setTransactionMode(PhysicalHierarchySourceInfo.DELETE_NODE);
			
			// If the child node/nodes of the removed node has been updated
			// earlier, remove them from the changes list.
			Iterator<PhysicalHierarchySourceInfo> changesIterator = hierChangesSourceInfoList.iterator();
			while (changesIterator.hasNext()) {
				PhysicalHierarchySourceInfo srcInfo = changesIterator.next();
				if (srcInfo.getSourceInfoTarget() != null && srcInfo.getSourceInfoTarget().equals(((HierarchyNodeData) selectedNode.getData()).getNodeKey()))
					changesIterator.remove();
			}
			
			if (((HierarchyNodeData) selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION)) {
				int index = -1;
				boolean isExist = false;
				if (hierChangesSourceInfoList.size() > 0) {
					for (int i = 0; i < hierChangesSourceInfoList.size(); i++) {
						index++;
						PhysicalHierarchySourceInfo srcInfo = hierChangesSourceInfoList.get(i);
						if (srcInfo.getSourceInfoOid()[0].equalsIgnoreCase(((HierarchyNodeData) selectedNode.getData()).getNodeKey())) {
							isExist = true;
							break;
						}
					}
				}
				if (isExist)
					hierChangesSourceInfoList.remove(index);
			}
		} // End Else.
		
		if (!((HierarchyNodeData) selectedNode.getData()).isDroppedOrAdded()) {
			// If the selected node (hierarchy/aggregation), to be removed, is not the newly
			// added node in the page and its information exists in the database, then only
			// add its information in the list.
			hierChangesSourceInfoList.add(sourceInfo);
		} else if (((HierarchyNodeData) selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGENCY)) {
			for (int i = 0; i < hierChangesSourceInfoList.size(); i++) {
				PhysicalHierarchySourceInfo srcInfo = hierChangesSourceInfoList.get(i);
				if (srcInfo != null && srcInfo.getSourceInfoOid() != null
						&& srcInfo.getTransactionMode() == PhysicalHierarchySourceInfo.ASSIGN_AGENCY) {
					List<String> updatedOids = new ArrayList<String>();
					for (int j = 0; j < srcInfo.getSourceInfoOid().length; j++) {
						if (!((HierarchyNodeData) selectedNode.getData()).getNodeKey().equals(srcInfo.getSourceInfoOid()[j])) {
							updatedOids.add(srcInfo.getSourceInfoOid()[j]);
						}
					} //End For Loop.
					srcInfo.setSourceInfoOid(updatedOids.toArray(new String[updatedOids.size()]));
				}
			}
		}
		
		disableAllButtons();
		return null;
	}

	/**
	 * Submits all the hierarchy changes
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
				PhysicalHierarchySourceInfo sourceInfo = hierChangesSourceInfoList.get(i);
				
				if (sourceInfo.getTransactionMode() == PhysicalHierarchySourceInfo.ADD_HIERARCHY) {
					try {
						isSuccess = processAddHierarchy(sourceInfo, nodeTempKeyActualKeyMap);
						if (isSuccess) {
							FacesUtils.addInfoMessage(errorUtil.getMessage("hier_added_successfully"));
							transactionMode = PhysicalHierarchySourceInfo.ADD_HIERARCHY;
						}
					} catch (WebServiceException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if (sourceInfo.getTransactionMode() == PhysicalHierarchySourceInfo.UPDATE_HIERARCHY) {
					try {
						isSuccess = processUpdate(sourceInfo);
						if (isSuccess)
							FacesUtils.addInfoMessage(errorUtil.getMessage("hierarchy_updated_successfully"));
					} catch (WebServiceException e) {
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if (sourceInfo.getTransactionMode() == PhysicalHierarchySourceInfo.ADD_AGGREGATION) {
					try {
						isSuccess = false;
						if (sourceInfo.getSourceInfoTarget().contains(HierarchyNodeData.NEW_NODE) 
								&& nodeTempKeyActualKeyMap.get(sourceInfo.getSourceInfoTarget()) != null) {
							// If the parent of the new aggregation is also the new node which has just been
							// added in the database, set the actual key of the parent in the target.
							sourceInfo.setSourceInfoTarget(nodeTempKeyActualKeyMap.get(sourceInfo.getSourceInfoTarget()));
							isSuccess = processAddAggregation(sourceInfo, nodeTempKeyActualKeyMap);
						} else if (!sourceInfo.getSourceInfoTarget().contains(HierarchyNodeData.NEW_NODE)){
							// Parent node is not the new node.
							isSuccess = processAddAggregation(sourceInfo, nodeTempKeyActualKeyMap);
						}
						if (isSuccess)
							FacesUtils.addInfoMessage(errorUtil.getMessage("aggregation_added_successfully"));
						
					} catch (WebServiceException e) {
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if (sourceInfo.getTransactionMode() == PhysicalHierarchySourceInfo.UPDATE_AGGREGATION) {
					try {
						isSuccess = processUpdate(sourceInfo);
						if (isSuccess)
							FacesUtils.addInfoMessage(errorUtil.getMessage("aggregation_updated_successfully"));
					} catch (WebServiceException e) {
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if (sourceInfo.getTransactionMode() == PhysicalHierarchySourceInfo.DELETE_NODE) {
					try {
						isSuccess = processDelete(sourceInfo);
						if (isSuccess)
							FacesUtils.addInfoMessage(errorUtil.getMessage("deleted_successfully"));
					} catch (WebServiceException e) {
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if (sourceInfo.getTransactionMode() == PhysicalHierarchySourceInfo.DELETE_HIERARCHY) {
					transactionMode = sourceInfo.getTransactionMode();
					try {
						isSuccess = processDelete(sourceInfo);
						if (isSuccess)
							FacesUtils.addInfoMessage(errorUtil.getMessage("hier_deleted_successfully"));
						else
							return null;
					} catch (WebServiceException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if (sourceInfo != null && sourceInfo.getTransactionMode() == PhysicalHierarchySourceInfo.ASSIGN_AGENCY) {
					// Process to add all the agencies, selected on the Assign Agency Page.
					if (sourceInfo.getSourceInfoOid() != null && sourceInfo.getSourceInfoOid().length > 0) {
						isSuccess = false;
						if (sourceInfo.getSourceInfoTarget().contains(HierarchyNodeData.NEW_NODE)) {
							// If the parent of the AGENCY node is the new node which has just been
							// added in the database, set the actual key of the parent in the target.
							if (nodeTempKeyActualKeyMap != null && nodeTempKeyActualKeyMap.get(sourceInfo.getSourceInfoTarget()) != null) {
								sourceInfo.setSourceInfoTarget(nodeTempKeyActualKeyMap.get(sourceInfo.getSourceInfoTarget()));
								isSuccess = processAddAgency(sourceInfo);
							}
						} else {
							isSuccess = processAddAgency(sourceInfo);
						}
						if (isSuccess)
							FacesUtils.addInfoMessage(errorUtil.getMessage("agency_added_successfully"));
						
					} // End adding of the agencies.
				}
			}
			
		}
		
		// Process all the Drag and Drop hierarchy changes 
		for (HierarchyChange change : allChanges) {
			String officeOId = ((HierarchyNodeData)change.getTargetData()).getNodeKey();
			String targetOId = ((HierarchyNodeData)change.getTargetParentData()).getNodeKey();
			try {
				
				isSuccess = false;
				if (targetOId != null && targetOId.contains(HierarchyNodeData.NEW_NODE)) {
					// If the parent of the node is the new node which has just been
					// added in the database, set the actual key of the parent in the target.
					if (nodeTempKeyActualKeyMap != null && nodeTempKeyActualKeyMap.get(targetOId) != null) {
						targetOId = nodeTempKeyActualKeyMap.get(targetOId);
						isSuccess = processHierarchyChange(officeOId, targetOId, change.getTypeOfChange());
					}
				} else if (targetOId != null) {
					isSuccess = processHierarchyChange(officeOId, targetOId, change.getTypeOfChange());
				}
				
				if (isSuccess)
					FacesUtils.addInfoMessage(errorUtil.getMessage("drag_drop_processed_successfully"));
				
			} catch (WebServiceException e) {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			}
		}
		
		postSubmitHook(transactionMode);
		return null;
	}
	
	/**
	 * Add the new hierarchy to the database
	 * 
	 * @return <code>true</code>transaction processed successfully,
	 *         <code>false</code> otherwise.
	 * @throws WebServiceException
	 */
	private boolean processAddHierarchy(PhysicalHierarchySourceInfo sourceInfo, Map<String, String> nodeTempKeyActualKeyMap) throws WebServiceException {
		
		boolean isSuccess = false;
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		PhysicalHierarchy physicalHier = (PhysicalHierarchy) getBean("physicalHierarchy");
		PhysicalHierarchyRequest physicalHierarchyRequest = (PhysicalHierarchyRequest) getBean("physicalHierarchyRequest");
		
		physicalHierarchyRequest.setSourceInfo(sourceInfo);
		physicalHierarchyRequest.setTransSubType("addhierarchy");
		physicalHier.setUserAuthRequest(userAuthRequest);
		physicalHier.setPhysicalHierarchyRequest(physicalHierarchyRequest);

		try {
			// Invoke Physical Hierarchy Add Aggregation Web Service
			PhysicalHierarchy response = (PhysicalHierarchy) getStub().process(physicalHier);
			if (response.getPhysicalHierarchyResponse().getPhysHierReturn() != null
					&& response.getPhysicalHierarchyResponse().getPhysHierReturn().getPhysHierStatus().equalsIgnoreCase("added")) {
				
				nodeTempKeyActualKeyMap.put(sourceInfo.getSourceInfoOid(0),
						response.getPhysicalHierarchyResponse().getPhysHierReturn().getExpandedHier(0).getExpandedHierObj());
				isSuccess = true;
				buildPhysicalHierTree(response.getPhysicalHierarchyResponse().getPhysHierReturn());
				
			} else if (response.getPhysicalHierarchyResponse().getError_message() != null
					&& !response.getPhysicalHierarchyResponse().getError_message().equals("")) {
				FacesUtils.addErrorMessage(response.getPhysicalHierarchyResponse().getError_message());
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
	 * @return <code>true</code>transaction processed successfully,
	 *         <code>false</code> otherwise.
	 * @throws WebServiceException
	 */
	private boolean processAddAggregation(PhysicalHierarchySourceInfo physicalHierarchySourceInfo, Map<String, String> nodeTempKeyActualKeyMap)
			throws WebServiceException {
		
		boolean isSuccess = false;
		PhysicalHierarchy physicalHier = (PhysicalHierarchy) getBean("physicalHierarchy");
		PhysicalHierarchyRequest physicalHierarchyRequest = (PhysicalHierarchyRequest) getBean("physicalHierarchyRequest");
		physicalHierarchyRequest.setSourceInfo(physicalHierarchySourceInfo);
		physicalHierarchyRequest.setTransSubType("addgroup");
		physicalHier.setUserAuthRequest(buildUserAuthRequestObjParam());
		physicalHier.setPhysicalHierarchyRequest(physicalHierarchyRequest);

		try {
			// Invoke Physical Hierarchy Add Aggregation Web Service
			PhysicalHierarchy response = (PhysicalHierarchy) getStub().process(physicalHier);
			if (response.getPhysicalHierarchyResponse().getPhysHierReturn() != null
					&& response.getPhysicalHierarchyResponse().getPhysHierReturn().getPhysHierStatus().equalsIgnoreCase("error"))
				FacesUtils.addErrorMessage(response.getPhysicalHierarchyResponse().getPhysHierReturn().getError_message());
			else {
				isSuccess = true;
				if (response.getPhysicalHierarchyResponse().getPhysHierReturn().getExpandedHier() != null
						&& response.getPhysicalHierarchyResponse().getPhysHierReturn().getExpandedHier().length > 0)
					nodeTempKeyActualKeyMap.put(physicalHierarchySourceInfo.getSourceInfoOid(0),
							response.getPhysicalHierarchyResponse().getPhysHierReturn().getExpandedHier(0).getExpandedHierObj());
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return isSuccess;
	}
	
	/**
	 * Update the existing hierarchy/aggregation in the database
	 * 
	 * @return <code>true</code>transaction processed successfully,
	 *         <code>false</code> otherwise.
	 * @throws WebServiceException
	 */
	private boolean processUpdate(PhysicalHierarchySourceInfo physicalHierarchySourceInfo)
			throws WebServiceException {
		
		boolean isSuccess = false;
		PhysicalHierarchy physicalHier = (PhysicalHierarchy) getBean("physicalHierarchy");
		PhysicalHierarchyRequest physicalHierarchyRequest = (PhysicalHierarchyRequest) getBean("physicalHierarchyRequest");

		physicalHierarchyRequest.setSourceInfo(physicalHierarchySourceInfo);
		physicalHierarchyRequest.setTransSubType("modifyoffagg");
		physicalHier.setUserAuthRequest(buildUserAuthRequestObjParam());
		physicalHier.setPhysicalHierarchyRequest(physicalHierarchyRequest);

		try {
			// Invoke Physical Modify Aggregation Web Service
			PhysicalHierarchy response = (PhysicalHierarchy) getStub().process(physicalHier);
			if (response.getPhysicalHierarchyResponse() != null
					&& response.getPhysicalHierarchyResponse().getPhysHierReturn() != null) {
				if (response.getPhysicalHierarchyResponse().getPhysHierReturn().getPhysHierStatus().equals("updated")) {
					isSuccess = true;
				}
			} else if (response.getPhysicalHierarchyResponse().getError_message() != null
					&& !response.getPhysicalHierarchyResponse().getError_message().equals("")) {
				FacesUtils.addErrorMessage(response.getPhysicalHierarchyResponse().getError_message());
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
		return isSuccess;
	}
	
	/**
	 * Delete the hierarchy tree node from the database
	 * 
	 * @return <code>true</code>transaction processed successfully,
	 *         <code>false</code> otherwise.
	 * @throws WebServiceException
	 */
	private boolean processDelete(PhysicalHierarchySourceInfo sourceInfo)
			throws WebServiceException {
		boolean isSuccess = false;

		PhysicalHierarchy request = (PhysicalHierarchy) getBean("physicalHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		PhysicalHierarchyRequest physicalHierRequest = (PhysicalHierarchyRequest) getBean("physicalHierarchyRequest");
		physicalHierRequest.setTransSubType("delete");
		physicalHierRequest.setSourceInfo(sourceInfo);
		request.setPhysicalHierarchyRequest(physicalHierRequest);
		try {
			// Invoke Delete Web Service
			PhysicalHierarchy response = (PhysicalHierarchy) getStub().process(request);
			if (response != null && response.getPhysicalHierarchyResponse() != null
					&& response.getPhysicalHierarchyResponse().getPhysHierReturn() != null) {
				if (response.getPhysicalHierarchyResponse().getPhysHierReturn().getPhysHierStatus() != null
						&& response.getPhysicalHierarchyResponse().getPhysHierReturn().getPhysHierStatus().equalsIgnoreCase("deleted")) {
					isSuccess = true;
				} else {
					FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error",errorUtil.getMessage("agg_not_deleted")));
				}
			} else if (response.getPhysicalHierarchyResponse().getError_message() != null
					&& !response.getPhysicalHierarchyResponse().getError_message().equals("")) {
				FacesUtils.addErrorMessage(response.getPhysicalHierarchyResponse().getError_message());
			}
		} catch (Exception e) {
			throw new WebServiceException(e.getMessage());
		}
		return isSuccess;
	}
	
	/**
	 * Add all the agencies, selected on the Assign Agency Page, to the database
	 * 
	 * @return <code>true</code>transaction processed successfully,
	 *         <code>false</code> otherwise.
	 * @throws WebServiceException
	 */
	public boolean processAddAgency(PhysicalHierarchySourceInfo sourceInfo)  {
		
		boolean isSuccess = false;
		PhysicalHierarchy physicalHier = (PhysicalHierarchy) getBean("physicalHierarchy");
		PhysicalHierarchyRequest physicalHierarchyRequest = (PhysicalHierarchyRequest) getBean("physicalHierarchyRequest");
		
		physicalHierarchyRequest.setSourceInfo(sourceInfo);
		physicalHierarchyRequest.setTransSubType("addoffice");
		physicalHier.setUserAuthRequest(buildUserAuthRequestObjParam());
		physicalHier.setPhysicalHierarchyRequest(physicalHierarchyRequest);
		try {
			// Invoke Physical Hierarchy add office Web Service
			PhysicalHierarchy response = (PhysicalHierarchy) getStub().process(physicalHier);
			PhysicalHierarchyResponse physicalHierResponse = response.getPhysicalHierarchyResponse();
			if (physicalHierResponse != null && physicalHierResponse.getPhysHierReturn() != null) {
				boolean added = false;
				for (PhysicalHierarchyExpandedHier e : physicalHierResponse.getPhysHierReturn().getExpandedHier()) {
					if (e.getPhysHierStatus().equals("added"))
						added = true;
					break;
				}
				if (added)
					isSuccess = true;
			} else
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_error"));
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
		}
		return isSuccess;
	}
	
	/**
	 * Process all the Drag/Drop hierarchy changes to the database
	 * 
	 * @return <code>true</code>transaction processed successfully,
	 *         <code>false</code> otherwise.
	 * @throws WebServiceException
	 */
	public boolean processHierarchyChange(String officeOId , String targetOId , int typeOfChange) throws WebServiceException{
		
		boolean isSuccess = false;
		PhysicalHierarchy request = (PhysicalHierarchy) getBean("physicalHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		PhysicalHierarchyRequest physicalHierRequest = (PhysicalHierarchyRequest) getBean("physicalHierarchyRequest");

		PhysicalHierarchySourceInfo sourceInfo = (PhysicalHierarchySourceInfo) getBean("physicalHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid( new String[] {officeOId});
		
		if (typeOfChange == HierarchyChange.LEFT_TO_RIGHT) {
			sourceInfo.setSourceInfoTarget(targetOId);
			physicalHierRequest.setTransSubType("addoffice");
		} else if (typeOfChange == HierarchyChange.RIGHT_TO_RIGHT) {
			sourceInfo.setSourceInfoTarget(targetOId);
			physicalHierRequest.setTransSubType("move");
		} else if (typeOfChange == HierarchyChange.RIGHT_TO_LEFT) {
			physicalHierRequest.setTransSubType("delete");
		}

		physicalHierRequest.setSourceInfo(sourceInfo);
		request.setPhysicalHierarchyRequest(physicalHierRequest);
		try {
			// Invoke Hierarchy Change Web Service
			PhysicalHierarchy response = (PhysicalHierarchy) getStub().process(request);
			if (response != null && response.getPhysicalHierarchyResponse() != null
					&& response.getPhysicalHierarchyResponse().getPhysHierReturn() != null) {
				if (typeOfChange == HierarchyChange.LEFT_TO_RIGHT
						&& response.getPhysicalHierarchyResponse().getPhysHierReturn().getExpandedHier() != null) {
					response.getPhysicalHierarchyResponse().getPhysHierReturn().getExpandedHier()[0].getPhysHierStatus();
					isSuccess = true;
				}
				else if (typeOfChange == HierarchyChange.RIGHT_TO_RIGHT || typeOfChange == HierarchyChange.RIGHT_TO_LEFT) {
					response.getPhysicalHierarchyResponse().getPhysHierReturn().getPhysHierStatus();
					isSuccess = true;
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
		return isSuccess;
	}
	
	/**
	 *  After processing all the transactions update the Page State
	 */
	private void postSubmitHook(int transactionMode) {
		// After processing all the changes clear the list
		hierChangesSourceInfoList.clear();
		allChanges.clear();
		disableAllButtons();
		try {
			// After all the Hierarchy Changes have been processed , get the
			// updated Physical Hierarchy Tree Data
			if (transactionMode == PhysicalHierarchySourceInfo.DELETE_HIERARCHY) {
				setNewHierBtnDisabled(false);
			} else {
				fetchPhysicalHierarchyData();
				collapseAllNodes(targetTreeModel);
			}
			cacheExpandedNodesKey.clear();
		} catch (WebServiceException e) {
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
		}
	}
	
	/**
	 *  Disable the buttons in the Page
	 */
	private void disableAllButtons() {
		setAssignAgencyBtnDisabled(true);
		setAddAggregationBtnDisabled(true);
		//setViewBtnDisabled(true);
		setModifyBtnDisabled(true);
		setRemoveBtnDisabled(true);
	}

	/**
	 * Cancel any changes and change the state of the page to its initial Stage
	 */
	public String processCancel() {
		redirectRequest(getCurrentViewShortId());
		return null;
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void physicalHierarchyOfficeSearchResultSelectedRowChanged(
			ValueChangeEvent event) {
		
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getPhysicalHierarchyOfficeSearchResultSelectedObject() != null) {
			PhysicalHierarchyOfficeSearchResult officeRecord= getPhysicalHierarchyOfficeSearchResultSelectedObject();
			if (locatedNode != null) {
				locatedNode.setSelected(false);
				((HierarchyNodeData)locatedNode.getData()).setLocated(false);
				locatedNode = null;
			}
			try {
				displayLocatedNode(officeRecord.getOfficeOid());
			} catch (WebServiceException e) {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			}
		}
		if (event.getNewValue() == "") {
			setPhysicalHierarchyOfficeSearchResultSelectedRows(String.valueOf(event.getOldValue()));
		}
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, null);
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void physicalHierarchyACRSearchResultSelectedRowChanged(
			ValueChangeEvent event) {
		
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getPhysicalHierarchyACRSearchResultSelectedObject() != null) {
			PhysicalHierarchyACRSearchResult acrRecord= getPhysicalHierarchyACRSearchResultSelectedObject();
			if (locatedNode != null) {
				locatedNode.setSelected(false);
				((HierarchyNodeData)locatedNode.getData()).setLocated(false);
				locatedNode = null;
			}
			try {
				displayLocatedNode(acrRecord.getAcrOid());
			} catch (WebServiceException e) {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			}
		}
		if (event.getNewValue() == "") {
			setPhysicalHierarchyACRSearchResultSelectedRows(String.valueOf(event.getOldValue()));
		}
		
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, null);
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Fetch the Search path of the located node and display the located node,
	 * if found.
	 * 
	 * @throws WebServiceException
	 */
	private void displayLocatedNode(String nodeOid) throws WebServiceException {

		PhysicalHierarchy request = (PhysicalHierarchy) getBean("physicalHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		PhysicalHierarchySourceInfo sourceInfo = (PhysicalHierarchySourceInfo) getBean("physicalHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoHierarchy(((HierarchyNodeData)selectedPhyHierNode.getData()).getNodeKey());
		sourceInfo.setSourceInfoChild(nodeOid);

		PhysicalHierarchyRequest physicalHierRequest = (PhysicalHierarchyRequest) getBean("physicalHierarchyRequest");
		physicalHierRequest.setSourceInfo(sourceInfo);
		physicalHierRequest.setTransSubType("searchpath");
		request.setPhysicalHierarchyRequest(physicalHierRequest);
		try {
			// Invoke the Located Node Search Path Web Service
			PhysicalHierarchy response = (PhysicalHierarchy) getStub().process(request);
			if (response != null && response.getPhysicalHierarchyResponse() != null) {
				if (!locateNode(targetTreeModel, nodeOid, buildSubTree(response.getPhysicalHierarchyResponse().getSearchHierLevel()))) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_located_record"));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}

	/**
	 * Build Sub Tree based on the search path of the node to be located
	 */
	private Set<String> buildSubTree(
			PhysicalHierarchySearchHierLevel[] searchHierLevel) {

		TreeNode root = new DefaultTreeNode();

		List<TreeNode> nodeList = new ArrayList<TreeNode>();
		Set<String> nodeKeySet = new HashSet<String>();

		for (int i = 0; i < searchHierLevel.length; i++) {
			HierarchyNodeData data = new HierarchyNodeData(searchHierLevel[i].getSearchHierObj(),
					searchHierLevel[i].getSearchHierName(), searchHierLevel[i].getSearchHierType().toUpperCase());
			DefaultTreeNode newNode = new DefaultTreeNode(searchHierLevel[i].getSearchHierType().toUpperCase(), data, null);
			nodeList.add(newNode);
			// Add the node key in the set
			nodeKeySet.add(searchHierLevel[i].getSearchHierObj());
		}

		for (int i = 0; i < searchHierLevel.length; i++) {
			int next = i + 1;
			if (next == searchHierLevel.length) {
				break;
			}
			// In the Array Next record is child of Previous record
			TreeNode parentNode = nodeList.get(i);
			TreeNode childNode = nodeList.get(next);
			
			if (childNode.getParent() == null) {
				childNode.setParent(parentNode);
			}
			// Remove Dummy Child from the parent node,if it exists
			HierarchyHelper.removeChild(parentNode, HierarchyNodeData.DUMMY_CHILD_NODE_KEY);
		}
		root = nodeList.get(0);
	    appendSubTree(targetTreeModel, targetTreeModel, root);
		return nodeKeySet;
	}

	/**
	 * <em>subTree</em> will be attached to either the existing Source Tree or
	 * Target Tree depends upon the Tree selected by the User
	 * 
	 * @param subTree
	 */
	void appendSubTree(TreeNode treeModel, TreeNode parent, TreeNode subTree) {
		
		TreeNode node = searchNode(treeModel, ((HierarchyNodeData) subTree.getData()).getNodeKey());
		if (node != null) {
			if (subTree.getChildren() != null && subTree.getChildren().size() > 0)
				appendSubTree(treeModel, node, (TreeNode)subTree.getChildren().get(0));
		} else {
			// Attach the subTree to the existing Tree.
			subTree.setParent(parent);
		}
	}
	
	/**
	 * Traverses all children of the tree and locate the node corresponding to
	 * the key data supplied in <em>key</em>.
	 * 
	 * @param key
	 *            Key of node to be located
	 * @param nodeKeySet
	 *            Set of all keys of the tree nodes which are in the Path of the
	 *            node to be located
	 * 
	 * @return A flag indicating whether the node to be located was found.
	 */
	private boolean locateNode(TreeNode node, Object key, final Set<String> nodeKeySet) {
		
		if (node != null && node.getChildren() != null) {
			List<TreeNode> children = node.getChildren();
			for (TreeNode treeNode : children) {
				HierarchyNodeData nodeData = (HierarchyNodeData) treeNode.getData();
				if (nodeData != null) {
					if (nodeKeySet != null && nodeKeySet.contains(nodeData.getNodeKey())) {
						// If the walked node is in the path of located node, expand the walked node.
						treeNode.setExpanded(true);
						// On expanding the node, remove the dummy child node, if any.
						HierarchyHelper.removeChild(treeNode, HierarchyNodeData.DUMMY_CHILD_NODE_KEY);
					}
					if (nodeData.getNodeKey().equals((String) key)) {
						treeNode.setSelected(true);
						treeNode.setExpanded(true);
						nodeData.setLocated(true);
						locatedNode = treeNode;
					} else {
						nodeData.setLocated(false);
					}
				}
				if (!treeNode.isLeaf())
					locateNode(treeNode, key, nodeKeySet);
			}
		}
		if (locatedNode != null)
			return true;
		else
			return false;
	}

	/**
	 * Redirect a Request to the specified Page
	 * 
	 * @param page
	 *            The page to redirect the Request
	 */
	 private void redirectRequest(String page) {
	     ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
	     String pageURL = externalContext.getRequestContextPath() + "/" + page.replace("xhtml", "jsf");
	     try {
	        externalContext.redirect(pageURL);
		 } catch (IOException e) {
			e.printStackTrace();
		 } 
	 }
	 
	/**
	 * Collapse all the nodes of a tree
	 * 
	 * @param tree
	 *            the tree component whose nodes needs to be collapsed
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
	 * @param node
	 *            Object of Node of the Tree.
	 * @param key
	 *            Key of node to be searched
	 * @return TreeNode
	 */
	private TreeNode searchNode(TreeNode node, Object key) {
		TreeNode locatedNode = null;
		if (node != null) {
			List<TreeNode> children = node.getChildren();
			for (TreeNode treeNode : children) {
				HierarchyNodeData nodeData = (HierarchyNodeData) treeNode.getData();
				if (nodeData != null) {
					if (nodeData.getNodeKey().equals((String) key))
						return treeNode;
					else 
						if (!treeNode.isLeaf())
							locatedNode = searchNode(treeNode, key);
				}
				if (locatedNode != null)
					break;
			}
		}
		return locatedNode;
	}
	
	/**
	 * @return Comma-delimited list of CSS class names to be applied to each
	 *         column.<br>
	 *         For tables featuring conditionally-rendered columns, this list is
	 *         dynamically adjusted to reflect only visible columns.
	 */
	public String getPhysicalHierarchyOfficeSearchResultColumnClasses() {
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}
	
	/**
	 * Selected rows for physicalHierarchyOfficeSearchResult table.
	 */
	private String physicalHierarchyOfficeSearchResultSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PhysicalHierarchyOfficeSearchResult table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPhysicalHierarchyOfficeSearchResultSelectedRows
	 */
	public String getPhysicalHierarchyOfficeSearchResultSelectedRows() {
		return physicalHierarchyOfficeSearchResultSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void physicalHierarchyOfficeSearchResultClearSelectedRows(ActionEvent e)	{
		//physicalHierarchyOfficeSearchResultSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PhysicalHierarchyOfficeSearchResult table. 
	 * @param value the new selected rows.
	 * @see #getPhysicalHierarchyOfficeSearchResultSelectedRows
	 */
	public void setPhysicalHierarchyOfficeSearchResultSelectedRows(String value) {
		physicalHierarchyOfficeSearchResultSelectedRows = value;
	}

	/**
	 * Get the selected object from table physicalHierarchyOfficeSearchResult.
	 * 
	 * @return the selected object from table physicalHierarchyOfficeSearchResult.
	 */
	protected PhysicalHierarchyOfficeSearchResult getPhysicalHierarchyOfficeSearchResultSelectedObject() {
		String rowIndex = parseSelectedTableRowIds(getPhysicalHierarchyOfficeSearchResultSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PhysicalHierarchyOfficeSearchResult)physicalHierarchyOfficeSearchResultTableModel.get(new Integer(rowIndex).intValue());
	}

    public int getPhysicalHierarchyOfficeSearchResultDataScrollerPage() {
    	return getPhysicalHierarchyOfficeSearchResultTableComponent().getPage();
    }
    
    public void setPhysicalHierarchyOfficeSearchResultDataScrollerPage(int page) {
    	getPhysicalHierarchyOfficeSearchResultTableComponent().setPage(page);
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void physicalHierarchyOfficeSearchResultDataClearSelectedPage() {
    	getPhysicalHierarchyOfficeSearchResultTableComponent().setPage(1);
    }
    
    /**
     *	Set the PhysicalHierarchyOfficeSearchResultDataScroller to the last page.
     */
    public void setPhysicalHierarchyOfficeSearchResultDataScrollerToLastPage() {		
    	getPhysicalHierarchyOfficeSearchResultTableComponent().gotoLastPage();
    }
    
	/**
	 * Sorter for physicalHierarchyOfficeSearchResult table.
	 */
	protected SortHelper physicalHierarchyOfficeSearchResultSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PhysicalHierarchyOfficeSearchResult table.
	 * @return the SortHelper object for the PhysicalHierarchyOfficeSearchResult table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPhysicalHierarchyOfficeSearchResultSorter() {
		return physicalHierarchyOfficeSearchResultSorter;
	}
	
   /**
	 * Data model for physicalHierarchyOfficeSearchResult table.
	 */
	protected List physicalHierarchyOfficeSearchResultTableModel = null;

    /**
	 * Returns the data model for the physicalHierarchyOfficeSearchResult table.
	 * @return the data model for the physicalHierarchyOfficeSearchResult table.
	 */
	public List getPhysicalHierarchyOfficeSearchResultTableModel() {	
		List valuesBO = getPhysicalHierarchyOfficeSearchResult();

		// Build a new list so sorting doesn't affect business object.
		physicalHierarchyOfficeSearchResultTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			physicalHierarchyOfficeSearchResultTableModel.add(valuesBO.get(i));
		}
		// Sort list
		physicalHierarchyOfficeSearchResultSorter.sort(physicalHierarchyOfficeSearchResultTableModel);

		return physicalHierarchyOfficeSearchResultTableModel;
	}
	
	/**
	 * Returns the JSF UI component for the PhysicalHierarchyOfficeSearchResult table.
	 * @return the JSF UI component for the PhysicalHierarchyOfficeSearchResult table.
	 */
	public CustomHtmlDataTable getPhysicalHierarchyOfficeSearchResultTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PhysicalHierarchyOfficeSearchResult"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each
	 *         column.<br>
	 *         For tables featuring conditionally-rendered columns, this list is
	 *         dynamically adjusted to reflect only visible columns.
	 */
	public String getPhysicalHierarchyACRSearchResultColumnClasses() {
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for physicalHierarchyACRSearchResult table.
	 */
	private String physicalHierarchyACRSearchResultSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PhysicalHierarchyACRSearchResult table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPhysicalHierarchyACRSearchResultSelectedRows
	 */
	public String getPhysicalHierarchyACRSearchResultSelectedRows() {
		return physicalHierarchyACRSearchResultSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void physicalHierarchyACRSearchResultClearSelectedRows(ActionEvent e) {
		//physicalHierarchyACRSearchResultSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PhysicalHierarchyACRSearchResult table. 
	 * @param value the new selected rows.
	 * @see #getPhysicalHierarchyACRSearchResultSelectedRows
	 */
	public void setPhysicalHierarchyACRSearchResultSelectedRows(String value) {
		physicalHierarchyACRSearchResultSelectedRows = value;
	}

	/**
	 * Get the selected object from table physicalHierarchyACRSearchResult.
	 * 
	 * @return the selected object from table physicalHierarchyACRSearchResult.
	 */
	protected PhysicalHierarchyACRSearchResult getPhysicalHierarchyACRSearchResultSelectedObject() {
		String rowIndex = parseSelectedTableRowIds(getPhysicalHierarchyACRSearchResultSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PhysicalHierarchyACRSearchResult)physicalHierarchyACRSearchResultTableModel.get(new Integer(rowIndex).intValue());
	}

    public int getPhysicalHierarchyACRSearchResultDataScrollerPage() {
    	return getPhysicalHierarchyACRSearchResultTableComponent().getPage();
    }
    
    public void setPhysicalHierarchyACRSearchResultDataScrollerPage(int page) {
    	getPhysicalHierarchyACRSearchResultTableComponent().setPage(page);
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void physicalHierarchyACRSearchResultDataClearSelectedPage() {
    	getPhysicalHierarchyACRSearchResultTableComponent().setPage(1);
    }
    
    /**
     *	Set the PhysicalHierarchyACRSearchResultDataScroller to the last page.
     */
    public void setPhysicalHierarchyACRSearchResultDataScrollerToLastPage() {		
    	getPhysicalHierarchyACRSearchResultTableComponent().gotoLastPage();
    }
	
	/**
	 * Sorter for physicalHierarchyACRSearchResult table.
	 */
	protected SortHelper physicalHierarchyACRSearchResultSorter = new SortHelper();

    /**
	 * @return the SortHelper object for the PhysicalHierarchyACRSearchResult table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPhysicalHierarchyACRSearchResultSorter() {
		return physicalHierarchyACRSearchResultSorter;
	}
	
   /**
	 * Data model for physicalHierarchyACRSearchResult table.
	 */
	protected List physicalHierarchyACRSearchResultTableModel = null;

    /**
	 * @return the data model for the physicalHierarchyACRSearchResult table.
	 */
	public List getPhysicalHierarchyACRSearchResultTableModel() {	
		List valuesBO = getPhysicalHierarchyACRSearchResult();

		// Build a new list so sorting doesn't affect business object.
		physicalHierarchyACRSearchResultTableModel = new ArrayList();
		for (int i = 0; i < valuesBO.size(); i++) {
			physicalHierarchyACRSearchResultTableModel.add(valuesBO.get(i));
		}
		// Sort list
		physicalHierarchyACRSearchResultSorter.sort(physicalHierarchyACRSearchResultTableModel);

		return physicalHierarchyACRSearchResultTableModel;
	}
	
	/**
	 * Returns the JSF UI component for the PhysicalHierarchyACRSearchResult table.
	 * @return the JSF UI component for the PhysicalHierarchyACRSearchResult table.
	 */
	public CustomHtmlDataTable getPhysicalHierarchyACRSearchResultTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PhysicalHierarchyACRSearchResult"); 
	}


	/**
	 * Override in derived class if necessary to programmatically determine when
	 * the submit button is rendered.
	 * 
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isSubmitRendered() {	return !isSuccessful(); }

	/**
	 * Override in derived class if necessary to programmatically determine when
	 * the delete button is rendered.
	 * 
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
	 * Respond to a click on the <em>New Hierarchy</em> button.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	public String addNewHierarchy() {
		//setViewMode("false");
		setHierarchyLabel("Add Hierarchy");
		setDisabledID(false);
		setDisabledName(false);
		setHierarchyModalDialogVisible(true);
		initializeNewHierarchyData();
		agentListTableRendered = true;
		physicalHierarchyAgentList = null;
		return null;
	}
	
	/**
	 * Initialize the Add Hierarchy Modal Dialog.
	 */
	private void initializeNewHierarchyData() {
		physicalHierarchySourceInfo = (PhysicalHierarchySourceInfo) getBean("physicalHierarchySourceInfo");
		physicalHierarchySourceInfo.setEffDate(effectiveDate);
		physicalHierarchySourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(effectiveDate));
		physicalHierarchySourceInfo.setSourceInfoCompany(getCompany());
		physicalHierarchySourceInfo.setCompanyName(getCompanyName());
	}

	/**
	 * Respond to a click on the <em>Add Aggregation</em> button.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	public String addNewAggregation() {
		//setViewMode("false");
		setAggregationLabel("Add Aggregation");
		setDisabledID(false);
		setDisabledName(false);
		setAggregationModalDialogVisible(true);
		physicalHierarchySourceInfo = (PhysicalHierarchySourceInfo) getBean("physicalHierarchySourceInfo");
		physicalHierarchySourceInfo.setEffDate(effectiveDate);
		physicalHierarchySourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(effectiveDate));
		physicalHierarchySourceInfo.setSourceInfoTarget(((HierarchyNodeData) selectedNode.getData()).getNodeKey());
		physicalHierarchySourceInfo.setSourceInfoCompany(getCompany());
		agentListTableRendered = true;
		physicalHierarchyAgentList = null;
		setSelectedParentName(((HierarchyNodeData) selectedNode.getData()).getNodeLabel());
		return null;
	}

	/**
	 * Respond to a click on the <em>View</em> button.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	/*public String view() {
		setViewMode("true");
		setDisabledID(true);
		setDisabledName(true);
		agentListTableRendered = true;
		physicalHierarchyAgentList = null;
		
		if (((HierarchyNodeData) selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.PHYSICAL_HIERARCHY)) {
			initializeHierarchyModalDialog();
			setHierarchyLabel("View Hierarchy");
		} else if (((HierarchyNodeData) selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION)) {
			setAggregationLabel("View Aggregation");
			initializeAggregationModalDialog();
		}
		return null;
	}*/
	
	/**
	 * Respond to a click on the <em>Modify</em> button.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	public String modify() {
		//setViewMode("false");
		setDisabledID(true);
		setDisabledName(false);
		agentListTableRendered = true;
		physicalHierarchyAgentList = null;
		
		if (((HierarchyNodeData) selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.PHYSICAL_HIERARCHY)) {
			initializeHierarchyModalDialog();
			setHierarchyLabel("View/Modify Hierarchy");
		} else if (((HierarchyNodeData) selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION)) {
			setAggregationLabel("View/Modify Aggregation");
			initializeAggregationModalDialog();
		}
		return null;
	}
	
	/**
	 * Initialize the Hierarchy modal dialog data
	 */
	private void initializeHierarchyModalDialog() {
		physicalHierarchySourceInfo = (PhysicalHierarchySourceInfo) getBean("physicalHierarchySourceInfo");
		
		physicalHierarchySourceInfo.setEffDate(effectiveDate);
		physicalHierarchySourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(effectiveDate));
		physicalHierarchySourceInfo.setSourceInfoCompany(getCompany());
		physicalHierarchySourceInfo.setSourceInfoOid(new String[] {((HierarchyNodeData) selectedNode.getData()).getNodeKey()});
		physicalHierarchySourceInfo.setCompanyName(getCompanyName());
		
		if(((HierarchyNodeData) selectedNode.getData()).getNodeLabel() != null && ((HierarchyNodeData) selectedNode.getData()).getNodeLabel().contains(":")){
			int index = ((HierarchyNodeData) selectedNode.getData()).getNodeLabel().indexOf(":");
			String hierarchyID = ((HierarchyNodeData) selectedNode.getData()).getNodeLabel().substring(0, index);
			String hierarchyName = ((HierarchyNodeData) selectedNode.getData()).getNodeLabel()
					.substring(index + 1, ((HierarchyNodeData) selectedNode.getData()).getNodeLabel().length());

			physicalHierarchySourceInfo.setSourceInfoID(hierarchyID.trim().toUpperCase());
			physicalHierarchySourceInfo.setSourceInfoName(hierarchyName.trim().toUpperCase());
		}
		physicalHierarchySourceInfo.setSourceInfoAssignment(((HierarchyNodeData) selectedNode.getData()).getAssignmentName());
		physicalHierarchySourceInfo.setSourceInfoResponsible(((HierarchyNodeData) selectedNode.getData()).getAssignmentObj());
		setHierarchyModalDialogVisible(true);
	}
	
	/**
	 * Initialize the Aggregation modal dialog data
	 */
	private void initializeAggregationModalDialog() {
		physicalHierarchySourceInfo = (PhysicalHierarchySourceInfo) getBean("physicalHierarchySourceInfo");
		
		physicalHierarchySourceInfo.setEffDate(effectiveDate);
		physicalHierarchySourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(effectiveDate));
		physicalHierarchySourceInfo.setSourceInfoCompany(getCompany());
		physicalHierarchySourceInfo.setSourceInfoTarget(((HierarchyNodeData)selectedNode.getParent().getData()).getNodeKey());
		physicalHierarchySourceInfo.setSourceInfoOid(new String[] {((HierarchyNodeData) selectedNode.getData()).getNodeKey()});
		
		if(((HierarchyNodeData) selectedNode.getData()).getNodeLabel() != null && ((HierarchyNodeData) selectedNode.getData()).getNodeLabel().contains(":")){
			int index = ((HierarchyNodeData) selectedNode.getData()).getNodeLabel().indexOf(":");
			String aggregationID = ((HierarchyNodeData) selectedNode.getData()).getNodeLabel().substring(0, index);
			String aggregationName = ((HierarchyNodeData) selectedNode.getData()).getNodeLabel()
					.substring(index + 1, ((HierarchyNodeData) selectedNode.getData()).getNodeLabel().length());

			physicalHierarchySourceInfo.setSourceInfoID(aggregationID.trim().toUpperCase());
			physicalHierarchySourceInfo.setSourceInfoName(aggregationName.trim().toUpperCase());
		}
		physicalHierarchySourceInfo.setSourceInfoAssignment(((HierarchyNodeData) selectedNode.getData()).getAssignmentName());
		physicalHierarchySourceInfo.setSourceInfoResponsible(((HierarchyNodeData) selectedNode.getData()).getAssignmentObj());
		setSelectedParentName(((HierarchyNodeData)selectedNode.getParent().getData()).getNodeLabel());
		setAggregationModalDialogVisible(true);
	}

	/**
	 * Respond to click on the OK button in the modal dialog.
	 * 
	 * @return String constant used for JSF navigation.
	 */
	public void submitModalDialog() {
		if (isAggregationModalDialogVisible()) {
			aggregationModalDialogVisible = false;
			if (disabledID && !disabledName)
				updateAggregation();
			else if (!disabledID && !disabledName)
				addAggregation();
		}
		if (isHierarchyModalDialogVisible()) {
			hierarchyModalDialogVisible = false;
			if (disabledID && !disabledName)
				updateHierarchy();
			else if (!disabledID && !disabledName)
				addHierarchy();
		}
	}
	
	/**
	 * Respond to click on the OK button in the New Hierarchy modal dialog.
	 * 
	 */
	private void addHierarchy() {
		// Find the selected company name
		String selectedCompName = getCompanyName();
		TreeNode root = new DefaultTreeNode();
		// Set the Root Company node
		HierarchyNodeData rootData = new HierarchyNodeData(getCompany(), selectedCompName, "COMPANY");
		DefaultTreeNode compNode = new DefaultTreeNode("COMPANY", rootData, root);

		String nodeLable = physicalHierarchySourceInfo.getSourceInfoID() + " : " + physicalHierarchySourceInfo.getSourceInfoName();
		HierarchyNodeData phyHierNodeData = new HierarchyNodeData(
				buildTemporaryKey(), nodeLable.toUpperCase(), HierarchyNodeData.PHYSICAL_HIERARCHY,
				physicalHierarchySourceInfo.getSourceInfoResponsible(),
				physicalHierarchySourceInfo.getSourceInfoAssignment());
		
		DefaultTreeNode phyHierNode = new DefaultTreeNode(HierarchyNodeData.PHYSICAL_HIERARCHY, phyHierNodeData, compNode);
		phyHierNodeData.setDroppedOrAdded(true);// To Indicate it has been added to the tree, but not to the database
		
		physicalHierarchySourceInfo.setSourceInfoOid(new String[] {phyHierNodeData.getNodeKey()});
		selectedPhyHierNode = phyHierNode;
		setTargetTreeModel(root);
		setTargetTreeRendered(true);
		setNewHierBtnDisabled(true);
		setHierarchyModalDialogVisible(false);
		physicalHierarchySourceInfo.setTransactionMode(PhysicalHierarchySourceInfo.ADD_HIERARCHY);
		// Put the Physical Hierarchy source info object in the list, so that this source info object
		// can be processed later, on clicking the Submit button
		hierChangesSourceInfoList.add(physicalHierarchySourceInfo);
	}
	
	/**
	 * Respond to click on the OK button in the Hierarchy modal dialog.
	 */
	private void updateHierarchy() {
		String nodeLable = physicalHierarchySourceInfo.getSourceInfoID() + " : " + physicalHierarchySourceInfo.getSourceInfoName();
		((HierarchyNodeData) selectedNode.getData()).setNodeLabel(nodeLable.toUpperCase());
		((HierarchyNodeData) selectedNode.getData()).setAssignmentName(physicalHierarchySourceInfo.getSourceInfoAssignment());
		((HierarchyNodeData) selectedNode.getData()).setAssignmentObj(physicalHierarchySourceInfo.getSourceInfoResponsible());
		
		physicalHierarchySourceInfo.setSourceInfoName(physicalHierarchySourceInfo.getSourceInfoName().trim().toUpperCase());
		physicalHierarchySourceInfo.setTransactionMode(PhysicalHierarchySourceInfo.UPDATE_HIERARCHY);
		
		// First check whether the selected aggregation has been updated earlier as well.
		// If yes, then remove the earlier one and put the latest updated aggregation data in the list
		int index = -1;
		boolean isExist = false;
		if (hierChangesSourceInfoList.size() > 0) {
			for (int i = 0; i < hierChangesSourceInfoList.size(); i++) {
				index++;
				PhysicalHierarchySourceInfo sourceInfo = hierChangesSourceInfoList.get(i);
				if (sourceInfo.getSourceInfoOid()[0].equals(physicalHierarchySourceInfo.getSourceInfoOid()[0])) {
					if (sourceInfo.getTransactionMode() == PhysicalHierarchySourceInfo.ADD_AGGREGATION) {
						physicalHierarchySourceInfo.setTransactionMode(PhysicalHierarchySourceInfo.ADD_AGGREGATION);
					}
					isExist = true;
					break;
				}
			}
		}
		
		if (isExist) {
			// Remove the old hierarchy information.
			hierChangesSourceInfoList.remove(index);
			// Add the new hierarchy information at the same index from where
			// the old information is removed.
			hierChangesSourceInfoList.add(index, physicalHierarchySourceInfo);
		} else
			hierChangesSourceInfoList.add(physicalHierarchySourceInfo);
		
		physicalHierarchySourceInfo = null;

	}
	
	/**
	 * Respond to click on the OK button in the Add Aggregation modal dialog.
	 */
	private void addAggregation() {
		
		String nodeLable = physicalHierarchySourceInfo.getSourceInfoID()+" : "+physicalHierarchySourceInfo.getSourceInfoName();
		HierarchyNodeData aggNodeData = new HierarchyNodeData(
				buildTemporaryKey(), nodeLable.toUpperCase(), HierarchyNodeData.AGGREGATION,
				physicalHierarchySourceInfo.getSourceInfoResponsible(),
				physicalHierarchySourceInfo.getSourceInfoAssignment());
		
		// To indicate graphically the New Aggregation record has been added
		aggNodeData.setDroppedOrAdded(true);
				
		new DefaultTreeNode(HierarchyNodeData.AGGREGATION, aggNodeData, selectedNode);
		
		physicalHierarchySourceInfo.setSourceInfoID(physicalHierarchySourceInfo.getSourceInfoID().trim().toUpperCase());
		physicalHierarchySourceInfo.setSourceInfoName(physicalHierarchySourceInfo.getSourceInfoName().trim().toUpperCase());
		physicalHierarchySourceInfo.setSourceInfoOid(new String[] {aggNodeData.getNodeKey()});
		physicalHierarchySourceInfo.setTransactionMode(PhysicalHierarchySourceInfo.ADD_AGGREGATION);
		hierChangesSourceInfoList.add(physicalHierarchySourceInfo);
		physicalHierarchySourceInfo = null;
		aggregationModalDialogVisible= false;
	}
	
	/**
	 * Respond to click on the OK button in the Aggregation Details modal dialog.
	 */
	private void updateAggregation() {
		String nodeLable = physicalHierarchySourceInfo.getSourceInfoID()+" : "+physicalHierarchySourceInfo.getSourceInfoName();
		((HierarchyNodeData) selectedNode.getData()).setNodeLabel(nodeLable.toUpperCase());
		((HierarchyNodeData) selectedNode.getData()).setAssignmentName(
				physicalHierarchySourceInfo.getSourceInfoAssignment());
		((HierarchyNodeData) selectedNode.getData()).setAssignmentObj(
				physicalHierarchySourceInfo.getSourceInfoResponsible());
		
		physicalHierarchySourceInfo.setSourceInfoName(physicalHierarchySourceInfo.getSourceInfoName().trim().toUpperCase());
		physicalHierarchySourceInfo.setTransactionMode(PhysicalHierarchySourceInfo.UPDATE_AGGREGATION);
		
		// First check whether the selected aggregation has been updated earlier as well.
		// If yes, then remove the earlier one and put the latest updated aggregation data in the list
		int index = -1;
		boolean isExist = false;
		if (hierChangesSourceInfoList.size() > 0) {
			for (int i = 0; i < hierChangesSourceInfoList.size(); i++) {
				index++;
				PhysicalHierarchySourceInfo sourceInfo = hierChangesSourceInfoList.get(i);
				if (sourceInfo.getSourceInfoOid()[0].equals(physicalHierarchySourceInfo.getSourceInfoOid()[0])) {
					if (sourceInfo.getTransactionMode() == PhysicalHierarchySourceInfo.ADD_AGGREGATION) {
						physicalHierarchySourceInfo.setTransactionMode(PhysicalHierarchySourceInfo.ADD_AGGREGATION);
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
			hierChangesSourceInfoList.add(index, physicalHierarchySourceInfo);
		} else
			hierChangesSourceInfoList.add(physicalHierarchySourceInfo);
		
		physicalHierarchySourceInfo = null;

	}

	/**
	 * Respond to user clicking on the Cancel button in 
	 * a modal dialog.
	 * 
	 * @return String 
	 *          String constant used for JSF navigation.
	 */
	public String cancelModalDialog() {

		if (isAggregationModalDialogVisible())
			setAggregationModalDialogVisible(false);
		else if (isHierarchyModalDialogVisible())
			setHierarchyModalDialogVisible(false);
		physicalHierarchyAgentList = null;
		physicalHierarchySourceInfo = null;

		return null;
	}
	
	/**
	 * Create the Temporary key for the newly created node of the Hierarchy
	 * Tree, so that it can be added to the tree, before actually added it to
	 * the database.
	 * 
	 * @return String key
	 */
	private String buildTemporaryKey() {
		return HierarchyNodeData.NEW_NODE + new Long(System.currentTimeMillis()).toString();
	}
	
	/**
	 * Selected rows for physicalHierarchyAgentSearchResult table.
	 */
	private String physicalHierarchyAgentSearchResultSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the physicalHierarchyAgentSearchResult table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPhysicalHierarchyACRSearchResultSelectedRows
	 */
	public String getPhysicalHierarchyAgentSearchResultSelectedRows() {
		return physicalHierarchyAgentSearchResultSelectedRows;
	}

	/**
	 * Clears all select rows.
	 * 
	 * @param e
	 *            The even that triggered the clear.
	 */
	public void physicalHierarchyAgentSearchResultClearSelectedRows(ActionEvent e) {
		//physicalHierarchyACRSearchResultSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the physicalHierarchyAgentSearchResult table. 
	 * @param value the new selected rows.
	 */
	public void setPhysicalHierarchyAgentSearchResultSelectedRows(String value) {
		physicalHierarchyAgentSearchResultSelectedRows = value;
	}

	/**
	 * Get the selected object from table physicalHierarchyAgentSearchResult.
	 * 
	 * @return the selected object from table physicalHierarchyACRSearchResult.
	 */
	protected PhysicalHierarchyAgentSearchResult getPhysicalHierarchyAgentSearchResultSelectedObject() {
		String rowIndex = parseSelectedTableRowIds(getPhysicalHierarchyAgentSearchResultSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PhysicalHierarchyAgentSearchResult)physicalHierarchyAgentSearchResultTableModel.get(new Integer(rowIndex).intValue());
	}

    public int getPhysicalHierarchyAgentSearchResultDataScrollerPage() {
    	return getPhysicalHierarchyAgentSearchResultTableComponent().getPage();
    }
    
    public void setPhysicalHierarchyAgentSearchResultDataScrollerPage(int page) {
    	getPhysicalHierarchyAgentSearchResultTableComponent().setPage(page);
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void physicalHierarchyAgentSearchResultDataClearSelectedPage() {
    	getPhysicalHierarchyAgentSearchResultTableComponent().setPage(1);
    }
    
    /**
     *	Set the PhysicalHierarchyACRSearchResultDataScroller to the last page.
     */
    public void setPhysicalHierarchyAgentSearchResultDataScrollerToLastPage() {		
    	getPhysicalHierarchyAgentSearchResultTableComponent().gotoLastPage();
    }
	
	/**
	 * Sorter for physicalHierarchyACRSearchResult table.
	 */
	protected SortHelper physicalHierarchyAgentSearchResultSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PhysicalHierarchyACRSearchResult table.
	 * @return the SortHelper object for the PhysicalHierarchyACRSearchResult table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPhysicalHierarchyAgentSearchResultSorter() {
		return physicalHierarchyAgentSearchResultSorter;
	}
	
   /**
	 * Data model for physicalHierarchyACRSearchResult table.
	 */
	protected List physicalHierarchyAgentSearchResultTableModel = null;

	private boolean locateAgentList;

    /**
	 * @return the data model for the physicalHierarchyACRSearchResult table.
	 */
	public List getPhysicalHierarchyAgentSearchResultTableModel() {	
		// Build a new list so sorting doesn't affect business object.
		physicalHierarchyAgentSearchResultTableModel = new ArrayList();
		List valuesBO = getPhysicalHierarchyAgentList();
		if (valuesBO != null) {
			for (int i = 0; i < valuesBO.size(); i++) {
				physicalHierarchyAgentSearchResultTableModel.add(valuesBO.get(i));
			}
			// Sort list
			physicalHierarchyACRSearchResultSorter.sort(physicalHierarchyACRSearchResultTableModel);
		}
		return physicalHierarchyAgentSearchResultTableModel;
	}
	
	/**
	 * Returns the JSF UI component for the PhysicalHierarchyAgentSearchResult
	 * table.
	 * 
	 * @return the JSF UI component for the PhysicalHierarchyAgentSearchResult
	 *         table.
	 */
	public CustomHtmlDataTable getPhysicalHierarchyAgentSearchResultTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PhysicalHierarchyAgentSearchResult");
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void physicalHierarchyAgentSearchResultSelectedRowChanged(ValueChangeEvent event) {
		
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if (getPhysicalHierarchyAgentSearchResultSelectedObject() != null) {
			PhysicalHierarchyAgentSearchResult acrRecord= getPhysicalHierarchyAgentSearchResultSelectedObject();
			physicalHierarchySourceInfo.setSourceInfoAssignment(acrRecord.getAgentID());
		}
		if (event.getNewValue() == "") {
			setPhysicalHierarchyAgentSearchResultSelectedRows(String.valueOf(event.getOldValue()));
		}
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Respond to a click on the <em>Locate Agent List</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */

	public String locateAgentList() {
		if (physicalHierarchySourceInfo.getSourceInfoAssignment() != null
				&& !physicalHierarchySourceInfo.getSourceInfoAssignment().trim().equals("")) {
			locateAgentList = true;
			physicalHierarchyAgentList = null;
			// Reset the data scroller to the 1st page.
			setPhysicalHierarchyAgentSearchResultDataScrollerPage(1);
			try {
				locateAgencyAgentData(physicalHierarchySourceInfo.getSourceInfoAssignment(),true);
			} catch (WebServiceException e) {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			}
		} else {
			FacesUtils.addErrorMessage(errorUtil.getMessage("agentId_required"));
		}
		return null;
	}
	
	/**
	 * @return Comma-delimited list of CSS class names to be applied to each
	 *         column.<br>
	 *         For tables featuring conditionally-rendered columns, this list is
	 *         dynamically adjusted to reflect only visible columns.
	 */
	public String getPhysicalHierarchyAgentSearchResultColumnClasses() {
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}
	
	public boolean isCmdNewHierarchyAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "newHierarchy");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
	public boolean isCmdAddAggregationAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "addAggregation");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
	public boolean isCmdAssignAgenciesAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "assignAgencies");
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
	
}
