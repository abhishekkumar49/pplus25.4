package com.csc.fsg.life.rest.model;

import java.util.List;

import org.springframework.hateoas.Link;

import com.csc.fsg.life.rest.annotation.RestProperty;
import com.csc.fsg.life.rest.options.Options;
import com.csc.fsg.life.rest.pplus.model.PPlusBaseModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
/* Modifications: ENH1332 */

public class CollectionResponse<T extends PPlusBaseModel>
{
	@JsonProperty("_links")
	private Links<T> _links = null;
	@JsonProperty("_more_records")
	private Boolean _more_records = null;
	@JsonProperty("_count")
	private Integer _count = null;
	@JsonProperty("_options")
	private Options _options = null;
	@JsonProperty("_embedded")
	private EmbeddedResources _embedded = null;
	
	public Links<T> get_links()
	{
		return _links;
	}

	public void set_links(Links<T> _links)
	{
		this._links = _links;
	}
	
	public Boolean get_more_records() {
		return _more_records;
	}

	public void set_more_records(Boolean _more_records) {
		this._more_records = _more_records;
	}

	public Integer get_count()
	{
		return _count;
	}

	public void set_count(Integer _count)
	{
		this._count = _count;
	}

	public Options get_options()
	{
		return _options;
	}

	public void set_options(Options _options)
	{
		this._options = _options;
	}
	
	@RestProperty(nestedObject = true)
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
		if (messages != null) {
			if (_embedded == null)
				_embedded = new EmbeddedResources();
			_embedded.setMessages(messages);
		}
	}

	static public class Links<T extends PPlusBaseModel>
	{
		private List<CollectionItem<T>> item = null;
		private Link self = null;
		private Link up = null;
		private Link first = null;
		private Link last = null;
		private Link next = null;
		private Link prev = null;

		public List<CollectionItem<T>> getItem()
		{
			return item;
		}

		public void setItem(List<CollectionItem<T>> items)
		{
			this.item = items;
		}

		public Link getSelf()
		{
			return self;
		}

		public void setSelf(Link self)
		{
			this.self = self;
		}

		public Link getUp()
		{
			return up;
		}

		public void setUp(Link up)
		{
			this.up = up;
		}

		public Link getFirst()
		{
			return first;
		}

		public void setFirst(Link first)
		{
			this.first = first;
		}

		public Link getLast()
		{
			return last;
		}

		public void setLast(Link last)
		{
			this.last = last;
		}

		public Link getNext()
		{
			return next;
		}

		public void setNext(Link next)
		{
			this.next = next;
		}

		public Link getPrev()
		{
			return prev;
		}

		public void setPrev(Link prev)
		{
			this.prev = prev;
		}
	}
}