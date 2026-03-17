package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;
import org.apache.ibatis.type.Alias;
import com.csc.fsg.life.biz.bo.BusinessObjectException;

/* Modifications: ENH1319 */

@Alias("TOC2O")
public class Toc2oModelImpl extends BusinessRuleModelImpl implements Toc2oModel {

	private String companyCode;
	private String variationCode1;
	private String variationCode2;
	private String planCode;
	private String payEvent;
	private String revarsalInd;
	private String originatingTrx;
	private String ten35Ind;
	private String premCategory;
	private Integer cbrcDuration;
	private String initialPaidInd;
	private Integer paidAgentLevel;
	private Double positionType;
	private Double paymentSource;
	private Date effectiveDate;
	private String userArea;
	private String cbrcCode;
	private String cbrcDescription;

	/**
	 * Creates a new Toc2oModelImpl object.
	 **/
	public Toc2oModelImpl() {
		super();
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
	/*
	 * public void init(UserContext userContext) throws BusinessObjectException
	 * { if (isInitialized()) return;
	 * 
	 * setUserContext(userContext);
	 * 
	 * // Initialize all fields to their default values from AVM. }
	 */

	public Toc2oModelImpl(Toc2oModel model) {
		super();
		companyCode = model.getCompanyCode();
		variationCode1 = model.getVariationCode1();
		variationCode2 = model.getVariationCode2();
		planCode = model.getPlanCode();
		payEvent = model.getPayEvent();
		revarsalInd = model.getRevarsalInd();
		originatingTrx = model.getOriginatingTrx();
		ten35Ind = model.getTen35Ind();
		premCategory = model.getPremCategory();
		cbrcDuration = model.getCbrcDuration();
		initialPaidInd = model.getInitialPaidInd();
		paidAgentLevel = model.getPaidAgentLevel();
		positionType = model.getPositionType();
		paymentSource = model.getPaymentSource();
		effectiveDate = model.getEffectiveDate();
		userArea = model.getUserArea();
		cbrcCode = model.getCbrcCode();
		cbrcDescription = model.getCbrcDescription();
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getVariationCode1() {
		return variationCode1;
	}

	public void setVariationCode1(String variationCode1) {
		this.variationCode1 = variationCode1;
	}

	public String getVariationCode2() {
		return variationCode2;
	}

	public void setVariationCode2(String variationCode2) {
		this.variationCode2 = variationCode2;
	}

	public String getPlanCode() {
		return planCode;
	}

	public void setPlanCode(String planCode) {
		this.planCode = planCode;
	}

	public String getPayEvent() {
		return payEvent;
	}

	public void setPayEvent(String payEvent) {
		this.payEvent = payEvent;
	}

	public String getRevarsalInd() {
		return revarsalInd;
	}

	public void setRevarsalInd(String revarsalInd) {
		this.revarsalInd = revarsalInd;
	}

	public String getOriginatingTrx() {
		return originatingTrx;
	}

	public void setOriginatingTrx(String originatingTrx) {
		this.originatingTrx = originatingTrx;
	}

	public String getTen35Ind() {
		return ten35Ind;
	}

	public void setTen35Ind(String ten35Ind) {
		this.ten35Ind = ten35Ind;
	}

	public String getPremCategory() {
		return premCategory;
	}

	public void setPremCategory(String premCategory) {
		this.premCategory = premCategory;
	}

	public Integer getCbrcDuration() {
		return cbrcDuration;
	}

	public void setCbrcDuration(Integer cbrcDuration) {
		this.cbrcDuration = cbrcDuration;
	}

	public String getInitialPaidInd() {
		return initialPaidInd;
	}

	public void setInitialPaidInd(String initialPaidInd) {
		this.initialPaidInd = initialPaidInd;
	}

	public Integer getPaidAgentLevel() {
		return paidAgentLevel;
	}

	public void setPaidAgentLevel(Integer paidAgentLevel) {
		this.paidAgentLevel = paidAgentLevel;
	}

	public Double getPositionType() {
		return positionType;
	}

	public void setPositionType(Double positionType) {
		this.positionType = positionType;
	}

	public Double getPaymentSource() {
		return paymentSource;
	}

	public void setPaymentSource(Double paymentSource) {
		this.paymentSource = paymentSource;
	}

	public Date getEffectiveDate() {
		return this.effectiveDate;
	}

	public void setEffectiveDate(Date value) {
		this.effectiveDate = value;
	}

	public String getUserArea() {
		return userArea;
	}

	public void setUserArea(String userArea) {
		this.userArea = userArea;
	}

	public String getCbrcCode() {
		return cbrcCode;
	}

	public void setCbrcCode(String cbrcCode) {
		this.cbrcCode = cbrcCode;
	}

	public String getCbrcDescription() {
		return cbrcDescription;
	}

	public void setCbrcDescription(String cbrcDescription) {
		this.cbrcDescription = cbrcDescription;
	}

	/**
	 * Dumps model class to a string.
	 **/
	public String toString() {
		StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
		buf.append(companyCode);
		buf.append("\nvariationCode1: ");
		buf.append(variationCode1);
		buf.append("\nvariationCode2: ");
		buf.append(variationCode2);
		buf.append("\nplanCode: ");
		buf.append(planCode);
		buf.append("\npayEvent: ");
		buf.append(payEvent);
		buf.append("\nrevarsalInd: ");
		buf.append(revarsalInd);
		buf.append("\noriginatingTrx: ");
		buf.append(originatingTrx);
		buf.append("\nten35Ind: ");
		buf.append(ten35Ind);
		buf.append("\npremCategory: ");
		buf.append(premCategory);
		buf.append("\ncbrcDuration: ");
		buf.append(cbrcDuration);
		buf.append("\ninitialPaidInd: ");
		buf.append(initialPaidInd);
		buf.append("\npaidAgentLevel: ");
		buf.append(paidAgentLevel);
		buf.append("\npositionType: ");
		buf.append(positionType);
		buf.append("\npaymentSource: ");
		buf.append(paymentSource);
		buf.append("\neffectiveDate: ");
		buf.append(effectiveDate);
		buf.append("\nuserArea: ");
		buf.append(userArea);
		buf.append("\ncbrcCode: ");
		buf.append(cbrcCode);
		buf.append("\ncbrcDescription: ");
		buf.append(cbrcDescription);

		return buf.toString();
	}
}
