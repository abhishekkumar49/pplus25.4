package com.csc.fsg.life.webapp.bw.plan;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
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
import org.primefaces.event.NodeExpandEvent;
import org.primefaces.event.NodeSelectEvent;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyACRSearchResult;
import com.csc.fsg.life.bw.hierarchy.bo.VirtualHierarchy;
import com.csc.fsg.life.bw.hierarchy.bo.VirtualHierarchyRequest;
import com.csc.fsg.life.bw.hierarchy.bo.VirtualHierarchySearchHierLevel;
import com.csc.fsg.life.bw.hierarchy.bo.VirtualHierarchySourceInfo;
import com.csc.fsg.life.bw.plan.bo.AgentHierarchyAvailableItem;
import com.csc.fsg.life.bw.plan.bo.AgentHierarchyCompHier;
import com.csc.fsg.life.bw.plan.bo.AgentHierarchyConstraintsSourceInfo;
import com.csc.fsg.life.bw.plan.bo.AgentHierarchyDetailLevel;
import com.csc.fsg.life.bw.plan.bo.AgentHierarchyFlaggedSelectedItem;
import com.csc.fsg.life.bw.plan.bo.AgentHierarchyPayeeLevel;
import com.csc.fsg.life.bw.plan.bo.AgentHierarchyReturn;
import com.csc.fsg.life.bw.plan.bo.Constraints;
import com.csc.fsg.life.bw.plan.bo.Plan;
import com.csc.fsg.life.bw.plan.bo.PlanInfo;
import com.csc.fsg.life.bw.plan.bo.PlanRequest;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWBaseBackingBean;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.bw.hierarchy.HierarchyHelper;
import com.csc.fsg.life.webapp.bw.hierarchy.HierarchyNodeData;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.SortHelper;

/* Modifications: T0180, ENH1220P, PPLUSDEV-4398, T0247 */

/**
 * Basic backing bean for the Agent Aggregation Constraints event.
 *
 * @author hbhakuni
 */
public class AgentAggregationConstraintsBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "AgentAggregationConstraints";

	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object SelectedEntries. */
	private List<AgentHierarchyFlaggedSelectedItem> selectedEntries= new ArrayList<AgentHierarchyFlaggedSelectedItem>();

	private FacesErrorUtil errorUtil = null;
	private String fromPlanProd;
	
	private Constraints constraints;
	private String company;
	private String hierarchy;
	private String detailLevel;
	private String payingLevel;
	private boolean compensationPlan;
	private boolean viewingWindow;

	private UITree tree = null;
	private TreeNode treeModel = null;
	private Object targetTreeState;

	private boolean detailLevelDisabled;
	private boolean payingLevelDisabled;
	private boolean companyDisabled;
	private boolean hierarchyDisabled;
	private boolean treeRendered;
	private Set<String> cacheExpandedNodesKey = new HashSet<String>();
	/** List supporting table for object PhysicalHierarchyACRSearchResult. */
	private List physicalHierarchyACRSearchResult = new ArrayList();
	private String locAgent;
	private boolean agentTableRendered;
	private boolean clearBtnRendered;
	private TreeNode[] selectedNodes;
	private TreeNode selectedNode;
	
	/**
	 * @return the selectedNode
	 */
	public TreeNode getSelectedNode() {
		return selectedNode;
	}

	/**
	 * @param selectedNode the selectedNode to set
	 */
	public void setSelectedNode(TreeNode selectedNode) {
		this.selectedNode = selectedNode;
	}

	/**
	 * @return the selectedNodes
	 */
	public TreeNode[] getSelectedNodes() {
		return selectedNodes;
	}

	/**
	 * @param selectedNodes the selectedNodes to set
	 */
	public void setSelectedNodes(TreeNode[] selectedNodes) {
		this.selectedNodes = selectedNodes;
	}

	/** Map which contains the actual node's key as a Key and its corresponding business key as a Value. */
	private Map<String, String> nodeActualKeyBusinessKeyMap = new HashMap<String, String>();

	/**
	 * Constructor
	 */
	public AgentAggregationConstraintsBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.plan.AgentAggregationConstraints");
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
		
		fetchConstraintsData();
		populatePageElements();
		if (FacesUtils.getSessionAttribute("FROM_PAGE") != null
				&& ((String) FacesUtils.getSessionAttribute("FROM_PAGE")).equals("PLAN_CONSTRUCTION")) {
			setFromPlanProd("N");
		} else {
			setFromPlanProd("Y");
			makePageReadOnly();
		}
		setInitialized(true);
	}
	
	/**
	 * @return the fromPlanProd
	 */
	public String getFromPlanProd() {
		return fromPlanProd;
	}

	/**
	 * @param fromPlanProd the fromPlanProd to set
	 */
	public void setFromPlanProd(String fromPlanProd) {
		this.fromPlanProd = fromPlanProd;
	}
	
	/**
	 * @return the constraints
	 */
	public Constraints getConstraints() {
		return constraints;
	}

	/**
	 * @param constraints
	 *            the constraints to set
	 */
	public void setConstraints(Constraints constraints) {
		this.constraints = constraints;
	}

	/**
	 * @return the list of SelectedEntries objects. 
	 */
	public List getSelectedEntries() {
		return selectedEntries;
	}

	/**
	 * @return the company presentation only field.
	 */
	public String getCompany() {
		return company;
	}
		
	/**
	 * Sets the company presentation only field.
	 * 
	 * @param value the new value for the company presentation only field.
	 */
	public void setCompany(String value) {
		company = value;
	}

	/**
	 * @return the hierarchy presentation only field.
	 */
	public String getHierarchy() {
		return hierarchy;
	}
		
	/**
	 * Sets the hierarchy presentation only field.
	 * 
	 * @param value the new value for the hierarchy presentation only field.
	 */
	public void setHierarchy(String value) {
		hierarchy = value;
	}
	
	/**
	 * @return the detailLevel presentation only field.
	 */
	public String getDetailLevel() {
		return detailLevel;
	}
		
	/**
	 * Sets the detailLevel presentation only field.
	 * 
	 * @param value the new value for the detailLevel presentation only field.
	 */
	public void setDetailLevel(String value) {
		detailLevel = value;
	}
	
	/**
	 * @return the payingLevel presentation only field.
	 */
	public String getPayingLevel() {
		return payingLevel;
	}
		
	/**
	 * Sets the payingLevel presentation only field.
	 * 
	 * @param value the new value for the payingLevel presentation only field.
	 */
	public void setPayingLevel(String value) {
		payingLevel = value;
	}

	/**
	 * @return the compensationPlan presentation only field.
	 */
	public boolean getCompensationPlan() {
		return compensationPlan;
	}
		
	/**
	 * Sets the compensationPlan presentation only field.
	 * @param value the new value for the compensationPlan presentation only field.
	 */
	public void setCompensationPlan(boolean value) {
		compensationPlan = value;
	}
	
	/**
	 * @return the viewingWindow presentation only field.
	 */
	public boolean getViewingWindow() {
		return viewingWindow;
	}
		
	/**
	 * Sets the viewingWindow presentation only field.
	 * @param value the new value for the viewingWindow presentation only field.
	 */
	public void setViewingWindow(boolean value) {
		viewingWindow = value;
	}
	
	/**
	 * @return the tree
	 */
	public UITree getTree() {
		return tree;
	}

	/**
	 * @param tree the tree to set
	 */
	public void setTree(UITree tree) {
		this.tree = tree;
	}

	/**
	 * @return the treeModel
	 */
	public TreeNode getTreeModel() {
		return treeModel;
	}

	/**
	 * @param treeModel the treeModel to set
	 */
	public void setTreeModel(TreeNode treeModel) {
		this.treeModel = treeModel;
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
	 * @return the companyDisabled
	 */
	public boolean isCompanyDisabled() {
		return companyDisabled;
	}

	/**
	 * @param companyDisabled the companyDisabled to set
	 */
	public void setCompanyDisabled(boolean companyDisabled) {
		this.companyDisabled = companyDisabled;
	}
	
	/**
	 * @return the hierarchyDisabled
	 */
	public boolean isHierarchyDisabled() {
		return hierarchyDisabled;
	}

	/**
	 * @param hierarchyDisabled the hierarchyDisabled to set
	 */
	public void setHierarchyDisabled(boolean hierarchyDisabled) {
		this.hierarchyDisabled = hierarchyDisabled;
	}
	
	/**
	 * @return the detailLevelDisabled
	 */
	public boolean isDetailLevelDisabled() {
		return detailLevelDisabled;
	}

	/**
	 * @param detailLevelDisabled the detailLevelDisabled to set
	 */
	public void setDetailLevelDisabled(boolean detailLevelDisabled) {
		this.detailLevelDisabled = detailLevelDisabled;
	}
	
	/**
	 * @return the payingLevelDisabled
	 */
	public boolean isPayingLevelDisabled() {
		return payingLevelDisabled;
	}

	/**
	 * @param payingLevelDisabled the payingLevelDisabled to set
	 */
	public void setPayingLevelDisabled(boolean payingLevelDisabled) {
		this.payingLevelDisabled = payingLevelDisabled;
	}

	/**
	 * @return the treeRendered
	 */
	public boolean isTreeRendered() {
		return treeRendered;
	}

	/**
	 * @param treeRendered the treeRendered to set
	 */
	public void setTreeRendered(boolean treeRendered) {
		this.treeRendered = treeRendered;
	}

	/**
	 * @return the locAgent
	 */
	public String getLocAgent() {
		return locAgent;
	}

	/**
	 * @param locAgent the locAgent to set
	 */
	public void setLocAgent(String locAgent) {
		this.locAgent = locAgent;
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
	 * @return true if locate button needs to be disabled, otherwise false.
	 */
	public boolean isLocateBtnDisabled() {
		if (getHierarchy() == null || getHierarchy().trim().equals(""))
			return true;
		else
			return false;
	}
	
	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getSelectedEntriesColumnClasses() {
		StringBuilder buf = new StringBuilder();
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}
	
	private int selectedEntriesDataScrollerPage = 1;
    
    public int getSelectedEntriesDataScrollerPage() {
    	return selectedEntriesDataScrollerPage;
    }
    
    public void setSelectedEntriesDataScrollerPage(int page) {
    	selectedEntriesDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void selectedEntriesDataClearSelectedPage() {
    	getSelectedEntriesTableComponent().setPage(1);
    }
    
    /**
     *	Set the SelectedEntriesDataScroller to the last page.
     */
    public void setSelectedEntriesDataScrollerToLastPage() {		
    	getSelectedEntriesTableComponent().gotoLastPage();
    }
   
	/**
	 * Sorter for selectedEntries table.
	 */
	protected SortHelper selectedEntriesSorter = new SortHelper();

    /**
	 * @return the SortHelper object for the selectedEntries table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getSelectedEntriesSorter() {
		return selectedEntriesSorter;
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
	 * Data model for selectedEntries table.
	 */
	protected List selectedEntriesTableModel = null;

    /**
	 * @return the data model for the selectedEntries table.
	 */
	public List getSelectedEntriesTableModel() {	
		List valuesBO = getSelectedEntries();

		// Build a new list so sorting doesn't affect business object.
		selectedEntriesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			selectedEntriesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		selectedEntriesSorter.sort(selectedEntriesTableModel);

		return selectedEntriesTableModel;
	}
	
	/**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void selectedEntriesClearSelectedRows(ActionEvent e)	{
		//physicalHierarchyACRSearchResultSelectedRows = "";
	}
	
	/**
	 * Returns the JSF UI component for the SelectedEntries table.
	 * 
	 * @return the JSF UI component for the SelectedEntries table.
	 */
	public CustomHtmlDataTable getSelectedEntriesTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:SelectedEntries");
	}
	
	/**
	 * Fetch the input data for Plan Production Constraints
	 * 
	 * @throws WebServiceException
	 */
	private void fetchConstraintsData() throws WebServiceException {

		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		Plan request = (Plan) getBean("plan");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
		sourceInfo.setSourceInfoDate(userContext.getPlanInfo().getHistoryDate());
		sourceInfo.setSourceInfoOid(userContext.getPlanInfo().getSourceInfoOid());
		sourceInfo.setSourceInfoConstraint("all");
		PlanRequest planRequest = (PlanRequest) getBean("planRequest");

		planRequest.setSourceInfo(sourceInfo);
		planRequest.setTransRefGUID("PlanCons");
		planRequest.setTransSubType("constraints");
		request.setPlanRequest(planRequest);
		try {
			// Invoke Plan Production Constraints Web Service
			Plan response = (Plan) getStub().process(
					request);
			if(response != null && response.getPlanResponse() != null)
				setConstraints(response.getPlanResponse().getConstraints());
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 *  Populate the fields in the Page
	 */
	private void populatePageElements() {
		if(constraints != null && constraints.getAgentHierarchy() != null) {
			setCompany(constraints.getAgentHierarchy().getAgentHierCompOid());
			setHierarchy(constraints.getAgentHierarchy().getAgentHierSelectedOid());
			setDetailLevel(constraints.getAgentHierarchy().getAgentDetailLevel());
			setPayingLevel(constraints.getAgentHierarchy().getAgentPayeeLevel());
			
			if (constraints.getAgentHierarchy().getAgentHierSelectedOid() != null
					&& !constraints.getAgentHierarchy().getAgentHierSelectedOid().equals("")) {
				setTreeRendered(true);
				buildTreeRootNode();
			}
		}
	}
	
	/**
	 * Disabled all the fields in the Page
	 */
	private void makePageReadOnly() {
		setCompanyDisabled(true);
		setHierarchyDisabled(true);
		setDetailLevelDisabled(true);
		setPayingLevelDisabled(true);
		
	}

	/**
	 * Build list of choices for company.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// Add blank value
		selectItemsList.add(new SelectItem("", ""));
		if (constraints != null && constraints.getAgentHierarchy() != null
				&& constraints.getAgentHierarchy().getAgentHierCompLst() != null) {
			AgentHierarchyCompHier[] agentHierCompLst = constraints.getAgentHierarchy().getAgentHierCompLst();
			// create a JSF select item for each value
			for (int i = 0; i < agentHierCompLst.length; i++) {
				selectItemsList.add(new SelectItem(agentHierCompLst[i].getHierOid(),agentHierCompLst[i].getHierLabel()));
			}
		}
		return selectItemsList;
	}

	/**
	 * Build list of choices for hierarchy.
	 * @return the list of choices.
	 */
	public List<SelectItem> getHierarchyOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// Add blank value
		selectItemsList.add(new SelectItem("", ""));
		if (constraints != null && constraints.getAgentHierarchy() != null
				&& constraints.getAgentHierarchy().getAgentHierAvailable() != null) {
			AgentHierarchyAvailableItem[] agentHierAvailable = constraints.getAgentHierarchy().getAgentHierAvailable();
			// create a JSF select item for each value
			for (int i = 0; i < agentHierAvailable.length; i++) {
				selectItemsList.add(new SelectItem(agentHierAvailable[i].getHierOid(),agentHierAvailable[i].getHierLabel()));
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Value Change Event for the company changed by user.
	 * @throws WebServiceException 
	 */
	public void onCompanyChange(ValueChangeEvent event) throws WebServiceException {
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			 event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			 event.queue();
			 return;
		}
		if(event.getNewValue() != null && !((String)event.getNewValue()).equals("")) {
			fetchHierarchyList((String)event.getNewValue());
			setFieldChangeInd(true);
			setTreeRendered(false);
		} 
		cacheExpandedNodesKey.clear();
	}

	
	/**
	 * Fetch the Hierarchy List based on the selected  company
	 * 
	 * @throws WebServiceException
	 */
	private void fetchHierarchyList(String company) throws WebServiceException {
		
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData
				.getUserContext();
		Plan request = (Plan) getBean("plan");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		PlanInfo sourceInfo = new PlanInfo();
		request.setRollback("yes");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
		sourceInfo.setSourceInfoOid(userContext.getPlanInfo().getSourceInfoOid());
		sourceInfo.setSourceInfoConstraint("update");
		AgentHierarchyConstraintsSourceInfo sourceAgentHierarchy = new AgentHierarchyConstraintsSourceInfo();
		sourceAgentHierarchy.setAgentHierCompOid(company);
		sourceAgentHierarchy.setAgentDetailLevel("all_acr");
		sourceAgentHierarchy.setAgentPayeeLevel("acr");
		sourceAgentHierarchy.setAgentHierSelectedOid("");
		sourceInfo.setSourceAgentHierarchy(sourceAgentHierarchy);
		PlanRequest planRequest = (PlanRequest) getBean("planRequest");

		planRequest.setSourceInfo(sourceInfo);
		planRequest.setTransRefGUID("PlanCons");
		planRequest.setTransType("100");
		planRequest.setTransSubType("constraints");
		request.setPlanRequest(planRequest);
		try {
			// Invoke Virtual Hierarchy Get Hierarchy Web Service

			Plan response = (Plan) getStub().process(
					request);
			if(response != null && response.getPlanResponse() != null) {
				setConstraints(response.getPlanResponse().getConstraints());
			} else {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_constraints"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}

	/**
	 * Value Change Event for the hierarchy changed by user.
	 */
	public void onHierarchyChange(ValueChangeEvent event) {
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
			return;
		}
		if(event.getNewValue() != null && !((String)event.getNewValue()).equals("")) {
			setTreeRendered(true);
			buildTreeRootNode();
		} else {
			setTreeRendered(false);
		}
	}
	
	/**
	 * Build list of choices for Detail Level.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDetailLevelOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// Add blank value
		selectItemsList.add(new SelectItem("", ""));
		if (constraints != null && constraints.getAgentHierarchy() != null
				&& constraints.getAgentHierarchy().getDetailLevels() != null) {
			AgentHierarchyDetailLevel[] detailLevels = constraints.getAgentHierarchy().getDetailLevels();
			// create a JSF select item for each value
			for (int i = 0; i < detailLevels.length; i++) {
				selectItemsList.add(new SelectItem(detailLevels[i].getCode(),detailLevels[i].getDisplay()));
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for Paying Level.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayingLevelOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// Add blank value
		selectItemsList.add(new SelectItem("", ""));
		if (constraints != null && constraints.getAgentHierarchy() != null
				&& constraints.getAgentHierarchy().getPayeeLevels() != null) {
			AgentHierarchyPayeeLevel[] payeeLevels = constraints.getAgentHierarchy().getPayeeLevels();
			// create a JSF select item for each value
			for (int i = 0; i < payeeLevels.length; i++) {
				selectItemsList.add(new SelectItem(payeeLevels[i].getCode(),payeeLevels[i].getDisplay()));
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Build Tree Root Node
	 */
	private void buildTreeRootNode() {
		
		nodeActualKeyBusinessKeyMap.clear();
		String selectedHier = null;
		AgentHierarchyAvailableItem[] agentHierAvailable = constraints.getAgentHierarchy().getAgentHierAvailable();
		if (agentHierAvailable != null) {
			for (int i = 0; i < agentHierAvailable.length; i++) {
				if(agentHierAvailable[i].getHierOid().equalsIgnoreCase(getHierarchy())){
					selectedHier = agentHierAvailable[i].getHierLabel();
					nodeActualKeyBusinessKeyMap.put(agentHierAvailable[i].getHierOid(), agentHierAvailable[i].getExpandedBusObj());
				}
			}
		}
		DefaultTreeNode root = new DefaultTreeNode();

		// Set the Root Hierarchy node
		HierarchyNodeData rootData = new HierarchyNodeData(getHierarchy(), selectedHier, HierarchyNodeData.PHYSICAL_HIERARCHY);
		DefaultTreeNode hierNode = new DefaultTreeNode(HierarchyNodeData.PHYSICAL_HIERARCHY, rootData, root);
		// If the node has children, then add the dummy child to indicate that it is not the leaf node.
		// The children of the node will be retrieved later on during the expansion of the hierarchy node.
		HierarchyHelper.addDummyChildNode(hierNode);
		rootData.setHasChildren(true);
		// If the hierarchy node has been selected earlier, then check the
		// checkbox corresponding to the hierarchy node.
		if (constraints.getAgentHierarchy().getAgentHierFlagged() != null) {
			for (int j = 0; j < constraints.getAgentHierarchy().getAgentHierFlagged().length; j++) {
				if (constraints.getAgentHierarchy().getAgentHierFlagged()[j].getSelectedOid().equals(nodeActualKeyBusinessKeyMap.get(rootData.getNodeKey()))) {
					rootData.setChecked(true);
				}
			}
		}
		setTreeModel(root);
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
	public void onNodeExpand(NodeExpandEvent nodeExpandedEvent) {
		
		TreeNode expandedTreeModelNode = nodeExpandedEvent.getTreeNode();
		if (expandedTreeModelNode != null) {
			HierarchyNodeData data = (HierarchyNodeData) expandedTreeModelNode.getData();
			// If the parent node has been expanded earlier, skip fetching the
			// child nodes again.
			if (!cacheExpandedNodesKey.contains(data.getNodeKey())) {
				fetchChildNodes(expandedTreeModelNode, "1");
				cacheExpandedNodesKey.add(data.getNodeKey());
			}
		}
	}
	
	/**
	 * Respond to user selecting a node in the tree.<br>
	 * 
	 * @param nodeSelectedEvent
	 *        The JSF-fired event encapsulating information associated with a
	 *        tree node being selected.
	 */
	public void onNodeSelection(NodeSelectEvent nodeSelectedEvent) {
		HierarchyNodeData data = (HierarchyNodeData) nodeSelectedEvent.getTreeNode().getData();
		// If the node is more indicator node.
		if (data.getNodeKey().contains(HierarchyNodeData.MORE_ROWS_INDICATOR_NODE))
			addMoreChildNodes(nodeSelectedEvent.getTreeNode().getParent(), data);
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
	 * Fetch the Child Nodes Data.
	 * 
	 * @param parentNode
	 *            node whose child nodes need to be fetched.
	 * @param firstNodeIndex
	 *            Index of the first node from which the next set of child nodes
	 *            needs to be fetched.
	 */
	private void fetchChildNodes(TreeNode parentNode, String firstNodeIndex) {
		
		Plan request = (Plan) getBean("plan");
		request.setUserAuthRequest(buildUserAuthRequestObjParam());
		PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
		//sourceInfo.setSourceInfoDate(userContext.getPlanInfo().getHistoryDate());
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
		sourceInfo.setSourceInfoOid(((HierarchyNodeData)parentNode.getData()).getNodeKey());
		sourceInfo.setHierSelectedOid(getHierarchy());
		
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		long lastRowIndex = Long.valueOf(firstNodeIndex) + Long.valueOf(maxRecordCount) - 1;
		
		sourceInfo.setSourceInfoFirst(firstNodeIndex);
		sourceInfo.setSourceInfoLast(Long.valueOf(lastRowIndex).toString());
		
		PlanRequest planRequest = (PlanRequest) getBean("planRequest");
		planRequest.setSourceInfo(sourceInfo);
		planRequest.setTransRefGUID("PlanCons");
		planRequest.setTransSubType("expandhier");
		request.setPlanRequest(planRequest);
		
		try {
			// Invoke Plan Construction Expand Hierarchy Web Service which returns the child node/nodes
			Plan response = (Plan) getStub().process(request);
			if (response != null && response.getPlanResponse() != null)
				addChildNodes(parentNode, response.getPlanResponse().getAgentHierReturn(), Long.valueOf(lastRowIndex).toString());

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
	 * @param agentHierReturn
	 * 		  contains an array which have the list of all child nodes to be appended
	  * @param lastNodeIndex
	 * 		  Maximum Index of the node which could be fetched.
	 */
	private void addChildNodes(TreeNode parentNode, AgentHierarchyReturn agentHierReturn, String lastNodeIndex) {
		
		// First remove the dummy child which was added during building of the nodes
		HierarchyHelper.removeChild(parentNode, HierarchyNodeData.DUMMY_CHILD_NODE_KEY);

		if (agentHierReturn != null && agentHierReturn.getReturnExpandedHier() != null) {
			for (int i = 0; i < agentHierReturn.getReturnExpandedHier().length; i++) {
				
				// For ACR nodes both the hierarchy OID and business OID are same, so no need to add in the map.
				if (!agentHierReturn.getReturnExpandedHier()[i].getExpandedHierType().equalsIgnoreCase("ACR"))
					nodeActualKeyBusinessKeyMap.put(agentHierReturn.getReturnExpandedHier()[i].getExpandedHierObj(),
							agentHierReturn.getReturnExpandedHier()[i].getExpandedBusObj());
				
				HierarchyNodeData data = new HierarchyNodeData(
						agentHierReturn.getReturnExpandedHier()[i].getExpandedHierObj(),
						agentHierReturn.getReturnExpandedHier()[i].getExpandedHierName(),
						agentHierReturn.getReturnExpandedHier()[i].getExpandedHierType().toUpperCase());
				
				DefaultTreeNode child = new DefaultTreeNode(agentHierReturn.getReturnExpandedHier()[i].getExpandedHierType().toUpperCase(), data, parentNode);
				if (agentHierReturn.getReturnExpandedHier()[i]
						.getExpandedHierExpandable().equalsIgnoreCase("yes")) {
					// If the node has children, then add the dummy child to indicate that it is not the leaf node.
					// The children of the node will be retrieved later on during the expansion of this node.
					HierarchyHelper.addDummyChildNode(child);
					data.setHasChildren(true);
				}
				// If the node has been selected earlier, then check the checkbox corresponding to this node.
				if (constraints.getAgentHierarchy().getAgentHierFlagged() != null) {
					for (int j = 0; j < constraints.getAgentHierarchy().getAgentHierFlagged().length; j++) {
						if (constraints.getAgentHierarchy().getAgentHierFlagged()[j].getSelectedOid()
								.equals(agentHierReturn.getReturnExpandedHier()[i].getExpandedBusObj()))
							data.setChecked(true);
					}
				}
			} // End For loop.
			
			if (agentHierReturn.getMoreIndicator() != null && agentHierReturn.getMoreIndicator().equalsIgnoreCase("yes")) {
				// Add the dummy child node, which indicates there are more child nodes, on clicking of
				// which the next set of child nodes of the parent of the dummy child node will be fetched.
				String nodeKey = HierarchyNodeData.MORE_ROWS_INDICATOR_NODE + String.valueOf(Long.valueOf(lastNodeIndex) + 1);
				HierarchyNodeData moreNodedata = new HierarchyNodeData(nodeKey , HierarchyNodeData.LOAD_MORE_ROWS, HierarchyNodeData.MORE_ROWS_IND);
				new DefaultTreeNode(HierarchyNodeData.MORE_ROWS_IND, moreNodedata, parentNode);
			}
		}
	}
	
	/**
	 * Respond to a click on the <em>Show Selected</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String showSelected() {
		
		if (getFromPlanProd().equalsIgnoreCase("Y")) {
			if(constraints != null && constraints.getAgentHierarchy() != null) {
				selectedEntries.clear();
				selectedEntries.addAll(Arrays.asList(constraints.getAgentHierarchy().getAgentHierFlagged()));
			}
		} else if (getFromPlanProd().equalsIgnoreCase("N")) { // Coming from Plan Construction page
			buildSelectedEntriesList();
		}
		
		if (selectedEntries.size() == 0) {
			errorUtil.addBundleMessage("no_records_selected");
		}
		return null;
	}
	
	/**
	 * Build the list of all the selected entries.
	 */
	private void buildSelectedEntriesList() {
		selectedEntries.clear();
		// Add the selected hierarchy child nodes 
		List<DefaultTreeNode> selectedNodes = getSelectedCheckboxes();
		if (selectedNodes != null) {
			for (TreeNode treeNode : selectedNodes) {
				AgentHierarchyFlaggedSelectedItem selectedItem = new AgentHierarchyFlaggedSelectedItem();
				HierarchyNodeData data = (HierarchyNodeData) treeNode.getData();
				if (data != null && data.getNodeFace().equalsIgnoreCase(HierarchyNodeData.ACR)) {
					selectedItem.setSelectedOid(data.getNodeKey());
					selectedItem.setSelectedLabel(data.getNodeLabel());
					selectedEntries.add(selectedItem);
				} else if (data != null) {
					selectedItem.setSelectedOid(nodeActualKeyBusinessKeyMap.get(data.getNodeKey()));
					selectedItem.setSelectedLabel(data.getNodeLabel());
					selectedEntries.add(selectedItem);
				}
			}
		}
		
		// Now check whether the preselected values are already added in the list, if not then add those
		// selected values in the list as well, if they are not unchecked.
		if (constraints != null && constraints.getAgentHierarchy() != null
				&& constraints.getAgentHierarchy().getAgentHierFlagged() != null) {
			
			for (int i = 0; i < constraints.getAgentHierarchy().getAgentHierFlagged().length; i++) {
				boolean isAdded = false;
				for (AgentHierarchyFlaggedSelectedItem selectedItem : selectedEntries) {
					if(constraints.getAgentHierarchy().getAgentHierFlagged()[i].getSelectedOid().equals(selectedItem.getSelectedOid())) {
						isAdded = true;
						break;
					} 
				} // End Inner For loop.
				if (!isAdded) {
					// Check whether the selected value is present in the hierarchy or not. If not present yet
					// ,add the selected value in the selected list.
					String selectedOid = constraints.getAgentHierarchy().getAgentHierFlagged()[i].getSelectedOid();
					
					// Check the presence of selected node of type ACR in the hierarchy.
					if (selectedOid.contains("cp_participation") && searchNode(treeModel, selectedOid) == null)
						selectedEntries.add(constraints.getAgentHierarchy().getAgentHierFlagged()[i]);
					// Check the presence of selected node of type other than ACR in the hierarchy.
					else if (!selectedOid.contains("cp_participation") && !nodeActualKeyBusinessKeyMap.containsValue(selectedOid))
						selectedEntries.add(constraints.getAgentHierarchy().getAgentHierFlagged()[i]);
				}
			}  // End Outer For loop.
		}
	}
	
	/**
	 * Build a collection of node data keys corresponding to nodes, whose
	 * checkboxes have been checked in the hierarchy tree reflecting this
	 * object.
	 * 
	 * @return List of selected nodes.
	 */
	public List<DefaultTreeNode> getSelectedCheckboxes() {
		List<DefaultTreeNode> checkedNodes = new ArrayList<DefaultTreeNode>();
		getCheckedNodes(treeModel, checkedNodes);
		return checkedNodes;
	}
	
	/**
	 * Get all the checked nodes in the hierarchy tree.
	 */
	private void getCheckedNodes(TreeNode node, List<DefaultTreeNode> checkedNodes) {

		if (node != null && node.getChildren() != null) {
			List<TreeNode> children = node.getChildren();
			for (TreeNode treeNode : children) {
				HierarchyNodeData nodeData = (HierarchyNodeData) treeNode.getData();
				if (nodeData != null && nodeData.isChecked())
					checkedNodes.add((DefaultTreeNode)treeNode);
				if (!treeNode.isLeaf())
					getCheckedNodes(treeNode, checkedNodes);
			}
		}
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processSubmit() {
		cacheExpandedNodesKey.clear();
		
		if (validateOnSubmit()) {
			BWSessionData sessionData = (BWSessionData) getSessionData();
			BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
			
			Plan request = (Plan) getBean("plan");
			UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
			request.setUserAuthRequest(userAuthRequest);
			
			PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
			sourceInfo.setSourceInfoDate(userContext.getPlanInfo().getHistoryDate());
			sourceInfo.setSourceInfoOid(userContext.getPlanInfo().getSourceInfoOid());
			sourceInfo.setSourceInfoConstraint("update");
			
			AgentHierarchyConstraintsSourceInfo agentHierarchySourceInfo = new AgentHierarchyConstraintsSourceInfo();
			agentHierarchySourceInfo.setAgentHierCompOid(getCompany());
			agentHierarchySourceInfo.setAgentHierSelectedOid(getHierarchy());
			agentHierarchySourceInfo.setAgentDetailLevel(getDetailLevel());
			agentHierarchySourceInfo.setAgentPayeeLevel(getPayingLevel());
			
			// Call the buildSelectedEntriesList function to build the list of selected entries.
			buildSelectedEntriesList();
			if (selectedEntries != null && selectedEntries.size() > 0) {
				String selectedNodesArray[] = new String[selectedEntries.size()];
				for (int i = 0; i < selectedEntries.size(); i++) {
					selectedNodesArray[i] = selectedEntries.get(i).getSelectedOid();
				}
				agentHierarchySourceInfo.setAgentHierFlagged(selectedNodesArray);
				selectedEntries.clear();
			}
			
			sourceInfo.setSourceAgentHierarchy(agentHierarchySourceInfo);
			
			PlanRequest planRequest = (PlanRequest) getBean("planRequest");
			planRequest.setSourceInfo(sourceInfo);
			planRequest.setTransRefGUID("PlanCons");
			planRequest.setTransSubType("constraints");
			request.setPlanRequest(planRequest);
			try {
				// Invoke Plan Production Constraints Web Service
				Plan response = (Plan) getStub().process(
						request);
				if(response != null && response.getPlanResponse() != null) {
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					setConstraints(response.getPlanResponse().getConstraints());
					userContext.getPlanInfo().setAgentDetailLevel(getDetailLevel());
					setFieldChangeInd(false);
				}
			} catch (Exception e) {
				e.printStackTrace();
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			}
		}
		
		return null;
	}
	
	/**
	 * Validates form input data.
	 * 
	 * @return boolean true if the validation is successful or false if not.
	 */
	private boolean validateOnSubmit() {
		
		if(getCompany() == null || getCompany().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_company"));
		}
		
		if(getHierarchy() == null || getHierarchy().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_hierarchy"));
		}
		
		if(getDetailLevel() == null || getDetailLevel().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_detail_level"));
		}
		
		if(getPayingLevel() == null || getPayingLevel().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_paying_level"));
		}
		
		if(FacesUtils.hasErrorMessages()) {
			return false;
		}
		return true;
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
	 * @return the list of PhysicalHierarchyACRSearchResult objects. 
	 */
	public List getPhysicalHierarchyACRSearchResult()
	{
		return physicalHierarchyACRSearchResult;
	}
	
	/**
	 * Data model for physicalHierarchyACRSearchResult table.
	 */
	protected List physicalHierarchyACRSearchResultTableModel = null;

    /**
	 * Returns the data model for the physicalHierarchyACRSearchResult table.
	 * @return the data model for the physicalHierarchyACRSearchResult table.
	 */
	public List getPhysicalHierarchyACRSearchResultTableModel()
	{	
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
	 * @return the JSF UI component for the PhysicalHierarchyACRSearchResult table.
	 */
	public CustomHtmlDataTable getPhysicalHierarchyACRSearchResultTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PhysicalHierarchyACRSearchResult"); 
	}
	
	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPhysicalHierarchyACRSearchResultColumnClasses()
	{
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
	 * Respond to a click on the <em>Locate</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String locate() {
		boolean isFound = false;
		if (!validateLocate()) {
			return null;
		}
		setPhysicalHierarchyACRSearchResultSelectedRows("");
		try {
			isFound = locateAgentData(getLocAgent());
			if (isFound) {
				setAgentTableRendered(true);
				setClearBtnRendered(true);
			} else {
				setAgentTableRendered(false);
				setClearBtnRendered(false);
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
		
		if (getLocAgent() == null || getLocAgent().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_locate_agent_id"));
		}
		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
	}
	
	/**
	 * Locate the Agent Data
	 * 
	 * @param id
	 *            ID of the Agent to be located
	 * @throws WebServiceException
	 */
	private boolean locateAgentData(String id) throws WebServiceException {

		boolean isFound = false;

		VirtualHierarchy request = (VirtualHierarchy) getBean("virtualHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		VirtualHierarchyRequest virtualHierRequest = (VirtualHierarchyRequest) getBean("virtualHierarchyRequest");
		VirtualHierarchySourceInfo sourceInfo = (VirtualHierarchySourceInfo) getBean("virtualHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
		sourceInfo.setSourceInfoHierarchy(getHierarchy());
		sourceInfo.setSourceInfoAgentID(id);
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		sourceInfo.setSourceInfoLast(maxRecordCount);
		
		virtualHierRequest.setTransType("agent");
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
					physicalHierarchyACRSearchResult = Arrays.asList(response.getVirtualHierarchyResponse().getSearchResult().getAcrResultArr());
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
		
		if (event.getNewValue() == "")
			setPhysicalHierarchyACRSearchResultSelectedRows(String.valueOf(event.getOldValue()));
		
	}
	
	/**
	 * Fetch the Search path of the located node and display the located node,
	 * if found.
	 * 
	 * @param nodeOid
	 *            ID of the Node to be located
	 * @throws WebServiceException
	 */
	private void displayLocatedNode(String nodeOid) {
        
		VirtualHierarchy request = (VirtualHierarchy) getBean("virtualHierarchy");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		VirtualHierarchySourceInfo sourceInfo = (VirtualHierarchySourceInfo) getBean("virtualHierarchySourceInfo");
		//sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getEffectiveDate()));
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
		sourceInfo.setSourceInfoHierarchy(getHierarchy());
		sourceInfo.setSourceInfoChild(nodeOid);

		VirtualHierarchyRequest virtualHierRequest = (VirtualHierarchyRequest) getBean("virtualHierarchyRequest");
		virtualHierRequest.setSourceInfo(sourceInfo);
		virtualHierRequest.setTransSubType("searchpath");
		request.setVirtualHierarchyRequest(virtualHierRequest);
		try {
			// Invoke the Located Node Search Path Web Service
			VirtualHierarchy response = (VirtualHierarchy) getStub().process(request);
			if(response != null && response.getVirtualHierarchyResponse() != null){
				if(!locateNode(treeModel, nodeOid, buildSubTree(response.getVirtualHierarchyResponse().getSearchHierLevel()))){
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_located_record"));
				}
			}
		} catch (Exception e) {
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
		
		if (searchHierLevelArray[0].getSearchHierObj().equalsIgnoreCase(getHierarchy()))
			isFirstNodeHierNode = true;
		
		for (int i = 0; i < searchHierLevelArray.length; i++) {
			HierarchyNodeData data = new HierarchyNodeData(
					searchHierLevelArray[i].getSearchHierObj(),
					searchHierLevelArray[i].getSearchHierName(),
					searchHierLevelArray[i].getSearchHierType().toUpperCase());
			DefaultTreeNode newNode = new DefaultTreeNode(searchHierLevelArray[i].getSearchHierType().toUpperCase(), data, null);
			nodeList.add(newNode);
			// If the hierarchy node has been selected earlier, then check the
			// checkbox corresponding to the hierarchy node.
			if (constraints.getAgentHierarchy().getAgentHierFlagged() != null) {
				for (int j = 0; j < constraints.getAgentHierarchy().getAgentHierFlagged().length; j++) {
					if (constraints.getAgentHierarchy().getAgentHierFlagged()[j].getSelectedOid().equals(data.getNodeKey()))
						data.setChecked(true);
				}
			}
			// Add the node key in the set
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
		}
		// If first Node in the array is PhysicalHier Node then set the second node as the root
		// otherwise set the first node as the root
		if(isFirstNodeHierNode){
			root = nodeList.get(1);
		}else{
			root = nodeList.get(0);
		}
		// Append the created sub tree to the existing Tree.
		appendSubTree((TreeNode)treeModel.getChildren().get(0), root);
		return nodeKeySet;
	}
	
	/**
	 * <em>subTree</em> will be attached to the existing Tree.
	 * 
	 * @param subTree
	 */
	void appendSubTree(TreeNode parent, TreeNode subTree) {
		
		TreeNode node = searchNode(treeModel, ((HierarchyNodeData) subTree.getData()).getNodeKey());
		if (node != null) {
			if (subTree.getChildren() != null && subTree.getChildren().size() > 0)
				appendSubTree(node, (TreeNode)subTree.getChildren().get(0));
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
		if (selectedNode != null)
			return true;
		else
			return false;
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
	 * Respond to a click on the <em>Clear</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String clear() {
		setLocAgent("");
		setAgentTableRendered(false);
		setClearBtnRendered(false);
		setPhysicalHierarchyACRSearchResultSelectedRows("");
		//clearLocatedNode(treeModel);
		if (selectedNode != null) {
			selectedNode.setSelected(false);
			((HierarchyNodeData)selectedNode.getData()).setLocated(false);
			selectedNode = null;
		}
		return null;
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

}
