package com.csc.fsg.life.rest.options;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.module.jsonSchema.JsonSchema;

/**
 * The Implementation of REST API Options Link
 */
@JsonPropertyOrder({ "rel", "title", "targetSchema", "href", "method", "methods", "mediaType", "schema"})
public class OptionsLink 
{
	private String rel = null;
	private String title = null;
	private Map<String, String> targetSchema = null;
	private String href = null;
	private String method = null;
	private List<String> methods = null;
	private String mediaType = null;
	private JsonSchema schema = null;


	public OptionsLink() {
		
	}

	public String getRel() {
		return rel;
	}

	public void setRel(String rel) {
		this.rel = rel;
	}
	
	public String getTitle() {
		return title;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public Map<String, String> getTargetSchema() {
		return targetSchema;
	}
	
	public void setTargetSchema(Map<String, String> targetSchema) {
		this.targetSchema = targetSchema;
	}
	
	public String getHref() {
		return href;
	}
	
	public void setHref(String href) {
		this.href = href;
	}
	
	public String getMethod() {
		return method;
	}
	
	public void setMethod(String method) {
		this.method = method;
	}
	
	public List<String> getMethods() {
		return methods;
	}
	
	public void setMethods(List<String> methods) {
		this.methods = methods;
	}
	
	public String getMediaType() {
		return mediaType;
	}
	
	public void setMediaType(String mediaType) {
		this.mediaType = mediaType;
	}
	
	public JsonSchema getSchema() {
		return schema;
	}
	
	public void setSchema(JsonSchema schema) {
		this.schema = schema;
	}

}
