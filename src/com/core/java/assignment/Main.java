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


package com.core.java.assignment;

import java.io.File;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import com.core.java.assignment.Utils.FileReaderUtils;

import java.util.*;

/**
 * Entry point of the program
 * @author vuisilelehola
 */
public class Main {
	
	/**
	 * Method that kickstarts the program. It runs three threads:
	   two handle the reading of files every 30 seconds, one handles the filtering of data
	 * @param args input arguments
	 */
	public static void main(String[] args) {
		
		ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);
		
		Runnable fileScannerTask = () -> {
			File folder = new File("src/com/core/java/assignment/Files/");
			
			File[] files = FileReaderUtils.getListOfFiles(folder);
			
			Optional<File[]> isFilesNull = Optional.of(files);
			
			if (!isFilesNull.isPresent()) {
				System.out.println("List of files found is null");
			}
			
			if (files.length == 0) {
				System.out.println("No files were found in the directory");
			}
		    
			Map<String, List<File>> threadFiles = FileReaderUtils.assignFilesToThreads(files);
			
			if (threadFiles.isEmpty()) {
				System.out.println("No files were assigned to threads for processing");
			}
			
			List<File> thread1Files = threadFiles.get("thread1Files");
			List<File> thread2Files = threadFiles.get("thread2Files");
			
		    Thread thread1 = new Thread(new FileReaderThread(thread1Files), "Thread-1");
		    Thread thread2 = new Thread(new FileReaderThread(thread2Files), "Thread-2");
			thread1.start();
			thread2.start();   
		};
		
		scheduler.scheduleAtFixedRate(fileScannerTask, 0, 30, TimeUnit.SECONDS);	
		
		Thread optionFilteringThread = new Thread(new OptionFilteringThread());
		optionFilteringThread.start();
	}
}
