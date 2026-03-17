package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1154 ENH1148*/

/**'
   Data transfer interface that represents data in the COMP table.
**/
public interface CompModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCd property.  
	 *  @param value New value for companyCd property.
	 *  @see #getCompanyCd
	 */
	public void setCompanyCd(String value);
	
	/**
	 *  Returns the current value of the companyCd property.
	 *  @return The value of the companyCd property.
	 *  @see #setCompanyCd
	 */
	@MetaData (size=3)	
	public String getCompanyCd();
	
	/**
	 *  Sets a new value to the companyNm property.  
	 *  @param value New value for companyNm property.
	 *  @see #getCompanyNm
	 */
	public void setCompanyNm(String value);
	
	/**
	 *  Returns the current value of the companyNm property.
	 *  @return The value of the companyNm property.
	 *  @see #setCompanyNm
	 */
	@MetaData (size=80)	
	public String getCompanyNm();
	
	/**
	 *  Sets a new value to the address1 property.  
	 *  @param value New value for address1 property.
	 *  @see #getAddress1
	 */
	public void setAddress1(String value);
	
	/**
	 *  Returns the current value of the address1 property.
	 *  @return The value of the address1 property.
	 *  @see #setAddress1
	 */
	@MetaData (size=35)	
	public String getAddress1();
	
	/**
	 *  Sets a new value to the address2 property.  
	 *  @param value New value for address2 property.
	 *  @see #getAddress2
	 */
	public void setAddress2(String value);
	
	/**
	 *  Returns the current value of the address2 property.
	 *  @return The value of the address2 property.
	 *  @see #setAddress2
	 */
	@MetaData (size=35)	
	public String getAddress2();
	
	/**
	 *  Sets a new value to the address3 property.  
	 *  @param value New value for address3 property.
	 *  @see #getAddress3
	 */
	public void setAddress3(String value);
	
	/**
	 *  Returns the current value of the address3 property.
	 *  @return The value of the address3 property.
	 *  @see #setAddress3
	 */
	@MetaData (size=35)	
	public String getAddress3();
	
	/**
	 *  Sets a new value to the address4 property.  
	 *  @param value New value for address4 property.
	 *  @see #getAddress4
	 */
	public void setAddress4(String value);
	
	/**
	 *  Returns the current value of the address4 property.
	 *  @return The value of the address4 property.
	 *  @see #setAddress4
	 */
	@MetaData (size=35)	
	public String getAddress4();
	
	/**
	 * Sets a new value to the address5 property.
	 * 
	 * @param value
	 *            New value for address5 property.
	 * @see #getAddress5
	 */
	
	/**
	 *  Returns the current value of the lastUsedDebtMgmtGrpNum property.
	 *  @return The value of the lastUsedDebtMgmtGrpNum property.
	 *  @see #setLastUsedDebtMgmtGrpNum
	 */
	public int getLastUsedDebtMgmtGrpNum();

	/**
	 *  Sets a new value to the lastUsedDebtMgmtGrpNum property.  
	 *  @param value New value for lastUsedDebtMgmtGrpNum property.
	 *  @see #getLastUsedDebtMgmtGrpNum
	 */
	public void setLastUsedDebtMgmtGrpNum(int lastUsedDebtMgmtGrpNum);
	
	/**
	 *  Returns the current value of the zipCdPref property.
	 *  @return The value of the zipCdPref property.
	 *  @see #setZipCdPref
	 */
	public void setAddress5(String value);

	/**
	 * Returns the current value of the address5 property.
	 * 
	 * @return The value of the address5 property.
	 * @see #setAddress5
	 */
	@MetaData (size=35)	
	public String getAddress5();
	
	/**
	 *  Sets a new value to the zipCdPref property.  
	 *  @param value New value for zipCdPref property.
	 *  @see #getZipCdPref
	 */
	public void setZipCdPref(String value);
	
	/**
	 *  Returns the current value of the zipCdPref property.
	 *  @return The value of the zipCdPref property.
	 *  @see #setZipCdPref
	 */
	@MetaData (size=5)	
	public String getZipCdPref();
	
	/**
	 *  Sets a new value to the zipCdSuff property.  
	 *  @param value New value for zipCdSuff property.
	 *  @see #getZipCdSuff
	 */
	public void setZipCdSuff(String value);
	
	/**
	 *  Returns the current value of the zipCdSuff property.
	 *  @return The value of the zipCdSuff property.
	 *  @see #setZipCdSuff
	 */
	@MetaData (size=4)	
	public String getZipCdSuff();
	
	/**
	 *  Sets a new value to the countryCd property.  
	 *  @param value New value for countryCd property.
	 *  @see #getCountryCd
	 */
	public void setCountryCd(String value);
	
	/**
	 *  Returns the current value of the countryCd property.
	 *  @return The value of the countryCd property.
	 *  @see #setCountryCd
	 */
	@MetaData (size=2)	
	public String getCountryCd();
	
	/**
	 *  Sets a new value to the companyTaxId property.  
	 *  @param value New value for companyTaxId property.
	 *  @see #getCompanyTaxId
	 */
	public void setCompanyTaxId(String value);
	
	/**
	 *  Returns the current value of the companyTaxId property.
	 *  @return The value of the companyTaxId property.
	 *  @see #setCompanyTaxId
	 */
	@MetaData (size=15)	
	public String getCompanyTaxId();
	
	/**
	 *  Sets a new value to the companyTaxInd property.  
	 *  @param value New value for companyTaxInd property.
	 *  @see #getCompanyTaxInd
	 */
	public void setCompanyTaxInd(String value);
	
	/**
	 *  Returns the current value of the companyTaxInd property.
	 *  @return The value of the companyTaxInd property.
	 *  @see #setCompanyTaxInd
	 */
	@MetaData (size=1)	
	public String getCompanyTaxInd();
	
	/**
	 *  Sets a new value to the hoAgentId property.  
	 *  @param value New value for hoAgentId property.
	 *  @see #getHoAgentId
	 */
	public void setHoAgentId(String value);
	
	/**
	 *  Returns the current value of the hoAgentId property.
	 *  @return The value of the hoAgentId property.
	 *  @see #setHoAgentId
	 */
	@MetaData (size=10)	
	public String getHoAgentId();
	
	/**
	 *  Sets a new value to the hoAgentProfile property.  
	 *  @param value New value for hoAgentProfile property.
	 *  @see #getHoAgentProfile
	 */
	public void setHoAgentProfile(String value);
	
	/**
	 *  Returns the current value of the hoAgentProfile property.
	 *  @return The value of the hoAgentProfile property.
	 *  @see #setHoAgentProfile
	 */
	@MetaData (size=3)	
	public String getHoAgentProfile();
	
	/**
	 *  Sets a new value to the hoRevrAgent property.  
	 *  @param value New value for hoRevrAgent property.
	 *  @see #getHoRevrAgent
	 */
	public void setHoRevrAgent(String value);
	
	/**
	 *  Returns the current value of the hoRevrAgent property.
	 *  @return The value of the hoRevrAgent property.
	 *  @see #setHoRevrAgent
	 */
	@MetaData (size=10)	
	public String getHoRevrAgent();
	
	/**
	 *  Sets a new value to the hoRevrProfile property.  
	 *  @param value New value for hoRevrProfile property.
	 *  @see #getHoRevrProfile
	 */
	public void setHoRevrProfile(String value);
	
	/**
	 *  Returns the current value of the hoRevrProfile property.
	 *  @return The value of the hoRevrProfile property.
	 *  @see #setHoRevrProfile
	 */
	@MetaData (size=3)	
	public String getHoRevrProfile();
	
	/**
	 *  Sets a new value to the hoRevrLevel property.  
	 *  @param value New value for hoRevrLevel property.
	 *  @see #getHoRevrLevel
	 */
	public void setHoRevrLevel(Integer value);
	
	/**
	 *  Returns the current value of the hoRevrLevel property.
	 *  @return The value of the hoRevrLevel property.
	 *  @see #setHoRevrLevel
	 */
	@MetaData (size=4)	
	public Integer getHoRevrLevel();
	
	/**
	 *  Sets a new value to the minCheckAmt property.  
	 *  @param value New value for minCheckAmt property.
	 *  @see #getMinCheckAmt
	 */
	public void setMinCheckAmt(Double value);
	
	/**
	 *  Returns the current value of the minCheckAmt property.
	 *  @return The value of the minCheckAmt property.
	 *  @see #setMinCheckAmt
	 */
	@MetaData (size=13, scale=2)
	public Double getMinCheckAmt();
	
	/**
	 *  Sets a new value to the maxAdvAmt property.  
	 *  @param value New value for maxAdvAmt property.
	 *  @see #getMaxAdvAmt
	 */
	public void setMaxAdvAmt(Double value);
	
	/**
	 *  Returns the current value of the maxAdvAmt property.
	 *  @return The value of the maxAdvAmt property.
	 *  @see #setMaxAdvAmt
	 */
	@MetaData (size=13, scale=2)
	public Double getMaxAdvAmt();
	
	/**
	 *  Sets a new value to the subRecDaysAnn property.  
	 *  @param value New value for subRecDaysAnn property.
	 *  @see #getSubRecDaysAnn
	 */
	public void setSubRecDaysAnn(Integer value);
	
	/**
	 *  Returns the current value of the subRecDaysAnn property.
	 *  @return The value of the subRecDaysAnn property.
	 *  @see #setSubRecDaysAnn
	 */
	@MetaData (size=5)	
	public Integer getSubRecDaysAnn();
	
	/**
	 *  Sets a new value to the subRecDaysLife property.  
	 *  @param value New value for subRecDaysLife property.
	 *  @see #getSubRecDaysLife
	 */
	public void setSubRecDaysLife(Integer value);
	
	/**
	 *  Returns the current value of the subRecDaysLife property.
	 *  @return The value of the subRecDaysLife property.
	 *  @see #setSubRecDaysLife
	 */
	@MetaData (size=5)	
	public Integer getSubRecDaysLife();
	
	/**
	 *  Sets a new value to the issRecDaysAnn property.  
	 *  @param value New value for issRecDaysAnn property.
	 *  @see #getIssRecDaysAnn
	 */
	public void setIssRecDaysAnn(Integer value);
	
	/**
	 *  Returns the current value of the issRecDaysAnn property.
	 *  @return The value of the issRecDaysAnn property.
	 *  @see #setIssRecDaysAnn
	 */
	@MetaData (size=5)	
	public Integer getIssRecDaysAnn();
	
	/**
	 *  Sets a new value to the issRecDaysLife property.  
	 *  @param value New value for issRecDaysLife property.
	 *  @see #getIssRecDaysLife
	 */
	public void setIssRecDaysLife(Integer value);
	
	/**
	 *  Returns the current value of the issRecDaysLife property.
	 *  @return The value of the issRecDaysLife property.
	 *  @see #setIssRecDaysLife
	 */
	@MetaData (size=5)	
	public Integer getIssRecDaysLife();
	
	/**
	 *  Sets a new value to the incrRecDays property.  
	 *  @param value New value for incrRecDays property.
	 *  @see #getIncrRecDays
	 */
	public void setIncrRecDays(Integer value);
	
	/**
	 *  Returns the current value of the incrRecDays property.
	 *  @return The value of the incrRecDays property.
	 *  @see #setIncrRecDays
	 */
	@MetaData (size=5)	
	public Integer getIncrRecDays();
	
	/**
	 *  Sets a new value to the recDtCalcInd property.  
	 *  @param value New value for recDtCalcInd property.
	 *  @see #getRecDtCalcInd
	 */
	public void setRecDtCalcInd(String value);
	
	/**
	 *  Returns the current value of the recDtCalcInd property.
	 *  @return The value of the recDtCalcInd property.
	 *  @see #setRecDtCalcInd
	 */
	@MetaData (size=1)	
	public String getRecDtCalcInd();
	
	/**
	 *  Sets a new value to the agtVerDtUseCd property.  
	 *  @param value New value for agtVerDtUseCd property.
	 *  @see #getAgtVerDtUseCd
	 */
	public void setAgtVerDtUseCd(String value);
	
	/**
	 *  Returns the current value of the agtVerDtUseCd property.
	 *  @return The value of the agtVerDtUseCd property.
	 *  @see #setAgtVerDtUseCd
	 */
	@MetaData (size=1)	
	public String getAgtVerDtUseCd();
	
	/**
	 *  Sets a new value to the histDesiredInd property.  
	 *  @param value New value for histDesiredInd property.
	 *  @see #getHistDesiredInd
	 */
	public void setHistDesiredInd(String value);
	
	/**
	 *  Returns the current value of the histDesiredInd property.
	 *  @return The value of the histDesiredInd property.
	 *  @see #setHistDesiredInd
	 */
	@MetaData (size=1)	
	public String getHistDesiredInd();
	
	/**
	 *  Sets a new value to the retJournalInd property.  
	 *  @param value New value for retJournalInd property.
	 *  @see #getRetJournalInd
	 */
	public void setRetJournalInd(String value);
	
	/**
	 *  Returns the current value of the retJournalInd property.
	 *  @return The value of the retJournalInd property.
	 *  @see #setRetJournalInd
	 */
	@MetaData (size=1)	
	public String getRetJournalInd();
	
	/**
	 *  Sets a new value to the lastChangeDtR property.  
	 *  @param value New value for lastChangeDtR property.
	 *  @see #getLastChangeDtR
	 */
	public void setLastChangeDtR(Date value);
	
	/**
	 *  Returns the current value of the lastChangeDtR property.
	 *  @return The value of the lastChangeDtR property.
	 *  @see #setLastChangeDtR
	 */
	public Date getLastChangeDtR();
	
	/**
	 *  Sets a new value to the lastChangeOper property.  
	 *  @param value New value for lastChangeOper property.
	 *  @see #getLastChangeOper
	 */
	public void setLastChangeOper(String value);
	
	/**
	 *  Returns the current value of the lastChangeOper property.
	 *  @return The value of the lastChangeOper property.
	 *  @see #setLastChangeOper
	 */
	@MetaData (size=8)	
	public String getLastChangeOper();
	
	/**
	 *  Sets a new value to the premLicValidInd property.  
	 *  @param value New value for premLicValidInd property.
	 *  @see #getPremLicValidInd
	 */
	public void setPremLicValidInd(String value);
	
	/**
	 *  Returns the current value of the premLicValidInd property.
	 *  @return The value of the premLicValidInd property.
	 *  @see #setPremLicValidInd
	 */
	@MetaData (size=1)	
	public String getPremLicValidInd();
	
	/**
	 *  Sets a new value to the timeStamp property.  
	 *  @param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value);
	
	/**
	 *  Returns the current value of the timeStamp property.
	 *  @return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	@MetaData (size=26)	
	public Timestamp getTimeStamp();
	
	/**
	 *  Sets a new value to the expPayProcInd property.  
	 *  @param value New value for expPayProcInd property.
	 *  @see #getExpPayProcInd
	 */
	public void setExpPayProcInd(String value);
	
	/**
	 *  Returns the current value of the expPayProcInd property.
	 *  @return The value of the expPayProcInd property.
	 *  @see #setExpPayProcInd
	 */
	@MetaData (size=1)	
	public String getExpPayProcInd();
	
	/**
	 *  Sets a new value to the agtDstDtUseCd property.  
	 *  @param value New value for agtDstDtUseCd property.
	 *  @see #getAgtDstDtUseCd
	 */
	public void setAgtDstDtUseCd(String value);
	
	/**
	 *  Returns the current value of the agtDstDtUseCd property.
	 *  @return The value of the agtDstDtUseCd property.
	 *  @see #setAgtDstDtUseCd
	 */
	@MetaData (size=1)	
	public String getAgtDstDtUseCd();
	
	/**
	 *  Sets a new value to the homeOffAcctId property.  
	 *  @param value New value for homeOffAcctId property.
	 *  @see #getHomeOffAcctId
	 */
	public void setHomeOffAcctId(String value);
	
	/**
	 *  Returns the current value of the homeOffAcctId property.
	 *  @return The value of the homeOffAcctId property.
	 *  @see #setHomeOffAcctId
	 */
	@MetaData (size=6)	
	public String getHomeOffAcctId();
	
	/**
	 *  Sets a new value to the earningsDirInd property.  
	 *  @param value New value for earningsDirInd property.
	 *  @see #getEarningsDirInd
	 */
	public void setEarningsDirInd(String value);
	
	/**
	 *  Returns the current value of the earningsDirInd property.
	 *  @return The value of the earningsDirInd property.
	 *  @see #setEarningsDirInd
	 */
	@MetaData (size=1)	
	public String getEarningsDirInd();
	
	/**
	 *  Sets a new value to the minAssgChkAmt property.  
	 *  @param value New value for minAssgChkAmt property.
	 *  @see #getMinAssgChkAmt
	 */
	public void setMinAssgChkAmt(Double value);
	
	/**
	 *  Returns the current value of the minAssgChkAmt property.
	 *  @return The value of the minAssgChkAmt property.
	 *  @see #setMinAssgChkAmt
	 */
	@MetaData (size=13, scale=2)
	public Double getMinAssgChkAmt();
	
	/**
	 *  Sets a new value to the minAssgEftAmt property.  
	 *  @param value New value for minAssgEftAmt property.
	 *  @see #getMinAssgEftAmt
	 */
	public void setMinAssgEftAmt(Double value);
	
	/**
	 *  Returns the current value of the minAssgEftAmt property.
	 *  @return The value of the minAssgEftAmt property.
	 *  @see #setMinAssgEftAmt
	 */
	@MetaData (size=13, scale=2)
	public Double getMinAssgEftAmt();
	
	/**
	 *  Sets a new value to the datamartInd property.  
	 *  @param value New value for datamartInd property.
	 *  @see #getDatamartInd
	 */
	public void setDatamartInd(String value);
	
	/**
	 *  Returns the current value of the datamartInd property.
	 *  @return The value of the datamartInd property.
	 *  @see #setDatamartInd
	 */
	@MetaData (size=1)	
	public String getDatamartInd();
	
	/**
	 *  Sets a new value to the dlteAftrDays property.  
	 *  @param value New value for dlteAftrDays property.
	 *  @see #getDlteAftrDays
	 */
	public void setDlteAftrDays(Integer value);
	
	/**
	 *  Returns the current value of the dlteAftrDays property.
	 *  @return The value of the dlteAftrDays property.
	 *  @see #setDlteAftrDays
	 */
	@MetaData (size=5)	
	public Integer getDlteAftrDays();
	
	/**
	 *  Sets a new value to the updateModeInd property.  
	 *  @param value New value for updateModeInd property.
	 *  @see #getUpdateModeInd
	 */
	public void setUpdateModeInd(String value);
	
	/**
	 *  Returns the current value of the updateModeInd property.
	 *  @return The value of the updateModeInd property.
	 *  @see #setUpdateModeInd
	 */
	@MetaData (size=1)	
	public String getUpdateModeInd();
	
	/**
	 *  Sets a new value to the apptInd property.  
	 *  @param value New value for apptInd property.
	 *  @see #getApptInd
	 */
	public void setApptInd(String value);
	
	/**
	 *  Returns the current value of the apptInd property.
	 *  @return The value of the apptInd property.
	 *  @see #setApptInd
	 */
	@MetaData (size=1)	
	public String getApptInd();
	

}
