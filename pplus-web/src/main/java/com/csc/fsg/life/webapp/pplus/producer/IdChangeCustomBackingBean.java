package com.csc.fsg.life.webapp.pplus.producer;

import java.util.Date;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.office.bo.AgencyCB;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0202, PPLUS-2695 */

public class IdChangeCustomBackingBean extends IdChangeBackingBean {

	private Object pendingEventTrxObject;
	private Object errorEventTrxObject;
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public IdChangeCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.IdChangeCustom");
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

	private String event;

	@Override
	public void init() 
		throws BusinessException 
	{
		if (isInitialized())
			return;
		
		super.init();
		
		PPlusUserContext context;
		context = (PPlusUserContext) getUserContext();

		if (getPendingEventTrxObject() != null
				|| getErrorEventTrxObject() != null) {
			if (getErrorEventTrxObject() != null) {
				idChange = (IdChange) getErrorEventTrxObject();
				event = "ErrorEvents";
			} else {
				idChange = (IdChange) getPendingEventTrxObject();
				event = "PendingEvents";
			}

		}
		setOperation(idChange.getTrxCode().toLowerCase());
		setTaxIdAgentId("T");

		// Office Id Change
		if (operation.equalsIgnoreCase("ckca"))
			setChangeType("Office Change");

		// Agent Id Change
		if (operation.equalsIgnoreCase("ckcb")) {

			idChange.setOldTaxIdNumber19(context.getCurrentProducer().getTaxId());
			setChangeType("Producer Change");
			setTaxIdAgentId("A");
		}

		// Profile ID Change
		if (operation.equalsIgnoreCase("ckcc")) {
			idChange.setOldTaxIdNumber19(context.getCurrentProducer().getTaxId());
			idChange.setOldAgentId(context.getCurrentProducer().getProducerId());
			setChangeType("Profile Change");
		}

		// Tax Id Change
		if (operation.equalsIgnoreCase("ckcd")) {
			//idChange.setOldAgentId(context.getCurrentProducer().getProducerId());
			setChangeType("Producer Change");
			setTaxIdAgentId("T");
		}
	}
	
	/**
	 * Enabling the Producer Correction Tab
	 */

	/**
	 * Invoke the business service to perform the update.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	public String processSubmit() {
		boolean valid = false;
		if (idChange.getTrxCode().equalsIgnoreCase("ckca")) {
			valid = validateCkca();
		}
		if (idChange.getTrxCode().equalsIgnoreCase("ckcb")) {
			valid = validateCkcb();
		}
		if (idChange.getTrxCode().equalsIgnoreCase("ckcc")) {
			valid = validateCkcc();
		}
		if (idChange.getTrxCode().equalsIgnoreCase("ckcd")) {
			valid = validateCkcd();
		}
		if (valid){
			// delegate to business service for update processing
			try {
				ServiceParam param = buildServiceParam();
				idChange.setActionInd("R");
				if (getErrorEventTrxObject() != null) {
					idChange.setRecordType("R");
				}
				idChange.setEffectiveDate(new Date());
				getIdChangeService().update(param, idChange);

				// transaction processed successfully
				setSuccessful(true);
				setFieldChangeInd(false);
				FacesUtils.resetManagedBean("IdChangeBackingBean");
				FacesUtils.addInfoMessage(baseErrorUtil
						.getMessage("Reversal_Processed"));
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
				saveMessages();
				return "failure";
			} catch (Exception e) {
				e.printStackTrace();

				FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
						"transaction_error", e.getMessage()));
				saveMessages();
				return "failure";
			}
		}else
			return "failure";
		
		return event;
	}

	/**
	 * Invoke the business service to perform the delete.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	public String processDelete() {
		try {
			ServiceParam param = buildServiceParam();
			idChange.setActionInd("D");
			if (getErrorEventTrxObject() != null) {
				idChange.setRecordType("R");
			}
			idChange.setEffectiveDate(new Date(System.currentTimeMillis()));
			getIdChangeService().delete(param, idChange);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			//FacesUtils.resetManagedBean("IdChangeBackingBean");
			FacesUtils.addInfoMessage(baseErrorUtil
					.getMessage("deletion_pending"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}

		return "IdChange";
	}
	
	/**
	 * Invoke the business service to perform the cancel.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	public String processCancel(){
		if(super.isInitialized())
		{
			FacesUtils.resetManagedBean("IdChangeBackingBean");
		}
		return "IdChange";
	}

	/**
	 * Validate the transaction CKCA - Office Id Change before submitting
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	private boolean validateCkca() {
		try {
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			if (idChange.getNewAgencyNumber().equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage("idChangeNewAgencyNumber", errorUtil.getMessage("no_new_id"));
			}
			if (idChange.getOldAgencyNumber().equalsIgnoreCase(
					idChange.getNewAgencyNumber().trim())) {
				FacesUtils.addErrorMessage("idChangeNewAgencyNumber", errorUtil.getMessage("same_id"));
			}
			if (FacesUtils.hasErrorMessages())
				return false;

			ServiceParam param = buildServiceParam();
			AgencyCB agencyCB1 = (AgencyCB) getBean("agencyCB");
			inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());

			inquiryRequest.setCompanyCode(idChange.getCompanyCode());
			inquiryRequest.setAgencyId(DAOUtils.getJustifiedString(idChange
					.getNewAgencyNumber(), 6));
			try {
				agencyCB1 = (AgencyCB) getIdChangeService().inquire(param, inquiryRequest);
			} catch (BusinessException e) {
				if (!e.getMessage().equalsIgnoreCase("AGENCY DOES NOT EXIST")) {
					FacesUtils.addInfoMessage("Error occured: " + e);
					e.printStackTrace();
					return false;
				}
			}
			if (!agencyCB1.getAgencyNumber().equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("C126"));
			}
			if (FacesUtils.hasErrorMessages())
				return false;

			idChange.setNewAgencyNumber(DAOUtils.getJustifiedString(idChange
					.getNewAgencyNumber(), 6));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return false;
		}

		return true;
	}

	/**
	 * Validate the transaction CKCD - Tax Id Change before submitting
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	private boolean validateCkcd() {
		String newTaxId = idChange.getNewTaxIdNumber19().trim();
		if (newTaxId.equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("iDChangeNewTaxIdNumber19", errorUtil.getMessage("no_tax_id"));
		else if (!newTaxId.matches("[0-9]+"))
			FacesUtils.addErrorMessage("iDChangeNewTaxIdNumber19", errorUtil.getMessage("non_numeric_tax_id"));
		else if (newTaxId.length() != 9)
			FacesUtils.addErrorMessage("iDChangeNewTaxIdNumber19", errorUtil.getMessage("invalid_tax_id"));
		else if ((newTaxId).equalsIgnoreCase((
				idChange.getOldTaxIdNumber19())))
			FacesUtils.addErrorMessage("iDChangeNewTaxIdNumber19", errorUtil.getMessage("same_tax_id"));

		if (FacesUtils.hasErrorMessages())
			return false;
		else
			return true;

	}

	/**
	 * Validate the transaction CKCC - Producer Profile Change before submitting
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	private boolean validateCkcc() {
		try {
			String newAgentProfile = idChange.getNewAgentProfile();
			if (newAgentProfile == null || newAgentProfile.trim().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("idChangeNewAgentProfile", errorUtil.getMessage("no_prof_id"));
			else if (idChange.getOldAgentProfile().trim().equalsIgnoreCase(newAgentProfile))
				FacesUtils.addErrorMessage("idChangeNewAgentProfile", errorUtil.getMessage("same_prof"));

			if (FacesUtils.hasErrorMessages())
				return false;
			else {
				if (newAgentProfile.trim().length() != 3) {
					if (newAgentProfile.trim().length() == 1)
						idChange.setNewAgentProfile("00" + newAgentProfile);
					else if (newAgentProfile.trim().length() == 2)
						idChange.setNewAgentProfile("0" + newAgentProfile);
				}
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return false;
		} catch (Exception e) {
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return false;
		}
		return true;
	}

	/**
	 * Validate the transaction CKCB - Producer ID Change before submitting
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	private boolean validateCkcb() {
		String newAgentId = idChange.getNewAgentId();
		if (newAgentId == null
				|| newAgentId.trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("iDChangeNewAgentId", errorUtil.getMessage("no_prod_id"));
		else if (newAgentId.trim().equalsIgnoreCase(idChange.getOldAgentId()))
			FacesUtils.addErrorMessage("iDChangeNewAgentId", errorUtil.getMessage("same_prod_id"));

		if (FacesUtils.hasErrorMessages())
			return false;
		else
			return true;
	}
}
