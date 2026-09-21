package edu.mamse.john.advjava.exceptions;

import java.util.Scanner;

public class ExceptionDemo {
	public static void example() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter student mark: ");
            int mark = sc.nextInt();
            StudentMark sm = new StudentMark(mark);
            sm.checkMark();
        }
        catch (InvalidMarksException e) {
            System.out.println("Exception: " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Invalid input! Please enter a number.");
        }
        finally {
            System.out.println("Program execution completed.");
            sc.close();
        }
    }
}
