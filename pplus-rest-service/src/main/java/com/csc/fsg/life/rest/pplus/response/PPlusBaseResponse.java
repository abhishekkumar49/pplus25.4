package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

/* Modifications: ENH1332 */

public class PPlusBaseResponse 
{
	private List<String> messages = null;

	public List<String> getMessages() {
		return messages;
	}

	public void setMessages(List<String> messages) {
		this.messages = messages;
	}

}
