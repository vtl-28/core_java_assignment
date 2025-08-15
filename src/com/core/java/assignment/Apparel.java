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

import java.util.*;

/**
 * Generic class that stores both Nike and Puma data
 * @param <T> Used to pass in both Nike and Puma data types
 */
public class Apparel<T> {
	private Set<T> items;
	
	/**
	 * Constructor that initialize a HashSet of either Puma or Nike type
	 */
	public Apparel() {
		this.items = new HashSet<>();
	}
	
	/**
	 * Method to return the data of either Puma or Nike type
	 * @return A HashSet of Puma or Nike type
	 */
	public Set<T> getItems() {
		return items;
	}
	
	/**
	 * Method to add data to the HashSet of either Puma or Nike type
	 * @param item Data to be added to the HashSet of either Puma or Nike type
	 */
	public void addItems(T item) {
		this.items.add(item);
	}
	
	/**
	 * Method to return the length or count of the number items in the HashSet
	 * @return Length or count of the items in the HashSet
	 */
	public int getLength() {
		return this.items.size();
	}

	/**
	 * Method to override the default display of the items when being printed in the console
	 */
	@Override
	public String toString() {
		return "Apparel [items=" + items + "]";
	}
	
	

}
