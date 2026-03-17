package com.csc.fsg.life.webapp.pplus.producer;

import static com.csc.fsg.life.webapp.pplus.csvimport.CsvImportCustomBackingBean.DIRECT_NAVIGATION_EVENT_BATCH_ID_KEY;
import static com.csc.fsg.life.webapp.pplus.csvimport.CsvImportCustomBackingBean.IS_NAVIGATING_DIRECTLY_TO_REPORTS_KEY;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.DebtManagementGroupModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.NpadModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.DebtManagementGroupService;
import com.csc.fsg.life.pplus.arch.service.PendingPayService;
import com.csc.fsg.life.pplus.arch.service.ProducerSummaryService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalMiscellaneousDeductions;
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecords;
import com.csc.fsg.life.pplus.producer.bo.ProducerSummaryRecord;
import com.csc.fsg.life.webapp.pplus.organization.DebtManagementGroupCustomBackingBean;
import com.csc.fsg.life.webapp.util.CommandLink;
import com.csc.fsg.life.webapp.util.FacesUtils;

import jakarta.faces.context.FacesContext;
import jakarta.servlet.http.HttpSession;


/* Modifications : PPLUS-1746, T0202, T0199, PPLUS-2492, ENH1148, ENH1331, PPLUS-71, ENH1395 */
/**
 **/
public class ProducerSummaryCustomBackingBean
	extends ProducerSummaryBackingBean
{
	private Producer producer ;
	
	private boolean debtMgmtGroupIdRendered;
	
	List<AprAprpfModel> _aprAprpfModel;
	
	private ProducerPaymentRecords producerPaymentRecords ;

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 * If there is an exception during initialization.
	 */
	public void init()
		throws BusinessException
	{
		if(isInitialized())
			return ;
		
		// Call framework first.
		super.init();

		// Populate presentation-only fields via context.
		producer = ((PPlusUserContext)getUserContext()).getCurrentProducer();
		populatePageElements();

	}	
	
	/**
	 * Delegate to business service for fetch processing of agent record.
	 * @throws BusinessException 
	 */
	private void populatePageElements()
	{
		// Inquire ACR
		AcrModel acrModel = (AcrModel)getBean("acrModel");
		acrModel.setCompanyCode(getUserContext().getCompanyCode());
		acrModel.setAgentId(DAOUtils.getJustifiedString(producer.getProducerId().trim(), 10));
		List<AcrModel> acrRecords = new ArrayList<AcrModel>();
		try {
			acrRecords = getProducerSummaryService().selectListFromACR(acrModel, getUserContext());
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
		// Inquire NPAD
		NpadModel npadModel = (NpadModel)getBean("npadModel");
		npadModel.setCompanyCd(getUserContext().getCompanyCode());
		npadModel.setAgentId(DAOUtils.getJustifiedString(producer.getProducerId().trim(), 10));

		List<NpadModel> npadRecords = new ArrayList<NpadModel>();
		try {
			npadRecords = getProducerSummaryService().inquireNPAD(npadModel, getUserContext());
		}
		catch (DataAccessException e) {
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
		
		ServiceParam param = buildServiceParam();
		AgentPersonal agentPersonal = (AgentPersonal)getBean("agentPersonal");
		ProducerPaymentRecords producerPaymentRecords = (ProducerPaymentRecords)getBean("producerPaymentRecords");
		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		
		try {
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(producer.getProducerId().trim(), 10));
			
			if (((PPlusUserContext) getUserContext()).hasCurrentAgentPersonal(producer.getProducerId().trim()))
				agentPersonal = ((PPlusUserContext) getUserContext()).getCurrentAgentPersonal();
			else
				agentPersonal = getAgentPersonalInfo(getUserContext().getCompanyCode(), producer.getProducerId());
			
			inquiryRequest.setAgentType("A");
			inquiryRequest.setHistoryAgentId(DAOUtils.getJustifiedString(producer.getProducerId().trim(), 10));
			producerPaymentRecords = (ProducerPaymentRecords)((PendingPayService)getService("pendingPayService")).inquire(param, inquiryRequest);
			
		} catch (BusinessException e) {
			for (Iterator iterator = e.getMessages().iterator(); iterator.hasNext();) {
				BusinessMessage messageObj = (BusinessMessage) iterator.next();
				if(messageObj.getCode() == null || !messageObj.getCode().equalsIgnoreCase("C567"))
					FacesUtils.addErrorMessage(messageObj.getMessage());
			}
		}
		
		if(agentPersonal.getSexCode().equalsIgnoreCase("E")) {
			producerName = agentPersonal.getCorporateName();
			taxID = agentPersonal.getCorpTaxNumber(); 
		}
		else if(agentPersonal.getSexCode().equalsIgnoreCase("M") || agentPersonal.getSexCode().equalsIgnoreCase("F")){
				if(agentPersonal.getMprPayNameCode().equalsIgnoreCase("N")){
					producerName = agentPersonal.getCorporateName();
					taxID = agentPersonal.getTaxNumber();
				}
				else{
					producerName = agentPersonal.getFirstName() +" "+ agentPersonal.getMiddleName() +" "+ agentPersonal.getLastName();
					taxID = agentPersonal.getTaxNumber() ;
				}
		}
		pendingPayBalance = new Double(0);	
		calculateEarnings();
		
		primAccountBalance = agentPersonal.getAgentPersonalPayInformation().get(0).getPrimaryAccountBalance();
		pendingAdjustments = agentPersonal.getPendPrimAcctAdjustments();
		if(producerPaymentRecords.getNetPendPayBal().trim().length() == 0)
			pendingPayBalance = pendingPayBalance + new Double(producerPaymentRecords.getNetPendPayBal());
		deferredAccountBalance = agentPersonal.getAgentPersonalDeferredCommissionArea().getAccountBalance();
		outstandingAdvanceBalance = calculateOutstandingAdvanceBalance(agentPersonal);
		deficitAccount1Balance = agentPersonal.getAccountBalance1();
		deficitAccount2Balance = agentPersonal.getAccountBalance2();
		assignmentsInd = agentPersonal.getPayeeInd().equalsIgnoreCase("Y") ? "Y" : "N" ;
		dtccAccountBalance = agentPersonal.getAgentPersonalPayInformation().get(0).getDtccAccountBalance();
		
		if (agentPersonal.getAgentPersonalAchievementArea().size() > 0) {
			if (agentPersonal.getAgentPersonalAchievementArea().get(0).getAchievementCode() == null
					|| agentPersonal.getAgentPersonalAchievementArea().get(0).getAchievementCode().trim().equals(""))
				achievementsInd = "N";
			else
				achievementsInd = "Y" ;
		} else
			achievementsInd = "N" ;
		
		if(npadRecords.size() > 0)
			notesInd = "Y" ;
		else
			notesInd = "N" ;
		
		deductionsInd = "N" ;
		int today = DateHelper.toInt(new Date());
		for (Iterator<AgentPersonalMiscellaneousDeductions> i = agentPersonal.getAgentPersonalMiscellaneousDeductions().iterator(); i.hasNext();)
		{
			AgentPersonalMiscellaneousDeductions deduction = i.next();
			int deductionBeginDate = DateHelper.toInt(deduction.getBeginDeductionDate());
			int deductionEndDate = DateHelper.toInt(deduction.getEndDeductionDate());
			if (today >= deductionBeginDate && today < deductionEndDate) {
				deductionsInd = "Y";
				break;
			}
		}
		distProcessingUsageInd = "N" ;
		for (Iterator<AcrModel> iterator = acrRecords.iterator(); iterator.hasNext();) {
			AcrModel acrObj = iterator.next();
			if(acrObj.getDistTableId().trim().length() > 0)
				distProcessingUsageInd = "Y" ;
		}
		
		 setDebtMgmtGroupNumName(getDebtManagementGroupNumberName(agentPersonal));
	}

	public boolean isDebtMgmtGroupIdRendered() {
		//System.out.println("Value of debtMgmtGroupIdRendered: " + "true");
		return true;
	}

	public CommandLink getdebtMgmtGroupNumNameCommandLink()
	{
		return new CommandLink("navigateToDebtMgmtGroup", this);
	}
	
	private void setProducerPaymentRecords(AprAprpfModel aprAprpfModel) {
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");

		try {
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(aprAprpfModel.getProducerId(), 10));
			inquiryRequest.setAgentType("A");
			inquiryRequest.setHistoryAgentId(DAOUtils.getJustifiedString(aprAprpfModel.getProducerId(), 10));
			producerPaymentRecords = (ProducerPaymentRecords) ((PendingPayService) getService("pendingPayService"))
					.inquire(param, inquiryRequest);

		} catch (BusinessException e) {
			for (Iterator iterator = e.getMessages().iterator(); iterator.hasNext();) {
				BusinessMessage messageObj = (BusinessMessage) iterator.next();
				if (messageObj.getCode() == null || !messageObj.getCode().equalsIgnoreCase("C567"))
					FacesUtils.addErrorMessage(messageObj.getMessage());
			}
		}
		if (producerPaymentRecords == null)
			producerPaymentRecords = (ProducerPaymentRecords) getBean("producerPaymentRecords");
	}


	public void navigateToDebtMgmtGroup()
		throws BusinessException
	{ 
		String[] parts =getDebtMgmtGroupNumName().split("-",2);
		setNumber(parts[0]);
		setName(parts[1]);
		AprAprpfModel model = (AprAprpfModel) getBean("aprAprpfModel");
		model.setCompanyCode(getUserContext().getCompanyCode());
		model.setDebtManagementGroup(parts[0]);

		aprAprpfModel = ((DebtManagementGroupService) getService("debtManagementGroupService"))
				.getProducerDataFromAprAprpf((PPlusUserContext) getUserContext(), model);
		_aprAprpfModel = (List<AprAprpfModel>) aprAprpfModel;
		for (AprAprpfModel _model : _aprAprpfModel) {
			setProducerPaymentRecords(_model);
			_model.setNetPendPayBal(producerPaymentRecords.getNetPendPayBal());
			if (!(Double.parseDouble(_model.getPrimaryBalance()) < 0))
				_model.setDeficitBalanceBegan(null);

		}
		FacesUtils.removeSessionAttribute("ProducerSummary");
		setPage("DebtManagementGroupsProducerPage");
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null, "DebtManagementGroupsProducerPage");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	public String backToSummary() {	
			setPage("ProducerSummary");
			return "SUMMARY";
	}
	
	public String backToIndex()
	{
	setPage("DebtManagementGroupsSearch");
	return "DebtManagementGroupsSearch";
	}
	
	/**
	 * Delegate to business service to calculate the earnings.
	 */
	private void calculateEarnings() {	
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(producer.getProducerId().trim(), 10));
			inquiryRequest.setTranslNumber("");
			ProducerSummaryRecord summaryRecord;
			try {
				summaryRecord = (ProducerSummaryRecord)((ProducerSummaryService)getService("producerSummaryService")).inquireProducerSummaryRecord(param, inquiryRequest);
				if(summaryRecord != null) {
					for(int i=0;i<summaryRecord.getProducerSummaryRecordFinancialAmounts().size();i++) {
						if	(summaryRecord.getProducerSummaryRecordFinancialAmounts().get(i).getFinancialAmountType().equalsIgnoreCase("1000500019"))
							currentYearEarnings=summaryRecord.getProducerSummaryRecordFinancialAmounts().get(i).getFinancialAmount();
						if	(summaryRecord.getProducerSummaryRecordFinancialAmounts().get(i).getFinancialAmountType().equalsIgnoreCase("1000500020"))
						priorYearEarnings=summaryRecord.getProducerSummaryRecordFinancialAmounts().get(i).getFinancialAmount();
						if (summaryRecord.getProducerSummaryRecordFinancialAmounts().get(i).getFinancialAmountType().equalsIgnoreCase("1000500023"))
							pendingPayBalance = summaryRecord.getProducerSummaryRecordFinancialAmounts().get(i).getFinancialAmount();
					}
				}
				
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
			}
		} catch (BusinessObjectException e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}
	}
		
	/**
	 * @return Net value of outstanding advance balance.
	 */
	private Double calculateOutstandingAdvanceBalance(AgentPersonal producer) {
		double balance = 0d;
		balance += producer.getAdvanceBalance().doubleValue();
		balance += producer.getPendingAdvanceBalance().doubleValue();
		balance -= producer.getPendingAdvanceCredits().doubleValue();

		return new Double(balance);
	}
	
	private String getDebtManagementGroupNumberName(AgentPersonal agentPersonal) {
		DebtManagementGroupModel model = (DebtManagementGroupModel) getBean("debtManagementGroupModel");
		model.setCompanyCode(agentPersonal.getCompanyCode());
		model.setDebtManagementGroup(agentPersonal.getDebtMgmtGroupNum().toString());
		try {
			model = getProducerSummaryService().getDebtManagementGroupName((PPlusUserContext) getUserContext(), model);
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
		if (model != null) {
			return agentPersonal.getDebtMgmtGroupNum().toString() + "-" + model.getDebtManagementGroupName();
		}
		return null;
	}

	/**
	 * Overrides the method of ProcudcerSummaryBackingBean
	 * to align the text of currency datatype field to left.
	 */
	@Override
	public String getAprAprpfModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-center,");
		buf.append("list-column-center,");
		buf.append("list-column-center,");
		buf.append("list-column-center,");
		buf.append("list-column-center,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	
}
