package com.csc.fsg.life.webapp.bw.hierarchy;

import java.io.Serializable;

/* Modifications:T0180 */

/**
 * A wrapper class for data associated with a tree in the Hierarchy Page.
 */
public class HierarchyNodeData
	implements Serializable
{
	private static final long serialVersionUID 				= -7046805988268683234L;
	
	public static final String DUMMY_CHILD_NODE_KEY 		= "0";
	
	public static final String PHYSICAL_HIERARCHY 			= "PHYSICALHIER";
	public static final String VIRTUAL_HIERARCHY			= "VIRTUALHIER";
	public static final String LOB_HIERARCHY				= "LOBHIER";
	public static final String GROUP_PLAN_HIERARCHY			= "GRPPLANHIER";
	public static final String AGGREGATION 					= "AGGREGATION";
	public static final String AGENCY 						= "AGENCY";
	public static final String ACR 							= "ACR";
	public static final String COVERAGE_PLAN_HIERARCHY 		= "COVPLANHIER";
	public static final String LOB_PLAN_CODE 				= "LOB";
	public static final String GROUP_PLAN_DESC_HIERARCHY	= "GRPPLANDESC";
	public static final String GROUP_PLAN					= "GRP";
	public static final String MORE_ROWS_IND				= "MOREROWSIND";
	
	public static final String NEW_NODE 					= "NEW_NODE:";
	public static final String MORE_ROWS_INDICATOR_NODE 	= "MORE_ROWS_IND_NODE:";
	public static final String LOAD_MORE_ROWS 				= "Click to load more rows";

	private String nodeKey = null;
	private String nodeFace = null;
	private boolean hasChildren = false;
	private String nodeLabel;
	private boolean isChecked = false;
	
	/**
	 * The property <em>isLocated</em> is used to keep track of whether the
	 * corresponding node has been identified as an outcome of the
	 * <em>Locate</em> operation.
	 */
	private boolean isLocated = false;

	/**
	 * The property <em>isMoved</em> designates a node, which was a direct
	 * target of the drag-and-drop, or copy-and-paste operation.
	 */
	private boolean isMoved = false;
	
	/**
	 *  The property <em>isDragged</em> designates a node, which will be dragged
	 *  to the target tree
	 */
	private boolean isDragged = false;
	
	/**
	 * The property <em>isDroppedOrAdded</em> designates a node, which will be dropped or Added
	 *  on the target tree
	 */
	private boolean isDroppedOrAdded = false;
	
	private boolean planCodeInSelectedHier = false;
	private boolean planCodeInAnyHier = false;

	/**
	 * The property <em>isMovedOrDescendantOfMoved</em> is used to mark a node,
	 * which either was a direct target of the drag-and-drop or copy-and-paste
	 * operation, or is a direct or indirect descendant of such node.
	 */
	private boolean isMovedOrDescendantOfMoved = false;

	private String assignmentObj;
	
	/**
	 * The property <em>effectiveDateStr</em> indicates effective date of the
	 * node.
	 */
	private String effectiveDateStr;
	
	/**
	 * @return the assignmentObj
	 */
	public String getAssignmentObj() {
		return assignmentObj;
	}
	/**
	 * @param assignmentObj the assignmentObj to set
	 */
	public void setAssignmentObj(String assignmentObj) {
		this.assignmentObj = assignmentObj;
	}
	/**
	 * @return the assignmentName
	 */
	public String getAssignmentName() {
		return assignmentName;
	}
	/**
	 * @param assignmentName the assignmentName to set
	 */
	public void setAssignmentName(String assignmentName) {
		this.assignmentName = assignmentName;
	}

	private String assignmentName;
	
	public HierarchyNodeData(String nodeKey, String nodeLabel, String nodeFace )
	{
		this.nodeKey = nodeKey;
		this.nodeLabel = nodeLabel;
		this.nodeFace = nodeFace;
	}
	public HierarchyNodeData(String nodeKey, String nodeLabel, String nodeFace,String assignmentObj,String assignmentName )
	{
		this.nodeKey = nodeKey;
		this.nodeLabel = nodeLabel;
		this.nodeFace = nodeFace;
		this.assignmentObj = assignmentObj;
		this.assignmentName = assignmentName;
	}
	
	/**
	 * @return Node key corresponding to data currently wrapped in this object.
	 */
	public String getNodeKey()
	{
		return nodeKey;
	}

	/**
	 * @return A String representation of this node's key.
	 */
	public String getNodeId()
	{
		return getNodeKey().toString();
	}

	/**
	 * @return Current value of the property <em>nodeFace</em>.
	 */
	public String getNodeFace()
	{
		return nodeFace;
	}
	
	public void setNodeFace(String nodeFace)
	{
		this.nodeFace = nodeFace;
	}

	/**
	 * @return Text label to be used to decorate the corresponding node in the
	 *         tree.
	 */
	public String getNodeLabel()
	{
		return nodeLabel;
	}
	
	/**
	 * @param agencyNodes the agencyNodes to set
	 */
	public void setNodeLabel(String nodeLabel) {
		this.nodeLabel = nodeLabel;
	}

	/**
	 * @return the hasChildren
	 */
	public boolean isHasChildren() {
		return hasChildren;
	}

	/**
	 * @param hasChildren the hasChildren to set
	 */
	public void setHasChildren(boolean hasChildren) {
		this.hasChildren = hasChildren;
	}
	
	/**
	 * @return Current value of the property <em>isChecked</em>.
	 */
	public boolean isChecked()
	{
		return isChecked;
	}

	/**
	 * @param isChecked
	 *        New value of the property <em>isChecked</em>.
	 */
	public void setChecked(boolean isChecked)
	{
		this.isChecked = isChecked;
	}

	/**
	 * @return Current value of the property <em>isLocated</em>.
	 */
	public boolean isLocated()
	{
		return isLocated;
	}

	/**
	 * @param isMoved
	 *        Current value of the property <em>isLocated</em>.
	 */
	public void setLocated(boolean isLocated)
	{
		this.isLocated = isLocated;
	}

	/**
	 * @return Current value of the property <em>isMoved</em>.
	 */
	public boolean isMoved()
	{
		return isMoved;
	}

	/**
	 * @param isMoved
	 *        Current value of the property <em>isMoved</em>.
	 */
	public void setMoved(boolean isMoved)
	{
		this.isMoved = isMoved;
	}

	/**
	 * @return Current value of the property <em>isMovedOrDescendantOfMoved</em>
	 */
	public boolean isMovedOrDescendantOfMoved()
	{
		return isMovedOrDescendantOfMoved;
	}

	/**
	 * @param isDescendantOfMoved
	 *        New value of the property <em>isMovedOrDescendantOfMoved</em>.
	 */
	public void setMovedOrDescendantOfMoved(boolean isMovedOrDescendantOfMoved)
	{
		this.isMovedOrDescendantOfMoved = isMovedOrDescendantOfMoved;
	}
	
	/**
	 * @return the isDragged
	 */
	public boolean isDragged() {
		return isDragged;
	}

	/**
	 * @param isDragged the isDragged to set
	 */
	public void setDragged(boolean isDragged) {
		this.isDragged = isDragged;
	}

	/**
	 * @return the isDroppedOrAdded
	 */
	public boolean isDroppedOrAdded() {
		return isDroppedOrAdded;
	}

	/**
	 * @param isDroppedOrAdded the isDroppedOrAdded to set
	 */
	public void setDroppedOrAdded(boolean isDroppedOrAdded) {
		this.isDroppedOrAdded = isDroppedOrAdded;
	}
	
	/**
	 * @return the planCodeInSelectedHier
	 */
	public boolean isPlanCodeInSelectedHier() {
		return planCodeInSelectedHier;
	}
	
	/**
	 * @param planCodeInSelectedHier the planCodeInSelectedHier to set
	 */
	public void setPlanCodeInSelectedHier(boolean planCodeInSelectedHier) {
		this.planCodeInSelectedHier = planCodeInSelectedHier;
	}
	
	/**
	 * @return the planCodeInAnyHier
	 */
	public boolean isPlanCodeInAnyHier() {
		return planCodeInAnyHier;
	}
	
	/**
	 * @param planCodeInAnyHier the planCodeInAnyHier to set
	 */
	public void setPlanCodeInAnyHier(boolean planCodeInAnyHier) {
		this.planCodeInAnyHier = planCodeInAnyHier;
	}
	
	/**
	 * @return the effectiveDateStr
	 */
	public String getEffectiveDateStr() {
		return effectiveDateStr;
	}
	
	/**
	 * @param effectiveDateStr the effectiveDateStr to set
	 */
	public void setEffectiveDateStr(String effectiveDateStr) {
		this.effectiveDateStr = effectiveDateStr;
	}
}
