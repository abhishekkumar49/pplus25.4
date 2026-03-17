package com.csc.fsg.life.pplus.ws;

import java.io.Serializable;

/* Modifications: ENH1247, ENH1249 */

/**
 * This class defines configuration parameters necessary for executing
 * background check and appointment web services from mainframe batch cycle job.
 * 
 */
public class WSConfigBean implements Serializable {

	private static final long serialVersionUID = -7513268618251231567L;
	
	private String wsClientDir;
	private String incomingFileExtension;
	private String _BIGBGExtract;
	private String _REGEDApptExtract;
	private String _REGEDApptPassFail;
	private String _REGEDApptAcceptReject;
	
	/**
	 * @return the wsClientDir
	 */
	public String getWsClientDir() {
		return wsClientDir;
	}

	/**
	 * @param wsClientDir the wsClientDir to set
	 */
	public void setWsClientDir(String wsClientDir) {
		this.wsClientDir = wsClientDir;
	}
	
	/**
	 * @return the incomingFileExtension
	 */
	public String getIncomingFileExtension() {
		return incomingFileExtension;
	}

	/**
	 * @param incomingFileExtension the incomingFileExtension to set
	 */
	public void setIncomingFileExtension(String incomingFileExtension) {
		this.incomingFileExtension = incomingFileExtension;
	}

	/**
	 * @return the _BIGBGExtract
	 */
	public String get_BIGBGExtract() {
		return _BIGBGExtract;
	}

	/**
	 * @param _BIGBGExtract the _BIGBGExtract to set
	 */
	public void set_BIGBGExtract(String _BIGBGExtract) {
		this._BIGBGExtract = _BIGBGExtract;
	}

	/**
	 * @return the _REGEDApptExtract
	 */
	public String get_REGEDApptExtract() {
		return _REGEDApptExtract;
	}

	/**
	 * @param _REGEDApptExtract the _REGEDApptExtract to set
	 */
	public void set_REGEDApptExtract(String _REGEDApptExtract) {
		this._REGEDApptExtract = _REGEDApptExtract;
	}

	/**
	 * @return the _REGEDApptPassFail
	 */
	public String get_REGEDApptPassFail() {
		return _REGEDApptPassFail;
	}

	/**
	 * @param _REGEDApptPassFail the _REGEDApptPassFail to set
	 */
	public void set_REGEDApptPassFail(String _REGEDApptPassFail) {
		this._REGEDApptPassFail = _REGEDApptPassFail;
	}

	/**
	 * @return the _REGEDApptAcceptReject
	 */
	public String get_REGEDApptAcceptReject() {
		return _REGEDApptAcceptReject;
	}

	/**
	 * @param _REGEDApptAcceptReject the _REGEDApptAcceptReject to set
	 */
	public void set_REGEDApptAcceptReject(String _REGEDApptAcceptReject) {
		this._REGEDApptAcceptReject = _REGEDApptAcceptReject;
	}
	
}
