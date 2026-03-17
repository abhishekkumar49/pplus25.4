package com.csc.fsg.life.webapp.pplus.policy;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.common.util.NumberHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.FlexCompSchemaData;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_schemaModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.bo.Polhies1Model;
import com.csc.fsg.life.pplus.arch.bo.Pprs1Model;
import com.csc.fsg.life.pplus.arch.bo.SchemaCellData;
import com.csc.fsg.life.pplus.arch.bo.SchemaColumnData;
import com.csc.fsg.life.pplus.arch.bo.ValidationIndex;
import com.csc.fsg.life.pplus.arch.service.PolicyProducerService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecord;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecords;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordsPolicyHierarchy;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecords;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroups;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroupsProducerRecord;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;


/* Modifications: PP1402-52, ENH1146B, T0202, PPLUS-1011, T0199, PPLUS-2703, PPLUSDEV-8004, PPLUSDEV-11023, ENH1341 */

public class PolicyProducerCustomBackingBean extends PolicyProducerBackingBean{
	
	private ProducerGroupRecordsProducerGroups records;
	String prodGrp;	
	
	List<SelectItem> generalGroup = new ArrayList<SelectItem>();
	List<SelectItem> generalRole = new ArrayList<SelectItem>();
	List<SelectItem> generalProducer = new ArrayList<SelectItem>();
	private FacesErrorUtil errorUtil = null;
	private boolean flexCompRendered = false;
	/**
	 * Default constructor.
	 */
	public PolicyProducerCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyProducerCustom");
	}
	
	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();

		producerGroupRecordsProducerGroups = (ProducerGroupRecordsProducerGroups) getBean("producerGroupRecordsProducerGroups");
		producerGroupRecordsProducerGroups.init(getUserContext());

		prodGrp = (String) FacesUtils.getRequestValue("prodGrp");
		if (prodGrp != null) {
			setSearchRadio("B");
			setGeneral_Gp(prodGrp);
		} else
			setSearchRadio("A");

		fetchProducerGroups();
		flexCompRendered =false;
	}
	
	/**
	 * Return a flag indicating whether the flexCompSchemaInfo group should be rendered.
	 * 
	 * @return boolean
	 */
	public boolean isFlexCompRendered() {
		return flexCompRendered;
	}
	
	private String fetchProducerGroups() throws BusinessException {
		ServiceParam param = buildServiceParam();
		try
		{
			policyHierarchyRecords = (PolicyHierarchyRecords)getBean("policyHierarchyRecords");
			String agentName = "";
			String agentId ;
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setMasterId(DAOUtils.getJustifiedString(((PPlusUserContext)getUserContext()).getCurrentPolicy().getPolicyNumber().trim(), 15));
			
			ProducerGroupRecords producerGroupRecords = (ProducerGroupRecords)getPolicyProducerService().inquireProducerGroup(param, inquiryRequest);
			List <ProducerGroupRecordsProducerGroupsProducerRecord> producerGroupRecordsProducerGroupsTemp= new ArrayList<ProducerGroupRecordsProducerGroupsProducerRecord>();
			
			for(int i=0; i<producerGroupRecords.getProducerGroupRecordsProducerGroups().size(); i++){
				producerGroupRecordsProducerGroupsTemp.addAll(producerGroupRecords.getProducerGroupRecordsProducerGroups().get(i).getProducerGroupRecordsProducerGroupsProducerRecord());
			}
			
			if (producerGroupRecordsProducerGroups == null) {
				producerGroupRecordsProducerGroups = (ProducerGroupRecordsProducerGroups) getBean("producerGroupRecordsProducerGroups");
			} else {
				producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().clear();
				producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().addAll(producerGroupRecordsProducerGroupsTemp);

				// setting the agent name
				int count = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().size();

				for (int i = 0; i < count; i++) {
					agentId = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecAgentId();
					agentName = fetchAgentName(agentId);
					producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).setProdRecAgentName(agentName);
				}
			}
			records = producerGroupRecordsProducerGroups;
		} catch (BusinessException e){
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: "+ e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}
		return "success";
	}
	
	private String fetchAgentName(String agentId) {
		try {
			AprModel aprModel = (AprModel) getBean("aprModel");
			aprModel.setCompanyCode(getUserContext().getCompanyCode());
			aprModel.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
			aprModel = getPolicyProducerService().inquireAPRByCompanyCodeAgentId(aprModel, getUserContext());
			
			MprModel mprModel = fetchMPRByMasterCompanyCodeAgentId(aprModel);
			if (mprModel != null) {
				if (mprModel.getPayNameCode().equalsIgnoreCase("I")) {
					return mprModel.getFirstName() + " "+ mprModel.getLastName();
				} else if (mprModel.getPayNameCode().equalsIgnoreCase("C") || mprModel.getPayNameCode().equalsIgnoreCase("N")) {
					return mprModel.getCorporateName();
				}
			}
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
		return "";
	}
	
	private MprModel fetchMPRByMasterCompanyCodeAgentId(AprModel aprModel) throws DataAccessException, BusinessException {
		MprModel mprModel = (MprModel)getBean("mprModel");
		if(aprModel != null) {
			mprModel.setMstrCompanyCode(aprModel.getMstrCompanyCode());
			mprModel.setMstrAgentId(aprModel.getMstrAgentId());
			mprModel = getPolicyProducerService().inquireMPRByMasterCompanyCodeAgentId(mprModel, getUserContext());
		}
		return mprModel;
	}
	
	public List<SelectItem> getGeneral_GpOptions() {
		if (generalGroup.isEmpty()) {
			Map<String, String> map = new TreeMap<String, String>();
			generalGroup.add(new SelectItem(" ", "All"));
			Iterator<ProducerGroupRecordsProducerGroupsProducerRecord> iterator = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().iterator();
			ProducerGroupRecordsProducerGroupsProducerRecord producerGroupRecordsProducerGroupsProducerRecord;
			while (iterator.hasNext()) {
				producerGroupRecordsProducerGroupsProducerRecord = iterator.next();
				String producerGp = producerGroupRecordsProducerGroupsProducerRecord.getProdRecProdGroupCode();
				map.put(producerGp, producerGp);
			}
			generalGroup.addAll(SelectHelper.setUpSelectItem(map));
		}
		return generalGroup;
	}

	public List<SelectItem> getGeneral_RoleOptions() {
		if(generalRole.isEmpty()) {
			Map<String,String> map=new TreeMap<String, String>();		
			generalRole.add(new SelectItem(" ", "All Roles"));
			Iterator<ProducerGroupRecordsProducerGroupsProducerRecord> iterator = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().iterator();
			
			ProducerGroupRecordsProducerGroupsProducerRecord producerGroupRecordsProducerGroupsProducerRecord;
			while (iterator.hasNext()) {
				producerGroupRecordsProducerGroupsProducerRecord = iterator.next();
				String producerRole = producerGroupRecordsProducerGroupsProducerRecord.getProdRecAgentRoleCode();
				map.put(producerRole, producerRole);
			}
			generalRole.addAll(SelectHelper.setUpSelectItem(map));
		}
		return generalRole;
	}
	
	public List<SelectItem> getGeneral_ProducerOptions() {
		if (generalProducer.isEmpty()) {
			Map<String, String> map = new TreeMap<String, String>();
			generalProducer.add(new SelectItem(" ", "All Producer"));
			Iterator<ProducerGroupRecordsProducerGroupsProducerRecord> iterator = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().iterator();

			ProducerGroupRecordsProducerGroupsProducerRecord producerGroupRecordsProducerGroupsProducerRecord;
			while (iterator.hasNext()) {
				producerGroupRecordsProducerGroupsProducerRecord = iterator.next();
				String agentId = producerGroupRecordsProducerGroupsProducerRecord.getProdRecAgentId();
				map.put(agentId, agentId);
			}
			generalProducer.addAll(SelectHelper.setUpSelectItem(map));
		}
		return generalProducer;
	}
	
	public void producerGroupRecordsProducerGroupsProducerRecordSelectedRowChanged(
			ValueChangeEvent event) {
		
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject() != null){
			try {
				populateProducerHierarchyTable(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject());
				displayFlexCompData(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject());
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
			}
		}else{
			clearFlexCompData();
		}
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null,"POLPRODUCER");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Clear the FlexComp Data
	 */
	private void clearFlexCompData(){
		flexCompSchemaData = new ArrayList();
		columns.clear();
		flexCompSchemaDataTableModel = new ArrayList();
	}
	
	/**
	 * To be invoked when a row is selected from the Producer Group Index to fetch Flex Comp Data
	 * 
	 * @param producerGroupRecordsProducerGroupsProducerRecord
	 * @return String literal used for JSF navigation.
	 * @throws BusinessException 
	 * @throws DataAccessException 
	 */
	private String displayFlexCompData(ProducerGroupRecordsProducerGroupsProducerRecord producerGroupRecordsProducerGroupsProducerRecord) throws DataAccessException, BusinessException{
		clearFlexCompData();
		
		Pprs1Model pprs1Model = (Pprs1Model)getBean("pprs1Model"); 
		pprs1Model.setCompanyCode(getUserContext().getCompanyCode());
		pprs1Model.setProducerGrpCode(producerGroupRecordsProducerGroupsProducerRecord.getProdRecProdGroupCode());
		pprs1Model.setPolicyNumber(producerGroupRecordsProducerGroupsProducerRecord.getProdRecPolicyNumber().trim());
		pprs1Model.setLevel1AgentId(producerGroupRecordsProducerGroupsProducerRecord.getProdRecAgentId());
		pprs1Model.setLevel1AgtPro(producerGroupRecordsProducerGroupsProducerRecord.getProdRecAgentProfile().trim());
		List<Pprs1Model> pprs1List = 
				(List<Pprs1Model>)getPolicyProducerService().selectListFromPPRS1(pprs1Model, getUserContext());
		
		//If PPRS1 record exists for writing agent, get the flex comp data
		if(pprs1List.size() != 0 && pprs1List != null){
			flexCompRendered = true;
			List<PolicyHierarchyRecordsPolicyHierarchy> hierarchyLevelList = policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy();
			populateFlexCompSchemaTable(hierarchyLevelList,pprs1List);
		}
		
		return "success";
	}
	
	/**
	 * To fetch the Flex Comp Data- Level, ProducerID, Schema Type and Schema Value
	 * @param hierarchyLevelList
	 * @param pprs1List
	 */
	private void populateFlexCompSchemaTable( List<PolicyHierarchyRecordsPolicyHierarchy> hierarchyLevelList, List<Pprs1Model> pprs1List) {
		String[] hierarchyLevels = new String[hierarchyLevelList.size()];
		String[] hierarchyLevelsNames = new String[hierarchyLevelList.size()];
		
		//set values for level and Producer ID Column
		for (int i = 0; i < hierarchyLevels.length; i++) {
			String hierarchyLevelString = (hierarchyLevelList.get(i)).getHierarchyLevel().toString();
			hierarchyLevels[i] = NumberHelper.zeroFill(hierarchyLevelString, 2);
			hierarchyLevelsNames[i] = (hierarchyLevelList.get(i)).getCorporateName();
		}
		
		for (int i = 0; i < hierarchyLevels.length; i++) {
			FlexCompSchemaData schemaData = (FlexCompSchemaData) getBean("flexCompSchemaData");
			schemaData.setLevel(hierarchyLevels[i]);
			schemaData.setProducerName(hierarchyLevelsNames[i]);

			flexCompSchemaData.add(schemaData);
		}
		
		if (flexCompSchemaData.size() > 0
				&& ((FlexCompSchemaData) flexCompSchemaData.get(0)).getLevel().equalsIgnoreCase("01"))
			Collections.reverse(flexCompSchemaData);
		
		//If SchemaId exists, get SchemaName
		ArrayList<SchemaColumnData> schemaColumns = new ArrayList<SchemaColumnData>();
		SchemaColumnData schemaCol = null;
		Boolean isSchemaDataValid = true;
		for(Pprs1Model columnData : pprs1List){
			schemaCol = new SchemaColumnData();
			if ((columnData.getFlexCompSchemaId() != null && columnData.getFlexCompSchemaId().length() != 0)) {
				Flexible_compensation_schemaModel model = (Flexible_compensation_schemaModel) getBean("flexible_compensation_schemaModel");
				model.setSchemaId(Integer.valueOf(columnData.getFlexCompSchemaId()));
				try {
					model = getPolicyProducerService().getSchemaNameBySchemaId(model, buildServiceParam());
				} catch (DataAccessException e) {
                    if (e.getCause() instanceof SQLException) {
                        String sqlState = ((SQLException) e.getCause()).getSQLState();
                        FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
                    } else {
                        e.printStackTrace();
                        FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
                    }
					return;
				} catch (BusinessException e) {
					FacesUtils.addErrorMessages(e);
					return;
				}
				if (StringUtils.hasText(model.getSchemaName()))
					schemaCol.setSchemaName(model.getSchemaName());
			}
			if (StringUtils.hasText(schemaCol.getSchemaName())) {
				if (schemaCol.getSchemaName().split("-").length > flexCompSchemaData.size()) {
					isSchemaDataValid = false;
					break;
				} 
			}
			schemaCol.setSchemaId(Long.valueOf(columnData.getFlexCompSchemaId()));
			schemaCol.setColumnHeader(getSchemaTypeDisplayValue(columnData.getFlexCompSchemaType()));
			schemaCol.setSchemaType(columnData.getFlexCompSchemaType());
			schemaColumns.add(schemaCol);
		}
		
		columns = (List<SchemaColumnData>) schemaColumns.clone();
		
		if (!isSchemaDataValid) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("schema_levels_exceed_hierarchy_levels"));
		} else {
			for (int i = 0; i < flexCompSchemaData.size(); i++) {
				FlexCompSchemaData schemaData = (FlexCompSchemaData) flexCompSchemaData.get(i);
				ArrayList<SchemaCellData> schemaCells = new ArrayList<SchemaCellData>();
				for (int columnCount = 0; columnCount < schemaColumns.size(); columnCount++) {
						SchemaCellData schemaCell = (SchemaCellData) getBean("schemaCellData");
						schemaCell.setDisabled(true);
						if (StringUtils.hasText(schemaColumns.get(columnCount).getSchemaName())) {
							String schemaValues[] = schemaColumns.get(columnCount).getSchemaName().split("-");
							if (i >= flexCompSchemaData.size() - schemaValues.length){
								schemaCell.setCellValue(schemaValues[(schemaValues.length - 1) - (i - (flexCompSchemaData.size() - schemaValues.length))]);
							}else{
								isSchemaDataValid = false;
								schemaCell.setCellValue("0.0000");
							}
								
							}
							
						schemaCells.add(schemaCell);
				}
				schemaData.setCells(schemaCells);
				flexCompSchemaDataTableModel.add(schemaData);
			}
			if (!isSchemaDataValid) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("hierarchy_levels_exceed_schema_levels"));
			}
			Collections.reverse(flexCompSchemaDataTableModel);
			Collections.reverse(flexCompSchemaData);
		} 
		
	}
	
	private String getSchemaTypeDisplayValue(String schemaTypeCoreValue) {
		Map<String, String> schemaTypeMap = getAllowableValues("SCHEMA_TYPE");
		return schemaTypeMap.get(schemaTypeCoreValue);
	}
	
	private String populateProducerHierarchyTable(ProducerGroupRecordsProducerGroupsProducerRecord producerGroupRecordsProducerGroupsProducerRecord) throws BusinessException
	{
		ServiceParam param = buildServiceParam();
		setPolicyHierarchyRecordsPolicyHierarchySelectedRows("");
		clearHierarchyFields();
		policyHierarchyRecords = (PolicyHierarchyRecords)getBean("policyHierarchyRecords");
		policyHierarchyRecords.init(getUserContext());
		try
		{
			InquiryRequest inquiryRequest;
			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(((PPlusUserContext)getUserContext()).getCurrentPolicy().getPolicyNumber().trim(), 15));
			inquiryRequest.setProducerGrp(producerGroupRecordsProducerGroupsProducerRecord.getProdRecProdGroupCode());
			inquiryRequest.setRoleCode(producerGroupRecordsProducerGroupsProducerRecord.getProdRecAgentRoleCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(producerGroupRecordsProducerGroupsProducerRecord.getProdRecAgentId(), 10));
			inquiryRequest.setAgentProfile(producerGroupRecordsProducerGroupsProducerRecord.getProdRecAgentProfile());
			inquiryRequest.setPplusDateKey(producerGroupRecordsProducerGroupsProducerRecord.getProdRecTerminationDate());
			
			policyHierarchyRecords = (PolicyHierarchyRecords)getPolicyProducerService().inquireProducerHierarchy(param, inquiryRequest);
			
			for(int i=0; i<policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().size(); i++) {
				if (policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getCorporateName() == null
						|| policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy()
								.get(i).getCorporateName().equals("")) {
					policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).setCorporateName(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getFirstName() + " " + policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getLastName());
				}
				/*if(!policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getSexCode().equalsIgnoreCase("E")){
					policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).setCorporateName(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getFirstName() + " " + policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getLastName());
				}*/
			}
		}catch (BusinessException e){
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}			
		catch (Exception e)
		{
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}
		return "success";
	}	
	
	public void policyHierarchyRecordsPolicyHierarchySelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if(getPolicyHierarchyRecordsPolicyHierarchySelectedObject()!=null )
			setPolicyHierarchyDetailFields();
		
		if(event.getNewValue().equals("")) {
			//setPolicyHierarchyRecordsPolicyHierarchySelectedRows(String.valueOf(event.getOldValue()));
			setPolicyHierarchyRecordsPolicyHierarchySelectedRows("");
			clearHierarchyFields();
		}
	}
	
	public void clearHierarchyFields() throws BusinessObjectException{
		setAgentName("");
		policyHierarchyRecord.setProducerGroupCode("");
		policyHierarchyRecord.setAgentId("");
		policyHierarchyRecord.setAgentProfile("");
		policyHierarchyRecord.setHierarchyLevel("");
		policyHierarchyRecord.setLevel1AgentRoleCode("");
		policyHierarchyRecord.setOverrideIndicator("");
		policyHierarchyRecord.setCommissionRateOverride(null);
		policyHierarchyRecord.setTableEntryOverride("");
		policyHierarchyRecord.setSkipCalculationsInd("");
		policyHierarchyRecord.setHierarchyEffectiveDate(null);
		setFirstYearCommissions_Regular(null);
		policyHierarchyRecord.getPolicyHierarchyRecordFirstYearCommissions().setDumpInCommissions(null);
		setFirstYearCommission_SubTotal1(null);
		policyHierarchyRecord.getPolicyHierarchyRecordFirstYearCommissions().setCategory1Commissions(null);
		policyHierarchyRecord.getPolicyHierarchyRecordFirstYearCommissions().setCategory2Commissions(null);
		policyHierarchyRecord.getPolicyHierarchyRecordFirstYearCommissions().setCategory3Commissions(null);
		setFirstYearCommission_SubTotal2(null);
		setRenewalCommissions_Regular(null);
		policyHierarchyRecord.getPolicyHierarchyRecordRenewalCommissions().setDumpInCommissions(null);
		setRenewalCommission_SubTotal1(null);
		policyHierarchyRecord.getPolicyHierarchyRecordRenewalCommissions().setCategory1Commissions(null);
		policyHierarchyRecord.getPolicyHierarchyRecordRenewalCommissions().setCategory2Commissions(null);
		policyHierarchyRecord.getPolicyHierarchyRecordRenewalCommissions().setCategory3Commissions(null);
		setRenewalCommission_SubTotal2(null);
		setCommissionsServiceFee_Regular(null);
		setCommissionsServiceFee_DumpInCommissions(null);
		setCommissionsServiceFee_SubTotal1(null);
		setCommissionsServiceFee_Category1(null);
		setCommissionsServiceFee_Category2(null);
		setCommissionsServiceFee_Category3(null);
		setCommissionsServiceFee_SubTotal2(null);
		policyHierarchyRecord.setCoiCommissions(null);
		policyHierarchyRecord.setAssetBasedCommissions(null);
		policyHierarchyRecord.setExpenseAllowances(null);
		policyHierarchyRecord.setSurrenderedCommissions(null);
		policyHierarchyRecord.setSurrenderedExpAllowances(null);
	}
	
	private void setPolicyHierarchyDetailFields() throws ServiceManagerException, BusinessException
	{
		ServiceParam param = buildServiceParam();
		policyHierarchyRecord = (PolicyHierarchyRecord)getBean("policyHierarchyRecord");
		
		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		PolicyHierarchyRecordsPolicyHierarchy hierarchySelectedRecord = getPolicyHierarchyRecordsPolicyHierarchySelectedObject();
		
		inquiryRequest.setProducerGrp(hierarchySelectedRecord.getProducerGroupCode());
		inquiryRequest.setRoleCode(hierarchySelectedRecord.getLevel1AgentRoleCode()); 
		inquiryRequest.setPplusDcWritingAgent(DAOUtils.getJustifiedString(hierarchySelectedRecord.getLevel1AgentId(), 10));
		inquiryRequest.setWritingAgentProfile(hierarchySelectedRecord.getLevel1AgentProfile());
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(hierarchySelectedRecord.getAgentId(), 10));
		inquiryRequest.setAgentProfile(hierarchySelectedRecord.getAgentProfile());
		inquiryRequest.setPplusDateKey(hierarchySelectedRecord.getHierarchyEffectiveDate());
		inquiryRequest.setCompanyCode(hierarchySelectedRecord.getCompanyCode());	
		inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(hierarchySelectedRecord.getPolicyNumber(), 15));
			
		policyHierarchyRecord = (PolicyHierarchyRecord)getPolicyProducerService().getPolicyHierarchy(param , inquiryRequest);
		
		if(getPolicyHierarchyRecordsPolicyHierarchySelectedObject()!=null ) {
			if (getPolicyHierarchyRecordsPolicyHierarchySelectedObject().getCorporateName() != null
					&& !getPolicyHierarchyRecordsPolicyHierarchySelectedObject().getCorporateName().equals("")) {
				agentName = getPolicyHierarchyRecordsPolicyHierarchySelectedObject().getCorporateName();
			} else
				agentName = getPolicyHierarchyRecordsPolicyHierarchySelectedObject().getFirstName() + " "+ getPolicyHierarchyRecordsPolicyHierarchySelectedObject().getLastName();
		}
		
		
		double totalCategoryCommissions = policyHierarchyRecord.getPolicyHierarchyRecordFirstYearCommissions().getCategory1Commissions().doubleValue() +
										  policyHierarchyRecord.getPolicyHierarchyRecordFirstYearCommissions().getCategory2Commissions().doubleValue() +
										  policyHierarchyRecord.getPolicyHierarchyRecordFirstYearCommissions().getCategory3Commissions().doubleValue() ;
		
		double dumpInCommissions = policyHierarchyRecord.getPolicyHierarchyRecordFirstYearCommissions().getDumpInCommissions().doubleValue();
		
		firstYearCommissions_Regular = new Double(totalCategoryCommissions - dumpInCommissions);
		firstYearCommission_SubTotal1 = new Double(totalCategoryCommissions);
		firstYearCommission_SubTotal2 = new Double(totalCategoryCommissions);
		
		
		double totalRenewalCategoryCommissions = policyHierarchyRecord.getPolicyHierarchyRecordRenewalCommissions().getCategory1Commissions() +
								policyHierarchyRecord.getPolicyHierarchyRecordRenewalCommissions().getCategory2Commissions() +
								policyHierarchyRecord.getPolicyHierarchyRecordRenewalCommissions().getCategory3Commissions() ;

		double renewalDumpInCommissions = policyHierarchyRecord.getPolicyHierarchyRecordRenewalCommissions().getDumpInCommissions();
		
		renewalCommissions_Regular = new Double(totalRenewalCategoryCommissions - renewalDumpInCommissions);
		renewalCommission_SubTotal1 = new Double(totalRenewalCategoryCommissions);
		renewalCommission_SubTotal2 = new Double(totalRenewalCategoryCommissions);
		
		
		double totalServiceCategoryCommissions = policyHierarchyRecord.getPolicyHierarchyRecordServiceFees().getCategory1Commissions() +
								policyHierarchyRecord.getPolicyHierarchyRecordServiceFees().getCategory2Commissions() +
								policyHierarchyRecord.getPolicyHierarchyRecordServiceFees().getCategory3Commissions() ;

		double serviceDumpInCommissions = policyHierarchyRecord.getPolicyHierarchyRecordServiceFees().getDumpInCommissions();
		double serviceFee_Regular = new Double(totalServiceCategoryCommissions - serviceDumpInCommissions);
		
		commissionsServiceFee_Category1 = policyHierarchyRecord.getPolicyHierarchyRecordFirstYearCommissions().getCategory1Commissions()
				+ policyHierarchyRecord.getPolicyHierarchyRecordRenewalCommissions().getCategory1Commissions()
				+ policyHierarchyRecord.getPolicyHierarchyRecordServiceFees().getCategory1Commissions();
		
		commissionsServiceFee_Category2 = policyHierarchyRecord.getPolicyHierarchyRecordFirstYearCommissions().getCategory2Commissions()
				+ policyHierarchyRecord.getPolicyHierarchyRecordRenewalCommissions().getCategory2Commissions()
				+ policyHierarchyRecord.getPolicyHierarchyRecordServiceFees().getCategory2Commissions();
		
		commissionsServiceFee_Category3 = policyHierarchyRecord.getPolicyHierarchyRecordFirstYearCommissions().getCategory3Commissions()
				+ policyHierarchyRecord.getPolicyHierarchyRecordRenewalCommissions().getCategory3Commissions()
				+ policyHierarchyRecord.getPolicyHierarchyRecordServiceFees().getCategory3Commissions();
		
		commissionsServiceFee_DumpInCommissions = policyHierarchyRecord.getPolicyHierarchyRecordFirstYearCommissions().getDumpInCommissions()
				+ policyHierarchyRecord.getPolicyHierarchyRecordRenewalCommissions().getDumpInCommissions()
				+ policyHierarchyRecord.getPolicyHierarchyRecordServiceFees().getDumpInCommissions();
		
		commissionsServiceFee_Regular = serviceFee_Regular + firstYearCommissions_Regular + renewalCommissions_Regular;
		commissionsServiceFee_SubTotal1 = new Double(totalCategoryCommissions + totalServiceCategoryCommissions + totalRenewalCategoryCommissions);
		commissionsServiceFee_SubTotal2 = commissionsServiceFee_SubTotal1;
		
	}
	
	public void searchButton() {
		ServiceParam param = buildServiceParam();
		resetFields();
		if(getSearchRadio().equalsIgnoreCase("A")) {
			try
			{
				producerGroupRecordsProducerGroups = (ProducerGroupRecordsProducerGroups)getBean("producerGroupRecordsProducerGroups");
				producerGroupRecordsProducerGroups = records;
				policyHierarchyRecords = (PolicyHierarchyRecords)getBean("policyHierarchyRecords");
				
			}catch (Exception e)
			{
				e.printStackTrace();
				String message = "Error ocurred while processing: " + e.getMessage();
				FacesUtils.addInfoMessage(message);
			}
		}
		else if(getSearchRadio().equalsIgnoreCase("B")) {
			try
			{
				policyHierarchyRecords = (PolicyHierarchyRecords)getBean("policyHierarchyRecords");
				String agentName = "";
				String agentId ;
				InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
				inquiryRequest.setMasterId(DAOUtils.getJustifiedString(((PPlusUserContext)getUserContext()).getCurrentPolicy().getPolicyNumber().trim(), 15));
				
				if(getGeneral_Gp()!=null)
				{
					if(getGeneral_Gp().equalsIgnoreCase("All") || getGeneral_Gp().equalsIgnoreCase(""))
						inquiryRequest.setProducerGrp("");
					else
						inquiryRequest.setProducerGrp(getGeneral_Gp().trim());
				}
				else
					inquiryRequest.setProducerGrp("");
				
				if(getGeneral_Producer()!=null)
				{				
					if(getGeneral_Producer().equalsIgnoreCase("All Producer") || getGeneral_Producer().equalsIgnoreCase("")|| getGeneral_Producer()== null)
						inquiryRequest.setAgentId("");
					else
						inquiryRequest.setAgentId(getGeneral_Producer().trim());						
				}
				else
					inquiryRequest.setAgentId("");
				
				if(getGeneral_Role()!=null)
				{
					if(getGeneral_Role().equalsIgnoreCase("All Roles") || getGeneral_Role().equalsIgnoreCase("") || getGeneral_Role()== null)
						inquiryRequest.setRoleCode("");
					else
						inquiryRequest.setRoleCode(getGeneral_Role().trim());
				}
				else
					inquiryRequest.setRoleCode("");
				if(getGeneral_Profile()!= null)
				{
					if(getGeneral_Profile().equalsIgnoreCase(""))
						inquiryRequest.setAgentProfile("");
					else
						inquiryRequest.setAgentProfile(getGeneral_Profile().trim());
				}
				else
					inquiryRequest.setAgentProfile("");
				ProducerGroupRecords producerGroupRecords = (ProducerGroupRecords)getPolicyProducerService().inquireProducerGroup(param, inquiryRequest);
				producerGroupRecordsProducerGroups = producerGroupRecords.getProducerGroupRecordsProducerGroups().get(0);
				
				if(producerGroupRecordsProducerGroups == null)
				{
					producerGroupRecordsProducerGroups = (ProducerGroupRecordsProducerGroups)getBean("producerGroupRecordsProducerGroups");
				}
				else
				{
					// setting the agent name
					int count = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().size();
					
					for (int i=0; i<count; i++)
					{
						agentId = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecAgentId();
						agentName = fetchAgentName(agentId);
						producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).setProdRecAgentName(agentName);
					}
				}
			}catch (Exception e)
			{
				e.printStackTrace();
				String message = "Error ocurred while processing: " + e.getMessage();
				FacesUtils.addInfoMessage(message);
			}
		}
	}
	
	public void searchTypeOnChange(ValueChangeEvent event) throws ServiceManagerException,BusinessException  {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if(getSearchRadio().equalsIgnoreCase("A")) {
			fetchProducerGroups();
			this.setGeneral_Gp("");
			this.setGeneral_Producer("");
			this.setGeneral_Profile("");
			this.setGeneral_Role("");
		}
		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"POLPRODUCER");

		FacesContext.getCurrentInstance().renderResponse();
	}
	public void resetFields() {
		try {
			policyHierarchyRecord = (PolicyHierarchyRecord)getBean("policyHierarchyRecord") ;
			policyHierarchyRecord.init(getUserContext());
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		} 		
		
	}
	
	public String modifyProducer() {
		return "ProducerChange";
	}

	public String modifyHierarchy() {
		return "HierarchyReplacement";
	}

	public String replaceProducer() {
		return "ProducerReplacement";
	}

	public String viewAdvanceInfo() {
		return "ADVANCESPOL";
	}
	
	private void preSubmitHook() throws BusinessObjectException {
		if (policyHierarchyRecord.getOverrideIndicator().equalsIgnoreCase("R")){
			policyHierarchyRecord.setTableEntryOverride("");
		} else if(policyHierarchyRecord.getOverrideIndicator().equalsIgnoreCase("T")){
			policyHierarchyRecord.setCommissionRateOverride(0.0); 
		} else{
			policyHierarchyRecord.setTableEntryOverride("");
			policyHierarchyRecord.setCommissionRateOverride(0.0);
		}
		policyHierarchyRecord.setHierarchyEffectiveDate(policyHierarchyRecord.getHierarchyEffectiveDate());
			
	}
	
	private String validate() throws BusinessException {
		
		if (policyHierarchyRecord.getTableEntryOverride() != null
				&& !policyHierarchyRecord.getTableEntryOverride().trim().equals("")) {
			if (isSpecialChar(policyHierarchyRecord.getTableEntryOverride())) {
				FacesUtils.addErrorMessage("policyHierarchyRecordTableEntryOverride",errorUtil.getMessage("no_special_char_override_entry"));
			}
		}
		
		if(FacesUtils.hasErrorMessages()){
			return "fail";
		}
		
		return "pass";
		
	}
	
	public String processSubmit()
	{
		ServiceParam param = buildServiceParam();
		
		// delegate to business service for add processing
		try {
			
			if(validate().equalsIgnoreCase("fail"))
				return "POLPRODUCER";
			
			preSubmitHook();
			
			getPolicyProducerService().updatePolicyHierarchy(param, policyHierarchyRecord);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "POLPRODUCER";
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return "POLPRODUCER";
		}
		FacesUtils.resetManagedBean("PolicyProducerBackingBean");
		return "POLPRODUCER";
	}
	
	public String processCancel()	
	{
		FacesUtils.resetManagedBean("PolicyProducerBackingBean");
		return "POLPRODUCER";
	}
    	
	public	String showProducers()
	{
		return "ACCUMULATORS";
	}
	
	public	String viewValidationInfo()
	{
		Polhies1Model request = (Polhies1Model)getBean("polhies1Model");
		List<Polhies1Model> polhies1List = new ArrayList<Polhies1Model>();
		validationIndex.clear();
		request.setPolicyNumber(DAOUtils.getJustifiedString(((PPlusUserContext)getUserContext()).getCurrentPolicy().getPolicyNumber().trim(), 15));
		try {
			polhies1List = getPolicyProducerService().inquireSelectListFromPOLHIES1(request, getUserContext());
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
		if (polhies1List.size() > 0) {
			for (int i = 0; i < polhies1List.size(); i++) {
				ValidationIndex record = (ValidationIndex) getBean("validationIndex");
				record.setProducerGrp(polhies1List.get(i).getProducerGrpCode());
				record.setCovSeq(polhies1List.get(i).getCvgOrSeqNumber().toString());
				record.setPlanCode(((PPlusUserContext) getUserContext()).getCurrentPolicy().getCoveragePlanCode());
				record.setWaProducerID(polhies1List.get(i).getLevel1AgentId());
				record.setProfile(polhies1List.get(i).getLevel1AgentPro());
				record.setProducerID(polhies1List.get(i).getAgentId());
				record.setProducerProfile(polhies1List.get(i).getAgentProfile());
				record.setLevel(polhies1List.get(i).getHierarchyLevel());
				record.setValidationInd(polhies1List.get(i).getValidationInd());
				validationIndex.add(record);
			}
		}
		setModalOperation("RENDERED");
		return "";
	}
	
	/**
	 * Returns the JSF UI component for the Validation Info table.
	 * @return the JSF UI component for the Validation Info table.
	 */
	@Override
	public CustomHtmlDataTable getValidationIndexTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("validationInfoModalDialogForm:ValidationIndex"); 
	}
	
	/**
	 * Respond to click on the OK button in the modal dialog.
	 * 
	 * @return String
	 * 			String constant used for JSF navigation.
	 * @throws BusinessObjectException 
	 */
	public String submitModalDialog() throws BusinessObjectException
	{
		setModalOperation("UNRENDER");
		return "success";
	}
	
	/**
	 * Respond to user clicking on the Cancel button in 
	 * a modal dialog.
	 * 
	 * @return String 
	 *          String constant used for JSF navigation.
	 * @throws BusinessObjectException 
	 */
	public String cancelModalDialog()
	{
		setModalOperation("UNRENDER");
		return "success";
	}
	
	private boolean isSpecialChar(String s) {
		int i;
		for (i = 0; i < s.length(); i++) {
			int c = s.charAt(i);

			if (!(isLetter(c) || isDigit(c)))
				return true;
		}
		return false;
	}
	
	private boolean isDigit(int c) {
		return ((c >= '0') && (c <= '9'));
	}

	private boolean isLetter(int c) {
		if (((c >= 'a') && (c <= 'z')) || ((c >= 'A') && (c <= 'Z'))) {
			return true;
		} else {
			return false;
		}
	}
	
	private PolicyProducerService getPolicyProducerService() {
		return (PolicyProducerService)getService("policyProducerService");
	}
	
	@Override
	public String generateExcelFileToExportPolicyHierarchyRecordsPolicyHierarchyData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("ProducerHierarchyRecords");
		addColumnsInExcelSheet(sheet, 0);
		try {
			addRowsInExcelSheet(sheet, 1);
		} catch (BusinessObjectException e1) {
			e1.printStackTrace();
			FacesUtils.addErrorMessage(e1.getMessage());
		}
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Producer Hierarchy Data.xlsx");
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
		columnNames.add("Level");
		columnNames.add("Producer ID");
		columnNames.add("Profile");
		columnNames.add("Name");
		columnNames.add("Contract");
		columnNames.add("Override %Rate");
		columnNames.add("Override Entry#");
		columnNames.add("Skip Comm Calc");
		columnNames.add("Hier Eff Date");

		Cell cell = null;
		Row row = sheet.createRow(rowNum++);
		for (int i = 0; i < columnNames.size(); i++) {
			cell = row.createCell(i);
			cell.setCellValue(columnNames.get(i));
		}
	}

	/**
	 * Add rows in the excel sheet.
	 * 
	 * @param sheet
	 * @param rowNum
	 *            Starting index of row from which all rows need to be added.
	 * @throws BusinessObjectException 
	 */
	private void addRowsInExcelSheet(Sheet sheet, int rowNum) throws BusinessObjectException {

		Row row = null;
		Cell cell = null;

		if (policyHierarchyRecords != null
				&& policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy() != null) {
			for (int i = 0; i < policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().size(); i++) {

				int colNum = 0;
				row = sheet.createRow(rowNum++);
				cell = row.createCell(colNum++);
				cell.setCellValue(
						policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getHierarchyLevel());

				cell = row.createCell(colNum++);
				cell.setCellValue(
						policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getAgentId());

				cell = row.createCell(colNum++);
				cell.setCellValue(
						policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getAgentProfile());

				// Build Corporate Name
				if (policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getCorporateName() == null
						|| policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getCorporateName()
								.equals("")) {
					policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).setCorporateName(
							policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getFirstName()
									+ " " + policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i)
											.getLastName());
				}

				//
				cell = row.createCell(colNum++);
				cell.setCellValue(
						policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getCorporateName());

				cell = row.createCell(colNum++);
				cell.setCellValue(
						policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getContractTypeCode());

				cell = row.createCell(colNum++);
				if (policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getCommissionRateOr() == 0)
					cell.setCellValue("");
				else
					cell.setCellValue(
						policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getCommissionRateOr());
				
				cell = row.createCell(colNum++);
				cell.setCellValue(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i)
						.getTableEntryOr());

				cell = row.createCell(colNum++);
				cell.setCellValue(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i)
						.getSkipCalculationsInd());

				cell = row.createCell(colNum++);
				cell.setCellValue(DateHelper.toFormattedString(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i)
						.getHierarchyEffectiveDate()));

			}
		}
	}
}