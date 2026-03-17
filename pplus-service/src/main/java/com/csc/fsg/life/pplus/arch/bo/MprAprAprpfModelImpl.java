package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1148 */

@Alias("MPR_APR_APRPF")
public class MprAprAprpfModelImpl extends BaseBusinessObject implements MprAprAprpfModel {

	private String mstrAgentId;
	private String companyCode;
	private String producerId;
	private String producerName;
	private String lastName;
	private String middleName;
	private String firstName;
	private String corporateName;
	private String payNameCode;
	private String taxId;
	private String debtManagementGroup;
	private String debtManagementGroupName;
	private String primaryBalance;
	private Date deficitBalanceBegan;
	private String payeeInd;
	private String holdCode;
	private boolean allProducer;
	
	/**
	 * Creates a new AprAprpfModelImpl object.
	 **/
	public MprAprAprpfModelImpl() {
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
	public MprAprAprpfModelImpl(MprAprAprpfModel model) {
		mstrAgentId = model.getMstrAgentId();
		allProducer = model.isAllProducer();
		companyCode = model.getCompanyCode();
		producerId = model.getProducerId();
		producerName = model.getProducerName();
		taxId = model.getTaxId();
		debtManagementGroup = model.getDebtManagementGroup();
		debtManagementGroupName = model.getDebtManagementGroupName();
		primaryBalance = model.getPrimaryBalance();
		deficitBalanceBegan = model.getDeficitBalanceBegan();
		payeeInd = model.getPayeeInd();
		holdCode = model.getHoldCode();
		payNameCode=model.getPayNameCode();
		lastName=model.getLastName();
		middleName=model.getMiddleName();
		firstName=model.getFirstName();
		corporateName=model.getCorporateName();
		
	}
	
	public String getPayNameCode() {
		return payNameCode;
	}

	public void setPayNameCode(String payNameCode) {
		this.payNameCode = payNameCode;
	}
	public void setMstrAgentId(String value) {
		this.mstrAgentId = value;
	}

	public String getMstrAgentId() {
		return this.mstrAgentId;
	}	

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getCorporateName() {
		return corporateName;
	}

	public void setCorporateName(String corporateName) {
		this.corporateName = corporateName;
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

	public boolean isAllProducer() {
		return allProducer;
	}

	public void setAllProducer(boolean allProducer) {
		this.allProducer = allProducer;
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

	public String getProducerName() {
		return producerName;
	}

	public void setProducerName(String producerName) {
		this.producerName = producerName;
	}

	public String getTaxId() {
		return taxId;
	}

	public void setTaxId(String taxId) {
		this.taxId = taxId;
	}

	public String getPayeeInd() {
		return payeeInd;
	}

	public void setPayeeInd(String payeeInd) {
		this.payeeInd = payeeInd;
	}

	public String getHoldCode() {
		return holdCode;
	}

	public void setHoldCode(String holdCode) {
		this.holdCode = holdCode;
	}

}
