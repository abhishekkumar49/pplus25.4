package com.csc.fsg.life.webapp.pplus.producer;

import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.pplus.arch.bo.StateTaxExemptionsModel;
import com.csc.fsg.life.pplus.arch.service.StateTaxExemptionsService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.StateTaxExemptions;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1280,PPLUSDEV-4718 */

/**
 * Basic backing bean for the State tax Exemptions event.
 */
public class StateTaxExemptionsCustomBackingBean extends StateTaxExemptionsBackingBean {

	private FacesErrorUtil errorUtil = null;
	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";
	private String stateCode;

	/**
	 * Default constructor.
	 */
	public StateTaxExemptionsCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.StateTaxExemptionsCustom");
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
		setStateTaxExemptionsIndexTable();
		/* setSCode(""); */
	}

	private void setStateTaxExemptionsIndexTable() {
		StateTaxExemptionsModel stateTaxExempModel = (StateTaxExemptionsModel) getBean("stateTaxExemptionsModel");
		stateTaxExempModel.setCompanyCode(getUserContext().getCompanyCode());
		if (((PPlusUserContext) getUserContext()).getCurrentProducer().getProducerId() != null
				&& !((PPlusUserContext) getUserContext()).getCurrentProducer().getProducerId().isEmpty())
			stateTaxExempModel.setAgentId(((PPlusUserContext) getUserContext()).getCurrentProducer().getProducerId());
		else
			stateTaxExempModel.setAgentId(((PPlusUserContext) getUserContext()).getCurrentAgentPersonal().getAgentId());

		setStateTaxExemptionsModelSelectedRows("");
		try {
			stateTaxExemptionsModel = ((StateTaxExemptionsService) getService("stateTaxExemptionsService"))
					.getStateTaxExemptionsData((PPlusUserContext) getUserContext(), stateTaxExempModel);
		} catch (DataAccessException e) {
			e.printStackTrace();
			FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void stateTaxExemptionsModelSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (getStateTaxExemptionsModelSelectedObject() != null)
			populateDetailFields(getStateTaxExemptionsModelSelectedObject());

		setOperations(OPERATION_UPDATE);
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "STATETAXEXEMPTIONS");

		FacesContext.getCurrentInstance().renderResponse();
		stateDisabling = stateCode;
	}

	private void populateDetailFields(StateTaxExemptionsModel model) {
		setStateCodes(model.getStateCode());
		stateCode = model.getStateCode();
		/* setSCode(model.getStateCode()); */
		setExemptionTermination(model.getExemptionTerminationDate());
		setOverridePercent(Double.parseDouble(model.getOverridePercent()));
		if (model.getStateExempt().equalsIgnoreCase("Y"))
			setStateExemptIndicator(true);
		else
			setStateExemptIndicator(false);
	}

	public String processSubmit() {
		StateTaxExemptions stateTaxExemp = (StateTaxExemptions) getBean("stateTaxExemptions");
		try {
			stateTaxExemp.setCompanyCode(getUserContext().getCompanyCode());
			stateTaxExemp.setAgentId(((PPlusUserContext) getUserContext()).getCurrentAgentPersonal().getAgentId());
			if (getOperations().equalsIgnoreCase(OPERATION_ADD))
				setStateCodes(stateCodes);
			else
				setStateCodes(stateCode);
			stateTaxExemp.setStateCode(getStateCodes());
			stateTaxExemp.setExemptionTermDate(exemptionTermination);
			stateTaxExemp.setOverridePercent(overridePercent);
			if (stateExemptIndicator)
				stateTaxExemp.setStateExemptIndicator("Y");
			else
				stateTaxExemp.setStateExemptIndicator("N");
			if (validateData()) {
				((StateTaxExemptionsService) getService("stateTaxExemptionsService")).add(buildServiceParam(),
						stateTaxExemp);

				setFieldChangeInd(false);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("StateTaxExemptionsBackingBean");
			}
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		return "STATETAXEXEMPTIONS";
	}

	/**
	 * validate the entered data
	 * 
	 * @return boolean
	 */
	private boolean validateData() {

		if (getStateCodes() == null || getStateCodes().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("stateCodes",errorUtil.getMessage("select_state"));

		if (!getStateExemptIndicator() && getOverridePercent() == null)
			FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_indicator_override_combination"));

		if (!getStateExemptIndicator() && getOverridePercent() != null
				&& (getOverridePercent() == 0 || getOverridePercent() < 0))
			FacesUtils.addErrorMessage(errorUtil.getMessage("Override_percent_zero"));

		if (getStateExemptIndicator() && (getExemptionTermination() == null || getExemptionTermination().equals("")))
			FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_indicator_date_combination"));

		List<StateTaxExemptionsModel> l = getStateTaxExemptionsModel();

		if (getOperations().equalsIgnoreCase(OPERATION_ADD))
			for (StateTaxExemptionsModel stateTaxExemptionsModel : l) {
				if (stateTaxExemptionsModel.getStateCode() != null
						&& stateTaxExemptionsModel.getStateCode().equalsIgnoreCase(getStateCodes()))
					FacesUtils.addErrorMessage(errorUtil.getMessage("record_already_exists"));
			}

		if ((exemptionTermination != null  && !getExemptionTermination().equals("")) && ((PPlusUserContext) getUserContext())
				.getCurrentAgentPersonal().getEffectiveDate().after(exemptionTermination))
			FacesUtils.addErrorMessage(errorUtil.getMessage("prior_date_error"));

		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
	}

	public String processDelete() {
		StateTaxExemptions stateTaxExemp = (StateTaxExemptions) getBean("stateTaxExemptions");
		setOperations("");
		try {
			stateTaxExemp.setCompanyCode(getUserContext().getCompanyCode());
			stateTaxExemp.setAgentId(((PPlusUserContext) getUserContext()).getCurrentAgentPersonal().getAgentId());
			stateTaxExemp.setStateCode(stateCode);
			stateTaxExemp.setExemptionTermDate(exemptionTermination);
			stateTaxExemp.setOverridePercent(overridePercent);
			if (stateExemptIndicator)
				stateTaxExemp.setStateExemptIndicator("Y");
			else
				stateTaxExemp.setStateExemptIndicator("N");

			((StateTaxExemptionsService) getService("stateTaxExemptionsService")).delete(buildServiceParam(),
					stateTaxExemp);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("StateTaxExemptionsBackingBean");
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		return "STATETAXEXEMPTIONS";
	}

	public void onCheckBoxSelect() {
		if (!stateExemptIndicator) {
			setOverridePercent(null);
		} else
			setExemptionTermination(null);
		setStateCodes(stateCode);
	}

	public String addStateRecordBtnClick() {
		setOperations(OPERATION_ADD);
		setStateTaxExemptionsModelSelectedRows("");
		stateDisabling = null;
		setStateCodes(null);
		setOverridePercent(0.00);
		setExemptionTermination(null);
		setStateExemptIndicator(false);
		setFieldChangeInd(false);

		return "STATETAXEXEMPTIONS";
	}

	/**
	 * Respond to a click on the <em>Cancel</em> button. Reset the page to its
	 * initial state
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("StateTaxExemptionsBackingBean");
		return "STATETAXEXEMPTIONS";
	}

	public String getStateTaxExemptionsModelColumnClasses() {
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-center,");
		buf.append("list-column-center,");
		buf.append("list-column-center,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

}
