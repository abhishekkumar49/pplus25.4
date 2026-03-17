package com.csc.fsg.life.webapp.pplus.policy;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.NumberHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.FlexCompSchemaData;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_schemaModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PolhierModel;
import com.csc.fsg.life.pplus.arch.bo.Pprs1Model;
import com.csc.fsg.life.pplus.arch.bo.SchemaCellData;
import com.csc.fsg.life.pplus.arch.bo.SchemaColumnData;
import com.csc.fsg.life.pplus.arch.service.PolicyHierarchyService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecords;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordsPolicyHierarchy;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1146B, T0202, T0199 */

public class CompensationAccumulatorsCustomBackingBean  extends CompensationAccumulatorsBackingBean
{   	
	List<PolhierModel> dataList = new ArrayList<PolhierModel>();
	private PolicyHierarchyRecords policyHierarchyRecords;
	private FacesErrorUtil errorUtil = null;
	private boolean flexCompRendered = false;
	
	/**
	 * Default constructor.
	 */
	public CompensationAccumulatorsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyProducerCustom");
	}
	
	public void init() throws BusinessException
	{
		if (isInitialized())
		return;

		super.init();
		 
		setIndexDetails();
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
	
	/**
	 * fill the Producer Group Index details
	 */
	private void setIndexDetails()
	{
		PolicyCommission policyCommission = ((PPlusUserContext) getUserContext()).getCurrentPolicy();
		
		PolhierModel requestData = (PolhierModel)getBean("polhierModel");
		requestData.setCompanyCode(policyCommission.getCompanyCode());
		requestData.setPolicyNumber(DAOUtils.getJustifiedString(policyCommission.getPolicyNumber(),15));
		PolicyHierarchyService service = (PolicyHierarchyService)getService("policyHierarchyService");
		polhierModel = new ArrayList<PolhierModel>();
		
		try 
		{
			dataList = service.getAccounts(buildServiceParam() ,requestData);
		}
		catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
		}
		catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
		}
		
		polhierModel.clear();
		
		if(dataList.size()>0)
		{
			for(int i=0;i<dataList.size();i++)
			{
				Double reg1 = dataList.get(i).getCat1Comm()+dataList.get(i).getCat2Comm()+dataList.get(i).getCat3Comm() - dataList.get(i).getDumpInComm();
				Double reg2 = dataList.get(i).getRenewCat1Comm()+dataList.get(i).getRenewCat2Comm()+dataList.get(i).getRenewCat3Comm() - dataList.get(i).getRenewDumpinComm();
				Double reg3 = dataList.get(i).getSfeeCat1Comm()+dataList.get(i).getSfeeCat2Comm()+dataList.get(i).getSfeeCat3Comm() - dataList.get(i).getSfeeDumpInComm();
				dataList.get(i).setAdvanceBalance(reg1);
				dataList.get(i).setSurrenderedComm(reg2);
				dataList.get(i).setSurrExpAllowance(reg3);
				polhierModel.add(dataList.get(i));
				
			}
		}
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void polhierModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if(getPolhierModelSelectedObject()!=null ){
			setPolhierDetailFields();
			if(getPolhierModelSelectedObject().getHierarchyLevel() != null && getPolhierModelSelectedObject().getHierarchyLevel().equals("01")){
			displayFlexCompData(getPolhierModelSelectedObject());
			}else{
				clearFlexCompData();
			}
		}else{
			clearFlexCompData();
		}
		
		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"ACCUMULATORS");
		
		if(event.getNewValue().equals("")){
			setPolhierModelSelectedRows(String.valueOf(event.getOldValue()));
		}
		
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Clear the FlexComp Data
	 */
	private void clearFlexCompData(){
		flexCompRendered = false;
		flexCompSchemaData = new ArrayList();
		columns.clear();
		flexCompSchemaDataTableModel = new ArrayList();
	}
	
	/**
	 * To be invoked when a row is selected from the Producer Group Index to fetch Flex Comp Data
	 * 
	 * @param producerGroupRecordsProducerGroupsProducerRecord
	 * @return String literal used for JSF navigation.
	 */
	private String displayFlexCompData(PolhierModel polhierModel)throws BusinessException{
		clearFlexCompData();
		
		Pprs1Model pprs1Model = (Pprs1Model)getBean("pprs1Model"); 
		pprs1Model.setCompanyCode(getUserContext().getCompanyCode());
		pprs1Model.setProducerGrpCode(polhierModel.getProducerGrpCode());
		pprs1Model.setPolicyNumber(polhierModel.getPolicyNumber().trim());
		pprs1Model.setLevel1AgentId(polhierModel.getAgentId().trim());
		pprs1Model.setLevel1AgtPro(polhierModel.getAgentProfile().trim());
		List<Pprs1Model> pprs1List = 
				(List<Pprs1Model>)((PolicyHierarchyService)getService("policyHierarchyService")).selectListFromPPRS1(pprs1Model, getUserContext());
		
		//If PPRS1 record exists for writing agent, get the flex comp data
		if(pprs1List.size() != 0 && pprs1List != null){
			flexCompRendered = true;
			//fetch hierarchy details
			ServiceParam param = buildServiceParam();
			
			policyHierarchyRecords = (PolicyHierarchyRecords)getBean("policyHierarchyRecords");
			policyHierarchyRecords.init(getUserContext());
			
			InquiryRequest inquiryRequest;
			inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());

			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(
					((PPlusUserContext) getUserContext()).getCurrentPolicy()
							.getPolicyNumber().trim(), 15));
			inquiryRequest.setProducerGrp(polhierModel.getProducerGrpCode());
			inquiryRequest.setRoleCode(polhierModel.getLvl1AgentRoleCd());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(
					polhierModel.getAgentId(), 10));
			inquiryRequest.setAgentProfile(polhierModel.getAgentProfile());
			inquiryRequest.setPplusDateKey(polhierModel.getTerminationDte());

			policyHierarchyRecords = (PolicyHierarchyRecords) ((PolicyHierarchyService)getService("policyHierarchyService"))
					.inquireProducerHierarchy(param, inquiryRequest);

			List<PolicyHierarchyRecordsPolicyHierarchy> hierarchyLevelList = policyHierarchyRecords
					.getPolicyHierarchyRecordsPolicyHierarchy();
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
			hierarchyLevelsNames[i] = (hierarchyLevelList.get(i)).getAgentId();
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
					model = ((PolicyHierarchyService)getService("policyHierarchyService")).getSchemaNameBySchemaId(model, buildServiceParam());
				} catch (DataAccessException e) {
					if (e.getCause() instanceof SQLException) {
                        String sqlState = ((SQLException) e.getCause()).getSQLState();
                        FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
                 } 	else {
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

	/**
	 * fill Selected Producer Compensation Accumulators ,
	 * Grand Total for Producer Id
	 */
	private void setPolhierDetailFields() 
	{
		// Regular Commissions
		setRegCommDetail(getPolhierModelSelectedObject().getAdvanceBalance());
		setRenewRegCommDetail(getPolhierModelSelectedObject().getSurrenderedComm());
		setRegSfeeCommDetail(getPolhierModelSelectedObject().getSurrExpAllowance());
				
		// Dump-in Commissions
		setDumpInComm(getPolhierModelSelectedObject().getDumpInComm());
		setRenewDumpinComm(getPolhierModelSelectedObject().getRenewDumpinComm());
		setSfeeDumpInComm(getPolhierModelSelectedObject().getSfeeDumpInComm());
			
		// total Commissions
		Double tot1 = getPolhierModelSelectedObject().getCat1Comm()+getPolhierModelSelectedObject().getCat2Comm()+getPolhierModelSelectedObject().getCat3Comm() ;
		Double tot2 = getPolhierModelSelectedObject().getRenewCat1Comm()+getPolhierModelSelectedObject().getRenewCat2Comm()+getPolhierModelSelectedObject().getRenewCat3Comm();
		Double tot3 = getPolhierModelSelectedObject().getSfeeCat1Comm()+getPolhierModelSelectedObject().getSfeeCat2Comm()+getPolhierModelSelectedObject().getSfeeCat3Comm();
		
		setTotalFirstYr(tot1);     
		setTotRenewal(tot2);
		setTotalComm(tot3);

		// Category1, Category2, Category3 Commissions
		setCat1Comm(getPolhierModelSelectedObject().getCat1Comm());
		setCat2Comm(getPolhierModelSelectedObject().getCat2Comm());
		setCat3Comm(getPolhierModelSelectedObject().getCat3Comm());
				
		setRenewCat1Comm(getPolhierModelSelectedObject().getRenewCat1Comm());
		setRenewCat2Comm(getPolhierModelSelectedObject().getRenewCat2Comm());
		setRenewCat3Comm(getPolhierModelSelectedObject().getRenewCat3Comm());
		
		setSfeeCat1Comm(getPolhierModelSelectedObject().getSfeeCat1Comm());
		setSfeeCat2Comm(getPolhierModelSelectedObject().getSfeeCat2Comm());
		setSfeeCat3Comm(getPolhierModelSelectedObject().getSfeeCat3Comm());
			
		// total Commissions
		
		setTotalFirstYrCat(tot1);
		setTotalRenewalCat(tot2);
		setTotalCommCat(tot3);
		
		// COI, ABC, Expense allowance 
		setCoiCommissions(getPolhierModelSelectedObject().getCoiCommissions());
		setAssetBasedComm(getPolhierModelSelectedObject().getAssetBasedComm());
		setExpenseAllowances(getPolhierModelSelectedObject().getExpenseAllowances());
		
		// Grand Total for the specified Agent Id
		String agtId = getPolhierModelSelectedObject().getAgentId();
		
		Double gtRegComm = 0.0;
		Double gtRenewRegComm = 0.0;
		Double gtRegSfeeComm = 0.0;
		Double gtDumpInComm = 0.0;
		Double gtRenewDumpInComm = 0.0;
		Double gtSfeeDumpInComm = 0.0;
		Double gtTotal1Comm = 0.0;
		Double gtTotal2Comm = 0.0;
		Double gtTotal3Comm = 0.0;
		Double gtCat1Comm = 0.0;
		Double gtRenewCat1Comm = 0.0;
		Double gtSfeeCat1Comm = 0.0;
		Double gtCat2Comm = 0.0;
		Double gtRenewCat2Comm = 0.0;
		Double gtSfeeCat2Comm = 0.0;
		Double gtCat3Comm = 0.0;
		Double gtRenewCat3Comm = 0.0;
		Double gtSfeeCat3Comm = 0.0;
		Double gtCoiCommissions = 0.0;
		Double gtAssetbasedComm = 0.0;
		Double gtExpenseAllow = 0.0;
				
		for(int i=0;i<dataList.size();i++)
		{
			if(agtId.equalsIgnoreCase(dataList.get(i).getAgentId()))
			{
				gtDumpInComm +=  dataList.get(i).getDumpInComm();
				gtRenewDumpInComm +=  dataList.get(i).getRenewDumpinComm();
				gtSfeeDumpInComm +=  dataList.get(i).getSfeeDumpInComm(); 
				
				gtTotal1Comm +=  dataList.get(i).getCat1Comm() + dataList.get(i).getCat2Comm() + dataList.get(i).getCat3Comm();
				gtTotal2Comm +=  dataList.get(i).getRenewCat1Comm() +dataList.get(i).getRenewCat2Comm() +dataList.get(i).getRenewCat3Comm();
				gtTotal3Comm +=  dataList.get(i).getSfeeCat1Comm() +dataList.get(i).getSfeeCat2Comm() +dataList.get(i).getSfeeCat3Comm();
				
				gtRegComm += dataList.get(i).getCat1Comm() + dataList.get(i).getCat2Comm() + dataList.get(i).getCat3Comm() - dataList.get(i).getDumpInComm();
				gtRenewRegComm += dataList.get(i).getRenewCat1Comm() +dataList.get(i).getRenewCat2Comm() +dataList.get(i).getRenewCat3Comm() - dataList.get(i).getRenewDumpinComm(); 
				gtRegSfeeComm += dataList.get(i).getSfeeCat1Comm() +dataList.get(i).getSfeeCat2Comm() +dataList.get(i).getSfeeCat3Comm() - dataList.get(i).getSfeeDumpInComm();
				
				
				gtCat1Comm += dataList.get(i).getCat1Comm();
				gtRenewCat1Comm += dataList.get(i).getRenewCat1Comm();
				gtSfeeCat1Comm += dataList.get(i).getSfeeCat1Comm();
				
				gtCat2Comm += dataList.get(i).getCat2Comm();
				gtRenewCat2Comm += dataList.get(i).getRenewCat2Comm();
				gtSfeeCat2Comm += dataList.get(i).getSfeeCat2Comm();
				
				gtCat3Comm += dataList.get(i).getCat3Comm();
				gtRenewCat3Comm += dataList.get(i).getRenewCat3Comm();
				gtSfeeCat3Comm += dataList.get(i).getSfeeCat3Comm();
				
				gtCoiCommissions += dataList.get(i).getCoiCommissions(); 
				gtAssetbasedComm += dataList.get(i).getAssetBasedComm();
				gtExpenseAllow += dataList.get(i).getExpenseAllowances();
			}
		}
		
		// Dump-in Commissions
		setGtDumpInComm(gtDumpInComm);
		setGtRenewDumpInComm(gtRenewDumpInComm);
		setGtSfeeDumpInComm(gtSfeeDumpInComm);
		
		// total Commissions
		setGtTotal1Comm(gtTotal1Comm);
		setGtTotal2Comm(gtTotal2Comm);
		setGtTotal3Comm(gtTotal3Comm);
		
		// Regular Commissions
		setGtRegComm(gtRegComm);
		setGtRenewRegComm(gtRenewRegComm);
		setGtRegSfeeComm(gtRegSfeeComm);
		
		// Category1, Category2, Category3 Commissions
		setGtCat1Comm(gtCat1Comm);
		setGtCat2Comm(gtCat2Comm);
		setGtCat3Comm(gtCat3Comm);
		
		setGtRenewCat1Comm(gtRenewCat1Comm);
		setGtRenewCat2Comm(gtRenewCat2Comm);
		setGtRenewCat3Comm(gtRenewCat3Comm);
		
		setGtSfeeCat1Comm(gtSfeeCat1Comm);
		setGtSfeeCat2Comm(gtSfeeCat2Comm);
		setGtSfeeCat3Comm(gtSfeeCat3Comm);
		
		// total Commissions
		setGtTotalCatComm(gtTotal1Comm);
		setGtTotalRenewCatComm(gtTotal2Comm);
		setGtTotalSfeeCatComm(gtTotal3Comm);
		
		// COI, ABC, Expense allowance 
		setGtCoiCommissions(gtCoiCommissions);
		setGtAssetbasedComm(gtAssetbasedComm);
		setGtExpenseAllow(gtExpenseAllow);
		
	}
	
	/**
	 * redirect to PolicyProducer page
	 * @return
	 */
	public	String backToPage()
	{
		return "POLPRODUCER";
	}
}
