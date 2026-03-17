package com.csc.fsg.life.webapp.pplus.portal.general;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.portal.arch.bo.ProducerList;
import com.csc.fsg.life.pplus.portal.config.WebServiceConfig;
import com.csc.fsg.life.pplus.portal.config.WebServiceProviderConfig;
import com.csc.fsg.life.pplus.portal.context.PPlusPortalUserContext;
import com.csc.fsg.life.pplus.portal.webservice.ProducerSummaryWebService;
import com.csc.fsg.life.webapp.pplus.portal.common.PPlusSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: PPLUSDEV-2606, ENH1331 */

public class ProducerSummaryCustomBackingBean extends ProducerSummaryBackingBean{

	private FacesErrorUtil errorUtil = null;
	private ProducerList producerList;

	/**
	 * Default constructor.
	 */
	public ProducerSummaryCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.pplus.portal.general.ProducerSummaryCustom");
		
	}

	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();
		setDataFields();
	}
	
	private void setDataFields() throws BusinessObjectException {
		
		PPlusPortalUserContext userContext = (PPlusPortalUserContext)getUserContext();
		List<Double> a = new ArrayList<Double>();
		
		// get the beans that hold our configuration info
		WebServiceProviderConfig webServiceProvider = 
			(WebServiceProviderConfig) getBean("webServiceProviderXMLG"); //config for XML Gateway endpoint
		WebServiceConfig webService = 
			(WebServiceConfig) getBean("webServiceProducerSummary"); // config for Producer List web service
		
		ProducerSummaryWebService webservice = new ProducerSummaryWebService();
		
		if (userContext.getProducerList() == null)
			userContext.setProducerList((ProducerList)FacesUtils.getRequestAttribute("ProducerList"));
		
		if (userContext.getProducerList() != null && userContext.getProducerList().getProducerListAgtList() != null
				&& userContext.getProducerList().getProducerListAgtList().size() == 1) {

			userContext.setProducerListAgtList(userContext.getProducerList().getProducerListAgtList().get(0));
			webservice.setAgentId(
					DAOUtils.getJustifiedString(userContext.getProducerListAgtList().getAgentId().toUpperCase(), 10));
			webservice.setCompanyCode(userContext.getProducerListAgtList().getCompanyCode().toUpperCase());
		} else if (userContext.getProducerList() != null
				&& userContext.getProducerList().getProducerListAgtList() != null
				&& userContext.getProducerList().getProducerListAgtList().size() > 0) {

			userContext.setProducerListAgtList(userContext.getProducerListAgtList());
			webservice.setAgentId(
					DAOUtils.getJustifiedString(userContext.getProducerListAgtList().getAgentId().toUpperCase(), 10));
			webservice.setCompanyCode(userContext.getProducerListAgtList().getCompanyCode().toUpperCase());
		}
		userContext.setCompanyCode(userContext.getProducerListAgtList().getCompanyCode().toUpperCase());
		if (userContext.getTaxId() == null)
			userContext.setTaxId((String)FacesUtils.getRequestAttribute("TaxId"));
		((PPlusSessionData) getSessionData()).initGeneral();
		
		// run the web service and return a result
		Element result = webservice.run(webServiceProvider, webService);  // pass config for service to run
		
		Document response = null;
		String resultCode = "false";
		String dateField = "";
		response = result.getOwnerDocument();

		// check the result code to see if the service failed
		NodeList nList = response.getElementsByTagName("ResultCode");
		Element resElement = (Element) nList.item(0);
		if(resElement != null && resElement.getFirstChild() != null) {
			resultCode = resElement.getFirstChild().getNodeValue();
			if (resultCode.equals("Failure")) {
				// problem
			}
		}
		
		nList = response.getElementsByTagNameNS("*","StatementDate");
		resElement = (Element) nList.item(0);
		if(resElement != null) {
			dateField = resElement.getFirstChild().getNodeValue();
		}
		try {
			if(dateField.equalsIgnoreCase("00000000"))
				setDeficitBalanceDate(null);
			else
				setDeficitBalanceDate(DateHelper.parseDate(dateField, "MMddyyyy"));
		} catch (ParseException e) {
			e.printStackTrace();
		}
		//setDeficitBalanceDate(new Date(Long.parseLong(dateField)));
		nList = response.getElementsByTagNameNS("*","PeriodicBalanceYTDInfo");
		log.info("Number of items: " + nList.getLength());
				
		if (nList != null) 
		{
			for(int i = 0; i < nList.getLength();i++)
			{	
				resElement = (Element) nList.item(i);
				// set name
				NodeList nameNL = resElement.getElementsByTagNameNS("*","BalanceAmt");
				if(nameNL != null)
				{
					Node name = nameNL.item(0);
					if(name != null)
						a.add(new Double(name.getFirstChild().getNodeValue()));
				}
			}
		} 
		else 
		{
			// there are no producers... something went wrong.
			log.error("Web Service returned valid return code, but there were no producers returned");
		}
		
		if (nList != null)
		{
			setYtdEarnings(a.get(0).doubleValue());
			setPriorYearEarnings(a.get(1).doubleValue());
			setPrimaryAccountBalance(a.get(2).doubleValue());
			setPendingAdjustments(a.get(3).doubleValue());
			setPendingPayBalance(a.get(4).doubleValue());
			setDeferredAccountBalance(a.get(5).doubleValue());
			setOutstandingAdvanceBalance(a.get(6).doubleValue());
			setDeficitAcct1Balance(a.get(7).doubleValue());
			setDeficitAcct2Balance(a.get(8).doubleValue());
			setDtccAccountBalance(a.get(9).doubleValue());
		}
	}

	public ProducerList getProducerList() {
		return producerList;
	}

	public void setProducerList(ProducerList producerList) {
		this.producerList = producerList;
	}
		
}
