package edu.mamse.john.advjava.abstraction;

import java.util.Scanner;

public class AbstractionDemo {
	public static void example() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length of Rectangle: ");
        int length = sc.nextInt();

        System.out.print("Enter breadth of Rectangle: ");
        int breadth = sc.nextInt();

        Rectangle r = new Rectangle(length, breadth);
        r.printArea();

        System.out.print("\nEnter base of Triangle: ");
        int base = sc.nextInt();

        System.out.print("Enter height of Triangle: ");
        int height = sc.nextInt();

        Triangle t = new Triangle(base, height);
        t.printArea();

        System.out.print("\nEnter radius of Circle: ");
        int radius = sc.nextInt();

        Circle c = new Circle(radius);
        c.printArea();

        sc.close();
    }
}
