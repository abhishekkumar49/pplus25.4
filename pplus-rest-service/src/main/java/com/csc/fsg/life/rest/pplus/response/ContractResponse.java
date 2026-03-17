package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.ProducerContract;

/* Modifications : ENH1359 */

public class ContractResponse extends PPlusBaseResponse{
	
	private List<ProducerContract> contractList;

	public List<ProducerContract> getContractList() {
		return contractList;
	}

	public void setContractList(List<ProducerContract> contractList) {
		this.contractList = contractList;
	}

}
