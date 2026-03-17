package com.csc.fsg.life.webapp.pplus.ws;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "serviceException")
public class ServiceException extends Throwable {

	private static final long serialVersionUID = 1L;

	
	public ServiceException(Throwable t) {
		super(t);
	}
	
	
}
