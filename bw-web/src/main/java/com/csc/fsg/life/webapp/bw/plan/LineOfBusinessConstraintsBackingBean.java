package com.csc.fsg.life.webapp.bw.plan;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
import com.csc.fsg.life.bw.hierarchy.bo.LOBHierarchyReturn;
import com.csc.fsg.life.bw.plan.bo.Constraints;
import com.csc.fsg.life.bw.plan.bo.GRPHierAvailableItem;
import com.csc.fsg.life.bw.plan.bo.LOBHierAvailableItem;
import com.csc.fsg.life.bw.plan.bo.LOBHierFlaggedSelectedItem;
import com.csc.fsg.life.bw.plan.bo.LOBHierarchyCompHier;
import com.csc.fsg.life.bw.plan.bo.LOBHierarchyConstraintsSourceInfo;
import com.csc.fsg.life.bw.plan.bo.LOBHierarchyDetailLevel;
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

/* Modifications: T0180, ENH1220P, T0247 */

/**
 * Basic backing bean for the Line of Business Constraints event.
 *
 * @author hbhakuni
 */
public class LineOfBusinessConstraintsBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "LineOfBusinessConstraints";

	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object SelectedEntries. */
	private List<LOBHierFlaggedSelectedItem> selectedEntries= new ArrayList<LOBHierFlaggedSelectedItem>();

	private FacesErrorUtil errorUtil = null;
	private String fromPlanProd;
	
	private Constraints constraints;
	private String company;
	private String hierarchyType;
	private String hierarchy;
	
	private String detailLevel;

	private UITree tree = null;
	private TreeNode treeModel = null;

	private boolean detailLevelDisabled;
	private boolean companyDisabled;
	private boolean hierarchyDisabled;
	private boolean hierarchyTypeDisabled;
	private boolean treeRendered;
	private Set<String> cacheExpandedNodesKey = new HashSet<String>();

	/**
	 * Constructor
	 */
	public LineOfBusinessConstraintsBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.plan.LineOfBusinessConstraints");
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
	 * @return the hierarchyType presentation only field.
	 */
	public String getHierarchyType() {
		return hierarchyType;
	}
		
	/**
	 * Sets the hierarchyType presentation only field.
	 * 
	 * @param value the new value for the hierarchyType presentation only field.
	 */
	public void setHierarchyType(String value) {
		hierarchyType = value;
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
	 * @return the hierarchyTypeDisabled
	 */
	public boolean isHierarchyTypeDisabled() {
		return hierarchyTypeDisabled;
	}

	/**
	 * @param hierarchyTypeDisabled the hierarchyTypeDisabled to set
	 */
	public void setHierarchyTypeDisabled(boolean hierarchyTypeDisabled) {
		this.hierarchyTypeDisabled = hierarchyTypeDisabled;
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

    public int getSelectedEntriesDataScrollerPage() {
    	return getSelectedEntriesTableComponent().getPage();
    }
    
    public void setSelectedEntriesDataScrollerPage(int page) {
    	getSelectedEntriesTableComponent().setPage(page);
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
	 * Returns the data model for the selectedEntries table.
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
	 * Returns the JSF UI component for the SelectedEntries table.
	 * 
	 * @return the JSF UI component for the SelectedEntries table.
	 */
	public CustomHtmlDataTable getSelectedEntriesTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:SelectedEntries");
	}
	
	/**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void selectedEntriesClearSelectedRows(ActionEvent e)	{
		//physicalHierarchyACRSearchResultSelectedRows = "";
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
		if(constraints != null && constraints.getLobHierarchy() != null) {
			setCompany(constraints.getLobHierarchy().getLobHierCompOid());
			if(constraints.getLobHierarchy().getlOBHierType() != null && !constraints.getLobHierarchy().getlOBHierType().trim().equals("")) {
				if(constraints.getLobHierarchy().getlOBHierType().equalsIgnoreCase("lob")) {
					setHierarchyType("L");
					setHierarchy(constraints.getLobHierarchy().getLobHierSelectedOid());
				} else if(constraints.getLobHierarchy().getlOBHierType().equalsIgnoreCase("group")) {
					setHierarchyType("G");
					setHierarchy(constraints.getLobHierarchy().getLobHierSelectedOid());
				}
			}
			setDetailLevel(constraints.getLobHierarchy().getLobDetailLevel());
			if(constraints.getLobHierarchy().getLobDetailLevel() != null && !constraints.getLobHierarchy().getLobDetailLevel().equals("")) {
				if(constraints != null && constraints.getBypassField() !=null && constraints.getBypassField().getAvailableFields() != null){
					for (int i=0; i < constraints.getBypassField().getAvailableFields().length;i++){
						if(constraints.getBypassField().getAvailableFields()[i].getFieldName().equals(constraints.getBypassField().getBypassField())){
							if(constraints.getBypassField().getBypassField().equalsIgnoreCase("none")) {
								setDetailLevelDisabled(false);
								break;
							} 
							else {
								setDetailLevelDisabled(true);
								break;
							}
						} else {
							setDetailLevelDisabled(false);
						}
					}
				}
			}
			buildTreeRootNode();
		}
	}
	
	/**
	 * Disabled all the fields in the Page
	 */
	private void makePageReadOnly() {
		setCompanyDisabled(true);
		setHierarchyTypeDisabled(true);
		setHierarchyDisabled(true);
		setDetailLevelDisabled(true);
	}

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
		if (constraints != null && constraints.getLobHierarchy() != null
				&& constraints.getLobHierarchy().getLobHierCompLst() != null) {
			List<LOBHierarchyCompHier> lobHierCompLst = constraints.getLobHierarchy().getLobHierCompLst();
			// create a JSF select item for each value
			for (LOBHierarchyCompHier hier : lobHierCompLst) {
				selectItemsList.add(new SelectItem(hier.getHierOid(), hier.getHierLabel()));
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for hierarchy type.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getHierarchyTypeOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// create a JSF select item for each value
		selectItemsList.add(new SelectItem("L", "LOB"));
		selectItemsList.add(new SelectItem("G", "Plan Group"));
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for hierarchy.
	 * @return the list of choices.
	 */
	public List<SelectItem> getHierarchyOptions() {
		if (getHierarchyType() != null && getHierarchyType().equals("L")) {
			return getLobHierarchyOptions();
		} else if (getHierarchyType() != null && getHierarchyType().equals("G")) {
			return getPlanGroupHierarchyOptions();
		}

		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// Add blank value
		selectItemsList.add(new SelectItem("", ""));
		return selectItemsList;
	}

	/**
	 * Build list of choices for LOB hierarchy.
	 * @return the list of choices.
	 */
	private List<SelectItem> getLobHierarchyOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
			// Add blank value
			selectItemsList.add(new SelectItem("", ""));
			if (constraints != null && constraints.getLobHierarchy() != null
					&& constraints.getLobHierarchy().getLobHierAvailable() != null) {
				List<LOBHierAvailableItem> lobHierAvailable = constraints.getLobHierarchy().getLobHierAvailable();
				// create a JSF select item for each value
				for (LOBHierAvailableItem item : lobHierAvailable) {
					selectItemsList.add(new SelectItem(item.getHierOid(), item.getHierLabel()));
				}
			}
		
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for Plan Group hierarchy.
	 * @return the list of choices.
	 */
	private List<SelectItem> getPlanGroupHierarchyOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		
			selectItemsList.add(new SelectItem("", ""));
			if (constraints != null && constraints.getLobHierarchy() != null
					&& constraints.getLobHierarchy().getGrpHierAvailable() != null) {				
				// create a JSF select item for each value
				for (int i = 0; i < constraints.getLobHierarchy().getGrpHierAvailable().size(); i++) {
					selectItemsList.add(new SelectItem(constraints.getLobHierarchy().getGrpHierAvailable().get(i).getHierOid(),
							constraints.getLobHierarchy().getGrpHierAvailable().get(i).getHierLabel()));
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
		LOBHierarchyConstraintsSourceInfo sourceLOBHierarchy = new LOBHierarchyConstraintsSourceInfo();
		sourceLOBHierarchy.setLOBHierCompOid(company);
		sourceLOBHierarchy.setLOBDetailLevel("grp");
		sourceLOBHierarchy.setLOBHierSelectedOid("");
		sourceInfo.setSourceLOBHierarchy(sourceLOBHierarchy);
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
	 * Value Change Event for the Hierarchy Type changed by user.
	 */
	public void onHierarchyTypeChange(ValueChangeEvent event) {
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			 event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			 event.queue();
			 return;
		}
		if(event.getNewValue() != null && !((String)event.getNewValue()).equals("")) {
			setFieldChangeInd(true);
		} 
		setTreeRendered(false);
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
		cacheExpandedNodesKey.clear();
	}
	
	/**
	 * Build list of choices for Detail Level.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDetailLevelOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		if (constraints != null && constraints.getLobHierarchy() != null
				&& constraints.getLobHierarchy().getDetailLevels() != null) {
			List<LOBHierarchyDetailLevel> detailLevels = constraints.getLobHierarchy().getDetailLevels();
			// create a JSF select item for each value
			for (LOBHierarchyDetailLevel detailLevel : detailLevels) {
				selectItemsList.add(new SelectItem(detailLevel.getCode(), detailLevel.getDisplay()));
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Build Tree Root Node
	 */
	private void buildTreeRootNode() {
		
		String selectedHierLabel = null;
		String selectedHierId = null;
		
		if(getHierarchyType() != null && getHierarchyType().trim().equals("L")) {
			selectedHierId = getHierarchy();
			List<LOBHierAvailableItem> lobHierAvailable = constraints.getLobHierarchy().getLobHierAvailable();
			if(lobHierAvailable != null){
				for (LOBHierAvailableItem item : lobHierAvailable) {
					if(item.getHierOid().equalsIgnoreCase(getHierarchy())){
						selectedHierLabel = item.getHierLabel();
					}
				}
			}
		} else if (getHierarchyType() != null && getHierarchyType().trim().equals("G")) {
			selectedHierId = getHierarchy();
			List<GRPHierAvailableItem> grpHierAvailable = constraints.getLobHierarchy().getGrpHierAvailable();
			if(grpHierAvailable != null){
				for (GRPHierAvailableItem item : grpHierAvailable) {
					if(item.getHierOid().equalsIgnoreCase(getHierarchy())){
						selectedHierLabel = item.getHierLabel();
					}
				}
			}
		}
		
		if(selectedHierId != null && selectedHierLabel != null) {
			DefaultTreeNode root = new DefaultTreeNode();
			// Set the Root Hierarchy node
			HierarchyNodeData rootData = new HierarchyNodeData(selectedHierId, selectedHierLabel, HierarchyNodeData.LOB_HIERARCHY);
			DefaultTreeNode hierNode = new DefaultTreeNode(HierarchyNodeData.LOB_HIERARCHY, rootData, root);
			// If the node has children, then add the dummy child to indicate that it is not the leaf node.
			// The children of the node will be retrieved later on during the expansion of this node.
			HierarchyHelper.addDummyChildNode(hierNode);
			rootData.setHasChildren(true);
			// If the hierarchy node has been selected earlier, then check the
			// checkbox corresponding to the hierarchy node.
			if (constraints.getLobHierarchy().getLobHierFlagged() != null) {
				for (int j = 0; j < constraints.getLobHierarchy().getLobHierFlagged().size(); j++) {
					if (constraints.getLobHierarchy().getLobHierFlagged().get(j).getSelectedOid().equals(rootData.getNodeKey())) {
						rootData.setChecked(true);
					}
				}
			}
			setTreeModel(root);
			setTreeRendered(true);
		}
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
	private void fetchChildNodes(TreeNode parentNode, String firstNodeIndex){
		
		Plan request = (Plan) getBean("plan");
		PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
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
		
		request.setUserAuthRequest(buildUserAuthRequestObjParam());
		request.setPlanRequest(planRequest);
		try {
			// Invoke Plan Construction Expand Hierarchy Web Service which returns the child node/nodes
			Plan response = (Plan) getStub().process(request);
			if (response != null && response.getPlanResponse() != null) {
				addChildNodes(parentNode, response.getPlanResponse().getLobHierReturn(), Long.valueOf(lastRowIndex).toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
	}

	/**
	 * Adding the child nodes on the expansion of the parent node.
	 * 
	 * @param parentNode
	 * 		  node in which child nodes needs to be appended as its subordinates
	 * @param LOBHierarchyReturn
	 * 		  contains an array which have the list of all child nodes to be appended
	 * @param lastNodeIndex
	 * 		  Maximum Index of the node which could be fetched.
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
					//child.addChild("0", new TreeNodeImpl<HierarchyNodeData>());
					HierarchyHelper.addDummyChildNode(child);
					data.setHasChildren(true);
				}
				// If the node has been selected earlier, then check the
				// checkbox corresponding to this node.
				if (constraints.getLobHierarchy().getLobHierFlagged() != null) {
					for (int j = 0; j < constraints.getLobHierarchy().getLobHierFlagged().size(); j++) {
						if (constraints.getLobHierarchy().getLobHierFlagged().get(j).getSelectedOid().equals(data.getNodeKey())) {
							data.setChecked(true);
						}
					}
				}
			} // End For loop.
			
			if (lobHierReturn.getMoreIndicator() != null && lobHierReturn.getMoreIndicator().equalsIgnoreCase("yes")) {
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
			if (constraints != null && constraints.getLobHierarchy() != null) {
				selectedEntries.clear();
				selectedEntries.addAll(constraints.getLobHierarchy().getLobHierFlagged());
			}
		} else if (getFromPlanProd().equalsIgnoreCase("N")) {
			buildSelectedEntriesList();
		}
		
		if (selectedEntries.size() == 0)
			errorUtil.addBundleMessage("no_records_selected");
		
		return null;
	}
	
	/**
	 * Build the list of all the selected entries.
	 */
	private void buildSelectedEntriesList() {
		selectedEntries.clear();
		// Add the selected hierarchy child nodes 
		List<DefaultTreeNode> selectedNodes = getSelectedCheckboxes();
		if(selectedNodes != null) {
			for (TreeNode treeNode : selectedNodes) {
				LOBHierFlaggedSelectedItem selectedItem = new LOBHierFlaggedSelectedItem();
				HierarchyNodeData data = (HierarchyNodeData) treeNode.getData();
				if(data != null) {
					selectedItem.setSelectedOid(data.getNodeKey());
					selectedItem.setSelectedLabel(data.getNodeLabel());
					selectedEntries.add(selectedItem);
				}
			}
		}
		
		// Now check whether the preselected values are already added in the list, if not then add those
		// selected values in the list as well.
		if(constraints != null && constraints.getLobHierarchy() != null && constraints.getLobHierarchy().getLobHierFlagged() != null) {
			boolean isAdded = false;
			for (int i = 0; i < constraints.getLobHierarchy().getLobHierFlagged().size(); i++) {
				for (LOBHierFlaggedSelectedItem selectedItem : selectedEntries) {
					if(constraints.getLobHierarchy().getLobHierFlagged().get(i).getSelectedOid().equals(selectedItem.getSelectedOid())) {
						isAdded = true;
						break;
					}
				} // End Inner For loop.
				if (!isAdded) {
					// Check whether the selected value is present in the hierarchy or not. If not added yet
					// add the selected value in the selected list.
					if (searchNode(treeModel, constraints.getLobHierarchy().getLobHierFlagged().get(i).getSelectedOid()) == null)
						selectedEntries.add(constraints.getLobHierarchy().getLobHierFlagged().get(i));
				}
			}  // End Outer For loop.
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
	 * Submits all the changes done in the virtual hierarchy(Target Tree)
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
			
			LOBHierarchyConstraintsSourceInfo lobHierarchySourceInfo = new LOBHierarchyConstraintsSourceInfo();
			lobHierarchySourceInfo.setLOBHierCompOid(getCompany());
			lobHierarchySourceInfo.setLOBHierSelectedOid(getHierarchy());
			lobHierarchySourceInfo.setLOBDetailLevel(getDetailLevel());
			
			// Call the buildSelectedEntriesList function to build the list of selected entries.
			buildSelectedEntriesList();
			if (selectedEntries != null && selectedEntries.size() > 0) {
				List<String> selectedNodes = new ArrayList<String>();
				for (LOBHierFlaggedSelectedItem entry : selectedEntries) {
					selectedNodes.add(entry.getSelectedOid());
				}
				lobHierarchySourceInfo.setLobHierFlagged(selectedNodes);
				selectedEntries.clear();
			}
			
			sourceInfo.setSourceLOBHierarchy(lobHierarchySourceInfo);
			
			PlanRequest planRequest = (PlanRequest) getBean("planRequest");
			planRequest.setSourceInfo(sourceInfo);
			planRequest.setTransRefGUID("PlanCons");
			planRequest.setTransSubType("constraints");
			request.setPlanRequest(planRequest);
			try {
				// Invoke Plan Production Constraints Web Service
				Plan response = (Plan) getStub().process(request);
				if (response != null && response.getPlanResponse() != null) {
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					setConstraints(response.getPlanResponse().getConstraints());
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
		
		if((getHierarchyType() == null || getHierarchyType().trim().equals(""))) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_hierarchyType"));
		}
		
		if((getHierarchy() == null || getHierarchy().trim().equals(""))) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_hierarchy"));
		}
		
		if(getDetailLevel() == null || getDetailLevel().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_detail_level"));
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
