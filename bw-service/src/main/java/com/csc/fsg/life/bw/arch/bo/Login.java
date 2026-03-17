/*Modifications: T0180*/
package com.csc.fsg.life.bw.arch.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "TXLife")
public class Login extends BWBaseBusinessObject {
	
    private UserAuthRequest userAuthRequest;	
    private LoginRequest loginRequest;	
    private LoginResponse loginResponse;

    public Login() {
    }

    public Login(BWBaseBusinessObject v) {
		
	}

	/**
     * Gets the userAuthRequest value for this Login.
     * 
     * @return userAuthRequest
     */
    public UserAuthRequest getUserAuthRequest() {
        return userAuthRequest;
    }


    /**
     * Sets the userAuthRequest value for this Login.
     * 
     * @param userAuthRequest
     */
    @XmlElement(name = "UserAuthRequest", required = true)	
    public void setUserAuthRequest(UserAuthRequest userAuthRequest) {
        this.userAuthRequest = userAuthRequest;
    }


    /**
     * Gets the LoginRequest value for this Login.
     * 
     * @return LoginRequest
     */
    public LoginRequest getLoginRequest() {
        return loginRequest;
    }


    /**
     * Sets the LoginRequest value for this Login.
     * 
     * @param LoginRequest
     */
    @XmlElement(name = "TXLifeRequest")
    public void setLoginRequest(LoginRequest loginRequest) {
        this.loginRequest = loginRequest;
    }


    /**
     * Gets the LoginResponse value for this Login.
     * 
     * @return LoginResponse
     */
    public LoginResponse getLoginResponse() {
        return loginResponse;
    }


    /**
     * Sets the LoginResponse value for this Login.
     * 
     * @param LoginResponse
     */
    @XmlElement(name = "TXLifeResponse")
    public void setLoginResponse(LoginResponse loginResponse) {
        this.loginResponse = loginResponse;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((loginRequest == null) ? 0 : loginRequest.hashCode());
		result = prime * result
				+ ((loginResponse == null) ? 0 : loginResponse.hashCode());
		result = prime * result
				+ ((userAuthRequest == null) ? 0 : userAuthRequest.hashCode());
		return result;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (!(obj instanceof Login))
			return false;
		Login other = (Login) obj;
		if (loginRequest == null) {
			if (other.loginRequest != null)
				return false;
		} else if (!loginRequest.equals(other.loginRequest))
			return false;
		if (loginResponse == null) {
			if (other.loginResponse != null)
				return false;
		} else if (!loginResponse.equals(other.loginResponse))
			return false;
		if (userAuthRequest == null) {
			if (other.userAuthRequest != null)
				return false;
		} else if (!userAuthRequest.equals(other.userAuthRequest))
			return false;
		return true;
	}

    
}
