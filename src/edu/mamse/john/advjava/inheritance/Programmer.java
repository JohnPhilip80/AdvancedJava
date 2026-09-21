package edu.mamse.john.advjava.inheritance;

//Programmer class
public class Programmer extends Employee {
	private double BP;

	public Programmer(String name, String id, String address, String mail, String mobile, double bp) {
	   super(name, id, address, mail, mobile);
	   BP = bp;
	}
	public void generatePaySlip() {
	   double DA = 0.97 * BP;
	   double HRA = 0.10 * BP;
	   double PF = 0.12 * BP;
	   double StaffClub = 0.001 * BP;
	
	   double GrossSalary = BP + DA + HRA;
	   double NetSalary = GrossSalary - PF - StaffClub;
	
	   System.out.println("\n===== PROGRAMMER PAY SLIP =====");
	   displayEmployeeDetails();
	   System.out.println("Basic Pay     : " + BP);
	   System.out.println("DA (97%)      : " + DA);
	   System.out.println("HRA (10%)     : " + HRA);
	   System.out.println("PF (12%)      : " + PF);
	   System.out.println("Staff Club    : " + StaffClub);
	   System.out.println("Gross Salary  : " + GrossSalary);
	   System.out.println("Net Salary    : " + NetSalary);
	}
}

