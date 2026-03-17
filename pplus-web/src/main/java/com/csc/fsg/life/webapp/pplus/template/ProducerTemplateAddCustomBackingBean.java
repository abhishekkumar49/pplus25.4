package com.csc.fsg.life.webapp.pplus.template;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications :  ENH1243, PPLUS-1536, PPLUSDEV-7002, ENH1372, ENH1454  , ENH1447, ENH1445*/

public class ProducerTemplateAddCustomBackingBean extends ProducerTemplateAddBackingBean{
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerTemplateAddCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.template.ProducerTemplateAddCustom");
	}
	public void init()
	throws BusinessException
	{
		// Call framework first.
		if(isInitialized())
			return ;
		
		super.init();
		
		agentTemplate = ((PPlusUserContext)getUserContext()).getCurrentAgentTemplate();
		
		agentTemplatePayInformation = agentTemplate.createAgentTemplatePayInformation();
	}
	
	public String processSubmit() throws BusinessObjectException{
		
		if(!validate())
			return "ProducerTemplateAdd";
		
		agentTemplate.setSexCode("E");
		if(getNetCommissionInd())
			agentTemplate.setNetCommissionInd("Y");
		else
			agentTemplate.setNetCommissionInd("N");
		
		if(getDoNotMail())
			agentTemplate.setDoNotMail("Y");
		else
			agentTemplate.setDoNotMail("N");
		
		if (getPodExclusion()) {
			agentTemplate.setPodExclusion("Y");
		} else {
			agentTemplate.setPodExclusion("N");
		}
		if(agentTemplate.getMinEftOverride()  == 0.0) {
			agentTemplate.setMinEftOverrideInd("N");
		}
		else
			agentTemplate.setMinEftOverrideInd("Y");
		
		agentTemplate.setAgencyNumber(DAOUtils.getJustifiedString(agentTemplate.getAgencyNumber().trim(),6));
		agentTemplate.setEmployeeInd("N");
		agentTemplate.setMasterCompanyCode("TCC");
		agentTemplate.setAgentStatus("A");
		agentTemplate.setPayeeInd("A");
		agentTemplate.setTemplateInd("Y");
		agentTemplate.setTerminationDate(null);
		if(!agentTemplate.getAgentTemplatePayInformation().isEmpty())
			agentTemplate.getAgentTemplatePayInformation().remove(0);
		agentTemplate.getAgentTemplatePayInformation().add(agentTemplatePayInformation);

		if(add().equalsIgnoreCase("failure"))
			return "failure";
		
		setUpMaintenanceContext();
		return "TEMPLATE_MAINT_PRODUCER";
	}
	
	private void setUpMaintenanceContext(){
		((PPlusUserContext)getUserContext()).clearContext();
		((PPlusSessionData) getSessionData()).initTemplate(agentTemplate);
		((PPlusUserContext)getUserContext()).setMode(PPlusUserContext.MODE_TEMPLATE);
	}

	private boolean validate() throws BusinessObjectException {
		
		if(agentTemplate.getAgentType().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("agentTemplateAgentType",errorUtil.getMessage("no_product_type"));
		if(agentTemplate.getAgencyNumber().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("agentTemplateAgencyNumber",errorUtil.getMessage("no_ofc_id"));
		if(agentTemplate.getRegionCode().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("agentTemplateRegionCode",errorUtil.getMessage("no_region"));
		if(agentTemplate.getAddressLine1().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("agentTemplateAddressLine1",errorUtil.getMessage("no_add_line1"));
		if(agentTemplate.getCityCode().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("agentTemplateCityCode",errorUtil.getMessage("no_city_cde"));
		if (agentTemplate.getCountryCode().trim().equalsIgnoreCase("US")
				&& agentTemplate.getStateCode().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("agentTemplateStateCode", errorUtil.getMessage("no_state_code"));
		if(agentTemplate.getCountryCode().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("agentTemplateCountryCode",errorUtil.getMessage("no_country_cde"));
		if(agentTemplatePayInformation.getPaymentMethod().trim().length() == 0)
			FacesUtils.addErrorMessage("agentTemplatePayInformationPaymentMethod", errorUtil.getMessage("invalid_pay_meth"));
		if(agentTemplatePayInformation.getFrequencyCode().trim().length() == 0)
			FacesUtils.addErrorMessage("agentTemplatePayInformationFrequencyCode", errorUtil.getMessage("invalid_freq_cde"));
		//zipcode
		if ((agentTemplate.getCountryCode().trim().equalsIgnoreCase("US"))
				&& (!agentTemplate.getZipPrefix().matches("[0-9]+")
						|| agentTemplate.getZipPrefix().trim().length() < 5)) {
			FacesUtils.addErrorMessage("agentTemplateZipPrefix", errorUtil.getMessage("no_zip_cde"));
		} else if ((agentTemplate.getCountryCode().trim().equalsIgnoreCase("US"))
				&& (agentTemplate.getZipPrefix() == null || agentTemplate.getZipPrefix().trim().equalsIgnoreCase(""))) {
			FacesUtils.addErrorMessage("agentTemplateZipPrefix", errorUtil.getMessage("no_zip_cde"));
		}
		if(!getPodExclusion() && !agentTemplatePayInformation.getPaymentMethod().equalsIgnoreCase("E")){
			FacesUtils.addErrorMessage("podExclusion", errorUtil.getMessage("invalid_payment_method"));
		}
		
		if(getNetCommissionInd())
			if(agentTemplate.getNetCommEligibilityDate()==null)
				FacesUtils.addErrorMessage("agentTemplateNetCommEligibilityDate",errorUtil.getMessage("no_net_comm_dte"));
		if(agentTemplatePayInformation.getStatementMethod().trim().length() == 0)  
		{  
			FacesUtils.addErrorMessage("statementMethod", errorUtil.getMessage("invalid_stat_meth"));  
		} 
		if(!(agentTemplate.getStatementInd().equals("A")|| agentTemplate.getStatementInd().equals("M") || agentTemplate.getStatementInd().equals("S") || 
			     agentTemplate.getStatementInd().equals(""))) 
			{
						FacesUtils.addErrorMessage("agentTemplateStatementInd",errorUtil.getMessage("invalid_statement_ind"));
			}

		if(FacesUtils.hasErrorMessages())
			return false;
		
		return true;
	}
	
	/**
	 * Invoke the business service to perform the add.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String add() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getProducerTemplateAddService().add(param, agentTemplate);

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
	
	public String processCancel() throws BusinessObjectException{
		FacesUtils.resetManagedBean("ProducerTemplateAddBackingBean");
		return "ProducerTemplateAdd";
	}
}
