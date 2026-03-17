package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1301 */

@Alias("CYCLE_ABC_EXTRACT")
public class CycleABCExtractModelImpl extends BaseBusinessObject implements CycleABCExtractModel{

	private String masterCompanyCode;
	private String cycleQualifier;
	private String abcCompanyCode;
	private String productCode1;
	private String productCode2;
	private String productCode3;
	private String productCode4;
	private String productCode5;
	private String productCode6;
	private String productCode7;
	private String productCode8;
	private String productCode9;
	private String productCode10;
	private String limitFileDateInd;
	private Date valuationBeginDate;
	private Date valuationEndDate;
	private Date fileDate;
	
	/**
	 * Creates a new CycleABCExtractModelImpl object.
	 **/
	public CycleABCExtractModelImpl() {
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
	 * Creates a new CycleABCExtarctModel object as a clone of the
	 * specified model.
	 * 
	 * @param model
	 *            the model object to copy.
	 **/
	public CycleABCExtractModelImpl(CycleABCExtractModel model) {
		masterCompanyCode = model.getMasterCompanyCode();
		cycleQualifier = model.getCycleQualifier();
		abcCompanyCode = model.getAbcCompanyCode();
		productCode1 = model.getProductCode1();
		productCode2 = model.getProductCode2();
		productCode3 = model.getProductCode3();
		productCode4 = model.getProductCode4();
		productCode5 = model.getProductCode5();
		productCode6 = model.getProductCode6();
		productCode7 = model.getProductCode7();
		productCode8 = model.getProductCode8();
		productCode9 = model.getProductCode9();
		productCode10 = model.getProductCode10();
		limitFileDateInd = model.getLimitFileDateInd();
		valuationBeginDate = model.getValuationBeginDate();
		valuationEndDate = model.getValuationEndDate();
		fileDate = model.getFileDate();
	}
	
	public String getMasterCompanyCode() {
		return masterCompanyCode;
	}

	public void setMasterCompanyCode(String masterCompanyCode){
		this.masterCompanyCode = masterCompanyCode;
	}
	
	public String getCycleQualifier() {
		return cycleQualifier;
	}

	public void setCycleQualifier(String cycleQualifier) {
		this.cycleQualifier = cycleQualifier;
	}
	
	public String getAbcCompanyCode() {
		return abcCompanyCode;
	}

	public void setAbcCompanyCode(String abcCompanyCode) {
		this.abcCompanyCode = abcCompanyCode;
	}
	
	public String getProductCode1() {
		return productCode1;
	}

	public void setProductCode1(String productCode1) {
		this.productCode1 = productCode1;
	}
	
	public String getProductCode2() {
		return productCode2;
	}

	public void setProductCode2(String productCode2) {
		this.productCode2 = productCode2;
	}
	
	public String getProductCode3() {
		return productCode3;
	}

	public void setProductCode3(String productCode3) {
		this.productCode3 = productCode3;
	}
	
	public String getProductCode4() {
		return productCode4;
	}

	public void setProductCode4(String productCode4) {
		this.productCode4 = productCode4;
	}
	
	public String getProductCode5() {
		return productCode5;
	}

	public void setProductCode5(String productCode5) {
		this.productCode5 = productCode5;
	}
	
	public String getProductCode6() {
		return productCode6;
	}

	public void setProductCode6(String productCode6) {
		this.productCode6 = productCode6;
	}
	
	public String getProductCode7() {
		return productCode7;
	}

	public void setProductCode7(String productCode7) {
		this.productCode7 = productCode7;
	}
	
	public String getProductCode8() {
		return productCode8;
	}

	public void setProductCode8(String productCode8) {
		this.productCode8 = productCode8;
	}
	
	public String getProductCode9() {
		return productCode9;
	}

	public void setProductCode9(String productCode9) {
		this.productCode9 = productCode9;
	}
	
	public String getProductCode10() {
		return productCode10;
	}

	public void setProductCode10(String productCode10) {
		this.productCode10 = productCode10;
	}
	
	public String getLimitFileDateInd() {
		return limitFileDateInd;
	}

	public void setLimitFileDateInd(String limitFileDateInd){
		this.limitFileDateInd = limitFileDateInd;
	}
	
	public void setValuationBeginDate(Date valuationBeginDate)
	{
		this.valuationBeginDate = valuationBeginDate;
	}

	public Date getValuationBeginDate()
	{
		return this.valuationBeginDate;
	}
	
	public void setValuationEndDate(Date valuationEndDate)
	{
		this.valuationEndDate = valuationEndDate;
	}

	public Date getValuationEndDate()
	{
		return this.valuationEndDate;
	}
	
	public void setFileDate(Date fileDate)
	{
		this.fileDate = fileDate;
	}

	public Date getFileDate()
	{
		return this.fileDate;
	}
	
	public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\nmasterCompanyCode: ");
        buf.append(masterCompanyCode);
		buf.append("\ncycleQualifier: ");
        buf.append(cycleQualifier);
		buf.append("\nabcCompanyCode ");
        buf.append(abcCompanyCode);
		buf.append("\nproductCode1: ");
        buf.append(productCode1);
        buf.append("\nproductCode2: ");
        buf.append(productCode2);
        buf.append("\nproductCode3: ");
        buf.append(productCode3);
        buf.append("\nproductCode4: ");
        buf.append(productCode4);
        buf.append("\nproductCode5: ");
        buf.append(productCode5);
        buf.append("\nproductCode6: ");
        buf.append(productCode6);
        buf.append("\nproductCode7: ");
        buf.append(productCode7);
        buf.append("\nproductCode8: ");
        buf.append(productCode8);
        buf.append("\nproductCode9: ");
        buf.append(productCode9);
        buf.append("\nproductCode10: ");
        buf.append(productCode10);
        buf.append("\nlimitFileDateInd: ");
        buf.append(limitFileDateInd);
        buf.append("\nvaluationBeginDate: ");
        buf.append(valuationBeginDate);
        buf.append("\nvaluationEndDate: ");
        buf.append(valuationEndDate);
        buf.append("\nfileDate: ");
        buf.append(fileDate);
        return buf.toString();
    }
}

