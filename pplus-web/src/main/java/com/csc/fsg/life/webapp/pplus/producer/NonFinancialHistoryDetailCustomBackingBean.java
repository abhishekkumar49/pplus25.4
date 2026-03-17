package com.csc.fsg.life.webapp.pplus.producer;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications : PP1402-55, PPLUS-2152, ENH1289 */

/**
 * Basic backing bean for the NonFinancialHistoryDetail event.
 */
public class NonFinancialHistoryDetailCustomBackingBean extends
		NonFinancialHistoryDetailBackingBean {
	private ProducerHistoryNonFinancialCustomBackingBean producerHistoryNonFinancialCustomBackingBean;
	public static final String PRODUCER_DETAIL_KEY = "com.csc.fsg.life.webapp.pplus.producer.NonFinancialHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY";
	public static final String PRODUCER_NON_FINANCIAL_DETAIL_KEY = "com.csc.fsg.life.webapp.pplus.producer.NonFinancialHistoryDetailCustomBackingBean.PRODUCER_NON_FINANCIAL_DETAIL_KEY";

	private Map<String, Object> parameterMap = null;
	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 * If there is an exception during initialization.
	 */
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
			if (selectedEvent.getValue().equals(getProducerHistoryNonFinancialCustomBackingBean()
							.getNonFinancialRecordListSelectedObject().getHistRecType())) {
				setChangeType(selectedEvent.getLabel());
				if (selectedEvent.getLabel().contains("Change")) {
					renderHistoryChangeType(true);
					if (getProducerHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject()
							.getFieldLabel().contains("Date")) {
						if (getProducerHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject()
								.getOldData().equalsIgnoreCase("99999999")
								|| getProducerHistoryNonFinancialCustomBackingBean()
										.getNonFinancialRecordListSelectedObject().getNewData()
										.equalsIgnoreCase("99999999")) {
							String newDate = null;
							Date parseDate;
							try {
								parseDate = DateHelper.parseDate9s("99999999", "yyyyMMdd");
								SimpleDateFormat requiredFormat = new SimpleDateFormat("yyyyMMdd");
								newDate = requiredFormat.format(parseDate);
							} catch (java.text.ParseException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}

							if (getProducerHistoryNonFinancialCustomBackingBean()
									.getNonFinancialRecordListSelectedObject().getOldData()
									.equalsIgnoreCase("99999999")) {
								getProducerHistoryNonFinancialCustomBackingBean()
										.getNonFinancialRecordListSelectedObject().setOldData("99991231");
							} else if (getProducerHistoryNonFinancialCustomBackingBean()
									.getNonFinancialRecordListSelectedObject().getNewData()
									.equalsIgnoreCase("99999999")) {
								getProducerHistoryNonFinancialCustomBackingBean()
										.getNonFinancialRecordListSelectedObject().setNewData("99991231");
							}
						}
					}
					setOldValueArea(getProducerHistoryNonFinancialCustomBackingBean()
							.getNonFinancialRecordListSelectedObject().getOldData());
					setNewValueArea(getProducerHistoryNonFinancialCustomBackingBean()
							.getNonFinancialRecordListSelectedObject().getNewData());
				} else {
					renderHistoryChangeType(false);
				}
				break;
			}
		}
		setKey1(getProducerHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getKey1());
		setKey2(getProducerHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getKey2());
		setKey3(getProducerHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getKey3());
		setKey4(getProducerHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getKey4());
		setKey5(getProducerHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getKey5());
		setUserId(getProducerHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getAgentId());
		setProcessedDate(getProducerHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getProcessedDte());
		setProcessedTime(getProducerHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getProcessedTime());
		setField(getProducerHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getFieldLabel());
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
		return "NONFINANCIALDETAILS";
	}

	/**
	 * Build list of choices for History Record Type. 
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getHistRecTypeOptions() {
		return SelectHelper.setUpSelectItem(getUserContext(), "HistoryType");
	}

	/**
	 * @return the producerHistoryNonFinancialCustomBackingBean
	 */
	public ProducerHistoryNonFinancialCustomBackingBean getProducerHistoryNonFinancialCustomBackingBean() {
		return producerHistoryNonFinancialCustomBackingBean;
	}

	/**
	 * @param producerHistoryNonFinancialCustomBackingBean the producerHistoryNonFinancialCustomBackingBean to set
	 */
	public void setProducerHistoryNonFinancialCustomBackingBean(
			ProducerHistoryNonFinancialCustomBackingBean producerHistoryNonFinancialCustomBackingBean) {
		this.producerHistoryNonFinancialCustomBackingBean = producerHistoryNonFinancialCustomBackingBean;
	}
}
