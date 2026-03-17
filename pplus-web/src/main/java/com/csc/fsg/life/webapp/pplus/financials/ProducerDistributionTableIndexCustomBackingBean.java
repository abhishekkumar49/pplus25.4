package com.csc.fsg.life.webapp.pplus.financials;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;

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
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.Dists1Model;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfacompfaModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.Vvsova1;
import com.csc.fsg.life.pplus.arch.service.CompanyRulesMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.PolicyServicingProducerService;
import com.csc.fsg.life.pplus.biz.audit.AuditManager;
import com.csc.fsg.life.pplus.biz.audit.PPlusBaseBusinessObject;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.Notepad;
import com.csc.fsg.life.pplus.producer.bo.NotepadMain;
import com.csc.fsg.life.pplus.producer.bo.ProducerDistFinancialMaintenanceRecord;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: T0180, PPREL14-6, PPREL14-960, PPLUS-570, PPLUS-600, T0202, PPLUS-786, PPLUS-1331, T0199, ENH1267, PPLUS-2790, 
 * PPLUS-1899, PPLUSDEV-4981, ENH0784, PPLUSDEV-8496, PPLUSDEV-8064 */

public class ProducerDistributionTableIndexCustomBackingBean extends ProducerDistributionTableIndexBackingBean {

	protected Notepad notepad;
	protected NotepadMain notepadMain;

	DistModel dist = (DistModel) getBean("distModel");
	Dists1Model dists1 = (Dists1Model) getBean("dists1Model");
	String validation = "";
	ArrayList<Integer> urlIndex = new ArrayList<Integer>();

	public List distModelCopy = new ArrayList();

	private FacesErrorUtil errorUtil = null;
	private static final int RECORD_AREA_LENGTH = 6000;
	private static final String RECORD_IND_PARENT = "A";
	private static final String RECORD_IND_CHILD = "B";
	List<ProdfacompfaModel> dists1ProdfaCompfaList = new ArrayList<ProdfacompfaModel>();
	List<ProdfacompfaModel> prodfaCompfaList1 = new ArrayList<ProdfacompfaModel>();
	List<ProdfacompfaModel> dists1ProdfaCompfaFinalList = new ArrayList<ProdfacompfaModel>();
	boolean ifProducerIdChanged = false;
	boolean isRevised = false;
	/**
	 * Default constructor.
	 */
	public ProducerDistributionTableIndexCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.financials.ProducerDistributionTableIndexCustom");
	}

	public void init() throws BusinessException {

		boolean isInitialized = isInitialized();
		if (!isInitialized) {
			super.init();
			setPage("ProducerDistributionTableIndex");

		}

		PPlusUserContext pplusUserContext = (PPlusUserContext) getUserContext();
		Producer p = pplusUserContext.getCurrentProducer();

		if (getPage().equalsIgnoreCase("ProducerDistributionTableIndex")) {

			setDistributiontableIndex(-1);

		} else if (getPage().equalsIgnoreCase("ProducerDistributionIndexMaintenance")) {
			if (!getFieldChangeInd()) {
				if (getDistModelSelectedObject() == null) { // Add
					dist = (DistModel) getBean("distModel");
					dist.setCompanyCode(p.getCompanyCode());
					dist.setAgentId(p.getProducerId());

					if (tableNumber != null)
						dist.setDistTableId(tableNumber.toUpperCase());

					if ("UPDATE".equalsIgnoreCase(indMainDetailMode)) {
						dist.setSerialKeyNo(Integer.valueOf("1"));
						try {
							dist = getProducerDistributionTableIndexService().selectByPrimaryKey(getUserContext(),
									dist);
						} catch (DataAccessException e) {
							if (e.getCause() instanceof SQLException) {
								String sqlState = ((SQLException) e.getCause()).getSQLState();
								FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
							} else {
								e.printStackTrace();
								FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
							}
						}
						fillDISTS1Table(dist);

					} else {
						setIndMainDetailMode("ADD");

						if (terminationDate != null) {
							dist.setTerminationDte(terminationDate);
						} else {
							try {
								dist.setTerminationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
							} catch (ParseException e) {
								FacesUtils.addErrorMessage(e.getMessage());
								e.printStackTrace();
							}
						}
					}
				} else {
					copyDistModel(getDistModelSelectedObject(), dist);
					setIndMainDetailMode("UPDATE");
					/**
					 * DISTS1 TABLE INDEX
					 */
					fillDISTS1Table(dist);
					// try {
					// setValidationDte(DateHelper.parseDate9s("99999999",
					// "yyyyMMdd"));
					// } catch (ParseException e) {
					// FacesUtils.addErrorMessage(e.getMessage());
					// e.printStackTrace();
					// }
					setValidationDte(dist.getValidationDte());
					setLastChangeDte(dist.getLastChangeDte());
					if (validation.equalsIgnoreCase("yes")) {
						setValidationDte(new Date());
						validation = "no";
					}

				}
				setDistTableId(dist.getDistTableId());
				setTerminationDte(dist.getTerminationDte());
				if (dist.getLastChgOperator() != null)
					setLastChgOperator(dist.getLastChgOperator().toUpperCase());
				if (dist.getLastChangeDte() != null)
					setLastChangeDte(dist.getLastChangeDte());
			}
		} else if (!FacesUtils.hasErrorMessages() && getPage().equalsIgnoreCase("ProducerDistributionMaintenance")) {
			if (getFieldChangeInd()) {
				if(getMainDetailMode().equalsIgnoreCase("UPDATE")){
				//if distributed acc Id exists
				copyDists1Model(getDists1ModelSelectedObject(), dists1);
				dists1.setCredtPyeeAgtId(dists1.getCredtPyeeAgtId().trim());

				setCompElemntOrGrp(dists1.getCompElemntOrGrp());
				setProductOrGroup(dists1.getProductOrGroup());
				setMainDetailMode("UPDATE");

				setPercentSplit(dists1.getPercentSplit().doubleValue());
				setCompStartDte(dists1.getCompStartDte());
				setCompEndDte(dists1.getCompEndDte());
				try {
					if (dists1.getCompEndDte().compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd")) != 0)
						setCompEndDte(dists1.getCompEndDte());
				} catch (ParseException e) {
					e.printStackTrace();
				}
				setDists1TemplateId(dists1.getDists1TemplateId());
				setLastChangeDte(dists1.getLastChangeDte());
				setLastChgOperator(dists1.getLastChgOperator().toUpperCase());
				setTemplateInd("");
				}
				else{
					setCompElemntOrGrp("");
					setProductOrGroup("");
					setPercentSplit(0.0);
					setCredtPyeeAgtId(getCredtPyeeAgtId().trim());
					setCredtAgtAcctId("");
					setLastChangeDte(null);
					setLastChgOperator("");
					//setDists1TemplateId(getTemplateId());
				}
			}
			else if (!getFieldChangeInd()) {
				if (getDists1ModelSelectedObject() == null) { // ADD
					setMainDetailMode("ADD");
					dists1 = (Dists1Model) getBean("dists1Model");
					dists1.setCompanyCode(p.getCompanyCode());
					dists1.setDistTableId(dist.getDistTableId());
					dists1.setTerminationDte(dist.getTerminationDte());
					dists1.setAgentId(dist.getAgentId());
					dists1.setSerialKeyNo(dist.getSerialKeyNo());
					dists1.setCredtPyeeAgtId((dists1.getAgentId()).trim());
					//dists1.setDists1TemplateId(getTemplateId());
					
					setDefaultValues();

				} else { // UPDATE
 					if (ifProducerIdChanged == true) {
						// if Distribution Account Id does not exist
						if(getMainDetailMode().equalsIgnoreCase("UPDATE")){
						copyDists1Model(getDists1ModelSelectedObject(), dists1);
 						dists1.setCredtPyeeAgtId(dists1.getCredtPyeeAgtId().trim());

						setCompElemntOrGrp(dists1.getCompElemntOrGrp());
						setProductOrGroup(dists1.getProductOrGroup());
						setMainDetailMode("UPDATE");

						setPercentSplit(dists1.getPercentSplit().doubleValue());
						setCompStartDte(dists1.getCompStartDte());
						setCompEndDte(dists1.getCompEndDte());
						try {
							if (dists1.getCompEndDte().compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd")) != 0)
								setCompEndDte(dists1.getCompEndDte());
						} catch (ParseException e) {
							e.printStackTrace();
						}
						setDists1TemplateId(dists1.getDists1TemplateId());
						setCredtAgtAcctId("");
						setLastChangeDte(dists1.getLastChangeDte());
						setLastChgOperator(dists1.getLastChgOperator().toUpperCase());
						ifProducerIdChanged = false;
						}
						else{
							setCompElemntOrGrp("");
							setProductOrGroup("");
							setPercentSplit(0.0);
							setCredtPyeeAgtId(getCredtPyeeAgtId().trim());
							setCredtAgtAcctId("");
							setLastChangeDte(null);
							setLastChgOperator("");
							//setDists1TemplateId(getTemplateId());
							ifProducerIdChanged = false;
						}
					}
					else{
					copyDists1Model(getDists1ModelSelectedObject(), dists1);
					dists1.setCredtPyeeAgtId(dists1.getCredtPyeeAgtId().trim());

					setCompElemntOrGrp(dists1.getCompElemntOrGrp());
					setProductOrGroup(dists1.getProductOrGroup());
					setMainDetailMode("UPDATE");

					setPercentSplit(dists1.getPercentSplit().doubleValue());
					setCompStartDte(dists1.getCompStartDte());
					setCompEndDte(dists1.getCompEndDte());
					try {
						if (dists1.getCompEndDte().compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd")) != 0)
							setCompEndDte(dists1.getCompEndDte());
					} catch (ParseException e) {
						e.printStackTrace();
					}
					setCredtAgtAcctId(dists1.getCredtAgtAcctId());
					setLastChangeDte(dists1.getLastChangeDte());
					setLastChgOperator(dists1.getLastChgOperator().toUpperCase());
					setCredtPyeeAgtId(dists1.getCredtPyeeAgtId());
					setDists1TemplateId(dists1.getDists1TemplateId());
					}
				}
				
			}
		} else if (getPage().equalsIgnoreCase("TemplateSelection")) {

			List<DistModel> distList = getTemplates();
			aprModel.clear();

			setAprModelSelectedRows("");
			if (distList != null && !distList.isEmpty()) {

				Iterator<DistModel> distListI = distList.iterator();
				while (distListI.hasNext()) {
					DistModel tempDist = distListI.next();
					AprModel apr = (AprModel) getBean("aprModel");
					apr.setAgentId(tempDist.getAgentId().trim());
					apr.setCorporateName(tempDist.getTemplateName());
					aprModel.add(apr);

				}
			}
		}
	}

	private void copyDistModel(DistModel source, DistModel destination) {
		destination.setAgentId(source.getAgentId());
		destination.setAuthorInd(source.getAuthorInd());
		destination.setAuthorOperator(source.getAuthorOperator());
		destination.setCompanyCode(source.getCompanyCode());
		destination.setCreateDte(source.getCreateDte());
		destination.setDistTableId(source.getDistTableId());
		destination.setLastChangeDte(source.getLastChangeDte());
		destination.setLastChgOperator(source.getLastChgOperator().toUpperCase());
		destination.setSerialKeyNo(source.getSerialKeyNo());
		destination.setTemplateId(source.getTemplateId());
		destination.setTemplateName(source.getTemplateName());
		destination.setTerminationDte(source.getTerminationDte());
		destination.setTimeStamp(source.getTimeStamp());
		destination.setValidationDte(source.getValidationDte());
		destination.setUserContext(getUserContext());
		fixupSelectColumns(destination);
	}

	private void copyDists1Model(Dists1Model source, Dists1Model destination) {
		destination.setAgentId(source.getAgentId());
		destination.setCompanyCode(source.getCompanyCode());
		destination.setCompElemntOrGrp(source.getCompElemntOrGrp());
		destination.setCompStartDte(source.getCompStartDte());
		destination.setCompEndDte(source.getCompEndDte());
		destination.setCredtAgtAcctId(source.getCredtAgtAcctId());
		destination.setCredtPyeeAgtId(source.getCredtPyeeAgtId());
		destination.setDebitAgtAcctId(source.getDebitAgtAcctId());
		destination.setDebitPyeeAgtId(source.getDebitPyeeAgtId());
		destination.setDistTableId(source.getDistTableId());
		destination.setLastChangeDte(source.getLastChangeDte());
		destination.setLastChgOperator(source.getLastChgOperator().toUpperCase());
		destination.setPercentSplit(source.getPercentSplit());
		destination.setProductOrGroup(source.getProductOrGroup());
		destination.setSerialKeyNo(source.getSerialKeyNo());
		destination.setSerialKeyNoChld(source.getSerialKeyNoChld());
		destination.setTemplateInd(source.getTemplateInd());
		destination.setTerminationDte(source.getTerminationDte());
		destination.setTimeStamp(source.getTimeStamp());
		destination.setUserContext(getUserContext());
		destination.setDists1TemplateId(source.getDists1TemplateId());
		fixupSelectColumns(destination);
	}

	/**
	 * set default values for fields of ProducerDistributionMaintenance
	 */
	private void setDefaultValues() {
		setCompElemntOrGrp("");
		setProductOrGroup("");
		setPercentSplit(0.0);

		// APR
		AprModel aprModel = (AprModel) getBean("aprModel");
		aprModel.setAgentId(DAOUtils.getJustifiedString((dists1.getAgentId()).trim(), 10).toUpperCase());
		aprModel.setCompanyCode(((PPlusUserContext) getUserContext()).getCompanyCode());

		AprModel newAprModel;
		try {
			newAprModel = ((PolicyServicingProducerService) getService("policyServicingProducerService"))
					.inquireAPRByCompanyCodeAgentId(aprModel, getUserContext());
			if (newAprModel != null) {
				setCompStartDte(newAprModel.getEffectiveDte());
			} else {
				setCompStartDte(null);
			}
		} catch (DataAccessException | BusinessException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		try {
			setCompEndDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
		} catch (ParseException e) {
			e.printStackTrace();
		}
		setCredtPyeeAgtId(dists1.getCredtPyeeAgtId());
		setCredtAgtAcctId("");
		setLastChangeDte(null);
		setLastChgOperator("");
		setDists1TemplateId("");
	}

	/**
	 * get Templates for Template Selection page
	 * 
	 * @return
	 */
	private List<DistModel> getTemplates() {
		DistModel dist = (DistModel) getBean("distModel");
		dist.setCompanyCode(getUserContext().getCompanyCode());
		dist.setTemplateInd("Y");
		List<DistModel> distList = null;
		try {
			distList = getProducerDistributionTableIndexService().selectTemplatesFromDIST(getUserContext(), dist);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage("Error Occured: " + e.getMessage());
			return null;
		}
		return distList;
	}

	/**
	 * process the maintain button event click
	 * 
	 * @return
	 */
	public String processMaintain() {

		if (getPage().equalsIgnoreCase("ProducerDistributionTableIndex")) {
			setOperation("MAINTAIN_TABLE");
			setPage("ProducerDistributionIndexMaintenance");
			setFieldChangeInd(false);
			setTemplateId(null);
			setTemplateName(null);
			return "DIST_MAIN_IND";
		} else {
			setPage("ProducerDistributionMaintenance");
			setFieldChangeInd(false);
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
			.handleNavigation(FacesContext.getCurrentInstance(), null, "DIST_MAIN");
	FacesContext.getCurrentInstance().renderResponse();
			return "DIST_MAIN";
		}
	}

	private void resetMain() {
		setDists1ModelSelectedRows("");
		dists1 = (Dists1Model) getBean("dists1Model");
		setLastChangeDte(null);
		setLastChgOperator("");
	}

	/**
	 * process the add button event click
	 * 
	 * @return
	 */
	public String processAdd() {

		if (getPage().equalsIgnoreCase("ProducerDistributionTableIndex")) {
			setOperation("ADD_TABLE");
			setPage("ProducerDistributionIndexMaintenance");
			setDistModelSelectedRows("");
			setFieldChangeInd(false);
			setTemplateId(null);
			setTemplateName(null);

			try {
				setValidationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return "DIST_MAIN_IND";
		} else {
			setPage("ProducerDistributionMaintenance");
			setFieldChangeInd(false);
			setDists1ModelSelectedRows("");
			return "DIST_MAIN";
		}
	}

	/**
	 * clone the Distribution table
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	public String processIndexClone() throws BusinessObjectException {
		ServiceParam param = buildServiceParam();
		dist = getDistModelSelectedObject();

		String tempTableId = dist.getDistTableId();

		if (tableNumber != null)
			dist.setDistTableId(tableNumber.toUpperCase());
		tableNumber = "";

		try {
			if (getTerminationDate() == null) {
				dist.setTerminationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			} else {
				dist.setTerminationDte(terminationDate);
			}

			UserContext userContext = getUserContext();
			dist.setCreateDte(new Date());
			dist.setAuthorOperator(userContext.getUserId());
			dist.setValidationDte(new Date());
			dist.setLastChgOperator(userContext.getUserId().toUpperCase());
			dist.setLastChangeDte(new Date());

			indexSerialKeyNo = dist.getSerialKeyNo().longValue();
			dist.setSerialKeyNo(getDISTMaxSerialKeyNo(dist));

			getProducerDistributionTableIndexService().insertDIST(getUserContext(), dist);
			dist.setUserContext(getUserContext());
			AuditManager.audit("INSERT", (PPlusBaseBusinessObject) dist);
			// For parent record
			ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord = (ProducerDistFinancialMaintenanceRecord) getBean(
					"producerDistFinancialMaintenanceRecord");
			prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordBefore()
					.setExpandedVsamRecordArea(truncate(dist.recordAreaToString(), RECORD_AREA_LENGTH));
			prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordAfter()
					.setExpandedVsamRecordArea("");
			prodDistFinMaintenanceRecord.setRecordInd(RECORD_IND_PARENT);
			getProducerDistributionTableIndexService().add(param, prodDistFinMaintenanceRecord);

			Dists1Model dists1 = (Dists1Model) getBean("dists1Model");
			dists1.setCompanyCode(dist.getCompanyCode());
			dists1.setAgentId(dist.getAgentId());
			dists1.setDistTableId(tempTableId);
			dists1.setSerialKeyNo(indexSerialKeyNo.intValue());

			List<Dists1Model> dists1List = new ArrayList<Dists1Model>();

			dists1List = getProducerDistributionTableIndexService().selectListFromDISTS1(getUserContext(), dists1);

			if (dists1List.isEmpty()) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_child_dist_table_clone_error"));
			} else {
				for (int i = 0; i < dists1List.size(); i++) {
					Dists1Model dists1Model = (dists1List.get(i));
					dists1Model.setDistTableId(dist.getDistTableId());
					dists1Model.setSerialKeyNo(dist.getSerialKeyNo());
					dists1Model.setSerialKeyNoChld(Integer.valueOf(String.valueOf(i + 1)));
					dists1Model.setTerminationDte(dist.getTerminationDte());
					dists1Model.setLastChgOperator(userContext.getUserId().toUpperCase());
					dists1Model.setLastChangeDte(new Date());
					getProducerDistributionTableIndexService().insertDISTS1(getUserContext(), dists1Model);
					dists1Model.setTimeStamp(null);
					Dists1Model newDists1 = getProducerDistributionTableIndexService()
							.selectListFromDISTS1(getUserContext(), dists1Model).get(0);
					newDists1.setUserContext(getUserContext());
					AuditManager.audit("INSERT", (PPlusBaseBusinessObject) newDists1);
					// For child record
					ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord_child = (ProducerDistFinancialMaintenanceRecord) getBean(
							"producerDistFinancialMaintenanceRecord");
					prodDistFinMaintenanceRecord_child.getProducerDistFinancialMaintenanceRecordBasicRecordBefore()
							.setExpandedVsamRecordArea(truncate(newDists1.recordAreaToString(), RECORD_AREA_LENGTH));
					prodDistFinMaintenanceRecord_child.getProducerDistFinancialMaintenanceRecordBasicRecordAfter()
							.setExpandedVsamRecordArea("");
					prodDistFinMaintenanceRecord_child.setRecordInd(RECORD_IND_CHILD);
					getProducerDistributionTableIndexService().add(param, prodDistFinMaintenanceRecord_child);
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
		} catch (ParseException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
			return "failure";
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		FacesUtils.addInfoMessage(errorUtil.getMessage("dist_clone"));

		return "DISTRIBUTIONTAB";
	}

	/**
	 * Terminate the Distribution table
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	public String processIndexTerminate() throws BusinessObjectException {

		ServiceParam param = buildServiceParam();
		DistModel dist = getDistModelSelectedObject();
		DistModel distOrig = (DistModel) getBean("distModel");
		if (getDistModelSelectedObject() != null) {
			copyDistModel(getDistModelSelectedObject(), distOrig);
		}
		dist.setTerminationDte(terminationDate);

		try {
			UserContext userContext = getUserContext();

			dist.setLastChgOperator(userContext.getUserId().toUpperCase());
			dist.setLastChangeDte(new Date());

			getProducerDistributionTableIndexService().updateTermDIST(getUserContext(), dist);
			dist.setUserContext(getUserContext());
			AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject) distOrig);
			AuditManager.audit("UPDATE", (PPlusBaseBusinessObject) dist);
			// For parent record
			ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord = (ProducerDistFinancialMaintenanceRecord) getBean(
					"producerDistFinancialMaintenanceRecord");
			prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordBefore()
					.setExpandedVsamRecordArea(truncate(distOrig.recordAreaToString(), RECORD_AREA_LENGTH));
			prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordAfter()
					.setExpandedVsamRecordArea(truncate(dist.recordAreaToString(), RECORD_AREA_LENGTH));
			prodDistFinMaintenanceRecord.setRecordInd(RECORD_IND_PARENT);
			getProducerDistributionTableIndexService().update(param, prodDistFinMaintenanceRecord);

			Dists1Model dists1 = (Dists1Model) getBean("dists1Model");
			dists1.setCompanyCode(dist.getCompanyCode());
			dists1.setAgentId(dist.getAgentId());
			dists1.setDistTableId(dist.getDistTableId());
			dists1.setSerialKeyNo(Integer.valueOf(String.valueOf(dist.getSerialKeyNo())));

			List<Dists1Model> dists1List = new ArrayList<Dists1Model>();
			dists1List = getProducerDistributionTableIndexService().selectListFromDISTS1(getUserContext(), dists1);

			if (dists1List.isEmpty()) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_child_dist_table_term_error"));
				return "DISTRIBUTIONTAB";
			}

			dists1.setTerminationDte(dist.getTerminationDte());
			dists1.setLastChgOperator(dist.getLastChgOperator().toUpperCase());
			dists1.setLastChangeDte(dist.getLastChangeDte());
			getProducerDistributionTableIndexService().updateTermDISTS1(getUserContext(), dists1);

			Dists1Model dists1Orig = dists1List.get(0);
			dists1Orig.setUserContext(getUserContext());
			Dists1Model newDists1 = (Dists1Model) getBean("dists1Model");
			copyDists1Model(dists1Orig, newDists1);
			newDists1.setTerminationDte(dist.getTerminationDte());
			newDists1.setLastChgOperator(dist.getLastChgOperator().toUpperCase());
			newDists1.setLastChangeDte(dist.getLastChangeDte());

			AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject) dists1Orig);
			AuditManager.audit("UPDATE", (PPlusBaseBusinessObject) newDists1);
			// For child record
			ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord_child = (ProducerDistFinancialMaintenanceRecord) getBean(
					"producerDistFinancialMaintenanceRecord");
			prodDistFinMaintenanceRecord_child.getProducerDistFinancialMaintenanceRecordBasicRecordBefore()
					.setExpandedVsamRecordArea(truncate(dists1Orig.recordAreaToString(), RECORD_AREA_LENGTH));
			prodDistFinMaintenanceRecord_child.getProducerDistFinancialMaintenanceRecordBasicRecordAfter()
					.setExpandedVsamRecordArea(truncate(newDists1.recordAreaToString(), RECORD_AREA_LENGTH));
			prodDistFinMaintenanceRecord_child.setRecordInd(RECORD_IND_CHILD);
			getProducerDistributionTableIndexService().update(param, prodDistFinMaintenanceRecord_child);

			FacesUtils.addInfoMessage(errorUtil.getMessage("terminated_successfully"));
			setTerminationDate(null);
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
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		return "DISTRIBUTIONTAB";
	}

	/**
	 * process the delete button event click
	 * 
	 * @return
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 */
	public String processDelete() throws ServiceManagerException, BusinessException {

		ServiceParam param = buildServiceParam();

		if (!isUpdateAllowed()) {
			return FacesUtils.getCurrentViewId();
		}
		String outcome = null;

		try {
			if (getPage().equalsIgnoreCase("ProducerDistributionTableIndex")) {

				outcome = "DISTRIBUTIONTAB";
				DistModel dist = getDistModelSelectedObject();

				AcrModel acr = (AcrModel) getBean("acrModel");
				acr.setCompanyCode(dist.getCompanyCode());
				acr.setAgentId(dist.getAgentId());
				acr.setDistTableId(dist.getDistTableId());
				List<AcrModel> acrList = getProducerDistributionTableIndexService()
						.selectAgentProfileFromACR(getUserContext(), acr);

				if (acrList != null && !acrList.isEmpty()) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("acr_exixts"));
					return "ERROR";
				} else {
					Dists1Model dists1 = (Dists1Model) getBean("dists1Model");
					dists1.setCompanyCode(dist.getCompanyCode());
					dists1.setAgentId(dist.getAgentId());
					dists1.setDistTableId(dist.getDistTableId());
					dists1.setSerialKeyNo(Integer.valueOf(String.valueOf(dist.getSerialKeyNo())));

					List<Dists1Model> dists1List = new ArrayList<Dists1Model>();
					dists1List = getProducerDistributionTableIndexService().selectListFromDISTS1(getUserContext(),
							dists1);

					if (dists1List != null && dists1List.size() > 0) {
						getProducerDistributionTableIndexService().deleteDISTS1(getUserContext(), dists1);
						dists1 = dists1List.get(0);
						dists1.setUserContext(getUserContext());
						AuditManager.audit("DELETE", (PPlusBaseBusinessObject) dists1);

						// For child record
						ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord_child = (ProducerDistFinancialMaintenanceRecord) getBean(
								"producerDistFinancialMaintenanceRecord");
						prodDistFinMaintenanceRecord_child.getProducerDistFinancialMaintenanceRecordBasicRecordBefore()
								.setExpandedVsamRecordArea(truncate(dists1.recordAreaToString(), RECORD_AREA_LENGTH));
						prodDistFinMaintenanceRecord_child.getProducerDistFinancialMaintenanceRecordBasicRecordAfter()
								.setExpandedVsamRecordArea("");
						prodDistFinMaintenanceRecord_child.setRecordInd(RECORD_IND_CHILD);
						getProducerDistributionTableIndexService().delete(param, prodDistFinMaintenanceRecord_child);
					}

					getProducerDistributionTableIndexService().deleteDIST(getUserContext(), dist);
					dist.setUserContext(getUserContext());
					AuditManager.audit("DELETE", (PPlusBaseBusinessObject) dist);

					// For parent record
					ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord = (ProducerDistFinancialMaintenanceRecord) getBean(
							"producerDistFinancialMaintenanceRecord");
					prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordBefore()
							.setExpandedVsamRecordArea(truncate(dist.recordAreaToString(), RECORD_AREA_LENGTH));
					prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordAfter()
							.setExpandedVsamRecordArea("");
					prodDistFinMaintenanceRecord.setRecordInd(RECORD_IND_PARENT);
					getProducerDistributionTableIndexService().delete(param, prodDistFinMaintenanceRecord);
				}

				// checking if this is the last table with a particular table id
				int tableCount = 0;
				for (int i = 0; i < getDistModel().size(); i++) {
					if (((DistModel) (getDistModel().get(i))).getDistTableId().equalsIgnoreCase(dist.getDistTableId()))
						tableCount++;
				}
				if (tableCount == 1) { // if last table , then delete the notes
										// record.
					try {
						InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
						inquiryRequest.init(getUserContext());

						inquiryRequest.setCompanyCode(dist.getCompanyCode());
						inquiryRequest.setAgentId(dist.getAgentId());
						inquiryRequest.setNoteType("DIST");
						inquiryRequest.setDistTableId(dist.getDistTableId());
						notepad = (Notepad) getProducerDistributionTableIndexService().inquireNotepad(param,
								inquiryRequest);
						String timeStamp = notepad.getTimeStamp();

						notepad = (Notepad) getBean("notepad");
						notepad.setCompanyCode(dist.getCompanyCode());
						notepad.setAgentId(dist.getAgentId());
						notepad.setDistTableId(dist.getDistTableId());
						notepad.setNoteType("DIST");
						notepad.setTimeStamp(timeStamp);
						getProducerDistributionTableIndexService().deleteNotepad(param, notepad);

					} catch (BusinessException e) {
						String errorCode = ((BusinessMessage) (e.getMessages().get(0))).getCode();
						if (errorCode == null || !errorCode.equalsIgnoreCase("D211")) {
							e.printStackTrace();
							FacesUtils.addErrorMessages(e);
							return "failure";
						}
						return "success";
					}
				}

				FacesUtils.addInfoMessage("deleted successfully");
				FacesUtils.resetManagedBean("ProducerDistributionTableIndexBackingBean");

			} else {
				dists1 = getDists1ModelSelectedObject();
				outcome = "DIST_MAIN_IND";
				if (!updateDist())
					return "ERROR";

				dists1.setUserContext(getUserContext());
				AuditManager.audit("DELETE", (PPlusBaseBusinessObject) dists1);
				getProducerDistributionTableIndexService().delete2DISTS1(getUserContext(), dists1);

				// For child record
				ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord_child = (ProducerDistFinancialMaintenanceRecord) getBean(
						"producerDistFinancialMaintenanceRecord");
				prodDistFinMaintenanceRecord_child.getProducerDistFinancialMaintenanceRecordBasicRecordBefore()
						.setExpandedVsamRecordArea(truncate(dists1.recordAreaToString(), RECORD_AREA_LENGTH));
				prodDistFinMaintenanceRecord_child.getProducerDistFinancialMaintenanceRecordBasicRecordAfter()
						.setExpandedVsamRecordArea("");
				prodDistFinMaintenanceRecord_child.setRecordInd(RECORD_IND_CHILD);
				getProducerDistributionTableIndexService().delete(param, prodDistFinMaintenanceRecord_child);
				setFieldChangeInd(false);
				invalidate();
				setPage("ProducerDistributionIndexMaintenance");
			}

		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		}
		return outcome;
	}

	/**
	 * fill dists1Model list
	 * 
	 * @param dist
	 */
	private void fillDISTS1Table(DistModel dist) {
		Dists1Model dists1 = (Dists1Model) getBean("dists1Model");
		dists1.setCompanyCode(dist.getCompanyCode());
		dists1.setAgentId(dist.getAgentId());
		dists1.setDistTableId(dist.getDistTableId());
		dists1.setSerialKeyNo(Integer.valueOf(String.valueOf(dist.getSerialKeyNo())));
		dists1.setTerminationDte(dist.getTerminationDte());

		try {
			dists1Model = getProducerDistributionTableIndexService().selectListFromDISTS1(getUserContext(), dists1);
			if (dists1Model != null && dists1Model.size() > 0) {
				for (int i = 0; i < dists1Model.size(); i++) {
					Dists1Model model = (Dists1Model) dists1Model.get(i);
					model.setCompElemntOrGrpDisplayValue(SelectHelper.getDisplayValue(getUserContext(),
							"CompensationElement", model.getCompElemntOrGrp()));
					model.setProductOrGroupDisplayValue(SelectHelper.getDisplayValue(getUserContext(),
							"PRHIS1Prod_Group", model.getProductOrGroup()));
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

	/**
	 * process the Back to index button event click
	 * 
	 * @return
	 */
	public String processBackToIndex() throws BusinessException {
		if (getPage().equalsIgnoreCase("ProducerDistributionMaintenance")) {
			setPage("ProducerDistributionIndexMaintenance");
			resetMain();
			setFieldChangeInd(false);
			return "DIST_MAIN_IND";
		} else {
			setPage("ProducerDistributionTableIndex");
			setFieldChangeInd(false);
			resetIndMain();
			return "DISTRIBUTIONTAB";
		}
	}

	/**
	 * process the Select Template button event click
	 * 
	 * @return
	 */
	public String selectTemplate() {
		setPage("TemplateSelection");
		setDists1ModelSelectedRows("");
		setTemplateType("DISTRIBUTION TABLES");
		return "DIST_TEMP_SEL";
	}

	/**
	 * process the Use Template button event click
	 * 
	 * @return
	 */
	public String processTemplate() throws BusinessObjectException {

		ServiceParam param = buildServiceParam();
		if (getTemplateId() == null || getTemplateId().trim().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage("templateId", errorUtil.getMessage("no_temp_id"));
			return "ERROR";
		}

		try {

			DistModel requestModel = (DistModel) getBean("distModel");
			requestModel.setAgentId(getTemplateId());
			requestModel.setCompanyCode(getUserContext().getCompanyCode());
			requestModel.setTemplateInd("Y");
			DistModel distModel = (DistModel) getProducerDistributionTableIndexService()
					.selectTemplateFromDIST(getUserContext(), requestModel);
			if (distModel == null) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("record_not_found") + " " + getTemplateId());
				return "ERROR";
			}

			setTemplateName(distModel.getTemplateName());

			if (getTemplateName() == null) {
				FacesUtils.addErrorMessage("templateId", errorUtil.getMessage("non_existing_temp_id"));
				return "ProducerDistributionIndexMaintenance";
			}
			dists1 = (Dists1Model) getBean("dists1Model");
			dists1.setCompanyCode(dist.getCompanyCode());
			dists1.setAgentId(getTemplateId());
			dists1.setDistTableId("999");
			dists1.setSerialKeyNo(Integer.valueOf("1"));
			requestModel = (DistModel) getBean("distModel");
			requestModel.init(getUserContext());

			List<Dists1Model> dists1List = getProducerDistributionTableIndexService()
					.selectListFromDISTS1(getUserContext(), dists1);
			if (dists1List.isEmpty()) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("orig_record_not_found"));
				return "ProducerDistributionIndexMaintenance";
			}
			String distModelProcess = "ADD";

			if (dist.getSerialKeyNo() == null)
				dist.setSerialKeyNo(getDISTMaxSerialKeyNo(dist));
			else {
				distModelProcess = "UPDATE";
				copyDistModel(dist, requestModel);
			}
			dist.setTemplateId(getTemplateId());
			dist.setTemplateInd("N");
			dist.setTemplateName(getTemplateName());
			if (distModelProcess.equalsIgnoreCase("ADD")) {
				dist.setAuthorInd("");
				dist.setAuthorOperator("");
				dist.setTerminationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				dist.setCreateDte(new Date());
			}
			dist.setValidationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			dist.setLastChgOperator(getUserContext().getUserId().toUpperCase());
			dist.setLastChangeDte(new Date());

			if (distModelProcess.equals("ADD")) {
				getProducerDistributionTableIndexService().insertDIST(getUserContext(), dist);
				dist.setUserContext(getUserContext());
				AuditManager.audit("INSERT", (PPlusBaseBusinessObject) dist);

				// For parent record
				ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord = (ProducerDistFinancialMaintenanceRecord) getBean(
						"producerDistFinancialMaintenanceRecord");
				prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordBefore()
						.setExpandedVsamRecordArea(truncate(dist.recordAreaToString(), RECORD_AREA_LENGTH));
				prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordAfter()
						.setExpandedVsamRecordArea("");
				prodDistFinMaintenanceRecord.setRecordInd(RECORD_IND_PARENT);
				getProducerDistributionTableIndexService().add(param, prodDistFinMaintenanceRecord);
			} else {
				getProducerDistributionTableIndexService().updateDIST(getUserContext(), dist);
				dist.setUserContext(getUserContext());
				AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject) requestModel);
				AuditManager.audit("UPDATE", (PPlusBaseBusinessObject) dist);
				// For parent record
				ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord = (ProducerDistFinancialMaintenanceRecord) getBean(
						"producerDistFinancialMaintenanceRecord");
				prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordBefore()
						.setExpandedVsamRecordArea(truncate(requestModel.recordAreaToString(), RECORD_AREA_LENGTH));
				prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordAfter()
						.setExpandedVsamRecordArea(truncate(dist.recordAreaToString(), RECORD_AREA_LENGTH));
				prodDistFinMaintenanceRecord.setRecordInd(RECORD_IND_PARENT);
				getProducerDistributionTableIndexService().update(param, prodDistFinMaintenanceRecord);
			}

			for (int i = 0; i < dists1List.size(); i++) {
				Dists1Model dists1Model = dists1List.get(i);
				dists1Model.setAgentId(dist.getAgentId());
				dists1Model.setDistTableId(dist.getDistTableId());
				dists1Model.setSerialKeyNo(dist.getSerialKeyNo());
				dists1Model.setSerialKeyNoChld(getDISTS1MaxSerialKeyNoChld(dists1Model));
				dists1Model.setTerminationDte(dist.getTerminationDte());
				dists1Model.setLastChgOperator(getUserContext().getUserId().toUpperCase());
				dists1Model.setLastChangeDte(new Date());
				// dists1Model.setTemplateInd("Y");
				dists1Model.setTemplateInd("N");
				dists1Model.setDists1TemplateId(dist.getTemplateId());
				getProducerDistributionTableIndexService().insertDISTS1(getUserContext(), dists1Model);
				dists1Model.setTimeStamp(null);
				Dists1Model newDists1 = getProducerDistributionTableIndexService()
						.selectListFromDISTS1(getUserContext(), dists1Model).get(0);
				newDists1.setUserContext(getUserContext());
				AuditManager.audit("INSERT", (PPlusBaseBusinessObject) newDists1);
				// For child record
				ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord_child = (ProducerDistFinancialMaintenanceRecord) getBean(
						"producerDistFinancialMaintenanceRecord");
				prodDistFinMaintenanceRecord_child.getProducerDistFinancialMaintenanceRecordBasicRecordBefore()
						.setExpandedVsamRecordArea(truncate(newDists1.recordAreaToString(), RECORD_AREA_LENGTH));
				prodDistFinMaintenanceRecord_child.getProducerDistFinancialMaintenanceRecordBasicRecordAfter()
						.setExpandedVsamRecordArea("");
				prodDistFinMaintenanceRecord_child.setRecordInd(RECORD_IND_CHILD);
				getProducerDistributionTableIndexService().add(param, prodDistFinMaintenanceRecord_child);
			}
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
			return "ERROR";
		} catch (ParseException e) {
			e.printStackTrace();
			return "ERROR";
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "ERROR";
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "ERROR";
		}
		setFieldChangeInd(false);
		setIndMainDetailMode("UPDATE");

		return "DIST_MAIN_IND";
	}

	/**
	 * Validate the dists1 record
	 * 
	 * @return
	 */
	public String processValidate() {

		try {
			if (dists1Model != null && dists1Model.size() > 0) {
				DistModel distModel = getDistModelSelectedObject();

				// PPLUS-1747
				if (distModel == null)
					distModel = dist;
				if (getValidationDte().compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd")) != 0) {
					setValidationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
					distModel.setValidationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
					distModel.setLastChgOperator(getUserContext().getUserId().toUpperCase());
					distModel.setLastChangeDte(new Date());
					getProducerDistributionTableIndexService().updateValidDIST(getUserContext(), distModel);
					distModel.setUserContext(getUserContext());
					AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject) dist);
					AuditManager.audit("UPDATE", (PPlusBaseBusinessObject) distModel);
					FacesUtils.addInfoMessage(errorUtil.getMessage("table_unauthorized"));
				} else {
					return validateDistributionLines(distModel);
				}
			} else {
				FacesUtils.addInfoMessage(errorUtil.getMessage("no_distribution_lines"));
			}
		} catch (ParseException e) {
			e.printStackTrace();
			String message = e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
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
		return "success";
	}

	/**
	 * 
	 * @param distModel
	 * @return
	 */
	private String validateDistributionLines(DistModel distModel) {

		validateAgent();
		if (FacesUtils.hasErrorMessages())
			return "failure";

		Vvsova1 validate = (Vvsova1) getBean("vvsova1");
		try {
			validate.init(getUserContext());
			validate.setInputCompanyCode(distModel.getCompanyCode());
			validate.setInputAgentId(DAOUtils.getJustifiedString(distModel.getAgentId().trim(), 10).toUpperCase());
			validate.setInputTableId(distModel.getDistTableId());
			validate.setInputTerminationDate(distModel.getTerminationDte());
			validate = (Vvsova1) getProducerDistributionTableIndexService().validate(buildServiceParam(), validate);
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
			return "failure";
		} catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "failure";
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "failure";
		}

		if (validate.getReturnValidationStatusInd() != null) {
			if (validate.getReturnValidationStatusInd().equals("Y")) {
				distModel.setAuthorInd(validate.getReturnAuthRequiredInd());
				distModel.setValidationDte(new Date());
				distModel.setLastChgOperator(getUserContext().getUserId().toUpperCase());
				distModel.setLastChangeDte(new Date());
				try {
					getProducerDistributionTableIndexService().updateDIST(getUserContext(), distModel);
					distModel.setUserContext(getUserContext());
					AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject) dist);
					AuditManager.audit("UPDATE", (PPlusBaseBusinessObject) distModel);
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
				setValidationDte(distModel.getValidationDte());
				FacesUtils.addInfoMessage(errorUtil.getMessage("successful_validation"));
			} else {
				if (validate.getVvsova1ReturnErrorEntries() == null || validate.getVvsova1ReturnErrorEntries().size() == 0){
					FacesUtils.addErrorMessage(
							errorUtil.getMessage("val_ind") + " " + validate.getReturnValidationStatusInd());
				} else {
					for (int i = 0; i < validate.getVvsova1ReturnErrorEntries().size(); i++) {
						FacesUtils.addErrorMessage(validate.getVvsova1ReturnErrorEntries().get(i).getErrLineNumber()
								+ " " + validate.getVvsova1ReturnErrorEntries().get(i).getErrCodeLiteral() + " "
								+ validate.getVvsova1ReturnErrorEntries().get(i).getErrMessage() + " "
								+ validate.getVvsova1ReturnErrorEntries().get(i).getErrCompEleGrp() + " "
								+ validate.getVvsova1ReturnErrorEntries().get(i).getErrProdOrGrp() + " "
								+ DateHelper.toFormattedString(validate.getVvsova1ReturnErrorEntries().get(i).getErrBeginDate()));
					}
				}
			}
		}

		return "success";
	}

	/**
	 * Validate the Agent ID
	 */
	private void validateAgent() {
		AprModel request = (AprModel) getBean("aprModel");
		request.setCompanyCode(dist.getCompanyCode());
		request.setAgentId(dist.getAgentId());
		try {
			AprModel aprModel = getProducerDistributionTableIndexService().inquireAPRByCompanyCodeAgentId(request,
					getUserContext());
			if (aprModel != null) {
				String agentStatus = aprModel.getAgentStatus();
				if (agentStatus.equalsIgnoreCase("T") || agentStatus.equalsIgnoreCase("I")) {
					FacesUtils.addErrorMessage(dist.getAgentId() + " " + errorUtil.getMessage("agt_terminated"));
				}
			} else
				FacesUtils.addErrorMessage(dist.getAgentId() + " " + errorUtil.getMessage("agt_not_found"));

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
	 * Update Dist Model
	 * 
	 * @return
	 * @throws DataAccessException
	 */
	private boolean updateDist() throws DataAccessException {
		DistModel requestModel = (DistModel) getBean("distModel");
		ServiceParam param = buildServiceParam();
		requestModel.setCompanyCode(dists1.getCompanyCode());
		requestModel.setAgentId(dists1.getAgentId());
		requestModel.setDistTableId(dists1.getDistTableId());
		requestModel.setSerialKeyNo(dists1.getSerialKeyNo());

		try {
			DistModel distModel = getProducerDistributionTableIndexService().selectByPrimaryKey(getUserContext(),
					requestModel);
			copyDistModel(distModel, requestModel);

			distModel.setValidationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			setValidationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));

			distModel.setLastChgOperator(getUserContext().getUserId().toUpperCase());
			distModel.setLastChangeDte(new Date());
			getProducerDistributionTableIndexService().updateDIST(getUserContext(), distModel);
			distModel.setUserContext(getUserContext());
			AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject) requestModel);
			AuditManager.audit("UPDATE", (PPlusBaseBusinessObject) distModel);
			// For parent record
			ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord = (ProducerDistFinancialMaintenanceRecord) getBean(
					"producerDistFinancialMaintenanceRecord");
			prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordBefore()
					.setExpandedVsamRecordArea(truncate(requestModel.recordAreaToString(), RECORD_AREA_LENGTH));
			prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordAfter()
					.setExpandedVsamRecordArea(truncate(distModel.recordAreaToString(), RECORD_AREA_LENGTH));
			prodDistFinMaintenanceRecord.setRecordInd(RECORD_IND_PARENT);
			getProducerDistributionTableIndexService().update(param, prodDistFinMaintenanceRecord);
			dist = distModel;
		} catch (ParseException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
			return false;
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return false;
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return false;
		}
		return true;
	}

	public void invalidate() {

		UserContext userContext = getUserContext();

		try {
			if (getOperation().equalsIgnoreCase("ADD_TABLE")) {

				int index = -1;
				int count = 0;

				DistModel dist = (DistModel) getBean("distModel");
				dist.setCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());
				dist.setAgentId(((PPlusUserContext) getUserContext()).getCurrentProducer().getProducerId());
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");

				distModel = getProducerDistributionTableIndexService().selectListFromDIST(getUserContext(), dist);
				DistModel distTable = (DistModel) getBean("distModel");
				for (int i = 0; i < getDistModel().size(); i++) {
					index++;
					if (((DistModel) (getDistModel().get(i))).getDistTableId().equalsIgnoreCase(getTableNumber())
							&& ((DistModel) (getDistModel().get(i))).getTerminationDte()
									.compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd")) == 0) {
						count++;

						distTable.setCompanyCode(((DistModel) (getDistModel().get(i))).getCompanyCode());
						distTable.setAgentId(((DistModel) (getDistModel().get(i))).getAgentId());
						distTable.setDistTableId(((DistModel) (getDistModel().get(i))).getDistTableId());
						distTable.setSerialKeyNo(((DistModel) (getDistModel().get(i))).getSerialKeyNo());
						distTable.setTerminationDte(((DistModel) (getDistModel().get(i))).getTerminationDte());
						distTable.setLastChgOperator(
								((DistModel) (getDistModel().get(i))).getLastChgOperator().toUpperCase());
						distTable.setLastChangeDte(((DistModel) (getDistModel().get(i))).getLastChangeDte());
						distTable.setCreateDte(((DistModel) (getDistModel().get(i))).getCreateDte());
						distTable.setValidationDte(((DistModel) (getDistModel().get(i))).getValidationDte());
						distTable.setTimeStamp(((DistModel) (getDistModel().get(i))).getTimeStamp());
						distTable.setTemplateInd(((DistModel) (getDistModel().get(i))).getTemplateInd());
						distTable.setTemplateId(((DistModel) (getDistModel().get(i))).getTemplateId());

					}

					if (count > 0)
						break;

				}

				if (getValidationDte().compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd")) != 0)

				{

					distTable.setValidationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
					setValidationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				}

				distTable.setLastChgOperator(userContext.getUserId().toUpperCase());
				distTable.setLastChangeDte(new Date());

				getProducerDistributionTableIndexService().updateValidDIST(getUserContext(), distTable);
				distTable.setUserContext(getUserContext());
			} else {

				DistModel dist = (DistModel) getBean("distModel");

				dist = getDistModelSelectedObject();
				if (getDistModelSelectedObject().getValidationDte()
						.compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd")) != 0)

				{

					dist.setValidationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
					setValidationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				}
				userContext = getUserContext();

				dist.setLastChgOperator(userContext.getUserId().toUpperCase());
				dist.setLastChangeDte(new Date());

				getProducerDistributionTableIndexService().updateValidDIST(getUserContext(), dist);
				dist.setUserContext(getUserContext());
			}

		} catch (ParseException e) {
			e.printStackTrace();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}
	}

	/**
	 * process the submit button event clicked
	 * 
	 * @return
	 */
	public String processSubmit() {

		if (!isUpdateAllowed()) {
			return FacesUtils.getCurrentViewId();
		}
		boolean result = true;
		if (mainDetailMode.equalsIgnoreCase("ADD"))
			result = processMainAdd();
		else if (mainDetailMode.equalsIgnoreCase("UPDATE"))
			result = processUpdate();

		if (result) {
			/////////
			// if(getOperation().equalsIgnoreCase("MAINTAIN_TABLE"))
			// {
			invalidate();
			// }
			///////
			setFieldChangeInd(false);
			setPage("ProducerDistributionIndexMaintenance");
			return "DIST_MAIN_IND";
		} else{
			//if(!FacesUtils.hasErrorMessages())
				return "DIST_MAIN";
		}
	}

	public String Export() {
		boolean result = true;
		if (!isUpdateAllowed()) {
			return FacesUtils.getCurrentViewId();
		}

		if (mainDetailMode.equalsIgnoreCase("ADD"))
			result = processMainAdd();
		else if (mainDetailMode.equalsIgnoreCase("UPDATE"))
			result = processUpdate();

		if (result) {
			setFieldChangeInd(false);
			setPage("ProducerDistributionIndexMaintenance");
			return "DIST_MAIN_IND";
		} else
			return "DIST_MAIN";
	}

	/**
	 * Add Dists1 record
	 * 
	 * @return
	 */
	private boolean processMainAdd() {

		ServiceParam param = buildServiceParam();

		if (!validateData())
			return false;
		try {
			DistModel distModel = (DistModel) getBean("distModel");
			DistModel distModelPrev = (DistModel) getBean("distModel");

			distModel.setCompanyCode(dists1.getCompanyCode());
			distModel.setAgentId(dists1.getAgentId());
			distModel.setDistTableId(dists1.getDistTableId());
			String distModelProcess = "ADD";
			isRevised=false;
			validationErrorsProcessAction="";
			if (dists1.getSerialKeyNo() == null)
				distModel.setSerialKeyNo(getDISTMaxSerialKeyNo(distModel));
			else {
				distModel.setSerialKeyNo(dists1.getSerialKeyNo());
				List<DistModel> distList = getProducerDistributionTableIndexService()
						.selectListFromDIST(getUserContext(), distModel);
				if (!distList.isEmpty()) {
					distModel = distList.get(0);
					distModelProcess = "UPDATE";
					copyDistModel(distModel, distModelPrev);
				}
			}
			distModel.setTemplateId("");
			distModel.setTemplateInd("N");
			distModel.setTemplateName("");
			if (distModel.getTerminationDte() == null)
				distModel.setTerminationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));

			distModel.setValidationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			distModel.setCreateDte(new Date());
			distModel.setAuthorInd("N");
			distModel.setAuthorOperator(" ");

			distModel.setLastChgOperator(getUserContext().getUserId().toUpperCase());
			distModel.setLastChangeDte(new Date());
			if (distModelProcess.equals("ADD")) {
				getProducerDistributionTableIndexService().insertDIST(getUserContext(), distModel);
				distModel.setUserContext(getUserContext());
				AuditManager.audit("INSERT", (PPlusBaseBusinessObject) distModel);
				ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord = (ProducerDistFinancialMaintenanceRecord) getBean(
						"producerDistFinancialMaintenanceRecord");
				prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordBefore()
						.setExpandedVsamRecordArea(truncate(distModel.recordAreaToString(), RECORD_AREA_LENGTH));
				prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordAfter()
						.setExpandedVsamRecordArea("");
				prodDistFinMaintenanceRecord.setRecordInd(RECORD_IND_PARENT);
				getProducerDistributionTableIndexService().add(param, prodDistFinMaintenanceRecord);
			} else {
				getProducerDistributionTableIndexService().updateDIST(getUserContext(), distModel);
				distModel.setUserContext(getUserContext());
				AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject) distModelPrev);
				AuditManager.audit("UPDATE", (PPlusBaseBusinessObject) distModel);
				ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord = (ProducerDistFinancialMaintenanceRecord) getBean(
						"producerDistFinancialMaintenanceRecord");
				prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordBefore()
						.setExpandedVsamRecordArea(truncate(distModelPrev.recordAreaToString(), RECORD_AREA_LENGTH));
				prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordAfter()
						.setExpandedVsamRecordArea(truncate(distModel.recordAreaToString(), RECORD_AREA_LENGTH));
				prodDistFinMaintenanceRecord.setRecordInd(RECORD_IND_PARENT);
				getProducerDistributionTableIndexService().update(param, prodDistFinMaintenanceRecord);
			}
			dist = distModel;

			dists1.setSerialKeyNo(distModel.getSerialKeyNo());
			dists1.setSerialKeyNoChld(getDISTS1MaxSerialKeyNoChld(dists1));
			dists1.setCompElemntOrGrp(getCompElemntOrGrp());
			dists1.setProductOrGroup(getProductOrGroup());

			setDists1Fields(dists1);

			dists1.setTerminationDte(distModel.getTerminationDte());

			getProducerDistributionTableIndexService().insertDISTS1(getUserContext(), dists1);
			dists1.setTimeStamp(null);
			Dists1Model newDists1 = getProducerDistributionTableIndexService()
					.selectListFromDISTS1(getUserContext(), dists1).get(0);
			newDists1.setUserContext(getUserContext());
			AuditManager.audit("INSERT", (PPlusBaseBusinessObject) newDists1);
			setMainDetailMode("UPDATE");
			setIndMainDetailMode("UPDATE");
			ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord = (ProducerDistFinancialMaintenanceRecord) getBean(
					"producerDistFinancialMaintenanceRecord");
			prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordBefore()
					.setExpandedVsamRecordArea(truncate(newDists1.recordAreaToString(), RECORD_AREA_LENGTH));
			prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordAfter()
					.setExpandedVsamRecordArea("");
			prodDistFinMaintenanceRecord.setRecordInd(RECORD_IND_CHILD);
			getProducerDistributionTableIndexService().add(param, prodDistFinMaintenanceRecord);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
			return false;
		} catch (ParseException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
			return false;
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return false;
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return false;
		}
		return true;
	}

	/**
	 * validate the entered data
	 * 
	 * @return
	 */
	private boolean validateData() {
		if(isRevised != true){
			// validate
			if (getCompElemntOrGrp().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("compElemntOrGrp", errorUtil.getMessage("invalid_comp_element"));
				return false;
			}
			if (getProductOrGroup().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("productOrGroup", errorUtil.getMessage("invalid_plan_product"));
				return false;
			}	
			if (getCompStartDte() == null || getCompStartDte().toString().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("mainform:compStartDte", errorUtil.getMessage("no_strt_dte"));
				return false;
			}else if (getCompEndDte() != null && !getCompEndDte().toString().trim().equalsIgnoreCase("")) {
			if (getCompEndDte().before(getCompStartDte()) != false){
						FacesUtils.addErrorMessage("mainform:compEndDte", errorUtil.getMessage("end_dte_lt_strt_dte"));
						return false;
				}
			}
			if (getCredtAgtAcctId().trim().equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage("credtAgtAcctId", errorUtil.getMessage("invalid_prod_credit_acc"));
				return false;
			}

			if (getCredtPyeeAgtId().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("credtPyeeAgtId", errorUtil.getMessage("invalid__payee_credit_prod_id"));
				return false;
			}
			if (!getCredtAgtAcctId().trim().equals("") && !getCredtPyeeAgtId().trim().equals("")) {
				// Check whether the entered Agent Account Id exists in
				// PRODFA(Producer Financial Account)
				ProdfaModel prodfa = (ProdfaModel) getBean("prodfaModel");
				prodfa.setCompanyCode(dists1.getCompanyCode());
				prodfa.setProducerId(DAOUtils.getJustifiedString(getCredtPyeeAgtId().trim().toUpperCase(), 10));
				prodfa.setAgtAcctId(getCredtAgtAcctId().trim());

				try {
					List<ProdfaModel> accountList = getProducerDistributionTableIndexService().selectListFromPRODFA(prodfa,
							getUserContext());
					if (accountList == null || accountList.size() == 0) {
						FacesUtils.addErrorMessage("credtAgtAcctId",
								errorUtil.getMessage("no_prod_credit_acc_prodfa_table"));
					}else {
						if (!accountList.get(0).getStatusCd().equalsIgnoreCase("A")) {
							isRealtimeValidationWarningMessageDialogVisible = true;
							FacesUtils.addErrorMessage("");
							isRevised = true;
							return false;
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
			
			if (FacesUtils.hasErrorMessages()){
				isRevised = true;
				return false;
			}
		}
		isRevised = true;
		return true;
	}

	/**
	 * get Maximum SerialKeyNoChld for DISTS1
	 * 
	 * @param dists1
	 * @param getProducerDistributionTableIndexService()
	 * @return
	 * @throws DataAccessException
	 * @throws BusinessException
	 */
	private Integer getDISTS1MaxSerialKeyNoChld(Dists1Model dists1) throws DataAccessException, BusinessException {

		Dists1Model dists1M = (Dists1Model) getBean("dists1Model");
		dists1M.setCompanyCode(dists1.getCompanyCode());
		dists1M.setAgentId(dists1.getAgentId());
		dists1M.setDistTableId(dists1.getDistTableId());
		dists1M.setSerialKeyNo(dists1.getSerialKeyNo());

		List<Dists1Model> list = new ArrayList<Dists1Model>();
		list = getProducerDistributionTableIndexService().selectListFromDISTS1(getUserContext(), dists1M);

		int maxSerialKeyNoChld = Integer.valueOf("1");
		if (!list.isEmpty()) {
			for (int i = 0; i < list.size(); i++) {
				if (list.get(i).getSerialKeyNoChld() != null) {
					int check = list.get(i).getSerialKeyNoChld().intValue();
					if (check > maxSerialKeyNoChld) {
						maxSerialKeyNoChld = check;
					}
				}
			}
			maxSerialKeyNoChld++;
		}

		return Integer.valueOf(String.valueOf(maxSerialKeyNoChld));
	}

	/**
	 * get Maximum SerialKeyNoChld for DIST
	 * 
	 * @param dist
	 * @return
	 * @throws DataAccessException
	 * @throws BusinessException
	 */
	private Integer getDISTMaxSerialKeyNo(DistModel dist) throws DataAccessException, BusinessException {

		DistModel distM = (DistModel) getBean("distModel");
		distM.setCompanyCode(dist.getCompanyCode());
		distM.setAgentId(dist.getAgentId());
		distM.setDistTableId(dist.getDistTableId());
		distM.setSerialKeyNo(dist.getSerialKeyNo());

		List<DistModel> list = new ArrayList<DistModel>();
		list = getProducerDistributionTableIndexService().selectListFromDIST(getUserContext(), distM);

		int maxSerialKeyNo = Integer.valueOf("1");
		if (!list.isEmpty()) {
			for (int i = 0; i < list.size(); i++) {
				if (list.get(i).getSerialKeyNo() != null) {
					int check = list.get(i).getSerialKeyNo().intValue();
					if (check > maxSerialKeyNo) {
						maxSerialKeyNo = check;
					}
				}
			}
			maxSerialKeyNo++;
		}

		return Integer.valueOf(String.valueOf(maxSerialKeyNo));
	}

	/**
	 * Update Dist and Dists1
	 * 
	 * @return
	 */
	private boolean processUpdate() {

		ServiceParam param = buildServiceParam();

		if (!validateData())
			return false;

		try {
			updateDist();
			Dists1Model dists1Model = (Dists1Model) getBean("dists1Model");
			copyDists1Model(dists1, dists1Model);

			setDists1Fields(dists1);
			isRevised=false;
			validationErrorsProcessAction="";
			getProducerDistributionTableIndexService().updateDISTS1(getUserContext(), dists1);
			dists1.setUserContext(getUserContext());
			AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject) dists1Model);
			AuditManager.audit("UPDATE", (PPlusBaseBusinessObject) dists1);
			setDists1ModelSelectedRows("");
			// For child record
			ProducerDistFinancialMaintenanceRecord prodDistFinMaintenanceRecord = (ProducerDistFinancialMaintenanceRecord) getBean(
					"producerDistFinancialMaintenanceRecord");
			prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordBefore()
					.setExpandedVsamRecordArea(truncate(dists1Model.recordAreaToString(), RECORD_AREA_LENGTH));
			prodDistFinMaintenanceRecord.getProducerDistFinancialMaintenanceRecordBasicRecordAfter()
					.setExpandedVsamRecordArea(truncate(dists1.recordAreaToString(), RECORD_AREA_LENGTH));
			prodDistFinMaintenanceRecord.setRecordInd(RECORD_IND_CHILD);
			getProducerDistributionTableIndexService().add(param, prodDistFinMaintenanceRecord);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
			return false;
		} catch (ParseException e) {
			e.printStackTrace();
			return false;
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return false;
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return false;
		}
		return true;
	}

	private void setDists1Fields(Dists1Model model) throws ParseException {

		model.setTemplateInd("N");
		model.setLastChgOperator(getUserContext().getUserId().toUpperCase());
		model.setLastChangeDte(new Date());

		if (getPercentSplit() == null)
			model.setPercentSplit(-100);
		else
			model.setPercentSplit(getPercentSplit().intValue());

		if (getCredtPyeeAgtId() == null || getCredtPyeeAgtId().trim().length() == 0)
			model.setCredtPyeeAgtId("");
		else
			model.setCredtPyeeAgtId(getCredtPyeeAgtId());
		if (getCredtAgtAcctId() == null || getCredtAgtAcctId().trim().length() == 0)
			model.setCredtAgtAcctId("");
		else
			model.setCredtAgtAcctId(getCredtAgtAcctId());

		if (model.getDebitAgtAcctId() == null || model.getDebitAgtAcctId().trim().length() == 0)
			model.setDebitAgtAcctId("");
		if (dists1.getDebitPyeeAgtId() == null || dists1.getDebitPyeeAgtId().trim().length() == 0)
			dists1.setDebitPyeeAgtId("");

		model.setCompStartDte(getCompStartDte());
		if (getCompEndDte() == null)
			model.setCompEndDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
		else
			model.setCompEndDte(getCompEndDte());
		
		if (getDists1TemplateId() == null || getDists1TemplateId().trim().equals("")) {
			model.setDists1TemplateId(DAOUtils.getJustifiedString("", 10));
		} else
			model.setDists1TemplateId(dists1.getDists1TemplateId());
		

		fixupSelectColumns(model);
	}

	/**
	 * Build list of choices for compElemntOrGrp.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompElemntOrGrpOptions() {
		CgrpModel cgrp = (CgrpModel) getBean("cgrpModel");
		cgrp.setCompanyCode(dists1.getCompanyCode());
		List<CgrpModel> cgrpList = null;
		try {
			cgrpList = getProducerDistributionTableIndexService().selectListFromCGRP(getUserContext(), cgrp);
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
		TreeMap<String, String> compElmtOrGrp = new TreeMap<String, String>();
		compElmtOrGrp.put(" ", " ");
		if (cgrpList != null && !cgrpList.isEmpty()) {
			for (int i = 0; i < cgrpList.size(); i++) {
				cgrp = cgrpList.get(i);
				if (cgrp.getCompElement() != null && !cgrp.getCompElement().equalsIgnoreCase("")) {
					String compElmnt = cgrp.getCompElement();
					String compElmntDesc = cgrp.getCompElementDesc();
					String value = compElmnt + "-" + compElmntDesc;
					compElmtOrGrp.put(compElmnt, value);
				}
			}
		}
		return SelectHelper.setUpSelectItem(compElmtOrGrp);
	}

	/**
	 * Build list of choices for productOrGroup.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductOrGroupOptions() {
		PrhiModel prhi = (PrhiModel) getBean("prhiModel");
		prhi.setCompanyCode(dists1.getCompanyCode());
		prhi.setDetailGroupInd("G");
		List<PrhiModel> prhiList = null;
		try {
			prhiList = getProducerDistributionTableIndexService().selectListFromPRHI(getUserContext(), prhi);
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
		TreeMap<String, String> pdtOrGp = new TreeMap<String, String>();
		pdtOrGp.put("", "");
		if (prhiList != null && !prhiList.isEmpty()) {
			for (int i = 0; i < prhiList.size(); i++) {
				prhi = prhiList.get(i);
				String productOrGroup = prhi.getProductOrGroup();
				String productOrGroupDesc = prhi.getProdOrGrpDsc();
				String value = productOrGroup + "-" + productOrGroupDesc;
				pdtOrGp.put(productOrGroup, value);
			}
		}

		return SelectHelper.setUpSelectItem(pdtOrGp);
	}

	@SuppressWarnings("null")
	public List<SelectItem> getCredtAgtAcctIdOptions() {
		TreeMap<String, String> credtAgtAcct = new TreeMap<String, String>();
		if (getOperation().equalsIgnoreCase("ADD_TABLE")) {
			ProdfacompfaModel prodfaCompfa = (ProdfacompfaModel) getBean("prodfacompfaModel");
			prodfaCompfa.setCompanyCode(dists1.getCompanyCode());
			prodfaCompfa.setProducerID(DAOUtils.getJustifiedString(getCredtPyeeAgtId().trim().toUpperCase(), 10));
			List<ProdfacompfaModel> prodfaCompfaList = null;
			try {
				prodfaCompfaList = getProducerDistributionTableIndexService()
						.selectListFromProdfacompfaForDistribution(prodfaCompfa, getUserContext());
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

			credtAgtAcct.put(" ", " ");
			if (prodfaCompfaList != null && !prodfaCompfaList.isEmpty()) {
				for (int i = 0; i < prodfaCompfaList.size(); i++) {
					prodfaCompfa = prodfaCompfaList.get(i);
					String agtAccId = prodfaCompfa.getAgentAccountId();
					String accountDesc = prodfaCompfa.getAccountDescription();
					String value = agtAccId + "-" + accountDesc;
					credtAgtAcct.put(agtAccId, value);
				}
			}
		} else if (getOperation().equalsIgnoreCase("MAINTAIN_TABLE") && getTemplateInd().equalsIgnoreCase("")) {
			ProdfacompfaModel prodfaCompfa = (ProdfacompfaModel) getBean("prodfacompfaModel");
			prodfaCompfa.setCompanyCode(dists1.getCompanyCode());
			prodfaCompfa.setCredtPyeeAgtId(DAOUtils.getJustifiedString(getCredtPyeeAgtId().trim().toUpperCase(), 10));
			prodfaCompfa.setDistTableId(dists1.getDistTableId());

			try {
				dists1ProdfaCompfaList = getProducerDistributionTableIndexService()
						.selectListFromDistProdfaCompfa(prodfaCompfa, getUserContext());
				prodfaCompfa = null;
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

			/* Joining Prodfa and Compfa table */
			ProdfacompfaModel prodfaCompfa1 = (ProdfacompfaModel) getBean("prodfacompfaModel");
			prodfaCompfa1.setCompanyCode(dists1.getCompanyCode());
			prodfaCompfa1.setProducerID(DAOUtils.getJustifiedString(getCredtPyeeAgtId().trim().toUpperCase(), 10));
			try {
				prodfaCompfaList1 = getProducerDistributionTableIndexService()
						.selectListFromProdfacompfaForDistribution(prodfaCompfa1, getUserContext());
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
			dists1ProdfaCompfaFinalList.addAll(dists1ProdfaCompfaList);
			dists1ProdfaCompfaFinalList.addAll(prodfaCompfaList1);

			credtAgtAcct.put(" ", " ");
			if (dists1ProdfaCompfaFinalList != null && !dists1ProdfaCompfaFinalList.isEmpty()) {
				for (int i = 0; i < dists1ProdfaCompfaFinalList.size(); i++) {
					prodfaCompfa = dists1ProdfaCompfaFinalList.get(i);
					String agtAccId = null;
					if (prodfaCompfa.getCredtAgtAcctId() != null)
						agtAccId = prodfaCompfa.getCredtAgtAcctId();
					else
						agtAccId = prodfaCompfa.getAgentAccountId();
					String accountDesc = prodfaCompfa.getAccountDescription();
					String value = agtAccId + "-" + accountDesc;
					credtAgtAcct.put(agtAccId, value);
				}

			}
		} else if (getOperation().equalsIgnoreCase("MAINTAIN_TABLE") && getTemplateInd().equalsIgnoreCase("Y")) {
			if ((dists1.getCredtAgtAcctId().equalsIgnoreCase("") || dists1.getCredtAgtAcctId() == null)
					&& (dists1.getCredtPyeeAgtId().equalsIgnoreCase("") || dists1.getCredtPyeeAgtId() == null)) {

				ProdfacompfaModel prodfaCompfa = (ProdfacompfaModel) getBean("prodfacompfaModel");
				prodfaCompfa.setCompanyCode(dists1.getCompanyCode());
				prodfaCompfa.setProducerID(DAOUtils.getJustifiedString(getCredtPyeeAgtId().trim().toUpperCase(), 10));
				List<ProdfacompfaModel> prodfaCompfaList = null;
				try {
					prodfaCompfaList = getProducerDistributionTableIndexService()
							.selectListFromProdfacompfaForDistribution(prodfaCompfa, getUserContext());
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
				credtAgtAcct.put(" ", " ");
				if (prodfaCompfaList != null && !prodfaCompfaList.isEmpty()) {
					for (int i = 0; i < prodfaCompfaList.size(); i++) {
						prodfaCompfa = prodfaCompfaList.get(i);
						String agtAccId = null;
						if (prodfaCompfa.getCredtAgtAcctId() != null)
							agtAccId = prodfaCompfa.getCredtAgtAcctId();
						else
							agtAccId = prodfaCompfa.getAgentAccountId();
						String accountDesc = prodfaCompfa.getAccountDescription();
						String value = agtAccId + "-" + accountDesc;
						credtAgtAcct.put(agtAccId, value);
					}
				}

			} else if ((!dists1.getCredtAgtAcctId().equalsIgnoreCase("") || dists1.getCredtAgtAcctId() != null)
					&& (dists1.getCredtPyeeAgtId().equalsIgnoreCase("") || dists1.getCredtPyeeAgtId() == null)) {
				ProdfacompfaModel prodfaCompfa = (ProdfacompfaModel) getBean("prodfacompfaModel");
				prodfaCompfa.setCompanyCode(dists1.getCompanyCode());
				prodfaCompfa
						.setCredtPyeeAgtId(DAOUtils.getJustifiedString(getCredtPyeeAgtId().trim().toUpperCase(), 10));
				prodfaCompfa.setDistTableId(dists1.getDistTableId());

				try {
					dists1ProdfaCompfaList = getProducerDistributionTableIndexService()
							.selectListFromDistProdfaCompfa(prodfaCompfa, getUserContext());
					prodfaCompfa = null;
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

				/* Joining Prodfa and Compfa table */
				ProdfacompfaModel prodfaCompfa1 = (ProdfacompfaModel) getBean("prodfacompfaModel");
				prodfaCompfa1.setCompanyCode(dists1.getCompanyCode());
				prodfaCompfa1.setProducerID(DAOUtils.getJustifiedString(getCredtPyeeAgtId().trim().toUpperCase(), 10));
				try {
					prodfaCompfaList1 = getProducerDistributionTableIndexService()
							.selectListFromProdfacompfaForDistribution(prodfaCompfa1, getUserContext());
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
				dists1ProdfaCompfaFinalList.addAll(dists1ProdfaCompfaList);
				dists1ProdfaCompfaFinalList.addAll(prodfaCompfaList1);

				credtAgtAcct.put(" ", " ");
				if (dists1ProdfaCompfaFinalList != null && !dists1ProdfaCompfaFinalList.isEmpty()) {
					for (int i = 0; i < dists1ProdfaCompfaFinalList.size(); i++) {
						prodfaCompfa = dists1ProdfaCompfaFinalList.get(i);
						String agtAccId = null;
						if (prodfaCompfa.getCredtAgtAcctId() != null)
							agtAccId = prodfaCompfa.getCredtAgtAcctId();
						else
							agtAccId = prodfaCompfa.getAgentAccountId();
						String accountDesc = prodfaCompfa.getAccountDescription();
						String value = agtAccId + "-" + accountDesc;
						credtAgtAcct.put(agtAccId, value);
					}

				}
			} else if ((dists1.getCredtAgtAcctId().equalsIgnoreCase("") || dists1.getCredtAgtAcctId() == null)
					&& (!dists1.getCredtPyeeAgtId().equalsIgnoreCase("") || dists1.getCredtPyeeAgtId() != null)) {
				ProdfacompfaModel prodfaCompfa1 = (ProdfacompfaModel) getBean("prodfacompfaModel");
				prodfaCompfa1.setCompanyCode(dists1.getCompanyCode());
				prodfaCompfa1.setProducerID(DAOUtils.getJustifiedString(getCredtPyeeAgtId().trim().toUpperCase(), 10));
				try {
					prodfaCompfaList1 = getProducerDistributionTableIndexService()
							.selectListFromProdfacompfaForDistribution(prodfaCompfa1, getUserContext());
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
				credtAgtAcct.put(" ", " ");
				if (prodfaCompfaList1 != null && !prodfaCompfaList1.isEmpty()) {
					for (int i = 0; i < prodfaCompfaList1.size(); i++) {
						prodfaCompfa1 = prodfaCompfaList1.get(i);
						String agtAccId = null;
						if (prodfaCompfa1.getCredtAgtAcctId() != null)
							agtAccId = prodfaCompfa1.getCredtAgtAcctId();
						else
							agtAccId = prodfaCompfa1.getAgentAccountId();
						String accountDesc = prodfaCompfa1.getAccountDescription();
						String value = agtAccId + "-" + accountDesc;
						credtAgtAcct.put(agtAccId, value);
					}

				}
			}

		}
		dists1ProdfaCompfaList.clear();
		prodfaCompfaList1.clear();
		dists1ProdfaCompfaFinalList.clear();
		return SelectHelper.setUpSelectItem(credtAgtAcct);
	}

	public void distAccountIdChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		checkDistributionAccountIdExists();
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);

		FacesContext.getCurrentInstance().renderResponse();
	}

	public String checkDistributionAccountIdExists() {
		AprModel request = (AprModel) getBean("aprModel");
		request.setCompanyCode(dists1.getCompanyCode());
		request.setAgentId(DAOUtils.getJustifiedString(getCredtPyeeAgtId().trim().toUpperCase(), 10));
		try {
			AprModel aprModel = getProducerDistributionTableIndexService().inquireAPRByCompanyCodeAgentId(request,
					getUserContext());
			if (aprModel == null) {
				FacesUtils.addErrorMessage(
						getCredtPyeeAgtId().trim().toUpperCase() + " " + errorUtil.getMessage("agt_not_found"));
				ifProducerIdChanged= true;
				return "failure";
			} else {
				FacesUtils.addErrorMessage("");
				ifProducerIdChanged= false;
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

		return "success";
	}
	private void resetIndMain() {
		dist = (DistModel) getBean("distModel");
		setDistModelSelectedRows("");
		setDists1ModelSelectedRows("");
		dists1Model.clear();
		distModel.clear();
		setIndMainDetailMode(null);
		setTerminationDate(null);
		setTerminationDte(null);
	}

	/**
	 * Select a template and move to ProducerDistributionIndexMaintenance
	 * 
	 * @return
	 */
	public String processSelect() {
		setTemplateId(getAprModelSelectedObject().getAgentId());
		setTemplateName(getAprModelSelectedObject().getCorporateName());
		setPage("ProducerDistributionIndexMaintenance");
		return "DIST_MAIN_IND";
	}

	/**
	 * Cancel "Select a template" operation and move to
	 * ProducerDistributionIndexMaintenance
	 * 
	 * @return
	 */
	public String cancelTemplate() {
		setPage("ProducerDistributionIndexMaintenance");
		setAprModelSelectedRows("");
		return "DIST_MAIN_IND";
	}

	/**
	 * reset ProducerDistributionMaintenance page
	 * 
	 * @return
	 */
	public String processCancel() {
		setDefaultValues();
		setCredtPyeeAgtId(dists1.getCredtPyeeAgtId());
		return "DIST_MAIN";
	}

	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *            The object to fixup values in.
	 */
	private void fixupSelectColumns(DistModel model) {
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
	}

	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *            The object to fixup values in.
	 */
	private void fixupSelectColumns(Dists1Model model) {
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());

		String credtAgtAcctId = model.getCredtAgtAcctId();
		if (StringUtils.hasText(credtAgtAcctId))
			model.setCredtAgtAcctId(DAOUtils.getJustifiedString(credtAgtAcctId.trim(), 6).toUpperCase());

		String debitAgtAcctId = model.getDebitAgtAcctId();
		if (StringUtils.hasText(debitAgtAcctId))
			model.setDebitAgtAcctId(DAOUtils.getJustifiedString(debitAgtAcctId.trim(), 6).toUpperCase());

		String credtPyeeAgtId = model.getCredtPyeeAgtId();
		if (StringUtils.hasText(credtPyeeAgtId))
			model.setCredtPyeeAgtId(DAOUtils.getJustifiedString(credtPyeeAgtId.trim(), 10).toUpperCase());

		String debitPyeeAgtId = model.getDebitPyeeAgtId();
		if (StringUtils.hasText(debitPyeeAgtId))
			model.setDebitPyeeAgtId(DAOUtils.getJustifiedString(debitPyeeAgtId.trim(), 6).toUpperCase());
	}

	public String processSave() {
		// delegate to business service for add processing
		try {
			ServiceParam param = buildServiceParam();

			if (notepad == null)
				notepad = (Notepad) getBean("notepad");
			notepad.setAgentId(DAOUtils.getJustifiedString(
					((PPlusUserContext) getUserContext()).getCurrentProducer().getProducerId().trim().toUpperCase(),
					10));

			notepad.setCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());
			notepad.setDistTableId(getDistModelSelectedObject().getDistTableId());
			notepad.setNoteType("DIST");
			notepad.setNoteSeverity("G");
			// notepad.setNoteOrigination("Distribution");
			notepad.setOriginalDate(new Date());
			notepad.setOriginalOperid(((PPlusUserContext) getUserContext()).getUserId());
			notepad.setEndDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			notepad.setBeginDate(new Date());

			notepad.setTextArea(getNotepadData());
			notepad.setNoteOrigination("W");

			if (getDistModelSelectedObject().isNotesRendered() == false)// ADD
			{
				getProducerDistributionTableIndexService().addNotepad(param, notepad);
			}

			else if (getDistModelSelectedObject().isNotesRendered() == true) {

				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				inquiryRequest.init(getUserContext());

				inquiryRequest
						.setCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(
						((PPlusUserContext) getUserContext()).getCurrentProducer().getProducerId().trim().toUpperCase(),
						10));
				inquiryRequest.setDistTableId(getDistModelSelectedObject().getDistTableId());
				notepadMain = (NotepadMain) getBean("notepadMain");
				notepadMain = (NotepadMain) getProducerDistributionTableIndexService().inquireNotepads(param,
						inquiryRequest);
				notepad.setTimeStamp(notepadMain.getNotepadMainNotepadArea().get(0).getTimeStamp());
				if (getNotepadData().trim().length() == 0)// deleting notes
				{
					getProducerDistributionTableIndexService().deleteNotepad(param, notepad);
				} else// updating notes
				{
					notepad.setDistTableId(getDistModelSelectedObject().getDistTableId());
					notepad.setNoteType("DIST");
					notepad.setNoteSeverity(notepadMain.getNotepadMainNotepadArea().get(0).getNoteSeverity());
					notepad.setOriginalDate(notepadMain.getNotepadMainNotepadArea().get(0).getOriginalDate());
					notepad.setOriginalOperid(notepadMain.getNotepadMainNotepadArea().get(0).getOriginalOperid());
					notepad.setEndDate(notepadMain.getNotepadMainNotepadArea().get(0).getEndDate());
					notepad.setBeginDate(notepadMain.getNotepadMainNotepadArea().get(0).getBeginDate());
					notepad.setChangedDate(notepadMain.getNotepadMainNotepadArea().get(0).getChangedDate());
					notepad.setChangedOperid(notepadMain.getNotepadMainNotepadArea().get(0).getChangedOperid());
					notepad.setNoteResolution(notepadMain.getNotepadMainNotepadArea().get(0).getNoteResolution());

					notepad.setTextArea(getNotepadData());
					notepad.setNoteOrigination("W");

					getProducerDistributionTableIndexService().updateNotepad(param, notepad);
				}
			}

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

		FacesUtils.resetManagedBean("ProducerDistributionTableIndexBackingBean");
		return "DISTRIBUTIONTAB";// return "success";
	}

	public void distModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (getDistModelSelectedObject() != null)
			fetchNotesDescription(getDistModelSelectedObject());

		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "DISTRIBUTIONTAB");

		FacesContext.getCurrentInstance().renderResponse();
	}

	public String fetchNotesDescription(DistModel distModel) throws BusinessObjectException {
		// delegate to business service for fetch processing

		try {

			ServiceParam param = buildServiceParam();

			// Notepad Inquiry
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());

			inquiryRequest.setCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(
					((PPlusUserContext) getUserContext()).getCurrentProducer().getProducerId().trim().toUpperCase(),
					10));
			inquiryRequest.setDistTableId(distModel.getDistTableId());
			inquiryRequest.setNoteType("DIST");
			notepad = (Notepad) getBean("notepad");
			notepad = (Notepad) getProducerDistributionTableIndexService().inquireNotepad(param, inquiryRequest);

			if (notepad != null) {
				setNotepadData(notepad.getTextArea());
			} else
				setNotepadData("");
		} catch (BusinessException e) {
			String errorCode = ((BusinessMessage) (e.getMessages().get(0))).getCode();
			if (errorCode == null || !errorCode.equalsIgnoreCase("D211")) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
				return "failure";
			}

			else
				setNotepadData("");
		} catch (Exception e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}
		return "success";
	}

	public void setDistributiontableIndex(int index) throws ServiceManagerException, BusinessException {
		dist = (DistModel) getBean("distModel");
		dist.setCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());
		dist.setAgentId(((PPlusUserContext) getUserContext()).getCurrentProducer().getProducerId());
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		int i = 0;
		try {
			distModel = getProducerDistributionTableIndexService().selectListFromDIST(getUserContext(), dist);

			inquiryRequest.init(getUserContext());

			inquiryRequest.setCompanyCode(((PPlusUserContext) getUserContext()).getCurrentProducer().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(
					((PPlusUserContext) getUserContext()).getCurrentProducer().getProducerId().trim().toUpperCase(),
					10));
			ServiceParam param = buildServiceParam();
			notepadMain = (NotepadMain) getBean("notepadMain");
			NotepadMain notepadMainDist = (NotepadMain) getBean("notepadMain");
			notepadMain = (NotepadMain) getProducerDistributionTableIndexService().inquireNotepads(param,
					inquiryRequest);
			for (int l = 0; l < notepadMain.getNotepadMainNotepadArea().size(); l++) {
				if (notepadMain.getNotepadMainNotepadArea().get(l).getNoteType().equalsIgnoreCase("DIST"))
					notepadMainDist.getNotepadMainNotepadArea().add(notepadMain.getNotepadMainNotepadArea().get(l));
			}
			for (int j = 0; j < distModel.size(); j++) {
				int count = 0;
				for (int k = 0; k < notepadMainDist.getNotepadMainNotepadArea().size(); k++) {
					if (((DistModel) (distModel.get(j))).getDistTableId()
							.equalsIgnoreCase(notepadMainDist.getNotepadMainNotepadArea().get(k).getDistTableId())) {
						((DistModel) (distModel.get(j))).setNotesRendered(true);
						((DistModel) (distModel.get(j))).setUrl("/resources/images/message.gif");
						count++;
					}
					if (count > 0)
						break;
				}
				if (count == 0)
					((DistModel) (distModel.get(j))).setNotesRendered(false);
			}
		}

		catch (BusinessException e) {
			String errorCode = ((BusinessMessage) (e.getMessages().get(0))).getCode();
			if (errorCode == null || !errorCode.equalsIgnoreCase("S888")) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
				return;
			}
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		}
	}

	@Override
	public String generateExcelFileToExportDistModelData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Distribution Data");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Distribution Data.xlsx");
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
		columnNames.add("Company Code");
		columnNames.add("Agent ID");
		columnNames.add("Dist Table ID");
		columnNames.add("Serial Key No");
		columnNames.add("Serial Key No Child");
		columnNames.add("Termination Date");
		columnNames.add("Compensation Element");
		columnNames.add("Product Group");
		columnNames.add("Compensation Begin Date");
		columnNames.add("CCompensation End Date");
		columnNames.add("Percentage Split(in %)");
		columnNames.add("Distribution Producer Id");
		columnNames.add("Distribution Account");
		columnNames.add("Last Changed Operator ID");
		columnNames.add("Last Changed Date");
		columnNames.add("Template Indicator");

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

		List<Dists1Model> dists1List = fetchDistributionData();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < dists1List.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Dists1Model) dists1List.get(i)).getCompanyCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Dists1Model) dists1List.get(i)).getAgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Dists1Model) dists1List.get(i)).getDistTableId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Dists1Model) dists1List.get(i)).getSerialKeyNo().toString());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Dists1Model) dists1List.get(i)).getSerialKeyNoChld().toString());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Dists1Model) dists1List.get(i)).getTerminationDte().toString());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Dists1Model) dists1List.get(i)).getCompElemntOrGrp());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Dists1Model) dists1List.get(i)).getProductOrGroup());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Dists1Model) dists1List.get(i)).getCompStartDte().toString());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Dists1Model) dists1List.get(i)).getCompEndDte().toString());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Dists1Model) dists1List.get(i)).getPercentSplit().toString());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Dists1Model) dists1List.get(i)).getCredtPyeeAgtId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Dists1Model) dists1List.get(i)).getCredtAgtAcctId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Dists1Model) dists1List.get(i)).getLastChgOperator());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Dists1Model) dists1List.get(i)).getLastChangeDte().toString());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((Dists1Model) dists1List.get(i)).getTemplateInd());
		}
	}

	private List<Dists1Model> fetchDistributionData() {
		Dists1Model model = (Dists1Model) getBean("dists1Model");
		model.setCompanyCode(((PPlusUserContext) getUserContext()).getCompanyCode());
		model.setAgentId(((PPlusUserContext) getUserContext()).getCurrentProducer().getProducerId());
		List<Dists1Model> dists1List = new ArrayList<Dists1Model>();

		try {
			dists1List = getProducerDistributionTableIndexService().selectListFromDISTS1(getUserContext(), model);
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
		return dists1List;
	}

	private boolean isUpdateAllowed() {
		boolean updateAllowed = true;
		CompModel compModel = (CompModel) getBean("compModel");
		compModel.setCompanyCd(((PPlusUserContext) getUserContext()).getCompanyCode());
		try {
			compModel = ((CompanyRulesMaintenanceService) getService("companyRulesMaintenanceService"))
					.getUpdateModeIndicator(buildServiceParam(), compModel);
			if (compModel.getUpdateModeInd() != null && (compModel.getUpdateModeInd().equalsIgnoreCase("D")
					|| compModel.getUpdateModeInd().equalsIgnoreCase("I"))) {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("UPDATE_NOT_ALLOWED"));
				updateAllowed = false;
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

		return updateAllowed;
	}

	private static String truncate(String str, int length) {
		str = str.trim();
		if (str.length() > length) {
			str = str.substring(0, length - 1);
		}
		return str;
	}
	public String cancelModalDialog() {

		if (isRealtimeValidationWarningMessageDialogVisible == true)
			isRevised = false;
			isRealtimeValidationWarningMessageDialogVisible = false;
		return "success";
	}

	public void submitModalDialog() throws BusinessObjectException {
		//isRevised = "true";
		validationErrorsProcessAction = "CS";
		isRealtimeValidationWarningMessageDialogVisible = false;
	}

}