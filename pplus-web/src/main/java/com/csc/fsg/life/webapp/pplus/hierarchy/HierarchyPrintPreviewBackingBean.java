package com.csc.fsg.life.webapp.pplus.hierarchy;

import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;

import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.pplus.context.*;
import com.csc.fsg.life.webapp.pplus.common.*;
import com.csc.fsg.life.webapp.util.*;

/* Modifications: T0180, PPLUS-665 */

public class HierarchyPrintPreviewBackingBean
	extends PPlusBaseBackingBean
	implements LifeInitBean
{
	private static final long serialVersionUID = -7264558012303884264L;
	private FacesErrorUtil errorUtil = null;
	TreeNode printRoot = null;

	/**
	 * Constructor
	 */
	public HierarchyPrintPreviewBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyPrintPreview");
	}

	/**
	 * Lifecycle method used to initialize this bean prior to page load.
	 * 
	 * @exception BusinessException
	 */
	public void init()
		throws BusinessException
	{
		if (isInitialized())
			return;

		setInitialized(true);

		PPlusUserContext userContext = (PPlusUserContext) getUserContext();
		TreeNode previewBranch = (TreeNode) userContext.getUserData();
		userContext.setUserData(null);
		
		HierarchyNodeData previewData = (HierarchyNodeData) previewBranch.getData();
		HierarchyNodeKey previewKey = previewData.getNodeKey();

		printRoot = new DefaultTreeNode();
		previewBranch.setParent(printRoot);
		printRoot.getChildren().add(previewBranch);
	}

	/**
	 * @return Data model to be used to render tree on the preview page.
	 */
	public TreeNode getTreeModel()
	{
		return printRoot;
	}

}
