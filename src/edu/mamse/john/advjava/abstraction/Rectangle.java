package edu.mamse.john.advjava.abstraction;

public class Rectangle extends Shape {
	
	public Rectangle(int length, int breadth) {
		a=length;
		b=breadth;
	}

	@Override
	public void printArea() {
		System.out.println("Area of Rectangle = " + (a * b));
	}

}
