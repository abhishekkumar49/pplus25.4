package com.csc.fsg.life.webapp.pplus.producer;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.CovcommModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PolhierModel;
import com.csc.fsg.life.pplus.arch.bo.PolhierPcrCovcommPolhies1Pcrs3Model;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ProducerAccountListService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.EarningsIndexEarns;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: T0202, PPLUS-1745, T0199, ENH1267, PPLUS-2163, PPLUS-2164, PPLUS-2162, PPLUS-2198, PPLUS-2180  */

public class ProducerAccountListCustomBackingBean 
	extends ProducerAccountListBackingBean 
{
	private QuickTabBackingBean quickTabBackingBean;
	private List<AprModel> aprList = null;
	
	public QuickTabBackingBean getQuickTabBackingBean() { return quickTabBackingBean; }
	public void setQuickTabBackingBean(QuickTabBackingBean qt) { quickTabBackingBean = qt; }
	
	@Override
	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();

		displayActivePolicy = true;
		searchType = "A"; // Search All 
		String taxId = ((PPlusUserContext) getUserContext()).getTaxId();
		if (taxId != null && !taxId.trim().equals("")) // Navigates from Tax Id search
			fetchAgentListByMstrAgtId(taxId);
		populatePolicyListIndexBox();
		
	}
	
	private void fetchAgentListByMstrAgtId (String taxId) {
		AprModel model = (AprModel) getBean("aprModel");
		model.setMstrAgentId(taxId);
		try {
			aprList = ((ProducerAccountListService) getService("accountlistService")).selectByMstrAgtIdFromAPR(getUserContext(), model);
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
			e.printStackTrace();
		}
	}
	
	/**
	 * Return a flag indicating whether Company Code should be rendered.
	 * 
	 * @return boolean
	 */
	@Override
	public boolean isPolhierPcrCovcommPolhies1Pcrs3ModelCompanyCodeRendered(){
		if (aprList == null)
			return false;
		else
			return true;
	}
	
	public void producerPolicyListSearchOptionChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		getPolhierPcrCovcommPolhies1Pcrs3ModelTableComponent().gotoFirstPage();
		setPolhierPcrCovcommPolhies1Pcrs3ModelSelectedRows("");
		if (event.getNewValue().equals("A")) {
			populatePolicyListIndexBox();
		} else if (event.getNewValue().equals("B")) {
			resetDefaultValues();
		}
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, null);
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	private void resetDefaultValues(){
		planCode = null;
		policyStatus = null;
		productLine = "**";
		productGrouping = null;
		issueState = null;
		residentState = null;
		producerType = "ALL";
	}
	
	public String processSearch() {
		getPolhierPcrCovcommPolhies1Pcrs3ModelTableComponent().gotoFirstPage();
		setPolhierPcrCovcommPolhies1Pcrs3ModelSelectedRows("");
		polhierPcrCovcommPolhies1Pcrs3Model.clear();
		populatePolicyListIndexBox();
			
		return null;
	}
	
	private void populatePolicyListIndexBox () {
		if (aprList != null && aprList.size() > 0) {
			Iterator<AprModel> aprIter = aprList.iterator();
			while (aprIter.hasNext()) {
				AprModel model = aprIter.next();
				List<PolhierPcrCovcommPolhies1Pcrs3Model> policyList = getPolicyList(buildRequestObject(model.getCompanyCode(), model.getAgentId()));
				if (policyList != null && policyList.size() > 0)
					polhierPcrCovcommPolhies1Pcrs3Model.addAll(policyList);
			}
		} else {
			Producer producer = ((PPlusUserContext) getUserContext()).getCurrentProducer();
			polhierPcrCovcommPolhies1Pcrs3Model = getPolicyList(buildRequestObject(producer.getCompanyCode(), producer.getProducerId()));
		}
		sortList();
	}
	
	/**
	 * Sort the list by Company Code, Policy Number, Producer Id and Producer
	 * Profile.
	 */
	@SuppressWarnings("unchecked")
	private void sortList() {
		Collections.sort(polhierPcrCovcommPolhies1Pcrs3Model,
				new Comparator<PolhierPcrCovcommPolhies1Pcrs3Model>() {
					public int compare(PolhierPcrCovcommPolhies1Pcrs3Model model1, PolhierPcrCovcommPolhies1Pcrs3Model model2) {
						// First by Company Code - stop if this gives a result.
						int compCodeResult = model1.getCompanyCode().compareTo(model2.getCompanyCode());
						if (compCodeResult != 0) {
							return compCodeResult;
						}

						// Next by Policy Number
						int polNumResult = model1.getPolicyNumber().compareTo(model2.getPolicyNumber());
						if (polNumResult != 0) {
							return polNumResult;
						}

						// Next by Agent Id
						int agentIdResult = model1.getAgentId().compareTo(model2.getAgentId());
						if (agentIdResult != 0) {
							return agentIdResult;
						}

						// Finally by Agent Profile
						return model1.getAgentProfile().compareTo(model2.getAgentProfile());
					}
				});
	}
	
	private PolhierPcrCovcommPolhies1Pcrs3Model buildRequestObject(String companyCode, String agentId) {
		PolhierPcrCovcommPolhies1Pcrs3Model model = (PolhierPcrCovcommPolhies1Pcrs3Model) getBean("polhierPcrCovcommPolhies1Pcrs3Model");
		model.setCompanyCode(companyCode);
		model.setAgentId(agentId);
		
		if (searchType != null && searchType.equals("B")) {
			if (planCode != null && !planCode.trim().equals(""))
				model.setPlanCode(planCode.toUpperCase());
			if (policyStatus != null && !policyStatus.trim().equals(""))
				model.setPolicyStatus(policyStatus);
			if (productLine != null && !productLine.trim().equals("**"))
				model.setProductLine(productLine);
			if (productGrouping != null && !productGrouping.trim().equals(""))
				model.setProductGrouping(productGrouping);
			if (issueState != null && !issueState.trim().equals(""))
				model.setIssueState(issueState);
			if (residentState != null && !residentState.trim().equals(""))
				model.setResidentState(residentState);
			if (producerType != null && !producerType.trim().equals(""))
				model.setProducerType(producerType);
		}
		return model;
	}
	
	/**
	 * Fetch Policy list of Accounts associated with the current Producer. 
	 */
	private List<PolhierPcrCovcommPolhies1Pcrs3Model> getPolicyList(PolhierPcrCovcommPolhies1Pcrs3Model model) {
		
		List<PolhierPcrCovcommPolhies1Pcrs3Model> policyList = new ArrayList<PolhierPcrCovcommPolhies1Pcrs3Model>();
		try {
			if (searchType.equals("A") || model.getProducerType().equals("ALL")) {
				
				List<PolhierPcrCovcommPolhies1Pcrs3Model> agentPolicyList = buildAgentPolicyList(model);
				List<PolhierPcrCovcommPolhies1Pcrs3Model> servAgentPolicyList = ((ProducerAccountListService) getService("accountlistService"))
						.getPolicyListByServicingAgentId((PPlusUserContext) getUserContext(), model);
				
				if (agentPolicyList != null && agentPolicyList.size() > 0) {
					setCommRateOverride(agentPolicyList);
					policyList.addAll(agentPolicyList);
				}
				if (servAgentPolicyList != null && servAgentPolicyList.size() > 0) {
					setDefaultServicingAgent(servAgentPolicyList);
					policyList.addAll(servAgentPolicyList);
				}
				
			} else if (model.getProducerType().equals("AH") || model.getProducerType().equals("WP") || model.getProducerType().equals("SU")) {
				policyList =  buildAgentPolicyList(model);
				if (policyList != null && policyList.size() > 0) {
					setCommRateOverride(policyList);
				}
				
			} else if (model.getProducerType().equals("SR")) {
				policyList = ((ProducerAccountListService) getService("accountlistService"))
						.getPolicyListByServicingAgentId((PPlusUserContext) getUserContext(), model);
				if (policyList != null && policyList.size() > 0) {
					setDefaultServicingAgent(policyList);
				}
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		return policyList;
	}
	
	private List<PolhierPcrCovcommPolhies1Pcrs3Model> buildAgentPolicyList(PolhierPcrCovcommPolhies1Pcrs3Model model) 
			throws DataAccessException, BusinessException {
		List<PolhierPcrCovcommPolhies1Pcrs3Model> agentPolicyList = new ArrayList<PolhierPcrCovcommPolhies1Pcrs3Model>();
		
		List<PolhierModel> polhierList =  getPolicyProducerGrpListByCompanyCodeAgentId(model);
		Map<String, String> policyProdGrpMap = buildPolicyProducerGroupMap(polhierList);
		
		if (policyProdGrpMap != null) {
			for (Iterator itt = policyProdGrpMap.entrySet().iterator(); itt.hasNext();) {
				Map.Entry nextEntry = (Map.Entry)itt.next();
				model.setPolicyNumber((String)nextEntry.getKey());
				String prodGrpCodeStr = (String)nextEntry.getValue();
				String prodGrpCodeArr [] = null;
				if (prodGrpCodeStr.contains(":")) {
					prodGrpCodeArr  = prodGrpCodeStr.split(":");
				}
				if (prodGrpCodeArr != null) {
					for (int i = 0; i < prodGrpCodeArr.length; i++) {
						model.setProducerGrpCode(prodGrpCodeArr[i]);
						agentPolicyList.addAll(getAgentPolicyList(model));
					}
				} else {
					model.setProducerGrpCode(prodGrpCodeStr);
					agentPolicyList.addAll(getAgentPolicyList(model));
				}
			}
		}
		return agentPolicyList;
	}
	
	private List<PolhierModel> getPolicyProducerGrpListByCompanyCodeAgentId(PolhierPcrCovcommPolhies1Pcrs3Model model) 
			throws DataAccessException, BusinessException {
		PolhierModel polhierModel = (PolhierModel) getBean("polhierModel");
		polhierModel.setCompanyCode(model.getCompanyCode());
		polhierModel.setAgentId(model.getAgentId());
		
		return ((ProducerAccountListService) getService("accountlistService"))
				.getPolicyProducerGrpListByCompanyCodeAgentIdFromPOLHIER((PPlusUserContext) getUserContext(), polhierModel);
	}
	
	private Map<String, String> buildPolicyProducerGroupMap(List<PolhierModel> polhierList) {
		Map<String, String> policyProdGrpMap = null;
		if (polhierList != null && polhierList.size() > 0) {
			policyProdGrpMap = new HashMap<String, String>();
			for (PolhierModel polhierModel : polhierList) {
				if (policyProdGrpMap.get(polhierModel.getPolicyNumber().trim()) != null) {
					String prodGrpCodeStr = policyProdGrpMap.get(polhierModel.getPolicyNumber().trim()) + ":" + polhierModel.getProducerGrpCode();
					policyProdGrpMap.put(polhierModel.getPolicyNumber().trim(), prodGrpCodeStr);
				} else
					policyProdGrpMap.put(polhierModel.getPolicyNumber().trim(), polhierModel.getProducerGrpCode());
			}
		}
		return policyProdGrpMap;
	}
	
	private List<PolhierPcrCovcommPolhies1Pcrs3Model> getAgentPolicyList(PolhierPcrCovcommPolhies1Pcrs3Model model) throws DataAccessException, BusinessException {
		List<PolhierPcrCovcommPolhies1Pcrs3Model> agentPolictList = new ArrayList<PolhierPcrCovcommPolhies1Pcrs3Model>();
		if (model.getProducerGrpCode().equals("01")) {
			agentPolictList = ((ProducerAccountListService) getService("accountlistService")).
					getAgentPCRPolicy((PPlusUserContext) getUserContext(), model);
		}
		
		if (!model.getProducerGrpCode().equals("01")) {
			if (dataExistInCOVCOMM(model)) {
				agentPolictList = ((ProducerAccountListService) getService("accountlistService")).
						getAgentCOVCOMMPolicy((PPlusUserContext) getUserContext(), model);
			} else {
				agentPolictList = ((ProducerAccountListService) getService("accountlistService")).
						getAgentPCRPolicy((PPlusUserContext) getUserContext(), model);
			}
		}
		return agentPolictList;
	}
	
	private boolean dataExistInCOVCOMM(PolhierPcrCovcommPolhies1Pcrs3Model model) throws DataAccessException, BusinessException {
		CovcommModel covcommModel = (CovcommModel) getBean("covcommModel");
		covcommModel.setCompanyCode(model.getCompanyCode());
		covcommModel.setPolicyNumber(model.getPolicyNumber());
		covcommModel.setProducerGrpCode(model.getProducerGrpCode());
		List<CovcommModel> covCommList = ((ProducerAccountListService) getService("accountlistService")).inquireCOVCOMM(covcommModel, getUserContext());
		if (covCommList != null && covCommList.size() > 0)
			return true;
		
		return false;
	}
	
	private void setDefaultServicingAgent(List<PolhierPcrCovcommPolhies1Pcrs3Model> policyList) {
		Iterator<PolhierPcrCovcommPolhies1Pcrs3Model> iter = policyList.iterator();
		while(iter.hasNext()) {
			PolhierPcrCovcommPolhies1Pcrs3Model model = iter.next();
			if (model.getAgentId().trim().equals(model.getDefaultServicingAgentId().trim()))
				model.setDefaultServicingAgent("Y");
			else
				model.setDefaultServicingAgent("N");
		}
	}
	
	private void setCommRateOverride(List<PolhierPcrCovcommPolhies1Pcrs3Model> policyList) {
		Iterator<PolhierPcrCovcommPolhies1Pcrs3Model> policyIter = policyList.iterator();
		while (policyIter.hasNext()) {
			PolhierPcrCovcommPolhies1Pcrs3Model model = policyIter.next();
			model.setCommRate(formatCommRateOverride(model.getCommRate()));
		}
	}
	
	private String formatCommRateOverride(String commRateOverride) {
		if (commRateOverride.equals("0"))
			return "";
		if (commRateOverride.length() < 9) {
			commRateOverride = leftPad(commRateOverride, (9 - commRateOverride.length()), '0');
		}
		return Integer.valueOf(commRateOverride.substring(0, 3)).toString() + "." + commRateOverride.substring(3, 6);
	}
	
	/**
     * Left pad a String with a specified character..</p>
     *
     * @param str  the String to pad out, may be null
     * @param size  the size to pad to
     * @param padChar  the character to pad with
     * @return left padded String 
     */
	private String leftPad(String str, int size, char padChar) {
		StringBuffer buffer = new StringBuffer();
		for (int i = 0; i < size; i++)
			buffer.append(padChar);
		return buffer.toString() + str.trim();
	}

	public void polhierPcrCovcommPolhies1Pcrs3ModelSelectedRowChanged(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {
		ServiceParam param = buildServiceParam();
		UIComponent component = event.getComponent();
		
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		PolhierPcrCovcommPolhies1Pcrs3Model model = (PolhierPcrCovcommPolhies1Pcrs3Model) getBean("polhierPcrCovcommPolhies1Pcrs3Model");
		if (getPolhierPcrCovcommPolhies1Pcrs3ModelSelectedObject() != null)
			model = getPolhierPcrCovcommPolhies1Pcrs3ModelSelectedObject();

		if (model == null) {
			FacesUtils.addErrorMessage("Record Not Selected");
			return;
		}

		Producer producer = ((PPlusUserContext) getUserContext()).getCurrentProducer();
		PolicyCommission policyComm = (PolicyCommission) getBean("policyCommission");
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.setMasterId(DAOUtils.getJustifiedString(model.getPolicyNumber().trim(), 15).toUpperCase());
		inquiryRequest.setCompanyCode(producer.getCompanyCode());

		try {
			policyComm = (PolicyCommission) ((ProducerAccountListService) getService("accountlistService")).findPolicy(param, inquiryRequest);
		} catch (BusinessException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}

		// Set MODE info of the application
		((PPlusUserContext) getUserContext()).setCurrentPolicy(policyComm);
		((PPlusUserContext) getUserContext()).setTypeOfSearch("GENERAL");
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		sessionData.initPolicy(policyComm);

		// close the tabs for entry to the page
		FacesUtils.resetManagedBean("QuickTabBackingBean");
		quickTabBackingBean.setActiveTab(null);
		quickTabBackingBean.setWidth(0);

		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "GENERAL");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	public void displayActiveAccountOnly(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		FacesContext.getCurrentInstance().renderResponse();
	}	
		
	@Override
	public List<PolhierPcrCovcommPolhies1Pcrs3Model> getPolhierPcrCovcommPolhies1Pcrs3ModelTableModel() {
		@SuppressWarnings("unchecked")
		List<PolhierPcrCovcommPolhies1Pcrs3Model> allRows = super.getPolhierPcrCovcommPolhies1Pcrs3ModelTableModel();
		if (!displayActivePolicy)
			return allRows;

		int today = DateHelper.toInt(new Date());
		List<PolhierPcrCovcommPolhies1Pcrs3Model> visibleRows = new ArrayList<PolhierPcrCovcommPolhies1Pcrs3Model>();

		for (int i = 0, n = allRows.size(); i < n; i++) {
			PolhierPcrCovcommPolhies1Pcrs3Model row = allRows.get(i);

			int rowTermDate = 99991231;
			if (row.getTerminationDte() != null)
				rowTermDate = DateHelper.toInt(row.getTerminationDte());

			if (rowTermDate > today)
				visibleRows.add(row);
		}
		return visibleRows;
	}
	
	@Override
	public String generateExcelFileToExportPolhierPcrCovcommPolhies1Pcrs3ModelData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Policy List Index");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet1(sheet, 1);
		try {
	        OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Policy List Index Data.xlsx");
	        workbook.write(os);
	        os.flush();
	        os.close();
	        FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		
		return "success";
	}
	
	/**
     * Add columns in the excel sheet.
     * 
     * @param sheet
     * @param rowNum
     *            row number in which columns need to be added.
     */
	
	private void addColumnsInExcelSheet(Sheet sheet, int rowNum) {
		List<String> columnNames = new ArrayList<String>();
		columnNames.add("Policy");
		columnNames.add("Producer Group");
		columnNames.add("Producer ID");
		columnNames.add("Profile");
		columnNames.add("Level");
		columnNames.add("Writing Producer ID");
		columnNames.add("Profile");
		columnNames.add("Role");
		columnNames.add("Effective Date");
		columnNames.add("Validation Ind");
		columnNames.add("Contract Type");
		columnNames.add("Override %");
		columnNames.add("Override Table Entry");
		columnNames.add("Skip Calc Ind");
		columnNames.add("Default Servicing Agent");
		columnNames.add("Plan Code");
		columnNames.add("Policy Status");
		columnNames.add("Product Grouping");
		columnNames.add("Product Line");
		columnNames.add("Issue State");
		columnNames.add("Resident State");

		Cell cell = null;
		Row row = sheet.createRow(rowNum++);
		for (int i = 0; i < columnNames.size(); i++) {
			cell = row.createCell(i);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(columnNames.get(i));
		}
	}
	
	/**
     * Add rows in the excel sheet.
     * 
     * @param sheet
     * @param rowNum
     *            Starting index of row from which all rows need to be added.
     */
	
	private void addRowsInExcelSheet1(Sheet sheet, int rowNum) {

		List<PolhierPcrCovcommPolhies1Pcrs3Model> policyList = getPolhierPcrCovcommPolhies1Pcrs3ModelTableModel();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < policyList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhierPcrCovcommPolhies1Pcrs3Model) policyList.get(i)).getPolicyNumber());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhierPcrCovcommPolhies1Pcrs3Model) policyList.get(i)).getProducerGrpCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhierPcrCovcommPolhies1Pcrs3Model) policyList.get(i)).getAgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhierPcrCovcommPolhies1Pcrs3Model) policyList.get(i)).getAgentProfile());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhierPcrCovcommPolhies1Pcrs3Model) policyList.get(i)).getHierarchyLevel());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhierPcrCovcommPolhies1Pcrs3Model) policyList.get(i)).getLevel1AgentId());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhierPcrCovcommPolhies1Pcrs3Model) policyList.get(i)).getLevel1AgentPro());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhierPcrCovcommPolhies1Pcrs3Model) policyList.get(i)).getLvl1AgentRoleCd());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(policyList.get(i).getPolicyEffectDte()));
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhierPcrCovcommPolhies1Pcrs3Model) policyList.get(i)).getValidationInd());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "ContractTypeCode", policyList.get(i).getContractTypeCode()));
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhierPcrCovcommPolhies1Pcrs3Model) policyList.get(i)).getCommRate());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhierPcrCovcommPolhies1Pcrs3Model) policyList.get(i)).getTblEntryOride());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhierPcrCovcommPolhies1Pcrs3Model) policyList.get(i)).getSkipCalcInd());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhierPcrCovcommPolhies1Pcrs3Model) policyList.get(i)).getDefaultServicingAgent());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PolhierPcrCovcommPolhies1Pcrs3Model) policyList.get(i)).getPlanCode());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "PolicyStatus", policyList.get(i).getPolicyStatus()).toUpperCase());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "PRODUCT_GROUPING", policyList.get(i).getProductGrouping()).toUpperCase());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "PRODUCT_LINE", policyList.get(i).getProductLine()).toUpperCase());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "StateCode", policyList.get(i).getIssueState()).toUpperCase());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "StateCode", policyList.get(i).getResidentState()).toUpperCase());
		}
	}
}
