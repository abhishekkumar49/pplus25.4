package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1148 */

/**
 *  Data transfer interface that represents data in the APR AND APRPF tables.
 **/
public interface MprAprAprpfModel extends UserContextAware {

	/**
	 *  Sets a new value to the mstrAgentId property.  
	 *  @param value New value for mstrAgentId property.
	 *  @see #getMstrAgentId
	 */
	public void setMstrAgentId(String value);

	/**
	 *  Returns the current value of the mstrAgentId property.
	 *  @return The value of the mstrAgentId property.
	 *  @see #setMstrAgentId
	 */
	@MetaData(size = 10)
	public String getMstrAgentId();

	@MetaData(size = 1)
	public String getPayeeInd();

	public void setPayeeInd(String payeeInd);

	@MetaData(size = 1)
	public String getHoldCode();

	public void setHoldCode(String holdCode);

	@MetaData(size = 10)
	public String getDebtManagementGroup();

	public void setDebtManagementGroup(String debtManagementGroup);

	@MetaData(size = 105)
	public String getDebtManagementGroupName();

	public void setDebtManagementGroupName(String debtManagementGroupName);

	@MetaData(size = 11)
	public String getPrimaryBalance();

	public void setPrimaryBalance(String primaryBalance);

	@MetaData(size = 4)
	public Date getDeficitBalanceBegan();

	public void setDeficitBalanceBegan(Date deficitBalanceBegan);

	@MetaData(size = 3)
	public String getCompanyCode();

	public void setCompanyCode(String companyCode);

	@MetaData(size = 10)
	public String getProducerId();

	public void setProducerId(String producerId);

	@MetaData(size = 85)
	public String getProducerName();

	public void setProducerName(String producerName);

	@MetaData(size = 10)
	public String getTaxId();

	public void setTaxId(String taxId);

	@MetaData(size = 1)
	public boolean isAllProducer();

	public void setAllProducer(boolean allProducer);

	@MetaData(size = 35)
	public String getLastName();

	public void setLastName(String lastName);

	@MetaData(size = 25)
	public String getMiddleName();

	public void setMiddleName(String middleName);

	@MetaData(size = 25)
	public String getFirstName();

	public void setFirstName(String firstName);

	@MetaData(size = 80)
	public String getCorporateName();

	public void setCorporateName(String corporateName);

	@MetaData(size = 1)
	public String getPayNameCode();

	public void setPayNameCode(String payNameCode);
}
