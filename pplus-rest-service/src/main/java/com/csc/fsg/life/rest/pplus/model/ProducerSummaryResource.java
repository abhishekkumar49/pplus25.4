package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.hateoas.Link;

import com.csc.fsg.life.rest.annotation.RestProperty;
import com.csc.fsg.life.rest.model.EmbeddedResources;
import com.csc.fsg.life.rest.model.ItemResponse;
import com.csc.fsg.life.rest.model.ItemResponseImpl;
import com.csc.fsg.life.rest.options.Options;
import com.fasterxml.jackson.annotation.JsonIgnore;


/* Modifications: ENH1332 */

public class ProducerSummaryResource
	extends ResourceWrapper
{
	private String companyCode;
	private String producerId;
	private Date debitBalanceEffectiveDate;
	
	/** List to support ProducerFinancialRecords. */
    private List<ProducerFinancialRecord> producerFinancialRecords;
	
	/**
	 * @return the companyCode
	 */
	public String getCompanyCode() {
		return companyCode;
	}

	/**
	 * @param companyCode the companyCode to set
	 */
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	/**
	 * @return the producerId
	 */
	public String getProducerId() {
		return producerId;
	}

	/**
	 * @param producerId the producerId to set
	 */
	public void setProducerId(String producerId) {
		this.producerId = producerId;
	}

	/**
	 * @return the debitBalanceEffectiveDate
	 */
	public Date getDebitBalanceEffectiveDate() {
		return debitBalanceEffectiveDate;
	}

	/**
	 * @param debitBalanceEffectiveDate the debitBalanceEffectiveDate to set
	 */
	public void setDebitBalanceEffectiveDate(Date debitBalanceEffectiveDate) {
		this.debitBalanceEffectiveDate = debitBalanceEffectiveDate;
	}
	
	/**
	 * @return the producerFinancialRecords
	 */
	public List<ProducerFinancialRecord> getProducerFinancialRecords() {
		return producerFinancialRecords;
	}

	/**
	 * @param producerFinancialRecords the producerFinancialRecords to set
	 */
	public void setProducerFinancialRecords(List<ProducerFinancialRecord> producerFinancialRecords) {
		this.producerFinancialRecords = producerFinancialRecords;
	}
}
