package com.csc.fsg.life.webapp.pplus.hierarchy;

import static com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.REPORT_EFF_DATE;
import static com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.REPORT_PRODUCER_KEY;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jakarta.faces.event.ActionEvent;
import jakarta.faces.model.SelectItem;

import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.pplus.arch.bo.HieruplModel;
import com.csc.fsg.life.pplus.arch.bo.HieruplModelImpl;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0180, PPLUS-665, PPLUS-664, PPLUS-1957, PPLUSDEV-8566, T0247 */

/**
 * Container for data associated with display of a hierarchy tree in the
 * Hierarchy Management page.
 */
public class HierarchyTreeView
	implements Serializable
{
	private static final long serialVersionUID = 9043282745652932531L;

	private FacesErrorUtil errorUtil = null;
	private HierarchyTreeViewHost viewHost;

	private String taxId = null;
	private String name = null;
	private String id = null;
	private String profile = null;

	private Map<String, List<String>> matchingAgreements = null;
	private TreeNode treeModel = null;
	private TreeNode selectedNode = null;
	private Collection<TreeNode> checkedNodes = null;

	private HierarchyChangeHistoryView moveHistory = null;
	private TreeNode lastLocatedNode = null;
	private boolean nodeSelected;
	
	/**
	 * Constructor.
	 */
	HierarchyTreeView(HierarchyTreeViewHost viewHost, FacesErrorUtil errorUtil)
	{
		this.viewHost = viewHost;
		this.errorUtil = errorUtil;
	}

	/**
	 * @return Current value of the property <em>taxId</em>.
	 */
	public String getTaxId()
	{
		return taxId;
	}

	/**
	 * @param taxId
	 *        New value of the property <em>taxId</em>.
	 */
	public void setTaxId(String taxId)
	{
		this.taxId = taxId;
	}

	/**
	 * @return Current value of the property <em>name</em>.
	 */
	public String getName()
	{
		return name;
	}

	/**
	 * @param name
	 *        New value of the property <em>name</em>.
	 */
	public void setName(String name)
	{
		this.name = name;
	}

	/**
	 * @return Current value of the property <em>id</em>.
	 */
	public String getId()
	{
		return id;
	}

	/**
	 * @param id
	 *        New value of the property <em>id</em>.
	 */
	public void setId(String id)
	{
		this.id = id;
	}

	/**
	 * @return Current value of the property <em>profile</em>.
	 */
	public String getProfile()
	{
		return profile;
	}

	/**
	 * @param profile
	 *        New value of the property <em>profile</em>.
	 */
	public void setProfile(String profile)
	{
		this.profile = profile;
	}

	/**
	 * Reset the current value of the property <em>profile</em>.
	 */
	public void clearProfile()
	{
		profile = null;
	}

	/**
	 * Set value of <em>matchingAgreements</em>, which represents a collection
	 * of all agent ids matching the search criteria, each along with full list
	 * of corresponding profiles.
	 */
	void setMatchingAgreements(Map<String, List<String>> matchingAgreements)
	{
		this.matchingAgreements = matchingAgreements;
	}

	/**
	 * @return A flag indicating whether the corresponding producer id dropdown
	 *         should be rendered.
	 */
	public boolean isIdSelectRendered()
	{
		return matchingAgreements != null && matchingAgreements.size() > 0;
	}

	/**
	 * @return A flag indicating whether the corresponding producer profile
	 *         dropdown should be rendered.
	 */
	public boolean isProfileSelectRendered()
	{
		return isIdSelectRendered();
	}

	/**
	 * @return Current value of the property <em>moveHistory</em>.
	 */
	public HierarchyChangeHistoryView getMoveHistory()
	{
		return moveHistory;
	}

	/**
	 * @return Current value of the property <em>idOptions</em>, which
	 *         represents a list of options for the Producer ID dropdown.
	 */
	public List<SelectItem> getIdOptions()
	{
		List<SelectItem> idOptions = new ArrayList<SelectItem>();
		idOptions.add(new SelectItem(""));

		if (matchingAgreements != null)
			for (String id : matchingAgreements.keySet())
				idOptions.add(new SelectItem(id));

		return idOptions;
	}

	/**
	 * @return Current value of the property <em>profileOptions</em>, which
	 *         represents a list of options for the Producer Profile dropdown.
	 */
	public List<SelectItem> getProfileOptions()
	{
		List<SelectItem> profileOptions = new ArrayList<SelectItem>();
		profileOptions.add(new SelectItem(""));

		if (matchingAgreements != null && StringUtils.hasText(id))
		{
			List<String> profiles = matchingAgreements.get(id);
			if (profiles != null)
				for (String profile : profiles)
					profileOptions.add(new SelectItem(profile));
		}

		return profileOptions;
	}

	/**
	 * @return Current value of the property <em>lastLocatedNodeData</em>.
	 */
	public HierarchyNodeData getLastLocatedNodeData()
	{
		if (lastLocatedNode == null)
		{
			HieruplModel model = new HieruplModelImpl();
			HierarchyNodeKey key = new HierarchyNodeKey(model);
			return new HierarchyNodeData(key, model, null);
		}
		else
		{
			return (HierarchyNodeData) lastLocatedNode.getData();
		}
	}

	/**
	 * @return Current value of the property <em>treeModel</em>.
	 */
	public TreeNode getTreeModel()
	{
		return treeModel;
	}

	/**
	 * @param treeModel
	 *        New value of the property <em>treeModel</em>.
	 */
	void setTreeModel(TreeNode treeModel)
	{
		this.treeModel = treeModel;
	}
	
	/**
	 * @return Current value of the property <em>selectedNode</em>.
	 */
	public TreeNode getSelectedNode()
	{
		return selectedNode;
	}

	/**
	 * @param selectedNode
	 *        New value of the property <em>selectedNode</em>.
	 */
	public void setSelectedNode(TreeNode selectedNode)
	{
		this.selectedNode = selectedNode;
	}

	/**
	 * If tree representated by this object is null, then <em>newBranch</em>
	 * will become the tree. Otherwise, the entire producer structure of
	 * <em>newBranch</em> will be attached to the top of the existing tree.
	 */
	void appendTreeModel(TreeNode newBranch)
	{
		if (treeModel == null)
		{
			treeModel = newBranch;
		}
		else
		{
			TreeNode treeCompanyNode = (TreeNode) treeModel.getChildren().get(0);
			TreeNode branchCompanyNode = (TreeNode) newBranch.getChildren().get(0);

			@SuppressWarnings("unchecked")
			Iterator<TreeNode> i = branchCompanyNode.getChildren().iterator();
			while (i.hasNext())
			{
				TreeNode childNode = i.next();
				childNode.setParent(treeCompanyNode);
				treeCompanyNode.getChildren().add(childNode);
			}
		}
	}

	/**
	 * @return A flag indicating whether the source hierarchy tree should be
	 *         rendered.
	 */
	public boolean isTreeRendered()
	{
		return treeModel != null;
	}

	/**
	 * @return Text to be used as title of displayed hierarchy tree.
	 */
	public String getTreeViewLabel(StringBuffer buf)
	{
		if (treeModel == null)
			return "";

		String companyCode = viewHost.getCompanyCode();
		if (companyCode != null)
			buf.append(companyCode.trim().toUpperCase());

		buf.append('|');
		if (id != null)
			buf.append(id.trim().toUpperCase());

		buf.append('|');
		if (profile != null)
			buf.append(profile.trim().toUpperCase());

		buf.append('|');
		Date effectiveDate = viewHost.getEffectiveDate();
		if (effectiveDate != null)
		{
			DateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
			buf.append(formatter.format(effectiveDate));
		}

		return buf.toString();
	}
	
	/**
	 * @return Text to be used as title of displayed Source hierarchy tree.
	 */
	public String getSourceTreeViewLabel()
	{
		StringBuffer buf = new StringBuffer();
		String treeViewLabel = "Source Search Info: "+getTreeViewLabel(buf);
		return treeViewLabel;
	}
	
	/**
	 * @return Text to be used as title of displayed Target hierarchy tree.
	 */
	public String getTargetTreeViewLabel()
	{
		StringBuffer buf = new StringBuffer();
		String treeViewLabel = "Target Search Info: "+getTreeViewLabel(buf);
		return treeViewLabel;
	}

	/**
	 * @return <code>true</code> if a node is selected, otherwise
	 *         <code>false</code>.
	 */
	public boolean isNodeSelected(){
		if (selectedNode != null)
			return true;
		return false;
	}
	
	/**
	 * @param nodeSelected the nodeSelected to set
	 */
	public void setNodeSelected(boolean nodeSelected) {
		this.nodeSelected = nodeSelected;
	}
	
	/**
	 * @return Selected Node Name.
	 */
	public String getSelectedNodeName() {
		if (selectedNode != null) {
			if (((HierarchyNodeData)selectedNode.getData()).getNodeFace().toString().equals(HierarchyNodeData.NodeFaceType.COMPANY.toString()))
				return ((HierarchyNodeData)selectedNode.getData()).getNodeLabel();
			else if (((HierarchyNodeData)selectedNode.getData()).getNodeFace().toString().equals(HierarchyNodeData.NodeFaceType.AGENT.toString()))
				return ((HierarchyNodeData)selectedNode.getData()).getNodeAgentName();
		}
		return null;
	}
	
	/**
	 * 
	 * @return <code>true</code> if properties menu needs to be rendered,
	 *         otherwise <code>false</code>.
	 */
	public boolean isPropertiesMenuRendered() {
		if (selectedNode != null && ((HierarchyNodeData)selectedNode.getData()).getNodeFace().toString().equals(HierarchyNodeData.NodeFaceType.COMPANY.toString()))
			return false;
		return true;
	}

	/**
	 * @return A flag indicating whether the node selector (i.e. checkboxes) in
	 *         any node of the source hierarchy tree has been checked.
	 */
	public boolean isAtLeastOneSourceTreeCheckboxChecked() {
		Collection<TreeNode> checkedSourceTreeNodes = viewHost.getSourceTreeCheckedNodes();
		return checkedSourceTreeNodes != null && checkedSourceTreeNodes.size() > 0;
	}
	
	/**
	 * @return Current value of the property <em>checkedNodes</em>.
	 */
	public Collection<TreeNode> getCheckedNodes() {
		Collection<TreeNode> checkedNodesCopy = new ArrayList<TreeNode>();
		if (checkedNodes != null)
			checkedNodesCopy.addAll(checkedNodes);

		return checkedNodesCopy;
	}

	/**
	 * Build a collection of node data keys corresponding to nodes, whose
	 * checkboxes have been checked in the hierarchy tree reflecting this
	 * object.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String copyCheckboxes() {
		viewHost.clearAllLocationHighlights();

		lastLocatedNode = null;
		checkedNodes = new ArrayList<TreeNode>();
		
		if (treeModel != null) {
			HierarchyNodeData rootData = (HierarchyNodeData) treeModel.getData();
			if (rootData != null && rootData.isChecked())
				checkedNodes.add(treeModel);
			
			buildCheckedNodesList(treeModel.getChildren());
		}
		if (checkedNodes.isEmpty())
			errorUtil.addBundleMessage("no_nodes_checked");

		return null;
	}
	
	/**
	 * Traverses all children of the tree and adds them to checkedNodes list if
	 * they are checked.
	 * 
	 * @param children
	 *            the children to traverse, <code>NOT NULL</code>
	 */
	private void buildCheckedNodesList(List<TreeNode> children) {
		for (TreeNode treeNode : children) {
			HierarchyNodeData nodeData = (HierarchyNodeData) treeNode.getData();
			if (nodeData.isChecked())
				checkedNodes.add(treeNode);
			if (!treeNode.isLeaf() && treeNode.getChildren() != null)
				buildCheckedNodesList(treeNode.getChildren());
		}
	}
	
	/**
	 * Uncheck all checkboxes in the hierarchy tree reflecting this object.
	 */
	void clearCheckboxes()
	{
		checkedNodes = null;
		HierarchyNodeData rootData = (HierarchyNodeData) treeModel.getData();
		if (rootData != null)
			rootData.setChecked(false);
		clearAllCheckboxes(treeModel.getChildren());
	}
	
	/**
	 * Traverses all children of the tree and uncheck all the checkboxes in the
	 * hierarchy tree.
	 * 
	 * @param children
	 *            the children to traverse, <code>NOT NULL</code>
	 */
	private void clearAllCheckboxes(List<TreeNode> children) {
		for (TreeNode treeNode : children) {
			HierarchyNodeData nodeData = (HierarchyNodeData) treeNode.getData();
			if (nodeData != null)
				nodeData.setChecked(false);
			if (!treeNode.isLeaf() && treeNode.getChildren() != null)
				clearAllCheckboxes(treeNode.getChildren());
		}
	}
	
	/**
	 * Clear all location highlights left over from a previous operation, in
	 * preparation for display of the <em>Locate</em> modal panel.
	 * 
	 * @param event
	 *            JSF-fired event encapsulating information related to the
	 *            user's action.
	 */
	public void clearLocationHighlights(ActionEvent event) {	
		lastLocatedNode = null;
		if (treeModel != null) {
			HierarchyNodeData rootData = (HierarchyNodeData) treeModel.getData();
			treeModel.setSelected(false);
			if (rootData != null)
				rootData.setLocated(false);
			clearAllLocationHighlights(treeModel.getChildren());
		}
	}
	
	/**
	 * Traverses all children of the tree and clear all location highlights.
	 * 
	 * @param children
	 *            the children to traverse, <code>NOT NULL</code>
	 */
	private void clearAllLocationHighlights(List<TreeNode> children) {

		for (TreeNode treeNode : children) {
			HierarchyNodeData nodeData = (HierarchyNodeData) treeNode.getData();
			treeNode.setSelected(false);
			if (nodeData != null)
				nodeData.setLocated(false);
			if (!treeNode.isLeaf() && treeNode.getChildren() != null)
				clearAllLocationHighlights(treeNode.getChildren());
		}
	}

	/**
	 * @return Tree model node corresponding to the key data supplied in
	 *         <em>key</em>.
	 */
	private TreeNode getModelNode(NodeShortKey key)
	{
		TreeNode modelNode = null;
		if (treeModel != null) {
			HierarchyNodeData rootData = (HierarchyNodeData) treeModel.getData();
			rootData.setLocated(false);
			
			if (rootData.getNodeId().equals(key.getKeyNodeId()))
				modelNode = treeModel;
			else 
				modelNode = findTreeNode(treeModel, key);

		}
		return modelNode;
	}
	
	/**
	 * Traverses all children of the tree and find the node corresponding to the
	 * key data supplied in <em>key</em>.
	 * 
	 * @param children
	 *            the children to traverse, <code>NOT NULL</code>
	 */
	private TreeNode findTreeNode(TreeNode node, NodeShortKey key) {
		TreeNode locatedNode = null;
		if (node != null) {
			List<TreeNode> children = treeModel.getChildren();
			for (TreeNode treeNode : children) {
				HierarchyNodeData nodeData = (HierarchyNodeData) treeNode.getData();
				if (nodeData != null) {
					if (nodeData.getNodeId().equals(key.getKeyNodeId()))
						return treeNode;
					else 
						if (!treeNode.isLeaf())
							locatedNode = findTreeNode(treeNode, key);
				}
				if (locatedNode != null)
					break;
			}
		}
		return locatedNode;
	}

	/**
	 * Respond to user clicking on the <em>Show All Subordinates</em> context
	 * menu item.
	 * 
	 * @param event
	 *            JSF-fired event encapsulating information related to the
	 *            user's action.
	 */
	public void showAllSubordinates(ActionEvent event) {
		if (selectedNode != null) {
			String keyProducerId = ((HierarchyNodeData)selectedNode.getData()).getModel().getAgentId();
			String keyProducerProfile = ((HierarchyNodeData)selectedNode.getData()).getModel().getAgentProfile();
			viewHost.downlineSearch(selectedNode, keyProducerId, keyProducerProfile);
			selectedNode.setExpanded(true);
		}
	}

	/**
	 * Respond to user's click on the <em>Locate</em> button.
	 * 
	 * @return A flag indicating whether the node to be located was found.
	 */
	boolean locate(HierarchyNodeKey key) {
		lastLocatedNode = null;
		return locateTreeNode(treeModel, key);
	}
	
	/**
	 * Traverses all children of the tree and locate the node corresponding to
	 * the key data supplied in <em>key</em>.
	 */
	private boolean locateTreeNode(TreeNode node, HierarchyNodeKey key) {
		
		if (node != null && node.getChildren() != null) {
			List<TreeNode> children = treeModel.getChildren();
			for (TreeNode treeNode : children) {
				HierarchyNodeData nodeData = (HierarchyNodeData) treeNode.getData();
				if (nodeData != null) {
					if (nodeData.getNodeKey().equalsAtBusinessLevel(key)) {
						nodeData.setLocated(true);
						treeNode.setSelected(true);
						treeNode.setExpanded(true);
						lastLocatedNode = treeNode;
						if (selectedNode != null) {
							selectedNode.setSelected(false);
							((HierarchyNodeData)selectedNode.getData()).setLocated(false);
							selectedNode = treeNode;
						}
						return true;
					} else {
						treeNode.setSelected(false);
						nodeData.setLocated(false);
					}
				}
				if (!treeNode.isLeaf()) {
					locateTreeNode(treeNode, key);
					if (lastLocatedNode != null)
						return true;
				}
					
			}
		}
		return false;
	}
	
	/**
	 * Respond to user clicking on the <em>Move History</em> context menu item.
	 * 
	 * @param event
	 *        JSF-fired event encapsulating information related to the user's
	 *        action.
	 */
	public void showMoveHistory(ActionEvent event) {
		if (selectedNode != null) {
			String keyProducerId = ((HierarchyNodeData)selectedNode.getData()).getModel().getAgentId();
			String keyProducerProfile = ((HierarchyNodeData)selectedNode.getData()).getModel().getAgentProfile();

			HieruplModel model = new HieruplModelImpl();
			model.setCompanyCode(viewHost.getCompanyCode().trim().toUpperCase());
			model.setAgentId(keyProducerId);
			model.setAgentProfile(keyProducerProfile);

			HierarchyNodeKey nodeKey = new HierarchyNodeKey(model);
			locate(nodeKey);

			// Retrieve history of the move of the node identified above,
			// and wrap it in the applicable presentation object.
			HierarchyChange move = viewHost.getChangeHistory(selectedNode);
			moveHistory = new HierarchyChangeHistoryView(move);
		}
	}

	/**
	 * Respond to user clicking on the <em>Properties</em> context menu item.
	 * 
	 * @param event
	 *        JSF-fired event encapsulating information related to the user's
	 *        action.
	 */
	public void showNodeProperties(ActionEvent event) {
		if (selectedNode != null) {
			String keyProducerId = ((HierarchyNodeData)selectedNode.getData()).getModel().getAgentId();
			String keyProducerProfile = ((HierarchyNodeData)selectedNode.getData()).getModel().getAgentProfile();
			HieruplModel model = new HieruplModelImpl();
			model.setCompanyCode(viewHost.getCompanyCode().trim().toUpperCase());
			model.setAgentId(keyProducerId);
			model.setAgentProfile(keyProducerProfile);

			HierarchyNodeKey nodeKey = new HierarchyNodeKey(model);
			locate(nodeKey);
		}
	}

	/**
	 * Respond to user clicking on the <em>Print Tree Hierarchy</em> context
	 * menu item.
	 * 
	 * @param event
	 *            JSF-fired event encapsulating information related to the
	 *            user's action.
	 */
	public void printHierarchyTree(ActionEvent event) {
		if (selectedNode != null) {
			DefaultTreeNode printRoot = cloneBranch(selectedNode);
			PPlusUserContext userContext = (PPlusUserContext) viewHost.getUserContext();
			userContext.setUserData(printRoot);
		}
	}

	/**
	 * @return A deep copy of the hierarchy tree branch rooted at
	 *         <em>source</em>.
	 */
	private DefaultTreeNode cloneBranch(TreeNode source) {
		if (source == null)
			return null;

		HierarchyNodeData sourceData = (HierarchyNodeData) source.getData();
		HierarchyNodeKey copyKey = new HierarchyNodeKey(sourceData.getNodeKey());
		HierarchyNodeData copyData = new HierarchyNodeData(copyKey, sourceData);

		DefaultTreeNode copyNode = new DefaultTreeNode();
		copyNode.setData(copyData);
		copyNode.setExpanded(true);
		copyNode.setType(HierarchyNodeData.NodeFaceType.AGENT.toString());

		@SuppressWarnings("unchecked")
		Iterator<TreeNode> children = source.getChildren().iterator();
		while (children.hasNext())
		{
			TreeNode child = children.next();
			TreeNode childCopy = cloneBranch(child);
			childCopy.setExpanded(true);
			childCopy.setParent(copyNode);
			copyNode.getChildren().add(childCopy);
		}

		return copyNode;
	}

	/**
	 * Respond to user clicking on the <em>Print Entire Hierarchy</em> context
	 * menu item.
	 * 
	 * @param event
	 *            JSF-fired event encapsulating information related to the
	 *            user's action.
	 */
	public void printEntireHierarchy(ActionEvent event) {
		if (selectedNode != null) {
			HierarchyNodeData selectedData = (HierarchyNodeData) selectedNode.getData();
			HierarchyNodeKey selectedKey = new HierarchyNodeKey(selectedData.getNodeKey());

			// Build report input parameters.
			HashMap<String, Object> parameterMap = new HashMap<String, Object>();
			parameterMap.put(REPORT_PRODUCER_KEY, selectedKey);
			parameterMap.put(REPORT_EFF_DATE, viewHost.getEffectiveDate());

			// Put report input parameters in user context, for the report generator
			// to access.
			PPlusUserContext userContext = (PPlusUserContext) viewHost.getUserContext();
			userContext.setUserData(parameterMap);
		}
	}

	/**
	 * Copy each of those nodes in the source hierarchy tree, whose checkboxes
	 * have been checked when the <em>Copy</em> button was pressed, to the
	 * location indicated by node attributes submitted along with the given
	 * <em>event</em>.
	 */
	public void pasteCheckedSourceNodes(ActionEvent event) {
		viewHost.clearAllLocationHighlights();
		lastLocatedNode = null;

		Collection<TreeNode> checkedSourceTreeNodes = viewHost.getSourceTreeCheckedNodes();
		if (selectedNode != null) {
			TreeNode pasteTarget = selectedNode;
			try {
				// Validate the change.
				editProposedChange(checkedSourceTreeNodes, pasteTarget);

				// Copy pasted nodes into their new location.
				for (TreeNode node : checkedSourceTreeNodes) {
					HierarchyChange change = new HierarchyChange(errorUtil);
					change.execute(node, pasteTarget, checkedSourceTreeNodes);
					viewHost.saveChange(change);
				}
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
			}
		}
	}

	void editProposedChange(Collection<TreeNode> newChildren, TreeNode newParent)
			throws BusinessObjectException {
		HierarchyNodeData newParentData = (HierarchyNodeData) newParent.getData();
		HierarchyNodeKey newParentKey = newParentData.getNodeKey();
		int newParentLevel = newParentData.getModel().getHierarchyLevel().intValue();

		for (TreeNode newChild : newChildren)
		{
			// Change is not allowed if the superior of the producer in the source
			// node is the same as the superior of the producer corresponding to the target node.
			TreeNode oldParent = newChild.getParent();
			HierarchyNodeData oldParentData = (HierarchyNodeData) oldParent.getData();
			HierarchyNodeKey oldParentKey = oldParentData.getNodeKey();

			if (newParentKey.equalsAtBusinessLevel(oldParentKey))
			{
				BusinessMessage msg = new BusinessMessage(errorUtil.getMessage("invalid_change_same_superiors"));
				throw new BusinessObjectException(msg);
			}

			HierarchyNodeData newChildData = (HierarchyNodeData) newChild.getData();
			HierarchyNodeKey newChildKey = newChildData.getNodeKey();

			// Change is not allowed if a node with producer matching that in the
			// source node is already a child of the target node.
			@SuppressWarnings("unchecked")
			//Iterator<Map.Entry<HierarchyNodeKey, TreeNode>> existingChildrenIterator = newParent.getChildren();
			Iterator<TreeNode> existingChildrenIterator = newParent.getChildren().iterator();
			while (existingChildrenIterator.hasNext())
			{
				TreeNode existingChild = existingChildrenIterator.next();
				HierarchyNodeData existingChildData = (HierarchyNodeData) existingChild.getData();
				HierarchyNodeKey existingChildKey = existingChildData.getNodeKey();

				if (newChildKey.equalsAtBusinessLevel(existingChildKey))
				{
					BusinessMessage msg = new BusinessMessage(errorUtil.getMessage("invalid_change_subordinate_exists"));
					throw new BusinessObjectException(msg);
				}
			}

			// Hierarchy level of a producer in a child node must be less than
			// that of a producer in its parent node.
			int newChildLevel = newChildData.getModel().getHierarchyLevel().intValue();
			if (newChildLevel >= newParentLevel)
			{
				BusinessMessage msg = new BusinessMessage(errorUtil.getMessage("invalid_change_wrong_level"));
				throw new BusinessObjectException(msg);
			}
		}
	}
	
	/**
	 * 
	 * @param searchRoot
	 * @param rowKey
	 * @return
	 */
	public TreeNode findTreeNodeByNodePath(TreeNode searchRoot, String rowKey) {
		if (rowKey == null) {
			return null;
		}
		String[] paths = rowKey.split("_");

		if (paths.length == 0)
			return null;

		int childIndex = Integer.parseInt(paths[0]);
		searchRoot = (TreeNode) searchRoot.getChildren().get(childIndex);

		if (paths.length == 1) {
			return searchRoot;
		} else {
			String relativeRowKey = rowKey.substring(rowKey.indexOf("_") + 1);

			return findTreeNodeByNodePath(searchRoot, relativeRowKey);
		}
	}

	/**
	 * Clear all user input, search results, and tree contents from this
	 * Hierarchy Tree view.
	 */
	void clearView()
	{
		taxId = null;
		name = null;
		id = null;
		profile = null;
		matchingAgreements = null;
		treeModel = null;
		checkedNodes = null;
		lastLocatedNode = null;
	}
	
	/**
	 * Container for key data related to a selected tree node.
	 */
	private class NodeShortKey
		implements Serializable
	{
		private static final long serialVersionUID = 7840457366327684892L;

		private String keyNodeId = null;
		private String keyProducerId = null;
		private String keyProducerProfile = null;

		/**
		 * Constructor.
		 */
		private NodeShortKey(String keyNodeId, String keyProducerId, String keyProducerProfile)
		{
			this.keyNodeId = keyNodeId;
			this.keyProducerId = keyProducerId;
			this.keyProducerProfile = keyProducerProfile;
		}

		/**
		 * @return Current value of the property <em>keyNodeId</em>.
		 */
		private String getKeyNodeId()
		{
			return keyNodeId;
		}

		/**
		 * @return Current value of the property <em>keyProducerId</em>.
		 */
		private String getKeyProducerId()
		{
			return keyProducerId;
		}

		/**
		 * @return Current value of the property <em>keyProducerProfile</em>.
		 */
		private String getKeyProducerProfile()
		{
			return keyProducerProfile;
		}
	}
}
