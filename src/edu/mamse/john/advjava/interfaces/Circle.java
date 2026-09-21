package edu.mamse.john.advjava.interfaces;

public class Circle implements Shape {

	private int radius;
	
	
	public Circle(int radius) {
		super();
		this.radius = radius;
	}


	@Override
	public void printArea() {
		System.out.println("Area of Circle = " + (Math.PI * radius * radius));		
	}

}
