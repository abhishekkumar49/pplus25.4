package com.csc.fsg.life.webapp.pplus.organization;

import java.util.Date;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.OfficeMaintenanceCommNumberService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.office.bo.AgencyCB;
import com.csc.fsg.life.pplus.office.bo.AgencyCBClientCentricData;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.producer.bo.AddressMain;
import com.csc.fsg.life.pplus.producer.bo.AddressMainAgentAddress;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: PPREL14-861, ENH1259, T0202, T0199, PPLUSDEV-8498, ENH1372 */

public class OfficeMaintenanceMultiAddressCustomBackingBean extends OfficeMaintenanceMultiAddressBackingBean{

	private String cpyCode;
	private String agencyId;
	private Long addressRecordType;
	private Long addrType;
	private String result="success";
	private AddressDetail addressDetail;
	private AddressDetail referAddressDetail;
	private FacesErrorUtil errorUtil = null;
	
	public static final String COMMUNICATION_NUMBER = "0";
	public static final String ADDRESS 				= "1";
	/**
	 * Default constructor.
	 */
	public OfficeMaintenanceMultiAddressCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.organization.OfficeMaintenanceMultiAddressCustom");
	}
	public void init()
	throws BusinessException
	{
		// Call framework first.
		if(!isInitialized()){
			super.init();
			if(FacesUtils.getSessionAttribute("selectedPanelIndex")==null)
				setSelectedPanelIndex(ADDRESS);
			else{
				setSelectedPanelIndex((String)FacesUtils.getSessionAttribute("selectedPanelIndex"));
				FacesUtils.removeSessionAttribute("selectedPanelIndex");
			}
		}else{
			if(getSelectedPanelIndex() == null)
				setSelectedPanelIndex(FacesUtils.getRequestParameter("selectedPanelIndex"));
		}

		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Agency office = context.getCurrentAgency();
		cpyCode = office.getCompanyCode();
		agencyId = DAOUtils.getJustifiedString(office.getAgencyNumber().trim().toUpperCase(), 10);
		
		if (operationCommNum == null)
			setOperationCommNum("INQUIRY");
		
		if (getOperationCommNum().equalsIgnoreCase("INQUIRY"))
			inquire();
		
		if(getOperation()==null)
			setOperation("INQUIRY");
		
		if(getOperation().equalsIgnoreCase("INQUIRY"))
			fetchAddresses();
		
		if(result.equalsIgnoreCase("success") && getOperation().equalsIgnoreCase("ADD"))
			initializeCopyObjects();
	}
	
	private boolean inquire() {
			boolean inqStatus = false;
			// delegate to business service for fetch processing
			try
			{
				ServiceParam param = buildServiceParam();

				InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
				inquiryRequest.init(getUserContext());
				
				inquiryRequest.setCompanyCode(cpyCode);
				inquiryRequest.setAgencyId(DAOUtils.getJustifiedString(agencyId.trim().toUpperCase(),6));
				agencyCB = (AgencyCB)((OfficeMaintenanceCommNumberService) getService("officeMaintenanceCommNumberService")).inquireCommunicationNo(param, inquiryRequest);
			
			setOperationCommNum("INQUIRY");
			
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage("Error ocurred while processing: " + e.getMessage());
		} finally {
			try
			{
				if (agencyCB == null) {
					agencyCB = (AgencyCB) getBean("agencyCB");
					agencyCB.init(getUserContext());
				}
				agencyCBClientCentricData = agencyCB.createAgencyCBClientCentricData();
				inqStatus = true;
			} catch (BusinessException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
			}
		}
		return inqStatus;
	}
	
	/**
	 * Row selection event
	 * @param event
	 * @throws ServiceManagerException
	 * @throws BusinessException
	 */
	public void agencyCBClientCentricDataSelectedRowChanged(jakarta.faces.event.ValueChangeEvent event) throws BusinessObjectException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		setSelectedPanelIndex(COMMUNICATION_NUMBER);
		if(getAgencyCBClientCentricDataSelectedObject()!=null){
			agencyCBClientCentricData = agencyCB.createAgencyCBClientCentricData();
			agencyCBClientCentricData.setCommunicationNum(getAgencyCBClientCentricDataSelectedObject().getCommunicationNum());
			agencyCBClientCentricData.setCommunicationType(getAgencyCBClientCentricDataSelectedObject().getCommunicationType());
			setOperationCommNum("UPDATE");
			//setCommNumDelete("yes");
		}else{
			agencyCBClientCentricData = agencyCB.createAgencyCBClientCentricData();
			setOperationCommNum("INQUIRY");
		}
		
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, null);
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Add button click event
	 * @throws BusinessObjectException
	 */
	public String addCommNum() throws BusinessObjectException{
		setSelectedPanelIndex(COMMUNICATION_NUMBER);
		agencyCBClientCentricData = agencyCB.createAgencyCBClientCentricData();
		setOperationCommNum("ADD");
		setAgencyCBClientCentricDataSelectedRows("");
		return null;
	}
	
	/**
	 * Submit process event for CommNum
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean processSubmitCommNum(){
		if(getOperationCommNum().equalsIgnoreCase("ADD") || getOperationCommNum().equalsIgnoreCase("UPDATE")){
			if(validateCommNum())
				return false;
		}
		try {
			ServiceParam param = buildServiceParam();
		
			if(!getAgencyCBClientCentricDataSelectedRows().equalsIgnoreCase(""))
				agencyCB.getAgencyCBClientCentricData().remove(getAgencyCBClientCentricDataSelectedObject());
			
			if(getOperationCommNum().equalsIgnoreCase("ADD") || getOperationCommNum().equalsIgnoreCase("UPDATE")){
				agencyCB.getAgencyCBClientCentricData().add(agencyCBClientCentricData);
			}
			((OfficeMaintenanceCommNumberService) getService("officeMaintenanceCommNumberService")).update(param, agencyCB);
			setSelectedPanelIndex(COMMUNICATION_NUMBER);
			setOperationCommNum("INQUIRY");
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
	 * validations before the final submission
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean validateCommNum(){
		String rowIndex = getAgencyCBClientCentricDataSelectedRows();
		List<?> clientCentricRecords = getAgencyCBClientCentricDataTableModel();

		if (agencyCBClientCentricData.getCommunicationNum() == null|| agencyCBClientCentricData.getCommunicationNum().trim().length() == 0) {
			FacesUtils.addErrorMessage("agencyCBClientCentricDataCommunicationNum" ,errorUtil.getMessage("no_comm_num"));
		}

		if (agencyCBClientCentricData.getCommunicationType() == null|| agencyCBClientCentricData.getCommunicationType().trim().length() == 0) {
			FacesUtils.addErrorMessage("agencyCBClientCentricDataCommunicationType" ,errorUtil.getMessage("no_comm_type"));
		}
		
		if(clientCentricRecords.size()>49)
		{
			FacesUtils.addErrorMessage("agencyCBClientCentricData" ,errorUtil.getMessage("max_rec"));
			operationCommNum = "MAX_REC";
		}

		for (int i = 0; i < clientCentricRecords.size(); i++) {
			AgencyCBClientCentricData clientCentricData = (AgencyCBClientCentricData) clientCentricRecords.get(i);
			// First check if clearing house number already exist
			if (clientCentricData.getCommunicationType().equalsIgnoreCase(agencyCBClientCentricData.getCommunicationType())) {
				// If no row is selected
				if (rowIndex == null || rowIndex.trim().length() == 0) {
					FacesUtils.addErrorMessage("agencyCBClientCentricDataCommunicationType" ,errorUtil.getMessage("comm_type_exists"));
				} 
			}
		}
		
		return FacesUtils.hasErrorMessages();
	}
	
	/**
	 * Delete process event for CommNum
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean processDeleteCommNum(){
		setOperationCommNum("DELETE");
		return processSubmitCommNum();
	}
	
	/**
	 * Find the agency address   
	 * return
	 * true if address exists, 
	 * false if address does not exists
	 * @throws BusinessObjectException 
	 */
	private boolean fetchAddresses() throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try
		{
			ServiceParam param = buildServiceParam();

			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setAddressId(agencyId);
			inquiryRequest.setAddressRecordType(Long.valueOf("02"));
			addressMain = (AddressMain)getOfficeMaintenanceMultiAddressService().inquireAddresses(param, inquiryRequest);
		}
		catch (BusinessException e)
		{
	 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		if(errorCode == null || !errorCode.equalsIgnoreCase("CE06"))
	 			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return false;
		}
		catch (Exception e)
		{
			e.printStackTrace();

			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return false;
		}finally{
			initializeCopyObjects();
		}
		return true;
	}

	private void initializeCopyObjects() throws BusinessObjectException{
		if(addressMain==null){
			addressMain = (AddressMain)getBean("addressMain");
			addressMain.init(getUserContext());
		}
		if(addressDetail==null){
			addressDetail = (AddressDetail)getBean("addressDetail");
			addressDetail.init(getUserContext());
		}
	}

	public String fetchAddress(String agencyProdId,boolean referred) throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try
		{
			ServiceParam param = buildServiceParam();
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setAddressId(DAOUtils.getJustifiedString(agencyProdId.trim().toUpperCase(),10));
			inquiryRequest.setAddressRecordType(addressRecordType);
			inquiryRequest.setAddressType(Long.valueOf(addrType));
			
			if(referred){
				referAddressDetail = (AddressDetail)getOfficeMaintenanceMultiAddressService().inquire(param, inquiryRequest);
			}else{
				addressDetail = (AddressDetail)getOfficeMaintenanceMultiAddressService().inquire(param, inquiryRequest);	
			}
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
		}finally{
			if (!referred && addressDetail!=null){
				setAddressType(addressDetail.getAddressTypeR());
			}
			initializeCopyObjects();
		}
		return "success";
	}

	/**
	 * Utility Method
	 * @param detail
	 */
	private void mapValues(AddressDetail detail){
		if(detail!=null){
			if (detail.getInvalidAddInd() != null && detail.getInvalidAddInd().equalsIgnoreCase("Y"))
				setInvalidAddressInd(true);
			else if (detail.getInvalidAddInd() != null && detail.getInvalidAddInd().equalsIgnoreCase("N"))
				setInvalidAddressInd(false);
			
			setAddressLine1(detail.getAddressLine1());
			setAddressLine2(detail.getAddressLine2());
			setAddressLine3(detail.getAddressLine3());
			setAddressLine4(detail.getAddressLine4());
			setCityCode(detail.getCityCode());
			setStateCode(detail.getStateCode());
			setCountryCode(detail.getCountryCode());
			if(detail.getZipPostalCode().length()>4){
				setZipPrefix(detail.getZipPostalCode().substring(0, 5));
				if(detail.getZipPostalCode().length()>5){
					setZipSuffix(detail.getZipPostalCode().substring(5, detail.getZipPostalCode().length()-1));
				}else{
					setZipSuffix("");
				}
			}else{
				setZipPrefix("");
			}
		}
	}
	
	private void preSubmitHook() throws BusinessObjectException {

		addressDetail.setPhysicalRefer(getPhysicalRefer());
		addressDetail.setReferAddressId(getReferAddressId());
		addressDetail.setReferRecordTypeR(getReferRecordType());
		addressDetail.setAddressTypeR(getAddressType());
		addressDetail.setReferAddressTypeR(getReferAddressType());
		if(getPhysicalRefer().equalsIgnoreCase("P")){
			addressDetail.setAddressLine1(getAddressLine1());
			addressDetail.setAddressLine2(getAddressLine2());
			addressDetail.setAddressLine3(getAddressLine3());
			addressDetail.setAddressLine4(getAddressLine4());
			addressDetail.setCityCode(getCityCode());
			addressDetail.setStateCode(getStateCode());
			addressDetail.setCountryCode(getCountryCode());
			addressDetail.setZipPostalCode(getZipPrefix() + ((getZipSuffix()!=null)?getZipSuffix():""));
			if(getInvalidAddressInd())
				addressDetail.setInvalidAddInd("Y");
			else
				addressDetail.setInvalidAddInd("N");
		}
	}
	
	//End - SPR2 - 7/16/2008
	
	public String processDelete() throws BusinessObjectException {

		boolean processed = true;
		if (getSelectedPanelIndex().equals(COMMUNICATION_NUMBER))
			processed = processDeleteCommNum();
		if (getSelectedPanelIndex().equals(ADDRESS)) {

			addressRecordType = Long.valueOf("02");
			addrType = getAddressMainAgentAddressSelectedObject().getAddressType();
			fetchAddress(agencyId, false);
			if (addressDetail.getAddressType() == Long.parseLong("01")) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("prime_add_del"));
				return "ERROR";
			} else {
				result = delete();
			}
		}
		if (result.equalsIgnoreCase("success") || processed)
			FacesUtils.setSessionAttribute("selectedPanelIndex", getSelectedPanelIndex());
			FacesUtils.resetManagedBean("OfficeMaintenanceMultiAddressBackingBean");
		return result;
	}

	public void addressMainAgentAddressSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		setSelectedPanelIndex(ADDRESS);
		if (getAddressMainAgentAddressSelectedObject() != null){
			addressRecordType=getAddressMainAgentAddressSelectedObject().getRecordType();
			addrType=getAddressMainAgentAddressSelectedObject().getAddressType();
			fetchAddress(agencyId,false);
			setAddressType(addressDetail.getAddressTypeR());
			setPhysicalRefer(addressDetail.getPhysicalRefer());
			setReferRecordType(addressDetail.getReferRecordTypeR());
			setReferAddressId(addressDetail.getReferAddressId());
			setReferAddressType(addressDetail.getReferAddressTypeR());
			if(!getPhysicalRefer().equalsIgnoreCase("P")){
				addressRecordType= Long.valueOf(getReferRecordType());
				addrType = Long.valueOf(getReferAddressType());
				fetchAddress(getReferAddressId(), true);
				mapValues(referAddressDetail);
			}else{
				mapValues(addressDetail);
			}
			setOperation("UPDATE");
		}

		if (event.getNewValue() == "") {
			setAddressMainAgentAddressSelectedRows(String.valueOf(event
					.getOldValue()));
		}

		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"OFFICEADDRESSES");

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	public void referAddress() throws BusinessObjectException{
		if(getAddressType().trim().equalsIgnoreCase("00"))
			FacesUtils.addErrorMessage("addressType",errorUtil.getMessage("no_add_type"));
		if(getReferRecordType().trim().equalsIgnoreCase("00"))
			FacesUtils.addErrorMessage("referRecordType",errorUtil.getMessage("no_ref_rec_type"));
		if(getReferAddressId().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("referAddressId",errorUtil.getMessage("no_off_prod_id"));
		if(getReferAddressType().trim().equalsIgnoreCase("00"))
			FacesUtils.addErrorMessage("referAddressType",errorUtil.getMessage("no_ref_addr_type"));
		
		if(FacesUtils.hasErrorMessages())
			result="failure";
		else{
			addressRecordType=Long.valueOf(getReferRecordType());
			addrType=Long.valueOf(getReferAddressType());

			fetchAddress(getReferAddressId(),true);
			mapValues(referAddressDetail);
		}

		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"OFFICEADDRESSES");

		FacesContext.getCurrentInstance().renderResponse();
	}

	public String processSubmit() throws BusinessObjectException{
		boolean processed=true;
		if(getSelectedPanelIndex().equals(COMMUNICATION_NUMBER))
			processed = processSubmitCommNum();
		else if(getSelectedPanelIndex().equals(ADDRESS))
			processed = processSubmitMultiAddress();
		if(processed){
			FacesUtils.setSessionAttribute("selectedPanelIndex", getSelectedPanelIndex());
			result = "success";
			FacesUtils.resetManagedBean("OfficeMaintenanceMultiAddressBackingBean");
		}else{
			result = "failure";
		}
		return result;
		
	}

	/**
	 * Submit process event for Address
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean processSubmitMultiAddress() throws BusinessObjectException 
	{
		
		preSubmitHook();
		result = validate();
		if(result.equalsIgnoreCase("failure"))
			return false;
		
		addressDetail.setLastChgDate(new Date(System.currentTimeMillis()));
		addressDetail.setLastChgOperator(getUserContext().getUserId().toUpperCase());
		if(getAddressMainAgentAddressSelectedObject()!=null){ 		//update
			if(addressDetail.getPhysicalRefer().equalsIgnoreCase("P")){
				addressDetail.setReferAddressId("");
				addressDetail.setReferRecordType(Long.valueOf("00"));
				addressDetail.setReferAddressType(Long.valueOf("00"));
			}
		    result = update();
		}else{														//add
			addressDetail.setCompanyCode(cpyCode);
			addressDetail.setAddressId(agencyId);
			addressDetail.setRecordType(Long.valueOf("02"));
			addressDetail.setEffectiveDate(new Date(System.currentTimeMillis()));
			if(addressDetail.getPhysicalRefer().equalsIgnoreCase("P")){
				addressDetail.setReferAddressId("");
				addressDetail.setReferRecordType(Long.valueOf("00"));
				addressDetail.setReferAddressType(Long.valueOf("00"));
			}
			result = add();
		}
		if("failure".equalsIgnoreCase(result)){
			return false;
		}
		return true;
	}

	private String validate() throws BusinessObjectException {

		if(getAddressType().trim().equals("00"))
			FacesUtils.addErrorMessage("addressType",errorUtil.getMessage("no_add_type"));

		else if(getOperation().equalsIgnoreCase("ADD")){
			addressDetail.setAddressTypeR(getAddressType());
			for(int i=0;i<getAddressMainAgentAddressTableModel().size();i++){
				AddressMainAgentAddress addrMainTable = (AddressMainAgentAddress)getAddressMainAgentAddressTableModel().get(i);
				if(addressDetail.getAddressType().compareTo(addrMainTable.getAddressType())==0){
					FacesUtils.addErrorMessage("addressType",errorUtil.getMessage("add_exists"));
					break;
				}
			}
		}
		
		if(getPhysicalRefer().equalsIgnoreCase("P")){
			if(addressDetail.getAddressLine1()==null || addressDetail.getAddressLine1().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("addressLine1",errorUtil.getMessage("no_enter_add"));
				FacesUtils.addErrorMessage("addressLine1",errorUtil.getMessage("no_add_line1"));
			}
			
			//city
			if(addressDetail.getCityCode()==null || addressDetail.getCityCode().trim().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("cityCode",errorUtil.getMessage("no_city"));
			
			//zipcode
			if ((addressDetail.getCountryCode().trim().equalsIgnoreCase("US"))
					&& (!getZipPrefix().matches("[0-9]+") || getZipPrefix().trim().length() < 5)) {
				FacesUtils.addErrorMessage("zipPrefix", errorUtil.getMessage("no_zipcode"));
			} else if ((addressDetail.getCountryCode().trim().equalsIgnoreCase("US"))
					&& (getZipPrefix() == null || getZipPrefix().trim().equalsIgnoreCase(""))) {
				FacesUtils.addErrorMessage("zipPrefix", errorUtil.getMessage("no_zipcode"));
			} else if (getZipSuffix() != null && !getZipSuffix().trim().equalsIgnoreCase(""))
				addressDetail.setZipPostalCode(getZipPrefix() + getZipSuffix());

			//state
			if (addressDetail.getCountryCode().trim().equalsIgnoreCase("US")
					&& addressDetail.getStateCode().trim().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("stateCode", errorUtil.getMessage("no_state"));
			
			//country
			if(addressDetail.getCountryCode().trim().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("countryCode",errorUtil.getMessage("no_country"));
		}else{
			if(getReferRecordType().trim().equalsIgnoreCase("00"))
				FacesUtils.addErrorMessage("referRecordType",errorUtil.getMessage("no_ref_rec_type"));
			if(getReferAddressId().trim().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("referAddressId",errorUtil.getMessage("no_off_prod_id"));
			if(getReferAddressType().trim().equals("00"))
					FacesUtils.addErrorMessage("referAddressType",errorUtil.getMessage("no_ref_addr_type"));
			
		}
		
		if(FacesUtils.hasErrorMessages())
			return "failure";
		
		addressDetail.setReferAddressId(DAOUtils.getJustifiedString(getReferAddressId().trim().toUpperCase(),10));
		addressDetail.setPhysicalRefer(getPhysicalRefer());
		addressDetail.setReferRecordTypeR(getReferRecordType());
		addressDetail.setReferAddressTypeR(getReferAddressType());
		return "success";
	}
	
	public String processAdd() throws BusinessObjectException {
		setSelectedPanelIndex(ADDRESS);
		addressDetail = (AddressDetail)getBean("addressDetail");
		addressDetail.init(getUserContext());
		setOperation("ADD");
		setAddressLine1("");
		setAddressLine2("");
		setAddressLine3("");
		setAddressLine4("");
		setCityCode("");
		setStateCode("");
		setZipPrefix("");
		setZipSuffix("");
		setCountryCode("US");
		setAddressType("");
		setReferAddressId("");
		setReferAddressType("");
		setReferRecordType("");
		setPhysicalRefer("P");
		setAddressMainAgentAddressSelectedRows("");
		return "OFFICEADDRESSES";
	}
	
	/**
	 * Invoke the business service to perform the add.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String add() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
 			getOfficeMaintenanceMultiAddressService().add(param, addressDetail);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return "failure";
		}
 		
		return "success";
	}

	/**
	 * Invoke the business service to perform the update.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String update() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
 			getOfficeMaintenanceMultiAddressService().update(param, addressDetail);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
	
	 		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return "failure";
		}
 		
		return "success";
	}

	/**
	 * Invoke the business service to perform the delete.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String delete() {
		
		// delegate to business service for delete processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
 			getOfficeMaintenanceMultiAddressService().delete(param, addressDetail);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return "failure";
		}
 		
		return "success";
	}

	/**
	 * Reset the page to its initial state
	 * @throws BusinessObjectException 
	 */
	public String processCancel() throws BusinessObjectException{
		this.setOperation("INQUIRY");
		this.fieldChangeInd = false;
		resetAddressDetailFields();
		return "OFFICEADDRESSES";
	}
	
	private void resetAddressDetailFields() throws BusinessObjectException {
		setAddressType("");
		setReferAddressId("");
		setReferRecordType("");
		setPhysicalRefer("");
		setReferAddressType("");
		setAddressMainAgentAddressSelectedRows("");
		addressDetail = (AddressDetail)getBean("addressDetail");
		addressDetail.init(getUserContext());
		mapValues(addressDetail);
	}

}
