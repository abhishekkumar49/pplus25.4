package com.csc.fsg.life.rest.security;

/* Modifications: T0243 */

public class SecurityInput<T>  {
	
	private T data = null;
	
	public SecurityInput(T data) {
		this.data = data;
	}

	public T getData() {
		return data;
	}
}
