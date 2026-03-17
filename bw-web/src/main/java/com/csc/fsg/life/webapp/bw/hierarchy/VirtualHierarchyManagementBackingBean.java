package com.csc.fsg.life.webapp.bw.hierarchy;

import java.io.IOException;
import java.text.ParseException;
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
import jakarta.faces.event.PhaseId;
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
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyACRSearchResult;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyAgentSearchResult;
import com.csc.fsg.life.bw.hierarchy.bo.VirtualHierarchy;
import com.csc.fsg.life.bw.hierarchy.bo.VirtualHierarchyCompanyHier;
import com.csc.fsg.life.bw.hierarchy.bo.VirtualHierarchyRequest;
import com.csc.fsg.life.bw.hierarchy.bo.VirtualHierarchyReturn;
import com.csc.fsg.life.bw.hierarchy.bo.VirtualHierarchyReturnHierarchy;
import com.csc.fsg.life.bw.hierarchy.bo.VirtualHierarchySearchHierLevel;
import com.csc.fsg.life.bw.hierarchy.bo.VirtualHierarchySourceInfo;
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

/* Modifications:T0180, PPLUS-628, ENH1220P, ENH1281, PPLUSDEV-5088, T0247 */

/**
 * Basic backing bean for the VirtualHierarchyManagement event.
 *
 * @author hbhakuni
 */
public class VirtualHierarchyManagementBackingBean extends BWBaseBackingBean
		implements LifeInitBean {
	
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "VirtualHierarchyManagement";

	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object PhysicalHierarchyACRSearchResult. */
	private List physicalHierarchyACRSearchResult = new ArrayList();
	/** List supporting table for object PhysicalHierarchyACRSearchResult. */
	protected List physicalHierarchyAgentList = new ArrayList();

	private HierarchyChangeStack allChanges = new HierarchyChangeStack();
	private FacesErrorUtil errorUtil = null;

	private Date effectiveDate;
	private String sourceCompany;
	private String targetCompany;
	private String targetCompanyName;
	private String sourceHierarchy;
	private String targetHierarchy;
	private String locAgent;
	private boolean includeSubordinates;
	private String nodeType;
	private String locateHier;
	private String locateDisabled;
	private String undoBtnDisabled = "true";
	private String submitBtnDisabled = "true";

	private UITree srcTree = null;
	private UITree targetTree = null;
	private TreeNode srcTreeModel = null;
	private TreeNode targetTreeModel = null;
	private TreeNode selectedNode;
	private Object targetTreeState;

	private boolean sourceCompanyDisabled = true;
	private boolean sourceHierarchyDisabled = true;
	private boolean targetHierarchyDisabled = true;
	private boolean srcTreeRendered;
	private boolean targetTreeRendered;

	private boolean newHierBtnDisabled = true;
	private boolean assignAgreementsBtnDisabled = true;
	private boolean newAggregationBtnDisabled = true;
	//private boolean viewBtnDisabled = true;
	private boolean modifyBtnDisabled = true;
	private boolean deleteBtnDisabled = true;
	private boolean removeBtnDisabled = true;
	protected boolean aggregationModalDialogVisible;
	protected boolean hierarchyModalDialogVisible;

	private boolean agentTableRendered;
	private boolean agentListTableRendered = true;//Agent search
	private boolean clearBtnRendered;
	private boolean clearAgentListBtnRendered = true;

	private VirtualHierarchyCompanyHier[] companyHierList;
	private List<VirtualHierarchyReturnHierarchy> virtualHierList;
	private VirtualHierarchyReturnHierarchy[] physicalHierList;
	private TreeNode selectedVirtualHierNode;
	private VirtualHierarchySourceInfo virtualHierarchySourceInfo;
	protected String targetHierarchyName;
	private List<VirtualHierarchySourceInfo> hierChangesSourceInfoList = new ArrayList<VirtualHierarchySourceInfo>();
	private Set<String> cacheExpandedNodesKeySrc = new HashSet<String>();
	private Set<String> cacheExpandedNodesKeyTarget = new HashSet<String>();
	private Set<String> cacheExpandedAllNodes = new HashSet<String>();
	private boolean locateAgentList;
	
	private boolean disabledID;
	private boolean disabledName;
	private String hierarchyLabel;
	private String aggregationLabel;
	//private String viewMode;
	
	//Added this to correct the hierarchy change save issue
	//In case of newly added agent, set the new targetoId value in this map for node added and use that later in case required
	private Map<String, String> targetOIdsMap = new HashMap<String, String>();
	
	/**
	 * Constructor
	 */
	public VirtualHierarchyManagementBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.hierarchy.VirtualHierarchyManagement");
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
		
		fetchVirtualHierInitialData();
		// Set the Effective Date to the Current Date
		setEffectiveDate(new Date());
		setInitialized(true);
		if (FacesUtils.getRequestAttribute("VIRTHIERSOURCEINFO") != null) {
			// Restore the Page state after coming back from Assign Agreement Page
			restorePageState();
		} else {
			virtualHierarchySourceInfo = (VirtualHierarchySourceInfo) getBean("virtualHierarchySourceInfo");
		}
	}
	
	/**
	 * Restore the Page state existed before navigating to the
	 * Assign Agreement Page.
	 */
	private void restorePageState(){
		
		VirtualHierarchySourceInfo assignAgreementSourceInfo = (VirtualHierarchySourceInfo) FacesUtils.getRequestAttribute("VIRTHIERSOURCEINFO");
		setTargetCompany(assignAgreementSourceInfo.getSourceInfoCompany());
		setTargetHierarchy(assignAgreementSourceInfo.getSourceInfoTargetHier());
		try {
			effectiveDate = DateHelper.parseDate9s(assignAgreementSourceInfo.getSourceInfoDate(), DateHelper.NUMERIC_FORMAT);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		setTargetTreeRendered(true);
		setSrcTreeRendered(true);
		setTargetHierarchyDisabled(false);
		setSourceCompanyDisabled(false);
		
		// Retrieve the Page State from the session.
		Map pageState = (HashMap)FacesUtils.getSessionAttribute("PageState");
		setSourceCompany((String)pageState.get("srcCompany"));
		setSourceHierarchy((String)pageState.get("srcHier"));
		setTargetTreeModel((TreeNode)pageState.get("targetTreemodel"));
		setTargetTreeState(pageState.get("targetState"));
		setSrcTreeModel((TreeNode)pageState.get("srcTreemodel"));
		hierChangesSourceInfoList = (List<VirtualHierarchySourceInfo>) pageState.get("hierarchyChanges");
		// Remove the Session attribute after retrieving all the required data
		FacesUtils.removeSessionAttribute("PageState");
		try {
			if (getSourceCompany() != null && !getSourceCompany().trim().equals("")){
				fetchPhysicalHierList();
				setSourceHierarchyDisabled(false);
			}
			fetchVirtualHierList();
		} catch (WebServiceException e) {
			e.printStackTrace();
		}
		
		// Search for the Node which was selected prior to navigate to Assign Agreement Page
		selectedNode = searchNode(targetTreeModel, assignAgreementSourceInfo.getSourceInfoTarget());
		enableDisableButtons((HierarchyNodeData)selectedNode.getData());
		
		if (FacesUtils.getRequestAttribute("SELECTEDAGGREMENTS") != null) {
			List<PhysicalHierarchyACRSearchResult> selectedAgreements = (List<PhysicalHierarchyACRSearchResult>) FacesUtils
			.getRequestAttribute("SELECTEDAGGREMENTS");
			addSelectedAgreements(selectedNode, selectedAgreements);
			setFieldChangeInd(true);
		}
		assignAgreementSourceInfo.setTransactionMode(VirtualHierarchySourceInfo.ASSIGN_AGREEMENT);
		hierChangesSourceInfoList.add(assignAgreementSourceInfo);
	}
	
	/**
	 * Add all the agreements, selected on the Assign Agreement Page, to the
	 * Selected node on the Virtual Hierarchy Target Tree
	 */
	private void addSelectedAgreements(TreeNode parentNode,
			List<PhysicalHierarchyACRSearchResult> selectedAgreements) {

		if (selectedAgreements != null && selectedAgreements.size() > 0) {
			for (int i = 0; i < selectedAgreements.size(); i++) {
				PhysicalHierarchyACRSearchResult acr = selectedAgreements.get(i);
				HierarchyNodeData data = new HierarchyNodeData(acr.getAcrOid(), acr.getAcrName(), HierarchyNodeData.ACR);
				// To indicate graphically the New Agreement has been added.
				data.setDroppedOrAdded(true);
				new DefaultTreeNode(HierarchyNodeData.ACR, data, parentNode);
			}
		}
	}

	/**
	 * @return the list of PhysicalHierarchyACRSearchResult objects.
	 */
	public List getPhysicalHierarchyACRSearchResult() {
		return physicalHierarchyACRSearchResult;
	}

	/**
	 * @return the physicalHierarchyAgentList
	 */
	public List getPhysicalHierarchyAgentList() {
		return physicalHierarchyAgentList;
	}

	/**
	 * @param physicalHierarchyAgentList the physicalHierarchyAgentList to set
	 */
	public void setPhysicalHierarchyAgentList(List physicalHierarchyAgentList) {
		this.physicalHierarchyAgentList = physicalHierarchyAgentList;
	}

	/**
	 * @return the EffectiveDate presentation only field.
	 */
	public Date getEffectiveDate() {
		return effectiveDate;
	}

	/**
	 * Sets the EffectiveDate presentation only field.
	 * 
	 * @param value
	 *            the new value for the EffectiveDate presentation only field.
	 */
	public void setEffectiveDate(Date value) {
		effectiveDate = value;
	}

	/**
	 * Returns the SourceCompany presentation only field.
	 * 
	 * @return the SourceCompany presentation only field.
	 */
	public String getSourceCompany() {
		return sourceCompany;
	}

	/**
	 * Sets the SourceCompany presentation only field.
	 * 
	 * @param value
	 *            the new value for the SourceCompany presentation only field.
	 */
	public void setSourceCompany(String value) {
		sourceCompany = value;
	}

	/**
	 * @return the TargetCompany presentation only field.
	 */
	public String getTargetCompany() {
		return targetCompany;
	}

	/**
	 * Sets the TargetCompany presentation only field.
	 * 
	 * @param value
	 *            the new value for the TargetCompany presentation only field.
	 */
	public void setTargetCompany(String value) {
		targetCompany = value;
	}

	/**
	 * @return the targetCompanyName
	 */
	public String getTargetCompanyName() {
		// find the selected company name
		for (int i = 0; i < companyHierList.length; i++) {
			if (companyHierList[i].getHierOid().equalsIgnoreCase(getTargetCompany())) {
				targetCompanyName = companyHierList[i].getHierLabel();
			}
		}
		return targetCompanyName;
	}

	/**
	 * @param targetCompanyName the targetCompanyName to set
	 */
	public void setTargetCompanyName(String targetCompanyName) {
		this.targetCompanyName = targetCompanyName;
	}

	/**
	 * @return the SourceHierarchy presentation only field.
	 */
	public String getSourceHierarchy() {
		return sourceHierarchy;
	}
		
	/**
	 * Sets the SourceHierarchy presentation only field.
	 * 
	 * @param value
	 *            the new value for the SourceHierarchy presentation only field.
	 */
	public void setSourceHierarchy(String value) {
		sourceHierarchy = value;
	}

	/**
	 * @return the TargetHierarchy presentation only field.
	 */
	public String getTargetHierarchy() {
		return targetHierarchy;
	}

	/**
	 * Sets the TargetHierarchy presentation only field.
	 * 
	 * @param value
	 *            the new value for the TargetHierarchy presentation only field.
	 */
	public void setTargetHierarchy(String value) {
		targetHierarchy = value;
	}

	/**
	 * @return the LocAgent presentation only field.
	 */
	public String getLocAgent() {
		return locAgent;
	}
		
	/**
	 * Sets the LocAgent presentation only field.
	 * 
	 * @param value
	 *            the new value for the LocAgent presentation only field.
	 */
	public void setLocAgent(String value) {
		locAgent = value;
	}

	/**
	 * @return the includeSubordinates presentation only field.
	 */
	public boolean getIncludeSubordinates() {
		return includeSubordinates;
	}

	/**
	 * Sets the IncludeSubordinates presentation only field.
	 * 
	 * @param value
	 *            the new value for the IncludeSubordinates presentation only
	 *            field.
	 */
	public void setIncludeSubordinates(boolean value) {
		includeSubordinates = value;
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
	 * @return the locateHier
	 */
	public String getLocateHier() {
		return locateHier;
	}

	/**
	 * @param locateHier the locateHier to set
	 */
	public void setLocateHier(String locateHier) {
		this.locateHier = locateHier;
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
	 * Sets the selectedNode presentation only field.
	 * 
	 * @param value
	 *            the new value for the selectedNode presentation only field.
	 */
	public void setSelectedNode(TreeNode value) {
		selectedNode = value;
	}

	/**
	 * @return the selectedNode presentation only field.
	 */
	public TreeNode getSelectedNode() {
		return selectedNode;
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
	 * @return the assignAgreementsBtnDisabled
	 */
	public boolean isAssignAgreementsBtnDisabled() {
		if (sourceHierarchy == null || sourceHierarchy.equals("")
				|| targetHierarchy == null || targetHierarchy.equals("")
				|| selectedNode == null)
			return true;

		else {
			// Assign Agreement push button should not be enabled when an
			// Agreement level entry is selected.
			if (selectedNode.getType().equalsIgnoreCase(HierarchyNodeData.ACR))
				return true;
			else
				return false;
		}
	}

	/**
	 * @param assignAgreementsBtnDisabled the assignAgreementsBtnDisabled to set
	 */
	public void setAssignAgreementsBtnDisabled(boolean assignAgreementsBtnDisabled) {
		this.assignAgreementsBtnDisabled = assignAgreementsBtnDisabled;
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
	 * @return the deleteBtnDisabled
	 */
	public boolean isDeleteBtnDisabled() {
		return deleteBtnDisabled;
	}

	/**
	 * @param deleteBtnDisabled the deleteBtnDisabled to set
	 */
	public void setDeleteBtnDisabled(boolean deleteBtnDisabled) {
		this.deleteBtnDisabled = deleteBtnDisabled;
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
	 * @return the locateDisabled
	 */
	public String getLocateDisabled() {
		if ((sourceHierarchy == null || sourceHierarchy.equals(""))
				&& (targetHierarchy == null || targetHierarchy.equals("")))
			return "true";
		else
			return "false";
	}

	/**
	 * @param locateDisabled the locateDisabled to set
	 */
	public void setLocateDisabled(String locateDisabled) {
		this.locateDisabled = locateDisabled;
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
		if (hierChangesSourceInfoList.size() > 0 || !allChanges.isEmpty())
			submitBtnDisabled = "false";
		else
			submitBtnDisabled = "true";
		return submitBtnDisabled;
	}
	
	/**
	 * @param submitBtnDisabled the submitBtnDisabled to set
	 */
	public void setSubmitBtnDisabled(String submitBtnDisabled) {
		this.submitBtnDisabled = submitBtnDisabled;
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
	 * @return the virtualHierarchySourceInfo
	 */
	public VirtualHierarchySourceInfo getVirtualHierarchySourceInfo() {
		return virtualHierarchySourceInfo;
	}

	/**
	 * @param virtualHierarchySourceInfo
	 *        the virtualHierarchySourceInfo to set
	 */
	public void setVirtualHierarchySourceInfo(
			VirtualHierarchySourceInfo virtualHierarchySourceInfo) {
		this.virtualHierarchySourceInfo = virtualHierarchySourceInfo;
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
	 * Returns the string of selected rows ID's for the
	 * PhysicalHierarchyACRSearchResult table. If more than one row is selected
	 * they are comma separated.
	 * 
	 * @return the string of selected rows.
	 * @see #setPhysicalHierarchyACRSearchResultSelectedRows
	 */
	public String getPhysicalHierarchyACRSearchResultSelectedRows() {
		return physicalHierarchyACRSearchResultSelectedRows;
	}

	/**
	 * Clears all select rows.
	 * 
	 * @param e
	 *            The even that triggered the clear.
	 */
	public void physicalHierarchyACRSearchResultClearSelectedRows(ActionEvent e) {
		// physicalHierarchyACRSearchResultSelectedRows = "";
	}

	/**
	 * Sets the selected rows for the PhysicalHierarchyACRSearchResult table.
	 * 
	 * @param value
	 *            the new selected rows.
	 * @see #getPhysicalHierarchyACRSearchResultSelectedRows
	 */
	public void setPhysicalHierarchyACRSearchResultSelectedRows(String value) {
		physicalHierarchyACRSearchResultSelectedRows = value;
	}

	/**
	 * Get the selected object from table physicalHierarchyACRSearchResult.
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
	 * Clears the selected page for the corresponding data scroller.
	 */
	public void physicalHierarchyACRSearchResultDataClearSelectedPage() {
		getPhysicalHierarchyACRSearchResultTableComponent().setPage(1);
	}
    
	/**
	 * Set the PhysicalHierarchyACRSearchResultDataScroller to the last page.
	 */
	public void setPhysicalHierarchyACRSearchResultDataScrollerToLastPage() {
		getPhysicalHierarchyACRSearchResultTableComponent().gotoLastPage();
	}
   
	/**
	 * Sorter for physicalHierarchyACRSearchResult table.
	 */
	protected SortHelper physicalHierarchyACRSearchResultSorter = new SortHelper();

	/**
	 * @return the SortHelper object for the PhysicalHierarchyACRSearchResult
	 *         table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPhysicalHierarchyACRSearchResultSorter() {
		return physicalHierarchyACRSearchResultSorter;
	}
	
	 /**
	 * @return the companyHierList
	 */
	public VirtualHierarchyCompanyHier[] getCompanyHierList() {
		return companyHierList;
	}

	/**
	 * @param companyHierList the companyHierList to set
	 */
	public void setCompanyHierList(VirtualHierarchyCompanyHier[] companyHierList) {
		this.companyHierList = companyHierList;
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
		for(int i = 0; i < valuesBO.size(); i++) {
			physicalHierarchyACRSearchResultTableModel.add(valuesBO.get(i));
		}
		// Sort list
		physicalHierarchyACRSearchResultSorter.sort(physicalHierarchyACRSearchResultTableModel);

		return physicalHierarchyACRSearchResultTableModel;
	}
	
	/**
	 * Returns the JSF UI component for the PhysicalHierarchyACRSearchResult
	 * table.
	 * 
	 * @return the JSF UI component for the PhysicalHierarchyACRSearchResult
	 *         table.
	 */
	public CustomHtmlDataTable getPhysicalHierarchyACRSearchResultTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PhysicalHierarchyACRSearchResult");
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
	 * Build list of choices for sourceHierarchy.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getSourceHierarchyOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// Add blank value
		selectItemsList.add(new SelectItem("", ""));
		if (physicalHierList != null) {
			// create a JSF select item for each value
			for (int i = 0; i < physicalHierList.length; i++)
				selectItemsList.add(new SelectItem(physicalHierList[i].getHierOid(), physicalHierList[i].getHierName()));
		}
		return selectItemsList;
	}

	/**
	 * Build list of choices for targetHierarchy.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getTargetHierarchyOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// Add blank value
		selectItemsList.add(new SelectItem("", ""));
		if (virtualHierList != null  && virtualHierList.size() > 0) {
			// create a JSF select item for each value
			for (int i = 0; i < virtualHierList.size(); i++)
				selectItemsList.add(new SelectItem(virtualHierList.get(i).getHierOid(),virtualHierList.get(i).getHierName()));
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
		clear();
		updateViewState((String) event.getNewValue(), true);
		setFieldChangeInd(true);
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
		clear();
		updateViewState((String) event.getNewValue(), false);
		collapseAllNodes(targetTreeModel);
		hierChangesSourceInfoList.clear();
	}
	
	/**
	 * Update the page/view state, on changing either the Target Company or the Target Hierarchy.
	 * 
	 * @param targetValue
	 * 		  new value selected by the User
	 * @param isTargetCompanyChanged
	 * 		  true if target company changed or false if target hierarchy changed.
	 */
	private void updateViewState(String targetValue, boolean isTargetCompanyChanged){
		
		// Reset the previously selected node in the target hierarchy, if any.
		selectedNode = null;
		selectedVirtualHierNode = null;
		
		if (isTargetCompanyChanged) {
			setTargetCompany(targetValue);
			setTargetHierarchy("");
			// Disable source company and source hierarchy, if they have been
			// enabled earlier
			setSourceCompany("");
			setSourceCompanyDisabled(true);
			setSourceHierarchy("");
			setSourceHierarchyDisabled(true);
			setTargetTreeRendered(false);
			setSrcTreeRendered(false);
			setNewAggregationBtnDisabled(true);
			//setViewBtnDisabled(true);
			setModifyBtnDisabled(true);
			setRemoveBtnDisabled(true);
			cacheExpandedNodesKeySrc.clear();
			cacheExpandedNodesKeyTarget.clear();
			try {
				if (targetValue != null && !targetValue.equals("")) {
					setTargetHierarchyDisabled(false);
					setNewHierBtnDisabled(false);
					fetchVirtualHierList();
				} else {
					setTargetHierarchyDisabled(true);
					setNewHierBtnDisabled(true);
					setIncludeSubordinates(false);
				}
			} catch (WebServiceException e) {
				e.printStackTrace();
			}
		} else {
			setTargetHierarchy(targetValue);
			setSourceCompany("");
			setSourceHierarchy("");
			setSourceHierarchyDisabled(true);
			setSrcTreeRendered(false);
			setNewAggregationBtnDisabled(true);
			//setViewBtnDisabled(true);
			setModifyBtnDisabled(true);
			setRemoveBtnDisabled(true);
			cacheExpandedNodesKeySrc.clear();
			cacheExpandedNodesKeyTarget.clear();
			if (targetValue != null && !targetValue.equals("")) {
				setTargetTreeRendered(true);
				setSourceCompanyDisabled(false);
				buildTargetTreeRootNode();
			} else {
				setTargetTreeRendered(false);
				setSourceCompanyDisabled(true);
				setIncludeSubordinates(false);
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
		
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			setTargetTreeRendered(true);
			setSrcTreeRendered(false);
			setSourceHierarchy("");
			cacheExpandedNodesKeySrc.clear();
			clear();
			setSourceCompany((String) event.getNewValue());
			setSourceHierarchyDisabled(false);
			try {
				fetchPhysicalHierList();
			} catch (WebServiceException e) {
				e.printStackTrace();
			}
		} else {
			setSourceHierarchyDisabled(true);
			setIncludeSubordinates(false);
		}
	}
	
	/**
	 * Value Change Event for the source hierarchy changed by user.
	 */
	public void onSourceHierarchyChange(ValueChangeEvent event) {
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			 event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			 event.queue();
			 return;
		} 
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			setSourceHierarchy((String) event.getNewValue());
			setTargetTreeRendered(true);
			setSrcTreeRendered(true);
			buildSourceTreeRootNode();
		} else {
			setSourceHierarchy("");
			setSrcTreeRendered(false);
			setIncludeSubordinates(false);
		}
		clear();
		collapseAllNodes(srcTreeModel);
		cacheExpandedNodesKeySrc.clear();
	}
	
	/**
	 * Build list of radio button choices for locate.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getLocateHierOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		SelectItem sourceHierItem = new SelectItem("S","Source");
		SelectItem targetHierItem = new SelectItem("T","Target");
		
		if (sourceHierarchy != null && !sourceHierarchy.equals(""))
			sourceHierItem.setDisabled(false);
		else {
			sourceHierItem.setDisabled(true);
			if (getLocateHier() != null && getLocateHier().equalsIgnoreCase("S"))
				setLocateHier(null);
		}
			
		if (targetHierarchy != null && !targetHierarchy.equals(""))
			targetHierItem.setDisabled(false);
		else {
			targetHierItem.setDisabled(true);
			if (getLocateHier() != null && getLocateHier().equalsIgnoreCase("T"))
				setLocateHier(null);
		}
		selectItemsList.add(sourceHierItem);
		selectItemsList.add(targetHierItem);
		return selectItemsList;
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
	 * Fetch the Virtual Hierarchy Initial Data
	 * 
	 * @throws WebServiceException
	 */
	private void fetchVirtualHierInitialData() throws WebServiceException {

		VirtualHierarchy request = (VirtualHierarchy) getBean("virtualHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		VirtualHierarchySourceInfo sourceInfo = (VirtualHierarchySourceInfo) getBean("virtualHierarchySourceInfo");

		VirtualHierarchyRequest virtualHierRequest = (VirtualHierarchyRequest) getBean("virtualHierarchyRequest");
		virtualHierRequest.setSourceInfo(sourceInfo);
		virtualHierRequest.setTransSubType("initial");
		request.setVirtualHierarchyRequest(virtualHierRequest);
		try {
			// Invoke Virtual Hierarchy Initial Web Service
			VirtualHierarchy response = (VirtualHierarchy) getStub().process(request);
			if (response != null && response.getVirtualHierarchyResponse() != null)
				companyHierList = response.getVirtualHierarchyResponse().getVirtHierReturn().getCompanyHierList();

		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 * Fetch the Virtual Hierarchy List based on the selected target company
	 * 
	 * @throws WebServiceException
	 */
	private void fetchVirtualHierList() throws WebServiceException {

		VirtualHierarchy request = (VirtualHierarchy) getBean("virtualHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		VirtualHierarchySourceInfo sourceInfo = (VirtualHierarchySourceInfo) getBean("virtualHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid( new String[] {getTargetCompany()});
		sourceInfo.setSourceInfoType("target");
		
		VirtualHierarchyRequest virtualHierRequest = (VirtualHierarchyRequest) getBean("virtualHierarchyRequest");
		virtualHierRequest.setSourceInfo(sourceInfo);
		virtualHierRequest.setTransSubType("gethierarchy");
		request.setVirtualHierarchyRequest(virtualHierRequest);
		try {
			// Invoke Virtual Hierarchy Get Hierarchy Web Service
			VirtualHierarchy response = (VirtualHierarchy) getStub().process(request);
			if (response != null && response.getVirtualHierarchyResponse() != null
					&& response.getVirtualHierarchyResponse().getVirtHierReturn() != null
					&& response.getVirtualHierarchyResponse().getVirtHierReturn().getReturnHier() != null) {
				virtualHierList = new ArrayList<VirtualHierarchyReturnHierarchy>(
						Arrays.asList(response.getVirtualHierarchyResponse().getVirtHierReturn().getReturnHier()));
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 * Fetch the Physical Hierarchy List based on the selected source company and selected Virtual Hierarchy
	 * 
	 * @throws WebServiceException
	 */
	private void fetchPhysicalHierList() throws WebServiceException {

		VirtualHierarchy request = (VirtualHierarchy) getBean("virtualHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		VirtualHierarchySourceInfo sourceInfo = (VirtualHierarchySourceInfo) getBean("virtualHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid( new String[] {getSourceCompany()});
		sourceInfo.setSourceInfoType("source");
		sourceInfo.setSourceInfoTargetHier(getTargetHierarchy());
		
		VirtualHierarchyRequest virtualHierRequest = (VirtualHierarchyRequest) getBean("virtualHierarchyRequest");
		virtualHierRequest.setSourceInfo(sourceInfo);
		virtualHierRequest.setTransSubType("gethierarchy");
		request.setVirtualHierarchyRequest(virtualHierRequest);
		try {
			// Invoke Virtual Hierarchy Get Hierarchy Web Service
			VirtualHierarchy response = (VirtualHierarchy) getStub().process(request);
			if (response != null && response.getVirtualHierarchyResponse() != null) {
				physicalHierList = response.getVirtualHierarchyResponse().getVirtHierReturn().getReturnHier();
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 * Build Target Tree (Virtual Hierarchy) Root Node
	 */
	private void buildTargetTreeRootNode() {
		
		String selectedVirtualHier = null;
		if (virtualHierList != null) {
			for (int i = 0; i < virtualHierList.size(); i++) {
				if (virtualHierList.get(i).getHierOid().equalsIgnoreCase(getTargetHierarchy()))
					selectedVirtualHier = virtualHierList.get(i).getHierName();
			}
		}
		
		TreeNode root = new DefaultTreeNode();
		// Set the Root Virtual Hierarchy node
		HierarchyNodeData rootData = new HierarchyNodeData(getTargetHierarchy(),selectedVirtualHier,HierarchyNodeData.VIRTUAL_HIERARCHY);
		DefaultTreeNode virtualHierNode = new DefaultTreeNode(HierarchyNodeData.VIRTUAL_HIERARCHY, rootData, root);
		
		// If the node has children, then add the dummy child to indicate that it is not the leaf node.
		// The children of the node will be retrieved later on during the expansion of this node.
		HierarchyHelper.addDummyChildNode(virtualHierNode);
		rootData.setHasChildren(true);
		setTargetTreeModel(root);
	}
	
	/**
	 * Build Source Tree (Physical Hierarchy) Root Node
	 */
	private void buildSourceTreeRootNode() {
		
		String selectedPhysicalHier = null;
		if (physicalHierList != null){
			for (int i = 0; i < physicalHierList.length; i++) {
				if (physicalHierList[i].getHierOid().equalsIgnoreCase(getSourceHierarchy()))
					selectedPhysicalHier = physicalHierList[i].getHierName();
			}
		}
		TreeNode root = new DefaultTreeNode();
		// Set the Root Physical Hierarchy node
		HierarchyNodeData rootData = new HierarchyNodeData(getSourceHierarchy(), selectedPhysicalHier, HierarchyNodeData.PHYSICAL_HIERARCHY);
		DefaultTreeNode physicalHierNode = new DefaultTreeNode(HierarchyNodeData.PHYSICAL_HIERARCHY, rootData, root);
		// If the node has children, then add the dummy child to indicate that it is not the leaf node.
		// The children of the node will be retrieved later on during the expansion of this node.
		HierarchyHelper.addDummyChildNode(physicalHierNode);
		rootData.setHasChildren(true);
		setSrcTreeModel(root);
	}
	
	/**
	 * Respond to user clicking on the Source tree in order to expand or collapse a node.<br>
	 * The action taken in response will set a flag to prevent further automatic
	 * expansion of all tree nodes.
	 * 
	 * @param event
	 *        The JSF-fired event encapsulating information associated with a
	 *        tree node being expanded or collapsed.
	 */
	public void onSourceNodeExpand(NodeExpandEvent nodeExpandedEvent) {
		
		TreeNode expandedTreeModelNode = nodeExpandedEvent.getTreeNode();
		boolean fetchChild = false;
		if (expandedTreeModelNode != null) {
			HierarchyNodeData data = (HierarchyNodeData) expandedTreeModelNode.getData();
			// Fetch the child nodes only if the node has already been added to
			// the database.
			if (!data.getNodeKey().contains(HierarchyNodeData.NEW_NODE)) {
				// If the parent node has been expanded earlier, skip fetching the child nodes again.
				if (!cacheExpandedNodesKeySrc.contains(data.getNodeKey())) {
					// First remove all the existing child nodes, if any, except the dropped ones.
					if (expandedTreeModelNode.getChildCount() > 0) {
						Iterator<TreeNode> childIter = expandedTreeModelNode.getChildren().iterator();
						while(childIter.hasNext()) {
							TreeNode childNode = childIter.next();
							if (childNode.getData() != null && !((HierarchyNodeData)childNode.getData()).isDroppedOrAdded() && !((HierarchyNodeData)childNode.getData()).isDragged()){
								childIter.remove();
								//removed child do fetch new one
								fetchChild = true;
							}
						}
					}
					fetchChildNodes(expandedTreeModelNode, "1");
					cacheExpandedNodesKeySrc.add(data.getNodeKey());
				}
			}
		}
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
	public void onTargetNodeExpand(NodeExpandEvent nodeExpandedEvent) {
		TreeNode expandedTreeModelNode = nodeExpandedEvent.getTreeNode();
		if (expandedTreeModelNode != null) {
			HierarchyNodeData data = (HierarchyNodeData) expandedTreeModelNode.getData();
			// Fetch the child nodes only if the node has already been added to
			// the database.
			if (!data.getNodeKey().contains(HierarchyNodeData.NEW_NODE)) {
				// If the parent node has been expanded earlier, skip fetching the child nodes again.
				if (!cacheExpandedNodesKeyTarget.contains(data.getNodeKey())) {
					// First remove all the existing child nodes, if any, except the dropped ones.
					if (expandedTreeModelNode.getChildCount() > 0) {
						Iterator<TreeNode> childIter = expandedTreeModelNode.getChildren().iterator();
						while(childIter.hasNext()) {
							TreeNode childNode = childIter.next();
							if (childNode.getData() != null && !((HierarchyNodeData)childNode.getData()).isDroppedOrAdded())
								childIter.remove();
						}
					}
					if (expandedTreeModelNode.getData() != null && !((HierarchyNodeData)expandedTreeModelNode.getData()).isDroppedOrAdded()){
						fetchChildNodes(expandedTreeModelNode, "1");
						cacheExpandedNodesKeyTarget.add(data.getNodeKey());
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
			selectedVirtualHierNode = null;
			if (selectedNode != null) {
				selectedNode.setSelected(false);
				((HierarchyNodeData)selectedNode.getData()).setLocated(false);
				selectedNode = null;
			}
			selectedNode = nodeSelectedEvent.getTreeNode();
			selectedNode.setSelected(true);
			enableDisableButtons((HierarchyNodeData) selectedNode.getData());
			setPhysicalHierarchyACRSearchResultSelectedRows("");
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
		// Hierarchy and node is not of type "VIRTUALHIER" or "AGGREGATION ", then all the
		// buttons, in the Right of the Target Hierarchy, should be disabled.
		if (data.isDroppedOrAdded() && !(data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.VIRTUAL_HIERARCHY) 
						|| data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION))) {
			setNewAggregationBtnDisabled(true);
			//setViewBtnDisabled(true);
			setModifyBtnDisabled(true);
			setRemoveBtnDisabled(true);
			if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.ACR))
				enableRemoveButtonForAssignedACRNodes(data);
			
		} else if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.VIRTUAL_HIERARCHY)) {
			selectedVirtualHierNode = selectedNode;
			setNewAggregationBtnDisabled(false);
			//setViewBtnDisabled(false);
			setModifyBtnDisabled(false);
			setRemoveBtnDisabled(false);
			setNodeType("Virtual Hierarchy");
		} else if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION)) {
			setNewAggregationBtnDisabled(false);
			//setViewBtnDisabled(false);
			setModifyBtnDisabled(false);
			setRemoveBtnDisabled(false);
			setNodeType("Aggregation");
		} else if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGENCY)) {
			setNewAggregationBtnDisabled(true);
			//setViewBtnDisabled(true);
			setModifyBtnDisabled(true);
			setRemoveBtnDisabled(false);
			setNodeType("Agency");
		} else if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.ACR)) {
			setNewAggregationBtnDisabled(true);
			//setViewBtnDisabled(true);
			setModifyBtnDisabled(true);
			setRemoveBtnDisabled(false);
			setNodeType("Agent");
			if (((HierarchyNodeData) selectedNode.getData()).isLocated()) {
				((HierarchyNodeData) selectedNode.getData()).setLocated(false);
			}
		} else if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.MORE_ROWS_IND)) {
			setNewAggregationBtnDisabled(true);
			//setViewBtnDisabled(true);
			setModifyBtnDisabled(true);
			setRemoveBtnDisabled(true);
		}
	}
	
	/**
	 * Enable the remove button for the node of ACR type which is added from the
	 * Assign Agreement Page.
	 * 
	 * @param data
	 *            Data associated with the selected ACR node.
	 */
	private void enableRemoveButtonForAssignedACRNodes(HierarchyNodeData data) {
		for (int i = 0; i < hierChangesSourceInfoList.size(); i++) {
			VirtualHierarchySourceInfo sourceInfo = hierChangesSourceInfoList.get(i);
			boolean isFound = false;
			if (sourceInfo != null && sourceInfo.getTransactionMode() == VirtualHierarchySourceInfo.ASSIGN_AGREEMENT) {
				if (sourceInfo.getSourceInfoOid() != null && sourceInfo.getSourceInfoOid().length > 0) {
					for (int j = 0; j < sourceInfo.getSourceInfoOid().length; j++) {
						if (data.getNodeKey().equals(sourceInfo.getSourceInfoOid()[j])) {
							// Enable the remove button for the node of type "ACR"
							// which is added from the Assign Agreement page.
							setRemoveBtnDisabled(false);
							setNodeType("Agent");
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
		
		if (getIncludeSubordinates()) {			
			HierarchyHelper.removeAllChild(dropTargetNode, HierarchyNodeData.DUMMY_CHILD_NODE_KEY);
			String nodeKey =  ((HierarchyNodeData)dragSourceNode.getData()).getNodeKey();
			 if(dragSourceNode.getData() != null && nodeKey != null){
					// First remove all the existing child nodes, if any, except the dropped ones.
						if (dragSourceNode.getChildCount() > 0) {
							Iterator<TreeNode> childIter = dragSourceNode.getChildren().iterator();
							while(childIter.hasNext()) {
								TreeNode childNode = childIter.next();
								if (childNode.getData() != null && !((HierarchyNodeData)childNode.getData()).isDroppedOrAdded())
									childIter.remove();
							}
						}
					 fetchAllChildNodes(dragSourceNode, "1");
					 
				 }
		}
			 
		
					
		try {
			HierarchyChange change = new HierarchyChange(errorUtil);
			change.execute(dragSourceNode, dropTargetNode, null, getIncludeSubordinates());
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
	 *            Starting index of the node from which the next set of child
	 *            nodes needs to be fetched.
	 */
	private void fetchChildNodes(TreeNode parentNode, String firstNodeIndex) {
		VirtualHierarchy request = (VirtualHierarchy) getBean("virtualHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		VirtualHierarchySourceInfo sourceInfo = (VirtualHierarchySourceInfo) getBean("virtualHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid( new String[] {((HierarchyNodeData)parentNode.getData()).getNodeKey()});
		
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		long lastRowIndex = Long.valueOf(firstNodeIndex) + Long.valueOf(maxRecordCount) - 1;
		
		sourceInfo.setSourceInfoFirst(firstNodeIndex);
		sourceInfo.setSourceInfoLast(Long.valueOf(lastRowIndex).toString());
		
		VirtualHierarchyRequest virtualHierRequest = (VirtualHierarchyRequest) getBean("virtualHierarchyRequest");
		virtualHierRequest.setSourceInfo(sourceInfo);
		virtualHierRequest.setTransSubType("expandhierarchy");
		request.setVirtualHierarchyRequest(virtualHierRequest);
		try {
			// Invoke Expand Hierarchy Web Service which returns the child node/nodes
			VirtualHierarchy response = (VirtualHierarchy) getStub().process(request);
			if (response != null && response.getVirtualHierarchyResponse() != null) {
				addChildNodes(parentNode, response.getVirtualHierarchyResponse().getVirtHierReturn(), Long.valueOf(lastRowIndex).toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
	}
	
	
	
	/**
	 * Fetch All the Child Nodes Data.
	 * 
	 * @param parentNode
	 *            node whose child nodes need to be fetched.
	 * @param firstNodeIndex
	 *            Starting index of the node from which the next set of child
	 *            nodes needs to be fetched.
	 */
	private void fetchAllChildNodes(TreeNode parentNode, String firstNodeIndex) {
		VirtualHierarchy request = (VirtualHierarchy) getBean("virtualHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		VirtualHierarchySourceInfo sourceInfo = (VirtualHierarchySourceInfo) getBean("virtualHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid( new String[] {((HierarchyNodeData)parentNode.getData()).getNodeKey()});
		
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		long lastRowIndex = Long.valueOf(firstNodeIndex) + Long.valueOf(maxRecordCount) - 1;
		
		sourceInfo.setSourceInfoFirst(firstNodeIndex);
		sourceInfo.setSourceInfoLast(Long.valueOf(lastRowIndex).toString());
		
		VirtualHierarchyRequest virtualHierRequest = (VirtualHierarchyRequest) getBean("virtualHierarchyRequest");
		virtualHierRequest.setSourceInfo(sourceInfo);
		virtualHierRequest.setTransSubType("expandhierarchy");
		request.setVirtualHierarchyRequest(virtualHierRequest);
		try {
			// Invoke Expand Hierarchy Web Service which returns the child node/nodes
			VirtualHierarchy response = (VirtualHierarchy) getStub().process(request);
			if (response != null && response.getVirtualHierarchyResponse() != null) {
				addAllChildNodes(parentNode, response.getVirtualHierarchyResponse().getVirtHierReturn(), Long.valueOf(lastRowIndex).toString());
			}
			
			Iterator<TreeNode> itr = parentNode.getChildren().iterator();
			
			while(itr.hasNext()){
				 TreeNode childNode = itr.next();
				 if(childNode.getData() != null && ((HierarchyNodeData)childNode.getData()).getNodeKey() != null)
					 fetchAllChildNodes(childNode, "1");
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
	 * @param virtualHierReturn
	 * 		  contains an array which have the list of all child nodes to be appended
	 * @param lastNodeIndex
	 * 		  Maximum Index of the node which could be fetched.
	 */
	private void addAllChildNodes(TreeNode parentNode, VirtualHierarchyReturn virtualHierReturn, String lastNodeIndex) {
		
		if (virtualHierReturn != null && virtualHierReturn.getReturnExpandedHier() != null) {
			for (int i = 0; i < virtualHierReturn.getReturnExpandedHier().length; i++) {

				HierarchyNodeData data = new HierarchyNodeData(
						virtualHierReturn.getReturnExpandedHier()[i].getExpandedHierObj(),
						virtualHierReturn.getReturnExpandedHier()[i].getExpandedHierName(),
						virtualHierReturn.getReturnExpandedHier()[i].getExpandedHierType().toUpperCase());
				
				DefaultTreeNode child = new DefaultTreeNode(virtualHierReturn.getReturnExpandedHier()[i]
								.getExpandedHierType().toUpperCase(), data, parentNode);
				
				if (virtualHierReturn.getReturnExpandedHier()[i].getExpandedHierExpandable().equalsIgnoreCase("yes")) {
					// If the node has children, then add the dummy child to indicate that it is not the leaf node.
					// The children of the node will be retrieved later on during the expansion of this node.
					//HierarchyHelper.addDummyChildNode(child);
					data.setHasChildren(true);
				}
			} // End For loop.
			
			if (virtualHierReturn.getMoreIndicator() != null && virtualHierReturn.getMoreIndicator().equalsIgnoreCase("yes")) {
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
	 * Adding the child nodes on the expansion of the parent node
	 * 
	 * @param parentNode
	 * 		  node in which child nodes needs to be appended as its subordinates
	 * @param virtualHierReturn
	 * 		  contains an array which have the list of all child nodes to be appended
	 * @param lastNodeIndex
	 * 		  Maximum Index of the node which could be fetched.
	 */
	private void addChildNodes(TreeNode parentNode, VirtualHierarchyReturn virtualHierReturn, String lastNodeIndex) {
		
		if (virtualHierReturn != null && virtualHierReturn.getReturnExpandedHier() != null) {
			for (int i = 0; i < virtualHierReturn.getReturnExpandedHier().length; i++) {

				HierarchyNodeData data = new HierarchyNodeData(
						virtualHierReturn.getReturnExpandedHier()[i].getExpandedHierObj(),
						virtualHierReturn.getReturnExpandedHier()[i].getExpandedHierName(),
						virtualHierReturn.getReturnExpandedHier()[i].getExpandedHierType().toUpperCase());
				
				DefaultTreeNode child = new DefaultTreeNode(virtualHierReturn.getReturnExpandedHier()[i]
								.getExpandedHierType().toUpperCase(), data, parentNode);
				
				if (virtualHierReturn.getReturnExpandedHier()[i].getExpandedHierExpandable().equalsIgnoreCase("yes")) {
					// If the node has children, then add the dummy child to indicate that it is not the leaf node.
					// The children of the node will be retrieved later on during the expansion of this node.
					HierarchyHelper.addDummyChildNode(child);
					data.setHasChildren(true);
				}
			} // End For loop.
			
			if (virtualHierReturn.getMoreIndicator() != null && virtualHierReturn.getMoreIndicator().equalsIgnoreCase("yes")) {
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
	 * Respond to a click on the <em>Locate</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String locate() {
		boolean isFound = false;
		setPhysicalHierarchyACRSearchResultSelectedRows("");
		// Reset the data scroller to the 1st page.
		setPhysicalHierarchyACRSearchResultDataScrollerPage(1);
		if (!validateLocate()) {
			return null;
		}
		try {
			isFound = locateAgentData(getLocAgent());
			if (isFound) {
				setAgentTableRendered(true);
				setClearBtnRendered(true);
			}
		} catch (WebServiceException e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return null;
	}
	
	/**
	 * Validate locate functionality 
	 * 
	 * @return boolean to indicate whether validation is successful or not
	 */
	private boolean validateLocate() {

		if (getLocateHier() == null || getLocateHier().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage(errorUtil
					.getMessage("no_hier_selected"));
		}
		if (getLocAgent() == null || getLocAgent().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_locate_agent_id"));
		}
		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
	}
	
	/**
	 * Locate the Agent Data
	 * @param id
	 * 		  ID of the Agent to be located
	 * @throws WebServiceException
	 */
	private boolean locateAgentData(String id) throws WebServiceException {

		boolean isFound = false;

		VirtualHierarchy request = (VirtualHierarchy) getBean("virtualHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		VirtualHierarchyRequest virtualHierRequest = (VirtualHierarchyRequest) getBean("virtualHierarchyRequest");
		VirtualHierarchySourceInfo sourceInfo = (VirtualHierarchySourceInfo) getBean("virtualHierarchySourceInfo");
		
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		if (getLocateHier() != null && getLocateHier().equalsIgnoreCase("S")) {
			// Locate Agent within Source Tree
			sourceInfo.setSourceInfoHierarchy(getSourceHierarchy());
		} else if(getLocateHier() != null && getLocateHier().equalsIgnoreCase("T")) {
			// Locate Agent within Target Tree
			sourceInfo.setSourceInfoHierarchy(getTargetHierarchy());
		}
		sourceInfo.setSourceInfoAgentID(id);
		if (locateAgentList) {
			sourceInfo.setSourceInfoHierarchy(null);
			virtualHierRequest.setTransType("agentid");
		} else
			virtualHierRequest.setTransType("agent");
		
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		sourceInfo.setSourceInfoLast(maxRecordCount);
		virtualHierRequest.setSourceInfo(sourceInfo);
		virtualHierRequest.setTransSubType("search");
		request.setVirtualHierarchyRequest(virtualHierRequest);
		try {
			// Invoke Search Agent Web Service
			VirtualHierarchy response = (VirtualHierarchy) getStub().process(request);
			if (response != null && response.getVirtualHierarchyResponse() != null) {
				if (response.getVirtualHierarchyResponse().getSearchResult() == null) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_agent_record"));
				} else {
					isFound = true;
					if (locateAgentList) {
						locateAgentList = false;
						if (response.getVirtualHierarchyResponse().getSearchResult().getAgentResultArr() != null)
							physicalHierarchyAgentList = Arrays.asList(response.getVirtualHierarchyResponse()
									.getSearchResult().getAgentResultArr());
						else
							FacesUtils.addErrorMessage(errorUtil.getMessage("no_agent_record"));
					} else {
						if (response.getVirtualHierarchyResponse().getSearchResult().getAcrResultArr() != null)
							physicalHierarchyACRSearchResult = Arrays.asList(response.getVirtualHierarchyResponse()
									.getSearchResult().getAcrResultArr());
						else
							FacesUtils.addErrorMessage(errorUtil.getMessage("no_agent_record"));
					}
					
					if (response.getVirtualHierarchyResponse().getSearchResult().getMoreIndicator() != null
							&& response.getVirtualHierarchyResponse().getSearchResult().getMoreIndicator().equalsIgnoreCase("yes")) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("search_refinement_required", maxRecordCount));
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
		return isFound;
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void physicalHierarchyACRSearchResultSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getPhysicalHierarchyACRSearchResultSelectedObject() != null) {
			PhysicalHierarchyACRSearchResult acrRecord= getPhysicalHierarchyACRSearchResultSelectedObject();
			if (selectedNode != null) {
				selectedNode.setSelected(false);
				((HierarchyNodeData)selectedNode.getData()).setLocated(false);
				selectedNode = null;
			}
			displayLocatedNode(acrRecord.getAcrOid());
		}
		
		if (event.getNewValue() == ""){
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
	 * Fetch the Search path of the located node and display the located node, if found.
	 * @param nodeOid
	 * 		  ID of the Node to be located
	 * @throws WebServiceException
	 */
	private void displayLocatedNode(String nodeOid) {
        TreeNode treeModel = null;
        
		VirtualHierarchy request = (VirtualHierarchy) getBean("virtualHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		VirtualHierarchySourceInfo sourceInfo = (VirtualHierarchySourceInfo) getBean("virtualHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		if (getLocateHier() != null && getLocateHier().equalsIgnoreCase("T")) {
			// Locate Agent Tree Path within Target Tree
			sourceInfo.setSourceInfoHierarchy(getTargetHierarchy());
			treeModel = targetTreeModel;
		} else if(getLocateHier() != null && getLocateHier().equalsIgnoreCase("S")) {
			// Locate Agent Tree Path within Source Tree
			sourceInfo.setSourceInfoHierarchy(getSourceHierarchy());
			treeModel = srcTreeModel;
		}
		sourceInfo.setSourceInfoChild(nodeOid);

		VirtualHierarchyRequest virtualHierRequest = (VirtualHierarchyRequest) getBean("virtualHierarchyRequest");
		virtualHierRequest.setSourceInfo(sourceInfo);
		virtualHierRequest.setTransSubType("searchpath");
		request.setVirtualHierarchyRequest(virtualHierRequest);
		try {
			// Invoke the Located Node Search Path Web Service
			VirtualHierarchy response = (VirtualHierarchy) getStub().process(request);
			if (response != null && response.getVirtualHierarchyResponse() != null) {
				if (!locateNode(treeModel, nodeOid, buildSubTree(response.getVirtualHierarchyResponse().getSearchHierLevel()))) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_located_record"));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
	}

	/**
	 * Build Sub Tree based on the search path of the node to be located
	 * 
	 * @param searchHierLevel
	 * 						List of nodes which are in the Path of the Node to be located
	 * 
	 * @return Set containing the keys of nodes which are in the Path of the Node to be located
	 */
	private Set<String> buildSubTree(
			VirtualHierarchySearchHierLevel[] searchHierLevelArray) {

		TreeNode root = new DefaultTreeNode();

		List<TreeNode> nodeList = new ArrayList<TreeNode>();
		Set<String> nodeKeySet = new HashSet<String>();
		boolean isFirstNodeHierNode = false;
		
		if (getLocateHier() != null && getLocateHier().equalsIgnoreCase("T")) {
			if (searchHierLevelArray[0].getSearchHierObj().equalsIgnoreCase(getTargetHierarchy()))
				isFirstNodeHierNode = true;
		} else if (getLocateHier() != null && getLocateHier().equalsIgnoreCase("S")) {
			if (searchHierLevelArray[0].getSearchHierObj().equalsIgnoreCase(getSourceHierarchy()))
				isFirstNodeHierNode = true;
		}
		
		for (int i = 0; i < searchHierLevelArray.length; i++) {
			DefaultTreeNode newNode = new DefaultTreeNode();
			HierarchyNodeData data = new HierarchyNodeData(
					searchHierLevelArray[i].getSearchHierObj(),
					searchHierLevelArray[i].getSearchHierName(), searchHierLevelArray[i].getSearchHierType().toUpperCase());
			newNode.setData(data);
			newNode.setType(searchHierLevelArray[i].getSearchHierType().toUpperCase());
			nodeList.add(newNode);
			// Add the node key in the set.
			nodeKeySet.add(searchHierLevelArray[i].getSearchHierObj());
		}

		for (int i = 0; i < searchHierLevelArray.length; i++) {
			int next = i + 1;
			if (next == searchHierLevelArray.length) {
				break;
			}
			// In the Array Next record is child of Previous record
			TreeNode parentNode = nodeList.get(i);
			TreeNode childNode = nodeList.get(next);
			childNode.setParent(parentNode);
			childNode.setParent(parentNode);
		}
		// If first Node in the array is PhysicalHier Node then set the second node as the root
		// otherwise set the first node as the root
		if (isFirstNodeHierNode) {
			root = nodeList.get(1);
		} else {
			root = nodeList.get(0);
		}
		
		// Append the created sub tree to the existing Tree.
		TreeNode treeHierNode = null;
		if (getLocateHier() != null && getLocateHier().equalsIgnoreCase("T")) {
			// Get the Target Tree Root Node
			treeHierNode = (TreeNode)targetTreeModel.getChildren().get(0);
			appendSubTree(targetTreeModel, treeHierNode, root);
		} else if(getLocateHier() != null && getLocateHier().equalsIgnoreCase("S")){
			// Get the Source Tree Root Node
			treeHierNode = (TreeNode)srcTreeModel.getChildren().get(0);
			appendSubTree(srcTreeModel, treeHierNode, root);
		}
		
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
						// On expanding the node, remove the dummy child node,if any.
						HierarchyHelper.removeChild(treeNode, HierarchyNodeData.DUMMY_CHILD_NODE_KEY);
					}
					if (nodeData.getNodeKey().equals((String) key)) {
						treeNode.setSelected(true);
						treeNode.setExpanded(true);
						nodeData.setLocated(true);
						selectedNode = treeNode;
					} else {
						nodeData.setLocated(false);
					}
				}
				if (!treeNode.isLeaf())
					locateNode(treeNode, key, nodeKeySet);
			}
		}
		if (selectedNode != null) {
			enableDisableButtons((HierarchyNodeData) selectedNode.getData());
			return true;
		} else
			return false;
	}
	
	private void clear() {
		if (getLocateHier() != null && getLocateHier().equalsIgnoreCase("T")) {
			setNewAggregationBtnDisabled(true);
			//setViewBtnDisabled(true);
			setModifyBtnDisabled(true);
			setRemoveBtnDisabled(true);
			clearLocatedNode(targetTreeModel);
		}
		else
			clearLocatedNode(srcTreeModel);
		
		setLocAgent("");
		setLocateHier(null);
		setAgentTableRendered(false);
		setClearBtnRendered(false);
		setPhysicalHierarchyACRSearchResultSelectedRows("");
	}
	
	/**
	 * Respond to a click on the <em>Clear</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processClear() {
		if (selectedNode != null) {
			selectedNode.setSelected(false);
			((HierarchyNodeData)selectedNode.getData()).setLocated(false);
			selectedNode = null;
		}
		clear();
		return null;
	}
	
	/**
	 * Respond to a click on the <em>Clear Agent List</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void clearAgentList() {
		FacesContext context = FacesContext.getCurrentInstance();
		CustomHtmlDataTable table = null;
		if (aggregationModalDialogVisible)
			table = (CustomHtmlDataTable) context.getViewRoot()
					.findComponent("aggregationModalDialogModalDialogForm:PhysicalHierarchyAgentList");
		if (hierarchyModalDialogVisible)
			table = (CustomHtmlDataTable) context
					.getViewRoot().findComponent("hierarchyModalDialogModalDialogForm:PhysicalHierarchyAgentList");
		
		table.getChildren().clear();
		physicalHierarchyAgentList = null;
		FacesContext.getCurrentInstance().renderResponse();
		
	
	}
	/**
	 * Clear the located node component
	 * 
	 * @param tree
	 * 		  The tree component to be traversed to locate the node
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
	 * selected Virtual Hierarchy, Aggregation, Agency or ACR tree node
	 * component from the Target Tree component
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String remove() {
		
		virtualHierarchySourceInfo = (VirtualHierarchySourceInfo) getBean("virtualHierarchySourceInfo");
		virtualHierarchySourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		virtualHierarchySourceInfo.setSourceInfoOid(new String[] {((HierarchyNodeData) selectedNode.getData()).getNodeKey()});
		
		if (selectedNode.getParent() != null && selectedNode.getParent().getData() != null)
			virtualHierarchySourceInfo.setSourceInfoTarget(((HierarchyNodeData)selectedNode.getParent().getData()).getNodeKey());
		
		if (((HierarchyNodeData) selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.VIRTUAL_HIERARCHY)) {
			int nodeIndex = -1;
			// Find the Index of the Virtual Hierarchy, to be deleted, in the Virtual Hierarchy List 
			if (virtualHierList != null) {
				for (int i = 0; i < virtualHierList.size(); i++) {
					nodeIndex++;
					if (virtualHierList.get(i).getHierOid().equalsIgnoreCase(getTargetHierarchy())) {
						break;
					}
				}
			}
			// After Finding the Index of the Virtual Hierarchy, removed it from the List
			virtualHierList.remove(nodeIndex);
			setTargetHierarchy(null);
			setTargetTreeRendered(false);
			virtualHierarchySourceInfo.setTransactionMode(VirtualHierarchySourceInfo.DELETE_HIERARCHY);
			
			// Clear any prior updates done within the selected Virtual hierarchy as  
			// the Virtual hierarchy will be deleted on clicking the Submit button
			hierChangesSourceInfoList.clear();
		} else {
			HierarchyHelper.removeChild(selectedNode.getParent(), ((HierarchyNodeData) selectedNode.getData()).getNodeKey());
			virtualHierarchySourceInfo.setTransactionMode(VirtualHierarchySourceInfo.DELETE_NODE);
			
			// If the child node/nodes of the removed node has been updated
			// earlier, remove them from the changes list.
			Iterator<VirtualHierarchySourceInfo> changesIterator = hierChangesSourceInfoList.iterator();
			while (changesIterator.hasNext()) {
				VirtualHierarchySourceInfo sourceInfo = changesIterator.next();
				if (sourceInfo.getSourceInfoTarget() != null && sourceInfo.getSourceInfoTarget().equals(((HierarchyNodeData) selectedNode.getData()).getNodeKey()))
					changesIterator.remove();
			}
			
			// Check if the node to be removed is of type Aggregation. If that Aggregation has been
			// updated earlier, but not been processed yet to the database, then find its index in
			// the List and removed its sourceInfo object from the List which have the Transaction Mode "UPDATE_AGGREGATION"
			// and add new sourceInfo object in the List with the Transaction Mode set to "DELETE_NODE"
			if (((HierarchyNodeData) selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION)) {
				int index = -1;
				boolean isExist = false;
				if (hierChangesSourceInfoList.size() > 0) {
					for (int i = 0; i < hierChangesSourceInfoList.size(); i++) {
						index++;
						VirtualHierarchySourceInfo srcInfo = hierChangesSourceInfoList.get(i);
						if (srcInfo.getSourceInfoOid()[0].trim().equals(virtualHierarchySourceInfo.getSourceInfoOid()[0].trim())) {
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
			hierChangesSourceInfoList.add(virtualHierarchySourceInfo);
			
		} else if (((HierarchyNodeData) selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.ACR)) {
			for (int i = 0; i < hierChangesSourceInfoList.size(); i++) {
				VirtualHierarchySourceInfo sourceInfo = hierChangesSourceInfoList.get(i);
				if (sourceInfo != null && sourceInfo.getSourceInfoOid() != null
						&& sourceInfo.getTransactionMode() == VirtualHierarchySourceInfo.ASSIGN_AGREEMENT) {
					List<String> updatedOids = new ArrayList<String>();
					for (int j = 0; j < sourceInfo.getSourceInfoOid().length; j++) {
						if (!((HierarchyNodeData) selectedNode.getData()).getNodeKey().equals(sourceInfo.getSourceInfoOid()[j])) {
							updatedOids.add(sourceInfo.getSourceInfoOid()[j]);
						}
					} //End For Loop.
					sourceInfo.setSourceInfoOid(updatedOids.toArray(new String[updatedOids.size()]));
				}
			}
		}
		
		setRemoveBtnDisabled(true);
		setNewAggregationBtnDisabled(true);
		//setViewBtnDisabled(true);
		setModifyBtnDisabled(true);
		
		return null;
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button. Submits all the changes
	 * done in the virtual hierarchy(Target Tree)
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
				VirtualHierarchySourceInfo sourceInfo = hierChangesSourceInfoList.get(i);
				if (sourceInfo.getTransactionMode() == VirtualHierarchySourceInfo.ADD_HIERARCHY) {
					try {
						isSuccess = processAddHierarchy(sourceInfo, nodeTempKeyActualKeyMap);
						if (isSuccess) {
							FacesUtils.addInfoMessage(errorUtil.getMessage("hierarchy_added_successfully"));
							transactionMode = VirtualHierarchySourceInfo.ADD_HIERARCHY;
						}
					} catch (WebServiceException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if (sourceInfo.getTransactionMode() == VirtualHierarchySourceInfo.UPDATE_HIERARCHY) {
					try {
						isSuccess = processUpdateAggregation(sourceInfo);
						if (isSuccess) {
							FacesUtils.addInfoMessage(errorUtil.getMessage("hierarchy_updated_successfully"));
							transactionMode = VirtualHierarchySourceInfo.UPDATE_HIERARCHY;
						}
					} catch (WebServiceException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if (sourceInfo.getTransactionMode() == VirtualHierarchySourceInfo.ADD_AGGREGATION) {
					try {
						isSuccess = false;
						if (sourceInfo.getSourceInfoTarget().contains(HierarchyNodeData.NEW_NODE) && nodeTempKeyActualKeyMap.get(sourceInfo.getSourceInfoTarget()) != null) {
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
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if (sourceInfo.getTransactionMode() == VirtualHierarchySourceInfo.UPDATE_AGGREGATION) {
					try {
						isSuccess = processUpdateAggregation(sourceInfo);
						if (isSuccess)
							FacesUtils.addInfoMessage(errorUtil.getMessage("aggregation_updated_successfully"));
					} catch (WebServiceException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if (sourceInfo.getTransactionMode() == VirtualHierarchySourceInfo.DELETE_NODE) {
					try {
						isSuccess = processDelete(sourceInfo);
						if (isSuccess)
							FacesUtils.addInfoMessage(errorUtil.getMessage("deleted_successfully"));
					} catch (WebServiceException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if (sourceInfo.getTransactionMode() == VirtualHierarchySourceInfo.DELETE_HIERARCHY) {
					try {
						isSuccess = processDelete(sourceInfo);
						if (isSuccess){
							FacesUtils.addInfoMessage(errorUtil.getMessage("hier_deleted_successfully"));
							transactionMode = VirtualHierarchySourceInfo.DELETE_HIERARCHY;
						}
					} catch (WebServiceException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if (sourceInfo.getTransactionMode() == VirtualHierarchySourceInfo.ASSIGN_AGREEMENT) {
					// Process to add all the agreements, selected on the Assign Agreement Page.
					if (sourceInfo != null
							&& sourceInfo.getSourceInfoOid() != null
							&& sourceInfo.getSourceInfoOid().length > 0) {
						try {
							isSuccess = false;
							if (sourceInfo.getSourceInfoTarget().contains(HierarchyNodeData.NEW_NODE)) {
								// If the parent of the ACR node is the new node which has just been
								// added in the database, set the actual key of the parent in the target.
								if (nodeTempKeyActualKeyMap != null && nodeTempKeyActualKeyMap.get(sourceInfo.getSourceInfoTarget()) != null) {
									sourceInfo.setSourceInfoTarget(nodeTempKeyActualKeyMap.get(sourceInfo.getSourceInfoTarget()));
									isSuccess = processAddAgreement(sourceInfo);
								}
							} else {
								isSuccess = processAddAgreement(sourceInfo);
							}
							if (isSuccess)
								FacesUtils.addInfoMessage(errorUtil.getMessage("agreement_added_successfully"));
						} catch (WebServiceException e) {
							e.printStackTrace();
							FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
						}
					} // End adding of the agreements.
				}
			}
		}
		
		// Process all the Drag and Drop hierarchy changes
		for (HierarchyChange change : allChanges) {
			String nodeOId = ((HierarchyNodeData) change.getTargetData()).getNodeKey();
			String targetOId = ((HierarchyNodeData) change.getTargetParentData()).getNodeKey();
			try {
				isSuccess = false;
				if (targetOId != null && targetOId.contains(HierarchyNodeData.NEW_NODE)) {
					// If the parent of the node is the new node which has just been
					// added in the database, set the actual key of the parent in the target.
					if (nodeTempKeyActualKeyMap != null && nodeTempKeyActualKeyMap.get(targetOId) != null) {
						targetOId = nodeTempKeyActualKeyMap.get(targetOId);
						isSuccess = processHierarchyChange(nodeOId, targetOId, change.getTypeOfChange(), change.isIncludeSubordinates());
					}
				} else if (targetOId != null) {
					isSuccess = processHierarchyChange(nodeOId, targetOId, change.getTypeOfChange(), change.isIncludeSubordinates());
				}
				
				if (isSuccess)
					FacesUtils.addInfoMessage(errorUtil.getMessage("drag_drop_processed_successfully"));
				
			} catch (WebServiceException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			}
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
	private boolean processAddHierarchy(VirtualHierarchySourceInfo sourceInfo, Map<String, String> nodeTempKeyActualKeyMap) throws WebServiceException {
		
		boolean isSuccess = false;
		VirtualHierarchy physicalHier = (VirtualHierarchy) getBean("virtualHierarchy");
		VirtualHierarchyRequest physicalHierarchyRequest = (VirtualHierarchyRequest) getBean("virtualHierarchyRequest");
		
		physicalHierarchyRequest.setSourceInfo(sourceInfo);
		physicalHierarchyRequest.setTransSubType("addhierarchy");
		physicalHier.setUserAuthRequest(buildUserAuthRequestObjParam());
		physicalHier.setVirtualHierarchyRequest(physicalHierarchyRequest);

		try {
			// Invoke Virtual Hierarchy add hierarchy Web Service
			VirtualHierarchy response = (VirtualHierarchy) getStub().process(physicalHier);
			if (response.getVirtualHierarchyResponse().getVirtHierReturn() != null && response.getVirtualHierarchyResponse().getVirtHierReturn().getVirtHierStatus() != null) {
				if (response.getVirtualHierarchyResponse().getVirtHierReturn().getVirtHierStatus().equalsIgnoreCase("added")) {
					// Set the newly created Virtual hierarchy as the current selected Target hierarchy
					setTargetHierarchy(response.getVirtualHierarchyResponse().getVirtHierReturn().getReturnExpandedHier(0).getHierObj());
					nodeTempKeyActualKeyMap.put(sourceInfo.getSourceInfoOid(0),
							response.getVirtualHierarchyResponse().getVirtHierReturn().getReturnExpandedHier(0).getHierObj());
					isSuccess = true;
				} else if(response.getVirtualHierarchyResponse().getVirtHierReturn().getVirtHierStatus().equalsIgnoreCase("error")){
					FacesUtils.addErrorMessage(response.getVirtualHierarchyResponse().getVirtHierReturn().getError_message());
					setTargetTreeRendered(false);
				}
			}
			else if (response.getVirtualHierarchyResponse().getError_message() != null
					&& !response.getVirtualHierarchyResponse().getError_message().equals("")) {
				FacesUtils.addErrorMessage(response.getVirtualHierarchyResponse().getError_message());
				setTargetTreeRendered(false);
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
	private boolean processAddAggregation(VirtualHierarchySourceInfo sourceInfo, Map<String, String> nodeTempKeyActualKeyMap) throws WebServiceException {
		
		boolean isSuccess = false;
		VirtualHierarchy virtualHier = (VirtualHierarchy) getBean("virtualHierarchy");
		VirtualHierarchyRequest virtualHierarchyRequest = (VirtualHierarchyRequest) getBean("virtualHierarchyRequest");
		virtualHierarchyRequest.setSourceInfo(sourceInfo);
		virtualHierarchyRequest.setTransSubType("addgroup");
		virtualHier.setUserAuthRequest(buildUserAuthRequestObjParam());
		virtualHier.setVirtualHierarchyRequest(virtualHierarchyRequest);

		try {
			// Invoke virtual Hierarchy Add Aggregation Web Service
			VirtualHierarchy response = (VirtualHierarchy) getStub().process(virtualHier);
			if (response.getVirtualHierarchyResponse().getVirtHierReturn() != null && response.getVirtualHierarchyResponse().getVirtHierReturn().getVirtHierStatus() != null) {
				if (response.getVirtualHierarchyResponse().getVirtHierReturn().getVirtHierStatus().equalsIgnoreCase("added")) {
					isSuccess = true;
					if(response.getVirtualHierarchyResponse().getVirtHierReturn().getReturnExpandedHier().length > 0)
						nodeTempKeyActualKeyMap.put(sourceInfo.getSourceInfoOid(0), 
								response.getVirtualHierarchyResponse().getVirtHierReturn().getReturnExpandedHier(0).getExpandedHierObj());
				} else if (response.getVirtualHierarchyResponse().getVirtHierReturn().getVirtHierStatus().equalsIgnoreCase("error")){
					FacesUtils.addErrorMessage(response.getVirtualHierarchyResponse().getVirtHierReturn().getError_message());
				}
			} else if (response.getVirtualHierarchyResponse().getError_message() != null
					&& !response.getVirtualHierarchyResponse().getError_message().equals("")) {
				FacesUtils.addErrorMessage(response.getVirtualHierarchyResponse().getError_message());
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
		return isSuccess;
	}
	
	/**
	 * Update the existing aggregation in the database
	 * 
	 * @return true if transaction processed successfully
	 * @throws WebServiceException
	 */
	private boolean processUpdateAggregation(VirtualHierarchySourceInfo sourceInfo) throws WebServiceException {
		
		boolean isSuccess = false;
		VirtualHierarchy virtualHier = (VirtualHierarchy) getBean("virtualHierarchy");
		VirtualHierarchyRequest virtualHierarchyRequest = (VirtualHierarchyRequest) getBean("virtualHierarchyRequest");
		virtualHierarchyRequest.setSourceInfo(sourceInfo);
		virtualHierarchyRequest.setTransSubType("modifyoffagg");
		virtualHier.setUserAuthRequest(buildUserAuthRequestObjParam());
		virtualHier.setVirtualHierarchyRequest(virtualHierarchyRequest);
		try {
			// Invoke Virtual Modify Aggregation Web Service
			VirtualHierarchy response = (VirtualHierarchy) getStub().process(virtualHier);
			if (response.getVirtualHierarchyResponse().getVirtHierReturn() != null && response.getVirtualHierarchyResponse().getVirtHierReturn().getVirtHierStatus() != null) {
				if (response.getVirtualHierarchyResponse().getVirtHierReturn().getVirtHierStatus().equalsIgnoreCase("updated")) {
					isSuccess = true;
				} else if (response.getVirtualHierarchyResponse().getVirtHierReturn().getVirtHierStatus().equalsIgnoreCase("error")){
					FacesUtils.addErrorMessage(response.getVirtualHierarchyResponse().getVirtHierReturn().getError_message());
				}
			} else if (response.getVirtualHierarchyResponse().getError_message() != null
					&& !response.getVirtualHierarchyResponse().getError_message().equals("")) {
				FacesUtils.addErrorMessage(response.getVirtualHierarchyResponse().getError_message());
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
		return isSuccess;
	}
	
	/**
	 * Add all the agreements, selected on the Assign Agreements Page, to the database
	 * 
	 * @return true if transaction processed successfully
	 * @throws WebServiceException
	 */
	public boolean processAddAgreement(VirtualHierarchySourceInfo sourceInfo) throws WebServiceException {
		
		boolean isSuccess = false;
		VirtualHierarchy virtHier = (VirtualHierarchy) getBean("virtualHierarchy");
		VirtualHierarchyRequest request = (VirtualHierarchyRequest) getBean("virtualHierarchyRequest");
		sourceInfo.setSourceInfoType("tree");
		request.setSourceInfo(sourceInfo);
		request.setTransSubType("add");
		virtHier.setUserAuthRequest(buildUserAuthRequestObjParam());
		virtHier.setVirtualHierarchyRequest(request);
		try {
			// Invoke Virtual Hierarchy add agents Web Service
			VirtualHierarchy response = (VirtualHierarchy) getStub().process(virtHier);
			if (response.getVirtualHierarchyResponse() != null
					&& response.getVirtualHierarchyResponse().getVirtHierReturn() != null) {
				isSuccess = true;
			} else if (response.getVirtualHierarchyResponse().getError_message() != null
					&& !response.getVirtualHierarchyResponse().getError_message().equals("")) {
				FacesUtils.addErrorMessage(response.getVirtualHierarchyResponse().getError_message());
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
	 * @return true if transaction processed successfully
	 * @throws WebServiceException
	 */
	public boolean processDelete(VirtualHierarchySourceInfo sourceInfo) throws WebServiceException{
		
		boolean isSuccess = false;
		VirtualHierarchy request = (VirtualHierarchy) getBean("virtualHierarchy");
		request.setUserAuthRequest(buildUserAuthRequestObjParam());
		VirtualHierarchyRequest virtualHierRequest = (VirtualHierarchyRequest) getBean("virtualHierarchyRequest");
		virtualHierRequest.setTransSubType("delete");
		virtualHierRequest.setSourceInfo(sourceInfo);
		request.setVirtualHierarchyRequest(virtualHierRequest);
		try {
			// Invoke Delete Node Web Service
			VirtualHierarchy response = (VirtualHierarchy) getStub().process(request);
			if (response != null && response.getVirtualHierarchyResponse() != null && response.getVirtualHierarchyResponse()
							.getVirtHierReturn() != null) {
				if (response.getVirtualHierarchyResponse().getVirtHierReturn().getVirtHierStatus() != null
						&& response.getVirtualHierarchyResponse().getVirtHierReturn().getVirtHierStatus().equalsIgnoreCase("deleted")) {
					isSuccess = true;
				} 
			} else if (response.getVirtualHierarchyResponse().getError_message() != null
					&& !response.getVirtualHierarchyResponse().getError_message().equals("")) {
				FacesUtils.addErrorMessage(response.getVirtualHierarchyResponse().getError_message());
			}
		} catch (Exception e) {
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
		}
		return isSuccess;
	}
	
	/**
	 * Invoke the Web Service which will process the hierarchy changes done in the Target Tree
	 * 
	 * @param nodeOId
	 *        The tree node, which is being moved
	 * @param target
	 *        The tree node <em>nodeOId</em> is being copied to.
	 * @param typeOfChange
	 *        Indicate whether the tree node has been moved from source tree to target tree or within the target tree
	 * @param includeSubordinates
	 *        Indicate whether to copy Subordinates as well.
	 *        
	 * @return true if transaction processed successfully
	 * @throws WebServiceException
	 */
	private boolean processHierarchyChange(String nodeOId, String targetOId,
			int typeOfChange, boolean includeSubordinates) throws WebServiceException {
		
		boolean isSuccess = false;
		VirtualHierarchy request = (VirtualHierarchy) getBean("virtualHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		VirtualHierarchyRequest virtualHierRequest = (VirtualHierarchyRequest) getBean("virtualHierarchyRequest");

		VirtualHierarchySourceInfo sourceInfo = (VirtualHierarchySourceInfo) getBean("virtualHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid( new String[] {nodeOId});
		sourceInfo.setSourceInfoTarget(targetOId);
		if(includeSubordinates)
			sourceInfo.setSourceInfoType("tree");
		else
			sourceInfo.setSourceInfoType("node");
		
		if (typeOfChange == HierarchyChange.LEFT_TO_RIGHT) {
			// If a node has been moved from source tree to target tree then
			// invoke the Add Node Web Service
			virtualHierRequest.setTransSubType("add");
			//override the target0Id in case of Add new node
			if (targetOIdsMap.containsKey(targetOId)) {
				sourceInfo.setSourceInfoTarget(targetOIdsMap.get(targetOId));
			}
		} else if (typeOfChange == HierarchyChange.RIGHT_TO_RIGHT) {
			// If a node has been moved within the target tree then invoke the
			// Move Node Web Service
			virtualHierRequest.setTransSubType("move");
		}
		
		virtualHierRequest.setSourceInfo(sourceInfo);
		request.setVirtualHierarchyRequest(virtualHierRequest);
		try {
			// Invoke Hierarchy Change Web Service
			VirtualHierarchy response = (VirtualHierarchy) getStub().process(request);
			if (response != null && response.getVirtualHierarchyResponse() != null
					&& response.getVirtualHierarchyResponse().getVirtHierReturn() != null) {
				isSuccess = true;
				if(response.getVirtualHierarchyResponse().getVirtHierReturn().getReturnExpandedHier().length > 0){
					String newTargetOId = response.getVirtualHierarchyResponse().getVirtHierReturn().getReturnExpandedHier(0).getExpandedHierObj();
					//Add return id for submitted node so that we send that in next add call if this node is parent of any node
					if (!targetOIdsMap.containsKey(nodeOId)) {
						targetOIdsMap.put(nodeOId, newTargetOId);
					}
				}
				
			} else if (response.getVirtualHierarchyResponse().getError_message() != null
					&& !response.getVirtualHierarchyResponse().getError_message().equals("")) {
				FacesUtils.addErrorMessage(response.getVirtualHierarchyResponse().getError_message());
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
		cacheExpandedNodesKeySrc.clear();
		cacheExpandedNodesKeyTarget.clear();
		//clear the map
		targetOIdsMap.clear();
		
		if (transactionMode == VirtualHierarchySourceInfo.ADD_HIERARCHY || transactionMode == VirtualHierarchySourceInfo.UPDATE_HIERARCHY) {
			try {
				// Fetch the list of Virtual hierarchy again, containing the just added new hierarchy
				fetchVirtualHierList();
			} catch (WebServiceException e) {
				e.printStackTrace();
			}
			// After the addition of new Virtual Hierarchy, update the view state.
			// The state is same as it was on changing the Target Hierarchy
			updateViewState(getTargetHierarchy(), false);
			if (transactionMode == VirtualHierarchySourceInfo.UPDATE_HIERARCHY) {
				collapseAllNodes(targetTreeModel);
				collapseAllNodes(srcTreeModel);
			}
		} else if (transactionMode == VirtualHierarchySourceInfo.DELETE_HIERARCHY) {
			// After the deletion of Virtual Hierarchy, update the view state.
			// The state is same as it was on changing the Target Company
			updateViewState(getTargetCompany(), true);
			setNewAggregationBtnDisabled(true);
			//setViewBtnDisabled(true);
			setModifyBtnDisabled(true);
		} else {
			buildSourceTreeRootNode();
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
		ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
		String pageURL = externalContext.getRequestContextPath() + "/"+ page.replace("xhtml", "jsf");
		try {
			externalContext.redirect(pageURL);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Respond to a click on the <em>Assign Agreements</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String assignAgreements() {
		virtualHierarchySourceInfo = (VirtualHierarchySourceInfo) getBean("virtualHierarchySourceInfo");
		virtualHierarchySourceInfo.setSourceInfoHierarchy(sourceHierarchy);
		virtualHierarchySourceInfo.setSourceInfoCompany(getTargetCompany());
		HierarchyNodeData data = (HierarchyNodeData) selectedNode.getData();
		virtualHierarchySourceInfo.setSourceInfoTarget(data.getNodeKey());
		virtualHierarchySourceInfo.setSourceInfoTargetHier(targetHierarchy);
		virtualHierarchySourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		setPageStateInSession();
		return "VIRTHIERASSIGNAGREEMENTS";
	}
	
	/**
	 * Setting the current Page State to the Session before navigation to Assign
	 * Agreement Page, so that the saved state could be restored later, on
	 * coming back from Assign Agreement Page.
	 */
	private void setPageStateInSession() {
		Map<String, Object> pageState = new HashMap<String, Object>();
		pageState.put("srcTreemodel", getSrcTreeModel());
		pageState.put("targetTreemodel", getTargetTreeModel());
		pageState.put("targetState", getTargetTreeState());
		pageState.put("srcCompany", getSourceCompany());
		pageState.put("srcHier", getSourceHierarchy());
		pageState.put("hierarchyChanges", hierChangesSourceInfoList);
		FacesUtils.setSessionAttribute("PageState", pageState);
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
	 * Respond to a click on the <em>Add Hierarchy</em> button.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	public String newHierarchy() {
		//setViewMode("false");
		setHierarchyLabel("Add Hierarchy");
		setDisabledID(false);
		setDisabledName(false);
		hierarchyModalDialogVisible = true;
		virtualHierarchySourceInfo = (VirtualHierarchySourceInfo) getBean("virtualHierarchySourceInfo");
		virtualHierarchySourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		virtualHierarchySourceInfo.setSourceInfoCompany(getTargetCompany());
		return null;
	}
	
	/**
	 * Respond to a click on the <em>Add Aggregation</em> button.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	public String newAggregation() {
		//setViewMode("false");
		setAggregationLabel("Add Aggregation");
		setDisabledID(false);
		setDisabledName(false);
		aggregationModalDialogVisible = true;
		targetHierarchyName = ((HierarchyNodeData) selectedNode.getData()).getNodeLabel();
		virtualHierarchySourceInfo = (VirtualHierarchySourceInfo) getBean("virtualHierarchySourceInfo");
		virtualHierarchySourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		virtualHierarchySourceInfo.setSourceInfoCompany(getTargetCompany());
		virtualHierarchySourceInfo.setSourceInfoTarget(((HierarchyNodeData) selectedNode.getData()).getNodeKey());
		physicalHierarchyAgentList = null;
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
		
		if (((HierarchyNodeData) selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.VIRTUAL_HIERARCHY)) {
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
		
		if (((HierarchyNodeData) selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.VIRTUAL_HIERARCHY)) {
			initializeHierarchyModalDialog();
			setHierarchyLabel("View/Modify Hierarchy");
		} else if (((HierarchyNodeData) selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION)) {
			setAggregationLabel("View/Modify Aggregation");
			initializeAggregationModalDialog();
		}
		return null;
	}
	
	/**
	 * Initialize the Hierarchy modal dialog.
	 */
	private void initializeHierarchyModalDialog() {
		
		virtualHierarchySourceInfo = (VirtualHierarchySourceInfo) getBean("virtualHierarchySourceInfo");
		virtualHierarchySourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		virtualHierarchySourceInfo.setSourceInfoCompany(targetCompany);
		virtualHierarchySourceInfo.setSourceInfoOid(new String[] {((HierarchyNodeData) selectedNode.getData()).getNodeKey()});
		
		if(((HierarchyNodeData) selectedNode.getData()).getNodeLabel() != null && ((HierarchyNodeData) selectedNode.getData()).getNodeLabel().contains(":")){
			int index = ((HierarchyNodeData) selectedNode.getData()).getNodeLabel().indexOf(":");
			String hierarchyID = ((HierarchyNodeData) selectedNode.getData()).getNodeLabel().substring(0, index);
			String hierarchyName = ((HierarchyNodeData) selectedNode.getData()).getNodeLabel()
					.substring(index + 1, ((HierarchyNodeData) selectedNode.getData()).getNodeLabel().length());

			virtualHierarchySourceInfo.setSourceInfoID(hierarchyID.trim().toUpperCase());
			virtualHierarchySourceInfo.setSourceInfoName(hierarchyName.trim().toUpperCase());
		}
		virtualHierarchySourceInfo.setSourceInfoAssignment(((HierarchyNodeData) selectedNode.getData()).getAssignmentName());
		virtualHierarchySourceInfo.setSourceInfoResponsible(((HierarchyNodeData) selectedNode.getData()).getAssignmentObj());
		hierarchyModalDialogVisible = true;
	}
	
	/**
	 * Initialize the Aggregation Details modal dialog data
	 */
	private void initializeAggregationModalDialog() {
		
		virtualHierarchySourceInfo = (VirtualHierarchySourceInfo) getBean("virtualHierarchySourceInfo");
		virtualHierarchySourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		virtualHierarchySourceInfo.setSourceInfoCompany(targetCompany);
		virtualHierarchySourceInfo.setSourceInfoOid(new String[] {((HierarchyNodeData) selectedNode.getData()).getNodeKey()});
		
		if(((HierarchyNodeData) selectedNode.getData()).getNodeLabel() != null && ((HierarchyNodeData) selectedNode.getData()).getNodeLabel().contains(":")){
			int index = ((HierarchyNodeData) selectedNode.getData()).getNodeLabel().indexOf(":");
			String aggregationID = ((HierarchyNodeData) selectedNode.getData()).getNodeLabel().substring(0, index);
			String aggregationName = ((HierarchyNodeData) selectedNode.getData()).getNodeLabel()
					.substring(index + 1, ((HierarchyNodeData) selectedNode.getData()).getNodeLabel().length());

			virtualHierarchySourceInfo.setSourceInfoID(aggregationID.trim().toUpperCase());
			virtualHierarchySourceInfo.setSourceInfoName(aggregationName.trim().toUpperCase());
		}
		virtualHierarchySourceInfo.setSourceInfoAssignment(((HierarchyNodeData) selectedNode.getData()).getAssignmentName());
		virtualHierarchySourceInfo.setSourceInfoResponsible(((HierarchyNodeData) selectedNode.getData()).getAssignmentObj());
		setTargetHierarchyName(((HierarchyNodeData)selectedNode.getParent().getData()).getNodeLabel());
		aggregationModalDialogVisible = true;
	}

	/**
	 * Respond to click on the OK button in the modal dialog.
	 * 
	 * @return String String constant used for JSF navigation.
	 * @throws BusinessObjectException
	 * @throws WebServiceException
	 */
	public void submitModalDialog() throws BusinessObjectException,
			WebServiceException {
		if (hierarchyModalDialogVisible) {
			hierarchyModalDialogVisible = false;
			if(disabledID && !disabledName)
				updateHierarchy();
			else if(!disabledID && !disabledName)
				addHierarchy();
		} else if (aggregationModalDialogVisible) {
			aggregationModalDialogVisible = false;
			if (disabledID && !disabledName)
				updateAggregation();
			else if (!disabledID && !disabledName)
				addAggregation();
		} 
	}
	
	/**
	 * Respond to click on the OK button in the New Hierarchy modal dialog.
	 * 
	 * @throws WebServiceException
	 */
	private void addHierarchy() {
		
		// Add the new Virtual hierarchy in the Target Tree
		TreeNode root = new DefaultTreeNode();
		String nodeLable = virtualHierarchySourceInfo.getSourceInfoID() + " : " + virtualHierarchySourceInfo.getSourceInfoName();
		HierarchyNodeData virtHierNodeData = new HierarchyNodeData(
				buildTemporaryKey(), nodeLable.toUpperCase(), HierarchyNodeData.VIRTUAL_HIERARCHY,
				virtualHierarchySourceInfo.getSourceInfoResponsible(),
				virtualHierarchySourceInfo.getSourceInfoAssignment());
		
		new DefaultTreeNode(HierarchyNodeData.VIRTUAL_HIERARCHY, virtHierNodeData, root);
		// To Indicate new hierarchy has been added to the tree, but not to the database
		virtHierNodeData.setDroppedOrAdded(true);
		setTargetTreeModel(root);
		setTargetTreeRendered(true);
		
		virtualHierarchySourceInfo.setSourceInfoID(virtualHierarchySourceInfo.getSourceInfoID().toUpperCase());
		virtualHierarchySourceInfo.setSourceInfoName(virtualHierarchySourceInfo.getSourceInfoName().toUpperCase());
		virtualHierarchySourceInfo.setSourceInfoOid(new String[] {virtHierNodeData.getNodeKey()});
		virtualHierarchySourceInfo.setTransactionMode(VirtualHierarchySourceInfo.ADD_HIERARCHY);
		// Put the Virtual Hierarchy source info object in the list, so that this source info object
		// can be processed later, on clicking the Submit button
		hierChangesSourceInfoList.add(virtualHierarchySourceInfo);
		
	}
	
	/**
	 * Respond to click on the OK button in the Hierarchy modal dialog.
	 * 
	 * @throws WebServiceException
	 */
	private void updateHierarchy() {
		
		// Set the updated values to the Selected Aggregation Node
		String nodeLable = virtualHierarchySourceInfo.getSourceInfoID()+" : "+virtualHierarchySourceInfo.getSourceInfoName();
		((HierarchyNodeData) selectedNode.getData()).setNodeLabel(nodeLable.toUpperCase());
		((HierarchyNodeData) selectedNode.getData()).setAssignmentName(virtualHierarchySourceInfo.getSourceInfoAssignment());
		((HierarchyNodeData) selectedNode.getData()).setAssignmentObj(virtualHierarchySourceInfo.getSourceInfoResponsible());
		
		virtualHierarchySourceInfo.setSourceInfoName(virtualHierarchySourceInfo.getSourceInfoName().toUpperCase());
		virtualHierarchySourceInfo.setTransactionMode(VirtualHierarchySourceInfo.UPDATE_HIERARCHY);
		
		// First check whether the selected hierarchy has been updated earlier as well.
		// If yes, then remove the earlier one and put the latest updated hierarchy data in the list
		int index = -1;
		boolean isExist = false;
		if (hierChangesSourceInfoList.size() > 0) {
			for (int i = 0; i < hierChangesSourceInfoList.size(); i++) {
				index++;
				VirtualHierarchySourceInfo sourceInfo = hierChangesSourceInfoList.get(i);
				if (sourceInfo.getSourceInfoOid()[0].trim().equals(virtualHierarchySourceInfo.getSourceInfoOid()[0].trim())) {
					if (sourceInfo.getTransactionMode() == VirtualHierarchySourceInfo.ADD_HIERARCHY) {
						virtualHierarchySourceInfo.setSourceInfoTarget(sourceInfo.getSourceInfoTarget());
						virtualHierarchySourceInfo.setTransactionMode(VirtualHierarchySourceInfo.ADD_HIERARCHY);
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
			hierChangesSourceInfoList.add(index, virtualHierarchySourceInfo);
		} else
			hierChangesSourceInfoList.add(virtualHierarchySourceInfo);
		
		virtualHierarchySourceInfo = null;
	}
	
	/**
	 * Respond to click on the OK button in the Aggregation modal dialog.
	 * 
	 * @throws WebServiceException
	 */
	private void addAggregation() {
		
		String nodeLable = virtualHierarchySourceInfo.getSourceInfoID() + " : " + virtualHierarchySourceInfo.getSourceInfoName();
		HierarchyNodeData aggNodeData = new HierarchyNodeData(
				buildTemporaryKey(), nodeLable.toUpperCase(), HierarchyNodeData.AGGREGATION,
				virtualHierarchySourceInfo.getSourceInfoResponsible(),
				virtualHierarchySourceInfo.getSourceInfoAssignment());
		
		// Add the new Aggregation as the child of the Selected node in the Target Tree
		new DefaultTreeNode(HierarchyNodeData.AGGREGATION, aggNodeData, selectedNode);
		// To indicate graphically the New Aggregation record has been added
		aggNodeData.setDroppedOrAdded(true);
		
		virtualHierarchySourceInfo.setSourceInfoID(virtualHierarchySourceInfo.getSourceInfoID().toUpperCase());
		virtualHierarchySourceInfo.setSourceInfoName(virtualHierarchySourceInfo.getSourceInfoName().toUpperCase());
		virtualHierarchySourceInfo.setSourceInfoOid(new String[] {aggNodeData.getNodeKey()});
		virtualHierarchySourceInfo.setTransactionMode(VirtualHierarchySourceInfo.ADD_AGGREGATION);
		// Put the LOB source info object in the list, so that this source info object
		// can be processed later, on clicking the Submit button
		hierChangesSourceInfoList.add(virtualHierarchySourceInfo);
		virtualHierarchySourceInfo = null;
	}
	
	/**
	 * Respond to click on the OK button in the Aggregation modal dialog.
	 * 
	 * @throws WebServiceException
	 */
	private void updateAggregation() {
		
		// Set the updated values to the Selected Aggregation Node
		String nodeLable = virtualHierarchySourceInfo.getSourceInfoID()+" : "+virtualHierarchySourceInfo.getSourceInfoName();
		((HierarchyNodeData) selectedNode.getData()).setNodeLabel(nodeLable.toUpperCase());
		((HierarchyNodeData) selectedNode.getData()).setAssignmentName(
				virtualHierarchySourceInfo.getSourceInfoAssignment());
		((HierarchyNodeData) selectedNode.getData()).setAssignmentObj(
				virtualHierarchySourceInfo.getSourceInfoResponsible());
		
		virtualHierarchySourceInfo.setSourceInfoName(virtualHierarchySourceInfo.getSourceInfoName().toUpperCase());
		virtualHierarchySourceInfo.setTransactionMode(VirtualHierarchySourceInfo.UPDATE_AGGREGATION);
		
		// First check whether the selected aggregation has been updated earlier as well.
		// If yes, then remove the earlier one and put the latest updated aggregation data in the list
		int index = -1;
		boolean isExist = false;
		if (hierChangesSourceInfoList.size() > 0) {
			for (int i = 0; i < hierChangesSourceInfoList.size(); i++) {
				index++;
				VirtualHierarchySourceInfo sourceInfo = hierChangesSourceInfoList.get(i);
				if (sourceInfo.getSourceInfoOid()[0].trim().equals(virtualHierarchySourceInfo.getSourceInfoOid()[0].trim())) {
					if (sourceInfo.getTransactionMode() == VirtualHierarchySourceInfo.ADD_AGGREGATION) {
						virtualHierarchySourceInfo.setSourceInfoTarget(sourceInfo.getSourceInfoTarget());
						virtualHierarchySourceInfo.setTransactionMode(VirtualHierarchySourceInfo.ADD_AGGREGATION);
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
			hierChangesSourceInfoList.add(index, virtualHierarchySourceInfo);
		} else
			hierChangesSourceInfoList.add(virtualHierarchySourceInfo);
		
		virtualHierarchySourceInfo = null;
	}
	
	/**
	 * Respond to user clicking on the Cancel button in 
	 * a modal dialog.
	 * 
	 * @return String 
	 *          String constant used for JSF navigation.
	 */
	public String cancelModalDialog() {
		physicalHierarchyAgentList = null;
		
		if (hierarchyModalDialogVisible) {
			hierarchyModalDialogVisible = false;
			virtualHierarchySourceInfo = null;
		} else if (aggregationModalDialogVisible) {
			aggregationModalDialogVisible = false;
			virtualHierarchySourceInfo = null;
		}
		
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
	 * @return the targetHierarchyName
	 */
	public String getTargetHierarchyName() {
		return targetHierarchyName;
	}

	/**
	 * @param targetHierarchyName the targetHierarchyName to set
	 */
	public void setTargetHierarchyName(String targetHierarchyName) {
		this.targetHierarchyName = targetHierarchyName;
	}
	
	/**
	 * Selected rows for physicalHierarchyAgentList table.
	 */
	private String physicalHierarchyAgentListSelectedRows = "";

	/**
	 * Returns the string of selected rows ID's for the
	 * physicalHierarchyAgentList table. If more than one row is selected they
	 * are comma separated.
	 * 
	 * @return the string of selected rows.
	 */
	public String getPhysicalHierarchyAgentListSelectedRows() {
		return physicalHierarchyAgentListSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void physicalHierarchyAgentListClearSelectedRows(ActionEvent e) {
		// physicalHierarchyACRSearchResultSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the physicalHierarchyAgentList table. 
	 * @param value the new selected rows.
	 */
	public void setPhysicalHierarchyAgentListSelectedRows(String value) {
		physicalHierarchyAgentListSelectedRows = value;
	}

	/**
	 * Get the selected object from table physicalHierarchyAgentList.
	 * 
	 * @return the selected object from table PhysicalHierarchyAgentSearchResult.
	 */
	protected PhysicalHierarchyAgentSearchResult getPhysicalHierarchyAgentListSelectedObject() {
		String rowIndex = parseSelectedTableRowIds(getPhysicalHierarchyAgentListSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;

		return (PhysicalHierarchyAgentSearchResult) physicalHierarchyAgentListTableModel
				.get(new Integer(rowIndex).intValue());
	}

	private int physicalHierarchyAgentListDataScrollerPage = 1;
    
	public int getPhysicalHierarchyAgentListDataScrollerPage() {
		return physicalHierarchyAgentListDataScrollerPage;
	}

	public void setPhysicalHierarchyAgentListDataScrollerPage(int page) {
		this.physicalHierarchyAgentListDataScrollerPage = page;
	}
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
	public void physicalHierarchyAgentListDataClearSelectedPage() {
		physicalHierarchyAgentListDataScrollerPage = 1;
	}
    
    /**
     *	Set the PhysicalHierarchyACRSearchResultDataScroller to the last page.
     */
	public void setPhysicalHierarchyAgentListDataScrollerToLastPage() {
		getPhysicalHierarchyAgentListTableComponent().gotoLastPage();
	}
	
	/**
	 * Sorter for physicalHierarchyACRSearchResult table.
	 */
	protected SortHelper physicalHierarchyAgentListSorter = new SortHelper();

    /**
	 * @return the SortHelper object for the PhysicalHierarchyACRSearchResult table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPhysicalHierarchyAgentListSorter() {
		return physicalHierarchyAgentListSorter;
	}
	
   /**
	 * Data model for physicalHierarchyACRSearchResult table.
	 */
	protected List physicalHierarchyAgentListTableModel = null;

    /**
	 * @return the data model for the physicalHierarchyACRSearchResult table.
	 */
	public List getPhysicalHierarchyAgentListTableModel() {
		// Build a new list so sorting doesn't affect business object.
		physicalHierarchyAgentListTableModel = new ArrayList();
		List valuesBO = getPhysicalHierarchyAgentList();
		if (valuesBO != null) {
			for (int i = 0; i < valuesBO.size(); i++) {
				physicalHierarchyAgentListTableModel.add(valuesBO.get(i));
			}
			// Sort list
			physicalHierarchyACRSearchResultSorter.sort(physicalHierarchyACRSearchResultTableModel);
		}
		return physicalHierarchyAgentListTableModel;
	}
	
	/**
	 * Returns the JSF UI component for the PhysicalHierarchyAgentList table.
	 * 
	 * @return the JSF UI component for the PhysicalHierarchyAgentList table.
	 */
	public CustomHtmlDataTable getPhysicalHierarchyAgentListTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PhysicalHierarchyAgentList");
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void physicalHierarchyAgentListSelectedRowChanged(
			ValueChangeEvent event) {
		
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getPhysicalHierarchyAgentListSelectedObject() != null) {
			PhysicalHierarchyAgentSearchResult acrRecord= getPhysicalHierarchyAgentListSelectedObject();
			virtualHierarchySourceInfo.setSourceInfoAssignment(acrRecord.getAgentID());
		}
		if (event.getNewValue() == "") {
			setPhysicalHierarchyACRSearchResultSelectedRows(String.valueOf(event.getOldValue()));
		}
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Respond to a click on the <em>Locate Agent List</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */

	public String locateAgentList() {
		if (virtualHierarchySourceInfo.getSourceInfoAssignment() != null
				&& !virtualHierarchySourceInfo.getSourceInfoAssignment().trim().equals("")) {
			locateAgentList = true;
			agentListTableRendered = true;
			physicalHierarchyAgentList = null;
			// Reset the data scroller to the 1st page.
			setPhysicalHierarchyAgentListDataScrollerPage(1);
			try {
				locateAgentData(virtualHierarchySourceInfo.getSourceInfoAssignment());
			} catch (WebServiceException e) {
				e.printStackTrace();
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
	public String getPhysicalHierarchyAgentListColumnClasses() {
		StringBuilder buf = new StringBuilder();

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
	 * 
	 * @param event
	 * @throws BusinessException
	 */
	public void onincludeSubordinates(ValueChangeEvent event) throws BusinessException{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		FacesContext.getCurrentInstance().renderResponse();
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
	
	public boolean isCmdAssignAgreementsAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "assignAgreements");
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
