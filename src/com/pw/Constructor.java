package com.pw;

class Employee1
{
	String name;
	int age;
	
	// Non parameterized constructor
	Employee1(){
		System.out.println("\nEmployee constructor called having no parameter");
		
	}
	
	public void disp() {
		System.out.println("Name is: " + name);
		System.out.println("Age is: " + age);
	}
}
public class Constructor {

	public static void main(String[] args) {
		
		Employee1 emp = new Employee1();
		emp.disp();
	}

}
