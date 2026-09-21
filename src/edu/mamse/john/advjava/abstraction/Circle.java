package edu.mamse.john.advjava.abstraction;

public class Circle extends Shape {
	
	public Circle(int radius) {
		a=radius;
	}

	@Override
	public void printArea() {
		System.out.println("Area of Circle = " + (Math.PI * a * a));
		
	}

}
