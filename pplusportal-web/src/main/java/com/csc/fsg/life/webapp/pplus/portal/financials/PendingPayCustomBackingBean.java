package com.csc.fsg.life.webapp.pplus.portal.financials;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.springframework.beans.support.MutableSortDefinition;
import org.springframework.beans.support.PropertyComparator;
import org.springframework.util.StringUtils;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.portal.arch.bo.ProducerPaymentRecords;
import com.csc.fsg.life.pplus.portal.arch.bo.ProducerPaymentRecordsApayOccursData;
import com.csc.fsg.life.pplus.portal.arch.bo.ProducerPaymentRecordsApayOccursDataImpl;
import com.csc.fsg.life.pplus.portal.config.WebServiceConfig;
import com.csc.fsg.life.pplus.portal.config.WebServiceProviderConfig;
import com.csc.fsg.life.pplus.portal.context.PPlusPortalUserContext;
import com.csc.fsg.life.pplus.portal.webservice.PendingPayWebService;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: T0180, ENH1296 */

public class PendingPayCustomBackingBean extends PendingPayBackingBean{
	
	private FacesErrorUtil errorUtil = null;
	private String page = "";
	Element result;

	/**
	 * Default constructor.
	 */
	public PendingPayCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.financials.PendingPayCustom");
	}
	
	
	TreeMap <String, String> policy = new TreeMap<String, String>();
	private ProducerPaymentRecordsApayOccursData producerPaymentRecordsApayOccursData;
	
	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();
		getAgentPaymentRecords();
	}

	//run the webservice to locate data
public String getAgentPaymentRecords() {
		
	try
	{
		PPlusPortalUserContext userContext = (PPlusPortalUserContext)getUserContext();
		
		//Set the table scroller to initial state
		producerPaymentRecordsApayOccursDataDataClearSelectedPage();
		
		producerPaymentRecords = (ProducerPaymentRecords) getBean("producerPaymentRecords");
			

		// get the beans that hold our configuration info
		WebServiceProviderConfig webServiceProvider = 
			(WebServiceProviderConfig) getBean("webServiceProviderXMLG"); //config for XML Gateway endpoint
		WebServiceConfig webService = 
			(WebServiceConfig) getBean("webServicePendingPay"); // config for Pending Pay web service

		PendingPayWebService webservice = new PendingPayWebService();
		webservice.setHistAgentId(DAOUtils.getJustifiedString(userContext.getProducerListAgtList().getAgentId().toUpperCase(), 10));
		webservice.setCompanyCode(userContext.getProducerListAgtList().getCompanyCode().toUpperCase());
		webservice.setAgentType(getSearchType2());
		
		if(getSearchType1().equalsIgnoreCase("SV")){
			webservice.setPayHoldIndicator("N");				
			webservice.setDateBasedOn(getDateSearchType());				
			
			if(getStartDate()!=null)
				webservice.setStartDate(getStartDate());
			if(getEndDate()!=null)
				webservice.setEndDate(getEndDate());
			
			webservice.setAgentType(getSearchType2());
			if(getPolicy()!=null && getPolicy().getValue() != null)
				webservice.setHistoryPolicyNumber(DAOUtils.getJustifiedString(getPolicy().getValue().toString(),15));
				
			 result = webservice.run(webServiceProvider, webService);
			 getAgentPaymentRecords2(); //populate the data
		}
		else if(getSearchType1().equalsIgnoreCase("SH")){
			webservice.setPayHoldIndicator("Y");				
			webservice.setDateBasedOn(getDateSearchType());				
			
			if(getStartDate()!=null)
				webservice.setStartDate(getStartDate());
				if(getEndDate()!=null)
					webservice.setEndDate(getEndDate());
				webservice.setAgentType(getSearchType2());
			if(getPolicy()!=null && getPolicy().getValue() != null)
				webservice.setHistoryPolicyNumber(DAOUtils.getJustifiedString(getPolicy().getValue().toString(),15));
			
			 result = webservice.run(webServiceProvider, webService);
			 getAgentPaymentRecords2(); //populate data
		}
		
		else
		{
		//if search type is not changed
		if(getSearchType2().equalsIgnoreCase("A"))
			setPolicy(null);
		webservice.setDateBasedOn(getDateSearchType());
		
		if(getStartDate()!=null)
			webservice.setStartDate(getStartDate());
			if(getEndDate()!=null)
				webservice.setEndDate(getEndDate());
			webservice.setPayHoldIndicator("");
			webservice.setAgentType(getSearchType2());
			
			if(getPolicy()!=null && getPolicy().getValue() != null)
				webservice.setHistoryPolicyNumber(DAOUtils.getJustifiedString(getPolicy().getValue().toString(),15));
		// run the web service and return a result
		 result = webservice.run(webServiceProvider, webService);  // pass config for service to run
		 getAgentPaymentRecords2(); //populate data
		}

	}catch (Exception e) {
		e.printStackTrace();

		if (e.getMessage()== null)
		 return "failure";
		
		String message = "Error ocurred while processing: "
				+ e.getMessage();
		FacesUtils.addErrorMessage(message);
		return "failure";
	}
	return "success";
}

//populate the displayed data 
public String getAgentPaymentRecords2() throws DOMException, ParseException  {	
	
	
	Document response = null;
	
	response = result.getOwnerDocument();

	
	/** check the result code to see if the service failed
	NodeList nList = response.getElementsByTagName("ResultCode");
	Element resElement = (Element) nList.item(0);
	if(resElement != null) {
		resultCode = resElement.getFirstChild().getNodeValue();
	
		if (resultCode.equals("Failure")) {
			// problem
		}
	}**/
	
	NodeList nList = response.getElementsByTagNameNS("*","FinancialStatement");
	Element resElement = (Element) nList.item(0);
	log.info("Number of items: " + nList.getLength());
	
	if (nList != null) {
		
			Node stmntN = nList.item(0);
			NodeList stmntNL = stmntN.getChildNodes();
			Node date = stmntNL.item(0);
			
			if (date.getNodeName().equals("StatementDate"))
			setNextPayDate(DateHelper.parseDate(date.getFirstChild().getNodeValue(), "yyyyMMdd"));
			
			// get the CommissionStatement element
			NodeList pList = resElement.getElementsByTagNameNS("*","CommissionStatement");
		
			Node prodN = pList.item(0); 
			NodeList statementNL = prodN.getChildNodes();
			
			// set previous balance amount
			Node previousAmt = statementNL.item(0);
			if (previousAmt.getNodeName().equals("PreviousBalanceAmt"))
			{
				setAgntPriAcctBal(Double.parseDouble(previousAmt.getFirstChild().getNodeValue())); //Previous Balance Amount
			}
			
			// set new balance amount
			Node newAmt = statementNL.item(1);
			if (newAmt.getNodeName().equals("NewBalanceAmt"))
			{
				setNetPendPayBal(Double.parseDouble(newAmt.getFirstChild().getNodeValue())); //New Balance Amount
			}
			
		
			NodeList rList = response.getElementsByTagNameNS("*","CommissionDetail");
			
			X: //signifies where to return to if policy is empty
			for(int i = 0; i < rList.getLength();i++){
				ProducerPaymentRecordsApayOccursData a = new ProducerPaymentRecordsApayOccursDataImpl();
				
				Node prodR = rList.item(i);
				
			//Node commDetailNL = prodN.getChildNodes().item(2); //Commission Detail
			NodeList detailNL = prodR.getChildNodes();
			for(int k = 0;k < detailNL.getLength(); k++)
			{
				Node cnode = detailNL.item(k);
				
				if(prodR.getNodeName().equals("CommissionDetail") )
					a.setPayorID(prodR.getAttributes().getNamedItem("PaidProducerPartyID").getNodeValue());// set Producer Id
				if(cnode.getNodeName().equals("CommissionTransactionType"))
					a.setReversalCode(cnode.getAttributes().getNamedItem("tc").getNodeValue()); // set Reversal Code
				if(cnode.getNodeName().equals("CommissionType"))
					a.setTransId(cnode.getAttributes().getNamedItem("tc").getNodeValue()); // set Trans Id			
				if(cnode.getNodeName().equals("TransactionDate"))
					a.setProcessDate(DateHelper.parseDate(cnode.getFirstChild().getNodeValue(), "yyyyMMdd")); // set Process Date
				if(cnode.getNodeName().equals("Description"))
					a.setDistribAgentId(cnode.getFirstChild().getNodeValue()); // set Distribution Acct Id
				if(cnode.getNodeName().equals("PaidAmt"))
					a.setRealAmountPaid( Double.parseDouble(cnode.getFirstChild().getNodeValue())); // set Amt Paid
				if(cnode.getNodeName().equals("CoverageAmt"))
					a.setOtherRealAmount( Double.parseDouble(cnode.getFirstChild().getNodeValue()));
				if (cnode.getNodeName().equals("FundCarrierCode")) {
						if (a.getOtherRealAmount() == 0.00) {
							a.setPaymentAccount("");
						} else {
							a.setPaymentAccount(cnode.getFirstChild().getNodeValue());
						}
					}
				if(cnode.getNodeName().equals("PaymentMode"))
					a.setHeldIndicator(cnode.getAttributes().getNamedItem("tc").getNodeValue()); // set Held Indicator
				if(cnode.getNodeName().equals("PolNumber")){
					//if Policy is empty exit without adding to the list
				if (cnode.getFirstChild().getNodeValue().trim().equalsIgnoreCase(""))
						break X;
					a.setPolicyNumber(cnode.getFirstChild().getNodeValue()); // set Policy Num
				}
				if(cnode.getNodeName().equals("EffDate"))
				a.setEffectiveDate(DateHelper.parseDate(cnode.getFirstChild().getNodeValue(), "yyyyMMdd")); // set Effect Date
				if(cnode.getNodeName().equals("PaidProducerID"))
					a.setPaidAgentId(cnode.getFirstChild().getNodeValue()); // set paid/Distrubuted to
				if(cnode.getNodeName().equals("CommissionRate"))
			    	a.setDistributionSplit(cnode.getFirstChild().getNodeValue()); // set distrubution Split
				if(cnode.getNodeName().equals("PaymentRateCategory"))
			    	a.setContraPremiumInd(cnode.getAttributes().getNamedItem("tc").getNodeValue()); // set Contra Prem indicator
				if(cnode.getNodeName().equals("CommissionSchedule"))
			    	a.setPostingAmountSign(cnode.getFirstChild().getNodeValue());//set debit/credit ind
			    if(cnode.getNodeName().equals("WritingProducerID"))
					a.setPaidAgentNumber(cnode.getFirstChild().getNodeValue()); // set Writing Producer Id
			}	
			
			producerPaymentRecords.getProducerPaymentRecordsApayOccursData().add(a);
		}
	}
else {
		// there are no producers... something went wrong.
		log.error("Web Service returned valid return code, but there were no producers returned");

}
return "success";
}

/**
 * Value Change Event for the Row clicked by user.
 * @return 
 */
public void producerPaymentRecordsApayOccursDataSelectedRowChanged(
		ValueChangeEvent event) throws ServiceManagerException,
		BusinessException {

	UIComponent component = event.getComponent();
	if (component instanceof UIInput) {
		UIInput input = (UIInput) component;
		input.updateModel(FacesContext.getCurrentInstance());
	}
	/**if (getProducerPaymentRecordsApayOccursDataSelectedObject() != null){
		//page = "PendingPayDetail" ;				
		displayEventDetail(getProducerPaymentRecordsApayOccursDataSelectedObject());
	}**/
	if (event.getNewValue() == "") {
		setProducerPaymentRecordsApayOccursDataSelectedRows(String.valueOf(event
				.getOldValue()));
	}

	FacesContext.getCurrentInstance().getApplication()
	.getNavigationHandler().handleNavigation(
			FacesContext.getCurrentInstance(), null,page);
	FacesContext.getCurrentInstance().renderResponse();	
}
/**private void displayEventDetail(
		ProducerPaymentRecordsApayOccursData producerPaymentRecordsApayOccursDataSelectedObj) throws BusinessObjectException {

	this.producerPaymentRecordsApayOccursData = producerPaymentRecordsApayOccursDataSelectedObj;
	setTransId(producerPaymentRecordsApayOccursData.getTransId());
	List<SelectItem> events = getEventListOptions();
	for(SelectItem selectedEvent : events){
		if(selectedEvent.getValue().equals(getEventId())){
			setTransId(selectedEvent.getLabel());
			break;
		}
	}
}**/

@Override
public List<SelectItem> getPolicySuggestions(String partialInput)
{
	List<SelectItem> visibleOptions = new ArrayList<SelectItem>();
	String input = (String) partialInput;
	
	if (StringUtils.hasText(input))
	{
		List<SelectItem> allOptions = setPolicyTypeSuggestions();
		if (input.matches("^[\\*]+$"))
		{
			visibleOptions.addAll(allOptions);
		}
		else
		{
			input = input.toUpperCase();
			for (SelectItem option : allOptions)
				if (option.getLabel().toUpperCase().trim().startsWith(input))
					visibleOptions.add(option);
		}
		
		PropertyComparator.sort(visibleOptions, new MutableSortDefinition("label", true, true));
	}
	
	return visibleOptions;
}	

/**
 * Respond to row selection in the suggestion box associated 
 * with PolicyTypeSuggestions.   
 * <p>
 * This method should be overridden in a subclass, in order to provide 
 * a meaningful response.
 * @return 
 */

public List <SelectItem> setPolicyTypeSuggestions()
{
	try
	{			
		for(ProducerPaymentRecordsApayOccursData record: producerPaymentRecords.getProducerPaymentRecordsApayOccursData()){
				String polNum = record.getPolicyNumber();
				policy.put(polNum, polNum);
		}			
	}
	catch (IndexOutOfBoundsException e)
	{
		FacesUtils.addErrorMessage(e.toString());
		e.printStackTrace();
	}
	return SelectHelper.setUpSelectItem(policy);
}

/**
 * Returns the data model for the producerPaymentRecordsApayOccursData table.
 * @return the data model for the producerPaymentRecordsApayOccursData table.
 */
public List getProducerPaymentRecordsApayOccursDataTableModel()
{	
	// Build a new list so sorting doesn't affect business object.
	producerPaymentRecordsApayOccursDataTableModel = new ArrayList();
	if (getProducerPaymentRecords() != null && getProducerPaymentRecords().getProducerPaymentRecordsApayOccursData() != null)
		for(int i = 0; i < getProducerPaymentRecords().getProducerPaymentRecordsApayOccursData().size(); i++) {
			producerPaymentRecordsApayOccursDataTableModel.add(getProducerPaymentRecords().getProducerPaymentRecordsApayOccursData().get(i));
		}

	// Sort list
	producerPaymentRecordsApayOccursDataSorter.sort(producerPaymentRecordsApayOccursDataTableModel);

	return producerPaymentRecordsApayOccursDataTableModel;
}

}

