package edu.mamse.john.advjava.abstraction;

public class Triangle extends Shape {
	
	public Triangle(int base,int height) {
		a= base;
		b= height;
	}

	@Override
	public void printArea() {
		System.out.println("Area of Triangle = " + (0.5 * a * b));		
	}

}
