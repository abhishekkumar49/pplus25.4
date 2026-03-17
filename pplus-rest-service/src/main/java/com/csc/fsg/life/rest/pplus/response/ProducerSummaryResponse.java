package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.ProducerFinancialRecord;

/* Modifications: ENH1332 */

public class ProducerSummaryResponse extends PPlusBaseResponse {

	private String companyCode;
	private String producerId;
	private List<ProducerFinancialRecord> producerFinancialRecords;

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getProducerId() {
		return producerId;
	}

	public void setProducerId(String producerId) {
		this.producerId = producerId;
	}

	public List<ProducerFinancialRecord> getProducerFinancialRecords() {
		return producerFinancialRecords;
	}

	public void setProducerFinancialRecords(List<ProducerFinancialRecord> producerFinancialRecords) {
		this.producerFinancialRecords = producerFinancialRecords;
	}
}
