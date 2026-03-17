package com.csc.fsg.life.webapp.pplus.hierarchy;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.HiermngModel;
import com.csc.fsg.life.pplus.arch.bo.HmReportModel;
import com.csc.fsg.life.pplus.arch.bo.HmReportModelImpl;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.HierarchyManagementService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.pplus.common.PPlusBaseBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;

/* Modifications: T0180, PPLUS-665, T0202, T0199 */

public class HierarchyEntireReportBackingBean
	extends PPlusBaseBackingBean
	implements LifeInitBean
{
	private static final long serialVersionUID = 4663123423495872004L;

	public static final String REPORT_PRODUCER_KEY = "com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.PRODUCER_KEY";
	public static final String REPORT_EFF_DATE = "com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.EFF_DATE";
	public static final String REPORT_SELECTED_ACRS = "com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.SELECTED_ACRS";
	public static final String REPORT_PRODUCERS_WITH_NO_ACTIVE_ACRS = "com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.PRODUCERS_WITH_NO_ACTIVE_ACRS";

	private FacesErrorUtil errorUtil = null;
	private List<HierarchyEntireReportRows> reports = null;

	/**
	 * Constructor
	 */
	public HierarchyEntireReportBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReport");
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
		buildReports();
	}
	
	/**
	 * @return the reports
	 */
	public List<HierarchyEntireReportRows> getReports() {
		return reports;
	}

	/**
	 * @param reports the reports to set
	 */
	public void setReports(List<HierarchyEntireReportRows> reports) {
		this.reports = reports;
	}

	/**
	 * Build downline reports for the selected agreements.
	 * 
	 * @throws BusinessObjectException
	 */
	private void buildReports() throws BusinessObjectException {
		
		reports = new ArrayList<HierarchyEntireReportRows>();
		PPlusUserContext userContext = (PPlusUserContext) getUserContext();

	    @SuppressWarnings("unchecked")
		Map<String, ?> parameterMap = (Map<String, ?>) userContext.getUserData();
	    Date effDate = (Date) parameterMap.get(REPORT_EFF_DATE);
	    
	    HiermngModel model = (HiermngModel) getBean("hiermngModel");
	    model.setEffectiveDate(effDate);
	    model.setAcrTermDte(effDate);
	    
	    List<String> agents = (ArrayList<String>) parameterMap.get(REPORT_PRODUCERS_WITH_NO_ACTIVE_ACRS);
		// First add the information message for the selected
		// producers whose don't have any active agreement.
	    if(agents != null && agents.size() > 0) {
			for (String agentId : agents) {
				FacesUtils.addInfoMessage(errorUtil.getMessage("no_active_acr") + " "
								+ getProducerName(userContext.getCompanyCode(), agentId) + " (" + agentId.trim() + ")");
			}
	    }
	    
	    List<AcrHindexModel> selectedACRs = (ArrayList<AcrHindexModel>) parameterMap.get(REPORT_SELECTED_ACRS);
	    
	    if(selectedACRs != null) { // Indicates Report's request comes from either the Mass Termination Page or the Agreement Page
	    	if (selectedACRs.size() > 0) {
				for (AcrHindexModel acrHindexModel : selectedACRs) {
					model.setCompanyCode(acrHindexModel.getCompanyCode());
					model.setAgentId(acrHindexModel.getAgentId());
					model.setAgentProfile(acrHindexModel.getAgentProfile());
					List<HmReportModel> rawData = getReportRawData(model);
					if(rawData == null || rawData.size() <= 0)
						FacesUtils.addInfoMessage(errorUtil.getMessage("no_hierarchy") + " "
								+ getProducerName(userContext.getCompanyCode(), model.getAgentId())
								+ " (" + model.getAgentId().trim() + " - " + model.getAgentProfile() + ")");
					else
						addFinalReportToList(rawData);
				}
			} 
	    } else { // Indicates Report's Request comes from the Hierarchy Management Page
	    	HierarchyNodeKey selectedKey = (HierarchyNodeKey) parameterMap.get(REPORT_PRODUCER_KEY);
	    	model.setCompanyCode(selectedKey.getCompanyCode());
			model.setAgentId(selectedKey.getAgentId());
			model.setAgentProfile(selectedKey.getAgentProfile());
			List<HmReportModel> rawData = getReportRawData(model);
			addFinalReportToList(rawData);
	    }
		userContext.setUserData(null);
		
	}
	
	/**
	 * Build the final report of an agreement from the fetched raw data and add
	 * the report to the hierarchy report list.
	 * 
	 * @param rawData
	 */
	private void addFinalReportToList(List<HmReportModel> rawData) {
		List<HierarchyEntireReportRow> report = new ArrayList<HierarchyEntireReportRow>();
		if (rawData != null && rawData.size() > 0) {
			HmReportModel prototype = rawData.get(0);
			HmReportModel rootData = new HmReportModelImpl();

			rootData.setSubordAgentId(prototype.getAgentId());
			rootData.setSubordAgentPro(prototype.getAgentProfile());
			rootData.setSubHierLvl(prototype.getHierarchyLevel());
			rootData.setSubLastName(prototype.getLastName());
			rootData.setSubFirstName(prototype.getFirstName());
			rootData.setSubCorpName(prototype.getCorporateName());
			rootData.setSubContractType(prototype.getContractType());

			DefaultTreeNode reportTree = new DefaultTreeNode();
			reportTree.setData(rootData);
			buildTree(reportTree, rawData);
			buildFinalReport(reportTree, report);
			HierarchyEntireReportRows reportRow = new HierarchyEntireReportRows();
			reportRow.setReport(report);
			reports.add(reportRow);
		}
	}
	
	/**
	 * 
	 * @param agentId
	 * @param profile
	 * @param effectiveDate
	 * @return The raw report data, which will be used to create the formatted report.
	 */
	private List<HmReportModel> getReportRawData(HiermngModel model)
	{
		List<HmReportModel> rawData = null;
		try
		{
			String userId = ((PPlusUserContext) getUserContext()).getUserId8();
			model.setUserId(userId);

			ServiceParam param = buildServiceParam();
			rawData = getHierarchyManagementService().getEntireHierarchyReportData(param, model);
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (rawData == null)
			rawData = new ArrayList<HmReportModel>();

		return rawData;
	}

	/**
	 * Build a tree structure reflecting the hierarchy, which is to be reflected
	 * in the report.
	 * 
	 * @param root
	 *        Root of the hierarchy tree reflecting <em>rawData</em>.
	 * 
	 * @param rawData
	 *        Rows with report information, as retrieved from the database.
	 */
	private void buildTree(TreeNode root, List<HmReportModel> rawData)
	{
		HmReportModel rootModel = (HmReportModel) root.getData();
		List<HmReportModel> matchingModels = separateMatchingModels(rawData, rootModel);

		for (HmReportModel model : matchingModels)
		{
			DefaultTreeNode child = new DefaultTreeNode();
			child.setData(model);
			child.setType(HierarchyNodeData.NodeFaceType.AGENT.toString());
			child.setParent(root);
			root.getChildren().add(child);
			buildTree(child, rawData);
		}
	}

	/**
	 * Remove elements matching the given <em>model</em> from <em>rawData</em>,
	 * and return them to the caller, packaged int a list.
	 */
	private List<HmReportModel> separateMatchingModels(List<HmReportModel> rawData, HmReportModel model)
	{
		String subAgentId = model.getSubordAgentId();
		String subAgentProfile = model.getSubordAgentPro();

		List<HmReportModel> matchingModels = new ArrayList<HmReportModel>();
		for (HmReportModel rawDataModel : rawData)
			if (rawDataModel.getAgentId().equals(subAgentId) && rawDataModel.getAgentProfile().equals(subAgentProfile))
				matchingModels.add(rawDataModel);

		rawData.removeAll(matchingModels);
		return matchingModels;
	}

	/**
	 * This method is used to create a list of report lines, ready to by used
	 * for presentation to the user. This task consists of two steps:
	 * <ol>
	 * <li>Report lines are placed in the applicable order. This is achieved
	 * through preorder traversal of the tree rooted at <em>reportTree</em>.</li>
	 * <li>Each line is wrapped in a presentation class, which provides
	 * additional services.</li>
	 * </ol>
	 * 
	 * @param reportTree
	 *        Root of the hierarchy tree, which is to be reflected by the
	 *        report.
	 * 
	 * @param report
	 *        List of report lines generated using information from
	 *        <em>reportTree</em>.
	 */
	private void buildFinalReport(TreeNode reportNode, List<HierarchyEntireReportRow> report)
	{
		HmReportModel model = (HmReportModel) reportNode.getData();
		int treeDepth = getTreeDepth(reportNode);

		boolean isFirstLine = report.size() == 0;
		boolean isShadowLine = report.size() % 2 == 0;
		HierarchyEntireReportRow reportRow = new HierarchyEntireReportRow(model, treeDepth, isFirstLine, isShadowLine);
		report.add(reportRow);

		@SuppressWarnings("unchecked")
		Iterator<TreeNode> childIterator = reportNode.getChildren().iterator();
		while (childIterator.hasNext())
		{
			TreeNode child = childIterator.next();
			buildFinalReport(child, report);
		}
	}
	
	/**
	 * 
	 * @param companyCode
	 * @param agentId
	 * @return Producer name
	 * @throws DataAccessException
	 */
	private String getProducerName(String companyCode, String agentId) {

		AprModel aprModel = (AprModel) getBean("aprModel");
		aprModel.setCompanyCode(companyCode);
		aprModel.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		try {
			aprModel = ((DetailedSearchService) getService("detailedSearchService"))
					.inquireAPRByCompanyCodeAgentId(aprModel, getUserContext());
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}

		if(aprModel != null) {
			if(aprModel.getCorporateName() != null && !aprModel.getCorporateName().trim().equals("")) {
				return aprModel.getCorporateName();
			} else {
				return aprModel.getFirstName() + " " + aprModel.getLastName();
			}
		}
		return "";
	}
	
	/**
	 * @return The structural level of <em>reportNode</em> in the report tree.
	 */
	private int getTreeDepth(TreeNode reportNode)
	{
		int depth = 0;
		while (reportNode.getParent() != null)
		{
			depth++;
			reportNode = reportNode.getParent();
		}

		return depth;
	}
	
	/**
	 * @return The instance of HierarchyManagementService to be used by this
	 *         backing bean.
	 */
	private HierarchyManagementService getHierarchyManagementService()
	{
		return (HierarchyManagementService) getService("hierarchyManagementService");
	}

}
