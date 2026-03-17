package com.csc.fsg.life.webapp.pplus.producer;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.RtrxTempModel;
import com.csc.fsg.life.pplus.arch.service.RTFValidationsService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: ENH1273, T0241 */


/**
 * Basic backing bean for the RTFValidations event.
 */
public class RTFValidationsCustomBackingBean extends RTFValidationsBackingBean {
	private FacesErrorUtil errorUtil = null;
	private QuickTabBackingBean quickTabBackingBean;

	//	private List<RtrxTempModel> rtrxTempModelList = new ArrayList<>();


	public QuickTabBackingBean getQuickTabBackingBean() {
		return quickTabBackingBean;
	}

	public void setQuickTabBackingBean(QuickTabBackingBean qt) {
		quickTabBackingBean = qt;
	}
	public RtrxTempModel requestData ;

	/**
	 * Constructor
	 */
	public RTFValidationsCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.RTFValidationsCustom");
	}

	public void init() throws BusinessException {
		if (isInitialized()) {
			return;
		}
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		context.clearContext();
		super.init();
		requestData = (RtrxTempModel) getBean("rtrxTempModel");
		setIsPurgeButtonEnabled(false);
	}

	public String performSearch() throws BusinessServiceException
	{
		resetRequestData();
		getRtrxTempModelTableComponent().setFirst(0);
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext();
		if (!searchType.equalsIgnoreCase("A")) {
			if(getSearchCompanyCode()!=null && !getSearchCompanyCode().isEmpty() && !(getSearchCompanyCode().equalsIgnoreCase("ALL")))
				requestData.setCompanyCode(getSearchCompanyCode());
			if(getErrorCd()!=null && !getErrorCd().isEmpty())
				requestData.setErrorCode(getErrorCd());
			if(getAccountId()!=null && !getAccountId().isEmpty())
				requestData.setPolicyNumber(DAOUtils.getJustifiedString(getAccountId().trim(), 15));
			if(getEventType()!=null && !getEventType().isEmpty() && !(getEventType().equalsIgnoreCase(" ")))
				requestData.setEvent(getEventType());
		}
		try{
			rtrxTempModel = ((RTFValidationsService) getService("rtfValidationsService"))
					.selectListFromRtrxTemp(pplusContext, requestData);
			if (rtrxTempModel != null && rtrxTempModel.size() > 0) {
				setIsPurgeButtonEnabled(true);
					for (int i = 0; i < rtrxTempModel.size(); i++) {
						RtrxTempModel model = (RtrxTempModel) rtrxTempModel.get(i);
						if (model.getErrorMessage() == null || model.getErrorMessage().trim().equals(""))
							model.setErrorMessage("ERROR NOT DEFINED IN BIZ RULES");
					}
				}
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());

		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
		}
		return FacesUtils.getCurrentViewId();
	}


	public String performPurge() throws BusinessServiceException
	{
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext();
		try {
			((RTFValidationsService) getService("rtfValidationsService")).deleteRtrxTemp(pplusContext, requestData);

		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());

		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
		}
		rtrxTempModel.clear();
		return FacesUtils.getCurrentViewId();
	}

	private void resetRequestData()
	{
		requestData.setCompanyCode("");
		requestData.setEvent("");
		requestData.setPolicyNumber("");
		requestData.setErrorCode("");
	}

	public void rtfValidationsSearchOptionChanged(ValueChangeEvent event) throws BusinessServiceException {
		rtrxTempModel.clear();
		setIsPurgeButtonEnabled(false);
		getRtrxTempModelTableComponent().setFirst(0);
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		RtrxTempModel requestData = (RtrxTempModel) getBean("rtrxTempModel");

		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext();
		searchType = (String) event.getNewValue();
		if (!searchType.equalsIgnoreCase("A")) {
			criteriaDisabled = false;
		}
		else
		{
			criteriaDisabled = true;
			resetSearchCriteria();
			resetRequestData();
			try {
				rtrxTempModel = ((RTFValidationsService) getService("rtfValidationsService"))
						.selectListFromRtrxTemp(pplusContext, requestData);
				if (rtrxTempModel != null && rtrxTempModel.size() > 0) {
				setIsPurgeButtonEnabled(true);
					for (int i = 0; i < rtrxTempModel.size(); i++) {
						RtrxTempModel model = (RtrxTempModel) rtrxTempModel.get(i);
						if (model.getErrorMessage() == null || model.getErrorMessage().trim().equals(""))
							model.setErrorMessage("ERROR NOT DEFINED IN BIZ RULES");
					}
				}
			} catch (DataAccessException e) {
				e.printStackTrace();
				throw new BusinessServiceException(e.getMostSpecificCause().getMessage());

			} catch (BusinessException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
			}
		}
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, "RTFValidations");
		FacesContext.getCurrentInstance().renderResponse();
	}

	private void resetSearchCriteria() {
		setEventType(SelectHelper.getDefaultValue(getUserContext(), "TrxCode"));
		setAccountId("");
		setErrorCd("");
		setSearchCompanyCode(SelectHelper.getDefaultValue(getUserContext(), "Search_Company_Code"));
	}

	@Override
	public String generateExcelFileToExportRtrxTempModelData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("RtfValidations");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "RTF Validations Data.xlsx");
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
		columnNames.add("Producer Group");
		columnNames.add("Level 1 Role");
		columnNames.add("Level 1 Producer");
		columnNames.add("Level 1 Profile");
		columnNames.add("Producer ID");
		columnNames.add("Profile");
		columnNames.add("Level");
		columnNames.add("Error Code");
		columnNames.add("Error Message");
		columnNames.add("State");
		columnNames.add("Validation Date");
		columnNames.add("Lic LOA");
		columnNames.add("Appt LOA");
		columnNames.add("County Code");
		columnNames.add("Finra Series Code");
		columnNames.add("Product Training");
		columnNames.add("Company Code");
		columnNames.add("Policy Number");
		columnNames.add("Event");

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

		Row row = null;
		Cell cell = null;
		for (int i = 0; i < rtrxTempModel.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getProducerGroup());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getLevel1AgentRoleCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getLevel1AgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getLevel1AgentProfile());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getAgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getAgentProfile());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getHierarchyLevel());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getErrorCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getErrorMessage());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
			.getDisplayValue(getUserContext(), "LicenseStateCode", ((RtrxTempModel) rtrxTempModel.get(i)).getStateCode()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getValidationDate());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getLicenseLoa());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getApptLoa());


			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getCountyCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getFinraSeriesCode());


			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getProductTraining());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getCompanyCode());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getPolicyNumber());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((RtrxTempModel) rtrxTempModel.get(i)).getEvent());
		}
	}


}
