package com.csc.fsg.life.webapp.bw.hierarchy;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyACRSearchResult;
import com.csc.fsg.life.bw.hierarchy.bo.VirtualHierarchy;
import com.csc.fsg.life.bw.hierarchy.bo.VirtualHierarchyCompanyHier;
import com.csc.fsg.life.bw.hierarchy.bo.VirtualHierarchyRequest;
import com.csc.fsg.life.bw.hierarchy.bo.VirtualHierarchySourceInfo;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/*Modifications: T0180*/

/**
 * @author aprasad23
 * 
 */
public class VirtualHierarchyAssignAgreementsCustomBackingBean extends
		VirtualHierarchyAssignAgreementsBackingBean {
	
	private FacesErrorUtil errorUtil = null;
	private VirtualHierarchyCompanyHier[] companyHierList;
	private Map<String,PhysicalHierarchyACRSearchResult> selectedAgenciesDataMap;
	protected VirtualHierarchySourceInfo virtualHierarchySourceInfo;
	boolean assignRendered;
	boolean deleteRendered;
	
	private SimpleDateFormat decoratedFormat = new SimpleDateFormat("MM/dd/yyyy");
	
	/**
	 * Constructor
	 */
	public VirtualHierarchyAssignAgreementsCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.hierarchy.VirtualHierarchyManagement");
	}

	@Override
	public void init() throws BusinessException {
		// Call framework first.
		if (!isInitialized()) {
			super.init();
		}
		setAssignRendered(true);
	}
	
	/**
	 * @return the virtualHierarchySourceInfo
	 */
	public VirtualHierarchySourceInfo getVirtualHierarchySourceInfo() {
		return virtualHierarchySourceInfo;
	}

	/**
	 * @param virtualHierarchySourceInfo
	 *            the virtualHierarchySourceInfo to set
	 */
	public void setVirtualHierarchySourceInfo(
			VirtualHierarchySourceInfo virtualHierarchySourceInfo) {
		this.virtualHierarchySourceInfo = virtualHierarchySourceInfo;
	}

	public boolean isDeleteRendered() {
		return false;
	}
	
	/**
	 *
	 * 
	 * @return the list of choices.
	 */
	public String getCompanyName() {
		
		if (companyHierList != null) {
			// create a JSF select item for each value
			for (int i = 0; i < companyHierList.length; i++) {
				if (virtualHierarchySourceInfo.getSourceInfoCompany().equals(
						companyHierList[i].getHierOid()))
				companyName = companyHierList[i].getHierLabel();
			}
		}
		return companyName;
	}

	private VirtualHierarchyCompanyHier[] getCompanyHierList() {
		return companyHierList;
	}

	
	/**
	 * @param companyHierList
	 *            the companyHierList to set
	 */
	public void setCompanyHierList(
			VirtualHierarchyCompanyHier[] companyHierList) {
		this.companyHierList = companyHierList;
	}

	/**
	 * @return the assignRendered
	 */
	public boolean isAssignRendered() {
		if(selectedAgenciesDataMap!=null && !selectedAgenciesDataMap.isEmpty())
			return false;
		else 
			return true;
	}

	/**
	 * @param assignRendered the assignRendered to set
	 */
	public void setAssignRendered(boolean submitRendered) {
		this.assignRendered = submitRendered;
	}

	/**
	 * @param selectedAgenciesDataMap the selectedAgenciesDataMap to set
	 */
	public void setSelectedAgenciesDataMap(
			Map<String, PhysicalHierarchyACRSearchResult> selectedAgenciesDataMap) {
		this.selectedAgenciesDataMap = selectedAgenciesDataMap;
	}
	/**
	 * @param deleteRendered the deleteRendered to set
	 */
	public void setDeleteRendered(boolean deleteRendered) {
		this.deleteRendered = deleteRendered;
	}

	/**
	 * @return the data model for the physicalHierarchyACRSearchResult table.
	 */
	public List getPhysicalHierarchyACRSearchResultTableModel() {	
		List valuesBO = getPhysicalHierarchyACRSearchResult();

		// Build a new list so sorting doesn't affect business object.
		physicalHierarchyACRSearchResultTableModel = new ArrayList();
		for (int i = 0; i < valuesBO.size(); i++) {
			physicalHierarchyACRSearchResultTableModel.add(valuesBO.get(i));
		}
		// Sort list
		physicalHierarchyACRSearchResultSorter.sort(physicalHierarchyACRSearchResultTableModel);

		return physicalHierarchyACRSearchResultTableModel;
	}

	/**
	 * Search button click event
	 * 
	 * @throws WebServiceException
	 */
	public void search() throws WebServiceException {
		physicalHierarchyACRSearchResult = null;
		// Reset the data scroller to the 1st page.
		setPhysicalHierarchyACRSearchResultDataScrollerPage(1);
		
		if (selectedAgenciesDataMap != null)
			selectedAgenciesDataMap.clear();
		//initialize Map if null
		else if (selectedAgenciesDataMap == null) {
			selectedAgenciesDataMap = new HashMap<String, PhysicalHierarchyACRSearchResult>();
		}
		virtualHierarchySourceInfo.setSourceInfoAgentID(agentID);
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		virtualHierarchySourceInfo.setSourceInfoLast(maxRecordCount);

		VirtualHierarchy virtualHier = (VirtualHierarchy) getBean("virtualHierarchy");
		VirtualHierarchyRequest hierarchyRequest = (VirtualHierarchyRequest) getBean("virtualHierarchyRequest");
		hierarchyRequest.setSourceInfo(virtualHierarchySourceInfo);
		hierarchyRequest.setTransSubType("search");
		hierarchyRequest.setTransType("agent");
		virtualHier.setUserAuthRequest(buildUserAuthRequestObjParam());
		virtualHier.setVirtualHierarchyRequest(hierarchyRequest);

		try {
			// Invoke Virtual Hierarchy Agent Search Web Service
			VirtualHierarchy response = (VirtualHierarchy) getStub().process(virtualHier);
			if (response.getVirtualHierarchyResponse() != null
					&& response.getVirtualHierarchyResponse().getSearchResult() != null
					&& response.getVirtualHierarchyResponse().getSearchResult().getAcrResultArr() != null) {
				
				physicalHierarchyACRSearchResult = Arrays
						.asList(response.getVirtualHierarchyResponse().getSearchResult().getAcrResultArr());
				
				if (response.getVirtualHierarchyResponse().getSearchResult().getMoreIndicator() != null
						&& response.getVirtualHierarchyResponse().getSearchResult().getMoreIndicator().equalsIgnoreCase("yes")) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("search_refinement_required", maxRecordCount));
				}
			} else {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_agent_record"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		// Indicates that the web service does not return anything.
		if (physicalHierarchyACRSearchResult == null)
			physicalHierarchyACRSearchResult = new ArrayList<PhysicalHierarchyACRSearchResult>();
	}

	/**
	 * 
	 * @return the list of PhysicalHierarchyACRSearchResult objects.
	 */
	public List<PhysicalHierarchyACRSearchResult> getPhysicalHierarchyACRSearchResult() {
		return physicalHierarchyACRSearchResult;
	}

	/**
	 * Add button click event
	 * 
	 * @throws WebServiceException
	 */
	public String add() {
		List<String> sourceInfoOidList = new ArrayList<String>();
		int index = 0;
		List<PhysicalHierarchyACRSearchResult> selectedAgreements = new ArrayList<PhysicalHierarchyACRSearchResult>();
		for (PhysicalHierarchyACRSearchResult acrRecord : getPhysicalHierarchyACRSearchResult()) {
			if (acrRecord.isSelected()) {
				sourceInfoOidList.add(acrRecord.getAcrOid());
				selectedAgreements.add(acrRecord);
				index++;
			}
		}
		String[] sourceInfoOid = new String[index];
		for (int i = 0; i < sourceInfoOidList.size(); i++) {
			sourceInfoOid[i] = sourceInfoOidList.get(i);
		}
		virtualHierarchySourceInfo.setSourceInfoOid(sourceInfoOid);
		FacesUtils.setRequestAttribute("VIRTHIERSOURCEINFO", virtualHierarchySourceInfo);
		FacesUtils.setRequestAttribute("SELECTEDAGGREMENTS", selectedAgreements);
		return "VIRTHIERMANAGE";
	}

	public void onSelectAll(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (event.getNewValue() != null) {
			selectAll = (Boolean) event.getNewValue();
			if (!(event.getNewValue().equals(false) && event.getOldValue().equals(true) && fieldChangeInd)) {
				int index = 0;
				if (selectedAgenciesDataMap != null) {
					selectedAgenciesDataMap.clear();
				} else
					selectedAgenciesDataMap = new HashMap();
				for (PhysicalHierarchyACRSearchResult acrRecord : (List<PhysicalHierarchyACRSearchResult>) getPhysicalHierarchyACRSearchResultTableModel()) {
					acrRecord.setSelected(selectAll);
					getPhysicalHierarchyACRSearchResultTableModel().add(index, acrRecord);
					selectedAgenciesDataMap.put(acrRecord.getAcrOid(), acrRecord);
					index++;
				}
			}
			if (selectAll)
				assignRendered = true;
		}
		FacesContext.getCurrentInstance().renderResponse();
	}

	public void physicalHierarchyACRSearchResultSelectedRowChanged(
			ValueChangeEvent event) {

		PhysicalHierarchyACRSearchResult record = null;
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		record = getPhysicalHierarchyACRSearchResultSelectedObject();
		if (record != null) {
			this.supAgent=record.getSupAgent();
			this.supProfile=record.getSupProfile();
			this.positionType = record.getPrefProd();
			this.hierLevel= record.getHierLevel();
			this.contractType="";
			setEffDt(decoratedFormat.format(DateHelper.parseDate(record.getEffectiveDate())));
			try {
				this.setTermDate(DateHelper.toFormattedString(DateHelper
							.parseDate9s(record.getTerminationDate(),DateHelper.NUMERIC_FORMAT)));
			} catch (ParseException e) {
				setTermDate(record.getTerminationDate());
				e.printStackTrace();
			}
			setProfile(record.getProfile());
			setId(record.getAgentID());
			FacesContext.getCurrentInstance().renderResponse();
		}

	}
	
	public void selectedChanged(ValueChangeEvent event)
			throws BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		UIComponent comp = component.getParent();
		CustomHtmlDataTable table = (CustomHtmlDataTable) comp.getParent();
		int index = table.getRowIndex();
		
		PhysicalHierarchyACRSearchResult record = (PhysicalHierarchyACRSearchResult) getPhysicalHierarchyACRSearchResultTableModel().get(index);
		
		if (selectedAgenciesDataMap != null && selectedAgenciesDataMap.containsKey(record.getAcrOid()))
			selectedAgenciesDataMap.remove(record.getAcrOid());
		if (event.getNewValue().equals(true)) {
			selectedAgenciesDataMap.put(record.getAcrOid(),record);
		}
		selectAll = (getPhysicalHierarchyACRSearchResultTableModel().size() != selectedAgenciesDataMap.size() ? false : true);
		
		if (!selectedAgenciesDataMap.isEmpty()) {
			setAssignRendered(false);
		} else {
			setAssignRendered(true);
		}
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * @param selectedAgenciesDataList the selectedAgenciesDataList to set
	 */
	public void setSelectedAgenciesDataList(Map<String, PhysicalHierarchyACRSearchResult> selectedAgenciesDataMap) {
		this.selectedAgenciesDataMap = selectedAgenciesDataMap;
	}
	
	/**
	 * @return the selectedAgenciesDataList
	 */
	public Map<String, PhysicalHierarchyACRSearchResult> getSelectedAgenciesDataMap() {
		return selectedAgenciesDataMap;
	}
	
	/**
     *  cancel button action method.
     * 
     * @return  used to navigate the user back to SUMMARY page.
     */
	public String cancel() {
    	FacesUtils.setRequestAttribute("VIRTHIERSOURCEINFO", virtualHierarchySourceInfo);
    	return "VIRTHIERMANAGE";
    }
   
}
