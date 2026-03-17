package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1148, PPLUSDEV-8502, PPLUSDEV-8588 */

@Alias("APR_APRPF")
public class AprAprpfModelImpl extends BaseBusinessObject implements AprAprpfModel {

	private String companyCode;
	private String producerId;
	private String taxId;
	private String debtManagementGroup;
	private String debtManagementGroupName;
	private String primaryBalance;
	private Date deficitBalanceBegan;
	private boolean producerSelected;
	private String payFrequency;
	private Date nextPayDate;
	private String netPendPayBal;
	
	/**
	 * Creates a new AprAprpfModelImpl object.
	 **/
	public AprAprpfModelImpl() {
	}

	/**
	 * Creates this object and initializes all fields and sub-objects with
	 * default values. In addition, initializes the user context.
	 * 
	 * @param userContext
	 *            the user context.
	 * @throws BusinessObjectException
	 *             If there is an initialization problem.
	 **/
	public void init(UserContext userContext) throws BusinessObjectException {
		if (isInitialized())
			return;

		setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	/**
	 * Creates a new AprAprpfModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *            the model object to copy.
	 **/
	public AprAprpfModelImpl(AprAprpfModel model) {
		producerSelected = model.isProducerSelected();
		companyCode = model.getCompanyCode();
		producerId = model.getProducerId();
		taxId = model.getTaxId();
		debtManagementGroup = model.getDebtManagementGroup();
		debtManagementGroupName = model.getDebtManagementGroupName();
		primaryBalance = model.getPrimaryBalance();
		deficitBalanceBegan = model.getDeficitBalanceBegan();
		payFrequency=model.getPayFrequency();
		nextPayDate=model.getNextPayDate();
		netPendPayBal=model.getNetPendPayBal();
	}
	
	
	public String getDebtManagementGroup() {
		return debtManagementGroup;
	}

	public void setDebtManagementGroup(String debtManagementGroup) {
		this.debtManagementGroup = debtManagementGroup;
	}
	
	public String getDebtManagementGroupName() {
		return debtManagementGroupName;
	}

	public void setDebtManagementGroupName(String debtManagementGroupName) {
		this.debtManagementGroupName = debtManagementGroupName;
	}

	public String getPrimaryBalance() {
		return primaryBalance;
	}

	public void setPrimaryBalance(String primaryBalance) {
		this.primaryBalance = primaryBalance;
	}

	public Date getDeficitBalanceBegan() {
		return deficitBalanceBegan;
	}

	public void setDeficitBalanceBegan(Date deficitBalanceBegan) {
		this.deficitBalanceBegan = deficitBalanceBegan;
	}

	public boolean isProducerSelected() {
		return producerSelected;
	}

	public void setProducerSelected(boolean producerSelected) {
		this.producerSelected = producerSelected;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getProducerId() {
		return producerId;
	}

	public void setProducerId(String producerId) {
		this.producerId = producerId;
	}

	public String getTaxId() {
		return taxId;
	}

	public void setTaxId(String taxId) {
		this.taxId = taxId;
	}

	public String getPayFrequency() {
		return payFrequency;
	}

	public void setPayFrequency(String payFrequency) {
		this.payFrequency = payFrequency;
	}

	public Date getNextPayDate() {
		return nextPayDate;
	}

	public void setNextPayDate(Date nextPayDate) {
		this.nextPayDate = nextPayDate;
	}

	public String getNetPendPayBal() {
		return netPendPayBal;
	}

	public void setNetPendPayBal(String netPendPayBal) {
		this.netPendPayBal = netPendPayBal;
	}
}
