package com.csc.fsg.life.webapp.pplus.portal.general;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.portal.config.WebServiceConfig;
import com.csc.fsg.life.pplus.portal.config.WebServiceProviderConfig;
import com.csc.fsg.life.pplus.portal.context.PPlusPortalUserContext;
import com.csc.fsg.life.pplus.portal.producer.bo.NotepadMainNotepadArea;
import com.csc.fsg.life.pplus.portal.producer.copyobject.NotepadCopyObject;
import com.csc.fsg.life.pplus.portal.producer.copyobject.NotepadMainCopyObject;
import com.csc.fsg.life.pplus.portal.producer.copyobject.NotepadMainNotepadAreaCopyObject;
import com.csc.fsg.life.pplus.portal.webservice.ProducerCommunicationInquireWebService;
import com.csc.fsg.life.pplus.portal.webservice.ProducerNotesAddWebService;
import com.csc.fsg.life.pplus.portal.webservice.ProducerNotesDeleteWebService;
import com.csc.fsg.life.pplus.portal.webservice.ProducerNotesUpdateWebService;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0180, PPLUSDEV-12184 */

public class ProducerNotepadCustomBackingBean extends
		ProducerNotepadBackingBean {
	
	private String cpyCode;
	private String agentId;
	private String result;
	private FacesErrorUtil errorUtil = null;
	private String serviceResult = "fail"; 
	List<NotepadMainNotepadArea> originalNoteList = new ArrayList<NotepadMainNotepadArea>();
	
	/**
	 * Default constructor.
	 * @throws CopyObjectException 
	 */
	public ProducerNotepadCustomBackingBean() throws CopyObjectException
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.portal.general.ProducerNotepadCustom");
		notepadMain=new NotepadMainCopyObject();
		notepad=new NotepadCopyObject();
	}
	
	public void init() throws BusinessException {
		// Call framework first.
		if (isInitialized())
			return;

		super.init();

		if (notepadMain == null)
			notepadMain = new NotepadMainCopyObject();
		
		if (notepad == null)
			notepad = new NotepadCopyObject();
		if (getOperation() == null)
			setOperation("INQUIRY");

		if (getOperation().equalsIgnoreCase("INQUIRY"))
			fetchNotepads();
	}
	
	public void fetchNotepads() throws BusinessObjectException
	{
		PPlusPortalUserContext userContext = (PPlusPortalUserContext) getUserContext();
		List<NotepadMainNotepadArea> tempList = new ArrayList<NotepadMainNotepadArea>();
		originalNoteList.clear();
		// get the beans that hold our configuration info
		WebServiceProviderConfig webServiceProvider = (WebServiceProviderConfig) getBean("webServiceProviderXMLG"); // config for XML Gateway endpoint
		WebServiceConfig webService = (WebServiceConfig) getBean("webServiceProducerNotesInquire"); // config for Producer Comm Numbers web service

		ProducerCommunicationInquireWebService webservice = new ProducerCommunicationInquireWebService();
		userContext.setCompanyCode(userContext.getDefaultCompanyCode());
		webservice.setAgentId(DAOUtils.getJustifiedString(userContext.getProducerListAgtList().getAgentId().toUpperCase(), 10));
		webservice.setCompanyCode(userContext.getProducerListAgtList().getCompanyCode().toUpperCase());

		// run the web service and return a result
		Element result = webservice.run(webServiceProvider, webService); // pass
		// config for service to run
		if (result != null){
		Document response = null;
		String resultCode = "false";
		response = result.getOwnerDocument();

		// check the result code to see if the service failed
		NodeList nList = response.getElementsByTagName("ResultCode");
		NodeList nlistLastDate=response.getElementsByTagName("ResultCode");
		NodeList nlistTimeStamp=response.getElementsByTagName("ResultCode");
		NodeList nlistNotesOrigination=	response.getElementsByTagName("ResultCode");
		Element resElement = (Element) nList.item(0);
			if (resElement != null && resElement.getFirstChild() != null) {
				resultCode = resElement.getFirstChild().getNodeValue();
				if (resultCode.equals("Failure")) {
					// problem
				}
			}
		
		nlistLastDate=response.getElementsByTagNameNS("*","TransExeDate");
		nlistTimeStamp=response.getElementsByTagNameNS("*","TransExeTime");
		nlistNotesOrigination=response.getElementsByTagNameNS("*","TransMode");
		nList = response.getElementsByTagNameNS("*","OLifE");
		log.info("Number of items: " + nList.getLength());
		
		if (nList != null&&nlistLastDate!=null) {
			for( int i = 0,  b=0,c=0,d=0; i < nList.getLength()&&b < nlistLastDate.getLength()&&c<nlistNotesOrigination.getLength()&&d<nlistTimeStamp.getLength();i++,b++,c++,d++)
			{	
				resElement = (Element) nList.item(i);
				NotepadMainNotepadAreaCopyObject a=new NotepadMainNotepadAreaCopyObject();
				// get the Address element
				NodeList pList = resElement.getElementsByTagNameNS("*","Activity");
				if(pList.getLength()!=0)
				{
					Node prodN = pList.item(0); 
					Node carrierApp = prodN.getFirstChild();
					String zipCode;
					NodeList carrierNL = prodN.getChildNodes();
					for(int k = 0;k < carrierNL.getLength(); k++)
					{
						Node cnode = carrierNL.item(k);
						try{
						if(cnode.getNodeName().equals("ActivityDetails"))
							a.setNoteResolution(cnode.getFirstChild().getNodeValue());
						if(cnode.getNodeName().equals("Priority")){
							if(cnode.getAttributes().item(0).getNodeValue().toString().trim().equalsIgnoreCase("1"))
							a.setNoteSeverity("G"); 
						if(cnode.getAttributes().item(0).getNodeValue().toString().trim().equalsIgnoreCase("2"))
							a.setNoteSeverity("M"); 
						if(cnode.getAttributes().item(0).getNodeValue().toString().trim().equalsIgnoreCase("3"))
							a.setNoteSeverity("C"); 
						}
						///Added  mapping change/////
						if(cnode.getNodeName().equals("ActivityTypeDescription")){
							if(cnode.getAttributes().item(0).getNodeValue().toString().trim().equalsIgnoreCase("1000500001"))
							a.setNoteType("COMM");
						if(cnode.getAttributes().item(0).getNodeValue().toString().trim().equalsIgnoreCase("1000500002"))
							a.setNoteType("LIC");
						if(cnode.getAttributes().item(0).getNodeValue().toString().trim().equalsIgnoreCase("1000500003"))
							a.setNoteType("MKGT");
						if(cnode.getAttributes().item(0).getNodeValue().toString().trim().equalsIgnoreCase("1000500004"))
							a.setNoteType("PERS");
						if(cnode.getAttributes().item(0).getNodeValue().toString().trim().equalsIgnoreCase("1000500005"))
							a.setNoteType("MISC");
						if(cnode.getAttributes().item(0).getNodeValue().toString().trim().equalsIgnoreCase("1000050009"))
							a.setNoteType("DIST");
						}
						////adding  mapping change////
						
						if(cnode.getNodeName().equals("Attachment"))
						{
								NodeList addExtns = cnode.getChildNodes(); // set Physical/ Referential
								Node anodes = addExtns.item(0);
								for(int l = 0;l < carrierNL.getLength(); l++)
								{
									if(anodes.getNodeName().equals("Description"))
									{
										a.setTextArea(anodes.getFirstChild().getNodeValue().toString());
									}
								}
							
						}
						
						String beginDate="";
						String endDate="";
							try {
								if(cnode.getNodeName().equals("DueDate"))
								{
									 beginDate=cnode.getFirstChild().getNodeValue();
									 beginDate =beginDate.replaceAll("-", "");
									 a.setBeginDate(DateHelper.parseDate(beginDate, "yyyyMMdd"));
								}
								if(cnode.getNodeName().equals("DoneDate"))
								{
									endDate=cnode.getFirstChild().getNodeValue();
									endDate =endDate.replaceAll("-", "");
									if(endDate.trim().equalsIgnoreCase("99999999"))
										a.setEndDate(null);
									else
									a.setEndDate(DateHelper.parseDate(endDate, "yyyyMMdd")); 
								}
									
							} catch (ParseException e) {
								e.printStackTrace();
							} // set Line2
						}catch (BusinessObjectException e) {
							e.printStackTrace();
						} catch (DOMException e) {
							e.printStackTrace();
						}
					}
				}
					
						NodeList pList3 = resElement.getElementsByTagName("Party");
						/*if(pList3.getLength() == 0)
							continue;*/
						if(pList3.getLength()!=0)
						{
							Node prodN3 = pList3.item(0); 
							Node carrierApp3 = prodN3.getFirstChild();
							
							NodeList carrierNL3 = prodN3.getChildNodes();
							for(int k = 0;k < carrierNL3.getLength(); k++)
							{
								Node cnode = carrierNL3.item(k);
								try{
								if(cnode.getNodeName().equals("Producer"))
								{
									NodeList addExtn = cnode.getChildNodes(); 
									Node anode = addExtn.item(0);
									for(int l = 0;l < carrierNL3.getLength(); l++)
									{
										if(anode.getChildNodes().item(l) !=null)
										{
											
												NodeList addExtn2 = cnode.getChildNodes(); 
											Node anode2 = addExtn2.item(0);
											for(int j = 0;j < carrierNL3.getLength(); j++)
											{
												if(anode2.getChildNodes().item(j) !=null)
												{
													if(anode2.getChildNodes().item(j).getNodeName().equals("CompanyProducerId"))
														a.setAgentId(anode2.getChildNodes().item(j).getFirstChild().getNodeValue());
													if(anode2.getChildNodes().item(j).getNodeName().equals("CarrierCode"))
														a.setCompanyCode(anode2.getChildNodes().item(j).getFirstChild().getNodeValue());
												}
											}
										}
									}
								}
								}catch (BusinessObjectException e) {
									e.printStackTrace();
								} catch (DOMException e) {
									e.printStackTrace();
								}
							}
						}
						
						a.setChangedDate(DateHelper.parseDate(((Element)nlistLastDate.item(b)).getFirstChild().getNodeValue()));
						a.setNoteOrigination(((Element)nlistNotesOrigination.item(c)).getAttributes().item(0).getNodeValue());
						a.setTimeStamp(((Element)nlistTimeStamp.item(d)).getFirstChild().getNodeValue());
						originalNoteList.add(a);
						if(a.getNoteType()!=null&&a.getNoteType().trim().length()!=0&&a.getNoteOrigination().trim().equalsIgnoreCase("P"))
							notepadMain.getNotepadMainNotepadArea().add(a);
			}//for
		}else 
		{
			// there are no producers... something went wrong.
			log.error("Web Service returned valid return code, but there were no producers returned");
		}
	}
					
}
		
	
	
	public String fetchNotepad(NotepadMainNotepadArea notepadMainNotepadArea) throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try
		{
			notepad.setNoteResolution(notepadMainNotepadArea.getNoteResolution());
			notepad.setNoteSeverity(notepadMainNotepadArea.getNoteSeverity());
			notepad.setNoteType(notepadMainNotepadArea.getNoteType());
			notepad.setTextArea(notepadMainNotepadArea.getTextArea());
			notepad.setChangedDate(notepadMainNotepadArea.getChangedDate());
			notepad.setChangedOperid(notepadMainNotepadArea.getChangedOperid());
			notepad.setOriginalOperid(notepadMainNotepadArea.getOriginalOperid());
			notepad.setBeginDate(notepadMainNotepadArea.getBeginDate());
			notepad.setEndDate(notepadMainNotepadArea.getEndDate());
			notepad.setChangedDate(notepadMainNotepadArea.getChangedDate());
			notepad.setTimeStamp(notepadMainNotepadArea.getTimeStamp());
			notepad.setOriginalOperid("PORTAL");
			notepad.setChangedOperid("PORTAL");
			
		}
		catch (BusinessException e)
		{
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (Exception e)
		{
			e.printStackTrace();

			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}

		return "success";
	}

	public void notepadMainNotepadAreaSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (getNotepadMainNotepadAreaSelectedObject() != null){
			fetchNotepad(getNotepadMainNotepadAreaSelectedObject());
		setOperation("UPDATE");}

		if (event.getNewValue() == "") {
			setNotepadMainNotepadAreaSelectedRows(String.valueOf(event
					.getOldValue()));
		}

		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "NOTES");

		FacesContext.getCurrentInstance().renderResponse();
	}

	public String processSubmit() throws ServiceManagerException, BusinessException{
		result = validate();
		if(result.equalsIgnoreCase("failure"))
			return "failure";
		
		notepad.setChangedDate(new Date(System.currentTimeMillis()));
		//notepad.setChangedOperid(getUserContext().getUserId());
		if(getOperation().equalsIgnoreCase("UPDATE")){ 		//update
			result = update();
		}else if(getOperation().equalsIgnoreCase("ADD")){														//add
			notepad.setOriginalDate(new Date(System.currentTimeMillis()));
			//notepad.setOriginalOperid(getUserContext().getUserId());
			notepad.setCompanyCode(cpyCode);
			notepad.setAgentId(agentId);
			result = add();
		}
		if(result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("ProducerNotepadBackingBean");
		
		if(result.equalsIgnoreCase("pass"))
		{
			FacesUtils.addErrorMessage("Transaction processed successfully");
			FacesUtils.resetManagedBean("ProducerNotepadBackingBean");
			return "NOTES";
		}
		return result;
	}

	private String validate() throws ServiceManagerException, BusinessException {

		if(getNotepad().getNoteType().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("notepadNoteType",errorUtil.getMessage("no_note_type"));
		
		if(notepad.getTextArea()==null || notepad.getTextArea().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("notepadData",errorUtil.getMessage("no_note_desc"));
		else if(notepad.getTextArea().contains("^") || notepad.getTextArea().contains("~"))
			FacesUtils.addErrorMessage("notepadData",errorUtil.getMessage("invalid_note_desc"));
		if(getNotepad().getBeginDate()==null )
			FacesUtils.addErrorMessage("notepadBeginDate",errorUtil.getMessage("no_begin_date"));
		
		if(getNotepad().getNoteSeverity()==null ||getNotepad().getNoteSeverity().trim().length()==0)
			FacesUtils.addErrorMessage("notepadNoteSeverity",errorUtil.getMessage("no_note_severity"));
		if(getNotepad().getEndDate()!=null&&(getNotepad().getNoteResolution()==null||getNotepad().getNoteResolution().trim().length()==0))
			FacesUtils.addErrorMessage("notepadNoteResolution",errorUtil.getMessage("no_note_resolution"));
		
		if(getNotepad().getEndDate()==null&&(getNotepad().getNoteResolution()!=null&&getNotepad().getNoteResolution().trim().length()!=0))
			FacesUtils.addErrorMessage("notepadEndDate",errorUtil.getMessage("no_end_date"));
		
		if(getNotepad().getEndDate()!=null&&getNotepad().getBeginDate()!=null)
		{
			if(getNotepad().getEndDate().before(getNotepad().getBeginDate()))
				FacesUtils.addErrorMessage(errorUtil.getMessage("end_before_begin"));
		}
		
		if (getOperation().equalsIgnoreCase("ADD")) {

			for (int i = 0; i < notepadMain.getNotepadMainNotepadArea().size(); i++) {
				NotepadMainNotepadArea indexNoteData = (NotepadMainNotepadArea) notepadMain.getNotepadMainNotepadArea()
						.get(i);
				if (indexNoteData.getNoteType().equalsIgnoreCase(notepad.getNoteType())) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("Already_on_file"));
					break;
				}
			}
		}
		
		if (!FacesUtils.hasErrorMessages()) {
			if (getOperation().equalsIgnoreCase("ADD")) {
				if (originalNoteList != null) {
					for (int i = 0; i < originalNoteList.size(); i++) {
						if (originalNoteList.get(i).getNoteType().equalsIgnoreCase(notepad.getNoteType())) {
							FacesUtils.addErrorMessage(errorUtil.getMessage("Already_on_file"));
							break;
						}
					}
				}
			}
		}
		if (FacesUtils.hasErrorMessages())
			return "failure";
		else
			return "success";
	}


	public void processAdd() throws BusinessObjectException{
		notepad = new NotepadCopyObject();//		notepad.init(getUserContext());
		getNotepad().setNoteType("");
		notepad.setTextArea(null);
		setOperation("ADD");
		notepad.setBeginDate(new Date());
	}

	public String processDelete() throws BusinessObjectException{
		result = delete();
		if(result.equalsIgnoreCase("pass")){
			FacesUtils.addErrorMessage("Transaction processed successfully");
			FacesUtils.resetManagedBean("ProducerNotepadBackingBean");
			return "NOTES";
		}
		return result;
	}

	/**
	 * Invoke the business service to perform the add.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String add() {
		
		PPlusPortalUserContext userContext = (PPlusPortalUserContext) getUserContext();

		// get the beans that hold our configuration info
		WebServiceProviderConfig webServiceProvider = (WebServiceProviderConfig) getBean("webServiceProviderXMLG");  //config for XML Gateway endpoint
		WebServiceConfig webService = (WebServiceConfig) getBean("webServiceProducerNotesAdd"); // config for Producer List web service
		
		ProducerNotesAddWebService webservice = new ProducerNotesAddWebService();
		webservice.setProducerId(DAOUtils.getJustifiedString(userContext
				.getProducerListAgtList().getAgentId().toUpperCase(), 10));
		webservice.setCompanyCode(userContext.getProducerListAgtList()
				.getCompanyCode().toUpperCase());
		if(notepad.getNoteType().trim().equalsIgnoreCase("COMM"))
			webservice.setNoteType("1000500001");
		if(notepad.getNoteType().trim().equalsIgnoreCase("LIC"))
			webservice.setNoteType("1000500002");
		if(notepad.getNoteType().trim().equalsIgnoreCase("MKGT"))
			webservice.setNoteType("1000500003");
		if(notepad.getNoteType().trim().equalsIgnoreCase("PERS"))
			webservice.setNoteType("1000500004");
		if(notepad.getNoteType().trim().equalsIgnoreCase("MISC"))
			webservice.setNoteType("1000500005");
		if(notepad.getNoteType().trim().equalsIgnoreCase("DIST"))
			webservice.setNoteType("1000050009");
		
		//webservice.setNoteType(notepad.getNoteType());
		if(notepad.getNoteSeverity().trim().equalsIgnoreCase("C"))
			webservice.setNoteSeverity("3");
		if(notepad.getNoteSeverity().trim().equalsIgnoreCase("G"))
			webservice.setNoteSeverity("1");
		if(notepad.getNoteSeverity().trim().equalsIgnoreCase("M"))
			webservice.setNoteSeverity("2");
		//webservice.setNoteSeverity(notepad.getNoteSeverity());
		webservice.setBeginDate(notepad.getBeginDate());
		webservice.setEndDate(notepad.getEndDate());
		webservice.setNotes(notepad.getTextArea());
		webservice.setResolution(notepad.getNoteResolution());
		
		// run the web service and return a result
		Element result = webservice.run(webServiceProvider, webService); 
		Document response = null;
		serviceResult="pass";
		response = result.getOwnerDocument();

		NodeList pList3 = response.getElementsByTagNameNS("*","TransResult");
		/*if(pList3.getLength() == 0)
			continue;*/
		if(pList3.getLength()!=0)
		{
			Node prodN3 = pList3.item(0); 
			
			NodeList carrierNL3 = prodN3.getChildNodes();
			for(int k = 0;k < carrierNL3.getLength(); k++)
			{
				Node cnode = carrierNL3.item(k);
				try{
					if(cnode.getNodeName().equals("ResultCode"))
					cnode.getAttributes().item(0).getNodeValue();
				
						if(cnode.getNodeName().equals("ResultInfo"))
						{
							NodeList addExtns = cnode.getChildNodes(); // set Physical/ Referential
							Node anodes = addExtns.item(0);
							for(int l = 0;l < carrierNL3.getLength(); l++)
							{
								if(anodes.getNextSibling().getNodeName().equals("ResultInfoDesc"))
								{
									if(anodes.getNextSibling().getFirstChild().getNodeValue().toString().trim().length()!=0)
										if(anodes.getNextSibling().getFirstChild().getNodeValue().toString().trim().equalsIgnoreCase("2 NP05 NOTE TYPE ALREADY EXISTS"))
										//FacesUtils.addErrorMessage(anodes.getNextSibling().getFirstChild().getNodeValue().toString());
											FacesUtils.addErrorMessage("C126-Already on file");
										else 
											FacesUtils.addErrorMessage(anodes.getNextSibling().getFirstChild().getNodeValue().toString());
									serviceResult="fail";
									break;
								}
							}
						}
						}catch (DOMException e) {
					e.printStackTrace();
				}
			}
		}
		
		return serviceResult;
	}
	/**
	 * Invoke the business service to perform the update.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String update() {
		
		PPlusPortalUserContext userContext = (PPlusPortalUserContext) getUserContext();

		// get the beans that hold our configuration info
		WebServiceProviderConfig webServiceProvider = (WebServiceProviderConfig) getBean("webServiceProviderXMLG"); // config for XML Gateway endpoint
		WebServiceConfig webService = (WebServiceConfig) getBean("webServiceProducerNotesUpdate"); // config for Producer List web service
		
		ProducerNotesUpdateWebService webservice = new ProducerNotesUpdateWebService();
		webservice.setProducerId(DAOUtils.getJustifiedString(userContext
				.getProducerListAgtList().getAgentId().toUpperCase(), 10));
		webservice.setCompanyCode(userContext.getProducerListAgtList()
				.getCompanyCode().toUpperCase());
		
		if(notepad.getNoteType().trim().equalsIgnoreCase("COMM"))
			webservice.setNoteType("1000500001");
		if(notepad.getNoteType().trim().equalsIgnoreCase("LIC"))
			webservice.setNoteType("1000500002");
		if(notepad.getNoteType().trim().equalsIgnoreCase("MKGT"))
			webservice.setNoteType("1000500003");
		if(notepad.getNoteType().trim().equalsIgnoreCase("PERS"))
			webservice.setNoteType("1000500004");
		if(notepad.getNoteType().trim().equalsIgnoreCase("MISC"))
			webservice.setNoteType("1000500005");
		if(notepad.getNoteType().trim().equalsIgnoreCase("DIST"))
			webservice.setNoteType("1000050009");
		//webservice.setNoteType(notepad.getNoteType());
		if(notepad.getNoteSeverity().trim().equalsIgnoreCase("C"))
			webservice.setNoteSeverity("3");
		if(notepad.getNoteSeverity().trim().equalsIgnoreCase("G"))
			webservice.setNoteSeverity("1");
		if(notepad.getNoteSeverity().trim().equalsIgnoreCase("M"))
			webservice.setNoteSeverity("2");
		//webservice.setNoteSeverity(notepad.getNoteSeverity());
		webservice.setBeginDate(notepad.getBeginDate());
		webservice.setEndDate(notepad.getEndDate());
		webservice.setNotes(notepad.getTextArea());
		webservice.setResolution(notepad.getNoteResolution());
		webservice.setTimeStamp(notepad.getTimeStamp());

		// run the web service and return a result
		Element result = webservice.run(webServiceProvider, webService); 
		Document response = null;
		serviceResult="pass";
		response = result.getOwnerDocument();
		NodeList pList3 = response.getElementsByTagNameNS("*","TransResult");
		/*if(pList3.getLength() == 0)
			continue;*/
		if(pList3.getLength()!=0)
		{
			Node prodN3 = pList3.item(0); 
			
			NodeList carrierNL3 = prodN3.getChildNodes();
			for(int k = 0;k < carrierNL3.getLength(); k++)
			{
				Node cnode = carrierNL3.item(k);
				try{
					if(cnode.getNodeName().equals("ResultCode"))
					cnode.getAttributes().item(0).getNodeValue();
				
						if(cnode.getNodeName().equals("ResultInfo"))
						{
							NodeList addExtns = cnode.getChildNodes(); // set Physical/ Referential
							Node anodes = addExtns.item(0);
							for(int l = 0;l < carrierNL3.getLength(); l++)
							{
								if(anodes.getNextSibling().getNodeName().equals("ResultInfoDesc"))
								{
									if(anodes.getNextSibling().getFirstChild().getNodeValue().toString().trim().length()!=0)
										if(anodes.getNextSibling().getFirstChild().getNodeValue().toString().trim().equalsIgnoreCase("2 C014 RECORD UPDATED BY OTHER USER"))
										//FacesUtils.addErrorMessage(anodes.getNextSibling().getFirstChild().getNodeValue().toString());
											FacesUtils.addErrorMessage("C014-Record updated by another user");
										else
											FacesUtils.addErrorMessage(anodes.getNextSibling().getFirstChild().getNodeValue().toString());
									serviceResult="fail";
									break;
								}
							}
						}
						}catch (DOMException e) {
					e.printStackTrace();
				}
			}
		}
		
		return serviceResult;

	}
		
	/**
	 * Invoke the business service to perform the delete.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String delete() {
		PPlusPortalUserContext userContext = (PPlusPortalUserContext) getUserContext();

		// get the beans that hold our configuration info
		WebServiceProviderConfig webServiceProvider = (WebServiceProviderConfig) getBean("webServiceProviderXMLG"); // config for XML Gateway endpoint
		WebServiceConfig webService = (WebServiceConfig) getBean("webServiceProducerNotesDelete"); // config for Producer List web service
		ProducerNotesDeleteWebService webservice = new ProducerNotesDeleteWebService();
		webservice.setProducerId(DAOUtils.getJustifiedString(userContext
				.getProducerListAgtList().getAgentId().toUpperCase(), 10));
		webservice.setCompanyCode(userContext.getProducerListAgtList()
				.getCompanyCode().toUpperCase());
		
		if(notepad.getNoteType().trim().equalsIgnoreCase("COMM"))
			webservice.setNoteType("1000500001");
		if(notepad.getNoteType().trim().equalsIgnoreCase("LIC"))
			webservice.setNoteType("1000500002");
		if(notepad.getNoteType().trim().equalsIgnoreCase("MKGT"))
			webservice.setNoteType("1000500003");
		if(notepad.getNoteType().trim().equalsIgnoreCase("PERS"))
			webservice.setNoteType("1000500004");
		if(notepad.getNoteType().trim().equalsIgnoreCase("MISC"))
			webservice.setNoteType("1000500005");
		if(notepad.getNoteType().trim().equalsIgnoreCase("DIST"))
			webservice.setNoteType("1000050009");
		//webservice.setNoteType(notepad.getNoteType());
		if(notepad.getNoteSeverity().trim().equalsIgnoreCase("C"))
			webservice.setNoteSeverity("3");
		if(notepad.getNoteSeverity().trim().equalsIgnoreCase("G"))
			webservice.setNoteSeverity("1");
		if(notepad.getNoteSeverity().trim().equalsIgnoreCase("M"))
			webservice.setNoteSeverity("2");
		//webservice.setNoteSeverity(notepad.getNoteSeverity());
		webservice.setBeginDate(notepad.getBeginDate());
		webservice.setEndDate(notepad.getEndDate());
		webservice.setNotes(notepad.getTextArea());
		webservice.setResolution(notepad.getNoteResolution());
		webservice.setTimeStamp(notepad.getTimeStamp());

		// run the web service and return a result
		Element result = webservice.run(webServiceProvider, webService);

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
			}
		}
		serviceResult="pass";
		return serviceResult;
	}
	
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("ProducerNotepadBackingBean");
		return "NOTES";
	}
	
	 /**
	 * Returns the data model for the notepadMainNotepadArea table.
	 * @return the data model for the notepadMainNotepadArea table.
	 */
	public List getNotepadMainNotepadAreaTableModel() {	
		// Build a new list so sorting doesn't affect business object.
		notepadMainNotepadAreaTableModel = new ArrayList();
		if (getNotepadMain() !=null && getNotepadMain().getNotepadMainNotepadArea() != null) {
			List valuesBO = getNotepadMain().getNotepadMainNotepadArea();
			for(int i = 0; i < valuesBO.size(); i++) {
				notepadMainNotepadAreaTableModel.add(valuesBO.get(i));
			}
		}
		// Sort list
		notepadMainNotepadAreaSorter.sort(notepadMainNotepadAreaTableModel);

		return notepadMainNotepadAreaTableModel;
	}
}
