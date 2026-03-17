package com.csc.fsg.life.webapp.pplus.organization;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.ValueChangeEvent;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.DebtManagementGroupModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprAprAprpfModel;
import com.csc.fsg.life.pplus.arch.service.DebtManagementGroupService;
import com.csc.fsg.life.pplus.arch.service.PendingPayService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.DebtManagementGroup;
import com.csc.fsg.life.pplus.producer.bo.DebtManagementGroupDebtManageGrpAgents;
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecords;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SortHelper;

/**
 * Modification ENH1148, PPLUSDEV-4581, PPLUSDEV-5529, PPLUSDEV-8502, PPLUSDEV-8588, ENH1395
 */

public class DebtManagementGroupCustomBackingBean extends DebtManagementGroupBackingBean {

	private FacesErrorUtil errorUtil = null;
	List<AprAprpfModel> tempAprAprpfModel = new ArrayList<>();
	private String oldDebtMgmtGroupName = null;
	List<AprAprpfModel> _aprAprpfModel;
	private ProducerPaymentRecords producerPaymentRecords ;

	/**
	 * Default constructor.
	 */
	public DebtManagementGroupCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.organization.DebtManagementGroupCustom");
	}

	public void init() throws BusinessException {
		if (isInitialized()) {
			if (getPage().equalsIgnoreCase("DebtManagementGroupsAddRemoveProducerPage")) {
				getAprAprpfModelTableComponent().setFirst(0);
			}
			return;
		}
		((PPlusUserContext) getUserContext()).clearContext();
		super.init();
		setPage("DebtManagementGroupsSearch");
		
		if (getPage().equalsIgnoreCase("DebtManagementGroupsSearch")) {
		} else if (getPage().equalsIgnoreCase("DebtManagementGroupsAdd")) {
		}
	}

	public String addNewGroupBtnClick() {

		if (getGrpName() == null || getGrpName().length() == 0) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_grp_name_entered"));
			setPage("DebtManagementGroupsSearch");
			return "DebtManagementGroupsSearch";
		}
		resetMain();
		setPreviousPage("DebtManagementGroupsSearch");
		setGroupNameDisplay(getGrpName().toUpperCase());
		setGroupNumberDisplay("");
		setPage("DebtManagementGroupsAdd");
		return "DebtManagementGroupsAdd";
	}

	public void selectAllChanged(ValueChangeEvent event) throws BusinessObjectException {
		if (event.getPhaseId() == PhaseId.ANY_PHASE) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		}

		if (event.getPhaseId() == PhaseId.UPDATE_MODEL_VALUES) {
			if (selectAllClicked != null && selectAllClicked.equals("Y")) {
				if (event.getNewValue() != null && !event.getNewValue().toString().trim().equals("")) {
					if (event.getNewValue().equals(true)) {
						for (int i = 0; i < mprAprAprpfModel.size(); i++) {
							MprAprAprpfModel _mprAprAprpfModel = (MprAprAprpfModel) mprAprAprpfModel.get(i);
							if (_mprAprAprpfModel.getPayeeInd().equalsIgnoreCase("N")
									&& _mprAprAprpfModel.getHoldCode().equalsIgnoreCase("N")) {
								_mprAprAprpfModel.setAllProducer(true);
							} else {
								disabledRecordCount++;
							}
						}
					}
					selectedRecordCount = Integer.valueOf(mprAprAprpfModel.size()).longValue();
					if (disabledRecordCount != null)
						selectedRecordCount = selectedRecordCount - disabledRecordCount;
					if (event.getOldValue() != null && event.getOldValue().equals(true)
							&& event.getNewValue().equals(false)) {
						for (int i = 0; i < mprAprAprpfModel.size(); i++) {
							MprAprAprpfModel _mprAprAprpfModel = (MprAprAprpfModel) mprAprAprpfModel.get(i);
							_mprAprAprpfModel.setAllProducer(false);
							;
						}
						selectedRecordCount = 0l;
					}
					selectAllClicked = null;
				}
			}
		}
	}

	public void selectAllCheckBoxChanged(ValueChangeEvent event) throws BusinessObjectException {
		if (event.getPhaseId() == PhaseId.ANY_PHASE) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		}

		if (event.getPhaseId() == PhaseId.UPDATE_MODEL_VALUES) {
			if (event.getNewValue() != null && !event.getNewValue().toString().trim().equals("")) {
				if (event.getNewValue().equals(true)) {
					for (int i = 0; i < aprAprpfModel.size(); i++) {
						AprAprpfModel _aprAprpfModel = (AprAprpfModel) aprAprpfModel.get(i);
						_aprAprpfModel.setProducerSelected(true);
					}
					selectedRecordsCount = Integer.valueOf(aprAprpfModel.size()).longValue();
				}

				if (event.getOldValue() != null && event.getOldValue().equals(true)
						&& event.getNewValue().equals(false)) {
					for (int i = 0; i < aprAprpfModel.size(); i++) {
						AprAprpfModel _aprAprpfModel = (AprAprpfModel) aprAprpfModel.get(i);
						_aprAprpfModel.setProducerSelected(false);
					}
					selectedRecordsCount = 0l;
				}
			}
		}
	}

	@SuppressWarnings("unchecked")
	public void processSubmit() throws BusinessObjectException {
		DebtManagementGroup debtManagementGroup = (DebtManagementGroup) getBean("debtManagementGroup");
		debtManagementGroup.setCompanyCode(getUserContext().getCompanyCode());
		debtManagementGroup.setDebtMgmtGroupName(getGroupNameDisplay());
		Map<String, String> map = new HashMap<>();
		if (!getPreviousPage().equalsIgnoreCase("DebtManagementGroupsAddRemoveProducerPage")
				&& selectedRecordCount <= 100
				|| getPreviousPage().equalsIgnoreCase("DebtManagementGroupsAddRemoveProducerPage")
						&& (selectedRecordCount + aprAprpfModel.size() + tempAprAprpfModel.size() <= 100)) {
			if (getPreviousPage().equalsIgnoreCase("DebtManagementGroupsAddRemoveProducerPage")) {
				_aprAprpfModel = (List<AprAprpfModel>) aprAprpfModel;
				for (AprAprpfModel aprAprpfModelInList : _aprAprpfModel) {
					map.put(aprAprpfModelInList.getProducerId(), aprAprpfModelInList.getProducerId());
				}
				for (AprAprpfModel aprAprpfModelInTempList : tempAprAprpfModel) {
					map.put(aprAprpfModelInTempList.getProducerId(), aprAprpfModelInTempList.getProducerId());
				}
			}

			for (int i = 0; i < mprAprAprpfModel.size(); i++) {
				MprAprAprpfModel _mprAprAprpfModel = (MprAprAprpfModel) mprAprAprpfModel.get(i);

				if (_mprAprAprpfModel.isAllProducer()) {
					DebtManagementGroupDebtManageGrpAgents debtAgents = debtManagementGroup
							.createDebtManagementGroupDebtManageGrpAgents();

					if (getPreviousPage().equalsIgnoreCase("DebtManagementGroupsAddRemoveProducerPage")) {
						if (!map.containsKey(_mprAprAprpfModel.getProducerId())) {
							debtAgents.setAgentId(_mprAprAprpfModel.getProducerId());
							debtAgents
									.setOldDebtMgmtGroupNum(Long.parseLong(_mprAprAprpfModel.getDebtManagementGroup()));
							debtManagementGroup.getDebtManagementGroupDebtManageGrpAgents().add(debtAgents);
						}
					} else {
						debtAgents.setAgentId(_mprAprAprpfModel.getProducerId());
						debtAgents.setOldDebtMgmtGroupNum(Long.parseLong(_mprAprAprpfModel.getDebtManagementGroup()));
						debtManagementGroup.getDebtManagementGroupDebtManageGrpAgents().add(debtAgents);
					}
				}
			}
			if (!getPreviousPage().equalsIgnoreCase("DebtManagementGroupsAddRemoveProducerPage")) {
				CompModel compModel = (CompModel) getBean("compModel");
				compModel.setCompanyCd(getUserContext().getCompanyCode());
				compModel = ((DebtManagementGroupService) getService("debtManagementGroupService"))
						.getLastUsedDebtMgmtGrpNum((PPlusUserContext) getUserContext(), compModel);
				setGroupNameDisplay(getGrpName().toUpperCase());

				if (compModel != null) {
					setGroupNumberDisplay(Integer.valueOf(compModel.getLastUsedDebtMgmtGrpNum() + 1).toString());
				}
				debtManagementGroup.setDebtMgmtGroupNum(Long.parseLong(getGroupNumberDisplay()));
				debtManagementGroup.setCompletionInd("Y");
			} else {
				debtManagementGroup.setDebtMgmtGroupNum(Long.parseLong(getSelectedGroupNumber()));
			}
			try {
				AprAprpfModel model = (AprAprpfModel) getBean("aprAprpfModel");
				if (!getPreviousPage().equalsIgnoreCase("DebtManagementGroupsAddRemoveProducerPage")) {
					debtManagementGroup.setPayCtr(Long.valueOf(debtManagementGroup.getDebtManagementGroupDebtManageGrpAgents().size()));
					((DebtManagementGroupService) getService("debtManagementGroupService")).add(buildServiceParam(),
							debtManagementGroup);
					model.setCompanyCode(getUserContext().getCompanyCode());
					model.setDebtManagementGroup(getGroupNumberDisplay());
					setSelectedGroupNumber(getGroupNumberDisplay());
					setSelectedGroupName(getGroupNameDisplay());

				} else {
					((DebtManagementGroupService) getService("debtManagementGroupService"))
					.updateProducer(buildServiceParam(), debtManagementGroup);
				}
				
				if (getPreviousPage().equalsIgnoreCase("DebtManagementGroupsAddRemoveProducerPage")) {
					model.setCompanyCode(getUserContext().getCompanyCode());
					model.setDebtManagementGroup(getSelectedGroupNumber());
				}
				aprAprpfModel = ((DebtManagementGroupService) getService("debtManagementGroupService"))
						.getProducerDataFromAprAprpf((PPlusUserContext) getUserContext(), model);
				for (AprAprpfModel indexList : (List<AprAprpfModel>) aprAprpfModel) {
					setProducerPaymentRecords(indexList);
					indexList.setNetPendPayBal(producerPaymentRecords.getNetPendPayBal());
				}
				totalRecordsCount = Integer.valueOf(aprAprpfModel.size()).longValue();
				selectedRecordsCount = 0l;
				tempAprAprpfModel.clear();
				totalRecordsRemoved = 0l;
				setPreviousPage("DebtManagementGroupsAdd");
				setPage("DebtManagementGroupsAddRemoveProducerPage");
				FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null, "DebtManagementGroupsAddRemoveProducerPage");
				FacesContext.getCurrentInstance().renderResponse();
				setFieldChangeInd(false);
				// transaction processed successfully
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			} catch (ServiceManagerException e) {
				FacesUtils.addErrorMessages(e);
				e.printStackTrace();
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
				e.printStackTrace();
			}
		} else
			FacesUtils.addErrorMessage(errorUtil.getMessage("number_of_producers_exceeded"));
	}
	
	private void setProducerPaymentRecords(AprAprpfModel aprAprpfModel) {
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");

		try {
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(aprAprpfModel.getProducerId(), 10));
			inquiryRequest.setAgentType("A");
			inquiryRequest.setHistoryAgentId(DAOUtils.getJustifiedString(aprAprpfModel.getProducerId(), 10));
			producerPaymentRecords = (ProducerPaymentRecords) ((PendingPayService) getService("pendingPayService"))
					.inquire(param, inquiryRequest);

		} catch (BusinessException e) {
			for (Iterator iterator = e.getMessages().iterator(); iterator.hasNext();) {
				BusinessMessage messageObj = (BusinessMessage) iterator.next();
				if (messageObj.getCode() == null || !messageObj.getCode().equalsIgnoreCase("C567"))
					FacesUtils.addErrorMessage(messageObj.getMessage());
			}
		}
		if (producerPaymentRecords == null)
			producerPaymentRecords = (ProducerPaymentRecords) getBean("producerPaymentRecords");
	}

	public String processCancel() {
		resetMain();
		return "DebtManagementGroupsAdd";
	}

	public void processDelete() {
	}

	public String backToIndexButton() {
		if (getPreviousPage().equalsIgnoreCase("DebtManagementGroupsAddRemoveProducerPage")) {
			setPage("DebtManagementGroupsAddRemoveProducerPage");
			return "DebtManagementGroupsAddRemoveProducerPage";
		} else {
			setGrpName("");
			resetMain();
			setPage("DebtManagementGroupsSearch");
			return "DebtManagementGroupsSearch";
		}
	}

	public String backToIndex() {
		resetMainFromIndex();
		setPage("DebtManagementGroupsSearch");
		return "DebtManagementGroupsSearch";
	}

	public void resetMainFromIndex() {
		setGrpName("");
		debtManagementGroupModel = new ArrayList<>();
		setSearchByName("");
		selectedRecordsCount = 0l;
		totalRecordsCount = 0L;
		setSearchByNumber("");
		setDebtManagementGroupModelSelectedRows(null);
	}

	public void resetMain() {
		mprAprAprpfModel = new ArrayList();
		totalRecordCount = 0L;
		setSearchType("T");
		setCorpName("");
		setTaxId("");
		setProducerId("");
	}

	public void searchByNameOrNumber() throws DataAccessException, BusinessException {
		getDebtManagementGroupModelTableComponent().setFirst(0);
		DebtManagementGroupModel model = (DebtManagementGroupModel) getBean("debtManagementGroupModel");
		if (getSearchByNumber() != null && !getSearchByNumber().isEmpty() && getSearchByName() != null
				&& !getSearchByName().isEmpty()) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("more_than_one_search_criteria_selected"));
		} else if ((getSearchByNumber() == null || getSearchByNumber().isEmpty())
				&& (getSearchByName() == null || getSearchByName().isEmpty())) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_search_input"));
		} else {
			model.setCompanyCode(getUserContext().getCompanyCode());
			try {
				Integer.parseInt(getSearchByNumber());
				model.setDebtManagementGroup(getSearchByNumber());

			} catch (NumberFormatException e) {
				e.printStackTrace();
			}
			if (getSearchByName() != null && !getSearchByName().isEmpty())
				model.setDebtManagementGroupName(getSearchByName().toUpperCase());

			if ((model.getDebtManagementGroup() != null && !model.getDebtManagementGroup().isEmpty())
					|| (model.getDebtManagementGroupName() != null && !model.getDebtManagementGroupName().isEmpty()))
				debtManagementGroupModel = ((DebtManagementGroupService) getService("debtManagementGroupService"))
						.getDebtManagementGroupData((PPlusUserContext) getUserContext(), model);

		}
	}

	public void searchProducerButton() throws DataAccessException, BusinessException {
		if (validate()) {
			getMprAprAprpfModelTableComponent().setFirst(0);
			MprAprAprpfModel model = (MprAprAprpfModel) getBean("mprAprAprpfModel");
			if (getCorpName() != null && !getCorpName().equals(""))
				model.setLastName(getCorpName().toUpperCase());
			if (getTaxId() != null && !getTaxId().equals(""))
				model.setMstrAgentId(taxId);
			if (getProducerId() != null && !getProducerId().equals(""))
				model.setProducerId(producerId);
			model.setCompanyCode(getUserContext().getCompanyCode());
			mprAprAprpfModel = ((DebtManagementGroupService) getService("debtManagementGroupService"))
					.getProducerData((PPlusUserContext) getUserContext(), model);

			if (mprAprAprpfModel != null && mprAprAprpfModel.size() > 0) {
				totalRecordCount = Integer.valueOf(mprAprAprpfModel.size()).longValue();
				selectedRecordCount = 0l;
				disabledRecordCount = 0l;
				setSelectAll(false);
				for (int i = 0; i < mprAprAprpfModel.size(); i++) {
					MprAprAprpfModel _mprAprAprpfModel = (MprAprAprpfModel) mprAprAprpfModel.get(i);
					if (_mprAprAprpfModel.getPayNameCode() != null) {
						if (_mprAprAprpfModel.getPayNameCode().equalsIgnoreCase("I"))
							_mprAprAprpfModel.setProducerName(_mprAprAprpfModel.getLastName() + " "
									+ _mprAprAprpfModel.getFirstName() + " " + _mprAprAprpfModel.getMiddleName());
						else if (_mprAprAprpfModel.getPayNameCode().equalsIgnoreCase("N")
								|| _mprAprAprpfModel.getPayNameCode().equalsIgnoreCase("C"))
							_mprAprAprpfModel.setProducerName(_mprAprAprpfModel.getCorporateName());
					}

					if (_mprAprAprpfModel.getPayeeInd() == null
							|| (!_mprAprAprpfModel.getPayeeInd().equalsIgnoreCase("Y")
									&& !_mprAprAprpfModel.getPayeeInd().equalsIgnoreCase("N")))
						_mprAprAprpfModel.setPayeeInd("N");

					if (_mprAprAprpfModel.getHoldCode() == null
							|| (!_mprAprAprpfModel.getHoldCode().equalsIgnoreCase("Y")
									&& !_mprAprAprpfModel.getHoldCode().equalsIgnoreCase("N")))
						_mprAprAprpfModel.setHoldCode("N");

				}
			}
		}
	}

	public void searchTypeOnChange() {
		setProducerId("");
		setTaxId("");
		setCorpName("");
	}

	private boolean validate() throws BusinessObjectException {
		if (getSearchType().equalsIgnoreCase("T") && (getTaxId() == null || getTaxId().trim().equals(""))) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_tax_Id"));
			return false;
		}

		if (getSearchType().equalsIgnoreCase("T")
				&& (!getTaxId().matches("[0-9]+") || getTaxId().trim().length() < 9)) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("9DigitTaxId"));
			return false;
		}

		if (getSearchType().equalsIgnoreCase("P") && (getProducerId() == null || getProducerId().trim().equals(""))) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_producer_Id"));
			return false;
		}

		if (getSearchType().equalsIgnoreCase("N") && (getCorpName() == null || getCorpName().trim().equals(""))) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_LastName_CorpName_Id"));
			return false;
		}
		return true;

	}

	public void debtManagementGroupModelSelectedRowChanged(ValueChangeEvent event)
			throws DataAccessException, BusinessException {
		
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (getDebtManagementGroupModelSelectedObject() != null) {
			setSelectedGroupNumber(getDebtManagementGroupModelSelectedObject().getDebtManagementGroup());
			setSelectedGroupName(getDebtManagementGroupModelSelectedObject().getDebtManagementGroupName());
			oldDebtMgmtGroupName = getSelectedGroupName();

			AprAprpfModel model = (AprAprpfModel) getBean("aprAprpfModel");
			model.setCompanyCode(getUserContext().getCompanyCode());
			model.setDebtManagementGroup(getSelectedGroupNumber());

			aprAprpfModel = ((DebtManagementGroupService) getService("debtManagementGroupService"))
					.getProducerDataFromAprAprpf((PPlusUserContext) getUserContext(), model);
			_aprAprpfModel = (List<AprAprpfModel>) aprAprpfModel;
			totalRecordsCount = Integer.valueOf(aprAprpfModel.size()).longValue();
			for (AprAprpfModel _model : _aprAprpfModel) {
				setProducerPaymentRecords(_model);
				_model.setNetPendPayBal(producerPaymentRecords.getNetPendPayBal());
				if (!(Double.parseDouble(_model.getPrimaryBalance()) < 0))
					_model.setDeficitBalanceBegan(null);

			}
			selectedRecordsCount = 0l;
			setFieldChangeInd(false);
			if (tempAprAprpfModel != null)
				tempAprAprpfModel.clear();
			// Before navigating to the selected page remove the session
			// attribute
			// as it will not be required.
			FacesUtils.removeSessionAttribute("DebtManagementGroups");
			setPage("DebtManagementGroupsAddRemoveProducerPage");
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(
					FacesContext.getCurrentInstance(), null, "DebtManagementGroupsAddRemoveProducerPage");
			FacesContext.getCurrentInstance().renderResponse();
		}
	}
	
	public void processIndexPageSubmit() throws BusinessObjectException {
		DebtManagementGroup debtManagementGroup = (DebtManagementGroup) getBean("debtManagementGroup");
		debtManagementGroup.setCompanyCode(getUserContext().getCompanyCode());
		debtManagementGroup.setDebtMgmtGroupName(getSelectedGroupName());
		debtManagementGroup.setDebtMgmtGroupNum(Long.parseLong(getSelectedGroupNumber()));

		if (tempAprAprpfModel != null && tempAprAprpfModel.size() > 0) {
			Iterator<AprAprpfModel> iterAprAprpfModel = tempAprAprpfModel.iterator();
			while (iterAprAprpfModel.hasNext()) {
				AprAprpfModel model = iterAprAprpfModel.next();
				DebtManagementGroupDebtManageGrpAgents debtAgents = debtManagementGroup
						.createDebtManagementGroupDebtManageGrpAgents();
				debtAgents.setAgentId(model.getProducerId());
				debtAgents.setOldDebtMgmtGroupNum(Long.parseLong(getSelectedGroupNumber()));
				debtManagementGroup.getDebtManagementGroupDebtManageGrpAgents().add(debtAgents);
			}
		}
		try {
			if (getDebtManagementGroupModelSelectedObject() != null
					&& !getDebtManagementGroupModelSelectedObject().getDebtManagementGroupName()
							.equals(getSelectedGroupName().trim())
					|| (tempAprAprpfModel != null && tempAprAprpfModel.size() > 0)
					|| (getGroupNameDisplay() != null && getPreviousPage().equalsIgnoreCase("DebtManagementGroupsAdd")
							&& !getGroupNameDisplay().equals(getSelectedGroupName().trim()))) {
				((DebtManagementGroupService) getService("debtManagementGroupService"))
						.updateProducer(buildServiceParam(), debtManagementGroup);
				setFieldChangeInd(false);

				if (tempAprAprpfModel != null && tempAprAprpfModel.size() > 0
						&& (aprAprpfModel == null || aprAprpfModel.size() == 0)) {
					setPreviousPage("DebtManagementGroupsAddRemoveProducerPage");
					setPage("DebtManagementGroupsSearch");
					resetMainFromIndex();
					FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
							.handleNavigation(FacesContext.getCurrentInstance(), null, "DebtManagementGroupsSearch");
					FacesContext.getCurrentInstance().renderResponse();
					FacesUtils.addErrorMessage(errorUtil.getMessage("all_producers_removed"));
					FacesUtils.addErrorMessage(
							errorUtil.getMessage("group_removed_successful", getSelectedGroupNumber()));
				} else
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				tempAprAprpfModel.clear();
				totalRecordsRemoved = 0l;
			} else
				FacesUtils.addErrorMessage(errorUtil.getMessage("C224"));
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
	}

	public void processIndexPageCancel() throws DataAccessException, BusinessException {
		if (getDebtManagementGroupModelSelectedObject() != null)
			setSelectedGroupName(getDebtManagementGroupModelSelectedObject().getDebtManagementGroupName());

		AprAprpfModel model = (AprAprpfModel) getBean("aprAprpfModel");
		model.setCompanyCode(getUserContext().getCompanyCode());
		model.setDebtManagementGroup(getSelectedGroupNumber());

		aprAprpfModel = ((DebtManagementGroupService) getService("debtManagementGroupService"))
				.getProducerDataFromAprAprpf((PPlusUserContext) getUserContext(), model);
		_aprAprpfModel = (List<AprAprpfModel>) aprAprpfModel;
		totalRecordsCount = Integer.valueOf(aprAprpfModel.size()).longValue();
		for (AprAprpfModel _model : _aprAprpfModel) {
			if (!(Double.parseDouble(_model.getPrimaryBalance()) < 0))
				_model.setDeficitBalanceBegan(null);

		}
		selectedRecordsCount = 0l;
		setFieldChangeInd(false);
		totalRecordsRemoved = 0l;
		tempAprAprpfModel.clear();
		setSelectAllProducers(false);
	}

	public void removeProducerFromGroup() throws BusinessObjectException {
		if (aprAprpfModel != null && aprAprpfModel.size() > 0) {
			Iterator<AprAprpfModel> iterAprAprpfModel = aprAprpfModel.iterator();
			while (iterAprAprpfModel.hasNext()) {
				AprAprpfModel model = iterAprAprpfModel.next();
				if (model.isProducerSelected()) {
					tempAprAprpfModel.add(model);
					iterAprAprpfModel.remove();
				}
			}
		}
		if (aprAprpfModel != null && aprAprpfModel.size() <= 0)
			selectedRecordsCount = 0l;
		totalRecordsRemoved = (long) tempAprAprpfModel.size();

	}

	public void addProducerToGroup() {
		resetMain();
		setGroupNameDisplay(getSelectedGroupName());
		setGroupNumberDisplay(getSelectedGroupNumber());
		setPreviousPage("DebtManagementGroupsAddRemoveProducerPage");
		setPage("DebtManagementGroupsAdd");
		mprAprAprpfModelSorter = new SortHelper();
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "DebtManagementGroupsAdd");
		FacesContext.getCurrentInstance().renderResponse();
	}

	public void selectedGroupNameChanged(ValueChangeEvent event) {
		if (event.getPhaseId() == PhaseId.ANY_PHASE) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		}
	}
	
	public void producerSelectedToRemove(ValueChangeEvent event) throws BusinessObjectException {
		
		if (event.getNewValue() != null && !event.getNewValue().toString().trim().equals("")) {
			if (event.getNewValue().equals(true))
				selectedRecordsCount = selectedRecordsCount + 1;

			if (event.getOldValue() != null && event.getOldValue().equals(true) && event.getNewValue().equals(false))
				selectedRecordsCount = selectedRecordsCount - 1;

			if (selectedRecordsCount == totalRecordsCount)
				setSelectAllProducers(true);
			else
				setSelectAllProducers(false);
		}
	}

	public void producerSelectedToAdd(ValueChangeEvent event) throws BusinessObjectException {

		if (event.getNewValue() != null && !event.getNewValue().toString().trim().equals("")) {
			if (event.getNewValue().equals(true))
				selectedRecordCount = selectedRecordCount + 1;

			if (event.getOldValue() != null && event.getOldValue().equals(true) && event.getNewValue().equals(false))
				selectedRecordCount = selectedRecordCount - 1;

			if (selectedRecordCount == totalRecordCount - disabledRecordCount)
				setSelectAll(true);
			else
				setSelectAll(false);

		}
	}

	@Override
	public String getAprAprpfModelColumnClasses() {
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-center,");
		buf.append("list-column-center,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	public String getMprAprAprpfModelColumnClasses() {
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-center,");
		buf.append("list-column-center,");
		buf.append("list-column-center,");
		buf.append("list-column-center,");
		buf.append("list-column-center,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	@Override
	public String generateExcelFileToExportAprAprpfModelData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("PRODUCER DETAILS");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
	        OutputStream os = getOutputStreamToExportFile("application/ms-excel", "PRODUCER DETAILS DATA.xlsx");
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
		columnNames.add("Company");
		columnNames.add("Producer ID");
		columnNames.add("Tax ID");
		columnNames.add("Pending Pay Balance");
		columnNames.add("Primary Balance");
		columnNames.add("Pay Frequency");
		columnNames.add("Next Pay Date");
		columnNames.add("Deficit Balance Began");
				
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

		List<AprAprpfModel> proudcerAddRemoveList = getAprAprpfModelTableModel();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < proudcerAddRemoveList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AprAprpfModel) proudcerAddRemoveList.get(i)).getCompanyCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AprAprpfModel) proudcerAddRemoveList.get(i)).getProducerId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AprAprpfModel) proudcerAddRemoveList.get(i)).getTaxId());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AprAprpfModel) proudcerAddRemoveList.get(i)).getNetPendPayBal());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AprAprpfModel) proudcerAddRemoveList.get(i)).getPrimaryBalance());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AprAprpfModel) proudcerAddRemoveList.get(i)).getPayFrequency());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(proudcerAddRemoveList.get(i).getNextPayDate()));
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(proudcerAddRemoveList.get(i).getDeficitBalanceBegan()));
			
		}
	}
	
}
