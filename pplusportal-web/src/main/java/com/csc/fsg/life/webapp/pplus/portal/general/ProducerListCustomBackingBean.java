package com.csc.fsg.life.webapp.pplus.portal.general;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.pplus.portal.arch.bo.ProducerList;
import com.csc.fsg.life.pplus.portal.context.PPlusPortalUserContext;
import com.csc.fsg.life.webapp.pplus.portal.common.PPlusSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class ProducerListCustomBackingBean extends ProducerListBackingBean {

	private FacesErrorUtil errorUtil = null;

	/**
	 * Default constructor.
	 */
	public ProducerListCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.pplus.portal.general.ProducerListCustom");
		
	}

	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();
		performTaxIdSearch();
	}
	
	private void performTaxIdSearch() throws BusinessObjectException {
		
		PPlusPortalUserContext userContext = (PPlusPortalUserContext)getUserContext();
		if (userContext.getProducerList() == null)
			userContext.setProducerList((ProducerList)FacesUtils.getRequestAttribute("ProducerList"));
		
		userContext.setCompanyCode(userContext.getDefaultCompanyCode());
		if (userContext.getTaxId() == null)
			userContext.setTaxId((String)FacesUtils.getRequestAttribute("TaxId"));
		
		((PPlusSessionData) getSessionData()).initGeneral();
		producerList = userContext.getProducerList();
		
/*
		// get the beans that hold our configuration info
		WebServiceProviderConfig webServiceProvider = 
			(WebServiceProviderConfig) getBean("webServiceProviderXMLG"); //config for XML Gateway endpoint
		WebServiceConfig webService = 
			(WebServiceConfig) getBean("webServiceProducerList"); // config for Producer List web service
		
		ProducerListWebService webservice = new ProducerListWebService();
		Element result = webservice.run(webServiceProvider, webService);  // pass config for service to run
		
		
		Document response = null;
		String resultCode = "false";

		response = result.getOwnerDocument();

		
		// check the result code to see if the service failed
		NodeList nList = response.getElementsByTagName("ResultCode");
		Element resElement = (Element) nList.item(0);
		if(resElement != null) {
			resultCode = resElement.getFirstChild().getNodeValue();
		
			if (resultCode.equals("Failure")) {
				// problem
			}
		}
		
		nList = response.getElementsByTagName("ns2:Party");
		log.info("Number of items: " + nList.getLength());
		
		if (nList != null) {
			
			producerList = new ProducerListImpl();
			
			for(int i = 0; i < nList.getLength();i++)
			{	
				resElement = (Element) nList.item(i);
				
				// get the Producer element
				NodeList pList = resElement.getElementsByTagName("ns2:Producer");
				
				// if there is not a Producer element then get out
				if(pList.getLength() == 0)
					continue;
				
				ProducerListAgtList a = new ProducerListAgtListImpl();
				
				// set name
				NodeList nameNL = resElement.getElementsByTagName("ns2:FullName");
				if(nameNL != null)
				{
					Node name = nameNL.item(0);
					if(name != null)
						a.setName( name.getFirstChild().getNodeValue());
				}
				
				Node prodN = pList.item(0); 
				Node carrierApp = prodN.getFirstChild();// CarrierAppointment Node
				
				NodeList carrierNL = carrierApp.getChildNodes();
				for(int k = 0;k < carrierNL.getLength(); k++)
				{
					Node cnode = carrierNL.item(k);
					
					if(cnode.getNodeName().equals("ns2:CompanyProducerID"))
						a.setAgentId(cnode.getFirstChild().getNodeValue()); // set Producer Id
					if(cnode.getNodeName().equals("ns2:CarrierCode"))
						a.setCompanyCode(cnode.getFirstChild().getNodeValue()); // set Company Code
					if(cnode.getNodeName().equals("ns2:AppointmentCategory"))
						a.setAgencyNumber(cnode.getFirstChild().getNodeValue()); // set Agency Number
					if(cnode.getNodeName().equals("ns2:CarrierApptStatus"))
						//a.setAgencyNumber(cnode.getNodeValue()); // set status
						a.setAgentStatus("A");
					
						
				}
				producerList.getProducerListAgtList().add(a);
			}
			

		} else {
			// there are no producers... something went wrong.
			log.error("Web Service returned valid return code, but there were no producers returned");
		}

	}
	*/	
	}
	
	public void producerListAgtListSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException,
	BusinessException 
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) 
		{
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		PPlusPortalUserContext userContext = (PPlusPortalUserContext)getUserContext();
		userContext.setProducerListAgtList(getProducerListAgtListSelectedObject());
		if (userContext.getProducerListAgtList() != null && userContext.getProducerListAgtList().getCompanyCode() != null)
			userContext.setCompanyCode(userContext.getProducerListAgtList().getCompanyCode());
		
		setFieldChangeInd(false);
		((PPlusSessionData) getSessionData()).initGeneral();
		
		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"ProducerSummary");
		
		FacesContext.getCurrentInstance().renderResponse();
	}

}
