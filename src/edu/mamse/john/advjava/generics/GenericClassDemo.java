package edu.mamse.john.advjava.generics;

public class GenericClassDemo {
	public static void example() {
		// Generic class with Integer
        Box<Integer> intBox = new Box<>(100);
        System.out.println("Integer Box");
        intBox.display();

        System.out.println();

        // Generic class with String
        Box<String> stringBox = new Box<>("Hello Java");
        System.out.println("String Box");
        stringBox.display();

        System.out.println();

        // Generic class with Double
        Box<Double> doubleBox = new Box<>(25.75);
        System.out.println("Double Box");
        doubleBox.display();

        System.out.println();

        // Changing the value using setter
        intBox.setValue(500);
        System.out.println("After changing Integer value:");
        System.out.println("Value: " + intBox.getValue());
	}
}
