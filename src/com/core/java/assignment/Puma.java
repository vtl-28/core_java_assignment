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

/**
 * Class to store data of type Puma
 * @author vuisilelehola
 */
public class Puma {
	private static int idCounter = 1;  // Shared across all instances
	private final int id;
	private String brand;
	private String color;
	private int size;
	private String type;

	public Puma(String brand, String color, int size, String type) {
		this.id = idCounter++;
		setBrand(brand);
		setColor(color);
		setType(type);
		setSize(size);
	}
	
	public int getId() {
		return id;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
	
	/**
	 * Method to override to ensure that duplicate values are not entered in the data structure of type Puma
	 */
	@Override
	public boolean equals(Object obj) {
	    if (this == obj) return true;
	    if (obj == null || getClass() != obj.getClass()) return false;
	    Puma puma = (Puma) obj;
	    return size == puma.size
	            && brand.equalsIgnoreCase(puma.brand)
	            && color.equalsIgnoreCase(puma.color)
	            && type.equalsIgnoreCase(puma.type);
	}

	/**
	 * Method to override to ensure that duplicate values are not entered in the data structure of type Puma
	 */
	@Override
	public int hashCode() {
		int result = brand == null ? 0 : brand.toLowerCase().hashCode();
	    result = 31 * result + (color == null ? 0 : color.toLowerCase().hashCode());
	    result = 31 * result + Integer.hashCode(size);
	    result = 31 * result + (type == null ? 0 : type.toLowerCase().hashCode());
	    return result;
	}

	/**
	 * Method to override the default display of the items when being printed in the console
	 */
	@Override
	public String toString() {
		return "Puma [id=" + id + ", brand=" + brand + ", Color=" + color + ", size=" + size + ", type=" + type + "]";
	}
	
	
	
}
