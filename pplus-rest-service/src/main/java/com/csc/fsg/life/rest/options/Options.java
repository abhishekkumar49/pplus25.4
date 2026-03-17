package com.csc.fsg.life.rest.options;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.module.jsonSchema.JsonSchema;

/* Modifications: ENH1332 */

/**
 * The Implementation of REST API Options
 */
@JsonPropertyOrder({ "title", "properties", "required", "links"})
public class Options
{
	private String title = null;
	private Map<String, JsonSchema> properties = null;
	private Set<String> required = null;
	private List<OptionsLink> links = new ArrayList<OptionsLink>();

	public Options() {
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Map<String, JsonSchema> getProperties() {
		return properties;
	}

	public void setProperties(Map<String, JsonSchema> properties) {
		this.properties = properties;
	}

	public Set<String> getRequired() {
		return required;
	}
	
	public void setRequired(Set<String> required) {
		this.required = required;
	}
	
	public List<OptionsLink> getLinks() {
		return links;
	}
	
	public void setLinks(List<OptionsLink> links) {
		this.links = links;
	}

	public void addOptionsLink(OptionsLink optionsLink) {
		links.add(optionsLink);
	}
	
}
