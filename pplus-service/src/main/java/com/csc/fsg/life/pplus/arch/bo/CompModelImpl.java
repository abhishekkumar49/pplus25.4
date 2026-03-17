package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1154, T0199 ENH1148*/

/**
   Data transfer class that represents data in the COMP table.
**/
@Alias("COMP")
public class CompModelImpl 
	extends BaseBusinessObject
	implements CompModel
{

	private String companyCd;
	private String companyNm;
	private String address1;
	private String address2;
	private String address3;
	private String address4;
	private String address5;
	private String zipCdPref;
	private String zipCdSuff;
	private String countryCd;
	private String companyTaxId;
	private String companyTaxInd;
	private String hoAgentId;
	private String hoAgentProfile;
	private String hoRevrAgent;
	private String hoRevrProfile;
	private Integer hoRevrLevel;
	private Double minCheckAmt;
	private Double maxAdvAmt;
	private Integer subRecDaysAnn;
	private Integer subRecDaysLife;
	private Integer issRecDaysAnn;
	private Integer issRecDaysLife;
	private Integer incrRecDays;
	private String recDtCalcInd;
	private String agtVerDtUseCd;
	private String histDesiredInd;
	private String retJournalInd;
	private Date lastChangeDtR;
	private String lastChangeOper;
	private String premLicValidInd;
	private Timestamp timeStamp;
	private String expPayProcInd;
	private String agtDstDtUseCd;
	private String homeOffAcctId;
	private String earningsDirInd;
	private Double minAssgChkAmt;
	private Double minAssgEftAmt;
	private String datamartInd;
	private Integer dlteAftrDays;
	private String updateModeInd;
	private String apptInd;
	private int lastUsedDebtMgmtGrpNum;

	/**
	   Creates a new CompModelImpl object.
	**/
	public CompModelImpl()
	{
	}

	/**
	   Creates this object and initializes all fields
	   and sub-objects with default values.   In addition, initializes 
	   the user context.
	   @param userContext the user context.
	   @throws BusinessObjectException If there is an initialization problem.
	**/
    public void init(UserContext userContext) 
        throws BusinessObjectException
    {
        if (isInitialized())
        	return;
        	
        setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	/**
	   Creates a new CompModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public CompModelImpl(CompModel model)
	{
		companyCd = model.getCompanyCd();
		companyNm = model.getCompanyNm();
		address1 = model.getAddress1();
		address2 = model.getAddress2();
		address3 = model.getAddress3();
		address4 = model.getAddress4();
		address5 = model.getAddress5();
		zipCdPref = model.getZipCdPref();
		zipCdSuff = model.getZipCdSuff();
		countryCd = model.getCountryCd();
		companyTaxId = model.getCompanyTaxId();
		companyTaxInd = model.getCompanyTaxInd();
		hoAgentId = model.getHoAgentId();
		hoAgentProfile = model.getHoAgentProfile();
		hoRevrAgent = model.getHoRevrAgent();
		hoRevrProfile = model.getHoRevrProfile();
		hoRevrLevel = model.getHoRevrLevel();
		minCheckAmt = model.getMinCheckAmt();
		maxAdvAmt = model.getMaxAdvAmt();
		subRecDaysAnn = model.getSubRecDaysAnn();
		subRecDaysLife = model.getSubRecDaysLife();
		issRecDaysAnn = model.getIssRecDaysAnn();
		issRecDaysLife = model.getIssRecDaysLife();
		incrRecDays = model.getIncrRecDays();
		recDtCalcInd = model.getRecDtCalcInd();
		agtVerDtUseCd = model.getAgtVerDtUseCd();
		histDesiredInd = model.getHistDesiredInd();
		retJournalInd = model.getRetJournalInd();
		lastChangeDtR = model.getLastChangeDtR();
		lastChangeOper = model.getLastChangeOper();
		premLicValidInd = model.getPremLicValidInd();
		timeStamp = model.getTimeStamp();
		expPayProcInd = model.getExpPayProcInd();
		agtDstDtUseCd = model.getAgtDstDtUseCd();
		homeOffAcctId = model.getHomeOffAcctId();
		earningsDirInd = model.getEarningsDirInd();
		minAssgChkAmt = model.getMinAssgChkAmt();
		minAssgEftAmt = model.getMinAssgEftAmt();
		datamartInd = model.getDatamartInd();
		dlteAftrDays = model.getDlteAftrDays();
		updateModeInd = model.getUpdateModeInd();
		apptInd = model.getApptInd();
		lastUsedDebtMgmtGrpNum = model.getLastUsedDebtMgmtGrpNum();
	}

	/**
	 *  Sets a new value to the companyCd property.
	 *	@param value New value for companyCd property.
	 *  @see #getCompanyCd
	 */
	public void setCompanyCd(String value)
	{
		this.companyCd = value;
	}

	/**
	 *  Returns the current value of the lastUsedDebtMgmtGrpNum property.
	 *  @return The value of the lastUsedDebtMgmtGrpNum property.
	 *  @see #setLastUsedDebtMgmtGrpNum
	 */
	public int getLastUsedDebtMgmtGrpNum() {
		return lastUsedDebtMgmtGrpNum;
	}
	
	/**
	 *  Sets a new value to the lastUsedDebtMgmtGrpNum property.  
	 *  @param value New value for lastUsedDebtMgmtGrpNum property.
	 *  @see #getLastUsedDebtMgmtGrpNum
	 */
	public void setLastUsedDebtMgmtGrpNum(int lastUsedDebtMgmtGrpNum) {
		this.lastUsedDebtMgmtGrpNum = lastUsedDebtMgmtGrpNum;
	}
	
	/**
	 * Returns the current value of the companyCd property.
	 * #renderdoc($columnData)
	 * 
	 * @return The value of the companyCd property.
	 * @see #setCompanyCd
	 */
	public String getCompanyCd() {
		return this.companyCd;
	}

	/**
	 * Sets a new value to the companyNm property.
	 * 
	 * @param value
	 *            New value for companyNm property.
	 * @see #getCompanyNm
	 */
	public void setCompanyNm(String value)
	{
		this.companyNm = value;
	}

	/**
	 *  Returns the current value of the companyNm property.
#renderdoc($columnData)
	 *	@return The value of the companyNm property.
	 *  @see #setCompanyNm
	 */
	public String getCompanyNm()
	{
		return this.companyNm;
	}	
	
	/**
	 *  Sets a new value to the address1 property.
	 *	@param value New value for address1 property.
	 *  @see #getAddress1
	 */
	public void setAddress1(String value)
	{
		this.address1 = value;
	}

	/**
	 *  Returns the current value of the address1 property.
#renderdoc($columnData)
	 *	@return The value of the address1 property.
	 *  @see #setAddress1
	 */
	public String getAddress1()
	{
		return this.address1;
	}	
	
	/**
	 *  Sets a new value to the address2 property.
	 *	@param value New value for address2 property.
	 *  @see #getAddress2
	 */
	public void setAddress2(String value)
	{
		this.address2 = value;
	}

	/**
	 *  Returns the current value of the address2 property.
#renderdoc($columnData)
	 *	@return The value of the address2 property.
	 *  @see #setAddress2
	 */
	public String getAddress2()
	{
		return this.address2;
	}	
	
	/**
	 *  Sets a new value to the address3 property.
	 *	@param value New value for address3 property.
	 *  @see #getAddress3
	 */
	public void setAddress3(String value)
	{
		this.address3 = value;
	}

	/**
	 *  Returns the current value of the address3 property.
#renderdoc($columnData)
	 *	@return The value of the address3 property.
	 *  @see #setAddress3
	 */
	public String getAddress3()
	{
		return this.address3;
	}	
	
	/**
	 *  Sets a new value to the address4 property.
	 *	@param value New value for address4 property.
	 *  @see #getAddress4
	 */
	public void setAddress4(String value)
	{
		this.address4 = value;
	}

	/**
	 *  Returns the current value of the address4 property.
#renderdoc($columnData)
	 *	@return The value of the address4 property.
	 *  @see #setAddress4
	 */
	public String getAddress4()
	{
		return this.address4;
	}	
	
	/**
	 *  Sets a new value to the address5 property.
	 *	@param value New value for address5 property.
	 *  @see #getAddress5
	 */
	public void setAddress5(String value)
	{
		this.address5 = value;
	}

	/**
	 *  Returns the current value of the address5 property.
#renderdoc($columnData)
	 *	@return The value of the address5 property.
	 *  @see #setAddress5
	 */
	public String getAddress5()
	{
		return this.address5;
	}	
	
	/**
	 *  Sets a new value to the zipCdPref property.
	 *	@param value New value for zipCdPref property.
	 *  @see #getZipCdPref
	 */
	public void setZipCdPref(String value)
	{
		this.zipCdPref = value;
	}

	/**
	 *  Returns the current value of the zipCdPref property.
#renderdoc($columnData)
	 *	@return The value of the zipCdPref property.
	 *  @see #setZipCdPref
	 */
	public String getZipCdPref()
	{
		return this.zipCdPref;
	}	
	
	/**
	 *  Sets a new value to the zipCdSuff property.
	 *	@param value New value for zipCdSuff property.
	 *  @see #getZipCdSuff
	 */
	public void setZipCdSuff(String value)
	{
		this.zipCdSuff = value;
	}

	/**
	 *  Returns the current value of the zipCdSuff property.
#renderdoc($columnData)
	 *	@return The value of the zipCdSuff property.
	 *  @see #setZipCdSuff
	 */
	public String getZipCdSuff()
	{
		return this.zipCdSuff;
	}	
	
	/**
	 *  Sets a new value to the countryCd property.
	 *	@param value New value for countryCd property.
	 *  @see #getCountryCd
	 */
	public void setCountryCd(String value)
	{
		this.countryCd = value;
	}

	/**
	 *  Returns the current value of the countryCd property.
#renderdoc($columnData)
	 *	@return The value of the countryCd property.
	 *  @see #setCountryCd
	 */
	public String getCountryCd()
	{
		return this.countryCd;
	}	
	
	/**
	 *  Sets a new value to the companyTaxId property.
	 *	@param value New value for companyTaxId property.
	 *  @see #getCompanyTaxId
	 */
	public void setCompanyTaxId(String value)
	{
		this.companyTaxId = value;
	}

	/**
	 *  Returns the current value of the companyTaxId property.
#renderdoc($columnData)
	 *	@return The value of the companyTaxId property.
	 *  @see #setCompanyTaxId
	 */
	public String getCompanyTaxId()
	{
		return this.companyTaxId;
	}	
	
	/**
	 *  Sets a new value to the companyTaxInd property.
	 *	@param value New value for companyTaxInd property.
	 *  @see #getCompanyTaxInd
	 */
	public void setCompanyTaxInd(String value)
	{
		this.companyTaxInd = value;
	}

	/**
	 *  Returns the current value of the companyTaxInd property.
#renderdoc($columnData)
	 *	@return The value of the companyTaxInd property.
	 *  @see #setCompanyTaxInd
	 */
	public String getCompanyTaxInd()
	{
		return this.companyTaxInd;
	}	
	
	/**
	 *  Sets a new value to the hoAgentId property.
	 *	@param value New value for hoAgentId property.
	 *  @see #getHoAgentId
	 */
	public void setHoAgentId(String value)
	{
		this.hoAgentId = value;
	}

	/**
	 *  Returns the current value of the hoAgentId property.
#renderdoc($columnData)
	 *	@return The value of the hoAgentId property.
	 *  @see #setHoAgentId
	 */
	public String getHoAgentId()
	{
		return this.hoAgentId;
	}	
	
	/**
	 *  Sets a new value to the hoAgentProfile property.
	 *	@param value New value for hoAgentProfile property.
	 *  @see #getHoAgentProfile
	 */
	public void setHoAgentProfile(String value)
	{
		this.hoAgentProfile = value;
	}

	/**
	 *  Returns the current value of the hoAgentProfile property.
#renderdoc($columnData)
	 *	@return The value of the hoAgentProfile property.
	 *  @see #setHoAgentProfile
	 */
	public String getHoAgentProfile()
	{
		return this.hoAgentProfile;
	}	
	
	/**
	 *  Sets a new value to the hoRevrAgent property.
	 *	@param value New value for hoRevrAgent property.
	 *  @see #getHoRevrAgent
	 */
	public void setHoRevrAgent(String value)
	{
		this.hoRevrAgent = value;
	}

	/**
	 *  Returns the current value of the hoRevrAgent property.
#renderdoc($columnData)
	 *	@return The value of the hoRevrAgent property.
	 *  @see #setHoRevrAgent
	 */
	public String getHoRevrAgent()
	{
		return this.hoRevrAgent;
	}	
	
	/**
	 *  Sets a new value to the hoRevrProfile property.
	 *	@param value New value for hoRevrProfile property.
	 *  @see #getHoRevrProfile
	 */
	public void setHoRevrProfile(String value)
	{
		this.hoRevrProfile = value;
	}

	/**
	 *  Returns the current value of the hoRevrProfile property.
#renderdoc($columnData)
	 *	@return The value of the hoRevrProfile property.
	 *  @see #setHoRevrProfile
	 */
	public String getHoRevrProfile()
	{
		return this.hoRevrProfile;
	}	
	
	/**
	 *  Sets a new value to the hoRevrLevel property.
	 *	@param value New value for hoRevrLevel property.
	 *  @see #getHoRevrLevel
	 */
	public void setHoRevrLevel(Integer value)
	{
		this.hoRevrLevel = value;
	}

	/**
	 *  Returns the current value of the hoRevrLevel property.
#renderdoc($columnData)
	 *	@return The value of the hoRevrLevel property.
	 *  @see #setHoRevrLevel
	 */
	public Integer getHoRevrLevel()
	{
		return this.hoRevrLevel;
	}	
	
	/**
	 *  Sets a new value to the minCheckAmt property.
	 *	@param value New value for minCheckAmt property.
	 *  @see #getMinCheckAmt
	 */
	public void setMinCheckAmt(Double value)
	{
		this.minCheckAmt = value;
	}

	/**
	 *  Returns the current value of the minCheckAmt property.
#renderdoc($columnData)
	 *	@return The value of the minCheckAmt property.
	 *  @see #setMinCheckAmt
	 */
	public Double getMinCheckAmt()
	{
		return this.minCheckAmt;
	}	
	
	/**
	 *  Sets a new value to the maxAdvAmt property.
	 *	@param value New value for maxAdvAmt property.
	 *  @see #getMaxAdvAmt
	 */
	public void setMaxAdvAmt(Double value)
	{
		this.maxAdvAmt = value;
	}

	/**
	 *  Returns the current value of the maxAdvAmt property.
#renderdoc($columnData)
	 *	@return The value of the maxAdvAmt property.
	 *  @see #setMaxAdvAmt
	 */
	public Double getMaxAdvAmt()
	{
		return this.maxAdvAmt;
	}	
	
	/**
	 *  Sets a new value to the subRecDaysAnn property.
	 *	@param value New value for subRecDaysAnn property.
	 *  @see #getSubRecDaysAnn
	 */
	public void setSubRecDaysAnn(Integer value)
	{
		this.subRecDaysAnn = value;
	}

	/**
	 *  Returns the current value of the subRecDaysAnn property.
#renderdoc($columnData)
	 *	@return The value of the subRecDaysAnn property.
	 *  @see #setSubRecDaysAnn
	 */
	public Integer getSubRecDaysAnn()
	{
		return this.subRecDaysAnn;
	}	
	
	/**
	 *  Sets a new value to the subRecDaysLife property.
	 *	@param value New value for subRecDaysLife property.
	 *  @see #getSubRecDaysLife
	 */
	public void setSubRecDaysLife(Integer value)
	{
		this.subRecDaysLife = value;
	}

	/**
	 *  Returns the current value of the subRecDaysLife property.
#renderdoc($columnData)
	 *	@return The value of the subRecDaysLife property.
	 *  @see #setSubRecDaysLife
	 */
	public Integer getSubRecDaysLife()
	{
		return this.subRecDaysLife;
	}	
	
	/**
	 *  Sets a new value to the issRecDaysAnn property.
	 *	@param value New value for issRecDaysAnn property.
	 *  @see #getIssRecDaysAnn
	 */
	public void setIssRecDaysAnn(Integer value)
	{
		this.issRecDaysAnn = value;
	}

	/**
	 *  Returns the current value of the issRecDaysAnn property.
#renderdoc($columnData)
	 *	@return The value of the issRecDaysAnn property.
	 *  @see #setIssRecDaysAnn
	 */
	public Integer getIssRecDaysAnn()
	{
		return this.issRecDaysAnn;
	}	
	
	/**
	 *  Sets a new value to the issRecDaysLife property.
	 *	@param value New value for issRecDaysLife property.
	 *  @see #getIssRecDaysLife
	 */
	public void setIssRecDaysLife(Integer value)
	{
		this.issRecDaysLife = value;
	}

	/**
	 *  Returns the current value of the issRecDaysLife property.
#renderdoc($columnData)
	 *	@return The value of the issRecDaysLife property.
	 *  @see #setIssRecDaysLife
	 */
	public Integer getIssRecDaysLife()
	{
		return this.issRecDaysLife;
	}	
	
	/**
	 *  Sets a new value to the incrRecDays property.
	 *	@param value New value for incrRecDays property.
	 *  @see #getIncrRecDays
	 */
	public void setIncrRecDays(Integer value)
	{
		this.incrRecDays = value;
	}

	/**
	 *  Returns the current value of the incrRecDays property.
#renderdoc($columnData)
	 *	@return The value of the incrRecDays property.
	 *  @see #setIncrRecDays
	 */
	public Integer getIncrRecDays()
	{
		return this.incrRecDays;
	}	
	
	/**
	 *  Sets a new value to the recDtCalcInd property.
	 *	@param value New value for recDtCalcInd property.
	 *  @see #getRecDtCalcInd
	 */
	public void setRecDtCalcInd(String value)
	{
		this.recDtCalcInd = value;
	}

	/**
	 *  Returns the current value of the recDtCalcInd property.
#renderdoc($columnData)
	 *	@return The value of the recDtCalcInd property.
	 *  @see #setRecDtCalcInd
	 */
	public String getRecDtCalcInd()
	{
		return this.recDtCalcInd;
	}	
	
	/**
	 *  Sets a new value to the agtVerDtUseCd property.
	 *	@param value New value for agtVerDtUseCd property.
	 *  @see #getAgtVerDtUseCd
	 */
	public void setAgtVerDtUseCd(String value)
	{
		this.agtVerDtUseCd = value;
	}

	/**
	 *  Returns the current value of the agtVerDtUseCd property.
#renderdoc($columnData)
	 *	@return The value of the agtVerDtUseCd property.
	 *  @see #setAgtVerDtUseCd
	 */
	public String getAgtVerDtUseCd()
	{
		return this.agtVerDtUseCd;
	}	
	
	/**
	 *  Sets a new value to the histDesiredInd property.
	 *	@param value New value for histDesiredInd property.
	 *  @see #getHistDesiredInd
	 */
	public void setHistDesiredInd(String value)
	{
		this.histDesiredInd = value;
	}

	/**
	 *  Returns the current value of the histDesiredInd property.
#renderdoc($columnData)
	 *	@return The value of the histDesiredInd property.
	 *  @see #setHistDesiredInd
	 */
	public String getHistDesiredInd()
	{
		return this.histDesiredInd;
	}	
	
	/**
	 *  Sets a new value to the retJournalInd property.
	 *	@param value New value for retJournalInd property.
	 *  @see #getRetJournalInd
	 */
	public void setRetJournalInd(String value)
	{
		this.retJournalInd = value;
	}

	/**
	 *  Returns the current value of the retJournalInd property.
#renderdoc($columnData)
	 *	@return The value of the retJournalInd property.
	 *  @see #setRetJournalInd
	 */
	public String getRetJournalInd()
	{
		return this.retJournalInd;
	}	
	
	/**
	 *  Sets a new value to the lastChangeDtR property.
	 *	@param value New value for lastChangeDtR property.
	 *  @see #getLastChangeDtR
	 */
	public void setLastChangeDtR(Date value)
	{
		this.lastChangeDtR = value;
	}

	/**
	 *  Returns the current value of the lastChangeDtR property.
#renderdoc($columnData)
	 *	@return The value of the lastChangeDtR property.
	 *  @see #setLastChangeDtR
	 */
	public Date getLastChangeDtR()
	{
		return this.lastChangeDtR;
	}	
	
	/**
	 *  Sets a new value to the lastChangeOper property.
	 *	@param value New value for lastChangeOper property.
	 *  @see #getLastChangeOper
	 */
	public void setLastChangeOper(String value)
	{
		this.lastChangeOper = value;
	}

	/**
	 *  Returns the current value of the lastChangeOper property.
#renderdoc($columnData)
	 *	@return The value of the lastChangeOper property.
	 *  @see #setLastChangeOper
	 */
	public String getLastChangeOper()
	{
		return this.lastChangeOper;
	}	
	
	/**
	 *  Sets a new value to the premLicValidInd property.
	 *	@param value New value for premLicValidInd property.
	 *  @see #getPremLicValidInd
	 */
	public void setPremLicValidInd(String value)
	{
		this.premLicValidInd = value;
	}

	/**
	 *  Returns the current value of the premLicValidInd property.
#renderdoc($columnData)
	 *	@return The value of the premLicValidInd property.
	 *  @see #setPremLicValidInd
	 */
	public String getPremLicValidInd()
	{
		return this.premLicValidInd;
	}	
	
	/**
	 *  Sets a new value to the timeStamp property.
	 *	@param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value)
	{
		this.timeStamp = value;
	}

	/**
	 *  Returns the current value of the timeStamp property.
#renderdoc($columnData)
	 *	@return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	public Timestamp getTimeStamp()
	{
		return this.timeStamp;
	}	
	
	/**
	 *  Sets a new value to the expPayProcInd property.
	 *	@param value New value for expPayProcInd property.
	 *  @see #getExpPayProcInd
	 */
	public void setExpPayProcInd(String value)
	{
		this.expPayProcInd = value;
	}

	/**
	 *  Returns the current value of the expPayProcInd property.
#renderdoc($columnData)
	 *	@return The value of the expPayProcInd property.
	 *  @see #setExpPayProcInd
	 */
	public String getExpPayProcInd()
	{
		return this.expPayProcInd;
	}	
	
	/**
	 *  Sets a new value to the agtDstDtUseCd property.
	 *	@param value New value for agtDstDtUseCd property.
	 *  @see #getAgtDstDtUseCd
	 */
	public void setAgtDstDtUseCd(String value)
	{
		this.agtDstDtUseCd = value;
	}

	/**
	 *  Returns the current value of the agtDstDtUseCd property.
#renderdoc($columnData)
	 *	@return The value of the agtDstDtUseCd property.
	 *  @see #setAgtDstDtUseCd
	 */
	public String getAgtDstDtUseCd()
	{
		return this.agtDstDtUseCd;
	}	
	
	/**
	 *  Sets a new value to the homeOffAcctId property.
	 *	@param value New value for homeOffAcctId property.
	 *  @see #getHomeOffAcctId
	 */
	public void setHomeOffAcctId(String value)
	{
		this.homeOffAcctId = value;
	}

	/**
	 *  Returns the current value of the homeOffAcctId property.
#renderdoc($columnData)
	 *	@return The value of the homeOffAcctId property.
	 *  @see #setHomeOffAcctId
	 */
	public String getHomeOffAcctId()
	{
		return this.homeOffAcctId;
	}	
	
	/**
	 *  Sets a new value to the earningsDirInd property.
	 *	@param value New value for earningsDirInd property.
	 *  @see #getEarningsDirInd
	 */
	public void setEarningsDirInd(String value)
	{
		this.earningsDirInd = value;
	}

	/**
	 *  Returns the current value of the earningsDirInd property.
#renderdoc($columnData)
	 *	@return The value of the earningsDirInd property.
	 *  @see #setEarningsDirInd
	 */
	public String getEarningsDirInd()
	{
		return this.earningsDirInd;
	}	
	
	/**
	 *  Sets a new value to the minAssgChkAmt property.
	 *	@param value New value for minAssgChkAmt property.
	 *  @see #getMinAssgChkAmt
	 */
	public void setMinAssgChkAmt(Double value)
	{
		this.minAssgChkAmt = value;
	}

	/**
	 *  Returns the current value of the minAssgChkAmt property.
#renderdoc($columnData)
	 *	@return The value of the minAssgChkAmt property.
	 *  @see #setMinAssgChkAmt
	 */
	public Double getMinAssgChkAmt()
	{
		return this.minAssgChkAmt;
	}	
	
	/**
	 *  Sets a new value to the minAssgEftAmt property.
	 *	@param value New value for minAssgEftAmt property.
	 *  @see #getMinAssgEftAmt
	 */
	public void setMinAssgEftAmt(Double value)
	{
		this.minAssgEftAmt = value;
	}

	/**
	 *  Returns the current value of the minAssgEftAmt property.
#renderdoc($columnData)
	 *	@return The value of the minAssgEftAmt property.
	 *  @see #setMinAssgEftAmt
	 */
	public Double getMinAssgEftAmt()
	{
		return this.minAssgEftAmt;
	}	
	
	/**
	 *  Sets a new value to the datamartInd property.
	 *	@param value New value for datamartInd property.
	 *  @see #getDatamartInd
	 */
	public void setDatamartInd(String value)
	{
		this.datamartInd = value;
	}

	/**
	 *  Returns the current value of the datamartInd property.
#renderdoc($columnData)
	 *	@return The value of the datamartInd property.
	 *  @see #setDatamartInd
	 */
	public String getDatamartInd()
	{
		return this.datamartInd;
	}	
	
	/**
	 *  Sets a new value to the dlteAftrDays property.
	 *	@param value New value for dlteAftrDays property.
	 *  @see #getDlteAftrDays
	 */
	public void setDlteAftrDays(Integer value)
	{
		this.dlteAftrDays = value;
	}

	/**
	 *  Returns the current value of the dlteAftrDays property.
#renderdoc($columnData)
	 *	@return The value of the dlteAftrDays property.
	 *  @see #setDlteAftrDays
	 */
	public Integer getDlteAftrDays()
	{
		return this.dlteAftrDays;
	}	
	
	/**
	 *  Sets a new value to the updateModeInd property.
	 *	@param value New value for updateModeInd property.
	 *  @see #getUpdateModeInd
	 */
	public void setUpdateModeInd(String value)
	{
		this.updateModeInd = value;
	}

	/**
	 *  Returns the current value of the updateModeInd property.
#renderdoc($columnData)
	 *	@return The value of the updateModeInd property.
	 *  @see #setUpdateModeInd
	 */
	public String getUpdateModeInd()
	{
		return this.updateModeInd;
	}
	
	/**
	 *  Sets a new value to the apptInd property.
	 *	@param value New value for apptInd property.
	 *  @see #getApptInd
	 */
	public void setApptInd(String value)
	{
		this.apptInd = value;
	}

	/**
	 *  Returns the current value of the apptInd property.
#renderdoc($columnData)
	 *	@return The value of the apptInd property.
	 *  @see #setApptInd
	 */
	public String getApptInd()
	{
		return this.apptInd;
	}
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCd: ");
        buf.append(companyCd);
		buf.append("\ncompanyNm: ");
        buf.append(companyNm);
		buf.append("\naddress1: ");
        buf.append(address1);
		buf.append("\naddress2: ");
        buf.append(address2);
		buf.append("\naddress3: ");
        buf.append(address3);
		buf.append("\naddress4: ");
        buf.append(address4);
		buf.append("\naddress5: ");
        buf.append(address5);
		buf.append("\nzipCdPref: ");
        buf.append(zipCdPref);
		buf.append("\nzipCdSuff: ");
        buf.append(zipCdSuff);
		buf.append("\ncountryCd: ");
        buf.append(countryCd);
		buf.append("\ncompanyTaxId: ");
        buf.append(companyTaxId);
		buf.append("\ncompanyTaxInd: ");
        buf.append(companyTaxInd);
		buf.append("\nhoAgentId: ");
        buf.append(hoAgentId);
		buf.append("\nhoAgentProfile: ");
        buf.append(hoAgentProfile);
		buf.append("\nhoRevrAgent: ");
        buf.append(hoRevrAgent);
		buf.append("\nhoRevrProfile: ");
        buf.append(hoRevrProfile);
		buf.append("\nhoRevrLevel: ");
        buf.append(hoRevrLevel);
		buf.append("\nminCheckAmt: ");
        buf.append(minCheckAmt);
		buf.append("\nmaxAdvAmt: ");
        buf.append(maxAdvAmt);
		buf.append("\nsubRecDaysAnn: ");
        buf.append(subRecDaysAnn);
		buf.append("\nsubRecDaysLife: ");
        buf.append(subRecDaysLife);
		buf.append("\nissRecDaysAnn: ");
        buf.append(issRecDaysAnn);
		buf.append("\nissRecDaysLife: ");
        buf.append(issRecDaysLife);
		buf.append("\nincrRecDays: ");
        buf.append(incrRecDays);
		buf.append("\nrecDtCalcInd: ");
        buf.append(recDtCalcInd);
		buf.append("\nagtVerDtUseCd: ");
        buf.append(agtVerDtUseCd);
		buf.append("\nhistDesiredInd: ");
        buf.append(histDesiredInd);
		buf.append("\nretJournalInd: ");
        buf.append(retJournalInd);
		buf.append("\nlastChangeDtR: ");
        buf.append(lastChangeDtR);
		buf.append("\nlastChangeOper: ");
        buf.append(lastChangeOper);
		buf.append("\npremLicValidInd: ");
        buf.append(premLicValidInd);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
		buf.append("\nexpPayProcInd: ");
        buf.append(expPayProcInd);
		buf.append("\nagtDstDtUseCd: ");
        buf.append(agtDstDtUseCd);
		buf.append("\nhomeOffAcctId: ");
        buf.append(homeOffAcctId);
		buf.append("\nearningsDirInd: ");
        buf.append(earningsDirInd);
		buf.append("\nminAssgChkAmt: ");
        buf.append(minAssgChkAmt);
		buf.append("\nminAssgEftAmt: ");
        buf.append(minAssgEftAmt);
		buf.append("\ndatamartInd: ");
        buf.append(datamartInd);
		buf.append("\ndlteAftrDays: ");
        buf.append(dlteAftrDays);
		buf.append("\nupdateModeInd: ");
        buf.append(updateModeInd);
        buf.append("\napptInd: ");
        buf.append(apptInd);
        return buf.toString();
    }
}
