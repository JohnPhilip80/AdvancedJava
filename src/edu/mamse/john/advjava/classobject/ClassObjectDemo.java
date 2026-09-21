package edu.mamse.john.advjava.classobject;

import java.util.ArrayList;
import java.util.Scanner;

public class ClassObjectDemo {
	public static void example() {
		ArrayList mobiles = new ArrayList();
		mobiles.add(new Mobile(1001L,"Samsung","S26",2025,92800.00));
		mobiles.add(new Mobile(1002L,"Apple","IPhone Duo",2026,340000.00));
		mobiles.add(new Mobile(1003L,"Redmi","Note 5",2020,17900.00));
		mobiles.add(new Mobile(1004L,"Oppo","F31",2024,24600.00));
		mobiles.add(new Mobile(1005L,"Lava","Agni 4",2023,30400.00));
		Scanner scan = new Scanner(System.in);
		int choice = 0;
		while(choice != 6) {
			System.out.println("1.Create, 2.Read All, 3.Read One, 4.Update, 5.Delete, 6.Exit: Enter your choice:");
			choice = scan.nextInt();scan.nextLine();
			switch(choice) {
				case 1: createMobile(mobiles);break;
				case 2: readAllMobiles(mobiles);break;
				case 3: readOneMobile(mobiles);break;
				case 4: updateMobile(mobiles);break;
				case 5: deleteMobile(mobiles);break;
				default:choice = 6;
			}
		}
		System.out.println("Program Terminated!");
	}
	
	public static void createMobile(ArrayList mobiles) {
		Mobile mobile = new Mobile();
		mobile.scanMobile();
		mobiles.add(mobile);
		System.out.println("Mobile Created Successfully!");
	}
	public static void readAllMobiles(ArrayList mobiles) {
		Mobile.printHeading();
		for(int i=0;i<mobiles.size();i++)
			System.out.println(mobiles.get(i));
		
	}
	public static void readOneMobile(ArrayList mobiles) {
		Scanner scan = new Scanner(System.in);
		Mobile mob;
		System.out.println("\nEnter Mobile Id to Read:");
		Long id = scan.nextLong();
		Mobile.printHeading();
		for(int i=0;i<mobiles.size();i++) {
			mob = (Mobile)mobiles.get(i);
			if(mob.getId().equals(id)) {
				System.out.println(mobiles.get(i));
				break;
			}
		}
	}
	public static void updateMobile(ArrayList mobiles) {
		Scanner scan = new Scanner(System.in);
		Mobile mob;
		System.out.println("\nEnter Mobile Id to Update:");
		Long id = scan.nextLong();
		for(int i=0;i<mobiles.size();i++) {
			mob = (Mobile)mobiles.get(i);
			if(mob.getId().equals(id)) {
				mob.scanMobile();
				System.out.println("Mobile Updated Successfully!");
				break;
			}		
		}
	}
	public static void deleteMobile(ArrayList mobiles) {
		Scanner scan = new Scanner(System.in);
		Mobile mob;
		System.out.println("\nEnter Mobile Id to Delete:");
		Long id = scan.nextLong();
		Mobile.printHeading();
		for(int i=0;i<mobiles.size();i++) {
			mob = (Mobile)mobiles.get(i);
			if(mob.getId().equals(id)) {
				mobiles.remove(mob);
				System.out.println("Mobile Deleted Successfully!");
				break;
			}
		}
	}
}
