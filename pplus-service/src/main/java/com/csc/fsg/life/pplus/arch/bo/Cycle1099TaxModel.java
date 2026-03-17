package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;
import java.util.List;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1301 */

public interface Cycle1099TaxModel extends UserContextAware {

	@MetaData(size = 10, avref = "CYCLEQUALIFIER")
	public String getCycleQualifier();

	public void setCycleQualifier(String cycleQualifier);

	@MetaData(size = 3)
	public String getMasterCompanycode();

	public void setMasterCompanycode(String masterCompanycode);

	@MetaData(size = 3, avref = "1099_COMPANYCODE")
	public String getCompanyCd();

	public void setCompanyCd(String companyCd);

	@MetaData(size = 4)
	public Date getTaxReportEndDate();

	public void setTaxReportEndDate(Date taxReportEndDate);

	@MetaData(size = 1, avref = "ExtractReportInd")
	public String getExtractReportInd();

	public void setExtractReportInd(String extractReportInd);

	@MetaData(size = 4)
	public String getTransactionCode();

	public void setTransactionCode(String transactionCode);

	@MetaData(size = 20, avref = "1099_PRODUCT")
	public String getProductCodes();

	public void setProductCodes(String productCodes);

	@MetaData(size = 4)
	public Date getControlDate();

	public void setControlDate(Date date);

	@MetaData(size = 5)
	public String getSycFileCode();

	public void setSycFileCode(String sycFileCode);

	@MetaData(size = 1)
	public String getExtractW2();

	public void setExtractW2(String extractW2);

	@MetaData(size = 1)
	public String getExtractW2G();

	public void setExtractW2G(String extractW2G);

	@MetaData(size = 1)
	public String getExtract1024S();

	public void setExtract1024S(String extract1024s);

	@MetaData(size = 1)
	public String getPrint1099IForm();

	public void setPrint1099IForm(String print1099iForm);

	@MetaData(size = 1)
	public String getPrint1099ITape();

	public void setPrint1099ITape(String print1099iTape);

	@MetaData(size = 1)
	public String getPrint1099MForm();

	public void setPrint1099MForm(String print1099mForm);

	@MetaData(size = 1)
	public String getPrint1099MTape();

	public void setPrint1099MTape(String print1099mTape);

	@MetaData(size = 1)
	public String getPrint1099RForm();

	public void setPrint1099RForm(String print1099rForm);

	@MetaData(size = 1)
	public String getPrint1099RTape();

	public void setPrint1099RTape(String print1099rTape);

	@MetaData(size = 1)
	public String getPrint5498Form();

	public void setPrint5498Form(String print5498Form);

	@MetaData(size = 1)
	public String getPrint5498Tape();

	public void setPrint5498Tape(String print5498Tape);

	@MetaData(size = 4)
	public Date getProcessFromDate();

	public void setProcessFromDate(Date processFromDate);

	@MetaData(size = 4)
	public Date getProcessToDate();

	public void setProcessToDate(Date processToDate);

	@MetaData(size = 4, avref = "TAX_YEAR")
	public String getTaxYear();

	public void setTaxYear(String taxYear);

	@MetaData(size = 1, avref = "COMBINE_IND")
	public String getCombineInd();

	public void setCombineInd(String combineInd);

	@MetaData(size = 4)
	public String getPayerCntrlNum();

	public void setPayerCntrlNum(String payerCntrlNum);

	@MetaData(size = 1)
	public String getServBureauInd();

	public void setServBureauInd(String servBureauInd);

	@MetaData(size = 1, avref = "TEST_CORRECTION_IND")
	public String getTestCorrectInd();

	public void setTestCorrectInd(String testCorrectInd);

	@MetaData(size = 1, avref = "1099_Trans_Ind")
	public String getTransactionInd();

	public void setTransactionInd(String transactionInd);

	@MetaData(size = 1, avref = "Withholding_Date_Ind")
	public String getWithHoldDateInd();

	public void setWithHoldDateInd(String withHoldDateInd);

	@MetaData(size = 50)
	public String getTransmitterName();

	public void setTransmitterName(String transmitterName);

	@MetaData(size = 9)
	public String getTransmitterId();

	public void setTransmitterId(String transmitterId);

	@MetaData(size = 5)
	public String getTransmitterCode();

	public void setTransmitterCode(String transmitterCode);

	@MetaData(size = 40)
	public String getTransmitterAddr();

	public void setTransmitterAddr(String transmitterAddr);

	@MetaData(size = 25)
	public String getTransmitterCity();

	public void setTransmitterCity(String transmitterCity);

	@MetaData(size = 2, avref = "State_Code")
	public String getTransmitterState();

	public void setTransmitterState(String transmitterState);

	@MetaData(size = 5)
	public String getTransmitterZip();

	public void setTransmitterZip(String transmitterZip);

	@MetaData(size = 50)
	public String getFilerReturnName();

	public void setFilerReturnName(String filerReturnName);

	@MetaData(size = 40)
	public String getFilerReturnAddr();

	public void setFilerReturnAddr(String filerReturnAddr);

	@MetaData(size = 25)
	public String getFilerReturnCity();

	public void setFilerReturnCity(String filerReturnCity);

	@MetaData(size = 2, avref = "State_Code")
	public String getFilerReturnState();

	public void setFilerReturnState(String filerReturnState);

	@MetaData(size = 5)
	public String getFilerReturnZip();

	public void setFilerReturnZip(String filerReturnZip);
	
	public List<Cycle1099TaxModel> getTaxReportList() ;

	public void setTaxReportList(List<Cycle1099TaxModel> taxReportList) ;

}
