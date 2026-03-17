package com.csc.fsg.life.webapp.export;

/*Modifications PPLUSDEV-16460 */
import com.csc.fsg.life.webapp.util.StringUtility;

public class AssetBasedCommission extends CommonData {

	private String priorAccountValue;
	private String currentAccountValue;
	private String statutoryCompanyCode;
	private String planCode;
	private String lineOfBusiness;
	private String abcValuationMethod;
	private String abcValuationFrequency;
	private String lastValuationDate;
	private String nextValuationDate;
	private String waitingPeriod;
	private String minimumAssetValue;
	private String commissionIndicator;

	public AssetBasedCommission() {

	}

	public String getPriorAccountValue(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(priorAccountValue, 9, 2, "0", formatForCSV);
	}

	public void setPriorAccountValue(String priorAccountValue) {
		this.priorAccountValue = priorAccountValue;
	}

	public String getCurrentAccountValue(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(currentAccountValue, 9, 2, "0", formatForCSV);
	}

	public void setCurrentAccountValue(String currentAccountValue) {
		this.currentAccountValue = currentAccountValue;
	}

	public String getStatutoryCompanyCode() {
		return StringUtility.getLeftJustifiedString(statutoryCompanyCode, 3);
	}

	public void setStatutoryCompanyCode(String statutoryCompanyCode) {
		this.statutoryCompanyCode = statutoryCompanyCode;
	}

	public String getPlanCode() {
		return StringUtility.getLeftJustifiedString(planCode, 6);
	}

	public void setPlanCode(String planCode) {
		this.planCode = planCode;
	}

	public String getLineOfBusiness() {
		return StringUtility.getLeftJustifiedString(lineOfBusiness, 3);
	}

	public void setLineOfBusiness(String lineOfBusiness) {
		this.lineOfBusiness = lineOfBusiness;
	}

	public String getAbcValuationMethod() {
		return StringUtility.getLeftJustifiedString(abcValuationMethod, 1);
	}

	public void setAbcValuationMethod(String abcValuationMethod) {
		this.abcValuationMethod = abcValuationMethod;
	}

	public String getAbcValuationFrequency() {
		return StringUtility.getLeftJustifiedString(abcValuationFrequency, 2);
	}

	public void setAbcValuationFrequency(String abcValuationFrequency) {
		this.abcValuationFrequency = abcValuationFrequency;
	}

	public String getLastValuationDate() {
		return StringUtility.getLeftJustifiedString(lastValuationDate, 8, "0");
	}

	public void setLastValuationDate(String lastValuationDate) {
		this.lastValuationDate = lastValuationDate;
	}

	public String getNextValuationDate() {
		return StringUtility.getLeftJustifiedString(nextValuationDate, 8, "0");
	}

	public void setNextValuationDate(String nextValuationDate) {
		this.nextValuationDate = nextValuationDate;
	}

	public String getWaitingPeriod() {
		return StringUtility.getDecimalAsJustifiedString(waitingPeriod, 3, 0, "0", false);
	}

	public void setWaitingPeriod(String waitingPeriod) {
		this.waitingPeriod = waitingPeriod;
	}

	public String getMinimumAssetValue(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(minimumAssetValue, 11, 2, "0", formatForCSV);
	}

	public void setMinimumAssetValue(String minimumAssetValue) {
		this.minimumAssetValue = minimumAssetValue;
	}

	public String getCommissionIndicator() {
		return StringUtility.getLeftJustifiedString(commissionIndicator, 1);
	}

	public void setCommissionIndicator(String commissionIndicator) {
		this.commissionIndicator = commissionIndicator;
	}
	
	public String getLastFinActivityDate() {
		return StringUtility.getLeftJustifiedString("", 8, "0");
	}
	
	public String getTotalPolicyCommission(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString("", 9, 2, "0", formatForCSV);
	}
}
