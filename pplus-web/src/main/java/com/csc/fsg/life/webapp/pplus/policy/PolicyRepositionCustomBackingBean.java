/* Modifications: PPLUS-2537 ,PPLUSDEV-5875*/
package com.csc.fsg.life.webapp.pplus.policy;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.RepositionTrx;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

public class PolicyRepositionCustomBackingBean extends PolicyRepositionBackingBean{
		
	private String cpyCde; 
	private String polNum;
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public PolicyRepositionCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyRepositionCustom");
	}
	
	private PolicyProducerBackingBean policyProducerBackingBean ;
	public PolicyProducerBackingBean getPolicyProducerBackingBean() { return policyProducerBackingBean; }
	public void setPolicyProducerBackingBean(PolicyProducerBackingBean policyProdBackingBean) { policyProducerBackingBean = policyProdBackingBean; }

	private Object pendingEventTrxObject;
	private Object errorEventTrxObject;
	
	public Object getPendingEventTrxObject() { return pendingEventTrxObject; }
	public Object getErrorEventTrxObject() { return errorEventTrxObject; }
	
	public void setPendingEventTrxObject(Object trxObj) { pendingEventTrxObject = trxObj; }
	public void setErrorEventTrxObject(Object trxObj) { errorEventTrxObject = trxObj; }
	
		
		
	public void init() throws BusinessException
	{
		// Call framework first.
		super.init();
		
		PPlusUserContext context = (PPlusUserContext)getUserContext();
		PolicyCommission p = context.getCurrentPolicy();
		
		cpyCde = p.getCompanyCode();
		polNum = p.getPolicyNumber();
		
		setArchiveDate(p.getArchiveDate());
		if(getPendingEventTrxObject() != null || getErrorEventTrxObject() != null)
		{
				if(getErrorEventTrxObject() != null)
					repositionTrx = (RepositionTrx) getErrorEventTrxObject();
				else
					repositionTrx = (RepositionTrx) getPendingEventTrxObject();
				operation = "DELETE/UPDATE" ;
				
			if (repositionTrx.getRepositionTrxTransactionInformation().getRestrictCode() == null
					|| repositionTrx.getRepositionTrxTransactionInformation().getRestrictCode().trim().equals("")) {
				setRestrictionCode("N");
			}else{
				setRestrictionCode(repositionTrx.getRepositionTrxTransactionInformation().getRestrictCode());
			}
		}
		else if(operation == null)
		{
				repositionTrx = (RepositionTrx)getBean("repositionTrx");
				repositionTrx.init(getUserContext());
				
				operation = "ADD" ;
		}
		
	}
	
	private String validate() throws BusinessObjectException {

		if(repositionTrx.getEffectiveDate()==null){
				FacesUtils.addErrorMessage("repositionTrxEffectiveDate" , errorUtil.getMessage("no_eff_dte"));
				return "failure";
			}

		if(repositionTrx.getRepositionTrxTransactionInformation().getProcessDate()==null){
			FacesUtils.addErrorMessage("repositionTrxRepositionTrxTransactionInformationProcessDate", errorUtil.getMessage("no_process_eff_dte"));
				return "failure";
			}

		if(getRestrictionCode()==null){
				FacesUtils.addErrorMessage("restrictionCode", errorUtil.getMessage("invalid_rest_code"));
				return "failure";
			}
		
		if(getRestrictionCode().equalsIgnoreCase("X")){
			FacesUtils.addErrorMessage("restrictionCode", errorUtil.getMessage("sys_gen_rest_cde_entered"));
			return "failure";
		}		
		return "success";
	}

	public String processSubmit() {
		String result;
		// delegate to business service for add processing
		try {
			result = validate();
			if (result.equalsIgnoreCase("success")) {
				ServiceParam param = buildServiceParam();
				preSubmitHook(repositionTrx);

				if (operation.equalsIgnoreCase("DELETE/UPDATE")) {
					//getPolicyRepositionService().update(param, repositionTrx);
					String eventId = null;
					if(getProcessAs().equalsIgnoreCase("1")){
						eventId = "REALT";
						getPolicyRepositionService().dynamicUpdate(param,eventId ,repositionTrx);
					}else if(getProcessAs().equalsIgnoreCase("2")){
						eventId = "E0209";
						getPolicyRepositionService().dynamicUpdate(param,eventId ,repositionTrx);
					}else if(getProcessAs().equalsIgnoreCase("3")){
						System.out.println("what If");
						//getPolicyRepositionService().dynamicAdd(param, repositionTrx);
					}
					((PPlusUserContext) getUserContext()).setRepositionFromPending_ErrorEvent(false);
					FacesUtils.resetManagedBean("PolicyRepositionBackingBean");
				} else if (operation.equalsIgnoreCase("ADD")){
					String eventId = null;
					if(getProcessAs().equalsIgnoreCase("1")){
						eventId = "REALT";
						getPolicyRepositionService().dynamicAdd(param,eventId ,repositionTrx);
					}else if(getProcessAs().equalsIgnoreCase("2")){
						eventId = "E0209";
						getPolicyRepositionService().dynamicAdd(param,eventId ,repositionTrx);
					}else if(getProcessAs().equalsIgnoreCase("3")){
						System.out.println("what If");
						//getPolicyRepositionService().dynamicAdd(param, repositionTrx);
					}
					//getPolicyRepositionService().add(param, repositionTrx);
					
				}
				setFieldChangeInd(false);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				if (getPendingEventTrxObject() != null) {
					FacesUtils.addInfoMessage(errorUtil.getMessage("approv_remov"));
				}
			}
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
	
	public String processDelete() {
		// delegate to business service for add processing
		try {
			ServiceParam param = buildServiceParam();
			if (getPendingEventTrxObject() != null)
				repositionTrx = (RepositionTrx) getPendingEventTrxObject();

			repositionTrx.setActionInd("D");
			getPolicyRepositionService().update(param, repositionTrx);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			setProcessAs(SelectHelper.getDefaultValue(getUserContext(), "RealTimeAction"));
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));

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
		if (getErrorEventTrxObject() != null)
			return "ErrorEvents";

		return "REPOSITION";
	}
	
	private void preSubmitHook(RepositionTrx repositionTrx) {
		try {
			if (operation.equalsIgnoreCase("ADD")) {
				repositionTrx.setCompanyCode(cpyCde);
				repositionTrx.setPolicyNumber(DAOUtils.getJustifiedString(polNum.trim(), 15));
				repositionTrx.setTrxCode("CPR");
				repositionTrx.setReversalCode("");
				repositionTrx.setActionInd("A");
			} else if (operation.equalsIgnoreCase("DELETE/UPDATE")) {
				if (getErrorEventTrxObject() != null) {
					repositionTrx.setRecordType("R");
				}
				repositionTrx.setActionInd("R");
			}
			repositionTrx.getRepositionTrxTransactionInformation().setRestrictCode(getRestrictionCode());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public String processCancel() {
		if (super.isInitialized() && operation.equals("ADD")) {
			FacesUtils.resetManagedBean("PolicyRepositionBackingBean");
		}
		return "REPOSITION";
	}

}
