package com.csc.fsg.life.webapp.pplus.policy;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.ValueChangeEvent;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecords;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroups;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroupsProducerRecord;
import com.csc.fsg.life.pplus.policy.bo.ValidationWarningErrorRecords;
import com.csc.fsg.life.pplus.policy.bo.ValidationWarningErrorRecordsErrorDataArea;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransaction;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransactionNewProducerCtr;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransactionOldProducerCtr;
import com.csc.fsg.life.pplus.producer.bo.AgentName;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: PPLUSREL1301-2155, PPREL14-238, PPLUS-2537, ENH1273, PPLUS-3744, PPLUS-5870, PPLUSDEV-6284 */
/* Modifications: ENH1273, PPLUS-3585, PPLUS-3680, PPLUSDEV-6433, PPLUSDEV-6795, PPLUSDEV-8153, PPLUSDEV-8249, ENH0789,
 * 				     PPLUSDEV-13991, ENH1490 */

public class PolicyProducerChangeCustomBackingBean extends PolicyProducerChangeBackingBean
{
	//Inquiry 
	PPlusUserContext context; 
	PolicyCommission polComm;
	private ProducerGroupRecords producerGroupRecords;
	List<ProducerGroupRecordsProducerGroupsProducerRecord> pGRPG = new ArrayList<ProducerGroupRecordsProducerGroupsProducerRecord>();
	List<ProducerGroupRecordsProducerGroupsProducerRecord> localRecordsHistoryList;
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public PolicyProducerChangeCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyProducerChangeCustom");
	}
	private PolicyProducerBackingBean policyProducerBackingBean ;
	public PolicyProducerBackingBean getPolicyProducerBackingBean() { return policyProducerBackingBean; }
	public void setPolicyProducerBackingBean(PolicyProducerBackingBean policyProdBackingBean) { policyProducerBackingBean = policyProdBackingBean; }

	private Object pendingEventTrxObject;
	private Object errorEventTrxObject;
	private Object historyTrxObject;
	
	public Object getPendingEventTrxObject() { return pendingEventTrxObject; }
	public Object getErrorEventTrxObject() { return errorEventTrxObject; }
	public Object getHistoryTrxObject() { return historyTrxObject; }
	
	public void setPendingEventTrxObject(Object trxObj) { pendingEventTrxObject = trxObj; }
	public void setErrorEventTrxObject(Object trxObj) { errorEventTrxObject = trxObj; }
	public void setHistoryTrxObject(Object trxObj) { historyTrxObject = trxObj; }
	
	private static final String CONTINUE_SUBMIT = "CS";
	private static final String DISPLAY_ERRORS_AND_SUBMIT = "DS";
	private static final String DISPLAY_ERRORS_AND_CANCEL = "DC";
	
	public void init()	throws BusinessException
	{
		if(isInitialized()) {
			return ;
		}
		super.init();
		context = (PPlusUserContext)getUserContext();
		polComm = context.getCurrentPolicy();
		producerGroupRecordsProducerGroups = (ProducerGroupRecordsProducerGroups)getBean("producerGroupRecordsProducerGroups");
		producerGroupRecordsProducerGroups.init(getUserContext());
		producerGroupRecords = (ProducerGroupRecords)getBean("producerGroupRecords");
		producerGroupRecords.init(getUserContext());
		setRequestedFromHistory(false);
		setArchiveDate(polComm.getArchiveDate());
		validationWarningErrorRecords = (ValidationWarningErrorRecords)getBean("validationWarningErrorRecords");
		validationWarningErrorRecords.init(getUserContext());
		
		if(getPendingEventTrxObject() != null || getErrorEventTrxObject() != null || getHistoryTrxObject() != null)
		{
			operation = "DELETE/UPDATE" ;
			
			if(getErrorEventTrxObject() != null)
				writingAgentChangeTransaction = (WritingAgentChangeTransaction) getErrorEventTrxObject();
			else if(getPendingEventTrxObject() != null)
				writingAgentChangeTransaction = (WritingAgentChangeTransaction)getPendingEventTrxObject();
			else
			{
				writingAgentChangeTransaction = (WritingAgentChangeTransaction)getHistoryTrxObject();
				setRequestedFromHistory(true);
			}
			//setRequestedFromHistory(true);
			//setRole(writingAgentChangeTransaction.getWritingAgentChangeTransactionOldProducerCtr().get(0).getOldAgentRoleCode());
			resetFields();
			populateDetailFields();
			fetchProducerGroups();
			setProducerGp(writingAgentChangeTransaction.getProducerGroupCode());
			if (writingAgentChangeTransaction.getOldTeamId() != null
					&& !writingAgentChangeTransaction.getOldTeamId().equalsIgnoreCase("")) {
				setTeamId(writingAgentChangeTransaction.getOldTeamId());
				setTeamIdChangeInd(true);
				setIfOldTeamIdExist(true);

			} else
				setTeamId("");
			
			if (writingAgentChangeTransaction.getNewTeamId() != null
					&& !writingAgentChangeTransaction.getNewTeamId().equalsIgnoreCase("")) {
				setNewTeamId(writingAgentChangeTransaction.getNewTeamId());
				setTeamIdChangeInd(true);
				setIfOldTeamIdExist(true);

			}
		}
		else
		{
			operation = "ADD" ;
			
			writingAgentChangeTransaction = (WritingAgentChangeTransaction)getBean("writingAgentChangeTransaction");
			writingAgentChangeTransaction.init(getUserContext());
			writingAgentChangeTransaction.setOriginatorCode(context.getUserId());
			fetchProducerGroups();
		}
		setProcessDate(writingAgentChangeTransaction.getProcessDate());
	}
	
	private String fetchProducerGroups() throws BusinessException {
		ServiceParam param = buildServiceParam();
		if (operation != null && operation.equalsIgnoreCase("ADD")) {
			ProducerGroupRecordsProducerGroupsProducerRecord selectedGroupRecord = policyProducerBackingBean
					.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject();
			setProducerGp(selectedGroupRecord.getProdRecProdGroupCode());
			setTeamId(selectedGroupRecord.getProdRecTeamId());
			if (getTeamId().equalsIgnoreCase("")) {
				setIfOldTeamIdExist(false);
			} else {                                                                                                                                               
				setIfOldTeamIdExist(true);
			}
		}
		try	{
			String agentId ;
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(polComm.getCompanyCode());
			inquiryRequest.setMasterId(DAOUtils.getJustifiedString(polComm.getPolicyNumber().trim(), 15));
			if(operation == "ADD")
				inquiryRequest.setProducerGrp(policyProducerBackingBean.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecProdGroupCode());
			
			producerGroupRecords = (ProducerGroupRecords)getPolicyProducerChangeService().inquireProducerGroup(param, inquiryRequest);
			producerGroupRecordsProducerGroups = producerGroupRecords.getProducerGroupRecordsProducerGroups().get(0);
			
			if (producerGroupRecordsProducerGroups == null) {
				producerGroupRecordsProducerGroups = (ProducerGroupRecordsProducerGroups)getBean("producerGroupRecordsProducerGroups");
			} else {
				setRole(producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(0).getProdRecAgentRoleCode());
				//setting the agent name 
				int countOld = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().size();
				
				for (int i=0; i<countOld; i++) {
					agentId = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecAgentId();
					producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).setProdRecAgentName(fetchAgentName(agentId));
				}
			}
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}
		return "success";
	}
	
	private String fetchAgentName(String agentId) throws CopyObjectException {			
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		String agentName = null;
		try	{			
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10));
			inquiryRequest.setCompanyCode(polComm.getCompanyCode());
			AgentName agentNameObject = (AgentName)getPolicyProducerChangeService().inquireAgentName(param, inquiryRequest);
			agentName = agentNameObject.getCorporateName() != null && !agentNameObject.getCorporateName().trim().equals("") ? 
					agentNameObject.getCorporateName() : agentNameObject.getFirstName()+" "+ agentNameObject.getLastName();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		} catch (Exception e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}		
		return agentName ;
	}
	
	public void producerGroupRecordsProducerGroupsProducerRecordSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException,
			BusinessException 
	{
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			 event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			 event.queue();
			 return;
		} 
		
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) 
		{
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		resetFields();		
		localRecordsHistoryList = null;
		populateDetailFields();
		setFieldChangeInd(false);
		//this.setDisplayOrigProducers_Pending(false);
		
		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"ProducerChange");

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	
	private void populateDetailFields()	{
		try 	{
			Class delegateClass = Class.forName("com.csc.fsg.life.webapp.pplus.policy.PolicyProducerChangeCustomBackingBean");
			List<ProducerGroupRecordsProducerGroupsProducerRecord> writingAgentRecords = new ArrayList<ProducerGroupRecordsProducerGroupsProducerRecord>();
			List writingAgentPERecords = new ArrayList();
			AgentName agentName = (AgentName)getBean("agentName");
			int count = 0;
		
			if(operation.equalsIgnoreCase("ADD")) {
				//When comes 1st time
				if(getDisplayOrigProducers_Pending() == false && localRecordsHistoryList == null) {					
					if(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject()!=null) {						
							
						setRole(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentRoleCode());
						int numRecords=getProducerGroupRecordsProducerGroups().getProducerGroupRecordsProducerGroupsProducerRecord().size();
						int index = 1;
						for(int i=0;i<numRecords;i++) {
							if (getProducerGroupRecordsProducerGroups().getProducerGroupRecordsProducerGroupsProducerRecord().get(i).
									getProdRecAgentRoleCode().equals(role)) {
								String setAgentId = "setProdRecAgentId"+(index);
								String setAgentProfile = "setProdRecAgentProfile"+(index);
								String setAgentName = "setProdRecAgentName"+(index);
								String setCommSplit1st = "setCommFirstYear"+(index);
								String setCommSplitRen = "setCommSplitRen"+(index);
								String setProdSplit1st = "setProdFirstYear"+(index);
								String setProdSplitRen = "setProdSplitRen"+(index);
								String setReplaceHierarchy = "setReplaceHierarchy"+(index);
							index++;
							
							// getting instances of the methods which we sequentially need to invoke.
							Method method1 = delegateClass.getMethod(setAgentId,new Class [] {String.class});
							Method method2 = delegateClass.getMethod(setAgentProfile,new Class [] {String.class});
							Method method3 = delegateClass.getMethod(setAgentName,new Class [] {String.class});
							Method method4 = delegateClass.getMethod(setCommSplit1st,new Class [] {Double.class});
							Method method5 = delegateClass.getMethod(setCommSplitRen,new Class [] {Double.class});
							Method method6 = delegateClass.getMethod(setProdSplit1st,new Class [] {Double.class});
							Method method7 = delegateClass.getMethod(setProdSplitRen,new Class [] {Double.class});
							Method method8 = delegateClass.getMethod(setReplaceHierarchy,new Class [] {Boolean.TYPE});
							
							
								method1.invoke(this, (String)getProducerGroupRecordsProducerGroups().getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecAgentId());
								method2.invoke(this, (String)getProducerGroupRecordsProducerGroups().getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecAgentProfile());
								method3.invoke(this, (String)getProducerGroupRecordsProducerGroups().getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecAgentName());
								method4.invoke(this, (Double)getProducerGroupRecordsProducerGroups().getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecCommSplit1st());
								method5.invoke(this, (Double)getProducerGroupRecordsProducerGroups().getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecCommSplitRen());
								method6.invoke(this, (Double)getProducerGroupRecordsProducerGroups().getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecProdSplit1st());
								method7.invoke(this, (Double)getProducerGroupRecordsProducerGroups().getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecProdSplitRen());
																	
								if(getProducerGroupRecordsProducerGroups().getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecHierarchyOrInd().equalsIgnoreCase("Y"))
									method8.invoke(this, true);
								else
									method8.invoke(this, false);
							}
						}							
				}
				}
				//when comes from checkbox click event
				else if(getDisplayOrigProducers_Pending() == true) {
					
					if(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject()!=null) {						
						
					    setRole(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentRoleCode());											
					    setProdRecAgentId1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentId());
						setProdRecAgentProfile1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentProfile());
						setProdRecAgentName1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentName());
						setCommFirstYear1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecCommSplit1st());
						setCommSplitRen1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecCommSplitRen());
						setProdFirstYear1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecProdSplit1st());
						setProdSplitRen1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecProdSplitRen());
						if (getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecHierarchyOrInd().equalsIgnoreCase("Y"))
							setReplaceHierarchy1(true);
						else								
							setReplaceHierarchy1(false);
												
					}						
				}				
			}
			else if(operation.equalsIgnoreCase("DELETE/UPDATE"))
			{
				if(this.getDisplayOrigProducers_Pending() == true)
					writingAgentPERecords = writingAgentChangeTransaction.getWritingAgentChangeTransactionOldProducerCtr();
				else
					writingAgentPERecords = writingAgentChangeTransaction.getWritingAgentChangeTransactionNewProducerCtr();
				
				count = writingAgentPERecords.size();
			}
			
			for(int i=0;i<count;i++)
			{
				String setAgentId = "setProdRecAgentId"+(i+1);
				String setAgentProfile = "setProdRecAgentProfile"+(i+1);
				String setAgentName = "setProdRecAgentName"+(i+1);
				String setCommSplit1st = "setCommFirstYear"+(i+1);
				String setCommSplitRen = "setCommSplitRen"+(i+1);
				String setProdSplit1st = "setProdFirstYear"+(i+1);
				String setProdSplitRen = "setProdSplitRen"+(i+1);
				String setReplaceHierarchy = "setReplaceHierarchy"+(i+1);
				
				// getting instances of the methods which we sequentially need to invoke.
				Method method1 = delegateClass.getMethod(setAgentId,new Class [] {String.class});
				Method method2 = delegateClass.getMethod(setAgentProfile,new Class [] {String.class});
				Method method3 = delegateClass.getMethod(setAgentName,new Class [] {String.class});
				Method method4 = delegateClass.getMethod(setCommSplit1st,new Class [] {Double.class});
				Method method5 = delegateClass.getMethod(setCommSplitRen,new Class [] {Double.class});
				Method method6 = delegateClass.getMethod(setProdSplit1st,new Class [] {Double.class});
				Method method7 = delegateClass.getMethod(setProdSplitRen,new Class [] {Double.class});
				Method method8 = delegateClass.getMethod(setReplaceHierarchy,new Class [] {Boolean.TYPE});
				
				if(operation.equalsIgnoreCase("ADD"))
				{
					method1.invoke(this, (String)writingAgentRecords.get(i).getProdRecAgentId());
					method2.invoke(this, (String)writingAgentRecords.get(i).getProdRecAgentProfile());
					method3.invoke(this, (String)writingAgentRecords.get(i).getProdRecAgentName());
					method4.invoke(this, writingAgentRecords.get(i).getProdRecCommSplit1st());
					method5.invoke(this, writingAgentRecords.get(i).getProdRecCommSplitRen());
					method6.invoke(this, writingAgentRecords.get(i).getProdRecProdSplit1st());
					method7.invoke(this, writingAgentRecords.get(i).getProdRecProdSplitRen());
														
					if(writingAgentRecords.get(i).getProdRecHierarchyOrInd().equalsIgnoreCase("Y"))
						method8.invoke(this, true);
					else
						method8.invoke(this, false);
				}	
				else if(operation.equalsIgnoreCase("DELETE/UPDATE"))
				{
					if(this.getDisplayOrigProducers_Pending() == true)
					{
						WritingAgentChangeTransactionOldProducerCtr oldProducers =(WritingAgentChangeTransactionOldProducerCtr)writingAgentPERecords.get(i);
						method1.invoke(this, (String)oldProducers.getOldAgentId());
						method2.invoke(this, (String)oldProducers.getOldAgentProfile());
						// fetching the Agent Name
						method3.invoke(this, fetchAgentName(oldProducers.getOldAgentId()));
						method4.invoke(this, oldProducers.getOldAgent1stComm());
						method5.invoke(this, oldProducers.getOldAgentRnlComm());
						method6.invoke(this, oldProducers.getOldAgent1stProd());
						method7.invoke(this, oldProducers.getOldAgentRnlProd());
						method8.invoke(this, false);
						
					}
					else
					{
						WritingAgentChangeTransactionNewProducerCtr newProducers =(WritingAgentChangeTransactionNewProducerCtr)writingAgentPERecords.get(i);
						method1.invoke(this, (String)newProducers.getNewAgentId());
						method2.invoke(this, (String)newProducers.getNewAgentProfile());
						// fetching the Agent Name
						fetchAgentName(newProducers.getNewAgentId());
						method3.invoke(this, fetchAgentName(newProducers.getNewAgentId()));
						method4.invoke(this, newProducers.getNewAgent1stComm());
						method5.invoke(this, newProducers.getNewAgentRnlComm());
						method6.invoke(this, newProducers.getNewAgent1stProd());
						method7.invoke(this, newProducers.getNewAgentRnlProd());
						if(newProducers.getHierarchyIndicator().equalsIgnoreCase("Y"))
							method8.invoke(this, true);
						else
							method8.invoke(this, false);
					}
				}
			}	
		}catch (Exception e)
		{
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
	}
	
	private void preSubmitHook()
	{
		try
		{
			if(operation.equalsIgnoreCase("ADD")) {
				writingAgentChangeTransaction.setCompanyCode(polComm.getCompanyCode());
				writingAgentChangeTransaction.setPolicyNumber(DAOUtils.getJustifiedString(polComm.getPolicyNumber().trim(), 15));
				writingAgentChangeTransaction.setTrxCode("CPW");
				writingAgentChangeTransaction.setActionInd("A");
				writingAgentChangeTransaction.setSpecialCaseIndicator("");
				writingAgentChangeTransaction.setProducerGroupCode(producerGp);
				writingAgentChangeTransaction.setOrigEffectiveDate(writingAgentChangeTransaction.getEffectiveDate());
				if (!getTeamId().equalsIgnoreCase("") && getTeamId() != null) {
					writingAgentChangeTransaction
							.setOldTeamId(DAOUtils.getJustifiedString(getTeamId().trim().toUpperCase(), 10));
				} else
					writingAgentChangeTransaction.setOldTeamId("");
				if (getTeamIdChangeInd() == true) {
					if (!getNewTeamId().equalsIgnoreCase("") && getNewTeamId() != null)
						writingAgentChangeTransaction
								.setNewTeamId(DAOUtils.getJustifiedString(getNewTeamId().trim().toUpperCase(), 10));
					else
						writingAgentChangeTransaction.setNewTeamId("");
				}
				// old writing agents are set only during an Add process
				setOldWritingAgentsToTrx();
			} else if(operation.equalsIgnoreCase("DELETE/UPDATE")){
				writingAgentChangeTransaction.setActionInd("R");
				if (!getTeamId().equalsIgnoreCase("") && getTeamId() != null) {
					writingAgentChangeTransaction
							.setOldTeamId(DAOUtils.getJustifiedString(getTeamId().trim().toUpperCase(), 10));
				} else
					writingAgentChangeTransaction.setOldTeamId("");
				
				if (getTeamIdChangeInd() == true) {
					if (!getNewTeamId().equalsIgnoreCase("") && getNewTeamId() != null)
						writingAgentChangeTransaction
								.setNewTeamId(DAOUtils.getJustifiedString(getNewTeamId().trim().toUpperCase(), 10));
					else
						writingAgentChangeTransaction.setNewTeamId("");
				}
				
				if (getErrorEventTrxObject() != null) {
					writingAgentChangeTransaction.setRecordType("R");
				}
			}
			// new writing Agents are set during Add as well as Delete/Update process.
			if (getTeamIdChangeInd() == false)
				setNewWritingAgentsToTrx();
			else {
				WritingAgentChangeTransactionNewProducerCtr newProd = (WritingAgentChangeTransactionNewProducerCtr) getBean(
						"writingAgentChangeTransactionNewProducerCtr");
				newProd.init(getUserContext());
			}
		}catch (Exception e)
		{
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
	}
	
	private void setOldWritingAgentsToTrx()throws BusinessObjectException
	{
		int countOld = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().size();
		writingAgentChangeTransaction.getWritingAgentChangeTransactionOldProducerCtr().clear();
		for( int i=0;i<countOld;i++)
		{			
			WritingAgentChangeTransactionOldProducerCtr oldProd = (WritingAgentChangeTransactionOldProducerCtr)getBean("writingAgentChangeTransactionOldProducerCtr");	
			oldProd.setOldAgent1stComm(producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecCommSplit1st());
			oldProd.setOldAgent1stProd(producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecProdSplit1st());
			oldProd.setOldAgentId(producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecAgentId());
			oldProd.setOldAgentProfile(producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecAgentProfile());
			oldProd.setOldAgentRnlComm(producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecCommSplitRen());
			oldProd.setOldAgentRnlProd(producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecProdSplitRen());
			oldProd.setOldAgentRoleCode(producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecAgentRoleCode());
			writingAgentChangeTransaction.getWritingAgentChangeTransactionOldProducerCtr().add(oldProd);
		}
		
		writingAgentChangeTransaction.setPplusOldAgentCtr((long)countOld);
	}
	
	private void setNewWritingAgentsToTrx()throws ClassNotFoundException, BusinessObjectException, NoSuchMethodException, IllegalAccessException, InvocationTargetException
	{
		int countNew = 0;
		List<String> newAgentList = new ArrayList<String>();
		Class delegateClass = Class.forName("com.csc.fsg.life.webapp.pplus.policy.PolicyProducerChangeCustomBackingBean");
		writingAgentChangeTransaction.getWritingAgentChangeTransactionNewProducerCtr().clear();
		
		for( int i=0;i<10;i++)
		{
			String getAgentId = "getProdRecAgentId"+(i+1);
			String getAgentProfile = "getProdRecAgentProfile"+(i+1);
			String getCommSplit1st = "getCommFirstYear"+(i+1);
			String getCommSplitRen = "getCommSplitRen"+(i+1);
			String getProdSplit1st = "getProdFirstYear"+(i+1);
			String getProdSplitRen = "getProdSplitRen"+(i+1);
			String getReplaceHierarchy = "getReplaceHierarchy"+(i+1);
		
			Method method11 = delegateClass.getMethod(getAgentId,new Class[] {});
			Method method22 = delegateClass.getMethod(getAgentProfile,new Class[] {});
			Method method44 = delegateClass.getMethod(getCommSplit1st,new Class[] {});
			Method method55 = delegateClass.getMethod(getCommSplitRen,new Class[] {});
			Method method66 = delegateClass.getMethod(getProdSplit1st,new Class[] {});
			Method method77 = delegateClass.getMethod(getProdSplitRen,new Class[] {});
			Method method88 = delegateClass.getMethod(getReplaceHierarchy,new Class[] {});
		
			String	agentId = (String)method11.invoke(this, new Object[] {});
			String	agentProfile = (String)method22.invoke(this, new Object[] {});
			Double	commSplit1st =  (Double)method44.invoke(this, new Object[] {});
			Double	commSplitRen = (Double)method55.invoke(this, new Object[] {});
			Double	prodSplit1st = (Double)method66.invoke(this, new Object[] {});
			Double	prodSplitRen = (Double)method77.invoke(this, new Object[] {});
			boolean	replaceHierarchy = (Boolean)method88.invoke(this, new Object[] {});
			
			WritingAgentChangeTransactionNewProducerCtr newProd = (WritingAgentChangeTransactionNewProducerCtr)getBean("writingAgentChangeTransactionNewProducerCtr");
			newProd.setHierarchyIndicator(replaceHierarchy ? "Y" : "N");
			newProd.setNewAgent1stComm(commSplit1st);
			newProd.setNewAgent1stProd(prodSplit1st);
			newProd.setNewAgentId(agentId);
			newProd.setNewAgentProfile(agentProfile);
			newProd.setNewAgentRnlComm(commSplitRen);
			newProd.setNewAgentRnlProd(prodSplitRen);
			if(writingAgentChangeTransaction.getWritingAgentChangeTransactionOldProducerCtr().get(0).getOldAgentRoleCode()!=null || writingAgentChangeTransaction.getWritingAgentChangeTransactionOldProducerCtr().get(0).getOldAgentRoleCode().trim().equalsIgnoreCase(""))
				newProd.setNewAgentRoleCode(writingAgentChangeTransaction.getWritingAgentChangeTransactionOldProducerCtr().get(0).getOldAgentRoleCode());
			else
				newProd.setNewAgentRoleCode("");
		
			if( ! (newProd.getNewAgent1stComm() == 0.0 && newProd.getNewAgent1stProd() == 0.0 && newProd.getNewAgentRnlComm() == 0.0 && newProd.getNewAgentRnlProd() == 0.0&&newProd.getNewAgentId().trim().equalsIgnoreCase(""))) {
				writingAgentChangeTransaction.getWritingAgentChangeTransactionNewProducerCtr().add(newProd);
				newAgentList.add(newProd.getNewAgentId());
				++countNew;
			}
		}
		writingAgentChangeTransaction.setPplusNewAgentCtr((long)countNew);	
	}
	
	/**
	 * Returns the JSF UI component for the ValidationWarningErrorRecordsErrorDataArea table.
	 * @return the JSF UI component for the ValidationWarningErrorRecordsErrorDataArea table.
	 */
	@Override
	public CustomHtmlDataTable getValidationWarningErrorRecordsErrorDataAreaTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("validationWarningErrorRecordsModalDialogForm:ValidationWarningErrorRecordsErrorDataArea"); 
	}
	
	public String submitModalDialog() throws BusinessObjectException {
		if (isValidationErrorsWarningMessageDialogVisible) {
			isValidationErrorsWarningMessageDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			
			if (validationErrorsSelectedAction.equals("CONT")) {
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			} else if (validationErrorsSelectedAction.equals("ECAN")) {
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_CANCEL;
				isValidationWarningErrorRecordsDialogVisible = true;
			} else if (validationErrorsSelectedAction.equals("ECON")) {
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_SUBMIT;
				isValidationWarningErrorRecordsDialogVisible = true;
			}
		} else if (isValidationErrorsMessageDialogVisible) {
			isValidationErrorsMessageDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			validationErrorsProcessAction = DISPLAY_ERRORS_AND_CANCEL;
			isValidationWarningErrorRecordsDialogVisible = true;
		} else if (isValidationWarningErrorRecordsDialogVisible) {
			isValidationWarningErrorRecordsDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			
			if (validationErrorsProcessAction.equals(DISPLAY_ERRORS_AND_SUBMIT))
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			else {
				validationErrorsProcessAction = null;
			}
		}else if(isRealtimeValidationErrorsWarningMessageDialogVisible){
			isRealtimeValidationErrorsWarningMessageDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			if (validationErrorsSelectedAction.equals("CONT")){
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			}else if(validationErrorsSelectedAction.equals("ECAN")){
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_CANCEL;
				isValidationWarningErrorRecordsDialogVisible = true;
			}else if(validationErrorsSelectedAction.equals("ECON")){
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_SUBMIT;
				isValidationWarningErrorRecordsDialogVisible = true;
			}
				
		}else if(isRealtimeValidationWarningMessageDialogVisible){
			isRealtimeValidationWarningMessageDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			if (validationErrorsSelectedAction.equals("CONT")){
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			}else if(validationErrorsSelectedAction.equals("ECAN")){
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_CANCEL;
				isValidationWarningErrorRecordsDialogVisible = true;
			}else if(validationErrorsSelectedAction.equals("ECON")){
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_SUBMIT;
				isValidationWarningErrorRecordsDialogVisible = true;
			}
		}
		return "success";
	}

	public String cancelModalDialog() {
		if (isValidationErrorsWarningMessageDialogVisible) {
			isValidationErrorsWarningMessageDialogVisible = false;
		} else if (isValidationErrorsMessageDialogVisible) {
			isValidationErrorsMessageDialogVisible = false;
		} else if (isValidationWarningErrorRecordsDialogVisible) {
			isValidationWarningErrorRecordsDialogVisible = false;
			if (validationErrorsProcessAction.equals(DISPLAY_ERRORS_AND_SUBMIT))
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			else 
				validationErrorsProcessAction = null;
		}else if(isRealtimeValidationErrorsWarningMessageDialogVisible){
			isRealtimeValidationErrorsWarningMessageDialogVisible=false;
		}else if(isRealtimeValidationWarningMessageDialogVisible){
			isRealtimeValidationWarningMessageDialogVisible = false;
		}
		return "success";
	}
	
	public String processSubmit() {
		String result = null;
		try {
			writingAgentChangeTransaction.setProcessDate(getProcessDate());
			ServiceParam param = buildServiceParam();
			if (getRequestedFromHistory()) {
				if (getReverseEvent()) {
					writingAgentChangeTransaction.setActionInd("A");
					writingAgentChangeTransaction.setReversalCode("R");
					//getPolicyProducerChangeService().update(param, writingAgentChangeTransaction);
					String processesType = null;
					if(getProcessAs().equalsIgnoreCase("1")){
						processesType = "REALT";
						//processesType="BATCH";
						/*validationWarningErrorRecords = (ValidationWarningErrorRecords)*/ 
						getPolicyProducerChangeService().dynamicUpdate(param, processesType, writingAgentChangeTransaction);
					}else if(getProcessAs().equalsIgnoreCase("2")){
						processesType = "E0206";
						/*validationWarningErrorRecords = (ValidationWarningErrorRecords)*/ 
						getPolicyProducerChangeService().dynamicUpdate(param, processesType, writingAgentChangeTransaction);;
					}else if(getProcessAs().equalsIgnoreCase("3")){
						processesType = "";
						/*validationWarningErrorRecords = (ValidationWarningErrorRecords)*/ 
						getPolicyProducerChangeService().dynamicUpdate(param, processesType, writingAgentChangeTransaction);
					}
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Reversal_Processed"));
				} else
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Reversal_Not_Processed"));

				return "POLHISTORY";
			} else {
				if (validationErrorsProcessAction == null || validationErrorsProcessAction.trim().equals("")) {
					preSubmitHook();
					result = validate();
				}

				if ((result != null && result.equalsIgnoreCase("success")) || (validationErrorsProcessAction != null
						&& validationErrorsProcessAction.equalsIgnoreCase(CONTINUE_SUBMIT))) {
					// delegate to business service for add processing
					try {
						if (validationErrorsProcessAction != null
								&& validationErrorsProcessAction.equalsIgnoreCase(CONTINUE_SUBMIT)) {
							writingAgentChangeTransaction.setProcessInd("Y");
						} else if (result != null && result.equalsIgnoreCase("success")) {
							writingAgentChangeTransaction.setProcessInd("N");
						}
						if (operation.equalsIgnoreCase("DELETE/UPDATE")) {
							String processesType = null;
							if(getProcessAs().equalsIgnoreCase("1")){
								processesType = "REALT";
								//processesType="BATCH";
								if (!getTeamIdChangeInd()) {
									writingAgentChangeTransaction.setOldTeamId(DAOUtils.getJustifiedString("", 10));
									writingAgentChangeTransaction.setNewTeamId(DAOUtils.getJustifiedString("", 10));
								}
								validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyProducerChangeService()
										.dynamicUpdate(param, processesType, writingAgentChangeTransaction);
							}else if(getProcessAs().equalsIgnoreCase("2")){
								processesType = "E0206";
								if (!getTeamIdChangeInd()) {
									writingAgentChangeTransaction.setOldTeamId(DAOUtils.getJustifiedString("", 10));
									writingAgentChangeTransaction.setNewTeamId(DAOUtils.getJustifiedString("", 10));
								}
								validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyProducerChangeService()
										.dynamicUpdate(param, processesType, writingAgentChangeTransaction);;
							}else if(getProcessAs().equalsIgnoreCase("3")){
								processesType = "";
								validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyProducerChangeService()
										.dynamicUpdate(param, processesType, writingAgentChangeTransaction);
							}
									
						} else if (operation.equalsIgnoreCase("ADD")) {
							/*validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyProducerChangeService()
										.add(param, writingAgentChangeTransaction);*/
							String processesType = null;
							if(getProcessAs().equalsIgnoreCase("1")){
								processesType = "REALT";
								//processesType="BATCH";
								if(!getTeamIdChangeInd()){
									writingAgentChangeTransaction.setOldTeamId(DAOUtils.getJustifiedString("",10));
									writingAgentChangeTransaction.setNewTeamId(DAOUtils.getJustifiedString("",10));
								}
								validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyProducerChangeService()
										.dynamicAdd(param, processesType, writingAgentChangeTransaction);
							}else if(getProcessAs().equalsIgnoreCase("2")){
								processesType = "E0206";
								if (!getTeamIdChangeInd()) {
									writingAgentChangeTransaction.setOldTeamId(DAOUtils.getJustifiedString("", 10));
									writingAgentChangeTransaction.setNewTeamId(DAOUtils.getJustifiedString("", 10));
								}
								validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyProducerChangeService()
										.dynamicAdd(param, processesType, writingAgentChangeTransaction);;
							}else if(getProcessAs().equalsIgnoreCase("3")){
								processesType = "";
								validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyProducerChangeService()
										.dynamicAdd(param, processesType, writingAgentChangeTransaction);
							}
						}
						if (validationWarningErrorRecords == null
								|| validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea() == null
								|| validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea().size() == 0) {
							// FacesUtils.resetManagedBean("PolicyProducerChangeBackingBean");
							operation = "";
							resetFields();
							setProducerGroupRecordsProducerGroupsProducerRecordSelectedRows("");
							this.setDisplayOrigProducers_Pending(false);
							setInitialized(false);
							// transaction processed successfully
							setSuccessful(true);
							setFieldChangeInd(false);

							FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
							if (getPendingEventTrxObject() != null) {
								FacesUtils.addInfoMessage(errorUtil.getMessage("approv_remov"));
							}
						} else if (validationWarningErrorRecords != null
								&& validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea() != null
								&& validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea().size() > 0) {
							
							getValidationWarningErrorRecordsErrorDataAreaTableComponent().setFirst(0);
							if(getProcessAs().equalsIgnoreCase("1")){
								//Realt
									if((validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("W"))&& 
											!writingAgentChangeTransaction.getReversalCode().equalsIgnoreCase("R")){
										validationErrorsSelectedAction = "CONT"; 
										isRealtimeValidationErrorsWarningMessageDialogVisible=true;
									}else if((validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("W"))&& 
											writingAgentChangeTransaction.getReversalCode().equalsIgnoreCase("R")){
											validationErrorsProcessAction = CONTINUE_SUBMIT;
											return "success";
									}else if(validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("E")){
										validationErrorsSelectedAction = "CONT"; // Set Default Action
										isValidationErrorsWarningMessageDialogVisible = true;
									}else if(validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("C")){
										validationErrorsSelectedAction = "CONT"; // Set Default Action
										isValidationErrorsWarningMessageDialogVisible = true;
								}
							}else{
								//pending pay
								if (!getReverseEvent()) {
									if (validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("W") && 
											!writingAgentChangeTransaction.getReversalCode().equalsIgnoreCase("R")) {
										validationErrorsSelectedAction = "CONT"; // Set Default Action
										//isValidationErrorsMessageDialogVisible=true;
										isRealtimeValidationWarningMessageDialogVisible=true;
									} else if (validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("C")) {
										validationErrorsSelectedAction = "CONT"; // Set Default Action
										isValidationErrorsMessageDialogVisible=true;
									} else if (validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("E")) {
										validationErrorsSelectedAction = "CONT"; // Set Default Action
										isValidationErrorsMessageDialogVisible=true;
									}
								} else {
									if (validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("W")
											&& writingAgentChangeTransaction.getReversalCode().equalsIgnoreCase("R")) {
										validationErrorsProcessAction = CONTINUE_SUBMIT;
										return "success";
									} else if (validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("C")) {
										validationErrorsProcessAction = CONTINUE_SUBMIT;
										return "success";
									} else if (validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("E")) {
										validationErrorsProcessAction = CONTINUE_SUBMIT;
										return "success";
									}
								}
							}	 
						}
					} catch (BusinessException e) {
						FacesUtils.addErrorMessages(e);
						e.printStackTrace();
						saveMessages();
					} catch (Exception e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
						saveMessages();
					}
				}
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			saveMessages();
		}
		validationErrorsProcessAction = null;
		if (validationWarningErrorRecords == null) {
			validationWarningErrorRecords = (ValidationWarningErrorRecords) getBean("validationWarningErrorRecords");
			try {
				validationWarningErrorRecords.init(getUserContext());
			} catch (BusinessObjectException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
			}
		}

		return "success";
	}
	
	public String processDelete()
	{
		// delegate to business service for add processing
		try {
			ServiceParam param = buildServiceParam();
			if(getPendingEventTrxObject() != null)
				writingAgentChangeTransaction = (WritingAgentChangeTransaction)getPendingEventTrxObject();
			else if(getErrorEventTrxObject() != null){
				writingAgentChangeTransaction = (WritingAgentChangeTransaction)getErrorEventTrxObject();
				writingAgentChangeTransaction.setRecordType("R");
			}
			writingAgentChangeTransaction.setActionInd("D");
			
			getPolicyProducerChangeService().update(param, writingAgentChangeTransaction);
			
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			setProcessAs(SelectHelper.getDefaultValue(getUserContext(), "RealTimeAction"));
			if(writingAgentChangeTransaction.getActionInd().equalsIgnoreCase("D"))
				setAfterDeleteInd(true);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));
			
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
	        saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
	        saveMessages();
			return "failure";
		}
		
		return "ProducerChange";
	}
	
	public String processCancel()
	{
			operation ="";	
			resetFields();
			setProducerGroupRecordsProducerGroupsProducerRecordSelectedRows("");
			this.setDisplayOrigProducers_Pending(false);
			setInitialized(false);
			return "ProducerChange";
	}
	
	private String validate() throws BusinessObjectException
	{
		List<WritingAgentChangeTransactionNewProducerCtr> newWritingAgents = writingAgentChangeTransaction.getWritingAgentChangeTransactionNewProducerCtr();
		List<WritingAgentChangeTransactionOldProducerCtr> oldWritingAgents = writingAgentChangeTransaction.getWritingAgentChangeTransactionOldProducerCtr();
		if(writingAgentChangeTransaction.getEffectiveDate().before(polComm.getPolicyEffectiveDate()))
		{		
			FacesErrorUtil.addMessage(errorUtil.getMessage("date_error"));
			return "failure";
		}
		
		if (writingAgentChangeTransaction.getProcessDate() != null && writingAgentChangeTransaction.getProcessDate().compareTo(polComm.getPolicyEffectiveDate()) < 0) {
			FacesUtils.addErrorMessage("ProcessDate", errorUtil.getMessage("process_date_error"));
			return "failure";
		}
		
		if (getTeamIdChangeInd() == false) {
			if (this.getProdRecCommSplit1st_Total() != 100.00) {
				FacesErrorUtil.addMessage(errorUtil.getMessage("splits_lt_100_error"));
				return "failure";
			}
			if (this.getProdRecCommSplitRen_Total() != 100.00) {
				FacesErrorUtil.addMessage(errorUtil.getMessage("splits_lt_100_error"));
				return "failure";
			}
			if (this.getProdRecProdSplit1st_Total() != 100.00) {
				FacesErrorUtil.addMessage(errorUtil.getMessage("splits_lt_100_error"));
				return "failure";
			}
			if (this.getProdRecProdSplitRen_Total() != 100.00) {
				FacesErrorUtil.addMessage(errorUtil.getMessage("splits_lt_100_error"));
				return "failure";
			}
		}
		
		for (int count1 = 0; count1<newWritingAgents.size(); count1++) {
			WritingAgentChangeTransactionNewProducerCtr newAgent = newWritingAgents.get(count1);
			
			for (int count2 = count1+1; count2<newWritingAgents.size(); count2++) {
				WritingAgentChangeTransactionNewProducerCtr nextNewAgent = newWritingAgents.get(count2);
				if(nextNewAgent.getNewAgentId().equalsIgnoreCase(newAgent.getNewAgentId()) &&
						nextNewAgent.getNewAgentProfile().equalsIgnoreCase(newAgent.getNewAgentProfile()))
				{
					FacesErrorUtil.addMessage(errorUtil.getMessage("duplicate_prod_prof_error"));
					return "failure";
				}
			}
			
		} 	
		
		for (int noOfAgent = 0; noOfAgent<newWritingAgents.size(); noOfAgent++) {
			WritingAgentChangeTransactionNewProducerCtr newAgent = newWritingAgents.get(noOfAgent);
			
			
			if(newAgent.getNewAgentId().equalsIgnoreCase("") )
			{
				FacesUtils.addErrorMessage("prodRecAgentId"+ (noOfAgent+1),errorUtil.getMessage("no_agt_id"));				
			}
			
			if(	newAgent.getNewAgentProfile().equalsIgnoreCase(""))
			{
				FacesUtils.addErrorMessage("prodRecAgentProfile"+ (noOfAgent+1) ,errorUtil.getMessage("no_agt_prof"));				
			}
			
			if(FacesUtils.hasErrorMessages())
				return "failure";
		}
		int agentEqual = 0, agentEqualReplInd = 0;
		for (int i = 0; i < newWritingAgents.size() ; ++ i)
		{
			WritingAgentChangeTransactionNewProducerCtr newAgent = newWritingAgents.get(i);
			for(int j=0;j<oldWritingAgents.size();j++)
			{
				WritingAgentChangeTransactionOldProducerCtr oldAgent = oldWritingAgents.get(j);
			    if (newAgent.getNewAgentId().equals(oldAgent.getOldAgentId()))
			    {
	  	  		  	if (newAgent.getNewAgentProfile().equals(oldAgent.getOldAgentProfile()))
	  	  		  	{
	  	  		  		agentEqual++;
	  	  		  		if(newAgent.getHierarchyIndicator().equalsIgnoreCase("Y"))
	  	  		  			agentEqualReplInd++; 
	  	  		  	}
			   	}
			}
		}
		if (agentEqualReplInd >0)
		{
			FacesUtils.addErrorMessage(errorUtil.getMessage("C798"));
			return "failure";
		}
		
		//if an agent is added (not replaced), then Replace Hierarchy indicator should be set to true .
		if (newWritingAgents.size()>oldWritingAgents.size() && agentEqual == 0) {
			boolean indicator=true;
			for(int i=oldWritingAgents.size();i<newWritingAgents.size();i++){
				if(newWritingAgents.get(i).getHierarchyIndicator().equalsIgnoreCase("N")){
					indicator=false;
				break;
				}
			}
			if(!indicator){
					FacesErrorUtil.addMessage(errorUtil.getMessage("repl_hier_unchecked_error"));
					return "failure";
			}
		}
		
		if (newWritingAgents.size()==oldWritingAgents.size())
		{int linesEqual = 0;
			for (int i = 0; i < newWritingAgents.size() ; ++ i)
			  {
				WritingAgentChangeTransactionNewProducerCtr newAgent = newWritingAgents.get(i);
				WritingAgentChangeTransactionOldProducerCtr oldAgent = oldWritingAgents.get(i);
				    if (newAgent.getNewAgentId().equals(oldAgent.getOldAgentId()))
				    	{
	  	  			  	if (newAgent.getNewAgentProfile().equals(oldAgent.getOldAgentProfile()))
	  	  			  		{
	  	    				if (newAgent.getNewAgent1stComm().equals(oldAgent.getOldAgent1stComm()))
	  	    					{
	  	    					if (newAgent.getNewAgentRnlComm().equals(oldAgent.getOldAgentRnlComm()))
	  	    						{
	  			    				if (newAgent.getNewAgent1stProd().equals(oldAgent.getOldAgent1stProd()))
	  			    					{
			  			    			if (newAgent.getNewAgentRnlProd().equals(oldAgent.getOldAgentRnlProd()))
			  	 			   				{linesEqual++;}
				  	 			   		else
				  	 			   			{i = newWritingAgents.size();}
	  			    					}
	  			    				else
	  			    					{i = newWritingAgents.size();}
	  	    						}
	  	    					else
	  	    						{i = newWritingAgents.size();}
	  	    					}
	  	    				else
	  	    					{i = newWritingAgents.size();}
	  	  			  		}
	  	  			  	else
	  	  			  		{i = newWritingAgents.size();}
				    	}
				    else
				    	{i = newWritingAgents.size();}
	  	 	  }
			  if (linesEqual == newWritingAgents.size()){
				  FacesUtils.addErrorMessage(errorUtil.getMessage("C224"));
				  return "failure";
			  }
		}
		
		if (getTeamIdChangeInd()) {
			if (getNewTeamId() == null || getNewTeamId().trim().equals("")) {
				FacesErrorUtil.addMessage(errorUtil.getMessage("enter_team_id"));
				return "failure";
			}
		}
		
		return "success";
	}
	
	public void displayOrigProducersOnChange(ValueChangeEvent event) throws ServiceManagerException,
	BusinessException 
	{
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			 event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			 event.queue();
			 return;
		} 
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) 
		{
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}		
		
		if(getPendingEventTrxObject() != null || getErrorEventTrxObject() !=null)
		{
			resetFields();
		}
		if(getPendingEventTrxObject() != null || getErrorEventTrxObject() !=null || operation.equalsIgnoreCase("ADD")){
			populateDetailFields();
		}
			
		//return "ProducerChange";
		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"ProducerChange");
		
	FacesContext.getCurrentInstance().renderResponse();
}
	
public void resetFields()
{
	try
	{			
		Class delegateClass = Class.forName("com.csc.fsg.life.webapp.pplus.policy.PolicyProducerChangeCustomBackingBean");
		for( int i=0;i<10;i++)
		{
			String setAgentId = "setProdRecAgentId"+(i+1);
			String setAgentProfile = "setProdRecAgentProfile"+(i+1);
			String setAgentName = "setProdRecAgentName"+(i+1);
			String setCommSplit1st = "setCommFirstYear"+(i+1);
			String setCommSplitRen = "setCommSplitRen"+(i+1);
			String setProdSplit1st = "setProdFirstYear"+(i+1);
			String setProdSplitRen = "setProdSplitRen"+(i+1);
			String setReplaceHierarchy = "setReplaceHierarchy"+(i+1);
		
			Method method11 = delegateClass.getMethod(setAgentId,new Class[] {String.class});
			Method method22 = delegateClass.getMethod(setAgentProfile,new Class[] {String.class});
			Method method33 = delegateClass.getMethod(setAgentName,new Class[] {String.class});
			Method method44 = delegateClass.getMethod(setCommSplit1st,new Class[] {Double.class});
			Method method55 = delegateClass.getMethod(setCommSplitRen,new Class[] {Double.class});
			Method method66 = delegateClass.getMethod(setProdSplit1st,new Class[] {Double.class});
			Method method77 = delegateClass.getMethod(setProdSplitRen,new Class[] {Double.class});
			Method method88 = delegateClass.getMethod(setReplaceHierarchy,new Class[] {Boolean.TYPE});
		
			method11.invoke(this, "");
			method22.invoke(this, "");
			method33.invoke(this, "");
			method44.invoke(this, Double.valueOf(0));
			method55.invoke(this, Double.valueOf(0));
			method66.invoke(this, Double.valueOf(0));
			method77.invoke(this, Double.valueOf(0));
			method88.invoke(this, false);
		}
		}catch (ClassNotFoundException e) {
	 		e.printStackTrace();
	        saveMessages();
	 	} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
	        saveMessages();
		}
	}
	
	@Override
	public boolean isSubmitRendered() {
		return true;
	}
	
	@Override
	public String generateExcelFileToExportValidationWarningErrorRecordsErrorDataAreaData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("ValidationWarningError");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "CPW_WarningError Data.xlsx");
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
		columnNames.add("Producer Group");
		columnNames.add("Level 1 Role");
		columnNames.add("Level 1 Producer");
		columnNames.add("Level 1 Profile");
		columnNames.add("Producer ID");
		columnNames.add("Profile");
		columnNames.add("Level");
		columnNames.add("Error Code");
		columnNames.add("Error Message");
		columnNames.add("State");
		columnNames.add("Validation Date");
		columnNames.add("Lic LOA");
		columnNames.add("Appt LOA");
		columnNames.add("County Code");
		columnNames.add("Finra Series Code");
		columnNames.add("Product Training");
		columnNames.add("Company Code");
		columnNames.add("Policy Number");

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
	 */
	private void addRowsInExcelSheet(Sheet sheet, int rowNum) {

		List<ValidationWarningErrorRecordsErrorDataArea> validationWarnningErrorList = validationWarningErrorRecords
				.getValidationWarningErrorRecordsErrorDataArea();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < validationWarnningErrorList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getProducerGroup());
			
			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "RoleCode",
					validationWarnningErrorList.get(i).getLevel1AgentRoleCd()));

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getLevel1AgentId());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getLevel1AgentProfile());

			cell = row.createCell(colNum++);
			cell.setCellValue(
					((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i)).getAgentId());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getAgentProfile());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getHierarchyLevel());

			cell = row.createCell(colNum++);
			cell.setCellValue(
					((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i)).getErrorCode());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getErrorDescription());

			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "LicenseStateCode",
					validationWarnningErrorList.get(i).getStateCode()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellValue(DateHelper.toFormattedString(validationWarnningErrorList.get(i).getValidationDate()));

			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "LobCode", validationWarnningErrorList.get(i).getLicenseLoa())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "LobCode", validationWarnningErrorList.get(i).getApptLoa())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "IssueCounty",
					validationWarnningErrorList.get(i).getCountyCode()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getFinraSeriesCode());

			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "ProductTraining",
					validationWarnningErrorList.get(i).getProductTraining()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellValue(
					((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i)).getCompanyCode());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getPolicyNumber());
		}
	}
}
	