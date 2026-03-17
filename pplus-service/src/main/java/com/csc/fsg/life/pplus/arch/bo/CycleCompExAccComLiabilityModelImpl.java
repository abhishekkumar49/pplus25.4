package com.csc.fsg.life.pplus.arch.bo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1301 */

@Alias("CYCLE_COMP_EX_ACC_COM_LIABILITY")
public class CycleCompExAccComLiabilityModelImpl extends BaseBusinessObject implements CycleCompExAccComLiabilityModel {

	private String masterCompanyCode;
	private String cycleQualifier;
	private String companyCD;
	private String processReqType;
	private Date processDate;
	private List<CycleCompExAccComLiabilityModel> liabilityList= new ArrayList<CycleCompExAccComLiabilityModel>();

	public CycleCompExAccComLiabilityModelImpl() {

	}

	public void init(UserContext userContext) throws BusinessObjectException {
		if (isInitialized())
			return;

		setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	public CycleCompExAccComLiabilityModelImpl(CycleCompExAccComLiabilityModel cycleExAc) {
		cycleQualifier = cycleExAc.getCycleQualifier();
		masterCompanyCode = cycleExAc.getMasterCompanyCode();
		companyCD = cycleExAc.getCompanyCD();
		processDate = cycleExAc.getProcessDate();
		processReqType = cycleExAc.getProcessReqType();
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

	public String getCompanyCD() {
		return companyCD;
	}

	public void setCompanyCD(String companyCD) {
		this.companyCD = companyCD;
	}

	public String getProcessReqType() {
		return processReqType;
	}

	public void setProcessReqType(String processReqType) {
		this.processReqType = processReqType;
	}

	public Date getProcessDate() {
		return processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}
	
	public List<CycleCompExAccComLiabilityModel> getLiabilityList() {
		return liabilityList;
	}

	public void setLiabilityList(List<CycleCompExAccComLiabilityModel> liabilityList) {
		this.liabilityList = liabilityList;
	}

	public String toString() {
		StringBuffer buf = new StringBuffer();
		buf.append("\ncycleQualifier: ");
		buf.append(cycleQualifier);
		buf.append("\nmasterCompanyCode: ");
		buf.append(masterCompanyCode);
		buf.append("\ncompanyCD: ");
		buf.append(companyCD);
		buf.append("\nprocessDate: ");
		buf.append(processDate);
		buf.append("\nprocessReqType: ");
		buf.append(processReqType);
		return buf.toString();
	}
}