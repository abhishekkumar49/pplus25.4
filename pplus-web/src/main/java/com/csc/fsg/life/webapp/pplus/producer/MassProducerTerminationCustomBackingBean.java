package com.csc.fsg.life.webapp.pplus.producer;

import static com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.REPORT_EFF_DATE;
import static com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.REPORT_PRODUCERS_WITH_NO_ACTIVE_ACRS;
import static com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.REPORT_SELECTED_ACRS;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import jakarta.faces.event.PhaseId;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.MassTermIndex;
import com.csc.fsg.life.pplus.arch.bo.MassTermIndexImpl;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.bo.MprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.MassTerminationRecord;
import com.csc.fsg.life.pplus.producer.bo.MassTerminationRecordAgentIdList;
import com.csc.fsg.life.pplus.producer.copyobject.MassTerminationRecordAgentIdListCopyObject;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/**
 *  Modification ENH905B, PPREL14-859, ENH1154, PPLUS-1521, T0202, T0199, ENH1267, PPLUS-2495, PPLUSDEV-5663, PPLUSDEV-8505,PPLUSDEV-18874
 */

public class MassProducerTerminationCustomBackingBean extends
MassProducerTerminationBackingBean {
	
	private FacesErrorUtil errorUtil = null;
	private static String treeState;
	private static String treeSeries;
	private static String treeTermDate;
	private Timestamp timeStampFinra;
	
	/**
	 * Default constructor.
	 */
	public MassProducerTerminationCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.MassProducerTerminationCustom");
	}

	public void init()
	throws BusinessException
	{
		// Call framework first.
		if (isInitialized())
			return;
		
		massTerminationRecord = (MassTerminationRecord)getBean("massTerminationRecord");
		
		super.init();
		massTerminationRecord.setTerminationDate(new Date());
	}
	
	
	/**
	 * Validates the user entry before submit
	 * @return
	 */
	private Boolean validate()
	{	
		int flag=0;
		MassTermIndex massTermIndexObj=new MassTermIndexImpl();
		for(int i=0;i<getMassTermIndex().size();i++){
			massTermIndexObj=(MassTermIndex) getMassTermIndex().get(i);
			if(massTermIndexObj.getLastChangeOperator()==true)
				flag++;
			}
		
		if(flag==0)
			FacesUtils.addErrorMessage(errorUtil.getMessage("No_Record_Selected"));
		
		if(massTerminationRecord.getTerminationAction().equalsIgnoreCase("0"))
			FacesUtils.addErrorMessage("massTerminationRecordTerminationAction",errorUtil.getMessage("No_Action"));
		
		if(massTerminationRecord.getTerminationDate()==null)
			FacesUtils.addErrorMessage("massTerminationRecordTerminationDate",errorUtil.getMessage("No_TermDate"));
		
		if(massTerminationRecord.getTerminationAction().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("massTerminationRecordTerminationAction",errorUtil.getMessage("No_TermAction"));
		
		if(massTerminationRecord.getTerminationReason().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("massTerminationRecordTerminationReason",errorUtil.getMessage("No_TermReason"));
			
		AcrModel acrMod = (AcrModel)getBean("acrModel");
		try {
			acrMod.init(getUserContext());
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
		if(massTerminationRecord.getRevertToAgentId()!=null&&
				massTerminationRecord.getRevertToAgentId().trim().length()!=0
				&&massTerminationRecord.getRevertToAgentProfile()!=null&&
				massTerminationRecord.getRevertToAgentProfile().trim().length()!=0)
		{
			acrMod.setAgentId(DAOUtils.getJustifiedString(massTerminationRecord.getRevertToAgentId()
				.trim().toUpperCase(), 10));
			acrMod.setAgentProfile(massTerminationRecord.getRevertToAgentProfile());
			
			acrMod.setCompanyCode(getUserContext().getCompanyCode());
			
			try {
				List<AcrModel> acrList= getMassProducerTerminationService().selectListFromACR(acrMod,getUserContext() ); 
				if(acrList.size()==0)
					FacesUtils.addErrorMessage( errorUtil.getMessage("No_Profile"));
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
	
		return FacesUtils.hasErrorMessages();
	}
	
	private String getApptIndicator(String companyCode) {
		CompModel compModel = (CompModel) getBean("compModel");
		compModel.setCompanyCd(companyCode);
		try {
			compModel = getMassProducerTerminationService().getAppointmentIndicator((PPlusUserContext) getUserContext(), compModel);
			if (compModel != null && compModel.getApptInd() != null) {
				return compModel.getApptInd();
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
		
	/**
	 * Submits the transaction
	 * @return
	 * @throws BusinessException 
	 * @throws DataAccessException 
	 */
	public String processSubmit() throws DataAccessException, BusinessException
	{	
		if(getMassTerminationRecord().getRevertToInd().equalsIgnoreCase("H")||getMassTerminationRecord().getRevertToInd().equalsIgnoreCase("S"))
		{
			getMassTerminationRecord().setRevertToAgentId("");
			getMassTerminationRecord().setRevertToAgentProfile("");
		}

		if(!validate()) {
			MassTermIndex massTermIndexObj=new MassTermIndexImpl();
			massTerminationRecord.getMassTerminationRecordAgentIdList().clear();
			
			for(int i=0;i<getMassTermIndex().size();i++){
				massTermIndexObj=(MassTermIndex) getMassTermIndex().get(i);
			   try{
					if(massTermIndexObj.getLastChangeOperator() == true) {
						MassTerminationRecordAgentIdList massTerminationRecordList = new MassTerminationRecordAgentIdListCopyObject();
						massTerminationRecordList.setCompanyCd(massTermIndexObj.getCompany());
						massTerminationRecordList.setAgentId(DAOUtils.getJustifiedString(massTermIndexObj.getProducerId()
								.trim().toUpperCase(), 10));
						massTerminationRecord.getMassTerminationRecordAgentIdList().add(massTerminationRecordList);
					 }
				}catch (BusinessException e) {
					e.printStackTrace();
					FacesUtils.addErrorMessages(e);
				}catch (Exception e) {
						e.printStackTrace();
				}
			}
			massTerminationRecord.setCompanyCode(((PPlusUserContext)getUserContext()).getCompanyCode());
			massTerminationRecord.setTerminateDownlineSw(getDownlineStatus());
			massTerminationRecord.setRecoupSw(getRecoupStatus());
			massTerminationRecord.setReversionOverrideSw(getReversionStatus());
			massTerminationRecord.getMassTerminationRecordAgentIdList().get(0).setAgentId(DAOUtils.getJustifiedString(
					massTerminationRecord.getMassTerminationRecordAgentIdList().get(0).getAgentId().trim().toUpperCase(),10));
			massTerminationRecord.setRevertToAgentId(
					DAOUtils.getJustifiedString(massTerminationRecord.getRevertToAgentId().trim().toUpperCase(), 10));
			setDownlineStatus("");
			setRecoupStatus("");
			setReversionStatus("");
			if(massTerminationRecord.getTerminationAction().equalsIgnoreCase("2"))
			{
				massTerminationRecord.setRevertToInd("S");
			}
					
			ServiceParam param = buildServiceParam();
					
			try {
				getMassProducerTerminationService().update(param, massTerminationRecord);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				
			}  catch (ServiceManagerException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
		        saveMessages();
		        return "failure";
			} catch (BusinessException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
		        saveMessages();
		        return "failure";
			} catch (Exception e) {
				e.printStackTrace();
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
	            saveMessages();
	            return "failure";
			}
			FacesUtils.resetManagedBean("MassProducerTerminationBackingBean");
			return "MASS_TERMINATION";//return "success";
		}
		else return "failure";
	}
	
	/**Invoked when Cancel button is pressed.Resets the bean.
	 * 
	 * @return
	 */
	public String processCancel()
	{
		FacesUtils.resetManagedBean("MassProducerTerminationBackingBean");
		return "MASS_TERMINATION";
	}
	
	/**
	 * Populates the radio button
	 */
	public List<SelectItem> getSearchTypeOptions()
	{	
		List<String> searchOptions = new ArrayList<String>();
		searchOptions.add("Tax ID");
		searchOptions.add("Producer ID");
		return SelectHelper.setUpSelectItem(searchOptions);
	}
	
	/**
	 * Validates the user's entry when the search button is pressed
	 * @return
	 * @throws BusinessException 
	 * @throws DataAccessException 
	 */
	private Boolean validateSearch()
	{
		//if either of the taxId or ProducerId is not entered 
		if(((getAgentId()!=null&&getAgentId().trim().length()==0)) &&((getMasterAgentId()!=null&&getMasterAgentId().trim().length()==0)))
			FacesUtils.addErrorMessage( errorUtil
							.getMessage("No_Tax/Producer"));
		if(getMasterAgentId()!=null&&getMasterAgentId().trim().length()==10)
			FacesUtils.addErrorMessage("masterAgentId", errorUtil
					.getMessage("9DigitTaxId"));
		if(getSearchType()!=null){
		if(getSearchType().equalsIgnoreCase("Tax Id"))
			setAgentId("");
		else if(getSearchType().equalsIgnoreCase("Producer Id"))
			setMasterAgentId("");
		}
		
		AprModel requestData = (AprModelImpl)getBean("aprModel");
		if(getAgentId()!=null &&getAgentId()!=null&&getAgentId().trim().length()!=0){
		requestData.setCompanyCode(((PPlusUserContext) getUserContext()).getCompanyCode());
		requestData.setAgentId(DAOUtils.getJustifiedString(getAgentId()
				.trim().toUpperCase(), 10));
		
			try {
				AprModel aprModel=getMassProducerTerminationService().inquireAPRByCompanyCodeAgentId(requestData,(PPlusUserContext)getUserContext());
				if (aprModel==null)
					FacesUtils.addErrorMessage( errorUtil.getMessage("No_Agent"));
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
		
		if(getMasterAgentId()!=null&&getMasterAgentId().trim().length()!=0){	
			String taxId="";
			taxId=getMasterAgentId();
			
			MprModel requestMprData = (MprModelImpl)getBean("mprModel");
			requestMprData.setMstrAgentId(DAOUtils.getJustifiedString(taxId
					.trim().toUpperCase(), 10));
			requestMprData.setMstrCompanyCode("TCC");
			
			try {
				List <MprModel>list =getMassProducerTerminationService().inquireMPR(requestMprData,(PPlusUserContext)getUserContext());
				if(list.size()==0)
					FacesUtils.addErrorMessage( errorUtil.getMessage("No_Agent"));
				else{
				requestData.setMstrCompanyCode("TCC");
				requestData.setMstrAgentId(DAOUtils.getJustifiedString(taxId
						.trim().toUpperCase(), 10));
				
				List<AprModel> aprList= getMassProducerTerminationService().selectListFromAPR(getUserContext(), requestData); 
				if(aprList.size()==0)
					FacesUtils.addErrorMessage( errorUtil.getMessage("No_Agent"));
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
		}
		return FacesUtils.hasErrorMessages();
	}
	
	/**
	 * Invoked when search button is pressed.It inquires the producer's record
	 */
	public void processSearch()
	{
		try {
			setSelectAll(false);
			String aprStatus="";
			String acrStatus="";
			if (!validateSearch()) {
				massTermIndex.clear();
				
				if(getSearchType().equalsIgnoreCase("Tax Id"))
					setAgentId("");
				else if(getSearchType().equalsIgnoreCase("Producer Id"))
					setMasterAgentId("");
				
				PPlusUserContext context = (PPlusUserContext) getUserContext();
				Producer producer = context.getCurrentProducer();
				
				AprModel requestData = (AprModelImpl)getBean("aprModel");
				//Code for AgentId search
				if(getAgentId()!=null && getAgentId().trim().length()!=0){
					
					requestData.setCompanyCode(((PPlusUserContext) getUserContext()).getCompanyCode());
					requestData.setAgentId(DAOUtils.getJustifiedString(getAgentId()
						.trim().toUpperCase(), 10));
					
					AprModel aprModel = null;
					try {
						aprModel=getMassProducerTerminationService().inquireAPRByCompanyCodeAgentId(requestData,(PPlusUserContext)getUserContext());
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
				if(aprModel!=null)
					if(aprModel.getAgentStatus().trim().equalsIgnoreCase("T"))
						aprStatus="T"; else aprStatus="A";
				double advBal=0.0;
				AcrModel acrMod = (AcrModel)getBean("acrModel");
				acrMod.setAgentId(DAOUtils.getJustifiedString(getAgentId()
						.trim().toUpperCase(), 10));
				
				
				acrMod.setCompanyCode(getUserContext().getCompanyCode());
				List<AcrModel> acrList = null;
				try {
					acrList= getMassProducerTerminationService().selectListFromACR(acrMod,getUserContext()); 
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
				
				if(acrList != null && acrList.size()!=0){
					int flag=0;
					for (int i=0;i<acrList.size();i++)
					{
						try {
							if(acrList.get(i).getTerminationDte().compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd"))==0)
								flag++;
						} catch (ParseException e) {
							e.printStackTrace();
						}
					}
					if (flag==0)acrStatus="T";else if(flag>0)acrStatus="A";
				}
				
				if(aprModel!=null){
					/*if((acrList.size()==0&&aprStatus.equalsIgnoreCase("A"))//
						||(acrStatus.equalsIgnoreCase("T")&&aprStatus.equalsIgnoreCase("A"))
						||(aprStatus.equalsIgnoreCase("T")&&acrStatus.equalsIgnoreCase("A"))
						||(aprStatus.equalsIgnoreCase("A")&&aprStatus.equalsIgnoreCase("A")))
					{*/
						MassTermIndex massTermIndexObj=new MassTermIndexImpl();
						massTermIndexObj.setProducerId(aprModel.getAgentId());
						massTermIndexObj.setStatus(aprModel.getAgentStatus());
					 advBal=(aprModel.getAdvanceBalance())+(aprModel.getPendingAdvBal())-(aprModel.getPendingAdvCr());
						massTermIndexObj.setAdvanceBalance(advBal);
						massTermIndexObj.setCompany(aprModel.getCompanyCode());
						massTermIndex.add(massTermIndexObj);
					//}
				}
				
				}
				// Code for TaxId search
				String taxId="";
				if(getMasterAgentId()!=null && getMasterAgentId().trim().length()!=0)
				{
					taxId=getMasterAgentId();
					
					requestData.setMstrCompanyCode("TCC");
					requestData.setMstrAgentId(DAOUtils.getJustifiedString(taxId
							.trim().toUpperCase(), 10));
					
					List<AprModel> aprList = null;
					try {
						aprList= getMassProducerTerminationService().selectListFromAPR(getUserContext(), requestData);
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
					 
					if(aprList != null && aprList.size()!=0){
						for(int i=0;i<aprList.size();i++){
							
						// Show all Producers irrespective of their APR and ACR Status
							/*String acrStat="";
							String aprStat="";
							String ProducerId=aprList.get(i).getAgentId();
							if(aprList.get(i).getAgentStatus().equalsIgnoreCase("T"))
								aprStat="T"; else aprStat="A";
					
							
							AcrModel acrModel = (AcrModel)getBean("acrModel");
							acrModel.setAgentId(DAOUtils.getJustifiedString(ProducerId
									.trim().toUpperCase(), 10));
							
							
							acrModel.setCompanyCode(getUserContext().getCompanyCode());
							List<AcrModel> acrList= ((ClassicSearchService) getService("classicSearchService")).selectListFromACR(acrModel,getUserContext() ); 
						
							if(acrList.size()!=0){
								int flag=0;
								for (int j=0;j<acrList.size();j++)
								{
									try {
										if(acrList.get(j).getTerminationDte().compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd"))==0)
											flag++;
									} catch (ParseException e) {
										e.printStackTrace();
									}
								}
								if (flag==0)acrStat="T";else if(flag>0)acrStat="A";
							}*/
							
							/*if((acrList.size()==0&&aprStat.equalsIgnoreCase("A"))//
									||(acrStat.equalsIgnoreCase("T")&&aprStat.equalsIgnoreCase("A"))
									||(aprStat.equalsIgnoreCase("T")&&acrStat.equalsIgnoreCase("A"))
									||(aprStat.equalsIgnoreCase("A")&&acrStat.equalsIgnoreCase("A")))
								{*/
								MassTermIndex massTermIndexObj=new MassTermIndexImpl();
								massTermIndexObj.setProducerId(aprList.get(i).getAgentId());
								massTermIndexObj.setStatus(aprList.get(i).getAgentStatus());
								double advBal=aprList.get(i).getAdvanceBalance()+aprList.get(i).getPendingAdvBal()-aprList.get(i).getPendingAdvCr();
								massTermIndexObj.setAdvanceBalance(advBal);
								massTermIndexObj.setCompany(aprList.get(i).getCompanyCode());
								massTermIndex.add(massTermIndexObj);
								//}
							/*aprStat="";
							acrStat="";*/
						}
					}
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
	
	public void selectAllChanged(ValueChangeEvent event) throws BusinessObjectException {
		
		if(event.getPhaseId()==PhaseId.ANY_PHASE){
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		}
		if(event.getPhaseId()==PhaseId.UPDATE_MODEL_VALUES){

			if (event.getNewValue() != null
					&& !event.getNewValue().toString().trim().equalsIgnoreCase("")) {
				
				if(event.getNewValue().equals(true))
				{ 
					Set<String> selectedCompanies = new HashSet<String>();
					for(int i=0;i<getMassTermIndex().size();i++) {
						((MassTermIndex)massTermIndex.get(i)).setLastChangeOperator(true);
						selectedCompanies.add(((MassTermIndex) massTermIndex.get(i)).getCompany());
					}
					
					setAppointmentIndicatorForSelectedRecords(selectedCompanies);
				}
				if(event.getOldValue().equals(true)&&event.getNewValue().equals(false))
				{
					apptInd = "";
					for(int i=0;i<getMassTermIndex().size();i++)
						((MassTermIndex)massTermIndex.get(i)).setLastChangeOperator(false);
				}
			}
		}
	}
	
	public void onTermActionChange(ValueChangeEvent event) throws BusinessObjectException {
		if(event.getPhaseId()==PhaseId.ANY_PHASE){
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		}
	}
	
	public void onCheckboxChanged(ValueChangeEvent event)
			throws BusinessObjectException {

		if (event.getPhaseId() == PhaseId.ANY_PHASE) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		}
		if (event.getPhaseId() == PhaseId.UPDATE_MODEL_VALUES) {
			boolean allChecked = true;
			Set<String> selectedCompanies = new HashSet<String>();
			for (int i = 0; i < getMassTermIndex().size(); i++) {
				if (!((MassTermIndex) massTermIndex.get(i)).getLastChangeOperator()) {
					allChecked = false;
				} else if (((MassTermIndex) massTermIndex.get(i)).getLastChangeOperator()) {
					selectedCompanies.add(((MassTermIndex) massTermIndex.get(i)).getCompany());
				}
			}
			if(allChecked)
				setSelectAll(true);
			else 
				setSelectAll(false);
			
			setAppointmentIndicatorForSelectedRecords(selectedCompanies);
		}
		
	}
	
	private void setAppointmentIndicatorForSelectedRecords(Set<String> selectedCompanies) {
		apptInd = "";
		for (String company : selectedCompanies) {
			if (getApptIndicator(company).equals("A")) { // Across All Companies
				apptInd = "A";
				break;
			}
		}
	}
	
	/**
	 * Invoked when Print Entire Hierarchy button is pressed.
	 */
	public void processPrintEntireHierarchy() {
		setIsPrintEntireHierarchy("Y");
		List<AcrHindexModel> selectedACRs = new ArrayList<AcrHindexModel>();
		List<String> agents = new ArrayList<String>();
		
		for (int i = 0; i < getMassTermIndex().size(); i++) {
			MassTermIndex massTermIndexObj = (MassTermIndex) getMassTermIndex().get(i);
				if (massTermIndexObj.getLastChangeOperator() == true) {
					List<AcrHindexModel> acrHindexModelList = fetchActiveAgreementsOnMassTermDate(massTermIndexObj, agents);
					if(acrHindexModelList != null && acrHindexModelList.size() > 0) {
						selectedACRs.addAll(acrHindexModelList);
					}
				}
		}
		
		// Put report input parameters in user context, for the report generator
		// to access.
		PPlusUserContext userContext = (PPlusUserContext)getUserContext();
		
		// Build report input parameters.
		HashMap<String, Object> parameterMap = new HashMap<String, Object>();
		parameterMap.put(REPORT_SELECTED_ACRS, selectedACRs);
		parameterMap.put(REPORT_EFF_DATE, massTerminationRecord.getTerminationDate());
		parameterMap.put(REPORT_PRODUCERS_WITH_NO_ACTIVE_ACRS, agents);

		userContext.setUserData(parameterMap);
		
	}
	
	/**
	 * @param massTermIndexObj
	 * @param agents
	 *            Contains the list of agents which don't have any active ACRs
	 * @return list of the agreements, which are active on the entered Mass
	 *         termination date, of a selected agent.
	 */
	private List<AcrHindexModel> fetchActiveAgreementsOnMassTermDate(MassTermIndex massTermIndexObj, List<String> agents) {
		// delegate to business service for fetch processing
		List<AcrHindexModel> acrHindexModelList = null;
		try {
			AcrHindexModel acrHindexMod = (AcrHindexModel) getBean("acrHindexModel");
			acrHindexMod.init(getUserContext());

			acrHindexMod.setAgentId(DAOUtils.getJustifiedString(massTermIndexObj.getProducerId(), 10));
			acrHindexMod.setCompanyCode(massTermIndexObj.getCompany());
			acrHindexMod.setRecordType("CX");
			try {
				acrHindexModelList = getMassProducerTerminationService().inquireACRHINDEX(acrHindexMod, getUserContext());
			} catch (DataAccessException e) {
                if (e.getCause() instanceof SQLException) {
                    String sqlState = ((SQLException) e.getCause()).getSQLState();
                    FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
                } else {
                    e.printStackTrace();
                    FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
                }
			}
			
			// Remove the agreements which are not active on the entered Mass Termination date.
			if(acrHindexModelList != null && acrHindexModelList.size() > 0) {
				for (Iterator iterator = acrHindexModelList.iterator(); iterator .hasNext();) {
					AcrHindexModel acrHindexModel = (AcrHindexModel) iterator.next();
					acrHindexModel.setCompanyCode(massTermIndexObj.getCompany());
					
					if (((acrHindexModel.getEffectiveDte() != null
							&& acrHindexModel.getEffectiveDte().after(massTerminationRecord.getTerminationDate()))
							|| (acrHindexModel.getTerminationDte() != null && acrHindexModel.getTerminationDte()
									.before(massTerminationRecord.getTerminationDate())))) {
						iterator.remove();
					}
				}
			}
			if(acrHindexModelList == null || acrHindexModelList.size() == 0) {
				// Add the Agent ID whose don't have any active ACRs
				agents.add(massTermIndexObj.getProducerId());
			}
		} catch (BusinessException e) {
			e.printStackTrace();
			String errorCode = ((BusinessMessage) (e.getMessages().get(0))).getCode();
			if (errorCode == null || !errorCode.equalsIgnoreCase("C050"))
				FacesUtils.addErrorMessages(e);
		} catch (Exception e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
		}
		
		return acrHindexModelList;
	}
	
}
