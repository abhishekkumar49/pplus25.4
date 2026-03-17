package com.csc.fsg.life.rest.pplus.model;

import java.util.List;

/* Modifications: ENH1371*/

public class AgreementFlexCompData {
	
	private String productGrouping;
	private String schemaGroup;
	
	public String getProductGrouping() {
		return productGrouping;
	}
	public void setProductGrouping(String productGrouping) {
		this.productGrouping = productGrouping;
	}
	public String getSchemaGroup() {
		return schemaGroup;
	}
	public void setSchemaGroup(String schemaGroup) {
		this.schemaGroup = schemaGroup;
	}
	
	// FlexComp Data
	private List<ProductExecLifeGroup1> productExecLifeGroup1;
	private List<ProductExecLifeGroup2> productExecLifeGroup2;
	private List<ProductExecLifeGroup3> productExecLifeGroup3;
	private List<ProductAnnuityGroup1> productAnnuityGroup1;
	private List<ProductAnnuityGroup2> productAnnuityGroup2;
	private List<ProductTermLifeGroup1> productTermLifeGroup1;

	public List<ProductExecLifeGroup1> getProductExecLifeGroup1() {
		return productExecLifeGroup1;
	}
	public void setProductExecLifeGroup1(List<ProductExecLifeGroup1> productExecLifeGroup1) {
		this.productExecLifeGroup1 = productExecLifeGroup1;
	}
	public List<ProductExecLifeGroup2> getProductExecLifeGroup2() {
		return productExecLifeGroup2;
	}
	public void setProductExecLifeGroup2(List<ProductExecLifeGroup2> productExecLifeGroup2) {
		this.productExecLifeGroup2 = productExecLifeGroup2;
	}
	public List<ProductExecLifeGroup3> getProductExecLifeGroup3() {
		return productExecLifeGroup3;
	}
	public void setProductExecLifeGroup3(List<ProductExecLifeGroup3> productExecLifeGroup3) {
		this.productExecLifeGroup3 = productExecLifeGroup3;
	}
	public List<ProductAnnuityGroup1> getProductAnnuityGroup1() {
		return productAnnuityGroup1;
	}
	public void setProductAnnuityGroup1(List<ProductAnnuityGroup1> productAnnuityGroup1) {
		this.productAnnuityGroup1 = productAnnuityGroup1;
	}
	public List<ProductAnnuityGroup2> getProductAnnuityGroup2() {
		return productAnnuityGroup2;
	}
	public void setProductAnnuityGroup2(List<ProductAnnuityGroup2> productAnnuityGroup2) {
		this.productAnnuityGroup2 = productAnnuityGroup2;
	}
	public List<ProductTermLifeGroup1> getProductTermLifeGroup1() {
		return productTermLifeGroup1;
	}
	public void setProductTermLifeGroup1(List<ProductTermLifeGroup1> productTermLifeGroup1) {
		this.productTermLifeGroup1 = productTermLifeGroup1;
	}
	

		}
