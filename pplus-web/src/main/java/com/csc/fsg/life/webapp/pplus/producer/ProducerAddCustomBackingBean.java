package com.csc.fsg.life.webapp.pplus.producer;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.springframework.dao.DataAccessException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AgtecmModel;
import com.csc.fsg.life.pplus.arch.bo.BgcheckModel;
import com.csc.fsg.life.pplus.arch.bo.Contracts;
import com.csc.fsg.life.pplus.arch.bo.DebtManagementGroupModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprAprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.NiprModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.ProducerImpl;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.office.bo.AgencyCB;
import com.csc.fsg.life.pplus.office.bo.CompanyRules;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionFlexCompData;
import com.csc.fsg.life.pplus.policy.copyobject.AgentCommissionCopyObject;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplatesAcrData;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplatesAcrDataFlexCompData;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAgentPlan;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAllocationArea;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;
import com.csc.fsg.life.pplus.producer.bo.MasterRecordChange;
import com.csc.fsg.life.pplus.producer.bo.ProducerOnBoardingRecord;
import com.csc.fsg.life.pplus.producer.copyobject.AgentCommissionTemplatesAcrDataCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgentPersonalCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgentTemplateCopyObject;
import com.csc.fsg.life.pplus.template.bo.ContractsTemplateContracts;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications : PP1402-53, PP1402-54, PP1402-62, PP1402-72, PP1402-77, ENH1247, PPLUS-608, ENH1257, PPLUS-816, */
/* 				   ENH1259, PPLUS-1038, ENH1243, PPLUS-1334, PPLUS-1342, PPLUS-1540, T0202, T0199, ENH1267, ENH1275,
 * 				   PPLUS-3856, PPLUS-3859, PPLUS-3861, PPLUS-3871, PPLUS-3872, PPLUS-3873, PPLUS-3867, PPLUS-3870, PPLUS-3878, PPLUS-3975, ENH1148
 * 				   ENH1319, PPLUSDEV-13088, ENH1372, ENH1382, ENH1416,ENH1454, ENH1462 , ENH1447, ENH1445*/

/**
 * Basic backing bean for the ProducerAdd event.
 */
public class ProducerAddCustomBackingBean extends ProducerAddBackingBean implements Cloneable {
	
		List<AgentCommissionTemplatesAcrData> agreementsList = new ArrayList<AgentCommissionTemplatesAcrData>();
		List<ContractsTemplateContracts> contractsList = new ArrayList<ContractsTemplateContracts>();
		protected List bgcheckModel = new ArrayList();
		BgcheckModel bgcheck;
		protected AgentPersonalAllocationArea agentPersonalAllocationArea;
		List<AgentPersonalAllocationArea> originalEFTAllocationList=new ArrayList<AgentPersonalAllocationArea>();
		List<AgentPersonalAllocationArea> updatedEFTAllocationList = new ArrayList<AgentPersonalAllocationArea>();
		protected boolean isEFTAllocationListUpdated = false;
		protected boolean debtMgmtGroupExist = false;

		private static final String CONTINUE_SUBMIT = "CS";
		private static final String SHOW_EFT_ALLOC_CONFIRMATION = "EC";
		private static final String SHOW_DEBT_MGMT_CONFIRMATION = "DC";
		private static final String SHOW_EFT_ALLOC_AND_DEBT_MGMT_CONFIRMATION = "EDC";
		
		private FacesErrorUtil errorUtil = null;
		
		//MasterRecordChange masterRecord = null;
		/**
		 * Default constructor.
		 */
		public ProducerAddCustomBackingBean()
		{
			errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerAddCustom");
		}
		
		private QuickTabBackingBean quickTabBackingBean;
		public QuickTabBackingBean getQuickTabBackingBean() { return quickTabBackingBean; }
		public void setQuickTabBackingBean(QuickTabBackingBean qt) { quickTabBackingBean = qt; }
		
		/**
		 * Lifecycle method used to initialize any beans prior to page load.
		 * 
		 * @throws BusinessException
		 * If there is an exception during initialization.
		 */
		public void init()throws BusinessException
		{
			if (isInitialized()) {
				if (agentPersonal != null && getFieldChangeInd() == false) {
					if(agentPersonal.getAgentPersonalPayInformation().size()>0)
						setFieldChangeInd(true);
					else
						setFieldChangeInd(false);
				}
				return ;
			}
			
			super.init();
			if(!contractsList.isEmpty())
				setHasContracts(true);
			else
				setHasContracts(false);
			
			initializeAgentPersonal();
		}
		
		private void initializeAgentPersonal() throws CopyObjectException,
				BusinessObjectException {
			masterInd = "NONE" ;
			String fullTaxId = "" ;
			PPlusUserContext context = (PPlusUserContext)getUserContext();
			Producer producer = context.getCurrentProducer();
			MasterRecordChange masterRecord = null;
			try {
				InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
				ServiceParam param = buildServiceParam();
				agentPersonal = (AgentPersonal)getBean("agentPersonal");
				agentPersonal.init(getUserContext());
				
				agentPersonalAgentPlan = (AgentPersonalAgentPlan)getBean("agentPersonalAgentPlan");
				agentPersonalAgentPlan.init(getUserContext());
				
				if (getTemplateId() != null && getTemplateId().trim().length() > 0) {
					attachTemplate();
					
					if(agentPersonal.getNetCommissionInd().equalsIgnoreCase("Y"))
						setNetCommissionInd(true);
					else
						setNetCommissionInd(false);
					
					if(agentPersonal.getEmployeeInd().equalsIgnoreCase("Y"))
						setEmployeeInd(true);
					else
						setEmployeeInd(false);
					
					if(agentPersonal.getDoNotMail().equalsIgnoreCase("Y"))
						setDoNotMail(true);
					else
						setDoNotMail(false);
					
					
					if(agentPersonal.getSsnVerifyInd().equalsIgnoreCase("Y"))
						setSsnVerifyInd(true);
					else
						setSsnVerifyInd(false);
					
					if(agentPersonal.getPodExclusion().equalsIgnoreCase("Y"))
						setPodExclusion(true);
					else
						setPodExclusion(false);
					
					/*Pay Information data*/
					AgentPersonalPayInformation payInformation = (AgentPersonalPayInformation)getBean("agentPersonalPayInformation");
					payInformation = agentPersonal.getAgentPersonalPayInformation().get(0);
					setPaymentMethod(payInformation.getPaymentMethod());
					if(getPaymentMethod().equalsIgnoreCase("E"))
						setIsPaymentMethodEFT(true);
					else
						setIsPaymentMethodEFT(false);
					setStatementMethod(payInformation.getStatementMethod());
					setFrequencyCode(payInformation.getFrequencyCode());
				}

				agentPersonal.setAgentStatus("A");
		    	agentPersonal.setPayeeInd("N");
		    	agentPersonal.setPayAddrCode("1");
		    	agentPersonal.setTemplateInd("N");

				fullTaxId = producer.getTaxId().trim();
				savedTaxId = producer.getTaxId().trim();
				agentPersonal.setAgentId(DAOUtils.getJustifiedString(producer.getProducerId(), 10));
				agentPersonal.setCompanyCode(producer.getCompanyCode());
				//agentPersonal.setAgentType("C");
				agentPersonal.setMasterAgentId(DAOUtils.getJustifiedString(fullTaxId.trim(), 10));
				
				inquiryRequest.setMasterAgentId(DAOUtils.getJustifiedString(fullTaxId, 10));
				inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
				
				masterRecord = (MasterRecordChange)getProducerAddService().inquireMasterAgentByTaxId(param, inquiryRequest);
				
			} catch (BusinessException e) {
				String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
		 		if(errorCode == null || !errorCode.equalsIgnoreCase("C075"))
		 			FacesUtils.addErrorMessages(e);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			if(masterRecord != null) {
				agentPersonal.setMasterAgentId(DAOUtils.getJustifiedString(masterRecord.getMasterAgentId().trim(), 10));
				agentPersonal.setSexCode(masterRecord.getSexCode());
				agentPersonal.setMprPayNameCode(masterRecord.getPayNameCode());
				agentPersonal.setNationalProdNo(masterRecord.getNationalProdNo());
				agentPersonal.setBirthDate(masterRecord.getBirthDate());
				agentPersonal.setUserArea1(masterRecord.getUserArea1());
				agentPersonal.setOverCtrNumber(masterRecord.getOverCtrNumber());
				agentPersonal.setMprPodEligibility(masterRecord.getMprPodEligibility());
				agentPersonal.setDebtMgmtGroupNum(0L);

				if (masterRecord.getSexCode().equalsIgnoreCase("E")) {
					agentPersonal.setCorpTaxNumber(masterRecord.getCorptaxnum());
					agentPersonal.setCorporateName(masterRecord.getCorporateName());
					masterInd = "CORPORATE" ;
				} else {
					if("N".equalsIgnoreCase(agentPersonal.getMprPayNameCode())){
						agentPersonal.setCorporateName(masterRecord.getCorporateName());
					}
					agentPersonal.setTaxNumber(masterRecord.getTaxNumber());
					agentPersonal.setLastName(masterRecord.getLastName());
					agentPersonal.setFirstName(masterRecord.getFirstName());
					agentPersonal.setMiddleName(masterRecord.getMiddleName());
					agentPersonal.setNamePrefix(masterRecord.getNamePrefix());
					agentPersonal.setNameSuffix(masterRecord.getNameSuffix());
					agentPersonal.setMprNickName(masterRecord.getNickName());
					agentPersonal.setMprSpouseName(masterRecord.getSpouseName());
					
					
					masterInd = "INDIVIDUAL" ;
				}
			} else {
				agentPersonal.setTaxNumber(producer.getTaxId());
				agentPersonal.setDebtMgmtGroupNum(0L);
			}
			if(agentPersonal.getMprPodEligibility().equalsIgnoreCase("Y"))
				setMprPodEligibility(true);
			else
				setMprPodEligibility(false);
			
			}
		
		private boolean checkForEFTPriority()
		{
			Iterator<AgentPersonalAllocationArea> agentPersonalAllocationAreaIter = agentPersonal.getAgentPersonalAllocationArea().iterator();
			while (agentPersonalAllocationAreaIter.hasNext()) {
				AgentPersonalAllocationArea payInformation = agentPersonalAllocationAreaIter.next();
				if (!payInformation.getEftPriorityNumber().equals(10L)) 
				{
					return true;
				}
			}
			return false;
		}
		
		/**
		 * Respond to a click on the <em>Submit</em> button.
		 * 
		 * Invoke the business service to perform the add or update transaction.
		 * 
		 * @return String literal used for JSF navigation.
		 */
		public String processSubmit() {
			List<AgentPersonalPayInformation> payInformationRecords = agentPersonal.getAgentPersonalPayInformation();
			// delegate to business service for add processing
			try {
				InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
				if (submitAction != null && !submitAction.equals(CONTINUE_SUBMIT)) {
					preSubmitHook();
					validate();
					if(FacesUtils.hasErrorMessages())
						return FacesUtils.getCurrentViewId();

					if(payInformationRecords.size() <= 0) {
						FacesUtils.addErrorMessage("paymentInfo" ,errorUtil.getMessage("no_pay_info_attached"));
						return FacesUtils.getCurrentViewId();
					}
					
					boolean showEFTConfirmation = false;
					if (getPaymentMethod().equalsIgnoreCase("C") && checkForEFTPriority()) {
						showEFTConfirmation = true;
					}
					
					boolean showDebtMgmtConfirmation = false;
					if (!agentPersonal.getHoldCode().trim().equals("") && !agentPersonal.getHoldCode().equals("N")
							&& agentPersonal.getDebtMgmtGroupNum() != 0) {
						showDebtMgmtConfirmation = true;
					}
					
					if (showEFTConfirmation && showDebtMgmtConfirmation) {
						submitAction = SHOW_EFT_ALLOC_AND_DEBT_MGMT_CONFIRMATION;
						return FacesUtils.getCurrentViewId();
					} else if (showEFTConfirmation && !showDebtMgmtConfirmation) {
						submitAction = SHOW_EFT_ALLOC_CONFIRMATION;
						return FacesUtils.getCurrentViewId();
					} else if (!showEFTConfirmation && showDebtMgmtConfirmation) {
						submitAction = SHOW_DEBT_MGMT_CONFIRMATION;
						return FacesUtils.getCurrentViewId();
					}
				}
				
				if (submitAction != null && submitAction.equals(CONTINUE_SUBMIT)) {
					if (!agentPersonal.getHoldCode().trim().equals("") && !agentPersonal.getHoldCode().equals("N")
							&& agentPersonal.getDebtMgmtGroupNum() != 0) {
						agentPersonal.setDebtMgmtGroupNum(0L);
						agentPersonal.setDebtMgmtGroupInd("Y");
					}
				}
				submitAction = "";
				ServiceParam param = buildServiceParam();
				inquiryRequest.setCompanyCode(agentPersonal.getCompanyCode());
				inquiryRequest.setAgencyId(DAOUtils.getJustifiedString(agentPersonal.getAgencyNumber().trim(),6));
				
				try {
					AgencyCB officeBO = (AgencyCB) getProducerAddService().inquireOffice(param, inquiryRequest);
				}
				catch(BusinessException be)
				{
					String messKey = be.getMessages().get(0).getCode().substring(0, 4);
					if (messKey == null || !messKey.equalsIgnoreCase("C309"))
						FacesUtils.addErrorMessages(be);
					
					if(messKey != null && messKey.equalsIgnoreCase("C309")){
						FacesUtils.addErrorMessage("agentPersonalAgencyNumber" , errorUtil.getMessage("non_existing_ofc_id"));
						return FacesUtils.getCurrentViewId();
					}
				}
				
				getProducerAddService().add(param, agentPersonal);
		 		
		 		if (!contractsList.isEmpty()) {
					if(agentPersonal.getEffectiveDate().after(new Date(System.currentTimeMillis())))
						FacesUtils.addErrorMessage(errorUtil.getMessage("contracts_add_error"));
					else if (getTemplateId() != null && getTemplateId().trim().length() > 0) {
						try {
							addTemplateContracts(param);
						}
						catch(BusinessException be)
						{
							FacesUtils.addErrorMessage(errorUtil.getMessage("contracts_add_frm_temp_error") + be);
							return FacesUtils.getCurrentViewId();
						}
						try {
							addTemplateAgreements(param);
						}
						catch(BusinessException be)
						{
							String messKey = be.getMessages().get(0).getCode().substring(0, 4);
							if (messKey == null)
								FacesUtils.addErrorMessages(be);
							else if(messKey.equalsIgnoreCase("C852"))
								FacesUtils.addErrorMessage(errorUtil.getMessage("agreements_add_without_flex_error"));
							else
								FacesUtils.addErrorMessage(errorUtil.getMessage("agreements_add_error") + be.getMessage());
							return FacesUtils.getCurrentViewId();
						}
					}
		 		}
		 		
		 		if(!bgcheckModel.isEmpty()){
		 			addOnBoardingTemplate();
		 		}
		
				setUpMaintenanceContext();
				// transaction processed successfully
				setFieldChangeInd(false);
				setEftOperation("");
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		 	} catch (BusinessException e) {
		 		FacesUtils.addErrorMessages(e);
		        saveMessages();
		 		return FacesUtils.getCurrentViewId();
			} catch (Exception e) {
				e.printStackTrace();
		 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
		        saveMessages();
				return FacesUtils.getCurrentViewId();
			}
			// Navigate to Producer Summary.
			return "PRODUCER";
		} 
		
		private void addTemplateContracts(ServiceParam param) throws Exception {
			if (!contractsList.isEmpty())
				buildContracts(param);
		}

		private void addTemplateAgreements(ServiceParam param) throws Exception {
			if (!agreementsList.isEmpty()) {
				buildAgreements(param);
			}
		}

		private void buildContracts( ServiceParam param) throws Exception {
			
			Iterator<ContractsTemplateContracts> iterator = contractsList.iterator();
			
			while (iterator.hasNext()) {
				ContractsTemplateContracts contractsTemplateContracts = iterator.next();
				Contracts contracts = (Contracts)getBean("contracts");
				contracts.init(getUserContext());

				contracts.setCompanyCode(agentPersonal.getCompanyCode());
				contracts.setAgentId(DAOUtils.getJustifiedString(agentPersonal.getAgentId().trim(),10));
				contracts.setSegmentId(contractsTemplateContracts.getSegmentId());
				contracts.setContractType(contractsTemplateContracts.getContractType());
				contracts.setTerminationDate(contractsTemplateContracts.getTerminationDate());
				contracts.setTemplateId(DAOUtils.getJustifiedString(contractsTemplateContracts.getAgentId().trim(),10));
				contracts.setLastChangeOperator(getUserContext().getUserId());
				contracts.setLastChangeDate(new Date(System.currentTimeMillis()));
				contracts.setEffectiveDate(agentPersonal.getEffectiveDate());
				contracts.setStatusCode(contractsTemplateContracts.getStatusCode());
				contracts.setReplacementContractType(contractsTemplateContracts.getReplacementContractType());
				contracts.setCommissionVestingCode(contractsTemplateContracts.getCommissionVestingCode());
				contracts.setCommissionVestingDuration(contractsTemplateContracts.getCommissionVestingDuration());
				contracts.setAbcQualifier(contractsTemplateContracts.getAbcQualifier());
				contracts.setAbcFactor(contractsTemplateContracts.getAbcFactor());
				contracts.setPreviousContractType(contractsTemplateContracts.getPreviousContractType());
				contracts.setServiceFeeVestingCode(contractsTemplateContracts.getServiceFeeVestingCode());
				contracts.setServiceFeeVestingDuration(contractsTemplateContracts.getServiceFeeVestingDuration());
				contracts.setExpAllowanceVestingCode(contractsTemplateContracts.getExpAllowanceVestingCode());
				contracts.setExpAllowanceVestingDuration(contractsTemplateContracts.getExpAllowanceVestingDuration());
				contracts.setAbcVestingCode(contractsTemplateContracts.getAbcVestingCode());
				contracts.setAbcVestingDuration(contractsTemplateContracts.getAbcVestingDuration());
				contracts.setVestingRule(contractsTemplateContracts.getVestingRule());
				contracts.setDurationCalcRule(contractsTemplateContracts.getDurationCalcRule());
				
				contracts.setNewTermDate(null);
				contracts.setTemplateInd("N");
				getProducerAddService().addContracts(param, contracts);
			}
		}
		
		private void buildAgreements(ServiceParam param ) throws Exception{
		
			Iterator<AgentCommissionTemplatesAcrData> iterator = agreementsList.iterator();		
			while (iterator.hasNext()) {
				AgentCommissionTemplatesAcrDataCopyObject agentCommissionTemplatesAcrData = (AgentCommissionTemplatesAcrDataCopyObject) iterator.next();
				AgentCommission agentCommission = (AgentCommission)getBean("agentCommission");
				agentCommission.init(getUserContext());
				byte[] bytes = new byte[694];
				AgentCommissionCopyObject agentCommissionTemp = (AgentCommissionCopyObject) agentCommission;
				System.arraycopy(agentCommissionTemplatesAcrData.toBytes(), 0, bytes, 0, 53);
				System.arraycopy(agentCommissionTemplatesAcrData.toBytes(), 53, bytes, 54, 640);
				agentCommissionTemp.init(getUserContext(), bytes);
				agentCommission = agentCommissionTemp;
				agentCommission.setCompanyCode(agentPersonal.getCompanyCode());
				agentCommission.setAgentId(DAOUtils.getJustifiedString(agentPersonal.getAgentId().trim(),10));
				agentCommission.setAgentProfile(agentCommissionTemplatesAcrData.getAgentProfile());
				agentCommission.getAgentCommissionAgentCommissionData().setTemplateInd("N");
				agentCommission.getAgentCommissionAgentCommissionData().setTemplateId(DAOUtils.getJustifiedString(agentCommissionTemplatesAcrData.getAgentId().trim(),10));
				agentCommission.getAgentCommissionAgentCommissionData().setEffectiveDate(agentPersonal.getEffectiveDate());
				agentCommission.getAgentCommissionAgentCommissionData().setCompanyCode(agentPersonal.getCompanyCode());
				agentCommission.getAgentCommissionAgentCommissionData().setAgentId(DAOUtils.getJustifiedString(agentPersonal.getAgentId().trim(),10));
				agentCommission.getAgentCommissionAgentCommissionData().setTemplateId(getTemplateId());
				agentCommission.setSuperiorAgentId(DAOUtils.getJustifiedString(agentCommissionTemplatesAcrData.getTemplateSupId().trim(),10));
				agentCommission.setSuperiorAgentProfile(agentCommissionTemplatesAcrData.getTemplateSupPro());
				agentCommission.getAgentCommissionAgentCommissionData().setNetCommEligibilityDate(agentPersonal.getEffectiveDate());
				agentCommission.getAgentCommissionAgentCommissionData().setLastChangeOperator(getUserContext().getUserId());
				agentCommission.getAgentCommissionAgentCommissionData().setLastChangeDate(new Date(System.currentTimeMillis()));
				agentCommission.setLastChangeDate(new Date(System.currentTimeMillis()));
				agentCommission.setLastChangeOperator(getUserContext().getUserId());
				if(agentCommissionTemplatesAcrData.getAgentCommissionTemplatesAcrDataFlexCompData() != null){
					AgentCommissionFlexCompData agentCommissionFlexCompData = null;
					for (int i = 0; i < agentCommissionTemplatesAcrData.getAgentCommissionTemplatesAcrDataFlexCompData().size(); i++) {
						AgentCommissionTemplatesAcrDataFlexCompData flexCompData = agentCommissionTemplatesAcrData.getAgentCommissionTemplatesAcrDataFlexCompData().get(i);
						agentCommissionFlexCompData = (AgentCommissionFlexCompData) getBean("agentCommissionFlexCompData");
						agentCommissionFlexCompData.setFlexCompSchemaId(flexCompData.getFlexCompSchemaId());
						agentCommissionFlexCompData.setFlexCompSchemaIdAlfa(flexCompData.getFlexCompSchemaIdAlfa());
						agentCommissionFlexCompData.setFlexCompSchemaType(flexCompData.getFlexCompSchemaType());
						agentCommissionFlexCompData.setProductGrouping(flexCompData.getProductGrouping());
						agentCommission.getAgentCommissionFlexCompData().add(agentCommissionFlexCompData);
					}
				}
				getProducerAddService().addAgreement(param, agentCommission); 
			}
		}
		
		private void preSubmitHook()
		{
			try{
				if(getNetCommissionInd())
					agentPersonal.setNetCommissionInd("Y");
				else
					agentPersonal.setNetCommissionInd("N");
				
				if(getEmployeeInd())
					agentPersonal.setEmployeeInd("Y");
				else
					agentPersonal.setEmployeeInd("N");
	
				
				if(getSsnVerifyInd())
					agentPersonal.setSsnVerifyInd("Y");
				else
					agentPersonal.setSsnVerifyInd("N");
				if(agentPersonal.getMinCheckOverride() == 0.0)
					agentPersonal.setMinCheckOverrideInd("N");
				else
					agentPersonal.setMinCheckOverrideInd("Y");

				if (getMprPodEligibility()) {
					agentPersonal.setMprPodEligibility("Y");
				} else {
					agentPersonal.setMprPodEligibility("N");
				}
				
				if (getPodExclusion()) {
					agentPersonal.setPodExclusion("Y");
				} else {
					agentPersonal.setPodExclusion("N");
				}
				if(agentPersonal.getMinEftOverride()  == 0.0) {
					agentPersonal.setMinEftOverrideInd("N");
				}
				else
					agentPersonal.setMinEftOverrideInd("Y");
				
				if (getDebtManagementExclusion())
					agentPersonal.setDebtMgmtGroupInd("Y");
				else
					agentPersonal.setDebtMgmtGroupInd("N");
				
				if (agentPersonal.getAgentId() != null
						&& agentPersonal.getAgentId().trim().length() > 0) {
					agentPersonal.setAgentId(DAOUtils.getJustifiedString(
							agentPersonal.getAgentId().trim(), 10));
				} else {
					CompanyRules companyRules = (CompanyRules) getBean("companyRules");
					companyRules.init(getUserContext());
					InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
					inquiryRequest.init(getUserContext());
					inquiryRequest.setCompanyCode(agentPersonal.getCompanyCode());

					companyRules = (CompanyRules) getProducerAddService().inquireNextAvailableAgentId(buildServiceParam(), inquiryRequest);
					String agentId = companyRules.getNextAvailablePid().toString();
					// Auto generated Agent ID should be of 10 digits with leading
					// zeroes in case its not of 10 digits
					agentPersonal.setAgentId(getLeadingZeroFilledString(agentId, 10));

				}
				
				agentPersonal.setAgencyNumber(DAOUtils.getJustifiedString(agentPersonal.getAgencyNumber().trim(), 6));
				/*Pay Information data*/
				AgentPersonalPayInformation payInformation = (AgentPersonalPayInformation)getBean("agentPersonalPayInformation");
				payInformation.init(getUserContext());
				payInformation.setProductType("");
				payInformation.setPaymentMethod(getPaymentMethod());
				payInformation.setStatementMethod(getStatementMethod());
				payInformation.setFrequencyCode(getFrequencyCode());
				agentPersonal.getAgentPersonalPayInformation().clear();
				agentPersonal.getAgentPersonalPayInformation().add(payInformation);
				
				AgentPersonalAllocationArea defaultPayInformation = null;
				Iterator<AgentPersonalAllocationArea> agentPersonalAllocationAreaIter = agentPersonal.getAgentPersonalAllocationArea().iterator();
				boolean defaultExist = false;
				while (agentPersonalAllocationAreaIter.hasNext()) {
					AgentPersonalAllocationArea payInformation1 = agentPersonalAllocationAreaIter.next();
					if (payInformation1.getEftPriorityNumber().equals(10L)) {
						if(getPaymentMethod().equalsIgnoreCase("C"))
						{
							agentPersonalAllocationAreaIter.remove();
						}
						else
						{
							defaultPayInformation = payInformation1;
							defaultExist = true;
						}
						break;
					}
				}
				
				if(getPaymentMethod().equalsIgnoreCase("E")){
				if (!defaultExist) {
					defaultPayInformation = (AgentPersonalAllocationArea)getBean("agentPersonalAllocationArea");
					defaultPayInformation.init(getUserContext());
					defaultPayInformation.setEftPriorityNumber(10L);
					defaultPayInformation.setAllocationType("D");
					defaultPayInformation.setAllocationAmount(0.00);
					agentPersonal.getAgentPersonalAllocationArea().add(defaultPayInformation);
				}
				
				defaultPayInformation.setEftAccountType(getEftIndOrg());
				if (getTransitRoutingNumber() != null && !getTransitRoutingNumber().trim().equals("")) {
					defaultPayInformation.setTransRouteNum(getTransitRoutingNumber());
				} else {
					defaultPayInformation.setTransRouteNum("0");
				}
				defaultPayInformation.setAccountNum(getAccountNumberOrg());
				defaultPayInformation.setEftStatus(getEftstatus());
				}
				
				// Start Added for Comm Options
				long counter = 0;
				for (Iterator<AgentPersonalAgentPlan> iterator = agentPersonal.getAgentPersonalAgentPlan().iterator(); iterator.hasNext();) {
					iterator.next();
					counter++;
				}
				if(counter == 0){
					counter = 99;
				}
				agentPersonal.setAgentPlanRecCtr(counter);
				if (agentPersonal.getSexCode().equalsIgnoreCase("E")){
						agentPersonal.setTaxNumber(null);
				} else{
					agentPersonal.setCorpTaxNumber(null);
				}
				agentPersonal.setEntityId(getEntityId());
				agentPersonal.setAgentIdentifyNum(getAgentIdentifyNum());
				//End Added for Comm Options
				
				if(getDoNotMail())
					agentPersonal.setDoNotMail("Y");
				else
					agentPersonal.setDoNotMail("N");
				
			} catch (BusinessServiceException e){
				if(e.getMessages() != null && e.getMessages().size() > 0){
					String errorMsg = e.getMessages().get(0).getCode() + "-" + e.getMessages().get(0).getMessage() ;
					FacesUtils.addErrorMessage(errorMsg);
				}
				e.printStackTrace();
			}
			catch (Exception e) {
				e.printStackTrace();
				
			}
		}
		
		/**
		   Fills leading zeroes in a string to the specified size.
		**/
		public static String getLeadingZeroFilledString(String str, int size)
		{
			if (str == null)
				return "";
			else {
				StringBuffer justifyString = new StringBuffer();
				int adjustmentLength = size - str.trim().length();
				for (int i=0; i<adjustmentLength; i++)
					justifyString.append('0');
				return justifyString.toString() + str.trim();
			}
		}
		
		private void setUpMaintenanceContext()throws Exception
		{
			Producer producer = new ProducerImpl();
			ServiceParam param = buildServiceParam();
			
			producer.setProducerId(DAOUtils.getJustifiedString(agentPersonal.getAgentId().trim(), 10));
			producer.setCompanyCode(agentPersonal.getCompanyCode());
			
			producer = getProducerAddService().findProducer(param, producer);

			// Deal with null producer.
			if (producer == null)
			{
				FacesUtils.addErrorMessage(errorUtil.getMessage("producer_error"));
				throw new Exception();
			}
			
			// Add producer to user context and set MODE
			((PPlusUserContext)getUserContext()).setCurrentProducer(producer);
			((PPlusUserContext)getUserContext()).setCompanyCode(agentPersonal.getCompanyCode());
			PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
					
			sessionData.initProducer(producer);
			
			// Set active tab as null as quick tabs need to be shown only on demand.
			// If the Producer slider isn't the currently open one, then open it.
			/*String activeTab = quickTabBackingBean.getActiveTab();
			if ((activeTab == null) || (activeTab.trim().length() == 0))
				quickTabBackingBean.setActiveTab("ProducerSlider");*/
			quickTabBackingBean.setActiveTab(null);

		}
		
		public String addCommOptions()throws BusinessObjectException
		{
			setDefaultCommValues();
			
			setCommOptionsDisplayMode("A");
			
			if(agentPersonal.getAgentPersonalAgentPlan().size() == 0)
				agentPersonalAgentPlan = agentPersonal.createAgentPersonalAgentPlan();
			
			return "success";
		}
	    
	    /**
	     * Create a new instance of copy object used to encapsulate Comm.Options Detail information.
	     * 
	     * @return String
	     * 			String constant used for JSF navigation.
	     */
	    public String updateCommOptions()throws BusinessObjectException
		{
			setCommOptionsDisplayMode("U");
			mapCommOptionsFieldsWithSelectedIndexRow();
			
			return "success";
		}
	    
		public String deleteCommOptions() throws BusinessObjectException {
			String rowIndex = parseSelectedTableRowIds(getAgentPersonalAgentPlanSelectedRows());

			if (rowIndex == null || rowIndex.trim().length() == 0) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_record"));
				FacesUtils.getCurrentViewId();
			}
			agentPersonal.getAgentPersonalAgentPlan().remove(new Integer(rowIndex).intValue());
			clearCommOptionDetailFields();
			setFieldChangeInd(true);
			return FacesUtils.getCurrentViewId();
		}
		
		private void setDefaultCommValues() throws BusinessObjectException {
			// Making Sure that no row is selected
			setAgentPersonalAgentPlanSelectedRows("");
			clearCommOptionDetailFields();
		}
		
		/**
		 * Validates form input data
		 */
		private void validate() throws BusinessObjectException {
			//payNameCodeErr = "N";
			boolean check = false;
			if(agentPersonal.getSexCode().trim().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("agentPersonalSexCode", errorUtil.getMessage("no_gender"));
			else if(agentPersonal.getSexCode().equalsIgnoreCase("E")) {
				if(agentPersonal.getMprPayNameCode().equalsIgnoreCase(""))
					FacesUtils.addErrorMessage("agentPersonalMprPayNameCode", errorUtil.getMessage("no_mpr_pay_name_code"));
				else if(!agentPersonal.getMprPayNameCode().equalsIgnoreCase("C"))
					check = true;
				else if(agentPersonal.getCorporateName().trim().length() == 0)
					FacesUtils.addErrorMessage("agentPersonalCorporateName", errorUtil.getMessage("no_corp_name"));
			} else {
				if(agentPersonal.getMprPayNameCode().equalsIgnoreCase(""))
					FacesUtils.addErrorMessage("agentPersonalMprPayNameCode", errorUtil.getMessage("no_mpr_pay_name_code"));
				else if(agentPersonal.getMprPayNameCode().equalsIgnoreCase("C"))
					check = true;
				else if(agentPersonal.getMprPayNameCode().equalsIgnoreCase("N")) {
					if(agentPersonal.getCorporateName()==null || agentPersonal.getCorporateName().trim().length()==0)
						FacesUtils.addErrorMessage("agentPersonalCorporateName", errorUtil.getMessage("no_corp_name"));
				} else {
					if(agentPersonal.getLastName()==null || agentPersonal.getLastName().trim().length()==0)
						FacesUtils.addErrorMessage("agentPersonalLastName", errorUtil.getMessage("no_last_name"));
				}
			}

			if(check == true)
				FacesUtils.addErrorMessage("agentPersonalMprPayNameCode", errorUtil.getMessage("combination_mismatch"));
			
			if(!agentPersonal.getNationalProdNo().matches("[0-9]+") && agentPersonal.getNationalProdNo().length()>0)
				FacesUtils.addErrorMessage("agentPersonalNationalProdNo", errorUtil.getMessage("non_numeric_npn"));
			
			if(agentPersonal.getEffectiveDate() == null)
				FacesUtils.addErrorMessage("mainform:agentPersonalEffectiveDate", errorUtil.getMessage("no_eff_dte"));
			
			if(agentPersonal.getAgentType().trim().length() == 0)
				FacesUtils.addErrorMessage("agentPersonalAgentType", errorUtil.getMessage("no_prod_type"));
			
			if (!getDebtManagementExclusion() && debtMgmtGroupExist && agentPersonal.getDebtMgmtGroupNum() == 0)
				FacesUtils.addErrorMessage("agentPersonalDebtMgmtGroupNum", errorUtil.getMessage("no_debt_mgmt_grp"));
			
			if(agentPersonal.getAgencyNumber().trim().length() == 0)
				FacesUtils.addErrorMessage("agentPersonalAgencyNumber", errorUtil.getMessage("no_ofc_id"));
			
			if(agentPersonal.getRegionCode().trim().length() == 0)
				FacesUtils.addErrorMessage("agentPersonalRegionCode", errorUtil.getMessage("no_reg_cde"));
			
			if(agentPersonal.getAddressLine1().trim().length() == 0)
				FacesUtils.addErrorMessage("agentPersonalAddressLine1", errorUtil.getMessage("no_add_line1"));
			
			if(agentPersonal.getCityCode().trim().length() == 0)
				FacesUtils.addErrorMessage("agentPersonalCityCode", errorUtil.getMessage("no_city_cde"));
			
			if(agentPersonal.getStateCode().trim().length() == 0)
				FacesUtils.addErrorMessage("agentPersonalStateCode", errorUtil.getMessage("no_state_code"));
			
			if(!agentPersonal.getZipPrefix().matches("[0-9]+") || agentPersonal.getZipPrefix().trim().length()<5){
				FacesUtils.addErrorMessage("agentPersonalZipPrefix",errorUtil.getMessage("invalidZip_error"));
			}
			
			if(agentPersonal.getZipPostalCode().trim().length() == 0 || agentPersonal.getZipPrefix() == null || agentPersonal.getZipPrefix().trim().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("agentPersonalZipPostalCode", errorUtil.getMessage("no_zip_cde"));
			
			if(agentPersonal.getCountryCode().trim().length() == 0)
				FacesUtils.addErrorMessage("agentPersonalCountryCode", errorUtil.getMessage("no_country_cde"));

			if(agentPersonal.getAgentPersonalPayInformation() != null && agentPersonal.getAgentPersonalPayInformation().size() > 0){
			if(agentPersonal.getAgentPersonalPayInformation().get(0).getPaymentMethod().trim().length() == 0)
				FacesUtils.addErrorMessage("paymentMethod", errorUtil.getMessage("invalid_pay_meth"));
			if(agentPersonal.getAgentPersonalPayInformation().get(0).getFrequencyCode().trim().length() == 0)
				FacesUtils.addErrorMessage("frequencyCode", errorUtil.getMessage("invalid_freq_cde"));
			
			if(agentPersonal.getAgentPersonalPayInformation().get(0).getStatementMethod().trim().length() == 0)
				FacesUtils.addErrorMessage("statementMethod", errorUtil.getMessage("invalid_stat_meth"));
			}
			if(agentPersonal.getEoPolicyNumber() != null && !agentPersonal.getEoPolicyNumber().trim().equals("")){
				
				if(agentPersonal.getEoEffectiveDate()== null){
					FacesUtils.addErrorMessage("agentPersonalEoEffectiveDate", errorUtil.getMessage("no_eo_eff_dte"));
				}
				
				if(agentPersonal.getEoEndDate()== null){
					FacesUtils.addErrorMessage("agentPersonalEoEndDate", errorUtil.getMessage("no_eo_end_dte"));
				}
				
				if(agentPersonal.getEoEffectiveDate()!=null && agentPersonal.getEoEndDate()!=null){
					if(agentPersonal.getEoEndDate().before(agentPersonal.getEoEffectiveDate())){
						FacesUtils.addErrorMessage("agentPersonalEoEndDate", errorUtil.getMessage("end_dte_lt_eff_dte"));
					}
				}
			}
			
			if(agentPersonal.getEoEffectiveDate()!=null || agentPersonal.getEoEndDate()!=null){
				if(agentPersonal.getEoPolicyNumber() == null || agentPersonal.getEoPolicyNumber().trim().equals("")){
					FacesUtils.addErrorMessage("agentPersonalEoPolicyNumber", errorUtil.getMessage("no_eo_pol_num"));
				}
			}
			
			boolean isEftInd = false;
			boolean isAccountEntered = false;
			boolean isRoutingEntered = false;
			
			if (!getEftIndOrg().trim().equals("")) {
				isEftInd = true;
			}
			
			if (!getAccountNumberOrg().trim().equals("")) {
				isAccountEntered = true;
			}
			
			String routeNo = getTransitRoutingNumber();
			if (routeNo != null && !routeNo.trim().equals("")) {
				if (routeNo.length() != 9)
					FacesUtils.addErrorMessage("agentPersonalTransitRoutingNumber", errorUtil.getMessage("invalid_routing_numbers"));
				else if (!routeNo.matches("[0-9]+"))
					FacesUtils.addErrorMessage("agentPersonalTransitRoutingNumber", errorUtil.getMessage("invalid_routing_num"));
				else
					isRoutingEntered = true;
			}

			boolean isEftPayment = false;
			AgentPersonalPayInformation info;
			Iterator<AgentPersonalPayInformation> i = agentPersonal.getAgentPersonalPayInformation().iterator();
			while (i.hasNext()) {
				info = i.next();
				if (info.getPaymentMethod() != null) 
					if (info.getPaymentMethod().equalsIgnoreCase("E")) {
						isEftPayment = true;
						break;
					}
			}
					
			if (isEftPayment) {
				if (!(isEftInd))
					FacesUtils.addErrorMessage("agentPersonalEftInd", errorUtil.getMessage("no_eftInd"));
				if (!(isAccountEntered && isRoutingEntered)) {
					FacesUtils.addErrorMessage("agentPersonalTransitRoutingNumber", errorUtil.getMessage("C112"));
				}
				if (getEftstatus() == null || getEftstatus().trim().equals(""))
					FacesUtils.addErrorMessage(errorUtil.getMessage("eft_status_missing"));
			}
			
			if (isEftInd){
				if(!(isEftPayment))
					FacesUtils.addErrorMessage("paymentMethod", errorUtil.getMessage("no_eftPayment"));
			}
					
			//Start ** Rel 12.01A ** SPR 322 ** 08/08/11 ** aprasad23
			if (isAccountEntered || isRoutingEntered ){
				if(!(isEftPayment))
					FacesUtils.addErrorMessage("paymentMethod", "C016 PAYMENT METHOD MUST BE ELECTRONIC FUND IF ACCOUNT, ACCOUNT TYPE AND/OR ROUTING NUMBER IS ENTERED");
			}
			//End ** Rel 12.01A ** SPR 322 ** 08/08/11 ** aprasad23
			if(agentPersonal.getNetCommissionInd().equalsIgnoreCase("Y"))
			{
				if(agentPersonal.getNetCommEligibilityDate()== null){
					FacesUtils.addErrorMessage("agentPersonalNetCommEligibilityDate", errorUtil.getMessage("no_net_comm_dte"));
									
				}else if(agentPersonal.getNetCommEligibilityDate().before(agentPersonal.getEffectiveDate()))
				{
					FacesUtils.addErrorMessage("agentPersonalNetCommEligibilityDate", errorUtil.getMessage("C499"));
				}
			}
			if (agentPersonal.getMprPodEligibility().equalsIgnoreCase("Y")
					&& agentPersonal.getPodExclusion().equalsIgnoreCase("N") && !getPaymentMethod().equalsIgnoreCase("E")) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_payment_method"));
			}
			
			if (getPaymentMethod().equals("D")) {
				AgtecmModel agtecmModel = (AgtecmModel) getBean("agtecmModel");
				buildAgtecmInput(agtecmModel);
				try {
					List<AgtecmModel> modelList = getProducerAddService().checkAgtecm(getUserContext(), agtecmModel);
					if (modelList.size() == 0) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("valid_trading_part"));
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
					FacesUtils.addErrorMessage(e.getMessage());
					e.printStackTrace();
				}
			}
			if(!(agentPersonal.getStatementInd().equals("A")|| agentPersonal.getStatementInd().equals("M") || agentPersonal.getStatementInd().equals("S") || 
					agentPersonal.getStatementInd().equals(""))) 
				{
							FacesUtils.addErrorMessage("agentPersonalStatementInd",errorUtil.getMessage("invalid_statement_ind"));
							
				}
			
		}
		
		void buildAgtecmInput(AgtecmModel agtecmModel){
			agtecmModel.setAgentId(DAOUtils.getJustifiedString(agentPersonal.getAgentId().trim(),10));
			agtecmModel.setCompanyCode(agentPersonal.getCompanyCode());
			agtecmModel.setClearingHouseName("NSCC");
			agtecmModel.setCurrentdate(new Date());
		}

		public void agentPersonalAgentPlanSelectedRowChanged(jakarta.faces.event.ValueChangeEvent event)
		{
			UIComponent component =event.getComponent();
			
			if(component instanceof UIInput) {
				UIInput input = (UIInput)component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
			
			FacesContext.getCurrentInstance().renderResponse(); 
			FacesContext
					.getCurrentInstance()
					.getApplication()
					.getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "Commission_Options");
		}
		
		private void validateCommInfo()
		{ 
			if(agentPersonalAgentPlan.getPlanCode().trim().length() == 0)
			{
				FacesUtils.addErrorMessage("agentPersonalAgentPlanPlanCode", errorUtil.getMessage("invalid_product_name"));
			}
			
		} 

		void clearCommOptionDetailFields()throws BusinessObjectException
		{
			agentPersonalAgentPlan = agentPersonal.createAgentPersonalAgentPlan();
			setCommissionOptInd1(false);
			setCommissionOptInd2(false);
			setCommissionOptInd3(false);
			setCommissionOptInd4(false);
			setCommissionOptInd5(false);
			setCommissionOptInd6(false);
		}
		
		private void mapCommOptDetailFields() throws BusinessObjectException {

			if(getCommissionOptInd1())
				agentPersonalAgentPlan.setCommissionOptInd1("Y");
			else{
				agentPersonalAgentPlan.setCommissionOptInd1("N");
			}
		
			if(getCommissionOptInd2())
				agentPersonalAgentPlan.setCommissionOptInd2("Y");
			else{
				agentPersonalAgentPlan.setCommissionOptInd2("N");
			}
		
			if(getCommissionOptInd3())
				agentPersonalAgentPlan.setCommissionOptInd3("Y");
			else{
				agentPersonalAgentPlan.setCommissionOptInd3("N");
			}
		
			if(getCommissionOptInd4())
				agentPersonalAgentPlan.setCommissionOptInd4("Y");
			else{
				agentPersonalAgentPlan.setCommissionOptInd4("N");
			}
		
			if(getCommissionOptInd5())
				agentPersonalAgentPlan.setCommissionOptInd5("Y");
			else{
				agentPersonalAgentPlan.setCommissionOptInd5("N");
			}
		
			if(getCommissionOptInd6())
				agentPersonalAgentPlan.setCommissionOptInd6("Y");
			else{
				agentPersonalAgentPlan.setCommissionOptInd6("N");
			}
		}
		
		private AgentPersonalAgentPlan mapCommOptionsFieldsWithSelectedIndexRow()throws BusinessObjectException
		{
			AgentPersonalAgentPlan selObject = getAgentPersonalAgentPlanSelectedObject();
			
			agentPersonalAgentPlan.setPlanCode(selObject.getPlanCode());
			
			if(selObject.getCommissionOptInd1().equalsIgnoreCase("Y"))
				setCommissionOptInd1(true);
			else
				setCommissionOptInd1(false);
			
			if(selObject.getCommissionOptInd2().equalsIgnoreCase("Y"))
				setCommissionOptInd2(true);
			else
				setCommissionOptInd2(false);
			
			if(selObject.getCommissionOptInd3().equalsIgnoreCase("Y"))
				setCommissionOptInd3(true);
			else
				setCommissionOptInd3(false);
			
			if(selObject.getCommissionOptInd4().equalsIgnoreCase("Y"))
				setCommissionOptInd4(true);
			else
				setCommissionOptInd4(false);
			
			if(selObject.getCommissionOptInd5().equalsIgnoreCase("Y"))
				setCommissionOptInd5(true);
			else
				setCommissionOptInd5(false);
			
			if(selObject.getCommissionOptInd6().equalsIgnoreCase("Y"))
				setCommissionOptInd6(true);
			else
				setCommissionOptInd6(false);
			
			return selObject;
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
			if (getIsAdditionalEFTAllocationDialogVisible()) {
				setIsAdditionalEFTAllocationDialogVisible(false);
				if (isEFTAllocationListUpdated) {
					updatedEFTAllocationList.clear();
					updatedEFTAllocationList.addAll(getAgentPersonalAllocationAreaTableModel());
				}
				// Add only those components which needs to be rerendered on
				// submitting the Additional EFT Allocations Modal Dialog.
				setComponentsToRerender(":mainform");
				setAgentPersonalAllocationAreaSelectedRows("");
				setFieldChangeInd(true);
			}
			/** Submit Commission Options Modal Dialog */
			if(getCommOptionsDisplayMode().trim().length() != 0)
			{
				validateCommInfo();
				if(FacesUtils.hasErrorMessages())
					return FacesUtils.getCurrentViewId();
			
				mapCommOptDetailFields();
				
				if (getCommOptionsDisplayMode().equals("A"))
				{
					try
					{
						agentPersonal.getAgentPersonalAgentPlan().add(agentPersonalAgentPlan);
					}
					catch (ArrayIndexOutOfBoundsException e)
					{
						setCommOptionsDisplayMode("");
						baseErrorUtil.addBundleMessage("table_overflow");
						return "failure";
					}
					catch (Exception e)
					{
						setCommOptionsDisplayMode("");
						baseErrorUtil.addBundleMessage("table_overflow");
						return "failure";
					}
					setAgentPersonalAgentPlanSelectedRows("");
				}
				
				if (getCommOptionsDisplayMode().equals("U"))
				{
					try
					{
						String rowIndex = parseSelectedTableRowIds(getAgentPersonalAgentPlanSelectedRows());
					
						agentPersonal.getAgentPersonalAgentPlan().remove(new Integer(rowIndex).intValue());
						agentPersonal.getAgentPersonalAgentPlan().add(new Integer(rowIndex).intValue() , agentPersonalAgentPlan);

					}
					catch (Exception e)
					{
						setCommOptionsDisplayMode("");
						baseErrorUtil.addBundleMessage("table_overflow");
						return "failure";
					}
				}
				
				setCommOptionsDisplayMode("");
				setFieldChangeInd(true);
				clearCommOptionDetailFields();
				
				return "success";
			}
			
			return "failure" ;
		}
		
		/**
		 * Respond to user clicking on the Cancel button in 
		 * a modal dialog.
		 * 
		 * @return String 
		 *          String constant used for JSF navigation.
		 */
		public String cancelModalDialog()
		{
			if (getIsAdditionalEFTAllocationDialogVisible()) {
				setIsAdditionalEFTAllocationDialogVisible(false);
				if (isEFTAllocationListUpdated) {
					getAgentPersonal().getAgentPersonalAllocationArea().clear();
					getAgentPersonal().getAgentPersonalAllocationArea().addAll(updatedEFTAllocationList);
				}
				setFieldChangeInd(true);
				setAgentPersonalAllocationAreaSelectedRows("");
			}
			
			FacesContext context = FacesContext.getCurrentInstance();
			UIComponent modalDialogForm = null;
			/** Cancel Commission Options Modal Dialog */
			if(getCommOptionsDisplayMode().trim().length() != 0)
			{
				setCommOptionsDisplayMode("");

				modalDialogForm = context.getViewRoot().findComponent("agentPlanRecordDetailGroup");
				if (modalDialogForm != null)
					modalDialogForm.getChildren().clear();
				
				return "success";
			}
			return "failure";
		} 
			
		private void attachTemplate() throws CopyObjectException,
				BusinessObjectException {
		    try {
		    	ServiceParam param = buildServiceParam();
				InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
				inquiryRequest.init(getUserContext());
				
				inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(getTemplateId().trim(), 10));
				
				AgentPersonalCopyObject agentPersonalTemp = (AgentPersonalCopyObject)getBean("agentPersonal");
				AgentTemplateCopyObject agentTemplate = (AgentTemplateCopyObject)getProducerAddService().inquireTemplate(param, inquiryRequest);
				agentPersonalTemp.init(getUserContext(),agentTemplate.toBytes());
				agentPersonal = agentPersonalTemp;
				agentPersonal.setCorporateName("");
		    	agentPersonal.setLastName("");
		    	agentPersonal.setFirstName("");
		    	agentPersonal.setNamePrefix("");
		    	agentPersonal.setNameSuffix("");
		    	agentPersonal.setMprNickName("");
		    	agentPersonal.setMprSpouseName("");
		    	agentPersonal.setMiddleName("");
		    	agentPersonal.setSexCode("");
				agentPersonal.setTemplateId(DAOUtils.getJustifiedString(getTemplateId().trim(),10));
				
				//To attach On Boarding Template Data
				bgcheck = (BgcheckModel)getBean("bgcheckModel");
				bgcheck.setTemplateId(getTemplateId().toUpperCase());

				try{
					bgcheckModel = getProducerAddService().selectListFromBGCHECK(bgcheck, getUserContext());
					} catch (DataAccessException e) {
	                    if (e.getCause() instanceof SQLException) {
	                        String sqlState = ((SQLException) e.getCause()).getSQLState();
	                        FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
	                    } else {
	                        e.printStackTrace();
	                        FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
	                    }
					} catch(Exception e){
						e.printStackTrace();
					}
		    }
		    catch (BusinessException e) {
		    	FacesUtils.addErrorMessages(e);
			}
		}
		
		/**
		 * @return the agreementsList
		 */
		public List<AgentCommissionTemplatesAcrData> getAgreementsList() {
			return agreementsList;
		}
		/**
		 * @param agreementsList the agreementsList to set
		 */
		public void setAgreementsList(
				List<AgentCommissionTemplatesAcrData> agreementsList) {
			this.agreementsList = agreementsList;
		}
		/**
		 * @return the contractsList
		 */
		public List<ContractsTemplateContracts> getContractsList() {
			return contractsList;
		}
		/**
		 * @param contractsList the contractsList to set
		 */
		public void setContractsList(List<ContractsTemplateContracts> contractsList) {
			this.contractsList = contractsList;
		}
		
		/**
		 * To add the On Boarding Records for the Producer
		 * @throws ServiceManagerException
		 * @throws BusinessException
		 */
		private void addOnBoardingTemplate() throws ServiceManagerException, BusinessException{
			PPlusUserContext context = (PPlusUserContext) getUserContext();
			Producer p = context.getCurrentProducer();
			ServiceParam param = buildServiceParam();
			Iterator<BgcheckModel> iterator = bgcheckModel.iterator();
			
			while (iterator.hasNext()) {
				BgcheckModel producerOnBoardingRecord = (BgcheckModel) iterator.next();
				ProducerOnBoardingRecord producerOnBoarding = (ProducerOnBoardingRecord)getBean("producerOnBoardingRecord");
				producerOnBoarding.init(getUserContext());
				
				producerOnBoarding.setAgentId(DAOUtils.getJustifiedString(agentPersonal.getAgentId().trim(),10));
				producerOnBoarding.setCompanyCode(agentPersonal.getCompanyCode());
				producerOnBoarding.setMstrAgentId(p.getMstrAgentId());
				producerOnBoarding.setMstrCompanyCode("TCC");
				producerOnBoarding.setTemplateId(producerOnBoardingRecord.getTemplateId());
				producerOnBoarding.setTemplateInd("N");
				producerOnBoarding.setRequestType(producerOnBoardingRecord.getRequestType());
				producerOnBoarding.setRequestStatus(producerOnBoardingRecord.getRequestStatus());
				producerOnBoarding.setSubmitDate(producerOnBoardingRecord.getSubmitDate());
				producerOnBoarding.setCompletionDate(producerOnBoardingRecord.getCompletionDate());
				producerOnBoarding.setResults(producerOnBoardingRecord.getResults());	
				producerOnBoarding.setVendor(producerOnBoardingRecord.getVendor());	
				producerOnBoarding.setTimeStamp(format(producerOnBoardingRecord.getTimeStamp(),producerOnBoardingRecord.getTimeStamp().getNanos()));
				producerOnBoarding.setLastChgDate(producerOnBoardingRecord.getLastChgDte());
				producerOnBoarding.setLastChgOperator(producerOnBoardingRecord.getLastChgOperator().toUpperCase());
				
				getProducerAddService().addOnBoardingRecord(param, producerOnBoarding);
			}
		}
		
		private String format(Date date , int nanos) {
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-HH.mm.ss");
			String[] zeroes={"0","0","0","0","0","0"};
			String zeroesString="";
			char [] nanoSec=(date.toString().substring(date.toString().lastIndexOf(".")+1)).toCharArray();
			for(int i=0;i<nanoSec.length;i++)
				zeroes[i]=(nanoSec[i]+"").trim();
			for (int i=0;i<zeroes.length;i++)
				zeroesString+=zeroes[i];
			return dateFormat.format(date) +  "."+ zeroesString.trim();
		}
		
		public String showAdditionalEFTAllocations() throws BusinessObjectException {

			setIsAdditionalEFTAllocationDialogVisible(true);
			clearDetailFields();
			//setIsPaymentMethodEFT(true);
			setAgentPersonalAllocationAreaSelectedRows("");
			isEFTAllocationListUpdated = false;
			if (getEftOperation() != null && getEftOperation().trim().equals("")) {
				originalEFTAllocationList = getAgentPersonalAllocationAreaTableModel();
			}
			
			if (agentPersonal.getAgentPersonalAllocationArea().size() > 0) {
				Iterator<AgentPersonalAllocationArea> agentPersonalAllocationAreaIter = agentPersonal.getAgentPersonalAllocationArea().iterator();
				while (agentPersonalAllocationAreaIter.hasNext()) {
					AgentPersonalAllocationArea agentPersonalAllocationArea = agentPersonalAllocationAreaIter.next();
					if (agentPersonalAllocationArea.getEftPriorityNumber().equals(10L)) {
						agentPersonalAllocationAreaIter.remove();
						break;
					}
				}
			}
			setFieldChangeInd(false);
			return "ProducerAdd";
		}

		public String addAdditionalEFT() throws BusinessObjectException {
			clearDetailFields();
			setEftOperation("ADD");
			//setIsPaymentMethodEFT(true);
			setAgentPersonalAllocationAreaSelectedRows("");
			return "ProducerAdd";
		}

		public String removeAdditionalEFT() throws BusinessObjectException {
			String rowIndex = parseSelectedTableRowIds(getAgentPersonalAllocationAreaSelectedRows());
			agentPersonal.getAgentPersonalAllocationArea().remove(new Integer(rowIndex).intValue());
			clearDetailFields();
			setEftOperation("");
			isEFTAllocationListUpdated = true;
			isEFTRecordAddedUpdated = true;
			return "ProducerAdd";
		}

		public String refreshEFTAllocation() throws BusinessObjectException {
			AgentPersonalAllocationArea agentPersonalAllocationArea = agentPersonal.createAgentPersonalAllocationArea();;
			String rowIndex = null;
			
			if (getEftOperation() != null && getEftOperation().equalsIgnoreCase("UPDATE")) {
				rowIndex = parseSelectedTableRowIds(getAgentPersonalAllocationAreaSelectedRows());
			}
			fillFromDetailFields(agentPersonalAllocationArea);

			if (validateEFTAllocation(agentPersonalAllocationArea, rowIndex)) {
				if (getEftOperation() != null && getEftOperation().equalsIgnoreCase("ADD")) {
					try {
						agentPersonal.getAgentPersonalAllocationArea().add(agentPersonalAllocationArea);
						isEFTAllocationListUpdated = true;
						isEFTRecordAddedUpdated = true;
					} catch (ArrayIndexOutOfBoundsException e) {
						baseErrorUtil.addBundleMessage("table_overflow");
						return "failure";
					} catch (Exception e) {
						baseErrorUtil.addBundleMessage("table_overflow");
						return "failure";
					}
				} else if (getEftOperation() != null && getEftOperation().equalsIgnoreCase("UPDATE")) {
					try {
						agentPersonal.getAgentPersonalAllocationArea().remove(new Integer(rowIndex).intValue());
						agentPersonal.getAgentPersonalAllocationArea().add(new Integer(rowIndex).intValue(), agentPersonalAllocationArea);
						isEFTAllocationListUpdated = true;
						isEFTRecordAddedUpdated = true;
					} catch (Exception e) {
						baseErrorUtil.addBundleMessage("table_overflow");
						return "failure";
					}
				}
				clearDetailFields();
				setAgentPersonalAllocationAreaSelectedRows("");
				setEftOperation("");
			}
			
			return "ProducerAdd";
		}

		private void fillFromDetailFields(AgentPersonalAllocationArea agentPersonalAllocationArea)
				throws BusinessObjectException {
			if (getPriorityNumber() != null && !getPriorityNumber().trim().equals("")) {
				String priorityNo = getPriorityNumber();
				Long finalPriorityNo = Long.parseLong(priorityNo);
				agentPersonalAllocationArea.setEftPriorityNumber(finalPriorityNo);
			} else {
				agentPersonalAllocationArea.setEftPriorityNumber(0L);
			}
			if (!getPaymentAccount().trim().equals("")) {
				agentPersonalAllocationArea.setEftAccountType(getPaymentAccount());
			}
			if (getAllocationAmount() != null && !getAllocationAmount().equals(0.0)) {
				agentPersonalAllocationArea.setAllocationAmount(getAllocationAmount());
			}
			if (getTransRouteNumber() != null && !getTransRouteNumber().trim().equals("")) {
				agentPersonalAllocationArea.setTransRouteNum(getTransRouteNumber());
			} else {
				agentPersonalAllocationArea.setTransRouteNum("0");
			}
			if (!getAccountNumber().trim().equals("")) {
				agentPersonalAllocationArea.setAccountNum(getAccountNumber());
			}
			if (getStatus() != null) {
				agentPersonalAllocationArea.setEftStatus(getStatus());
			}
			if (getAmountPercentRadio() != null && !getAmountPercentRadio().trim().equals("")) {
				agentPersonalAllocationArea.setAllocationType(getAmountPercentRadio());
			}
		}

		private boolean validateEFTAllocation(AgentPersonalAllocationArea agentPersonalAllocationArea, String rowIndex) {
			if (agentPersonalAllocationArea.getEftPriorityNumber().equals(0L)) 
				FacesUtils.addErrorMessage("agentPersonalAgentAllocationArea", errorUtil.getMessage("no_priority_num"));
				else if ((Double.valueOf(String.valueOf(agentPersonalAllocationArea.getEftPriorityNumber()))).isNaN())
		        	FacesUtils.addErrorMessage("agentPersonalAgentAllocationArea",errorUtil.getMessage("invalid_priority_num"));
			

			if (getEftOperation().equalsIgnoreCase("ADD") || getEftOperation().equalsIgnoreCase("UPDATE")) {
				if (agentPersonal.getAgentPersonalAllocationArea() != null && agentPersonal.getAgentPersonalAllocationArea().size() > 0) {
					for (int i = 0; i < agentPersonal.getAgentPersonalAllocationArea().size(); i++) {
						if (getEftOperation().equalsIgnoreCase("ADD") || (rowIndex != null && rowIndex.trim().length() > 0 && Integer.valueOf(rowIndex) != i)) {
							if (agentPersonalAllocationArea.getEftPriorityNumber()
									.equals(agentPersonal.getAgentPersonalAllocationArea().get(i).getEftPriorityNumber())) {
								FacesUtils.addErrorMessage("agentPersonalAgentAllocationArea", errorUtil.getMessage("priority_exists"));
							}
						}
					}
				}
			}
			
			if (agentPersonalAllocationArea.getEftAccountType().equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage("agentPersonalAgentAllocationArea", errorUtil.getMessage("no_payment_acc"));
			}

			if (agentPersonalAllocationArea.getAllocationType().equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage("agentPersonalAgentAllocationArea", errorUtil.getMessage("no_allocation_type"));
			}

			if (agentPersonalAllocationArea.getAllocationAmount().equals(0.0)) {
				FacesUtils.addErrorMessage("agentPersonalAgentAllocationArea", errorUtil.getMessage("no_amount"));
			}

			if (agentPersonalAllocationArea.getAllocationType().equalsIgnoreCase("A")) {
				if (agentPersonalAllocationArea.getAllocationAmount() < 0.0)
					FacesUtils.addErrorMessage("agentPersonalAgentAllocationArea",
							errorUtil.getMessage("allocation_amt_ngt"));
			}

			if (agentPersonalAllocationArea.getTransRouteNum().equals(0L)) {
				FacesUtils.addErrorMessage("agentPersonalAgentPlanPlanCode", errorUtil.getMessage("no_trans_route_no"));
			}
			if (agentPersonalAllocationArea.getAccountNum().equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage("agentPersonalAgentAllocationArea", errorUtil.getMessage("no_acct_no"));
			}
			
			if (agentPersonalAllocationArea.getTransRouteNum().trim().length() > 0) {
				if (agentPersonalAllocationArea.getTransRouteNum().length() != 9)
					FacesUtils.addErrorMessage("agentPersonalTransitRoutingNumber", errorUtil.getMessage("invalid_routing_numbers"));
				else if (!agentPersonalAllocationArea.getTransRouteNum().matches("[0-9]+"))
					FacesUtils.addErrorMessage("agentPersonalTransitRoutingNumber", errorUtil.getMessage("invalid_routing_num"));
			}

			if (getEftOperation().equalsIgnoreCase("ADD") || getEftOperation().equalsIgnoreCase("UPDATE")) {
				if (agentPersonal.getAgentPersonalAllocationArea() != null
						&& agentPersonal.getAgentPersonalAllocationArea().size() > 0) {

					for (int i = 0; i < agentPersonal.getAgentPersonalAllocationArea().size(); i++) {
						if (getEftOperation().equalsIgnoreCase("ADD") || (rowIndex != null && rowIndex.trim().length() > 0 && Integer.valueOf(rowIndex) != i)) {
							if (agentPersonalAllocationArea.getTransRouteNum().equals(agentPersonal.getAgentPersonalAllocationArea().get(i).getTransRouteNum())
									&& agentPersonalAllocationArea.getAccountNum().equals(agentPersonal.getAgentPersonalAllocationArea().get(i).getAccountNum())) {
								FacesUtils.addErrorMessage(errorUtil.getMessage("duplicate_routing_account_num"));
								break;
							}
						}
					}
				}
			}
			
			if (getEftOperation().equalsIgnoreCase("ADD") || getEftOperation().equalsIgnoreCase("UPDATE")) {
				if (agentPersonal.getAgentPersonalAllocationArea() != null && agentPersonal.getAgentPersonalAllocationArea().size() > 0) {
					double percentAmount = 0;
					if (agentPersonalAllocationArea.getAllocationType().equalsIgnoreCase("P"))
						percentAmount = percentAmount + agentPersonalAllocationArea.getAllocationAmount();
					for (int i = 0; i < agentPersonal.getAgentPersonalAllocationArea().size(); i++) {
						if (getEftOperation().equalsIgnoreCase("ADD") || (rowIndex != null && rowIndex.trim().length() > 0 && Integer.valueOf(rowIndex) != i)) {
							if (agentPersonal.getAgentPersonalAllocationArea().get(i).getAllocationType().equalsIgnoreCase("P")) {
								percentAmount = percentAmount + agentPersonal.getAgentPersonalAllocationArea().get(i).getAllocationAmount();
							}
						}
					}
					if (percentAmount > 100)
						FacesUtils.addErrorMessage("agentPersonalTransitRoutingNumber", errorUtil.getMessage("percent_greater_100"));
				}
			}
			
			if (FacesUtils.hasErrorMessages())
				return false;

			return true;

		}

		
		public void clearDetailFields() throws BusinessObjectException {
			setPriorityNumber("");
			setPaymentAccount("");
			setAllocationAmount(null);
			setTransRouteNumber("");
			setAccountNumber("");
			setStatus("");
			setAmountPercentRadio("");
		}

		public void agentPersonalAllocationAreaSelectedRowChanged(ValueChangeEvent event)

		{
			UIComponent component = event.getComponent();

			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
			AgentPersonalAllocationArea selectedObj = getAgentPersonalAllocationAreaSelectedObject();

			if (selectedObj != null) {
				setPriorityNumber(selectedObj.getEftPriorityNumber().toString());
				setPaymentAccount(selectedObj.getEftAccountType());
				setHiddenAmountPercentRadio(selectedObj.getAllocationType());
				setAllocationAmount(selectedObj.getAllocationAmount());
				setTransRouteNumber(selectedObj.getTransRouteNum().toString());
				setAccountNumber(selectedObj.getAccountNum());
				setStatus(selectedObj.getEftStatus());
				setEftOperation("UPDATE");
			}
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "ProducerAdd");
			FacesContext.getCurrentInstance().renderResponse();
		}

		public String resetAdditionalEFT() {
			agentPersonal.getAgentPersonalAllocationArea().clear();
			agentPersonal.getAgentPersonalAllocationArea().addAll(originalEFTAllocationList);
			isEFTAllocationListUpdated = true;
			setEftOperation("");
			return "ProducerAdd";
		}
		
		/**
		 * Returns the data model for the agentPersonalAllocationArea table.
		 * @return the data model for the agentPersonalAllocationArea table.
		 */
		@Override
		public List getAgentPersonalAllocationAreaTableModel()
		{	
			List valuesBO = getAgentPersonal().getAgentPersonalAllocationArea();
			AgentPersonalAllocationArea originalAgentPersonal;
			// Build a new list so sorting doesn't affect business object.
			agentPersonalAllocationAreaTableModel = new ArrayList();
			for(int i = 0; i < valuesBO.size(); i++) {
				originalAgentPersonal = (AgentPersonalAllocationArea) valuesBO.get(i);
				if(!originalAgentPersonal.getEftPriorityNumber().equals(10L))
				agentPersonalAllocationAreaTableModel.add(valuesBO.get(i));
			}

			// Sort list
			agentPersonalAllocationAreaSorter.sort(agentPersonalAllocationAreaTableModel);

			return agentPersonalAllocationAreaTableModel;
		}
		
		@Override
		public List<SelectItem> getAgentPersonalDebtMgmtGroupNumOptions() {
			List<SelectItem> selectItemList = new ArrayList<>();
			List<DebtManagementGroupModel> debtManagementGroups = new ArrayList<>();
			MprAprAprpfModel aprAprpfModel = (MprAprAprpfModel) getBean("mprAprAprpfModel");
			aprAprpfModel.setCompanyCode(getUserContext().getCompanyCode());
			aprAprpfModel.setMstrAgentId(((PPlusUserContext) getUserContext()).getCurrentProducer().getTaxId());
			try {
				debtManagementGroups = getProducerAddService().getDebtManagementGroups(getUserContext(), aprAprpfModel);
			} catch (DataAccessException e) {
	            if (e.getCause() instanceof SQLException) {
	                String sqlState = ((SQLException) e.getCause()).getSQLState();
	                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
	            } else {
	                e.printStackTrace();
	                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
	            }
			} catch(Exception e){
				e.printStackTrace();
			}
			
			if (debtManagementGroups != null && debtManagementGroups.size() > 0) {
				debtMgmtGroupExist = true;
				if (debtManagementGroups.size() > 1) {
					selectItemList.add(new SelectItem("0",""));
				}
				for (DebtManagementGroupModel model : debtManagementGroups) {
					selectItemList.add(new SelectItem(model.getDebtManagementGroup(),
							(model.getDebtManagementGroup() + "-" + model.getDebtManagementGroupName())));
				}
			} else
				debtMgmtGroupExist = false;
			
			return selectItemList;
		}


	// ENH1382
	public void fetchnpn() throws ParserConfigurationException, SAXException, IOException, TransformerException,
			ServiceManagerException, BusinessException {
		PPlusUserContext context = (PPlusUserContext)getUserContext();
		Producer producer = context.getCurrentProducer();
		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		inquiryRequest.setMasterAgentId(DAOUtils.getJustifiedString(producer.getTaxId().trim(), 10));
		inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
		ServiceParam param = buildServiceParam();
		MasterRecordChange masterRecord = null;
		try {
		 masterRecord = (MasterRecordChange)getProducerAddService().inquireMasterAgentByTaxId(param, inquiryRequest);
		} catch (BusinessException e) {
			String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		if(errorCode == null || !errorCode.equalsIgnoreCase("C075"))
	 			FacesUtils.addErrorMessages(e);
		} catch (Exception e) {
			e.printStackTrace();
		}
		//String num = masterRecord.getPayNameCode();
		if (masterRecord != null) {
			if ((masterRecord.getPayNameCode().equalsIgnoreCase("I") && !masterRecord.getLastName().isEmpty())
					|| (masterRecord.getPayNameCode().equalsIgnoreCase("C")
							&& !masterRecord.getCorporateName().isEmpty())) {
				agentPersonal.setMprPayNameCode(masterRecord.getPayNameCode());
				agentPersonal.setLastName(masterRecord.getLastName());
				agentPersonal.setCorporateName(masterRecord.getCorporateName());
			}
		}
		if (agentPersonal.getMprPayNameCode().equalsIgnoreCase("I") || agentPersonal.getMprPayNameCode().equalsIgnoreCase("C")) {
		if (agentPersonal.getMprPayNameCode().equalsIgnoreCase("I")
				&& (agentPersonal.getLastName() == null || agentPersonal.getLastName().trim().length() == 0)) {
			FacesUtils.addErrorMessage("agentPersonalLastName", errorUtil.getMessage("no_last_name"));
		} else if (agentPersonal.getMprPayNameCode().equalsIgnoreCase("C") && ((agentPersonal.getCorporateName() == null
				|| agentPersonal.getCorporateName().trim().length() == 0))) {
			FacesUtils.addErrorMessage("agentPersonalCorporateName", errorUtil.getMessage("no_corp_name"));
		} else {
			Properties properties = new Properties();
			InputStream input = null;
			try {
				properties.load(getClass().getResourceAsStream("NiprCredentials.properties"));

			} catch (IOException e) {
				e.printStackTrace();
			} finally {
				if (input != null) {
					try {
						input.close();
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
			}
			String username = properties.getProperty("niprUsername");
			String password = properties.getProperty("niprPassword");
			String url = "https://mocktarget.apigee.net/xml";
			// https://pdb-xml-reports.api.beta.nipr.com/pdb-xml-reports/hitlist_xml.cgi?report_type=1&ssn=411271192&name_last=jones
			// ;
			URL weburl = new URL(url);

			HttpURLConnection conn = (HttpURLConnection) weburl.openConnection();
			conn.setRequestMethod("GET");
			conn.setRequestProperty("Accept", "application/xml");

			conn.setRequestProperty("Authorization",
					"Basic " + Base64.getEncoder().encodeToString((username + ":" + password).getBytes()));

			/* System.out.println("Output is: "+conn.getResponseCode()); */
			int rc = /* conn.getResponseCode() */ 200;
			if (rc == 200) {
				String loadPath;
				DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
				DocumentBuilder db = dbf.newDocumentBuilder();
				if (producer.getTaxId().equalsIgnoreCase("982699628")){
					loadPath = "D:\\aprabakarred\\modsws\\pplus.mods-dev\\niprNpn1.xml";
				} else if (producer.getTaxId().equalsIgnoreCase("992686280")) {
					loadPath = "D:\\aprabakarred\\modsws\\pplus.mods-dev\\niprNpn2.xml";
				} else {
					loadPath = "D:\\aprabakarred\\modsws\\pplus.mods-dev\\niprNpn.xml";
				}

				File file = new File(loadPath);

				Document doc = db.parse(file);

				doc.getDocumentElement().normalize();
				NodeList nList = doc.getElementsByTagName("INDIVIDUAL");
				for (int temp = 0; temp < nList.getLength(); temp++) {
					Node nNode = nList.item(temp);

					System.out.println("\nCurrent Element :" + nNode.getNodeName());
					if (nNode.getNodeType() == Node.ELEMENT_NODE) {
						Node eElement = (Node) nNode;

						System.out.println("ROOT : " + ((org.w3c.dom.Element) eElement).getAttribute("INDIVIDUAL"));

						String npn = ((org.w3c.dom.Element) eElement).getElementsByTagName("NPN").item(0)
								.getTextContent();
						System.out.println("npn - " + npn);
						if(npn.equalsIgnoreCase(""))
							FacesUtils.addErrorMessage("No NPN  Found with the NIPR.");
						else
							agentPersonal.setNationalProdNo(npn);
							agentPersonal.setSexCode(agentPersonal.getSexCode());
					}
				}
			} else {
				FacesUtils.addErrorMessage("No Active Connection Found with the NIPR.");
			}
		}
	} 
		  else 
			  FacesUtils.addErrorMessage("Fetch NPN is applicable for Individual or Corporation only.");
	}
	
	
	public void prodInfo() throws IOException, ServiceManagerException, BusinessException, SQLException, ParserConfigurationException, SAXException, ParseException 
	{
		NiprModel NiprModelObj = (NiprModel) getBean("NiprModel");
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer producer = context.getCurrentProducer();
		String companyCode = producer.getCompanyCode();
		String ssN = producer.getTaxId();
		String npnNumber = agentPersonal.getNationalProdNo();
		String loadPath;
		if (producer.getTaxId().equalsIgnoreCase("982699628")){
			loadPath = "D:\\aprabakarred\\modsws\\pplus.mods-dev\\niprAddress1.xml";
		} else if (producer.getTaxId().equalsIgnoreCase("992686280")) {
			loadPath = "D:\\aprabakarred\\modsws\\pplus.mods-dev\\niprAddress2.xml";
		} else {
			loadPath = "D:\\aprabakarred\\modsws\\pplus.mods-dev\\niprAddress3.xml";
		}
		
		File inputFile = new File(loadPath);
		Timestamp requestDate;

		// string xml data to xml document
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = null;
		try {
			builder = factory.newDocumentBuilder();
		} catch (ParserConfigurationException e) {
			e.printStackTrace();
		}
		Document document = null;
		try {
			document = builder.parse(inputFile);
		} catch (SAXException e) {
			e.printStackTrace();
		}
		document.getDocumentElement().normalize();

		// from doc to string to send in db
		TransformerFactory tf = TransformerFactory.newInstance();
		javax.xml.transform.Transformer transformer = null;
		try {
			transformer = tf.newTransformer();
		} catch (TransformerConfigurationException e) {
			e.printStackTrace();
		}
		StringWriter writer = new StringWriter();
		
		try {
			transformer.transform(new DOMSource(document), new StreamResult(writer));
		} catch (TransformerException e) {
			e.printStackTrace();
		}
		String xmlString = writer.getBuffer().toString();

		Timestamp timestamp = new Timestamp(System.currentTimeMillis());
		requestDate = timestamp;
		
			NiprModel NiprModelObj1 = (NiprModel) getBean("NiprModel");
			NiprModelObj1.setCompanyCode(companyCode);
			NiprModelObj1.setSsn(ssN);
			NiprModelObj1.setNpnNumber(npnNumber);
			NiprModelObj1.setXmlData(xmlString);
			NiprModelObj1.setRequestDate(requestDate);
		
		try {
			getProducerAddService().addNiprDetails((PPlusUserContext) getUserContext(), NiprModelObj1);
		}catch(Exception e) {
			e.printStackTrace();
		}
		//}

		DocumentBuilderFactory dbff = DocumentBuilderFactory.newInstance();
		DocumentBuilder dbb = dbff.newDocumentBuilder();
		File file = null;
		if(producer.getTaxId().equalsIgnoreCase("982699628"))
			file = new File("D:\\aprabakarred\\modsws\\pplus.mods-dev\\niprAddress1.xml");
		else if(! producer.getTaxId().equalsIgnoreCase("982699628") ||! producer.getTaxId().equalsIgnoreCase("992686280"))
			file = new File("D:\\aprabakarred\\modsws\\pplus.mods-dev\\niprAddress3.xml");
		Document docc = dbb.parse(file);
		docc.getDocumentElement().normalize();

		NodeList nList = docc.getElementsByTagName("ENTITY_BIOGRAPHIC");
		for (int temp = 0; temp < nList.getLength(); temp++) {
			Node nNode = nList.item(temp);
			if (nNode.getNodeType() == Node.ELEMENT_NODE) {
				Node eElement = (Node) nNode;
				//Element eElement = (Element) nNode;
				
				String NPN = ((org.w3c.dom.Element) eElement).getElementsByTagName("NPN").item(0)
						.getTextContent();

				if(!NPN.equalsIgnoreCase("")){
				String firstname = ((org.w3c.dom.Element) eElement).getElementsByTagName("NAME_FIRST").item(0)
						.getTextContent();

				String middlename = ((org.w3c.dom.Element) eElement).getElementsByTagName("NAME_MIDDLE").item(0)
						.getTextContent();

				String lastname = ((org.w3c.dom.Element) eElement).getElementsByTagName("NAME_LAST").item(0)
						.getTextContent();

				String suffix = ((org.w3c.dom.Element) eElement).getElementsByTagName("NAME_SUFFIX").item(0)
						.getTextContent();
				
				String corporateName = ((org.w3c.dom.Element) eElement).getElementsByTagName("CORPORATE_NAME").item(0)
						.getTextContent();

				String dob = ((org.w3c.dom.Element) eElement).getElementsByTagName("DATE_BIRTH").item(0)
						.getTextContent();
				Date date1 = new SimpleDateFormat("MM/dd/yyyy").parse(dob);
				NodeList nListt1 = ((org.w3c.dom.Element) eElement).getElementsByTagName("ADDRESSES");
				for (int temp24 = 0; temp24 < nListt1.getLength(); temp24++) {
					Node nNode112 = nListt1.item(temp24);
					if (nNode112.getNodeType() == Node.ELEMENT_NODE) {
						Node eElement1 = (Node) nNode112;
						//Element eElement1 = (Element) nNode112;
						NodeList nListt = ((org.w3c.dom.Element) eElement1).getElementsByTagName("STATE");
						for (int temp11 = 0; temp11 < nListt.getLength(); temp11++) {
							Node nNode11 = nListt.item(temp11);
							if (nNode11.getNodeType() == Node.ELEMENT_NODE) {
								Node eElement3 = (Node) nNode11;
								NodeList nListtt = ((org.w3c.dom.Element) eElement3).getElementsByTagName("ADDRESS");
								for (int temp2 = 0; temp2 < nListtt.getLength(); temp2++) {
									Node nNode111 = nListtt.item(temp2);
									if (nNode111.getNodeType() == Node.ELEMENT_NODE) {
										Node eElement4 = (Node) nNode111;
										String addrtype = ((org.w3c.dom.Element) eElement4)
												.getElementsByTagName("ADDR_TYPE").item(0).getTextContent();
										if (addrtype.equalsIgnoreCase("Residence")) {
											String compName = ((org.w3c.dom.Element) eElement)
													.getElementsByTagName("COMP_NAME").item(0).getTextContent();
											String addline1 = ((org.w3c.dom.Element) eElement)
													.getElementsByTagName("ADDR_LINE_1").item(0).getTextContent();

											String addline2 = ((org.w3c.dom.Element) eElement)
													.getElementsByTagName("ADDR_LINE_2").item(0).getTextContent();

											String addline3 = ((org.w3c.dom.Element) eElement)
													.getElementsByTagName("ADDR_LINE_3").item(0).getTextContent();

											String zip = ((org.w3c.dom.Element) eElement).getElementsByTagName("ZIP")
													.item(0).getTextContent();

											String city = ((org.w3c.dom.Element) eElement)
													.getElementsByTagName("NAME_CITY").item(0).getTextContent();

											String state = ((org.w3c.dom.Element) eElement)
													.getElementsByTagName("NAME_STATE").item(0).getTextContent();

											String country = ((org.w3c.dom.Element) eElement)
													.getElementsByTagName("COUNTRY").item(0).getTextContent();

											if (agentPersonal.getMprPayNameCode().equalsIgnoreCase("I")) {

												agentPersonal.setSexCode(agentPersonal.getSexCode());												agentPersonal.setFirstName(firstname);
												agentPersonal.setMiddleName(middlename);
												agentPersonal.setLastName(lastname);

												agentPersonal.setBirthDate(date1);
												agentPersonal.setCompName(compName);
												agentPersonal.setAddressLine1(addline1);
												agentPersonal.setAddressLine2(addline2);
												agentPersonal.setAddressLine3(addline3);

												agentPersonal.setAddressLine4(addline2);
												agentPersonal.setZipPostalCode(zip);
												agentPersonal.setCityCode(city);
												agentPersonal.setStateCode(state);
												agentPersonal.setCountryCode(country);
											}else if(agentPersonal.getMprPayNameCode().equalsIgnoreCase("C")) {
												
												//agentPersonal.setCorporateName(agentPersonal.getCorporateName());
												agentPersonal.setSexCode(agentPersonal.getSexCode());
												agentPersonal.setCorporateName(corporateName);
												agentPersonal.setBirthDate(date1);
												agentPersonal.setCompName(compName);
												agentPersonal.setAddressLine1(addline1);
												agentPersonal.setAddressLine2(addline2);
												agentPersonal.setAddressLine3(addline3);

												agentPersonal.setAddressLine4(addline2);
												agentPersonal.setZipPostalCode(zip);
												agentPersonal.setCityCode(city);
												agentPersonal.setStateCode(state);
												agentPersonal.setCountryCode(country);
											}
										}
									}
								}
							}
						}
					}
				}
			}
			else 
				FacesUtils.addErrorMessage("No Producer  Found with this NIPR.");
		}
		}
	}

}
