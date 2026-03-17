package com.csc.fsg.life.rest.options;
import com.fasterxml.jackson.annotation.JsonProperty;
public class OptionsResponse 
{
	@JsonProperty("_options")
	private Options _options = null;

	public Options get_options() {
		return _options;
	}

	public void set_options(Options _options) {
		this._options = _options;
	}

}
