package com.csc.fsg.life.webapp.aa.trx;

import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.NatrxAgtModel;
import com.csc.fsg.life.aa.arch.bo.NatrxModel;
import com.csc.fsg.life.aa.arch.service.PaymentService;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.webapp.aa.common.AaSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: PPLUSDEV-15756 , ENH1524*/

public class PaymentCustomBackingBean extends PaymentBackingBean{
	
	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";
	private static final String OPERATION_CLONE = "CLONE";
	List<NatrxAgtModel> natrxAgtModelList = new ArrayList<NatrxAgtModel>();

	private FacesErrorUtil errorUtil = null;
	
	/**
	 * Default constructor.
	 */
	public PaymentCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.aa.trx.PaymentCustom");
	}

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 *             If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();
		setPaymentIndex();
	}
	
	/**
	 * Sets Payment Transaction Index List box with the current records from
	 * the NATRX Table
	 */
	private void setPaymentIndex() {
		AaSessionData session = (AaSessionData) getSessionData();
		NatrxModel model = (NatrxModel) getBean("natrxModel");

		try {
			if (session.getSeqNum() != null && session.getSeqNum() > 0) {
				this.natrxModel.add(getPaymentService().getPaymentDataByPrimarykey(getUserContext(), session.getSeqNum()));
			} else {
				model.setPolicyNumber(session.getPolicyNumber());				
				model.setCyclNo(session.getCycleIdentifier());
				model.setRetAgentID(session.getProducerId());
				model.setRetAgentPro(session.getProfile());
				this.natrxModel = getPaymentService().getPaymentData(getUserContext(), model);
				if (natrxModel != null && natrxModel.size() == 1)
					selectRow = "Y";
				else
					selectRow = "N";
			}
			
			if (natrxModel.size() > 200) {
				errorUtil.addBundleMessage("search_refinement_required");
				natrxModel.remove(200);
			}

		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void natrxModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getNatrxModelSelectedObject() != null) {
			resetRetCommissionData();
			populateDetailFields(getNatrxModelSelectedObject());
			populateRetCommissionFields(getNatrxModelSelectedObject());
			setOperation(OPERATION_UPDATE);
			
		} else {
			resetPaymentData();
			resetRetCommissionData();
			setOperation("");
		}
		
		if (selectRow != null && selectRow == "Y")
			selectRow = "N";
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "PAY");

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	private void resetPaymentData() {
		setCyclNo(null);
		setCompanyCode(null);
		setPolicyNumber(null);
		setReversalCode(false);
		setInitialPayInd(false);
		setTrxAmount(null);
		setBasisAmount(null);
		setContraPremiumInd(false);
		setCommissionInd(false);
		setEffectiveDate(null);
		setProcessDate(null);
		setOrigProcessDate(null);
		setPaidtoDate(null);
		setPriorPaidtoDate(null);
		setCoverageQualifier(null);
		setInsuredLastName(null);
		setOriginatorCode(null);
		setDurationAdj(null);
		setDurationOver(null);
		setPercentOverInd(false);
		setPercentOverride(null);
		setFundNumber(null);
		setConfirmationIdInd(false);
		setConfirmationId(null);
		setCommRteVarCodeA(null);
		setCommRteVarCodeB(null);
		setCommRteVarCodeC(null);
		
		trxCode = SelectHelper.getDefaultValue(getUserContext(), "AAPolAddTrx");
		productCode = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		policyStatus = SelectHelper.getDefaultValue(getUserContext(), "PolicyStatus");
		systemSorceCode = SelectHelper.getDefaultValue(getUserContext(), "SystemSourceCode");
		premiumCategory = SelectHelper.getDefaultValue(getUserContext(), "PremiumCategory");
		ten35Indicator = SelectHelper.getDefaultValue(getUserContext(), "Indicator1035");
		premiumClassCode = SelectHelper.getDefaultValue(getUserContext(), "PREMIUM_CLASS_CODE");
		groupProcessInd = SelectHelper.getDefaultValue(getUserContext(), "GroupProcessIndicator");
	}
		
	private void resetRetCommissionData() {
		for (int index = 1; index <= 2; index++) {
			callSetter(this, "retAgentID" + index, null);
			callSetter(this, "retAgentPro" + index, null);
			callSetter(this, "retAgentRole" + index, null);
			callSetter(this, "retAmount" + index, null);
			callSetter(this, "retJournalInd" + index, null);
		}
	}
		
	private void callSetter(Object obj, String fieldName, Object value) {
		try {
			PropertyDescriptor pd = new PropertyDescriptor(fieldName, obj.getClass());
			pd.getWriteMethod().invoke(obj, value);
		} catch (IntrospectionException | IllegalAccessException | IllegalArgumentException
				| InvocationTargetException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Populate the data entry fields on the selection of particular row on the
	 * Payment Transaction List box
	 * 
	 * @param natrxModel
	 *            Model corresponding to the Table NATRX
	
	 */
	private void populateDetailFields(NatrxModel  record) {
		setCyclNo(record.getCyclNo());
		setCompanyCode(record.getCompanyCode());
		setPolicyNumber(record.getPolicyNumber());
		setTrxCode(record.getTrxCode());
		if (record.getReversalCode().equalsIgnoreCase("R"))
			setReversalCode(true);
		else
			setReversalCode(false);
		
		if(record.getInitialPayInd().equalsIgnoreCase("Y"))
			setInitialPayInd(true);
		else
			setInitialPayInd(false);
		
		setTrxAmount(record.getTrxAmount());
		setBasisAmount(record.getBasisAmount());
		if(record.getContraPremiumInd().equalsIgnoreCase("Y"))
			setContraPremiumInd(true);
		else
			setContraPremiumInd(false);
		
		if(record.getCommissionInd().equalsIgnoreCase("Y"))
			setCommissionInd(true);
		else
			setCommissionInd(false);
		
		setEffectiveDate(record.getEffectiveDate());
		setProcessDate(record.getProcessDate());
		setOrigProcessDate(record.getOrigProcessDate());
		setPaidtoDate(record.getPaidtoDate());
		setPriorPaidtoDate(record.getPriorPaidtoDate());
		setProductCode(record.getProductCode());
		setCoverageQualifier(record.getCoverageQualifier());
		setInsuredLastName(record.getInsuredLastName());
		setPolicyStatus(record.getPolicyStatus());
		setOriginatorCode(record.getOriginatorCode());
		setSystemSorceCode(record.getSystemSorceCode());
		setPremiumCategory(record.getPremiumCategory());
		setTen35Indicator(record.getTen35Indicator());
		setDurationAdj(record.getDurationAdj());
		setDurationOver(record.getDurationOver());
		
		if(record.getPercentOverInd().equalsIgnoreCase("Y"))
			setPercentOverInd(true);
		else
			setPercentOverInd(false);
		
		setPercentOverride(record.getPercentOverride().doubleValue());
		setFundNumber(record.getFundNumber());
		if(record.getConfirmationIdInd().equalsIgnoreCase("Y"))
			setConfirmationIdInd(true);
		else
			setConfirmationIdInd(false);
		
		setConfirmationId(record.getConfirmationId());
		setPremiumClassCode(record.getPremiumClassCode());
		setGroupProcessInd(record.getGroupProcessInd());
		setCommRteVarCodeA(record.getCommRteVarCodeA());
		setCommRteVarCodeB(record.getCommRteVarCodeB());
		setCommRteVarCodeC(record.getCommRteVarCodeC());
		
	}
	
	private void populateRetCommissionFields(NatrxModel record) {
		NatrxAgtModel natrxAgtModel = (NatrxAgtModel) getBean("natrxAgtModel");
		natrxAgtModel.setSeqNum(record.getSeqNum());
		if (natrxAgtModelList != null)
			natrxAgtModelList.clear();
		
		try {
			natrxAgtModelList = getPaymentService().getRetCommissionData(getUserContext(), natrxAgtModel);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}

		if (natrxAgtModelList != null && natrxAgtModelList.size() > 0) {
			for (int i = 0; i < natrxAgtModelList.size(); i++) {
				if (i == 0 && natrxAgtModelList.get(i).getRetAgentID().trim().length() != 0) {
					setRetAgentID1(natrxAgtModelList.get(i).getRetAgentID());
					setRetAgentPro1(natrxAgtModelList.get(i).getRetAgentPro());
					setRetAgentRole1(natrxAgtModelList.get(i).getRetAgentRole());
					setRetAmount1(natrxAgtModelList.get(i).getRetAmount());
					setRetJournalInd1(natrxAgtModelList.get(i).getRetJournalInd());
					continue;
				} else if (i == 0 && natrxAgtModelList.get(i).getRetAgentID().equalsIgnoreCase("")) {
					setRetAgentRole1("");
					setRetAmount1(0.0);
					setRetJournalInd1("");
				}
				if (i == 1 && !natrxAgtModelList.get(i).getRetAgentID().equalsIgnoreCase("")) {
					setRetAgentID2(natrxAgtModelList.get(i).getRetAgentID());
					setRetAgentPro2(natrxAgtModelList.get(i).getRetAgentPro());
					setRetAgentRole2(natrxAgtModelList.get(i).getRetAgentRole());
					setRetAmount2(natrxAgtModelList.get(i).getRetAmount());
					setRetJournalInd2(natrxAgtModelList.get(i).getRetJournalInd());
					continue;
				} else if (i == 1 && natrxAgtModelList.get(i).getRetAgentID().equalsIgnoreCase("")) {
					setRetAgentRole2("");
					setRetAmount2(0.0);
					setRetJournalInd2("");
				}
			}
		}
	}

	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws BusinessException
	 */
	public String processSubmit() throws BusinessException {

		boolean result = true;
		if (operation.equalsIgnoreCase(OPERATION_ADD))
			result = processMainAdd();
		else if (operation.equalsIgnoreCase(OPERATION_UPDATE))
			result = processUpdate();
		else if (operation.equalsIgnoreCase(OPERATION_CLONE))
			result = processClone();

		if (result) {
			postSuccessFulTransaction();
		}
		return "PAY";
	}
	
	private void postSuccessFulTransaction() {
		AaSessionData session = (AaSessionData) getSessionData();
		session.reset();
		if (operation.equalsIgnoreCase(OPERATION_ADD) || operation.equalsIgnoreCase(OPERATION_CLONE))
			session.setSeqNum(getPaymentService().getMaxSequenceNumber(getUserContext()));
		else if (operation.equalsIgnoreCase(OPERATION_UPDATE))
			session.setSeqNum(getNatrxModelSelectedObject().getSeqNum());
		
		setFieldChangeInd(false);
		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		FacesUtils.resetManagedBean("PaymentBackingBean");
	}
	
	/**
	 * Set the page to initiate Add operation
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String initiateAddProcess() {

		setOperation(OPERATION_ADD);
		resetPaymentData();
		resetRetCommissionData();
		setNatrxModelSelectedRows("");
		if (selectRow != null && selectRow == "Y")
			selectRow = "N";
		
		return "PAY";
	}
	
	/**
	 * Execute Add new record process in the Tables EATRX and EATRX_AGT
	 * 
	 * @return boolean to indicate whether Add process is successful or not
	 */
	private boolean processMainAdd() {
		boolean result = false;
		NatrxModel natrxmodel = (NatrxModel) getBean("natrxModel");
		buildInputData(natrxmodel);
		try {
			getPaymentService().insertPaymentData(getUserContext(), natrxmodel);
			Long seqNum = getPaymentService().getMaxSequenceNumber(getUserContext());
			List<NatrxAgtModel> agentModelList = buildAgentData(seqNum);
			for (NatrxAgtModel model : agentModelList) {
				getPaymentService().addPaymentCommissionData(getUserContext(), model);
			}
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
			natrxmodel = null;
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			natrxmodel = null;
		}
		if (natrxmodel != null)
			result = true;
		return result;
	}

	public void initiateCloneProcess() {

		setOperation(OPERATION_CLONE);
	}
	
	private boolean processClone() {
		boolean result = false;
		NatrxModel natrxModelObj = (NatrxModel) getBean("natrxModel");
		buildInputData(natrxModelObj);
		try {
			getPaymentService().insertPaymentData(getUserContext(), natrxModelObj);
			Long newSeqNumGenerated = getPaymentService().getMaxSequenceNumber(getUserContext());
			List<NatrxAgtModel> agentModelList = buildAgentData(newSeqNumGenerated);
			for (NatrxAgtModel model : agentModelList)
				getPaymentService().addPaymentCommissionData(getUserContext(), model);

			result = true;
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}

		return result;
	}
	
	/**
	 * Respond to a click on the <em>Delete</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processDelete() {
		NatrxModel selectedObj = getNatrxModelSelectedObject();
		try {
			getPaymentService().deletePaymentCommissionData(getUserContext(), selectedObj.getSeqNum());
			getPaymentService().deletePaymentData(getUserContext(), selectedObj.getSeqNum());
			setOperation("");
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("PaymentBackingBean");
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
		return "PAY";
	}

	/**
	 * Build the input data to be added/updated to the Table NATRX
	 * 
	 * @param model
	 *            Model corresponding to the Table NATRX
	 */
	private void buildInputData(NatrxModel selectedObj) {
		selectedObj.setSeqNum(selectedObj.getSeqNum());
		selectedObj.setCyclNo(getCyclNo());
		selectedObj.setCompanyCode(getCompanyCode());
		selectedObj.setPolicyNumber(DAOUtils.getJustifiedString(getPolicyNumber(), 15));
		selectedObj.setTrxCode(getTrxCode());
		if (getReversalCode())
			selectedObj.setReversalCode("R");
		else
			selectedObj.setReversalCode(" ");
		
		if (getInitialPayInd())
			selectedObj.setInitialPayInd("Y");
		else
			selectedObj.setInitialPayInd("N");
		
		if (getTrxAmount() != null && !getTrxAmount().equals(0.0))
			selectedObj.setTrxAmount(getTrxAmount());
		else
			selectedObj.setTrxAmount(0.0);
		
		if (getBasisAmount() != null && !getBasisAmount().equals(0.0))
			selectedObj.setBasisAmount(getBasisAmount());
		else
			selectedObj.setBasisAmount(0.0);
		
		if (getContraPremiumInd())
			selectedObj.setContraPremiumInd("Y");
		else
			selectedObj.setContraPremiumInd("N");
		
		if (getCommissionInd())
			selectedObj.setCommissionInd("Y");
		else
			selectedObj.setCommissionInd("N");
		
		selectedObj.setEffectiveDate(getEffectiveDate());
		selectedObj.setProcessDate(getProcessDate());
		if(getOrigProcessDate()== null) {
			try {
				selectedObj.setOrigProcessDate(DateHelper.parseDate9s("00010101", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}else
			selectedObj.setOrigProcessDate(getOrigProcessDate());
		selectedObj.setPaidtoDate(getPaidtoDate());
		selectedObj.setPriorPaidtoDate(getPriorPaidtoDate());
		if(getProductCode() != null && !getProductCode().equalsIgnoreCase(""))
			selectedObj.setProductCode(getProductCode());
		else
			selectedObj.setProductCode(" ");
		selectedObj.setCoverageQualifier(getCoverageQualifier());
		selectedObj.setInsuredLastName(getInsuredLastName());
		
		if (getPolicyStatus() != null && !getPolicyStatus().equalsIgnoreCase(""))
			selectedObj.setPolicyStatus(getPolicyStatus());
		else
			selectedObj.setPolicyStatus(" ");
		
		if (getOriginatorCode() != null && !getOriginatorCode().equalsIgnoreCase(""))
			selectedObj.setOriginatorCode(getOriginatorCode());
		else
			selectedObj.setOriginatorCode(" ");
		
		if (getSystemSorceCode() != null && !getSystemSorceCode().equalsIgnoreCase(""))
			selectedObj.setSystemSorceCode(getSystemSorceCode());
		else
			selectedObj.setSystemSorceCode(" ");
		
		if (getPremiumCategory() != null && !getPremiumCategory().equalsIgnoreCase(""))
			selectedObj.setPremiumCategory(getPremiumCategory());
		else
			selectedObj.setPremiumCategory(" ");
		
		if (getTen35Indicator() != null && !getTen35Indicator().equalsIgnoreCase(""))
			selectedObj.setTen35Indicator(getTen35Indicator());
		else
			selectedObj.setTen35Indicator(" ");
		
		if(getDurationAdj() != null && !getDurationAdj().equals(0))
			selectedObj.setDurationAdj(getDurationAdj());
		else
			selectedObj.setDurationAdj((long) 0);
		
		if(getDurationOver() != null && !getDurationOver().equals(0))
			selectedObj.setDurationOver(getDurationOver());
		else
			selectedObj.setDurationOver((long) 0);
		
		if (getPercentOverInd())
			selectedObj.setPercentOverInd("Y");
		else
			selectedObj.setPercentOverInd("N");
		
		if (getFundNumber() != null && !getFundNumber().equalsIgnoreCase(""))
			selectedObj.setFundNumber(getFundNumber());
		else
			selectedObj.setFundNumber(" ");
		
		if (getConfirmationIdInd())
			selectedObj.setConfirmationIdInd("Y");
		else
			selectedObj.setConfirmationIdInd("N");
		
		if (getConfirmationId() != null && !getConfirmationId().equalsIgnoreCase(""))
			selectedObj.setConfirmationId(getConfirmationId());
		else
			selectedObj.setConfirmationId(" ");
		
		if (getPremiumClassCode() != null && !getPremiumClassCode().equalsIgnoreCase(""))
			selectedObj.setPremiumClassCode(getPremiumClassCode());
		else
			selectedObj.setPremiumClassCode(" ");
		
		if (getGroupProcessInd() != null && !getGroupProcessInd().equalsIgnoreCase(""))
			selectedObj.setGroupProcessInd(getGroupProcessInd());
		else
			selectedObj.setGroupProcessInd(" ");
		
		if (getCommRteVarCodeA() != null && !getCommRteVarCodeA().equalsIgnoreCase(""))
			selectedObj.setCommRteVarCodeA(getCommRteVarCodeA());
		else
			selectedObj.setCommRteVarCodeA(" ");
		
		if (getCommRteVarCodeB() != null && !getCommRteVarCodeB().equalsIgnoreCase(""))
			selectedObj.setCommRteVarCodeB(getCommRteVarCodeB());
		else
			selectedObj.setCommRteVarCodeB(" ");
		
		if (getCommRteVarCodeC() != null && !getCommRteVarCodeC().equalsIgnoreCase(""))
			selectedObj.setCommRteVarCodeC(getCommRteVarCodeC());
		else
			selectedObj.setCommRteVarCodeC(" ");
		
		if (getPercentOverride() != null && getPercentOverride().equals(0.0)) {
			selectedObj.setPercentOverride(getPercentOverride());
		} else
			selectedObj.setPercentOverride(0.0);
		
		selectedObj.setAdminSequenceNo((long) 0);
	}
	
	/**
	 * Build the input data to be added/updated to the Table NATRX_AGT
	 * 
	 * @param model
	 *            Model corresponding to the Table NATRX_AGT
	 */
	private List<NatrxAgtModel> buildAgentData(Long seqNum) {
		List<NatrxAgtModel> agentModelList = new ArrayList<NatrxAgtModel>();
		for (int index = 1; index <= 10; index++) {
			String agentId = (String) callGetter(this, "retAgentID" + index);
			if (agentId != null && agentId.trim().length() != 0) {
				NatrxAgtModel model = (NatrxAgtModel) getBean("natrxAgtModel");
				String agentProfile = (String) callGetter(this, "retAgentPro" + index);
				String retAgentRole = (String) callGetter(this, "retAgentRole" + index);
				Double retAmount = (Double) callGetter(this, "retAmount" + index);
				String retJournalInd = (String) callGetter(this, "retJournalInd" + index);

				model.setSeqNum(seqNum);
				model.setRetAgentID(DAOUtils.getJustifiedString(agentId, 10));
				model.setRetAgentPro(agentProfile == null ? "" : agentProfile);
				model.setRetAgentRole(retAgentRole == null ? "" : retAgentRole);
				model.setRetAmount(retAmount == null ? 0.0 : retAmount);
				model.setRetJournalInd(retJournalInd == null ? "" : retJournalInd);
				agentModelList.add(model);
			}
		}

		return agentModelList;
	}
	
	private Object callGetter(Object obj, String fieldName) {
		try {
			PropertyDescriptor pd = new PropertyDescriptor(fieldName, obj.getClass());
			return pd.getReadMethod().invoke(obj);
		} catch (IntrospectionException | IllegalAccessException | IllegalArgumentException
				| InvocationTargetException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	/**
	 * Execute Update existing record process in the Tables NATRX and NATRX_AGT
	 * 
	 * @return boolean to indicate whether Update process is successful or not
	 * @throws BusinessException 
	 */
	private boolean processUpdate() throws BusinessException {
		NatrxModel selectedObj = getNatrxModelSelectedObject();
		buildInputData(selectedObj);
		try {
			getPaymentService().updatePaymentData(getUserContext(), selectedObj);
			List<NatrxAgtModel> agentModelList = buildAgentData(selectedObj.getSeqNum());
			
			NatrxAgtModel agentModel = (NatrxAgtModel) getBean("natrxAgtModel");
			agentModel.setSeqNum(selectedObj.getSeqNum());
			getPaymentService().deletePaymentCommissionData(getUserContext(), selectedObj.getSeqNum());

			/** Add current agent data */
			for (NatrxAgtModel model : agentModelList) {
				getPaymentService().addPaymentCommissionData(getUserContext(), model);
			}

		} catch (DataAccessException de) {
			if(de.getCause() instanceof SQLException){
				String sqlState = ((SQLException) de.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState)); 
				System.out.println(sqlState);
			} else {
				de.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + de.getMessage());
			} 
		}
		natrxAgtModelList.clear();
		return true;
	}
	
	/**
	 * Gets the Payment Add business service.
	 * 
	 * @return The service.
	 */
	public PaymentService getPaymentService() {
		return (PaymentService) getService("paymentService");
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button. Reset the page to its
	 * initial state
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("PaymentBackingBean");
		return "PAY";
	}

}
