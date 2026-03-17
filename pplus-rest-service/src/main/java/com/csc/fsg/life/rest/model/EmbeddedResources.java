package com.csc.fsg.life.rest.model;

import java.util.List;

/* Modifications: ENH1332 */

public class EmbeddedResources 
{
	private List<String> messages = null;
	
	public List<String> getMessages() {
		return messages;
	}
	
	public void setMessages(List<String> messages) {
		this.messages = messages;
	}
}
