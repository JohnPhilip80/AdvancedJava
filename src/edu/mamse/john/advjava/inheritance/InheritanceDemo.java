package edu.mamse.john.advjava.inheritance;

import java.util.Scanner;

public class InheritanceDemo {
	public static void example() {

	     Scanner sc = new Scanner(System.in);

	     System.out.println("===== EMPLOYEE PAYROLL SYSTEM =====");

	     System.out.print("Enter Employee Name: ");
	     String name = sc.nextLine();

	     System.out.print("Enter Employee ID: ");
	     String id = sc.nextLine();

	     System.out.print("Enter Address: ");
	     String address = sc.nextLine();

	     System.out.print("Enter Mail ID: ");
	     String mail = sc.nextLine();

	     System.out.print("Enter Mobile No: ");
	     String mobile = sc.nextLine();

	     System.out.print("Enter Basic Pay: ");
	     double bp = sc.nextDouble();

	     System.out.println("\nSelect Employee Type");
	     System.out.println("1. Programmer");
	     System.out.println("2. Assistant Professor");
	     System.out.println("3. Associate Professor");
	     System.out.println("4. Professor");

	     System.out.print("Enter your choice: ");
	     int choice = sc.nextInt();

	     switch (choice) {

	         case 1:
	             Programmer p = new Programmer(name, id, address, mail, mobile, bp);
	             p.generatePaySlip();
	             break;

	         case 2:
	             AssistantProfessor ap = new AssistantProfessor(name, id, address, mail, mobile, bp);
	             ap.generatePaySlip();
	             break;

	         case 3:
	             AssociateProfessor asp = new AssociateProfessor(name, id, address, mail, mobile, bp);
	             asp.generatePaySlip();
	             break;

	         case 4:
	             Professor prof = new Professor(name, id, address, mail, mobile, bp);
	             prof.generatePaySlip();
	             break;

	         default:
	             System.out.println("Invalid Employee Type!");
	     }

	     sc.close();
	 }

}
