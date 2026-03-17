package com.csc.fsg.life.rest.model;

import java.util.List;
import java.util.Map;

import org.springframework.hateoas.Link;

import com.csc.fsg.life.rest.options.Options;

/* Modifications: ENH1332 */

public interface ItemResponse
{
	public Options get_options();

	public void set_options(Options options);

	public Map<String, Link> get_links();

	public void set_links(Map<String, Link> _links);

	public void add(Link link);
	
	public List<String> get_messages();

	public void set_messages(List<String> _messages);
	
	public EmbeddedResources get_embedded();
	
	public void set_embedded(EmbeddedResources _embedded);
}
