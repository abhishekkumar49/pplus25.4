package com.csc.fsg.life.webapp.pplus.producer;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jakarta.faces.context.FacesContext;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.TobroModel;
import com.csc.fsg.life.pplus.arch.service.ProducerCorrectionService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.ValidationWarningErrorRecords;
import com.csc.fsg.life.pplus.policy.bo.ValidationWarningErrorRecordsErrorDataArea;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrx;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrxErrorCode;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrxTransactionInformationProducerInfo;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrx;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrxErrorCode;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrxTransactionInformationProducerInfo;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications : T0202, PPLUS-1826, T0199, PPLUS-2488, PPLUS-2580, PPLUS-3310, PPLUS-3743, ENH1273, PPLUS-3779, PPLUS-3774, PPLUSDEV-3157, PPLUSDEV-2567, PPLUSDEV-1735, ENH0789 */

public class ProducerCorrectionCustomBackingBean extends ProducerCorrectionBackingBean {
	
	private Object pendingEventTrxObject;
	private Object errorEventTrxObject;
	//private String event;
	private String trxCode;
	
	private static final String CONTINUE_SUBMIT = "CS";
	private static final String DISPLAY_ERRORS_AND_SUBMIT = "DS";
	private static final String DISPLAY_ERRORS_AND_CANCEL = "DC";
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerCorrectionCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerCorrectionCustom");
	}
	
	public Object getPendingEventTrxObject() {
		return pendingEventTrxObject;
	}

	public Object getErrorEventTrxObject() {
		return errorEventTrxObject;
	}
	
	public void setPendingEventTrxObject(Object trxObj) {
		pendingEventTrxObject = trxObj;
	}

	public void setErrorEventTrxObject(Object trxObj) {
		errorEventTrxObject = trxObj;
	}

	public void init() throws BusinessException {
		if (isInitialized())
			return;
		
		super.init();
		
		validationWarningErrorRecords = (ValidationWarningErrorRecords)getBean("validationWarningErrorRecords");
		validationWarningErrorRecords.init(getUserContext());
		policyAddTrx = (PolicyAddTrx)getBean("policyAddTrx");
		coverageAddTrx = (CoverageAddTrx)getBean("coverageAddTrx");
		TobroModel requestData = (TobroModel)getBean("tobroModel");
		TobroModel tobroData;
		try
		{
			if (getPendingEventTrxObject() != null
					|| getErrorEventTrxObject() != null) 
			{
				if (getErrorEventTrxObject() != null) {
					policyAddTrx = (PolicyAddTrx) getErrorEventTrxObject();
					eventPE = "ErrorEvents";
				} else {
					policyAddTrx = (PolicyAddTrx) getPendingEventTrxObject();
					eventPE = "PendingEvents";
				}
				
				trxCode = 	policyAddTrx.getTrxCode();
				if (policyAddTrx.getPolicyAddTrxErrorCode() != null && policyAddTrx.getPolicyAddTrxErrorCode().size() > 0) {
					for (PolicyAddTrxErrorCode polAddTrxErrorCode : policyAddTrx.getPolicyAddTrxErrorCode()) {
						if (polAddTrxErrorCode.getErrorCode() != null
								&& polAddTrxErrorCode.getErrorCode().trim().length() > 0
								&& !polAddTrxErrorCode.getErrorCode().startsWith("W")) {
							errorCode = polAddTrxErrorCode.getErrorCode();
							break;
						}
					}
				}
				
				requestData.setCompanyCode(policyAddTrx.getCompanyCode());
				requestData.setErrorCode(errorCode);
				tobroData = getProducerCorrectionService().selectByPrimaryKey(requestData, getUserContext());
				if (tobroData != null)
					setErrorDesc(tobroData.getErrorMessage());
				else if (tobroData == null)
					setErrorDesc("ERROR NOT DEFINED IN BIZ RULES");
			}
		}catch (Exception e)
		{
			if (getErrorEventTrxObject() != null) 
			{
				coverageAddTrx = (CoverageAddTrx) getErrorEventTrxObject();
				eventPE = "ErrorEvents";
			}
			else
			{
				coverageAddTrx = (CoverageAddTrx) getPendingEventTrxObject();
				eventPE = "PendingEvents";
			}
			trxCode = 	coverageAddTrx.getTrxCode();
			
			if (coverageAddTrx.getCoverageAddTrxErrorCode() != null && coverageAddTrx.getCoverageAddTrxErrorCode().size() > 0) {
				for (CoverageAddTrxErrorCode covAddTrxErrorCode : coverageAddTrx.getCoverageAddTrxErrorCode()) {
					if (covAddTrxErrorCode.getErrorCode() != null && covAddTrxErrorCode.getErrorCode().startsWith("C")) {
						errorCode = covAddTrxErrorCode.getErrorCode();
						break;
					}
				}
			}
			
			requestData.setCompanyCode(coverageAddTrx.getCompanyCode());
			requestData.setErrorCode(errorCode);
			tobroData = getProducerCorrectionService().selectByPrimaryKey(requestData, getUserContext());
			if (tobroData != null) {
				setErrorDesc(tobroData.getErrorMessage());
			} else {
				setErrorDesc("ERROR NOT DEFINED IN BIZ RULES");
			}
			fillCoverageAddTransactionfields();
		}		
		
		setHierarchy(true);
		if (policyAddTrx.getPolicyAddTrxTransactionInformation().getAdvanceIndicator().equalsIgnoreCase("Y"))
			setAdvanceIndicator(true);
		else
			setAdvanceIndicator(false);
		
		if(policyAddTrx.getPolicyAddTrxTransactionInformation().getSpecialCaseIndicator().equalsIgnoreCase("Y"))
			setSpecialCaseIndicator(true);
		else
			setSpecialCaseIndicator(false);
		
		if(trxCode.equalsIgnoreCase("Ea") ||trxCode.equalsIgnoreCase("Nea") || trxCode.equalsIgnoreCase("Er"))
		{
			coverageAddTrx.getCoverageAddTrxTransactionInformation().setProducerGroupCode("01");
		}
		if(eventPE.equalsIgnoreCase("PendingEvents"))
			populateDetailFields(getPendingEventTrxObject());
		else
			populateDetailFields(getErrorEventTrxObject());
	}
	
	private void fillCoverageAddTransactionfields() 
	{
		try
		{
			setErrorCode(coverageAddTrx.getCoverageAddTrxErrorCode().get(0).getErrorCode());
			policyAddTrx.setPolicyNumber(coverageAddTrx.getPolicyNumber());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setInsuredLastName(coverageAddTrx.getCoverageAddTrxTransactionInformation().getInsuredLastName());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setStatutoryCompanyCode("");
			policyAddTrx.getPolicyAddTrxTransactionInformation().setResidentState(coverageAddTrx.getCoverageAddTrxTransactionInformation().getCovResidentState());
			policyAddTrx.setTrxCode(coverageAddTrx.getTrxCode());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setIssueDate(coverageAddTrx.getCoverageAddTrxTransactionInformation().getIssueDate());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setIssueCounty(coverageAddTrx.getCoverageAddTrxTransactionInformation().getCovIssueCounty());
			policyAddTrx.setEffectiveDate(coverageAddTrx.getEffectiveDate());
			policyAddTrx.setOriginatorCode(coverageAddTrx.getOriginatorCode());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setCoveragePlanCode(coverageAddTrx.getCoverageAddTrxTransactionInformation().getCoveragePlanCode());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setApplicationSignedDate(coverageAddTrx.getCoverageAddTrxTransactionInformation().getApplicationSignedDate());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setServicingAgentProfile("");
			policyAddTrx.getPolicyAddTrxTransactionInformation().setServicingAgencyCode("");
			policyAddTrx.getPolicyAddTrxTransactionInformation().setSigningAgent(coverageAddTrx.getCoverageAddTrxTransactionInformation().getSigningAgent());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setPlanId(coverageAddTrx.getCoverageAddTrxTransactionInformation().getPlanId());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setPcrApplnState(coverageAddTrx.getCoverageAddTrxTransactionInformation().getCovApplnState());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setIssueState(coverageAddTrx.getCoverageAddTrxTransactionInformation().getCovIssueState());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setPcrDeliveryState(coverageAddTrx.getCoverageAddTrxTransactionInformation().getCovDeliveryState());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setPcrHoRecvdDate(coverageAddTrx.getCoverageAddTrxTransactionInformation().getCovHoRecvdDate());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setTeamId(coverageAddTrx.getCoverageAddTrxTransactionInformation().getTeamId());
		}catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
		}
	}

	/**
	 * Enabling the Producer Correction Tab
	 */
	
	/**
	 * Populate the fields in the grid
	 */
	private void populateDetailFields(Object obj)
	{
		try
		{
			Class delegateClass = Class.forName("com.csc.fsg.life.webapp.pplus.producer.ProducerCorrectionCustomBackingBean");
			List<CoverageAddTrxTransactionInformationProducerInfo> agentRecordsCoverage = new ArrayList<CoverageAddTrxTransactionInformationProducerInfo>();
			List<PolicyAddTrxTransactionInformationProducerInfo> agentRecordsPolicy = new ArrayList<PolicyAddTrxTransactionInformationProducerInfo>();
			int count = 0;
			if(trxCode.equalsIgnoreCase("gs") || trxCode.equalsIgnoreCase("Ngs") ||	trxCode.equalsIgnoreCase("gr"))
			{
				agentRecordsCoverage  = coverageAddTrx.getCoverageAddTrxTransactionInformation().getCoverageAddTrxTransactionInformationProducerInfo();
				count = agentRecordsCoverage.size();
			}
			if(trxCode.equalsIgnoreCase("Ea") ||trxCode.equalsIgnoreCase("Nea") || trxCode.equalsIgnoreCase("Er"))
			{
				agentRecordsPolicy  = policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo();
				count = agentRecordsPolicy.size();
			}
			for(int i=0;i<count;i++)
			{
				String setAgentId = "setProdRecAgentId"+(i+1);
				String setAgentProfile = "setProdRecAgentProfile"+(i+1);
				String setCommSplit1st = "setProdRecCommSplit1st"+(i+1);
				String setCommSplitRen = "setProdRecCommSplitRen"+(i+1);
				String setProdSplit1st = "setProdRecProdSplit1st"+(i+1);
				String setProdSplitRen = "setProdRecProdSplitRen"+(i+1);
				
				// getting instances of the methods which we sequentially need to invoke.
				Method method1 = delegateClass.getMethod(setAgentId,new Class [] {String.class});
				Method method2 = delegateClass.getMethod(setAgentProfile,new Class [] {String.class});
				Method method3 = delegateClass.getMethod(setCommSplit1st,new Class [] {Double.class});
				Method method4 = delegateClass.getMethod(setCommSplitRen,new Class [] {Double.class});
				Method method5 = delegateClass.getMethod(setProdSplit1st,new Class [] {Double.class});
				Method method6 = delegateClass.getMethod(setProdSplitRen,new Class [] {Double.class});
				
				if(trxCode.equalsIgnoreCase("gs") || trxCode.equalsIgnoreCase("Ngs") ||	trxCode.equalsIgnoreCase("gr"))
				{
					method1.invoke(this, (String)agentRecordsCoverage.get(i).getLevel1AgentId());
					method2.invoke(this, (String)agentRecordsCoverage.get(i).getLevel1AgentProfile());
					method3.invoke(this, agentRecordsCoverage.get(i).getCommissionPercent1st());
					method4.invoke(this, agentRecordsCoverage.get(i).getCommissionPercentRnl());
					method5.invoke(this, agentRecordsCoverage.get(i).getProductionPercent1st());
					method6.invoke(this, agentRecordsCoverage.get(i).getProductionPercentRnl());
				}
				if(trxCode.equalsIgnoreCase("Ea") ||trxCode.equalsIgnoreCase("Nea") || trxCode.equalsIgnoreCase("Er"))
				{
					method1.invoke(this, (String)agentRecordsPolicy.get(i).getLevel1AgentId());
					method2.invoke(this, (String)agentRecordsPolicy.get(i).getLevel1AgentProfile());
					method3.invoke(this, agentRecordsPolicy.get(i).getCommissionPercent1st());
					method4.invoke(this, agentRecordsPolicy.get(i).getCommissionPercentRnl());
					method5.invoke(this, agentRecordsPolicy.get(i).getProductionPercent1st());
					method6.invoke(this, agentRecordsPolicy.get(i).getProductionPercentRnl());
				}
		}
	}catch (Exception e)
	{
		e.printStackTrace();
		String message = "Error ocurred while processing: " + e.getMessage();
		FacesUtils.addInfoMessage(message);
	}
	}
	
	/**
	 * Validate the fields in the grid
	 */
	private void validateGrid() throws BusinessException {
		if(	(policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent()==null 
				|| (policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent().equalsIgnoreCase("")))
				&& policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo().size()>0
				&& (policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId()==null 
				|| (policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId().equalsIgnoreCase(""))))
			{
			if(getProdRecCommSplit1st_Total().compareTo(new Double("100"))!=0 && getProdRecCommSplit1st_Total() != 0.0)
				FacesUtils.addErrorMessage("prodRecCommSplit1st_Total", errorUtil.getMessage("invalid_tot_first_yr_comm"));
			if(getProdRecCommSplitRen_Total().compareTo(new Double("100"))!=0 && getProdRecCommSplitRen_Total() != 0)
				FacesUtils.addErrorMessage("prodRecCommSplitRen_Total", errorUtil.getMessage("invalid_tot_ren_comm"));
			if(getProdRecProdSplit1st_Total().compareTo(new Double("100"))!=0 && getProdRecProdSplit1st_Total() != 0)
				FacesUtils.addErrorMessage("prodRecProdSplit1st_Total", errorUtil.getMessage("invalid_tot_first_yr_prod_comm"));
			if(getProdRecProdSplitRen_Total().compareTo(new Double("100"))!=0 && getProdRecProdSplitRen_Total() != 0)
				FacesUtils.addErrorMessage("prodRecProdSplitRen_Total", errorUtil.getMessage("invalid_tot_ren_prod_comm"));
			//}
				try{
					coverageAddTrx.getCoverageAddTrxTransactionInformation().getCoverageAddTrxTransactionInformationProducerInfo().clear();
					policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo().clear();
					Class delegateClass = Class.forName("com.csc.fsg.life.webapp.pplus.producer.ProducerCorrectionCustomBackingBean");
					for(int i=0;i<10;i++)
					{
						String getAgentId = "getProdRecAgentId"+(i+1);
						String getAgentProfile = "getProdRecAgentProfile"+(i+1);
						String getCommSplit1st = "getProdRecCommSplit1st"+(i+1);
						String getCommSplitRen = "getProdRecCommSplitRen"+(i+1);
						String getProdSplit1st = "getProdRecProdSplit1st"+(i+1);
						String getProdSplitRen = "getProdRecProdSplitRen"+(i+1);
						
						Method getMethodAgentId = delegateClass.getMethod(getAgentId,new Class [] {});
						Method getMethodAgentProfile = delegateClass.getMethod(getAgentProfile,new Class [] {});
						Method getMethodCommSplit1st = delegateClass.getMethod(getCommSplit1st,new Class [] {});
						Method getMethodCommSplitRnl = delegateClass.getMethod(getCommSplitRen,new Class [] {});
						Method getMethodProdSplit1st = delegateClass.getMethod(getProdSplit1st,new Class [] {});
						Method getMethodProdSplitRnl = delegateClass.getMethod(getProdSplitRen,new Class [] {});
			
						boolean agentIdExist = true;
						boolean agentProfileExist = true;
						boolean allSplitsBlankOrZero = true;
						
						if (((String) getMethodAgentId.invoke(this, new Object[] {})).toString() == null
								|| getMethodAgentId.invoke(this, new Object[] {}).toString().trim().equals(""))
							agentIdExist = false;
						if (((String) getMethodAgentProfile.invoke(this, new Object[] {})).toString() == null
								|| getMethodAgentProfile.invoke(this, new Object[] {}).toString().trim().equals(""))
							agentProfileExist = false;
						
						Double value = Double.parseDouble(getMethodCommSplit1st.invoke(this, new Object[] {}).toString());
						if (value.compareTo(Double.valueOf("0")) != 0)
							allSplitsBlankOrZero = false;
						
						value = Double.parseDouble(getMethodCommSplitRnl.invoke(this, new Object[] {}).toString());
						if (value.compareTo(Double.valueOf("0")) != 0)
							allSplitsBlankOrZero = false;
						
						value = Double.parseDouble(getMethodProdSplit1st.invoke(this, new Object[] {}).toString());
						if (value.compareTo(Double.valueOf("0")) != 0)
							allSplitsBlankOrZero = false;
						
						value = Double.parseDouble(getMethodProdSplitRnl.invoke(this, new Object[] {}).toString());
						if (value.compareTo(Double.valueOf("0")) != 0)
							allSplitsBlankOrZero = false;
						
						if (agentIdExist && !agentProfileExist) {
							if(((String)getMethodAgentProfile.invoke(this, new Object[] {})).toString()==null || ((String)getMethodAgentProfile.invoke(this, new Object[] {})).toString().trim().equalsIgnoreCase(""))
								FacesUtils.addErrorMessage("ProdRecAgentProfile"+i, errorUtil.getMessage("no_prof")+" "+(i+1));
						}
						else if (!agentIdExist && agentProfileExist) {
							if(((String)getMethodAgentId.invoke(this, new Object[] {})).toString()==null || ((String)getMethodAgentId.invoke(this, new Object[] {})).toString().trim().equalsIgnoreCase(""))
								FacesUtils.addErrorMessage("ProdRecAgentId"+i, errorUtil.getMessage("no_prod")+" "+(i+1));
						}
						else if (!agentIdExist && !agentProfileExist && !allSplitsBlankOrZero) {
							if(((String)getMethodAgentId.invoke(this, new Object[] {})).toString()==null || ((String)getMethodAgentId.invoke(this, new Object[] {})).toString().trim().equalsIgnoreCase(""))
								FacesUtils.addErrorMessage("ProdRecAgentId"+i, errorUtil.getMessage("no_prod")+" "+(i+1));
							if(((String)getMethodAgentProfile.invoke(this, new Object[] {})).toString()==null || ((String)getMethodAgentProfile.invoke(this, new Object[] {})).toString().trim().equalsIgnoreCase(""))
								FacesUtils.addErrorMessage("ProdRecAgentProfile"+i, errorUtil.getMessage("no_prof")+" "+(i+1));
						}
						else if (agentIdExist && agentProfileExist) {
							if(trxCode.equalsIgnoreCase("gs") || trxCode.equalsIgnoreCase("Ngs") ||	trxCode.equalsIgnoreCase("gr"))
							{
								CoverageAddTrxTransactionInformationProducerInfo producerInfo = (CoverageAddTrxTransactionInformationProducerInfo)getBean("coverageAddTrxTransactionInformationProducerInfo") ;
								producerInfo.setLevel1AgentId(DAOUtils.getJustifiedString((String)getMethodAgentId.invoke(this, new Object[] {}),10));
								producerInfo.setLevel1AgentProfile((String)getMethodAgentProfile.invoke(this, new Object[] {}));
								producerInfo.setCommissionPercent1st(Double.parseDouble(getMethodCommSplit1st.invoke(this, new Object[] {}).toString()));
								producerInfo.setCommissionPercentRnl(Double.parseDouble(getMethodCommSplitRnl.invoke(this, new Object[] {}).toString()));
								producerInfo.setProductionPercent1st(Double.parseDouble(getMethodProdSplit1st.invoke(this, new Object[] {}).toString()));
								producerInfo.setProductionPercentRnl(Double.parseDouble(getMethodProdSplitRnl.invoke(this, new Object[] {}).toString()));
								coverageAddTrx.getCoverageAddTrxTransactionInformation().getCoverageAddTrxTransactionInformationProducerInfo().add(producerInfo);
							}
							if(trxCode.equalsIgnoreCase("Ea") ||trxCode.equalsIgnoreCase("Nea") || trxCode.equalsIgnoreCase("Er"))
							{//new PolicyAddTrxTransactionInformationProducerInfoCopyObject();
								PolicyAddTrxTransactionInformationProducerInfo producerInfo = (PolicyAddTrxTransactionInformationProducerInfo)getBean("policyAddTrxTransactionInformationProducerInfo");
								producerInfo.setLevel1AgentId(DAOUtils.getJustifiedString((String)getMethodAgentId.invoke(this, new Object[] {}),10));
								producerInfo.setLevel1AgentProfile((String)getMethodAgentProfile.invoke(this, new Object[] {}));
								producerInfo.setCommissionPercent1st(Double.parseDouble(getMethodCommSplit1st.invoke(this, new Object[] {}).toString()));
								producerInfo.setCommissionPercentRnl(Double.parseDouble(getMethodCommSplitRnl.invoke(this, new Object[] {}).toString()));
								producerInfo.setProductionPercent1st(Double.parseDouble(getMethodProdSplit1st.invoke(this, new Object[] {}).toString()));
								producerInfo.setProductionPercentRnl(Double.parseDouble(getMethodProdSplitRnl.invoke(this, new Object[] {}).toString()));
								policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo().add(producerInfo);
							}
						}
				  }
				}catch (Exception e) {
					e.printStackTrace();
					String message = "Error ocurred while processing: " + e.getMessage();
					FacesUtils.addInfoMessage(message);
				}
			}
	}
	
	/**
	 * Validate the agentsId as well as check for redundancy in the grid
	 */
	private void validateAgents() throws BusinessException
	{
		ServiceParam param = buildServiceParam();
		List<String> iDs = new ArrayList<String>();
		List<String> profile = new ArrayList<String>();
		iDs.add(getProdRecAgentId1());
		profile.add(getProdRecAgentId1()+"-"+getProdRecAgentProfile1());
		
		String producerId;
		
		producerId = getProdRecAgentId2().trim()+"-"+getProdRecAgentProfile2().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId2",errorUtil.getMessage("prod_prof_same"));
			}		
			else
			{
				iDs.add(getProdRecAgentId2());
				profile.add(producerId);
			}
		}
		
		producerId = getProdRecAgentId3().trim()+"-"+getProdRecAgentProfile3().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId3",errorUtil.getMessage("prod_prof_same"));
			}
			else
			{
				iDs.add(getProdRecAgentId3());
				profile.add(producerId);
			}
		}
		
		producerId = getProdRecAgentId4().trim()+"-"+getProdRecAgentProfile4().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId4",errorUtil.getMessage("prod_prof_same"));
			}
			else
			{
				iDs.add(getProdRecAgentId4());
				profile.add(producerId);
			}
		}

		producerId = getProdRecAgentId5().trim()+"-"+getProdRecAgentProfile5().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId5",errorUtil.getMessage("prod_prof_same"));
			}
			else
			{
				iDs.add(getProdRecAgentId5());
				profile.add(producerId);
			}
		}

		producerId = getProdRecAgentId6().trim()+"-"+getProdRecAgentProfile6().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId6",errorUtil.getMessage("prod_prof_same"));
			}
			else
			{
				iDs.add(getProdRecAgentId6());
				profile.add(producerId);
			}
		}

		producerId = getProdRecAgentId7().trim()+"-"+getProdRecAgentProfile7().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId7",errorUtil.getMessage("prod_prof_same"));
			}
			else
			{
				iDs.add(getProdRecAgentId7());
				profile.add(producerId);
			}
		}

		producerId = getProdRecAgentId8().trim()+"-"+getProdRecAgentProfile8().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId8",errorUtil.getMessage("prod_prof_same"));
			}
			else
			{
				iDs.add(getProdRecAgentId8());
				profile.add(producerId);
			}
		}
		
		producerId = getProdRecAgentId9().trim()+"-"+getProdRecAgentProfile9().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId9",errorUtil.getMessage("prod_prof_same"));
			}
			else
			{
				iDs.add(getProdRecAgentId9());
				profile.add(producerId);
			}
		}

		producerId = getProdRecAgentId10().trim()+"-"+getProdRecAgentProfile10().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId10",errorUtil.getMessage("prod_prof_same"));
			}
			else
			{
				iDs.add(getProdRecAgentId10());
				profile.add(producerId);
			}
		}
		for(int i=0; i<iDs.size();i++)
		{
			Producer request = (Producer)getBean("producer");
			if(trxCode.equalsIgnoreCase("gs") || trxCode.equalsIgnoreCase("Ngs") ||	trxCode.equalsIgnoreCase("gr"))
			{
				request.setCompanyCode(coverageAddTrx.getCompanyCode());
				request.setProducerId(DAOUtils.getJustifiedString(iDs.get(i).trim(),10));
			}
			if(trxCode.equalsIgnoreCase("Ea") ||trxCode.equalsIgnoreCase("Nea") || trxCode.equalsIgnoreCase("Er"))
			{
				request.setCompanyCode(policyAddTrx.getCompanyCode());
				request.setProducerId(DAOUtils.getJustifiedString(iDs.get(i).trim(),10));
			}
			try
			{
				Producer producer = ((ProducerCorrectionService)getService("producerCorrectionService")).findProducer(param, request);
				if(producer!=null)
				{
					String agentStatus =  producer.getAgentStatus();
					if(agentStatus.equalsIgnoreCase("T")||agentStatus.equalsIgnoreCase("I")){
						FacesUtils.addErrorMessage(iDs.get(i)+" "+ errorUtil.getMessage("non_existing_agt_id"));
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
			}
		}
	}
	
	/**
	 * Validations before submitting
	 */
	private boolean validate()
	{
		if(policyAddTrx.getPolicyAddTrxTransactionInformation().getApplicationSignedDate() == null || policyAddTrx.getPolicyAddTrxTransactionInformation().getApplicationSignedDate().toString().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("policyAddTrxtPolicyAddTrxTransactionInformationApplicationSignedDate", errorUtil.getMessage("invalid_dte"));
		
		try
		{
			validateGrid();
			validateAgents();
			
			int numOfProdRecord = 0;
			if(trxCode.equalsIgnoreCase("gs") || trxCode.equalsIgnoreCase("Ngs") ||	trxCode.equalsIgnoreCase("gr"))
			{
				numOfProdRecord = coverageAddTrx.getCoverageAddTrxTransactionInformation().getCoverageAddTrxTransactionInformationProducerInfo().size();
			}
			if(trxCode.equalsIgnoreCase("Ea") ||trxCode.equalsIgnoreCase("Nea") || trxCode.equalsIgnoreCase("Er"))
			{
				numOfProdRecord = policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo().size();
			}
			if(	(policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent()==null 
					|| (policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent().equalsIgnoreCase(""))) 
					&&	(numOfProdRecord==0) )
			{
				if (policyAddTrx.getPolicyAddTrxTransactionInformation().getTeamId().equalsIgnoreCase(""))
					FacesUtils.addErrorMessage("policyAddTrxPolicyAddTrxTransactionInformationSigningAgent",
							errorUtil.getMessage("agt_plan_reqd"));
			}
			if(	!(policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId().equalsIgnoreCase("")) && (policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent().equalsIgnoreCase("")))
			{
				FacesUtils.addErrorMessage("policyAddTrxPolicyAddTrxTransactionInformationPlanId" , errorUtil.getMessage("no_sign_agt"));
			}
			if(policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent()!=null )
			{
				if(!(policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent().equalsIgnoreCase("")))
				{
					if(policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId()== null || policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId().equalsIgnoreCase(""))
					{
						FacesUtils.addErrorMessage("policyAddTrxPolicyAddTrxTransactionInformationPlanId" , errorUtil.getMessage("no_plan"));
					}
					if(policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo().size()>0)
					{
						FacesUtils.addErrorMessage("policyAddTrxPolicyAddTrxTransactionInformationSigningAgent",errorUtil.getMessage("invalid_sign_agt"));
					}
					else if(policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId()!= null ) 
					{
						if(!(policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId().equalsIgnoreCase("")))
						{

							ServiceParam param = buildServiceParam();
							Producer request = (Producer)getBean("producer");
							request.setCompanyCode(getUserContext().getCompanyCode());
							request.setProducerId(DAOUtils.getJustifiedString(policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent().trim(),10));
							try
							{
								Producer producer = ((ProducerCorrectionService)getService("producerCorrectionService")).findProducer(param, request);
								if(producer==null)
								{
									FacesUtils.addErrorMessage("policyAddTrxPolicyAddTrxTransactionInformationSigningAgent",errorUtil.getMessage("CC58"));
								}
							} catch (DataAccessException e) {
		                        if (e.getCause() instanceof SQLException) {
		                            String sqlState = ((SQLException) e.getCause()).getSQLState();
		                            FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		                         } else {
		                            e.printStackTrace();
		                            FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
		                         }
							}
						}
					}
				}
			}	
			
			if(FacesUtils.hasErrorMessages())
				return false;
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return false;
		}
		
		return true;
	}
	
	/**
	 * Invoke the business service to perform the update.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	public String updatePolicyAdd() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			if (validationErrorsProcessAction != null && validationErrorsProcessAction.equalsIgnoreCase(CONTINUE_SUBMIT)) {
 				policyAddTrx.setProcessInd("Y");
 			} else {
 				policyAddTrx.setProcessInd("N");
 			}
 			policyAddTrx.setActionInd("R");
 			if (getErrorEventTrxObject() != null) {
 				policyAddTrx.setRecordType("R");
			} else if (getPendingEventTrxObject() != null) {
				policyAddTrx.setRecordType("D");
			}
 			
 			ProducerCorrectionService service = (ProducerCorrectionService)getService("producerCorrectionService");
 			validationWarningErrorRecords = (ValidationWarningErrorRecords) service.updatePolicyAddTransaction(param, policyAddTrx);
 			
 			if (validationWarningErrorRecords == null
					|| validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea() == null
					|| validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea().size() == 0) {
 				
 				// transaction processed successfully
 				setSuccessful(true);
 				setFieldChangeInd(false);
 			} else if (validationWarningErrorRecords != null
					&& validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea() != null
					&& validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea().size() > 0) {
				
				getValidationWarningErrorRecordsErrorDataAreaTableComponent().setFirst(0);
				validationErrorsSelectedAction = "CONT"; // Set Default Action
				isValidationErrorsWarningMessageDialogVisible = true;
				return "failure";
			}
	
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
 		
		return "success";
	}

	/**
	 * Invoke the business service to perform the delete.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String deletePolicyAdd() {
		
		// delegate to business service for delete processing
 		try {
 			ServiceParam param = buildServiceParam();
 			if (getErrorEventTrxObject() != null) {
 				policyAddTrx.setRecordType("R");
			} else if (getPendingEventTrxObject() != null) {
				policyAddTrx.setRecordType("D");
			}
 			policyAddTrx.setActionInd("D");
 			ProducerCorrectionService service = (ProducerCorrectionService)getService("producerCorrectionService");
			service.deletePolicyAddTransaction(param, policyAddTrx);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			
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
 		
		return "success";
	}
	
	/**
	 * Invoke the business service to perform the update.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	public String updateCoverageAdd() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
 			coverageAddTrx.setActionInd("R");
 			if (getErrorEventTrxObject() != null) {
 				coverageAddTrx.setRecordType("R");
			} else if (getPendingEventTrxObject() != null) {
				coverageAddTrx.setRecordType("D");
			}
 			ProducerCorrectionService service = (ProducerCorrectionService)getService("producerCorrectionService");
 			service.updateCoverageAddTransaction(param, coverageAddTrx);
 			// transaction processed successfully
 			setSuccessful(true);
 			setFieldChangeInd(false);
	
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
 		
		return "success";
	}

	/**
	 * Invoke the business service to perform the delete.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String deleteCoverageAdd() {
		
		// delegate to business service for delete processing
 		try {
 			ServiceParam param = buildServiceParam();
 			if (getErrorEventTrxObject() != null) {
 				policyAddTrx.setRecordType("R");
			} else if (getPendingEventTrxObject() != null) {
				policyAddTrx.setRecordType("D");
			}
 			coverageAddTrx.setActionInd("D");
 			ProducerCorrectionService service = (ProducerCorrectionService)getService("producerCorrectionService");
			service.deleteCoverageAddTransaction(param, coverageAddTrx);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			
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
 		
		return "success";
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
		} else if (isValidationWarningErrorRecordsDialogVisible) {
			isValidationWarningErrorRecordsDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			
			if (validationErrorsProcessAction.equals(DISPLAY_ERRORS_AND_SUBMIT))
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			else 
				validationErrorsProcessAction = null;
			
		}
		return "success";
	}

	public String cancelModalDialog() {
		if (isValidationErrorsWarningMessageDialogVisible) {
			isValidationErrorsWarningMessageDialogVisible = false;
		} else if (isValidationWarningErrorRecordsDialogVisible) {
			isValidationWarningErrorRecordsDialogVisible = false;
			if (validationErrorsProcessAction.equals(DISPLAY_ERRORS_AND_SUBMIT))
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			else 
				validationErrorsProcessAction = null;
		}
		return "success";
	}

	/**
	 * Method called to process the Submit button click event
	 * @throws BusinessObjectException 
	 */
	public String processSubmit() throws BusinessObjectException {
		String result = "";

		if (getAdvanceIndicator())
			policyAddTrx.getPolicyAddTrxTransactionInformation().setAdvanceIndicator("Y");
		else
			policyAddTrx.getPolicyAddTrxTransactionInformation().setAdvanceIndicator("N");

		if (getSpecialCaseIndicator())
			policyAddTrx.getPolicyAddTrxTransactionInformation().setSpecialCaseIndicator("Y");
		else
			policyAddTrx.getPolicyAddTrxTransactionInformation().setSpecialCaseIndicator("N");
		
		boolean isValidate = false;
		try
		{
			if (validationErrorsProcessAction == null || validationErrorsProcessAction.equals("")) {
				isValidate = validate();
				
				if(!isValidate)
					return "failure";
			}
			
			if (isValidate || (validationErrorsProcessAction != null
					&& validationErrorsProcessAction.equalsIgnoreCase(CONTINUE_SUBMIT))) {
				
				if(trxCode.equalsIgnoreCase("gs") || trxCode.equalsIgnoreCase("Ngs") ||	trxCode.equalsIgnoreCase("gr"))
				{
					if(policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent() != null)
						coverageAddTrx.getCoverageAddTrxTransactionInformation().setSigningAgent(policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent());
					if(policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId() != null)
						coverageAddTrx.getCoverageAddTrxTransactionInformation().setPlanId(policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId());
					if(policyAddTrx.getPolicyAddTrxTransactionInformation().getApplicationSignedDate() != null)
						coverageAddTrx.getCoverageAddTrxTransactionInformation().setApplicationSignedDate(policyAddTrx.getPolicyAddTrxTransactionInformation().getApplicationSignedDate());
					coverageAddTrx.getCoverageAddTrxTransactionInformation().setTeamId(DAOUtils.getJustifiedString(policyAddTrx.getPolicyAddTrxTransactionInformation().getTeamId().trim(), 10));
					CoverageAddTrxTransactionInformationProducerInfo producerInfo = (CoverageAddTrxTransactionInformationProducerInfo)getBean("coverageAddTrxTransactionInformationProducerInfo") ;
					producerInfo.setLevel1AgentId("");
					producerInfo.setLevel1AgentProfile("");
					producerInfo.setCommissionPercent1st(0.0);
					producerInfo.setCommissionPercentRnl(0.0);
					producerInfo.setProductionPercent1st(0.0);
					producerInfo.setProductionPercentRnl(0.0);
					if(coverageAddTrx.getCoverageAddTrxTransactionInformation().getCoverageAddTrxTransactionInformationProducerInfo().size()==0)
					{
						for(int i=0;i<10;i++)
							coverageAddTrx.getCoverageAddTrxTransactionInformation().getCoverageAddTrxTransactionInformationProducerInfo().add(producerInfo);
					}
					result=updateCoverageAdd();
				}
				if(trxCode.equalsIgnoreCase("Ea") ||trxCode.equalsIgnoreCase("Nea") || trxCode.equalsIgnoreCase("Er"))
				{
					policyAddTrx.getPolicyAddTrxTransactionInformation().setSigningAgent(DAOUtils.getJustifiedString(policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent(), 10));
					policyAddTrx.getPolicyAddTrxTransactionInformation().setTeamId(DAOUtils.getJustifiedString(policyAddTrx.getPolicyAddTrxTransactionInformation().getTeamId().trim(), 10));
					PolicyAddTrxTransactionInformationProducerInfo producerInfo = (PolicyAddTrxTransactionInformationProducerInfo)getBean("policyAddTrxTransactionInformationProducerInfo");
					producerInfo.setLevel1AgentId("");
					producerInfo.setLevel1AgentProfile("");
					producerInfo.setCommissionPercent1st(0.0);
					producerInfo.setCommissionPercentRnl(0.0);
					producerInfo.setProductionPercent1st(0.0);
					producerInfo.setProductionPercentRnl(0.0);
					if(policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo().size()==0)
					{
						for(int i=0;i<10;i++)
							policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo().add(producerInfo);
					}
					//policyAddTrx.getPolicyAddTrxTransactionInformation().setApplicationSignedDate(policyAddTrx.getPolicyAddTrxTransactionInformation().getApplicationSignedDate());
					result=updatePolicyAdd();
				}
			}
			
		}catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return "failure";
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
		if(result.equalsIgnoreCase("failure"))
			return "PRODUCER_CORRECTION";
		else
		{
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			((PPlusUserContext)getUserContext()).clearContext();
			((PPlusUserContext)getUserContext()).setMode(PPlusUserContext.MODE_GENERAL);
			return eventPE;
		}
			
	}
	
	/**
	 * Method called to process the Delete button click event
	 */
	public String processDelete() 
	{
		if(trxCode.equalsIgnoreCase("gs") || trxCode.equalsIgnoreCase("Ngs") ||	trxCode.equalsIgnoreCase("gr"))
		{
			deleteCoverageAdd();
		}
		if(trxCode.equalsIgnoreCase("Ea") ||trxCode.equalsIgnoreCase("Nea") || trxCode.equalsIgnoreCase("Er"))
		{
			deletePolicyAdd();
		}
//		((PPlusUserContext)getUserContext()).clearContext();
//		((PPlusUserContext)getUserContext()).setMode(PPlusUserContext.MODE_GENERAL);
		return "PRODUCER_CORRECTION";
	}
	
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		setInitialized(false);
//		FacesUtils.resetManagedBean("ProducerCorrectionBackingBean");
//		((PPlusUserContext)getUserContext()).clearContext();
//		((PPlusUserContext)getUserContext()).setMode(PPlusUserContext.MODE_GENERAL);
		return "PRODUCER_CORRECTION";
	}

	@Override
	public String generateExcelFileToExportValidationWarningErrorRecordsErrorDataAreaData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("ValidationWarningError");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Warning/Error Data.xlsx");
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
