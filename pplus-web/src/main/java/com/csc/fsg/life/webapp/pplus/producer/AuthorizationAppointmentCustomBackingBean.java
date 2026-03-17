package com.csc.fsg.life.webapp.pplus.producer;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.StringReader;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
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
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.config.ApplicationEnvironmentBean;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AppointmentAuthorization;
import com.csc.fsg.life.pplus.arch.bo.AppointmentLoaModel;
import com.csc.fsg.life.pplus.arch.bo.AppointmentLoaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ApptModel;
import com.csc.fsg.life.pplus.arch.bo.ApptModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModel;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseModelImpl;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;
import com.csc.fsg.life.pplus.arch.bo.LicloaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.NiprAppointment;
import com.csc.fsg.life.pplus.arch.bo.NiprLoa;
import com.csc.fsg.life.pplus.arch.bo.NiprModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.TobdoModel;
import com.csc.fsg.life.pplus.arch.service.AuthorizationAppointmentService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AppointmentRecord;
import com.csc.fsg.life.pplus.producer.bo.ProducerAppointmentLoaSegment;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

/**
 * Modification ENH905B, ENH1249, PPLUS-560, ENH1154, T0202, ENH1267, PPLUS-2483, PPLUS-2426, PPLUS-2799, 
 * PPLUS-2388, PPLUS-3582, PPLUSDEV-369, PPLUSDEV-1741, PPLUSDEV-7906, PPLUSDEV-8004 , PPLUSDEV-10836, 
 * PPLUSDEV-11090, T0241, PPLUS-69, ENH1382
 */

public class AuthorizationAppointmentCustomBackingBean extends
AuthorizationAppointmentBackingBean {

	private String mstrCpyCode;
	private String mstrAgentId;
	private FacesErrorUtil errorUtil = null;
	private String payNameCode;
	private List<LicloaModel> apptLoa = null;
	private List<SelectItem> modalApptLoa;
	private List<SelectItem> apptLoaList;
	private Timestamp timeStampAppt;
	private Timestamp timeStampApptLoa;
	private static String treeState = "";
	private static String treeStatCmpy = "";
	private static String treeLoa = "";
	private static String treeApptType = "";
	private static String treeTermDate = ""; 
	private List<SelectItem> stateCodeAppt;
	private String serviceResult = "fail"; 
	private Boolean speceficLoaStatus;
	private String statCompnyCode_Specefic_Loa;
	private String apptType_Specefic_Loa;
	private String stateCode_Specific_Loa;
	private List<ProducerAppointmentLoaSegment> appointmentLoaList = new ArrayList<ProducerAppointmentLoaSegment>();
	private static final String PENDING_REQUEST_STATUS = "P";
	private String apptInd;

	/**
	 * Default constructor.
	 */
	public AuthorizationAppointmentCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.pplus.producer.AuthorizationAppointmentCustom");
	}

	public void init() throws BusinessException {
		// Call framework first.
		if(getCaFcStatus()!=null&&ans!=null){
			if(getCaFcStatus().equalsIgnoreCase("CA")&&ans.equalsIgnoreCase("yes"))
			{
				setCaFcStatus("");
				processSubmit();
				appointmentAuthorization.clear();
				inquireAppointments();
			}
		}
		if (isInitialized())
			return;

		super.init();
		speceficLoaStatus=false;
		loaStatus=false;
		setAction(" ");

		apptInd = getAppointmentIndicator();
		if(apptInd.equalsIgnoreCase("A"))
			setApptIndicatorField(SelectHelper.getDisplayValue(getUserContext(), "CoApptInd", "A"));
		else if(apptInd.equalsIgnoreCase("O"))
			setApptIndicatorField(SelectHelper.getDisplayValue(getUserContext(), "CoApptInd", "O"));

		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer producer = context.getCurrentProducer();
		// Set the currently selected agent's company in the context.
		context.setCompanyCode(producer.getCompanyCode());
		AprModel requestData = (AprModelImpl) getBean("aprModel");

		requestData.setCompanyCode(producer.getCompanyCode());
		requestData.setAgentId(DAOUtils.getJustifiedString(producer
				.getProducerId().trim().toUpperCase(), 10));
		AprModel aprModel = getAuthorizationAppointmentService().inquireAPRByCompanyCodeAgentId(requestData, (PPlusUserContext) getUserContext());

		mstrCpyCode = aprModel.getMstrCompanyCode();
		mstrAgentId = DAOUtils.getJustifiedString(aprModel.getMstrAgentId()
				.trim().toUpperCase(), 10);
		payNameCode = aprModel.getPayNameCode();

		if (operation == null || operation.equalsIgnoreCase(""))
			setOperation("INQUIRY");

		appointmentRecord = (AppointmentRecord) getBean("appointmentRecord");
		appointmentRecord.init(getUserContext());

		if (operation.equalsIgnoreCase("INQUIRY")) {
			//setCheckActive(true);
			inquireAppointments();
		}
		if (FacesUtils.getSessionAttribute("LOA_ADDED") != null && ((String)FacesUtils.getSessionAttribute("LOA_ADDED")).equals("Y")) {
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.removeSessionAttribute("LOA_ADDED");
		}
	}

	/**
	 * Inquires the index
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	private String inquireAppointments() throws BusinessObjectException {
		// delegate to business service for fetch processing
		try {

			producerAppointmentLoaSegment = (ProducerAppointmentLoaSegment) getBean("producerAppointmentLoaSegment");
			AppointmentLoaModel requestData = (AppointmentLoaModelImpl) getBean("appointmentLoaModel");
			appointmentRecord = (AppointmentRecord) getBean("appointmentRecord");

			if (apptInd != null && apptInd.equalsIgnoreCase("A"))
				requestData.setMstrCompanyCode(mstrCpyCode);
			else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
				requestData.setMstrCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());

			requestData.setMstrAgentId(mstrAgentId);
			List<AppointmentLoaModel> indexList = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
					.selectListFromAppointmentLoa(requestData,
							(PPlusUserContext) getUserContext());
			for (AppointmentLoaModel row : indexList) {

				AppointmentAuthorization appointmentAuthorizationObj = (AppointmentAuthorization) getBean("appointmentAuthorization");
				appointmentAuthorizationObj.setStateCode(row.getStateCode());
				appointmentAuthorizationObj.setStatutoryCompanyCode(row
						.getStatCompanyCode());
				appointmentAuthorizationObj.setAppointmentType(row
						.getApptType());
				appointmentAuthorizationObj.setLOA(row.getLoaCode());
				appointmentAuthorizationObj.setApptEffectiveDate(row
						.getApptLoaEffDate());
				if (row.getApptLoaTermDate().compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd"))==0)
				{		
					appointmentAuthorizationObj.setApptTermDate(null);
				}
				else{
					appointmentAuthorizationObj.setApptTermDate(row.getApptLoaTermDate());
				}				

				appointmentAuthorizationObj.setApptStatus(row
						.getApptLoaStatus());
				appointmentAuthorizationObj.setCorporateAgentId(row.getCorporateAgentId());
				appointmentAuthorizationObj.setApptLastChgOper(row.getLastChgOperator());
				appointmentAuthorizationObj.setApptLastChgDate(row.getLastChangeDte());
				appointmentAuthorizationObj.setApptUserArea(row.getUserArea());
				appointmentAuthorizationObj.setLoaTermReason(row.getLoaTermReason());
				appointmentAuthorizationObj.setLoaLastChgOper(row.getLastChangeOper());
				appointmentAuthorizationObj.setLoaLastChgDate(row.getLoaLastChangeDte());
				appointmentAuthorizationObj.setLoaUserArea(row.getLoaUserArea());
				appointmentAuthorizationObj.setApptTimestamp(row.getTimeStamp());
				appointmentAuthorizationObj.setLoaTimestamp(row.getLoaTimeStamp());
				appointmentAuthorizationObj.setApptSubmitDate(row.getApptSubmitDate());
				appointmentAuthorizationObj.setApptCompDate(row.getApptCompDate());
				appointmentAuthorizationObj.setApptRequestStatus(row.getApptRequestStatus());

				if (getCheckActive() == true
						&& FacesUtils.getSessionAttribute("selectedTreeChild") == null) {
					//if (row.getApptLoaTermDate().after(new Date()))
						
							 if (row.getApptLoaStatus().equals("A"))
						appointmentAuthorization.add(appointmentAuthorizationObj);
				} else
					appointmentAuthorization.add(appointmentAuthorizationObj);
			}

			if (FacesUtils.getSessionAttribute("selectedTreeChild") != null) {
				String treeString = FacesUtils.getSessionAttribute(
						"selectedTreeChild").toString();

				List<String> str = new ArrayList<String>();
				if (treeString.length() > 1) {
					while (treeString.indexOf("-") != -1) {
						int i = treeString.indexOf("-");
						str.add(treeString.substring(0, i));
						treeString = treeString.substring(i + 1);
					}
				}
				str.add(treeString);

				treeState = str.get(0);
				treeStatCmpy = str.get(2);
				treeLoa = str.get(3);
				treeApptType = str.get(4);
				treeTermDate = str.get(7);

				for (int i = 0; i < indexList.size(); i++) {
					AppointmentLoaModel model=indexList.get(i);
					if (model.getStateCode().trim().equalsIgnoreCase(treeState)
							&& model.getStatCompanyCode().equalsIgnoreCase(
									treeStatCmpy)
							&& model.getLoaCode().equalsIgnoreCase(treeLoa)
							&& model.getApptType().equalsIgnoreCase(
									treeApptType)
							&& DateHelper.toFormattedString(model.getApptLoaTermDate()).equals(treeTermDate)) {
						setAppointmentAuthorizationSelectedRows("AppointmentAuthorization_"
								+ i);
						stateCodeAppt = SelectHelper.setUpSelectItem(getUserContext(), getProducerAppointmentLoaSegment(), "stateCode", getProducerAppointmentLoaSegment().getStateCode());
						producerAppointmentLoaSegment.setStateCode(model.getStateCode());
						producerAppointmentLoaSegment.setStatutoryCompanyCode(model.getStatCompanyCode());
						producerAppointmentLoaSegment.setAppointmentType(model.getApptType());
						producerAppointmentLoaSegment.setAloaCode(model.getLoaCode());
						producerAppointmentLoaSegment.setAloaEffectiveDate(model.getApptLoaEffDate());
						producerAppointmentLoaSegment.setAloaApptStatus(model.getApptLoaStatus());
						producerAppointmentLoaSegment.setAloaTerminationDate(model.getApptLoaTermDate());
						producerAppointmentLoaSegment.setAloaTerminationReason(model.getLoaTermReason());
						producerAppointmentLoaSegment.setUserArea(model.getLoaUserArea());

						producerAppointmentLoaSegment.setLastChangeDate(model.getLoaLastChangeDte());
						producerAppointmentLoaSegment.setLastChangeOperator(model.getLastChangeOper());
						producerAppointmentLoaSegment.setApptSubmitDate(model.getApptSubmitDate());
						producerAppointmentLoaSegment.setApptCompDate(model.getApptCompDate());
						producerAppointmentLoaSegment.setApptRequestStatus(model.getApptRequestStatus());

						appointmentRecord = (AppointmentRecord) getBean("appointmentRecord");
						appointmentRecord.setCorporateAgentId(model.getCorporateAgentId());
						appointmentRecord.setUserArea(model.getUserArea());
						appointmentRecord.setLastChangeDate(model.getLastChangeDte());
						appointmentRecord.setLastChangeOperator(model.getLastChgOperator());
						timeStampAppt = model.getTimeStamp();
						timeStampApptLoa=model.getLoaTimeStamp();
					}
				}
				setOperation("UPDATE");
				FacesUtils.setSessionAttribute("selectedTreeChild", null);
			}

		} catch (Exception e) {
			e.printStackTrace();
			String message = e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}
		return "success";
	}

	private String getAppointmentIndicator() {
		CompModel compModel = (CompModel) getBean("compModel");
		compModel.setCompanyCd(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());
		try {
			compModel = getAuthorizationAppointmentService().getAppointmentIndicator((PPlusUserContext) getUserContext(), compModel);
			if (compModel != null) {
				return compModel.getApptInd();
			}
		} catch (DataAccessException e) {
			FacesUtils.addErrorMessage(e.getMessage());
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}

		return null;
	}

	/**
	 * Inquires the Details fields
	 * 
	 * @param <TimeStamp>
	 * @param appointmentAuthorization
	 * @return
	 * @throws BusinessObjectException
	 */
	public <TimeStamp> String fetchDetails(
			AppointmentAuthorization appointmentAuthorization)
					throws BusinessObjectException {
		// delegate to business service for fetch processing
		stateCodeAppt = SelectHelper.setUpSelectItem(getUserContext(), getProducerAppointmentLoaSegment(), "stateCode", getProducerAppointmentLoaSegment().getStateCode());
		producerAppointmentLoaSegment.setStateCode(appointmentAuthorization.getStateCode());
		producerAppointmentLoaSegment.setStatutoryCompanyCode(appointmentAuthorization.getStatutoryCompanyCode());
		producerAppointmentLoaSegment.setAppointmentType(appointmentAuthorization.getAppointmentType());
		producerAppointmentLoaSegment.setAloaCode(appointmentAuthorization.getLOA());
		apptLoaList = SelectHelper.setUpSelectItem(getUserContext(), getProducerAppointmentLoaSegment(), "aloaCode", getProducerAppointmentLoaSegment().getAloaCode());
		producerAppointmentLoaSegment.setAloaEffectiveDate(appointmentAuthorization.getApptEffectiveDate());
		producerAppointmentLoaSegment.setAloaApptStatus(appointmentAuthorization.getApptStatus());
		producerAppointmentLoaSegment.setAloaTerminationDate(getAppointmentAuthorizationSelectedObject().getApptTermDate());
		producerAppointmentLoaSegment.setAloaTerminationReason(appointmentAuthorization.getLoaTermReason());
		producerAppointmentLoaSegment.setUserArea(appointmentAuthorization.getLoaUserArea());
		producerAppointmentLoaSegment.setLastChangeDate(appointmentAuthorization.getLoaLastChgDate());
		producerAppointmentLoaSegment.setLastChangeOperator(appointmentAuthorization.getLoaLastChgOper());
		producerAppointmentLoaSegment.setApptSubmitDate(appointmentAuthorization.getApptSubmitDate());
		producerAppointmentLoaSegment.setApptCompDate(appointmentAuthorization.getApptCompDate());
		producerAppointmentLoaSegment.setApptRequestStatus(appointmentAuthorization.getApptRequestStatus());

		appointmentRecord = (AppointmentRecord) getBean("appointmentRecord");
		appointmentRecord.setCorporateAgentId(appointmentAuthorization.getCorporateAgentId());
		appointmentRecord.setUserArea(appointmentAuthorization.getApptUserArea());
		appointmentRecord.setLastChangeDate(appointmentAuthorization.getApptLastChgDate());
		appointmentRecord.setLastChangeOperator(appointmentAuthorization.getApptLastChgOper());
		timeStampAppt = appointmentAuthorization.getApptTimestamp();
		timeStampApptLoa=appointmentAuthorization.getLoaTimestamp();

		LicenseModel licData = (LicenseModelImpl) getBean("licenseModel");
		licData.setMstrCompanyCode(mstrCpyCode);
		licData.setMstrAgentId(mstrAgentId);
		licData.setStateCode(producerAppointmentLoaSegment.getStateCode());
		licData.setLicenseType(producerAppointmentLoaSegment.getAppointmentType());

		try {
			LicenseModel licModel = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
					.getPrimaryLicense(licData,
							(PPlusUserContext) getUserContext());
			if(licModel!=null){
				appointmentRecord.setCorporateAgentLicenseNo(licModel.getLicenseNumber());
			}
		} catch (BusinessException e) {
			serviceResult="fail";
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} 

		return "success";
	}

	/**
	 * Invoked when the selected row is changed
	 * 
	 * @param event
	 * @throws ServiceManagerException
	 * @throws BusinessException
	 */
	public void appointmentAuthorizationSelectedRowChanged(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {
		
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}

			if (getAppointmentAuthorizationSelectedObject() != null){
				setOperation("UPDATE");
				fetchDetails(getAppointmentAuthorizationSelectedObject());
				setTerminatedCaFc("");
				setUpdateCaFc("");

				//checks if the appointment is terminated with CA or FC
				if(getAppointmentAuthorizationSelectedObject().getApptTermDate()!=null){//checks if the record is terminated
					ApptloaModel requestData = (ApptloaModelImpl) getBean("apptloaModel");
					if (apptInd != null && apptInd.equalsIgnoreCase("A"))
						requestData.setMstrCompanyCode(mstrCpyCode);
					else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
						requestData.setMstrCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());

					requestData.setMstrAgentId(mstrAgentId);
					requestData
					.setStateCode(getAppointmentAuthorizationSelectedObject()
							.getStateCode());
					requestData
					.setStatCompanyCode(getAppointmentAuthorizationSelectedObject()
							.getStatutoryCompanyCode());
					requestData
					.setApptType(getAppointmentAuthorizationSelectedObject()
							.getAppointmentType());
					requestData.setLoaCode(getAppointmentAuthorizationSelectedObject().getLOA());

					requestData.setApptLoaTermDt(getAppointmentAuthorizationSelectedObject().getApptTermDate());
					ApptloaModel apptloaModel = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
							.getApptloaDetails(requestData,
									(PPlusUserContext) getUserContext());

					if(apptloaModel!=null)
						if(apptloaModel.getLoaTermReason().equalsIgnoreCase("CA")||apptloaModel.getLoaTermReason().equalsIgnoreCase("FC"))
							setTerminatedCaFc("yes");
				}

				//checks if the producer is terminated with CA or FC 
				PPlusUserContext context = (PPlusUserContext) getUserContext();
				Producer producer = context.getCurrentProducer();
				AprModel requestAPR = (AprModelImpl) getBean("aprModel");
				requestAPR.setCompanyCode(producer.getCompanyCode());
				requestAPR.setAgentId(DAOUtils.getJustifiedString(producer
						.getProducerId().trim().toUpperCase(), 10));
				AprModel aprModel = getAuthorizationAppointmentService().inquireAPRByCompanyCodeAgentId(requestAPR, (PPlusUserContext) getUserContext());
				if(aprModel.getTermReasonCode().equalsIgnoreCase("CA")||aprModel.getTermReasonCode().equalsIgnoreCase("FC"))
				{
					setTerminatedCaFc("yes");
				}
				//Checks if the license is terminated with CA or FC
				List<LicloaModel> licloaList = getLoaList();

				for(int i=0;i<licloaList.size();i++)
				{	
					if(licloaList.get(i).getTermLoaReason().equalsIgnoreCase("CA")||licloaList.get(i).getTermLoaReason().equalsIgnoreCase("FC"))
						setTerminatedCaFc("yes");
				}

				//Checks if the agreement is terminated with CA orFC
				AcrModel acrMod = (AcrModel)getBean("acrModel");
				acrMod.init(getUserContext());

				acrMod.setAgentId(DAOUtils.getJustifiedString(producer
						.getProducerId().trim().toUpperCase(), 10));
				acrMod.setCompanyCode(getUserContext().getCompanyCode());

				List<AcrModel> acrRecords=getAuthorizationAppointmentService().selectListFromACR(acrMod, getUserContext());
				for(int i=0;i<acrRecords.size();i++)
				{
					if(acrRecords.get(i).getTerminationReason().equalsIgnoreCase("CA")||acrRecords.get(i).getTerminationReason().equalsIgnoreCase("FC"))
						setTerminatedCaFc("yes");
				}
			}

			FacesContext
			.getCurrentInstance()
			.getApplication()
			.getNavigationHandler()
			.handleNavigation(FacesContext.getCurrentInstance(), null, null);

			FacesContext.getCurrentInstance().renderResponse();
		}
	}

	/**
	 * Adds the appointment and calls addLoa function to add Loa
	 * 
	 * @return
	 */
	private void addAppointment() throws Exception {

		// delegate to business service for add processing
		if(!getAction().equalsIgnoreCase("B")){
			appointmentRecord.setMstrAgentId(mstrAgentId);
			appointmentRecord.setMstrCompanyCode(mstrCpyCode);
			appointmentRecord.setStateCode(producerAppointmentLoaSegment
					.getStateCode());
			appointmentRecord
			.setStatutoryCompanyCode(producerAppointmentLoaSegment
					.getStatutoryCompanyCode());
			appointmentRecord.setAppointmentType(producerAppointmentLoaSegment
					.getAppointmentType());
			appointmentRecord.setRecordType("APPT");

			if (action.equalsIgnoreCase("A")&&(!producerAppointmentLoaSegment
					.getAppointmentType().equalsIgnoreCase("S"))) {
				apptLoa = getLoaList();

				for (int i = 0; i < apptLoa.size(); i++){
					ProducerAppointmentLoaSegment	 appointmentLOA = (ProducerAppointmentLoaSegment) getBean("producerAppointmentLoaSegment");
					appointmentLOA.setMstrCompanyCode(mstrCpyCode);
					appointmentLOA.setMstrAgentId(mstrAgentId);
					appointmentLOA.setStateCode(producerAppointmentLoaSegment.getStateCode());
					appointmentLOA.setStatutoryCompanyCode(producerAppointmentLoaSegment.getStatutoryCompanyCode());
					appointmentLOA.setAppointmentType(producerAppointmentLoaSegment.getAppointmentType());
					appointmentLOA.setAloaTerminationDate(DateHelper.parseDate9s(
							"99999999", "yyyyMMdd"));
					appointmentLOA.setUserArea(producerAppointmentLoaSegment.getUserArea());
					appointmentLOA.setAloaEffectiveDate(producerAppointmentLoaSegment.getAloaEffectiveDate());
					appointmentLOA.setAloaApptStatus(producerAppointmentLoaSegment.getAloaApptStatus());
					appointmentLOA.setApptCompDate(producerAppointmentLoaSegment.getApptCompDate());
					appointmentLOA.setApptSubmitDate(producerAppointmentLoaSegment.getApptSubmitDate());
					appointmentLOA.setApptRequestStatus(producerAppointmentLoaSegment.getApptRequestStatus());
					if(apptLoa.get(i).getLicLoaTermDt().after(new Date())){
						appointmentLOA.setAloaCode(apptLoa.get(i)
								.getLicenseLoa());
						appointmentLOA.setRecordType("APPTLOA");
						appointmentLoaList.add(appointmentLOA);
					}
				}
			}
		}
		if(appointmentLoaList.size()==0&&(!producerAppointmentLoaSegment
				.getAppointmentType().equalsIgnoreCase("S")))
		{	
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_loas"));
			serviceResult="fail";
			return;
		}
		ServiceParam param = buildServiceParam();
		getAuthorizationAppointmentService().addAppointments(param,
				appointmentRecord,appointmentLoaList);
		setCaFcStatus("");
		serviceResult="success";
	}

	/**
	 * Adds Loa Records
	 * 
	 * @return
	 */
	private void addLoa() throws Exception {

		// delegate to business service for add processing
		ServiceParam param = buildServiceParam();
		producerAppointmentLoaSegment.setMstrAgentId(mstrAgentId);
		producerAppointmentLoaSegment.setMstrCompanyCode(mstrCpyCode);

		if (action.equalsIgnoreCase("B")) {
			getAuthorizationAppointmentService().addLoas(param,
					producerAppointmentLoaSegment);
		}
		if (action.equalsIgnoreCase("G")) {
			producerAppointmentLoaSegment
			.setStateCode(getAppointmentAuthorizationSelectedObject()
					.getStateCode());
			producerAppointmentLoaSegment
			.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
					.getStatutoryCompanyCode());
			producerAppointmentLoaSegment
			.setAppointmentType(getAppointmentAuthorizationSelectedObject()
					.getAppointmentType());
			producerAppointmentLoaSegment.setAloaTerminationDate(DateHelper.parseDate9s(
					"99999999", "yyyyMMdd"));
			producerAppointmentLoaSegment.setRecordType("APPTLOA");
			getAuthorizationAppointmentService().addLoas(param,
					producerAppointmentLoaSegment);
		}
		// transaction processed successfully
		serviceResult="success";
	}

	/**
	 * Updates the appointment
	 * 
	 * @return
	 */
	private void updateAppointment() throws Exception {

		ServiceParam param = buildServiceParam();
		appointmentRecord.setMstrAgentId(mstrAgentId);
		appointmentRecord.setMstrCompanyCode(mstrCpyCode);
		appointmentRecord
		.setStateCode(getAppointmentAuthorizationSelectedObject()
				.getStateCode());
		appointmentRecord
		.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
				.getStatutoryCompanyCode());
		appointmentRecord
		.setAppointmentType(getAppointmentAuthorizationSelectedObject()
				.getAppointmentType());
		appointmentRecord.setTimeStamp(format(timeStampAppt, timeStampAppt.getNanos()));
		appointmentRecord.setRecordType("APPT");
		getAuthorizationAppointmentService().updateAppointments(param,
				appointmentRecord,appointmentLoaList);

		serviceResult="success";
	}

	/**
	 * Updates an loa Record
	 * 
	 * @return
	 */
	private void updateLoa() throws Exception {

		ServiceParam param = buildServiceParam();
		// setting record's old value
		producerAppointmentLoaSegment.setOldMstrAgentId(mstrAgentId);
		producerAppointmentLoaSegment.setOldMstrCompanyCode(mstrCpyCode);
		producerAppointmentLoaSegment
		.setOldStateCode(getAppointmentAuthorizationSelectedObject()
				.getStateCode());
		producerAppointmentLoaSegment
		.setOldStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
				.getStatutoryCompanyCode());
		producerAppointmentLoaSegment
		.setOldAppointmentType(getAppointmentAuthorizationSelectedObject()
				.getAppointmentType());
		producerAppointmentLoaSegment
		.setOldAloaCode(getAppointmentAuthorizationSelectedObject()
				.getLOA());
		if(getAppointmentAuthorizationSelectedObject()
				.getApptTermDate()==null)
			producerAppointmentLoaSegment
			.setOldAloaTerminationDate(DateHelper
					.parseDate9s("99999999", "yyyyMMdd"));
		else
			producerAppointmentLoaSegment
			.setOldAloaTerminationDate(getAppointmentAuthorizationSelectedObject()
					.getApptTermDate());

		// setting record's new value
		producerAppointmentLoaSegment.setMstrAgentId(mstrAgentId);
		producerAppointmentLoaSegment.setMstrCompanyCode(mstrCpyCode);
		producerAppointmentLoaSegment
		.setStateCode(getAppointmentAuthorizationSelectedObject()
				.getStateCode());
		producerAppointmentLoaSegment
		.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
				.getStatutoryCompanyCode());
		producerAppointmentLoaSegment
		.setAppointmentType(getAppointmentAuthorizationSelectedObject()
				.getAppointmentType());
		producerAppointmentLoaSegment
		.setAloaCode(getAppointmentAuthorizationSelectedObject()
				.getLOA());
		if (producerAppointmentLoaSegment.getAloaTerminationDate() == null)
			producerAppointmentLoaSegment.setAloaTerminationDate(DateHelper.parseDate9s(
					"99999999", "yyyyMMdd"));
		producerAppointmentLoaSegment.setTimeStamp(format(timeStampApptLoa, timeStampApptLoa.getNanos()));
		producerAppointmentLoaSegment.setRecordType("APPTLOA");
		if(producerAppointmentLoaSegment.getAloaApptStatus().equalsIgnoreCase("A")){
			producerAppointmentLoaSegment.setAloaTerminationDate(DateHelper.parseDate9s(
					"99999999", "yyyyMMdd"));
			producerAppointmentLoaSegment.setAloaTerminationReason("");
		}
		getAuthorizationAppointmentService().updateLoas(param,
				producerAppointmentLoaSegment);
		producerAppointmentLoaSegment.setMstrAgentId(mstrAgentId);
		setCaFcStatus("");
		setTerminatedCaFc("");
		setUpdateCaFc("");
		serviceResult="success";
	}

	/**
	 * Terminates t he appointment and the associated loa's
	 * 
	 * @return
	 */
	private String terminateAppointment() {
		try {

			ServiceParam param = buildServiceParam();
			ApptloaModel requestData = (ApptloaModelImpl) getBean("apptloaModel");
			requestData.setMstrAgentId(mstrAgentId);

			if (apptInd != null && apptInd.equalsIgnoreCase("A"))
				requestData.setMstrCompanyCode(mstrCpyCode);
			else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
				requestData.setMstrCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());

			requestData
			.setStateCode(getAppointmentAuthorizationSelectedObject()
					.getStateCode());
			requestData
			.setStatCompanyCode(getAppointmentAuthorizationSelectedObject()
					.getStatutoryCompanyCode());
			requestData.setApptType(getAppointmentAuthorizationSelectedObject()
					.getAppointmentType());
			// Inquires the number of loas corresponding to a particular appointment

			List<ApptloaModel> loaList = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
					.getAppointmentIndex(requestData,
							(PPlusUserContext) getUserContext());

			for (ApptloaModel loa : loaList) {
				if (loa.getApptLoaStatus().equalsIgnoreCase("A")&& (loa.getApptLoaEffDt().equals(producerAppointmentLoaSegment.getAloaTerminationDate()) || loa.getApptLoaEffDt().before(producerAppointmentLoaSegment.getAloaTerminationDate()))) {

					ApptloaModel requestDataAppt = (ApptloaModelImpl) getBean("apptloaModel");

					if (apptInd != null && apptInd.equalsIgnoreCase("A"))
						requestDataAppt.setMstrCompanyCode(mstrCpyCode);
					else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
						requestDataAppt.setMstrCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());

					requestDataAppt.setMstrAgentId(mstrAgentId);
					requestDataAppt
					.setStateCode(getAppointmentAuthorizationSelectedObject()
							.getStateCode());
					requestDataAppt
					.setStatCompanyCode(getAppointmentAuthorizationSelectedObject()
							.getStatutoryCompanyCode());
					requestDataAppt
					.setApptType(getAppointmentAuthorizationSelectedObject()
							.getAppointmentType());
					requestDataAppt.setLoaCode(loa.getLoaCode());
					requestDataAppt.setApptLoaTermDt(DateHelper.parseDate9s(
							"99999999", "yyyyMMdd"));
					//fetching details to the loa record to fetch the timestamp
					ApptloaModel apptloaModel = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
							.getApptloaDetails(requestDataAppt,
									(PPlusUserContext) getUserContext());
					ProducerAppointmentLoaSegment	 appointmentLOA = (ProducerAppointmentLoaSegment) getBean("producerAppointmentLoaSegment");

					appointmentLOA.setMstrAgentId(mstrAgentId);
					appointmentLOA.setMstrCompanyCode(mstrCpyCode);
					appointmentLOA
					.setStateCode(getAppointmentAuthorizationSelectedObject()
							.getStateCode());
					appointmentLOA
					.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
							.getStatutoryCompanyCode());
					appointmentLOA
					.setAppointmentType(getAppointmentAuthorizationSelectedObject()
							.getAppointmentType());
					appointmentLOA.setAloaCode(loa.getLoaCode());
					appointmentLOA.setAloaApptStatus("T");
					appointmentLOA.setTimeStamp(format(apptloaModel.getTimeStamp(), apptloaModel.getTimeStamp().getNanos()));
					appointmentLOA.setRecordType("APPTLOA");

					appointmentLOA.setAloaTerminationDate(producerAppointmentLoaSegment.getAloaTerminationDate());
					appointmentLOA.setAloaTerminationReason(producerAppointmentLoaSegment.getAloaTerminationReason());
					appointmentLOA.setAloaEffectiveDate(apptloaModel.getApptLoaEffDt());
					appointmentLOA.setUserArea(producerAppointmentLoaSegment.getUserArea());
					// setting record's old value
					appointmentLOA.setOldMstrAgentId(mstrAgentId);
					appointmentLOA.setOldMstrCompanyCode(mstrCpyCode);
					appointmentLOA
					.setOldStateCode(getAppointmentAuthorizationSelectedObject()
							.getStateCode());
					appointmentLOA
					.setOldStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
							.getStatutoryCompanyCode());
					appointmentLOA
					.setOldAppointmentType(getAppointmentAuthorizationSelectedObject()
							.getAppointmentType());
					appointmentLOA.setOldAloaCode(loa.getLoaCode());
					appointmentLOA.setOldAloaTerminationDate(DateHelper
							.parseDate9s("99999999", "yyyyMMdd"));

					appointmentLoaList.add(appointmentLOA);
				}
			}

			//Checking if there is any change in the Appointment record.
			ApptModel requestApptData = (ApptModelImpl) getBean("apptModel");

			if (apptInd != null && apptInd.equalsIgnoreCase("A"))
				requestApptData.setMstrCompanyCode(mstrCpyCode);
			else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
				requestApptData.setMstrCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());

			requestApptData.setMstrAgentId(mstrAgentId);
			requestApptData.setStateCode(getAppointmentAuthorizationSelectedObject()
					.getStateCode());
			requestApptData.setStatCompanyCode(getAppointmentAuthorizationSelectedObject()
					.getStatutoryCompanyCode());
			requestApptData.setApptType(getAppointmentAuthorizationSelectedObject()
					.getAppointmentType());
			ApptModel apptModel = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
					.getApptDetails(requestApptData,
							(PPlusUserContext) getUserContext());
			String comments=apptModel.getUserArea();

			//updating appointment
			appointmentRecord.setMstrAgentId(mstrAgentId);
			appointmentRecord.setMstrCompanyCode(mstrCpyCode);
			appointmentRecord
			.setStateCode(getAppointmentAuthorizationSelectedObject()
					.getStateCode());
			appointmentRecord
			.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
					.getStatutoryCompanyCode());
			appointmentRecord
			.setAppointmentType(getAppointmentAuthorizationSelectedObject()
					.getAppointmentType());
			appointmentRecord.setTimeStamp(format(timeStampAppt, timeStampAppt.getNanos()));
			appointmentRecord.setRecordType("APPT");

			producerAppointmentLoaSegment.setApptSubmitDate(getAppointmentAuthorizationSelectedObject().getApptSubmitDate());
			producerAppointmentLoaSegment.setApptCompDate(getAppointmentAuthorizationSelectedObject().getApptCompDate());
			producerAppointmentLoaSegment.setApptRequestStatus(getAppointmentAuthorizationSelectedObject().getApptRequestStatus());

			//Service call
			if(!comments.equalsIgnoreCase(appointmentRecord.getUserArea()))
				getAuthorizationAppointmentService().updateAppointments(param,
						appointmentRecord,appointmentLoaList);
			else
				getAuthorizationAppointmentService().updateAppointments(param,appointmentLoaList);

			serviceResult="success";

		} catch (ServiceManagerException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			saveMessages();
			serviceResult="fail";
			return "failure";
		} catch (BusinessException e) {
			serviceResult="fail";
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (Exception e) {
			serviceResult="fail";
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}
		return "success";
	}

	/**
	 * Terminates an loa
	 * 
	 * @return
	 */
	private String terminateLoa() {
		try {
			// setting record's old value
			producerAppointmentLoaSegment.setOldMstrAgentId(mstrAgentId);
			producerAppointmentLoaSegment.setOldMstrCompanyCode(mstrCpyCode);
			producerAppointmentLoaSegment
			.setOldStateCode(getAppointmentAuthorizationSelectedObject()
					.getStateCode());
			producerAppointmentLoaSegment
			.setOldStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
					.getStatutoryCompanyCode());
			producerAppointmentLoaSegment
			.setOldAppointmentType(getAppointmentAuthorizationSelectedObject()
					.getAppointmentType());
			producerAppointmentLoaSegment
			.setOldAloaCode(getAppointmentAuthorizationSelectedObject()
					.getLOA());
			if(getAppointmentAuthorizationSelectedObject()
					.getApptTermDate()==null)
				producerAppointmentLoaSegment

				.setOldAloaTerminationDate(DateHelper
						.parseDate9s("99999999", "yyyyMMdd"));
			else
				producerAppointmentLoaSegment
				.setOldAloaTerminationDate(getAppointmentAuthorizationSelectedObject()
						.getApptTermDate());
			// setting new values
			ServiceParam param = buildServiceParam();
			producerAppointmentLoaSegment.setMstrAgentId(mstrAgentId);
			producerAppointmentLoaSegment.setMstrCompanyCode(mstrCpyCode);
			producerAppointmentLoaSegment
			.setStateCode(getAppointmentAuthorizationSelectedObject()
					.getStateCode());
			producerAppointmentLoaSegment
			.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
					.getStatutoryCompanyCode());
			producerAppointmentLoaSegment
			.setAppointmentType(getAppointmentAuthorizationSelectedObject()
					.getAppointmentType());
			producerAppointmentLoaSegment
			.setAloaCode(getAppointmentAuthorizationSelectedObject()
					.getLOA());
			producerAppointmentLoaSegment.setAloaApptStatus("T");
			producerAppointmentLoaSegment.setTimeStamp(format(timeStampApptLoa, timeStampApptLoa.getNanos()));

			producerAppointmentLoaSegment.setRecordType("APPTLOA");
			getAuthorizationAppointmentService().updateLoas(param,
					producerAppointmentLoaSegment);

			serviceResult="success";
		} catch (ServiceManagerException e) {
			serviceResult="fail";
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (BusinessException e) {
			serviceResult="fail";
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (Exception e) {
			serviceResult="fail";
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}
		return "success";
	}

	/**
	 * Deletes the selected appointment
	 * 
	 * @return
	 */
	private String deleteAppointment() {
		try {
			ServiceParam param = buildServiceParam();

			appointmentRecord.setMstrAgentId(mstrAgentId);
			appointmentRecord.setMstrCompanyCode(mstrCpyCode);
			appointmentRecord
			.setStateCode(getAppointmentAuthorizationSelectedObject()
					.getStateCode());
			appointmentRecord
			.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
					.getStatutoryCompanyCode());
			appointmentRecord
			.setAppointmentType(getAppointmentAuthorizationSelectedObject()
					.getAppointmentType());

			appointmentRecord.setRecordType("APPT");
			getAuthorizationAppointmentService().deleteAppointments(param,
					appointmentRecord);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			serviceResult="success";
		} catch (BusinessException e) {
			serviceResult="fail";
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (Exception e) {
			serviceResult="fail";
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}
		return "success";
	}

	/**
	 * Deletes the Loas
	 * 
	 * @return
	 */
	private void deleteLoa() throws Exception {
		// delegate to business service for update processing
		ApptloaModel requestData = (ApptloaModelImpl) getBean("apptloaModel");
		ServiceParam param = buildServiceParam();

		if (apptInd != null && apptInd.equalsIgnoreCase("A"))
			requestData.setMstrCompanyCode(mstrCpyCode);
		else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
			requestData.setMstrCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());

		requestData.setMstrAgentId(mstrAgentId);
		requestData.setStateCode(getAppointmentAuthorizationSelectedObject()
				.getStateCode());
		requestData
		.setStatCompanyCode(getAppointmentAuthorizationSelectedObject()
				.getStatutoryCompanyCode());
		requestData.setApptType(getAppointmentAuthorizationSelectedObject()
				.getAppointmentType());

		// Inquires the number of loas corresponding to a particular
		// appointment
		List<ApptloaModel> loasList = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
				.getAppointmentIndex(requestData,
						(PPlusUserContext) getUserContext());

		producerAppointmentLoaSegment.setMstrAgentId(mstrAgentId);
		producerAppointmentLoaSegment.setMstrCompanyCode(mstrCpyCode);
		producerAppointmentLoaSegment
		.setStateCode(getAppointmentAuthorizationSelectedObject()
				.getStateCode());
		producerAppointmentLoaSegment
		.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
				.getStatutoryCompanyCode());
		producerAppointmentLoaSegment
		.setAppointmentType(getAppointmentAuthorizationSelectedObject()
				.getAppointmentType());
		producerAppointmentLoaSegment
		.setAloaCode(getAppointmentAuthorizationSelectedObject()
				.getLOA());
		if(getAppointmentAuthorizationSelectedObject()
				.getApptTermDate()==null)
			producerAppointmentLoaSegment
			.setAloaTerminationDate(DateHelper
					.parseDate9s("99999999", "yyyyMMdd"));
		else
			producerAppointmentLoaSegment
			.setAloaTerminationDate(getAppointmentAuthorizationSelectedObject()
					.getApptTermDate());
		producerAppointmentLoaSegment.setRecordType("APPTLOA");
		if (loasList.size() > 1 && getAction().equalsIgnoreCase("I")) {
			getAuthorizationAppointmentService().deleteLoas(
					producerAppointmentLoaSegment, param);
		} else if (loasList.size() == 1 && getAction().equalsIgnoreCase("I")){
			FacesUtils
			.addErrorMessage("Appointment should have atleast one loa");
			serviceResult="fail";
			return;
		}
		serviceResult="success";
	}
	/**
	 * Formats the time stamp
	 * @param date
	 * @return
	 */
	private String format(Date date , int nanos) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-HH.mm.ss");
		String[] zeroes={"0","0","0","0","0","0"};
		String zeroesString="";
		char [] nanoSec=(date.toString().substring(date.toString().lastIndexOf(".")+1)).toCharArray();
		for(int i=0;i<nanoSec.length;i++)
			zeroes[i]=(nanoSec[i]+"").trim();
		for (int i=0;i<zeroes.length;i++)
			zeroesString+=zeroes[i];
		return dateFormat.format(date) +  "."+ zeroesString.trim();

	}

	/**
	 * Invoked when Add Loa button is clicked
	 * 
	 * @return
	 */
	public String processAdd() {

		if (producerAppointmentLoaSegment.getAppointmentType().equalsIgnoreCase("S")||(getAppointmentAuthorizationSelectedObject()!=null&&
				getAppointmentAuthorizationSelectedObject().getAppointmentType().equalsIgnoreCase("S"))){

			FacesUtils.addErrorMessage("action", errorUtil
					.getMessage("act_not_allowed"));
		}
		if(FacesUtils.hasErrorMessages())
			return "fail";
		setOperation("ADD_SPECIFIC_LOA");
		List<LicloaModel> licList = getLoaList();
		List<String> apptLoaList = new ArrayList<String>();
		for (int i = 0; i < licList.size(); i++)
			if(apptLoa.get(i).getLicLoaTermDt().after(new Date()))
				apptLoaList.add(licList.get(i).getLicenseLoa());
		if(modalApptLoa!=null)
			modalApptLoa.clear();
		modalApptLoa = SelectHelper.setUpSelectItem(apptLoaList);
		setEffectiveDate(new Date());
		loaStatus=true;
		return "success";
	}

	/**
	 * Validates the user input
	 * 
	 * @return
	 * @throws BusinessException
	 */
	private Boolean validate() throws BusinessException {


		if (producerAppointmentLoaSegment.getAloaApptStatus().equalsIgnoreCase("T")) {

			if (action.equalsIgnoreCase("A")
					|| action.equalsIgnoreCase("B")) {
				FacesUtils.addErrorMessage(
						"producerAppointmentLoaSegmentAloaApptStatus", errorUtil
						.getMessage("C231"));
			}
		}

		if (producerAppointmentLoaSegment.getAloaApptStatus().equalsIgnoreCase("T")) {
			if (producerAppointmentLoaSegment.getAloaTerminationDate() == null) {
				FacesUtils.addErrorMessage(
						"producerAppointmentLoaSegmentAloaTerminationDate",
						errorUtil.getMessage("C067"));
			}
		}

		if (producerAppointmentLoaSegment.getAloaApptStatus().equalsIgnoreCase("T")) {
			if (producerAppointmentLoaSegment.getAloaTerminationReason().trim()
					.length() == 0) {
				FacesUtils.addErrorMessage(
						"producerAppointmentLoaSegmentAloaTerminationReason",
						errorUtil.getMessage("C755"));
			}
		}

		if(action.equalsIgnoreCase("E")||action.equalsIgnoreCase("F"))
		{
			if (producerAppointmentLoaSegment.getAloaTerminationReason().trim()
					.length() == 0) {
				FacesUtils.addErrorMessage(
						"producerAppointmentLoaSegmentAloaTerminationReason",
						errorUtil.getMessage("C755"));
			}
			if (producerAppointmentLoaSegment.getAloaTerminationDate() == null) {
				FacesUtils.addErrorMessage(
						"producerAppointmentLoaSegmentAloaTerminationDate",
						errorUtil.getMessage("C067"));
			}
		}

		if (producerAppointmentLoaSegment.getAloaTerminationDate() != null
				&& producerAppointmentLoaSegment.getAloaEffectiveDate() != null) {
			if (producerAppointmentLoaSegment.getAloaTerminationDate().before(
					producerAppointmentLoaSegment.getAloaEffectiveDate())) {
				FacesUtils.addErrorMessage(
						"producerAppointmentLoaSegmentAloaTerminationDate",
						errorUtil.getMessage("C071"));
			}
		}

		if (getAction().equalsIgnoreCase("A")
				|| (getAction().equalsIgnoreCase("B")&&speceficLoaStatus==false)) {
			if (producerAppointmentLoaSegment.getStateCode() == null
					|| producerAppointmentLoaSegment.getStateCode().trim().length() == 0) {
				FacesUtils.addErrorMessage("producerAppointmentLoaSegmentStateCode",
						errorUtil.getMessage("no_state"));

			}
			if ((getAction().equalsIgnoreCase("A")
					|| (getAction().equalsIgnoreCase("B")&&speceficLoaStatus==false))&&!(ans.equalsIgnoreCase("yes"))) {
				PPlusUserContext context = (PPlusUserContext) getUserContext();
				Producer producer = context.getCurrentProducer();
				AprModel requestData = (AprModelImpl) getBean("aprModel");
				requestData.setCompanyCode(producer.getCompanyCode());
				requestData.setAgentId(DAOUtils.getJustifiedString(producer
						.getProducerId().trim().toUpperCase(), 10));
				AprModel aprModel = getAuthorizationAppointmentService().inquireAPRByCompanyCodeAgentId(requestData, (PPlusUserContext) getUserContext());
				if(aprModel.getTermReasonCode().equalsIgnoreCase("CA")||aprModel.getTermReasonCode().equalsIgnoreCase("FC"))
				{
					setCaFcStatus("CA");
				}

				List<LicloaModel> licloaList = getLoaList();
				for(int i=0;i<licloaList.size();i++)
				{	
					if(licloaList.get(i).getTermLoaReason().equalsIgnoreCase("CA")||licloaList.get(i).getTermLoaReason().equalsIgnoreCase("FC"))
						setCaFcStatus("CA");
				}

				AcrModel acrMod = (AcrModel)getBean("acrModel");
				acrMod.init(getUserContext());

				acrMod.setAgentId(DAOUtils.getJustifiedString(producer
						.getProducerId().trim().toUpperCase(), 10));
				acrMod.setCompanyCode(getUserContext().getCompanyCode());

				List<AcrModel> acrRecords=getAuthorizationAppointmentService().selectListFromACR(acrMod, getUserContext());
				for(int i=0;i<acrRecords.size();i++)
				{
					if(acrRecords.get(i).getTerminationReason().equalsIgnoreCase("CA")||acrRecords.get(i).getTerminationReason().equalsIgnoreCase("FC"))
						setCaFcStatus("CA");
				}
			}


			if (producerAppointmentLoaSegment.getAppointmentType() == null
					|| producerAppointmentLoaSegment.getAppointmentType().trim()
					.length() == 0) {
				FacesUtils.addErrorMessage(
						"producerAppointmentLoaSegmentAppointmentType", errorUtil
						.getMessage("no_appt"));
			}
		}
		if (getAction().equalsIgnoreCase("A")
				|| (getAction().equalsIgnoreCase("B")&&speceficLoaStatus==false)
				|| getAction().equalsIgnoreCase("D")) {
			if (producerAppointmentLoaSegment.getAloaApptStatus() == null
					|| producerAppointmentLoaSegment.getAloaApptStatus().trim().length() == 0) {
				FacesUtils.addErrorMessage(
						"producerAppointmentLoaSegmentAloaApptStatus", errorUtil
						.getMessage("no_status"));
			}
		}
		if(getAction().equalsIgnoreCase("G")){
			if(getStatus()== null||getStatus().trim().length()==0)
				FacesUtils.addErrorMessage(
						"status", errorUtil
						.getMessage("no_status"));
		}
		if (getAction().equalsIgnoreCase("A") || getAction().equalsIgnoreCase("B"))
			if (producerAppointmentLoaSegment.getAloaEffectiveDate() == null) {
				FacesUtils.addErrorMessage("producerAppointmentLoaSegmentAloaEffectiveDate",
						errorUtil.getMessage("no_eff_date"));
			}
		if ((getAction().equalsIgnoreCase("G")))
			if (getEffectiveDate() == null) {
				FacesUtils.addErrorMessage("effectiveDate",
						errorUtil.getMessage("no_eff_date"));
			}


		if (getAction().equalsIgnoreCase("F"))
			if (getAppointmentAuthorizationSelectedObject().getApptStatus()
					.equalsIgnoreCase("T"))
				FacesUtils.addErrorMessage("actionField", errorUtil
						.getMessage("act_not_allowed"));

		if(getAction().equalsIgnoreCase("E")&&!getAppointmentAuthorizationSelectedObject().getAppointmentType().equalsIgnoreCase("S"))
		{	
			ApptloaModel requestData = (ApptloaModelImpl) getBean("apptloaModel");
			if (apptInd != null && apptInd.equalsIgnoreCase("A"))
				requestData.setMstrCompanyCode(mstrCpyCode);
			else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
				requestData.setMstrCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());

			requestData.setMstrAgentId(mstrAgentId);
			requestData.setStateCode(getAppointmentAuthorizationSelectedObject().getStateCode());
			requestData.setStatCompanyCode(getAppointmentAuthorizationSelectedObject().getStatutoryCompanyCode());
			requestData.setApptType(getAppointmentAuthorizationSelectedObject().getAppointmentType());
			List<ApptloaModel> indexList = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
					.getAppointmentIndex(requestData,
							(PPlusUserContext) getUserContext());
			int check=0;
			for(int i=0;i<indexList.size();i++)
			{
				if(!indexList.get(i).getApptLoaStatus().equalsIgnoreCase("T"))
					check++;
			}
			if(check==0)

				FacesUtils.addErrorMessage("actionField", errorUtil
						.getMessage("act_not_allowed"));	
		}
		
		if(producerAppointmentLoaSegment.getAloaEffectiveDate() != null && (getAction().equalsIgnoreCase("A") ||(getAction().equalsIgnoreCase("B")&&speceficLoaStatus==false))){
			TobdoModel tobdoModel = (TobdoModel) getBean("tobdoModel");
			tobdoModel.setCompanyCode(mstrCpyCode);
			tobdoModel.setStateCode(producerAppointmentLoaSegment.getStateCode());

			// Inquires the number of loas corresponding to a particular
			// appointment

			List<TobdoModel> tobdoList = ((AuthorizationAppointmentService) getService("authorizationAppointmentService")).getTobdoDetails(tobdoModel, getUserContext());
			if(tobdoList.size() == 0)
			{
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_row_found"));

			}

			for(int i=0; i<tobdoList.size();i++)
			{
				if(tobdoList.get(i).getApptReqmtsInd().equalsIgnoreCase("2"))
				{
					if(tobdoList.get(i).getEffectiveDate().before(producerAppointmentLoaSegment.getAloaEffectiveDate()))
					{
						ApplicationEnvironmentBean environment = ApplicationEnvironmentBean.getEnvironment();
						String str1 = ""; 
						str1 = 	str1.concat(environment.getHighValueChar()+"");
						PPlusUserContext context = (PPlusUserContext) getUserContext();
						Producer producer = context.getCurrentProducer();
						AprModel request = (AprModel)getBean("aprModel");
						request.setCompanyCode(producer.getCompanyCode());
						request.setAgentId(DAOUtils.getJustifiedString(producer.getProducerId(),10));
						AprModel aprModel = (AprModel)getAuthorizationAppointmentService().inquireAPRByCompanyCodeAgentId(request, getUserContext());
						if(tobdoList.get(i).getPayNameCode().equalsIgnoreCase(str1))
						{
							FacesUtils.addErrorMessage(errorUtil.getMessage("appt_nt_reqd"));

						}
						else if(tobdoList.get(i).getPayNameCode().equalsIgnoreCase(aprModel.getPayNameCode()))
						{
							FacesUtils.addErrorMessage(errorUtil.getMessage("appt_nt_reqd"));

						}
					}
				}
			}
		}
		if (getAction().equalsIgnoreCase("A")
				|| (getAction().equalsIgnoreCase("B")&&speceficLoaStatus==false)) {
			ApptModel requestApptData = (ApptModelImpl) getBean("apptModel");

			if (apptInd != null && apptInd.equalsIgnoreCase("A"))
				requestApptData.setMstrCompanyCode(mstrCpyCode);
			else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
				requestApptData.setMstrCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());

			requestApptData.setMstrAgentId(mstrAgentId);
			requestApptData.setStateCode(producerAppointmentLoaSegment.getStateCode());
			requestApptData.setStatCompanyCode(producerAppointmentLoaSegment
					.getStatutoryCompanyCode());
			requestApptData.setApptType(producerAppointmentLoaSegment
					.getAppointmentType());
			ApptModel apptModel = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
					.getApptDetails(requestApptData,
							(PPlusUserContext) getUserContext());
			if (apptModel != null) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("C126"));
			}

			LicenseModel licData = (LicenseModelImpl) getBean("licenseModel");
			licData.setMstrCompanyCode(mstrCpyCode);
			licData.setMstrAgentId(mstrAgentId);
			licData.setStateCode(producerAppointmentLoaSegment.getStateCode());
			licData.setLicenseType(producerAppointmentLoaSegment.getAppointmentType());

			LicenseModel licModel = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
					.getPrimaryLicense(licData,
							(PPlusUserContext) getUserContext());
			if (licModel.getLicExpirationDte() != null && producerAppointmentLoaSegment.getAloaEffectiveDate() != null) 
			{
				if (getAction().equalsIgnoreCase("A")&& producerAppointmentLoaSegment.getAloaEffectiveDate().after(
						licModel.getLicExpirationDte())) {
					FacesUtils.addInfoMessage(
							"producerAppointmentLoaSegmentAloaEffectiveDate", errorUtil
							.getMessage("effDate_termDate"));
				}
			}
		}

		if((getAction().equalsIgnoreCase("B") || getAction().equalsIgnoreCase("G"))&& getLoaCode() == null){
			FacesUtils.addErrorMessage("loaCode", errorUtil.getMessage("no_loas"));
		}else if (getAction().equalsIgnoreCase("B")
				|| getAction().equalsIgnoreCase("G")) {

			ApptloaModel requestData = (ApptloaModelImpl) getBean("apptloaModel");
			if (getAction().equalsIgnoreCase("G")) {
				if (apptInd != null && apptInd.equalsIgnoreCase("A"))
					requestData.setMstrCompanyCode(mstrCpyCode);
				else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
					requestData.setMstrCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());

				requestData.setMstrAgentId(mstrAgentId);
				requestData
				.setStateCode(getAppointmentAuthorizationSelectedObject()
						.getStateCode());
				requestData
				.setStatCompanyCode(getAppointmentAuthorizationSelectedObject()
						.getStatutoryCompanyCode());
				requestData
				.setApptType(getAppointmentAuthorizationSelectedObject()
						.getAppointmentType());
				///////////////////////
				requestData.setLoaCode(getLoaCode());
				////////////////////////////////////
				try {
					requestData.setApptLoaTermDt(DateHelper.parseDate9s(
							"99999999", "yyyyMMdd"));
				} catch (ParseException e1) {
					e1.printStackTrace();
					String message =  e1.getMessage();
					FacesUtils.addInfoMessage(message);
				}// send default date i.e.checking for unterminated loa
			} else if (getAction().equalsIgnoreCase("B")&&speceficLoaStatus==false) {

				if (apptInd != null && apptInd.equalsIgnoreCase("A"))
					requestData.setMstrCompanyCode(mstrCpyCode);
				else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
					requestData.setMstrCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());

				requestData.setMstrAgentId(mstrAgentId);
				requestData.setStateCode(producerAppointmentLoaSegment.getStateCode());
				requestData.setStatCompanyCode(producerAppointmentLoaSegment
						.getStatutoryCompanyCode());
				requestData.setApptType(producerAppointmentLoaSegment
						.getAppointmentType());
				requestData.setLoaCode(getLoaCode());
				try {
					requestData.setApptLoaTermDt(DateHelper.parseDate9s(
							"99999999", "yyyyMMdd"));
				} catch (ParseException e1) {
					e1.printStackTrace();
					String message =e1.getMessage();
					FacesUtils.addInfoMessage(message);
				}
			}

			else if (getAction().equalsIgnoreCase("B")&&speceficLoaStatus==true) {

				if (apptInd != null && apptInd.equalsIgnoreCase("A"))
					requestData.setMstrCompanyCode(mstrCpyCode);
				else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
					requestData.setMstrCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());

				requestData.setMstrAgentId(mstrAgentId);
				requestData.setStateCode(stateCode_Specific_Loa);
				requestData.setStatCompanyCode(statCompnyCode_Specefic_Loa);
				requestData.setApptType(apptType_Specefic_Loa);
				requestData.setLoaCode(getLoaCode());
				try {
					requestData.setApptLoaTermDt(DateHelper.parseDate9s(
							"99999999", "yyyyMMdd"));
				} catch (ParseException e1) {
					e1.printStackTrace();
					String message =e1.getMessage();
					FacesUtils.addInfoMessage(message);
				}
			}

			ApptloaModel apptloaModel = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
					.getApptloaDetails(requestData,
							(PPlusUserContext) getUserContext());
			if (apptloaModel != null&&action.equalsIgnoreCase("B")) {
				if (apptloaModel.getApptLoaTermDt().after(
						producerAppointmentLoaSegment.getAloaEffectiveDate())
						|| apptloaModel.getApptLoaTermDt().equals(
								producerAppointmentLoaSegment.getAloaEffectiveDate())) {
					FacesUtils.addErrorMessage("Overlapping Dates");

				}
				else
					FacesUtils.addErrorMessage("producerAppointmentLoaSegmentAloaCode",
							errorUtil.getMessage("CC20"));

			}
			if (apptloaModel != null&&action.equalsIgnoreCase("G")) {
				if (apptloaModel.getApptLoaTermDt().after(
						getEffectiveDate())
						|| apptloaModel.getApptLoaTermDt().equals(
								getEffectiveDate())) {
					FacesUtils.addErrorMessage("Overlapping Dates");
				}
				else 
					FacesUtils.addErrorMessage("loaCode",
							errorUtil.getMessage("CC20"));

			}

		}

		if (action.equalsIgnoreCase("A") || action.equalsIgnoreCase("B")) {
			if (producerAppointmentLoaSegment.getAppointmentType().equalsIgnoreCase("B")
					|| producerAppointmentLoaSegment.getAppointmentType()
					.equalsIgnoreCase("C")) {
				FacesUtils.addErrorMessage(
						"producerAppointmentLoaSegmentAppointmentType", errorUtil
						.getMessage("appt_not_allowed"));

			}
		}

		// Validations for Subsidiary Appointment and Corporate/Firm Tax ID
		if (action.equalsIgnoreCase("A") || action.equalsIgnoreCase("B")) {

			if (producerAppointmentLoaSegment.getAppointmentType().equalsIgnoreCase("S")) {
				if (appointmentRecord.getCorporateAgentId() == null
						|| appointmentRecord.getCorporateAgentId().trim().equals("")) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_corp_firm_tax_id"));
				}
			}

			if (producerAppointmentLoaSegment.getAppointmentType().equalsIgnoreCase("S")
					&& appointmentRecord.getCorporateAgentId() != null
					&& !appointmentRecord.getCorporateAgentId().trim().equals("")) {

				ApptModel apptModel = (ApptModel) getBean("apptModel");
				if (apptInd != null && apptInd.equalsIgnoreCase("A"))
					apptModel.setMstrCompanyCode(mstrCpyCode);
				else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
					apptModel.setMstrCompanyCode(
							((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());

				apptModel.setMstrAgentId(DAOUtils
						.getJustifiedString(appointmentRecord.getCorporateAgentId().trim().toUpperCase(), 10));
				apptModel.setStateCode(producerAppointmentLoaSegment.getStateCode());
				apptModel.setStatCompanyCode(producerAppointmentLoaSegment.getStatutoryCompanyCode());

				List<ApptModel> apptList = ((AuthorizationAppointmentService) getService(
						"authorizationAppointmentService")).getAppointmentList(apptModel, (PPlusUserContext) getUserContext());

				if (apptList == null || apptList.size() == 0)
					FacesUtils.addErrorMessage(errorUtil.getMessage("corp_firm_tax_id_not_exist"));
				else if (apptList.size() > 0) {
					apptModel = apptList.get(0);
					if (apptModel.getApptType() == null || !apptModel.getApptType().equalsIgnoreCase("F"))
						FacesUtils.addErrorMessage(errorUtil.getMessage("corp_firm_tax_id_not_exist"));
				}
			}
		} // End Validations for Subsidiary Appointment and Corporate/Firm Tax ID

		validateStatus=FacesUtils.hasErrorMessages();
		return FacesUtils.hasErrorMessages();
	}

	/*
	 * A.Add Appointment and All LOAs B.Add Appointment and Specific LOAS
	 * C.Update Appointment Record D.Update LOA Record E.Terminate Appointment
	 * F.Terminate LOA Record G.Add LOA Record H.Delete Appointment Record
	 * I.Delete LOA Record
	 */
	/**
	 * Submits the transaction according to the action selected
	 */
	public String processSubmit() {
		try {
			if (!validate()) {
				if(getCaFcStatus().equalsIgnoreCase("CA")){
					return "failure";
				}
				if (getAction().equalsIgnoreCase("A")) {
					appointmentLoaList.clear();
					addAppointment();
				} else if (getAction().equalsIgnoreCase("B")) {
					//setOperation("ADD SPECIFIC LOA");
					addAppointment();
				} else if (getAction().equalsIgnoreCase("C")) {
					updateAppointment();
				} else if (getAction().equalsIgnoreCase("D")) {
					if(getTerminatedCaFc().equalsIgnoreCase("yes")){
						if(!updateCaFc.equalsIgnoreCase("no"))
							updateLoa();
					}
					else
						updateLoa();
				} else if (getAction().equalsIgnoreCase("E")) {
					appointmentLoaList.clear();
					terminateAppointment();
				} else if (getAction().equalsIgnoreCase("F")) {
					terminateLoa();
				} else if (getAction().equalsIgnoreCase("H")) {
					if(confirm.equalsIgnoreCase("yes")){
						deleteAppointment();
						setConfirm("");
					}
					else
						serviceResult="fail";

				} else if (getAction().equalsIgnoreCase("I")) {
					if(confirm.equalsIgnoreCase("yes")){
						deleteLoa();
						setConfirm("");
					}
					else
						serviceResult="fail";
				} else if (getAction().equalsIgnoreCase("J")) {
					appointmentLoaList.clear();
					getNiprAppts();
				}
			}
			if(!getAction().equalsIgnoreCase("J")) {
			setConfirm("");
			if(serviceResult.equalsIgnoreCase("success")&&!ans.equalsIgnoreCase("yes")){
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("AuthorizationAppointmentBackingBean");
				setInitialized(false);	
			}
			else if(serviceResult.equalsIgnoreCase("success")&&ans.equalsIgnoreCase("yes")){
				setAns("");
				return "success";
			}
			else 
				return "failure";
			}

		} catch (BusinessException e1) {
			e1.printStackTrace();
			String message = e1.getMessages().get(0).getCode() +":"
					+ e1.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}
		return "success";

	}

	/**
	 * Cancels a transacction and resets the bean
	 * 
	 * @return
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("AuthorizationAppointmentBackingBean");

		return "APPOINTMENTS";
	}

	public void onTermReasonChange(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getAction().equalsIgnoreCase("D"))
			if (event.getOldValue().toString().equalsIgnoreCase("CA")
					|| event.getOldValue().toString().equalsIgnoreCase("FC"))
				FacesUtils.addErrorMessage("Producer terminated for cause");
		event.getNewValue();
		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null,
				"APPOINTMENTS");
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * invoked when the Action seleted is changed
	 * 
	 * @param event
	 * @throws BusinessObjectException 
	 */
	public void onActionChange(ValueChangeEvent event) throws BusinessObjectException {

		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (event.getNewValue() != null
				&& !event.getNewValue().toString().trim().equalsIgnoreCase("")) {
			if((!getAction().equalsIgnoreCase("A")) && (!getAction().equalsIgnoreCase("B")))
			{	if(getAppointmentAuthorizationSelectedObject()!=null)
				producerAppointmentLoaSegment.setAloaTerminationDate(getAppointmentAuthorizationSelectedObject().getApptTermDate());
			}

			speceficLoaStatus=false;
			loaStatus=false;

			if (getAction().equalsIgnoreCase("G")
					&& getAppointmentAuthorizationSelectedObject() != null) {
				setOperation("ADD_SPECIFIC_LOA");
				List<LicloaModel> licList = getLoaList();
				List<String> apptLoaList = new ArrayList<String>();
				for (int i = 0; i < licList.size(); i++)
					if(apptLoa.get(i).getLicLoaTermDt().after(new Date()))
						apptLoaList.add(licList.get(i).getLicenseLoa());
				if(modalApptLoa!=null)
					modalApptLoa.clear();
				modalApptLoa = SelectHelper.setUpSelectItem(apptLoaList);
				setEffectiveDate(new Date());
			}
			//populating state Code DropDown

			if(getAction().equalsIgnoreCase("A")||getAction().equalsIgnoreCase("B"))
			{
				getLicenseState();
				try {
					producerAppointmentLoaSegment.setStateCode("");
					producerAppointmentLoaSegment.setStatutoryCompanyCode("");
					producerAppointmentLoaSegment.setAppointmentType("");
					producerAppointmentLoaSegment.setAloaCode("");
					//producerAppointmentLoaSegment.setAloaEffectiveDate(new Date(System.currentTimeMillis()));
					producerAppointmentLoaSegment.setAloaApptStatus("");
					appointmentRecord.setCorporateAgentId("");
					producerAppointmentLoaSegment.setAloaTerminationDate(null);
					producerAppointmentLoaSegment.setAloaTerminationReason("");
					appointmentRecord.setCorporateAgentLicenseNo("");
					setResident("");
					appointmentRecord.setUserArea("");
					producerAppointmentLoaSegment.setUserArea("");
					appointmentRecord.setLastChangeOperator("");
					producerAppointmentLoaSegment.setLastChangeOperator("");
					appointmentRecord.setLastChangeDate(null);
					producerAppointmentLoaSegment.setLastChangeDate(null);
					producerAppointmentLoaSegment.setApptCompDate(null);
					producerAppointmentLoaSegment.setApptSubmitDate(null);
					producerAppointmentLoaSegment.setApptRequestStatus("");
					setAppointmentAuthorizationSelectedRows("");
				} catch (BusinessObjectException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if(getAction().equalsIgnoreCase("A")){
				operation = "ADD_ALL_LOA";
			}
			if(getAction().equalsIgnoreCase("E")||getAction().equalsIgnoreCase("F"))
			{
				producerAppointmentLoaSegment.setAloaTerminationDate(new Date(System.currentTimeMillis()));
			}

			if ( getAction().equalsIgnoreCase("C")
					|| getAction().equalsIgnoreCase("D")
					||getAction().equalsIgnoreCase("E")
					|| getAction().equalsIgnoreCase("F")
					|| getAction().equalsIgnoreCase("G")){	
				if (producerAppointmentLoaSegment.getAppointmentType().equalsIgnoreCase("S")||(getAppointmentAuthorizationSelectedObject()!=null&&
						getAppointmentAuthorizationSelectedObject().getAppointmentType().equalsIgnoreCase("S"))){

					FacesUtils.addErrorMessage("action", errorUtil
							.getMessage("act_not_allowed"));
				}
			}
			if (getAction().equalsIgnoreCase("I")){
				if (getAppointmentAuthorizationSelectedObject()!=null&&
						getAppointmentAuthorizationSelectedObject().getAppointmentType().equalsIgnoreCase("S")){
					FacesUtils.addErrorMessage("action", errorUtil
							.getMessage("act_not_allowed"));
				}
			}	
		}
		event.getNewValue();
		FacesContext
		.getCurrentInstance()
		.getApplication()
		.getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);
		FacesContext.getCurrentInstance().renderResponse();
	}

	public void onEffectiveDateChange(ValueChangeEvent event) throws BusinessObjectException {

		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
			return;
		} 
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (event.getNewValue() != null
				&& !event.getNewValue().toString().trim().equalsIgnoreCase("")) {
			if(getAction().equalsIgnoreCase("A") || getAction().equalsIgnoreCase("B"))
			{	
				LicenseModel licRequest = (LicenseModel)getBean("licenseModel");
				licRequest.setMstrCompanyCode(mstrCpyCode);
				licRequest.setMstrAgentId(mstrAgentId);
				try {
					List<LicenseModel> licenseList = getAuthorizationAppointmentService().inquireSelectListFromLICENSE(licRequest,getUserContext());

					List<String> stateList = new ArrayList<String>();
					for (int i = 0; i < licenseList.size(); i++) {
						if (licenseList.get(i).getLicExpirationDte() != null) {
							if (licenseList.get(i).getLicExpirationDte().after((Date) event.getNewValue()))
								if (!stateList.contains(licenseList.get(i).getStateCode()))
									stateList.add(licenseList.get(i).getStateCode());
						}
					}
					stateCodeAppt = SelectHelper.setUpSelectItem(stateList);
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
		}
		event.getNewValue();
		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null,
				null);
		FacesContext.getCurrentInstance().renderResponse();
	}

	public void onCheckActiveChange(ValueChangeEvent event)
			throws BusinessObjectException {

		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (event.getNewValue().toString().equalsIgnoreCase(
				Boolean.toString(true))
				&& event.getOldValue().toString().equalsIgnoreCase(
						Boolean.toString(false))) {
			setCheckActive(true);
			for (int i = 0; i < appointmentAuthorization.size(); i++) {
				appointmentAuthorization
				.remove(appointmentAuthorization.get(i));
				i--;
			}
			inquireAppointments();
		}
		if (event.getNewValue().toString().equalsIgnoreCase(
				Boolean.toString(false))
				&& event.getOldValue().toString().equalsIgnoreCase(
						Boolean.toString(true))) {
			setCheckActive(false);
			for (int i = 0; i < appointmentAuthorization.size(); i++) {
				appointmentAuthorization
				.remove(appointmentAuthorization.get(i));
				i--;
			}
			inquireAppointments();
		}

		event.getNewValue();
		FacesContext
		.getCurrentInstance()
		.getApplication()
		.getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);

		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Populates the loa code dropdown
	 */
	public List<SelectItem> getProducerAppointmentLoaSegmentAloaCodeOptions() {
		List<SelectItem> allowableValues = super.getProducerAppointmentLoaSegmentAloaCodeOptions();
		
		if (apptLoaList == null)
			return (new ArrayList<SelectItem>());
		else {
			TreeMap<String, String> actionMap = new TreeMap<String, String>();
			for (int i = 0; i < apptLoaList.size(); i++) {
				for (int j = 0; j < allowableValues.size(); j++) {
					if (allowableValues.get(j).getValue().equals(apptLoaList.get(i).getValue().toString())) {
						actionMap.put(allowableValues.get(j).getValue().toString(), allowableValues.get(j).getLabel());
					}
				}
			}
			return SelectHelper.setUpSelectItem(actionMap);
		}

	}

	/**
	 * Populates loa dropdown in the modal dialog
	 */
	public List<SelectItem> getLoaCodeOptions() {
		if (modalApptLoa == null)
			return (new ArrayList<SelectItem>());
		else
			return modalApptLoa;
	}

	/**
	 * Populates state code dropdown
	 */
	public List<SelectItem> getProducerAppointmentLoaSegmentStateCodeOptions()
	{	
		List<SelectItem> displayValue=super.getProducerAppointmentLoaSegmentStateCodeOptions();

		displayValue.get(0).getLabel();
		displayValue.get(0).getValue();
		if(stateCodeAppt==null)
			return(new ArrayList<SelectItem>());
		else{
			/*return stateCodeAppt;*/
			TreeMap<String, String> actionMap = new TreeMap<String, String>();
			for(int i=0;i<stateCodeAppt.size();i++)
			{
				for(int j=0;j<displayValue.size();j++){
					if(displayValue.get(j).getValue().equals(stateCodeAppt.get(i).getValue().toString()))
					{
						actionMap.put( displayValue.get(j).getValue().toString(),displayValue.get(j).getLabel());
					}
				}
			}
			return SelectHelper.setUpSelectItem(actionMap);

		}
	}

	private void getLicenseState()
	{
		LicenseModel licRequest = (LicenseModel)getBean("licenseModel");
		licRequest.setMstrCompanyCode(mstrCpyCode);
		licRequest.setMstrAgentId(mstrAgentId);
		try {
			List<LicenseModel> licenseList = getAuthorizationAppointmentService().inquireSelectListFromLICENSE(licRequest,getUserContext());

			List<String> stateList = new ArrayList<String>();
			for (int i = 0; i < licenseList.size(); i++)
				if(licenseList.get(i).getLicExpirationDte() == null || licenseList.get(i).getLicExpirationDte().after(new Date()))
					if(!stateList.contains(licenseList.get(i).getStateCode()))
						stateList.add(licenseList.get(i).getStateCode());

			stateCodeAppt = SelectHelper.setUpSelectItem(stateList);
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

	/**
	 * Retrieves the loa list for a particular state and license type
	 * 
	 * @return
	 */
	public List<LicloaModel> getLoaList() {

		LicloaModel requestData = (LicloaModelImpl) getBean("licloaModel");
		requestData.setMstrAgentId(mstrAgentId);
		requestData.setMstrCompanyCode(mstrCpyCode);
		if(action.equalsIgnoreCase("B")&&speceficLoaStatus==true)
		{
			requestData.setLicenseType(apptType_Specefic_Loa);
			requestData.setStateCode(stateCode_Specific_Loa);
		}
		else
		{
			requestData.setLicenseType(producerAppointmentLoaSegment.getAppointmentType());
			requestData.setStateCode(producerAppointmentLoaSegment.getStateCode());
		}

		try {
			apptLoa = ((AuthorizationAppointmentService) getService("authorizationAppointmentService")).getApptLoaList(requestData, (PPlusUserContext) getUserContext());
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
		return apptLoa;
	}
	/**
	 * Submits the modal dialog
	 * 
	 * @return
	 * @throws BusinessException 
	 * @throws ParseException 
	 */
	public String submitModalDialog() throws  BusinessException, ParseException {
		if(action.equalsIgnoreCase("G"))
		{	
			if(!validate()){
				try
				{
					ServiceParam param = buildServiceParam();

					producerAppointmentLoaSegment.setMstrAgentId(mstrAgentId);
					producerAppointmentLoaSegment.setMstrCompanyCode(mstrCpyCode);
					producerAppointmentLoaSegment
					.setStateCode(getAppointmentAuthorizationSelectedObject()
							.getStateCode());
					producerAppointmentLoaSegment
					.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
							.getStatutoryCompanyCode());
					producerAppointmentLoaSegment
					.setAppointmentType(getAppointmentAuthorizationSelectedObject()
							.getAppointmentType());
					producerAppointmentLoaSegment.setAloaTerminationDate(DateHelper.parseDate9s(
							"99999999", "yyyyMMdd"));

					producerAppointmentLoaSegment.setAloaCode(getLoaCode());
					producerAppointmentLoaSegment.setAloaEffectiveDate(getEffectiveDate());
					producerAppointmentLoaSegment.setAloaApptStatus(getStatus());
					producerAppointmentLoaSegment.setUserArea(getComments());
					producerAppointmentLoaSegment.setRecordType("APPTLOA");

					getAuthorizationAppointmentService().addLoas(param,
							producerAppointmentLoaSegment);
				}
				catch (BusinessException e)
				{
					FacesUtils.addErrorMessages(e);
					saveMessages();
					e.printStackTrace();
					return "failure";
				}
				serviceResult="success";
			}
			else{
				serviceResult="fail";
			}
			if(serviceResult.equalsIgnoreCase("success")){
				FacesUtils.setSessionAttribute("LOA_ADDED", "Y");
				return "ADDAPPTLOA";
			}
			else return "failure";
		}
		else{


			if(!validate()){
				serviceResult="success";
				try {

					if(speceficLoaStatus==false){
						appointmentLoaList.clear();
						appointmentRecord.setMstrAgentId(mstrAgentId);
						appointmentRecord.setMstrCompanyCode(mstrCpyCode);
						appointmentRecord.setStateCode(producerAppointmentLoaSegment
								.getStateCode());
						appointmentRecord
						.setStatutoryCompanyCode(producerAppointmentLoaSegment
								.getStatutoryCompanyCode());
						appointmentRecord.setAppointmentType(producerAppointmentLoaSegment
								.getAppointmentType());
						appointmentRecord.setRecordType("APPT");

					}

					ProducerAppointmentLoaSegment	 appointmentLOA = (ProducerAppointmentLoaSegment) getBean("producerAppointmentLoaSegment");
					appointmentLOA.setMstrAgentId(mstrAgentId);
					appointmentLOA.setMstrCompanyCode(mstrCpyCode);
					appointmentLOA.setAloaApptStatus(getStatus());
					appointmentLOA.setAloaCode(getLoaCode());
					appointmentLOA.setAloaEffectiveDate(getEffectiveDate());
					appointmentLOA.setUserArea(getComments());
					appointmentLOA.setAloaTerminationDate(DateHelper.parseDate9s(		
							"99999999", "yyyyMMdd"));
					appointmentLOA.setStateCode(producerAppointmentLoaSegment.getStateCode());
					appointmentLOA.setStatutoryCompanyCode(producerAppointmentLoaSegment.getStatutoryCompanyCode());
					appointmentLOA.setAppointmentType(producerAppointmentLoaSegment.getAppointmentType());
					appointmentLOA.setRecordType("APPTLOA");

					if(speceficLoaStatus==true){
						appointmentLOA.setStatutoryCompanyCode(statCompnyCode_Specefic_Loa);
						appointmentLOA.setAppointmentType(apptType_Specefic_Loa);
						appointmentLOA.setStateCode(stateCode_Specific_Loa);
					}
					for(int i=0;i<appointmentLoaList.size();i++)
					{
						if(appointmentLoaList.get(i).getStateCode().equalsIgnoreCase(appointmentLOA.getStateCode())
								&&appointmentLoaList.get(i).getStatutoryCompanyCode().equalsIgnoreCase(appointmentLOA.getStatutoryCompanyCode())
								&&appointmentLoaList.get(i).getAloaCode().equalsIgnoreCase(appointmentLOA.getAloaCode())){
							FacesUtils.addErrorMessage("loaCode",
									errorUtil.getMessage("CC20"));
							serviceResult="fail";
						}
					}
					if(serviceResult.equalsIgnoreCase("success"))
						appointmentLoaList.add(appointmentLOA);

					// transaction processed successfully
					setFieldChangeInd(false);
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
			}
			else{
				serviceResult="fail";
				loaStatus=false;
			}
			setOperation("Check");

			if(serviceResult.equalsIgnoreCase("success"))
			{
				if(speceficLoaStatus==false){
					statCompnyCode_Specefic_Loa=producerAppointmentLoaSegment.getStatutoryCompanyCode();
					apptType_Specefic_Loa=producerAppointmentLoaSegment.getAppointmentType();
					stateCode_Specific_Loa=producerAppointmentLoaSegment.getStateCode();
				}
				speceficLoaStatus=true;

				setInitialized(true);

				AppointmentAuthorization appointmentAuthorizationObj = (AppointmentAuthorization) getBean("appointmentAuthorization");
				appointmentAuthorizationObj.setStateCode(stateCode_Specific_Loa);
				appointmentAuthorizationObj.setStatutoryCompanyCode(statCompnyCode_Specefic_Loa);
				appointmentAuthorizationObj.setAppointmentType(apptType_Specefic_Loa);
				appointmentAuthorizationObj.setLOA(getLoaCode());
				appointmentAuthorizationObj.setApptEffectiveDate(getEffectiveDate());
				try {
					appointmentAuthorizationObj.setApptTermDate(DateHelper.parseDate9s(		
							"99999999", "yyyyMMdd"));
				} catch (ParseException e) {
					e.printStackTrace();
				}
				appointmentAuthorizationObj.setApptStatus(getStatus());
				appointmentAuthorization.add(appointmentAuthorizationObj);
				return "success";
			}
			return "failure";
		}
	}

	/**
	 * Resets the Bean when the Modal Dialog is Cancelled
	 * 
	 * @return
	 */
	public String cancelModalDialog() {
		if (speceficLoaStatus == true)
			loaStatus = true;
		else
			loaStatus = false;
		setOperation("Check");
		return "success";
	}

	/**
	 * Invoked on the Click of Export button
	 * @return
	 */
	public String processExport()
	{
		if (!isSubmitAuthority()) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_export_security"));
			return "failure";
		}

		try {
			if(getOperation().equalsIgnoreCase("UPDATE")){
				if(isStateValidForExport()){
					if(updateAfterExportLoa()){
						PPlusUserContext context = (PPlusUserContext) getUserContext();					
						Producer producer = context.getCurrentProducer();
						AprModel requestData = (AprModel)getBean("aprModel");
						requestData.setCompanyCode(producer.getCompanyCode());	
						requestData.setAgentId(DAOUtils.getJustifiedString(producer
								.getProducerId().trim().toUpperCase(), 10));
						AprModel aprModel = (AprModel)getAuthorizationAppointmentService().inquireAPRByCompanyCodeAgentId(requestData, getUserContext());
						if(aprModel!=null){
							AppointmentLoaModel appointmentLoaModelObj= (AppointmentLoaModel) getBean("appointmentLoaModel");

							appointmentLoaModelObj.setCompanyCode(producer.getCompanyCode());
							appointmentLoaModelObj.setAgentId(DAOUtils.getJustifiedString(producer
									.getProducerId().trim().toUpperCase(), 10));
							appointmentLoaModelObj.setMstrAgentId(mstrAgentId);
							
							if (apptInd != null && apptInd.equalsIgnoreCase("A"))
								appointmentLoaModelObj.setMstrCompanyCode(mstrCpyCode);
							else if (apptInd != null && apptInd.equalsIgnoreCase("O"))
								appointmentLoaModelObj.setMstrCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());
							
							appointmentLoaModelObj.setStateCode(getAppointmentAuthorizationSelectedObject().getStateCode());
							appointmentLoaModelObj.setApptType(getAppointmentAuthorizationSelectedObject().getAppointmentType());
							appointmentLoaModelObj.setApptLoaStatus(getAppointmentAuthorizationSelectedObject().getApptStatus());
							appointmentLoaModelObj.setApptLoaEffDate(getAppointmentAuthorizationSelectedObject().getApptEffectiveDate());
							if(getAppointmentAuthorizationSelectedObject().getApptTermDate()!=null && !getAppointmentAuthorizationSelectedObject().getApptTermDate().equals(""))
								appointmentLoaModelObj.setApptLoaTermDate(getAppointmentAuthorizationSelectedObject().getApptTermDate());
							else
								appointmentLoaModelObj.setApptLoaTermDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
							appointmentLoaModelObj.setApptSubmitDate(new Date());
							if(getAppointmentAuthorizationSelectedObject().getLoaTermReason() == null || getAppointmentAuthorizationSelectedObject().getLoaTermReason().trim().length()<= 0)
								appointmentLoaModelObj.setLoaTermReason("");
							else{
								// code for inserting display value of Termination Reason from AVM
								String termReason = getAppointmentAuthorizationSelectedObject().getLoaTermReason();
								List<SelectItem> terminationReasonOptions = getTerminationReasonOptions();
								for (int i = 0; i < terminationReasonOptions.size(); i++) {
									SelectItem selectedEvent = terminationReasonOptions.get(i);
									if (selectedEvent.getValue().equals(termReason)) {
										appointmentLoaModelObj.setLoaTermReason(selectedEvent.getLabel());
										break;
									}
								}
							}
							appointmentLoaModelObj.setApptCompDate(getAppointmentAuthorizationSelectedObject().getApptCompDate());
							appointmentLoaModelObj.setLoaCode(getAppointmentAuthorizationSelectedObject().getLOA());
							appointmentLoaModelObj.setLicenseNumber(appointmentRecord.getCorporateAgentLicenseNo());
							appointmentLoaModelObj.setStatCompanyCode(getAppointmentAuthorizationSelectedObject().getStatutoryCompanyCode());

							//Check if record already exists in APPTEXT
							List<AppointmentLoaModel> appointmentLoaModelList =  ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
									.selectListFromAPPTEXT(appointmentLoaModelObj, context);

							if(appointmentLoaModelList != null && appointmentLoaModelList.size() != 0 ){
								FacesUtils.addErrorMessage("apppointmentLoaRecord",errorUtil.getMessage("apptext_exists"));
							}else{
								((AuthorizationAppointmentService)getService("authorizationAppointmentService")).exportAppointmentData(appointmentLoaModelObj, (PPlusUserContext)getUserContext());
								FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
								FacesUtils.resetManagedBean("AuthorizationAppointmentBackingBean");
							}
						}
					}
				}else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("state_not_valid"));
					return "failure";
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
			return "failure";
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (Exception e) {
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}
		return "success";
	}

	/**
	 * This method checks for valid state before export the record in Extract Table
	 */
	private boolean isStateValidForExport() {
		boolean isValidState = true;
		String stateCode = getAppointmentAuthorizationSelectedObject().getStateCode();

		if ((stateCode != null && stateCode.trim().equalsIgnoreCase("FL"))
				|| (stateCode != null && stateCode.trim().equalsIgnoreCase("MA")))
			isValidState = false;

		return isValidState;
	}

	/**
	 * Updates an loa Record after we export it
	 * 
	 * @return
	 */
	private boolean updateAfterExportLoa() throws Exception {

		ServiceParam param = buildServiceParam();
		// setting record's old value
		producerAppointmentLoaSegment.setOldMstrAgentId(mstrAgentId);
		producerAppointmentLoaSegment.setOldMstrCompanyCode(mstrCpyCode);
		producerAppointmentLoaSegment
		.setOldStateCode(getAppointmentAuthorizationSelectedObject()
				.getStateCode());
		producerAppointmentLoaSegment
		.setOldStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
				.getStatutoryCompanyCode());
		producerAppointmentLoaSegment
		.setOldAppointmentType(getAppointmentAuthorizationSelectedObject()
				.getAppointmentType());
		producerAppointmentLoaSegment
		.setOldAloaCode(getAppointmentAuthorizationSelectedObject()
				.getLOA());
		if(getAppointmentAuthorizationSelectedObject()
				.getApptTermDate()==null)
			producerAppointmentLoaSegment
			.setOldAloaTerminationDate(DateHelper
					.parseDate9s("99999999", "yyyyMMdd"));
		else
			producerAppointmentLoaSegment
			.setOldAloaTerminationDate(getAppointmentAuthorizationSelectedObject()
					.getApptTermDate());

		if (getAppointmentAuthorizationSelectedObject().getLoaTermReason() != null)
			producerAppointmentLoaSegment.setAloaTerminationReason(getAppointmentAuthorizationSelectedObject().getLoaTermReason());		

		// setting record's new value
		producerAppointmentLoaSegment.setMstrAgentId(mstrAgentId);
		producerAppointmentLoaSegment.setMstrCompanyCode(mstrCpyCode);
		producerAppointmentLoaSegment
		.setStateCode(getAppointmentAuthorizationSelectedObject()
				.getStateCode());
		producerAppointmentLoaSegment
		.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
				.getStatutoryCompanyCode());
		producerAppointmentLoaSegment
		.setAppointmentType(getAppointmentAuthorizationSelectedObject()
				.getAppointmentType());
		producerAppointmentLoaSegment
		.setAloaCode(getAppointmentAuthorizationSelectedObject()
				.getLOA());	

		producerAppointmentLoaSegment.setTimeStamp(format(timeStampApptLoa, timeStampApptLoa.getNanos()));
		producerAppointmentLoaSegment.setRecordType("APPTLOA");
		producerAppointmentLoaSegment.setAloaApptStatus(getAppointmentAuthorizationSelectedObject()
				.getApptStatus());
		if (getAppointmentAuthorizationSelectedObject().getApptTermDate() == null)
			producerAppointmentLoaSegment
			.setAloaTerminationDate(DateHelper
					.parseDate9s("99999999", "yyyyMMdd"));
		else
			producerAppointmentLoaSegment
			.setAloaTerminationDate(getAppointmentAuthorizationSelectedObject()
					.getApptTermDate());
		producerAppointmentLoaSegment.setApptRequestStatus(PENDING_REQUEST_STATUS);
		producerAppointmentLoaSegment.setApptSubmitDate(new Date());
		getAuthorizationAppointmentService().updateLoas(param,
				producerAppointmentLoaSegment);
		producerAppointmentLoaSegment.setMstrAgentId(mstrAgentId);
		setCaFcStatus("");
		setTerminatedCaFc("");
		setUpdateCaFc("");
		return true;
	}

	@Override
	public String generateExcelFileToExportAppointmentAuthorizationData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("ProducerAppointment");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Producer Appointment Data.xlsx");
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
		columnNames.add("State");
		columnNames.add("Statutory Company");
		columnNames.add("Appointment Type");
		columnNames.add("LOA");
		columnNames.add("Status");
		columnNames.add("Effective Date");
		columnNames.add("Term Date");
		columnNames.add("Request Status");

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

		List<AppointmentAuthorization> appointmentAuthorization = getAppointmentAuthorizationTableModel();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < appointmentAuthorization.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "LicenseStateCode", appointmentAuthorization.get(i).getStateCode()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "StatCompanyCode", appointmentAuthorization.get(i).getStatutoryCompanyCode()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "LicenseType", appointmentAuthorization.get(i).getAppointmentType()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "LobCode", appointmentAuthorization.get(i).getLOA()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "LicenseStatus", appointmentAuthorization.get(i).getApptStatus()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(appointmentAuthorization.get(i).getApptEffectiveDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(appointmentAuthorization.get(i).getApptTermDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "AppointmentRequestStatus", appointmentAuthorization.get(i).getApptRequestStatus()).toUpperCase());
		}
	}

	public List getAppointmentAuthorizationTableModel()
	{	
		List valuesBO = getAppointmentAuthorization();

		// Build a new list so sorting doesn't affect business object.
		appointmentAuthorizationTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			appointmentAuthorizationTableModel.add(valuesBO.get(i));
		}

		// Sort list
		appointmentAuthorizationSorter.sort(appointmentAuthorizationTableModel);

		return appointmentAuthorizationTableModel;
	}
	
	//ENH1382
		public void getNiprAppts() throws Exception{
		
			fetchNIPRXMLFromDBInAppt();
		}
		
		 String status;
		 String state;
		 String appteffdate;
		 Date appteffdate1;
		 String cocode;
		 String pplusapptloa;
		 String statcompcode;
		 String statcompname;
		 String loatypecode;
		 ArrayList<String> loatypecodelist = new ArrayList<String>();
		 ArrayList<String> loatypelist = new ArrayList<String>();
		 String loatype;
		 String state2;
		 String loastatus1;
		 ArrayList<String> loastatus1list = new ArrayList<String>();
		 int sucessMsg = 0;
		 int failuerMsg = 0;
		 int totalCount = 0;
		 
		public void fetchNIPRXMLFromDBInAppt () throws Exception
		{
			List<NiprModel> NiprModelObj = null;
			Producer p = ((PPlusUserContext) getUserContext()).getCurrentProducer();
			String NIPRXmlFromDB = "";
			// NiprModel niprModel = (NiprModel)getBean("niprModel");
			// niprModel.setNpnNumber(p.getNationalProdNo().toUpperCase());
			p.getNationalProdNo().toUpperCase();
			try {
				NiprModelObj = getAuthorizationAppointmentService().selectListXmlDataFromNipr(getUserContext(),
						p.getNationalProdNo().toUpperCase());
			} catch (Exception e) {
				e.printStackTrace();
			}
			Set<NiprModel> NiprModelObj1 = NiprModelObj.stream().collect(Collectors.toSet());
			if (NiprModelObj.isEmpty()) {
				FacesUtils.addErrorMessage("This Tax ID is not assosiated with NIPR.");
				return;
			} else {
				for (NiprModel NiprModelObjSet : NiprModelObj1) {
					if (NiprModelObjSet.getXmlData() != null && !NiprModelObjSet.getXmlData().isEmpty()) {
						NIPRXmlFromDB = NiprModelObjSet.getXmlData();
					}
				}
			}
			if (NIPRXmlFromDB.equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage("No NIPR Appointments present in the database for this Producer ID.");
				return;
			}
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

			////
			NodeList nList = docc.getElementsByTagName("LICENSE_INFORMATION");
			for (int temp1 = 0; temp1 < nList.getLength(); temp1++) {
				Node nNode1 = nList.item(temp1);
				if (nNode1.getNodeType() == Node.ELEMENT_NODE) {
					Node eElement = (Node) nNode1;
					NodeList nListt = ((org.w3c.dom.Element) eElement).getElementsByTagName("STATE");
					for (int temp11 = 0; temp11 < nListt.getLength(); temp11++) {
						Node nNode11 = nListt.item(temp11);
						if (nNode11.getNodeType() == Node.ELEMENT_NODE) {
							Node eElement3 = (Node) nNode11;
							state2 = ((org.w3c.dom.Element) eElement3).getAttributeNode("NAME").getNodeValue();

							NodeList nListtt = ((org.w3c.dom.Element) eElement3).getElementsByTagName("LICENSE");
							for (int temp = 0; temp < nListtt.getLength(); temp++) {
								Node nNode111 = nListtt.item(temp);
								if (nNode111.getNodeType() == Node.ELEMENT_NODE) {
									Node eElement4 = (Node) nNode111;
									NodeList nList2 = ((org.w3c.dom.Element) eElement4).getElementsByTagName("DETAILS");
									for (int temp22 = 0; temp22 < nList2.getLength(); temp22++) {
										Node nNode22 = nList2.item(temp22);
										if (nNode22.getNodeType() == Node.ELEMENT_NODE) {
											Node eElement22 = (Node) nNode22;
											NodeList nList22 = ((org.w3c.dom.Element) eElement22)
													.getElementsByTagName("DETAIL");

											for (int temp2 = 0; temp2 < nList22.getLength(); temp2++) {
												Node nNode2 = nList22.item(temp2);
												if (nNode2.getNodeType() == Node.ELEMENT_NODE) {
													Node eElement2 = (Node) nNode2;
													loastatus1 = ((org.w3c.dom.Element) eElement2)
															.getElementsByTagName("STATUS").item(0).getTextContent();
													if (loastatus1.equalsIgnoreCase("Active")) {
														loastatus1 = "A";
													} else {
														loastatus1 = "T";
													}
													loastatus1list.add(loastatus1);
													loatypecode = ((org.w3c.dom.Element) eElement2)
															.getElementsByTagName("LOA_CODE").item(0).getTextContent();

													loatype = ((org.w3c.dom.Element) eElement2)
															.getElementsByTagName("LOA").item(0).getTextContent();

													loatypecodelist.add(loatypecode);
												}
											}
											// for (int q = 0; q < loastatus1list.size(); q++) {
											for (int i = 0; i < loatypecodelist.size(); i++) {
												String loa = "";
												try {

													NiprLoa niprLoa = getAuthorizationAppointmentService()
															.selectDataFromNiprLoa(getUserContext(),
																	loatypecodelist.get(i));
													if (niprLoa != null) {
														if (loatypecodelist.get(i)
																.equalsIgnoreCase(niprLoa.getLicLoaCode().toString())) {
															loatype = niprLoa.getPplusLicLoa();
															loatypelist.add(loatype);
														}

													}
												} catch (Exception e) {
													System.out.println("SQLException " + e);
												}

											}
											////
											List<NiprAppointment> niprAppt = null;
											NodeList nList222 = ((org.w3c.dom.Element) eElement3)
													.getElementsByTagName("APPOINTMENT_INFORMATION");
											for (int temp21 = 0; temp21 < nList222.getLength(); temp21++) {
												Node nNode2 = nList222.item(temp21);
												if (nNode2.getNodeType() == Node.ELEMENT_NODE) {
													Node eElement21 = (Node) nNode2;
													NodeList nList23 = ((org.w3c.dom.Element) eElement21)
															.getElementsByTagName("APPOINTMENT");
													for (int temp2 = 0; temp2 < nList23.getLength(); temp2++) {
														Node nNode211 = nList23.item(temp2);
														if (nNode211.getNodeType() == Node.ELEMENT_NODE) {
															Node eElement2 = (Node) nNode211;
															String statCompCode = ((org.w3c.dom.Element) eElement2)
																	.getElementsByTagName("COCODE").item(0)
																	.getTextContent();
															status = ((org.w3c.dom.Element) eElement2)
																	.getElementsByTagName("STATUS").item(0)
																	.getTextContent();
															appteffdate = ((org.w3c.dom.Element) eElement2)
																	.getElementsByTagName("STATUS_REASON_DATE").item(0)
																	.getTextContent();
															appteffdate1 = new SimpleDateFormat("MM/dd/yyyy")
																	.parse(appteffdate);

															/*
															 * String loaCode = ((org.w3c.dom.Element) eElement2)
															 * .getElementsByTagName("LOA_CODE").item(0)
															 * .getTextContent();
															 */

															niprAppt = getAuthorizationAppointmentService()
																	.selectDataFromNiprApptmnt(getUserContext(),
																			statCompCode);
															Set<NiprAppointment> niprAppt1 = niprAppt.stream()
																	.collect(Collectors.toSet());

															if (niprAppt1 != null) {
																for (NiprAppointment NiprApptObjSet : niprAppt1) {
																	statcompcode = NiprApptObjSet
																			.getStatutoryCompanyCode();
																	statcompname = NiprApptObjSet
																			.getStatutoryCompanyName();
																}
															}
														}
													}
													if (!niprAppt.isEmpty()
															&& (status.length() != 0 && (status.charAt(0) == 'A'))) {
														appointmentRecord.setMstrAgentId(mstrAgentId);
														appointmentRecord.setMstrCompanyCode(mstrCpyCode);
														appointmentRecord.setStateCode(state2);
														appointmentRecord.setStatutoryCompanyCode(statcompcode);
														appointmentRecord.setAppointmentType("I");
														appointmentRecord.setRecordType("APPT");
														for (int i = 0; i < loatypecodelist.size(); i++) {
															NiprLoa niprLoa = getAuthorizationAppointmentService()
																	.selectDataFromNiprLoa(getUserContext(),
																			loatypecodelist.get(i));
															if (niprLoa != null) {
																try {
																	ProducerAppointmentLoaSegment appointmentLOA = (ProducerAppointmentLoaSegment) getBean(
																			"producerAppointmentLoaSegment");
																	appointmentLOA.setMstrAgentId(mstrAgentId);
																	appointmentLOA.setMstrCompanyCode(mstrCpyCode);
																	appointmentLOA.setStateCode(state2);
																	appointmentLOA
																			.setStatutoryCompanyCode(statcompcode);
																	appointmentLOA.setAppointmentType("I");
																	appointmentLOA
																			.setAloaCode(niprLoa.getPplusLicLoa());
																	appointmentLOA.setAloaApptStatus("A");
																	String timeStamp = new SimpleDateFormat(
																			"yyyy.MM.dd.HH.mm.ss")
																					.format(new java.util.Date());
																	appointmentLOA.setTimeStamp(timeStamp);
																	appointmentLOA.setRecordType("APPTLOA");
																	appointmentLOA.setAloaTerminationDate(DateHelper
																			.parseDate9s("99999999", "yyyyMMdd"));
																	appointmentLOA.setAloaTerminationReason(
																			producerAppointmentLoaSegment
																					.getAloaTerminationReason());
																	appointmentLOA.setAloaEffectiveDate(appteffdate1);
																	appointmentLOA
																			.setUserArea(getUserContext().getUserId());

																	appointmentLoaList.add(appointmentLOA);
																} catch (BusinessObjectException e) {
																	e.printStackTrace();
																}
															}

														}
														addNiprAppointment();
														appointmentLoaList.clear();
														loatypecodelist.clear();
														loatypelist.clear();
													} else {
														appointmentLoaList.clear();
													}

													// }
													// }

												}
											}
										}
									}
								}
							}
						}
					}
				}
			}
			
			  totalCount = sucessMsg + failuerMsg; 
			  FacesUtils.addErrorMessage("Total " + totalCount + ": Transactions succeeded -  " + sucessMsg +
			  " and Transactions Failed - " + failuerMsg); 
			  sucessMsg = 0; failuerMsg = 0;
			 
		}
		
		private void addNiprAppointment() throws Exception {
			try {
				ServiceParam param = buildServiceParam();
				getAuthorizationAppointmentService().addAppointments(param, appointmentRecord, appointmentLoaList);
				setCaFcStatus("");
				//serviceResult = "success";
				sucessMsg = sucessMsg + 1;
				setInitialized(false);
				// FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			} catch (BusinessException e) {
				//serviceResult = "fail";
				//saveMessages();
				failuerMsg = failuerMsg + 1;
				//setInitialized(true);
			} catch (Exception e) {
				e.printStackTrace();
				failuerMsg = failuerMsg + 1;
				//setInitialized(true);
				//saveMessages();
			}

		}
}
