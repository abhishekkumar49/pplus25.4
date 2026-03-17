package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1301 */

@Alias("CYCLE_PEND_PAY_PURGE")
public class CyclePendPayPurgeModelImpl extends BaseBusinessObject implements CyclePendPayPurgeModel {

	private String cycleQualifier;
	private String masterCompanyCode;
	private String pendPayCompanyCode;
	private Date purgeDate;

	/**
	 * Creates a new CyclePendPayPurgeModelImpl object.
	 **/
	public CyclePendPayPurgeModelImpl() {
	}

	public void init(UserContext userContext) throws BusinessObjectException {
		if (isInitialized())
			return;

		setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	public CyclePendPayPurgeModelImpl(CyclePendPayPurgeModel model) {

		cycleQualifier = model.getCycleQualifier();
		masterCompanyCode = model.getMasterCompanyCode();
		pendPayCompanyCode = model.getPendPayCompanyCode();
		purgeDate = model.getPurgeDate();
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

	public String getPendPayCompanyCode() {
		return pendPayCompanyCode;
	}

	public void setPendPayCompanyCode(String pendPayCompanyCode) {
		this.pendPayCompanyCode = pendPayCompanyCode;
	}

	public Date getPurgeDate() {
		return purgeDate;
	}

	public void setPurgeDate(Date purgeDate) {
		this.purgeDate = purgeDate;
	}

	public String toString() {
		StringBuffer buf = new StringBuffer();
		buf.append("\ncycleQualifier: ");
		buf.append(cycleQualifier);
		buf.append("\nmasterCompanyCode: ");
		buf.append(masterCompanyCode);
		buf.append("\npendPayCompanyCode: ");
		buf.append(pendPayCompanyCode);
		buf.append("\npurgeDate: ");
		buf.append(purgeDate);
		return buf.toString();
	}
}
