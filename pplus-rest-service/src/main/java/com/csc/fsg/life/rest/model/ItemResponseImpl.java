package com.csc.fsg.life.rest.model;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.hateoas.Link;

import com.csc.fsg.life.rest.options.Options;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
/* Modifications: T0234, ENH1332 */

public class ItemResponseImpl
	implements ItemResponse
{
	private Options _options;
	private Map<String, Link> _links = new LinkedHashMap<String, Link>();
	private EmbeddedResources _embedded = null;
	
	@JsonProperty("_options")
	public Options get_options()
	{
		return _options;
	}

	public void set_options(Options options)
	{
		this._options = options;
	}

	@JsonProperty("_links")
	public Map<String, Link> get_links()
	{
		return _links;
	}

	public void set_links(Map<String, Link> _links)
	{
		this._links = _links;
	}

	public void add(Link link)
	{
		_links.put(link.getRel().value(), new SimplifiedLink(link));
	}
	
	@JsonIgnore
	public EmbeddedResources get_embedded() {
		return _embedded;
	}

	public void set_embedded(EmbeddedResources _embedded) {
		this._embedded = _embedded;
	}
	
	@JsonIgnore
	public List<String> get_messages() {
		if (_embedded != null)
			return _embedded.getMessages();
		return null;
	}

	public void set_messages(List<String> messages) {
		if (_embedded == null)
			_embedded = new EmbeddedResources();
		_embedded.setMessages(messages);
	}
}
