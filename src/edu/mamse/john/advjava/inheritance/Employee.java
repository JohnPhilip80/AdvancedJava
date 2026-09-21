package edu.mamse.john.advjava.inheritance;

//Base class
public class Employee {
	private String Emp_name;
	private String Emp_id;
	private String Address;
	private String Mail_id;
	private String Mobile_no;
	
	public Employee(String name, String id, String address, String mail, String mobile) {
     Emp_name = name;
     Emp_id = id;
     Address = address;
     Mail_id = mail;
     Mobile_no = mobile;
	}
	public void displayEmployeeDetails() {
     System.out.println("Employee Name : " + Emp_name);
     System.out.println("Employee ID   : " + Emp_id);
     System.out.println("Address       : " + Address);
     System.out.println("Mail ID       : " + Mail_id);
     System.out.println("Mobile No     : " + Mobile_no);
	}
}


