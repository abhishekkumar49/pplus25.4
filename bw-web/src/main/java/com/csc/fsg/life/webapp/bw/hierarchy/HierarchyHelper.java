package com.csc.fsg.life.webapp.bw.hierarchy;

import java.util.Iterator;

import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;

/* Modifications:T0180, ENH1281, T0247 */

/**
 * Utility class for helper methods which operates on the Tree in the Hierarchy Page.
 **/
public class HierarchyHelper {
	

	public static void addDummyChildNode(TreeNode parentNode) {
		new DefaultTreeNode(parentNode.getType(), new HierarchyNodeData(HierarchyNodeData.DUMMY_CHILD_NODE_KEY, "", parentNode.getType()), parentNode);
	}
	
	public static void removeAllChild(TreeNode parentNode, String key) {
		Iterator<TreeNode> children = parentNode.getChildren().iterator();
		while (children.hasNext()) {
			TreeNode child = children.next();
			HierarchyNodeData childData = (HierarchyNodeData) child.getData();
			if (childData.getNodeKey().equals(key)) {
				children.remove();
			}
			removeAllChild(child, key);
		}
		
	}
	
	public static void removeChild(TreeNode parentNode, String key) {
		Iterator<TreeNode> children = parentNode.getChildren().iterator();
		while (children.hasNext()) {
			HierarchyNodeData childData = (HierarchyNodeData) children.next().getData();
			if (childData.getNodeKey().equals(key)) {
				children.remove();
				break;
			}
		}
	}
	
	public static TreeNode findTreeNode(TreeNode searchRoot, String rowKey) {
		if (rowKey == null) {
			return null;
		}
		String[] paths = rowKey.split("_");

		if (paths.length == 0)
			return null;

		int childIndex = Integer.parseInt(paths[0]);
		searchRoot = (TreeNode)searchRoot.getChildren().get(childIndex);

		if (paths.length == 1) {
			return searchRoot;
		} else {
			String relativeRowKey = rowKey.substring(rowKey.indexOf("_") + 1);

			return findTreeNode(searchRoot, relativeRowKey);
		}
	}
}
