/**
 * 
 */
package com.csc.fsg.life.webapp.pplus.producer;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAgentPlan;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: PP1402-16, PP1402-53, PP1402-77, ENH1260, PPLUS-824, ENH1243, T0202, ENH1267, ENH1148 , PPLUSDEV-1950, 
 * PPLUSDEV-377, PPLUSDEV-10912, ENH1454, ENH1462, ENH1539, ENH1445*/

public class ProducerInqChgDelCustomBackingBean extends ProducerInqChgDelBackingBean {

	private FacesErrorUtil errorUtil = null;
	private String companyCode;
	private String agentId;

	/**
	 * Constructor
	 */
	public ProducerInqChgDelCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerInqChgDelCustom");
	}

	/**
	 * Overridden method
	 * 
	 * @throws BusinessException
	 * 
	 */
	public void init() throws BusinessException {
		// Call framework first.
		if (isInitialized())
			return;

		super.init();

		if ((operation == null || operation.trim().equals("") || operation.equalsIgnoreCase("Inquiry"))
				&& (getCommOptionsDisplayMode() == null)) {
			PPlusUserContext context = (PPlusUserContext) getUserContext();
			companyCode = context.getCompanyCode();
			Producer producer = context.getCurrentProducer();
			agentId = producer.getProducerId();
			inquireProducer(companyCode, agentId);
			setIdChangeDisplay(false);
			setChangeType("Producer Change");
		}

	}

	/**
	 * Method to inquire the producer data
	 * 
	 * @param companyCode
	 * @param agentId
	 * @return
	 */
	private String inquireProducer(String companyCode, String agentId) {

		try {
			if (((PPlusUserContext) getUserContext()).hasCurrentAgentPersonal(agentId))
				agentPersonal = ((PPlusUserContext) getUserContext()).getCurrentAgentPersonal();
			else
				agentPersonal = getAgentPersonalInfo(companyCode, agentId);

			if (agentPersonal != null) {

				if (agentPersonal.getSsnVerifyInd().equalsIgnoreCase("Y")) {
					setSsnVerifyInd(true);
				} else {
					setSsnVerifyInd(false);
				}
				if (agentPersonal.getNetCommissionInd().equalsIgnoreCase("Y")) {
					setNetCommissionInd(true);
				} else {
					setNetCommissionInd(false);
				}
				if (agentPersonal.getEmployeeInd().equalsIgnoreCase("Y")) {
					setEmployeeInd(true);
				} else {
					setEmployeeInd(false);
				}
				if (agentPersonal.getPayeeInd().equalsIgnoreCase("Y")) {
					setPayeeInd("Y");
				} else {
					setPayeeInd("N");
				}

				if (agentPersonal.getMprPodEligibility().equalsIgnoreCase("Y")) {
					setMprPodEligibility(true);
				} else {
					setMprPodEligibility(false);
				}

				if (agentPersonal.getPodExclusion().equalsIgnoreCase("Y")) {
					setPodExclusion(true);
				} else {
					setPodExclusion(false);
				}

				List<SelectItem> sexCodes = getSexCodeOptions();
				for (int i = 0; i < sexCodes.size(); i++) {
					SelectItem selectedEvent = sexCodes.get(i);
					if (selectedEvent.getValue().equals(agentPersonal.getSexCode())) {
						setSexCode(selectedEvent.getLabel());
						break;
					}
				}
				if (agentPersonal.getNationalProdNo() == null || agentPersonal.getNationalProdNo().equalsIgnoreCase("0")
						|| agentPersonal.getNationalProdNo().trim().equalsIgnoreCase(""))
					setNationalProdNo("");
				else
					setNationalProdNo(agentPersonal.getNationalProdNo());
				
				setEntityId(agentPersonal.getEntityId());
				setAgentIdentifyNum(agentPersonal.getAgentIdentifyNum());
				setSalesForceId(agentPersonal.getSalesForceId());
			}
		} catch (CopyObjectException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
		} finally {
			if (agentPersonal == null) {
				agentPersonal = (AgentPersonal) getBean("agentPersonal");
			}
		}
		return "success";
	}

	/**
	 * Method called to process the Submit button click event.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws BusinessObjectException
	 */
	public String processSubmit() throws BusinessException {
		setOperation("Update");
		if (getPodExclusion()) {
			agentPersonal.setPodExclusion("Y");
		} else {
			agentPersonal.setPodExclusion("N");
		}
		if (!agentPersonal.getHoldCode().trim().equals("") && !agentPersonal.getHoldCode().equals("N")
				&& agentPersonal.getDebtMgmtGroupNum() != 0) {
			agentPersonal.setDebtMgmtGroupNum(0L);
			agentPersonal.setDebtMgmtGroupInd("N");
		}
		if (validate()) {
			if (update().equalsIgnoreCase("success")) {
				FacesUtils.resetManagedBean("ProducerInqChgDelBackingBean");
				// Removed the session attribute so that new information can be
				// fetched from the database.
				FacesUtils.removeSessionAttribute("pcrxrefModelSessionObj");
				// Clear the old agent personal information from the context, so
				// that the
				// new agent information could be fetched from the database when
				// required.
				((PPlusUserContext) getUserContext()).setCurrentAgentPersonal(null);

				return "success";
			}
		}
		return "failure";

	}

	/**
	 * Method called to process the Delete button click event.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws BusinessObjectException
	 */
	public String processDelete() throws BusinessException {
		ServiceParam param;

		param = buildServiceParam();
		try {
			inquireProducer(companyCode, agentId);
			getProducerInqChgDelService().delete(param, agentPersonal);
			FacesUtils.addInfoMessage(
					agentPersonal.getAgentId() + baseErrorUtil.getMessage("producer_delete_successful"));
			// Clear the old agent personal information from the context, so
			// that the
			// new agent information could be fetched from the database when
			// required.
			((PPlusUserContext) getUserContext()).setCurrentAgentPersonal(null);
		} catch (ServiceManagerException e) {
			setSuccessful(false);
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		} catch (BusinessServiceException bse) {
			setSuccessful(false);
			FacesUtils.addErrorMessages(bse);
			saveMessages();
			return "failure";
		} catch (Exception e) {
			setSuccessful(false);
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}
		return "DETAILED_SEARCH";
	}

	/**
	 * Method to validate the data fields before final update
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean validate() throws BusinessObjectException {
		boolean flag = true;

		// Indicators/Check box Conversions
		if (getSsnVerifyInd() == true) {
			agentPersonal.setSsnVerifyInd("Y");
		} else {
			agentPersonal.setSsnVerifyInd("N");
		}

		if (getNetCommissionInd() == true) {
			agentPersonal.setNetCommissionInd("Y");
		} else {
			agentPersonal.setNetCommissionInd("N");
		}

		if (getEmployeeInd() == true) {
			agentPersonal.setEmployeeInd("Y");
		} else {
			agentPersonal.setEmployeeInd("N");
		}

		// Begin ** VA ** SPR 149 ** Rel 8.02 ** 8/1/08
		if (agentPersonal.getAgentType().trim().length() == 0) {
			flag = false;
			FacesUtils.addErrorMessage("agentPersonalAgentType", errorUtil.getMessage("no_product_type"));
		}

		if (agentPersonal.getAgentStatus().trim().length() == 0) {
			flag = false;
			FacesUtils.addErrorMessage("agentPersonalAgentStatus", errorUtil.getMessage("no_status"));
		}
		// End ** VA ** SPR 149 ** Rel 8.02 ** 8/1/08
		
		if (agentPersonal.getRegionCode() == null || agentPersonal.getRegionCode().trim().length() == 0) {
			flag = false;
			FacesUtils.addErrorMessage("agentPersonalRegionCode", errorUtil.getMessage("no_region"));
		}

		// Start Added for Commission Options
		long counter = 0;
		for (Iterator<AgentPersonalAgentPlan> iterator = agentPersonal.getAgentPersonalAgentPlan().iterator(); iterator
				.hasNext();) {
			iterator.next();
			counter++;
		}
		if (counter == 0) {
			//counter = 99;
		}
		agentPersonal.setAgentPlanRecCtr(counter);
		// End Added for Commission Options

		if (agentPersonal.getAgencyNumber() != null)
			agentPersonal.setAgencyNumber(DAOUtils.getJustifiedString(agentPersonal.getAgencyNumber().trim(), 6));

		// Stub added for Pending status condition override
		if (agentPersonal.getAgentStatus().equalsIgnoreCase("P")) {
			return true;
		}

		if (agentPersonal.getAgentStatus().equalsIgnoreCase("I")) {
			if (agentPersonal.getInactiveBeginDate() == null
					|| agentPersonal.getInactiveBeginDate().toString().trim().equals("")) {
				flag = false;
				FacesUtils.addErrorMessage("mainform:agentPersonalInactiveBeginDate",
						errorUtil.getMessage("no_inactive_beg_date"));
			}

			if (agentPersonal.getInactiveReasonCode().equals("")) {
				flag = false;
				FacesUtils.addErrorMessage("agentPersonalInactiveReasonCode", errorUtil.getMessage("no_reason_cde"));
			}
			if (agentPersonal.getInactiveBeginDate() != null
					&& !agentPersonal.getInactiveBeginDate().after(agentPersonal.getEffectiveDate())) {
				flag = false;
				FacesUtils.addErrorMessage("mainform:agentPersonalInactiveBeginDate",
						errorUtil.getMessage("beg_dte_gt_end_dte"));
			}
			if (agentPersonal.getInactiveEndDate() != null
					&& agentPersonal.getInactiveEndDate().before(agentPersonal.getInactiveBeginDate())) {
				flag = false;
				FacesUtils.addErrorMessage("mainform:agentPersonalInactiveEndDate",
						errorUtil.getMessage("end_dte_lt_beg_dte"));
			}
		} else if (agentPersonal.getAgentStatus().equalsIgnoreCase("T")) {
			if (agentPersonal.getTerminationDate() == null
					|| agentPersonal.getTerminationDate().toString().trim().equals("")) {
				flag = false;
				FacesUtils.addErrorMessage("mainform:agentPersonalTerminationDate",
						errorUtil.getMessage("no_term_dte"));
			}

			if (agentPersonal.getTerminationReasonCode().equals("")) {

				flag = false;
				FacesUtils.addErrorMessage("agentPersonalTerminationReasonCode", errorUtil.getMessage("no_reason"));
			}

			if (agentPersonal.getTerminationDate() != null
					&& agentPersonal.getEffectiveDate().after(agentPersonal.getTerminationDate())) {
				flag = false;
				FacesUtils.addErrorMessage("mainform:agentPersonalTerminationDate",
						errorUtil.getMessage("term_dte_lt_eff_dte"));
			}
		}
		if (getNetCommissionInd() == true) {

			if (agentPersonal.getNetCommEligibilityDate() == null
					|| agentPersonal.getNetCommEligibilityDate().toString().trim().equals("")) {
				flag = false;
				FacesUtils.addErrorMessage("mainform:agentPersonalNetCommEligibilityDate",
						errorUtil.getMessage("no_net_comm_dte"));
			} else if (agentPersonal.getNetCommEligibilityDate().before(agentPersonal.getEffectiveDate())) {
				flag = false;
				FacesUtils.addErrorMessage("mainform:agentPersonalNetCommEligibilityDate",
						errorUtil.getMessage("net_comm_dte_lt_eff_dte"));

			}
		}

		if (agentPersonal.getEoPolicyNumber() != null
				&& !agentPersonal.getEoPolicyNumber().trim().equalsIgnoreCase("")) {
			if (agentPersonal.getEoEffectiveDate() == null) {
				FacesUtils.addErrorMessage("mainform:agentPersonalEoEffectiveDate",
						errorUtil.getMessage("no_eo_eff_dte"));
				flag = false;
			}

			if (agentPersonal.getEoEndDate() == null) {
				FacesUtils.addErrorMessage("mainform:agentPersonalEoEndDate", errorUtil.getMessage("no_eo_end_dte"));
				flag = false;
			}
			if (agentPersonal.getEoEndDate() != null && agentPersonal.getEoEffectiveDate() != null) {
				if (!agentPersonal.getEoEffectiveDate().before(agentPersonal.getEoEndDate())) {
					FacesUtils.addErrorMessage("mainform:agentPersonalEoEndDate",
							errorUtil.getMessage("eo_end_de_lt_eo_eff_dte"));
					flag = false;
				}
			}
		} else if (agentPersonal.getEoEndDate() != null || agentPersonal.getEoEffectiveDate() != null) {
			FacesUtils.addErrorMessage("mainform:agentPersonalEoPolicyNumber",
					errorUtil.getMessage("no_policy_number"));
			flag = false;
		}

		// End ** Rel 8.02 ** SPR 148 ** 8/01/08 ** vagarwal7
		// End ** Rel 8.02 ** SPR 66 ** 7/21/08 ** vagarwal7
		
		if (agentPersonal.getMinEftOverride() == 0.0) {
			agentPersonal.setMinEftOverrideInd("N");
		} else {
			agentPersonal.setMinEftOverrideInd("Y");
		}
		
		if (agentPersonal.getMprPodEligibility().equalsIgnoreCase("Y")
				&& agentPersonal.getPodExclusion().equalsIgnoreCase("N")
				&& !agentPersonal.getAgentPersonalPayInformation().get(0).getPaymentMethod().equalsIgnoreCase("E")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_payment_method"));
			flag = false;
		}
		
		if(!(agentPersonal.getStatementInd().equals("A")|| agentPersonal.getStatementInd().equals("M") || agentPersonal.getStatementInd().equals("S") || 
				agentPersonal.getStatementInd().equals(""))) 
			{
						FacesUtils.addErrorMessage("agentPersonalStatementInd",errorUtil.getMessage("invalid_statement_ind"));
						flag = false;
			}
		

		return flag;
	}

	@Override
	public boolean isSubmitRendered() {
		return true;
	}

	public String processCancel() {
		FacesUtils.resetManagedBean("ProducerInqChgDelBackingBean");
		return "PRODUCER";
	}

	public String addCommOptions() throws BusinessObjectException {
		setDefaultCommValues();
		setCommOptionsDisplayMode("A");
		if (agentPersonal.getAgentPersonalAgentPlan().size() == 0)
			getAgentPersonal().createAgentPersonalAgentPlan();
		return "success";
	}

	/**
	 * Create a new instance of copy object used to encapsulate Comm.Options
	 * Detail information.
	 * 
	 * @return String String constant used for JSF navigation.
	 */
	public String updateCommOptions() throws BusinessObjectException {
		setCommOptionsDisplayMode("U");
		mapCommOptionsFieldsWithSelectedIndexRow();

		return "success";
	}

	public String deleteCommOptions() throws BusinessObjectException {
		getAgentPersonal().removeAgentPersonalAgentPlan(getAgentPersonalAgentPlanSelectedObject());
		setAgentPersonalAgentPlanSelectedRows("");
		setFieldChangeInd(true);
		return FacesUtils.getCurrentViewId();
	}

	private void setDefaultCommValues() throws BusinessObjectException {

		// Making Sure that no row is selected
		setAgentPersonalAgentPlanSelectedRows("");
		clearCommOptionDetailFields();
	}

	private String validateCommInfo() {
		String result = "pass";
		if (getPlanCode().trim().length() == 0) {
			FacesUtils.addErrorMessage("planCode", "Please Enter a Valid Product Name");
			result = "fail";
		}
		return result;
	}

	void clearCommOptionDetailFields() throws BusinessObjectException {
		setPlanCode("");
		setCommissionOptInd1(false);
		setCommissionOptInd2(false);
		setCommissionOptInd3(false);
		setCommissionOptInd4(false);
		setCommissionOptInd5(false);
		setCommissionOptInd6(false);
	}

	private void mapCommOptDetailFields(AgentPersonalAgentPlan agentPersonalAgentPlan) throws BusinessObjectException {

		if (getCommissionOptInd1())
			agentPersonalAgentPlan.setCommissionOptInd1("Y");
		else {
			agentPersonalAgentPlan.setCommissionOptInd1("N");
		}

		if (getCommissionOptInd2())
			agentPersonalAgentPlan.setCommissionOptInd2("Y");
		else {
			agentPersonalAgentPlan.setCommissionOptInd2("N");
		}

		if (getCommissionOptInd3())
			agentPersonalAgentPlan.setCommissionOptInd3("Y");
		else {
			agentPersonalAgentPlan.setCommissionOptInd3("N");
		}

		if (getCommissionOptInd4())
			agentPersonalAgentPlan.setCommissionOptInd4("Y");
		else {
			agentPersonalAgentPlan.setCommissionOptInd4("N");
		}

		if (getCommissionOptInd5())
			agentPersonalAgentPlan.setCommissionOptInd5("Y");
		else {
			agentPersonalAgentPlan.setCommissionOptInd5("N");
		}

		if (getCommissionOptInd6())
			agentPersonalAgentPlan.setCommissionOptInd6("Y");
		else {
			agentPersonalAgentPlan.setCommissionOptInd6("N");
		}
		agentPersonalAgentPlan.setPlanCode(getPlanCode());

	}

	private AgentPersonalAgentPlan mapCommOptionsFieldsWithSelectedIndexRow() throws BusinessObjectException {
		AgentPersonalAgentPlan selObject = getAgentPersonalAgentPlanSelectedObject();

		setPlanCode(selObject.getPlanCode());

		if (selObject.getCommissionOptInd1().equalsIgnoreCase("Y"))
			setCommissionOptInd1(true);
		else
			setCommissionOptInd1(false);

		if (selObject.getCommissionOptInd2().equalsIgnoreCase("Y"))
			setCommissionOptInd2(true);
		else
			setCommissionOptInd2(false);

		if (selObject.getCommissionOptInd3().equalsIgnoreCase("Y"))
			setCommissionOptInd3(true);
		else
			setCommissionOptInd3(false);

		if (selObject.getCommissionOptInd4().equalsIgnoreCase("Y"))
			setCommissionOptInd4(true);
		else
			setCommissionOptInd4(false);

		if (selObject.getCommissionOptInd5().equalsIgnoreCase("Y"))
			setCommissionOptInd5(true);
		else
			setCommissionOptInd5(false);

		if (selObject.getCommissionOptInd6().equalsIgnoreCase("Y"))
			setCommissionOptInd6(true);
		else
			setCommissionOptInd6(false);

		return selObject;
	}

	/**
	 * Respond to click on the OK button in the modal dialog.
	 * 
	 * @return String String constant used for JSF navigation.
	 * @throws BusinessObjectException
	 */
	public String submitModalDialog() throws BusinessObjectException {
		String result = "pass";

		/** Submit Commission Options Modal Dialog */
		if (getCommOptionsDisplayMode().trim().length() != 0) {
			result = validateCommInfo();
			if (result.equalsIgnoreCase("fail"))
				return FacesUtils.getCurrentViewId();
			AgentPersonalAgentPlan agentPersonalAgentPlan = (AgentPersonalAgentPlan) getBean("agentPersonalAgentPlan");
			agentPersonalAgentPlan.init(getUserContext());
			mapCommOptDetailFields(agentPersonalAgentPlan);

			if (getCommOptionsDisplayMode().equals("A")) {
				try {
					agentPersonal.getAgentPersonalAgentPlan().add(agentPersonalAgentPlan);
				} catch (ArrayIndexOutOfBoundsException e) {
					setCommOptionsDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				} catch (Exception e) {
					setCommOptionsDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
				setAgentPersonalAgentPlanSelectedRows("");
			}

			if (getCommOptionsDisplayMode().equals("U")) {
				try {
					String rowIndex = parseSelectedTableRowIds(getAgentPersonalAgentPlanSelectedRows());

					agentPersonal.getAgentPersonalAgentPlan().remove(new Integer(rowIndex).intValue());
					agentPersonal.getAgentPersonalAgentPlan().add(new Integer(rowIndex).intValue(),
							agentPersonalAgentPlan);

				} catch (Exception e) {
					setCommOptionsDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}

			setCommOptionsDisplayMode("");
			setFieldChangeInd(true);
			clearCommOptionDetailFields();
		}

		if (getIdChangeDisplay()) {

			if (getTaxIdAgentId().equalsIgnoreCase("T")) { // TaxId
				idChange.setTrxCode("Ckcd");
				if (idChange.getNewTaxIdNumber19().trim().equalsIgnoreCase(""))
					FacesUtils.addErrorMessage("iDChangeNewTaxIdNumber19", "Tax ID is missing");
				else if (!idChange.getNewTaxIdNumber19().trim().matches("[0-9]+"))
					FacesUtils.addErrorMessage("iDChangeNewTaxIdNumber19", "Tax ID is not numeric");
				else if (idChange.getNewTaxIdNumber19().trim().length() != 9)
					FacesUtils.addErrorMessage("iDChangeNewTaxIdNumber19", "Tax ID entered is invalid");
				else if (idChange.getNewTaxIdNumber19().trim().equalsIgnoreCase(idChange.getOldTaxIdNumber19()))
					FacesUtils.addErrorMessage("iDChangeNewTaxIdNumber19",
							"Old Tax ID and New Tax ID cannot be the same.");
			} else { // AgentId
				idChange.setTrxCode("Ckcb");
				if (idChange.getNewAgentId() == null || idChange.getNewAgentId().trim().equalsIgnoreCase(""))
					FacesUtils.addErrorMessage("iDChangeNewAgentId", "Producer ID is missing");
				else if (idChange.getNewAgentId().trim().equalsIgnoreCase(idChange.getOldAgentId()))
					FacesUtils.addErrorMessage("iDChangeNewAgentId", "Old ID and New ID cannot be the same.");
			}
			if (FacesUtils.hasErrorMessages())
				return "failure";
			else {
				idChange.setActionInd("A");
				idChange.setAgentId(agentPersonal.getAgentId());
				idChange.setOldAgentId(agentPersonal.getAgentId());
				idChange.setEffectiveDate(new Date(System.currentTimeMillis()));
				ServiceParam param = buildServiceParam();
				try {
					getProducerInqChgDelService().addIdChange(param, idChange);
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("add_pending"));
					setIdChangeDisplay(false);
				} catch (ServiceManagerException e) {
					FacesUtils.addInfoMessage("Error occured: " + e);
					e.printStackTrace();
				} catch (BusinessException e) {
					FacesUtils.addErrorMessages(e);
					e.printStackTrace();
				}
			}
		}

		return "success";

	}

	/**
	 * Respond to user clicking on the Cancel button in a modal dialog.
	 * 
	 * @return String String constant used for JSF navigation.
	 */
	public String cancelModalDialog() {
		FacesContext context = FacesContext.getCurrentInstance();
		UIComponent modalDialogForm = null;
		/** Cancel Commission Options Modal Dialog */
		if (getCommOptionsDisplayMode().trim().length() != 0) {
			setCommOptionsDisplayMode("");

			modalDialogForm = context.getViewRoot().findComponent("agentPlanRecordDetailGroup");
			if (modalDialogForm != null)
				modalDialogForm.getChildren().clear();

			return "success";
		}

		setIdChangeDisplay(false);

		return "failure";
	}

	/**
	 * Build list of choices for taxIdAgentId.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getTaxIdAgentIdOptions() {
		SelectItem itemTaxId = new SelectItem("T", "Tax Id");
		SelectItem itemAgentId = new SelectItem("A", "Producer Id");
		List<SelectItem> list = new ArrayList<SelectItem>();
		list.add(itemTaxId);
		list.add(itemAgentId);
		return list;
	}

	public String linkToIdChange() throws BusinessObjectException {
		idChange = (IdChange) getBean("idChange");
		idChange.init(getUserContext());
		idChange.setCompanyCode(companyCode);
		if (agentPersonal.getSexCode().equalsIgnoreCase("E")) {
			idChange.setOldTaxIdNumber19(agentPersonal.getCorpTaxNumber());
		} else {
			idChange.setOldTaxIdNumber19(agentPersonal.getTaxNumber());
		}
		idChange.setOldAgentId(agentPersonal.getAgentId());
		setIdChangeDisplay(true);
		setTaxIdAgentId("T");
		return "success";
	}

	/**
	 * Return a flag indicating whether the ID Change group should be rendered.
	 * 
	 * @return boolean
	 */
	public boolean isIdChangeRendered() {
		if (getIdChangeDisplay())
			return true;
		else
			return false;
	}

	/**
	 * Invoke the business service to perform the update.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	public String update() {

		// delegate to business service for update processing
		try {
			ServiceParam param = buildServiceParam();
			// Begin - Rel 8.2 SPR# 120 07/29/2008 - Vaibhav Bhardwaj
			agentPersonal.setPayInfoCtr(01L);
			// End - Rel 8.2 SPR# 120 07/29/2008 - Vaibhav Bhardwaj
			getProducerInqChgDelService().update(param, agentPersonal);

			// transaction processed successfully
			setSuccessful(true);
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

	/**
	 * Invoke the business service to perform the delete.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	public String delete() {

		// delegate to business service for delete processing
		try {
			ServiceParam param = buildServiceParam();

			getProducerInqChgDelService().delete(param, agentPersonal);

			// transaction processed successfully
			setSuccessful(true);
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
}