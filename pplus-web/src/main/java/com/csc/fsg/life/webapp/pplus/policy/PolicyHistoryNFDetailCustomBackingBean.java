package com.csc.fsg.life.webapp.pplus.policy;

import java.util.List;
import java.util.Map;

import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.webapp.util.SelectHelper;

/*Modifications: ENH1267, PPLUS-2150, PPLUS-2153, PPLUS-2154, ENH1289 */

public class PolicyHistoryNFDetailCustomBackingBean extends
PolicyHistoryNFDetailBackingBean {

	private PolicyHistoryNonFinancialCustomBackingBean policyHistoryNonFinancialCustomBackingBean;
	public static final String POLICY_DETAIL_KEY = "com.csc.fsg.life.webapp.pplus.policy.PolicyHistoryNFDetailCustomBackingBean.POLICY_DETAIL_KEY";
	public static final String POLICY_NF_DETAIL_KEY = "com.csc.fsg.life.webapp.pplus.policy.PolicyHistoryNFDetailCustomBackingBean.POLICY_NF_DETAIL_KEY";
	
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
			if (selectedEvent.getLabel().equalsIgnoreCase(getPolicyHistoryNonFinancialCustomBackingBean()
							.getNonFinancialRecordListSelectedObject().getHistRecType())) {
				setChangeType(selectedEvent.getLabel());
				if(selectedEvent.getLabel().contains("Change")){
					renderHistoryChangeType(true);
					if(getPolicyHistoryNonFinancialCustomBackingBean()
							.getNonFinancialRecordListSelectedObject().getFieldLabel().contains("Date")) {
						if(getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject().getOldData().equalsIgnoreCase("00000000")){
							getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject().setOldData("");
						}
						if (getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject()
								.getOldData().equalsIgnoreCase("99999999"))
							getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject().setOldData("99991231");
						if (getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject()
								.getNewData().equalsIgnoreCase("99999999"))
							getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject().setNewData("99991231");
				}
					if(getPolicyHistoryNonFinancialCustomBackingBean()
							.getNonFinancialRecordListSelectedObject().getFieldLabel().contains("Rate")) {
						if(getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject().getOldData().equalsIgnoreCase("0000000000")){
							getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject().setOldData("");
						}
						else{
							String formattedCommRateOvveride = formatCommRateOverride(getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject().getOldData());
							String finalCommRate = formattedCommRateOvveride.replaceAll("^0*","");
							getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject().setOldData(finalCommRate);
						}
					String formattedCommRateOvveride1 = formatCommRateOverride(getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject().getNewData());
					String finalCommRate1 = formattedCommRateOvveride1.replaceAll("^0*","");
					getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject().setNewData(finalCommRate1);
				}
					if(getPolicyHistoryNonFinancialCustomBackingBean()
							.getNonFinancialRecordListSelectedObject().getFieldLabel().contains("Amount")) {
						if(getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject().getOldData().equalsIgnoreCase("000000000000")){
							getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject().setOldData("");
						}
						else{
								String formattedAmount = formatAmount(getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject().getOldData());
								String finalAmount = formattedAmount.replaceAll("^0*","");
								getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject().setOldData(finalAmount);
							}
							String formattedAmount1 = formatAmount(getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject().getNewData());
							String finalAmount1 = formattedAmount1.replaceAll("^0*","");
							getPolicyHistoryNonFinancialCustomBackingBean().getNonFinancialRecordListSelectedObject().setNewData(finalAmount1);
				}
					setOldValueArea(getPolicyHistoryNonFinancialCustomBackingBean()
							.getNonFinancialRecordListSelectedObject().getOldData());
					setNewValueArea(getPolicyHistoryNonFinancialCustomBackingBean()
							.getNonFinancialRecordListSelectedObject().getNewData());
				}else{
					renderHistoryChangeType(false);
				}
				break;
			}
		}
		setKey1(getPolicyHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getKey1());
		setKey2(getPolicyHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getKey2());
		setKey3(getPolicyHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getKey3());
		setKey4(getPolicyHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getKey4());
		setKey5(getPolicyHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getKey5());
		setUserId(getPolicyHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getAgentId());
		setProcessedDate(getPolicyHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getProcessedDte());
		setProcessedTime(getPolicyHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getProcessedTime());
		setField(getPolicyHistoryNonFinancialCustomBackingBean()
				.getNonFinancialRecordListSelectedObject().getFieldLabel());
	}

	
	private String formatCommRateOverride(String commRateOverride) {
		if (commRateOverride.length() < 9) {
			commRateOverride = leftPad(commRateOverride, (9 - commRateOverride.length()), '0');
		}
		return commRateOverride.substring(0, 4) + "." + commRateOverride.substring(4, 7);
	}
	
	private String formatAmount(String formattedAmount) {
		if (formattedAmount.length() < 12) {
			formattedAmount = rightPad(formattedAmount);
		}
		return formattedAmount.substring(0, 10) + "." + formattedAmount.substring(10, 12);
	}
	/**
     * Left pad a String with a specified character..</p>
     *
     * @param str  the String to pad out, may be null
     * @param size  the size to pad to
     * @param padChar  the character to pad with
     * @return left padded String 
     */
	private String leftPad(String str, int size, char padChar) {
		StringBuffer buffer = new StringBuffer();
		for (int i = 0; i < size; i++)
			buffer.append(padChar);
		return buffer.toString() + str.trim();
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
	
	/**
	 * Respond to a click on the <em>Cancel</em> button.
	*
	*  Cancel any changes and change the state of the page to its initial State
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		bindParametersMap(parameterMap);
		return "POLNONFINANCIAL";
	}
	
	/**
	 * Build list of choices for History Record Type. 
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getHistRecTypeOptions() {
		return SelectHelper.setUpSelectItem(getUserContext(), "PolicyNFHistoryType");
	}

	/**
	 * @return the policyHistoryNonFinancialCustomBackingBean
	 */
	public PolicyHistoryNonFinancialCustomBackingBean getPolicyHistoryNonFinancialCustomBackingBean() {
		return policyHistoryNonFinancialCustomBackingBean;
	}

	/**
	 * @param policyHistoryNonFinancialCustomBackingBean the policyHistoryNonFinancialCustomBackingBean to set
	 */
	public void setPolicyHistoryNonFinancialCustomBackingBean(
			PolicyHistoryNonFinancialCustomBackingBean policyHistoryNonFinancialCustomBackingBean) {
		this.policyHistoryNonFinancialCustomBackingBean = policyHistoryNonFinancialCustomBackingBean;
	}
}
