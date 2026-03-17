package com.csc.fsg.life.pplus.arch.bo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* Modifications: ENH1301 */

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

@Alias("CYCLE_YEAR_ROLLOVER")
public class CycleYearRollOverModelImpl extends BaseBusinessObject implements CycleYearRollOverModel {

	private String cycleQualifier;
	private String masterCompanyCode;
	private String companyCode;
	private Date rolloverDate;
	private List<CycleYearRollOverModel> rollOverList = new ArrayList<CycleYearRollOverModel>();
	
	/**
	   Creates a new CycleYearRollOverModelImpl object.
	**/
	public CycleYearRollOverModelImpl()
	{
	}
	
	public void init(UserContext userContext) 
	        throws BusinessObjectException
	    {
	        if (isInitialized())
	        	return;
	        	
	        setUserContext(userContext);

			// Initialize all fields to their default values from AVM.
		}

	public CycleYearRollOverModelImpl(CycleYearRollOverModel model) {
		
		cycleQualifier = model.getCycleQualifier();
		masterCompanyCode = model.getMasterCompanyCode();
		companyCode = model.getCompanyCode();
		rolloverDate = model.getRolloverDate();
	}

	public String getCycleQualifier() {
		return cycleQualifier;
	}

	public void setCycleQualifier(String cycleQualifier) {
		this.cycleQualifier = cycleQualifier;
	}

	public String getMasterCompanyCode() {
		return masterCompanyCode;
	}

	public void setMasterCompanyCode(String masterCompanyCode) {
		this.masterCompanyCode = masterCompanyCode;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public Date getRolloverDate() {
		return rolloverDate;
	}

	public void setRolloverDate(Date rolloverDate) {
		this.rolloverDate = rolloverDate;
	}
	
	public List<CycleYearRollOverModel> getRollOverList() {
		return rollOverList;
	}

	public void setRollOverList(List<CycleYearRollOverModel> rollOverList) {
		this.rollOverList = rollOverList;
	}
	
	public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncycleQualifier: ");
        buf.append(cycleQualifier);
		buf.append("\nmasterCompanyCode: ");
        buf.append(masterCompanyCode);
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nrolloverDate: ");
        buf.append(rolloverDate);
        return buf.toString();
    }
}
