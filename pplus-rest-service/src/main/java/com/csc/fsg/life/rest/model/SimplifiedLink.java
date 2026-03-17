package com.csc.fsg.life.rest.model;

import org.springframework.hateoas.Link;
import org.springframework.hateoas.LinkRelation;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

/* Modifications: T0234, ENH1332 */

@JsonInclude(Include.NON_NULL)
public class SimplifiedLink
	extends Link
{
	static private final long serialVersionUID = 5052755902011259218L;

	private String title = null;
	
	public SimplifiedLink()
	{
	}
	
	@SuppressWarnings("deprecation")
	public SimplifiedLink(Link link)
	{
		super(link.getHref(), link.getRel());
	}

	@Override
	public String getTitle()
	{
		return title;
	}

	public void setTitle(String title)
	{
		this.title = title;
	}

	/**
	 * The purpose of this method is to modify behavior of
	 * <code>org.springframework.hateoas.Link</code>, by preventing
	 * serialization of the <code>rel</code> property in JSON representation of
	 * this class.
	 */
	@Override
	@JsonIgnore
	public LinkRelation getRel()
	{
		return null;
	}
}
