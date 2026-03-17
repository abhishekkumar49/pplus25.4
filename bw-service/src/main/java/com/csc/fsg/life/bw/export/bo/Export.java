/*Modifications: T0180*/
package com.csc.fsg.life.bw.export.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

import com.csc.fsg.life.bw.arch.bo.BWBaseBusinessObject;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;

@XmlRootElement(name = "TXLife")
public class Export extends BWBaseBusinessObject implements java.io.Serializable {
	private UserAuthRequest userAuthRequest;

	private ExportRequest exportRequest;

	private ExportResponse exportResponse;

	private String tXLifeTest;

	/**
	 * @return the exportRequest
	 */
	public ExportRequest getExportRequest() {
		return exportRequest;
	}

	/**
	 * @param exportRequest
	 *            the exportRequest to set
	 */
	 @XmlElement(name = "TXLifeRequest")
	public void setExportRequest(ExportRequest exportRequest) {
		this.exportRequest = exportRequest;
	}

	/**
	 * @return the exportResponse
	 */
	public ExportResponse getExportResponse() {
		return exportResponse;
	}

	/**
	 * @param exportResponse
	 *            the exportResponse to set
	 */
	 @XmlElement(name="TXLifeResponse")
	public void setExportResponse(ExportResponse exportResponse) {
		this.exportResponse = exportResponse;
	}

	/**
	 * Gets the userAuthRequest value for this Export.
	 * 
	 * @return userAuthRequest
	 */
	public UserAuthRequest getUserAuthRequest() {
		return userAuthRequest;
	}

	/**
	 * Sets the userAuthRequest value for this Export.
	 * 
	 * @param userAuthRequest
	 */
	 @XmlElement(name = "UserAuthRequest", required = true)	
	public void setUserAuthRequest(UserAuthRequest userAuthRequest) {
		this.userAuthRequest = userAuthRequest;
	}

	/**
	 * Gets the tXLifeTest value for this Export.
	 * 
	 * @return tXLifeTest
	 */
	public String getTXLifeTest() {
		return tXLifeTest;
	}

	/**
	 * Sets the tXLifeTest value for this Export.
	 * 
	 * @param tXLifeTest
	 */	
	public void setTXLifeTest(String tXLifeTest) {
		this.tXLifeTest = tXLifeTest;
	}
	
	@XmlTransient
	private Object __equalsCalc = null;

	public synchronized boolean equals(Object obj) {
		if (!(obj instanceof Export))
			return false;
		Export other = (Export) obj;
		if (obj == null)
			return false;
		if (this == obj)
			return true;
		if (__equalsCalc != null) {
			return (__equalsCalc == obj);
		}
		__equalsCalc = obj;
		boolean _equals;
		_equals = true
				&& ((this.userAuthRequest == null && other.getUserAuthRequest() == null) || (this.userAuthRequest != null && this.userAuthRequest
						.equals(other.getUserAuthRequest())))
				&& ((this.exportRequest == null && other.getExportRequest() == null) || (this.exportRequest != null && this.exportRequest
						.equals(other.getExportRequest())))
				&& ((this.exportResponse == null && other.getExportResponse() == null) || (this.exportResponse != null && this.exportResponse
						.equals(other.getExportResponse())))
				&& ((this.tXLifeTest == null && other.getTXLifeTest() == null) || (this.tXLifeTest != null && this.tXLifeTest
						.equals(other.getTXLifeTest())));
		__equalsCalc = null;
		return _equals;
	}

	@XmlTransient
	private boolean __hashCodeCalc = false;

	public synchronized int hashCode() {
		if (__hashCodeCalc) {
			return 0;
		}
		__hashCodeCalc = true;
		int _hashCode = 1;
		if (getUserAuthRequest() != null) {
			_hashCode += getUserAuthRequest().hashCode();
		}
		if (getExportRequest() != null) {
			_hashCode += getExportRequest().hashCode();
		}
		if (getExportResponse() != null) {
			_hashCode += getExportResponse().hashCode();
		}
		if (getTXLifeTest() != null) {
			_hashCode += getTXLifeTest().hashCode();
		}
		__hashCodeCalc = false;
		return _hashCode;
	}

	

}
