package com.csc.fsg.life.pplus.arch.bo;

import java.util.List;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/* Modifications: ENH1301 */

@Alias("CYCLE_ZERO_COMM_DELETE")
public class CycleZeroCommDeleteModelImpl extends BaseBusinessObject implements CycleZeroCommDeleteModel{
	
	private String masterCompanyCode;
	private String cycleQualifier;
	private String zeroCommCompanyCode;
	
	
	public CycleZeroCommDeleteModelImpl(){
		
	}
	
	public void init(UserContext userContext) throws BusinessObjectException {
		if (isInitialized())
			return;

		setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	
	public CycleZeroCommDeleteModelImpl(CycleZeroCommDeleteModel zeroCommDeleteModel) {
		masterCompanyCode = zeroCommDeleteModel.getMasterCompanyCode();
		cycleQualifier = zeroCommDeleteModel.getCycleQualifier();
		zeroCommCompanyCode=zeroCommDeleteModel.getMasterCompanyCode();
	}


	public String getMasterCompanyCode() {
		return masterCompanyCode;
	}


	public void setMasterCompanyCode(String masterCompanyCode) {
		this.masterCompanyCode = masterCompanyCode;
	}


	public String getCycleQualifier() {
		return cycleQualifier;
	}


	public void setCycleQualifier(String cycleQualifier) {
		this.cycleQualifier = cycleQualifier;
	}

	public String getZeroCommCompanyCode() {
		return zeroCommCompanyCode;
	}


	public void setZeroCommCompanyCode(String zeroCommCompanyCode) {
		this.zeroCommCompanyCode = zeroCommCompanyCode;
	}
	
	public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\nmasterCompanyCode: ");
        buf.append(masterCompanyCode);
		buf.append("\ncycleQualifier: ");
        buf.append(cycleQualifier);
        buf.append("\nzeroCommCompanyCode ");
        buf.append(zeroCommCompanyCode);
		return buf.toString();
    }


}
