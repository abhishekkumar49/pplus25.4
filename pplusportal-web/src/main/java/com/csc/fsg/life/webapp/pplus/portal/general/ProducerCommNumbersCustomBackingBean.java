package com.csc.fsg.life.webapp.pplus.portal.general;

import java.util.ArrayList;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.portal.config.WebServiceConfig;
import com.csc.fsg.life.pplus.portal.config.WebServiceProviderConfig;
import com.csc.fsg.life.pplus.portal.context.PPlusPortalUserContext;
import com.csc.fsg.life.pplus.portal.producer.bo.AgentPersonalClientCentricData;
import com.csc.fsg.life.pplus.portal.producer.copyobject.AgentPersonalClientCentricDataCopyObject;
import com.csc.fsg.life.pplus.portal.producer.copyobject.AgentPersonalCopyObject;
import com.csc.fsg.life.pplus.portal.webservice.ProducerCommunicationChangeWebService;
import com.csc.fsg.life.pplus.portal.webservice.ProducerCommunicationDeleteWebService;
import com.csc.fsg.life.pplus.portal.webservice.ProducerCommunicationInquireWebService;
import com.csc.fsg.life.pplus.portal.webservice.ProducerCommunicationUpdateWebService;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class ProducerCommNumbersCustomBackingBean extends
		ProducerCommNumbersBackingBean {

	private FacesErrorUtil errorUtil = null;
	private String serviceResult = "fail"; 

	/**
	 * Default constructor.
	 */
	public ProducerCommNumbersCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.pplus.portal.general.ProducerCommNumbersCustom");

	}

	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();
		agentPersonal = new AgentPersonalCopyObject();
		agentPersonalClientCentricData = new AgentPersonalClientCentricDataCopyObject();
		if (getOperationCommNum() == null
				|| getOperationCommNum().equalsIgnoreCase(""))
			setOperationCommNum("INQUIRY");

		inquire();

	}

	/**
	 * Inquires the Index
	 * 
	 * @throws BusinessObjectException
	 */
	private void inquire() throws BusinessObjectException {

		PPlusPortalUserContext userContext = (PPlusPortalUserContext) getUserContext();

		// get the beans that hold our configuration info
		WebServiceProviderConfig webServiceProvider = (WebServiceProviderConfig) getBean("webServiceProviderXMLG"); // config for XML Gateway endpoint
		WebServiceConfig webService = (WebServiceConfig) getBean("webServiceProducerCommunicationInquire"); // config for Producer Comm Numbers web service

		ProducerCommunicationInquireWebService webservice = new ProducerCommunicationInquireWebService();
		webservice.setAgentId(DAOUtils.getJustifiedString(userContext
				.getProducerListAgtList().getAgentId().toUpperCase(), 10));
		webservice.setCompanyCode(userContext.getProducerListAgtList()
				.getCompanyCode().toUpperCase());

		// run the web service and return a result
		Element result = webservice.run(webServiceProvider, webService); // pass
		// config for service to run

		Document response = null;
		String resultCode = "false";
		response = result.getOwnerDocument();

		// check the result code to see if the service failed
		NodeList nList = response.getElementsByTagName("ResultCode");
		Element resElement = (Element) nList.item(0);
		if (resElement != null && resElement.getFirstChild() != null) {
			resultCode = resElement.getFirstChild().getNodeValue();

			if (resultCode.equals("Failure")) {
				// problem
			}
		}
		nList = response.getElementsByTagNameNS("*","Phone");
		log.info("Number of items: " + nList.getLength());

		if (nList != null) {

			for (int i = 0; i < nList.getLength(); i++) {
				com.csc.fsg.life.pplus.portal.producer.bo.AgentPersonalClientCentricData a;
				resElement = (Element) nList.item(i);
				a = new AgentPersonalClientCentricDataCopyObject();
				String breakLoop = "";
				// set Phone type
				NodeList nameNL = resElement.
						getElementsByTagNameNS("*","PhoneTypeCode");
				if (nameNL != null) {
					Node name = nameNL.item(0);
					if (name != null) {
						a.setCommunicationType(name.getAttributes().item(0).getNodeValue());
								
					}
				}
				// set dial number
				nameNL = resElement.getElementsByTagNameNS("*","DialNumber");

				if (nameNL != null) {
					Node name1 = nameNL.item(0);
					if (name1 != null) {
						a.setCommunicationNum(name1.getFirstChild()
								.getNodeValue());
					}
				}
				if (a.getCommunicationType().trim().length() == 0)
					break;
				 String acordRef="no";
				for(int j=0;j<getAgentPersonalClientCentricDataCommunicationTypeOptions().size();j++){
					acordRef="no";
					if(a.getCommunicationType().trim().equalsIgnoreCase(getAgentPersonalClientCentricDataCommunicationTypeOptions().get(j).getValue().toString().trim()))
						{
						acordRef="yes";
							break;
						}
						
				}
				if(acordRef.equalsIgnoreCase("yes"))
						agentPersonal.getAgentPersonalClientCentricData().add(a);
			}
		} else {
			// there are no producers... something went wrong.
			log.error("Web Service returned valid return code, but there were no producers returned");
		}
	}

	/**
	 * Invoked when a row is selected
	 * 
	 * @param event
	 * @throws ServiceManagerException
	 * @throws BusinessException
	 */
	public void agentPersonalClientCentricDataSelectedRowChanged(
			ValueChangeEvent event) throws ServiceManagerException,
			BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (getAgentPersonalClientCentricDataSelectedObject() != null) {
			agentPersonalClientCentricData.setCommunicationNum(getAgentPersonalClientCentricDataSelectedObject().getCommunicationNum());
			agentPersonalClientCentricData.setCommunicationType(getAgentPersonalClientCentricDataSelectedObject().getCommunicationType());
			setOperationCommNum("UPDATE");
			setCommunicationAction("");
		}

		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "COMM_NUMBERS");
		FacesContext.getCurrentInstance().renderResponse();
	}

	public void onActionChange(ValueChangeEvent event)
			throws BusinessObjectException {

		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (event.getNewValue() != null) {
			if (getCommunicationAction().equalsIgnoreCase("A")) {
				agentPersonalClientCentricData.setCommunicationNum("");
				agentPersonalClientCentricData.setCommunicationType("");
				setAgentPersonalClientCentricDataSelectedRows("");
			}

			if (getCommunicationAction().equalsIgnoreCase("D")
					|| getCommunicationAction().equalsIgnoreCase("U")) {
				if (getAgentPersonalClientCentricDataSelectedObject() == null)
					FacesUtils.addErrorMessage("No Row Selected");
			}

		}

		event.getNewValue();
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "COMM_NUMBERS");
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Validates the user's input
	 * 
	 * @return
	 * @throws BusinessException
	 */
	private Boolean validate() throws BusinessException {
		List<?> clientCentricRecords = getAgentPersonalClientCentricDataTableModel();
		String rowIndex = getAgentPersonalClientCentricDataSelectedRows();
		if (getCommunicationAction().trim().equalsIgnoreCase("X")) {
			FacesUtils.addErrorMessage("communicationAction", errorUtil
					.getMessage("Action"));
		}
		if (getCommunicationAction().equalsIgnoreCase("A")
				|| getCommunicationAction().equalsIgnoreCase("U")) {
			if (getAgentPersonalClientCentricData().getCommunicationNum().trim().equalsIgnoreCase("")
					|| getAgentPersonalClientCentricData().getCommunicationNum() == null)
				FacesUtils.addErrorMessage("agentPersonalClientCentricDataCommunicationNum", errorUtil.getMessage("Num"));

			if (getAgentPersonalClientCentricData().getCommunicationType().trim().equalsIgnoreCase("")
					|| getAgentPersonalClientCentricData().getCommunicationType() == null)
				FacesUtils.addErrorMessage("agentPersonalClientCentricDataCommunicationType", errorUtil.getMessage("Type"));

		}
		if (getCommunicationAction().equalsIgnoreCase("A")) {
			if (clientCentricRecords.size() > 49) {
				FacesUtils.addErrorMessage("Maximum number of entries entered");
			}
		}

		for (int i = 0; i < clientCentricRecords.size(); i++) {
			AgentPersonalClientCentricData clientCentricData = (AgentPersonalClientCentricData) clientCentricRecords
					.get(i);
			// First check if clearing house number already exist
			if (clientCentricData.getCommunicationType().equalsIgnoreCase(
					agentPersonalClientCentricData.getCommunicationType())) {
				// If no row is selected
				if (rowIndex == null || rowIndex.trim().length() == 0) {
					FacesUtils.addErrorMessage("agentPersonalClientCentricDataCommunicationType", errorUtil.getMessage("comm_type_exists"));
				}
			}
		}

		return FacesUtils.hasErrorMessages();
	}

	/**
	 * submits the transaction
	 * 
	 * @throws BusinessException
	 */
	public String processSubmit() throws BusinessException {
		if (!validate()) {
			if (getCommunicationAction().equalsIgnoreCase("A"))// Add
			{
				processAdd();
			}
			if (getCommunicationAction().equalsIgnoreCase("U"))// Update
			{
				processUpdate();
			}
			if (getCommunicationAction().equalsIgnoreCase("D"))// Delete
			{
				if(getConfirm().equalsIgnoreCase("yes"))
					processDelete();
					setConfirm("");
			}
		} else
			return "COMM_NUMBERS";
		
		if(serviceResult.equalsIgnoreCase("pass"))
		{
			FacesUtils.addErrorMessage("Transaction processed successfully");
			FacesUtils.resetManagedBean("ProducerCommNumbersBackingBean");
			return "COMM_NUMBERS";
		}
		else return "failure";

	}

	/**
	 * updates the record
	 */
	private void processUpdate() {

		PPlusPortalUserContext userContext = (PPlusPortalUserContext) getUserContext();

		// get the beans that hold our configuration info
		WebServiceProviderConfig webServiceProvider = (WebServiceProviderConfig) getBean("webServiceProviderXMLG"); // config for XML Gateway endpoint
		WebServiceConfig webService = (WebServiceConfig) getBean("webServiceProducerCommunicationChange"); // config for Producer List web service

		ProducerCommunicationChangeWebService webservice = new ProducerCommunicationChangeWebService();
		webservice.setProducerId(DAOUtils.getJustifiedString(userContext
				.getProducerListAgtList().getAgentId().toUpperCase(), 10));
		webservice.setCompanyCode(userContext.getProducerListAgtList().getCompanyCode().toUpperCase());
		if (agentPersonalClientCentricData.getCommunicationType().trim().equalsIgnoreCase("20")) {
			webservice.setEmailTypeCode(agentPersonalClientCentricData
					.getCommunicationType());
			webservice.setAddrLine(agentPersonalClientCentricData
					.getCommunicationNum());
			webservice.setDialNumber("");
			webservice.setPhoneTypeCode("");
		} else {
			webservice.setDialNumber(agentPersonalClientCentricData
					.getCommunicationNum());
			webservice.setPhoneTypeCode(agentPersonalClientCentricData
					.getCommunicationType());
			webservice.setEmailTypeCode("");
			webservice.setAddrLine("");
		}

		// run the web service and return a result
		Element result = webservice.run(webServiceProvider, webService); 

		Document response = null;
		String resultCode = "false";
		response = result.getOwnerDocument();

		// check the result code to see if the service failed
		NodeList nList = response.getElementsByTagName("ResultCode");
		Element resElement = (Element) nList.item(0);
		if (resElement != null && resElement.getFirstChild() != null) {
			resultCode = resElement.getFirstChild().getNodeValue();
			if (resultCode.equals("Failure")) {
				// problem
			}
		}
		serviceResult="pass";
	}

	/**
	 * Deletes the record
	 */
	private void processDelete() {

		PPlusPortalUserContext userContext = (PPlusPortalUserContext) getUserContext();

		// get the beans that hold our configuration info
		WebServiceProviderConfig webServiceProvider = (WebServiceProviderConfig) getBean("webServiceProviderXMLG"); // config for XML Gateway endpoint
		WebServiceConfig webService = (WebServiceConfig) getBean("webServiceProducerCommunicationDelete"); // config for Producer List web service

		ProducerCommunicationDeleteWebService webservice = new ProducerCommunicationDeleteWebService();
		webservice.setProducerId(DAOUtils.getJustifiedString(userContext
				.getProducerListAgtList().getAgentId().toUpperCase(), 10));
		webservice.setCompanyCode(userContext.getProducerListAgtList()
				.getCompanyCode().toUpperCase());
		if (agentPersonalClientCentricData.getCommunicationType().trim()
				.equalsIgnoreCase("20")) {
			webservice.setEmailTypeCode(agentPersonalClientCentricData
					.getCommunicationType());
			webservice.setAddrLine(agentPersonalClientCentricData
					.getCommunicationNum());
			webservice.setDialNumber("");
			webservice.setPhoneTypeCode("");
		} else {
			webservice.setDialNumber(agentPersonalClientCentricData
					.getCommunicationNum());
			webservice.setPhoneTypeCode(agentPersonalClientCentricData
					.getCommunicationType());
			webservice.setEmailTypeCode("");
			webservice.setAddrLine("");
		}

		// run the web service and return a result
		Element result = webservice.run(webServiceProvider, webService); 
		Document response = null;
		String resultCode = "false";
		response = result.getOwnerDocument();

		// check the result code to see if the service failed
		NodeList nList = response.getElementsByTagName("ResultCode");
		Element resElement = (Element) nList.item(0);
		if (resElement != null && resElement.getFirstChild() != null) {
			resultCode = resElement.getFirstChild().getNodeValue();
			if (resultCode.equals("Failure")) {
				// problem
			}
		}
		serviceResult="pass";
	}

	/**
	 * Adds a new record
	 */
	private void processAdd() {
		PPlusPortalUserContext userContext = (PPlusPortalUserContext) getUserContext();

		// get the beans that hold our configuration info
		WebServiceProviderConfig webServiceProvider = (WebServiceProviderConfig) getBean("webServiceProviderXMLG"); // config for XML Gateway endpoint
		WebServiceConfig webService = (WebServiceConfig) getBean("webServiceProducerCommunicationUpdate"); // config for Producer List web service

		ProducerCommunicationUpdateWebService webservice = new ProducerCommunicationUpdateWebService();
		userContext.setCompanyCode(userContext.getDefaultCompanyCode());
		webservice.setProducerId(DAOUtils.getJustifiedString(userContext
				.getProducerListAgtList().getAgentId().toUpperCase(), 10));
		webservice.setCompanyCode(userContext.getProducerListAgtList()
				.getCompanyCode().toUpperCase());
		if (agentPersonalClientCentricData.getCommunicationType().trim()
				.equalsIgnoreCase("20")) {
			webservice.setEmailTypeCode(agentPersonalClientCentricData
					.getCommunicationType());
			webservice.setAddrLine(agentPersonalClientCentricData
					.getCommunicationNum());
			webservice.setDialNumber("");
			webservice.setPhoneTypeCode("");
		} else {
			webservice.setDialNumber(agentPersonalClientCentricData.getCommunicationNum());
			webservice.setPhoneTypeCode(agentPersonalClientCentricData.getCommunicationType());
			webservice.setEmailTypeCode("");
			webservice.setAddrLine("");
		}

		// run the web service and return a result
		Element result = webservice.run(webServiceProvider, webService);

		Document response = null;
		String resultCode = "false";
		response = result.getOwnerDocument();

		// check the result code to see if the service failed
		NodeList nList = response.getElementsByTagName("ResultCode");
		Element resElement = (Element) nList.item(0);
		if (resElement != null && resElement.getFirstChild() != null) {
			resultCode = resElement.getFirstChild().getNodeValue();
			if (resultCode.equals("Failure")) {
				// problem
			}
		}
		serviceResult="pass";
	}

	public String processCancel() {
		FacesUtils.resetManagedBean("ProducerCommNumbersBackingBean");
		return "COMM_NUMBERS";
	}
	
	/**
	 * Returns the data model for the agentPersonalClientCentricData table.
	 * @return the data model for the agentPersonalClientCentricData table.
	 */
	public List getAgentPersonalClientCentricDataTableModel() {	
		// Build a new list so sorting doesn't affect business object.
		agentPersonalClientCentricDataTableModel = new ArrayList();
		
		if (getAgentPersonal() != null && getAgentPersonal().getAgentPersonalClientCentricData() != null) {
			List valuesBO = getAgentPersonal().getAgentPersonalClientCentricData();
			for(int i = 0; i < valuesBO.size(); i++) {
				agentPersonalClientCentricDataTableModel.add(valuesBO.get(i));
			}
		}
		// Sort list
		agentPersonalClientCentricDataSorter.sort(agentPersonalClientCentricDataTableModel);

		return agentPersonalClientCentricDataTableModel;
	}


}
