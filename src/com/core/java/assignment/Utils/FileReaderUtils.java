/*
* Class name: Main
*
* Version info: v1
*
* Copyright notice
* 
* Author info: Vuisile Lehola
*
* Creation date: 2 May 2025
*
* Last updated By: Vuisile Lehola
*
* Last updated Date: 20 May 2025
*
* Description: This program represents the culmination of the Core Java knowledge I have consumed in the last two weeks.
*/

package com.core.java.assignment.Utils;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Class to handle some operations related to file data reading
 * @author vuisilelehola
 */
public class FileReaderUtils {
	
	/**
	 * Method to get the list of files to be read
	 * @param directory Contains the location of the files to be read
	 * @return The list of files to be read
	 */
	public static File[] getListOfFiles(File directory) {
		if (!directory.isDirectory() && !directory.exists()) {
			System.out.println("Directory does not exist");
		}
		
	    File[] filesArray = directory.listFiles();
		
	    if (filesArray == null || filesArray.length == 0) {
	        System.out.println("No CSV files found in the directory to read.");
	    }
	    return filesArray;
	}
	
	/**
	 * Method to assign the files to be read to the threads
	 * @param files List of files to be assigned to the threads
	 * @return files to be read split between two threads
	 */
	public static Map<String, List<File>> assignFilesToThreads(File[] files) {
		
		if (files.length == 0) {
			System.out.println("No files were found were provided for processing");
		}
		
		List<File> thread1Files = new ArrayList<>();
	    List<File> thread2Files = new ArrayList<>();
	    
		for (int i = 0; i < files.length; i++) {
			if (i % 3 == 0) {
				thread1Files.add(files[i]);
		    } else {
		    	thread2Files.add(files[i]);
		    }
		}
		
		Map<String, List<File>> threadFiles = new HashMap<>();
		threadFiles.put("thread1Files", thread1Files);
		threadFiles.put("thread2Files", thread2Files);
		 
		return threadFiles;
	}

}
