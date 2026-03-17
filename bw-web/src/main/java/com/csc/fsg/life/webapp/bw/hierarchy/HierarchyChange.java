package com.csc.fsg.life.webapp.bw.hierarchy;

import java.io.*;
import java.util.*;

import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.webapp.util.*;

/* Modifications:T0180, ENH1281 */

/**
 * An instance of this class represents one hierarchy change
 */
public class HierarchyChange
	implements Serializable
{
	private static final long serialVersionUID = 946678734651231977L;

	private FacesErrorUtil errorUtil = null;
	
	private TreeNode sourceTreeNode = null;
	private TreeNode targetTreeNode = null;
	private Collection<TreeNode> multipleTreeNodes = null;

	private String result = null;
	private String message = null;
	private boolean isSuccessfullyCompleted = false;
	private boolean includeSubordinates = false;
	private int typeOfChange;
	
	public static final int LEFT_TO_RIGHT      = 0;
	public static final int RIGHT_TO_LEFT      = 1;
	public static final int RIGHT_TO_RIGHT     = 2;
	

	/**
	 * Constructor.
	 */
	HierarchyChange(FacesErrorUtil errorUtil)
	{
		this.errorUtil = errorUtil;
	}

	/**
	 * @return A flag indicating whether this change is empty, i.e. it has never
	 *         been executed, or already been rolled back.
	 */
	private boolean isEmpty()
	{
		return sourceTreeNode == null || targetTreeNode == null;
	}

	/**
	 * Execute transfer of one tree node from the source hierarchy tree to the
	 * target hierarchy tree node. The source node is not physically removed
	 * from the source tree, but only flagged as already changed. This has a
	 * two-fold consequence: it is rendered using different graphic
	 * representation, as well as incapable of any future changes, whether by
	 * drag-and-drop, or copy-and-paste.<br>
	 * At the end of the change just enough information is stored to support a
	 * possible subsequent reversal.
	 * 
	 * @param source
	 *        This is the tree node, which is being transferred to the target
	 *        hierarchy tree. At business level, this node represents an
	 *        agency, whose superior is being changed.
	 * 
	 * @param newParent
	 *        This is the target hierarchy tree node, which will become a new
	 *        parent of <em>source</em>. At business level, this node represents
	 *        the new superior producer of the producer represented by
	 *        <em>source</em>.
	 * 
	 * @param sourceNodesNotToCopy
	 *        A collection of source tree nodes, which are not to be flagged as
	 *        participating in this change. Any descendants of <em>source</em>,
	 *        which are included in this collection, will have their own
	 *        instances of <em>HierarchyChange</em> created, and thus will
	 *        participate in those changes.
	 */
	void execute(TreeNode source, TreeNode newParent, Collection<TreeNode> sourceNodesNotToCopy, boolean copyChildNodes)
		throws BusinessObjectException
	{
		if (!isEmpty())
		{
			BusinessMessage msg = new BusinessMessage(errorUtil.getMessage("change_already_executed"));
			throw new BusinessObjectException(msg);
		}
		
		//HierarchyNodeData sourceData = (HierarchyNodeData) source.getData();
		//sourceData.setMoved(true);
		// Set the dragged indicator to true, to indicate this is the dragged node in the source hierarchy
		//sourceData.setDragged(true);
		setDraggedAndMoved(source, copyChildNodes, true);
		
		setIncludeSubordinates(copyChildNodes);
		sourceTreeNode = source;
		
		targetTreeNode = copyNodeToTargetLocation(source, newParent, sourceNodesNotToCopy,copyChildNodes);
	}
	
	private void setDraggedAndMoved(TreeNode source, boolean copyChildNodes, boolean value) {
		HierarchyNodeData sourceData = (HierarchyNodeData) source.getData();
		sourceData.setMoved(value);
		// Set the dragged indicator to true, to indicate this is the dragged
		// node in the source hierarchy
		sourceData.setDragged(value);
		if (copyChildNodes) {
			String nodeKey = ((HierarchyNodeData) source.getData()).getNodeKey();
			if (source.getData() != null && nodeKey != null) {
				// First remove all the existing child nodes, if any, except the
				// dropped ones.
				if (source.getChildCount() > 0) {
					Iterator<TreeNode> childIter = source.getChildren().iterator();
					while (childIter.hasNext()) {
						TreeNode childNode = childIter.next();
						setDraggedAndMoved(childNode, copyChildNodes, value);
					}
				}
			}
		}
	}

	/**
	 * Copy <em>source</em> node into its new position as the last child of
	 * <em>target</em>. Then recursively iterate through all child nodes of
	 * <em>source</em>, and copy them into their respective positions as well.
	 * 
	 * @param source
	 *        The tree node, which is being copied
	 * 
	 * @param target
	 *        The tree node <em>source</em> is being copied to.
	 */
	private TreeNode copyNodeToTargetLocation(TreeNode source, TreeNode target, Collection<TreeNode> childNodesNotToCopy, boolean copyChildNodes)
	{
		HierarchyNodeData sourceData = (HierarchyNodeData) source.getData();
		HierarchyNodeData copyData = new HierarchyNodeData(sourceData.getNodeKey(), sourceData.getNodeLabel(),sourceData.getNodeFace());

		copyData.setMoved(true);
		copyData.setMovedOrDescendantOfMoved(true);
		// Set the dropped indicator to true, to indicate this is the dropped node in the Target Hierarchy
		copyData.setDroppedOrAdded(true);
		DefaultTreeNode copyNode = new DefaultTreeNode(copyData.getNodeFace(), copyData, target);
		
		if(copyChildNodes){
			@SuppressWarnings("unchecked")
			Iterator<TreeNode> children = source.getChildren().iterator();
			while (children.hasNext())
			{
				TreeNode child = children.next();
				if (childNodesNotToCopy != null && childNodesNotToCopy.contains(child))
					break;
				if(child.getData() != null){
					copyNodeToTargetLocation(child, copyNode, childNodesNotToCopy,copyChildNodes);
				}else{
					// Dummy child data was added in Source, so add dummy child in the copy of source node as well 
					HierarchyHelper.addDummyChildNode(copyNode);
				}
			}
		}
		return copyNode;
	}

	/**
	 * Reverse changes caused by this change from both hierarchy trees.
	 */
	void rollback()
		throws BusinessObjectException
	{
		if(multipleTreeNodes == null){
			if (isEmpty())
			{
				BusinessMessage msg = new BusinessMessage(errorUtil.getMessage("change_empty"));
				throw new BusinessObjectException(msg);
			}
			// Step 1: Restore node attributes in the source hierarchy tree.
			HierarchyNodeData sourceNodeData = (HierarchyNodeData) sourceTreeNode.getData();
			//sourceNodeData.setMoved(false);
			//sourceNodeData.setDragged(false);
			setDraggedAndMoved(sourceTreeNode, isIncludeSubordinates(), false);
			
			// Restore the node to its original Parent
			if(sourceNodeData.isHasChildren())
				restoreMovedNode(sourceTreeNode,null,true);
			
			// Step 2: Remove node from the target hierarchy tree
			HierarchyNodeData targetNodeData = (HierarchyNodeData) targetTreeNode.getData();
			targetNodeData.setMoved(false);
			targetNodeData.setMovedOrDescendantOfMoved(false);
			targetNodeData.setDroppedOrAdded(false);

			TreeNode copyParent = targetTreeNode.getParent();
			HierarchyHelper.removeChild(copyParent, targetNodeData.getNodeKey());

			// Step 3: Mark this change as rolled back.
			sourceTreeNode = null;
			targetTreeNode = null;
		}else{
			removeMultipleNodes(targetTreeNode, multipleTreeNodes);
			targetTreeNode = null;
			multipleTreeNodes = null;
		}
	}
	
	/**
	 * Copy <em>source</em> node into its new position as the last child of
	 * <em>target</em>. Then recursively iterate through all child nodes of
	 * <em>source</em>, and copy them into their respective positions as well.
	 * 
	 * @param source
	 *        The tree node, which is being copied
	 * 
	 * @param target
	 *        The tree node <em>source</em> is being copied to.
	 */
	private void restoreMovedNode(TreeNode source, Collection<TreeNode> childNodesNotToCopy, boolean childNodesCopied)
	{
		if(childNodesCopied){
			@SuppressWarnings("unchecked")
			Iterator<TreeNode> children = source.getChildren().iterator();
			while (children.hasNext())
			{
				TreeNode child = children.next();
				if (childNodesNotToCopy != null && childNodesNotToCopy.contains(child))
					break;
				if(child.getData() != null){
					restoreMovedNode(child, childNodesNotToCopy,childNodesCopied);
				}else{
					HierarchyHelper.addDummyChildNode(source);
				}
			}
		}
	}

	/**
	 * Examine <em>node</em> and its descendants either until all children have
	 * been processed, or until first node marked as a participant in another
	 * change operation is found.<br>
	 * Reset display attributes of each qualifying node.
	 */
	private void resetChildNodesAttributes(TreeNode node)
	{
		@SuppressWarnings("unchecked")
		Iterator<TreeNode> childIterator = node.getChildren().iterator();
		while (childIterator.hasNext())
		{
			TreeNode child = childIterator.next();
			HierarchyNodeData childData = (HierarchyNodeData) child.getData();

			if (!childData.isMoved())
			{
				childData.setMovedOrDescendantOfMoved(false);
				resetChildNodesAttributes(child);
			}
		}
	}
	
	/**
	 * Copy multiple nodes to the target parent node
	 * 
	 * @param parent
	 *        The tree node, to which nodes are being copied to
	 * 
	 * @param multipleNodesToCopy
	 *        The tree nodes, which are being copied.
	 */
	public void copyMultipleNodes(TreeNode parent,Collection<TreeNode> multipleNodesToCopy) throws BusinessObjectException {

		targetTreeNode = parent;
		multipleTreeNodes = new ArrayList<TreeNode>();;

		for (TreeNode child : multipleNodesToCopy) {
			HierarchyNodeData childData = (HierarchyNodeData) child.getData();
			HierarchyNodeData copyData = new HierarchyNodeData(childData.getNodeKey(), childData.getNodeLabel(),childData.getNodeFace());
			copyData.setMoved(true);
			copyData.setMovedOrDescendantOfMoved(true);
			// Set the dropped indicator to true, to indicate this is the dropped node in the Target Hierarchy
			copyData.setDroppedOrAdded(true);
			multipleTreeNodes.add(new DefaultTreeNode(copyData.getNodeFace(), copyData, parent));
		}
	}
	
	/**
	 * Remove multiple nodes from the target parent node
	 * 
	 * @param parent
	 *        The tree node, from which nodes are being removed
	 * 
	 * @param multipleNodesToCopy
	 *        The tree nodes, which are being removed.
	 */
	public void removeMultipleNodes(TreeNode parent, Collection<TreeNode> multipleNodesToRemove) throws BusinessObjectException {
		for (TreeNode child : multipleNodesToRemove) {
			HierarchyNodeData childData = (HierarchyNodeData) child.getData();
			HierarchyHelper.removeChild(parent, childData.getNodeKey());
		}
	}
	
	/**
	 * @return Data associated with the source tree node, whose migration to a
	 *         new location in the target hierarchy tree is represented by this
	 *         object.
	 */
	public HierarchyNodeData getSourceData()
	{
		HierarchyNodeData sourceData = (HierarchyNodeData) sourceTreeNode.getData();
		return sourceData;
	}

	/**
	 * @return Data associated with the parent of the source tree node, whose
	 *         migration to a new location in the target hierarchy tree is
	 *         represented by this object. The parent node represents the
	 *         superior producer.
	 */
	public HierarchyNodeData getSourceParentData()
	{
		TreeNode parentNode = sourceTreeNode.getParent();
		if (parentNode == null)
		{
			return null;
		}
		else
		{
			HierarchyNodeData sourceData = (HierarchyNodeData) parentNode.getData();
			return sourceData;
		}
	}

	/**
	 * @return Data associated with the target tree node, whose change is
	 *         represented by this object.
	 */
	public HierarchyNodeData getTargetData()
	{
		HierarchyNodeData targetData = (HierarchyNodeData) targetTreeNode.getData();
		return targetData;
	}

	/**
	 * @return Data associated with the parent of the target tree node, whose
	 *         change is represented by this object. The parent node represents
	 *         the superior producer.
	 */
	public HierarchyNodeData getTargetParentData()
	{
		TreeNode parentNode = targetTreeNode.getParent();
		if (parentNode == null)
		{
			return null;
		}
		else
		{
			HierarchyNodeData sourceData = (HierarchyNodeData) parentNode.getData();
			return sourceData;
		}
	}
	
	/**
	 * @return the multipleTreeNodes
	 */
	public Collection<TreeNode> getMultipleTreeNodes() {
		return multipleTreeNodes;
	}

	/**
	 * @return Current value of the property <em>result</em>.
	 */
	public String getResult()
	{
		return result;
	}

	/**
	 * @param result
	 *        New value of the property <em>result</em>.
	 */
	public void setResult(String result)
	{
		this.result = result;
	}

	/**
	 * @return Current value of the property <em>message</em>.
	 */
	public String getMessage()
	{
		return message;
	}

	/**
	 * @param message
	 *        New value of the property <em>message</em>.
	 */
	public void setMessage(String message)
	{
		this.message = message;
	}

	/**
	 * @return Current value of the property <em>isSuccessfullyCompleted</em>.
	 */
	boolean isSuccessfullyCompleted()
	{
		return isSuccessfullyCompleted;
	}

	/**
	 * @param isSuccessfullyCompleted
	 *        New value of the property <em>isSuccessfullyCompleted</em>.
	 */
	void setSuccessfullyCompleted(boolean isSuccessfullyCompleted)
	{
		this.isSuccessfullyCompleted = isSuccessfullyCompleted;
	}
	

	/**
	 * @return the typeOfChange
	 */
	public int getTypeOfChange() {
		return typeOfChange;
	}

	/**
	 * @param typeOfChange the typeOfChange to set
	 */
	public void setTypeOfChange(int typeOfChange) {
		this.typeOfChange = typeOfChange;
	}
	
	/**
	 * @return the includeSubordinates
	 */
	public boolean isIncludeSubordinates() {
		return includeSubordinates;
	}

	/**
	 * @param includeSubordinates the includeSubordinates to set
	 */
	public void setIncludeSubordinates(boolean includeSubordinates) {
		this.includeSubordinates = includeSubordinates;
	}
}
