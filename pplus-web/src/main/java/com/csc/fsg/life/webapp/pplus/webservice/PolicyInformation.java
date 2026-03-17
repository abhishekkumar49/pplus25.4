/**************************Modification Log******************************************************/
/* Date 	   	Release/SPR No. 	UserId		Comments										*/
/************************************************************************************************/
/* 08-25-05		Cyberlife/P+ Phase 1	DJN		created											*/
/* 05-02-06		Cyberlife/P+ PR007     skumar37	created											*/
/************************************************************************************************/

package com.csc.fsg.life.webapp.pplus.webservice;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import javax.xml.transform.Source;
import jakarta.xml.ws.BindingProvider;
import jakarta.xml.ws.Dispatch;
import jakarta.xml.ws.Service;
import jakarta.xml.ws.handler.MessageContext;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class PolicyInformation extends Object {
	private String endpoint = ""; // populated from the config.xml file

	private static String OPERATION = "execute";

	private static String URI = "urn:Acord";

	private static String INTURL = "/axis/services/TxLifeService";

	public Element txLife = null; // passed to the web service during request,
									// holds xml input

	public String userid = null; // populated from the input XML file

	public String pwd = null; // populated from the input XML file

	private String _policy = ""; // used to replace the policy in the input
									// file

	private String _companyCode = ""; // used to replace the company code in
										// the input file

	/** ********************************************************************************************** */
	/*
	 * The following private variables are used to hold the values in the
	 * response (once extracted)
	 */
	/** ********************************************************************************************** */
	private String brokerFirstName = "";

	private String brokerMiddleName = "";

	private String brokerLastName = "";

	private String insuredFirstName = "";

	private String insuredMiddleName = "";

	private String insuredLastName = "";

	private String policyStatus = "";

	private String billingFrequency = "";

	private String billingOption = "";

	private String modalPremium = "";

	public Vector pCyberLifeCoverage = new Vector();

	private CyberLifeConfigBean cyberLifeConfigOptions = null;

	/** ********************************************************************************************** */

	/** ********************************************************************************************** */
	/*
	 * Constructor: reads the CyberLifeConfigBean and assigns it to
	 * 'cyberLifeConfigOptions' object for use later
	 */
	/** ********************************************************************************************** */

	public PolicyInformation(CyberLifeConfigBean cyberlifeConfig) {
		this.cyberLifeConfigOptions = cyberlifeConfig;
	}

	/** ********************************************************************************************** */
	/* returns the URL of the web service based on a value in config.xml */
	/** ********************************************************************************************** */
	public String getEndPoint() {
		// String endpoint = configuration.getAttribute("section/wstx203call",
		// "WSCall/endpoint","value");
		String endpoint = cyberLifeConfigOptions.getEndpoint();
		if (endpoint != null) {
			return endpoint;
		} else {
			return "";
		}
	}

	/** ********************************************************************************************** */
	/* returns the location of the input XML file based on a value in config.xml */
	/** ********************************************************************************************** */
	public String getInputXML() {
		String inputXML = "";
		// String configFileNameA =
		// configuration.getAttribute("section/wstx203call",
		// "WSCall/inputXML","value");
		String configFileNameA = cyberLifeConfigOptions.getInputXML();

		ClassLoader classLoaderA = CyberLifeConfig.class.getClassLoader();
		java.net.URL urlA = classLoaderA.getResource(configFileNameA);

		if (urlA != null) {
			inputXML = urlA.getFile();
		} else {
			System.out.println("Config file: " + configFileNameA
					+ " not a classpath resource ... trying file system.");

			File configFile = new File(configFileNameA);
			if (configFile.isFile() && configFile.canRead())
				System.out.println("Config file Loaded.");
			else
				System.out.println("Config file: " + configFileNameA
						+ " not a file system resources ... ignoring.");
		}
		if (inputXML != null) {
			return inputXML;
		} else {
			return "";
		}
	}

	public String getBrokerFirstName() {
		return brokerFirstName;
	}

	public String getBrokerMiddleName() {
		return brokerMiddleName;
	}

	public String getBrokerLastName() {
		return brokerLastName;
	}

	public String getInsuredFirstName() {
		return insuredFirstName;
	}

	public String getInsuredMiddleName() {
		return insuredMiddleName;
	}

	public String getInsuredLastName() {
		return insuredLastName;
	}

	public String getPolicyStatus() {
		return policyStatus;
	}

	public String getBillingFreq() {
		return billingFrequency;
	}

	public String getBillingOption() {
		return billingOption;
	}

	public String getModalPremium() {
		return modalPremium;
	}

	/** ********************************************************************************************** */
	/* this method is the trigger for all of the functionality in this class */
	/** ********************************************************************************************** */
	public void makeCall(String policy, String companyCode) {
		try {
			_policy = policy;
			_companyCode = companyCode;
			String a = executeTXLife(getInputXML());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/** ********************************************************************************************** */
	/* initializes a Call object with defined values and returns Call object */
	/** ********************************************************************************************** */
	private Dispatch<Source> initDispatch() {
		
		String serviceName = "LifeWebServiceService";
		String portName = "LifeWebServicePort";
		
		String endpointUrl = getEndPoint();		
		String serviceID = endpointUrl.substring(endpointUrl.lastIndexOf('/')+1);
		String WSDLFile = endpointUrl+"?wsdl";
		String NAME_SPACE = "urn:" + serviceID + "Service" ;
		URL wsdlURL = null;
		try {
			wsdlURL = new URL(WSDLFile);
		} catch (MalformedURLException e) {
			e.printStackTrace();
		}
		
		QName service = new QName(NAME_SPACE, serviceName);
		QName port = new QName(NAME_SPACE, portName	);
		
		/** Create a service and add at least one port to it. **/ 
		Service xgService = Service.create(wsdlURL,service);
		/** Create a Dispatch instance from a service.**/ 
		Dispatch<Source> dispatch = xgService.createDispatch(port, 
				Source.class, Service.Mode.MESSAGE);
		
		// Add UserName ,PassWord as HTTP Basic Authentication
        Map<String, Object> requestContext = ((BindingProvider) dispatch).getRequestContext();
        requestContext.put(BindingProvider.USERNAME_PROPERTY, userid);
        requestContext.put(BindingProvider.PASSWORD_PROPERTY, pwd);
        Map<String, List<String>> headers = new HashMap<String, List<String>>();
        requestContext.put(MessageContext.HTTP_REQUEST_HEADERS, headers);
		
		return dispatch;
	}

	/** ********************************************************************************************** */
	/* facilitates the call and handling of the response */
	/** ********************************************************************************************** */
	private String executeTXLife(String xmlInput) {
			processInput(xmlInput);
			
			Dispatch<Source> dispatch = initDispatch();
			
			// compose a request message
			MessageFactory mf;
			Source resSource = null;
			try {
				mf = MessageFactory.newInstance();
				// Create a message.  This example works with the SOAPPART.
				SOAPMessage request = mf.createMessage();
				SOAPPart part = request.getSOAPPart();

				// Obtain the SOAPEnvelope and header and body elements.
				SOAPEnvelope env = part.getEnvelope();
				SOAPBody body = env.getBody();
				Document doc = getInputDocument();
				// Construct the message payload.
				body.addDocument(doc);
				request.saveChanges();
				// Invoke the service.		
				Source reqSource = toSource(request);
				long startTime = System.currentTimeMillis();
				resSource = dispatch.invoke(reqSource);
			} catch (SOAPException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			} catch (SAXException e) {
				e.printStackTrace();
			} catch (ParserConfigurationException e) {
				e.printStackTrace();
			}
			
			/** Process the response. **/
			Document resPayloadDoc = getSoapPayloadAsDocument(resSource);
			Element resultDocument = resPayloadDoc.getDocumentElement();
			long endTime = System.currentTimeMillis();
			return processResponse(resultDocument);
		

	}
	
	public Document getInputDocument() throws IOException,
			SAXException, ParserConfigurationException {

		String fname = getInputXML();
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		factory.setNamespaceAware(true);   
		factory.setNamespaceAware(true);
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document doc = builder.parse(new File(fname));
		doc.getDocumentElement().normalize();
		// if (DEBUG)
		// printDocument(doc, new BufferedOutputStream(System.out));
		return doc;
	}
	
	/**
	 * Transform SOAPMessage To Source.
	 *
	 * @param soapMsg the SOAPMessage
	 * @return the source
	 */
	public static Source toSource(SOAPMessage soapMsg){
		Source source = null;
		SOAPPart soapPart = soapMsg.getSOAPPart();
	    try {
			 source = soapPart.getContent();
		} catch (SOAPException e) {
			e.printStackTrace();
		}
		return source;
	}
	
	/**
	 * Gets the soap payload as Document from DOMSource.
	 *
	 * @param request the request
	 * @return the soap payload as document
	 */
	public static Document getSoapPayloadAsDocument(Source request){
		Document document = null;
		SOAPMessage soapMessage =null;
		SOAPBody soapBody = null;;
		try {
			soapMessage =getSoapMessageFromSource(request);
			if(soapMessage!=null){
				soapBody = soapMessage.getSOAPBody();
				if(soapBody!=null){
					document = soapBody.extractContentAsDocument();
				}
			}
		} catch (SOAPException e) {
			e.printStackTrace();
		}
		return document;
	}
	
	/**
	 * Get the SOAPMessage from DOMSource.
	 *
	 * @param request the request
	 * @return the soap message from source
	 */
	public static SOAPMessage getSoapMessageFromSource(Source request) {
		MessageFactory factory = null;
		SOAPMessage soapReq = null;
		try {
			factory = MessageFactory.newInstance();
			soapReq = factory.createMessage();
			soapReq.getSOAPPart().setContent(request);

		} catch (SOAPException e) {
			e.printStackTrace();
		}
		return soapReq;
	}

	public void setURL(String url) {
		endpoint = url + INTURL;
	}

	/** ********************************************************************************************** */
	/* reads the input XML file and gets the username and password from it */
	/** ********************************************************************************************** */
	public void processInput(String xmlInput) {
		try {
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			dbf.setValidating(false);
			dbf.setNamespaceAware(true);
			dbf.setIgnoringComments(true);
			dbf.setIgnoringElementContentWhitespace(true);
			dbf.setExpandEntityReferences(true);
			DocumentBuilder db = dbf.newDocumentBuilder();
			// StringReader sR = new StringReader(xmlInput);
			// InputSource is = new InputSource(new StringReader(xmlInput));

			Document document = db.parse(new java.io.File(xmlInput));

			txLife = document.getDocumentElement();
			NodeList nodeList = document.getElementsByTagName("UserLoginName");
			Element resElement = (Element) nodeList.item(0);
			userid = resElement.getFirstChild().getNodeValue();
			nodeList = document.getElementsByTagName("Pswd");
			resElement = (Element) nodeList.item(0);
			pwd = resElement.getFirstChild().getNodeValue();

			nodeList = document.getElementsByTagName("PolNumber");
			resElement = (Element) nodeList.item(0);
			String policy = resElement.getFirstChild().getNodeValue();
			resElement.getFirstChild().setNodeValue(_policy.toUpperCase());

			nodeList = document.getElementsByTagName("CarrierCode");
			resElement = (Element) nodeList.item(0);
			String companyCode = resElement.getFirstChild().getNodeValue();

			_companyCode = cyberLifeConfigOptions.getCompCode(_companyCode
					.toUpperCase());

			resElement.getFirstChild().setNodeValue(_companyCode.toUpperCase());

		} catch (SAXException saxex) {
			System.out.println(saxex.getMessage());
		} catch (IOException ioex) {
			System.out.println(ioex.getMessage());
		} catch (Exception ex) {
			System.out.println(ex.getMessage());
		}

	}

	/** ********************************************************************************************** */
	/*
	 * extracts the desired tags from the response and assigns them to class
	 * variables
	 */
	/** ********************************************************************************************** */
	public String processResponse(Element resp) {
		Document respDoc = null;

		String resultCode = "false";

		respDoc = resp.getOwnerDocument();

		NodeList nList = respDoc.getElementsByTagName("ResultCode");
		Element resElement = (Element) nList.item(0);
		resultCode = resElement.getFirstChild().getNodeValue();
		if (resultCode.equals("Failure")) {
			resultCode = "false";
			return resultCode;
		} else {
			resultCode = "true";

			nList = respDoc.getElementsByTagName("PolicyStatus");
			if (nList != null) {
				resElement = (Element) nList.item(0);
				if (resElement != null) {
					policyStatus = resElement.getFirstChild().getNodeValue();
				} else {
					policyStatus = "";
				}
			} else {
				policyStatus = "";
			}

			nList = respDoc.getElementsByTagName("PaymentMethod");
			if (nList != null) {
				resElement = (Element) nList.item(0);
				if (resElement != null) {
					billingOption = resElement.getFirstChild().getNodeValue();
				} else {
					billingOption = "";
				}
			} else {
				billingOption = "";
			}

			nList = respDoc.getElementsByTagName("PaymentMode");
			if (nList != null) {
				resElement = (Element) nList.item(0);
				if (resElement != null) {
					billingFrequency = resElement.getFirstChild()
							.getNodeValue();
				} else {
					billingFrequency = "";
				}
			} else {
				billingFrequency = "";
			}

			nList = respDoc.getElementsByTagName("PaymentAmount");
			if (nList != null) {
				resElement = (Element) nList.item(0);
				if (resElement != null) {
					modalPremium = resElement.getFirstChild().getNodeValue();
				} else {
					modalPremium = "";
				}
			} else {
				modalPremium = "";
			}

			// Find all the coverages
			nList = respDoc.getElementsByTagName("Coverage");
			for (int i = 0; i < nList.getLength(); i++) {
				CyberLifeCoverage cov = new CyberLifeCoverage();
				if (nList != null) {
					resElement = (Element) nList.item(i);
					NodeList nChildren = resElement.getChildNodes();
					for (int j = 0; j < nChildren.getLength(); j++) {
						Element cElement = (Element) nChildren.item(j);

						if (cElement.getTagName().equalsIgnoreCase("CovNumber")) {
							cov.setCoverageKey(cElement.getFirstChild()
									.getNodeValue());
						}

						if (cElement.getTagName().equalsIgnoreCase("PlanName")) {
							cov.setCoveragePlanName(cElement.getFirstChild()
									.getNodeValue());
						}

						if (cElement.getTagName().equalsIgnoreCase(
								"ProductCode")) {
							cov.setCoveragePlanCode(cElement.getFirstChild()
									.getNodeValue());
						}

						if (cElement.getTagName().equalsIgnoreCase(
								"LifeCovStatus")) {
							cov.setLifeCovStatus(cElement.getFirstChild()
									.getNodeValue());
						}

						if (cElement.getTagName().equalsIgnoreCase(
								"AnnualPremAmt")) {
							cov.setPaymentAmount(cElement.getFirstChild()
									.getNodeValue());
						}

						if (cElement.getTagName().equalsIgnoreCase(
								"TargetPremAmount")) {
							cov.setCoverageTargetPremium(cElement
									.getFirstChild().getNodeValue());
						}
					}

					// add the coverage object to the vector of them
					pCyberLifeCoverage.add(cov);
				}

			}

			nList = respDoc.getElementsByTagName("RelationRoleCode");
			NodeList nPList = respDoc.getElementsByTagName("Party");
			for (int i = 0; i < nList.getLength(); i++) {
				resElement = (Element) nList.item(i);
				NamedNodeMap nNM = resElement.getAttributes();
				Node nTC = nNM.getNamedItem("tc");
				String sValue = nTC.getNodeValue();
				if (sValue.trim().equalsIgnoreCase("32")) {
					// The INSURED Relational Role Code
					Node pNode = resElement.getParentNode();
					NamedNodeMap pNNM = pNode.getAttributes();
					Node pNRO = pNNM.getNamedItem("RelatedObjectID");
					String pValue = pNRO.getNodeValue();

					// Map the RelatedObjectID to a particular Party Object
					for (int j = 0; j < nPList.getLength(); j++) {
						Element partyElement = (Element) nPList.item(j);
						NamedNodeMap nNMP = partyElement.getAttributes();
						Node nTCP = nNMP.getNamedItem("id");
						if (nTCP != null) {

							String sPValue = nTCP.getNodeValue();
							// see if the RelatedObjectID matches this Party id
							if (sPValue.trim().equalsIgnoreCase(pValue)) {
								NodeList fNList = partyElement
										.getElementsByTagName("FirstName");
								Element fNElement = (Element) fNList.item(0);
								if (fNElement != null) {
									String fName = fNElement.getFirstChild()
											.getNodeValue();
									if (fName != null) {
										insuredFirstName = fName;
										brokerFirstName = fName;
									} else {
										insuredFirstName = "";
										brokerFirstName = "";
									}
								} else {
									insuredFirstName = "";
									brokerFirstName = "";
								}

								NodeList mNList = partyElement
										.getElementsByTagName("MiddleName");
								Element mNElement = (Element) mNList.item(0);
								if (mNElement != null) {
									String mName = mNElement.getFirstChild()
											.getNodeValue();
									if (mName != null) {
										insuredMiddleName = mName;
										brokerMiddleName = mName;
									} else {
										insuredMiddleName = "";
										brokerMiddleName = "";
									}
								} else {
									insuredMiddleName = "";
									brokerMiddleName = "";
								}

								NodeList lNList = partyElement
										.getElementsByTagName("LastName");
								Element lNElement = (Element) lNList.item(0);
								if (lNElement != null) {
									String lName = lNElement.getFirstChild()
											.getNodeValue();
									if (lName != null) {
										insuredLastName = lName;
										brokerLastName = lName;
									} else {
										insuredLastName = "";
										brokerLastName = "";
									}
								} else {
									insuredLastName = "";
									brokerLastName = "";
								}

							}
						}
					}

				}

				if (sValue.trim().equalsIgnoreCase("8")) {
					// The OWNER Relational Role Code
					Node pNode = resElement.getParentNode();
					NamedNodeMap pNNM = pNode.getAttributes();
					Node pNRO = pNNM.getNamedItem("RelatedObjectID");
					String pValue = pNRO.getNodeValue();

					// Map the RelatedObjectID to a particular Party Object
					for (int j = 0; j < nPList.getLength(); j++) {
						Element partyElement = (Element) nPList.item(j);
						NamedNodeMap nNMP = partyElement.getAttributes();
						Node nTCP = nNMP.getNamedItem("id");
						if (nTCP != null) {

							String sPValue = nTCP.getNodeValue();
							// see if the RelatedObjectID matches this Party id
							if (sPValue.trim().equalsIgnoreCase(pValue)) {
								NodeList partyTypeCodeList = partyElement
										.getElementsByTagName("PartyTypeCode");
								Element partyTypeCodeElement = (Element) partyTypeCodeList
										.item(0);
								String partyTypeCodeValue = null;
								if (partyTypeCodeElement != null) {
									partyTypeCodeValue = partyTypeCodeElement
											.getFirstChild().getNodeValue();
								} else {
									partyTypeCodeValue = "";
								}

								if (partyTypeCodeValue != null
										&& partyTypeCodeValue.equals("2")) {
									NodeList fullNameList = partyElement
											.getElementsByTagName("FullName");
									Element fullNameElement = (Element) fullNameList
											.item(0);

									if (fullNameElement != null) {
										String fullName = fullNameElement
												.getFirstChild().getNodeValue();
										if (fullName != null) {
											brokerFirstName = fullName;
											brokerMiddleName = "";
											brokerLastName = "";
										} else {
											brokerFirstName = "";
											brokerMiddleName = "";
											brokerLastName = "";
										}
									}
								} else {
									NodeList fNList = partyElement
											.getElementsByTagName("FirstName");
									Element fNElement = (Element) fNList
											.item(0);
									if (fNElement != null) {
										String fName = fNElement
												.getFirstChild().getNodeValue();
										if (fName != null) {
											brokerFirstName = fName;
										} else {
											brokerFirstName = "";
										}
									} else {
										brokerFirstName = "";
									}

									NodeList mNList = partyElement
											.getElementsByTagName("MiddleName");
									Element mNElement = (Element) mNList
											.item(0);
									if (mNElement != null) {
										String mName = mNElement
												.getFirstChild().getNodeValue();
										if (mName != null) {
											brokerMiddleName = mName;
										} else {
											brokerMiddleName = "";
										}
									} else {
										brokerMiddleName = "";
									}

									NodeList lNList = partyElement
											.getElementsByTagName("LastName");
									Element lNElement = (Element) lNList
											.item(0);
									if (lNElement != null) {
										String lName = lNElement
												.getFirstChild().getNodeValue();
										if (lName != null) {
											brokerLastName = lName;
										} else {
											brokerLastName = "";
										}
									} else {
										brokerLastName = "";
									}
								}
							}
						}
					}

				}

			}

			return resultCode;
		}

	}

}