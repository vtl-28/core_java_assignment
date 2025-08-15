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

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Scanner;
import java.util.Set;

/**
 * Class to handle the filtering of data
 * @author vuisilelehola
 */

public class OptionFilteringThread implements Runnable{
	private static final Scanner sc = new Scanner(System.in);
	
	/**
	 * Method that runs when the thread is started. It handles the filtering of data that has been read
	 */
	@Override
	public void run() {
		try {
		    Thread.sleep(2000);
		} catch (InterruptedException e) {
		    e.printStackTrace();
		}
		
		selectFilteringOption();
	}
	
	/**
	 * Method that starts the filtering of data. Prompts a user to select the type of data they want to see
	 */
	public static void selectFilteringOption() {
		boolean optionTracker = true;
		String option = null;
		
		while (optionTracker) {
			System.out.println("Please select any one of the options below: Type in a, b, c, or d. Or exit to quit");
			System.out.println("a. COLOR");
			System.out.println("b. SIZE");
			System.out.println("c. COLOR AND SIZE");
			System.out.println("d. BRAND AND COLOR");
			System.out.println("e. BRAND AND SIZE");
			
			try {
				if (sc.hasNextLine()) {
					option = sc.nextLine();
				} else {
					System.out.println("No lines available.");
				}
			} catch (NoSuchElementException e) {
				System.out.println("Exception caught: " + e.getMessage());
			}
			
			
			if (!option.equalsIgnoreCase("a") && !option.equalsIgnoreCase("b") && 
				!option.equalsIgnoreCase("c") && !option.equalsIgnoreCase("d") && 
				 !option.equalsIgnoreCase("e")) {
					if (!option.equalsIgnoreCase("exit")) {
						System.out.println("Incorrect option choice ");
					}
				} else {
					optionTracker = false;
					supplyFilterValues(option);
				}
			
			if (option.equalsIgnoreCase("exit")) {
				System.out.println("Exiting program...");
                break; 
			}
		}
	}
	
	
	
	
	
	/**
	 * Method that allows a user to enter the values of the data want to see
	 * @param option Is the input supplied by the user of the type of data they want to see
	 */
	public static void supplyFilterValues(String option) {
		
		if (option.isEmpty()) {
			System.out.println("Please select an option");
		}
		
		String color;
		String size;
		String brand;
		
		boolean optionTracker = true;
		
		option = option.toLowerCase();
		
		while (optionTracker) {
			switch(option) {
			case "a" :
				while (true) {
					System.out.print("COLOR: ");
					color = sc.nextLine();
						
					if (color.isEmpty()) {
						System.out.println("Please enter a value");
						
					} else if (color.matches(".*\\d.*")) {
						System.out.println("Please enter a valid color");

					} else if (color.equalsIgnoreCase("exit")) {
						System.out.println("Exiting program...");
						optionTracker = false;
				        break; 					
				        
					} else {
						optionTracker = false;
						displayFilterValues(option, color);
					}
				}
				break;
			case "b" :
				while (true) {
					System.out.print("SIZE: ");
					size = sc.nextLine();
					
					if (size.isEmpty()) {
						System.out.println("Please enter a value");
						
					} else if (!size.matches("\\d+") && !size.equalsIgnoreCase("exit")) {
						System.out.println("Please enter a valid size");
						
					} else if (size.equalsIgnoreCase("exit")) {
						System.out.println("Exiting program...");
						optionTracker = false;
				        break; 					
				        
					} else {
						optionTracker = false;
						displayFilterValues(option, size);
					}
				}
				break;
			case "c" :
				while (true) {
					System.out.print("COLOR: ");
					color = sc.nextLine();
					System.out.print("SIZE: ");
					size = sc.nextLine();
						
					if (color.isEmpty()) {
						System.out.println("Please enter a color");
						
					} else if (color.matches(".*\\d.*")) {
						System.out.println("Please enter a valid color");
						
					} else if (size.isEmpty()) {
						System.out.println("Please enter a size");
						
					} else if (!size.matches("\\d+") && !size.equalsIgnoreCase("exit")) {
						System.out.println("Please enter a valid size");
						
					} else if (size.equalsIgnoreCase("exit") || color.equalsIgnoreCase("exit")) {
						System.out.println("Exiting program...");
						optionTracker = false;
				        break; 		
				        
					} else {
						optionTracker = false;
						displayFilterValues(option, color, size);
					}
				}
				break;
			case "d" :
				while (true) {
					System.out.print("BRAND: ");
					brand = sc.nextLine();
					System.out.print("COLOR: ");
					color = sc.nextLine();
						
					if (brand.isEmpty()) {
						System.out.println("Please enter a value");
						
					} else if (brand.matches(".*\\d.*")) {
						System.out.println("Please enter a valid brand");
						
					} else if (color.isEmpty()) {
						System.out.println("Please enter a value");
						
					} else if (color.matches(".*\\d.*")) {
						System.out.println("Please enter a valid color");
						
					} else if (brand.equalsIgnoreCase("exit") || color.equalsIgnoreCase("exit")) {
						System.out.println("Exiting program...");
						optionTracker = false;
				        break; 							
				        
					} else {
						optionTracker = false;
						displayFilterValues(option, color, brand);	
					}
				}
				break;
			case "e" :
				while (true) {
					System.out.print("BRAND: ");
					brand = sc.nextLine();
					System.out.print("SIZE: ");
					size = sc.nextLine();
						
					if (brand.isEmpty()) {
						System.out.println("Please enter a value");
						
					} else if (brand.matches(".*\\d.*")) {
						System.out.println("Please enter a valid brand");
						
					} else if (size.isEmpty()) {
						System.out.println("Please enter a value");
						
					} else if (!size.matches("\\d+") && !size.equalsIgnoreCase("exit")) {
						System.out.println("Please enter a valid size");
						
					} else if (brand.equalsIgnoreCase("exit") || size.equalsIgnoreCase("exit")) {
						System.out.println("Exiting program...");
						optionTracker = false;
				        break; 								
				        
					} else {
						optionTracker = false;
						displayFilterValues(option, size, brand);
					}
				}
				break;
			}
		}
		//sc.close();
	}
	
	/**
	 * Method used to display the data the user wants to see
	 * @param option Is the input supplied by the user of the type of data they want to see 
	 * @param values Are the values the user entered of the type of data they want to see
	 */
	public static void displayFilterValues(String option, String... values) {
		
		if (option.isEmpty()) {
			System.out.println("Please select an option");
		}
		
		if (!(option instanceof String)) {
			System.out.println("Incorrect data type");
		}
		
		if (values.length == 0) {
			System.out.println("No values were provided");
		}
		
		Set<Nike> nikeData = SharedDataStore.getInstance().getNikeDataList();
		Set<Puma> pumaData = SharedDataStore.getInstance().getPumaDataList();
		
		List<Nike> nikeSortedList = new ArrayList<>(nikeData);
		List<Puma> pumaSortedList = new ArrayList<>(pumaData);
		
		nikeSortedList.sort(Comparator.comparing(Nike::getId));
		pumaSortedList.sort(Comparator.comparing(Puma::getId));
	
		Optional<List<Puma>> isPumaNull = Optional.of(pumaSortedList);
		Optional<List<Nike>> isNikeNull = Optional.of(nikeSortedList);
		
		if (!isPumaNull.isPresent() || !isNikeNull.isPresent()) {
			System.out.println("Null detected");
		}
		
		switch(option) {
		case "a":
			System.out.println("Nike and puma list after filtering");
			nikeSortedList.stream()
					.filter(nike -> nike.getColor().equalsIgnoreCase(values[0]))
					.forEach(System.out::println);
			
			pumaSortedList.stream()
					.filter(puma -> puma.getColor().equalsIgnoreCase(values[0]))
					.forEach(System.out::println);
			
			selectFilteringOption();
			break;
		case "b":
			System.out.println("Nike and puma list after filtering");
			nikeSortedList.stream()
					.filter(nike -> nike.getSize() == Integer.parseInt(values[0]))
					.forEach(System.out::println);
			
			pumaSortedList.stream()
					.filter(puma -> puma.getSize() == Integer.parseInt(values[0]))
					.forEach(System.out::println);
			
			selectFilteringOption();
			break;
		case "c":
			System.out.println("Nike and puma list after filtering");
			nikeSortedList.stream()
					.filter(nike -> nike.getColor().equalsIgnoreCase(values[0]))
					.filter(nike -> nike.getSize() == Integer.parseInt(values[1]))
					.forEach(System.out::println);
			
			pumaSortedList.stream()
					.filter(puma -> puma.getColor().equalsIgnoreCase(values[0]))
					.filter(puma -> puma.getSize() == Integer.parseInt(values[1]))
					.forEach(System.out::println);
			selectFilteringOption();
			
			break;
		case "d":
			System.out.println("Nike and puma list after filtering");
			nikeSortedList.stream()
					.filter(nike -> nike.getColor().equalsIgnoreCase(values[0]))
					.filter(nike -> nike.getBrand().equalsIgnoreCase(values[1]))
					.forEach(System.out::println);
			
			pumaSortedList.stream()
					.filter(puma -> puma.getColor().equalsIgnoreCase(values[0]))
					.filter(puma -> puma.getBrand().equalsIgnoreCase(values[1]))
					.forEach(System.out::println);
			
			selectFilteringOption();
			break;
		case "e":
			System.out.println("Nike and puma list after filtering");
			nikeSortedList.stream()
					.filter(nike -> nike.getSize() == Integer.parseInt(values[0]))
					.filter(nike -> nike.getBrand().equalsIgnoreCase(values[1]))
					.forEach(System.out::println);
			
			pumaSortedList.stream()
					.filter(puma -> puma.getSize() == Integer.parseInt(values[0]))
					.filter(puma -> puma.getBrand().equalsIgnoreCase(values[1]))
					.forEach(System.out::println);
			
			selectFilteringOption();
			break;
		}
		
	}

}
