package com.csc.fsg.life.webapp.pplus.organization;

import java.util.List;
import java.util.Map;

import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.webapp.util.SelectHelper;

/** Modifications: ENH1351 */

public class OfficeHistoryNFDetailCustomBackingBean extends OfficeHistoryNFDetailBackingBean{
	private OfficeHistoryCustomBackingBean officeHistoryCustomBackingBean;
	public static final String OFFICE_DETAIL_KEY = "com.csc.fsg.life.webapp.pplus.organization.OfficeHistoryNFDetailCustomBackingBean.OFFICE_DETAIL_KEY";
	public static final String OFFICE_NON_FINANCIAL_DETAIL_KEY = "com.csc.fsg.life.webapp.pplus.organization.OfficeHistoryNFDetailCustomBackingBean.OFFICE_NON_FINANCIAL_DETAIL_KEY";

	private Map<String, Object> parameterMap = null;
	
	@Override
	public void init() throws BusinessException {

		super.init();
		if(isParameterMapPresent()){
			parameterMap = (Map<String, Object>) getParametersMap();
		}
		setDisablingFlag("Y");
		
		List<SelectItem> changeTypeList = getHistRecTypeOptions();
		for (int i = 0; i < changeTypeList.size(); i++) {
			SelectItem selectedEvent = changeTypeList.get(i);
			if (selectedEvent.getLabel().equalsIgnoreCase(getOfficeHistoryCustomBackingBean()
							.getNonFinancialRecordListSelectedObject().getHistRecType())) {
				setChangeType(selectedEvent.getLabel());
				if(selectedEvent.getLabel().contains("Change")){
					renderHistoryChangeType(true);
					if(getOfficeHistoryCustomBackingBean()
							.getNonFinancialRecordListSelectedObject().getFieldLabel().contains("Date")) {
						if(getOfficeHistoryCustomBackingBean().getNonFinancialRecordListSelectedObject().getOldData().equalsIgnoreCase("00000000")){
							getOfficeHistoryCustomBackingBean().getNonFinancialRecordListSelectedObject().setOldData("");
						}
						if (getOfficeHistoryCustomBackingBean().getNonFinancialRecordListSelectedObject()
								.getOldData().equalsIgnoreCase("99999999"))
							getOfficeHistoryCustomBackingBean().getNonFinancialRecordListSelectedObject().setOldData("99991231");
						if (getOfficeHistoryCustomBackingBean().getNonFinancialRecordListSelectedObject()
								.getNewData().equalsIgnoreCase("99999999"))
							getOfficeHistoryCustomBackingBean().getNonFinancialRecordListSelectedObject().setNewData("99991231");
				}
					setOldValueArea(getOfficeHistoryCustomBackingBean()
							.getNonFinancialRecordListSelectedObject().getOldData());
					setNewValueArea(getOfficeHistoryCustomBackingBean()
							.getNonFinancialRecordListSelectedObject().getNewData());
				}else{
					renderHistoryChangeType(false);
				}
				break;
			}
		}
		setKey1(getOfficeHistoryCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getKey1());
		setKey2(getOfficeHistoryCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getKey2());
		setKey3(getOfficeHistoryCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getKey3());
		setKey4(getOfficeHistoryCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getKey4());
		setKey5(getOfficeHistoryCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getKey5());
		setUserId(getOfficeHistoryCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getAgentId());
		setProcessedDate(getOfficeHistoryCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getProcessedDte());
		setProcessedTime(getOfficeHistoryCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getProcessedTime());
		setField(getOfficeHistoryCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getFieldLabel());
	}
	
	/**
	 * @return the officeHistoryNonFinancialCustomBackingBean
	 */
	public OfficeHistoryCustomBackingBean getOfficeHistoryCustomBackingBean() {
		return officeHistoryCustomBackingBean;
	}

	/**
	 * @param officeHistoryNonFinancialCustomBackingBean the officeHistoryNonFinancialCustomBackingBean to set
	 */
	public void setOfficeHistoryCustomBackingBean(
			OfficeHistoryCustomBackingBean officeHistoryCustomBackingBean) {
		this.officeHistoryCustomBackingBean = officeHistoryCustomBackingBean;
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button.
	*
	*  Cancel any changes and change the state of the page to its initial State
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		bindParametersMap(parameterMap);
		return "OFFICEHISTORY";
	}
	
	/**
	 * Build list of choices for History Record Type. 
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getHistRecTypeOptions() {
		return SelectHelper.setUpSelectItem(getUserContext(), "OfficeHistoryType");
	}
	
	private String formatAmount(String formattedAmount) {
		if (formattedAmount.length() < 12) {
			formattedAmount = rightPad(formattedAmount);
		}
		return formattedAmount.substring(0, 10) + "." + formattedAmount.substring(10, 12);
	}
	
	private String rightPad(String str){
		int str_length = 12;
		char padChar = '0' ;
		StringBuilder sb = new StringBuilder(str_length);
		sb.append(str);
        while(sb.length() < str_length)
            sb.append(padChar);
        
        return sb.toString();
	}
}
