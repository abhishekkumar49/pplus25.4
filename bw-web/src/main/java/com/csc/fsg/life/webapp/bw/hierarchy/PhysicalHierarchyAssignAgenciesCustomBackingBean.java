package com.csc.fsg.life.webapp.bw.hierarchy;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchy;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyCompanyHier;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyOfficeSearchResult;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyRequest;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyReturn;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchySourceInfo;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyState;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0180, PPLUSDEV-5091*/

/**
 * @author aprasad23
 * 
 */
public class PhysicalHierarchyAssignAgenciesCustomBackingBean extends
		PhysicalHierarchyAssignAgenciesBackingBean {
	
	private FacesErrorUtil errorUtil = null;
	private PhysicalHierarchyCompanyHier[] companyHierList;
	private PhysicalHierarchyState[] stateList;
	private PhysicalHierarchyReturn physicalHierarchyReturn;
	private Map<String,PhysicalHierarchyOfficeSearchResult> selectedAgenciesDataMap;
	private boolean addDisabled;
	protected String company;
	private boolean selectAllDisabled = true;

	/**
	 * @return the company
	 */
	public String getCompany() {
		return company;
	}
	
	/**
	 * @param company the company to set
	 */
	public void setCompany(String company) {
		this.company = company;
	}
	
	/**
	 * Constructor
	 */
	public PhysicalHierarchyAssignAgenciesCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.hierarchy.PhysicalHierarchySummary");
	}
	
	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException {
		// Call framework first.
		if (!isInitialized()) {
			super.init();
		}
		if(FacesUtils.getRequestAttribute("PhyHierRequestParam") != null){
			physicalHierarchySourceInfo = (PhysicalHierarchySourceInfo)FacesUtils.getRequestAttribute("PhyHierRequestParam");
		}
		fetchStateList();
		setAddDisabled(true); 
		physicalHierarchySourceInfo.setEffDate(getEffDate());
	}
	
	
	public String getCompanyName() {
		
		if (companyHierList != null) {
			// create a JSF select item for each value
			for (int i = 0; i < companyHierList.length; i++) {
				if(getCompany().equals(companyHierList[i]
						.getHierOid()))
				companyName = companyHierList[i].getHierLabel();
			}
		}
		return companyName;
	}
	
	private void fetchStateList() throws WebServiceException {
		PhysicalHierarchySourceInfo sourceInfo = (PhysicalHierarchySourceInfo) getBean("physicalHierarchySourceInfo");
		sourceInfo.setSourceInfoDate(physicalHierarchySourceInfo.getSourceInfoDate());
		sourceInfo.setSourceInfoCountry("US");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		PhysicalHierarchy physicalHier = (PhysicalHierarchy) getBean("physicalHierarchy");
		PhysicalHierarchyRequest physicalHierarchyRequest = (PhysicalHierarchyRequest) getBean("physicalHierarchyRequest");
		physicalHierarchyRequest.setSourceInfo(sourceInfo);
		physicalHierarchyRequest.setTransSubType("statelist");
		physicalHierarchyRequest.setTransType("100");
		physicalHier.setUserAuthRequest(userAuthRequest);
		physicalHier.setPhysicalHierarchyRequest(physicalHierarchyRequest);
		try {
			// Invoke Physical Hierarchy Office Search Web Service
			PhysicalHierarchy response = (PhysicalHierarchy) getStub().process(
					physicalHier);
			setStateList(response.getPhysicalHierarchyResponse().getStateList());
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 * Build list of choices for physicalHierarchySourceInfoSourceInfoCompany.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getPhysicalHierarchySourceInfoSourceInfoCompanyOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();

		// Add blank value
		selectItemsList.add(new SelectItem("", ""));
		if (companyHierList != null) {
			// create a JSF select item for each value
			for (int i = 0; i < companyHierList.length; i++) {
				selectItemsList.add(new SelectItem(companyHierList[i]
						.getHierOid(), companyHierList[i].getHierLabel()));
			}
		}
		return selectItemsList;
	}

	/**
	 * Build list of choices for physicalHierarchySourceInfoSourceInfoState.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getPhysicalHierarchySourceInfoSourceInfoStateOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// Add blank value
		selectItemsList.add(new SelectItem("", ""));

		if (getStateList() != null) {
			// create a JSF select item for each value
			for (PhysicalHierarchyState p : getStateList()) {
				selectItemsList.add(new SelectItem(p.getStateCode(), p
						.getStateName()));
			}
		}
		return selectItemsList;
	}

	private PhysicalHierarchyCompanyHier[] getCompanyHierList() {

		return companyHierList;
	}

	/**
	 * @return the stateList
	 */
	public PhysicalHierarchyState[] getStateList() {
		return stateList;
	}

	/**
	 * @param stateList
	 *            the stateList to set
	 */
	public void setStateList(PhysicalHierarchyState[] stateList) {
		this.stateList = stateList;
	}

	/**
	 * @param companyHierList
	 *            the companyHierList to set
	 */
	public void setCompanyHierList(
			PhysicalHierarchyCompanyHier[] companyHierList) {
		this.companyHierList = companyHierList;
	}

	/**
	 * @return the physicalHierarchyReturn
	 */
	public PhysicalHierarchyReturn getPhysicalHierarchyReturn() {
		return physicalHierarchyReturn;
	}

	/**
	 * @param physicalHierarchyReturn
	 *            the physicalHierarchyReturn to set
	 */
	public void setPhysicalHierarchyReturn(
			PhysicalHierarchyReturn physicalHierarchyReturn) {
		this.physicalHierarchyReturn = physicalHierarchyReturn;
	}

	/**
	 * @return the addDisabled
	 */
	public boolean isAddDisabled() {
		if(selectedAgenciesDataMap!=null && !selectedAgenciesDataMap.isEmpty())
			return false;
		else 
			return true;
	}

	/**
	 * @param addDisabled the addDisabled to set
	 */
	public void setAddDisabled(boolean addDisabled) {
		this.addDisabled = addDisabled;
	}

	/**
	 * @param selectedAgenciesDataMap the selectedAgenciesDataMap to set
	 */
	public void setSelectedAgenciesDataMap(
			Map<String, PhysicalHierarchyOfficeSearchResult> selectedAgenciesDataMap) {
		this.selectedAgenciesDataMap = selectedAgenciesDataMap;
	}
	
	/**
	 * Returns the data model for the physicalHierarchyOfficeSearchResult table.
	 * 
	 * @return the data model for the physicalHierarchyOfficeSearchResult table.
	 */
	public List getPhysicalHierarchyOfficeSearchResultTableModel() {
		// Build a new list so sorting doesn't affect business object.
		physicalHierarchyOfficeSearchResultTableModel = new ArrayList();

		List valuesBO = getPhysicalHierarchyOfficeSearchResult();

		if (valuesBO != null) {
			for (int i = 0; i < valuesBO.size(); i++) {
				physicalHierarchyOfficeSearchResultTableModel.add(valuesBO.get(i));
			}

			// Sort list
			physicalHierarchyOfficeSearchResultSorter
					.sort(physicalHierarchyOfficeSearchResultTableModel);
		}
		return physicalHierarchyOfficeSearchResultTableModel;
	}

	/**
	 * Search button click event
	 * 
	 * @throws WebServiceException
	 */
	public void search() throws WebServiceException {
		physicalHierarchyOfficeSearchResult = null;
		// Reset the data scroller to the 1st page.
		setPhysicalHierarchyOfficeSearchResultDataScrollerPage(1);
		
		if (selectedAgenciesDataMap != null)
			selectedAgenciesDataMap.clear();
		//initialize Map if null
		else if(selectedAgenciesDataMap == null) {
			selectedAgenciesDataMap = new HashMap<String, PhysicalHierarchyOfficeSearchResult>();
		}
		
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		physicalHierarchySourceInfo.setSourceInfoLast(maxRecordCount);
		physicalHierarchySourceInfo.setSourceInfoOfficeID(physicalHierarchySourceInfo
				.getSourceInfoOfficeID());
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();

		PhysicalHierarchy physicalHier = (PhysicalHierarchy) getBean("physicalHierarchy");
		PhysicalHierarchyRequest physicalHierarchyRequest = (PhysicalHierarchyRequest) getBean("physicalHierarchyRequest");
		physicalHierarchyRequest.setSourceInfo(physicalHierarchySourceInfo);
		physicalHierarchyRequest.setTransSubType("search");
		physicalHierarchyRequest.setTransType("office");
		physicalHier.setUserAuthRequest(userAuthRequest);
		physicalHier.setPhysicalHierarchyRequest(physicalHierarchyRequest);

		try {
			// Invoke Physical Hierarchy Office Search Web Service
			PhysicalHierarchy response = (PhysicalHierarchy) getStub().process(physicalHier);
			if (response.getPhysicalHierarchyResponse() != null && response.getPhysicalHierarchyResponse().getSearchResult() != null
					&& response.getPhysicalHierarchyResponse().getSearchResult().getOfficeResultArr() != null) {
				
				physicalHierarchyOfficeSearchResult = Arrays
						.asList(response.getPhysicalHierarchyResponse().getSearchResult().getOfficeResultArr());
				setFieldChangeInd(false);
				setSelectAllDisabled(false);
				
				if (response.getPhysicalHierarchyResponse().getSearchResult().getMoreIndicator() != null
						&& response.getPhysicalHierarchyResponse().getSearchResult().getMoreIndicator().equalsIgnoreCase("yes")) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("search_refinement_required", maxRecordCount));
				}
			} else {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_agency_record"));
			}
			FacesContext.getCurrentInstance().renderResponse();
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		// Indicates that the web service does not return anything.
		if (physicalHierarchyOfficeSearchResult == null)
			physicalHierarchyOfficeSearchResult = new ArrayList<PhysicalHierarchyOfficeSearchResult>();
	}

	/**
	 * @return the selectAllDisabled
	 */
	public boolean isSelectAllDisabled() {
		return selectAllDisabled;
	}
	/**
	 * @param selectAllDisabled the selectAllDisabled to set
	 */
	public void setSelectAllDisabled(boolean selectAllDisabled) {
		this.selectAllDisabled = selectAllDisabled;
	}
	/**
	 * Returns the list of PhysicalHierarchyOfficeSearchResult objects.
	 * 
	 * @return the list of PhysicalHierarchyOfficeSearchResult objects.
	 */
	public List<PhysicalHierarchyOfficeSearchResult> getPhysicalHierarchyOfficeSearchResult() {
		return physicalHierarchyOfficeSearchResult;
	}

	/**
	 * Add button click event
	 * 
	 * @throws WebServiceException
	 */
	public String add()  {
		List<String> sourceInfoOidList = new ArrayList<String>();
		int index = 0;
		List<PhysicalHierarchyOfficeSearchResult> selectedAgencies = new ArrayList<PhysicalHierarchyOfficeSearchResult>();
		for (PhysicalHierarchyOfficeSearchResult p : getPhysicalHierarchyOfficeSearchResult()) {
			if (p.isSelected()) {
				sourceInfoOidList.add(p.getOfficeOid());
				selectedAgencies.add(p);
				index++;
			}
		}
		String[] sourceInfoOid = new String[index];
		for (int i = 0; i < sourceInfoOidList.size(); i++) {
			sourceInfoOid[i] = sourceInfoOidList.get(i);
		}
		physicalHierarchySourceInfo.setSourceInfoOid(sourceInfoOid);
		physicalHierarchySourceInfo.setSourceInfoOfficeID(null);
		FacesUtils.setRequestAttribute("PHYSHIERSOURCEINFO", physicalHierarchySourceInfo);
		FacesUtils.setRequestAttribute("SELECTEDAGENCIES", selectedAgencies);
		return "PHYSHIERSUMMARY";
	}

	/**
	 * 
	 * @param event
	 */
	public void onSelectAll(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (event.getNewValue() != null) {
			selectAll = (Boolean) event.getNewValue();
			if(!(event.getNewValue().equals(false) && event.getOldValue().equals(true) && fieldChangeInd)){
			int index = 0;
			if(selectedAgenciesDataMap!=null){
				selectedAgenciesDataMap.clear();
			}else
			selectedAgenciesDataMap= new HashMap();
			
						
				for (PhysicalHierarchyOfficeSearchResult p : (List<PhysicalHierarchyOfficeSearchResult>) getPhysicalHierarchyOfficeSearchResultTableModel()) {
					if (event.getNewValue().equals(true) && event.getOldValue().equals(false)) {
						p.setSelected(true);
					} else if (event.getNewValue().equals(false) && event.getOldValue().equals(true)) {
						p.setSelected(false);
					}

					getPhysicalHierarchyOfficeSearchResultTableModel().add(index, p);
					selectedAgenciesDataMap.put(p.getOfficeOid(), p);
					index++;

				}
			}
			if(selectAll)
			addDisabled = false;
			
		}
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "PHYSHIERASSIGNAGENCIES");
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * 
	 * @param event
	 */
	public void physicalHierarchyOfficeSearchResultSelectedRowChanged(
			ValueChangeEvent event) {

		PhysicalHierarchyOfficeSearchResult record = null;
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		record = getPhysicalHierarchyOfficeSearchResultSelectedObject();
		if (record != null) {
			try {
				setEffDt(DateHelper.parseDate9s(record.getEffectiveDate(), DateHelper.NUMERIC_FORMAT));
				setTermDate(DateHelper.parseDate9s(record.getTerminationDate(),DateHelper.NUMERIC_FORMAT));
			} catch (ParseException e) {
				setEffDt(null);
				e.printStackTrace();
			}
			
			setName(record.getName());
			setOfficeID(record.getOfficeID());
			FacesContext.getCurrentInstance().renderResponse();
		}

	}
	
	/**
	 * 
	 * @param event
	 * @throws BusinessException
	 */
	public void selectedChanged(ValueChangeEvent event) throws BusinessException{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		UIComponent comp = component.getParent();
		CustomHtmlDataTable table = (CustomHtmlDataTable) comp.getParent();
		int index = table.getRowIndex();
		selectedAgenciesDataMap.clear();

		if (getPhysicalHierarchyOfficeSearchResultTableModel().size() > 0) {
			for (int i = 0; i < getPhysicalHierarchyOfficeSearchResultTableModel().size(); i++) {
				PhysicalHierarchyOfficeSearchResult phyHierOffice = (PhysicalHierarchyOfficeSearchResult) getPhysicalHierarchyOfficeSearchResultTableModel()
						.get(i);
				if (selectAll && phyHierOffice.isSelected()) {
					phyHierOffice.setSelected(true);
					selectedAgenciesDataMap.put(phyHierOffice.getOfficeOid(), phyHierOffice);
				} else if (!selectAll && phyHierOffice.isSelected()) {
					selectedAgenciesDataMap.put(phyHierOffice.getOfficeOid(), phyHierOffice);
					phyHierOffice.setSelected(true);
				} else if (!selectAll && !phyHierOffice.isSelected())
					phyHierOffice.setSelected(false);

			}
		}
		selectAll = (getPhysicalHierarchyOfficeSearchResultTableModel().size()!=selectedAgenciesDataMap.size()?false:true);
		
		//this.fieldChangeInd = selectAll;
		if(!selectedAgenciesDataMap.isEmpty()){
			
			setAddDisabled(false); 
		}else{
			
			setAddDisabled(true);
		}
		
		
		if (getPhysicalHierarchyOfficeSearchResultTableModel().size() == selectedAgenciesDataMap.size()) {
			setAllSelected("Y");
		} else {
			setAllSelected("N");
		}
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "PHYSHIERASSIGNAGENCIES");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * @param selectedAgenciesDataList the selectedAgenciesDataList to set
	 */
	public void setSelectedAgenciesDataList(Map<String, PhysicalHierarchyOfficeSearchResult> selectedAgenciesDataMap) {
		this.selectedAgenciesDataMap = selectedAgenciesDataMap;
	}
	
	/**
	 * @return the selectedAgenciesDataList
	 */
	public Map<String, PhysicalHierarchyOfficeSearchResult> getSelectedAgenciesDataMap() {
		return selectedAgenciesDataMap;
	}
	
	/**
     *  cancel button action method.
     * 
     * @return  used to navigate the user back to SUMMARY page.
     */
    public String cancel() {
     	FacesUtils.setRequestAttribute("PHYSHIERSOURCEINFO", physicalHierarchySourceInfo);
    	return "PHYSHIERSUMMARY";
    }
}
