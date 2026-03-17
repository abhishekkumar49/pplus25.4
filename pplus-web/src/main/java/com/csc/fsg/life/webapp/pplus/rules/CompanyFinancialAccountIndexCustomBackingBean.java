package com.csc.fsg.life.webapp.pplus.rules;

import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.CompfaModel;
import com.csc.fsg.life.pplus.arch.bo.Dists1Model;
import com.csc.fsg.life.pplus.arch.bo.Dists1ModelImpl;
import com.csc.fsg.life.pplus.arch.dao.Dists1DAOImpl;
import com.csc.fsg.life.pplus.arch.service.CompanyFinancialAccountIndexService;
import com.csc.fsg.life.pplus.arch.service.CompanyFinancialAccountService;
import com.csc.fsg.life.pplus.arch.service.CompanyRulesMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.ProducerDistributionTableIndexService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: PP1402-13, T0202, T0199 ,PPLUSDEV-4043*/

public class CompanyFinancialAccountIndexCustomBackingBean extends
		CompanyFinancialAccountIndexBackingBean{

	CompfaModel compFa;
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public CompanyFinancialAccountIndexCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.rules.CompanyFinancialAccountIndexCustom");
	}
	
	public void init()throws BusinessException {

		boolean isInitialized = isInitialized();
		if (!isInitialized) {

			/**
			 * To avoid rendering of unwanted Summary Bar, clear context
			 */
			((PPlusUserContext)getUserContext()).clearContext();		
			super.init();
			setPage("CompanyFinancialAccountIndex");
		}
			
		if(getPage().equalsIgnoreCase("CompanyFinancialAccountIndex")){
			CompfaModel compFa = (CompfaModel) getBean("compfaModel");
			compFa.setCompanyCode(getUserContext().getCompanyCode());
			compfaModel= ((CompanyFinancialAccountIndexService) getService("companyFinancialAccountIndexService")).selectListFromCOMPFA(compFa, getUserContext());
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
		setDebitCreditInd(compFa.getDebitCreditInd());
		setMinAcctBal(compFa.getMinAcctBal());
		setMaxAcctBal(compFa.getMaxAcctBal());
		//Begin *** abansal21
		setEarningsImpactedInd(compFa.getEarningsDirInd());
		//End *** abansal21
		//setAccountType(compFa.getAcctTypeCode());
		
	}

	public String processMaintain(){
		setDetailMode("UPDATE");
		setPage("CompanyFinancialAccountMaintenance");
		setAccountType(getCompfaModelSelectedObject().getAcctTypeCode());
		return "CompanyFinancialAccountMaintenance";
	}
	
	public String processAdd(){
		resetMain();
		setDetailMode("ADD");
		setPage("CompanyFinancialAccountMaintenance");
		return "CompanyFinancialAccountMaintenance";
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
		setDebitCreditInd("");
		setMinAcctBal(null);
		setMaxAcctBal(null);
		setEarningsImpactedInd("");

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
				compFa.setAgtAcctId(DAOUtils.getJustifiedString(compFa.getAgtAcctId().trim().toUpperCase(), 6));
				((CompanyFinancialAccountIndexService) getService("companyFinancialAccountIndexService")).updateCOMPFA(compFa, getUserContext());
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			}else{
				compFa.setAgtAcctId(DAOUtils.getJustifiedString(compFa.getAgtAcctId().trim().toUpperCase(), 6));
				((CompanyFinancialAccountIndexService) getService("companyFinancialAccountIndexService")).insertCOMPFA(compFa, getUserContext());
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
		/*String s="10";
		int b= Integer.parseInt(s);
		Double d=new Double(b);
		Double e=(double)Integer.parseInt("87");*/
		
		//Begin *** abansal21 *** sets the default value of min and max account balance
		if(getDetailMode().equalsIgnoreCase("ADD"))
		{
			if(getAcctTypeCode().equalsIgnoreCase("P")||getAcctTypeCode().equalsIgnoreCase("A")||getAcctTypeCode().equalsIgnoreCase("N"))
				compFa.setMinAcctBal(new Double(-999999999.99));
			
			else if (getAcctTypeCode().equalsIgnoreCase("D"))
				compFa.setMinAcctBal(new Double(0.00));
			if(getAcctTypeCode().equalsIgnoreCase("P")||getAcctTypeCode().equalsIgnoreCase("D"))
				compFa.setMaxAcctBal(new Double(999999999.99));
			else if(getAcctTypeCode().equalsIgnoreCase("A")||getAcctTypeCode().equalsIgnoreCase("N"))
			{
				if(getMaxAcctBal().toString().equalsIgnoreCase("0.0"))
					compFa.setMaxAcctBal(new Double(999999999.99));
				else compFa.setMaxAcctBal(getMaxAcctBal());
			}
		}
		if(getDetailMode().equalsIgnoreCase("UPDATE"))
		{
			if(getAcctTypeCode().equalsIgnoreCase("A")||getAcctTypeCode().equalsIgnoreCase("N"))
				if(getMaxAcctBal().toString().equalsIgnoreCase("0.0"))
					compFa.setMaxAcctBal(new Double(999999999.99));
				else compFa.setMaxAcctBal(getMaxAcctBal());
		}
		//End *** abansal21 *** sets the default value of min and max account balance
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
		
			if(getAcctTypeCode().equalsIgnoreCase("A")||getAcctTypeCode().equalsIgnoreCase("N"))
				if(!(getMaxAcctBal().toString().equalsIgnoreCase("0.0"))&&getMaxAcctBal()<new Double(-999999999.99))
				
					FacesUtils.addErrorMessage("maxAcctBal",errorUtil.getMessage("MaxAccountBal_more"));
		//}
		if(FacesUtils.hasErrorMessages())
			return "failure";
		else{
					
			compFa.setAcctAbrevDescrip(DAOUtils.getJustifiedString(getAcctAbrevDescrip().trim().toUpperCase(), 6));
			compFa.setAcctDescrip(DAOUtils.getJustifiedString(getAcctDescrip().trim().toUpperCase(), 6));
			compFa.setLastChangeDte(new Date(System.currentTimeMillis()));
			compFa.setLastChgOperator(getUserContext().getUserId().toUpperCase());
			compFa.setAcctTypeCode(getAcctTypeCode());
			compFa.setProcessFreqCode(getProcessFreqCode());
			compFa.setAgtAcctId(getAgtAcctId());
			compFa.setStatusCd(getStatusCd());
			compFa.setDebitCreditInd(getDebitCreditInd());
			
			//Begin *** abansal21
			compFa.setEarningsDirInd(getEarningsImpactedInd());
			//End *** abansal21
		}
		return "success";
	}

	public String processDelete() {
		try {
			CompfaModel compFa = (CompfaModel) getBean("compfaModel");
			compFa.setCompanyCode(getUserContext().getCompanyCode());
			if(!getCompfaModelSelectedObject().equals(null)){
				if(getCompfaModelSelectedObject().getAgtAcctId() != null){
					Dists1Model model = (Dists1Model) getBean("dists1Model");
					model.setCompanyCode(((PPlusUserContext) getUserContext()).getCompanyCode());
					/*model.setCredtAgtAcctId(getCompfaModelSelectedObject().getAgtAcctId());*/
					model.setCredtAgtAcctId(DAOUtils.getJustifiedString(getCompfaModelSelectedObject().getAgtAcctId().trim().toUpperCase(), 6));
					List<Dists1Model> dists1List = new ArrayList<Dists1Model>();
					dists1List = ((ProducerDistributionTableIndexService)getService("producerDistributionTableIndexService")).
												selectListFromDISTS1(getUserContext(), model);
					if(dists1List.size()>0){
						FacesUtils.addErrorMessage("This account is being used for producer distribution, it cannot be deleted");
					}else{
						compFa.setAgtAcctId(DAOUtils.getJustifiedString(getCompfaModelSelectedObject().getAgtAcctId().trim().toUpperCase(), 6));
						((CompanyFinancialAccountService)getService("companyFinancialAccountService")).deleteCOMPFA(compFa, getUserContext());
						FacesUtils.addInfoMessage("Transaction processed successfully");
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
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();
		}
		FacesUtils.resetManagedBean("CompanyFinancialAccountIndexBackingBean");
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
