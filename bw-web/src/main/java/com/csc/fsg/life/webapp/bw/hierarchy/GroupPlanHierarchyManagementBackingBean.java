package com.csc.fsg.life.webapp.bw.hierarchy;

import java.io.IOException;
import java.text.ParseException;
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
import jakarta.faces.component.UIInput;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ActionEvent;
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
import com.csc.fsg.life.bw.hierarchy.bo.GroupPlanHierarchy;
import com.csc.fsg.life.bw.hierarchy.bo.GroupPlanHierarchyCompanyHier;
import com.csc.fsg.life.bw.hierarchy.bo.GroupPlanHierarchyRequest;
import com.csc.fsg.life.bw.hierarchy.bo.GroupPlanHierarchyReturn;
import com.csc.fsg.life.bw.hierarchy.bo.GroupPlanHierarchyReturnHierarchy;
import com.csc.fsg.life.bw.hierarchy.bo.GroupPlanHierarchyReturnSearchGroup;
import com.csc.fsg.life.bw.hierarchy.bo.GroupPlanHierarchySourceInfo;
import com.csc.fsg.life.bw.hierarchy.bo.GroupPlanHierarchySourceInfoCoverage;
import com.csc.fsg.life.bw.hierarchy.bo.SearchHierarchyLevel;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.security.authorization.permissions.PermissionsList;
import com.csc.fsg.life.security.authorization.resourceidentity.ButtonAclIdentity;
import com.csc.fsg.life.webapp.bw.common.BWBaseBackingBean;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.component.menu.BWMenuItem;
import com.csc.fsg.life.webapp.component.menu.MenuItem;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.SortHelper;

/* Modifications: T0180, PPLUS-634, ENH1220P, T0247 */
/**
 * Basic backing bean for the GroupPlanHierarchyManagement event.
 *
 * @author hbhakuni
 */
public class GroupPlanHierarchyManagementBackingBean extends BWBaseBackingBean
		implements LifeInitBean {
	
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "GroupPlanHierarchyManagement";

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
	private String groupId;
	private String groupName;
	private String effDate;
	private String initialPremiumDate;
	private String undAcceptanceDate;
	private String locateHier;
	private String locGroup;

	private TreeNode srcTreeModel = null;
	private TreeNode targetTreeModel = null;
	private TreeNode selectedNode;

	private boolean sourceCompanyDisabled = true;
	private boolean sourceHierarchyDisabled = true;
	private boolean targetHierarchyDisabled = true;
	private boolean srcTreeRendered;
	private boolean targetTreeRendered;
	private boolean groupTableRendered;
	private boolean clearBtnRendered;
	
	private boolean viewBtnDisabled = true;
	private boolean newHierBtnDisabled = true;
	private boolean newAggregationBtnDisabled = true;
	private boolean modifyBtnDisabled = true;
	private boolean removeBtnDisabled = true;
	private boolean aggregationDialogVisible = false;
	private boolean hierarchyDialogVisible = false;
	private boolean groupPlanDialogVisible = false;
	private String undoBtnDisabled = "true";
	private String submitBtnDisabled = "true";
	
	/** List supporting table for object PhysicalHierarchyACRSearchResult. */
	protected List groupPlanHierarchySearchResult;
	
	private GroupPlanHierarchyCompanyHier[] companyHierList;
	private List<GroupPlanHierarchyReturnHierarchy> grpPlanHierList;
	private Collection<TreeNode> checkedPlanCodesNodes = null;
	private List<GroupPlanHierarchySourceInfo> hierChangesSourceInfoList = new ArrayList<GroupPlanHierarchySourceInfo>();
	private Set<String> cacheExpandedNodesKey = new HashSet<String>();
	
	private boolean disabledID;
	private boolean disabledName;
	private String hierarchyLabel;
	private String aggregationLabel;
	//private String viewMode;
	
	/**
	 * Constructor
	 */
	public GroupPlanHierarchyManagementBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.hierarchy.GroupPlanHierarchyManagement");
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
		
		fetchGroupPlanHierInitialData();
		// Set the Current Date as the Effective Date.
		setEffectiveDate(new Date());
		setLocateHier("D");
		setInitialized(true);
	}

	/**
	 * Returns the EffectiveDate presentation only field.
	 * 
	 * @return the EffectiveDate presentation only field.
	 */
	public Date getEffectiveDate() {
		return effectiveDate;
	}
		
	/**
	 * Sets the EffectiveDate presentation only field.
	 * 
	 * @param value the new value for the EffectiveDate presentation only field.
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
	 * @param value the new value for the SourceCompany presentation only field.
	 */
	public void setSourceCompany(String value) {
		sourceCompany = value;
	}

	/**
	 * Returns the TargetCompany presentation only field.
	 * 
	 * @return the TargetCompany presentation only field.
	 */
	public String getTargetCompany() {
		return targetCompany;
	}
		
	/**
	 * Sets the TargetCompany presentation only field.
	 * 
	 * @param value the new value for the TargetCompany presentation only field.
	 */
	public void setTargetCompany(String value) {
		targetCompany = value;
	}

	/**
	 * Returns the SourceHierarchy presentation only field.
	 * 
	 * @return the SourceHierarchy presentation only field.
	 */
	public String getSourceHierarchy() {
		return sourceHierarchy;
	}
		
	/**
	 * Sets the SourceHierarchy presentation only field.
	 * 
	 * @param value the new value for the SourceHierarchy presentation only field.
	 */
	public void setSourceHierarchy(String value) {
		sourceHierarchy = value;
	}

	/**
	 * Returns the TargetHierarchy presentation only field.
	 * 
	 * @return the TargetHierarchy presentation only field.
	 */
	public String getTargetHierarchy() {
		return targetHierarchy;
	}
		
	/**
	 * Sets the TargetHierarchy presentation only field.
	 * 
	 * @param value the new value for the TargetHierarchy presentation only field.
	 */
	public void setTargetHierarchy(String value) {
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
	 * @return the groupId
	 */
	public String getGroupId() {
		return groupId;
	}

	/**
	 * @param groupId the groupId to set
	 */
	public void setGroupId(String groupId) {
		this.groupId = groupId;
	}

	/**
	 * @return the groupName
	 */
	public String getGroupName() {
		return groupName;
	}

	/**
	 * @param groupName the groupName to set
	 */
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	/**
	 * @return the effDate
	 */
	public String getEffDate() {
		return effDate;
	}

	/**
	 * @param effDate the effDate to set
	 */
	public void setEffDate(String effDate) {
		this.effDate = effDate;
	}

	/**
	 * @return the initialPremiumDate
	 */
	public String getInitialPremiumDate() {
		return initialPremiumDate;
	}

	/**
	 * @param initialPremiumDate the initialPremiumDate to set
	 */
	public void setInitialPremiumDate(String initialPremiumDate) {
		this.initialPremiumDate = initialPremiumDate;
	}

	/**
	 * @return the undAcceptanceDate
	 */
	public String getUndAcceptanceDate() {
		return undAcceptanceDate;
	}

	/**
	 * @param undAcceptanceDate the undAcceptanceDate to set
	 */
	public void setUndAcceptanceDate(String undAcceptanceDate) {
		this.undAcceptanceDate = undAcceptanceDate;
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
	 * @return the locGroup
	 */
	public String getLocGroup() {
		return locGroup;
	}

	/**
	 * @param locGroup the locGroup to set
	 */
	public void setLocGroup(String locGroup) {
		this.locGroup = locGroup;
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
	 * @return the groupTableRendered
	 */
	public boolean isGroupTableRendered() {
		return groupTableRendered;
	}

	/**
	 * @param groupTableRendered the groupTableRendered to set
	 */
	public void setGroupTableRendered(boolean groupTableRendered) {
		this.groupTableRendered = groupTableRendered;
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
	 * @return the aggregationDialogVisible
	 */
	public boolean isAggregationDialogVisible() {
		return aggregationDialogVisible;
	}

	/**
	 * @param aggregationDialogVisible the aggregationDialogVisible to set
	 */
	public void setAggregationDialogVisible(
			boolean aggregationDialogVisible) {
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
	 * @return the groupPlanDialogVisible
	 */
	public boolean isGroupPlanDialogVisible() {
		return groupPlanDialogVisible;
	}

	/**
	 * @param groupPlanDialogVisible the groupPlanDialogVisible to set
	 */
	public void setGroupPlanDialogVisible(boolean groupPlanDialogVisible) {
		this.groupPlanDialogVisible = groupPlanDialogVisible;
	}
	
	/**
	 * @return A flag indicating whether the node selector (i.e. checkboxes) in
	 *         any node of the source tree has been checked.
	 */
	public boolean isAtLeastOneSourceTreeCheckboxChecked() {
		return checkedPlanCodesNodes != null && checkedPlanCodesNodes.size() > 0;
	}
	
	/**
	 * @return the list of GroupPlanHierarchySearchResult objects. 
	 */
	public List getGroupPlanHierarchySearchResult() {
		return groupPlanHierarchySearchResult;
	}
	
	 /**
	 * @return the companyHierList
	 */
	public GroupPlanHierarchyCompanyHier[] getCompanyHierList() {
		return companyHierList;
	}

	/**
	 * @param companyHierList the companyHierList to set
	 */
	public void setCompanyHierList(GroupPlanHierarchyCompanyHier[] companyHierList) {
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
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getGroupPlanHierarchySearchResultColumnClasses() {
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

	/**
	 * Selected rows for groupPlanHierarchySearchResult table.
	 */
	private String groupPlanHierarchySearchResultSelectedRows="";

	/**
	 * Returns the string of selected rows ID's for the
	 * GroupPlanHierarchySearchResult table. If more than one row is selected
	 * they are comma separated.
	 * 
	 * @return the string of selected rows.
	 */
	public String getGroupPlanHierarchySearchResultSelectedRows() {
		return groupPlanHierarchySearchResultSelectedRows;
	}

	/**
	 * Clears all select rows.
	 * 
	 * @param e
	 *            The even that triggered the clear.
	 */
	public void groupPlanHierarchySearchResultClearSelectedRows(ActionEvent e) {
	}

	/**
	 * Sets the selected rows for the GroupPlanHierarchySearchResult table.
	 * 
	 * @param value
	 *            the new selected rows.
	 */
	public void setGroupPlanHierarchySearchResultSelectedRows(String value) {
		groupPlanHierarchySearchResultSelectedRows = value;
	}

	/**
	 * Get the selected object from table groupPlanHierarchySearchResult.
	 * 
	 * @return the selected object from table groupPlanHierarchySearchResult.
	 */
	protected GroupPlanHierarchyReturnSearchGroup getGroupPlanHierarchySearchResultSelectedObject() {
		String rowIndex = parseSelectedTableRowIds(getGroupPlanHierarchySearchResultSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (GroupPlanHierarchyReturnSearchGroup)groupPlanHierarchySearchResultTableModel.get(new Integer(rowIndex).intValue());
	}

	private int groupPlanHierarchySearchResultDataScrollerPage = 1;
    
	public int getGroupPlanHierarchySearchResultDataScrollerPage() {
		return groupPlanHierarchySearchResultDataScrollerPage;
	}

	public void setGroupPlanHierarchySearchResultDataScrollerPage(int page) {
		this.groupPlanHierarchySearchResultDataScrollerPage = page;
	}
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
	public void groupPlanHierarchySearchResultDataClearSelectedPage() {
    	groupPlanHierarchySearchResultDataScrollerPage = 1;
    }
    
    /**
     *	Set the PhysicalHierarchyACRSearchResultDataScroller to the last page.
     */
	public void setGroupPlanHierarchySearchResultDataScrollerToLastPage() {		
		getGroupPlanHierarchySearchResultTableComponent().gotoLastPage();
    }
	
	/**
	 * Sorter for groupPlanHierarchySearchResult table.
	 */
	protected SortHelper groupPlanHierarchySearchResultSorter = new SortHelper();

    /**
	 * @return the SortHelper object for the GroupPlanHierarchySearchResult table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getGroupPlanHierarchySearchResultSorter() {
		return groupPlanHierarchySearchResultSorter;
	}
	
   /**
	 * Data model for groupPlanHierarchySearchResult table.
	 */
	protected List groupPlanHierarchySearchResultTableModel = null;

    /**
	 * @return the data model for the physicalHierarchyACRSearchResult table.
	 */
	public List getGroupPlanHierarchySearchResultTableModel() {	
		List valuesBO = getGroupPlanHierarchySearchResult();

		// Build a new list so sorting doesn't affect business object.
		groupPlanHierarchySearchResultTableModel = new ArrayList();
		for (int i = 0; i < valuesBO.size(); i++) {
			groupPlanHierarchySearchResultTableModel.add(valuesBO.get(i));
		}
		// Sort list
		groupPlanHierarchySearchResultSorter.sort(groupPlanHierarchySearchResultTableModel);
		return groupPlanHierarchySearchResultTableModel;
	}
	
	/**
	 * Returns the JSF UI component for the GroupPlanHierarchySearchResult
	 * table.
	 * 
	 * @return the JSF UI component for the GroupPlanHierarchySearchResult
	 *         table.
	 */
	public CustomHtmlDataTable getGroupPlanHierarchySearchResultTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:GroupPlanHierarchySearchResult");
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
	 * Build list of choices for targetHierarchy.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getTargetHierarchyOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// Add blank value
		selectItemsList.add(new SelectItem("", ""));
		// Add the value "New Coverage Hierarchy", if user wants to add New Coverage Hierarchy
		//selectItemsList.add(new SelectItem("NCH", "New Coverage Hierarchy"));
		
		if (grpPlanHierList != null  && grpPlanHierList.size() > 0) {
			// create a JSF select item for each value
			for (int i = 0; i < grpPlanHierList.size(); i++) {
				selectItemsList.add(new SelectItem(grpPlanHierList.get(i).getHierObj(), grpPlanHierList.get(i).getHierName()));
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
					fetchGroupPlanHierList();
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
			} else{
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
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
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
	 * Build list of radio button choices for locate.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLocateHierOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("D","Descriptions"));
		selectItemsList.add(new SelectItem("H","Hierarchy"));
		return selectItemsList;
	}
	
	/**
	 * Respond to a click on the <em>Locate</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String locate() {
		
		if (groupPlanHierarchySearchResult != null && groupPlanHierarchySearchResult.size() > 0)
			groupPlanHierarchySearchResult = null;
		
		if (!validateLocate()) {
			return null;
		}
		try {
			// Clear the previously located node, if any.
			clearLocatedNode(srcTreeModel);
			clearLocatedNode(targetTreeModel);
			setGroupPlanHierarchySearchResultSelectedRows("");
			fetchGroupPlansByGroupId();
		} catch (WebServiceException e) {
			e.printStackTrace();
		}
		
		if (groupPlanHierarchySearchResult == null || groupPlanHierarchySearchResult.size() == 0) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_group_record"));
			setGroupTableRendered(false);
			setClearBtnRendered(false);
		} else {
			setGroupTableRendered(true);
			setClearBtnRendered(true);
		}
		return null;
	}
	
	/**
	 * Validate locate functionality 
	 * 
	 * @return boolean to indicate whether validation is successful or not
	 */
	private boolean validateLocate() {

		if (getLocGroup() == null || getLocGroup().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_locate_group"));
		}
		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
	}
	
	/**
	 * Locate the selected Group Plan in the Source Tree (Group Plan Descriptions).
	 */
	private void locateGroupInSourceTree(String groupOid) {
		
		Set<String> nodeKeySet = new HashSet<String>();
		nodeKeySet.add(groupOid);
		boolean isFound = locateNode(srcTreeModel, groupOid, nodeKeySet);
		nodeKeySet = null;
		if (!isFound)
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_group_record"));
	}
	
	/**
	 * Locate the selected Group Plan in the Target Tree (Group Plan Hierarchy).
	 */
	private void locateGroupInTargetTree(String groupOid) {
		try {
			SearchHierarchyLevel[] nodePath = fetchNodePath(groupOid);
			if (nodePath != null) {
				Set<String> nodeKeySet = new HashSet<String>();
				for (int i = 0; i < nodePath.length; i++) {
					nodeKeySet.add(nodePath[i].getSearchHierObj());
				}
				boolean isFound = locateNode(targetTreeModel, groupOid, buildSubTree(nodePath));
				nodeKeySet = null;
				if (!isFound)
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_group_record"));
			}
		} catch (WebServiceException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Fetch all the the Group Plans with the same Group ID.
	 * 
	 * @throws WebServiceException
	 */
	private void fetchGroupPlansByGroupId() throws WebServiceException {

		GroupPlanHierarchy request = (GroupPlanHierarchy) getBean("groupPlanHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		GroupPlanHierarchyRequest grpPlanHierRequest = (GroupPlanHierarchyRequest) getBean("groupPlanHierarchyRequest");
		GroupPlanHierarchySourceInfo sourceInfo = (GroupPlanHierarchySourceInfo) getBean("groupPlanHierarchySourceInfo");
		
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setTransactionModeStr("0");
		if (getLocateHier() != null && getLocateHier().equalsIgnoreCase("D"))
			grpPlanHierRequest.setTransType("hierdescription");
		else 
			grpPlanHierRequest.setTransType("hiergroup");
		
		grpPlanHierRequest.setTransSubType("search");
		sourceInfo.setSourceInfoHierarchy(getTargetHierarchy());
		sourceInfo.setSourceInfoID(getLocGroup().toUpperCase());
		grpPlanHierRequest.setSourceInfo(sourceInfo);
		request.setGroupPlanHierarchyRequest(grpPlanHierRequest);
		try {
			// Invoke Search Group Web Service
			GroupPlanHierarchy response = (GroupPlanHierarchy) getStub().process(request);
			
			if (response != null && response.getGroupPlanHierarchyResponse() != null
					&& response.getGroupPlanHierarchyResponse().getSearchResult() != null)
				groupPlanHierarchySearchResult = Arrays.asList(response.getGroupPlanHierarchyResponse().getSearchResult());
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 * Fetch all the nodes, in the Group Plan Hierarchy, which lie in the path
	 * of the group node.
	 * 
	 * @param groupOid
	 *            Oid of the Group Plan to be located
	 * @throws WebServiceException
	 */
	private SearchHierarchyLevel[] fetchNodePath(String groupOid) throws WebServiceException {

		GroupPlanHierarchy request = (GroupPlanHierarchy) getBean("groupPlanHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		GroupPlanHierarchyRequest grpPlanHierRequest = (GroupPlanHierarchyRequest) getBean("groupPlanHierarchyRequest");
		GroupPlanHierarchySourceInfo sourceInfo = (GroupPlanHierarchySourceInfo) getBean("groupPlanHierarchySourceInfo");
		
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setTransactionModeStr("0");
		grpPlanHierRequest.setTransType("100");
		grpPlanHierRequest.setTransSubType("searchpath");
		sourceInfo.setSourceInfoHierarchy(getTargetHierarchy());
		sourceInfo.setSourceInfoChild(groupOid);
		grpPlanHierRequest.setSourceInfo(sourceInfo);
		request.setGroupPlanHierarchyRequest(grpPlanHierRequest);
		try {
			// Invoke Search Node Path Web Service
			GroupPlanHierarchy response = (GroupPlanHierarchy) getStub().process(request);
			if (response != null && response.getGroupPlanHierarchyResponse() != null) {
				if (response.getGroupPlanHierarchyResponse().getReturnSearchPath() == null) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_located_record"));
					return null;
				} else {
					return response.getGroupPlanHierarchyResponse().getReturnSearchPath();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
		return null;
	}
	
	/**
	 * Build Sub Tree based on the search path of the node to be located.
	 */
	private Set<String> buildSubTree(SearchHierarchyLevel[] searchHierLevel) {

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
				childNode.setParent(parentNode);
			}
			// Remove Dummy Child from the parent node,if it exists
			HierarchyHelper.removeChild(parentNode, HierarchyNodeData.DUMMY_CHILD_NODE_KEY);
		}
		root = nodeList.get(0);
		// Append the created sub tree to the existing Tree.
		if (getLocateHier() != null && getLocateHier().equalsIgnoreCase("H")) {
			appendSubTree(targetTreeModel, targetTreeModel, root);
		} else if(getLocateHier() != null && getLocateHier().equalsIgnoreCase("D")){
			appendSubTree(srcTreeModel, srcTreeModel, root);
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
						// If the walked node is in the path of
						// located node, expand the walked node.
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
			if (getLocateHier() != null && getLocateHier().equalsIgnoreCase("D"))
				disableButtons();
			else
				enableDisableButtons((HierarchyNodeData) selectedNode.getData());
			return true;
		} 
		else
			return false;
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void groupPlanHierarchySearchResultSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if (getGroupPlanHierarchySearchResultSelectedObject() != null) {
			if (selectedNode != null) {
				selectedNode.setSelected(false);
				((HierarchyNodeData)selectedNode.getData()).setLocated(false);
				selectedNode = null;
			}
			GroupPlanHierarchyReturnSearchGroup grpPlan = getGroupPlanHierarchySearchResultSelectedObject();
			if (getLocateHier() != null && getLocateHier().equalsIgnoreCase("D")) {
				locateGroupInSourceTree(grpPlan.getGroupOid());
			} else {
				locateGroupInTargetTree(grpPlan.getGroupOid());
			}
		}
		
		if (event.getNewValue() == "") {
			setGroupPlanHierarchySearchResultSelectedRows(String.valueOf(event.getOldValue()));
		}
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, null);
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
	 * Respond to a click on the <em>Clear</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String clear() {
		if (getLocateHier() != null && getLocateHier().equalsIgnoreCase("H")){
			setNewAggregationBtnDisabled(true);
			setViewBtnDisabled(true);
			setRemoveBtnDisabled(true);
			clearLocatedNode(targetTreeModel);
		} else
			clearLocatedNode(srcTreeModel);
		
		setLocGroup("");
		setLocateHier("D");
		setGroupTableRendered(false);
		setClearBtnRendered(false);
		setGroupPlanHierarchySearchResultSelectedRows("");
		
		return null;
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
	 * Fetch the GroupPlan Hierarchy Initial Data
	 * 
	 * @throws WebServiceException
	 */
	private void fetchGroupPlanHierInitialData() throws WebServiceException {

		GroupPlanHierarchy request = (GroupPlanHierarchy) getBean("groupPlanHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		GroupPlanHierarchySourceInfo sourceInfo = (GroupPlanHierarchySourceInfo) getBean("groupPlanHierarchySourceInfo");

		GroupPlanHierarchyRequest groupPlanHierRequest = (GroupPlanHierarchyRequest) getBean("groupPlanHierarchyRequest");
		groupPlanHierRequest.setSourceInfo(sourceInfo);
		groupPlanHierRequest.setTransSubType("initial");
		request.setGroupPlanHierarchyRequest(groupPlanHierRequest);
		try {
			// Invoke GroupPlan Hierarchy Initial Web Service
			GroupPlanHierarchy response = (GroupPlanHierarchy) getStub().process(request);
			if (response != null && response.getGroupPlanHierarchyResponse() != null) {
				companyHierList = response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getCompanyHierList();
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 * Fetch the Group Plan Hierarchy List based on the selected target company
	 * 
	 * @throws WebServiceException
	 */
	private void fetchGroupPlanHierList() throws WebServiceException {

		GroupPlanHierarchy request = (GroupPlanHierarchy) getBean("groupPlanHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		GroupPlanHierarchySourceInfo sourceInfo = (GroupPlanHierarchySourceInfo) getBean("groupPlanHierarchySourceInfo");
		GroupPlanHierarchyRequest groupPlanHierRequest = (GroupPlanHierarchyRequest) getBean("groupPlanHierarchyRequest");
		
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid(getTargetCompany());
		
		groupPlanHierRequest.setSourceInfo(sourceInfo);
		groupPlanHierRequest.setTransSubType("gethierarchy");
		request.setGroupPlanHierarchyRequest(groupPlanHierRequest);
		try {
			// Invoke Group Plan Hierarchy Get Hierarchy Web Service
			GroupPlanHierarchy response = (GroupPlanHierarchy) getStub().process(request);
			grpPlanHierList = null;
			if (response != null && response.getGroupPlanHierarchyResponse() != null
					&& response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn() != null
					&& response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getReturnHierList() != null) {
				grpPlanHierList = new ArrayList(Arrays.asList(response.getGroupPlanHierarchyResponse()
						.getGroupPlanHierReturn().getReturnHierList()));
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 * Build Target Tree (GroupPlan Hierarchy) Root Node
	 */
	private void buildTargetTreeRootNode() {
		
		String selectedGroupPlanHier = null;
		String effectiveDateStr = null;
		if (grpPlanHierList != null) {
			for (int i = 0; i < grpPlanHierList.size(); i++) {
				if (grpPlanHierList.get(i).getHierObj().equalsIgnoreCase(getTargetHierarchy())) {
					selectedGroupPlanHier = grpPlanHierList.get(i).getHierName();
					effectiveDateStr = grpPlanHierList.get(i).getEffectiveDateStr();
				}
			}
		}
		DefaultTreeNode root = new DefaultTreeNode();

		// Set the Root Group Plan Hierarchy node
		HierarchyNodeData rootData = new HierarchyNodeData(getTargetHierarchy(), selectedGroupPlanHier,
				HierarchyNodeData.GROUP_PLAN_HIERARCHY);
		DefaultTreeNode groupPlanHierNode = new DefaultTreeNode(HierarchyNodeData.GROUP_PLAN_HIERARCHY, rootData, root);
		rootData.setEffectiveDateStr(effectiveDateStr);
		// If the node has children, then add the dummy child to indicate that it is not the leaf node.
		// The children of the node will be retrieved later on during the expansion of this node.
		HierarchyHelper.addDummyChildNode(groupPlanHierNode);
		rootData.setHasChildren(true);
		setTargetTreeModel(root);
		// If we rebuild the Target tree,then all the nodes of new tree should be collapsed
		collapseAllNodes(targetTreeModel);
	}
	
	/**
	 * Build Source Tree as a list of all the available Group Plan Codes.
	 */
	private void buildSourceTree() {
		GroupPlanHierarchyReturn groupPlanHierReturn = fetchAvailableGroupPlans(null, "1");
		if (groupPlanHierReturn != null) {
			DefaultTreeNode root = new DefaultTreeNode();

			HierarchyNodeData rootData = new HierarchyNodeData(
					groupPlanHierReturn.getParent(),
					groupPlanHierReturn.getParentDisplay(), HierarchyNodeData.GROUP_PLAN_DESC_HIERARCHY);
			DefaultTreeNode grpPlanDescNode = new DefaultTreeNode(HierarchyNodeData.GROUP_PLAN_DESC_HIERARCHY, rootData, root);
			addGroupPlanNodesInSourceTree(grpPlanDescNode, groupPlanHierReturn,
					((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount());
			setSrcTreeModel(root);
			if (srcTreeModel != null) {
				// If we rebuild the Source tree,then all the nodes of new tree should be collapsed
				collapseAllNodes(srcTreeModel);
			}
		}
	}
	
	/**
	 * Add the fetched group plan codes in the source hierarchy.
	 * 
	 * @param parentNode
	 *            node in which the child nodes needs to be added as its
	 *            subordinates.
	 * @param groupPlanHierReturn
	 *            contains an array having the list of all the Group Plan Codes.
	 * @param lastNodeIndex
	 *            Maximum Index of the node which could be fetched.
	 */
	private void addGroupPlanNodesInSourceTree(TreeNode parentNode, GroupPlanHierarchyReturn groupPlanHierReturn, String lastNodeIndex) {
		if (groupPlanHierReturn != null && groupPlanHierReturn.getReturnHierList() != null) {
			for (int i = 0; i < groupPlanHierReturn.getReturnHierList().length; i++) {
				HierarchyNodeData data = new HierarchyNodeData(
						groupPlanHierReturn.getReturnHierList()[i].getHierObj(),
						groupPlanHierReturn.getReturnHierList()[i].getHierName(),
						HierarchyNodeData.GROUP_PLAN);
				
				new DefaultTreeNode(HierarchyNodeData.GROUP_PLAN, data, parentNode);
				
				if (groupPlanHierReturn.getReturnHierList()[i].getRowGraphic().equalsIgnoreCase("idi_greenpea")){
					data.setPlanCodeInSelectedHier(true);
				} else if (groupPlanHierReturn.getReturnHierList()[i].getRowGraphic().equalsIgnoreCase("idi_yellowpea")){
					data.setPlanCodeInAnyHier(true);
				}
			} // End For loop.
			
			if (groupPlanHierReturn.getMoreIndicator() != null && groupPlanHierReturn.getMoreIndicator().equalsIgnoreCase("yes")) {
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
	 * Fetch all the Available Group Plans.
	 * 
	 * @param parentNode
	 *            node in which child nodes needs to be appended as its
	 *            subordinates
	 * @param firstNodeIndex
	 *            Index of the first node from which the next set of child nodes
	 *            need to be fetched.
	 * 
	 * @return GroupPlanHierarchyReturn contains an array which have the list of
	 *         all the group Plans.
	 */
	private GroupPlanHierarchyReturn fetchAvailableGroupPlans(TreeNode parentNode, String firstNodeIndex) {

		GroupPlanHierarchy request = (GroupPlanHierarchy) getBean("groupPlanHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		GroupPlanHierarchySourceInfo sourceInfo = (GroupPlanHierarchySourceInfo) getBean("groupPlanHierarchySourceInfo");
		GroupPlanHierarchyRequest groupPlanHierRequest = (GroupPlanHierarchyRequest) getBean("groupPlanHierarchyRequest");
		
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
		
		groupPlanHierRequest.setSourceInfo(sourceInfo);
		groupPlanHierRequest.setTransSubType("getavailable");
		request.setGroupPlanHierarchyRequest(groupPlanHierRequest);
		try {
			// Invoke Group Plan Hierarchy Get Hierarchy Web Service
			GroupPlanHierarchy response = (GroupPlanHierarchy) getStub().process(request);
			if (response != null && response.getGroupPlanHierarchyResponse() != null) {
				if (parentNode != null) {
					addGroupPlanNodesInSourceTree(parentNode, response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn(), 
							Long.valueOf(lastRowIndex).toString());
					return null;
				}
				return response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn();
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
			if (!data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.GROUP_PLAN_DESC_HIERARCHY)) {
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
	 * Respond to user selecting a node.<br>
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
		enableDisableButtons((HierarchyNodeData) selectedNode.getData());
	  }
	}
	
	/**
	 * To Enable or Disable buttons on the node selection
	 * 
	 * @param HierarchyNodeData
	 *        Data corresponding to the selected Node
	 */
	private void enableDisableButtons(HierarchyNodeData data) {

		// First check if the node is either dropped or added in the Target
		// Hierarchy and node is not of type "GRPPLANHIER" or "AGGREGATION ",
		// then all the buttons, in the Right of the Target Hierarchy, should be
		// disabled.
		if (data.isDroppedOrAdded() && !(data.getNodeFace().equalsIgnoreCase(
						HierarchyNodeData.GROUP_PLAN_HIERARCHY) || data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION))) {
			disableButtons();
		} else if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.GROUP_PLAN_HIERARCHY)) {
			setViewBtnDisabled(false);
			setNewAggregationBtnDisabled(false);
			setModifyBtnDisabled(false);
			setRemoveBtnDisabled(false);
			setNodeType("Group Plan Hierarchy");
		} else if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION)) {
			setViewBtnDisabled(false);
			setNewAggregationBtnDisabled(false);
			setModifyBtnDisabled(false);
			setRemoveBtnDisabled(false);
			setNodeType("Aggregation");
		} else if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.GROUP_PLAN)) {
			setViewBtnDisabled(false);
			setNewAggregationBtnDisabled(true);
			setModifyBtnDisabled(false);
			setRemoveBtnDisabled(false);
			setNodeType("grp");
		} else if (data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.MORE_ROWS_IND)) {
			setViewBtnDisabled(true);
			setNewAggregationBtnDisabled(true);
			setModifyBtnDisabled(true);
			setRemoveBtnDisabled(true);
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
				&& parentData.getNodeFace().equalsIgnoreCase(HierarchyNodeData.GROUP_PLAN_DESC_HIERARCHY))
			fetchAvailableGroupPlans(parentNode, nextNodeIndex);
		else
			fetchChildNodes(parentNode, nextNodeIndex);
	}
	
	/**
	 * Disable all the buttons placed in the right of the Target Tree
	 */
	private void disableButtons() {
		setViewBtnDisabled(true);
		setNewAggregationBtnDisabled(true);
		setModifyBtnDisabled(true);
		setRemoveBtnDisabled(true);
	}
	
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
	 * @return GroupPlanHierarchyReturn contains an array which have the list of
	 *         all the Plan Codes
	 */
	private GroupPlanHierarchyReturn fetchChildNodes(TreeNode parentNode, String firstNodeIndex){
		
		GroupPlanHierarchy request = (GroupPlanHierarchy) getBean("groupPlanHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		GroupPlanHierarchySourceInfo sourceInfo = (GroupPlanHierarchySourceInfo) getBean("groupPlanHierarchySourceInfo");

		GroupPlanHierarchyRequest groupPlanHierRequest = (GroupPlanHierarchyRequest) getBean("groupPlanHierarchyRequest");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid(((HierarchyNodeData)parentNode.getData()).getNodeKey());
		
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		long lastRowIndex = Long.valueOf(firstNodeIndex) + Long.valueOf(maxRecordCount) - 1;
		
		sourceInfo.setSourceInfoFirst(firstNodeIndex);
		sourceInfo.setSourceInfoLast(Long.valueOf(lastRowIndex).toString());
		
		groupPlanHierRequest.setSourceInfo(sourceInfo);
		groupPlanHierRequest.setTransSubType("expandhierarchy");
		request.setGroupPlanHierarchyRequest(groupPlanHierRequest);
		try {
			// Invoke Expand Hierarchy Web Service which returns the child node/nodes
			GroupPlanHierarchy response = (GroupPlanHierarchy) getStub().process(request);
			if (response != null && response.getGroupPlanHierarchyResponse() != null) {
				addChildNodes(parentNode, response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn(), Long.valueOf(lastRowIndex).toString());
				return response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn();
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
	 * 		  node in which child nodes needs to be appended as its subordinates
	 * @param GroupPlanHierarchyReturn
	 * 		  contains an array which have the list of all child nodes to be appended
	 * @param lastNodeIndex
	 * 		  Maximum Index of the node which could be fetched.
	 */
	private void addChildNodes(TreeNode parentNode, GroupPlanHierarchyReturn groupPlanHierReturn, String lastNodeIndex) {
		
		// First remove the dummy child which was added during building of the nodes
		HierarchyHelper.removeChild(parentNode, HierarchyNodeData.DUMMY_CHILD_NODE_KEY);

		if (groupPlanHierReturn != null && groupPlanHierReturn.getReturnHierList() != null) {
			for (int i = 0; i < groupPlanHierReturn.getReturnHierList().length; i++) {

				HierarchyNodeData data = new HierarchyNodeData(
						groupPlanHierReturn.getReturnHierList()[i].getHierObj(),
						groupPlanHierReturn.getReturnHierList()[i].getHierName(),
						groupPlanHierReturn.getReturnHierList()[i].getHierType().toUpperCase());
				
				DefaultTreeNode child = new DefaultTreeNode(groupPlanHierReturn.getReturnHierList()[i].getHierType().toUpperCase(), data, parentNode);
				data.setEffectiveDateStr(groupPlanHierReturn.getReturnHierList()[i].getEffectiveDateStr());
				if (groupPlanHierReturn.getReturnHierList()[i].getHierExpand().equalsIgnoreCase("yes")) {
					// If the node has children, then add the dummy child to indicate that it is not the leaf node.
					// The children of the node will be retrieved later on during the expansion of this node.
					HierarchyHelper.addDummyChildNode(child);
					data.setHasChildren(true);
				}
			} // End For loop.
			
			if (groupPlanHierReturn.getMoreIndicator() != null && groupPlanHierReturn.getMoreIndicator().equalsIgnoreCase("yes")) {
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
	public String copyCheckboxes()
	{
		checkedPlanCodesNodes = new ArrayList<TreeNode>();
		addCheckedNodes(srcTreeModel);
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
			if (HierarchyNodeData.GROUP_PLAN_HIERARCHY.equals(selectedNode.getType())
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
			item.setOncomplete("onLoadMain();");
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
		return null;
	}
	
	/**
	 * Uncheck all checkboxes in the hierarchy tree reflecting this object.
	 */
	public void clearCheckboxes()
	{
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
	 * Respond to a click on the <em>Remove</em> button. Delete the selected
	 * node from the Target Tree Selected node could be GroupPlan Hierarchy,
	 * Aggregation, or Plan Code
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String remove() {
		
		GroupPlanHierarchySourceInfo sourceInfo = (GroupPlanHierarchySourceInfo) getBean("groupPlanHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid(((HierarchyNodeData) selectedNode.getData()).getNodeKey());
		if (selectedNode.getParent() != null && selectedNode.getParent().getData() != null)
			sourceInfo.setSourceInfoTarget(((HierarchyNodeData)selectedNode.getParent().getData()).getNodeKey());
		
		if (((HierarchyNodeData) selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.GROUP_PLAN_HIERARCHY)) {
			int nodeIndex = -1;
			// Find the Index of the Group Plan Hierarchy, to be deleted, in the Group Plan Hierarchy List 
			if (grpPlanHierList != null) {
				for (int i = 0; i < grpPlanHierList.size(); i++) {
					nodeIndex++;
					if (grpPlanHierList.get(i).getHierObj().equalsIgnoreCase(getTargetHierarchy())) {
						break;
					}
				}
			}
			// // After Finding the Index of the Group Plan Hierarchy, removed it from the List
			grpPlanHierList.remove(nodeIndex);
			setTargetHierarchy(null);
			setTargetTreeRendered(false);
			// Clear any prior updates done within the selected Group Plan hierarchy as 
			// the Group Plan hierarchy will be deleted on clicking the Submit button
			hierChangesSourceInfoList.clear();
			sourceInfo.setTransactionMode(GroupPlanHierarchySourceInfo.DELETE_HIERARCHY);
		} else {
			HierarchyHelper.removeChild(selectedNode.getParent(), ((HierarchyNodeData) selectedNode.getData()).getNodeKey());
			sourceInfo.setTransactionMode(GroupPlanHierarchySourceInfo.DELETE_NODE);
			
			// If the child node/nodes of the removed node has been updated
			// earlier, remove them from the changes list.
			Iterator<GroupPlanHierarchySourceInfo> changesIterator = hierChangesSourceInfoList.iterator();
			while (changesIterator.hasNext()) {
				GroupPlanHierarchySourceInfo srcInfo = changesIterator.next();
				if (srcInfo.getSourceInfoTarget() != null && srcInfo.getSourceInfoTarget().equals(((HierarchyNodeData) selectedNode.getData()).getNodeKey()))
					changesIterator.remove();
			}
			
			// Check if the node to be removed is of type Aggregation. If that Aggregation has been
			// updated earlier, but not been processed yet to the database, then find its index in
			// the List and removed its sourceInfo object from the List, which have the Transaction Mode "UPDATE_AGGREGATION"
			// and add new sourceInfo object in the List with the Transaction Mode set to "DELETE_NODE"
			if (((HierarchyNodeData) selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION)) {
				int index = -1;
				boolean isExist = false;
				if (hierChangesSourceInfoList.size() > 0) {
					for (int i = 0; i < hierChangesSourceInfoList.size(); i++) {
						index++;
						GroupPlanHierarchySourceInfo srcInfo = hierChangesSourceInfoList.get(i);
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
		
		if (!((HierarchyNodeData) selectedNode.getData()).isDroppedOrAdded()) {
			// If the selected node (hierarchy/aggregation), to be removed, is not the newly
			// added node in the page and its information exists in the database, then only
			// add its information in the list.
			hierChangesSourceInfoList.add(sourceInfo);
		}
		
		setRemoveBtnDisabled(true);
		setNewAggregationBtnDisabled(true);
		setModifyBtnDisabled(true);
		
		return null;
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * Submits all the changes done in the Group Plan hierarchy (Target Tree)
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
				GroupPlanHierarchySourceInfo sourceInfo = hierChangesSourceInfoList.get(i);
				if (sourceInfo.getTransactionMode() == GroupPlanHierarchySourceInfo.ADD_HIERARCHY) {
					transactionMode = GroupPlanHierarchySourceInfo.ADD_HIERARCHY;
					try {
						isSuccess = processAddHierarchy(sourceInfo, nodeTempKeyActualKeyMap);
						if (isSuccess) {
							FacesUtils.addInfoMessage(errorUtil.getMessage("hier_added_successfully"));
						}
					} catch (WebServiceException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if (sourceInfo.getTransactionMode() == GroupPlanHierarchySourceInfo.UPDATE_HIERARCHY) {
					transactionMode = GroupPlanHierarchySourceInfo.UPDATE_HIERARCHY;
					try {
						isSuccess = processUpdate(sourceInfo);
						if (isSuccess)
							FacesUtils.addInfoMessage(errorUtil.getMessage("hierarchy_updated_successfully"));
					} catch (WebServiceException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if (sourceInfo.getTransactionMode() == GroupPlanHierarchySourceInfo.ADD_AGGREGATION) {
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
				} else if(sourceInfo.getTransactionMode() == GroupPlanHierarchySourceInfo.UPDATE_AGGREGATION) {
					try {
						isSuccess = processUpdate(sourceInfo);
						if (isSuccess)
							FacesUtils.addInfoMessage(errorUtil.getMessage("aggregation_updated_successfully"));
					} catch (WebServiceException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if(sourceInfo.getTransactionMode() == GroupPlanHierarchySourceInfo.DELETE_NODE) {
					try {
						isSuccess = processDelete(sourceInfo);
						if (isSuccess)
							FacesUtils.addInfoMessage(errorUtil.getMessage("deleted_successfully"));
					} catch (WebServiceException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
					}
				} else if(sourceInfo.getTransactionMode() == GroupPlanHierarchySourceInfo.DELETE_HIERARCHY) {
					transactionMode = GroupPlanHierarchySourceInfo.DELETE_HIERARCHY;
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
	private boolean processAddHierarchy(GroupPlanHierarchySourceInfo sourceInfo, Map<String, String> nodeTempKeyActualKeyMap) throws WebServiceException {
		
		boolean isSuccess = false;
		GroupPlanHierarchy request = (GroupPlanHierarchy) getBean("groupPlanHierarchy");
		GroupPlanHierarchyRequest groupPlanHierRequest = (GroupPlanHierarchyRequest) getBean("groupPlanHierarchyRequest");
		
		groupPlanHierRequest.setSourceInfo(sourceInfo);
		groupPlanHierRequest.setTransSubType("addhierarchy");
		request.setUserAuthRequest(buildUserAuthRequestObjParam());
		request.setGroupPlanHierarchyRequest(groupPlanHierRequest);

		try {
			// Invoke Group Plan Hierarchy Add hierarchy Web Service
			GroupPlanHierarchy response = (GroupPlanHierarchy) getStub().process(request);
			if (response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn()!= null && response.getGroupPlanHierarchyResponse()
							.getGroupPlanHierReturn().getGroupPlanHierStatus() != null) {
				if (response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getGroupPlanHierStatus().equalsIgnoreCase("added")) {
					// Set the newly created Group Plan hierarchy as the current
					// selected Target hierarchy.
					setTargetHierarchy(response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getReturnExpandedHier().getExpandedHierObj());
					nodeTempKeyActualKeyMap.put(sourceInfo.getSourceInfoOid(),
							response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getReturnExpandedHier().getExpandedHierObj());
					isSuccess = true;
				} else if (response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getGroupPlanHierStatus()
						.equalsIgnoreCase("error")) {
					FacesUtils.addErrorMessage(response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getError_message());
				}
			} else if (response.getGroupPlanHierarchyResponse().getError_message() != null
					&& !response.getGroupPlanHierarchyResponse().getError_message().equals("")) {
				FacesUtils.addErrorMessage(response.getGroupPlanHierarchyResponse().getError_message());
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
	private boolean processAddAggregation(GroupPlanHierarchySourceInfo sourceInfo, Map<String, String> nodeTempKeyActualKeyMap)
			throws WebServiceException {
		
		boolean isSuccess = false;
		GroupPlanHierarchy request = (GroupPlanHierarchy) getBean("groupPlanHierarchy");
		GroupPlanHierarchyRequest groupPlanHierRequest = (GroupPlanHierarchyRequest) getBean("groupPlanHierarchyRequest");
		groupPlanHierRequest.setSourceInfo(sourceInfo);
		groupPlanHierRequest.setTransSubType("addgroup");
		request.setUserAuthRequest(buildUserAuthRequestObjParam());
		request.setGroupPlanHierarchyRequest(groupPlanHierRequest);

		try {
			// Invoke Group Plan Hierarchy Add Aggregation Web Service
			GroupPlanHierarchy response = (GroupPlanHierarchy) getStub().process(
					request);
			if (response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn() != null) {
				if (response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getGroupPlanHierStatus().equalsIgnoreCase("added")) {
					isSuccess = true;
					if (response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getReturnExpandedHier() != null)
						nodeTempKeyActualKeyMap.put(sourceInfo.getSourceInfoOid(), 
								response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getReturnExpandedHier().getExpandedHierObj());
				} else if (response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getGroupPlanHierStatus().equalsIgnoreCase("error")) {
					FacesUtils.addErrorMessage(response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getError_message());
				}
			} else if (response.getGroupPlanHierarchyResponse().getError_message() != null
					&& !response.getGroupPlanHierarchyResponse().getError_message().equals("")) {
				FacesUtils.addErrorMessage(response.getGroupPlanHierarchyResponse().getError_message());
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
	private boolean processUpdate(GroupPlanHierarchySourceInfo sourceInfo) throws WebServiceException {
		
		boolean isSuccess = false;
		GroupPlanHierarchy request = (GroupPlanHierarchy) getBean("groupPlanHierarchy");
		GroupPlanHierarchyRequest groupPlanHierRequest = (GroupPlanHierarchyRequest) getBean("groupPlanHierarchyRequest");
		
		groupPlanHierRequest.setTransSubType("updategroup");
		sourceInfo.setSourceInfoID(null);
		groupPlanHierRequest.setSourceInfo(sourceInfo);
		request.setUserAuthRequest(buildUserAuthRequestObjParam());
		request.setGroupPlanHierarchyRequest(groupPlanHierRequest);
		try {
			// Invoke Group Plan Modify Aggregation Web Service
			GroupPlanHierarchy response = (GroupPlanHierarchy) getStub().process(request);
			if (response.getGroupPlanHierarchyResponse()!= null && response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn() != null) {
				if (response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getGroupPlanHierStatus().equals("updated")) {
					isSuccess = true;
				} else if (response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getGroupPlanHierStatus().equals("error")) {
					FacesUtils.addErrorMessage(response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getError_message());
				}
			} else if (response.getGroupPlanHierarchyResponse().getError_message() != null
					&& !response.getGroupPlanHierarchyResponse().getError_message().equals("")) {
				FacesUtils.addErrorMessage(response.getGroupPlanHierarchyResponse().getError_message());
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
	public boolean processDelete(GroupPlanHierarchySourceInfo sourceInfo) throws WebServiceException{
		
		boolean isSuccess = false;

		GroupPlanHierarchy request = (GroupPlanHierarchy) getBean("groupPlanHierarchy");
		request.setUserAuthRequest(buildUserAuthRequestObjParam());
		GroupPlanHierarchyRequest groupPlanHierRequest = (GroupPlanHierarchyRequest) getBean("groupPlanHierarchyRequest");
		groupPlanHierRequest.setTransSubType("delete");

		groupPlanHierRequest.setSourceInfo(sourceInfo);
		request.setGroupPlanHierarchyRequest(groupPlanHierRequest);
		try {
			// Invoke Delete Web Service
			GroupPlanHierarchy response = (GroupPlanHierarchy) getStub().process(request);
			if (response != null && response.getGroupPlanHierarchyResponse() != null 
					&& response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn() != null) {
				if (response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getGroupPlanHierStatus() != null
						&& response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getGroupPlanHierStatus().equalsIgnoreCase("deleted")) {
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

		GroupPlanHierarchy request = (GroupPlanHierarchy) getBean("groupPlanHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		GroupPlanHierarchyRequest groupPlanHierRequest = (GroupPlanHierarchyRequest) getBean("groupPlanHierarchyRequest");
		GroupPlanHierarchySourceInfo sourceInfo = (GroupPlanHierarchySourceInfo) getBean("groupPlanHierarchySourceInfo");

		List<GroupPlanHierarchySourceInfoCoverage> covPlanCodeList = new ArrayList<GroupPlanHierarchySourceInfoCoverage>();
		for (HierarchyChange hierChange : allChanges) {
			String targetOId = null;
			if (hierChange.getMultipleTreeNodes() != null) {
				for (TreeNode node : hierChange.getMultipleTreeNodes()) {
					GroupPlanHierarchySourceInfoCoverage sourceInfoCov = (GroupPlanHierarchySourceInfoCoverage) getBean("groupPlanHierarchySourceInfoCoverage");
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
				GroupPlanHierarchySourceInfoCoverage sourceInfoCov = (GroupPlanHierarchySourceInfoCoverage) getBean("groupPlanHierarchySourceInfoCoverage");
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
		
		// If there are no group plan codes, then return.
		if (covPlanCodeList.size() == 0)
			return false;
		
		sourceInfo.setSourceInfoCvrg((GroupPlanHierarchySourceInfoCoverage[]) covPlanCodeList
						.toArray(new GroupPlanHierarchySourceInfoCoverage[covPlanCodeList.size()]));
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));

		groupPlanHierRequest.setSourceInfo(sourceInfo);
		groupPlanHierRequest.setTransSubType("additem");
		request.setGroupPlanHierarchyRequest(groupPlanHierRequest);
		try {
			// Invoke Hierarchy Change Web Service
			GroupPlanHierarchy response = (GroupPlanHierarchy) getStub().process(request);
			if (response != null && response.getGroupPlanHierarchyResponse() != null
					&& response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn() != null) {
				if (response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getErrors() != null) {
					for (int i = 0; i < response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getErrors().length; i++) {
						FacesUtils.addErrorMessage(response.getGroupPlanHierarchyResponse().getGroupPlanHierReturn().getErrors()[i].getError());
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
		
		if (transactionMode == GroupPlanHierarchySourceInfo.ADD_HIERARCHY || transactionMode == GroupPlanHierarchySourceInfo.UPDATE_HIERARCHY) {
			try {
				// Fetch the list of Group Plan hierarchies again, containing the just added new hierarchy
				fetchGroupPlanHierList();
			} catch (WebServiceException e) {
				e.printStackTrace();
			}
			// After the addition of new Group Plan Hierarchy, update the view state.
			// The state is same as it was on changing the Target Hierarchy
			updateViewState(getTargetHierarchy(), false);
		} else if (transactionMode == GroupPlanHierarchySourceInfo.DELETE_HIERARCHY) {
			// After the deletion of Group Plan Hierarchy, update the view state.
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
		ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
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
	public String addNewHierarchy() {
		//setViewMode("false");
		hierarchyID = "";
		hierarchyName = "";
		hierarchyDialogVisible = true;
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
		//setViewMode("false");
		setAggregationID("");
		setAggregationName("");
		setAggregationDialogVisible(true);
		setDisabledID(false);
		setDisabledName(false);
		setAggregationLabel("Add Aggregation");
		return null;
	}
	
	/**
	 * Respond to a click on the <em>Modify</em> button.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	public String modify() {
		//setViewMode("false");
		setDisabledID(true);
		setDisabledName(false);
		if (((HierarchyNodeData)selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.GROUP_PLAN_HIERARCHY)) {
			initializeHierarchyModalDialog();
			setHierarchyLabel("View/Modify Hierarchy");
		} else if (((HierarchyNodeData)selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION)) {
			initializeAggregationModalDialog();
			setAggregationLabel("View/Modify Aggregation");
		} else {
			viewGroupPlan();
		}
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
		if (((HierarchyNodeData)selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.GROUP_PLAN_HIERARCHY)) {
			initializeHierarchyModalDialog();
			setHierarchyLabel("View Hierarchy");
		} else if (((HierarchyNodeData)selectedNode.getData()).getNodeFace().equalsIgnoreCase(HierarchyNodeData.AGGREGATION)) {
			initializeAggregationModalDialog();
			setAggregationLabel("View Aggregation");
		} else {
			viewGroupPlan();
		}
		return null;
	}*/
	
	/**
	 * View the selected Group Plan information.
	 */
	private void viewGroupPlan() {
		FacesContext context = FacesContext.getCurrentInstance();
		UIComponent modalDialogForm = null;
		if (!this.viewBtnDisabled)
			modalDialogForm = context.getViewRoot().findComponent("groupPlanModalDialogModalDialogForm");
		if (modalDialogForm != null)
			modalDialogForm.getChildren().clear();
		groupPlanDialogVisible = true;
		
		// Format of the Group Plan Label is like for example
		// "AA1501 MOD08-CSC eff: 01/01/1980 Init Prem: 02/01/1997 Und Accept 01/01/1997".
		// Extract GroupId, GroupName, Effective Date, Initial Premium Date and
		// Underwriting Acceptance Date from the Group Plan Label String.
		String grpPlanArr[] = ((HierarchyNodeData)selectedNode.getData()).getNodeLabel().split(" ");
		if(grpPlanArr != null && grpPlanArr.length >= 10) {
			int effLabelIndex = 0;
			for (int i = 0; i < grpPlanArr.length; i++) {
				if(grpPlanArr[i].equals("eff:")) {
					effLabelIndex = i;
					break;
				}
			}
			setGroupId(grpPlanArr[0]);
			String grpName = "";
			for (int i = 1; i < effLabelIndex; i++) {
				grpName = grpName + " " + grpPlanArr[i];
			}
			setGroupName(grpName.trim());
			setEffDate(grpPlanArr[effLabelIndex + 1]);
			setInitialPremiumDate(grpPlanArr[effLabelIndex + 4]);
			setUndAcceptanceDate(grpPlanArr[effLabelIndex + 7]);
		}
	}
	
	/**
	 * Initialize the fields in the Hierarchy modal dialog on clicking of the
	 * View/Modify button.
	 */
	private void initializeHierarchyModalDialog() {
		int index = ((HierarchyNodeData)selectedNode.getData()).getNodeLabel().indexOf(":");
		hierarchyID = ((HierarchyNodeData)selectedNode.getData()).getNodeLabel().substring(0, index).trim();
		hierarchyName = ((HierarchyNodeData)selectedNode.getData()).getNodeLabel().substring(index + 1, ((HierarchyNodeData)selectedNode.getData()).getNodeLabel().length()).trim();
		try {
			setEffDate(DateHelper.toFormattedString(DateHelper.parseDate0s9s(((HierarchyNodeData)selectedNode.getData()).getEffectiveDateStr(), "yyyyMMdd")));
		} catch (ParseException e) {
			e.printStackTrace();
		}
		hierarchyDialogVisible = true;
	}
	
	/**
	 * Initialize the fields in the Aggregation modal dialog on clicking of the
	 * View/Modify button.
	 */
	private void initializeAggregationModalDialog() {
		if (((HierarchyNodeData)selectedNode.getData()).getNodeLabel() != null && ((HierarchyNodeData)selectedNode.getData()).getNodeLabel().contains(":")) {
			int index = ((HierarchyNodeData)selectedNode.getData()).getNodeLabel().indexOf(":");
			aggregationID = ((HierarchyNodeData)selectedNode.getData()).getNodeLabel().substring(0, index).trim();
			aggregationName = ((HierarchyNodeData)selectedNode.getData()).getNodeLabel().substring(index + 1, ((HierarchyNodeData)selectedNode.getData()).getNodeLabel().length()).trim();
			try {
				setEffDate(DateHelper.toFormattedString(DateHelper.parseDate0s9s(((HierarchyNodeData)selectedNode.getData()).getEffectiveDateStr(), "yyyyMMdd")));
			} catch (ParseException e) {
				e.printStackTrace();
			}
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
		if (aggregationDialogVisible) {
			aggregationDialogVisible = false;
			if (disabledID && !disabledName)
				updateAggregation();
			else if (!disabledID && !disabledName)
				addAggregation();
		}
		if (hierarchyDialogVisible) {
			hierarchyDialogVisible = false;
			if (disabledID && !disabledName)
				updateHierarchy();
			else if (!disabledID && !disabledName)
				addHierarchy();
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
		
		if (aggregationDialogVisible)
			aggregationDialogVisible = false;
		else if (hierarchyDialogVisible)
			hierarchyDialogVisible = false;
		else if (groupPlanDialogVisible)
			groupPlanDialogVisible = false;
		
		return null;
	}
	
	/**
	 * Respond to click on the OK button in the New Hierarchy modal dialog.
	 * 
	 * @throws WebServiceException
	 */
	private void addHierarchy() throws WebServiceException {
		
		// Create the new Group Plan source info object and put it in the list, so that this source info object
		// can be processed later, on clicking the Submit button
		GroupPlanHierarchySourceInfo sourceInfo = (GroupPlanHierarchySourceInfo) getBean("groupPlanHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoCompany(this.targetCompany);
		sourceInfo.setSourceInfoID(hierarchyID.toUpperCase());
		sourceInfo.setSourceInfoName(hierarchyName.toUpperCase());
		sourceInfo.setTransactionMode(GroupPlanHierarchySourceInfo.ADD_HIERARCHY);
		hierChangesSourceInfoList.add(sourceInfo);
		
		// Add the new Group Plan hierarchy in the Target Tree
		DefaultTreeNode root = new DefaultTreeNode();
		HierarchyNodeData rootData = new HierarchyNodeData(buildTemporaryKey(),
				hierarchyID.toUpperCase() + " : " + hierarchyName.toUpperCase(), HierarchyNodeData.GROUP_PLAN_HIERARCHY);
		new DefaultTreeNode(HierarchyNodeData.GROUP_PLAN_HIERARCHY, rootData, root);
		// To Indicate new hierarchy has been added to the tree, but not to the database
		rootData.setDroppedOrAdded(true);
		setTargetTreeModel(root);
		setTargetTreeRendered(true);
		this.setHierarchyDialogVisible(false);
	}
	
	/**
	 * Respond to click on the OK button in the Modify Hierarchy modal dialog.
	 */
	private void updateHierarchy() {
		// Create the new Group Plan source info object and put it in the list, so that this source info object
		// can be processed later, on clicking the Submit button
		GroupPlanHierarchySourceInfo sourceInfo = (GroupPlanHierarchySourceInfo) getBean("groupPlanHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid(((HierarchyNodeData)selectedNode.getData()).getNodeKey());
		sourceInfo.setSourceInfoName(hierarchyName.toUpperCase());
		sourceInfo.setSourceInfoID(hierarchyID.toUpperCase());
		sourceInfo.setTransactionMode(GroupPlanHierarchySourceInfo.UPDATE_HIERARCHY);
		
		// First check whether the selected hierarchy has been updated earlier as well.
		// If yes, then remove the earlier one and put the latest updated hierarchy data in the list
		int index = -1;
		boolean isExist = false;
		if (hierChangesSourceInfoList.size() > 0) {
			for (int i = 0; i < hierChangesSourceInfoList.size(); i++) {
				index++;
				GroupPlanHierarchySourceInfo groupPlanHiersourceInfo = hierChangesSourceInfoList.get(i);
				if (sourceInfo.getSourceInfoOid().trim().equals(groupPlanHiersourceInfo.getSourceInfoOid().trim())) {
					if (groupPlanHiersourceInfo.getTransactionMode() == GroupPlanHierarchySourceInfo.ADD_HIERARCHY) {
						groupPlanHiersourceInfo.setSourceInfoName(hierarchyName.toUpperCase());
						sourceInfo = groupPlanHiersourceInfo;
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
			hierChangesSourceInfoList.add(index, sourceInfo);
		} else
			hierChangesSourceInfoList.add(sourceInfo);
		
		// Set the updated values to the Selected hierarchy Node
		((HierarchyNodeData)selectedNode.getData()).setNodeLabel(hierarchyID.toUpperCase() + " : " + hierarchyName.toUpperCase());
		this.setHierarchyDialogVisible(false);
	}
	
	/**
	 * Respond to click on the OK button in the Add Aggregation modal dialog.
	 */
	private void addAggregation() {
		
		// Add the new Aggregation as the child of the Selected node in the Target Tree
		HierarchyNodeData aggNodeData = new HierarchyNodeData(buildTemporaryKey(), aggregationID.toUpperCase() + " : "
						+ aggregationName.toUpperCase(), HierarchyNodeData.AGGREGATION);
		new DefaultTreeNode(HierarchyNodeData.AGGREGATION, aggNodeData, selectedNode);
		// To indicate graphically the New Aggregation record has been added
		aggNodeData.setDroppedOrAdded(true);
		// Create the new Group Plan source info object and put it in the list, so that this source info object
		// can be processed later, on clicking the Submit button
		GroupPlanHierarchySourceInfo sourceInfo = (GroupPlanHierarchySourceInfo) getBean("groupPlanHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoID(aggregationID.toUpperCase());
		sourceInfo.setSourceInfoName(aggregationName.toUpperCase());
		sourceInfo.setSourceInfoTarget(((HierarchyNodeData)selectedNode.getData()).getNodeKey());
		sourceInfo.setTransactionMode(GroupPlanHierarchySourceInfo.ADD_AGGREGATION);
		sourceInfo.setSourceInfoOid(aggNodeData.getNodeKey());
		hierChangesSourceInfoList.add(sourceInfo);
		this.setAggregationDialogVisible(false);
		
	}
	
	/**
	 * Respond to click on the OK button in the Aggregation Details modal dialog.
	 */
	private void updateAggregation() {
		// Create the new Group Plan source info object and put it in the list, so that this source info object
		// can be processed later, on clicking the Submit button
		GroupPlanHierarchySourceInfo sourceInfo = (GroupPlanHierarchySourceInfo) getBean("groupPlanHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoOid(((HierarchyNodeData)selectedNode.getData()).getNodeKey());
		sourceInfo.setSourceInfoName(aggregationName.toUpperCase());
		sourceInfo.setSourceInfoID(aggregationID.toUpperCase());
		sourceInfo.setTransactionMode(GroupPlanHierarchySourceInfo.UPDATE_AGGREGATION);
		
		// First check whether the selected aggregation has been updated earlier as well.
		// If yes, then remove the earlier one and put the latest updated aggregation data in the list
		int index = -1;
		boolean isExist = false;
		if(hierChangesSourceInfoList.size() > 0){
			for (int i = 0; i < hierChangesSourceInfoList.size(); i++) {
				index++;
				GroupPlanHierarchySourceInfo groupPlanHiersourceInfo = hierChangesSourceInfoList.get(i);
				if (sourceInfo.getSourceInfoOid().trim().equals(groupPlanHiersourceInfo.getSourceInfoOid().trim())) {
					if (groupPlanHiersourceInfo.getTransactionMode() == GroupPlanHierarchySourceInfo.ADD_AGGREGATION) {
						groupPlanHiersourceInfo.setSourceInfoName(aggregationName);
						sourceInfo = groupPlanHiersourceInfo;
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
		setAggregationDialogVisible(false);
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