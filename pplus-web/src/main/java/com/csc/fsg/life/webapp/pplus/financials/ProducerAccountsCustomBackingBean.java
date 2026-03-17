package com.csc.fsg.life.webapp.pplus.financials;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import jakarta.faces.model.SelectItem;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.CompfaModel;
import com.csc.fsg.life.pplus.arch.bo.CompfaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Dists1Model;
import com.csc.fsg.life.pplus.arch.bo.PfcfModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ProdfacompfaModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfacompfaModelImpl;
import com.csc.fsg.life.pplus.arch.service.CompanyRulesMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.ProducerAccountsService;
import com.csc.fsg.life.pplus.arch.service.ProducerAccountsUpdateBalanceService;
import com.csc.fsg.life.pplus.biz.audit.AuditManager;
import com.csc.fsg.life.pplus.biz.audit.PPlusBaseBusinessObject;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;
import com.csc.fsg.life.pplus.producer.bo.ProducerDistFinancialMaintenanceRecord;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0180, PPREL14-6, PPREL14-960, PPREL14-974, PP1402-15, T0202, T0199, PPLUS-2378, PPLUS-2386, PPLUS-379, ENH0784, PPLUSDEV-7428 */

public class ProducerAccountsCustomBackingBean  extends
	ProducerAccountsBackingBean  {

	private String agentId ;
	ProdfaModel prodfaModelPrev = (ProdfaModel)getBean("prodfaModel");
	
	private FacesErrorUtil errorUtil = null;
	
	public static final String PRODUCER_FINANCIAL_ACCOUNT_INDEX_MAINTENANCE		= "0";
	public static final String PRODUCER_BALANCES 								= "1";
	public static final String ACCORDION_PANEL_ID 								= "producerAccountsPanel";
	
	private static final int RECORD_AREA_LENGTH = 6000;
	private static final String RECORD_IND = "C";
	
	/**
	 * Default constructor.
	 */
	public ProducerAccountsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.financials.ProducerAccountsCustom");
	}
	
	public void init() throws BusinessException {
		if(isInitialized()){
			return ;
		}

		super.init();
		
		agentId = ((PPlusUserContext) getUserContext()).getCurrentProducer().getProducerId();
		setSelectedPanelIndex(PRODUCER_BALANCES);
		initializeFinancialAccountIndexPage();
		initializeProducerFinancialBalances();
		
	}

	private void initializeFinancialAccountIndexPage()
	{
		renderFinancialAccountIndex(true);
		renderFinancialAccountMaintenance(false);
		
		ProdfacompfaModel prodfacompfa = (ProdfacompfaModel)getBean("prodfacompfaModel") ;
		prodfaModel = (ProdfaModel)getBean("prodfaModel");
		
		prodfacompfa.setProducerID(agentId);
		prodfacompfa.setCompanyCode(getUserContext().getCompanyCode());
		setAddAccountId("");
		try{
			prodfacompfaModel= ((ProducerAccountsService) getService("producerAccountsService")).selectProdFinancialAccAddIndexValues(prodfacompfa, getUserContext());
		}
		catch (DataAccessException e) {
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
	}
	
	private void initializeFinancialAccountMaintPage()
	{
		ProdfacompfaModel selObj = getProdfacompfaModelSelectedObject();
		
		prodfaModel = (ProdfaModel)getBean("prodfaModel") ;
		prodfaModel.setCompanyCode(getUserContext().getCompanyCode());
	
		if (operation.equalsIgnoreCase("UPDATE") && selObj != null) { 
			//update
			prodfaModel.setTemplateInd(selObj.getTemplateIndicator());
			prodfaModel.setProducerId(agentId);
			prodfaModel.setAgtAcctId(selObj.getAgentAccountId());
			
			try {
				List<ProdfaModel> prodfaList = ((ProducerAccountsService) getService("producerAccountsService")).selectListFromPRODFA(prodfaModel, getUserContext());
				if (prodfaList.size() > 0) {
					prodfaModel = prodfaList.get(0);
					prodfaModelPrev = new ProdfaModelImpl(prodfaModel);
					prodfaModelPrev.setUserContext(getUserContext());
					setAccountType(prodfaModel.getAcctTypeCode());
					setMinMaxStatus(prodfaModel.getMinMaxMetInd());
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
			
			acctAbrevDescrip = selObj.getAccountAbbrDescription();
	
		} else { 
			//add 
			prodfaModel.setAgtAcctId(getAddAccountId());
			prodfaModel.setProducerId(agentId);
			prodfaModel.setTemplateInd("N");
			prodfaModel.setTemplateName("");
			try {
				populateCompanyDefaults(getUserContext());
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
		}
	}
	
	private void initializeProducerFinancialBalances()
	{
		try {
			if (((PPlusUserContext) getUserContext()).hasCurrentAgentPersonal(agentId))
				agentPersonal = ((PPlusUserContext) getUserContext()).getCurrentAgentPersonal();
			else
				agentPersonal = getAgentPersonalInfo(getUserContext().getCompanyCode(), agentId);
			
			if (agentPersonal != null) {
				AgentPersonalPayInformation payInfo= (AgentPersonalPayInformation) agentPersonal.getAgentPersonalPayInformation().get(0);
				if(payInfo!=null){
					agentPersonalPayInformation= (AgentPersonalPayInformation)getBean("agentPersonalPayInformation");
					agentPersonalPayInformation.setPrimaryAccountBalance(payInfo.getPrimaryAccountBalance());	
				}
				payoffType1=agentPersonal.getPayoffType1();
				interestRateCode1 = agentPersonal.getInterestRateCode1();
				frequencyCode1 = agentPersonal.getFrequencyCode1();
				payoffDefinition1 = agentPersonal.getPayoffDefinition1();
				payoffRule1 = agentPersonal.getPayoffRule1();
				payoffType2 = agentPersonal.getPayoffType2();
				interestRateCode2 = agentPersonal.getInterestRateCode2();
				frequencyCode2 = agentPersonal.getFrequencyCode2();
				payoffDefinition2 = agentPersonal.getPayoffDefinition2();
				payoffRule2 = agentPersonal.getPayoffRule2();
				
				deferralType = agentPersonal.getAgentPersonalDeferredCommissionArea().getDeferralType();
				interestRateCode = agentPersonal.getAgentPersonalDeferredCommissionArea().getInterestRateCode();
				frequencyCode = agentPersonal.getAgentPersonalDeferredCommissionArea().getFrequencyCode();
				deferralDefinition = agentPersonal.getAgentPersonalDeferredCommissionArea().getDeferralDefinition();
				advanceInterestRateCode = agentPersonal.getAdvanceInterestRateCode();
			}

		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return ;
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return ;
		}
	}
	
	/**
	 * @return the JSF UI component for the ProdfacompfaModel table.
	 */
	public CustomHtmlDataTable getProdfacompfaModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:" + ACCORDION_PANEL_ID + ":ProdfacompfaModel");
	}
	
	private void populateCompanyDefaults(UserContext context) throws DataAccessException, BusinessException {
		CompfaModel compfaModel = (CompfaModel) getBean("compfaModel");
		compfaModel.setCompanyCode(prodfaModel.getCompanyCode());
		compfaModel.setAgtAcctId(prodfaModel.getAgtAcctId());

		List<CompfaModel> compfaModelList= ((ProducerAccountsService) getService("producerAccountsService")).selectListFromCOMPFA(compfaModel, getUserContext());
		
		if (compfaModelList.size() > 0)
			compfaModel = (CompfaModelImpl) compfaModelList.get(0);
		prodfaModel.setProcessFreqCode(compfaModel.getProcessFreqCode());
		setAcctAbrevDescrip(compfaModel.getAcctAbrevDescrip());
		
		PfcfModel pfcfModel = (PfcfModel) getBean("pfcfModel");
		pfcfModel.setCompanyCd(prodfaModel.getCompanyCode());
		pfcfModel.setFreqCd(prodfaModel.getProcessFreqCode());

		List<PfcfModel> pfcfList= ((ProducerAccountsService) getService("producerAccountsService")).selectListFromPFCF(pfcfModel, getUserContext());
		if (pfcfList.size() > 0) {
			PfcfModel pfcfObj = pfcfList.get(0);
			Date npd = pfcfObj.getNextPayDtR();
			prodfaModel.setNextProcessDate(npd);
		} else {
			FacesErrorUtil.addMessage("Frequency doesn't exist on PFCF table");
		}
	}

	public String processAdd() {
		List<ProdfacompfaModelImpl> prodfaCompfaList = getProdfacompfaModelTableModel();
		for (Iterator<ProdfacompfaModelImpl> iter = prodfaCompfaList.iterator(); iter.hasNext();) {
			ProdfacompfaModel tempProdModel = iter.next();
			if(tempProdModel.getAgentAccountId().equalsIgnoreCase(getAddAccountId()))
			{
				FacesUtils.addErrorMessage("addAccountId" , errorUtil.getMessage("acc_exists"));
				return "PRODUCERACCOUNT";
			}
		}
		
		
		CompfaModel requestData = (CompfaModelImpl) getBean("compfaModel");

		requestData.setCompanyCode(getUserContext().getCompanyCode());
		requestData.setAgtAcctId(DAOUtils.getJustifiedString(getAddAccountId().trim().toUpperCase(), 6));
		CompfaModel compfaModel=(CompfaModelImpl) getBean("compfaModel");
						
		try {
			 compfaModel =((ProducerAccountsService) getService("producerAccountsService"))
			.getCompfaDetails(requestData, (PPlusUserContext) getUserContext());
			
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}
		setOperation("ADD");
		setProdfacompfaModelSelectedRows("");
		initializeFinancialAccountMaintPage();
		renderFinancialAccountIndex(false);
		renderFinancialAccountMaintenance(true);
		setSelectedPanelIndex(PRODUCER_FINANCIAL_ACCOUNT_INDEX_MAINTENANCE);
		if (compfaModel!=null)
		{
			prodfaModel.setMinAcctBal(compfaModel.getMinAcctBal());
			prodfaModel.setMaxAcctBal(compfaModel.getMaxAcctBal());
			setAccountType(compfaModel.getAcctTypeCode());
			prodfaModel.setAcctTypeCode(compfaModel.getAcctTypeCode().trim());
		}
		
		setFieldChangeInd(false);
		return "PRODUCERACCOUNT";
	}

	public String processMaintain() {
		if(getProdfacompfaModelSelectedObject()!= null){
			setOperation("UPDATE");
			initializeFinancialAccountMaintPage();
			renderFinancialAccountIndex(false);
			renderFinancialAccountMaintenance(true);
			setFieldChangeInd(false);
			setSelectedPanelIndex(PRODUCER_FINANCIAL_ACCOUNT_INDEX_MAINTENANCE);
		}
		return "PRODUCERACCOUNT";
	}

	public String processBackBtn() {
		renderFinancialAccountIndex(true);
		renderFinancialAccountMaintenance(false);
		setFieldChangeInd(false);
		setSelectedPanelIndex(PRODUCER_FINANCIAL_ACCOUNT_INDEX_MAINTENANCE);
		setAddAccountId("");
		setProdfacompfaModelSelectedRows("");
		return "PRODUCERACCOUNT";
	}

	public String processSubmit() throws BusinessException {
		
		ServiceParam param = buildServiceParam();
		
		if (!isUpdateAllowed()) {
			return FacesUtils.getCurrentViewId();
		}
		
		if(getSelectedPanelIndex().equals(PRODUCER_FINANCIAL_ACCOUNT_INDEX_MAINTENANCE))
		{
			if(validateProducerFinancialMaintenancePage().equalsIgnoreCase("failure"))
				return "PRODUCERACCOUNT";
			try{
				preSubmitProducerFinancialMaintenancePage(prodfaModel);
				if (operation.equalsIgnoreCase("UPDATE")) {
					PfcfModel pfcfModel = (PfcfModel) getBean("pfcfModel");
					pfcfModel.setCompanyCd(prodfaModel.getCompanyCode());
					pfcfModel.setFreqCd(prodfaModel.getProcessFreqCode());

					List<PfcfModel> pfcfList= ((ProducerAccountsService) getService("producerAccountsService")).selectListFromPFCF(pfcfModel, getUserContext());
					if (pfcfList.size() > 0) {
						PfcfModel pfcfObj = pfcfList.get(0);
						Date npd = pfcfObj.getNextPayDtR();
						prodfaModel.setNextProcessDate(npd);
					}
					try{
						((ProducerAccountsService) getService("producerAccountsService")).updatePRODFA(prodfaModel, getUserContext());
						prodfaModel.setUserContext(getUserContext());
						setDateFields(prodfaModelPrev);
						AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject) prodfaModelPrev);
						AuditManager.audit("UPDATE", (PPlusBaseBusinessObject) prodfaModel);
						ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord = (ProducerDistFinancialMaintenanceRecord)getBean("producerDistFinancialMaintenanceRecord");
						prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordBefore().setExpandedVsamRecordArea(truncate(prodfaModelPrev.recordAreaToString(),RECORD_AREA_LENGTH));
						prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordAfter().setExpandedVsamRecordArea(truncate(prodfaModel.recordAreaToString(),RECORD_AREA_LENGTH));
						prodDistFinMaintenanceRecord.setRecordInd(RECORD_IND);
					    ((ProducerAccountsService) getService("producerAccountsService")).update(param, prodDistFinMaintenanceRecord);
					}
					catch (DataAccessException e) {
						if (e.getCause() instanceof SQLException) {
							String sqlState = ((SQLException) e.getCause()).getSQLState();
							FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
						} else {
							e.printStackTrace();
							FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
						}
					}catch (ServiceManagerException e) {
						e.printStackTrace();
						String message = "Error ocurred while processing: " + e.getMessage();
						FacesUtils.addInfoMessage(message);	
					} catch (BusinessException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessages(e);	
					}
				} else {
					try{
						((ProducerAccountsService) getService("producerAccountsService")).insertPRODFA(prodfaModel, getUserContext());
						prodfaModel.setTimeStamp(null);
						prodfaModel.setAcctTypeCode("");
						ProdfaModel newProdfa = ((ProducerAccountsService) getService("producerAccountsService")).selectListFromPRODFA(prodfaModel, getUserContext()).get(0);
						newProdfa.setUserContext(getUserContext());
						setDateFields(newProdfa);
						AuditManager.audit("INSERT", (PPlusBaseBusinessObject)newProdfa);
						ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord = (ProducerDistFinancialMaintenanceRecord)getBean("producerDistFinancialMaintenanceRecord");
						prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordBefore().setExpandedVsamRecordArea(truncate(newProdfa.recordAreaToString(),RECORD_AREA_LENGTH));
						prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordAfter().setExpandedVsamRecordArea("");
						prodDistFinMaintenanceRecord.setRecordInd(RECORD_IND);
					    ((ProducerAccountsService) getService("producerAccountsService")).add(param, prodDistFinMaintenanceRecord);
					}
					catch (DataAccessException e) {
						if (e.getCause() instanceof SQLException) {
							String sqlState = ((SQLException) e.getCause()).getSQLState();
							FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
						} else {
							e.printStackTrace();
							FacesUtils.addInfoMessage("Error ocurred while processing: "+ e.getMessage());
						}
					} catch (ServiceManagerException e) {
						e.printStackTrace();
						String message = "Error ocurred while processing: " + e.getMessage();
						FacesUtils.addInfoMessage(message);	
					} catch (BusinessException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessages(e);
					}
				}
				
				// transaction processed successfully
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				setFieldChangeInd(false);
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
			setProdfacompfaModelSelectedRows("");
			setSelectedPanelIndex(PRODUCER_FINANCIAL_ACCOUNT_INDEX_MAINTENANCE);
			initializeFinancialAccountIndexPage();
		}
		else if(getSelectedPanelIndex().equals(PRODUCER_BALANCES))
		{
			try {
				if(validateBalances())
					updateBalances();
				else 
					return "PRODUCERACCOUNT";
			} catch (Exception e) {
				e.printStackTrace();

				String message = "Error ocurred while processing: "
						+ e.getMessage();
				FacesUtils.addErrorMessage(message);
			}
			// Clear the old agent personal information from the context, so that the
			// new agent information could be fetched from the database when required.
			((PPlusUserContext) getUserContext()).setCurrentAgentPersonal(null);
			initializeProducerFinancialBalances();
		}
		return "PRODUCERACCOUNT";
	}

	private boolean validateBalances() {
		boolean check = false;
		boolean check1 = false;
		boolean check2 = false;
		
		if(((getPayoffType1() == null || getPayoffType1().equalsIgnoreCase(" ") || getPayoffType1().equalsIgnoreCase("")) &&
			(getFrequencyCode1() == null || getFrequencyCode1().equalsIgnoreCase(" ") || getFrequencyCode1().equalsIgnoreCase("")) &&
			(getPayoffDefinition1()==null || getPayoffDefinition1().equalsIgnoreCase("") || getPayoffDefinition1().equalsIgnoreCase(" ")) &&
			(getPayoffRule1()==null ||  getPayoffRule1().equalsIgnoreCase("") || getPayoffRule1().equalsIgnoreCase(" ") ) &&
			(agentPersonal.getPayoffAmtPct1()== 0)))
		{
			check =  true;
			if(getInterestRateCode1()!=null && !(getInterestRateCode1().equalsIgnoreCase(" ")))
			{
				FacesUtils.addErrorMessage(errorUtil.getMessage("missing_fld_for_def_acc1"));
			}
		}
		if(check == false )
		{
			if(getPayoffType1() == null || getPayoffType1().equalsIgnoreCase(" ") || getPayoffType1().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("payoffType1",errorUtil.getMessage("no_method_1"));
			
			if(getFrequencyCode1() == null || getFrequencyCode1().equalsIgnoreCase(" ") || getFrequencyCode1().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("frequencyCode1",errorUtil.getMessage("no_freq_1"));
			
			if(getPayoffDefinition1()==null || getPayoffDefinition1().equalsIgnoreCase("") || getPayoffDefinition1().equalsIgnoreCase(" "))
				FacesUtils.addErrorMessage("payoffDefinition1",errorUtil.getMessage("no_amt_per_sel_1"));
			
			if(getPayoffRule1()==null ||  getPayoffRule1().equalsIgnoreCase("") || getPayoffRule1().equalsIgnoreCase(" "))
				FacesUtils.addErrorMessage("payoffRule1",errorUtil.getMessage("no_deduction_rule_1"));
			
			if(agentPersonal.getPayoffAmtPct1()== 0)
				FacesUtils.addErrorMessage("agentPersonalPayoffAmtPct1",errorUtil.getMessage("no_amt_per_1"));
		}
		
		if(((getPayoffType2() == null || getPayoffType2().equalsIgnoreCase(" ") || getPayoffType2().equalsIgnoreCase("")) &&
				(getFrequencyCode2() == null || getFrequencyCode2().equalsIgnoreCase(" ") || getFrequencyCode2().equalsIgnoreCase(" ")) &&
				(getPayoffDefinition2()==null || getPayoffDefinition2().equalsIgnoreCase("") || getPayoffDefinition2().equalsIgnoreCase("")) &&
				(getPayoffRule2()==null ||  getPayoffRule2().equalsIgnoreCase("") || getPayoffRule2().equalsIgnoreCase("") ) &&
				(agentPersonal.getPayoffAmtPct2()== 0)))
			{
				check1 = true;
				if(getInterestRateCode2()!=null && !(getInterestRateCode2().equalsIgnoreCase(" ")))
				{
					FacesUtils.addErrorMessage(errorUtil.getMessage("missing_fld_for_def_acc2"));
				}
			}	
		if(check1 == false)
		{
			if(getPayoffType2() == null || getPayoffType2().equalsIgnoreCase(" ") || getPayoffType2().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("payoffType2",errorUtil.getMessage("no_method_2"));
			
			if(getFrequencyCode2() == null || getFrequencyCode2().equalsIgnoreCase(" ") || getFrequencyCode2().equalsIgnoreCase(" "))
				FacesUtils.addErrorMessage("frequencyCode2",errorUtil.getMessage("no_freq_2"));
			
			if(getPayoffDefinition2()==null || getPayoffDefinition2().equalsIgnoreCase("") || getPayoffDefinition2().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("payoffDefinition2",errorUtil.getMessage("no_amt_per_sel_2"));
			
			if(getPayoffRule2()==null ||  getPayoffRule2().equalsIgnoreCase("") || getPayoffRule2().equalsIgnoreCase("") )
				FacesUtils.addErrorMessage("payoffRule2",errorUtil.getMessage("no_deduction_rule_2"));
			
			if(agentPersonal.getPayoffAmtPct2()== 0)
				FacesUtils.addErrorMessage("agentPersonalPayoffAmtPct2",errorUtil.getMessage("no_amt_per_2"));
		}
		
		if(((getDeferralType().equalsIgnoreCase(" ")|| getDeferralType().equalsIgnoreCase(" ") || getDeferralType().equalsIgnoreCase("")) &&
				(getFrequencyCode() == null || getFrequencyCode().equalsIgnoreCase(" ") || getFrequencyCode().equalsIgnoreCase(" ")) &&
				(getDeferralDefinition()==null || getDeferralDefinition().equalsIgnoreCase("") || getDeferralDefinition().equalsIgnoreCase("") ) &&
				(agentPersonal.getAgentPersonalDeferredCommissionArea().getDeferralAmtPct()== 0)))
			{
				check2 = true;
				if(getInterestRateCode()!=null && !(getInterestRateCode().equalsIgnoreCase(" ")))
				{
					FacesUtils.addErrorMessage(errorUtil.getMessage("missing_fld_for_deffered_acc"));
				}
			}	
		
		if(check2 == false)
		{
			if(getDeferralType().equalsIgnoreCase(" ")|| getDeferralType().equalsIgnoreCase(" ") || getDeferralType().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("DeferralType",errorUtil.getMessage("no_method"));
			
			if(getFrequencyCode() == null || getFrequencyCode().equalsIgnoreCase(" ") || getFrequencyCode().equalsIgnoreCase(" "))
				FacesUtils.addErrorMessage("FrequencyCode",errorUtil.getMessage("no_freq"));
			
			if(getDeferralDefinition()==null || getDeferralDefinition().equalsIgnoreCase("") || getDeferralDefinition().equalsIgnoreCase("") )
				FacesUtils.addErrorMessage("DeferralDefinition",errorUtil.getMessage("no_amt_per_sel"));
			
			if(agentPersonal.getAgentPersonalDeferredCommissionArea().getDeferralAmtPct()== 0)
				FacesUtils.addErrorMessage("agentPersonalAgentPersonalDeferredCommissionAreaDeferralAmtPct",errorUtil.getMessage("no_amt_per"));
		}
		
		if(FacesUtils.hasErrorMessages())
			return false;
		else 
			return true;
	}
	
	public void rmveTerms()
	{
		try{
			setPayoffType1(" "); 
			setFrequencyCode1(" ");
			setPayoffDefinition1("");
			setPayoffRule1("");
			agentPersonal.setPayoffAmtPct1(0.0);
			setInterestRateCode1(" ");
			setFieldChangeInd(true);
		}catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
		}
	}
		
	public void rmveTerms1()
	{
		try{
			setPayoffType2(" "); 
			setFrequencyCode2(" ");
			setPayoffDefinition2("");
			setPayoffRule2("");
			agentPersonal.setPayoffAmtPct2(0.0);
			setInterestRateCode2(" ");
			setFieldChangeInd(true);
		}catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
		}
	}
	public void rmveTerms2()
	{
		try{
			setDeferralType(" "); 
			setFrequencyCode(" ");
			setDeferralDefinition("");
			agentPersonal.getAgentPersonalDeferredCommissionArea().setDeferralAmtPct(0.0);
			setInterestRateCode(" ");
			setFieldChangeInd(true);
		}catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
		}
	}

	public String processDelete(){
		ServiceParam param = buildServiceParam();
		if (!isUpdateAllowed()) {
			return FacesUtils.getCurrentViewId();
		}
		
		if(getSelectedPanelIndex().equals(PRODUCER_FINANCIAL_ACCOUNT_INDEX_MAINTENANCE))
		{
			prodfaModel = (ProdfaModel)getBean("prodfaModel") ;
			prodfaModel.setCompanyCode(getProdfacompfaModelSelectedObject().getCompanyCode());
			prodfaModel.setProducerId(getProdfacompfaModelSelectedObject().getProducerID());
			prodfaModel.setAgtAcctId(getProdfacompfaModelSelectedObject().getAgentAccountId());
			
			Dists1Model model = (Dists1Model) getBean("dists1Model");
			model.setCompanyCode(prodfaModel.getCompanyCode());
			model.setCredtPyeeAgtId(DAOUtils.getJustifiedString(getProdfacompfaModelSelectedObject().getProducerID().trim(), 10).toUpperCase());
			model.setCredtAgtAcctId(getProdfacompfaModelSelectedObject().getAgentAccountId());
			try {
				List<Dists1Model> list = new ArrayList<Dists1Model>();
				list = ((ProducerAccountsService)getService("producerAccountsService")).getFinancialAccountData(getUserContext(), model);
				if (list != null && list.size() != 0){
					FacesUtils.addErrorMessage(errorUtil.getMessage("financial_acct_exists"));
					return "PRODUCERACCOUNT";
				}
				ProdfaModel newProdfa = ((ProducerAccountsService) getService("producerAccountsService")).selectListFromPRODFA(prodfaModel, getUserContext()).get(0);
				if(newProdfa.getAcctBalPend() > 0.0 || newProdfa.getAcctBalCurr() > 0.0 || newProdfa.getAcctBalPrev() > 0.0){
					FacesUtils.addErrorMessage(baseErrorUtil.getMessage("balance_exists"));
					return "PRODUCERACCOUNT";
				}
				((ProducerAccountsService) getService("producerAccountsService")).deletePRODFA(prodfaModel, getUserContext());
				newProdfa.setUserContext(getUserContext());
				setDateFields(newProdfa);
				AuditManager.audit("DELETE",(PPlusBaseBusinessObject) newProdfa);
				ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord =(ProducerDistFinancialMaintenanceRecord)getBean("producerDistFinancialMaintenanceRecord");
				prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordBefore().setExpandedVsamRecordArea(truncate(newProdfa.recordAreaToString(),RECORD_AREA_LENGTH));
				prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordAfter().setExpandedVsamRecordArea("");
				prodDistFinMaintenanceRecord.setRecordInd(RECORD_IND);
			    ((ProducerAccountsService) getService("producerAccountsService")).delete(param, prodDistFinMaintenanceRecord);
			    // transaction processed successfully
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				setFieldChangeInd(false);
			}
			catch (DataAccessException e) {
				if (e.getCause() instanceof SQLException) {
					String sqlState = ((SQLException) e.getCause()).getSQLState();
					FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				} else {
					e.printStackTrace();
					FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
				}
			}catch (ServiceManagerException e) {
				e.printStackTrace();
				String message = "Error ocurred while processing: " + e.getMessage();
				FacesUtils.addInfoMessage(message);	
			} catch (BusinessException e) {
				e.printStackTrace();
				String message = "Error ocurred while processing: " + e.getMessage();
				FacesUtils.addInfoMessage(message);	
			}
			setProdfacompfaModelSelectedRows("");
			initializeFinancialAccountIndexPage();
		}
		return "PRODUCERACCOUNT";
	}
	
	public String processCancel(){   
	 	if(getSelectedPanelIndex().equals(PRODUCER_FINANCIAL_ACCOUNT_INDEX_MAINTENANCE)){
	 		initializeFinancialAccountMaintPage();
	 		setFieldChangeInd(false);
	 	}
		return "PRODUCERACCOUNT";
	}
	
	private String updateBalances() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
 			agentPersonal.setPayoffType1(payoffType1);
			agentPersonal.setInterestRateCode1(interestRateCode1);
			agentPersonal.setFrequencyCode1(frequencyCode1);
			agentPersonal.setPayoffDefinition1(payoffDefinition1);
			agentPersonal.setPayoffRule1(payoffRule1);
			agentPersonal.setPayoffType2(payoffType2);
			agentPersonal.setInterestRateCode2(interestRateCode2);
			agentPersonal.setFrequencyCode2(frequencyCode2);
			agentPersonal.setPayoffDefinition2(payoffDefinition2);
			agentPersonal.setPayoffRule2(payoffRule2);
			
			agentPersonal.getAgentPersonalDeferredCommissionArea().setDeferralType(deferralType);
			agentPersonal.getAgentPersonalDeferredCommissionArea().setInterestRateCode(interestRateCode);
			agentPersonal.getAgentPersonalDeferredCommissionArea().setFrequencyCode(frequencyCode);
			agentPersonal.getAgentPersonalDeferredCommissionArea().setDeferralDefinition(deferralDefinition);
			
			agentPersonal.setAdvanceInterestRateCode(advanceInterestRateCode);
			getProducerAccountsUpdateBalanceService().update(param, agentPersonal);

			// transaction processed successfully
			setFieldChangeInd(false);
	 		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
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

	private String validateProducerFinancialMaintenancePage() {
		if(prodfaModel.getStatusCd().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("prodfaModelStatusCd",errorUtil.getMessage("no_status"));
		if(prodfaModel.getProcessFreqCode().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("prodfaModelProcessFreqCode",errorUtil.getMessage("no_pay_freq"));
		
		if (prodfaModel.getMinAcctBal() != null) {
			if(prodfaModel.getMinAcctBal()> prodfaModel.getMaxAcctBal()||prodfaModel.getMinAcctBal().equals(prodfaModel.getMaxAcctBal()))
				FacesUtils.addErrorMessage("prodfaModelMinAcctBal",errorUtil.getMessage("MinAccountBal_less"));
		}
		if(FacesUtils.hasErrorMessages())
			return "failure";

		return "success";
	}
	
	private void preSubmitProducerFinancialMaintenancePage(ProdfaModel prodfaModel) {
		
		setDateFields(prodfaModel);
		prodfaModel.setLastChgOperator(getUserContext().getUserId().toUpperCase());
		prodfaModel.setLastChangeDte(new Date(System.currentTimeMillis()));
		
	}
	
	private void setDateFields(ProdfaModel prodfaModel) {
		if(prodfaModel.getLastProcessDate()==null)
			prodfaModel.setLastProcessDate(DateHelper.parseDate("00010101"));
		if(prodfaModel.getLastIntCalcDate()==null)
			prodfaModel.setLastIntCalcDate(DateHelper.parseDate("00010101"));
		if(prodfaModel.getNextIntCalcDate()==null)
			prodfaModel.setNextIntCalcDate(DateHelper.parseDate("00010101"));
	}

	public List<SelectItem> getAddAccountIdOptions() { 

		CompfaModel compfa = (CompfaModel) getBean("compfaModel");
		compfa.setCompanyCode(getUserContext().getCompanyCode());
		compfa.setStatusCd("A");
		List<CompfaModel> compfaList = null;
		try {
			compfaList = ((ProducerAccountsService) getService("producerAccountsService")).selectListFromCOMPFA(compfa, getUserContext());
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

		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem(" ", " "));
		
		if (compfaList != null) {
			for (int i = 0; i < compfaList.size(); i++) {
				CompfaModel cOMPFAModel = (CompfaModel) compfaList.get(i);
				String coreValues = cOMPFAModel.getAgtAcctId();
				String displayValue = cOMPFAModel.getAgtAcctId() + " - "
						+ cOMPFAModel.getAcctAbrevDescrip();
				selectItemsList.add(new SelectItem(coreValues, displayValue));
			}
		}
		
		return selectItemsList;
	}
	
	private boolean isUpdateAllowed() {
		boolean updateAllowed= true;
		CompModel compModel = (CompModel) getBean("compModel");
		compModel.setCompanyCd(((PPlusUserContext)getUserContext()).getCompanyCode());
		try {
			compModel = ((CompanyRulesMaintenanceService) getService("companyRulesMaintenanceService"))
					.getUpdateModeIndicator(buildServiceParam(), compModel);
			if (compModel.getUpdateModeInd() != null && (compModel.getUpdateModeInd().equalsIgnoreCase("D") || compModel.getUpdateModeInd().equalsIgnoreCase("I"))) {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("UPDATE_NOT_ALLOWED"));
				updateAllowed = false;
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

		return updateAllowed;
	}
	
	private static String truncate(String str, 
            int length)
	{
		str = str.trim();
		if (str.length() > length) {
			str = str.substring(0, length - 1);
		}
		return str;
	}
	
	private ProducerAccountsUpdateBalanceService getProducerAccountsUpdateBalanceService() {
		return (ProducerAccountsUpdateBalanceService)getService("producerAccountsUpdateBalanceService");
	}
}