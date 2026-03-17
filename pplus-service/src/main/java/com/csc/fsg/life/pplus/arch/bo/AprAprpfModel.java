package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1148, PPLUSDEV-8502, PPLUSDEV-8588 */

/**
 *  Data transfer interface that represents data in the APR AND APRPF tables.
 **/
public interface AprAprpfModel extends UserContextAware {

	@MetaData(size = 4)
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

	@MetaData(size = 10)
	public String getTaxId();

	public void setTaxId(String taxId);

	@MetaData(size = 1)
	public boolean isProducerSelected();

	public void setProducerSelected(boolean isProducerSelected);
	
	@MetaData(size = 2)
	public String getPayFrequency();
	
	public void setPayFrequency(String payFrequency);

	public Date getNextPayDate();
	
	public void setNextPayDate(Date nextPayDate);
	
	@MetaData(size = 11)
	public String getNetPendPayBal() ;
		
	public void setNetPendPayBal(String string) ;
		
}
