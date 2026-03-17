package com.csc.fsg.life.rest.pplus.model;

import com.csc.fsg.life.biz.meta.MetaData;

/* Modifications:  ENH1359 */

public class DistributorInput {
	
	private String productLine;

	@MetaData(avref = "PRODUCT_LINE")
	public String getProductLine() {
		return productLine;
	}

	public void setProductLine(String productLine) {
		this.productLine = productLine;
	}
	
	

}
