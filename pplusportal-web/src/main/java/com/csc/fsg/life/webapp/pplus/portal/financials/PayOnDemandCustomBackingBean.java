package com.csc.fsg.life.webapp.pplus.portal.financials;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.portal.config.WebServiceConfig;
import com.csc.fsg.life.pplus.portal.config.WebServiceProviderConfig;
import com.csc.fsg.life.pplus.portal.context.PPlusPortalUserContext;
import com.csc.fsg.life.pplus.portal.webservice.PayOnDemandInquireWebService;
import com.csc.fsg.life.pplus.portal.webservice.PayOnDemandSubmitWebService;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1243, PPLUS-1507, PPLUS-1508, PPLUS-1534, PPLUS-1740, ENH1275, PPLUS-3881 */

public class PayOnDemandCustomBackingBean extends PayOnDemandBackingBean {

	private FacesErrorUtil errorUtil;
	private String podOccurrences;
	private String numRequestAllowed;
	private String paymentMethod;
	private String timeStamp;
	private String mprPodEligibility;
	private String podExclusion;
	private String eftStatus;
	

	public PayOnDemandCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.portal.financials.PayOnDemandCustom");
	}
		
	public void init() throws BusinessException {
		if (isInitialized())
			return;
		super.init();
		fetchPODRecord();
	}
	
	/**
	 * Fetch the POD record
	 */
	private void fetchPODRecord() {

		Element result = invokeWebService();
		
		if (result != null) {
			Document response = result.getOwnerDocument();
			NodeList nodeList = null;
			Node node = null;
			nodeList = response.getElementsByTagNameNS("*","MinPct");
			if (nodeList != null && nodeList.getLength() > 0) {
				node = nodeList.item(0);
				setPercentageAllowed(Double.valueOf(node.getFirstChild().getNodeValue()));
				setPodPctAllowed(getPercentageAllowed());
			}
			
			nodeList = response.getElementsByTagNameNS("*","PaymentForm");
			if (nodeList != null && nodeList.getLength() > 0) {
				node = nodeList.item(0);
				paymentMethod = node.getFirstChild().getNodeValue();
			}
			
			nodeList = response.getElementsByTagNameNS("*","RemittanceAmt");
			if (nodeList != null && nodeList.getLength() > 0) {
				node = nodeList.item(0);
				setNetPodAvail(Double.valueOf(node.getFirstChild().getNodeValue()));
				setPodRequest(getNetPodAvail());
			}
			
			nodeList = response.getElementsByTagNameNS("*","PreviousBalanceAmt");
			if (nodeList != null && nodeList.getLength() == 2) {
				node = nodeList.item(0);
				setOutstandingPodAmt(Double.valueOf(node.getFirstChild().getNodeValue()));
				node = nodeList.item(1);
				setMinimumPodAmt(Double.valueOf(node.getFirstChild().getNodeValue()));
			}
			
			nodeList = response.getElementsByTagNameNS("*","NetNewCommissionAmt");
			if (nodeList != null && nodeList.getLength() > 0) {
				node = nodeList.item(0);
				setCurrentGrossComp(Double.valueOf(node.getFirstChild().getNodeValue()));
			}
			
			nodeList = response.getElementsByTagNameNS("*","NewBalanceAmt");
			if (nodeList != null && nodeList.getLength() == 2) {
				node = nodeList.item(0);
				setPendGrossComp(Double.valueOf(node.getFirstChild().getNodeValue()));
				node = nodeList.item(1);
				setMaximumPodAmt(Double.valueOf(node.getFirstChild().getNodeValue()));
			}
			
			nodeList = response.getElementsByTagNameNS("*","TotalManualAdjustments");
			if (nodeList != null && nodeList.getLength() > 0) {
				node = nodeList.item(0);
				deferredCompensation = Double.valueOf(node.getFirstChild().getNodeValue());
			}
			
			nodeList = response.getElementsByTagNameNS("*","TotalExpenseRecovered");
			if (nodeList != null && nodeList.getLength() > 0) {
				node = nodeList.item(0);
				deficitAcctTerms = Double.valueOf(node.getFirstChild().getNodeValue());
			}
			
			nodeList = response.getElementsByTagNameNS("*","TotalChargeBacks");
			if (nodeList != null && nodeList.getLength() > 0) {
				node = nodeList.item(0);
				deductions = Double.valueOf(node.getFirstChild().getNodeValue());
			}
			
			nodeList = response.getElementsByTagNameNS("*","TotalEarningsATD");
			if (nodeList != null && nodeList.getLength() > 0) {
				node = nodeList.item(0);
				setAssignmentsAmt(Double.valueOf(node.getFirstChild().getNodeValue()));
			}
			
			nodeList = response.getElementsByTagNameNS("*","PaymentAmt");
			if (nodeList != null && nodeList.getLength() > 0) {
				node = nodeList.item(0);
				numRequestAllowed = node.getFirstChild().getNodeValue();
			}
			
			nodeList = response.getElementsByTagNameNS("*","TotalCreditAmt");
			if (nodeList != null && nodeList.getLength() > 0) {
				node = nodeList.item(0);
				podOccurrences = node.getFirstChild().getNodeValue();
			}
			
			nodeList = response.getElementsByTagNameNS("*","CreationTime");
			if (nodeList != null && nodeList.getLength() > 0) {
				node = nodeList.item(0);
				timeStamp = node.getFirstChild().getNodeValue();
			}
			
			nodeList = response.getElementsByTagNameNS("*","OLifEExtension");
			if (nodeList != null && nodeList.getLength() > 0) {
				node = nodeList.item(0);
				mprPodEligibility = node.getAttributes().getNamedItem("VendorCode").getNodeValue();
				podExclusion = node.getAttributes().getNamedItem("ExtensionCode").getNodeValue();
				eftStatus = node.getAttributes().getNamedItem("DataRep").getNodeValue();
			}
			validate();
			calculateNetPodAmount();
		} else {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_pod_data_exists"));
		}
	}
	
	/**
	 * Invoke the web service to get the POD data.
	 * 
	 * @return
	 */
	private Element invokeWebService() {
		PPlusPortalUserContext userContext = (PPlusPortalUserContext) getUserContext();

		// get the beans that hold our configuration info
		WebServiceProviderConfig webServiceProvider = (WebServiceProviderConfig) getBean("webServiceProviderXMLG"); // config for XML Gateway endpoint
		WebServiceConfig webServiceConfig = (WebServiceConfig) getBean("webServicePayOnDemandInquire"); // config for Pay On Demand web service

		PayOnDemandInquireWebService payOnDemandWS = new PayOnDemandInquireWebService();
		payOnDemandWS.setAgentId(DAOUtils.getJustifiedString(userContext.getProducerListAgtList().getAgentId().toUpperCase(), 10));
		payOnDemandWS.setCompanyCode(userContext.getProducerListAgtList().getCompanyCode().toUpperCase());

		// run the web service and return a result
		return payOnDemandWS.run(webServiceProvider, webServiceConfig); 
	}
	
	private void calculateNetPodAmount() {
		double newNetPodAvail = (pendGrossComp * podPctAllowed)/100;
		if (newNetPodAvail < minimumPodAmt) {
			netPodAvail = new Double(0.0);
		} else if (newNetPodAvail >= maximumPodAmt) {
			netPodAvail = maximumPodAmt;
		} else {
			netPodAvail = newNetPodAvail;
		}
		podRequest = netPodAvail;
	}
	
	private void validate() {
		
		if (Double.valueOf(podOccurrences) >= Double.valueOf(numRequestAllowed)) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("max_pod_requests"));
		}
		if (getPendGrossComp() <= 0) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_funds_for_pod"));
		}
		if (paymentMethod != null && !paymentMethod.trim().equals("7")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("payment_method_must_be_eft"));
		}
		
		if (!FacesUtils.hasErrorMessages())
			setDisableAll("N");
		
	}
	
	private boolean validateOnSubmit() {
		
		if (getPodRequest() > getNetPodAvail()) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("pod_req_cannot_be_more_than_net_pod_avail"));
		}
		
		if (getPodRequest() < getMinimumPodAmt()) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("pod_req_cannot_be_less_than_min_amt"));
		}
		
		if ((mprPodEligibility != null && mprPodEligibility.equalsIgnoreCase("N"))
				|| (podExclusion != null && podExclusion.equalsIgnoreCase("Y")) || eftStatus == null
				|| !eftStatus.equalsIgnoreCase("A")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("producer_not_eligible"));
		}
		
		if (FacesUtils.hasErrorMessages())
			return false;
		
		return true;
	}
	
	/**
	 * Submits the transaction
	 * 
	 * @throws BusinessException
	 */
	public String processSubmit() {
		
		if (validateOnSubmit()) {
			
			PPlusPortalUserContext userContext = (PPlusPortalUserContext) getUserContext();
			// get the beans that hold our configuration info
			WebServiceProviderConfig webServiceProvider = (WebServiceProviderConfig) getBean("webServiceProviderXMLG"); // config for XML Gateway endpoint
			WebServiceConfig webServiceConfig = (WebServiceConfig) getBean("webServicePayOnDemandSubmit"); // config for Producer List web service

			PayOnDemandSubmitWebService payOnDemandWS = new PayOnDemandSubmitWebService();
			payOnDemandWS.setProducerId(DAOUtils.getJustifiedString(userContext.getProducerListAgtList().getAgentId().toUpperCase(), 10));
			payOnDemandWS.setCompanyCode(userContext.getProducerListAgtList().getCompanyCode().toUpperCase());
			payOnDemandWS.setNetPodAvail(getPodRequest());
			payOnDemandWS.setTimeStamp(timeStamp);

			// run the web service and return a result
			Element result = payOnDemandWS.run(webServiceProvider, webServiceConfig); 
			if (result != null) {
				Document response = result.getOwnerDocument();

				// check the result code to see if the service failed
				NodeList nList = response.getElementsByTagName("ResultCode");
				Element resElement = (Element) nList.item(0);
				String resultCodeVal = resElement.getAttribute("tc");
				if (resultCodeVal != null && resultCodeVal.equals("1")) {
					FacesUtils.addInfoMessage("Transaction processed successfully");
					FacesUtils.resetManagedBean("PayOnDemandBackingBean");
				} else {
					FacesUtils.addInfoMessage("Transaction failed");
				}
			} else {
				FacesUtils.addInfoMessage("Transaction failed");
			}
		}
		
		return "PAYONDEMAND";
	}
	
	public String processCancel() {
		FacesUtils.resetManagedBean("PayOnDemandBackingBean");
		return "PAYONDEMAND";
	}
}
