package com.csc.fsg.life.webapp.pplus.portal.general;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.portal.config.WebServiceConfig;
import com.csc.fsg.life.pplus.portal.config.WebServiceProviderConfig;
import com.csc.fsg.life.pplus.portal.context.PPlusPortalUserContext;
import com.csc.fsg.life.pplus.portal.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.portal.producer.bo.AddressMainAgentAddress;
import com.csc.fsg.life.pplus.portal.producer.copyobject.AddressDetailCopyObject;
import com.csc.fsg.life.pplus.portal.producer.copyobject.AddressMainAgentAddressCopyObject;
import com.csc.fsg.life.pplus.portal.producer.copyobject.AddressMainCopyObject;
import com.csc.fsg.life.pplus.portal.webservice.ProducerAddressesAddWebService;
import com.csc.fsg.life.pplus.portal.webservice.ProducerAddressesChgWebService;
import com.csc.fsg.life.pplus.portal.webservice.ProducerAddressesWebService;
import com.csc.fsg.life.webapp.pplus.portal.common.PPlusSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class ProducerDemographicsCustomBackingBean extends ProducerDemographicsBackingBean {

	private FacesErrorUtil errorUtil = null;
	private AddressDetail addressDetail;
	private String serviceResult = "fail"; 

	/**
	 * Default constructor.
	 */
	public ProducerDemographicsCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.pplus.portal.general.ProducerDemographicsCustom");
	}

	public void init() throws BusinessException {
		if (isInitialized())
			return;

		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		sessionData.initGeneral();
		super.init();
		addressMain = new AddressMainCopyObject();
		fetchIndex();
		
	}

	private void fetchIndex() {
		
		PPlusPortalUserContext userContext = (PPlusPortalUserContext)getUserContext();
		List<AddressMainAgentAddress> tempList = new ArrayList<AddressMainAgentAddress>();
		// get the beans that hold our configuration info
		WebServiceProviderConfig webServiceProvider = (WebServiceProviderConfig) getBean("webServiceProviderXMLG"); //config for XML Gateway endpoint
		WebServiceConfig webService = (WebServiceConfig) getBean("webServiceProducerAddresses"); // config for Producer List web service
		
		ProducerAddressesWebService webservice = new ProducerAddressesWebService();
		webservice.setAgentId(DAOUtils.getJustifiedString(userContext.getProducerListAgtList().getAgentId().toUpperCase(), 10));
		webservice.setCompanyCode(userContext.getProducerListAgtList().getCompanyCode().toUpperCase());
		
		// run the web service and return a result
		Element result = webservice.run(webServiceProvider, webService);  // pass config for service to run
		
		Document response = null;
		String resultCode = "false";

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
		
		nList = response.getElementsByTagNameNS("*","Party");
		log.info("Number of items: " + nList.getLength());
		if (nList != null) {
			for(int i = 0; i < nList.getLength();i++)
			{	
				resElement = (Element) nList.item(i);
				// get the Address element
				NodeList pList = resElement.getElementsByTagNameNS("*","Address");
				
				// if there is not a Address element then get out
				if(pList.getLength() > 0) {
				AddressMainAgentAddress a;
				try 
				{
					a = new AddressMainAgentAddressCopyObject();
					Node prodN = pList.item(0); 
					Node carrierApp = prodN.getFirstChild();// CarrierAppointment Node
					String zipCode;
					NodeList carrierNL = prodN.getChildNodes();//carrierApp.getChildNodes();
					for(int k = 0;k < carrierNL.getLength(); k++)
					{
						Node cnode = carrierNL.item(k);
						try{
						if(cnode.getNodeName().equals("AddressTypeCode"))
							a.setAddressType(Long.valueOf(cnode.getAttributes().item(0).getNodeValue())); // set Address Type Code
						if(cnode.getNodeName().equals("Line1"))
							a.setAddressLine1(cnode.getFirstChild().getNodeValue()); // set Line1 
						if(cnode.getNodeName().equals("Line2"))
							a.setAddressLine2(cnode.getFirstChild().getNodeValue()); // set Line2
						if(cnode.getNodeName().equals("Line3"))
							a.setAddressLine3(cnode.getFirstChild().getNodeValue()); // set Line3
						if(cnode.getNodeName().equals("City"))
							a.setCityCode(cnode.getFirstChild().getNodeValue());	 // set City
						if(cnode.getNodeName().equals("AddressStateTC"))
							a.setStateCode(cnode.getAttributes().item(0).getNodeValue()); // set State
						if(cnode.getNodeName().equals("AddressCountryTC"))
							a.setCountryCode(cnode.getAttributes().item(0).getNodeValue()); // set Country
						if(cnode.getNodeName().equals("AddressFormatTC"))
							a.setPhysicalRefInd(cnode.getAttributes().item(0).getNodeValue()); // set Physical/ Referential
						if(cnode.getNodeName().equals("Zip")){
							zipCode = cnode.getFirstChild().getNodeValue(); // set Zip
							if(zipCode.length()>4)
							{
								a.setZipPrefix(zipCode.substring(0, 5));
								if(zipCode.length()>5)
								{
									a.setZipSuffix(zipCode.substring(5, zipCode.length()));
								}
							}else{
								a.setZipPrefix(zipCode);
								a.setZipSuffix("");
							}
						}
						if(cnode.getNodeName().equals("OLifEExtension"))
						{
							NodeList addExtn = cnode.getChildNodes(); // set Physical/ Referential
							Node anode = addExtn.item(0);
							for(int l = 0;l < carrierNL.getLength(); l++)
							{
								if(anode.getChildNodes().item(l) !=null)
								{
									if(anode.getChildNodes().item(l).getNodeName().equals("Timestamp"))
										a.setTimeStamp(anode.getChildNodes().item(l).getFirstChild().getNodeValue());
									if(anode.getChildNodes().item(l).getNodeName().equals("Line4"))
										a.setAddressLine4(anode.getChildNodes().item(l).getFirstChild().getNodeValue());
								}
							}
						}
						}catch (BusinessObjectException e) {
							e.printStackTrace();
						} catch (DOMException e) {
							e.printStackTrace();
						}
					}
					
					a.setAddressId(userContext.getProducerListAgtList().getAgentId());
					a.setCompanyCode(userContext.getProducerListAgtList().getCompanyCode());
					carrierApp = prodN.getChildNodes().item(1);// CarrierAppointment Node
					carrierNL = carrierApp.getChildNodes();
					for(int k = 0;k < carrierNL.getLength(); k++)
					{
						Node cnode = carrierNL.item(k);
						if(cnode.getNodeName().equals("CompanyProducerID"))
							a.setAddressId(cnode.getFirstChild().getNodeValue()); // set Producer Id
						if(cnode.getNodeName().equals("CarrierCode"))
							a.setCompanyCode(cnode.getFirstChild().getNodeValue()); // set Company Code
					}
					tempList.add(a);
				} catch (CopyObjectException e1) {
					e1.printStackTrace();
				} catch (BusinessObjectException e) {
					e.printStackTrace();
				}
				catch(Exception e) 
		        {
		        }
			}
		} 
		}else 
		{
			// there are no producers... something went wrong.
			log.error("Web Service returned valid return code, but there were no producers returned");
		}
		
		for (AddressMainAgentAddress addr : tempList) {
			for (SelectItem it : getAddressTypeOptions()) {
				if ((addr.getAddressType().toString().length() == 1 
						&& ("0"+addr.getAddressType().toString()).equalsIgnoreCase(it.getValue().toString()))
			|| (addr.getAddressType().toString().length() == 2 && addr.getAddressType().toString().equalsIgnoreCase(it.getValue().toString())))
					addressMain.getAddressMainAgentAddress().add(addr);
			}
		}
		
	}
	
	public void addressMainAgentAddressSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if (event.getNewValue() == "") {
			setAddressMainAgentAddressSelectedRows(String.valueOf(event.getOldValue()));
		}
		if(getAddressMainAgentAddressSelectedObject()!=null && getAddressMainAgentAddressSelectedObject().getPhysicalRefInd().equalsIgnoreCase("P")){
			setAddressType(getAddressMainAgentAddressSelectedObject().getAddressTypeR());
			setAddressLine1(getAddressMainAgentAddressSelectedObject().getAddressLine1());
			setAddressLine2(getAddressMainAgentAddressSelectedObject().getAddressLine2());
			setAddressLine3(getAddressMainAgentAddressSelectedObject().getAddressLine3());
			setAddressLine4(getAddressMainAgentAddressSelectedObject().getAddressLine4());
			setCityCode(getAddressMainAgentAddressSelectedObject().getCityCode());
			setStateCode(getAddressMainAgentAddressSelectedObject().getStateCode());
			setCountryCode(getAddressMainAgentAddressSelectedObject().getCountryCode());
			setZipSuffix(getAddressMainAgentAddressSelectedObject().getZipSuffix());
			setZipPrefix(getAddressMainAgentAddressSelectedObject().getZipPrefix());
			}
		else{
			FacesUtils.addErrorMessage("Please contact your CSR to change this address");
		}
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"Demographics");
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Submit button click event
	 * @return
	 * @throws BusinessObjectException
	 */
	public String processSubmit() throws BusinessObjectException
	{
		addressDetail = new AddressDetailCopyObject();
		boolean result = validate();
		String succfail = "";
		if(result == true)
		{
			addressDetail = new AddressDetailCopyObject();
			
			addressDetail.setCompanyCode(((PPlusPortalUserContext)getUserContext()).getProducerListAgtList().getCompanyCode());
			addressDetail.setAddressId(((PPlusPortalUserContext)getUserContext()).getProducerListAgtList().getAgentId());
			addressDetail.setRecordType(Long.valueOf("01"));
			addressDetail.setAddressTypeR(getAddressType());
			addressDetail.setAddressLine1(getAddressLine1());
			addressDetail.setAddressLine2(getAddressLine2());
			addressDetail.setAddressLine3(getAddressLine3());
			addressDetail.setAddressLine4(getAddressLine4());
			addressDetail.setCityCode(getCityCode());
			addressDetail.setStateCode(getStateCode());
			addressDetail.setCountryCode(getCountryCode());
			addressDetail.setZipPostalCode(getZipPrefix() + ((getZipSuffix()!=null)?getZipSuffix():""));
			addressDetail.setReferAddressId("");
			addressDetail.setReferAddressType(0L);
			addressDetail.setReferRecordTypeR("");
			addressDetail.setReferRecordType(0L);
			addressDetail.setPhysicalRefer("P");
			
			if(getCommunicationAction().equalsIgnoreCase("2")) //update
			{ 		
				addressDetail.setTimeStamp(getAddressMainAgentAddressSelectedObject().getTimeStamp());
				succfail = updateMultiAddress();
			}
			else if(getCommunicationAction().equalsIgnoreCase("1"))//add
			{														
				addressDetail.setEffectiveDate(new Date(System.currentTimeMillis()));
				succfail = addMultiAddress();
			}
			else if(getCommunicationAction().equalsIgnoreCase("3"))
			{
				if(getConfirm().equalsIgnoreCase("yes"))
						processDelete();
			}
		}
		else
			return "Demographics";
		
		if(serviceResult.equalsIgnoreCase("pass")){
		FacesUtils.addErrorMessage("Transaction processed successfully");
		FacesUtils.resetManagedBean("ProducerDemographicsBackingBean");
		return "Demographics";
		}
		else return "failure";
	}

	private String updateMultiAddress()
	{
		PPlusPortalUserContext userContext = (PPlusPortalUserContext)getUserContext();
		
		// get the beans that hold our configuration info
		WebServiceProviderConfig webServiceProvider = 
			(WebServiceProviderConfig) getBean("webServiceProviderXMLG"); //config for XML Gateway endpoint
		WebServiceConfig webService = 
			(WebServiceConfig) getBean("webServiceProducerAddressesUpdate"); // config for Producer List web service
		
		ProducerAddressesAddWebService webservice = new ProducerAddressesAddWebService();
		webservice.setAddressId(DAOUtils.getJustifiedString(userContext.getProducerListAgtList().getAgentId().toUpperCase(), 10));
		webservice.setCompanyCode(userContext.getProducerListAgtList().getCompanyCode().toUpperCase());
		webservice.setAddressType(Long.parseLong(getAddressType()));
		webservice.setAddressLine1(addressDetail.getAddressLine1());
		webservice.setAddressLine2(addressDetail.getAddressLine2());
		webservice.setAddressLine3(addressDetail.getAddressLine3());
		webservice.setAddressLine4(addressDetail.getAddressLine4());
		webservice.setCity(addressDetail.getCityCode());
		webservice.setState(addressDetail.getStateCode());
		webservice.setCountryCode(addressDetail.getCountryCode());
		webservice.setZipPostalCode(addressDetail.getZipPostalCode());
		webservice.setReferAddressId("");
		webservice.setReferAddressType(0L);
		webservice.setReferRecordType(0L);
		webservice.setLastChgDate(new Date(System.currentTimeMillis()));
		webservice.setLastChgOperator(getUserContext().getUserId());
		webservice.setEffectiveDate(new Date(System.currentTimeMillis()));
		webservice.setPhysicalRefer(addressDetail.getPhysicalRefer());
		webservice.setTimeStamp(addressDetail.getTimeStamp());
			
		// run the web service and return a result
		Element result = webservice.run(webServiceProvider, webService);  // pass config for service to run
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
			} else {
				serviceResult = "pass";
				return "Success";
			}
		}
		serviceResult="pass";
		return "Failure";
	}

	private String addMultiAddress() {
		
		PPlusPortalUserContext userContext = (PPlusPortalUserContext)getUserContext();
		
		// get the beans that hold our configuration info
		WebServiceProviderConfig webServiceProvider = 
			(WebServiceProviderConfig) getBean("webServiceProviderXMLG"); //config for XML Gateway endpoint
		WebServiceConfig webService = 
			(WebServiceConfig) getBean("webServiceProducerAddressesAdd"); // config for Producer List web service
		
		ProducerAddressesAddWebService webservice = new ProducerAddressesAddWebService();
		webservice.setAddressId(DAOUtils.getJustifiedString(userContext.getProducerListAgtList().getAgentId().toUpperCase(), 10));
		webservice.setCompanyCode(userContext.getProducerListAgtList().getCompanyCode().toUpperCase());
		webservice.setAddressType(Long.parseLong(getAddressType()));
		webservice.setAddressLine1(addressDetail.getAddressLine1());
		webservice.setAddressLine2(addressDetail.getAddressLine2());
		webservice.setAddressLine3(addressDetail.getAddressLine3());
		webservice.setAddressLine4(addressDetail.getAddressLine4());
		webservice.setCity(addressDetail.getCityCode());
		webservice.setState(addressDetail.getStateCode());
		webservice.setCountryCode(addressDetail.getCountryCode());
		webservice.setZipPostalCode(addressDetail.getZipPostalCode());
		webservice.setReferAddressId("");
		webservice.setReferAddressType(0L);
		webservice.setReferRecordType(0L);
		webservice.setLastChgDate(new Date(System.currentTimeMillis()));
		webservice.setLastChgOperator(getUserContext().getUserId());
		webservice.setEffectiveDate(new Date(System.currentTimeMillis()));
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-HH.mm.ss.SSS000");
		Timestamp timestamp = new Timestamp(0);
		webservice.setTimeStamp(timestamp.toString());
		
		// run the web service and return a result
		Element result = webservice.run(webServiceProvider, webService);  // pass config for service to run
		
		Document response = null;
		String resultCode = "false";
		response = result.getOwnerDocument();

		// check the result code to see if the service failed
		NodeList nList = response.getElementsByTagNameNS("*","ResultCode");
		Element resElement = (Element) nList.item(0);
		if (resElement != null && resElement.getFirstChild() != null) {
			resultCode = resElement.getFirstChild().getNodeValue();
			if (resultCode.equals("Failure")) {
				// problem
			} else {
				serviceResult = "pass";
				return "Success";
			}
		}
		serviceResult="pass";
		return "Failure";
	}
	
	private boolean validate() 
	{
		boolean isDataCorrect = true;
		try 
		{
			if(getAddressType().trim().equalsIgnoreCase(""))
			{
				FacesUtils.addErrorMessage("addressType",errorUtil.getMessage("addressType_empty_error"));
				isDataCorrect = false;
			}
			else if(getCommunicationAction().equalsIgnoreCase("1"))
			{
				addressDetail.setAddressTypeR(getAddressType());
				for(int i=0;i<getAddressMainAgentAddressTableModel().size();i++)
				{
					AddressMainAgentAddress addrMainTable = (AddressMainAgentAddress)getAddressMainAgentAddressTableModel().get(i);
					if(addressDetail.getAddressType().compareTo(addrMainTable.getAddressType())==0)
					{
						FacesUtils.addErrorMessage("addressType",errorUtil.getMessage("addressExists_error"));
						isDataCorrect = false;
						break;
					}
				}
			}
			
			if(getCommunicationAction().equalsIgnoreCase("3"))
			{
				if(getAddressType().equalsIgnoreCase("15")){
					FacesUtils.addErrorMessage(errorUtil.getMessage("prim_add_delete_error"));
					isDataCorrect = false;
				}
			}
			
			//Line 1
			if(getAddressLine1()==null || getAddressLine1().trim().equalsIgnoreCase(""))
			{
				FacesUtils.addErrorMessage("addressLine1",errorUtil.getMessage("address1stLine_empty_error"));
				isDataCorrect = false;
			}

			//city
			if(getCityCode()==null || getCityCode().trim().equalsIgnoreCase(""))
			{
				FacesUtils.addErrorMessage("cityCode",errorUtil.getMessage("city_empty_error"));
				isDataCorrect = false;
			}

			//zip code
			if(getZipPrefix() ==null || getZipPrefix().trim().equalsIgnoreCase("") || !getZipPrefix().matches("[0-9]+") || getZipPrefix().trim().length()<5)
			{
				FacesUtils.addErrorMessage("zipPrefix",errorUtil.getMessage("invalidZip_error"));
				isDataCorrect = false;
			}
			else if(getZipSuffix()!=null && !getZipSuffix().trim().equalsIgnoreCase(""))
					addressDetail.setZipPostalCode(getZipPrefix() + getZipSuffix());

			//state
			if(getStateCode().trim().equalsIgnoreCase(""))
			{
				FacesUtils.addErrorMessage("stateCode",errorUtil.getMessage("state_empty_error"));
				isDataCorrect = false;
			}
			//country
			if(getCountryCode().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("countryCode",errorUtil.getMessage("country_empty_error"));
				isDataCorrect = false;
			}
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
		return isDataCorrect;
	}

	/** 
	 *  Value Change Listener
	 *  for 
	 *  Action Field
	**/
	public void processAction(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) 
		{
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if(getCommunicationAction().equalsIgnoreCase("1"))
		{
			setAddressType("");
			setAddressLine1("");
			setAddressLine2("");
			setAddressLine3("");
			setAddressLine4("");
			setCityCode("");
			setStateCode(" ");
			setCountryCode(" ");
			setZipSuffix("");
			setZipPrefix("");
			setAddressMainAgentAddressSelectedRows("");
		}
		if(getCommunicationAction().equalsIgnoreCase("2") || getCommunicationAction().equalsIgnoreCase("3"))
		{
			
			if(getAddressMainAgentAddressSelectedObject()==null)
			{
				FacesUtils.addErrorMessage("No row Selected");
				setCommunicationAction(" ");
			}
		}
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "Demographics");
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Delete button click event
	 * @return
	 * @throws BusinessObjectException
	 */
	public void processDelete() throws BusinessObjectException
	{
		addressDetail = new AddressDetailCopyObject();
		addressDetail.setCompanyCode(((PPlusPortalUserContext)getUserContext()).getProducerListAgtList().getCompanyCode());
		addressDetail.setAddressId(((PPlusPortalUserContext)getUserContext()).getProducerListAgtList().getAgentId());
		addressDetail.setRecordType(Long.valueOf("01"));
		addressDetail.setAddressTypeR(getAddressType());
		addressDetail.setAddressLine1(getAddressLine1());
		addressDetail.setAddressLine2(getAddressLine2());
		addressDetail.setAddressLine3(getAddressLine3());
		addressDetail.setAddressLine4(getAddressLine4());
		addressDetail.setCityCode(getCityCode());
		addressDetail.setStateCode(getStateCode());
		addressDetail.setCountryCode(getCountryCode());
		addressDetail.setZipPostalCode(getZipPrefix() + ((getZipSuffix()!=null)?getZipSuffix():""));
		addressDetail.setReferAddressId("");
		addressDetail.setReferAddressType(0L);
		addressDetail.setReferRecordTypeR("");
		addressDetail.setReferRecordType(0L);
		addressDetail.setTimeStamp(getAddressMainAgentAddressSelectedObject().getTimeStamp());
		//String result = deleteMultiAddress();
		//return "Demographics";
		deleteMultiAddress();
	}
	
	private String deleteMultiAddress() {
		
		PPlusPortalUserContext userContext = (PPlusPortalUserContext)getUserContext();
		
		// get the beans that hold our configuration info
		WebServiceProviderConfig webServiceProvider = (WebServiceProviderConfig) getBean("webServiceProviderXMLG"); //config for XML Gateway endpoint
		WebServiceConfig webService = (WebServiceConfig) getBean("webServiceProducerAddressesDelete"); // config for Producer List web service
		
		ProducerAddressesChgWebService webservice = new ProducerAddressesChgWebService();
		webservice.setAddressId(DAOUtils.getJustifiedString(userContext.getProducerListAgtList().getAgentId().toUpperCase(), 10));
		webservice.setCompanyCode(userContext.getProducerListAgtList().getCompanyCode().toUpperCase());
		webservice.setAddressType(Long.parseLong(getAddressType()));
		webservice.setAddressLine1(getAddressMainAgentAddressSelectedObject().getAddressLine1());
		webservice.setAddressLine2(getAddressMainAgentAddressSelectedObject().getAddressLine2());
		webservice.setAddressLine3(getAddressMainAgentAddressSelectedObject().getAddressLine3());
		webservice.setAddressLine4(getAddressMainAgentAddressSelectedObject().getAddressLine4());
		webservice.setCity(getAddressMainAgentAddressSelectedObject().getCityCode());
		webservice.setState(getAddressMainAgentAddressSelectedObject().getStateCode());
		webservice.setCountryCode(getAddressMainAgentAddressSelectedObject().getCountryCode());
		webservice.setZipPostalCode(getAddressMainAgentAddressSelectedObject().getZipPrefix() + ((getAddressMainAgentAddressSelectedObject().getZipSuffix()!=null)?getAddressMainAgentAddressSelectedObject().getZipSuffix():""));
		webservice.setReferAddressId("");
		webservice.setReferAddressType(0L);
		webservice.setReferRecordType(0L);
		webservice.setLastChgDate(new Date(System.currentTimeMillis()));
		webservice.setLastChgOperator(getUserContext().getUserId());
		webservice.setEffectiveDate(new Date(System.currentTimeMillis()));
		webservice.setTimeStamp(getAddressMainAgentAddressSelectedObject().getTimeStamp());
			
		// run the web service and return a result
		Element result = webservice.run(webServiceProvider, webService);  // pass config for service to run
		Document response = null;
		String resultCode = "false";
		response = result.getOwnerDocument();

		// check the result code to see if the service failed
		NodeList nList = response.getElementsByTagNameNS("*", "ResultCode");
		Element resElement = (Element) nList.item(0);
		if (resElement != null && resElement.getFirstChild() != null) {
			resultCode = resElement.getFirstChild().getNodeValue();
			if (resultCode.equals("Failure")) {
				// problem
			} else {
				serviceResult = "pass";
				return "Success";
			}
		}
		serviceResult="pass";
		return "Success";
				
	}
	
	public String processCancel() throws BusinessObjectException
	{
		FacesUtils.resetManagedBean("ProducerDemographicsBackingBean");
		return "Demographics";
	}
	
	 /**
	 * Returns the data model for the addressMainAgentAddress table.
	 * @return the data model for the addressMainAgentAddress table.
	 */
	public List getAddressMainAgentAddressTableModel() {	
		// Build a new list so sorting doesn't affect business object.
		addressMainAgentAddressTableModel = new ArrayList();
		if (getAddressMain() != null && getAddressMain().getAddressMainAgentAddress() != null) {
			List valuesBO = getAddressMain().getAddressMainAgentAddress();
			for(int i = 0; i < valuesBO.size(); i++) {
				addressMainAgentAddressTableModel.add(valuesBO.get(i));
			}
		}	
		// Sort list
		addressMainAgentAddressSorter.sort(addressMainAgentAddressTableModel);

		return addressMainAgentAddressTableModel;
	}
	
}
