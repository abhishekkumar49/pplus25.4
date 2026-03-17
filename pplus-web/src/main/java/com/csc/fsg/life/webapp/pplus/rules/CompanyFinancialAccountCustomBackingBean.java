package com.csc.fsg.life.webapp.pplus.rules;

import java.sql.Date;
import java.sql.SQLException;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.CompfaModel;
import com.csc.fsg.life.pplus.arch.service.CompanyFinancialAccountService;
import com.csc.fsg.life.pplus.arch.service.CompanyRulesMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0202, T0199 */

public class CompanyFinancialAccountCustomBackingBean extends
		CompanyFinancialAccountIndexBackingBean{

	CompfaModel compFa;
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public CompanyFinancialAccountCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.rules.CompanyFinancialAccountCustom");
	}
	
	public void init()throws BusinessException {

		boolean isInitialized = isInitialized();
		if (!isInitialized) {
			super.init();
			/**
			 * To avoid rendering of unwanted Summary Bar, clear context
			 */
			((PPlusUserContext)getUserContext()).clearContext();		
			setPage("CompanyFinancialAccountIndex");
		}
			
		if(getPage().equalsIgnoreCase("CompanyFinancialAccountIndex")){
			CompfaModel compFa = (CompfaModel) getBean("compfaModel");
			compFa.setCompanyCode(getUserContext().getCompanyCode());
			compfaModel= ((CompanyFinancialAccountService) getService("companyFinancialAccountService")).selectListFromCOMPFA(compFa, getUserContext());
			setCompfaModelSelectedRows("");
		}else if(getPage().equalsIgnoreCase("CompanyFinancialAccountMaintenance")){
			compFa = getCompfaModelSelectedObject();
			if(compFa==null){
				setDetailMode("ADD");
				compFa = (CompfaModel) getBean("compfaModel");
				compFa.setCompanyCode(getUserContext().getCompanyCode());
			}else{
				setFields();
			}
		}
	}
	
	private void setFields() {
		setAcctAbrevDescrip(compFa.getAcctAbrevDescrip());
		setAcctDescrip(compFa.getAcctDescrip());
		setAcctTypeCode(compFa.getAcctTypeCode());
		setAgtAcctId(compFa.getAgtAcctId());
		setLastChangeDte(compFa.getLastChangeDte());
		setLastChgOperator(compFa.getLastChgOperator());
		setProcessFreqCode(compFa.getProcessFreqCode());
		setStatusCd(compFa.getStatusCd());
	}

	public String processMaintain(){
		setDetailMode("UPDATE");
		setPage("CompanyFinancialAccountMaintenance");
		return page;
	}
	
	public String processAdd(){
		resetMain();
		setPage("CompanyFinancialAccountMaintenance");
		return page;
	}
	
	private void resetMain() {
		setCompfaModelSelectedRows("");
		compFa = (CompfaModel) getBean("compfaModel");
		setAcctAbrevDescrip("");
		setAcctDescrip("");
		setAcctTypeCode("");
		setAgtAcctId("");
		setLastChangeDte(null);
		setLastChgOperator("");
		setProcessFreqCode("");
		setStatusCd("");
	}

	public String backBtnClick(){
		setCompfaModelSelectedRows("");
		setPage("CompanyFinancialAccountIndex");
		return "CompanyFinancialAccountIndex";
	}
	
	public String processSubmit(){
		if(!isUpdateAllowed()){
			return FacesUtils.getCurrentViewId();
		}
		String result;
		result = validate();
		if(result.equalsIgnoreCase("failure"))
			return "failure";
		
		try{
			if(getCompfaModelSelectedObject()!=null){				
				((CompanyFinancialAccountService) getService("companyFinancialAccountService")).updateCOMPFA(compFa, getUserContext());
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			}else{
				((CompanyFinancialAccountService) getService("companyFinancialAccountService")).insertCOMPFA(compFa, getUserContext());
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			}
			compFa = (CompfaModel) getBean("compfaModel");
			setPage("CompanyFinancialAccountIndex");
			setFieldChangeInd(false);
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
			return "failure";
		} catch(Exception e){
			e.printStackTrace();
		}
		return page;
	}
	
	private String validate() {
		
		if(getAcctTypeCode().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("acctTypeCode",errorUtil.getMessage("invalid_acc_type"));
		if(getAgtAcctId()==null || getAgtAcctId().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("agtAcctId",errorUtil.getMessage("invalid_acc_id"));
		if(getAcctDescrip()==null || getAcctDescrip().trim().equalsIgnoreCase(""))
		  FacesUtils.addErrorMessage("acctDescrip",errorUtil.getMessage("invalid_acc_desc"));
		if(getStatusCd().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("statusCd",errorUtil.getMessage("invalid_status"));
		if(getProcessFreqCode().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("processFreqCode",errorUtil.getMessage("invalid_pay_freq"));
		
		if(FacesUtils.hasErrorMessages())
			return "failure";
		else{
			compFa.setAcctAbrevDescrip(getAcctAbrevDescrip());
			compFa.setAcctDescrip(getAcctDescrip());
			compFa.setLastChangeDte(new Date(System.currentTimeMillis()));
			compFa.setLastChgOperator(getUserContext().getUserId().toUpperCase());
			compFa.setAcctTypeCode(getAcctTypeCode());
			compFa.setProcessFreqCode(getProcessFreqCode());
			compFa.setAgtAcctId(getAgtAcctId());
			compFa.setStatusCd(getStatusCd());
		}
		return "success";
	}

	public String processDelete(){
		return "CompanyFinancialAccountIndex";
	}

	public String processCancel(){
		return "CompanyFinancialAccountMaintenance";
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
}
