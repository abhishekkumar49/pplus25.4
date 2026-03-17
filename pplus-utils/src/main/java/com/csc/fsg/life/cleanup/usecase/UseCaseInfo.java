package com.csc.fsg.life.cleanup.usecase;

import java.io.File;

/* Modifications: T0197 */

public class UseCaseInfo {
	private String useCaseName;
	private File useCaseOutputPath;
	private String projectName;
	private boolean processed;
	private int tagProcessedCount;
	
	UseCaseInfo(String name, File relativePathToWrite, String projectName, boolean processed, int tagProcessedCount){
		this.useCaseName = name;
		this.useCaseOutputPath = relativePathToWrite;
		this.projectName = projectName;
		this.processed = processed;
		this.tagProcessedCount = tagProcessedCount;
	}
	
	String getUseCaseName() {
		return useCaseName;
	}
	
	void setUseCaseName(String useCaseName) {
		this.useCaseName = useCaseName;
	}
	
	File getUseCaseOutputPath() {
		return useCaseOutputPath;
	}
	
	void setUseCaseOutputPath(File useCaseName) {
		this.useCaseOutputPath = useCaseName;
	}
	
	boolean isProcessed() {
		return processed;
	}
	
	void setProcessed(boolean processed) {
		this.processed = processed;
	}
	
	int getTagProcessedCount() {
		return tagProcessedCount;
	}
	
	void setTagProcessedCount(int tagProcessedCount) {
		this.tagProcessedCount = tagProcessedCount;
	}
	
	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	
	@Override
	public String toString(){
		return getUseCaseName() + " " + isProcessed() + " " + getTagProcessedCount();
	}	
}
