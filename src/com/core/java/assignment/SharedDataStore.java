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

import java.util.HashSet;
import java.util.Set;

/**
 * Singleton class to provide a single point of entry for the program data and
   to be able to access it from anywhere in the program
 * @author vuisilelehola
 */
public class SharedDataStore {
	private static SharedDataStore instance;
	private Set<Nike> nikeDataList;
	private Set<Puma> pumaDataList;
	
	private SharedDataStore() {
		nikeDataList = new HashSet<>();
		pumaDataList = new HashSet<>();
	}

	public static SharedDataStore getInstance() {
        if (instance == null) {
            instance = new SharedDataStore();
        }
        return instance;
    }

	public Set<Nike> getNikeDataList() {
		return nikeDataList;
	}

	public Set<Puma> getPumaDataList() {
		return pumaDataList;
	}
	
	 public void addNikeItem(Set<Nike> items) {
		 nikeDataList.addAll(items);
	 }
	 
	 public void addPumaItem(Set<Puma> items) {
		 pumaDataList.addAll(items);
	 }
}
