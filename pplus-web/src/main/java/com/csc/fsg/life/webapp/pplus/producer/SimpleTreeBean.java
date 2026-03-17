package com.csc.fsg.life.webapp.pplus.producer;

import java.util.Map;
import java.util.TreeMap;

import jakarta.faces.FacesException;

import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;

import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0180 */

public class SimpleTreeBean {

	private TreeNode rootNode = null;
	private String nodeTitle;

	private void addNodes(String path, TreeNode node, Map<String, AuthorityNodeData> treeMap) {

		boolean end = false;
		int counter = 1;
		while (!end) {
			String key = path != null ? path + '.' + counter : String.valueOf(counter);
			AuthorityNodeData value = treeMap.get(key);
			if (value != null) {
				DefaultTreeNode nodeImpl = new DefaultTreeNode(value.getNodeFace().toString(), value, node);
				addNodes(key, nodeImpl, treeMap);
				selectNode(nodeImpl);
				counter++;
			} else {
				end = true;
			}
		}
	}
	
	private void selectNode(DefaultTreeNode nodeImpl) {
		TreeNode selectedNode = (TreeNode)FacesUtils.getSessionAttribute("selectedNode");
		if (selectedNode != null) { 
			if (((AuthorityNodeData)selectedNode.getData()).getValue().equals(((AuthorityNodeData)nodeImpl.getData()).getValue())) {
				nodeImpl.setSelected(true);
				nodeImpl.getParent().setExpanded(true);
				FacesUtils.removeSessionAttribute("selectedNode");
			}
		}
	}
	
	private void loadTree() {
		try {
			Map <String, AuthorityNodeData>nodeTree = (TreeMap<String, AuthorityNodeData>)FacesUtils.getSessionAttribute("licMap");
			rootNode = new DefaultTreeNode();
			addNodes(null, rootNode, nodeTree);
		} catch (Exception e) {
			throw new FacesException(e.getMessage(), e);
		}
	}

	public TreeNode getTreeNode() {
		if (rootNode == null) {
			loadTree();
		}
		return rootNode;
	}

	public String getNodeTitle() {
		return nodeTitle;
	}

	public void setNodeTitle(String nodeTitle) {
		this.nodeTitle = nodeTitle;
	}	
}
