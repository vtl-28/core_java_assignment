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
 * Class to store data of type Nike
 * @author vuisilelehola
 */
public class Nike {
	private static int idCounter = 1;  // Shared across all instances
	private final int id;  
	private String brand;
	private String color;
	private int size;
	private String type;
	private double price;

	public Nike(String brand, String color, int size, String type, double price) {
		this.id = idCounter++;
		setBrand(brand);
		setColor(color);
		setType(type);
		setSize(size);
		setPrice(price);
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

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}
	
	/**
	 * Method to override to ensure that duplicate values are not entered in the data structure of type Nike
	 */
	@Override
	public boolean equals(Object obj) {
	    if (this == obj) return true;
	    if (obj == null || getClass() != obj.getClass()) return false;

	    Nike nike = (Nike) obj;

	    return Double.compare(nike.price, price) == 0 &&
	           brand.equalsIgnoreCase(nike.brand) &&
	           color.equalsIgnoreCase(nike.color) &&
	           size == nike.size &&
	           type.equalsIgnoreCase(nike.type);
	}

	/**
	 * Method to override to ensure that duplicate values are not entered in the data structure of type Nike
	 */
	@Override
	public int hashCode() {
	    int result = brand == null ? 0 : brand.toLowerCase().hashCode();
	    result = 31 * result + (color == null ? 0 : color.toLowerCase().hashCode());
	    result = 31 * result + Integer.hashCode(size);
	    result = 31 * result + (type == null ? 0 : type.toLowerCase().hashCode());
	    long priceBits = Double.doubleToLongBits(price);
	    result = 31 * result + (int)(priceBits ^ (priceBits >>> 32));
	    return result;
	}
	
	/**
	 * Method to override the default display of the items when being printed in the console
	 */
	@Override
	public String toString() {
		return "Nike [id=" + id + ", brand=" + brand + ", Color=" + color + ", size=" + size + ", type=" + type
				+ ", price=" + price + "]";
	}
	
	

}
