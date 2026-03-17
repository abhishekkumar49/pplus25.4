package com.csc.fsg.life.rest.model;

import org.springframework.hateoas.Link;

import com.csc.fsg.life.rest.pplus.model.PPlusBaseModel;

/* Modifications: ENH1332 */

public class CollectionItem<T extends PPlusBaseModel>
	extends SimplifiedLink
{
	static private final long serialVersionUID = 3610135987356018539L;

	private T summary = null;
	
	public CollectionItem()
	{
	}

	public CollectionItem(Link link)
	{
		super(link);
	}

	/**
	 * @return the summary
	 */
	public T getSummary()
	{
		return summary;
	}

	/**
	 * @param summary
	 *        the summary to set
	 */
	public void setSummary(T summary)
	{
		this.summary = summary;
	}
}
