package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1301 */

public interface CycleABCExtractModel extends UserContextAware{

	public void setMasterCompanyCode(String value);
	
	@MetaData(size = 3)
	public String getMasterCompanyCode();
	
	public void setCycleQualifier(String value);
	
	@MetaData(size = 10)
	public String getCycleQualifier();
	
	public void setAbcCompanyCode(String value);
	
	@MetaData(size = 3,avref="CompanyCode")
	public String getAbcCompanyCode();
	
	public void setProductCode1(String value);
	
	@MetaData(size = 2)
	public String getProductCode1();
	
	public void setProductCode2(String value);
	
	@MetaData(size = 2)
	public String getProductCode2();	
	
	public void setProductCode3(String value);
	
	@MetaData(size = 2)
	public String getProductCode3();
	
	public void setProductCode4(String value);
	
	@MetaData(size = 2)
	public String getProductCode4();
	
	public void setProductCode5(String value);
	
	@MetaData(size = 2)
	public String getProductCode5();	
	
	public void setProductCode6(String value);
	
	@MetaData(size = 2)
	public String getProductCode6();
	
	public void setProductCode7(String value);
	
	@MetaData(size = 2)
	public String getProductCode7();	
	
	public void setProductCode8(String value);
	
	@MetaData(size = 2)
	public String getProductCode8();
	
	public void setProductCode9(String value);
	
	@MetaData(size = 2)
	public String getProductCode9();
	
	
	public void setProductCode10(String value);
	
	@MetaData(size = 2)
	public String getProductCode10();
	
	public void setLimitFileDateInd(String value);
	
	@MetaData(size = 1)
	public String getLimitFileDateInd();
	
	public void setValuationBeginDate(Date valuationBeginDate);
	
	public Date getValuationBeginDate();
	
	public void setValuationEndDate(Date valuationEndDate);
	
	public Date getValuationEndDate();
	
	public void setFileDate(Date fileDate);
	
	public Date getFileDate();
	
	
}
