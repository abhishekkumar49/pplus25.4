package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1319 */

@Alias("AGTECM")
public class AgtecmModelImpl extends BaseBusinessObject implements AgtecmModel {

	private String companyCode;
	private String agentId;
	private Date startDate;
	private String clearingHouseName;
	private String tradePartnerIdNumber;
	private Date endDate;
	private Date currentdate;

	@Override
	public void init(UserContext userContext) throws BusinessObjectException {
		if (isInitialized())
			return;

		setUserContext(userContext);
	}

	public AgtecmModelImpl() {
	}

	public AgtecmModelImpl(AgtecmModel agtecmModel) {
		companyCode = agtecmModel.getCompanyCode();
		agentId = agtecmModel.getAgentId();
		startDate = agtecmModel.getStartDate();
		clearingHouseName = agtecmModel.getClearingHouseName();
		tradePartnerIdNumber = agtecmModel.getTradePartnerIdNumber();
		endDate = agtecmModel.getEndDate();
		currentdate = agtecmModel.getCurrentdate();
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public String getClearingHouseName() {
		return clearingHouseName;
	}

	public void setClearingHouseName(String clearingHouseName) {
		this.clearingHouseName = clearingHouseName;
	}

	public String getTradePartnerIdNumber() {
		return tradePartnerIdNumber;
	}

	public void setTradePartnerIdNumber(String tradePartnerIdNumber) {
		this.tradePartnerIdNumber = tradePartnerIdNumber;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public Date getCurrentdate() {
		return currentdate;
	}

	public void setCurrentdate(Date currentdate) {
		this.currentdate = currentdate;
	}

	/**
	 * Dumps model class to a string.
	 **/
	public String toString() {
		StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
		buf.append(companyCode);
		buf.append("\nagentId: ");
		buf.append(agentId);
		buf.append("\nstartDate: ");
		buf.append(startDate);
		buf.append("\nclearingHouseName: ");
		buf.append(clearingHouseName);
		buf.append("\ntradePartnerIdNumber: ");
		buf.append(tradePartnerIdNumber);
		buf.append("\nendDate: ");
		buf.append(endDate);
		buf.append("\ncurrentdate: ");
		buf.append(currentdate);
		return buf.toString();
	}

}
