package com.pw;

class Employee
{
	private String E_name;
	private String E_id;
	private int E_age;
	private String E_address;
	
	//setter methods
	public void setE_name(String E_name) {
		this.E_name = E_name;
	}
	public void setE_id(String E_id) {
		this.E_id = E_id;
	}
	public void setE_age(int E_age) {
		this.E_age = E_age;
	}
	public void setE_address(String E_address) {
		this.E_address = E_address;
	}
	
	// getter methods
	public String getE_name() {
		return E_name;
	}
	public String getE_id() {
		return E_id;
	}
	public int getE_age() {
		return E_age;
	}
	public String getE_address() {
		return E_address;
	}
}

public class EmployeeApp {

	public static void main(String[] args) {
		Employee emp = new Employee();
		
		// calling setter method
		emp.setE_name("nadir");
		emp.setE_id("101");
		emp.setE_age(27);
		emp.setE_address("M014");
		
		// calling getter method
		System.out.println("Employee Name: " +emp.getE_name());
		System.out.println("Employee Id: " + emp.getE_id());
		System.out.println("Employee age: " + emp.getE_age());
		System.out.println("Employee Address: " + emp.getE_address());

	}

}
