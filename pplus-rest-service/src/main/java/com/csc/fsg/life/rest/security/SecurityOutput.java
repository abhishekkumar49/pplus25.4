package com.csc.fsg.life.rest.security;

/* Modifications: T0243 */

public class SecurityOutput<T>  {
	
	private T data = null;
	
	public SecurityOutput(T data) {
		this.data = data;
	}

	public T getData() {
		return data;
	}
	
}
