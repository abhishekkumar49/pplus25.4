package com.csc.fsg.life.pplus.ws;

import java.io.File;
import java.io.IOException;
import java.lang.ProcessBuilder.Redirect;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;

/* Modifications: ENH1247, ENH1249 */

/**
 * 
 * This class checks, at frequent time interval specified in attribute
 * "fixed-delay" of file "ws-service-context", whether the mainframe's batch
 * cycle job has sent any file or not at the specified location to trigger the
 * invocation of web service. If any incoming file exists, the corresponding web
 * service gets invoked by running the batch file.
 * 
 */
public class WSExecutionScheduler {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private WSConfigBean wsConfigBean;
	/**
	 * Map contains incoming file name as key and batch file name as value.
	 */
	private Map<String, String> batchFileMap;
	
	/**
	 * @return the wsConfigBean
	 */
	public WSConfigBean getWsConfigBean() {
		return wsConfigBean;
	}

	/**
	 * @param wsConfigBean the wsConfigBean to set
	 */
	public void setWsConfigBean(WSConfigBean wsConfigBean) {
		this.wsConfigBean = wsConfigBean;
	}
	
	/**
	 * @return the batchFileMap
	 */
	public Map<String, String> getBatchFileMap() {
		return batchFileMap;
	}

	/**
	 * @param batchFileMap the batchFileMap to set
	 */
	public void setBatchFileMap(Map<String, String> batchFileMap) {
		this.batchFileMap = batchFileMap;
	}

	/**
	 * Monitors the incoming File to be sent by the Mainframe batch cycle job to
	 * execute the web service.
	 */
	public void monitorIncomingFileFromMF() {
		
		System.out.println("Time:: " + new SimpleDateFormat("H:mm:ss").format(new Date()) + " ============================");
		
		if (!wsClientDirExists()) {
			log.error("'" + wsConfigBean.getWsClientDir() + "'"
					+ " directory does not exist to invoke web services from the mainframe batch cycle job");
			return;
		}
		
		File file = incomingFileExists();
		if (file != null) { // File exists
			log.info("Found Incoming File... " + file.getName());
			deleteIncomingFile(file);
			runBatchFile(getBatchFileName(file));
		}
	}
	
	/**
	 * 
	 * @return
	 */
	private boolean wsClientDirExists() {

		File dir = new File(wsConfigBean.getWsClientDir());
		if (dir.exists())
			return true;
		else
			return false;
	}
	
	/**
	 * Check whether mainframe sent any file or not to trigger the invocation of
	 * web service.
	 * 
	 * @return File if exists,otherwise, return NULL.
	 */
	private File incomingFileExists() {
		File file = null;

		// Check whether the file, related to Background Check Extract process for BIG, exists or not.
		file = new File(wsConfigBean.getWsClientDir() + "\\" + wsConfigBean.get_BIGBGExtract() + "."
				+ wsConfigBean.getIncomingFileExtension());
		if (file.exists()) {
			return file;
		}
		
		// Check whether the file, related to Appointment Extract process for REGED, exists or not.
		file = new File(wsConfigBean.getWsClientDir() + "\\" + wsConfigBean.get_REGEDApptExtract() + "."
				+ wsConfigBean.getIncomingFileExtension());
		if (file.exists()) {
			return file;
		}
		
		// Check whether the file, related to Pass/Fail process for REGED, exists or not.
		file = new File(wsConfigBean.getWsClientDir() + "\\" + wsConfigBean.get_REGEDApptPassFail() + "."
				+ wsConfigBean.getIncomingFileExtension());
		if (file.exists()) {
			return file;
		}
		
		// Check whether the file, related to Accept/Reject process for REGED, exists or not.
		file = new File(wsConfigBean.getWsClientDir() + "\\" + wsConfigBean.get_REGEDApptAcceptReject() + "."
				+ wsConfigBean.getIncomingFileExtension());
		if (file.exists()) {
			return file;
		}

		return null; // If none of the above file exists return NULL.
	}
	
	/**
	 * 
	 * @param incomingFile
	 * @return
	 */
	private String getBatchFileName(File incomingFile) {
		String incomingFileName = incomingFile.getName().substring(0, incomingFile.getName().indexOf("."));
		// Get the name of batch file from the map by passing the name of
		// incoming file as a key.
		return batchFileMap.get(incomingFileName); 
	}
	
	/**
	 * 
	 * @param file Incoming file to be deleted.
	 */
	private void deleteIncomingFile(File file) {
		if (file.delete()) {
			log.info(file.getName() + " is deleted...");
		} else {
			log.info("Delete operation is failed...");
		}
	}
	
	/**
	 * Run the batch file to invoke the web service.
	 * 
	 * @param batchFileName
	 *            Name of the batch file to be executed
	 */
	private void runBatchFile(String batchFileName) {
		
		if(!batchFileExists(batchFileName)) {
			log.error("Batch file " + batchFileName + ".bat" + " does not exist to execute web service...");
			return;
		}
		
		List<String> cmdAndArgs = Arrays.asList(new String[]{"cmd", "/c", batchFileName + ".bat"});
		File dir = new File(wsConfigBean.getWsClientDir());
		ProcessBuilder pb = new ProcessBuilder(cmdAndArgs);
		// Set the location of batch file
		pb.directory(dir);
		try {
			pb.redirectOutput(Redirect.INHERIT);
			pb.redirectError(Redirect.INHERIT);
			log.info("Start executing batch file... " + batchFileName + ".bat");
			pb.start();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * @param batchFileName
	 * @return
	 */
	private boolean batchFileExists(String batchFileName) {

		File batchFile = new File(wsConfigBean.getWsClientDir() + "\\" + batchFileName + ".bat");
		if (batchFile.exists()) 
			return true;
		else
			return false;
	}
			
}
