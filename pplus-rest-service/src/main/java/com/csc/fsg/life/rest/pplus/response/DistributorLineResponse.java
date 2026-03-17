package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.DistributorProdLine;

/* Modifications:  ENH1359 */

public class DistributorLineResponse extends PPlusBaseResponse{

	private List<DistributorProdLine> distributorList;

	public List<DistributorProdLine> getDistributorList() {
		return distributorList;
	}

	public void setDistributorList(List<DistributorProdLine> distributorList) {
		this.distributorList = distributorList;
	}
	
	
}
