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
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/**
 * Thread that handles the reading of data from csv files
 * @author vuisilelehola
 */
public class FileReaderThread implements Runnable {
	
	 private final List<File> files;
	 
	 /**
	  * Constructor that initializes the thread
	  * @param files Are the files the are to be read into an in-memory data structure
	  */
	 public FileReaderThread(List<File> files) {
		 this.files = files;
	 }
	 
	/**
	 * Method that runs when the thread is started. It handles the reading of data from csv files 
	 */
	@Override
	public void run() {
		
		Apparel<Nike> nikeWear = new Apparel<>();
		Apparel<Puma> pumaWear = new Apparel<>();
		
		if (files.size() > 0) {
			for (File file: files) {
				System.out.println(Thread.currentThread().getName() + " → Reading: " + file.getName());
					
				try {
					List<String> data = Files.readAllLines(Paths.get(file.getPath()));
						
					data.stream().forEach(content -> {
						String[] splitArr = content.split(",");
							
						if (content.startsWith("PUMA")) {
							pumaWear.addItems(new Puma(splitArr[0].trim(), splitArr[1].trim(),
									Integer.parseInt(splitArr[2].trim()), splitArr[3].trim()));
							
							SharedDataStore.getInstance().addPumaItem(pumaWear.getItems());
						}
						if (content.startsWith("NIKE")) {
							nikeWear.addItems(new Nike(splitArr[0].trim(), splitArr[1].trim(),
									Integer.parseInt(splitArr[2].trim()), splitArr[3].trim(),
									Double.parseDouble(splitArr[4].trim())));
							
							SharedDataStore.getInstance().addNikeItem(nikeWear.getItems());
						}
					});
					
				} catch (IOException e) {
					e.printStackTrace();
				}	
			}
		} else {
			System.out.println("There are no files to read");
		}
			
		System.out.println(Thread.currentThread().getName() + " → Printing: " + nikeWear.getItems());
		System.out.println(Thread.currentThread().getName() + " → Printing: " + pumaWear.getItems());
	}
}
