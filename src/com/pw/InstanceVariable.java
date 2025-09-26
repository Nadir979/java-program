package com.pw;

class Student1
{
	
	// instance variable
	public String name;
	public int age;
	
	
	// Parameterized Constructor
	Student1(String name, int age){
		this.name = name;
		this.age = age;
	}
	
	// instance method
	public void disp() {
		System.out.println("Name is: " + name);
		System.out.println("Age is: " + age);
	}
}
public class InstanceVariable {

	public static void main(String[] args) {
		
		Student1 std1 = new Student1("danish", 45);
		std1.disp();
		
		Student1 std2 = new Student1("tabish", 37);
		std2.disp();
	}

}
