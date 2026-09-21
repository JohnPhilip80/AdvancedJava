package edu.mamse.john.advjava.classobject;

import java.util.Scanner;

public class Mobile {
	private Long id;
	private String brand;
	private String model;
	private Integer yearLaunched;
	private Double price;
	
	
	
	public Mobile() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Mobile(Long id, String brand, String model, Integer yearLaunched, Double price) {
		super();
		this.id = id;
		this.brand = brand;
		this.model = model;
		this.yearLaunched = yearLaunched;
		this.price = price;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getModel() {
		return this.model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public Integer getYearLaunched() {
		return this.yearLaunched;
	}

	public void setYearLaunched(Integer yearLaunched) {
		this.yearLaunched = yearLaunched;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return String.format("%-10d%-15s%-15s%-15d%-15.2f", this.id,this.brand,this.model,this.yearLaunched,this.price);
	}
	
	public static void printHeading() {
		System.out.printf("%-10s%-15s%-15s%-15s%-15s\n","Id","Brand","Model","Year","Price");
	}
	
	public void scanMobile() {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Id:");
		this.id = scan.nextLong();scan.nextLine();
		System.out.println("Enter Brand:");
		this.brand = scan.nextLine();
		System.out.println("Enter Model:");
		this.model = scan.nextLine();
		System.out.println("Enter Year Launched:");
		this.yearLaunched = scan.nextInt();scan.nextLine();
		System.out.println("Enter Price:");
		this.price = scan.nextDouble(); scan.nextLine();
	}
	
}
