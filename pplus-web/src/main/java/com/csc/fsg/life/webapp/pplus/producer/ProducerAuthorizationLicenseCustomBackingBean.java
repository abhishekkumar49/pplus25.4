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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;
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

import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.avm.RulesManagerAvmImpl;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.config.ApplicationEnvironmentBean;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.ApptModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseIndex;
import com.csc.fsg.life.pplus.arch.bo.LicenseLoaModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseModel;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;
import com.csc.fsg.life.pplus.arch.bo.NiprLicense;
import com.csc.fsg.life.pplus.arch.bo.NiprLoa;
import com.csc.fsg.life.pplus.arch.bo.NiprModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.Tob8oModel;
import com.csc.fsg.life.pplus.arch.bo.TobfoModel;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerLicenseLoaSegment;
import com.csc.fsg.life.pplus.producer.bo.ProducerLicenseSegment;
import com.csc.fsg.life.rules.IRulesManager;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: PPREL14-926, T0202, T0199, ENH1267, PPLUSDEV-8004, PPLUSDEV-10836, T0241, ENH1382, PPLUSDEV-21569, PPLUSDEV-21570 */

public class ProducerAuthorizationLicenseCustomBackingBean extends ProducerAuthorizationLicenseBackingBean {
	
	Map<String, String> dropDownValues = new TreeMap<String, String>();
	private String masterCompanyCode;
	private String masterAgentId;
	private FacesErrorUtil errorUtil = null;
	private String serviceResult = "fail"; 
	private Timestamp timestampLic, timestampLoa;
	private List<ProducerLicenseLoaSegment> producerLoaList = new ArrayList<ProducerLicenseLoaSegment>();
	private String licenseComments;
	
	/**
	 * Default constructor.
	 */
	
	public ProducerAuthorizationLicenseCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerAuthorizationLicenseCustom");
	}

	public void init() throws BusinessException
	{
		if (isInitialized())
			return;
		
		super.init();
		producerLicenseSegment = (ProducerLicenseSegment)getBean("producerLicenseSegment");
		producerLicenseLoaSegment = (ProducerLicenseLoaSegment)getBean("producerLicenseLoaSegment");
		String cpyCde="";
		String agentId="";
		if(FacesUtils.getSessionAttribute("selectedTreeChild")!=null)
		{
			setOperation("FROMQUICKTAB");
		}
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer p = context.getCurrentProducer();
		cpyCde = p.getCompanyCode();
		agentId = p.getProducerId();
		if(getProducerLicenseSegment().getStateCode().equalsIgnoreCase(""))
			getProducerLicenseSegment().setStateCode("");
		producerLicenseSegment.setLicenseType(" ");
		if (operation == null)
			operation = "INQUIRY";

		if (operation.equalsIgnoreCase("INQUIRY") || operation.equalsIgnoreCase("FROMQUICKTAB"))
		{
			fetchRecord(cpyCde,agentId);
		}
		if (FacesUtils.getSessionAttribute("LOA_ADDED") != null && ((String)FacesUtils.getSessionAttribute("LOA_ADDED")).equals("Y")) {
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.removeSessionAttribute("LOA_ADDED");
		}
	}

	/**
	 * fetch records for 
	 * LOA License Index
	 * @param cpyCde
	 * @param agentId
	 */
	
	private void fetchRecord(String cpyCde, String agentId) {
		List<String> str = new ArrayList<String>();
		AprModel request = (AprModel)getBean("aprModel");
		request.setCompanyCode(cpyCde);
		request.setAgentId(agentId);
		AprModel aprModel = null;
		try {
			aprModel = (AprModel)getProducerAuthorizationLicenseService().inquireAPRByCompanyCodeAgentId(request, getUserContext());
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
			return;
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return;
		}
		LicenseLoaModel licLoaReq = (LicenseLoaModel)getBean("licenseLoaModel");
		
		masterCompanyCode = aprModel.getMstrCompanyCode();
		masterAgentId = DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10);;
		
		licLoaReq.setMstrCompanyCode(masterCompanyCode);
		licLoaReq.setMstrAgentId(masterAgentId);
		
		List<LicenseLoaModel> indexList = null;
		try {
			indexList = getProducerAuthorizationLicenseService().selectListFromLicenseLoa(licLoaReq, getUserContext());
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
		
		if(FacesUtils.getSessionAttribute("selectedTreeChild")!=null)
		{
			try {
				getLicLOADropDownValue();
			} catch (DataAccessException e) {
                if (e.getCause() instanceof SQLException) {
                    String sqlState = ((SQLException) e.getCause()).getSQLState();
                    FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
                } else {
                    e.printStackTrace();
                    FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
                }
				return;
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
				return;
			}
			String row = FacesUtils.getSessionAttribute("selectedTreeChild").toString();
			
			if(row.length()>1)
			{
				while(row.indexOf("-")!=-1)
				{
					int i = row.indexOf("-");
					str.add(row.substring(0, i));
					row = row.substring(i+1);
				}
			}
			str.add(row);
		}
		if(str.size()>4)
		{
			if(str.get(4).equalsIgnoreCase("T"))
			{
				this.setCheckActive(false);
				for(LicenseLoaModel model : indexList)
				{
					LicenseIndex record = (LicenseIndex)getBean("licenseIndex");
					record = setBO(record, model);
					licenseIndex.add(record);
				}
			}
			else
			{
				this.setCheckActive(true);
				for(LicenseLoaModel model : indexList)
				{
					if(model.getLicLoaTermDt().after(new Date(System.currentTimeMillis())))
					{
						LicenseIndex record = (LicenseIndex)getBean("licenseIndex");
						record = setBO(record, model);
						licenseIndex.add(record);
					}
				}
			}
		}
		
		else
		{
			this.setCheckActive(true);
			for(LicenseLoaModel model : indexList)
			{
				if(model.getLicLoaTermDt().after(new Date(System.currentTimeMillis())))
				{
					LicenseIndex record = (LicenseIndex)getBean("licenseIndex");
					record = setBO(record, model);
					licenseIndex.add(record);
				}
			}
		}
		
		if(FacesUtils.getSessionAttribute("selectedTreeChild")!=null)
		{
			
			for(int i=0; i<licenseIndex.size();i++)
			{
				LicenseIndex model = (LicenseIndex)licenseIndex.get(i);
				
				if(model.getTerminationDate()==null)
				{
					try {
						model.setTerminationDate(DateHelper.parseDate9s("99999999",null));
					} catch (ParseException e) {
						e.printStackTrace();
					}
				}
				
				if(model.getLicenseType().equalsIgnoreCase(str.get(2).toString()) &&
				   model.getStateCode().equalsIgnoreCase(str.get(0).toString())&&
				   DateHelper.toFormattedString(model.getLicenseEffectiveDate()).equals(str.get(5).toString())&&
				   model.getLOA().equalsIgnoreCase(str.get(3).toString())&&
				   DateHelper.toFormattedString(model.getTerminationDate()).equals(str.get(6).toString())&&
				   model.getLicenseStatus().equalsIgnoreCase(str.get(4).toString()))
				{
					setLicenseIndexSelectedRows("LicenseIndex_"+i);
					try 
					{
						producerLicenseSegment.setMstrCompanyCode(masterCompanyCode);
						producerLicenseSegment.setMstrAgentId(masterAgentId);
						producerLicenseSegment.setStateCode(model.getStateCode());
						producerLicenseSegment.setLicenseType(model.getLicenseType());
						producerLicenseSegment.setLicExpirationDate(model.getLicRenewalDate());
						producerLicenseSegment.setLicenseNumber(model.getLicenseNumber());
						producerLicenseSegment.setResidentInd(model.getResidentInd());
						producerLicenseSegment.setCountryCode(model.getCountryCode());
						producerLicenseSegment.setCorporateAgentId(model.getCorporateAgentId());
						producerLicenseSegment.setUserArea(model.getLicUserArea());
						producerLicenseSegment.setLastChangeDate(model.getLicLastChangeDate());
						producerLicenseSegment.setLastChangeOperator(model.getLicLastChangeOperator());
						
						producerLicenseLoaSegment.setMstrCompanyCode(masterCompanyCode);
						producerLicenseLoaSegment.setMstrAgentId(masterAgentId);
						producerLicenseLoaSegment.setLicenseLoa(model.getLOA());
						producerLicenseLoaSegment.setLicLoaEffDate(model.getLicenseEffectiveDate());
						producerLicenseLoaSegment.setLicenseLoaStatus(model.getLicenseStatus());
						producerLicenseLoaSegment.setLicLoaTermDate(model.getLicLoaTermDate());
						producerLicenseLoaSegment.setLoaTermReason(model.getLoaTermReason());
						producerLicenseLoaSegment.setUserArea(model.getLoaUserArea());
						producerLicenseLoaSegment.setLastChangeDate(model.getLoaLastChangeDate());
						producerLicenseLoaSegment.setLastChangeOperator(model.getLoaLastChangeOperatorte());
					} catch (BusinessObjectException e) {
						e.printStackTrace();
					}
				}
				 
			}
			setOperation("INQUIRY");
			FacesUtils.setSessionAttribute("selectedTreeChild", null);
		}
		
	}
	
	/** 
	 *  Populating 
	 *  business object
	**/
	
	private LicenseIndex setBO(LicenseIndex record, LicenseLoaModel model) {
		
		record.setStateCode(model.getStateCode());
		record.setLicenseType(model.getLicenseType());
		record.setLOA(model.getLicenseLoa());
		record.setLicenseStatus(model.getLicenseLoaStatus());
		record.setLicenseEffectiveDate(model.getLicLoaEffDt());
		try{
		    if (model.getLicLoaTermDt().compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd"))==0)
				{		
		             record.setTerminationDate(null);
				}
		    else{
				record.setTerminationDate(model.getLicLoaTermDt());
			}
		}catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	
		record.setLoaTermReason(model.getTermLoaReason());
		record.setLoaUserArea(model.getLoaUserArea());
		record.setLoaLastChangeDate(model.getLoaLastChangeDte());
		record.setLoaLastChangeOperatorte(model.getLastChangeOper());
		record.setTimestampLic(model.getTimeStamp());
		record.setLicRenewalDate(model.getLicExpirationDte());
		record.setLicenseNumber(model.getLicenseNumber());
		record.setResidentInd(model.getResidentInd());
		record.setCountryCode(model.getCountryCode());
		record.setCorporateAgentId(model.getCorporateAgentId());
		record.setLicUserArea(model.getUserArea());
		record.setLicLastChangeOperator(model.getLastChgOperator());
		record.setLicLastChangeDate(model.getLoaLastChangeDte());
		record.setTimestampLoa(model.getLoaTimeStamp());
		return record;
	}

	/** 
	 *  Value Change Listener
	 *  for 
	 *  Row Click on the Index
	**/
	
	public void licenseIndexSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException 
	{
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) 
			{
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
			
			if(getLicenseIndexSelectedObject() != null)
				populateDetailFields(getLicenseIndexSelectedObject());
			try {
				getLicLOADropDownValue();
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
			setActionfield("");
			FacesContext
					.getCurrentInstance()
					.getApplication()
					.getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, null);

			FacesContext.getCurrentInstance().renderResponse();
		}
	}

	/** 
	 *  Populating detail fields
	 *  for 
	 *  Row Click on the Index
	**/
	
	private void populateDetailFields(LicenseIndex licenseIndex) 
	{
		
		try
		{
			producerLicenseSegment.setMstrCompanyCode(masterCompanyCode);
			producerLicenseSegment.setMstrAgentId(masterAgentId);
			producerLicenseSegment.setStateCode(licenseIndex.getStateCode());
			producerLicenseSegment.setLicenseType(licenseIndex.getLicenseType());
			producerLicenseSegment.setLicExpirationDate(licenseIndex.getLicRenewalDate());
			producerLicenseSegment.setLicenseNumber(licenseIndex.getLicenseNumber());
			producerLicenseSegment.setResidentInd(licenseIndex.getResidentInd());
			producerLicenseSegment.setCountryCode(licenseIndex.getCountryCode());
			producerLicenseSegment.setCorporateAgentId(licenseIndex.getCorporateAgentId());
			producerLicenseSegment.setUserArea(licenseIndex.getLicUserArea());
			producerLicenseSegment.setLastChangeDate(licenseIndex.getLicLastChangeDate());
			producerLicenseSegment.setLastChangeOperator(licenseIndex.getLicLastChangeOperator());
			if(licenseIndex.getResidentInd().equalsIgnoreCase("Y"))
				setResidentInd(true);
			else
				setResidentInd(false);
			
			producerLicenseLoaSegment.setMstrCompanyCode(masterCompanyCode);
			producerLicenseLoaSegment.setMstrAgentId(masterAgentId);
			producerLicenseLoaSegment.setLicenseLoa(licenseIndex.getLOA());
			producerLicenseLoaSegment.setLicLoaEffDate(licenseIndex.getLicenseEffectiveDate());
			producerLicenseLoaSegment.setLicenseLoaStatus(licenseIndex.getLicenseStatus());
			producerLicenseLoaSegment.setLicLoaTermDate(licenseIndex.getTerminationDate());
			producerLicenseLoaSegment.setLoaTermReason(licenseIndex.getLoaTermReason());
			producerLicenseLoaSegment.setUserArea(licenseIndex.getLoaUserArea());
			producerLicenseLoaSegment.setLastChangeDate(licenseIndex.getLoaLastChangeDate());
			producerLicenseLoaSegment.setLastChangeOperator(licenseIndex.getLoaLastChangeOperatorte());
			
			timestampLic = licenseIndex.getTimestampLic();
			timestampLoa = licenseIndex.getTimestampLoa();
			setOperation("UPDATE");
		}catch (Exception e)
		{
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
	}
	
	/** 
	 *  Value Change Listener
	 *  for 
	 *  Display Active Records Check box
	**/
	
	public void processDisplayActiveRecords(ValueChangeEvent event) throws ServiceManagerException 
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		LicenseLoaModel licLoaReq = (LicenseLoaModel) getBean("licenseLoaModel");

		licLoaReq.setMstrCompanyCode(masterCompanyCode);
		licLoaReq.setMstrAgentId(masterAgentId);

		List<LicenseLoaModel> indexList = null;
		try {
			indexList = getProducerAuthorizationLicenseService().selectListFromLicenseLoa(licLoaReq, getUserContext());
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
			return;
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return;
		}

		licenseIndex.removeAll(licenseIndex);
		if (getCheckActive() == true) {
		
			for (int i = 0; i < indexList.size(); i++) {
				 if (indexList.get(i).getLicenseLoaStatus().equals("A"))
				
				// if(indexList.get(i).getLicLoaTermDt().after(new
				// Date(System.currentTimeMillis())))
				{
					LicenseIndex record = (LicenseIndex) getBean("licenseIndex");
					record = setBO(record, indexList.get(i));
					licenseIndex.add(record);
				}
			
		}
		}
			else 

			{
				for (int i = 0; i < indexList.size(); i++) {
				LicenseIndex record = (LicenseIndex) getBean("licenseIndex");
				record = setBO(record, indexList.get(i));
				licenseIndex.add(record);
				}
			}
		
	}
	
	

	/** 
	 *  On Clicking the
	 *  "ADD LAO" button
	**/
	
	public String processAddLOA()
	{
		if(getActionfield().equalsIgnoreCase("2"))
		{
			if(getActionfield().equalsIgnoreCase("2")||getActionfield().equalsIgnoreCase("3")||getActionfield().equalsIgnoreCase("4")||
					getActionfield().equalsIgnoreCase("6")||getActionfield().equalsIgnoreCase("7")||getActionfield().equalsIgnoreCase("9"))
				if(producerLicenseSegment.getLicenseType().equalsIgnoreCase("S"))
				{
					FacesUtils.addErrorMessage("actionField",errorUtil.getMessage("act_not_allowed"));
				}
			
			
			if(producerLicenseSegment.getLicenseType().trim().equalsIgnoreCase(""))
			{
				FacesUtils.addErrorMessage("producerLicenseSegmentLicenseType",errorUtil.getMessage("C057"));
			}
			
			if(producerLicenseSegment.getLicenseNumber()==null||producerLicenseSegment.getLicenseNumber().trim().equalsIgnoreCase(""))
			{
				FacesUtils.addErrorMessage("producerLicenseSegmentLicenseNumber",errorUtil.getMessage("C552"));
			}
			
			if(producerLicenseSegment.getCountryCode().trim().equalsIgnoreCase(""))
			{
				FacesUtils.addErrorMessage("producerLicenseSegmentCountryCode",errorUtil.getMessage("A010"));
			}
				
			if(producerLicenseLoaSegment.getLicLoaEffDate()==null)
			{
				FacesUtils.addErrorMessage("producerLicenseLoaSegmentLicLoaEffDate",errorUtil.getMessage("no_eff_dte"));
			}
			if(producerLicenseLoaSegment.getLicLoaEffDate()!=null && producerLicenseSegment.getLicExpirationDate()!=null)
			{
				if(producerLicenseLoaSegment.getLicLoaEffDate().after(producerLicenseSegment.getLicExpirationDate()))
				{
					FacesUtils.addErrorMessage("producerLicenseSegmentLicExpirationDate",errorUtil.getMessage("exp_dte_lt_eff_dte"));
				}
			}
			
			if(producerLicenseSegment.getLicenseType().equalsIgnoreCase("S"))
			{
				if(producerLicenseSegment.getCorporateAgentId()==null||producerLicenseSegment.getCorporateAgentId().trim().equalsIgnoreCase(""))
				{
					FacesUtils.addErrorMessage("producerLicenseSegmentCorporateAgentId",errorUtil.getMessage("no_corp_prod"));
				}
			}
			
			if(FacesUtils.hasErrorMessages())
				return "fail";
			
			LicenseModel licRequest = (LicenseModel)getBean("licenseModel");
			licRequest.setMstrCompanyCode(masterCompanyCode);
			licRequest.setMstrAgentId(masterAgentId);
			licRequest.setLicenseNumber(producerLicenseSegment.getLicenseNumber());
			licRequest.setLicenseType(producerLicenseSegment.getLicenseType());
			licRequest.setStateCode(producerLicenseSegment.getStateCode());
			
			try {
				List<LicenseModel> licenseList = getProducerAuthorizationLicenseService().inquireSelectListFromLICENSE(licRequest,getUserContext());
				if(licenseList.size()!=0)
				{
					FacesUtils.addErrorMessage(errorUtil.getMessage("C126"));
					return "fail";
				}
				getLicLOADropDownValue();
			} catch (DataAccessException e) {
                if (e.getCause() instanceof SQLException) {
                    String sqlState = ((SQLException) e.getCause()).getSQLState();
                    FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
                } else {
                    e.printStackTrace();
                    FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
                }
				return "fail";
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
				return "fail";
			}
		}
		
		setOperation("ADDLOA");
		setLoaEffDate(null);	
		setLoaTerminationDate(null);
		setLoaTermReason("");
		setComments("");
		setLoaEffDate(new Date());
		return "success";
	}
	
	/**
	 * Respond to click on the OK button in the modal dialog.
	 * 
	 * @return String
	 * 			String constant used for JSF navigation.
	 * @throws BusinessObjectException 
	 */
	
	public String submitModalDialog() throws BusinessObjectException
	{
		String result = validateLOA();
		if(result.equalsIgnoreCase("success"))
		{
			producerLicenseSegment.setMstrAgentId(masterAgentId);
			producerLicenseSegment.setMstrCompanyCode(masterCompanyCode);
			if(producerLicenseSegment.getLicExpirationDate()==null)
				try {
					producerLicenseSegment.setLicExpirationDate(DateHelper.parseDate9s("99999999",null));
				} catch (ParseException e1) {
					e1.printStackTrace();
				}
			
			producerLicenseLoaSegment.setMstrAgentId(masterAgentId);
			producerLicenseLoaSegment.setMstrCompanyCode(masterCompanyCode);
			producerLicenseLoaSegment.setStateCode(producerLicenseSegment.getStateCode());
			producerLicenseLoaSegment.setLicenseType(producerLicenseSegment.getLicenseType());
			producerLicenseLoaSegment.setLicenseLoa(getLicLOA());
			producerLicenseLoaSegment.setLicLoaEffDate(getLoaEffDate());
			producerLicenseLoaSegment.setLicenseLoaStatus(getLoaStatus());
			if(getLoaStatus().equalsIgnoreCase("T"))
			{
				producerLicenseLoaSegment.setLicLoaTermDate(getLoaTerminationDate());
				producerLicenseLoaSegment.setLoaTermReason(getLoaTermReason());
			}
			else 
			{
				try {
					producerLicenseLoaSegment.setLicLoaTermDate(DateHelper.parseDate9s("99999999",null));
					producerLicenseLoaSegment.setLoaTermReason("");
				} catch (ParseException e) {
					e.printStackTrace();
				}
			}
			
			producerLicenseLoaSegment.setUserArea(getComments());
			
			ProducerLicenseLoaSegment temp = (ProducerLicenseLoaSegment)getBean("producerLicenseLoaSegment");
			temp.setLicenseLoa(getLicLOA());
			temp.setStateCode(producerLicenseSegment.getStateCode());
			temp.setLicenseLoaStatus(producerLicenseLoaSegment.getLicenseLoaStatus());
			temp.setLicenseType(producerLicenseLoaSegment.getLicenseType());
			temp.setLicLoaEffDate(producerLicenseLoaSegment.getLicLoaEffDate());
			temp.setLicLoaTermDate(producerLicenseLoaSegment.getLicLoaTermDate());
			temp.setLoaTermReason(producerLicenseLoaSegment.getLoaTermReason());
			temp.setMstrAgentId(producerLicenseLoaSegment.getMstrAgentId());
			temp.setMstrCompanyCode(producerLicenseLoaSegment.getMstrCompanyCode());
			temp.setRecordType("LICLOA");
			for(int i = 0;i<licenseIndex.size();i++)
			{
				LicenseIndex obj = (LicenseIndex)getBean("licenseIndex");
				obj = (LicenseIndex)licenseIndex.get(i);
				if(obj.getStateCode().equalsIgnoreCase(temp.getStateCode()) &&
				   obj.getLicenseType().equalsIgnoreCase(temp.getLicenseType()) &&
				   obj.getLOA().equalsIgnoreCase(temp.getLicenseLoa()))
				{
					if(obj.getTerminationDate()!=null)
					{
						if(obj.getTerminationDate().after(getLoaEffDate()))
						{
							FacesUtils.addInfoMessage(errorUtil.getMessage("loa_already_added"));
							return "failure";
						}
					}
				}
				   
			}
			producerLicenseLoaSegment.setRecordType("LICLOA");
			LicenseModel licRequest = (LicenseModel)getBean("licenseModel");
			
			licRequest.setMstrCompanyCode(masterCompanyCode);//aprModel.getMstrCompanyCode());
			licRequest.setMstrAgentId(masterAgentId);//aprModel.getMstrAgentId());
			licRequest.setStateCode(producerLicenseSegment.getStateCode());
			licRequest.setLicenseType(producerLicenseSegment.getLicenseType());
			
			LicenseModel licenseRecord = null; 
			try {
				licenseRecord = getProducerAuthorizationLicenseService().selectByPrimaryKeyFromLICENSE(licRequest,getUserContext());
			} catch (DataAccessException e) {
                if (e.getCause() instanceof SQLException) {
                    String sqlState = ((SQLException) e.getCause()).getSQLState();
                    FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
                } else {
                    e.printStackTrace();
                    FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
                }
				return "fail";
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
				return "fail";
			}
			if(licenseRecord != null)
			{
				addLicenseLoa();
				if(serviceResult.equalsIgnoreCase("success"))
				{
					FacesUtils.setSessionAttribute("LOA_ADDED", "Y");
					return "ADDLICENSELOA";
				}
			}
			else
			{
				LicenseIndex record = (LicenseIndex)getBean("licenseIndex");
				producerLoaList.add(temp);
				record.setStateCode(producerLicenseLoaSegment.getStateCode());
				record.setLicenseType(producerLicenseSegment.getLicenseType());
				record.setLOA(producerLicenseLoaSegment.getLicenseLoa());
				record.setLicenseStatus(producerLicenseLoaSegment.getLicenseLoaStatus());
				record.setLicenseEffectiveDate(producerLicenseLoaSegment.getLicLoaEffDate());
				record.setTerminationDate(producerLicenseLoaSegment.getLicLoaTermDate());
				record.setLoaTermReason(producerLicenseLoaSegment.getLoaTermReason());
				record.setLoaUserArea(producerLicenseLoaSegment.getUserArea());
				record.setLoaLastChangeDate(producerLicenseLoaSegment.getLastChangeDate());
				record.setLoaLastChangeOperatorte(producerLicenseLoaSegment.getLastChangeOperator());
				record.setTimestampLoa(new Timestamp(System.currentTimeMillis()));
				record.setLicRenewalDate(producerLicenseSegment.getLicExpirationDate());
				record.setLicenseNumber(producerLicenseSegment.getLicenseNumber());
				record.setResidentInd(producerLicenseSegment.getResidentInd());
				record.setCountryCode(producerLicenseSegment.getCountryCode());
				record.setCorporateAgentId(producerLicenseSegment.getCorporateAgentId());
				record.setLicUserArea(producerLicenseSegment.getUserArea());
				record.setLicLastChangeOperator(producerLicenseSegment.getLastChangeOperator());
				record.setLicLastChangeDate(producerLicenseSegment.getLastChangeDate());
				record.setTimestampLic(new Timestamp(System.currentTimeMillis()));
				licenseIndex.add(record);
				//Collections.sort(licenseIndex);
			}
			
			setOperation("LOA");
			return "success";
		}
		
		return "fail";
	}
	
	/**
	 * validating LOA fields
	 * @return
	 */
	private String validateLOA() {
		String result = "";
				
		if(getLoaStatus().equalsIgnoreCase("T"))
		{
			FacesUtils.addInfoMessage("loaStatus",errorUtil.getMessage("term_not_allowed"));
			result = "fail";
		}
		if(getLoaStatus().trim().equalsIgnoreCase(""))
		{
			FacesUtils.addInfoMessage("loaStatus",errorUtil.getMessage("C231"));
			result = "fail";
		}
		
		if(getLoaEffDate()==null)
		{
			FacesUtils.addInfoMessage("loaEffDate",errorUtil.getMessage("no_eff_dte"));
			result = "fail";
		}
		
		if(getLicLOA().trim().equalsIgnoreCase(""))
		{
			
			FacesUtils.addInfoMessage("licLOA",errorUtil.getMessage("no_LOA"));
			result = "fail";
		}
		if(result.equalsIgnoreCase("fail"))
			return "fail";
		else
			return "success";
		
	}
	
	//	1.ADD LICENSE AND ALL LOA'S
	//	2.ADD LICENSE AND SPECIFIC LOA'S
	//	3.UPDATE LICENSE RECORD
	//	4.UPDATE LOA RECORD
	//	5.TERMINATE LICENSE
	//	6.TERMINATE LOA RECORD
	//	7.ADD LOA RECORD
	//	8.DELETE LICENSE RECORD
	//	9.DELETE LOA RECORD

	public String processSubmit() throws Exception
	{
		if(validate().equalsIgnoreCase("fail"))
			return "failure";
		try {
			getLicLOADropDownValue();
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
			return "failure";
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		
		preSubmitHook();
		if(actionfield.equalsIgnoreCase("1"))
		{
			producerLoaList.clear();
			if(producerLicenseSegment.getLicenseType().equalsIgnoreCase("S"))
			{
				String rslt =addLicense();
				if(rslt.equalsIgnoreCase("success"))
				{
					FacesUtils.resetManagedBean("ProducerAuthorizationLicenseBackingBean");
					return "success";
				}
				else
				{
					serviceResult = "fail";
					return "success";
				}
				
				
			}
			List<SelectItem> LOATypes = getProducerLicenseLoaSegmentLicenseLoaOptions();
			for(SelectItem item : LOATypes)
			{
				try 
				{
					ProducerLicenseLoaSegment temp = (ProducerLicenseLoaSegment)getBean("producerLicenseLoaSegment");
					temp.setLicenseLoa(item.getValue().toString());
					temp.setStateCode(producerLicenseSegment.getStateCode());
					temp.setLicenseLoaStatus(producerLicenseLoaSegment.getLicenseLoaStatus());
					temp.setLicenseType(producerLicenseLoaSegment.getLicenseType());
					temp.setLicLoaEffDate(producerLicenseLoaSegment.getLicLoaEffDate());
					temp.setLicLoaTermDate(producerLicenseLoaSegment.getLicLoaTermDate());
					temp.setLoaTermReason(producerLicenseLoaSegment.getLoaTermReason());
					temp.setMstrAgentId(producerLicenseLoaSegment.getMstrAgentId());
					temp.setMstrCompanyCode(producerLicenseLoaSegment.getMstrCompanyCode());
					temp.setUserArea(producerLicenseLoaSegment.getUserArea());
					temp.setRecordType("LICLOA");
					producerLoaList.add(temp);
					
					producerLicenseLoaSegment.setRecordType("LICLOA");
				} catch (BusinessObjectException e) {
					e.printStackTrace();
				}
			}
			if(producerLoaList.size()==0)
			{
				FacesUtils.addInfoMessage("licLOA",errorUtil.getMessage("no_LOA"));
				return "failure";
			}
				
			addLicense();
		}
		if(actionfield.equalsIgnoreCase("2"))
		{
			if(producerLicenseSegment.getLicenseType().equalsIgnoreCase("S"))
			{
				addLicense();
				return "success";
			}
			if(producerLoaList.size()==0)
			{
				FacesUtils.addInfoMessage("licLOA",errorUtil.getMessage("no_LOA"));
				return "failure";
			}
			addLicense();
		}
		if(actionfield.equalsIgnoreCase("3"))
		{
			updateLicense();
		}
		if(actionfield.equalsIgnoreCase("4"))
		{
			updateLicenseLoa();
		}
		if(actionfield.equalsIgnoreCase("5"))
		{
			if(producerLicenseSegment.getLicenseType().equalsIgnoreCase("S"))
			{
				updateLicense();
			}
			else
			{
				LicloaModel loaRequest = (LicloaModel)getBean("licloaModel");
				
				loaRequest.setMstrCompanyCode(masterCompanyCode);//aprModel.getMstrCompanyCode());
				loaRequest.setMstrAgentId(masterAgentId);//aprModel.getMstrAgentId());
				loaRequest.setStateCode(producerLicenseSegment.getStateCode());
				loaRequest.setLicenseType(producerLicenseSegment.getLicenseType());
				
				List<LicloaModel> licloaList = null;
				try {
					licloaList = getProducerAuthorizationLicenseService().inquireSelectListFromLICLOA(loaRequest, getUserContext());
					producerLicenseLoaSegment.setOldLicenseType(producerLicenseSegment.getLicenseType());
					if(getLicenseIndexSelectedObject().getTerminationDate()!=null)
						producerLicenseLoaSegment.setOldLicLoaTermDate(getLicenseIndexSelectedObject().getTerminationDate());
					else
						producerLicenseLoaSegment.setOldLicLoaTermDate(DateHelper.parseDate9s("99991231","yyyyMMdd"));
					producerLicenseLoaSegment.setOldMstrAgentId(masterAgentId);
					producerLicenseLoaSegment.setOldMstrCompanyCode(masterCompanyCode);
					producerLicenseLoaSegment.setOldStateCode(producerLicenseSegment.getStateCode());
					
				} catch (BusinessException e1) {
					e1.printStackTrace();
					FacesUtils.addErrorMessages(e1);
					serviceResult = "fail";
				} catch (ParseException e) {
					e.printStackTrace();
				}
				producerLoaList.clear();
				for(int i = 0; i<licloaList.size(); i++)
				{
					try
					{
						producerLicenseLoaSegment.setLicenseLoa(producerLicenseLoaSegment.getLicenseLoa());
						producerLicenseLoaSegment.setOldLicenseLoa(producerLicenseLoaSegment.getLicenseLoa());
						producerLicenseLoaSegment.setLicenseType(licloaList.get(i).getLicenseType());
						producerLicenseLoaSegment.setLicLoaEffDate(licloaList.get(i).getLicLoaEffDt());
						ProducerLicenseLoaSegment temp = (ProducerLicenseLoaSegment)getBean("producerLicenseLoaSegment");
						temp.setOldLicenseLoa(licloaList.get(i).getLicenseLoa());
						temp.setOldLicenseType(licloaList.get(i).getLicenseType());
						temp.setOldLicLoaTermDate(licloaList.get(i).getLicLoaTermDt());
						temp.setOldMstrAgentId(masterAgentId);
						temp.setOldMstrCompanyCode(producerLicenseSegment.getMstrCompanyCode());
						temp.setOldStateCode(producerLicenseSegment.getStateCode());
						temp.setLicenseLoa(licloaList.get(i).getLicenseLoa());
						temp.setStateCode(producerLicenseSegment.getStateCode());
						temp.setLicenseLoaStatus(producerLicenseLoaSegment.getLicenseLoaStatus());
						temp.setLicenseType(licloaList.get(i).getLicenseType());
						temp.setLicLoaEffDate(producerLicenseLoaSegment.getLicLoaEffDate());
						temp.setLicLoaTermDate(producerLicenseLoaSegment.getLicLoaTermDate());
						temp.setLoaTermReason(producerLicenseLoaSegment.getLoaTermReason());
						temp.setMstrAgentId(masterAgentId);
						temp.setMstrCompanyCode(licloaList.get(i).getMstrCompanyCode());
						temp.setRecordType("LICLOA");
						temp.setTimeStamp(format(licloaList.get(i).getTimeStamp(), licloaList.get(i).getTimeStamp().getNanos()));
						temp.setUserArea(producerLicenseLoaSegment.getUserArea());
						producerLoaList.add(temp);
						
						
					}catch (BusinessObjectException e) {
						e.printStackTrace();
					}
				}
				terminateLicense();
			}
		}
		if(actionfield.equalsIgnoreCase("6"))
		{
			updateLicenseLoa();
		}
		if(actionfield.equalsIgnoreCase("7"))
		{
			addLicenseLoa();
		}
		if(actionfield.equalsIgnoreCase("8"))
		{
			producerLoaList.clear();
			if(confirm.equalsIgnoreCase("yes")){
				ApptModel requestApptData = (ApptModel)getBean("apptModel");
				List<ApptModel> apptModel = null;
				requestApptData.setMstrCompanyCode(masterCompanyCode);
				requestApptData.setMstrAgentId(masterAgentId);
				requestApptData.setStateCode(producerLicenseSegment.getStateCode());
				requestApptData.setApptType(producerLicenseSegment.getLicenseType());
				
				try {
					apptModel=getProducerAuthorizationLicenseService().inquireAPPT(requestApptData,(PPlusUserContext)getUserContext());
					if(apptModel.size()==0){
						LicloaModel loaRequest = (LicloaModel)getBean("licloaModel");
						
						loaRequest.setMstrCompanyCode(masterCompanyCode);//aprModel.getMstrCompanyCode());
						loaRequest.setMstrAgentId(masterAgentId);//aprModel.getMstrAgentId());
						loaRequest.setStateCode(producerLicenseSegment.getStateCode());
						loaRequest.setLicenseType(producerLicenseSegment.getLicenseType());
						List<LicloaModel> licloaList = getProducerAuthorizationLicenseService().inquireSelectListFromLICLOA(loaRequest, getUserContext());
						deleteLicense();
					}
					else
					{
						FacesUtils.addInfoMessage(errorUtil.getMessage("cant_delete_license"));
						return "failure";						
					}
					setConfirm("");
				} catch (DataAccessException e) {
                    if (e.getCause() instanceof SQLException) {
                        String sqlState = ((SQLException) e.getCause()).getSQLState();
                        FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
                    } else {
                        e.printStackTrace();
                        FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
                    }
					serviceResult = "fail";
				} catch (BusinessException e) {
					FacesUtils.addErrorMessages(e);
					serviceResult = "fail";
				}
			}
			else
				serviceResult = "fail";
			
		}
		
		if(actionfield.equalsIgnoreCase("9"))
		{
			if(confirm.equalsIgnoreCase("yes"))
			{
				LicloaModel loaRequest = (LicloaModel)getBean("licloaModel");
				
				loaRequest.setMstrCompanyCode(masterCompanyCode);//aprModel.getMstrCompanyCode());
				loaRequest.setMstrAgentId(masterAgentId);//aprModel.getMstrAgentId());
				loaRequest.setStateCode(producerLicenseSegment.getStateCode());
				loaRequest.setLicenseType(producerLicenseSegment.getLicenseType());
				
				try {
					List<LicloaModel> licloaList = getProducerAuthorizationLicenseService().inquireSelectListFromLICLOA(loaRequest, getUserContext());
					if (licloaList.size()>1 )
						deleteLicenseLoa();
					else
						FacesUtils.addErrorMessage("License should have at least one loa");
					setConfirm("");
				} catch (DataAccessException e) {
                    if (e.getCause() instanceof SQLException) {
                        String sqlState = ((SQLException) e.getCause()).getSQLState();
                        FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
                    } else {
                        e.printStackTrace();
                        FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
                    }
					serviceResult = "fail";
				} catch (BusinessException e) {
					FacesUtils.addErrorMessages(e);
					serviceResult = "fail";
				}
			}
			else
			serviceResult = "fail";
			
		}
		//ENH1382

	    if (actionfield.equalsIgnoreCase("10")) {

	      producerLoaList.clear();
	      getNiprLicenses();
	    }

		setConfirm("");
		if(serviceResult.equalsIgnoreCase("success"))
		{
			FacesUtils.resetManagedBean("ProducerAuthorizationLicenseBackingBean");
			setInitialized(false);	
		}
			
		return "success";
		}
	
	public String processCancel()
	{
		FacesUtils.resetManagedBean("ProducerAuthorizationLicenseBackingBean");
		return "LICENSES";
	}
	
	public void processDelete()
	{
		
	}
	
	/**
	 * validating the detail
	 * @return
	 */
	
	private String validate()
	{
		String result = "success";
		
		if(getActionfield().equalsIgnoreCase("2"))
		{
			if(producerLicenseSegment.getLicenseType().equalsIgnoreCase("S")||(getLicenseIndexSelectedObject()!=null&&getLicenseIndexSelectedObject().getLicenseType().equalsIgnoreCase("S")))
			{
				FacesUtils.addErrorMessage("actionField",errorUtil.getMessage("act_not_allowed"));
				return "fail";
			}
		}
		
		if(getActionfield().equalsIgnoreCase("1"))
		{		
		    if(producerLicenseLoaSegment.getLicenseLoaStatus().trim().equalsIgnoreCase(""))
	        {
		        FacesUtils.addInfoMessage("producerLicenseLoaSegmentLicenseLoaStatus",errorUtil.getMessage("no_status_sel"));
		        result = "fail";
	        }
		}		
		
		if(getActionfield().equalsIgnoreCase("1") || getActionfield().equalsIgnoreCase("2"))
		{
			if(producerLicenseLoaSegment.getLicenseLoaStatus().equalsIgnoreCase("T"))
			{
				FacesUtils.addInfoMessage("producerLicenseSegmentStateCodee",errorUtil.getMessage("term_not_allowed"));
				result = "fail";
				return result;
			}
				
		}
		else
		{
			if(producerLicenseLoaSegment.getLicenseLoaStatus().trim().equalsIgnoreCase("T"))
			{
				if(producerLicenseLoaSegment.getLicLoaTermDate()==null)
				{
					FacesUtils.addInfoMessage("producerLicenseLoaSegmentLicenseLoaStatus",errorUtil.getMessage("C067"));
					result = "fail";
				}
					
			}
			
			if(producerLicenseLoaSegment.getLicenseLoaStatus().equalsIgnoreCase("T"))
			{
				if(producerLicenseLoaSegment.getLicLoaTermDate() != null && producerLicenseLoaSegment.getLicLoaEffDate() != null)
				{
					if(producerLicenseLoaSegment.getLicLoaTermDate().before(producerLicenseLoaSegment.getLicLoaEffDate()))
					{
						FacesUtils.addInfoMessage("producerLicenseLoaSegmentLicLoaTermDate",errorUtil.getMessage("term_dte_lt_eff_dte"));	
						result = "fail";
					}
						
				}
			}
				
				
			if(producerLicenseLoaSegment.getLicenseLoaStatus().equalsIgnoreCase("T"))
			{
				if(producerLicenseLoaSegment.getLoaTermReason().trim().equalsIgnoreCase(""))
				{
					FacesUtils.addInfoMessage("producerLicenseLoaSegmentLoaTermReason",errorUtil.getMessage("C755"));
					result = "fail";
				}
			}
				
			if (!getActionfield().equalsIgnoreCase("10")) {
			if(producerLicenseLoaSegment.getLicenseLoaStatus().trim().equalsIgnoreCase(""))
			{
				FacesUtils.addInfoMessage("producerLicenseLoaSegmentLicenseLoaStatus",errorUtil.getMessage("C231"));
				result = "fail";
			}
			}
		}
		if(getActionfield().equalsIgnoreCase("1") || getActionfield().equalsIgnoreCase("2") || getActionfield().equalsIgnoreCase("3"))
		{
			if(producerLicenseSegment.getLicExpirationDate() == null)
			{
				try {
					producerLicenseSegment.setLicExpirationDate(DateHelper.parseDate9s("99991231","yyyyMMdd"));
				} catch (BusinessObjectException e) {
					e.printStackTrace();
				} catch (ParseException e) {
					e.printStackTrace();
				}
			}
				
		}
		
		 if (!actionfield.equalsIgnoreCase("10")) {
		if(producerLicenseSegment.getStateCode().trim().equalsIgnoreCase(""))
		{
			FacesUtils.addInfoMessage("producerLicenseSegmentStateCodee",errorUtil.getMessage("no_state_cde"));
			result = "fail";
		}
		 }
		 if (!actionfield.equalsIgnoreCase("10")) {
		if(producerLicenseSegment.getLicenseType().trim().equalsIgnoreCase(""))
		{
			FacesUtils.addInfoMessage("producerLicenseSegmentLicenseType",errorUtil.getMessage("C057"));
			result = "fail";
		}
		 }
		 if (!actionfield.equalsIgnoreCase("10")) {
		if(producerLicenseSegment.getLicenseNumber()==null||producerLicenseSegment.getLicenseNumber().trim().equalsIgnoreCase(""))
		{
			FacesUtils.addInfoMessage("producerLicenseSegmentLicenseNumber",errorUtil.getMessage("C552"));
			result = "fail";
		}
		 }
		 
		if(producerLicenseSegment.getCountryCode().trim().equalsIgnoreCase(""))
		{
			FacesUtils.addInfoMessage("producerLicenseSegmentCountryCode",errorUtil.getMessage("A010"));
			result = "fail";
		}
			
		
		 if (!actionfield.equalsIgnoreCase("10")) {
		if(producerLicenseLoaSegment.getLicLoaEffDate()==null)
		{
			FacesUtils.addInfoMessage("producerLicenseLoaSegmentLicLoaEffDate",errorUtil.getMessage("no_eff_dte"));
			result = "fail";
		}
		 }
		if(producerLicenseLoaSegment.getLicLoaEffDate()!=null && producerLicenseSegment.getLicExpirationDate()!=null)
		{
			if(producerLicenseLoaSegment.getLicLoaEffDate().after(producerLicenseSegment.getLicExpirationDate()))
			{
				FacesUtils.addInfoMessage("producerLicenseSegmentLicExpirationDate",errorUtil.getMessage("exp_dte_lt_eff_dte"));
				result = "fail";
			}
		}
			
			
		if(producerLicenseSegment.getLicenseType().equalsIgnoreCase("S"))
		{
			if(producerLicenseSegment.getCorporateAgentId()==null||producerLicenseSegment.getCorporateAgentId().trim().equalsIgnoreCase(""))
			{
				FacesUtils.addInfoMessage("producerLicenseSegmentCorporateAgentId",errorUtil.getMessage("no_corp_prod"));
				result = "fail";
			}
		}
		//////////////////////////////////////////		
		if(getActionfield().equalsIgnoreCase("3")||getActionfield().equalsIgnoreCase("4")||
				getActionfield().equalsIgnoreCase("6")||getActionfield().equalsIgnoreCase("7"))
		{
			if(producerLicenseSegment.getLicenseType().equalsIgnoreCase("S")||(getLicenseIndexSelectedObject()!=null&&getLicenseIndexSelectedObject().getLicenseType().equalsIgnoreCase("S")))
			{
				FacesUtils.addErrorMessage("actionField",errorUtil.getMessage("act_not_allowed"));
				result = "fail";
			}
				
		}
		
		if(getActionfield().equalsIgnoreCase("9")){
			if((producerLicenseSegment.getLicenseType().equalsIgnoreCase("S")||(getLicenseIndexSelectedObject()!=null&&getLicenseIndexSelectedObject().getLicenseType().equalsIgnoreCase("S")))&&confirm.equalsIgnoreCase("yes"))
			{
				FacesUtils.addErrorMessage("actionField",errorUtil.getMessage("act_not_allowed"));
				result = "fail";
			}
		}
		
		if(getActionfield().equalsIgnoreCase("1")||getActionfield().equalsIgnoreCase("2"))
		{
			LicenseModel licRequest = (LicenseModel)getBean("licenseModel");
			licRequest.setMstrCompanyCode(masterCompanyCode);
			licRequest.setMstrAgentId(masterAgentId);
			licRequest.setLicenseNumber(producerLicenseSegment.getLicenseNumber());
			licRequest.setLicenseType(producerLicenseSegment.getLicenseType());
			licRequest.setStateCode(producerLicenseSegment.getStateCode());
			
			try {
				List<LicenseModel> licenseList = getProducerAuthorizationLicenseService().inquireSelectListFromLICENSE(licRequest,getUserContext());
				if(licenseList.size()!=0)
				{
					FacesUtils.addErrorMessage(errorUtil.getMessage("C126"));
					result = "fail";
				}
			} catch (DataAccessException e) {
                if (e.getCause() instanceof SQLException) {
                    String sqlState = ((SQLException) e.getCause()).getSQLState();
                    FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
                } else {
                    e.printStackTrace();
                    FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
                }
				result = "fail";
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
				result = "fail";
			}
		}
		
		if(result.equalsIgnoreCase("fail"))
			return "fail";
		else		
			return "success";}
	

	/**
	 * Respond to user clicking on the Cancel button in 
	 * a modal dialog.
	 * 
	 * @return String 
	 *          String constant used for JSF navigation.
	 * @throws BusinessObjectException 
	 */
	
	public String cancelModalDialog()
	{
		setOperation("LOA");
		return "success";
	}
	
	/**
	 * Invoke the business service to perform the add.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	
	public String addLicense() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getProducerAuthorizationLicenseService().addLicense(param, producerLicenseSegment, producerLoaList);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			serviceResult = "success";
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
	 		serviceResult = "fail";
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
	
	public String updateLicense() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			producerLicenseSegment.setTimeStamp(format(timestampLic, timestampLic.getNanos()));
			getProducerAuthorizationLicenseService().updateLicense(param, producerLicenseSegment);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			serviceResult = "success";
	 		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
	 		serviceResult = "fail";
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

	public String terminateLicense() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			producerLicenseSegment.setTimeStamp(format(timestampLic, timestampLic.getNanos()));
 			if(producerLicenseSegment.getUserArea().equals(licenseComments))
 				getProducerAuthorizationLicenseService().updateLicense(param, producerLoaList);
 			else
 				getProducerAuthorizationLicenseService().updateLicense(param, producerLoaList , producerLicenseSegment);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			serviceResult = "success";
	 		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
	 		serviceResult = "fail";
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
	
	public String deleteLicense() {
		
		// delegate to business service for delete processing
 		try {
 			ServiceParam param = buildServiceParam();
 			producerLicenseSegment.setTimeStamp(format(timestampLic, timestampLic.getNanos()));
			getProducerAuthorizationLicenseService().deleteLicense(param, producerLicenseSegment);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			serviceResult = "success";
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
	 		serviceResult = "fail";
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
	 * Invoke the business service to perform the add.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	
	public String addLicenseLoa() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getProducerAuthorizationLicenseService().addLoa(param, producerLicenseLoaSegment);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			serviceResult = "success";
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
	 		serviceResult = "fail";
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
	
	public String updateLicenseLoa() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			producerLicenseLoaSegment.setTimeStamp(format(timestampLoa, timestampLoa.getNanos()));
			getProducerAuthorizationLicenseService().updateLoa(param, producerLicenseLoaSegment);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			serviceResult = "success";
	 		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
	 		serviceResult = "fail";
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
	
	public String deleteLicenseLoa() {
		
		// delegate to business service for delete processing
 		try {
 			ServiceParam param = buildServiceParam();
 			producerLicenseLoaSegment.setTimeStamp(format(timestampLoa, timestampLoa.getNanos()));
			getProducerAuthorizationLicenseService().deleteLoa(param, producerLicenseLoaSegment);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			serviceResult = "success";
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
	 * Get the values from TOBFO
	 * and TOB8O table for 
	 * License LOAs
	 * @throws BusinessException 
	 * @throws DataAccessException 
	 */
	
	private void getLicLOADropDownValue() throws DataAccessException, BusinessException {
		Tob8oModel request = (Tob8oModel)getBean("tob8oModel");
		List<TobfoModel> listTobfo = new ArrayList<TobfoModel>();
		dropDownValues.clear();
	if(getActionfield()!=null)
		{
			if(getActionfield().equalsIgnoreCase("1") || getActionfield().equalsIgnoreCase("2")|| getOperation().equalsIgnoreCase("ADDLOA"))
			{
				if(!producerLicenseSegment.getStateCode().trim().equalsIgnoreCase(""))
				{
					request.setStateCode(getProducerLicenseSegment().getStateCode());
					
					List<Tob8oModel> listTob8o = getProducerAuthorizationLicenseService().getListFromTOB8OByStateCode(request, getUserContext());
					if(listTob8o.size()!=0){	
						for(int i=0;i<listTob8o.size();i++)
						{
							TobfoModel req = (TobfoModel)getBean("tobfoModel");
							req.setStateCode(getProducerLicenseSegment().getStateCode());
							if(listTob8o.get(i).getLicenseLloa1Code()!=null)
								if(!listTob8o.get(i).getLicenseLloa1Code().trim().equalsIgnoreCase(""))
							{
								req.setStateCode(getProducerLicenseSegment().getStateCode());
								req.setTableSubset(listTob8o.get(i).getLicenseLloa1Code());
								listTobfo.addAll(getProducerAuthorizationLicenseService().inquireSelectListFromTOBFO(req, getUserContext()));
							}
							if(listTob8o.get(i).getLicenseLloa2Code()!=null)
								if(!listTob8o.get(i).getLicenseLloa2Code().trim().equalsIgnoreCase(""))
							{
								req.setStateCode(getProducerLicenseSegment().getStateCode());
								req.setTableSubset(listTob8o.get(i).getLicenseLloa2Code());
								listTobfo.addAll(getProducerAuthorizationLicenseService().inquireSelectListFromTOBFO(req, getUserContext()));
							}
							if(listTob8o.get(i).getLicenseLloa3Code()!=null)
								if(!listTob8o.get(i).getLicenseLloa3Code().trim().equalsIgnoreCase(""))
							{
								req.setStateCode(getProducerLicenseSegment().getStateCode());
								req.setTableSubset(listTob8o.get(i).getLicenseLloa3Code());
								listTobfo.addAll(getProducerAuthorizationLicenseService().inquireSelectListFromTOBFO(req, getUserContext()));
							}
							if(listTob8o.get(i).getLicenseLloa4Code()!=null)
								if(!listTob8o.get(i).getLicenseLloa4Code().trim().equalsIgnoreCase(""))
							{
								req.setStateCode(getProducerLicenseSegment().getStateCode());
								req.setTableSubset(listTob8o.get(i).getLicenseLloa4Code());
								listTobfo.addAll(getProducerAuthorizationLicenseService().inquireSelectListFromTOBFO(req, getUserContext()));
							}
							if(listTob8o.get(i).getLicenseLloa5Code()!=null)
								if(!listTob8o.get(i).getLicenseLloa5Code().trim().equalsIgnoreCase(""))
							{
								req.setStateCode(getProducerLicenseSegment().getStateCode());
								req.setTableSubset(listTob8o.get(i).getLicenseLloa5Code());
								listTobfo.addAll(getProducerAuthorizationLicenseService().inquireSelectListFromTOBFO(req, getUserContext()));
							}
							
						}
						SortedSet<String> ddlist = new TreeSet<String>();
						for(int i=0;i<listTobfo.size();i++)
						{
							if(!ddlist.contains(listTobfo.get(i).getLicenseLoa()))
							{
								ddlist.add(listTobfo.get(i).getLicenseLoa());
							}
						}
						if(ddlist.size()!=0){
							Map<String, String> keys = AllowableValuesHelper.createKeys(getUserContext(), false);
							IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
							Map<String, String> coreAndDisplayDomain = rulesManager.getCoreAndDisplayValues("LobCode", keys);
							
							Iterator j = ddlist.iterator();
							while(j.hasNext()){
								String str = j.next().toString();
								Iterator i = coreAndDisplayDomain.entrySet().iterator();
								while(i.hasNext()){
									Map.Entry<String, String> me = (Map.Entry) i.next();
									if(me.getKey().toString().equalsIgnoreCase(str))
									{
										dropDownValues.put(str,me.getValue().toString() );
									}
								}
							}
						}
						else{
							List<TobfoModel> tobfoList = new ArrayList<TobfoModel>();
							TobfoModel req = (TobfoModel)getBean("tobfoModel");
							ApplicationEnvironmentBean environment = ApplicationEnvironmentBean.getEnvironment();
							String str1 =  "";
							str1 = str1.concat(environment.getHighValueChar()+""+environment.getHighValueChar()+""+environment.getHighValueChar());
							req.setStateCode(str1);
							tobfoList.addAll(getProducerAuthorizationLicenseService().inquireSelectListFromTOBFO(req, getUserContext()));
							SortedSet<String> listdd = new TreeSet<String>();
							for(int i=0;i<tobfoList.size();i++)
							{
								if(!listdd.contains(tobfoList.get(i).getLicenseLoa()))
								{
									listdd.add(tobfoList.get(i).getLicenseLoa());
								}
							}
							if(listdd.size()!=0){
								Map<String, String> keys = AllowableValuesHelper.createKeys(getUserContext(), false);
								// get the RulesManagerImpl from the Current Context
								IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
								Map<String, String> coreAndDisplayDomain = rulesManager.getCoreAndDisplayValues("LobCode", keys);
								
								Iterator j = listdd.iterator();
								while(j.hasNext()){
									String str = j.next().toString();
									Iterator i = coreAndDisplayDomain.entrySet().iterator();
									while(i.hasNext())
									{
										Map.Entry<String, String> me = (Map.Entry) i.next();
										if(me.getKey().toString().equalsIgnoreCase(str))
										{
											dropDownValues.put(str,me.getValue().toString() );
										}
									}
								}
							}
							else
								FacesUtils.addErrorMessage(errorUtil.getMessage("tobfo_not_found"));
						}
					}//if(listTob8o.size()!=0)
					else{
						Tob8oModel tob80Model = (Tob8oModel)getBean("tob8oModel");
						TobfoModel tobf0Model = (TobfoModel)getBean("tobfoModel");
						List<String> tob80DefaultLoa = new ArrayList<String>();
						List<TobfoModel> tobf0StateEntered = new ArrayList<TobfoModel>();
						ApplicationEnvironmentBean environment = ApplicationEnvironmentBean.getEnvironment();
						String str1 =  "";
						str1 = str1.concat(environment.getHighValueChar()+""+environment.getHighValueChar()+""+environment.getHighValueChar());
						
						tob80Model.setStateCode(str1);
						List<Tob8oModel> tob8oDefault = getProducerAuthorizationLicenseService().inquireSelectListFromTOB8O(tob80Model, getUserContext());
						for(int i=0;i<tob8oDefault.size();i++){
							if(!tob80DefaultLoa.contains(tob8oDefault.get(i).getLicenseLloa1Code()))
							{
								tob80DefaultLoa.add(tob8oDefault.get(i).getLicenseLloa1Code());
							}
							if(!tob80DefaultLoa.contains(tob8oDefault.get(i).getLicenseLloa2Code()))
							{
								tob80DefaultLoa.add(tob8oDefault.get(i).getLicenseLloa2Code());
							}
							if(!tob80DefaultLoa.contains(tob8oDefault.get(i).getLicenseLloa3Code()))
							{
								tob80DefaultLoa.add(tob8oDefault.get(i).getLicenseLloa3Code());
							}
							if(!tob80DefaultLoa.contains(tob8oDefault.get(i).getLicenseLloa4Code()))
							{
								tob80DefaultLoa.add(tob8oDefault.get(i).getLicenseLloa4Code());
							}
							if(!tob80DefaultLoa.contains(tob8oDefault.get(i).getLicenseLloa5Code()))
							{
								tob80DefaultLoa.add(tob8oDefault.get(i).getLicenseLloa5Code());
							}
						}
						for(int i=0;i<tob80DefaultLoa.size();i++){
						tobf0Model.setStateCode(getProducerLicenseSegment().getStateCode());
						tobf0Model.setTableSubset(tob80DefaultLoa.get(i));
						tobf0StateEntered.addAll(getProducerAuthorizationLicenseService().inquireSelectListFromTOBFO(tobf0Model, getUserContext()));
						}
						if(tobf0StateEntered.size()!=0){
							// fetch loa and dropdown
							
							SortedSet<String> ddlist = new TreeSet<String>();
							for(int i=0;i<tobf0StateEntered.size();i++)
							{
								if(!ddlist.contains(tobf0StateEntered.get(i).getLicenseLoa()))
								{
									ddlist.add(tobf0StateEntered.get(i).getLicenseLoa());
								}
							}
							
							Map<String, String> keys = AllowableValuesHelper.createKeys(getUserContext(), false);
							IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
							Map<String, String> coreAndDisplayDomain = rulesManager.getCoreAndDisplayValues("LobCode", keys);
							
							Iterator j = ddlist.iterator();
							while(j.hasNext()){
								String str = j.next().toString();
								Iterator i = coreAndDisplayDomain.entrySet().iterator();
								while(i.hasNext()){
									Map.Entry<String, String> me = (Map.Entry) i.next();
									if(me.getKey().toString().equalsIgnoreCase(str))
									{
										dropDownValues.put(str,me.getValue().toString() );
									}
								}
							}
						}
						else{
							tobf0StateEntered.clear();
							for(int i=0;i<tob80DefaultLoa.size();i++){
							tobf0Model.setStateCode(str1);
							tobf0Model.setTableSubset(tob80DefaultLoa.get(i));
							tobf0StateEntered.addAll(getProducerAuthorizationLicenseService().inquireSelectListFromTOBFO(tobf0Model, getUserContext()));
							}
							if(tobf0StateEntered.size()==0){
								FacesUtils.addErrorMessage(errorUtil.getMessage("tobfo_not_found"));
							}
							else{
								SortedSet<String> ddlist = new TreeSet<String>();
								for(int i=0;i<tobf0StateEntered.size();i++)
								{
									if(!ddlist.contains(tobf0StateEntered.get(i).getLicenseLoa()))
									{
										ddlist.add(tobf0StateEntered.get(i).getLicenseLoa());
									}
								}
								
								Map<String, String> keys = AllowableValuesHelper.createKeys(getUserContext(), false);
								IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
								Map<String, String> coreAndDisplayDomain = rulesManager.getCoreAndDisplayValues("LobCode", keys);
								
								Iterator j = ddlist.iterator();
								while(j.hasNext()){
									String str = j.next().toString();
									Iterator i = coreAndDisplayDomain.entrySet().iterator();
									while(i.hasNext()){
										Map.Entry<String, String> me = (Map.Entry) i.next();
										if(me.getKey().toString().equalsIgnoreCase(str))
										{
											dropDownValues.put(str,me.getValue().toString() );
										}
									}
								}
							}
						}
					}
				}
			}
		}
		
		
		if(operation.equalsIgnoreCase("UPDATE") || operation.equalsIgnoreCase("FROMQUICKTAB"))
		{
			Map<String, String> keys = AllowableValuesHelper.createKeys(getUserContext(), false);
			// get the RulesManagerImpl from the Current Context
			IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
			Map<String, String> coreAndDisplayDomain = rulesManager.getCoreAndDisplayValues("LobCode", keys);
			dropDownValues.putAll(coreAndDisplayDomain);
		}
		
	}
	
	public List<SelectItem> getProducerLicenseLoaSegmentLicenseLoaOptions()
	{
		return SelectHelper.setUpSelectItem(dropDownValues);
	}
	
	public List<SelectItem> getLicLOAOptions()
	{
		return SelectHelper.setUpSelectItem(dropDownValues);
	}
	
	/** 
	 *  Value Change Listener
	 *  for 
	 *  Action Field
	 * @throws BusinessObjectException 
	**/
	
	public void processAction(ValueChangeEvent event) throws ServiceManagerException, BusinessObjectException 
	{
		if (!(event.getNewValue() != null && event.getNewValue().toString().trim().equals("") && event.getOldValue() != null && event.getOldValue().toString().equals(""))) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) 
			{
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
			if(getActionfield().equalsIgnoreCase("1") || getActionfield().equalsIgnoreCase("2"))
			{
				producerLicenseSegment.setStateCode("");
				producerLicenseSegment.setLicenseType(" ");
				producerLicenseLoaSegment.setLicenseLoa("");
				producerLicenseLoaSegment.setLicenseLoaStatus("");
				producerLicenseLoaSegment.setLicLoaEffDate(new Date(System.currentTimeMillis()));
				producerLicenseLoaSegment.setLicLoaTermDate(null);
				producerLicenseLoaSegment.setLoaTermReason("");
				producerLicenseLoaSegment.setUserArea("");
				producerLicenseLoaSegment.setLastChangeDate(null);
				producerLicenseLoaSegment.setLastChangeOperator("");
				producerLicenseSegment.setLicExpirationDate(null);
				producerLicenseSegment.setLicenseNumber("");
				producerLicenseSegment.setResidentInd("N");
				producerLicenseSegment.setCountryCode("");
				producerLicenseSegment.setCorporateAgentId("");
				producerLicenseSegment.setUserArea("");
				producerLicenseSegment.setLastChangeOperator("");
				producerLicenseSegment.setLastChangeDate(null);
				setLicenseIndexSelectedRows("");
				setOperation("ADD");
				producerLoaList.clear();
			}
			else if(getActionfield().equalsIgnoreCase("3") 
					|| getActionfield().equalsIgnoreCase("4")
					|| getActionfield().equalsIgnoreCase("5")
					|| getActionfield().equalsIgnoreCase("6")
					|| getActionfield().equalsIgnoreCase("7")
					|| getActionfield().equalsIgnoreCase("8")
					|| getActionfield().equalsIgnoreCase("9"))
			{
				if(getLicenseIndexSelectedRows().trim().equalsIgnoreCase(""))
				{
					FacesUtils.addInfoMessage("actionfield",errorUtil.getMessage("no_row_sel"));
					setActionfield("");
				}
					
			}
			if(getActionfield().equalsIgnoreCase("5"))
			{	
				if(getLicenseIndexSelectedObject().getLicenseStatus().equalsIgnoreCase("T"))
				{
					FacesUtils.addInfoMessage("actionfield",errorUtil.getMessage("act_not_allowed"));
					setActionfield("");
				}
				else
				{
					producerLicenseLoaSegment.setLicenseLoaStatus("T");
					producerLicenseLoaSegment.setLicLoaTermDate(new Date(System.currentTimeMillis()));
					producerLicenseLoaSegment.setLoaTermReason("");
					licenseComments = getLicenseIndexSelectedObject().getLicUserArea();
				}
			}
			
			if(getActionfield().equalsIgnoreCase("6"))
			{
				if(getLicenseIndexSelectedObject().getLicenseStatus().equalsIgnoreCase("T"))
				{
					FacesUtils.addInfoMessage("actionfield",errorUtil.getMessage("act_not_allowed"));
					setActionfield("");
				}
				else
				{
					producerLicenseLoaSegment.setLicenseLoaStatus("T");
					producerLicenseLoaSegment.setLicLoaTermDate(new Date(System.currentTimeMillis()));
					producerLicenseLoaSegment.setLoaTermReason("");
					producerLicenseLoaSegment.setUserArea("");
					producerLicenseSegment.setUserArea("");	
				}
				
			}
					
			if(getActionfield().equalsIgnoreCase("7"))
			{
				setLoaEffDate(new Date());
				if(producerLicenseSegment.getLicenseType().equalsIgnoreCase("S")||(getLicenseIndexSelectedObject()!=null&&getLicenseIndexSelectedObject().getLicenseType().equalsIgnoreCase("S")))
				{
					FacesUtils.addErrorMessage("actionField",errorUtil.getMessage("act_not_allowed"));
				}
				else
				{
					setOperation("ADDLOA");
					try {
						getLicLOADropDownValue();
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
			
			if(getActionfield().equalsIgnoreCase("3")
					|| getActionfield().equalsIgnoreCase("4")
					|| getActionfield().equalsIgnoreCase("6")
					|| getActionfield().equalsIgnoreCase("9"))
			{
				if(producerLicenseSegment.getLicenseType().equalsIgnoreCase("S")||(getLicenseIndexSelectedObject()!=null&&getLicenseIndexSelectedObject().getLicenseType().equalsIgnoreCase("S")))
				{
					FacesUtils.addErrorMessage("actionField",errorUtil.getMessage("act_not_allowed"));
				}
			}
			else if(getActionfield().equalsIgnoreCase("5"))
			{
				if(producerLicenseSegment.getLicenseType().equalsIgnoreCase("S")||(getLicenseIndexSelectedObject()!=null&&getLicenseIndexSelectedObject().getLicenseType().equalsIgnoreCase("S")))
				{
					producerLicenseSegment.setLicExpirationDate(new Date(System.currentTimeMillis()));
					producerLicenseLoaSegment.setLicenseLoaStatus(getLicenseIndexSelectedObject().getLicenseStatus());
					producerLicenseLoaSegment.setLicLoaTermDate(null);
					producerLicenseLoaSegment.setLoaTermReason("");
					producerLicenseLoaSegment.setUserArea("");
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
	 * Set the key fields 
	 * into the Business Object
	 */
	
	private void preSubmitHook()
	{
		try 
		{
			producerLicenseSegment.setMstrCompanyCode(masterCompanyCode);
			producerLicenseSegment.setMstrAgentId(masterAgentId);
			producerLicenseSegment.setRecordType("LICENSE");
			producerLicenseLoaSegment.setMstrCompanyCode(masterCompanyCode);
			producerLicenseLoaSegment.setMstrAgentId(masterAgentId);
			producerLicenseLoaSegment.setRecordType("LICLOA");
			producerLicenseLoaSegment.setStateCode(producerLicenseSegment.getStateCode());
			producerLicenseLoaSegment.setLicenseType(producerLicenseSegment.getLicenseType());
			
			if(producerLicenseSegment.getLicenseType() != null && !producerLicenseSegment.getLicenseType().equalsIgnoreCase("S")){
				producerLicenseSegment.setCorporateAgentId("");
			}
			
			if(producerLicenseSegment.getLicExpirationDate()==null)
				producerLicenseSegment.setLicExpirationDate(DateHelper.parseDate9s("99999999",null));
			if(!producerLicenseLoaSegment.getLicenseLoaStatus().equalsIgnoreCase("T"))
				producerLicenseLoaSegment.setLicLoaTermDate(DateHelper.parseDate9s("99999999",null));
			
			if(residentInd == true)
				producerLicenseSegment.setResidentInd("Y");
			else
				producerLicenseSegment.setResidentInd("N");
			
			producerLicenseLoaSegment.setStateCode(producerLicenseSegment.getStateCode());
			producerLicenseLoaSegment.setLicenseType(producerLicenseSegment.getLicenseType());
			
			if(actionfield.equalsIgnoreCase("4") || actionfield.equalsIgnoreCase("6"))
			{
				producerLicenseLoaSegment.setOldLicenseLoa(producerLicenseLoaSegment.getLicenseLoa());
				producerLicenseLoaSegment.setOldLicenseType(producerLicenseSegment.getLicenseType());
				if(getLicenseIndexSelectedObject().getTerminationDate()!=null)
					producerLicenseLoaSegment.setOldLicLoaTermDate(getLicenseIndexSelectedObject().getTerminationDate());
				else
					producerLicenseLoaSegment.setOldLicLoaTermDate(DateHelper.parseDate9s("99991231","yyyyMMdd"));
				producerLicenseLoaSegment.setOldMstrAgentId(masterAgentId);
				producerLicenseLoaSegment.setOldMstrCompanyCode(masterCompanyCode);
				producerLicenseLoaSegment.setOldStateCode(producerLicenseSegment.getStateCode());
			}
			if(producerLicenseLoaSegment.getLicenseLoaStatus().equalsIgnoreCase("A"))
			{
				producerLicenseLoaSegment.setLicLoaTermDate(DateHelper.parseDate9s("99999999",null));
				producerLicenseLoaSegment.setLoaTermReason("");
			}
				
		} catch (BusinessObjectException e1) {
			e1.printStackTrace();
		} catch (ParseException e) {
			e.printStackTrace();
		}
	}
	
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
	
	@Override
	public String generateExcelFileToExportLicenseIndexData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Producer License");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
	        OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Producer License Data.xlsx");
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
		columnNames.add("Type");
		columnNames.add("LOA");
		columnNames.add("Status");
		columnNames.add("LOA Eff. Date");
		columnNames.add("LOA Term. Date");
		columnNames.add("Lic Ren Date");
				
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

		List<LicenseIndex> licenseExportList = getLicenseIndexTableModel();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < licenseExportList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "LicenseStateCode", licenseExportList.get(i).getStateCode()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "LicenseType", licenseExportList.get(i).getLicenseType()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "LobCode", licenseExportList.get(i).getLOA()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "LicenseStatus", licenseExportList.get(i).getLicenseStatus()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(licenseExportList.get(i).getLicenseEffectiveDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(licenseExportList.get(i).getTerminationDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(licenseExportList.get(i).getLicRenewalDate()));
		}
	}
	
	/*@SuppressWarnings("unchecked")
	private List<LicenseIndex> fetchLicenseData() {
		LicenseLoaModel licLoaReq = (LicenseLoaModel)getBean("licenseLoaModel");
		licLoaReq.setMstrCompanyCode(masterCompanyCode);
		licLoaReq.setMstrAgentId(masterAgentId);
		List<LicenseLoaModel> licenseList = new ArrayList<LicenseLoaModel>();
		
		try {
			licenseList = getProducerAuthorizationLicenseService().selectListFromLicenseLoa(licLoaReq, getUserContext());
			for(LicenseLoaModel model : licenseList)
			{
				LicenseIndex record = (LicenseIndex)getBean("licenseIndex");
				record = setBO(record, model);
				licenseIndex.add(record);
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
		return licenseIndex;
	}*/
	
	//GNWD-221/786
	  public void getNiprLicenses() throws Exception {

	    fetchNIPRXMLFromDBInLic();
	  }
	  
	  int sucessMsg = 0;
	  int failuerMsg = 0;
	  int totalCount = 0;
	  String errorCode;

		public void fetchNIPRXMLFromDBInLic() throws Exception {
			String state2;
			String licnum;
			String status3;
			String lictypecode;
			String liceffdate;
			Date effdate1;
			String licrendate;
			Date rendate1;
			String loatypecode;
			ArrayList<String> loatypecodelist = new ArrayList<String>();
			String loatype;
			ArrayList<String> loatypelist = new ArrayList<String>();
			String resstatus;
			String status1;
			String loastatus1;
			ArrayList<String> loastatus1list = new ArrayList<String>();

			Producer producer = ((PPlusUserContext) getUserContext()).getCurrentProducer();
			String NIPRXmlFromDB = "";

			// NiprModel NiprModelObj =
			// getProducerAuthorizationLicenseService().selectXmlDataFromNipr(getUserContext(),producer.getNationalProdNo().toUpperCase());
			List<NiprModel> NiprModelObj = getProducerAuthorizationLicenseService()
					.selectListXmlDataFromNipr(getUserContext(), producer.getNationalProdNo().toUpperCase());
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
				FacesUtils.addErrorMessage("No NIPR Licenses present in the database for this Producer ID.");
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

									status1 = ((org.w3c.dom.Element) eElement4).getElementsByTagName("ACTIVE").item(0)
											.getTextContent();
									resstatus = ((org.w3c.dom.Element) eElement4)
											.getElementsByTagName("RESIDENCY_STATUS").item(0).getTextContent();
									lictypecode = ((org.w3c.dom.Element) eElement4)
											.getElementsByTagName("LICENSE_CLASS_CODE").item(0).getTextContent();
									int lictypec = Integer.parseInt(lictypecode);

									NiprLicense niprLicense = getProducerAuthorizationLicenseService()
											.selectDataFromNiprLicense(getUserContext(), lictypec);

									String include;
									ArrayList<String> includelist = new ArrayList<String>();
									String resnon;
									ArrayList<String> resnonlist = new ArrayList<String>();

									if (niprLicense != null) {
										include = niprLicense.getLicenseExcludeInd();
										includelist.add(include);
										resnon = niprLicense.getResOrNonResStateInd();
										resnonlist.add(resnon);

									}
									for (int m = 0; m < includelist.size(); m++) {
										for (int k = 0; k < resnonlist.size(); k++) {

											if (status1.equalsIgnoreCase("Yes")
													&& includelist.get(m).trim().equalsIgnoreCase("N")
													&& resnonlist.get(k).trim().equalsIgnoreCase("Y")) {

												licnum = ((org.w3c.dom.Element) eElement4)
														.getElementsByTagName("LICENSE_NUM").item(0).getTextContent();
												producerLicenseSegment.setLicenseNumber(licnum);

												liceffdate = ((org.w3c.dom.Element) eElement4)
														.getElementsByTagName("DATE_ISSUE_LICENSE_ORIG").item(0)
														.getTextContent();
												effdate1 = new SimpleDateFormat("MM/dd/yyyy").parse(liceffdate);

												licrendate = ((org.w3c.dom.Element) eElement4)
														.getElementsByTagName("DATE_EXPIRE_LICENSE").item(0)
														.getTextContent();

												if (licrendate.equalsIgnoreCase("")) {
													rendate1 = DateHelper.parseDate9s("99999999", "yyyyMMdd");
												} else {
													rendate1 = new SimpleDateFormat("MM/dd/yyyy").parse(licrendate);
												}

												NodeList nList2 = ((org.w3c.dom.Element) eElement4)
														.getElementsByTagName("DETAILS");
												for (int temp22 = 0; temp22 < nList2.getLength(); temp22++) {
													Node nNode22 = nList2.item(temp22);
													if (nNode22.getNodeType() == Node.ELEMENT_NODE) {
														Node eElement22 = (Node) nNode22;
														NodeList nList22 = ((org.w3c.dom.Element) eElement22)
																.getElementsByTagName("DETAIL");

														// if (loastatus1.equalsIgnoreCase("A")) {

														for (int temp2 = 0; temp2 < nList22.getLength(); temp2++) {
															Node nNode2 = nList22.item(temp2);
															if (nNode2.getNodeType() == Node.ELEMENT_NODE) {
																Node eElement2 = (Node) nNode2;
																loastatus1 = ((org.w3c.dom.Element) eElement2)
																		.getElementsByTagName("STATUS").item(0)
																		.getTextContent();
																if (loastatus1.equalsIgnoreCase("Active")) {
																	loastatus1 = "A";
																} else {
																	loastatus1 = "T";
																}
																loastatus1list.add(loastatus1);
																if (loastatus1.equalsIgnoreCase("A")) {
																	loatypecode = ((org.w3c.dom.Element) eElement2)
																			.getElementsByTagName("LOA_CODE").item(0)
																			.getTextContent();

																	loatype = ((org.w3c.dom.Element) eElement2)
																			.getElementsByTagName("LOA").item(0)
																			.getTextContent();

																	loatypecodelist.add(loatypecode);
																}
															}
														}
														if (resnonlist.get(m).trim().equalsIgnoreCase("Y")) {
															// for (int q = 0; q < loastatus1list.size(); q++) {
															for (int i = 0; i < loatypecodelist.size(); i++) {
																String loa = "";
																try {

																	NiprLoa niprLoa = getProducerAuthorizationLicenseService()
																			.selectDataFromNiprLoa(getUserContext(),
																					loatypecodelist.get(i));
																	if (niprLoa != null) {
																		if (loatypecodelist.get(i).equalsIgnoreCase(
																				niprLoa.getLicLoaCode().toString())) {
																			loatype = niprLoa.getPplusLicLoa();
																			loatypelist.add(loatype);
																		}

																	}
																} catch (Exception e) {
																	System.out.println("SQLException " + e);
																}

															}
															// }
															producerLicenseSegment.setResidentInd("Y");
															producerLicenseSegment.setLicenseType("I");
															producerLicenseSegment.setStateCode(state2);
															producerLicenseLoaSegment.setLicenseType("I");

															for (int i = 0; i < loatypelist.size(); i++) {
																try {
																	ProducerLicenseLoaSegment niprtemp = (ProducerLicenseLoaSegment) getBean(
																			"producerLicenseLoaSegment");
																	niprtemp.setLicenseLoa(
																			loatypelist.get(i).toString());
																	niprtemp.setStateCode(state2);
																	niprtemp.setLicenseType("I");
																	niprtemp.setLicLoaEffDate(effdate1);
																	niprtemp.setLicLoaTermDate(
																			DateHelper.parseDate9s("99999999", null));
																	niprtemp.setLoaTermReason(producerLicenseLoaSegment
																			.getLoaTermReason());
																	niprtemp.setLicenseLoaStatus("A");
																	niprtemp.setMstrAgentId(
																			producerLicenseLoaSegment.getMstrAgentId());
																	niprtemp.setMstrCompanyCode(
																			producerLicenseLoaSegment
																					.getMstrCompanyCode());
																	niprtemp.setUserArea(
																			producerLicenseLoaSegment.getUserArea());
																	niprtemp.setRecordType("LICLOA");

																	producerLoaList.add(niprtemp);
																} catch (BusinessObjectException e) {
																	e.printStackTrace();
																}

															}
															addNiprLicense();
															loatypecodelist.clear();
															loatypelist.clear();
															producerLoaList.clear();
														}
														// for (int i = 0; i < producerLoaList.size(); i++) {

														// }

														else {
															producerLoaList.clear();
														}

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

			}
			totalCount = sucessMsg + failuerMsg ;
			FacesUtils.addErrorMessage("Total "+ totalCount + ": Transactions succeeded -  " + sucessMsg +" and Transactions Failed - " + failuerMsg );
			sucessMsg = 0; 
			failuerMsg = 0;
		}
	
	//GNWD-221/786
	public String addNiprLicense() {

		// delegate to business service for add processing		
		try {
			ServiceParam param = buildServiceParam();

			getProducerAuthorizationLicenseService().addLicense(param, producerLicenseSegment, producerLoaList);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			serviceResult = "success";
			sucessMsg = sucessMsg + 1;
			//FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			errorCode = e.getMessages().get(0).getCode();
			serviceResult = "fail";
			saveMessages();
			failuerMsg = failuerMsg + 1;
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			failuerMsg = failuerMsg + 1;
			saveMessages();
			return "failure";
		}

		return "success";
	}
	
}