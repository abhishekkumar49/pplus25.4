package com.csc.fsg.life.cleanup.usecase;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* Modifications: T0197 */

public class UseCaseTagRemover {
	private static final String[] GEN_LISTS = {"../pplus-biz-spec/gen_list.txt" };

	private List<ArrayList<UseCaseInfo>> fileList = new ArrayList<ArrayList<UseCaseInfo>>();
	private File rootFolder;
	
	public static void main(String[] args) {
		UseCaseTagRemover useCaseTagRemover = new UseCaseTagRemover();
		try {
			String tag = "";
			if (useCaseTagRemover.hasValidCommandLineArguments(args)) {
				if (useCaseTagRemover.checkFolder(args[1].trim())) {
					tag = args[0].trim();
					useCaseTagRemover.rootFolder = new File(args[1].trim());
				} else {
					System.out.println("Unable to create folder or folder already exist...");
					System.out.println("Please Check folder name: " + args[1].trim());
					System.out.println("Terminating...");
					System.exit(-1);
				}
			} else {
				useCaseTagRemover.showUses();
				System.exit(-2);
			}
			
			System.out.println("Running......");
			useCaseTagRemover.buildDirectoryStructure(useCaseTagRemover.rootFolder);
			useCaseTagRemover.buildUseCaseFileList(useCaseTagRemover.rootFolder);
			Thread[] useCaseListHandlers = new Thread[useCaseTagRemover.fileList.size()];
			
			for (int i = 0; i < useCaseListHandlers.length; i++) {
				useCaseListHandlers[i] = new Thread(new UseCaseListHandler(useCaseTagRemover.fileList.get(i), tag));
			}
			
			for (Thread t : useCaseListHandlers) {
				t.start();
			}
			
			for (Thread t : useCaseListHandlers) {
				t.join();
			}
				
			useCaseTagRemover.showReport();
		} catch (Exception ex) {
			System.out.println("Exception occurred...");
			ex.printStackTrace();
			System.exit(-3);
		}
	}

	private void buildUseCaseFileList(File rootFolder) 
			throws IOException{
		for (String genList : GEN_LISTS) {
			File file = new File(genList);
			
			if (!file.exists() || !file.isFile()) {
				continue;
			}

			/*Read file names from .txt file one by one*/
			InputStream inStream = new FileInputStream(file);
			BufferedReader reader = new BufferedReader(new InputStreamReader(inStream));
			String useCaseFileName = reader.readLine();
			useCaseFileName = getFileName(useCaseFileName);
			String projectName = getProjectName(genList);
			List<UseCaseInfo> useCaseInfoList = new ArrayList<UseCaseInfo>();

			while (useCaseFileName != null) {
				String useCaseRelativePathToRead = file.getParent() + File.separatorChar + useCaseFileName;
				File useCaseRelativePathToWrite = new File(rootFolder, 
													useCaseRelativePathToRead.replaceFirst("..", ""));
				UseCaseInfo useCaseInfo = new UseCaseInfo(useCaseRelativePathToRead, 
						useCaseRelativePathToWrite, 
						projectName, 
						false, 
						0);
				useCaseInfoList.add(useCaseInfo);

				//Read next file name from .txt file.
				useCaseFileName = reader.readLine();
				if (useCaseFileName != null)
					useCaseFileName = getFileName(useCaseFileName);

			}
			
			fileList.add((ArrayList<UseCaseInfo>)useCaseInfoList);
			reader.close();
		}
	}
	
	private String getFileName(String useCaseFileName) {
		if (useCaseFileName == null || useCaseFileName.isEmpty())
			return null;

		File file = new File(useCaseFileName);
		return file.getName();
	}
	
	private String getProjectName(String genList) {
		String[] names = genList.split("/");
		String projectName = null;
		if (names.length > 1)
			projectName = names[1];
		
		return projectName;
	}
	
	private void showUses() {
		System.out.println("The syntax of the command is incorrect.");
		System.out.println("Correct Syntax...");
		System.out.println("UseCaseTagRemover <TAG_TO_BE_REMOVED> <Folder>");
	}
	
	private boolean hasValidCommandLineArguments(String[] args) {
		boolean isValid = false;
		if (args.length < 2 || args.length > 2)
			return isValid;
		
		if ((args[0] == null || args[0].isEmpty()) && (args[1] == null || args[1].isEmpty()))
			return isValid;
		
				
		return true;
	}
	
	private void buildDirectoryStructure(File rootDirectory) {
		if (rootDirectory == null)
			throw new IllegalArgumentException();
		
		removeDirectoryStructure(rootDirectory);
		
		for (String path : GEN_LISTS) {
			String[] directories = path.split("/");
			String nextDir = rootDirectory.getPath();
			for (int i = 0; i < directories.length - 1; i++) {
				if (i != 0) {
					nextDir = nextDir + File.separatorChar + directories[i];
				}
				File f = new File(nextDir);
				if (!f.exists() || !f.isDirectory())
					f.mkdir();
			}
		}
	}
	
	private void removeDirectoryStructure(File rootDirectory) {
		if (rootDirectory == null)
			throw new IllegalArgumentException();
		
		if (rootDirectory.exists()) {
	        for (File file : rootDirectory.listFiles()) {
	            if (file.isDirectory()) {
	                removeDirectoryStructure(file);
	                file.delete();
	            } else {
	            	file.delete();
	            }
	        }
	        rootDirectory.delete();
	    }
	}

	private void showReport() {
		for (List<UseCaseInfo> ucil : fileList) {
			int totalFileProcessed = ucil.size();
			int totalTagProcessed = 0;
			String projectName = ucil.get(0).getProjectName(); 
			for(UseCaseInfo uci : ucil) {
				totalTagProcessed += uci.getTagProcessedCount();
			}
				
			System.out.printf("%d tags were removed from %s project and %d files were processed.\n", 
					totalTagProcessed,
					projectName,
					totalFileProcessed);
		}
	}

	private boolean checkFolder(String text) 
			throws SecurityException
	{
		File file = new File(text.trim());
					
	    if (file.mkdir()) {
	       	file.delete();
	       	return true;
	    } else {
	       	return false;
	    }
	}
}
