package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1319 */

public interface Toc2oModel extends UserContextAware {

	public String getCompanyCode();

	public void setCompanyCode(String companyCode);

	public String getVariationCode1();

	public void setVariationCode1(String variationCode1);

	public String getVariationCode2();

	public void setVariationCode2(String variationCode2);

	public String getPlanCode();

	public void setPlanCode(String planCode);

	@MetaData (size=4)
	public String getPayEvent();

	public void setPayEvent(String payEvent);

	public String getRevarsalInd();

	public void setRevarsalInd(String revarsalInd);

	public String getOriginatingTrx();

	public void setOriginatingTrx(String originatingTrx);

	public String getTen35Ind();

	public void setTen35Ind(String ten35Ind);

	public String getPremCategory();

	public void setPremCategory(String premCategory);

	public Integer getCbrcDuration();

	public void setCbrcDuration(Integer cbrcDuration);

	public String getInitialPaidInd();

	public void setInitialPaidInd(String initialPaidInd);

	public Integer getPaidAgentLevel();

	public void setPaidAgentLevel(Integer paidAgentLevel);

	public Double getPositionType();

	public void setPositionType(Double positionType);

	public Double getPaymentSource();

	public void setPaymentSource(Double paymentSource);

	public Date getEffectiveDate();

	public void setEffectiveDate(Date value);

	public String getUserArea();

	public void setUserArea(String userArea);

	public String getCbrcCode();

	public void setCbrcCode(String cbrcCode);

	public String getCbrcDescription();

	public void setCbrcDescription(String cbrcDescription);
}
