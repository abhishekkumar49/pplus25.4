package com.csc.fsg.life.webapp.pplus.producer;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.StringReader;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;	
import java.util.Set;
import java.util.stream.Collectors;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.dao.DataAccessException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.AcrPayModel;
import com.csc.fsg.life.pplus.arch.bo.AgtecmModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.NiprModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.CommNumberService;
import com.csc.fsg.life.pplus.arch.service.MasterRecordChangeService;
import com.csc.fsg.life.pplus.arch.service.ProducerAlternateNameService;
import com.csc.fsg.life.pplus.arch.service.ProducerDemographicsService;
import com.csc.fsg.life.pplus.arch.service.ProducerPayInformationService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionReferentialAddressData;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.producer.bo.AddressMain;
import com.csc.fsg.life.pplus.producer.bo.AddressMainAgentAddress;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAllocationArea;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalClientCentricData;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;
import com.csc.fsg.life.pplus.producer.bo.MasterRecordChange;
import com.csc.fsg.life.pplus.producer.bo.ProducerAlternateNames;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

/* Modifications: T0177, T0180, PPREL14-920, PPREL14-213, ENH1260, ENH1259, ENH1243, PPLUS-1803, T0202, T0199, ENH1267, */
/*				  PPLUS-2107, PPLUS-2115, ENH1152, PPLUS-2821, ENH1275, PPLUS-3856, PPLUS-3859, PPLUS-3861, PPLUS-3871, PPLUS-3863,  
/* 				  PPLUS-3872, PPLUS-3873, PPLUS-3867, PPLUS-3870, PPLUS-3878, PPLUS-3879, PPLUS-3983, PPLUS-3975 ,PPLUSDEV-1729, ENH1319,
 * 				  PPLUSDEV-10552, ENH1331, PPLUSDEV-12368, PPLUSDEV-16236, ENH1372, PPLUSDEV-16389	,ENH1382,ENH1416,ENH1447															*/

public class ProducerDemographicsCustomBackingBean extends ProducerDemographicsBackingBean {
	private String cpyCode;
	private String agentId;

	private AddressDetail addressDetail;
	private AddressDetail referAddressDetail;
	/** AgentCommission Business Object. */
	protected AgentCommission agentCommission;

	private FacesErrorUtil errorUtil = null;

	public static final String ALTERNATE_NAMES = "0";
	public static final String MASTER_RECORD_CHANGE = "1";
	public static final String COMMUNICATION_NUMBER = "2";
	public static final String ADDRESS = "3";
	public static final String PAYMENT_INFORMATION = "4";
	public static final String ACCORDION_PANEL_ID = "demographicsPanel";
	protected List<AgentPersonalAllocationArea> originalEFTAllocationList;
	protected List<AgentPersonalAllocationArea> updatedEFTAllocationList = new ArrayList<AgentPersonalAllocationArea>();
	protected boolean updateEFTAllocationList = false;
	protected boolean isEFTAllocationListUpdated = false;

	/**
	 * Default constructor.
	 */
	public ProducerDemographicsCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerDemographicsCustom");
	}

	public void init() throws BusinessException {
		if (!isInitialized()) {

			super.init();
			if (FacesUtils.getSessionAttribute("selectedPanelIndex") == null)
				setSelectedPanelIndex(PAYMENT_INFORMATION);
			else {
				setSelectedPanelIndex((String) FacesUtils.getSessionAttribute("selectedPanelIndex"));
				FacesUtils.removeSessionAttribute("selectedPanelIndex");
			}

			PPlusUserContext context = (PPlusUserContext) getUserContext();
			Producer p = context.getCurrentProducer();
			cpyCode = p.getCompanyCode();
			agentId = p.getProducerId();
			agentCommission = (AgentCommission) initObject(agentCommission, AgentCommission.class);

			if (operationProdAltNames == null)
				setOperationProdAltNames("INQUIRY");

			if (operationCommNum == null)
				setOperationCommNum("INQUIRY");

			if (getOperationMasterRecCh() == null)
				setOperationMasterRecCh("UPDATE");

			if (getOperationCommNum().equalsIgnoreCase("INQUIRY"))
				inquire();

			if (getOperationAddress() == null)
				setOperationAddress("INQUIRY");

			if (addressMain == null || operationAddress.equalsIgnoreCase("INQUIRY")) {
				doInquiry(cpyCode, agentId);
			}

			if (getOperationProdAltNames().equalsIgnoreCase("INQUIRY")) {
				inquireForAlternateNames();
			}
			if (agentPersonal != null) {
				if (agentPersonal.getAgentPersonalAllocationArea().size() > 0) {
					setIsEFTRecordAddedUpdated(true);
				} else {
					setIsEFTRecordAddedUpdated(false);
				}
			}
		} else {
			if (getSelectedPanelIndex() == null)
				setSelectedPanelIndex(FacesUtils.getRequestParameter("selectedPanelIndex"));

			if (getOperationMasterRecCh().equalsIgnoreCase("RESET")) {
				ServiceParam param = buildServiceParam();
				inquireMasterRecordChange(param);
				if (getOperationPayInformation().equalsIgnoreCase("RESET")) {
					inquireAgentInfo();
					populatePayInformation();
				}
			}
		}
	}

	/**
	 * To get Producer Alternate Names
	 */
	public void inquireForAlternateNames() throws BusinessException {
		ServiceParam param = buildServiceParam();
		InquiryRequest altNamesInquiryRequest;
		altNamesInquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		altNamesInquiryRequest.init(getUserContext());
		altNamesInquiryRequest.setCompanyCode(cpyCode);
		altNamesInquiryRequest.setNameId(DAOUtils.getJustifiedString(agentId, 10));
		altNamesInquiryRequest.setNameRecordType(1L);

		producerAlternateNames = (ProducerAlternateNames) ((ProducerAlternateNameService) getService(
				"producerAlternateNameService")).inquire(param, altNamesInquiryRequest);

		if (producerAlternateNames == null) {
			producerAlternateNames = (ProducerAlternateNames) getBean("producerAlternateNames");
			producerAlternateNames.init(getUserContext());
		}

		producerAlternateNamesNameRecords = producerAlternateNames.createProducerAlternateNamesNameRecords();
		setOperationProdAltNames("INQUIRY");
	}

	/**
	 * To get Agent Personal
	 */
	private boolean inquire() {
		boolean inqStatus = false;
		try {
			masterRecordChange = (MasterRecordChange) getBean("masterRecordChange");
			masterRecordChange.init(getUserContext());
			setOperationCommNum("INQUIRY");
			((PPlusUserContext) getUserContext()).setCurrentAgentPersonal(null);
			inquireAgentInfo();
			if (agentPersonal != null) {
				inquireMasterRecordChange(buildServiceParam());
				populatePayInformation();
			}
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage("Error ocurred while processing: " + e.getMessage());
		} finally {
			try {
				if (agentPersonal == null) {
					agentPersonal = (AgentPersonal) getBean("agentPersonal");
					agentPersonal.init(getUserContext());					
					
				}
				agentPersonalClientCentricData = agentPersonal.createAgentPersonalClientCentricData();
				inqStatus = true;
			} catch (BusinessException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
			}
			
		}
		return inqStatus;
	}

	private void inquireAgentInfo() throws ServiceManagerException, BusinessException {
		if (((PPlusUserContext) getUserContext()).hasCurrentAgentPersonal(agentId))
			agentPersonal = ((PPlusUserContext) getUserContext()).getCurrentAgentPersonal();
		else
			agentPersonal = getAgentPersonalInfo(cpyCode, agentId);
	}

	private void populatePayInformation() throws BusinessException {
		if (agentPersonal != null) {
			setPaymentMethod(agentPersonal.getAgentPersonalPayInformation().get(0).getPaymentMethod());
			if (getPaymentMethod().equalsIgnoreCase("E"))
				setIsPaymentMethodEFT(true);
			else
				setIsPaymentMethodEFT(false);
			setFrequencyCode(agentPersonal.getAgentPersonalPayInformation().get(0).getFrequencyCode());
			setStatementMethod(agentPersonal.getAgentPersonalPayInformation().get(0).getStatementMethod());
			nextPayDate = agentPersonal.getAgentPersonalPayInformation().get(0).getNextPayDate();
			lastPaymentDate = agentPersonal.getAgentPersonalPayInformation().get(0).getLastPaymentDate();
		}

		if (agentPersonal.getAgentPersonalAllocationArea().size() > 0) {
			for (AgentPersonalAllocationArea agentPersonalAllocationArea : agentPersonal
					.getAgentPersonalAllocationArea())
				if (agentPersonalAllocationArea.getEftPriorityNumber().equals(10L)) {
					setAccountNumberOrg(agentPersonalAllocationArea.getAccountNum());
					setTransitRoutingNumber(agentPersonalAllocationArea.getTransRouteNum().toString());
					setEftIndOrg(agentPersonalAllocationArea.getEftAccountType());
					setEftstatus(agentPersonalAllocationArea.getEftStatus());
					break;
				}
		}
	}

	private void inquireMasterRecordChange(ServiceParam param) throws BusinessException {
		InquiryRequest masterInquiryRequest;
		masterInquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		masterInquiryRequest.init(getUserContext());
		masterInquiryRequest.setCompanyCode(cpyCode);
		if (agentPersonal.getSexCode().equals("E"))
			masterInquiryRequest.setMasterAgentId(DAOUtils
					.getJustifiedString(agentPersonal.getCorpTaxNumber() + agentPersonal.getCorpTaxSuffix(), 10));
		else
			masterInquiryRequest.setMasterAgentId(
					DAOUtils.getJustifiedString(agentPersonal.getTaxNumber() + agentPersonal.getTaxSuffix(), 10));
		masterRecordChange = (MasterRecordChange) ((MasterRecordChangeService) getService("masterRecordChangeService"))
				.inquire(param, masterInquiryRequest);
		this.taxNumber = masterRecordChange.getSexCode().equalsIgnoreCase("E") ? masterRecordChange.getCorptaxnum()
				: masterRecordChange.getTaxNumber();

		if (masterRecordChange.getMprPodEligibility().equalsIgnoreCase("Y"))
			setMprPodEligibility(true);
		else
			setMprPodEligibility(false);
	}

	/**
	 * To get Addresses Index
	 * 
	 * @param companyCode
	 * @param producerId
	 * @return
	 * @throws BusinessObjectException 
	 */
	private boolean doInquiry(String companyCode, String producerId) throws BusinessObjectException {
		ServiceParam param = buildServiceParam();
		try {
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAddressId(producerId);
			inquiryRequest.setAddressRecordType(Long.valueOf("01"));
			addressMain = (AddressMain) ((ProducerDemographicsService) getBean("producerDemographicsService"))
					.inquireAddresses(param, inquiryRequest);
		} catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return false;
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return false;
		} catch (BusinessException e) {
			String errorCode = ((BusinessMessage) (e.getMessages().get(0))).getCode();
			if (errorCode == null || !errorCode.equalsIgnoreCase("CE06"))
				FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return false;
		} finally {
			initializeCopyObjects();
		}
		return true;
	}

	/**
	 * To get Addresses Index
	 * 
	 * @param companyCode
	 * @param producerId
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean doInquiry(AddressMainAgentAddress agentAddress) throws BusinessObjectException {
		return doInquiry(agentAddress.getCompanyCode(), agentAddress.getAddressId(), agentAddress.getRecordType(),
				agentAddress.getAddressType(), false);
	}

	/**
	 * To get individual Address
	 * 
	 * @param agentAddress
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean doInquiry(String companyCode, String addressId, Long addressRecordType, Long addressType,
			boolean referred) throws BusinessObjectException {
		ServiceParam param = buildServiceParam();
		try {
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAddressId(DAOUtils.getJustifiedString(addressId.trim().toUpperCase(), 10));
			inquiryRequest.setAddressRecordType(addressRecordType);
			inquiryRequest.setAddressType(addressType);

			if (referred) {
				if (referAddressDetail != null)
					referAddressDetail = null;
				referAddressDetail = (AddressDetail) ((ProducerDemographicsService) getBean(
						"producerDemographicsService")).inquire(param, inquiryRequest);
			} else {
				if (addressDetail != null)
					addressDetail = null;
				addressDetail = (AddressDetail) ((ProducerDemographicsService) getBean("producerDemographicsService"))
						.inquire(param, inquiryRequest);
			}
		} catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return false;
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return false;
		} finally {
			initializeCopyObjects();
		}
		return true;
	}

	/**
	 * Method to load default values for the page
	 * 
	 * @throws BusinessObjectException
	 */
	private void initializeCopyObjects() throws BusinessObjectException {
		if (addressMain == null) {
			addressMain = (AddressMain) getBean("addressMain");
			addressMain.init(getUserContext());
		}
		if (addressDetail == null) {
			addressDetail = (AddressDetail) getBean("addressDetail");
			addressDetail.init(getUserContext());
		}
	}

	/**
	 * @return the JSF UI component for the AgentPersonalClientCentricData
	 *         table.
	 */
	@Override
	public CustomHtmlDataTable getAgentPersonalClientCentricDataTableComponent() {
		return FacesUtils
				.getViewHtmlTableComponent("mainform:" + ACCORDION_PANEL_ID + ":AgentPersonalClientCentricData");
	}

	/**
	 * @return the JSF UI component for the AddressMainAgentAddress table.
	 */
	@Override
	public CustomHtmlDataTable getAddressMainAgentAddressTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:" + ACCORDION_PANEL_ID + ":AddressMainAgentAddress");
	}

	/**
	 * @return the JSF UI component for the ProducerAlternateNamesNameRecords
	 *         table.
	 */
	@Override
	public CustomHtmlDataTable getProducerAlternateNamesNameRecordsTableComponent() {
		return FacesUtils
				.getViewHtmlTableComponent("mainform:" + ACCORDION_PANEL_ID + ":ProducerAlternateNamesNameRecords");
	}

	/**
	 * Row selection event
	 * 
	 * @param event
	 * @throws ServiceManagerException
	 * @throws BusinessException
	 */
	public void producerAlternateNamesNameRecordsSelectedRowChanged(jakarta.faces.event.ValueChangeEvent event)
			throws BusinessObjectException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		setSelectedPanelIndex(ALTERNATE_NAMES);
		if (getProducerAlternateNamesNameRecordsSelectedObject() != null) {
			producerAlternateNamesNameRecords = producerAlternateNames.createProducerAlternateNamesNameRecords();
			producerAlternateNamesNameRecords = getProducerAlternateNamesNameRecordsSelectedObject();
			setIndvCordInd(producerAlternateNamesNameRecords.getIndvCorpAgcyInd());
			setOperationProdAltNames("UPDATE");
			setProdAltNameDelete("yes");
		} else {
			producerAlternateNamesNameRecords = producerAlternateNames.createProducerAlternateNamesNameRecords();
			setOperationProdAltNames("INQUIRY");
		}

		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Row selection event
	 * 
	 * @param event
	 * @throws ServiceManagerException
	 * @throws BusinessException
	 */
	public void agentPersonalClientCentricDataSelectedRowChanged(jakarta.faces.event.ValueChangeEvent event)
			throws BusinessObjectException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		setSelectedPanelIndex(COMMUNICATION_NUMBER);
		if (getAgentPersonalClientCentricDataSelectedObject() != null) {
			agentPersonalClientCentricData = agentPersonal.createAgentPersonalClientCentricData();
			agentPersonalClientCentricData
			.setCommunicationNum(getAgentPersonalClientCentricDataSelectedObject().getCommunicationNum());
			agentPersonalClientCentricData
			.setCommunicationType(getAgentPersonalClientCentricDataSelectedObject().getCommunicationType());
			setOperationCommNum("UPDATE");
			setCommNumDelete("yes");
		} else {
			agentPersonalClientCentricData = agentPersonal.createAgentPersonalClientCentricData();
			setOperationCommNum("INQUIRY");
		}

		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Row selection event
	 * 
	 * @param event
	 * @throws ServiceManagerException
	 * @throws BusinessException
	 */
	public void addressMainAgentAddressSelectedRowChanged(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {
		setSelectedPanelIndex(ADDRESS);
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getAddressMainAgentAddressSelectedObject() != null) {
			AddressMainAgentAddress agentAddress = getAddressMainAgentAddressSelectedObject();

			if (agentAddress.getAgentProfile() != null && !agentAddress.getAgentProfile().equals("")) {
				setAddressType(agentAddress.getAddressTypeR());
				setPhysicalRefer("R");
				setReferRecordType(agentAddress.getReferRecordTypeR());
				setReferAddressId(agentAddress.getReferAddressId());
				setReferAddressType(agentAddress.getReferAddressTypeR());
				this.fetchAgentCommission(null, agentAddress.getAgentProfile());
				if (agentCommission != null) {
					this.setReplaceAgreementInd(agentCommission.getReplaceInd().equals("Y") ? true : false);
					setEffectiveDate(agentCommission.getAgentCommissionAgentCommissionData().getEffectiveDate());
					setProducerProfile(agentAddress.getAgentProfile());
				}
			} else {
				doInquiry(agentAddress);
				setProducerProfile("");
				setEffectiveDate(addressDetail.getEffectiveDate());
				this.setReplaceAgreementInd(false);
				setAddressType(addressDetail.getAddressTypeR());
				setPhysicalRefer(addressDetail.getPhysicalRefer());
				setReferRecordType(addressDetail.getReferRecordTypeR());
				setReferAddressId(addressDetail.getReferAddressId());
				setReferAddressType(addressDetail.getReferAddressTypeR());
			}
			if (!getPhysicalRefer().equalsIgnoreCase("P")&& !getPhysicalRefer().equalsIgnoreCase("N")) {
				doInquiry(cpyCode, getReferAddressId(), Long.valueOf(getReferRecordType()),
						Long.valueOf(getReferAddressType()), true);
				mapValues(referAddressDetail);
			} else {
				mapValues(addressDetail);
			}
			setOperationAddress("UPDATE");
			setAddressDelete("yes");

		} else {
			setOperationAddress("INQUIRY");
			resetAddressDetailFields();
		}
		fieldChangeInd = false;
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Add button click event
	 * 
	 * @throws BusinessObjectException
	 */
	public String addAltName() throws BusinessObjectException {
		setSelectedPanelIndex(ALTERNATE_NAMES);
		producerAlternateNamesNameRecords = producerAlternateNames.createProducerAlternateNamesNameRecords();
		setOperationProdAltNames("ADD");
		setProducerAlternateNamesNameRecordsSelectedRows("");
		return null;
	}

	/**
	 * Add button click event
	 * 
	 * @throws BusinessObjectException
	 */
	public String addCommNum() throws BusinessObjectException {
		setSelectedPanelIndex(COMMUNICATION_NUMBER);
		agentPersonalClientCentricData = agentPersonal.createAgentPersonalClientCentricData();
		setOperationCommNum("ADD");
		setAgentPersonalClientCentricDataSelectedRows("");
		return null;
	}

	/**
	 * Add button click event
	 * 
	 * @throws BusinessObjectException
	 */
	public void addAddress() throws BusinessObjectException {
		setSelectedPanelIndex(ADDRESS);
		setOperationAddress("ADD");
		setAddressMainAgentAddressSelectedRows("");
		setDoNotMail(false);
		resetAddressDetailFields();
		setFieldChangeInd(false);
		
	}

	private void resetAddressDetailFields() throws BusinessObjectException {
		setAddressType("");
		setReferAddressId("");
		setReferRecordType("");
		setPhysicalRefer("P");
		setReferAddressType("");
		setProducerProfile("");
		setEffectiveDate(null);
		
		addressDetail = (AddressDetail) getBean("addressDetail");
		addressDetail.init(getUserContext());
		mapValues(addressDetail);	

	}

	/**
	 * Get Agreement button click event Populates and displays the Agreement
	 * Index Pop up page
	 * 
	 * @throws BusinessObjectException
	 */
	public void getAgreement() throws BusinessObjectException {
		fetchAgreements();
		if (acrHindexModel != null && !acrHindexModel.isEmpty()) {
			agreementIndexDialogVisible = true;
		} else {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_active_acr"));
		}
	}

	/**
	 * 
	 * @throws BusinessObjectException
	 */
	public void fetchAgreements() throws BusinessObjectException {
		try {
			AcrHindexModel acrHindexMod = (AcrHindexModel) getBean("acrHindexModel");
			acrHindexMod.init(getUserContext());

			acrHindexMod.setAgentId(agentId);
			acrHindexMod.setCompanyCode(getUserContext().getCompanyCode());
			acrHindexMod.setRecordType("CX");

			try {
				acrHindexModel = ((ProducerDemographicsService) getBean("producerDemographicsService"))
						.inquireACRHINDEX(acrHindexMod, getUserContext());
			} catch (DataAccessException e) {
				if (e.getCause() instanceof SQLException) {
					String sqlState = ((SQLException) e.getCause()).getSQLState();
					FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				} else {
					e.printStackTrace();
					FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
				}
			}
		} catch (BusinessException e) {
			String errorCode = ((BusinessMessage) (e.getMessages().get(0))).getCode();
			if (errorCode == null || !errorCode.equalsIgnoreCase("C050")) {
				FacesUtils.addErrorMessages(e);
			}
			if (errorCode != null && errorCode.equalsIgnoreCase("C050"))
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_active_acr"));
		} catch (Exception e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
		}

	}

	/**
	 * Returns the data model for the acrHindexModel table.
	 * 
	 * @return the data model for the acrHindexModel table.
	 */
	public List<AcrHindexModel> getAcrHindexModelTableModel() {
		List<AcrHindexModel> valuesBO = getAcrHindexModel();

		// Build a new list so sorting doesn't affect business object.
		acrHindexModelTableModel = new ArrayList<AcrHindexModel>();
		for (int i = 0; i < valuesBO.size(); i++) {
			AcrHindexModel acrHindModel = valuesBO.get(i);
			if (acrHindModel.getTerminationDte() == null)
				try {
					acrHindModel.setTerminationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				} catch (ParseException e1) {
					e1.printStackTrace();
				}
			if (getDisplayAgreement().equalsIgnoreCase("DAA")) { // Active
				try {
					if (acrHindModel.getTerminationDte() == null
							|| acrHindModel.getTerminationDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd")))
						acrHindexModelTableModel.add(acrHindModel);
				} catch (ParseException e) {
					e.printStackTrace();
				}
			} else if (getDisplayAgreement().equalsIgnoreCase("DTA")) { // Terminated
				try {
					if (acrHindModel.getTerminationDte() != null
							&& !acrHindModel.getTerminationDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd")))
						acrHindexModelTableModel.add(acrHindModel);
				} catch (ParseException e) {
					e.printStackTrace();
				}
			} else if (getDisplayAgreement().equalsIgnoreCase("ALL")) { // All
				acrHindexModelTableModel.add(acrHindModel);
			}
		}

		// Sort list
		acrHindexModelSorter.sort(acrHindexModelTableModel);

		return acrHindexModelTableModel;
	}

	/**
	 * 
	 * @param acrHindexModel
	 * @param newProfile
	 */
	private void fetchAgentCommission(AcrHindexModel acrHindexModel, String newProfile) {
		try {
			Date terminationDate = null;
			if (newProfile.equals("")) {
				newProfile = acrHindexModel.getAgentProfile();
				terminationDate = acrHindexModel.getTerminationDte();
			} else {
				terminationDate = DateHelper.parseDate9s("99999999", "yyyyMMdd");
			}
			ServiceParam param = buildServiceParam();
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(agentId);
			inquiryRequest.setAgentProfile(newProfile);
			inquiryRequest.setPplusTermDate(terminationDate);

			agentCommission = (AgentCommission) ((ProducerDemographicsService) getBean("producerDemographicsService"))
					.inquireAgentCommission(param, inquiryRequest);
		} catch (BusinessException e) {
			String errorCode = ((BusinessMessage) (e.getMessages().get(0))).getCode();
			if (errorCode == null || !errorCode.equalsIgnoreCase("C050")) {
				FacesUtils.addErrorMessages(e);
			}
			if (errorCode != null && errorCode.equalsIgnoreCase("C050")) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_active_acr"));
				setProducerProfile("");
				setEffectiveDate(null);
			}
		} catch (Exception e) {
			FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
		}
	}

	/**
	 * Respond to click on the OK button in the modal dialog.
	 * 
	 * @throws BusinessObjectException
	 */
	public void submitModalDialog() {
		if (agreementIndexDialogVisible) {
			if (getAcrHindexModelSelectedObject() != null) {
				fetchAgentCommission(getAcrHindexModelSelectedObject(), "");
				if (agentCommission != null) {
					this.producerProfile = agentCommission.getAgentProfile();
					this.replaceAgreementInd = agentCommission.getReplaceInd().equals("Y") ? true : false;
					this.effectiveDate = agentCommission.getAgentCommissionAgentCommissionData().getEffectiveDate();
					this.fieldChangeInd = true;
				}
			} else {
				agentCommission = null;
				setProducerProfile("");
				setEffectiveDate(null);
			}
			agreementIndexDialogVisible = false;

			if (operationAddress.equals("UPDATE") && this.getAddressMainAgentAddressSelectedObject() != null) {
				addressType = getAddressMainAgentAddressSelectedObject().getAddressTypeR();
			}
		}

		if (getIsAdditionalEFTAllocationDialogVisible()) {
			setIsAdditionalEFTAllocationDialogVisible(false);
			if (updateEFTAllocationList) {
				updatedEFTAllocationList.clear();
				updatedEFTAllocationList.addAll(getAgentPersonalAllocationAreaTableModel());
				isEFTAllocationListUpdated = true;
			}
			// Add only those components which needs to be rerendered on
			// submitting the Additional EFT Allocations Modal Dialog.
			setComponentsToRerender(":mainform");
			setAgentPersonalAllocationAreaSelectedRows("");
		}
		setFieldChangeInd(true);
	}

	/**
	 * Respond to user clicking on the Cancel button in a modal dialog.
	 */
	public void cancelModalDialog() {
		agreementIndexDialogVisible = false;

		if (getIsAdditionalEFTAllocationDialogVisible()) {
			setIsAdditionalEFTAllocationDialogVisible(false);
			if (!isEFTAllocationListUpdated && updateEFTAllocationList) {
				getAgentPersonal().getAgentPersonalAllocationArea().clear();
				getAgentPersonal().getAgentPersonalAllocationArea().addAll(originalEFTAllocationList);
			} else if (isEFTAllocationListUpdated && updateEFTAllocationList) {
				getAgentPersonal().getAgentPersonalAllocationArea().clear();
				getAgentPersonal().getAgentPersonalAllocationArea().addAll(updatedEFTAllocationList);
			}
			setFieldChangeInd(true);
			setAgentPersonalAllocationAreaSelectedRows("");
		}
	}

	/**
	 * Get Address button click event Populates the details field with the
	 * office/producer Id's primary address
	 * 
	 * @throws BusinessObjectException
	 */
	public void getAddress() throws BusinessObjectException {
		setSelectedPanelIndex(ADDRESS);
		boolean isDataCorrect = true;
		if (getPhysicalRefer().equalsIgnoreCase("N") && (getAddressType() != null || getAddressType() != "")) {
			try {
				fetchNIPRXMLFromDBInDemo();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		else {
			if (getReferRecordType() == null || getReferRecordType().trim().equalsIgnoreCase("00")
					|| getReferRecordType().trim().equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage("referRecordType", errorUtil.getMessage("referRecordType_empty_error"));
				isDataCorrect = false;
			}
			if (getReferAddressType() == null || getReferAddressType().trim().equalsIgnoreCase("00")
					|| getReferAddressType().trim().equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage("referAddressType", errorUtil.getMessage("referAddressType_empty_error"));
				isDataCorrect = false;
			}
			if (getReferAddressId() == null || getReferAddressId().trim().equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage("referAddressId", errorUtil.getMessage("add_id_empty_error"));
				isDataCorrect = false;
			}
			if (isDataCorrect) {
				Long addressRecordType = Long.valueOf(getReferRecordType());
				Long addressType = Long.valueOf(getReferAddressType());
				doInquiry(cpyCode, getReferAddressId(), addressRecordType, addressType, true);
				mapValues(referAddressDetail);
			}
		}
	}

	/**
	 * Utility Method
	 * 
	 * @param detail
	 */
	private void mapValues(AddressDetail detail) {
		
		if (detail != null) {
			
			if (detail.getInvalidAddInd() != null && detail.getInvalidAddInd().equalsIgnoreCase("Y"))
				setInvalidAddressInd(true);
			else if (detail.getInvalidAddInd() != null && detail.getInvalidAddInd().equalsIgnoreCase("N"))
				setInvalidAddressInd(false);
			if(detail.getDoNotMail()!=null && detail.getDoNotMail().equalsIgnoreCase("Y"))
			    setDoNotMail(true);
			else if(detail.getDoNotMail()!=null && detail.getDoNotMail().equalsIgnoreCase("N"))
				setDoNotMail(false);

			setCompName(detail.getCompName());
			setAddressLine1(detail.getAddressLine1());
			setAddressLine2(detail.getAddressLine2());
			setAddressLine3(detail.getAddressLine3());
			setAddressLine4(detail.getAddressLine4());
			setCityCode(detail.getCityCode());
			setStateCode(detail.getStateCode());
			setCountryCode(detail.getCountryCode());
			
			if (detail.getZipPostalCode().length() > 4) {
				setZipPrefix(detail.getZipPostalCode().substring(0, 5));
				if (detail.getZipPostalCode().length() > 5) {
					setZipSuffix(detail.getZipPostalCode().substring(5, detail.getZipPostalCode().length()));
				} else
					setZipSuffix("");
			} else {
				setZipPrefix(detail.getZipPostalCode());
				setZipSuffix("");
			}
		} else {
			setCompName("");
			setAddressLine1("");
			setAddressLine2("");
			setAddressLine3("");
			setAddressLine4("");
			setCityCode("");
			setStateCode("");
			setCountryCode("");
			setZipSuffix("");
			setZipPrefix("");
			

			
		}
	}

	

	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * Invoke the business service to perform the add or update transaction.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws BusinessObjectException
	 */
	public String processSubmit() throws BusinessObjectException {
		boolean processed = true;
		if (getSelectedPanelIndex().equals(ADDRESS))
			processed = processSubmitMultiAddress();
		if (getSelectedPanelIndex().equals(COMMUNICATION_NUMBER))
			processed = processSubmitCommNum();
		if (getSelectedPanelIndex().equals(MASTER_RECORD_CHANGE))
			processed = processSubmitMasterRecordChange();
		if (getSelectedPanelIndex().equals(ALTERNATE_NAMES))
			processed = processSubmitProdAltNames();
		if (getSelectedPanelIndex().equals(PAYMENT_INFORMATION))
			processed = processSubmitPayInfo();

		if (processed) {
			FacesUtils.setSessionAttribute("selectedPanelIndex", getSelectedPanelIndex());
			FacesUtils.resetManagedBean("ProducerDemographicsBackingBean");
			// Removed session attribute so that new information can be fetched
			// from the database.
			FacesUtils.removeSessionAttribute("pcrxrefModelSessionObj");
			// Clear the old agent personal information from the context, so
			// that the
			// new agent information could be fetched from the database when
			// required.
			((PPlusUserContext) getUserContext()).setCurrentAgentPersonal(null);
			if (operationMasterRecCh.equals("UPDATE")) {
				Producer p = ((PPlusUserContext) getUserContext()).getCurrentProducer();
				p.setNationalProdNo(masterRecordChange.getNationalProdNo());
				p.setFirstName(masterRecordChange.getFirstName());
				p.setLastName(masterRecordChange.getLastName());
				p.setMiddleName(masterRecordChange.getMiddleName());
				p.setSuffix(masterRecordChange.getNameSuffix());
				p.setPrefix(masterRecordChange.getNamePrefix());
				p.setCorporateName(masterRecordChange.getCorporateName());
				p.setPayNameCode(masterRecordChange.getPayNameCode());
				p.setSexCode(masterRecordChange.getSexCode());
				((PPlusSessionData) getSessionData()).initProducer(p);
			}

		}

		return "DEMOGRAPHICS";
	}

	/**
	 * Submit process event for Address
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean processSubmitMultiAddress() throws BusinessObjectException {
		preSubmitHookMultiAddress();
		if (!validateMultiAddress())
			return false;
		populateAgreementAddress();
		addressDetail.setLastChgDate(new Date(System.currentTimeMillis()));
		addressDetail.setLastChgOperator(getUserContext().getUserId().toUpperCase());
		setSelectedPanelIndex(ADDRESS);
		if (addressDetail.getPhysicalRefer().equalsIgnoreCase("N") || getPhysicalRefer().equalsIgnoreCase("N")) {
			List<NiprModel> NiprModelObj1 = getProducerDemographicsService().selectListXmlDataFromNipr(getUserContext(),
					agentPersonal.getNationalProdNo().toUpperCase());
			if(NiprModelObj1.isEmpty()) {
				FacesUtils.addErrorMessage("This Tax ID is not assosiated with NIPR. ");
				return false;
			}
			Set<NiprModel> NiprModelObj = NiprModelObj1.stream().collect(Collectors.toSet());
			for(NiprModel NiprModelObjSet :NiprModelObj) {
			if (NiprModelObjSet != null && ((NiprModelObjSet.getSsn().trim().equalsIgnoreCase(agentPersonal.getTaxNumber())) ||
					(NiprModelObjSet.getSsn().trim().equalsIgnoreCase(agentPersonal.getMasterAgentId())))) {
				addressDetail.setCompName(getCompName());
				addressDetail.setAddressLine1(getAddressLine1());
				addressDetail.setAddressLine2(getAddressLine2());
				addressDetail.setAddressLine3(getAddressLine3());
				addressDetail.setAddressLine4(getAddressLine4());
				addressDetail.setZipPostalCode(getZipPrefix() + getZipSuffix());
				addressDetail.setCountryCode(getCountryCode());
				addressDetail.setStateCode(getStateCode());
				addressDetail.setCityCode(getCityCode());
			} /*
				 * else {
				 * FacesUtils.addErrorMessage("This Tax ID is not assosiated with NIPR. ");
				 * return false; }
				 */
			}
		}
		if (operationAddress.equalsIgnoreCase("UPDATE")) { // update
			return updateMultiAddress();
		} else { // add
			addressDetail.setCompanyCode(cpyCode);
			addressDetail.setAddressId(agentId);
			addressDetail.setRecordType(Long.valueOf("01"));
			addressDetail.setEffectiveDate(new Date(System.currentTimeMillis()));
			return addMultiAddress();
		}
	}

	private boolean checkForEFTPriority() {
		Iterator<AgentPersonalAllocationArea> agentPersonalAllocationAreaIter = agentPersonal
				.getAgentPersonalAllocationArea().iterator();
		while (agentPersonalAllocationAreaIter.hasNext()) {
			AgentPersonalAllocationArea payInformation = agentPersonalAllocationAreaIter.next();
			if (!payInformation.getEftPriorityNumber().equals(10L)) {
				return true;
			}
		}
		return false;
	}

	private boolean processSubmitPayInfo() throws BusinessObjectException {

		if (!isShowConfirmationBoxTrue && !validatePayInfoChange())
			return false;
		try {
			if (!isShowConfirmationBoxTrue) {
				preSubmitHookPayInfoChange();
				if (getPaymentMethod().equalsIgnoreCase("C") && isPaymentMethodEFT && checkForEFTPriority()) {
					isShowConfirmationBoxTrue = true;
					return false;
				} else
					isShowConfirmationBoxTrue = false;

			}
			isShowConfirmationBoxTrue = false;
			ServiceParam param = buildServiceParam();
			agentPersonal.setPayInfoCtr(01L);
			((ProducerPayInformationService) getService("producerPayInformationService")).updateProdPayInfo(param,
					agentPersonal);
			setSelectedPanelIndex(PAYMENT_INFORMATION);
			setFieldChangeInd(false);
			setEftOperation("");
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage("Error ocurred while processing: " + e.getMessage());
			return false;
		}
		return true;
	}

	private void populateAgreementAddress() throws BusinessObjectException {
		if (!producerProfile.equals("")) {
			if (operationAddress.equalsIgnoreCase("UPDATE")) {
				removeAgreementAddressPointer();
			}
			AgentCommissionReferentialAddressData new_referentialAddressData = getAgentCommission()
					.createAgentCommissionReferentialAddressData();
			new_referentialAddressData.setReferRecordType(Long.valueOf(referRecordType));
			new_referentialAddressData
			.setReferAddressId(DAOUtils.getJustifiedString(referAddressId.trim().toUpperCase(), 10));
			new_referentialAddressData.setReferAddressType(Long.valueOf(referAddressType));
			new_referentialAddressData.setAddressType(Long.valueOf(getAddressType()));
			new_referentialAddressData.setReferCompCode(cpyCode.trim().toUpperCase());
			getAgentCommission().getAgentCommissionReferentialAddressData().add(new_referentialAddressData);
			getAgentCommission().getAgentCommissionAgentCommissionData().setEffectiveDate(getEffectiveDate());
			getAgentCommission().getAgentCommissionAgentCommissionData().setAddressPointerInd("Y");
			if (replaceAgreementInd) {
				agentCommission.setReplaceInd("Y");
			} else {
				agentCommission.setReplaceInd("N");
			}
			if (agentCommission.getAgentCommissionAgentCommissionData().getTerminationDate() == null)
				try {
					agentCommission.setNewTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				} catch (ParseException e) {
					e.printStackTrace();
				}
		}

	}

	/**
	 * Submit process event for CommNum
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean processSubmitCommNum() {
		if (getOperationCommNum().equalsIgnoreCase("ADD") || getOperationCommNum().equalsIgnoreCase("UPDATE")) {
			if (validateCommNum())
				return false;
		}
		try {
			ServiceParam param = buildServiceParam();

			if (!getAgentPersonalClientCentricDataSelectedRows().equalsIgnoreCase(""))
				agentPersonal.getAgentPersonalClientCentricData()
				.remove(getAgentPersonalClientCentricDataSelectedObject());

			if (getOperationCommNum().equalsIgnoreCase("ADD") || getOperationCommNum().equalsIgnoreCase("UPDATE")) {
				agentPersonal.getAgentPersonalClientCentricData().add(agentPersonalClientCentricData);
			}
			((CommNumberService) getService("commNumberService")).update(param, agentPersonal);
			setSelectedPanelIndex(COMMUNICATION_NUMBER);
			setOperationCommNum("INQUIRY");
			setFieldChangeInd(false);
			// setSuccessful(true);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));

		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage("Error ocurred while processing: " + e.getMessage());
			return false;
		}

		return true;
	}

	/**
	 * To submit Producer Alternate Names Record
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean processSubmitProdAltNames() throws BusinessObjectException {
		if (getOperationProdAltNames().equalsIgnoreCase("ADD")
				|| getOperationProdAltNames().equalsIgnoreCase("UPDATE")) {
			if (!validateProdAltNames())
				return false;
		}
		try {
			ServiceParam param = buildServiceParam();

			if (getOperationProdAltNames().equalsIgnoreCase("DELETE")) {

				((ProducerAlternateNameService) getService("producerAlternateNameService")).deleteProdAltNames(param,
						producerAlternateNamesNameRecords);

				if (!getProducerAlternateNamesNameRecordsSelectedRows().equalsIgnoreCase(""))
					producerAlternateNames.getProducerAlternateNamesNameRecords()
					.remove(getProducerAlternateNamesNameRecordsSelectedObject());

			}
			producerAlternateNamesNameRecords.setIndvCorpAgcyInd(indvCordInd);
			producerAlternateNamesNameRecords.setLastChgDate(new Date(System.currentTimeMillis()));
			producerAlternateNamesNameRecords.setLastChgOperator(getUserContext().getUserId().toUpperCase());

			if (getOperationProdAltNames().equalsIgnoreCase("UPDATE")) {
				((ProducerAlternateNameService) getService("producerAlternateNameService")).updateProdAltNames(param,
						producerAlternateNamesNameRecords);
				inquireForAlternateNames();
			} else if (getOperationProdAltNames().equalsIgnoreCase("ADD")) {
				producerAlternateNamesNameRecords.setCompanyCode(cpyCode);
				producerAlternateNamesNameRecords.setRecordId(DAOUtils.getJustifiedString(agentId, 10));
				producerAlternateNamesNameRecords.setRecordType(1L);
				((ProducerAlternateNameService) getService("producerAlternateNameService")).addProdAltNames(param,
						producerAlternateNamesNameRecords);
				inquireForAlternateNames();
			}

			setSelectedPanelIndex(ALTERNATE_NAMES);
			setOperationProdAltNames("INQUIRY");

			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));

		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage("Error ocurred while processing: " + e.getMessage());
			return false;
		}

		return true;
	}

	/**
	 * Submit process event for MasterRecordChange
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean processSubmitMasterRecordChange() {

		try {
			if (validateMasterRecordChange())
				return false;
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
		}
		try {
			preSubmitHookMasterRecordChange();
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
		}
		setSelectedPanelIndex(MASTER_RECORD_CHANGE);

		return updateMasterRecordChange();
	}

	/**
	 * Delete button click event
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	public String processDelete() throws BusinessObjectException {
		boolean processed = true;
		if (getSelectedPanelIndex().equals(ADDRESS))
			processed = processDeleteMultiAddress();
		if (getSelectedPanelIndex().equals(COMMUNICATION_NUMBER))
			processed = processDeleteCommNum();
		if (getSelectedPanelIndex().equals(MASTER_RECORD_CHANGE)
				|| getSelectedPanelIndex().equals(PAYMENT_INFORMATION)) {
			FacesUtils.addErrorMessage("Nothing to delete");
			processed = false;
		}
		if (getSelectedPanelIndex().equals(ALTERNATE_NAMES))
			processed = processDeleteProdAltNames();
		if (processed) {
			FacesUtils.setSessionAttribute("selectedPanelIndex", getSelectedPanelIndex());
			FacesUtils.resetManagedBean("ProducerDemographicsBackingBean");
			// Clear the old agent personal information from the context, so
			// that the
			// new agent information could be fetched from the database when
			// required.
			((PPlusUserContext) getUserContext()).setCurrentAgentPersonal(null);
		}

		return "DEMOGRAPHICS";
	}

	/**
	 * Delete process event for Producer Alternate Name
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean processDeleteProdAltNames() throws BusinessObjectException {
		setOperationProdAltNames("DELETE");
		return processSubmitProdAltNames();
	}

	/**
	 * Delete process event for address
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean processDeleteMultiAddress() throws BusinessObjectException {
		if (operationAddress.equalsIgnoreCase("UPDATE")) {
			if (getAddressMainAgentAddressSelectedObject().getAddressType() == Long.parseLong("01")) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("prim_add_delete_error"));
				return false;
			}
			if (!getAddressMainAgentAddressSelectedObject().getAgentProfile().equals("")) {
				if (!replaceAgreementInd && getEffectiveDate()
						.compareTo(agentCommission.getAgentCommissionAgentCommissionData().getEffectiveDate()) <= 0) {
					FacesUtils.addErrorMessage("effectiveDate", errorUtil.getMessage("invalid_eff_dte1"));
					return false;
				}
				removeAgreementAddressPointer();
				if (replaceAgreementInd) {
					agentCommission.setReplaceInd("Y");
				} else {
					agentCommission.setReplaceInd("N");
				}
			}
			setOperationAddress("DELETE");
			return deleteMultiAddress();
		}
		return false;
	}

	/**
	 * Delete process event for CommNum
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean processDeleteCommNum() {
		setOperationCommNum("DELETE");
		return processSubmitCommNum();
	}

	/**
	 * validations before the final submission
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean validateProdAltNames() throws BusinessObjectException {
		boolean isDataCorrect = true;
		if (producerAlternateNamesNameRecords.getAprNameType() != null
				&& producerAlternateNamesNameRecords.getAprNameType() == 0) {
			FacesUtils.addErrorMessage("producerAlternateNamesNameRecordsAprNameType",
					errorUtil.getMessage("aprNameType_empty_error"));
			isDataCorrect = false;
		}
		if (indvCordInd != null && indvCordInd.equals("I")) {
			producerAlternateNamesNameRecords.setCorporateName("");
			if (producerAlternateNamesNameRecords.getLastName() == null
					|| producerAlternateNamesNameRecords.getLastName().trim().equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage("producerAlternateNamesNameRecordsLastName",
						errorUtil.getMessage("no_last_name"));
				isDataCorrect = false;
			}
		} else if (indvCordInd != null && indvCordInd.equals("C")) {
			producerAlternateNamesNameRecords.setPrefix("");
			producerAlternateNamesNameRecords.setFirstName("");
			producerAlternateNamesNameRecords.setMiddleName("");
			producerAlternateNamesNameRecords.setLastName("");
			producerAlternateNamesNameRecords.setSuffix("");
			if (producerAlternateNamesNameRecords.getCorporateName() == null
					|| producerAlternateNamesNameRecords.getCorporateName().trim().equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage("producerAlternateNamesNameRecordsCorporateName",
						errorUtil.getMessage("no_corp_name"));
				isDataCorrect = false;
			}
		}

		return isDataCorrect;
	}

	/**
	 * validations before the final submission
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean validateMultiAddress() throws BusinessObjectException {
		boolean isDataCorrect = true;
		if (getAddressType().trim().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage("addressType", errorUtil.getMessage("addressType_empty_error"));
			isDataCorrect = false;
		} else if (getOperationAddress().equalsIgnoreCase("ADD")) {
			addressDetail.setAddressTypeR(getAddressType());
			for (int i = 0; i < getAddressMainAgentAddressTableModel().size(); i++) {
				AddressMainAgentAddress addrMainTable = (AddressMainAgentAddress) getAddressMainAgentAddressTableModel()
						.get(i);
				if (addressDetail.getAddressType().compareTo(addrMainTable.getAddressType()) == 0) {
					FacesUtils.addErrorMessage("addressType", errorUtil.getMessage("addressExists_error"));
					isDataCorrect = false;
					break;
				}
			}
		}

		if (getPhysicalRefer().equalsIgnoreCase("P")) {
			if (addressDetail.getAddressLine1() == null
					|| addressDetail.getAddressLine1().trim().equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage("addressLine1", errorUtil.getMessage("address1stLine_empty_error"));
				isDataCorrect = false;
			}

			// city
			if (addressDetail.getCityCode() == null || addressDetail.getCityCode().trim().equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage("cityCode", errorUtil.getMessage("city_empty_error"));
				isDataCorrect = false;
			}

			// zip code
			if ((addressDetail.getCountryCode().trim().equalsIgnoreCase("US"))
					&& (!getZipPrefix().matches("[0-9]+") || getZipPrefix().trim().length() < 5)) {
				FacesUtils.addErrorMessage("zipPrefix", errorUtil.getMessage("invalidZip_error"));
				isDataCorrect = false;
			} else if ((addressDetail.getCountryCode().trim().equalsIgnoreCase("US"))
					&& (getZipPrefix() == null || getZipPrefix().trim().equalsIgnoreCase(""))) {
				FacesUtils.addErrorMessage("zipPrefix", errorUtil.getMessage("invalidZip_error"));
				isDataCorrect = false;
			} else if (getZipSuffix() != null && !getZipSuffix().trim().equalsIgnoreCase(""))
				addressDetail.setZipPostalCode(getZipPrefix() + getZipSuffix());

			// state
			if (addressDetail.getCountryCode().trim().equalsIgnoreCase("US")
					&& addressDetail.getStateCode().trim().equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage("stateCode", errorUtil.getMessage("state_empty_error"));
				isDataCorrect = false;
			}
			// country
			if (addressDetail.getCountryCode().trim().equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage("countryCode", errorUtil.getMessage("country_empty_error"));
				isDataCorrect = false;
			}
		} else {
			if(!getPhysicalRefer().equalsIgnoreCase("N")){
			if (getReferRecordType() == null || getReferRecordType().trim().equalsIgnoreCase("")
					|| getReferRecordType().trim().equalsIgnoreCase("00")) {
				FacesUtils.addErrorMessage("referRecordType", errorUtil.getMessage("referRecordType_empty_error"));
				isDataCorrect = false;
			}
			if (getReferAddressType() == null || getReferAddressType().trim().equalsIgnoreCase("")
					|| getReferAddressType().trim().equalsIgnoreCase("00")) {
				FacesUtils.addErrorMessage("referAddressType", errorUtil.getMessage("referAddressType_empty_error"));
				isDataCorrect = false;
			}
			if (getReferAddressId() == null || getReferAddressId().trim().equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage("referAddressId", errorUtil.getMessage("add_id_empty_error"));
				isDataCorrect = false;
			}
			}
			if (!getProducerProfile().equals("") && getEffectiveDate() == null) {
				FacesUtils.addErrorMessage("effectiveDate", errorUtil.getMessage("invalid_eff_dte"));
				isDataCorrect = false;

			}
			if (!getProducerProfile().equals("") && !replaceAgreementInd && getEffectiveDate() != null
					&& getEffectiveDate().compareTo(
							agentCommission.getAgentCommissionAgentCommissionData().getEffectiveDate()) <= 0) {
				FacesUtils.addErrorMessage("effectiveDate", errorUtil.getMessage("invalid_eff_dte1"));
				isDataCorrect = false;
			}
		}

		if (isDataCorrect && getPhysicalRefer().equalsIgnoreCase("R")) {
			addressDetail.setReferAddressId(DAOUtils.getJustifiedString(getReferAddressId().trim().toUpperCase(), 10));
			addressDetail.setReferRecordTypeR(getReferRecordType());
			addressDetail.setReferAddressType(Long.valueOf(getReferAddressType()));
		}
		return isDataCorrect;
	}

	/**
	 * validations before the final submission
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean validateCommNum() {
		String rowIndex = getAgentPersonalClientCentricDataSelectedRows();
		List<?> clientCentricRecords = getAgentPersonalClientCentricDataTableModel();

		if (agentPersonalClientCentricData.getCommunicationNum() == null
				|| agentPersonalClientCentricData.getCommunicationNum().trim().length() == 0) {
			FacesUtils.addErrorMessage("agentPersonalClientCentricDataCommunicationNum",
					errorUtil.getMessage("no_comm_num"));
		}

		if (agentPersonalClientCentricData.getCommunicationType() == null
				|| agentPersonalClientCentricData.getCommunicationType().trim().length() == 0) {
			FacesUtils.addErrorMessage("agentPersonalClientCentricDataCommunicationType",
					errorUtil.getMessage("no_comm_type"));
		}

		if (clientCentricRecords.size() > 49) {
			FacesUtils.addErrorMessage("Maximum number of entries entered");
			operationCommNum = "MAX_REC";
		}

		for (int i = 0; i < clientCentricRecords.size(); i++) {
			AgentPersonalClientCentricData clientCentricData = (AgentPersonalClientCentricData) clientCentricRecords
					.get(i);
			// First check if clearing house number already exist
			if (clientCentricData.getCommunicationType()
					.equalsIgnoreCase(agentPersonalClientCentricData.getCommunicationType())) {
				// If no row is selected
				if (rowIndex == null || rowIndex.trim().length() == 0) {
					FacesUtils.addErrorMessage("agentPersonalClientCentricDataCommunicationType",
							errorUtil.getMessage("comm_type_exists"));
				}
			}
		}

		return FacesUtils.hasErrorMessages();
	}

	/**
	 * validations before the final submission
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean validateMasterRecordChange() throws BusinessException {

		// payNameCodeErr = "N";
		boolean check = false;
		if (masterRecordChange.getSexCode().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("masterRecordChangeSexCode", errorUtil.getMessage("no_gender"));
		else if (masterRecordChange.getSexCode().equalsIgnoreCase("E")) {
			if (masterRecordChange.getPayNameCode().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("masterRecordChangePayNameCode",
						errorUtil.getMessage("no_mpr_pay_name_code"));
			else if (!masterRecordChange.getPayNameCode().equalsIgnoreCase("C"))
				check = true;
			else if (masterRecordChange.getCorporateName().trim().length() == 0)
				FacesUtils.addErrorMessage("masterRecordChangeCorporateName", errorUtil.getMessage("no_corp_name"));
		} else {
			if (masterRecordChange.getPayNameCode().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("masterRecordChangePayNameCode",
						errorUtil.getMessage("no_mpr_pay_name_code"));
			else if (masterRecordChange.getPayNameCode().equalsIgnoreCase("C"))
				check = true;
			else if (masterRecordChange.getPayNameCode().equalsIgnoreCase("N")) {
				if (masterRecordChange.getCorporateName() == null
						|| masterRecordChange.getCorporateName().trim().length() == 0)
					FacesUtils.addErrorMessage("masterRecordChangeCorporateName", errorUtil.getMessage("no_corp_name"));
			} else {
				if (masterRecordChange.getLastName() == null || masterRecordChange.getLastName().trim().length() == 0)
					FacesUtils.addErrorMessage("masterRecordChangeLastName", errorUtil.getMessage("no_last_name"));
			}
		}

		if (check == true)
			FacesUtils.addErrorMessage("masterRecordChangePayNameCode", errorUtil.getMessage("combination_mismatch"));

		if ((masterRecordChange.getSexCode().equals("F") || masterRecordChange.getSexCode().equals("M"))
				&& masterRecordChange.getTaxNumber().equals("")) {
			masterRecordChange.setTaxNumber(masterRecordChange.getMasterAgentId());
			masterRecordChange.setCorptaxnum("");
		}
		if (masterRecordChange.getSexCode().equals("E") && masterRecordChange.getCorptaxnum().equals("")) {
			masterRecordChange.setCorptaxnum(masterRecordChange.getMasterAgentId());
			masterRecordChange.setTaxNumber("");
		}
		if ((masterRecordChange.getSexCode().equals("F") || masterRecordChange.getSexCode().equals("M"))
				&& masterRecordChange.getMasterAgentId().equals(""))
			FacesUtils.addErrorMessage("masterRecordChangeTaxNumber", errorUtil.getMessage("invalid_ssn"));

		if (masterRecordChange.getSexCode().equals("E") && masterRecordChange.getCorptaxnum().equals(""))
			FacesUtils.addErrorMessage("masterRecordChangeCorptaxnum", errorUtil.getMessage("invalid_tax_id"));

		if (masterRecordChange.getBirthDate() != null) {
			if (masterRecordChange.getBirthDate().after(new Date()))
				FacesUtils.addErrorMessage("masterRecordChangeBirthDate", errorUtil.getMessage("invalid_dob"));
		}

		return FacesUtils.hasErrorMessages();
	}

	@SuppressWarnings("null")
	private boolean validatePayInfoChange() throws BusinessObjectException {
		if (agentPersonal.getAgentPersonalPayInformation().size() > 0) {
			agentPersonal.getAgentPersonalPayInformation().get(0).setPaymentMethod(getPaymentMethod());
			agentPersonal.getAgentPersonalPayInformation().get(0).setStatementMethod(getStatementMethod());
			agentPersonal.getAgentPersonalPayInformation().get(0).setFrequencyCode(getFrequencyCode());
		}
		// agentPersonal.getAgentPersonalAllocationArea().get(0).setAccountNum(getAccountNumberOrg());

		if (agentPersonal.getAgentPersonalPayInformation().get(0).getPaymentMethod().trim().length() == 0) {
			FacesUtils.addErrorMessage("paymentMethod", errorUtil.getMessage("invalid_pay_meth"));
		}
		if (agentPersonal.getAgentPersonalPayInformation().get(0).getFrequencyCode().trim().length() == 0) {
			FacesUtils.addErrorMessage("frequencyCode", errorUtil.getMessage("invalid_freq_cde"));
		}
		if (agentPersonal.getAgentPersonalPayInformation().get(0).getStatementMethod().trim().length() == 0) {
			FacesUtils.addErrorMessage("statementMethod", errorUtil.getMessage("invalid_statment_meth"));
		}

		boolean isEftInd = false;
		boolean isAccountEntered = false;
		boolean isRoutingEntered = false;

		if (!getEftIndOrg().trim().equals("")) {
			isEftInd = true;
		}

		if (!getAccountNumberOrg().trim().equals("")) {
			isAccountEntered = true;
		}

		String routeNo = getTransitRoutingNumber();
		if (routeNo != null && !routeNo.trim().equals("")) {
			if (routeNo.length() != 9)
				FacesUtils.addErrorMessage("agentPersonalTransitRoutingNumber",
						errorUtil.getMessage("invalid_routing_numbers"));
			else if (!routeNo.matches("[0-9]+"))
				FacesUtils.addErrorMessage("agentPersonalTransitRoutingNumber",
						errorUtil.getMessage("invalid_routing_num"));
			else
				isRoutingEntered = true;
		}

		boolean isEftPayment = false;
		AgentPersonalPayInformation info;

		Iterator<AgentPersonalPayInformation> i = agentPersonal.getAgentPersonalPayInformation().iterator();
		while (i.hasNext()) {
			info = i.next();
			if (info.getPaymentMethod() != null)
				if (info.getPaymentMethod().equalsIgnoreCase("E")) {
					isEftPayment = true;
					break;
				}
		}
		if (isEftPayment) {
			if (!(isEftInd)) {
				FacesUtils.addErrorMessage("agentPersonalEftInd", errorUtil.getMessage("no_eftInd"));
			}
			if (!(isAccountEntered && isRoutingEntered)) {
				FacesUtils.addErrorMessage("agentPersonalTransitRoutingNumber", errorUtil.getMessage("C112"));
			}
			if (getEftstatus() == null || getEftstatus().trim().equals(""))
				FacesUtils.addErrorMessage(errorUtil.getMessage("eft_status_missing"));

		}
		if (isEftInd) {
			if (!(isEftPayment)) {
				FacesUtils.addErrorMessage("paymentMethod", errorUtil.getMessage("no_eftPayment"));
			}
		}
		if (isAccountEntered || isRoutingEntered) {
			if (!(isEftPayment)) {
				FacesUtils.addErrorMessage("paymentMethod", errorUtil.getMessage("C016"));
			}
		}

		if (agentPersonal.getMprPodEligibility().equalsIgnoreCase("Y")
				&& agentPersonal.getPodExclusion().equalsIgnoreCase("N")
				&& !agentPersonal.getAgentPersonalPayInformation().get(0).getPaymentMethod().equalsIgnoreCase("E")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_payment_method"));
		}
		
		if (getPaymentMethod().equalsIgnoreCase("D")) {
			AgtecmModel agtecmModel = (AgtecmModel) getBean("agtecmModel");
			buildAgtecmInput(agtecmModel);
			try {
				List<AgtecmModel> modelList = ((ProducerPayInformationService) getService(
						"producerPayInformationService")).checkAgtecm(getUserContext(), agtecmModel);
				if (modelList.size() == 0) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("valid_trading_part"));
				} else {
					if (!modelList.get(0).getStartDate().before(new Date()))
						FacesUtils.addErrorMessage(errorUtil.getMessage("valid_trading_part_date"));
					
					if (!modelList.get(0).getEndDate().after(new Date()))
						FacesUtils.addErrorMessage(errorUtil.getMessage("valid_trading_part_date"));
				}
			} catch (DataAccessException e) {
				if (e.getCause() instanceof SQLException) {
					String sqlState = ((SQLException) e.getCause()).getSQLState();
					FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				} else {
					e.printStackTrace();
					FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
				}
			} catch (BusinessException e) {
				FacesUtils.addErrorMessage(e.getMessage());
			}
			
			AcrPayModel model = (AcrPayModel) getBean("acrPayModel");
			model.setCompanyCode(cpyCode);
			model.setAgentId(DAOUtils.getJustifiedString(agentId,10));
			List<AcrPayModel> acrPayList;
			try {
				acrPayList = ((ProducerPayInformationService) getService(
						"producerPayInformationService")).inquireACRPAY(model, getUserContext());

				if (acrPayList.size() > 0) {
					for (int j = 0; j < acrPayList.size(); j++) {
						if (acrPayList.get(j).getPaymentMethod().equalsIgnoreCase("D")) {
							FacesUtils.addErrorMessage("agentCommissionPayment",
									errorUtil.getMessage("payment_method_dtcc"));
							break;
						}
					}
				}
			} catch (DataAccessException e) {
				if (e.getCause() instanceof SQLException) {
					String sqlState = ((SQLException) e.getCause()).getSQLState();
					FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				} else {
					e.printStackTrace();
					FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
				}
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
			}

		}

		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
	}

	void buildAgtecmInput(AgtecmModel agtecmModel){
		agtecmModel.setAgentId(DAOUtils.getJustifiedString(agentPersonal.getAgentId().trim(),10));
		agtecmModel.setCompanyCode(agentPersonal.getCompanyCode());
		agtecmModel.setClearingHouseName("NSCC");
	}
	
	private void preSubmitHookPayInfoChange() throws BusinessObjectException {

		AgentPersonalAllocationArea defaultPayInformation = null;
		Iterator<AgentPersonalAllocationArea> agentPersonalAllocationAreaIter = agentPersonal
				.getAgentPersonalAllocationArea().iterator();
		boolean defaultExist = false;
		while (agentPersonalAllocationAreaIter.hasNext()) {
			AgentPersonalAllocationArea payInformation = agentPersonalAllocationAreaIter.next();
			if (payInformation.getEftPriorityNumber().equals(10L)) {
				if (getPaymentMethod().equalsIgnoreCase("C") || getPaymentMethod().equalsIgnoreCase("D")) {
					agentPersonalAllocationAreaIter.remove();
				} else {
					defaultPayInformation = payInformation;
					defaultExist = true;
				}
				break;
			}
		}
		if (getPaymentMethod().equalsIgnoreCase("E")) {

			if (!defaultExist) {
				defaultPayInformation = (AgentPersonalAllocationArea) getBean("agentPersonalAllocationArea");
				defaultPayInformation.init(getUserContext());
				defaultPayInformation.setEftPriorityNumber(10L);
				defaultPayInformation.setAllocationType("D");
				defaultPayInformation.setAllocationAmount(0.00);
				agentPersonal.getAgentPersonalAllocationArea().add(defaultPayInformation);
			}

			defaultPayInformation.setEftAccountType(getEftIndOrg());
			if (getTransitRoutingNumber() != null && !getTransitRoutingNumber().trim().equals("")) {
				defaultPayInformation.setTransRouteNum(getTransitRoutingNumber());
			} else {
				defaultPayInformation.setTransRouteNum("0");
			}
			defaultPayInformation.setAccountNum(getAccountNumberOrg());
			defaultPayInformation.setEftStatus(getEftstatus());
		}

	}

	private void preSubmitHookMasterRecordChange() throws BusinessException {
		masterRecordChange.setCompanyCode(getUserContext().getCompanyCode());
		if (!masterRecordChange.getNationalProdNo().equals("")) {
			Long nationalProducerNumber = new Long(masterRecordChange.getNationalProdNo());
			if (nationalProducerNumber.equals(new Long(0)))
				masterRecordChange.setNationalProdNo("");
		}
		if (getMprPodEligibility()) {
			masterRecordChange.setMprPodEligibility("Y");
		} else {
			masterRecordChange.setMprPodEligibility("N");
		}

		masterRecordChange.setLastChgOperator(getUserContext().getUserId().toUpperCase());
		masterRecordChange.setLastChangeDate(new Date());
	}

	private void preSubmitHookMultiAddress() throws BusinessObjectException {
		addressDetail.setAddressTypeR(getAddressType());
		addressDetail.setPhysicalRefer(getPhysicalRefer());
		

		if (getPhysicalRefer().equalsIgnoreCase("P")) {
			addressDetail.setCompName(getCompName());
			addressDetail.setAddressLine1(getAddressLine1());
			addressDetail.setAddressLine2(getAddressLine2());
			addressDetail.setAddressLine3(getAddressLine3());
			addressDetail.setAddressLine4(getAddressLine4());
			addressDetail.setCityCode(getCityCode());
			addressDetail.setStateCode(getStateCode());
			addressDetail.setCountryCode(getCountryCode());
			addressDetail.setZipPostalCode(getZipPrefix() + ((getZipSuffix() != null) ? getZipSuffix() : ""));
			addressDetail.setReferAddressId("");
			addressDetail.setReferAddressType(0L);
			addressDetail.setReferRecordTypeR("");
			addressDetail.setReferRecordType(0L);
			if (getInvalidAddressInd())
				addressDetail.setInvalidAddInd("Y");
			else
				addressDetail.setInvalidAddInd("N");
			if(getDoNotMail())
				addressDetail.setDoNotMail("Y");
			else
				addressDetail.setDoNotMail("N");
		} else {
			addressDetail.setCompName("");
			addressDetail.setAddressLine1("");
			addressDetail.setAddressLine2("");
			addressDetail.setAddressLine3("");
			addressDetail.setAddressLine4("");
			addressDetail.setCityCode("");
			addressDetail.setStateCode("");
			addressDetail.setCountryCode("");
			addressDetail.setZipPostalCode("");
			addressDetail.setInvalidAddInd("");
			addressDetail.setDoNotMail("");

		}
	}

	private void removeAgreementAddressPointer() throws BusinessObjectException {
		List<AgentCommissionReferentialAddressData> referentialAddressList = agentCommission
				.getAgentCommissionReferentialAddressData();
		for (AgentCommissionReferentialAddressData selectedRefAddress : referentialAddressList) {
			if (getAddressMainAgentAddressSelectedObject().getAddressType().equals(selectedRefAddress.getAddressType())
					&& getAddressMainAgentAddressSelectedObject().getReferAddressId()
					.equals(selectedRefAddress.getReferAddressId())
					&& getAddressMainAgentAddressSelectedObject().getReferAddressType()
					.equals(selectedRefAddress.getReferAddressType())
					&& getAddressMainAgentAddressSelectedObject().getReferRecordType()
					.equals(selectedRefAddress.getReferRecordType())
					&& getAddressMainAgentAddressSelectedObject().getAgentProfile()
					.equals(getAgentCommission().getAgentProfile())) {
				agentCommission.removeAgentCommissionReferentialAddressData(selectedRefAddress);
				break;
			}
		}
	}

	/**
	 * Invoke the business service to perform the update.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	private boolean updateMasterRecordChange() {
		// delegate to business service for update processing
		try {

			if (getMasterRecordChange().getSexCode().equalsIgnoreCase("E")) { // gender
				// =
				// corporation
				getMasterRecordChange().setCorptaxnum(taxNumber);
				getMasterRecordChange().setTaxNumber("");
				getMasterRecordChange().setCorpTaxSuf(getMasterRecordChange().getTaxSuffix());
				getMasterRecordChange().setTaxSuffix("");
				if (getMasterRecordChange().getPayNameCode().equalsIgnoreCase("C")) {// if
					// payNameCode
					// is
					// Corporation
					getMasterRecordChange().setFirstName("");
					getMasterRecordChange().setMiddleName("");
					getMasterRecordChange().setLastName("");
				} else {// if paynameCode is individual or non corporate
					getMasterRecordChange().setFirstName("");
					getMasterRecordChange().setMiddleName("");
					getMasterRecordChange().setLastName("");
					getMasterRecordChange().setCorporateName("");
				}
			} else { // gender= male or female
				getMasterRecordChange().setTaxNumber(taxNumber);
				getMasterRecordChange().setCorptaxnum("");
				if (getMasterRecordChange().getPayNameCode().equalsIgnoreCase("I")) { // if
					// payname
					// code
					// is
					// individual
					getMasterRecordChange().setCorporateName("");
				} else if (getMasterRecordChange().getPayNameCode().equalsIgnoreCase("N")) {// if
					// payname
					// code
					// is
					// noncorporate
					getMasterRecordChange().setFirstName("");
					getMasterRecordChange().setMiddleName("");
					getMasterRecordChange().setLastName("");
				} else if (getMasterRecordChange().getPayNameCode().equalsIgnoreCase("C")) {// if
					// paynamecode
					// is
					// corporate
					getMasterRecordChange().setFirstName("");
					getMasterRecordChange().setMiddleName("");
					getMasterRecordChange().setLastName("");
					getMasterRecordChange().setCorporateName("");
				}
			}
			ServiceParam param = buildServiceParam();

			((MasterRecordChangeService) getService("masterRecordChangeService")).update(param, masterRecordChange);

			// transaction processed successfully
			// setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			if (e.getMessage().contains("ERROR NOT DEFINED IN BIZ RULES"))
				FacesUtils.addErrorMessage(errorUtil.getMessage("C224"));
			else
				FacesUtils.addErrorMessages(e);
			saveMessages();
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return false;
		}

		return true;
	}

	/**
	 * Invoke the business service to perform the add.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'ERROR' on error,
	 *         and 'SUCCESS' on success.
	 */
	private boolean addMultiAddress() {
		// delegate to business service for add processing
		try {
			ServiceParam param = buildServiceParam();
			if (!producerProfile.equals("")) {
				((ProducerDemographicsService) getBean("producerDemographicsService")).updateAgreement(param,
						agentCommission);
			} else
				((ProducerDemographicsService) getBean("producerDemographicsService")).add(param, addressDetail);
			// transaction processed successfully
			// setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return false;
		}
		return true;
	}

	/**
	 * Invoke the business service to perform the update.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'ERROR' on error,
	 *         and 'SUCCESS' on success.
	 */
	private boolean updateMultiAddress() {
		// delegate to business service for update processing
		try {
			ServiceParam param = buildServiceParam();
			if (!producerProfile.equals("")) {
				((ProducerDemographicsService) getBean("producerDemographicsService")).updateAgreement(param,
						agentCommission);
			} else
				((ProducerDemographicsService) getBean("producerDemographicsService")).update(param, addressDetail);
			// transaction processed successfully
			// setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return false;
		}
		return true;
	}

	/**
	 * Invoke the business service to perform the delete.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'ERROR' on error,
	 *         and 'SUCCESS' on success.
	 */
	private boolean deleteMultiAddress() {
		// delegate to business service for delete processing
		try {
			ServiceParam param = buildServiceParam();
			if (!producerProfile.equals(""))
				((ProducerDemographicsService) getBean("producerDemographicsService")).updateAgreement(param,
						agentCommission);
			else
				((ProducerDemographicsService) getBean("producerDemographicsService")).delete(param, addressDetail);
			// transaction processed successfully
			// setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return false;
		}
		return true;
	}

	private boolean isSubmitRenderedMasterRecordChange() {
		return true;
	}

	/**
	 * Reset the page to its initial state
	 * 
	 * @throws BusinessObjectException
	 */
	public String processCancel() throws BusinessObjectException {
		resetAddressDetailFields();
		setOperationAddress("INQUIRY");
		setFieldChangeInd(false);
		return "DEMOGRAPHICS";
	}

	/**
	 * Returns the AgentCommission business object.
	 * 
	 * @return the AgentCommission business object.
	 * @see #setAgentCommission
	 */
	public AgentCommission getAgentCommission() {
		return agentCommission;
	}

	/**
	 * Sets the AgentCommission business object.
	 * 
	 * @param agentCommission
	 *            the new value for the AgentCommission business object.
	 * @see #getAgentCommission
	 */
	public void setAgentCommission(AgentCommission agentCommission) {
		this.agentCommission = agentCommission;
	}

	public void filterAgreements(ValueChangeEvent event) throws BusinessObjectException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		agentCommission = (AgentCommission) getBean("agentCommission");
		agentCommission.init(getUserContext());
		setAcrHindexModelSelectedRows("");
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, "DEMOGRAPHICS");
		FacesContext.getCurrentInstance().renderResponse();

	}

	/**
	 * 
	 * @param event
	 * @throws BusinessObjectException
	 */
	public void onProducerProfileChange(ValueChangeEvent event) throws BusinessObjectException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		String newProducerProfile = event.getNewValue().toString().trim();
		if (!newProducerProfile.equals("")) {
			fetchAgentCommission(null, newProducerProfile);
			if (agentCommission != null) {
				effectiveDate = agentCommission.getAgentCommissionAgentCommissionData().getEffectiveDate();
				this.replaceAgreementInd = agentCommission.getReplaceInd().equals("Y") ? true : false;
			} else {
				effectiveDate = null;
			}
		}
	}

	@Override
	public String generateExcelFileToExportAgentPersonalClientCentricDataData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Distribution Data");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Communication Data.xlsx");
			workbook.write(os);
			os.flush();
			os.close();
			FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "success";
	}

	/**
	 * Add columns in the excel sheet.
	 * 
	 * @param sheet
	 * @param rowNum
	 *            row number in which columns need to be added.
	 */
	private void addColumnsInExcelSheet(Sheet sheet, int rowNum) {
		List<String> columnNames = new ArrayList<String>();
		columnNames.add("Communication Type");
		columnNames.add("Communication Number");

		Cell cell = null;
		Row row = sheet.createRow(rowNum++);
		for (int i = 0; i < columnNames.size(); i++) {
			cell = row.createCell(i);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(columnNames.get(i));
		}
	}

	/**
	 * Add rows in the excel sheet.
	 * 
	 * @param sheet
	 * @param rowNum
	 *            Starting index of row from which all rows need to be added.
	 */
	private void addRowsInExcelSheet(Sheet sheet, int rowNum) {

		List<AgentPersonalClientCentricData> commList = agentPersonal.getAgentPersonalClientCentricData();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < commList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			String commType = commList.get(i).getCommunicationType();
			cell.setCellValue(
					SelectHelper.getDisplayValue(getUserContext(), "CommunicationType", commType).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgentPersonalClientCentricData) commList.get(i)).getCommunicationNum());
		}
	}

	public String showAdditionalEFTAllocations() throws BusinessObjectException {

		setIsAdditionalEFTAllocationDialogVisible(true);
		clearDetailFields();
		setAgentPersonalAllocationAreaSelectedRows("");
		updateEFTAllocationList = false;
		if (getEftOperation() != null && getEftOperation().trim().equals("")) {
			originalEFTAllocationList = getAgentPersonalAllocationAreaTableModel();
		}
		setFieldChangeInd(false);

		if (agentPersonal.getAgentPersonalAllocationArea().size() > 0) {
			Iterator<AgentPersonalAllocationArea> agentPersonalAllocationAreaIter = agentPersonal
					.getAgentPersonalAllocationArea().iterator();
			while (agentPersonalAllocationAreaIter.hasNext()) {
				AgentPersonalAllocationArea agentPersonalAllocationArea = agentPersonalAllocationAreaIter.next();
				if (agentPersonalAllocationArea.getEftPriorityNumber().equals(10L)) {
					agentPersonalAllocationAreaIter.remove();
					break;
				}
			}
		}

		return "DEMOGRAPHICS";
	}

	public String addAdditionalEFT() throws BusinessObjectException {
		clearDetailFields();
		setEftOperation("ADD");
		setAgentPersonalAllocationAreaSelectedRows("");
		return "DEMOGRAPHICS";
	}

	public String removeAdditionalEFT() throws BusinessObjectException {
		String rowIndex = parseSelectedTableRowIds(getAgentPersonalAllocationAreaSelectedRows());
		agentPersonal.getAgentPersonalAllocationArea().remove(new Integer(rowIndex).intValue());
		clearDetailFields();
		setEftOperation("");
		updateEFTAllocationList = true;
		isEFTRecordAddedUpdated = true;
		return "DEMOGRAPHICS";
	}

	public String refreshEFTAllocation() throws BusinessObjectException {

		AgentPersonalAllocationArea agentPersonalAllocationArea = agentPersonal.createAgentPersonalAllocationArea();
		;
		String rowIndex = null;

		if (getEftOperation() != null && getEftOperation().equalsIgnoreCase("UPDATE")) {
			rowIndex = parseSelectedTableRowIds(getAgentPersonalAllocationAreaSelectedRows());
		}
		fillFromDetailFields(agentPersonalAllocationArea);

		if (validateEFTAllocation(agentPersonalAllocationArea, rowIndex)) {
			if (getEftOperation() != null && getEftOperation().equalsIgnoreCase("ADD")) {
				try {
					agentPersonal.getAgentPersonalAllocationArea().add(agentPersonalAllocationArea);
					updateEFTAllocationList = true;
					isEFTRecordAddedUpdated = true;
				} catch (ArrayIndexOutOfBoundsException e) {
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				} catch (Exception e) {
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			} else if (getEftOperation() != null && getEftOperation().equalsIgnoreCase("UPDATE")) {
				try {
					agentPersonal.getAgentPersonalAllocationArea().remove(new Integer(rowIndex).intValue());
					agentPersonal.getAgentPersonalAllocationArea().add(new Integer(rowIndex).intValue(),
							agentPersonalAllocationArea);
					updateEFTAllocationList = true;
					isEFTRecordAddedUpdated = true;
				} catch (Exception e) {
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}
			clearDetailFields();
			setAgentPersonalAllocationAreaSelectedRows("");
			setEftOperation("");
		}
		return "DEMOGRAPHICS";
	}

	private void fillFromDetailFields(AgentPersonalAllocationArea agentPersonalAllocationArea)
			throws BusinessObjectException {
		if (getPriorityNumber() != null && !getPriorityNumber().trim().equals("")) {
			String priorityNo = getPriorityNumber();
			Long finalPriorityNo = Long.parseLong(priorityNo);
			agentPersonalAllocationArea.setEftPriorityNumber(finalPriorityNo);
		} else {
			agentPersonalAllocationArea.setEftPriorityNumber(0L);
		}
		if (!getPaymentAccount().trim().equals("")) {
			agentPersonalAllocationArea.setEftAccountType(getPaymentAccount());
		}
		if (getAllocationAmount() != null && !getAllocationAmount().equals(0.0)) {
			agentPersonalAllocationArea.setAllocationAmount(getAllocationAmount());
		}
		if (getTransRouteNumber() != null && !getTransRouteNumber().trim().equals("")) {
			agentPersonalAllocationArea.setTransRouteNum(getTransRouteNumber());
		} else {
			agentPersonalAllocationArea.setTransRouteNum("0");
		}
		if (!getAccountNumber().trim().equals("")) {
			agentPersonalAllocationArea.setAccountNum(getAccountNumber());
		}
		if (getStatus() != null) {
			agentPersonalAllocationArea.setEftStatus(getStatus());
		}
		if (getAmountPercentRadio() != null && !getAmountPercentRadio().trim().equals("")) {
			agentPersonalAllocationArea.setAllocationType(getAmountPercentRadio());
		}
	}

	private boolean validateEFTAllocation(AgentPersonalAllocationArea agentPersonalAllocationArea, String rowIndex) {
		if (agentPersonalAllocationArea.getEftPriorityNumber().equals(0L))
			//additionalEFTAllocationModalDialogForm:priorityNumber
			FacesUtils.addErrorMessage("additionalEFTAllocationModalDialogForm:priorityNumber", errorUtil.getMessage("no_priority_num"));
		else if ((Double.valueOf(String.valueOf(agentPersonalAllocationArea.getEftPriorityNumber()))).isNaN())
			FacesUtils.addErrorMessage("additionalEFTAllocationModalDialogForm:priorityNumber",errorUtil.getMessage("invalid_priority_num"));

		if (getEftOperation().equalsIgnoreCase("ADD") || getEftOperation().equalsIgnoreCase("UPDATE")) {
			if (agentPersonalAllocationAreaTableModel != null && agentPersonalAllocationAreaTableModel.size() > 0) {
				for (int i = 0; i < agentPersonalAllocationAreaTableModel.size(); i++) {
					if (getEftOperation().equalsIgnoreCase("ADD")
							|| (rowIndex != null && rowIndex.trim().length() > 0 && Integer.valueOf(rowIndex) != i)) {
						if (agentPersonalAllocationArea.getEftPriorityNumber()
								.equals(((AgentPersonalAllocationArea) agentPersonalAllocationAreaTableModel.get(i))
										.getEftPriorityNumber())) {
							FacesUtils.addErrorMessage("additionalEFTAllocationModalDialogForm:priorityNumber",errorUtil.getMessage("priority_exists"));
						}
					}
				}
			}
		}

		if (agentPersonalAllocationArea.getEftAccountType().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage("additionalEFTAllocationModalDialogForm:paymentAccount", errorUtil.getMessage("no_payment_acc"));
		}

		if (agentPersonalAllocationArea.getAllocationType().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage("additionalEFTAllocationModalDialogForm:allocationType", errorUtil.getMessage("no_allocation_type"));
		}

		if (agentPersonalAllocationArea.getAllocationAmount().equals(0.0)) {
			FacesUtils.addErrorMessage("additionalEFTAllocationModalDialogForm:allocationAmount", errorUtil.getMessage("no_amount"));
		}

		if (agentPersonalAllocationArea.getAllocationType().equalsIgnoreCase("A")) {
			if (agentPersonalAllocationArea.getAllocationAmount() < 0.0)
				FacesUtils.addErrorMessage("additionalEFTAllocationModalDialogForm:allocationAmount",errorUtil.getMessage("allocation_amt_ngt"));
		}

		if (agentPersonalAllocationArea.getTransRouteNum().equals(0L)) {
			FacesUtils.addErrorMessage("additionalEFTAllocationModalDialogForm:transRouteNumber", errorUtil.getMessage("no_trans_route_no"));
		}
		if (agentPersonalAllocationArea.getAccountNum().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage("additionalEFTAllocationModalDialogForm:accountNumber", errorUtil.getMessage("no_acct_no"));
		}

		if (agentPersonalAllocationArea.getTransRouteNum().trim().length() > 0) {
			if (agentPersonalAllocationArea.getTransRouteNum().length() != 9)
				FacesUtils.addErrorMessage("additionalEFTAllocationModalDialogForm:transRouteNumber",errorUtil.getMessage("invalid_routing_numbers"));
			else if (!agentPersonalAllocationArea.getTransRouteNum().matches("[0-9]+"))
				FacesUtils.addErrorMessage("additionalEFTAllocationModalDialogForm:transRouteNumber",errorUtil.getMessage("invalid_routing_num"));
		}

		if (getEftOperation().equalsIgnoreCase("ADD") || getEftOperation().equalsIgnoreCase("UPDATE")) {
			if (agentPersonalAllocationAreaTableModel != null && agentPersonalAllocationAreaTableModel.size() > 0) {

				for (int i = 0; i < agentPersonalAllocationAreaTableModel.size(); i++) {
					if (getEftOperation().equalsIgnoreCase("ADD")
							|| (rowIndex != null && rowIndex.trim().length() > 0 && Integer.valueOf(rowIndex) != i)) {
						if (agentPersonalAllocationArea.getTransRouteNum()
								.equals(((AgentPersonalAllocationArea) agentPersonalAllocationAreaTableModel.get(i))
										.getTransRouteNum())
								&& agentPersonalAllocationArea.getAccountNum().equals(
										((AgentPersonalAllocationArea) agentPersonalAllocationAreaTableModel.get(i))
										.getAccountNum())) {
							FacesUtils.addErrorMessage(errorUtil.getMessage("duplicate_routing_account_num"));
							break;
						}
					}
				}
			}
		}

		if (getEftOperation().equalsIgnoreCase("ADD") || getEftOperation().equalsIgnoreCase("UPDATE")) {
			if (agentPersonal.getAgentPersonalAllocationArea() != null
					&& agentPersonal.getAgentPersonalAllocationArea().size() > 0) {
				double percentAmount = 0;
				if (agentPersonalAllocationArea.getAllocationType().equalsIgnoreCase("P"))
					percentAmount = percentAmount + agentPersonalAllocationArea.getAllocationAmount();
				for (int i = 0; i < agentPersonal.getAgentPersonalAllocationArea().size(); i++) {
					if (getEftOperation().equalsIgnoreCase("ADD")
							|| (rowIndex != null && rowIndex.trim().length() > 0 && Integer.valueOf(rowIndex) != i)) {
						if (agentPersonal.getAgentPersonalAllocationArea().get(i).getAllocationType()
								.equalsIgnoreCase("P")) {
							percentAmount = percentAmount
									+ agentPersonal.getAgentPersonalAllocationArea().get(i).getAllocationAmount();
						}
					}
				}
				if (percentAmount > 100)
					FacesUtils.addErrorMessage("additionalEFTAllocationModalDialogForm:transRouteNumber",errorUtil.getMessage("percent_greater_100"));
			}
		}
		if (FacesUtils.hasErrorMessages())
			return false;

		return true;

	}

	public void clearDetailFields() throws BusinessObjectException {
		setPriorityNumber("");
		setPaymentAccount("");
		setAllocationAmount(null);
		setTransRouteNumber("");
		setAccountNumber("");
		setStatus("");
		setAmountPercentRadio("");
	}

	public void agentPersonalAllocationAreaSelectedRowChanged(ValueChangeEvent event)

	{
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		AgentPersonalAllocationArea selectedObj = getAgentPersonalAllocationAreaSelectedObject();

		if (selectedObj != null) {
			setPriorityNumber(selectedObj.getEftPriorityNumber().toString());
			setPaymentAccount(selectedObj.getEftAccountType());
			setHiddenAmountPercentRadio(selectedObj.getAllocationType());
			setAllocationAmount(selectedObj.getAllocationAmount());
			setTransRouteNumber(selectedObj.getTransRouteNum().toString());
			setAccountNumber(selectedObj.getAccountNum());
			setStatus(selectedObj.getEftStatus());
			setEftOperation("UPDATE");
		}
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, "DEMOGRAPHICS");
		FacesContext.getCurrentInstance().renderResponse();
	}

	public String resetAdditionalEFT() {
		agentPersonal.getAgentPersonalAllocationArea().clear();
		agentPersonal.getAgentPersonalAllocationArea().addAll(originalEFTAllocationList);
		updateEFTAllocationList = true;
		setEftOperation("");
		return "DEMOGRAPHICS";
	}

	/**
	 * Returns the data model for the agentPersonalAllocationArea table.
	 * 
	 * @return the data model for the agentPersonalAllocationArea table.
	 */
	@Override
	public List getAgentPersonalAllocationAreaTableModel() {
		List<AgentPersonalAllocationArea> valuesBO = getAgentPersonal().getAgentPersonalAllocationArea();
		AgentPersonalAllocationArea originalAgentPersonal;
		// Build a new list so sorting doesn't affect business object.
		agentPersonalAllocationAreaTableModel = new ArrayList();
		for (int i = 0; i < valuesBO.size(); i++) {
			originalAgentPersonal = (AgentPersonalAllocationArea) valuesBO.get(i);
			if (!originalAgentPersonal.getEftPriorityNumber().equals(10L))
				agentPersonalAllocationAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentPersonalAllocationAreaSorter.sort(agentPersonalAllocationAreaTableModel);

		return agentPersonalAllocationAreaTableModel;
	}
	
	@SuppressWarnings("null")
	public void fetchNIPRXMLFromDBInDemo () throws Exception
	{
		String NIPRXmlFromDB = "";
		/*
		 * NiprModel NiprModelObj =
		 * getProducerDemographicsService().selectXmlDataFromNipr(getUserContext(),
		 * agentPersonal.getNationalProdNo().toUpperCase());
		 */
		List<NiprModel> NiprModelObj1 = getProducerDemographicsService().selectListXmlDataFromNipr(getUserContext(),
				agentPersonal.getNationalProdNo().toUpperCase());
		Set<NiprModel> NiprModelObj = NiprModelObj1.stream().collect(Collectors.toSet());
		if (NiprModelObj1.isEmpty()) {
			FacesUtils.addErrorMessage("This Tax ID is not assosiated with NIPR.");
			return;
		} else {
			for(NiprModel NiprModelObjSet :NiprModelObj) {
				if (NiprModelObjSet.getXmlData() != null && !NiprModelObjSet.getXmlData().isEmpty()) {
					NIPRXmlFromDB = NiprModelObjSet.getXmlData();
				}
				}
		//}
		if (NIPRXmlFromDB.equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage("No NIPR Addresses present in the database for this Producer ID.");
			return;
		}
		}
		String addrtypee = getAddressType();

		String addrCoreSelectValue = addressMain.getAddressMainAgentAddress().get(0).getAddressTypeR();
		String addrDisplayList = SelectHelper.getDisplayValue(getUserContext(), "AddressType", addrtypee);

		DocumentBuilderFactory dbff = DocumentBuilderFactory.newInstance();
		DocumentBuilder dbb = dbff.newDocumentBuilder();
		InputSource is = new InputSource();
		is.setCharacterStream(new StringReader(NIPRXmlFromDB));
		StringBuilder sb = new StringBuilder(NIPRXmlFromDB);
		int index = NIPRXmlFromDB.indexOf("<PDB>");
		if (index != -1) {
			sb.delete(0, index);
		}
		Document docc = dbb.parse(new ByteArrayInputStream(sb.toString().trim().getBytes("UTF-8")));
		docc.getDocumentElement().normalize();

		if (addrDisplayList != null) {

			NodeList nList = docc.getElementsByTagName("ADDRESS");

			for (int temp = 0; temp < nList.getLength(); temp++) {
				Node nNode = nList.item(temp);

				if (nNode.getNodeType() == Node.ELEMENT_NODE) {
					Node eElement = (Node) nNode;

					String addrtypeee = ((org.w3c.dom.Element) eElement).getElementsByTagName("ADDR_TYPE").item(0)
							.getTextContent();

					if (addrDisplayList.equalsIgnoreCase(addrtypeee)) {
						String compName = ((org.w3c.dom.Element) eElement).getElementsByTagName("COMP_NAME").item(0)
								.getTextContent();
						setAddressLine1(compName);
						String addline1 = ((org.w3c.dom.Element) eElement).getElementsByTagName("ADDR_LINE_1").item(0)
								.getTextContent();
						setAddressLine1(addline1);
						String addline2 = ((org.w3c.dom.Element) eElement).getElementsByTagName("ADDR_LINE_2").item(0)
								.getTextContent();
						setAddressLine2(addline2);
						String addline3 = ((org.w3c.dom.Element) eElement).getElementsByTagName("ADDR_LINE_3").item(0)
								.getTextContent();
						setAddressLine3(addline3);
						String city = ((org.w3c.dom.Element) eElement).getElementsByTagName("NAME_CITY").item(0)
								.getTextContent();
						setCityCode(city);
						String state = ((org.w3c.dom.Element) eElement).getElementsByTagName("NAME_STATE").item(0)
								.getTextContent();
						setStateCode(state);
						String zip = ((org.w3c.dom.Element) eElement).getElementsByTagName("ZIP").item(0)
								.getTextContent();
						if (zip.length() > 5) {
							String zippre = zip.substring(0, 5);
							String zipsuff = zip.substring(5, 9);
							setZipPrefix(zippre);
							setZipSuffix(zipsuff);
						} else {
							setZipPrefix(zip);
						}

						String country = ((org.w3c.dom.Element) eElement).getElementsByTagName("COUNTRY").item(0)
								.getTextContent();
						setCountryCode(country);
						return;
					} else {
						setCompName("");
						setAddressLine1("");
						setAddressLine2("");
						setAddressLine3("");
						setCityCode("");
						setStateCode("");
						setZipPrefix("");
						setZipSuffix("");
						setCountryCode("");

					}
				}
			}
		}
		if (getCountryCode().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage("No NIPR Address present in the database for this Address Type.");
		} else {
			System.out.println("DEMOG.");
		}
	}
	

}
