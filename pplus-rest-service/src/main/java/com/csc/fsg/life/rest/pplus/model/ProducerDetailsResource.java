package com.csc.fsg.life.rest.pplus.model;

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

public class ProducerDetailsResource implements ItemResponse {
	/** List to support ProducerFinancialRecords. */
	private List<ProducerDetailsRecord> producerDetailsRecords;

	private ItemResponse itemResponse = new ItemResponseImpl();

	public List<ProducerDetailsRecord> getProducerDetailsRecords() {
		return producerDetailsRecords;
	}

	public void setProducerDetailsRecords(List<ProducerDetailsRecord> producerDetailsRecords) {
		this.producerDetailsRecords = producerDetailsRecords;
	}

	public Options get_options() {
		return itemResponse.get_options();
	}

	public void set_options(Options options) {
		itemResponse.set_options(options);
	}

	public Map<String, Link> get_links() {
		return itemResponse.get_links();
	}

	public void set_links(Map<String, Link> _links) {
		itemResponse.set_links(_links);
	}

	public void add(Link link) {
		itemResponse.add(link);
	}
	
	@RestProperty(nestedObject = true)
	public EmbeddedResources get_embedded() {
		return itemResponse.get_embedded();
	}

	public void set_embedded(EmbeddedResources _embedded) {
		itemResponse.set_embedded(_embedded);
	}

	@JsonIgnore
	public List<String> get_messages() {
		return itemResponse.get_messages();
	}

	public void set_messages(List<String> _messages) {
		itemResponse.set_messages(_messages);
	}
	
}
