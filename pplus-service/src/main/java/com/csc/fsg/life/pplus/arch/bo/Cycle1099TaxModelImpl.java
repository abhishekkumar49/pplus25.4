package com.csc.fsg.life.pplus.arch.bo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1301 */

@Alias("CYCLE_1099_TAX")
public class Cycle1099TaxModelImpl extends BaseBusinessObject implements Cycle1099TaxModel {

	private String cycleQualifier;
	private String masterCompanycode;
	private String companyCd;
	private Date taxReportEndDate;
	private String extractReportInd;
	private String transactionCode;
	private String productCodes;
	private Date controlDate;
	private String sycFileCode;
	private String extractW2;
	private String extractW2G;
	private String extract1024S;
	private String print1099IForm;
	private String print1099ITape;
	private String print1099MForm;
	private String print1099MTape;
	private String print1099RForm;
	private String print1099RTape;
	private String print5498Form;
	private String print5498Tape;
	private Date processFromDate;
	private Date processToDate;
	private String taxYear;
	private String combineInd;
	private String payerCntrlNum;
	private String servBureauInd;
	private String testCorrectInd;
	private String transactionInd;
	private String withHoldDateInd;
	private String transmitterName;
	private String transmitterId;
	private String transmitterCode;
	private String transmitterAddr;
	private String transmitterCity;
	private String transmitterState;
	private String transmitterZip;
	private String filerReturnName;
	private String filerReturnAddr;
	private String filerReturnCity;
	private String filerReturnState;
	private String filerReturnZip;
	private List<Cycle1099TaxModel> taxReportList = new ArrayList<Cycle1099TaxModel>();

	public Cycle1099TaxModelImpl() {

	}

	public void init(UserContext userContext) throws BusinessObjectException {

		if (isInitialized())
			return;

		setUserContext(userContext);
	}

	public Cycle1099TaxModelImpl(Cycle1099TaxModel cycleTax) {
		cycleQualifier = cycleTax.getCycleQualifier();
		masterCompanycode = cycleTax.getMasterCompanycode();
		companyCd = cycleTax.getCompanyCd();
		taxReportEndDate = cycleTax.getTaxReportEndDate();
		extractReportInd = cycleTax.getExtractReportInd();
		transactionCode = cycleTax.getTransactionCode();
		productCodes = cycleTax.getProductCodes();
		controlDate = cycleTax.getControlDate();
		sycFileCode = cycleTax.getSycFileCode();
		extractW2 = cycleTax.getExtractW2();
		extractW2G = cycleTax.getExtractW2G();
		extract1024S = cycleTax.getExtract1024S();
		print1099IForm = cycleTax.getPrint1099IForm();
		print1099ITape = cycleTax.getPrint1099ITape();
		print1099MForm = cycleTax.getPrint1099MForm();
		print1099MTape = cycleTax.getPrint1099MTape();
		print1099RForm = cycleTax.getPrint1099RForm();
		print1099RTape = cycleTax.getPrint1099RTape();
		print5498Form = cycleTax.getPrint5498Form();
		print5498Tape = cycleTax.getPrint5498Tape();
		processFromDate = cycleTax.getProcessFromDate();
		processToDate = cycleTax.getProcessToDate();
		taxYear = cycleTax.getTaxYear();
		combineInd = cycleTax.getCombineInd();
		payerCntrlNum = cycleTax.getPayerCntrlNum();
		servBureauInd = cycleTax.getServBureauInd();
		testCorrectInd = cycleTax.getTestCorrectInd();
		transactionInd = cycleTax.getTransactionInd();
		withHoldDateInd = cycleTax.getWithHoldDateInd();
		transmitterName = cycleTax.getTransmitterName();
		transmitterId = cycleTax.getTransmitterId();
		transmitterCode = cycleTax.getTransactionCode();
		transmitterAddr = cycleTax.getTransmitterAddr();
		transmitterCity = cycleTax.getTransmitterCity();
		transmitterState = cycleTax.getTransmitterState();
		transmitterZip = cycleTax.getTransmitterZip();
		filerReturnName = cycleTax.getFilerReturnName();
		filerReturnAddr = cycleTax.getFilerReturnAddr();
		filerReturnCity = cycleTax.getFilerReturnCity();
		filerReturnState = cycleTax.getFilerReturnState();
		filerReturnZip = cycleTax.getFilerReturnZip();
	}

	public String getCycleQualifier() {
		return cycleQualifier;
	}

	public void setCycleQualifier(String cycleQualifier) {
		this.cycleQualifier = cycleQualifier;
	}

	public String getMasterCompanycode() {
		return masterCompanycode;
	}

	public void setMasterCompanycode(String masterCompanycode) {
		this.masterCompanycode = masterCompanycode;
	}

	public String getCompanyCd() {
		return companyCd;
	}

	public void setCompanyCd(String companyCd) {
		this.companyCd = companyCd;
	}

	public Date getTaxReportEndDate() {
		return taxReportEndDate;
	}

	public void setTaxReportEndDate(Date taxReportEndDate) {
		this.taxReportEndDate = taxReportEndDate;
	}

	public String getExtractReportInd() {
		return extractReportInd;
	}

	public void setExtractReportInd(String extractReportInd) {
		this.extractReportInd = extractReportInd;
	}

	public String getTransactionCode() {
		return transactionCode;
	}

	public void setTransactionCode(String transactionCode) {
		this.transactionCode = transactionCode;
	}

	public String getProductCodes() {
		return productCodes;
	}

	public void setProductCodes(String productCodes) {
		this.productCodes = productCodes;
	}

	public Date getControlDate() {
		return controlDate;
	}

	public void setControlDate(Date controlDate) {
		this.controlDate = controlDate;
	}

	public String getSycFileCode() {
		return sycFileCode;
	}

	public void setSycFileCode(String sycFileCode) {
		this.sycFileCode = sycFileCode;
	}

	public String getExtractW2() {
		return extractW2;
	}

	public void setExtractW2(String extractW2) {
		this.extractW2 = extractW2;
	}

	public String getExtractW2G() {
		return extractW2G;
	}

	public void setExtractW2G(String extractW2G) {
		this.extractW2G = extractW2G;
	}

	public String getExtract1024S() {
		return extract1024S;
	}

	public void setExtract1024S(String extract1024s) {
		extract1024S = extract1024s;
	}

	public String getPrint1099IForm() {
		return print1099IForm;
	}

	public void setPrint1099IForm(String print1099iForm) {
		print1099IForm = print1099iForm;
	}

	public String getPrint1099ITape() {
		return print1099ITape;
	}

	public void setPrint1099ITape(String print1099iTape) {
		print1099ITape = print1099iTape;
	}

	public String getPrint1099MForm() {
		return print1099MForm;
	}

	public void setPrint1099MForm(String print1099mForm) {
		print1099MForm = print1099mForm;
	}

	public String getPrint1099MTape() {
		return print1099MTape;
	}

	public void setPrint1099MTape(String print1099mTape) {
		print1099MTape = print1099mTape;
	}

	public String getPrint1099RForm() {
		return print1099RForm;
	}

	public void setPrint1099RForm(String print1099rForm) {
		print1099RForm = print1099rForm;
	}

	public String getPrint1099RTape() {
		return print1099RTape;
	}

	public void setPrint1099RTape(String print1099rTape) {
		print1099RTape = print1099rTape;
	}

	public String getPrint5498Form() {
		return print5498Form;
	}

	public void setPrint5498Form(String print5498Form) {
		this.print5498Form = print5498Form;
	}

	public String getPrint5498Tape() {
		return print5498Tape;
	}

	public void setPrint5498Tape(String print5498Tape) {
		this.print5498Tape = print5498Tape;
	}

	public Date getProcessFromDate() {
		return processFromDate;
	}

	public void setProcessFromDate(Date processFromDate) {
		this.processFromDate = processFromDate;
	}

	public Date getProcessToDate() {
		return processToDate;
	}

	public void setProcessToDate(Date processToDate) {
		this.processToDate = processToDate;
	}

	public String getTaxYear() {
		return taxYear;
	}

	public void setTaxYear(String taxYear) {
		this.taxYear = taxYear;
	}

	public String getCombineInd() {
		return combineInd;
	}

	public void setCombineInd(String combineInd) {
		this.combineInd = combineInd;
	}

	public String getPayerCntrlNum() {
		return payerCntrlNum;
	}

	public void setPayerCntrlNum(String payerCntrlNum) {
		this.payerCntrlNum = payerCntrlNum;
	}

	public String getServBureauInd() {
		return servBureauInd;
	}

	public void setServBureauInd(String servBureauInd) {
		this.servBureauInd = servBureauInd;
	}

	public String getTestCorrectInd() {
		return testCorrectInd;
	}

	public void setTestCorrectInd(String testCorrectInd) {
		this.testCorrectInd = testCorrectInd;
	}

	public String getTransactionInd() {
		return transactionInd;
	}

	public void setTransactionInd(String transactionInd) {
		this.transactionInd = transactionInd;
	}

	public String getWithHoldDateInd() {
		return withHoldDateInd;
	}

	public void setWithHoldDateInd(String withHoldDateInd) {
		this.withHoldDateInd = withHoldDateInd;
	}

	public String getTransmitterName() {
		return transmitterName;
	}

	public void setTransmitterName(String transmitterName) {
		this.transmitterName = transmitterName;
	}

	public String getTransmitterId() {
		return transmitterId;
	}

	public void setTransmitterId(String transmitterId) {
		this.transmitterId = transmitterId;
	}

	public String getTransmitterCode() {
		return transmitterCode;
	}

	public void setTransmitterCode(String transmitterCode) {
		this.transmitterCode = transmitterCode;
	}

	public String getTransmitterAddr() {
		return transmitterAddr;
	}

	public void setTransmitterAddr(String transmitterAddr) {
		this.transmitterAddr = transmitterAddr;
	}

	public String getTransmitterCity() {
		return transmitterCity;
	}

	public void setTransmitterCity(String transmitterCity) {
		this.transmitterCity = transmitterCity;
	}

	public String getTransmitterState() {
		return transmitterState;
	}

	public void setTransmitterState(String transmitterState) {
		this.transmitterState = transmitterState;
	}

	public String getTransmitterZip() {
		return transmitterZip;
	}

	public void setTransmitterZip(String transmitterZip) {
		this.transmitterZip = transmitterZip;
	}

	public String getFilerReturnName() {
		return filerReturnName;
	}

	public void setFilerReturnName(String filerReturnName) {
		this.filerReturnName = filerReturnName;
	}

	public String getFilerReturnAddr() {
		return filerReturnAddr;
	}

	public void setFilerReturnAddr(String filerReturnAddr) {
		this.filerReturnAddr = filerReturnAddr;
	}

	public String getFilerReturnCity() {
		return filerReturnCity;
	}

	public void setFilerReturnCity(String filerReturnCity) {
		this.filerReturnCity = filerReturnCity;
	}

	public String getFilerReturnState() {
		return filerReturnState;
	}

	public void setFilerReturnState(String filerReturnState) {
		this.filerReturnState = filerReturnState;
	}

	public String getFilerReturnZip() {
		return filerReturnZip;
	}

	public void setFilerReturnZip(String filerReturnZip) {
		this.filerReturnZip = filerReturnZip;
	}

	public List<Cycle1099TaxModel> getTaxReportList() {
		return taxReportList;
	}

	public void setTaxReportList(List<Cycle1099TaxModel> taxReportList) {
		this.taxReportList = taxReportList;
	}
}