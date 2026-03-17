package com.csc.fsg.life.webapp.pplus.portal.login;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jakarta.faces.model.SelectItem;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.common.config.ApplicationEnvironmentBean;
import com.csc.fsg.life.common.config.CommonApplicationConfigBean;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.portal.arch.bo.ProducerList;
import com.csc.fsg.life.pplus.portal.arch.bo.ProducerListAgtList;
import com.csc.fsg.life.pplus.portal.arch.bo.ProducerListAgtListImpl;
import com.csc.fsg.life.pplus.portal.config.UserConfig;
import com.csc.fsg.life.pplus.portal.config.WebServiceConfig;
import com.csc.fsg.life.pplus.portal.config.WebServiceProviderConfig;
import com.csc.fsg.life.pplus.portal.context.PPlusPortalUserContext;
import com.csc.fsg.life.pplus.portal.webservice.ProducerListWebService;
import com.csc.fsg.life.security.LoginListener;
import com.csc.fsg.life.webapp.pplus.portal.common.PPlusPortalBaseBackingBean;
import com.csc.fsg.life.webapp.security.WebApplicationLoginListener;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: T0175, T0177 */
/**
 * Generic login bean.
 **/
public class LoginBackingBean extends PPlusPortalBaseBackingBean implements
		LifeInitBean {

	// Logger
	protected static Log log = LogFactory.getLog("com.csc.fsg");

	private FacesErrorUtil errorUtil = null;
	private String userId;
	private String userPassword;
	private String companyCode;
	private ProducerList producerList;

	private HighValueCache highValueCache = null;

	/**
	 * Constructor.
	 */
	public LoginBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.pplus.portal.login.Login");
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public void setUserId(String val) {
		userId = val;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserPassword(String val) {
		userPassword = val;
	}

	public String getUserPassword() {
		return userPassword;
	}

	/**
	 * @return Current value of property <em>highValueCache</em>.
	 */
	public HighValueCache getHighValueCache() {
		return highValueCache;
	}

	/**
	 * @param New
	 *            value of property <em>highValueCache</em>.
	 */
	public void setHighValueCache(HighValueCache highValueCache) {
		this.highValueCache = highValueCache;
	}

	private boolean hasUserId() {
		return ((userId != null) && (userId.trim().length() > 0));
	}

	private boolean hasPassword() {
		return ((userPassword != null) && (userPassword.trim().length() > 0));
	}

	/**
	 * Method called when actually attempting to login.
	 **/
	public String login() {
		if (!hasUserId()) {
			errorUtil.addBundleMessage("no_userid");
			return "LOGIN_FAILED";
		}

		return login(userId, userPassword);
	}

	/**
	 * Login method for internal and external use.
	 **/
	public String login(String user, String pwd) {
		// Check LDAP
		PPlusPortalUserContext userContext = (PPlusPortalUserContext) getUserContext();
		char[] userPwd = null;
		try {
			log.info("Attempting login for user: " + user);
			// clear out the info we might have from before
			userContext.clearContext();
			producerList = (ProducerList) getBean("producerList");
			producerList
					.setProducerListAgtList(new ArrayList<ProducerListAgtList>());
			UserConfig userConfig = (UserConfig) getBean("userConfig");
			String configPassword = userConfig.getPassword();
			if (configPassword != null)
				userPwd = configPassword.toCharArray();
			LoginListener loginListener = new WebApplicationLoginListener();
			userContext.login(userConfig.getUsername(), userPwd, loginListener);

			// lookup the tax ID
			performTaxIdSearch();
			userContext.setProducerList(producerList); // keep our producers to
														// refer to later
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Login failed:", e);
			errorUtil.addBundleMessage("invalid_user");
			return "LOGIN_FAILED";
		} finally {
			if (userPwd != null)
				Arrays.fill(userPwd, ' ');
		}

		// set application environment
		/*
		 * CommonApplicationConfigBean appContext =
		 * (CommonApplicationConfigBean) getBean("AppConfigContext");
		 * getUserContext().setApplicationEnvironmentBean(
		 * appContext.getEnvironment("BASE"));
		 */

		userContext.setProducerListAgtList(producerList
				.getProducerListAgtList().get(0)); // set the current Producer
													// record - assume first

		getUserContext().setCompanyCode(getCompanyCode());
		getUserContext().setUserId(getUserId());

		// log info
		log.info("User: '" + getUserId() + "' just logged in.");

		FacesUtils.setRequestAttribute("ProducerList", producerList);
		FacesUtils.setRequestAttribute("TaxId", userId);

		if (producerList.getProducerListAgtList().size() == 1)
			return "SUMMARY";
		else
			return "LOGIN_SUCCESS";
	}

	private void performTaxIdSearch() {
		// get the beans that hold our configuration info
		WebServiceProviderConfig webServiceProvider = (WebServiceProviderConfig) getBean("webServiceProviderXMLG"); // config
																													// Gateway
		// config for Producer List web service // endpoint
		WebServiceConfig webService = (WebServiceConfig) getBean("webServiceProducerList");

		ProducerListWebService webservice = new ProducerListWebService();
		webservice.setTaxId(DAOUtils.getJustifiedString(userId, 10));
		webservice.setCompanyCode(companyCode);

		// run the web service and return a result
		// pass config for service to run
		Element result = webservice.run(webServiceProvider, webService);

		Document response = null;
		String resultCode = "false";

		response = result.getOwnerDocument();

		// check the result code to see if the service failed
		/*
		NodeList nList = response.getElementsByTagNameNS("*", "ResultCode");
		Element resElement = (Element) nList.item(0);
		if (resElement != null) {
			resultCode = resElement.getFirstChild().getNodeValue();

			if (resultCode.equals("Failure")) {
				// problem
			}
		}
		 */
		NodeList nList = response.getElementsByTagNameNS("*", "Party");
		log.info("Number of items: " + nList.getLength());

		if (nList != null && nList.getLength() > 0) {

			for (int i = 0; i < nList.getLength(); i++) {
				Element resElement = (Element) nList.item(i);

				// get the Producer element
				NodeList pList = resElement.getElementsByTagNameNS("*",
						"Producer");

				// if there is not a Producer element then get out
				if (pList.getLength() == 0)
					continue;

				ProducerListAgtListImpl a = (ProducerListAgtListImpl) getBean("producerListAgtList");

				// set name
				NodeList nameNL = resElement.getElementsByTagNameNS("*",
						"FullName");
				if (nameNL != null) {
					Node name = nameNL.item(0);
					if (name != null)
						a.setAgentName(name.getFirstChild().getNodeValue());
				}

				Node prodN = pList.item(0);
				Node niprnN = prodN.getFirstChild();// NIPRNumber Node
				if (niprnN != null) {
					a.setAgentNPN(niprnN.getFirstChild().getNodeValue());
				}

				Node carrierApp = prodN.getChildNodes().item(1);// CarrierAppointment
																// Node
				
				if (carrierApp != null) {
					NodeList carrierNL = carrierApp.getChildNodes();
					for (int k = 0; k < carrierNL.getLength(); k++) {
						Node cnode = carrierNL.item(k);

						if (cnode.getLocalName().equals("CompanyProducerID"))
							a.setAgentId(cnode.getFirstChild().getNodeValue()); // set
																				// Producer
																				// Id
						else if (cnode.getLocalName().equals("CarrierCode"))
							a.setCompanyCode(cnode.getFirstChild().getNodeValue()); // set
																					// Company
																					// Code
						else if (cnode.getLocalName().equals("AppointmentCategory"))
							a.setAgencyNumber(cnode.getFirstChild().getNodeValue()); // set
																						// Agency
																						// Number
						else if (cnode.getLocalName().equals("CarrierApptStatus")) {
							if (cnode.getAttributes() != null) {
								NamedNodeMap attrs = cnode.getAttributes();
								for (int x = 0; x < attrs.getLength(); x++) {
									if (attrs.item(x).getNodeName().equals("tc"))
										a.setAgentStatus(attrs.item(x)
												.getNodeValue()); // set status
								}
							}
						} else if (cnode.getLocalName().equals("RequirementInfo")) {
							if (cnode.getChildNodes() != null) {
								NodeList reqInfoNL = cnode.getChildNodes();
								for (int x = 0; x < reqInfoNL.getLength(); x++) {
									Node rnode = reqInfoNL.item(x);
									if (rnode.getLocalName().equals("Attachment")) {
										if (rnode.getChildNodes() != null) {
											NodeList atNL = rnode.getChildNodes();
											for (int y = 0; y < atNL.getLength(); y++) {
												Node aNode = atNL.item(y);
												if (aNode.getLocalName().equals(
														"Description")) {
													a.setSpecialConsiderations(aNode
															.getFirstChild()
															.getNodeValue()); // set
																				// special
																				// considerations
												}
											}
										}
									}
								}
							}
						}

					}
				}
				
				if (a.getAgentId() != null && a.getAgentId().trim().length() > 0 && a.getCompanyCode() != null
						&& a.getCompanyCode().trim().length() > 0)
					producerList.getProducerListAgtList().add(a);
			}

		} else {
			// there are no producers... something went wrong.
			log.error("Web Service returned valid return code, but there were no producers returned");
		}

	}

	public void init() throws BusinessException {
		// Bail if we are already initialized.
		if (isInitialized())
			return;

		PPlusPortalUserContext userContext = (PPlusPortalUserContext) getUserContext();

		// set default company code in the dropdown
		if (userContext.getDefaultCompanyCode() != null
				&& !userContext.getDefaultCompanyCode().trim().equals(""))
			setCompanyCode(userContext.getDefaultCompanyCode());
		userContext.setCompanyCode(userContext.getDefaultCompanyCode());
		// Set the initialized flag.
		setInitialized(true);

	}

	/**
	 * Build environments dropdown.
	 */
	public List<SelectItem> getEnvironmentOptions() {
		List<SelectItem> envOptions = new ArrayList<SelectItem>();
		CommonApplicationConfigBean appContext = (CommonApplicationConfigBean) getBean("AppConfigContext");
		Map<String, ApplicationEnvironmentBean> environments = appContext
				.getEnvironments();
		Iterator<String> envItt = environments.keySet().iterator();
		while (envItt.hasNext()) {
			String key = envItt.next();
			ApplicationEnvironmentBean value = environments.get(key);
			String display = value.getDisplayName();
			if (!value.isArchivedEnv())
				envOptions.add(new SelectItem(key, display));
		}

		return envOptions;
	}

	/**
	 * Build list of choices for companyCode.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyCodeOptions() {
		return SelectHelper.setUpSelectItem(getUserContext(), "companyCode");
	}

	public ProducerList getProducerList() {
		return producerList;
	}

	public void setProducerList(ProducerList producerList) {
		this.producerList = producerList;
	}

}
